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

public class PatchInGameCivPuppetButton {
  private static final String TARGET_ENTRY = "aoc/kingdoms/lukasz/menusInGame/Civ/InGame_Civ.class";
  private static final String TARGET_OWNER = "aoc/kingdoms/lukasz/menusInGame/Civ/InGame_Civ";
  private static final String COMPARE_BUTTON_OWNER = "aoc/kingdoms/lukasz/menusInGame/Civ/InGame_Civ$101";
  private static final String PUPPET_BUTTON_OWNER = "aoc/kingdoms/lukasz/league/puppet/LeaguePuppetControlsButton";
  private static final String ANNEX_BUTTON_OWNER = "aoc/kingdoms/lukasz/league/puppet/LeagueVassalAnnexButton";
  private static final String SELL_BUTTON_OWNER = "aoc/kingdoms/lukasz/league/puppet/LeagueVassalSellButton";
  private static final String CANALS_BUTTON_OWNER = "aoc/kingdoms/lukasz/league/canals/LeagueStrategicCanalsButton";
  private static final String LEAGUE_OIL_ASSETS_OWNER = "aoc/kingdoms/lukasz/league/oil/LeagueOilAssets";
  private static final String IMAGES_OWNER = "aoc/kingdoms/lukasz/textures/Images";
  private static final String CFG_OWNER = "aoc/kingdoms/lukasz/jakowski/CFG";
  private static final String LIST_OWNER = "java/util/List";

  public static void main(String[] args) throws Exception {
    if (args.length != 2) {
      throw new IllegalArgumentException("Usage: PatchInGameCivPuppetButton <input-jar> <output-dir>");
    }

    Path inputJar = Paths.get(args[0]);
    Path outputDir = Paths.get(args[1]);
    Files.createDirectories(outputDir);
    patchInGameCiv(inputJar, outputDir.resolve("InGame_Civ.class"));
  }

  private static void patchInGameCiv(Path inputJar, Path outputClass) throws Exception {
    byte[] originalBytes = readEntry(inputJar, TARGET_ENTRY);
    ClassReader reader = new ClassReader(originalBytes);
    ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS) {
      @Override
      protected String getCommonSuperClass(String type1, String type2) {
        return "java/lang/Object";
      }
    };
    ClassVisitor visitor = new ClassVisitor(Opcodes.ASM8, writer) {
      @Override
      public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
        MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
        if (!"<init>".equals(name) || !"()V".equals(descriptor)) {
          return mv;
        }

        return new MethodVisitor(Opcodes.ASM8, mv) {
          private boolean sawCompareCtor = false;
          private boolean injected = false;

          @Override
          public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface) {
            super.visitMethodInsn(opcode, owner, name, descriptor, isInterface);

            if (!injected && opcode == Opcodes.INVOKESPECIAL && COMPARE_BUTTON_OWNER.equals(owner) && "<init>".equals(name)) {
              sawCompareCtor = true;
              return;
            }

            if (!injected && sawCompareCtor && opcode == Opcodes.INVOKEINTERFACE && LIST_OWNER.equals(owner) && "add".equals(name)) {
              injectPuppetButton();
              injected = true;
              sawCompareCtor = false;
            }
          }

          private void injectPuppetButton() {
            super.visitInsn(Opcodes.POP);
            injectButton(PUPPET_BUTTON_OWNER, "Puppet Kontrolleri", true, 0, true);
            injectButton(ANNEX_BUTTON_OWNER, "Vasal Ilhaki", false, 1, true);
            injectButton(SELL_BUTTON_OWNER, "Vasal Satma", false, 2, true);
            injectSecondRowButton(CANALS_BUTTON_OWNER, "Stratejik Kanallar", false);
          }

          private void injectButton(String owner, String text, boolean oilIcon, int offset, boolean popResult) {
            super.visitVarInsn(Opcodes.ALOAD, 23);
            super.visitTypeInsn(Opcodes.NEW, owner);
            super.visitInsn(Opcodes.DUP);
            super.visitLdcInsn(text);
            if (oilIcon) {
              super.visitMethodInsn(Opcodes.INVOKESTATIC, LEAGUE_OIL_ASSETS_OWNER, "getOilBarImage", "()I", false);
            } else if (offset == 1) {
              super.visitFieldInsn(Opcodes.GETSTATIC, IMAGES_OWNER, "vassal", "I");
            } else {
              super.visitFieldInsn(Opcodes.GETSTATIC, IMAGES_OWNER, "gold", "I");
            }
            emitShiftedX(offset);
            super.visitVarInsn(Opcodes.ILOAD, 9);
            super.visitVarInsn(Opcodes.ILOAD, 21);
            super.visitVarInsn(Opcodes.ILOAD, 22);
            super.visitMethodInsn(Opcodes.INVOKESPECIAL, owner, "<init>", "(Ljava/lang/String;IIIII)V", false);
            super.visitMethodInsn(Opcodes.INVOKEINTERFACE, LIST_OWNER, "add", "(Ljava/lang/Object;)Z", true);
            if (popResult) {
              super.visitInsn(Opcodes.POP);
            }
          }

          private void emitShiftedX(int offset) {
            super.visitVarInsn(Opcodes.ILOAD, 8);
            for (int i = 0; i < offset; i++) {
              super.visitVarInsn(Opcodes.ILOAD, 21);
              super.visitInsn(Opcodes.IADD);
              super.visitFieldInsn(Opcodes.GETSTATIC, CFG_OWNER, "PADDING", "I");
              super.visitInsn(Opcodes.IADD);
            }
          }

          private void injectSecondRowButton(String owner, String text, boolean oilIcon) {
            super.visitVarInsn(Opcodes.ALOAD, 23);
            super.visitTypeInsn(Opcodes.NEW, owner);
            super.visitInsn(Opcodes.DUP);
            super.visitLdcInsn(text);
            if (oilIcon) {
              super.visitMethodInsn(Opcodes.INVOKESTATIC, LEAGUE_OIL_ASSETS_OWNER, "getOilBarImage", "()I", false);
            } else {
              super.visitFieldInsn(Opcodes.GETSTATIC, IMAGES_OWNER, "diplomacy", "I");
            }
            super.visitVarInsn(Opcodes.ILOAD, 8);
            super.visitVarInsn(Opcodes.ILOAD, 9);
            super.visitVarInsn(Opcodes.ILOAD, 22);
            super.visitInsn(Opcodes.IADD);
            super.visitFieldInsn(Opcodes.GETSTATIC, CFG_OWNER, "PADDING", "I");
            super.visitInsn(Opcodes.IADD);
            super.visitVarInsn(Opcodes.ILOAD, 21);
            super.visitVarInsn(Opcodes.ILOAD, 22);
            super.visitMethodInsn(Opcodes.INVOKESPECIAL, owner, "<init>", "(Ljava/lang/String;IIIII)V", false);
            super.visitMethodInsn(Opcodes.INVOKEINTERFACE, LIST_OWNER, "add", "(Ljava/lang/Object;)Z", true);
          }
        };
      }
    };
    reader.accept(visitor, 0);
    Files.createDirectories(outputClass.getParent());
    Files.write(outputClass, writer.toByteArray());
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
