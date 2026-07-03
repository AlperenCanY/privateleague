import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

public class PatchInGameCivOrganizationButton {
  private static final String ENTRY = "aoc/kingdoms/lukasz/menusInGame/Civ/InGame_Civ.class";
  private static final String LIST = "java/util/List";
  private static final String HOOK = "aoc/kingdoms/lukasz/league/organization/LeagueOrganizationButtons";

  public static void main(String[] args) throws Exception {
    if (args.length != 2) {
      throw new IllegalArgumentException("Usage: PatchInGameCivOrganizationButton <input-jar> <output-class>");
    }

    byte[] bytes;
    try (ZipFile zipFile = new ZipFile(args[0])) {
      ZipEntry entry = zipFile.getEntry(ENTRY);
      if (entry == null) {
        throw new IllegalStateException("Missing class entry: " + ENTRY);
      }
      try (InputStream in = zipFile.getInputStream(entry)) {
        bytes = in.readAllBytes();
      }
    }

    ClassReader reader = new ClassReader(bytes);
    ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS);
    ClassVisitor visitor = new ClassVisitor(Opcodes.ASM7, writer) {
      public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
        MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
        if (!"<init>".equals(name) || !"()V".equals(descriptor)) {
          return mv;
        }
        return new MethodVisitor(Opcodes.ASM7, mv) {
          private boolean sawDiplomacyActions = false;
          private boolean pendingTempButtonsSize = false;
          private boolean injected = false;

          public void visitLdcInsn(Object value) {
            if ("SellProvince".equals(value)) {
              sawDiplomacyActions = true;
            }
            super.visitLdcInsn(value);
          }

          public void visitVarInsn(int opcode, int var) {
            pendingTempButtonsSize = sawDiplomacyActions && !injected && opcode == Opcodes.ALOAD && var == 23;
            super.visitVarInsn(opcode, var);
          }

          public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface) {
            if (pendingTempButtonsSize
                && opcode == Opcodes.INVOKEINTERFACE
                && LIST.equals(owner)
                && "size".equals(name)
                && "()I".equals(descriptor)) {
              super.visitInsn(Opcodes.DUP);
              super.visitVarInsn(Opcodes.ILOAD, 21);
              super.visitVarInsn(Opcodes.ILOAD, 22);
              super.visitMethodInsn(Opcodes.INVOKESTATIC, HOOK, "inject", "(Ljava/util/List;II)V", false);
              injected = true;
            }
            pendingTempButtonsSize = false;
            super.visitMethodInsn(opcode, owner, name, descriptor, isInterface);
          }
        };
      }
    };
    reader.accept(visitor, 0);

    Path outputPath = Paths.get(args[1]);
    Files.createDirectories(outputPath.getParent());
    Files.write(outputPath, writer.toByteArray());
  }
}
