import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;

public class CompileJava {
  public static void main(String[] args) throws Exception {
    if (args.length < 3) {
      System.err.println("Usage: java CompileJava <classpathRoot> <outputDir> <src1> [src2...]");
      System.exit(2);
    }

    JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
    if (compiler == null) {
      System.err.println("No system compiler available.");
      System.exit(3);
    }

    Path classpathRoot = Path.of(args[0]).toAbsolutePath().normalize();
    Path outputDir = Path.of(args[1]).toAbsolutePath().normalize();
    List<Path> sourcePaths = new ArrayList<>();
    for (int i = 2; i < args.length; i++) {
      sourcePaths.add(Path.of(args[i]).toAbsolutePath().normalize());
    }

    DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
    try (StandardJavaFileManager fileManager = compiler.getStandardFileManager(diagnostics, null, null)) {
      fileManager.setLocationFromPaths(StandardLocation.CLASS_PATH, Arrays.asList(classpathRoot));
      fileManager.setLocationFromPaths(StandardLocation.CLASS_OUTPUT, Arrays.asList(outputDir));

      Iterable<? extends JavaFileObject> compilationUnits =
          fileManager.getJavaFileObjectsFromPaths(sourcePaths);

      List<String> options = Arrays.asList("--release", "8", "-Xlint:-options");
      boolean success =
          compiler.getTask(null, fileManager, diagnostics, options, null, compilationUnits).call();

      for (Diagnostic<? extends JavaFileObject> diagnostic : diagnostics.getDiagnostics()) {
        String source = diagnostic.getSource() == null ? "<unknown>" : diagnostic.getSource().toUri().getPath();
        System.err.println(
            diagnostic.getKind()
                + ": "
                + source
                + ":"
                + diagnostic.getLineNumber()
                + ": "
                + diagnostic.getMessage(null));
      }

      if (!success) {
        System.exit(1);
      }
    } catch (IOException ex) {
      ex.printStackTrace();
      System.exit(4);
    }
  }
}
