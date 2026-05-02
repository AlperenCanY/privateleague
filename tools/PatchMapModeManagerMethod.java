import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

public class PatchMapModeManagerMethod {
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.err.println("Usage: PatchMapModeManagerMethod <input-class> <output-class>");
            System.exit(1);
        }

        byte[] inputBytes = Files.readAllBytes(Path.of(args[0]));
        ClassReader reader = new ClassReader(inputBytes);
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);

        ClassVisitor visitor = new ClassVisitor(Opcodes.ASM7, writer) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String[] exceptions) {
                MethodVisitor mv = super.visitMethod(access, name, descriptor, signature, exceptions);
                if ("updatePeaceView".equals(name) && "(Ljava/lang/String;)V".equals(descriptor)) {
                    return new MethodVisitor(Opcodes.ASM7, mv) {
                        @Override
                        public void visitCode() {}

                        @Override
                        public void visitEnd() {
                            mv.visitCode();
                            mv.visitVarInsn(Opcodes.ALOAD, 1);
                            mv.visitMethodInsn(
                                Opcodes.INVOKESTATIC,
                                "aoc/kingdoms/lukasz/map/map/PeaceViewHelper",
                                "updatePeaceView",
                                "(Ljava/lang/String;)V",
                                false
                            );
                            mv.visitInsn(Opcodes.RETURN);
                            mv.visitMaxs(1, 2);
                            mv.visitEnd();
                        }

                        @Override public void visitInsn(int opcode) {}
                        @Override public void visitVarInsn(int opcode, int var) {}
                        @Override public void visitFieldInsn(int opcode, String owner, String name, String descriptor) {}
                        @Override public void visitMethodInsn(int opcode, String owner, String name, String descriptor, boolean isInterface) {}
                        @Override public void visitJumpInsn(int opcode, Label label) {}
                        @Override public void visitLabel(Label label) {}
                        @Override public void visitLdcInsn(Object value) {}
                        @Override public void visitIntInsn(int opcode, int operand) {}
                        @Override public void visitTypeInsn(int opcode, String type) {}
                        @Override public void visitIincInsn(int var, int increment) {}
                        @Override public void visitTableSwitchInsn(int min, int max, Label dflt, Label... labels) {}
                        @Override public void visitLookupSwitchInsn(Label dflt, int[] keys, Label[] labels) {}
                        @Override public void visitMultiANewArrayInsn(String descriptor, int numDimensions) {}
                        @Override public void visitTryCatchBlock(Label start, Label end, Label handler, String type) {}
                        @Override public void visitLineNumber(int line, Label start) {}
                        @Override public void visitFrame(int type, int numLocal, Object[] local, int numStack, Object[] stack) {}
                        @Override public void visitMaxs(int maxStack, int maxLocals) {}
                    };
                }
                return mv;
            }
        };

        reader.accept(visitor, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        Path outputPath = Path.of(args[1]);
        Files.createDirectories(outputPath.getParent());
        Files.write(outputPath, writer.toByteArray());
    }
}
