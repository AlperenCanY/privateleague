import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.ClassVisitor;
import jdk.internal.org.objectweb.asm.ClassWriter;
import jdk.internal.org.objectweb.asm.MethodVisitor;
import jdk.internal.org.objectweb.asm.Opcodes;

public class PatchPeaceUIRefresh {
    private static final String CLASS_28 = "/aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$28.class";
    private static final String CLASS_4 = "/aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$4.class";
    private static final String CLASS_5 = "/aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$5.class";

    private static final String PROVINCE_DRAW = "aoc/kingdoms/lukasz/map/province/ProvinceDraw";
    private static final String GAME = "aoc/kingdoms/lukasz/jakowski/Game";
    private static final String MAP_BG = "aoc/kingdoms/lukasz/map/map/MapBG";

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: PatchPeaceUIRefresh <jar>");
            System.exit(1);
        }

        Path jarPath = Path.of(args[0]).toAbsolutePath().normalize();
        try (var zipFs = FileSystems.newFileSystem(jarPath, Map.of())) {
            patchClassInJar(zipFs.getPath(CLASS_28), "actionElement", "()V");
            patchClassInJar(zipFs.getPath(CLASS_4), "actionElement", "()V");
            patchClassInJar(zipFs.getPath(CLASS_5), "actionElement", "()V");
        }

        System.out.println("Patched peace UI refresh hooks in " + jarPath.getFileName());
    }

    private static void patchClassInJar(Path classPath, String methodName, String descriptor) throws IOException {
        byte[] inputBytes = Files.readAllBytes(classPath);
        byte[] outputBytes = patchClass(inputBytes, methodName, descriptor);
        Files.write(classPath, outputBytes);
    }

    private static byte[] patchClass(byte[] inputBytes, String methodName, String descriptor) {
        ClassReader reader = new ClassReader(inputBytes);
        ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);

        ClassVisitor visitor = new ClassVisitor(Opcodes.ASM8, writer) {
            @Override
            public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions) {
                MethodVisitor mv = super.visitMethod(access, name, desc, signature, exceptions);
                if (methodName.equals(name) && descriptor.equals(desc)) {
                    return new MethodVisitor(Opcodes.ASM8, mv) {
                        @Override
                        public void visitInsn(int opcode) {
                            if (opcode == Opcodes.RETURN) {
                                emitRefresh(mv);
                            }
                            super.visitInsn(opcode);
                        }
                    };
                }
                return mv;
            }
        };

        reader.accept(visitor, 0);
        return writer.toByteArray();
    }

    private static void emitRefresh(MethodVisitor mv) {
        mv.visitMethodInsn(Opcodes.INVOKESTATIC, PROVINCE_DRAW, "updateDrawProvinces", "()V", false);
        mv.visitFieldInsn(Opcodes.GETSTATIC, GAME, "mapBG", "Laoc/kingdoms/lukasz/map/map/MapBG;");
        var skip = new jdk.internal.org.objectweb.asm.Label();
        mv.visitJumpInsn(Opcodes.IFNULL, skip);
        mv.visitFieldInsn(Opcodes.GETSTATIC, GAME, "mapBG", "Laoc/kingdoms/lukasz/map/map/MapBG;");
        mv.visitInsn(Opcodes.ICONST_1);
        mv.visitFieldInsn(Opcodes.PUTFIELD, MAP_BG, "requestToDisposeMinimap", "Z");
        mv.visitFieldInsn(Opcodes.GETSTATIC, GAME, "mapBG", "Laoc/kingdoms/lukasz/map/map/MapBG;");
        mv.visitMethodInsn(Opcodes.INVOKEVIRTUAL, MAP_BG, "updateActiveMapBGShader", "()V", false);
        mv.visitLabel(skip);
    }
}
