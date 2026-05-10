import java.io.IOException;
import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassModel;
import java.lang.classfile.ClassTransform;
import java.lang.classfile.CodeBuilder;
import java.lang.classfile.CodeElement;
import java.lang.classfile.CodeTransform;
import java.lang.classfile.Label;
import java.lang.classfile.MethodModel;
import java.lang.classfile.instruction.ReturnInstruction;
import java.lang.constant.ClassDesc;
import java.lang.constant.ConstantDescs;
import java.lang.constant.MethodTypeDesc;
import java.nio.file.Files;
import java.nio.file.Path;

public class PatchPeaceAllyVisualSync {
    private static final String PEACE_TREATY_CLASS = "aoc/kingdoms/lukasz/map/PeaceTreaty.class";
    private static final String PROVINCE_TOUCH_CLASS = "aoc/kingdoms/lukasz/map/province/ProvinceTouchExtraAction.class";
    private static final String PEACE_UI_28_CLASS = "aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$28.class";
    private static final String PEACE_UI_4_CLASS = "aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$4.class";
    private static final String PEACE_UI_5_CLASS = "aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$5.class";

    private static final ClassDesc CIV_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.civilization.Civilization");
    private static final ClassDesc GAME_CD = ClassDesc.of("aoc.kingdoms.lukasz.jakowski.Game");
    private static final ClassDesc MAP_MODES_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.map.MapModeManager");
    private static final ClassDesc PEACE_TREATY_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.PeaceTreaty");
    private static final ClassDesc PLAYER_CD = ClassDesc.of("aoc.kingdoms.lukasz.jakowski.Player.Player");
    private static final ClassDesc PROVINCE_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.province.Province");
    private static final ClassDesc PROVINCE_DRAW_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.province.ProvinceDraw");
    private static final MethodTypeDesc INT_CIV_METHOD = MethodTypeDesc.of(CIV_CD, ConstantDescs.CD_int);
    private static final MethodTypeDesc INT_PROVINCE_METHOD = MethodTypeDesc.of(PROVINCE_CD, ConstantDescs.CD_int);
    private static final MethodTypeDesc STRING_VOID_METHOD = MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_String);
    private static final MethodTypeDesc VOID_METHOD = MethodTypeDesc.ofDescriptor("()V");

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: PatchPeaceAllyVisualSync <classes-dir>");
            System.exit(1);
        }

        Path classesDir = Path.of(args[0]).toAbsolutePath().normalize();
        patchRefreshProvinceTakenFlags(classesDir.resolve(PEACE_TREATY_CLASS));
        patchFinalRefresh(classesDir.resolve(PEACE_TREATY_CLASS), PatchPeaceAllyVisualSync::isPeaceTreatyVisualTarget);
        patchFinalRefresh(classesDir.resolve(PROVINCE_TOUCH_CLASS), PatchPeaceAllyVisualSync::isActionPeaceView);
        patchFinalRefresh(classesDir.resolve(PEACE_UI_28_CLASS), PatchPeaceAllyVisualSync::isActionElement);
        patchFinalRefresh(classesDir.resolve(PEACE_UI_4_CLASS), PatchPeaceAllyVisualSync::isActionElement);
        patchFinalRefresh(classesDir.resolve(PEACE_UI_5_CLASS), PatchPeaceAllyVisualSync::isActionElement);
        System.out.println("Patched ally peace visual sync in " + classesDir);
    }

    private static void patchRefreshProvinceTakenFlags(Path classPath) throws IOException {
        byte[] bytes = Files.readAllBytes(classPath);
        ClassFile classFile = ClassFile.of();
        ClassModel model = classFile.parse(bytes);
        byte[] output = classFile.transformClass(
            model,
            ClassTransform.transformingMethodBodies(
                method -> "refreshProvinceTakenFlags".equals(method.methodName().stringValue())
                    && "()V".equals(method.methodType().stringValue()),
                new CodeTransform() {
                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        if (element instanceof ReturnInstruction) {
                            emitMarkAllDemandedProvinceOwnersAsSelectable(builder);
                        }
                        builder.with(element);
                    }
                }
            )
        );
        Files.write(classPath, output);
    }

    private static void patchFinalRefresh(Path classPath, java.util.function.Predicate<MethodModel> target) throws IOException {
        byte[] bytes = Files.readAllBytes(classPath);
        ClassFile classFile = ClassFile.of();
        ClassModel model = classFile.parse(bytes);
        byte[] output = classFile.transformClass(
            model,
            ClassTransform.transformingMethodBodies(
                target,
                new CodeTransform() {
                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        if (element instanceof ReturnInstruction) {
                            emitFinalPeaceRefresh(builder);
                        }
                        builder.with(element);
                    }
                }
            )
        );
        Files.write(classPath, output);
    }

    private static boolean isPeaceTreatyVisualTarget(MethodModel method) {
        String name = method.methodName().stringValue();
        String type = method.methodType().stringValue();
        return ("takeProvince".equals(name) && "(I)V".equals(type))
            || ("removeProvince".equals(name) && "(I)V".equals(type))
            || ("setDemandTargetCivID".equals(name) && "(I)V".equals(type))
            || ("setDemandRecipientCivID".equals(name) && "(I)V".equals(type))
            || ("loadDemandData".equals(name) && "(I)V".equals(type));
    }

    private static boolean isActionPeaceView(MethodModel method) {
        return "actionPeaceView".equals(method.methodName().stringValue())
            && "(IZ)V".equals(method.methodType().stringValue());
    }

    private static boolean isActionElement(MethodModel method) {
        return "actionElement".equals(method.methodName().stringValue())
            && "()V".equals(method.methodType().stringValue());
    }

    private static void emitMarkAllDemandedProvinceOwnersAsSelectable(CodeBuilder builder) {
        Label loop = builder.newLabel();
        Label end = builder.newLabel();
        builder.iconst_0();
        builder.istore(10);
        builder.labelBinding(loop);
        builder.iload(10);
        builder.aload(0);
        builder.getfield(PEACE_TREATY_CD, "lProvinces", ClassDesc.of("java.util.List"));
        builder.invokeinterface(ClassDesc.of("java.util.List"), "size", MethodTypeDesc.of(ConstantDescs.CD_int));
        builder.if_icmpge(end);

        builder.aload(0);
        builder.getfield(PEACE_TREATY_CD, "lProvinces", ClassDesc.of("java.util.List"));
        builder.iload(10);
        builder.invokeinterface(ClassDesc.of("java.util.List"), "get", MethodTypeDesc.of(ConstantDescs.CD_Object, ConstantDescs.CD_int));
        builder.checkcast(ClassDesc.of("java.lang.Integer"));
        builder.invokevirtual(ClassDesc.of("java.lang.Integer"), "intValue", MethodTypeDesc.of(ConstantDescs.CD_int));
        builder.invokestatic(GAME_CD, "getProvince", INT_PROVINCE_METHOD);
        builder.invokevirtual(PROVINCE_CD, "getCivID", MethodTypeDesc.of(ConstantDescs.CD_int));
        builder.invokestatic(GAME_CD, "getCiv", INT_CIV_METHOD);
        builder.iconst_1();
        builder.putfield(CIV_CD, "warView_ParticipatesInWar", ConstantDescs.CD_boolean);

        builder.aload(0);
        builder.getfield(PEACE_TREATY_CD, "lProvinces", ClassDesc.of("java.util.List"));
        builder.iload(10);
        builder.invokeinterface(ClassDesc.of("java.util.List"), "get", MethodTypeDesc.of(ConstantDescs.CD_Object, ConstantDescs.CD_int));
        builder.checkcast(ClassDesc.of("java.lang.Integer"));
        builder.invokevirtual(ClassDesc.of("java.lang.Integer"), "intValue", MethodTypeDesc.of(ConstantDescs.CD_int));
        builder.invokestatic(GAME_CD, "getProvince", INT_PROVINCE_METHOD);
        builder.invokevirtual(PROVINCE_CD, "getCivID", MethodTypeDesc.of(ConstantDescs.CD_int));
        builder.invokestatic(GAME_CD, "getCiv", INT_CIV_METHOD);
        builder.iconst_0();
        builder.putfield(CIV_CD, "warView_IsAggressor", ConstantDescs.CD_boolean);
        builder.iinc(10, 1);
        builder.goto_(loop);
        builder.labelBinding(end);
    }

    private static void emitFinalPeaceRefresh(CodeBuilder builder) {
        Label skip = builder.newLabel();
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.ifnull(skip);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.ifnull(skip);
        builder.getstatic(GAME_CD, "mapModes", MAP_MODES_CD);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.getfield(PEACE_TREATY_CD, "warKey", ConstantDescs.CD_String);
        builder.invokevirtual(MAP_MODES_CD, "updatePeaceView", STRING_VOID_METHOD);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.invokevirtual(PEACE_TREATY_CD, "refreshSelectableProvinces", VOID_METHOD);
        builder.invokestatic(PROVINCE_DRAW_CD, "updateDrawProvinces", VOID_METHOD);
        builder.invokestatic(PROVINCE_DRAW_CD, "updateDrawExtraDetails", VOID_METHOD);
        builder.labelBinding(skip);
    }
}
