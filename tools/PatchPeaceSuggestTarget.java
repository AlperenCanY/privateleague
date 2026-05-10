import java.io.IOException;
import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassModel;
import java.lang.classfile.ClassTransform;
import java.lang.classfile.CodeBuilder;
import java.lang.classfile.CodeElement;
import java.lang.classfile.CodeTransform;
import java.lang.classfile.Label;
import java.lang.classfile.MethodModel;
import java.lang.classfile.instruction.FieldInstruction;
import java.lang.classfile.instruction.InvokeInstruction;
import java.lang.constant.ClassDesc;
import java.lang.constant.ConstantDescs;
import java.lang.constant.MethodTypeDesc;
import java.nio.file.Files;
import java.nio.file.Path;

public class PatchPeaceSuggestTarget {
    private static final String PEACE_UI_CLASS = "/aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace.class";
    private static final String PEACE_SUGGEST_CLASS = "/aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$28.class";

    private static final ClassDesc GAME_CD = ClassDesc.of("aoc.kingdoms.lukasz.jakowski.Game");
    private static final ClassDesc PLAYER_CD = ClassDesc.of("aoc.kingdoms.lukasz.jakowski.Player.Player");
    private static final ClassDesc PEACE_TREATY_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.PeaceTreaty");
    private static final ClassDesc INGAME_PEACE_CD = ClassDesc.of("aoc.kingdoms.lukasz.menusInGame.Peace.InGame_Peace");
    private static final MethodTypeDesc INT_VOID_METHOD = MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_int);

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: PatchPeaceSuggestTarget <classes-dir>");
            System.exit(1);
        }

        Path classesDir = Path.of(args[0]).toAbsolutePath().normalize();
        patchConstructorTarget(classesDir.resolve(PEACE_UI_CLASS.substring(1)));
        patchSuggestButton(classesDir.resolve(PEACE_SUGGEST_CLASS.substring(1)));

        System.out.println("Patched peace suggest and target selection in " + classesDir);
    }

    private static void patchConstructorTarget(Path classPath) throws IOException {
        byte[] bytes = Files.readAllBytes(classPath);
        ClassFile classFile = ClassFile.of();
        ClassModel model = classFile.parse(bytes);
        byte[] output = classFile.transformClass(
            model,
            ClassTransform.transformingMethodBodies(
                method -> "<init>".equals(method.methodName().stringValue())
                    && "()V".equals(method.methodType().stringValue()),
                new CodeTransform() {
                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        builder.with(element);
                        if (element instanceof FieldInstruction field
                            && "iCivID".equals(field.name().stringValue())
                            && "I".equals(field.type().stringValue())) {
                            emitRestoreSelectedTarget(builder);
                        }
                    }
                }
            )
        );
        Files.write(classPath, output);
    }

    private static void patchSuggestButton(Path classPath) throws IOException {
        byte[] bytes = Files.readAllBytes(classPath);
        ClassFile classFile = ClassFile.of();
        ClassModel model = classFile.parse(bytes);
        byte[] output = classFile.transformClass(
            model,
            ClassTransform.transformingMethodBodies(
                PatchPeaceSuggestTarget::isActionElement,
                new CodeTransform() {
                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        if (element instanceof InvokeInstruction invoke
                            && "addProvince".equals(invoke.name().stringValue())) {
                            builder.invokevirtual(PEACE_TREATY_CD, "takeProvince", INT_VOID_METHOD);
                            builder.iconst_1();
                            return;
                        }
                        builder.with(element);
                    }
                }
            )
        );
        Files.write(classPath, output);
    }

    private static boolean isActionElement(MethodModel method) {
        return "actionElement".equals(method.methodName().stringValue())
            && "()V".equals(method.methodType().stringValue());
    }

    private static void emitRestoreSelectedTarget(CodeBuilder builder) {
        Label skip = builder.newLabel();
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.ifnull(skip);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.ifnull(skip);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.getfield(PEACE_TREATY_CD, "currentDemandTargetCivID", ConstantDescs.CD_int);
        builder.ifle(skip);
        builder.aload(0);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.getfield(PEACE_TREATY_CD, "currentDemandTargetCivID", ConstantDescs.CD_int);
        builder.putfield(INGAME_PEACE_CD, "iCivID", ConstantDescs.CD_int);
        builder.labelBinding(skip);
    }
}
