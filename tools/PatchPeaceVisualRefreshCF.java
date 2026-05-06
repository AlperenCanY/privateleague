import java.io.IOException;
import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassModel;
import java.lang.classfile.ClassTransform;
import java.lang.classfile.CodeBuilder;
import java.lang.classfile.CodeElement;
import java.lang.classfile.CodeTransform;
import java.lang.classfile.Label;
import java.lang.classfile.MethodModel;
import java.lang.classfile.Opcode;
import java.lang.classfile.instruction.ReturnInstruction;
import java.lang.constant.ClassDesc;
import java.lang.constant.ConstantDescs;
import java.lang.constant.MethodTypeDesc;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class PatchPeaceVisualRefreshCF {
    private static final String PEACE_TREATY_CLASS = "/aoc/kingdoms/lukasz/map/PeaceTreaty.class";
    private static final String PEACE_UI_28_CLASS = "/aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$28.class";
    private static final String PEACE_UI_4_CLASS = "/aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$4.class";
    private static final String PEACE_UI_5_CLASS = "/aoc/kingdoms/lukasz/menusInGame/Peace/InGame_Peace$5.class";
    private static final String PROVINCE_TOUCH_EXTRA_ACTION_CLASS = "/aoc/kingdoms/lukasz/map/province/ProvinceTouchExtraAction.class";

    private static final ClassDesc GAME_CD = ClassDesc.of("aoc.kingdoms.lukasz.jakowski.Game");
    private static final ClassDesc INGAME_CD = ClassDesc.of("aoc.kingdoms.lukasz.menusInGame.InGame");
    private static final ClassDesc MAP_BG_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.map.MapBG");
    private static final ClassDesc MAP_MODES_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.map.MapModeManager");
    private static final ClassDesc MENU_MANAGER_CD = ClassDesc.of("aoc.kingdoms.lukasz.menu.MenuManager");
    private static final ClassDesc PLAYER_CD = ClassDesc.of("aoc.kingdoms.lukasz.jakowski.Player.Player");
    private static final ClassDesc PEACE_TREATY_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.PeaceTreaty");
    private static final ClassDesc PROVINCE_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.province.Province");
    private static final ClassDesc PROVINCE_DRAW_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.province.ProvinceDraw");
    private static final ClassDesc PROVINCE_TOUCH_EXTRA_ACTION_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction");
    private static final MethodTypeDesc BOOL_INT_VOID_METHOD = MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_int, ConstantDescs.CD_boolean);
    private static final MethodTypeDesc STRING_VOID_METHOD = MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_String);
    private static final MethodTypeDesc VOID_METHOD = MethodTypeDesc.ofDescriptor("()V");
    private static final MethodTypeDesc INT_VOID_METHOD = MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_int);

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: PatchPeaceVisualRefreshCF <jar>");
            System.exit(1);
        }

        Path jarPath = Path.of(args[0]).toAbsolutePath().normalize();
        try (var zipFs = FileSystems.newFileSystem(jarPath, Map.of())) {
            patchPeaceTreaty(zipFs.getPath(PEACE_TREATY_CLASS));
            patchActionElement(zipFs.getPath(PEACE_UI_28_CLASS));
            patchActionElement(zipFs.getPath(PEACE_UI_4_CLASS));
            patchActionElement(zipFs.getPath(PEACE_UI_5_CLASS));
            patchProvinceTouchExtraAction(zipFs.getPath(PROVINCE_TOUCH_EXTRA_ACTION_CLASS));
        }

        System.out.println("Patched peace visual refresh hooks in " + jarPath.getFileName());
    }

    private static void patchPeaceTreaty(Path classPath) throws IOException {
        byte[] bytes = Files.readAllBytes(classPath);
        ClassFile classFile = ClassFile.of();
        ClassModel model = classFile.parse(bytes);

        byte[] provinceOutput = classFile.transformClass(
            model,
            ClassTransform.transformingMethodBodies(
                PatchPeaceVisualRefreshCF::isPeaceTreatyProvinceTarget,
                new CodeTransform() {
                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        if (element instanceof ReturnInstruction) {
                            emitProvincePeaceColorSync(builder);
                            emitSyncAndRefresh(builder);
                        }
                        builder.with(element);
                    }
                }
            )
        );

        ClassModel provinceModel = classFile.parse(provinceOutput);
        byte[] output = classFile.transformClass(
            provinceModel,
            ClassTransform.transformingMethodBodies(
                PatchPeaceVisualRefreshCF::isPeaceTreatyRefreshOnlyTarget,
                new CodeTransform() {
                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        if (element instanceof ReturnInstruction) {
                            emitSyncAndRefresh(builder);
                        }
                        builder.with(element);
                    }
                }
            )
        );
        Files.write(classPath, output);
    }

    private static void patchActionElement(Path classPath) throws IOException {
        byte[] bytes = Files.readAllBytes(classPath);
        ClassFile classFile = ClassFile.of();
        ClassModel model = classFile.parse(bytes);
        byte[] output = classFile.transformClass(
            model,
            ClassTransform.transformingMethodBodies(
                method -> "actionElement".equals(method.methodName().stringValue())
                    && "()V".equals(method.methodType().stringValue()),
                new CodeTransform() {
                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        if (element instanceof ReturnInstruction) {
                            emitSyncAndRefresh(builder);
                        }
                        builder.with(element);
                    }
                }
            )
        );
        Files.write(classPath, output);
    }

    private static void patchProvinceTouchExtraAction(Path classPath) throws IOException {
        byte[] bytes = Files.readAllBytes(classPath);
        ClassFile classFile = ClassFile.of();
        ClassModel model = classFile.parse(bytes);
        byte[] output = classFile.transformClass(
            model,
            ClassTransform.transformingMethodBodies(
                method -> "actionPeaceView".equals(method.methodName().stringValue())
                    && "(IZ)V".equals(method.methodType().stringValue()),
                new CodeTransform() {
                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        if (element instanceof ReturnInstruction) {
                            emitSyncAndRefresh(builder);
                        }
                        builder.with(element);
                    }
                }
            )
        );
        Files.write(classPath, output);
    }

    private static boolean isPeaceTreatyProvinceTarget(MethodModel method) {
        String name = method.methodName().stringValue();
        String type = method.methodType().stringValue();
        return ("takeProvince".equals(name) && "(I)V".equals(type))
            || ("removeProvince".equals(name) && "(I)V".equals(type));
    }

    private static boolean isPeaceTreatyRefreshOnlyTarget(MethodModel method) {
        String name = method.methodName().stringValue();
        String type = method.methodType().stringValue();
        return ("resetProvinces".equals(name) && "()V".equals(type))
            || ("loadDemandData".equals(name) && "(I)V".equals(type))
            || ("setDemandTargetCivID".equals(name) && "(I)V".equals(type))
            || ("setDemandRecipientCivID".equals(name) && "(I)V".equals(type));
    }

    private static void emitProvincePeaceColorSync(CodeBuilder builder) {
        Label skip = builder.newLabel();
        Label ownerColor = builder.newLabel();

        builder.aload(0);
        builder.iload(1);
        builder.invokevirtual(PEACE_TREATY_CD, "isProvinceTaken", MethodTypeDesc.of(ConstantDescs.CD_boolean, ConstantDescs.CD_int));
        builder.ifeq(ownerColor);

        builder.getstatic(GAME_CD, "lProvinces", ClassDesc.of("java.util.List"));
        builder.ifnull(skip);
        builder.getstatic(GAME_CD, "lProvinces", ClassDesc.of("java.util.List"));
        builder.iload(1);
        builder.invokeinterface(ClassDesc.of("java.util.List"), "get", MethodTypeDesc.of(ConstantDescs.CD_Object, ConstantDescs.CD_int));
        builder.checkcast(PROVINCE_CD);
        builder.aload(0);
        builder.iload(1);
        builder.invokevirtual(PEACE_TREATY_CD, "getProvinceRecipient", MethodTypeDesc.of(ConstantDescs.CD_int, ConstantDescs.CD_int));
        builder.putfield(PROVINCE_CD, "aiPeaceCivID", ConstantDescs.CD_int);
        builder.goto_(skip);

        builder.labelBinding(ownerColor);
        builder.getstatic(GAME_CD, "lProvinces", ClassDesc.of("java.util.List"));
        builder.ifnull(skip);
        builder.getstatic(GAME_CD, "lProvinces", ClassDesc.of("java.util.List"));
        builder.iload(1);
        builder.invokeinterface(ClassDesc.of("java.util.List"), "get", MethodTypeDesc.of(ConstantDescs.CD_Object, ConstantDescs.CD_int));
        builder.checkcast(PROVINCE_CD);
        builder.getstatic(GAME_CD, "lProvinces", ClassDesc.of("java.util.List"));
        builder.iload(1);
        builder.invokeinterface(ClassDesc.of("java.util.List"), "get", MethodTypeDesc.of(ConstantDescs.CD_Object, ConstantDescs.CD_int));
        builder.checkcast(PROVINCE_CD);
        builder.invokevirtual(PROVINCE_CD, "getCivID", MethodTypeDesc.of(ConstantDescs.CD_int));
        builder.putfield(PROVINCE_CD, "aiPeaceCivID", ConstantDescs.CD_int);

        builder.labelBinding(skip);
    }

    private static void emitSyncAndRefresh(CodeBuilder builder) {
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        Label skipDemandRefresh = builder.newLabel();
        builder.ifnull(skipDemandRefresh);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.ifnull(skipDemandRefresh);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.invokevirtual(PEACE_TREATY_CD, "refreshSelectableProvinces", VOID_METHOD);
        builder.labelBinding(skipDemandRefresh);
        emitRefresh(builder);
    }

    private static void emitRefresh(CodeBuilder builder) {
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        Label skipPeaceViewRefresh = builder.newLabel();
        builder.ifnull(skipPeaceViewRefresh);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.ifnull(skipPeaceViewRefresh);
        builder.getstatic(GAME_CD, "mapModes", MAP_MODES_CD);
        builder.getstatic(GAME_CD, "player", PLAYER_CD);
        builder.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        builder.getfield(PEACE_TREATY_CD, "warKey", ConstantDescs.CD_String);
        builder.invokevirtual(MAP_MODES_CD, "updatePeaceView", STRING_VOID_METHOD);
        builder.labelBinding(skipPeaceViewRefresh);

        builder.invokestatic(PROVINCE_DRAW_CD, "updateDrawProvinces", VOID_METHOD);
        builder.invokestatic(PROVINCE_DRAW_CD, "updateDrawExtraDetails", VOID_METHOD);
        builder.invokestatic(INGAME_CD, "updateDrawOver", VOID_METHOD);
        builder.invokestatic(PROVINCE_TOUCH_EXTRA_ACTION_CD, "updateExtraAction", VOID_METHOD);
        builder.getstatic(GAME_CD, "mapBG", MAP_BG_CD);
        Label skip = builder.newLabel();
        builder.ifnull(skip);
        builder.getstatic(GAME_CD, "mapBG", MAP_BG_CD);
        builder.iconst_1();
        builder.putfield(MAP_BG_CD, "requestToDisposeMinimap", ConstantDescs.CD_boolean);
        builder.getstatic(GAME_CD, "mapBG", MAP_BG_CD);
        builder.invokevirtual(MAP_BG_CD, "updateActiveMapBGShader", VOID_METHOD);
        builder.labelBinding(skip);
    }
}
