import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.io.InputStream;
import org.jd.core.v1.ClassFileToJavaSourceDecompiler;
import org.jd.core.v1.api.loader.Loader;
import org.jd.core.v1.api.loader.LoaderException;
import org.jd.gui.util.decompiler.StringBuilderPrinter;

public class DecompileJarClass {
    private static final class ZipLoader implements Loader {
        private final Path jarPath;

        private ZipLoader(Path jarPath) {
            this.jarPath = jarPath;
        }

        @Override
        public boolean canLoad(String internalName) {
            String entryName = internalName + ".class";
            try (ZipFile zipFile = new ZipFile(this.jarPath.toFile())) {
                return zipFile.getEntry(entryName) != null;
            } catch (Exception ex) {
                return false;
            }
        }

        @Override
        public byte[] load(String internalName) throws LoaderException {
            String entryName = internalName + ".class";
            try (ZipFile zipFile = new ZipFile(this.jarPath.toFile())) {
                ZipEntry entry = zipFile.getEntry(entryName);
                if (entry == null) {
                    throw new LoaderException("Class not found in jar: " + entryName);
                }
                try (InputStream inputStream = zipFile.getInputStream(entry)) {
                    return inputStream.readAllBytes();
                }
            } catch (LoaderException ex) {
                throw ex;
            } catch (Exception ex) {
                throw new LoaderException(ex);
            }
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("Usage: java DecompileJarClass <jar-path> <internal-class-name>");
            System.exit(1);
        }

        Path jarPath = Path.of(args[0]);
        String internalName = args[1];

        Loader loader = new ZipLoader(jarPath);
        StringBuilderPrinter printer = new StringBuilderPrinter();
        printer.setRealignmentLineNumber(true);
        printer.setUnicodeEscape(false);

        new ClassFileToJavaSourceDecompiler().decompile(loader, printer, internalName);
        System.out.print(printer.getStringBuffer().toString());
    }
}
