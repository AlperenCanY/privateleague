/*      */ package aoc.kingdoms.lukasz.jakowski.Renderer;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.zOther.XY;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*      */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Renderer;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import aoc.kingdoms.lukasz.utilities.FPS;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.Camera;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.OrthographicCamera;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.g2d.Batch;
/*      */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*      */ import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
/*      */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*      */ import com.badlogic.gdx.math.Matrix4;
/*      */ import com.badlogic.gdx.math.Rectangle;
/*      */ import com.badlogic.gdx.math.Vector2;
/*      */ import com.badlogic.gdx.math.Vector3;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
/*      */ import com.badlogic.gdx.utils.viewport.FitViewport;
/*      */ import com.badlogic.gdx.utils.viewport.Viewport;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collections;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.concurrent.CopyOnWriteArrayList;
/*      */ import space.earlygrey.shapedrawer.ShapeDrawer;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Renderer
/*      */ {
/*      */   public static Viewport viewport;
/*      */   public static OrthographicCamera camera;
/*      */   public SpriteBatch oSB;
/*      */   public static FPS uFPS;
/*      */   public static PieChart_Renderer pieChartRenderer;
/*      */   public static SpriteBatch oSBBorder;
/*      */   public static TextureRegion drawerPix;
/*      */   public static ShapeDrawer shapeDrawer;
/*      */   public static float shaderTime;
/*      */   public static float shaderTime2;
/*      */   public static ShaderProgram shaderDefault;
/*      */   public static ShaderProgram shaderDefault_FBO;
/*      */   public static ShaderProgram shaderWater;
/*      */   public static ShaderProgram shaderBlackWhite;
/*      */   public static ShaderProgram shaderDefaultProvince;
/*      */   public static ShaderProgram shaderAlpha;
/*      */   public static ShaderProgram shaderAlpha2;
/*      */   public static ShaderProgram shaderAlpha_Pattern;
/*      */   public static ShaderProgram shaderAlpha_Map;
/*      */   public static ShaderProgram shaderAlpha_MapSea;
/*      */   public static ShaderProgram shaderWater2;
/*      */   public static ShaderProgram shaderOutline;
/*      */   public static ShaderProgram shaderBlur;
/*      */   public static ShaderProgram shaderWater3;
/*      */   
/*      */   public static final int getHover_ExtraPosX() {
/*   88 */     return 25;
/*      */   }
/*      */   
/*      */   public static final int getHover_ExtraPosY() {
/*   92 */     return 30;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Renderer(int nGameWidth, int nGameHeight) {
/*   99 */     CFG.GAME_WIDTH = nGameWidth;
/*  100 */     CFG.GAME_HEIGHT = nGameHeight;
/*      */     
/*  102 */     camera = new OrthographicCamera(CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*  103 */     camera.setToOrtho(false, CFG.GAME_WIDTH, -CFG.GAME_HEIGHT);
/*  104 */     viewport = (Viewport)new FitViewport(CFG.GAME_WIDTH, CFG.GAME_HEIGHT, (Camera)camera);
/*      */     
/*  106 */     this.oSB = new SpriteBatch();
/*  107 */     uFPS = new FPS();
/*      */     
/*  109 */     oSBBorder = new SpriteBatch();
/*  110 */     Images.pix = ImageManager.buildPix_IMG();
/*  111 */     Images.pix2 = ImageManager.buildPix();
/*  112 */     drawerPix = new TextureRegion(Images.pix.getTexture());
/*  113 */     shapeDrawer = new ShapeDrawer((Batch)oSBBorder, drawerPix);
/*      */     
/*  115 */     loadShaders();
/*      */   }
/*      */   
/*      */   private final void loadShaders() {
/*  119 */     String defaultVertex = FileManager.loadFile("game/shader/default_vertex.glsl").readString();
/*      */     
/*  121 */     shaderDefault = new ShaderProgram(defaultVertex, FileManager.loadFile("game/shader/default_fragment.glsl").readString());
/*  122 */     shaderBlackWhite = new ShaderProgram(defaultVertex, FileManager.loadFile("game/shader/blackWhite_fragment.glsl").readString());
/*  123 */     shaderWater = new ShaderProgram(defaultVertex, FileManager.loadFile("game/shader/water_fragment.glsl").readString());
/*      */     
/*  125 */     String defaultFragment_Province = "#ifdef GL_ES\n    precision mediump float;\n#endif\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\n\nvoid main() {\nvec4 mask = texture2D(u_texture, v_texCoords);\n    gl_FragColor = vec4(v_color.rgb, v_color.a * mask.a);\n}";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  138 */     shaderDefaultProvince = new ShaderProgram(defaultVertex, defaultFragment_Province);
/*      */     
/*  140 */     String defaultFragment_FBO = "#ifdef GL_ES\n    precision mediump float;\n#endif\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\n\nvoid main() {\n   gl_FragColor = v_color * texture2D(u_texture, v_texCoords);\n   gl_FragColor.rgb *= glFragColor.a;\n}";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  153 */     shaderDefault_FBO = new ShaderProgram(defaultVertex, defaultFragment_FBO);
/*      */     
/*  155 */     String flagFragment = "#ifdef GL_ES\nprecision mediump float;\n#endif\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nuniform sampler2D u_texture2;\nvoid main()    \n{\n vec4 mask = texture2D(u_texture2, v_texCoords);\n gl_FragColor = vec4(mask.rgb, mask.a * (v_color.a * texture2D(u_texture, v_texCoords).a));\n}";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  168 */     String vertexShader = "attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\nuniform mat4 u_projTrans;\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main()\n{\n   v_color = a_color;\n   v_color.a = v_color.a * (255.0/254.0);\n   v_texCoords = a_texCoord0;\n   gl_Position =  u_projTrans * a_position;\n}\n";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  184 */     shaderAlpha = new ShaderProgram(vertexShader, flagFragment);
/*      */     
/*  186 */     ShaderProgram.pedantic = false;
/*  187 */     shaderAlpha.bind();
/*  188 */     shaderAlpha.setUniformi("u_texture", 0);
/*  189 */     shaderAlpha.setUniformi("u_texture2", 1);
/*      */     
/*  191 */     shaderAlpha2 = new ShaderProgram(vertexShader, FileManager.loadFile("game/shader/alpha_shader.glsl").readString());
/*      */     
/*  193 */     ShaderProgram.pedantic = false;
/*  194 */     shaderAlpha2.bind();
/*  195 */     shaderAlpha2.setUniformi("u_texture", 0);
/*  196 */     shaderAlpha2.setUniformi("u_texture2", 1);
/*  197 */     shaderAlpha2.setUniformf("u_useMask", 1.0F);
/*  198 */     shaderAlpha2.setUniformf("u_maskScale", 20.0F);
/*  199 */     shaderAlpha2.setUniformf("u_maskOffset", 0.0F, 0.0F);
/*      */     
/*  201 */     shaderAlpha_Pattern = new ShaderProgram(vertexShader, FileManager.loadFile("game/shader/alpha_shader_pattern.glsl").readString());
/*      */     
/*  203 */     ShaderProgram.pedantic = false;
/*  204 */     shaderAlpha_Pattern.bind();
/*  205 */     shaderAlpha_Pattern.setUniformi("u_texture", 0);
/*  206 */     shaderAlpha_Pattern.setUniformi("u_texture2", 1);
/*  207 */     shaderAlpha_Pattern.setUniformf("u_useMask", 1.0F);
/*  208 */     shaderAlpha_Pattern.setUniformf("u_maskScale", 20.0F);
/*  209 */     shaderAlpha_Pattern.setUniformf("u_maskOffset", 0.0F, 0.0F);
/*      */ 
/*      */     
/*  212 */     shaderAlpha_Map = new ShaderProgram(vertexShader, FileManager.loadFile("game/shader/map_overlay_fragment.glsl").readString());
/*      */     
/*  214 */     ShaderProgram.pedantic = false;
/*  215 */     shaderAlpha_Map.bind();
/*  216 */     shaderAlpha_Map.setUniformi("u_texture", 0);
/*  217 */     shaderAlpha_Map.setUniformi("u_texture2", 1);
/*  218 */     shaderAlpha_Map.setUniformf("u_useMask", 1.0F);
/*  219 */     shaderAlpha_Map.setUniformf("u_maskScale", 20.0F);
/*  220 */     shaderAlpha_Map.setUniformf("u_maskOffset", 0.0F, 0.0F);
/*      */     
/*  222 */     shaderAlpha_MapSea = new ShaderProgram(vertexShader, FileManager.loadFile("game/shader/map_overlay_sea_fragment.glsl").readString());
/*      */     
/*  224 */     ShaderProgram.pedantic = false;
/*  225 */     shaderAlpha_MapSea.bind();
/*  226 */     shaderAlpha_MapSea.setUniformi("u_texture", 0);
/*  227 */     shaderAlpha_MapSea.setUniformi("u_texture2", 1);
/*  228 */     shaderAlpha_MapSea.setUniformf("u_useMask", 1.0F);
/*  229 */     shaderAlpha_MapSea.setUniformf("u_maskScale", 20.0F);
/*  230 */     shaderAlpha_MapSea.setUniformf("u_maskOffset", 0.0F, 0.0F);
/*      */ 
/*      */     
/*  233 */     String testFragment = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\n\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\n\n\nuniform sampler2D u_texture;\nuniform float time;\nuniform vec2 resolution;\n\n\nconst float PI = 3.1415;\n// 速度\nconst float speed = 0.025;\nconst float speed_x = 0.05;\nconst float speed_y = 0.05;\n\n// 折射角\nconst float emboss = 0.3; \t\t// 凹凸强度\nconst float intensity = 2.4;\t// 强度\nconst int steps = 8;  \t\t\t// 波纹密度\nconst float frequency = 4.0;  \t// 频率\nconst float angle = 7.0;\n\nconst float delta = 50.0;  \t\t// 增幅（越小越激烈）\nconst float intence = 200.0;   \t// 明暗强度\n\n// 高光\nconst float reflectionCutOff = 0.012;\nconst float reflectionIntence = 80000.0;\n\nfloat col(vec2 coord)\n{\n    float delta_theta = 2.0 * PI / angle;\n    float col = 0.0;\n    float theta = 0.0;\n    for (int i = 0; i < steps; i++)\n    {\n        vec2 adjc = coord;\n        theta = delta_theta * float(i);\n        adjc.x += cos(theta)*time*speed + time * speed_x;\n        adjc.y -= sin(theta)*time*speed - time * speed_y;\n        col = col + cos((adjc.x * cos(theta) -\n            adjc.y * sin(theta)) * frequency) * intensity;\n    }\n    return cos(col);\n}\n\n\nvoid main()\n{\n    vec2 p = v_texCoords, c1 = p, c2 = p;\n    float cc1 = col(c1);\n\n    c2.x += resolution.x/delta;\n    float dx = emboss*(cc1-col(c2))/delta;\n\n    c2.x = p.x;\n    c2.y += resolution.y/delta;\n    float dy = emboss*(cc1-col(c2))/delta;\n    c1.x = c1.x +dx;\n    c1.y =  c1.y+dy;\n\n    float alpha = 1.0+dot(dx,dy)*intence;\n\n\n    vec4 col = texture2D(u_texture,c1);\n    col *= alpha;\n    gl_FragColor =  col;\n}";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  309 */     shaderWater2 = new ShaderProgram(defaultVertex, testFragment);
/*      */     
/*  311 */     testFragment = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP\n#endif\n\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\n\n\nuniform sampler2D u_texture;\nuniform sampler2D u_texture2;\nuniform float time;\nuniform vec2 resolution;\nuniform float u_maskScale;\nuniform float u_maskScaleY;\nuniform float u_useMask;\nuniform vec2 u_maskOffset;\n\n\nconst float PI = 3.1415;\n// 速度\nconst float speed = 0.03;\nconst float speed_x = 0.06;\nconst float speed_y = 0.06;\n\n// 折射角\nconst float emboss = 0.3; \t\t// 凹凸强度\nconst float intensity = 2.4;\t// 强度\nconst int steps = 8;  \t\t\t// 波纹密度\nconst float frequency = 4.0;  \t// 频率\nconst float angle = 7.0;\n\nconst float delta = 50.0;  \t\t// 增幅（越小越激烈）\nconst float intence = 200.0;   \t// 明暗强度\n\n// 高光\nconst float reflectionCutOff = 0.012;\nconst float reflectionIntence = 80000.0;\n\nfloat col(vec2 coord)\n{\n    float delta_theta = 2.0 * PI / angle;\n    float col = 0.0;\n    float theta = 0.0;\n    for (int i = 0; i < steps; i++)\n    {\n        vec2 adjc = coord;\n        theta = delta_theta * float(i);\n        adjc.x += cos(theta)*time*speed + time * speed_x;\n        adjc.y -= sin(theta)*time*speed - time * speed_y;\n        col = col + cos((adjc.x * cos(theta) -\n            adjc.y * sin(theta)) * frequency) * intensity;\n    }\n    return cos(col);\n}\n\n\nvoid main()\n{\n    vec2 p = v_texCoords, c1 = p, c2 = p;\n    float cc1 = col(c1);\n\n    c2.x += resolution.x/delta;\n    float dx = emboss*(cc1-col(c2))/delta;\n\n    c2.x = p.x;\n    c2.y += resolution.y/delta;\n    float dy = emboss*(cc1-col(c2))/delta;\n    c1.x = c1.x +dx;\n    c1.y =  c1.y+dy;\n\n    float alpha = 1.0+dot(dx,dy)*intence;\n\n\n    vec4 col = texture2D(u_texture,c1);\n vec2 newCoords = vec2(v_texCoords.x * u_maskScale, v_texCoords.y * u_maskScaleY);\n vec4 mask = vec4(1.0, 1.0, 1.0, 1.0); \n\tmask = texture2D(u_texture2, v_texCoords);\n  gl_FragColor = vec4(col.rgb, mask.a * col.a);\n}";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  393 */     shaderWater3 = new ShaderProgram(defaultVertex, testFragment);
/*      */     
/*  395 */     shaderWater3.bind();
/*  396 */     shaderWater3.setUniformi("u_texture", 0);
/*  397 */     shaderWater3.setUniformi("u_texture2", 1);
/*  398 */     shaderWater3.setUniformf("u_useMask", 1.0F);
/*  399 */     shaderWater3.setUniformf("u_maskScale", 20.0F);
/*  400 */     shaderWater3.setUniformf("u_maskOffset", 0.0F, 0.0F);
/*      */     
/*  402 */     testFragment = "#ifdef GL_ES\nprecision mediump float;\n#endif\n\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nuniform sampler2D u_texture;\nuniform float outlineSize;\nuniform vec3 outlineColor;\nuniform vec2 textureSize;\n\nconst float PI = 0.01745329252;\n\n\nint getIsStrokeWithAngel(float angel)\n{\n    int stroke = 0;\n    float rad = angel * PI;\n    vec2 unit = 1.0 / textureSize.xy;\n    vec2 offset = vec2(outlineSize * cos(rad) * unit.x, outlineSize * sin(rad) * unit.y);\n    float a = texture2D(u_texture, v_texCoords + offset).a;\n    if (a >= 0.5)\n    {\n        stroke = 1;\n    }\n    return stroke;\n}\n\nvoid main()\n{\n    vec4 myC = texture2D(u_texture, v_texCoords);\n    if (myC.a >= 0.5)\n    {\n        gl_FragColor = v_color * myC;\n        return;\n    }\n\n    int strokeCount = 0;\n    strokeCount += getIsStrokeWithAngel(0.0);\n    strokeCount += getIsStrokeWithAngel(30.0);\n    strokeCount += getIsStrokeWithAngel(60.0);\n    strokeCount += getIsStrokeWithAngel(90.0);\n    strokeCount += getIsStrokeWithAngel(120.0);\n    strokeCount += getIsStrokeWithAngel(150.0);\n    strokeCount += getIsStrokeWithAngel(180.0);\n    strokeCount += getIsStrokeWithAngel(210.0);\n    strokeCount += getIsStrokeWithAngel(240.0);\n    strokeCount += getIsStrokeWithAngel(270.0);\n    strokeCount += getIsStrokeWithAngel(300.0);\n    strokeCount += getIsStrokeWithAngel(330.0);\n\n    if (strokeCount > 0)\n    {\n        myC.rgb = outlineColor;\n        myC.a = 1.0;\n    }\n\n    gl_FragColor = v_color * myC;\n}";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  464 */     shaderOutline = new ShaderProgram(defaultVertex, testFragment);
/*      */     
/*  466 */     testFragment = "#ifdef GL_ES\nprecision mediump float;\n#endif\nvarying vec2 v_texCoords;\nvarying vec4 v_color;\nuniform float widthStep;\nuniform float heightStep;\nuniform float strength;\nuniform sampler2D u_texture;\nconst float blurRadius = 5.0;\nconst float blurPixels = (blurRadius * 2.0 + 1.0) * (blurRadius * 2.0 + 1.0);\n\nvoid main()\n{\n    vec4 v = texture2D(u_texture, v_texCoords);\n    vec3 sumColor = vec3(0.0, 0.0, 0.0);\n    for(float fy = -blurRadius; fy <= blurRadius; ++fy)\n    {\n        for(float fx = -blurRadius; fx <= blurRadius; ++fx)\n        {\n            vec2 coord = vec2(fx * widthStep, fy * heightStep);\n            sumColor += texture2D(u_texture, v_texCoords + coord).rgb;\n        }\n    }\n    gl_FragColor = vec4(mix(v.rgb, sumColor / blurPixels, strength), v.a*v_color.a);\n}";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  493 */     shaderBlur = new ShaderProgram(defaultVertex, testFragment);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean drawArmyInProvince = true;
/*      */ 
/*      */   
/*      */   public void render() {
/*      */     try {
/*  503 */       update();
/*  504 */     } catch (Exception ex) {
/*  505 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  508 */     clearScreen();
/*      */     
/*  510 */     renderer_SetToCurrentScale();
/*      */     try {
/*  512 */       this.oSB.setColor(Color.WHITE);
/*  513 */       Game.map.drawMap(this.oSB);
/*  514 */     } catch (Exception ex) {
/*  515 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  521 */     RendererGame.rendererGame.drawCurrentScale_Provinces(this.oSB);
/*      */     
/*  523 */     renderer_resetScale2();
/*  524 */     RendererGame.rendererGame.drawWithoutScale_Provinces(this.oSB);
/*      */     
/*  526 */     renderer_SetToCurrentScale2();
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  531 */       RendererGame.rendererGame.drawCurrentScale(this.oSB);
/*  532 */     } catch (Exception ex) {
/*  533 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  537 */       this.oSB.end();
/*  538 */     } catch (Exception ex) {
/*  539 */       CFG.exceptionStack(ex);
/*      */     } 
/*  541 */     renderer_resetScale();
/*      */     
/*      */     try {
/*  544 */       RendererGame.rendererGame.drawWithoutScale(this.oSB);
/*  545 */     } catch (Exception ex) {
/*  546 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  550 */       renderUI();
/*  551 */     } catch (Exception ex) {
/*  552 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  558 */       this.oSB.end();
/*  559 */     } catch (Exception ex) {
/*  560 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  564 */       oSBBorder.end();
/*  565 */     } catch (Exception ex) {
/*  566 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   private final void renderUI() {
/*      */     try {
/*  572 */       Game.menuManager.draw(this.oSB);
/*  573 */     } catch (Exception ex) {
/*  574 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  577 */     while (numOfScissors > 0) {
/*  578 */       clipView_End(this.oSB);
/*      */     }
/*      */ 
/*      */     
/*  582 */     drawKeyboardText(this.oSB);
/*      */     
/*  584 */     uFPS.drawFPS(this.oSB);
/*      */   }
/*      */   
/*      */   public final void drawKeyboardText(SpriteBatch oSB) {
/*  588 */     if (Keyboard.keyboardMode && (!CFG.isDesktop() || GameValues.info.DESKTOP_KEYBOARD_DRAW_EXTRA_TEXT)) {
/*  589 */       int textW = getTextWidth(Keyboard.keyboardMessage, CFG.FONT_REGULAR);
/*      */       
/*  591 */       drawBox(oSB, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, CFG.BUTTON_HEIGHT - CFG.PADDING * 2, textW + CFG.PADDING * 4, CFG.TEXT_HEIGHT + CFG.PADDING * 4, 1.0F);
/*      */       
/*  593 */       oSB.setColor(Color.WHITE);
/*      */       
/*  595 */       drawText(oSB, CFG.FONT_REGULAR, Keyboard.keyboardMessage, CFG.BUTTON_HEIGHT, CFG.BUTTON_HEIGHT, Colors.HOVER_GOLD);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void setShaderDefault(SpriteBatch oSB) {
/*  603 */     oSB.setShader(shaderDefault);
/*      */   }
/*      */   
/*      */   public static final void setBlackWhite(SpriteBatch oSB) {
/*  607 */     oSB.setShader(shaderBlackWhite);
/*      */   }
/*      */   
/*      */   public static final void setShaderWater(SpriteBatch oSB) {
/*  611 */     shaderTime += Gdx.graphics.getDeltaTime();
/*  612 */     oSB.setShader(shaderWater);
/*  613 */     shaderWater.bind();
/*  614 */     shaderWater.setUniformf("u_amount", 25.0F);
/*  615 */     shaderWater.setUniformf("u_speed", 0.15F);
/*      */     
/*  617 */     shaderWater.setUniformf("u_py", 0.15F);
/*  618 */     shaderWater.setUniformf("u_px", 0.55F);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  624 */     shaderWater.setUniformf("u_time", shaderTime);
/*      */   }
/*      */   
/*      */   public static final void setShaderWater2(SpriteBatch oSB) {
/*  628 */     shaderTime2 += Gdx.graphics.getDeltaTime();
/*  629 */     oSB.setShader(shaderWater2);
/*      */     
/*  631 */     shaderWater2.setUniformf("time", shaderTime2);
/*  632 */     shaderWater2.setUniformf("resolution", new Vector2(
/*  633 */           ImageManager.getImage(Images.waves).getWidth(), ImageManager.getImage(Images.waves).getHeight()));
/*      */   }
/*      */   
/*      */   public static final void setShaderWater3(SpriteBatch oSB) {
/*  637 */     oSB.setShader(shaderWater3);
/*      */     
/*  639 */     shaderWater3.setUniformf("time", shaderTime2);
/*  640 */     shaderWater3.setUniformf("resolution", new Vector2(
/*  641 */           ImageManager.getImage(Images.flagBG).getWidth(), ImageManager.getImage(Images.flagBG).getHeight()));
/*      */   }
/*      */   
/*      */   public static final void setShaderBlur(SpriteBatch oSB) {
/*  645 */     oSB.setShader(shaderBlur);
/*      */     
/*  647 */     shaderBlur.setUniformf("widthStep", 0.0F);
/*  648 */     shaderBlur.setUniformf("heightStep", 0.0F);
/*  649 */     shaderBlur.setUniformf("strength", 1.0F);
/*      */   }
/*      */   
/*      */   public static final void setShaderOutline(SpriteBatch oSB) {
/*  653 */     if (Game.menuManager.getInNewGame() || Game.menuManager.getInMultiLobby()) {
/*  654 */       oSB.setShader(shaderOutline);
/*      */       
/*  656 */       shaderOutline.setUniformf("outlineColor", 0.0F, 1.0F, 0.0F);
/*  657 */       shaderOutline.setUniformf("outlineSize", 2.0F);
/*  658 */       shaderOutline.setUniformf("textureSize", Game.getProvince(0).getProvinceBG().getWidth(), Game.getProvince(0).getProvinceBG().getHeight());
/*      */       
/*  660 */       Game.getProvince(0).getProvinceBG().draw(oSB, 150, 150);
/*      */       
/*  662 */       oSB.setShader(shaderDefault);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawLineShape(int iX, int iY, int iX2, int iY2) {
/*  669 */     shapeDrawer.line(iX, -iY, iX2, -iY2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void renderer_SetToCurrentScale() {
/*      */     try {
/*  676 */       camera.setToOrtho(false, CFG.GAME_WIDTH / Game.mapScale.getCurrentScale(), -CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale());
/*  677 */       viewport.setWorldSize(CFG.GAME_WIDTH / Game.mapScale.getCurrentScale(), CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale());
/*  678 */       viewport.apply();
/*  679 */       this.oSB.setProjectionMatrix(camera.combined);
/*  680 */       oSBBorder.setProjectionMatrix(camera.combined);
/*      */       
/*  682 */       this.oSB.begin();
/*      */     }
/*  684 */     catch (Exception ex) {
/*  685 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   private final void renderer_resetScale() {
/*      */     try {
/*  691 */       camera.setToOrtho(false, CFG.GAME_WIDTH, -CFG.GAME_HEIGHT);
/*  692 */       viewport.setWorldSize(CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*  693 */       viewport.apply();
/*  694 */       this.oSB.setProjectionMatrix(camera.combined);
/*  695 */       oSBBorder.setProjectionMatrix(camera.combined);
/*  696 */       this.oSB.begin();
/*  697 */       oSBBorder.begin();
/*  698 */     } catch (Exception ex) {
/*  699 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void renderer_SetToCurrentScale2() {
/*      */     try {
/*  707 */       camera.setToOrtho(false, CFG.GAME_WIDTH / Game.mapScale.getCurrentScale(), -CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale());
/*  708 */       viewport.setWorldSize(CFG.GAME_WIDTH / Game.mapScale.getCurrentScale(), CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale());
/*  709 */       viewport.apply();
/*  710 */       this.oSB.setProjectionMatrix(camera.combined);
/*  711 */       oSBBorder.setProjectionMatrix(camera.combined);
/*      */ 
/*      */     
/*      */     }
/*  715 */     catch (Exception ex) {
/*  716 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   private final void renderer_resetScale2() {
/*      */     try {
/*  722 */       camera.setToOrtho(false, CFG.GAME_WIDTH, -CFG.GAME_HEIGHT);
/*  723 */       viewport.setWorldSize(CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*  724 */       viewport.apply();
/*  725 */       this.oSB.setProjectionMatrix(camera.combined);
/*  726 */       oSBBorder.setProjectionMatrix(camera.combined);
/*      */     
/*      */     }
/*  729 */     catch (Exception ex) {
/*  730 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  736 */   private static int numOfScissors = 0;
/*      */   
/*      */   public static final void clearUnclearedScissors(SpriteBatch oSB) {
/*  739 */     while (numOfScissors > 0) {
/*  740 */       clipView_End(oSB);
/*      */     }
/*      */   }
/*      */   
/*  744 */   public static Rectangle peekBounds = null;
/*      */ 
/*      */   
/*      */   public static final void clipViewPeek() {
/*      */     try {
/*  749 */       peekBounds = ScissorStack.peekScissors();
/*      */     }
/*  751 */     catch (Exception ex) {
/*  752 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void clipViewPeek_Add(SpriteBatch oSB) {
/*      */     try {
/*  759 */       clearUnclearedScissors(oSB);
/*      */       
/*  761 */       if (peekBounds != null) {
/*  762 */         ScissorStack.pushScissors(peekBounds);
/*  763 */         numOfScissors++;
/*      */       }
/*      */     
/*  766 */     } catch (Exception ex) {
/*  767 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean clipView_Start(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/*      */     try {
/*  774 */       Rectangle clipBounds = new Rectangle(nPosX, nPosY, nWidth, nHeight);
/*  775 */       oSB.flush();
/*      */       
/*  777 */       numOfScissors++;
/*      */       
/*  779 */       return ScissorStack.pushScissors(clipBounds);
/*  780 */     } catch (Exception ex) {
/*  781 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/*  784 */       return false;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void clipView_End(SpriteBatch oSB) {
/*      */     try {
/*  790 */       numOfScissors = Math.max(numOfScissors - 1, 0);
/*      */       
/*  792 */       oSB.flush();
/*      */       
/*  794 */       ScissorStack.popScissors();
/*  795 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  802 */   public static Color BACKGROUND_COLOR = new Color(0.0509F, 0.1215F, 0.1921F, 1.0F);
/*      */   public static boolean updateBackgroundColor = true;
/*      */   
/*      */   protected final void clearScreen() {
/*  806 */     updateBackgroundColor();
/*  807 */     Gdx.gl.glClearColor(BACKGROUND_COLOR.r, BACKGROUND_COLOR.g, BACKGROUND_COLOR.b, BACKGROUND_COLOR.a);
/*      */     
/*  809 */     Gdx.gl.glClear(16640);
/*  810 */     this.oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   private final void updateBackgroundColor() {
/*  814 */     if (updateBackgroundColor) {
/*  815 */       updateBackgroundColor = false;
/*      */       
/*  817 */       if (Game.mapScale.getCurrentScale() == 1.0F) {
/*  818 */         BACKGROUND_COLOR = new Color(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[0], ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[1], ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[2], 1.0F);
/*      */       }
/*  820 */       else if (Game.mapScale.getCurrentScale() > 1.0F) {
/*  821 */         float numOfSteps = MapScale.defScales.definedScales[1] - 1.0F;
/*  822 */         float currentStep = Game.mapScale.getCurrentScale() - 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  827 */         BACKGROUND_COLOR = new Color(CFG.getColorStep(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[0], ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor_ZoomIn[0], currentStep, numOfSteps), CFG.getColorStep(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[1], ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor_ZoomIn[1], currentStep, numOfSteps), CFG.getColorStep(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[2], ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor_ZoomIn[2], currentStep, numOfSteps), 1.0F);
/*      */       }
/*      */       else {
/*      */         
/*  831 */         float numOfSteps = 1.0F - MapScale.defScales.definedScales[Game.mapScale.definedScalesLength - 1];
/*  832 */         float currentStep = 1.0F - Game.mapScale.getCurrentScale();
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  837 */         BACKGROUND_COLOR = new Color(CFG.getColorStep(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[0], ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor_ZoomOut[0], currentStep, numOfSteps), CFG.getColorStep(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[1], ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor_ZoomOut[1], currentStep, numOfSteps), CFG.getColorStep(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor[2], ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundColor_ZoomOut[2], currentStep, numOfSteps), 1.0F);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void update() {
/*  847 */     CFG.currentTimeMillis = System.currentTimeMillis();
/*      */     
/*  849 */     Game.updateSimpleTask();
/*      */     
/*  851 */     Game.map.update();
/*      */     
/*  853 */     Game.menuManager.update();
/*      */     
/*  855 */     uFPS.countFPS();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  860 */     Game.ambienceManager.update();
/*      */     
/*  862 */     Game.animationManager.update();
/*      */     
/*  864 */     Keyboard.updateKeyboardVerticalLine();
/*      */     
/*      */     try {
/*  867 */       for (int i = Math.min(1, simpleTasksCivNames.size() - 1); i >= 0; i--) {
/*  868 */         ((Game.SimpleTask)simpleTasksCivNames.get(i)).update();
/*  869 */         simpleTasksCivNames.remove(i);
/*      */       } 
/*  871 */     } catch (Exception ex) {
/*  872 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  876 */       for (int i = Math.min(50, simpleTasks_ArmyWidth.size() - 1); i >= 0; i--) {
/*  877 */         ((SimpleTaskArmyText)simpleTasks_ArmyWidth.get(i)).update();
/*  878 */         simpleTasks_ArmyWidth.remove(i);
/*      */       } 
/*  880 */     } catch (Exception ex) {
/*  881 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  885 */       SteamManager.updateSteam_runCallbacks();
/*  886 */     } catch (Exception ex) {
/*  887 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*  891 */   public static CopyOnWriteArrayList<Game.SimpleTask> simpleTasksCivNames = new CopyOnWriteArrayList<>();
/*      */   
/*      */   public static void addSimpleTaskCivsNames(Game.SimpleTask newTask) {
/*  894 */     if (simpleTasksCivNames.contains(newTask)) {
/*      */       return;
/*      */     }
/*      */     
/*  898 */     simpleTasksCivNames.add(newTask);
/*      */   }
/*      */ 
/*      */   
/*      */   public static class SimpleTaskArmyText
/*      */   {
/*      */     public String taskKey;
/*      */     public ArmyDivision armyDivision;
/*      */     public boolean updateShift;
/*      */     
/*      */     public SimpleTaskArmyText(String taskKey, ArmyDivision armyDivision, boolean updateShift) {
/*  909 */       this.taskKey = taskKey;
/*  910 */       this.armyDivision = armyDivision;
/*  911 */       this.updateShift = updateShift;
/*      */     }
/*      */     
/*      */     public void update() {
/*  915 */       this.armyDivision.updateArmyWidth_Just(this.updateShift);
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean equals(Object o) {
/*  920 */       if (this == o) return true; 
/*  921 */       if (!(o instanceof SimpleTaskArmyText)) return false; 
/*  922 */       SimpleTaskArmyText that = (SimpleTaskArmyText)o;
/*      */       
/*  924 */       return Objects.equals(this.taskKey, that.taskKey);
/*      */     }
/*      */ 
/*      */     
/*      */     public int hashCode() {
/*  929 */       return 0;
/*      */     }
/*      */   }
/*      */   
/*  933 */   public static List<SimpleTaskArmyText> simpleTasks_ArmyWidth = Collections.synchronizedList(new ArrayList<>());
/*      */   
/*      */   public static void addSimpleTask_ArmyWidth(SimpleTaskArmyText newTask) {
/*  936 */     if (simpleTasks_ArmyWidth.contains(newTask)) {
/*      */       return;
/*      */     }
/*      */     
/*  940 */     simpleTasks_ArmyWidth.add(newTask);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void drawLine(SpriteBatch oSB, int nPosX, int nPosY, int nPosX2, int nPosY2) {
/*  946 */     drawLine(oSB, nPosX, nPosY, 
/*  947 */         (int)Math.ceil(Math.sqrt(((nPosX2 - nPosX) * (nPosX2 - nPosX) + (nPosY - nPosY2) * (nPosY - nPosY2)))), 
/*  948 */         (float)(Math.atan2((nPosY - nPosY2), (-nPosX + nPosX2)) * 180.0D / Math.PI));
/*      */   }
/*      */   
/*      */   public final void drawLine(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, float fAngle) {
/*  952 */     Images.pix.draw(oSB, nPosX, nPosY, nWidth, Images.pix
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  957 */         .getHeight(), fAngle);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawRect(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  965 */     Images.pix.draw(oSB, nPosX, nPosY, nWidth, 1);
/*  966 */     Images.pix.draw(oSB, nPosX, nPosY + nHeight - 1, nWidth, 1);
/*      */     
/*  968 */     Images.pix.draw(oSB, nPosX, nPosY + 1, 1, nHeight - 2);
/*  969 */     Images.pix.draw(oSB, nPosX + nWidth, nPosY, 1, nHeight);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  974 */   public static int boxBGExtraY = CFG.PADDING;
/*      */   
/*      */   public static final void drawLine(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/*  977 */     oSB.setColor(new Color(Colors.HOVER_LINE1.r, Colors.HOVER_LINE1.g, Colors.HOVER_LINE1.b, 1.0F));
/*  978 */     Images.pix.draw(oSB, nPosX, nPosY, nWidth, 1);
/*  979 */     oSB.setColor(new Color(Colors.HOVER_LINE2.r, Colors.HOVER_LINE2.g, Colors.HOVER_LINE2.b, 1.0F));
/*  980 */     Images.pix.draw(oSB, nPosX, nPosY + 1, nWidth, 1);
/*  981 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawMenusBox(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipX) {
/*  985 */     ImageManager.getImage(Images.insideTop).draw2(oSB, nPosX, nPosY, nWidth, nHeight - ImageManager.getImage(Images.insideBot).getHeight(), flipX, false);
/*  986 */     ImageManager.getImage(Images.insideBot).draw2(oSB, nPosX, nPosY + nHeight - ImageManager.getImage(Images.insideBot).getHeight(), nWidth, ImageManager.getImage(Images.insideBot).getHeight(), flipX, false);
/*      */   }
/*      */   
/*      */   public static final void drawMenusBox(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipX, int imageIDTop, int imageIDBot) {
/*  990 */     ImageManager.getImage(imageIDTop).draw2(oSB, nPosX, nPosY, nWidth, nHeight - ImageManager.getImage(imageIDBot).getHeight(), flipX, false);
/*  991 */     ImageManager.getImage(imageIDBot).draw2(oSB, nPosX, nPosY + nHeight - ImageManager.getImage(imageIDBot).getHeight(), nWidth, ImageManager.getImage(imageIDBot).getHeight(), flipX, false);
/*      */   }
/*      */   
/*      */   public static final void drawMenusBoxTopOnly(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipX, int imageIDTop) {
/*  995 */     ImageManager.getImage(imageIDTop).draw2(oSB, nPosX, nPosY, nWidth, nHeight, flipX, false);
/*      */   }
/*      */   
/*      */   public static final void drawBoxCorner(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  999 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.85F));
/*      */     
/* 1001 */     ImageManager.getImage(Images.boxBGLinePix).draw(oSB, nPosX, nPosY, nWidth, nHeight);
/*      */     
/* 1003 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX - boxBGExtraY, nPosY - boxBGExtraY);
/* 1004 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX + nWidth, nPosY - boxBGExtraY, true, false);
/*      */     
/* 1006 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX - boxBGExtraY, nPosY + nHeight, false, true);
/* 1007 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX + nWidth, nPosY + nHeight, true, true);
/*      */     
/* 1009 */     ImageManager.getImage(Images.boxBGLine).draw2(oSB, nPosX - boxBGExtraY, nPosY, boxBGExtraY, nHeight);
/* 1010 */     ImageManager.getImage(Images.boxBGLine).draw2(oSB, nPosX + nWidth, nPosY, boxBGExtraY, nHeight, true, false);
/*      */     
/* 1012 */     ImageManager.getImage(Images.boxBGLineH).draw2(oSB, nPosX, nPosY - boxBGExtraY, nWidth, boxBGExtraY);
/* 1013 */     ImageManager.getImage(Images.boxBGLineH).draw2(oSB, nPosX, nPosY + nHeight, nWidth, boxBGExtraY, false, true);
/*      */     
/* 1015 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBoxCornerAlpha(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 1019 */     ImageManager.getImage(Images.boxBGLinePix).draw(oSB, nPosX, nPosY, nWidth, nHeight);
/*      */     
/* 1021 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX - boxBGExtraY, nPosY - boxBGExtraY);
/* 1022 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX + nWidth, nPosY - boxBGExtraY, true, false);
/*      */     
/* 1024 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX - boxBGExtraY, nPosY + nHeight, false, true);
/* 1025 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX + nWidth, nPosY + nHeight, true, true);
/*      */     
/* 1027 */     ImageManager.getImage(Images.boxBGLine).draw2(oSB, nPosX - boxBGExtraY, nPosY, boxBGExtraY, nHeight);
/* 1028 */     ImageManager.getImage(Images.boxBGLine).draw2(oSB, nPosX + nWidth, nPosY, boxBGExtraY, nHeight, true, false);
/*      */     
/* 1030 */     ImageManager.getImage(Images.boxBGLineH).draw2(oSB, nPosX, nPosY - boxBGExtraY, nWidth, boxBGExtraY);
/* 1031 */     ImageManager.getImage(Images.boxBGLineH).draw2(oSB, nPosX, nPosY + nHeight, nWidth, boxBGExtraY, false, true);
/*      */     
/* 1033 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBoxCornerEmpty(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 1037 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.7F));
/*      */     
/* 1039 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX - boxBGExtraY, nPosY - boxBGExtraY);
/* 1040 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX + nWidth, nPosY - boxBGExtraY, true, false);
/*      */     
/* 1042 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX - boxBGExtraY, nPosY + nHeight, false, true);
/* 1043 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX + nWidth, nPosY + nHeight, true, true);
/*      */     
/* 1045 */     ImageManager.getImage(Images.boxBGLine).draw2(oSB, nPosX - boxBGExtraY, nPosY, boxBGExtraY, nHeight);
/* 1046 */     ImageManager.getImage(Images.boxBGLine).draw2(oSB, nPosX + nWidth, nPosY, boxBGExtraY, nHeight, true, false);
/*      */     
/* 1048 */     ImageManager.getImage(Images.boxBGLineH).draw2(oSB, nPosX, nPosY - boxBGExtraY, nWidth, boxBGExtraY);
/* 1049 */     ImageManager.getImage(Images.boxBGLineH).draw2(oSB, nPosX, nPosY + nHeight, nWidth, boxBGExtraY, false, true);
/*      */     
/* 1051 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/* 1054 */   public static int iBoxCornerX = 0;
/* 1055 */   public static long BOX_CORNER_TIME = 0L;
/* 1056 */   public static long BOX_CORNER_TIMER = 56L;
/*      */ 
/*      */   
/*      */   public static final void drawBoxCorner2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 1060 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 1061 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX - boxBGExtraY, nPosY + nHeight, false, true);
/* 1062 */     ImageManager.getImage(Images.boxBGCorner).draw(oSB, nPosX + nWidth, nPosY + nHeight, true, true);
/*      */     
/* 1064 */     if (BOX_CORNER_TIME <= CFG.currentTimeMillis - BOX_CORNER_TIMER) {
/* 1065 */       BOX_CORNER_TIME = CFG.currentTimeMillis;
/*      */       
/* 1067 */       iBoxCornerX++;
/*      */     } 
/*      */     
/* 1070 */     ImageManager.getImage(Images.boxBGLineH).draw2(oSB, nPosX, nPosY + nHeight, nWidth, boxBGExtraY, -iBoxCornerX, 0, false, true);
/*      */     
/* 1072 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 1073 */     Images.gradientXY.draw(oSB, nPosX - CFG.PADDING, nPosY, nWidth + CFG.PADDING * 2, nHeight);
/* 1074 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 1075 */     Images.gradientXY.draw(oSB, nPosX - CFG.PADDING, nPosY + (int)Math.ceil((nHeight / 2.0F)), nWidth + CFG.PADDING * 2, nHeight / 2);
/* 1076 */     Images.gradientXY.draw(oSB, nPosX - CFG.PADDING, nPosY + (int)Math.ceil((nHeight / 2.0F)), nWidth + CFG.PADDING * 2, nHeight / 2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawBox(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1082 */     drawBox(oSB, Images.boxEdge, nPosX, nPosY, nWidth, nHeight, fAlpha);
/*      */   }
/*      */   
/*      */   public static final void drawBox(SpriteBatch oSB, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1086 */     int iHCeil = (nHeight + 1) / 2;
/* 1087 */     int iHFloor = nHeight / 2;
/*      */ 
/*      */ 
/*      */     
/* 1091 */     Image img = ImageManager.getImage(imageID);
/*      */     
/* 1093 */     nWidth = Math.max(nWidth, img.getWidth() * 2);
/*      */     
/* 1095 */     img.draw2(oSB, nPosX, nPosY, nWidth - img.getWidth(), iHCeil);
/* 1096 */     img.draw2(oSB, nPosX + nWidth - img.getWidth(), nPosY, img.getWidth(), iHCeil, true);
/* 1097 */     img.draw2(oSB, nPosX, nPosY + iHCeil, nWidth - img.getWidth(), iHFloor, false, true);
/* 1098 */     img.draw2(oSB, nPosX + nWidth - img.getWidth(), nPosY + iHCeil, img.getWidth(), iHFloor, true, true);
/*      */     
/* 1100 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBox(SpriteBatch oSB, Image img, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1104 */     int iHCeil = (nHeight + 1) / 2;
/* 1105 */     int iHFloor = nHeight / 2;
/*      */ 
/*      */ 
/*      */     
/* 1109 */     nWidth = Math.max(nWidth, img.getWidth() * 2);
/*      */     
/* 1111 */     img.draw2(oSB, nPosX, nPosY, nWidth - img.getWidth(), iHCeil);
/* 1112 */     img.draw2(oSB, nPosX + nWidth - img.getWidth(), nPosY, img.getWidth(), iHCeil, true);
/* 1113 */     img.draw2(oSB, nPosX, nPosY + iHCeil, nWidth - img.getWidth(), iHFloor, false, true);
/* 1114 */     img.draw2(oSB, nPosX + nWidth - img.getWidth(), nPosY + iHCeil, img.getWidth(), iHFloor, true, true);
/*      */     
/* 1116 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBoxProgress(SpriteBatch oSB, Image img, int nPosX, int nPosY, int nWidth, int nHeight, int maxWidth) {
/* 1120 */     int iHCeil = (nHeight + 1) / 2;
/* 1121 */     int iHFloor = nHeight / 2;
/*      */ 
/*      */ 
/*      */     
/* 1125 */     if (img.getWidth() * 2 > nWidth) {
/* 1126 */       img.draw2(oSB, nPosX, nPosY, nWidth, iHCeil);
/* 1127 */       img.draw2(oSB, nPosX, nPosY + iHCeil, nWidth, iHFloor, false, true);
/*      */     } else {
/*      */       
/* 1130 */       img.draw2(oSB, nPosX, nPosY, nWidth - img.getWidth(), iHCeil);
/* 1131 */       img.draw2(oSB, nPosX + nWidth - img.getWidth(), nPosY, img.getWidth(), iHCeil, true);
/* 1132 */       img.draw2(oSB, nPosX, nPosY + iHCeil, nWidth - img.getWidth(), iHFloor, false, true);
/* 1133 */       img.draw2(oSB, nPosX + nWidth - img.getWidth(), nPosY + iHCeil, img.getWidth(), iHFloor, true, true);
/*      */     } 
/*      */     
/* 1136 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void drawBoxTOP(SpriteBatch oSB, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1141 */     ImageManager.getImage(imageID).draw2(oSB, nPosX, nPosY, nWidth - ImageManager.getImage(imageID).getWidth(), nHeight);
/* 1142 */     ImageManager.getImage(imageID).draw2(oSB, nPosX + nWidth - ImageManager.getImage(imageID).getWidth(), nPosY, ImageManager.getImage(imageID).getWidth(), nHeight, true);
/*      */     
/* 1144 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBoxTOP(SpriteBatch oSB, Image img, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1148 */     img.draw2(oSB, nPosX, nPosY, nWidth - img.getWidth(), nHeight);
/* 1149 */     img.draw2(oSB, nPosX + nWidth - img.getWidth(), nPosY, img.getWidth(), nHeight, true);
/*      */     
/* 1151 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBoxBOT(SpriteBatch oSB, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1155 */     ImageManager.getImage(imageID).draw2(oSB, nPosX, nPosY, nWidth - ImageManager.getImage(imageID).getWidth(), nHeight, false, true);
/* 1156 */     ImageManager.getImage(imageID).draw2(oSB, nPosX + nWidth - ImageManager.getImage(imageID).getWidth(), nPosY, ImageManager.getImage(imageID).getWidth(), nHeight, true, true);
/*      */     
/* 1158 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBoxBOT(SpriteBatch oSB, Image img, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1162 */     img.draw2(oSB, nPosX, nPosY, nWidth - img.getWidth(), nHeight, false, true);
/* 1163 */     img.draw2(oSB, nPosX + nWidth - img.getWidth(), nPosY, img.getWidth(), nHeight, true, true);
/*      */     
/* 1165 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBlueBox(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 1169 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_INFO.r, Colors.COLOR_GRADIENT_BG_INFO.g, Colors.COLOR_GRADIENT_BG_INFO.b, 0.9F));
/* 1170 */     Images.pix.draw(oSB, nPosX, nPosY, nWidth, nHeight);
/* 1171 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_INFO.r, Colors.COLOR_GRADIENT_OVER_INFO.g, Colors.COLOR_GRADIENT_OVER_INFO.b, 0.5F));
/* 1172 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY, nWidth, nHeight);
/* 1173 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_INFO.r, Colors.COLOR_GRADIENT_OVER_INFO.g, Colors.COLOR_GRADIENT_OVER_INFO.b, 0.25F));
/* 1174 */     Images.gradientXY.draw(oSB, nPosX, nPosY, nWidth, nHeight);
/*      */     
/* 1176 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_INFO.r, Colors.COLOR_GRADIENT_OVER_INFO.g, Colors.COLOR_GRADIENT_OVER_INFO.b, 1.0F));
/* 1177 */     Images.gradientFull.draw(oSB, nPosX, nPosY + 1, nWidth, 1);
/* 1178 */     Images.gradientFull.draw(oSB, nPosX, nPosY + nHeight - 2, nWidth, 1);
/*      */     
/* 1180 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 1181 */     Images.gradientFull.draw(oSB, nPosX, nPosY, nWidth, 1);
/* 1182 */     Images.gradientFull.draw(oSB, nPosX, nPosY + nHeight - 1, nWidth, 1);
/*      */     
/* 1184 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBox2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1188 */     Images.pix.draw2(oSB, nPosX, nPosY, nWidth, 1);
/* 1189 */     Images.pix.draw2(oSB, nPosX + nWidth - 1, nPosY + 1, 1, nHeight - 2);
/* 1190 */     Images.pix.draw2(oSB, nPosX, nPosY + 1, 1, nHeight - 2);
/* 1191 */     Images.pix.draw2(oSB, nPosX, nPosY + nHeight - 1, nWidth, 1);
/*      */     
/* 1193 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBoxLineFrame(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, Color color) {
/* 1197 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 1198 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY, nWidth, CFG.PADDING + CFG.PADDING / 2);
/* 1199 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + nHeight - CFG.PADDING - CFG.PADDING / 2, nWidth, CFG.PADDING + CFG.PADDING / 2, false, true);
/* 1200 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 1201 */     Images.gradientXY.draw(oSB, nPosX, nPosY, nWidth, CFG.PADDING + CFG.PADDING / 2, false, true);
/* 1202 */     Images.gradientXY.draw(oSB, nPosX, nPosY + nHeight - CFG.PADDING - CFG.PADDING / 2, nWidth, CFG.PADDING + CFG.PADDING / 2);
/*      */     
/* 1204 */     oSB.setColor(color);
/* 1205 */     Images.pix.draw2(oSB, nPosX, nPosY, nWidth, 1);
/* 1206 */     Images.pix.draw2(oSB, nPosX + nWidth - 1, nPosY + 1, 1, nHeight - 2);
/* 1207 */     Images.pix.draw2(oSB, nPosX, nPosY + 1, 1, nHeight - 2);
/* 1208 */     Images.pix.draw2(oSB, nPosX, nPosY + nHeight - 1, nWidth, 1);
/*      */     
/* 1210 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBoxHover(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1214 */     drawBoxHover(oSB, Images.boxEdge, nPosX, nPosY, nWidth, nHeight, fAlpha);
/*      */   }
/*      */   
/*      */   public static final void drawBoxHover(SpriteBatch oSB, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, float fAlpha) {
/* 1218 */     int iHCeil = (int)Math.ceil((nHeight / 2.0F));
/* 1219 */     int iHFloor = (int)Math.floor((nHeight / 2.0F));
/*      */     
/* 1221 */     ImageManager.getImage(imageID).draw2(oSB, nPosX, nPosY, nWidth - ImageManager.getImage(imageID).getWidth(), iHCeil);
/* 1222 */     ImageManager.getImage(imageID).draw2(oSB, nPosX + nWidth - ImageManager.getImage(imageID).getWidth(), nPosY, ImageManager.getImage(imageID).getWidth(), iHCeil, true);
/* 1223 */     ImageManager.getImage(imageID).draw2(oSB, nPosX, nPosY + iHCeil, nWidth - ImageManager.getImage(imageID).getWidth(), iHFloor, false, true);
/* 1224 */     ImageManager.getImage(imageID).draw2(oSB, nPosX + nWidth - ImageManager.getImage(imageID).getWidth(), nPosY + iHCeil, ImageManager.getImage(imageID).getWidth(), iHFloor, true, true);
/*      */     
/* 1226 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.05F * fAlpha));
/* 1227 */     ImageManager.getImage(Images.noise).draw2(oSB, nPosX, nPosY, nWidth, nHeight);
/*      */     
/* 1229 */     oSB.setColor(new Color(Colors.HOVER_LINE2.r, Colors.HOVER_LINE2.g, Colors.HOVER_LINE2.b, Colors.HOVER_LINE2.a * fAlpha));
/* 1230 */     Images.gradientFull.draw(oSB, nPosX + 1, nPosY + 1, nWidth - 2, 1);
/* 1231 */     Images.gradientFull.draw(oSB, nPosX + 1, nPosY + nHeight - 2, nWidth - 2, 1);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1237 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   public static final void drawBox_EDGE_TOP_LR(SpriteBatch oSB, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 1241 */     ImageManager.getImage(imageID).draw2(oSB, nPosX, nPosY, nWidth - ImageManager.getImage(imageID).getWidth(), nHeight);
/* 1242 */     ImageManager.getImage(imageID).draw2(oSB, nPosX + nWidth - ImageManager.getImage(imageID).getWidth(), nPosY, ImageManager.getImage(imageID).getWidth(), nHeight, true);
/*      */   }
/*      */   
/*      */   public static final void drawBox_EDGE_TOP_LR(SpriteBatch oSB, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipY) {
/* 1246 */     ImageManager.getImage(imageID).draw2(oSB, nPosX, nPosY, nWidth - ImageManager.getImage(imageID).getWidth(), nHeight, false, flipY);
/* 1247 */     ImageManager.getImage(imageID).draw2(oSB, nPosX + nWidth - ImageManager.getImage(imageID).getWidth(), nPosY, ImageManager.getImage(imageID).getWidth(), nHeight, true, flipY);
/*      */   }
/*      */   
/*      */   public static final void drawBox_EDGE_LorR(SpriteBatch oSB, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipX, boolean flipY) {
/* 1251 */     ImageManager.getImage(imageID).draw2(oSB, nPosX, nPosY, nWidth, nHeight, flipX, flipY);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getDarker(int iColor, int iMod) {
/* 1257 */     return Math.round(Math.max(0, iColor - iMod));
/*      */   }
/*      */   
/*      */   public static final Color getDarker(Color nColor, int iMod, float nAlpha) {
/* 1261 */     return new Color(Math.round(Math.max(0.0F, nColor.r * 255.0F - iMod) / 255.0F), Math.round(Math.max(0.0F, nColor.g * 255.0F - iMod) / 255.0F), Math.round(Math.max(0.0F, nColor.b * 255.0F - iMod) / 255.0F), nAlpha);
/*      */   }
/*      */   
/*      */   public static final float getColorStep(int iOld, int iNew, int iColorStepID, int numOfSteps) {
/* 1265 */     return (iOld + ((iOld > iNew) ? (((iNew - iOld) * iColorStepID) / numOfSteps) : (((iNew - iOld) * iColorStepID) / numOfSteps))) / 255.0F;
/*      */   }
/*      */   
/*      */   public static final Color getColorStep(Color iOld, Color iNew, int iColorStepID, int numOfSteps, float fAlpha) {
/* 1269 */     return new Color(iOld.r + (
/* 1270 */         (iOld.r > iNew.r) ? ((iNew.r - iOld.r) * iColorStepID / numOfSteps) : ((iNew.r - iOld.r) * iColorStepID / numOfSteps)), iOld.g + (
/* 1271 */         (iOld.g > iNew.g) ? ((iNew.g - iOld.g) * iColorStepID / numOfSteps) : ((iNew.g - iOld.g) * iColorStepID / numOfSteps)), iOld.b + (
/* 1272 */         (iOld.b > iNew.b) ? ((iNew.b - iOld.b) * iColorStepID / numOfSteps) : ((iNew.b - iOld.b) * iColorStepID / numOfSteps)), fAlpha);
/*      */   }
/*      */ 
/*      */   
/*      */   public static final Color getColorStep_WithAlpha(Color iOld, Color iNew, int iColorStepID, int numOfSteps) {
/* 1277 */     return new Color(iOld.r + (
/* 1278 */         (iOld.r > iNew.r) ? ((iNew.r - iOld.r) * iColorStepID / numOfSteps) : ((iNew.r - iOld.r) * iColorStepID / numOfSteps)), iOld.g + (
/* 1279 */         (iOld.g > iNew.g) ? ((iNew.g - iOld.g) * iColorStepID / numOfSteps) : ((iNew.g - iOld.g) * iColorStepID / numOfSteps)), iOld.b + (
/* 1280 */         (iOld.b > iNew.b) ? ((iNew.b - iOld.b) * iColorStepID / numOfSteps) : ((iNew.b - iOld.b) * iColorStepID / numOfSteps)), iOld.a + (
/* 1281 */         (iOld.a > iNew.a) ? ((iNew.a - iOld.a) * iColorStepID / numOfSteps) : ((iNew.a - iOld.a) * iColorStepID / numOfSteps)));
/*      */   }
/*      */ 
/*      */   
/*      */   public static final Color getColorMixed(Color iOld, Color iNew) {
/* 1286 */     float tA = 1.0F - (1.0F - iOld.a) * (1.0F - iNew.a);
/*      */     
/* 1288 */     return new Color(iNew.r * iNew.a / tA + iOld.r * iOld.a * (1.0F - iNew.a) / tA, iNew.g * iNew.a / tA + iOld.g * iOld.a * (1.0F - iNew.a) / tA, iNew.b * iNew.a / tA + iOld.b * iOld.a * (1.0F - iNew.a) / tA, iOld.a);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1297 */   public static GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1302 */   public static String charset = "";
/*      */   
/* 1304 */   public static List<BitmapFont> fontMain = new ArrayList<>();
/* 1305 */   public static int fontMainSize = 0;
/*      */   
/*      */   public static BitmapFont fontArmy_GlyphLayout;
/*      */   
/* 1309 */   public static List<BitmapFont> fontBorder = new ArrayList<>();
/* 1310 */   public static int fontBorderSize = 0;
/*      */   
/*      */   public static final void clearFonts() {
/* 1313 */     for (int i = 0; i < fontMainSize; i++) {
/* 1314 */       ((BitmapFont)fontMain.get(i)).dispose();
/* 1315 */       fontMain.set(i, null);
/*      */     } 
/* 1317 */     fontMain.clear();
/* 1318 */     fontMainSize = 0;
/*      */   }
/*      */   
/*      */   public static final void loadFont(String sFont, String charset, int fontSize) {
/* 1322 */     FreeTypeFontGenerator generator = null;
/*      */     
/* 1324 */     if (fontSize < 0) {
/* 1325 */       fontSize = (int)(GameValues.value.DEFAULT_FONT_SIZE * CFG.GUI_SCALE);
/*      */     }
/*      */     
/*      */     try {
/* 1329 */       generator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/" + sFont));
/* 1330 */     } catch (Exception ex) {
/* 1331 */       generator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/Roboto-Bold.ttf"));
/*      */     } 
/*      */     
/* 1334 */     FreeTypeFontGenerator.FreeTypeFontParameter params = new FreeTypeFontGenerator.FreeTypeFontParameter();
/*      */     
/* 1336 */     params.characters = charset;
/* 1337 */     params.size = Math.max(fontSize, 6);
/* 1338 */     params.color = Color.WHITE;
/* 1339 */     params.minFilter = Texture.TextureFilter.Linear;
/* 1340 */     params.magFilter = Texture.TextureFilter.Linear;
/*      */     
/* 1342 */     fontMain.add(generator.generateFont(params));
/* 1343 */     fontMainSize = fontMain.size();
/* 1344 */     generator.dispose();
/*      */   }
/*      */   
/*      */   public static final void loadFontArmy_GlyphLayout(String sFont, String charset, int fontSize) {
/* 1348 */     FreeTypeFontGenerator generator = null;
/*      */     
/* 1350 */     if (fontSize < 0) {
/* 1351 */       fontSize = (int)(GameValues.value.DEFAULT_FONT_SIZE * CFG.GUI_SCALE);
/*      */     }
/*      */     
/*      */     try {
/* 1355 */       generator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/" + sFont));
/* 1356 */     } catch (Exception ex) {
/* 1357 */       generator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/Roboto-Bold.ttf"));
/*      */     } 
/*      */     
/* 1360 */     FreeTypeFontGenerator.FreeTypeFontParameter params = new FreeTypeFontGenerator.FreeTypeFontParameter();
/*      */     
/* 1362 */     params.characters = charset;
/* 1363 */     params.size = Math.max(fontSize, 6);
/* 1364 */     params.color = Color.WHITE;
/* 1365 */     params.minFilter = Texture.TextureFilter.Linear;
/* 1366 */     params.magFilter = Texture.TextureFilter.Linear;
/*      */     
/* 1368 */     fontArmy_GlyphLayout = generator.generateFont(params);
/* 1369 */     generator.dispose();
/*      */   }
/*      */   
/*      */   public static final synchronized void loadFont_UpdateTextHeight() {
/* 1373 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */     
/* 1375 */     glyphLayout.setText(fontMain.get(0), "AaBbCcDdEeFfGgHhIiJjKkLlMmNnOoPpQqRrSsTtUuVvWwXxYyZz1234567890");
/* 1376 */     CFG.TEXT_HEIGHT = (int)glyphLayout.height;
/*      */     
/* 1378 */     ProvinceDrawArmy.updateArmyHeight();
/*      */   }
/*      */   
/*      */   public static final synchronized void loadFont_UpdateTextHeightSmall() {
/* 1382 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */     
/* 1384 */     glyphLayout.setText(fontMain.get(CFG.FONT_BOLD_SMALL), "AaBbCcDdEeFfGgHhIiJjKkLlMmNnOoPpQqRrSsTtUuVvWwXxYyZz1234567890");
/* 1385 */     CFG.TEXT_HEIGHT_SMALL = (int)glyphLayout.height;
/*      */   }
/*      */   
/*      */   public static final void loadFontBorder(String sFont, String charset) {
/* 1389 */     FreeTypeFontGenerator generator = null;
/*      */     
/*      */     try {
/* 1392 */       generator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/" + sFont));
/* 1393 */     } catch (Exception ex) {
/* 1394 */       generator = new FreeTypeFontGenerator(FileManager.loadFile("game/fonts/Roboto-Bold.ttf"));
/*      */     } 
/*      */     
/* 1397 */     FreeTypeFontGenerator.FreeTypeFontParameter params = new FreeTypeFontGenerator.FreeTypeFontParameter();
/*      */     
/* 1399 */     params.characters = charset;
/* 1400 */     params.size = Game.settingsManager.FONT_BORDER_SIZE;
/* 1401 */     params.color = new Color(Game.settingsManager.civNamesFontColor_R, Game.settingsManager.civNamesFontColor_G, Game.settingsManager.civNamesFontColor_B, Game.settingsManager.civNamesFontColor_A);
/* 1402 */     params.minFilter = Texture.TextureFilter.Linear;
/* 1403 */     params.magFilter = Texture.TextureFilter.Linear;
/* 1404 */     params.kerning = false;
/*      */     
/* 1406 */     params.borderColor = new Color(Game.settingsManager.civNamesFontColorBorder_R, Game.settingsManager.civNamesFontColorBorder_G, Game.settingsManager.civNamesFontColorBorder_B, Game.settingsManager.civNamesFontColorBorder_A);
/* 1407 */     params.borderWidth = Game.settingsManager.FONT_BORDER_WIDTH_OF_BORDER;
/*      */     
/* 1409 */     fontBorder.add(generator.generateFont(params));
/* 1410 */     fontBorderSize = fontBorder.size();
/*      */     
/* 1412 */     ((BitmapFont)fontBorder.get(0)).setFixedWidthGlyphs(charset);
/* 1413 */     generator.dispose();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadFontBorder2(String sFont, String charset) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawText_CacheBegin(int fontID, Color color) {
/* 1447 */     ((BitmapFont)fontMain.get(fontID)).getCache().clear();
/*      */     
/* 1449 */     ((BitmapFont)fontMain.get(fontID)).setColor(color);
/*      */   }
/*      */   
/*      */   public static final void drawText_Cache(int fontID, String sText, int nPosX, int nPosY) {
/*      */     try {
/* 1454 */       if (sText != null) {
/* 1455 */         ((BitmapFont)fontMain.get(fontID)).getCache().addText(sText, nPosX, -nPosY);
/*      */       }
/* 1457 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawText_CacheEnd(SpriteBatch oSB, int fontID) {
/* 1463 */     ((BitmapFont)fontMain.get(fontID)).getCache().draw((Batch)oSB);
/* 1464 */     ((BitmapFont)fontMain.get(fontID)).getCache().clear();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawText(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color) {
/* 1470 */     drawText(oSB, 0, sText, nPosX, nPosY, color);
/*      */   }
/*      */   
/*      */   public static final void drawText(SpriteBatch oSB, int fontID, String sText, int nPosX, int nPosY, Color color) {
/*      */     try {
/* 1475 */       if (sText != null) {
/* 1476 */         ((BitmapFont)fontMain.get(fontID)).setColor(color);
/* 1477 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, nPosX, -nPosY);
/*      */       } 
/* 1479 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawText(SpriteBatch oSB, String sText, float fontScale, int nPosX, int nPosY, Color color) {
/* 1485 */     drawText(oSB, 0, sText, fontScale, nPosX, nPosY, color);
/*      */   }
/*      */   
/*      */   public static final void drawText(SpriteBatch oSB, int fontID, String sText, float fontScale, int nPosX, int nPosY, Color color) {
/*      */     try {
/* 1490 */       if (sText != null) {
/* 1491 */         setFontScale(fontScale);
/*      */         
/* 1493 */         ((BitmapFont)fontMain.get(fontID)).setColor(color);
/* 1494 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, nPosX, -nPosY);
/*      */         
/* 1496 */         resetFontScale();
/*      */       } 
/* 1498 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawTextWithShadow(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color) {
/* 1504 */     drawTextWithShadow(oSB, 0, sText, nPosX, nPosY, color);
/*      */   }
/*      */   
/*      */   public static final void drawTextWithShadow(SpriteBatch oSB, int fontID, String sText, int nPosX, int nPosY, Color color) {
/*      */     try {
/* 1509 */       if (sText != null) {
/* 1510 */         ((BitmapFont)fontMain.get(fontID)).setColor(new Color(0.0F, 0.0F, 0.0F, 0.7F));
/* 1511 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, (nPosX - 1), (-nPosY - 1));
/*      */         
/* 1513 */         ((BitmapFont)fontMain.get(fontID)).setColor(color);
/* 1514 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, nPosX, -nPosY);
/*      */       } 
/* 1516 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawTextWithShadowScale(SpriteBatch oSB, int fontID, String sText, int nPosX, int nPosY, Color color, float fScale) {
/*      */     try {
/* 1523 */       if (sText != null) {
/* 1524 */         ((BitmapFont)fontMain.get(fontID)).getData().setScale(fScale);
/*      */         
/* 1526 */         ((BitmapFont)fontMain.get(fontID)).setColor(new Color(0.0F, 0.0F, 0.0F, 0.7F));
/* 1527 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, (nPosX - 1), (-nPosY - 1));
/*      */         
/* 1529 */         ((BitmapFont)fontMain.get(fontID)).setColor(color);
/* 1530 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, nPosX, -nPosY);
/*      */         
/* 1532 */         ((BitmapFont)fontMain.get(fontID)).getData().setScale(1.0F);
/*      */       } 
/* 1534 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawTextWithShadowRotated(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color, float rotate) {
/* 1540 */     drawTextWithShadowRotated(oSB, 0, sText, nPosX, nPosY, color, rotate);
/*      */   }
/*      */   
/*      */   public static final void drawTextWithShadowRotated(SpriteBatch oSB, int fontID, String sText, int nPosX, int nPosY, Color color, float rotate) {
/* 1544 */     if (sText != null) {
/* 1545 */       Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
/*      */       
/*      */       try {
/* 1548 */         Matrix4 mx4Font = new Matrix4();
/* 1549 */         mx4Font.rotate(textRotatedVector3, rotate);
/* 1550 */         mx4Font.setTranslation(nPosX, -nPosY, 0.0F);
/*      */         
/* 1552 */         oSB.setTransformMatrix(mx4Font);
/* 1553 */         ((BitmapFont)fontMain.get(fontID)).setColor(new Color(0.0F, 0.0F, 0.0F, 0.7F));
/* 1554 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, -1.0F, -1.0F);
/*      */         
/* 1556 */         ((BitmapFont)fontMain.get(fontID)).setColor(color);
/* 1557 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, 0.0F, 0.0F);
/* 1558 */       } catch (Exception exception) {
/*      */       
/*      */       } finally {
/* 1561 */         oSB.setTransformMatrix(oldTransformMatrix);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawTextRotated(SpriteBatch oSB, String sText, int nPosX, int nPosY, Color color, float rotate) {
/* 1567 */     drawTextRotated(oSB, 0, sText, nPosX, nPosY, color, rotate);
/*      */   }
/*      */   
/*      */   public static final void drawTextRotated(SpriteBatch oSB, int fontID, String sText, int nPosX, int nPosY, Color color, float rotate) {
/* 1571 */     if (sText != null) {
/* 1572 */       Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
/*      */       
/*      */       try {
/* 1575 */         Matrix4 mx4Font = new Matrix4();
/* 1576 */         mx4Font.rotate(new Vector3(0.0F, 0.0F, 1.0F), rotate);
/* 1577 */         mx4Font.setTranslation(nPosX, -nPosY, 0.0F);
/*      */         
/* 1579 */         oSB.setTransformMatrix(mx4Font);
/*      */         
/* 1581 */         ((BitmapFont)fontMain.get(fontID)).setColor(color);
/* 1582 */         ((BitmapFont)fontMain.get(fontID)).draw((Batch)oSB, sText, 0.0F, 0.0F);
/* 1583 */       } catch (Exception exception) {
/*      */       
/*      */       } finally {
/* 1586 */         oSB.setTransformMatrix(oldTransformMatrix);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/* 1593 */   public static final Vector3 textRotatedVector3 = new Vector3(0.0F, 0.0F, 1.0F);
/*      */   
/*      */   public static final synchronized void drawTextRotatedBorder(SpriteBatch oSB, int nFontID, String sText, int nPosX, int nPosY, Color color, float rotate) {
/* 1596 */     if (sText != null) {
/* 1597 */       Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
/*      */       
/*      */       try {
/* 1600 */         Matrix4 mx4Font = new Matrix4();
/*      */         
/* 1602 */         mx4Font.rotate(textRotatedVector3, rotate);
/* 1603 */         mx4Font.setTranslation(nPosX, -nPosY, 0.0F);
/*      */         
/* 1605 */         oSB.setTransformMatrix(mx4Font);
/*      */         
/* 1607 */         ((BitmapFont)fontBorder.get(nFontID)).setColor(color);
/* 1608 */         ((BitmapFont)fontBorder.get(nFontID)).draw((Batch)oSB, sText, 0.0F, 0.0F);
/* 1609 */       } catch (Exception exception) {
/*      */       
/*      */       } finally {
/* 1612 */         oSB.setTransformMatrix(oldTransformMatrix);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final synchronized void drawTextRotatedBorder_2(SpriteBatch oSB, int nFontID, String sText, int nPosX, int nPosY, Color color, float rotate) {
/*      */     try {
/* 1619 */       if (sText != null) {
/*      */         try {
/* 1621 */           Matrix4 mx4Font = new Matrix4();
/*      */           
/* 1623 */           mx4Font.rotate(textRotatedVector3, rotate);
/* 1624 */           mx4Font.setTranslation(nPosX, -nPosY, 0.0F);
/*      */           
/* 1626 */           oSB.setTransformMatrix(mx4Font);
/*      */           
/* 1628 */           ((BitmapFont)fontBorder.get(nFontID)).setColor(color);
/* 1629 */           ((BitmapFont)fontBorder.get(nFontID)).draw((Batch)oSB, sText, 0.0F, 0.0F);
/* 1630 */         } catch (Exception exception) {}
/*      */       
/*      */       }
/*      */     }
/* 1634 */     catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final synchronized void drawTextRotatedBorder_2(SpriteBatch oSB, int nFontID, String sText, int nPosX, int nPosY, float rotate) {
/*      */     try {
/* 1641 */       if (sText != null) {
/*      */         try {
/* 1643 */           Matrix4 mx4Font = new Matrix4();
/*      */           
/* 1645 */           mx4Font.rotate(textRotatedVector3, rotate);
/* 1646 */           mx4Font.setTranslation(nPosX, -nPosY, 0.0F);
/*      */           
/* 1648 */           oSB.setTransformMatrix(mx4Font);
/*      */           
/* 1650 */           ((BitmapFont)fontBorder.get(nFontID)).draw((Batch)oSB, sText, 0.0F, 0.0F);
/* 1651 */         } catch (Exception exception) {}
/*      */       
/*      */       }
/*      */     }
/* 1655 */     catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final synchronized void drawTextRotatedBorder(SpriteBatch oSB, int nFontID, String sText, int nPosX, int nPosY, Matrix4 mx4Font) {
/*      */     try {
/* 1662 */       if (sText != null) {
/* 1663 */         mx4Font.setTranslation(nPosX, -nPosY, 0.0F);
/*      */         
/* 1665 */         oSB.setTransformMatrix(mx4Font);
/*      */         
/* 1667 */         ((BitmapFont)fontBorder.get(nFontID)).draw((Batch)oSB, sText, 0.0F, 0.0F);
/*      */       } 
/* 1669 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final synchronized void drawTextBorder(SpriteBatch oSB, int nFontID, String sText, int nPosX, int nPosY) {
/* 1675 */     Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
/*      */     
/*      */     try {
/* 1678 */       if (sText != null) {
/* 1679 */         Matrix4 mx4Font = new Matrix4();
/*      */         
/* 1681 */         mx4Font.setTranslation(nPosX, -nPosY, 0.0F);
/*      */         
/* 1683 */         oSB.setTransformMatrix(mx4Font);
/*      */         
/* 1685 */         ((BitmapFont)fontBorder.get(nFontID)).draw((Batch)oSB, sText, 0.0F, 0.0F);
/*      */       } 
/* 1687 */     } catch (Exception exception) {
/*      */     
/*      */     } finally {
/* 1690 */       oSB.setTransformMatrix(oldTransformMatrix);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final int getTextWidth(String sText) {
/* 1697 */     return getTextWidth(sText, 0);
/*      */   }
/*      */   
/*      */   public static final synchronized int getTextWidth(String sText, int fontID) {
/* 1701 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */     
/* 1703 */     glyphLayout.setText(fontMain.get(fontID), sText);
/* 1704 */     return (int)glyphLayout.width;
/*      */   }
/*      */   
/*      */   public static final int getTextHeight(String sText) {
/* 1708 */     return getTextHeight(sText, 0);
/*      */   }
/*      */   
/*      */   public static final synchronized int getTextHeight(String sText, int fontID) {
/* 1712 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */     
/* 1714 */     glyphLayout.setText(fontMain.get(fontID), sText);
/* 1715 */     return (int)glyphLayout.height;
/*      */   }
/*      */   
/*      */   public static final XY getText_WidthHeight(String sText) {
/* 1719 */     return getText_WidthHeight(sText, 0);
/*      */   }
/*      */   
/*      */   public static final synchronized XY getText_WidthHeight(String sText, int fontID) {
/* 1723 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */     
/* 1725 */     glyphLayout.setText(fontMain.get(fontID), sText);
/*      */     
/* 1727 */     return new XY((int)glyphLayout.width, (int)glyphLayout.height);
/*      */   }
/*      */   
/*      */   public static final XY getText_WidthHeight(String sText, float fFontScale) {
/* 1731 */     return getText_WidthHeight(sText, 0, fFontScale);
/*      */   }
/*      */   
/*      */   public static final synchronized XY getText_WidthHeight(String sText, int fontID, float fFontScale) {
/* 1735 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */     
/* 1737 */     glyphLayout.setText(fontMain.get(fontID), sText);
/*      */     
/* 1739 */     return new XY((int)(glyphLayout.width * fFontScale), (int)(glyphLayout.height * fFontScale));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void setFontScale(float fontScale) {
/* 1745 */     for (int i = 0; i < fontMainSize; i++) {
/* 1746 */       ((BitmapFont)fontMain.get(i)).getData().setScale(fontScale);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void resetFontScale() {
/* 1751 */     for (int i = 0; i < fontMainSize; i++) {
/* 1752 */       ((BitmapFont)fontMain.get(i)).getData().setScale(1.0F);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void resetFontMainScale() {
/* 1757 */     setFontMainScale(1.0F);
/*      */   }
/*      */   
/*      */   public final void setFontMainScale(float fontScale) {
/* 1761 */     setFontMainScale(fontScale, 0);
/*      */   }
/*      */   
/*      */   public final void setFontMainScale(float fontScale, int fontID) {
/* 1765 */     ((BitmapFont)fontMain.get(fontID)).getData().setScale(fontScale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void resize(int width, int height) {
/* 1772 */     viewport.update(width, height, false);
/*      */   }
/*      */   
/*      */   public void dispose() {
/* 1776 */     this.oSB.dispose();
/*      */     int i;
/* 1778 */     for (i = 0; i < fontMain.size(); i++) {
/* 1779 */       ((BitmapFont)fontMain.get(i)).dispose();
/*      */     }
/*      */     
/* 1782 */     for (i = 0; i < fontBorder.size(); i++) {
/* 1783 */       ((BitmapFont)fontBorder.get(i)).dispose();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1790 */   public static String sLoadingText = "";
/* 1791 */   public static int iLoadingTextWidth = 0;
/*      */   
/* 1793 */   public static long loadingTime = 0L;
/*      */   public static final int LOADING_CHANGE_TEXT_TIME = 4000;
/*      */   
/*      */   public static final void drawLoading(SpriteBatch oSB, int iTranslateX, int iTranslateY, float nProgress) {
/* 1797 */     int nPosX = iTranslateX;
/* 1798 */     int nPosY = iTranslateY;
/*      */     
/* 1800 */     int nHeight = ImageManager.getImage(Images.logo).getHeight() + CFG.BUTTON_HEIGHT * 2;
/*      */     
/* 1802 */     if (CFG.currentTimeMillis - 4000L > loadingTime) {
/*      */       try {
/* 1804 */         sLoadingText = Game.lang.getLoading("L" + Game.oR.nextInt(Game.lang.iLoading_NumOfTexts)) + "..";
/* 1805 */         loadingTime = CFG.currentTimeMillis;
/*      */         
/* 1807 */         GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */         
/* 1809 */         glyphLayout.setText(fontMain.get(CFG.FONT_REGULAR), sLoadingText);
/* 1810 */         iLoadingTextWidth = (int)glyphLayout.width;
/* 1811 */       } catch (Exception ex) {
/* 1812 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */     
/* 1816 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
/* 1817 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.TEXT_HEIGHT - CFG.PADDING * 11, CFG.GAME_WIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 6);
/*      */     
/* 1819 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/* 1820 */     Images.gradientXY.draw(oSB, iTranslateX + CFG.GAME_WIDTH / 2 - (iLoadingTextWidth + CFG.PADDING * 6) / 2, iTranslateY + CFG.GAME_HEIGHT - CFG.TEXT_HEIGHT - CFG.PADDING * 11, iLoadingTextWidth + CFG.PADDING * 6, CFG.TEXT_HEIGHT + CFG.PADDING * 6);
/*      */     
/* 1822 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.65F));
/* 1823 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.TEXT_HEIGHT - CFG.PADDING * 11 + 1, CFG.GAME_WIDTH, 1);
/* 1824 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY + CFG.GAME_HEIGHT - CFG.TEXT_HEIGHT - CFG.PADDING * 11 + CFG.TEXT_HEIGHT + CFG.PADDING * 6 - 2, CFG.GAME_WIDTH, 1);
/* 1825 */     drawText(oSB, CFG.FONT_REGULAR, sLoadingText, iTranslateX + CFG.GAME_WIDTH / 2 - iLoadingTextWidth / 2, iTranslateY + CFG.GAME_HEIGHT - CFG.TEXT_HEIGHT - CFG.PADDING * 8, new Color(Colors.COLOR_LOGO.r, Colors.COLOR_LOGO.g, Colors.COLOR_LOGO.b, 0.75F));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1842 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.15F));
/* 1843 */     ImageManager.getImage(Images.logo).draw(oSB, iTranslateX + CFG.GAME_WIDTH / 2 - ImageManager.getImage(Images.logo).getWidth() / 2, iTranslateY + CFG.GAME_HEIGHT - CFG.TEXT_HEIGHT - CFG.PADDING * 14 - ImageManager.getImage(Images.logo).getHeight());
/* 1844 */     oSB.setColor(Color.WHITE);
/*      */     
/* 1846 */     ImageManager.getImage(Images.logo).draw2(oSB, iTranslateX + CFG.GAME_WIDTH / 2 - ImageManager.getImage(Images.logo).getWidth() / 2, iTranslateY + CFG.GAME_HEIGHT - CFG.TEXT_HEIGHT - CFG.PADDING * 14 - ImageManager.getImage(Images.logo).getHeight(), Math.min(ImageManager.getImage(Images.logo).getWidth(), (int)(ImageManager.getImage(Images.logo).getWidth() * nProgress)), ImageManager.getImage(Images.logo).getHeight());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 1852 */     drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight, true);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Renderer\Renderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */