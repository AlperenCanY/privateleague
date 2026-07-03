import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.ClassVisitor;
import jdk.internal.org.objectweb.asm.ClassWriter;
import jdk.internal.org.objectweb.asm.MethodVisitor;
import jdk.internal.org.objectweb.asm.Opcodes;

public class PatchInGameCivEmbargoRows {
  private static final String TARGET_CLASS = "aoc/kingdoms/lukasz/menusInGame/Civ/InGame_Civ.class";
  private static final String TARGET_OWNER = "aoc/kingdoms/lukasz/menusInGame/Civ/InGame_Civ";
  private static final String HOOK_OWNER = "aoc/kingdoms/lukasz/league/diplomacy/LeagueEmbargoDiplomacyRows";

  public static void main(String[] args) throws Exception {
    if (args.length != 2) {
      throw new IllegalArgumentException("Usage: PatchInGameCivEmbargoRows <base-jar> <output-class>");
    }
    byte[] input = readEntry(Path.of(args[0]), TARGET_CLASS);
    ClassReader reader = new ClassReader(input);
    ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS);
    reader.accept(new ClassVisitor(Opcodes.ASM9, writer) {
      @Override
      public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
        MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
        if ("<init>".equals(name) && "()V".equals(descriptor)) {
          return new InjectVisitor(api, mv);
        }
        return mv;
      }
    }, 0);
    Path output = Path.of(args[1]);
    if (output.getParent() != null) {
      Files.createDirectories(output.getParent());
    }
    Files.write(output, writer.toByteArray());
  }

  private static byte[] readEntry(Path jar, String entryName) throws IOException {
    try (ZipFile zip = new ZipFile(jar.toFile())) {
      ZipEntry entry = zip.getEntry(entryName);
      if (entry == null) {
        throw new IOException("Missing entry: " + entryName);
      }
      return zip.getInputStream(entry).readAllBytes();
    }
  }

  private static final class InjectVisitor extends MethodVisitor {
    private boolean seenAllianceRow;
    private boolean injected;

    InjectVisitor(int api, MethodVisitor mv) {
      super(api, mv);
    }

    @Override
    public void visitLdcInsn(Object value) {
      if (value instanceof String && "Alliance".equals(value)) {
        this.seenAllianceRow = true;
      }
      super.visitLdcInsn(value);
    }

    @Override
    public void visitFieldInsn(int opcode, String owner, String name, String descriptor) {
      if (!this.injected && this.seenAllianceRow && opcode == Opcodes.GETSTATIC && TARGET_OWNER.equals(owner) && "iActiveCivID".equals(name)) {
        super.visitVarInsn(Opcodes.ALOAD, 1);
        super.visitFieldInsn(Opcodes.GETSTATIC, TARGET_OWNER, "iActiveCivID", "I");
        super.visitVarInsn(Opcodes.ILOAD, 2);
        super.visitVarInsn(Opcodes.ILOAD, 9);
        super.visitVarInsn(Opcodes.ILOAD, 16);
        super.visitVarInsn(Opcodes.ILOAD, 17);
        super.visitVarInsn(Opcodes.ILOAD, 18);
        super.visitVarInsn(Opcodes.ILOAD, 4);
        super.visitMethodInsn(Opcodes.INVOKESTATIC, HOOK_OWNER, "inject", "(Ljava/util/List;IIIIIII)I", false);
        super.visitVarInsn(Opcodes.ISTORE, 9);
        this.injected = true;
      }
      super.visitFieldInsn(opcode, owner, name, descriptor);
    }
  }
}