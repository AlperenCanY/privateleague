import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class MergeJarClasses {
  public static void main(String[] args) throws Exception {
    if (args.length != 3) {
      throw new IllegalArgumentException("Usage: MergeJarClasses <base-jar> <classes-dir> <output-jar>");
    }
    Path baseJar = Paths.get(args[0]);
    Path classesDir = Paths.get(args[1]);
    Path outputJar = Paths.get(args[2]);
    Set<String> replacements = new HashSet<>();
    try (var stream = Files.walk(classesDir)) {
      stream.filter(Files::isRegularFile).forEach(path -> replacements.add(toEntryName(classesDir, path)));
    }
    if (outputJar.getParent() != null) {
      Files.createDirectories(outputJar.getParent());
    }
    try (ZipOutputStream out = new ZipOutputStream(new FileOutputStream(outputJar.toFile()));
        ZipInputStream in = new ZipInputStream(new FileInputStream(baseJar.toFile()))) {
      ZipEntry entry;
      byte[] buffer = new byte[65536];
      while ((entry = in.getNextEntry()) != null) {
        if (!entry.isDirectory() && replacements.contains(entry.getName())) {
          continue;
        }
        ZipEntry copy = new ZipEntry(entry.getName());
        copy.setTime(entry.getTime());
        out.putNextEntry(copy);
        if (!entry.isDirectory()) {
          int read;
          while ((read = in.read(buffer)) >= 0) {
            out.write(buffer, 0, read);
          }
        }
        out.closeEntry();
      }
      for (String replacement : replacements) {
        ZipEntry copy = new ZipEntry(replacement);
        out.putNextEntry(copy);
        Files.copy(classesDir.resolve(replacement.replace('/', java.io.File.separatorChar)), out);
        out.closeEntry();
      }
    }
  }

  private static String toEntryName(Path root, Path path) {
    return root.relativize(path).toString().replace(java.io.File.separatorChar, '/');
  }
}
