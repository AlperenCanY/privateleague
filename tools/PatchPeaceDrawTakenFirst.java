import java.io.IOException;
import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassModel;
import java.lang.classfile.ClassTransform;
import java.lang.classfile.CodeBuilder;
import java.lang.classfile.CodeElement;
import java.lang.classfile.CodeTransform;
import java.lang.classfile.Label;
import java.lang.constant.ClassDesc;
import java.lang.constant.ConstantDescs;
import java.lang.constant.MethodTypeDesc;
import java.nio.file.Files;
import java.nio.file.Path;

public class PatchPeaceDrawTakenFirst {
    private static final String PROVINCE_DRAW_CLASS = "aoc/kingdoms/lukasz/map/province/ProvinceDraw.class";

    private static final ClassDesc COLOR_CD = ClassDesc.of("com.badlogic.gdx.graphics.Color");
    private static final ClassDesc GAME_CD = ClassDesc.of("aoc.kingdoms.lukasz.jakowski.Game");
    private static final ClassDesc CIV_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.civilization.Civilization");
    private static final ClassDesc MAP_MODE_MANAGER_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.map.MapModeManager");
    private static final ClassDesc PLAYER_CD = ClassDesc.of("aoc.kingdoms.lukasz.jakowski.Player.Player");
    private static final ClassDesc PEACE_TREATY_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.PeaceTreaty");
    private static final ClassDesc PROVINCE_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.province.Province");
    private static final ClassDesc PROVINCE_DRAW_CD = ClassDesc.of("aoc.kingdoms.lukasz.map.province.ProvinceDraw");
    private static final ClassDesc SPRITE_BATCH_CD = ClassDesc.of("com.badlogic.gdx.graphics.g2d.SpriteBatch");
    private static final MethodTypeDesc COLOR_FLOAT_METHOD = MethodTypeDesc.of(COLOR_CD, ConstantDescs.CD_float);
    private static final MethodTypeDesc INT_CIV_METHOD = MethodTypeDesc.of(CIV_CD, ConstantDescs.CD_int);
    private static final MethodTypeDesc INT_PROVINCE_METHOD = MethodTypeDesc.of(PROVINCE_CD, ConstantDescs.CD_int);
    private static final MethodTypeDesc LAND_DRAW_METHOD = MethodTypeDesc.of(ConstantDescs.CD_void, SPRITE_BATCH_CD);
    private static final MethodTypeDesc VOID_METHOD = MethodTypeDesc.ofDescriptor("()V");

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: PatchPeaceDrawTakenFirst <classes-dir>");
            System.exit(1);
        }

        Path classPath = Path.of(args[0]).toAbsolutePath().normalize().resolve(PROVINCE_DRAW_CLASS);
        byte[] bytes = Files.readAllBytes(classPath);
        ClassFile classFile = ClassFile.of();
        ClassModel model = classFile.parse(bytes);
        byte[] output = classFile.transformClass(
            model,
            ClassTransform.transformingMethodBodies(
                method -> "drawProvinces_Peace".equals(method.methodName().stringValue())
                    && method.methodType().stringValue().startsWith("(Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;)V"),
                new CodeTransform() {
                    private boolean emitted = false;

                    @Override
                    public void accept(CodeBuilder builder, CodeElement element) {
                        if (!this.emitted) {
                            this.emitted = true;
                            emitDrawProvincesPeace(builder);
                        }
                    }
                }
            )
        );
        Files.write(classPath, output);
        System.out.println("Patched peace draw selected provinces first in " + classPath);
    }

    private static void emitDrawProvincesPeace(CodeBuilder b) {
        b.invokestatic(PROVINCE_DRAW_CD, "getProvinceAlpha", MethodTypeDesc.of(ConstantDescs.CD_float));
        b.getstatic(MAP_MODE_MANAGER_CD, "fAlphaAnimation", ConstantDescs.CD_float);
        b.fmul();
        b.fstore(1);
        b.fload(1);
        b.ldc(0.4F);
        b.fmul();
        b.fstore(2);

        b.aload(0);
        b.invokestatic(PROVINCE_DRAW_CD, "drawWastelandProvinces", MethodTypeDesc.of(ConstantDescs.CD_void, SPRITE_BATCH_CD));

        b.iconst_0();
        b.istore(3);
        Label mainLoop = b.newLabel();
        Label mainEnd = b.newLabel();
        b.labelBinding(mainLoop);
        b.iload(3);
        b.getstatic(GAME_CD, "NUM_OF_PROVINCES_IN_VIEW", ConstantDescs.CD_int);
        b.if_icmpge(mainEnd);
        emitDrawOneProvince(b, false, mainLoop);
        b.iinc(3, 1);
        b.goto_(mainLoop);
        b.labelBinding(mainEnd);

        b.iconst_0();
        b.istore(3);
        Label extraLoop = b.newLabel();
        Label extraEnd = b.newLabel();
        b.labelBinding(extraLoop);
        b.iload(3);
        b.getstatic(GAME_CD, "NUM_OF_EXTRA_PROVINCES_IN_VIEW", ConstantDescs.CD_int);
        b.if_icmpge(extraEnd);
        emitDrawOneProvince(b, true, extraLoop);
        b.iinc(3, 1);
        b.goto_(extraLoop);
        b.labelBinding(extraEnd);

        Label liberateStart = b.newLabel();
        Label liberateEnd = b.newLabel();
        b.getstatic(GAME_CD, "player", PLAYER_CD);
        b.ifnull(liberateEnd);
        b.getstatic(GAME_CD, "player", PLAYER_CD);
        b.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        b.ifnull(liberateEnd);
        b.getstatic(GAME_CD, "player", PLAYER_CD);
        b.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        b.getfield(PEACE_TREATY_CD, "lProvinces_Liberate", ClassDesc.of("java.util.List"));
        b.invokeinterface(ClassDesc.of("java.util.List"), "size", MethodTypeDesc.of(ConstantDescs.CD_int));
        b.iconst_1();
        b.isub();
        b.istore(3);
        b.labelBinding(liberateStart);
        b.iload(3);
        b.iflt(liberateEnd);
        b.getstatic(GAME_CD, "player", PLAYER_CD);
        b.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        b.getfield(PEACE_TREATY_CD, "lProvinces_Liberate", ClassDesc.of("java.util.List"));
        b.iload(3);
        b.invokeinterface(ClassDesc.of("java.util.List"), "get", MethodTypeDesc.of(ConstantDescs.CD_Object, ConstantDescs.CD_int));
        b.checkcast(ClassDesc.of("java.lang.Integer"));
        b.invokevirtual(ClassDesc.of("java.lang.Integer"), "intValue", MethodTypeDesc.of(ConstantDescs.CD_int));
        b.invokestatic(GAME_CD, "getProvince", INT_PROVINCE_METHOD);
        b.invokevirtual(PROVINCE_CD, "getDrawProvince", MethodTypeDesc.of(ConstantDescs.CD_boolean));
        Label skipLiberateDraw = b.newLabel();
        b.ifeq(skipLiberateDraw);
        b.aload(0);
        b.new_(COLOR_CD);
        b.dup();
        b.getstatic(MAP_MODE_MANAGER_CD, "PROVINCE_GRAY", COLOR_CD);
        b.getfield(COLOR_CD, "r", ConstantDescs.CD_float);
        b.getstatic(MAP_MODE_MANAGER_CD, "PROVINCE_GRAY", COLOR_CD);
        b.getfield(COLOR_CD, "g", ConstantDescs.CD_float);
        b.getstatic(MAP_MODE_MANAGER_CD, "PROVINCE_GRAY", COLOR_CD);
        b.getfield(COLOR_CD, "b", ConstantDescs.CD_float);
        b.fload(2);
        b.invokespecial(COLOR_CD, "<init>", MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_float, ConstantDescs.CD_float, ConstantDescs.CD_float, ConstantDescs.CD_float));
        b.invokevirtual(SPRITE_BATCH_CD, "setColor", MethodTypeDesc.of(ConstantDescs.CD_void, COLOR_CD));
        b.getstatic(GAME_CD, "player", PLAYER_CD);
        b.getfield(PLAYER_CD, "peaceTreaty", PEACE_TREATY_CD);
        b.getfield(PEACE_TREATY_CD, "lProvinces_Liberate", ClassDesc.of("java.util.List"));
        b.iload(3);
        b.invokeinterface(ClassDesc.of("java.util.List"), "get", MethodTypeDesc.of(ConstantDescs.CD_Object, ConstantDescs.CD_int));
        b.checkcast(ClassDesc.of("java.lang.Integer"));
        b.invokevirtual(ClassDesc.of("java.lang.Integer"), "intValue", MethodTypeDesc.of(ConstantDescs.CD_int));
        b.invokestatic(GAME_CD, "getProvince", INT_PROVINCE_METHOD);
        b.aload(0);
        b.invokevirtual(PROVINCE_CD, "drawLandProvince", LAND_DRAW_METHOD);
        b.labelBinding(skipLiberateDraw);
        b.iinc(3, -1);
        b.goto_(liberateStart);
        b.labelBinding(liberateEnd);
        b.return_();
    }

    private static void emitDrawOneProvince(CodeBuilder b, boolean extra, Label loopStart) {
        Label skipDraw = b.newLabel();
        Label afterColor = b.newLabel();
        emitProvinceByViewIndex(b, extra);
        b.invokevirtual(PROVINCE_CD, "getCivID", MethodTypeDesc.of(ConstantDescs.CD_int));
        b.ifle(skipDraw);

        emitProvinceByViewIndex(b, extra);
        b.getfield(PROVINCE_CD, "peaceTreatyIsTaken", ConstantDescs.CD_boolean);
        Label notTaken = b.newLabel();
        b.ifeq(notTaken);
        b.aload(0);
        emitProvinceByViewIndex(b, extra);
        b.getfield(PROVINCE_CD, "aiPeaceCivID", ConstantDescs.CD_int);
        b.iconst_1();
        b.invokestatic(ClassDesc.of("java.lang.Math"), "max", MethodTypeDesc.of(ConstantDescs.CD_int, ConstantDescs.CD_int, ConstantDescs.CD_int));
        b.invokestatic(GAME_CD, "getCiv", INT_CIV_METHOD);
        b.fload(1);
        b.invokevirtual(CIV_CD, "getColor", COLOR_FLOAT_METHOD);
        b.invokevirtual(SPRITE_BATCH_CD, "setColor", MethodTypeDesc.of(ConstantDescs.CD_void, COLOR_CD));
        b.goto_(afterColor);

        b.labelBinding(notTaken);
        emitProvinceByViewIndex(b, extra);
        b.invokevirtual(PROVINCE_CD, "getCivID", MethodTypeDesc.of(ConstantDescs.CD_int));
        b.invokestatic(GAME_CD, "getCiv", INT_CIV_METHOD);
        b.getfield(CIV_CD, "warView_ParticipatesInWar", ConstantDescs.CD_boolean);
        Label gray = b.newLabel();
        b.ifeq(gray);
        b.aload(0);
        emitProvinceByViewIndex(b, extra);
        b.invokevirtual(PROVINCE_CD, "getCivID", MethodTypeDesc.of(ConstantDescs.CD_int));
        b.invokestatic(GAME_CD, "getCiv", INT_CIV_METHOD);
        b.fload(1);
        b.invokevirtual(CIV_CD, "getColor", COLOR_FLOAT_METHOD);
        b.invokevirtual(SPRITE_BATCH_CD, "setColor", MethodTypeDesc.of(ConstantDescs.CD_void, COLOR_CD));
        b.goto_(afterColor);

        b.labelBinding(gray);
        b.aload(0);
        b.new_(COLOR_CD);
        b.dup();
        b.getstatic(MAP_MODE_MANAGER_CD, "PROVINCE_GRAY", COLOR_CD);
        b.getfield(COLOR_CD, "r", ConstantDescs.CD_float);
        b.getstatic(MAP_MODE_MANAGER_CD, "PROVINCE_GRAY", COLOR_CD);
        b.getfield(COLOR_CD, "g", ConstantDescs.CD_float);
        b.getstatic(MAP_MODE_MANAGER_CD, "PROVINCE_GRAY", COLOR_CD);
        b.getfield(COLOR_CD, "b", ConstantDescs.CD_float);
        b.fload(2);
        b.invokespecial(COLOR_CD, "<init>", MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_float, ConstantDescs.CD_float, ConstantDescs.CD_float, ConstantDescs.CD_float));
        b.invokevirtual(SPRITE_BATCH_CD, "setColor", MethodTypeDesc.of(ConstantDescs.CD_void, COLOR_CD));

        b.labelBinding(afterColor);
        emitProvinceByViewIndex(b, extra);
        b.aload(0);
        b.invokevirtual(PROVINCE_CD, extra ? "drawLandProvinceExtra" : "drawLandProvince", LAND_DRAW_METHOD);
        b.labelBinding(skipDraw);
    }

    private static void emitProvinceByViewIndex(CodeBuilder b, boolean extra) {
        b.iload(3);
        b.invokestatic(GAME_CD, extra ? "getExtraProvinceInViewID" : "getProvinceInViewID", MethodTypeDesc.of(ConstantDescs.CD_int, ConstantDescs.CD_int));
        b.invokestatic(GAME_CD, "getProvince", INT_PROVINCE_METHOD);
    }
}
