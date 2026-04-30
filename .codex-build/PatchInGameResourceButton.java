import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.ClassVisitor;
import jdk.internal.org.objectweb.asm.ClassWriter;
import jdk.internal.org.objectweb.asm.Label;
import jdk.internal.org.objectweb.asm.MethodVisitor;
import jdk.internal.org.objectweb.asm.Opcodes;

public class PatchInGameResourceButton {
  private static final String INGAME_OWNER = "aoc/kingdoms/lukasz/menusInGame/InGame";
  private static final String RESOURCE_BUTTON_OWNER =
      "aoc/kingdoms/lukasz/menu_element/textStatic/TextTop_ResourceMarket";
  private static final String RESOURCE_ASSETS_OWNER =
      "aoc/kingdoms/lukasz/league/resources/LeagueResourceMarketAssets";
  private static final String CFG_OWNER = "aoc/kingdoms/lukasz/jakowski/CFG";
  private static final String LIST_OWNER = "java/util/List";
  private static final String INGAME_ENTRY = "aoc/kingdoms/lukasz/menusInGame/InGame.class";

  public static void main(String[] args) throws Exception {
    if (args.length != 2) {
      throw new IllegalArgumentException(
          "Usage: PatchInGameResourceButton <input-jar> <output-dir>");
    }

    Path outputDir = Paths.get(args[1]);
    Files.createDirectories(outputDir);

    patchInGame(Paths.get(args[0]), outputDir.resolve("InGame.class"));

    Map<String, int[]> indexMap = new LinkedHashMap<>();
    indexMap.put("aoc/kingdoms/lukasz/menusInGame/InGame$3", new int[] {2});
    indexMap.put("aoc/kingdoms/lukasz/menusInGame/InGame$4", new int[] {3});
    indexMap.put("aoc/kingdoms/lukasz/menusInGame/InGame$5", new int[] {4});
    indexMap.put("aoc/kingdoms/lukasz/menusInGame/InGame$6", new int[] {5});
    indexMap.put("aoc/kingdoms/lukasz/menusInGame/InGame$7", new int[] {6});
    indexMap.put("aoc/kingdoms/lukasz/menusInGame/InGame$8", new int[] {7});
    indexMap.put("aoc/kingdoms/lukasz/menusInGame/InGame$9", new int[] {8, 7});

    for (Map.Entry<String, int[]> entry : indexMap.entrySet()) {
      patchGetPosX(
          Paths.get(args[0]),
          entry.getKey(),
          entry.getValue(),
          outputDir.resolve(entry.getKey().substring(entry.getKey().lastIndexOf('/') + 1) + ".class"));
    }
  }

  private static void patchInGame(Path inputJar, Path outputClass) throws Exception {
    byte[] originalBytes = readEntry(inputJar, INGAME_ENTRY);
    ClassReader reader = new ClassReader(originalBytes);
    ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
    ClassVisitor visitor =
        new ClassVisitor(Opcodes.ASM8, writer) {
          @Override
          public MethodVisitor visitMethod(
              int access, String name, String descriptor, String signature, String[] exceptions) {
            MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
            if (!"<init>".equals(name) || !"()V".equals(descriptor)) {
              return mv;
            }

            return new MethodVisitor(Opcodes.ASM8, mv) {
              private boolean injected = false;

              @Override
              public void visitTypeInsn(int opcode, String type) {
                if (!injected
                    && opcode == Opcodes.NEW
                    && "aoc/kingdoms/lukasz/menusInGame/InGame$3".equals(type)) {
                  injectResourceButton();
                  injected = true;
                }
                super.visitTypeInsn(opcode, type);
              }

              private void injectResourceButton() {
                super.visitVarInsn(Opcodes.ALOAD, 1);
                super.visitTypeInsn(Opcodes.NEW, RESOURCE_BUTTON_OWNER);
                super.visitInsn(Opcodes.DUP);
                super.visitMethodInsn(
                    Opcodes.INVOKESTATIC,
                    RESOURCE_ASSETS_OWNER,
                    "getMarketButtonImage",
                    "()I",
                    false);
                super.visitLdcInsn("");
                super.visitLdcInsn("");
                super.visitVarInsn(Opcodes.ILOAD, 3);
                super.visitFieldInsn(Opcodes.GETSTATIC, CFG_OWNER, "PADDING", "I");
                super.visitMethodInsn(
                    Opcodes.INVOKESPECIAL,
                    RESOURCE_BUTTON_OWNER,
                    "<init>",
                    "(ILjava/lang/String;Ljava/lang/String;II)V",
                    false);
                super.visitMethodInsn(
                    Opcodes.INVOKEINTERFACE, LIST_OWNER, "add", "(Ljava/lang/Object;)Z", true);
                super.visitInsn(Opcodes.POP);
              }
            };
          }
        };
    reader.accept(visitor, 0);
    Files.createDirectories(outputClass.getParent());
    Files.write(outputClass, writer.toByteArray());
  }

