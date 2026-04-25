import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.ClassVisitor;
import jdk.internal.org.objectweb.asm.ClassWriter;
import jdk.internal.org.objectweb.asm.MethodVisitor;
import jdk.internal.org.objectweb.asm.Opcodes;

public class PatchMenuManager {
  private static final String OWNER = "aoc/kingdoms/lukasz/menu/MenuManager";
  private static final String MENU = "aoc/kingdoms/lukasz/menu/Menu";
  private static final String POPUP_CLASS = "aoc/kingdoms/lukasz/menusInGame/Diplomacy/InGame_SellProvince";
  private static final String LIST = "java/util/List";
  private static final String TARGET_ENTRY = "aoc/kingdoms/lukasz/menu/MenuManager.class";

  public static void main(String[] args) throws Exception {
    if (args.length != 2) {
      throw new IllegalArgumentException("Usage: PatchMenuManager <input-jar> <output-class>");
    }

    byte[] originalBytes;
    try (ZipFile zipFile = new ZipFile(args[0])) {
      ZipEntry entry = zipFile.getEntry(TARGET_ENTRY);
      if (entry == null) {
        throw new IllegalStateException("Missing class entry: " + TARGET_ENTRY);
      }

      try (InputStream in = zipFile.getInputStream(entry)) {
        originalBytes = in.readAllBytes();
      }
    }

    ClassReader reader = new ClassReader(originalBytes);
    ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS);
    ClassVisitor visitor =
        new ClassVisitor(Opcodes.ASM8, writer) {
          @Override
          public MethodVisitor visitMethod(
              int access, String name, String descriptor, String signature, String[] exceptions) {
            if ("rebuildInGame_SellProvince".equals(name) && "(I)V".equals(descriptor)) {
              MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
              mv.visitCode();

              mv.visitVarInsn(Opcodes.ALOAD, 0);
              mv.visitFieldInsn(Opcodes.GETFIELD, OWNER, "menus", "Ljava/util/List;");
              mv.visitVarInsn(Opcodes.ALOAD, 0);
              mv.visitFieldInsn(Opcodes.GETFIELD, OWNER, "IN_GAME", "I");
              mv.visitMethodInsn(Opcodes.INVOKEINTERFACE, LIST, "get", "(I)Ljava/lang/Object;", true);
              mv.visitTypeInsn(Opcodes.CHECKCAST, LIST);
              mv.visitVarInsn(Opcodes.ALOAD, 0);
              mv.visitFieldInsn(Opcodes.GETFIELD, OWNER, "IN_GAME_POP_UP", "I");
              mv.visitTypeInsn(Opcodes.NEW, POPUP_CLASS);
              mv.visitInsn(Opcodes.DUP);
              mv.visitVarInsn(Opcodes.ILOAD, 1);
              mv.visitMethodInsn(Opcodes.INVOKESPECIAL, POPUP_CLASS, "<init>", "(I)V", false);
              mv.visitMethodInsn(
                  Opcodes.INVOKEINTERFACE, LIST, "set", "(ILjava/lang/Object;)Ljava/lang/Object;", true);
              mv.visitInsn(Opcodes.POP);

              mv.visitVarInsn(Opcodes.ALOAD, 0);
              mv.visitFieldInsn(Opcodes.GETFIELD, OWNER, "menus", "Ljava/util/List;");
              mv.visitVarInsn(Opcodes.ALOAD, 0);
              mv.visitFieldInsn(Opcodes.GETFIELD, OWNER, "IN_GAME", "I");
              mv.visitMethodInsn(Opcodes.INVOKEINTERFACE, LIST, "get", "(I)Ljava/lang/Object;", true);
              mv.visitTypeInsn(Opcodes.CHECKCAST, LIST);
              mv.visitVarInsn(Opcodes.ALOAD, 0);
              mv.visitFieldInsn(Opcodes.GETFIELD, OWNER, "IN_GAME_POP_UP", "I");
              mv.visitMethodInsn(Opcodes.INVOKEINTERFACE, LIST, "get", "(I)Ljava/lang/Object;", true);
              mv.visitTypeInsn(Opcodes.CHECKCAST, MENU);
              mv.visitInsn(Opcodes.ICONST_1);
              mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, MENU, "setVisible", "(Z)V", false);

              mv.visitVarInsn(Opcodes.ALOAD, 0);
              mv.visitVarInsn(Opcodes.ALOAD, 0);
              mv.visitFieldInsn(Opcodes.GETFIELD, OWNER, "IN_GAME_POP_UP", "I");
              mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, OWNER, "setOrderOfMenu", "(I)V", false);

              mv.visitIntInsn(Opcodes.BIPUSH, 41);
              mv.visitFieldInsn(Opcodes.PUTSTATIC, OWNER, "IN_GAME_POP_UP_MENU_ID", "I");
              mv.visitInsn(Opcodes.RETURN);
              mv.visitMaxs(0, 0);
              mv.visitEnd();
              return null;
            }

            return super.visitMethod(access, name, descriptor, signature, exceptions);
          }
        };

    reader.accept(visitor, 0);

    Path outputPath = Paths.get(args[1]);
    Files.createDirectories(outputPath.getParent());
    Files.write(outputPath, writer.toByteArray());
  }
}
