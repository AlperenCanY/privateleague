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

public class PatchInGameCivOwnOrganizationButton {
  private static final String TARGET_CLASS = "aoc/kingdoms/lukasz/menusInGame/Civ/InGame_Civ.class";
  private static final String HOOK_OWNER = "aoc/kingdoms/lukasz/league/organization/LeagueOrganizationButtons";

  public static void main(String[] args) throws Exception {
    if (args.length != 2) {
      throw new IllegalArgumentException("Usage: PatchInGameCivOwnOrganizationButton <base-jar> <output-class>");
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
    private boolean seenOwnImproveRelations;
    private boolean seenOwnDamageRelations;
    private boolean seenOwnRivals;
    private boolean seenOwnFormAlliance;
    private boolean seenSellProvince;
    private boolean injected;
    private boolean pendingListForSize;

    InjectVisitor(int api, MethodVisitor mv) {
      super(api, mv);
    }

    @Override
    public void visitLdcInsn(Object value) {
      if (value instanceof String) {
        String text = (String)value;
        if ("SellProvince".equals(text)) {
          this.seenSellProvince = true;
        }
        if (!this.seenSellProvince) {
          if ("ImproveRelations".equals(text)) {
            this.seenOwnImproveRelations = true;
          } else if (this.seenOwnImproveRelations && "DamageRelations".equals(text)) {
            this.seenOwnDamageRelations = true;
          } else if (this.seenOwnDamageRelations && "Rivals".equals(text)) {
            this.seenOwnRivals = true;
          } else if (this.seenOwnRivals && "FormAlliance".equals(text)) {
            this.seenOwnFormAlliance = true;
          }
        }
      }
      super.visitLdcInsn(value);
    }

    @Override
    public void visitVarInsn(int opcode, int var) {
      super.visitVarInsn(opcode, var);
      if (!this.injected && this.seenOwnFormAlliance && opcode == Opcodes.ALOAD && var == 23) {
        this.pendingListForSize = true;
      }
    }

    @Override
    public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface) {
      if (!this.injected && this.pendingListForSize && opcode == Opcodes.INVOKEINTERFACE && "java/util/List".equals(owner) && "size".equals(name) && "()I".equals(descriptor)) {
        super.visitInsn(Opcodes.DUP);
        super.visitVarInsn(Opcodes.ILOAD, 21);
        super.visitVarInsn(Opcodes.ILOAD, 22);
        super.visitMethodInsn(Opcodes.INVOKESTATIC, HOOK_OWNER, "inject", "(Ljava/util/List;II)V", false);
        this.injected = true;
      }
      this.pendingListForSize = false;
      super.visitMethodInsn(opcode, owner, name, descriptor, isInterface);
    }
  }
}