  private static void patchGetPosX(Path inputJar, String internalName, int[] indexes, Path outputClass)
      throws Exception {
    String entryName = internalName + ".class";
    byte[] originalBytes = readEntry(inputJar, entryName);
    ClassReader reader = new ClassReader(originalBytes);
    ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
    ClassVisitor visitor =
        new ClassVisitor(Opcodes.ASM8, writer) {
          @Override
          public MethodVisitor visitMethod(
              int access, String name, String descriptor, String signature, String[] exceptions) {
            if ("getPosX".equals(name) && "()I".equals(descriptor)) {
              MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
              mv.visitCode();
              if (indexes.length == 1) {
                emitGetPosX(mv, internalName, indexes[0]);
              } else {
                emitGetPosXNuke(mv, internalName, indexes[0], indexes[1]);
              }
              mv.visitMaxs(0, 0);
              mv.visitEnd();
              return null;
            }
            return super.visitMethod(access, name, descriptor, signature, exceptions);
          }
        };
    reader.accept(visitor, 0);
    Files.createDirectories(outputClass.getParent());
    Files.write(outputClass, writer.toByteArray());
  }

  private static void emitGetPosX(MethodVisitor mv, String owner, int prevIndex) {
    mv.visitVarInsn(Opcodes.ALOAD, 0);
    mv.visitFieldInsn(Opcodes.GETFIELD, owner, "this$0", "L" + INGAME_OWNER + ";");
    pushInt(mv, prevIndex);
    mv.visitMethodInsn(
        Opcodes.INVOKEVIRTUAL,
        INGAME_OWNER,
        "getMenuElement",
        "(I)Laoc/kingdoms/lukasz/menu_element/MenuElement;",
        false);
    mv.visitMethodInsn(
        Opcodes.INVOKEVIRTUAL,
        "aoc/kingdoms/lukasz/menu_element/MenuElement",
        "getPosX",
        "()I",
        false);
    mv.visitVarInsn(Opcodes.ALOAD, 0);
    mv.visitFieldInsn(Opcodes.GETFIELD, owner, "this$0", "L" + INGAME_OWNER + ";");
    pushInt(mv, prevIndex);
    mv.visitMethodInsn(
        Opcodes.INVOKEVIRTUAL,
        INGAME_OWNER,
        "getMenuElement",
        "(I)Laoc/kingdoms/lukasz/menu_element/MenuElement;",
        false);
    mv.visitMethodInsn(
        Opcodes.INVOKEVIRTUAL,
        "aoc/kingdoms/lukasz/menu_element/MenuElement",
        "getWidth",
        "()I",
        false);
    mv.visitInsn(Opcodes.IADD);
    mv.visitVarInsn(Opcodes.ALOAD, 0);
    mv.visitFieldInsn(Opcodes.GETFIELD, owner, "this$0", "L" + INGAME_OWNER + ";");
    mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, INGAME_OWNER, "getStatsPadding", "()I", false);
    mv.visitInsn(Opcodes.IADD);
    mv.visitInsn(Opcodes.IRETURN);
  }

  private static void emitGetPosXNuke(MethodVisitor mv, String owner, int visiblePrev, int hiddenPrev) {
    mv.visitVarInsn(Opcodes.ALOAD, 0);
    mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, owner, "getVisible", "()Z", false);
    Label elseLabel = new Label();
    Label endLabel = new Label();
    mv.visitJumpInsn(Opcodes.IFEQ, elseLabel);
    emitGetPosXBody(mv, owner, visiblePrev);
    mv.visitJumpInsn(Opcodes.GOTO, endLabel);
    mv.visitLabel(elseLabel);
    emitGetPosXBody(mv, owner, hiddenPrev);
    mv.visitLabel(endLabel);
    mv.visitInsn(Opcodes.IRETURN);
  }

  private static void emitGetPosXBody(MethodVisitor mv, String owner, int prevIndex) {
    mv.visitVarInsn(Opcodes.ALOAD, 0);
    mv.visitFieldInsn(Opcodes.GETFIELD, owner, "this$0", "L" + INGAME_OWNER + ";");
    pushInt(mv, prevIndex);
    mv.visitMethodInsn(
        Opcodes.INVOKEVIRTUAL,
        INGAME_OWNER,
        "getMenuElement",
        "(I)Laoc/kingdoms/lukasz/menu_element/MenuElement;",
        false);
    mv.visitMethodInsn(
        Opcodes.INVOKEVIRTUAL,
        "aoc/kingdoms/lukasz/menu_element/MenuElement",
        "getPosX",
        "()I",
        false);
    mv.visitVarInsn(Opcodes.ALOAD, 0);
    mv.visitFieldInsn(Opcodes.GETFIELD, owner, "this$0", "L" + INGAME_OWNER + ";");
    pushInt(mv, prevIndex);
    mv.visitMethodInsn(
        Opcodes.INVOKEVIRTUAL,
        INGAME_OWNER,
        "getMenuElement",
        "(I)Laoc/kingdoms/lukasz/menu_element/MenuElement;",
        false);
    mv.visitMethodInsn(
        Opcodes.INVOKEVIRTUAL,
        "aoc/kingdoms/lukasz/menu_element/MenuElement",
        "getWidth",
        "()I",
        false);
    mv.visitInsn(Opcodes.IADD);
    mv.visitVarInsn(Opcodes.ALOAD, 0);
    mv.visitFieldInsn(Opcodes.GETFIELD, owner, "this$0", "L" + INGAME_OWNER + ";");
    mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, INGAME_OWNER, "getStatsPadding", "()I", false);
    mv.visitInsn(Opcodes.IADD);
  }

  private static void pushInt(MethodVisitor mv, int value) {
    if (value == -1) {
      mv.visitInsn(Opcodes.ICONST_M1);
    } else if (value >= 0 && value <= 5) {
      mv.visitInsn(Opcodes.ICONST_0 + value);
    } else if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE) {
      mv.visitIntInsn(Opcodes.BIPUSH, value);
    } else if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE) {
      mv.visitIntInsn(Opcodes.SIPUSH, value);
    } else {
      mv.visitLdcInsn(Integer.valueOf(value));
    }
  }

  private static byte[] readEntry(Path inputJar, String entryName) throws Exception {
    try (ZipFile zipFile = new ZipFile(inputJar.toFile())) {
      ZipEntry entry = zipFile.getEntry(entryName);
      if (entry == null) {
        throw new IllegalStateException("Missing class entry: " + entryName);
      }
      try (InputStream in = zipFile.getInputStream(entry)) {
        return in.readAllBytes();
      }
    }
  }
}
