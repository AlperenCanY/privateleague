/*     */ package com.badlogic.gdx.graphics.g3d.shaders;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Camera;
/*     */ import com.badlogic.gdx.graphics.VertexAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.Attribute;
/*     */ import com.badlogic.gdx.graphics.g3d.Attributes;
/*     */ import com.badlogic.gdx.graphics.g3d.Renderable;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.BlendingAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.FloatAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.TextureAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.utils.RenderContext;
/*     */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DepthShader
/*     */   extends DefaultShader
/*     */ {
/*     */   public static class Config
/*     */     extends DefaultShader.Config
/*     */   {
/*     */     public boolean depthBufferOnly = false;
/*  36 */     public float defaultAlphaTest = 0.5F;
/*     */ 
/*     */     
/*     */     public Config() {
/*  40 */       this.defaultCullFace = 1028;
/*     */     }
/*     */     
/*     */     public Config(String vertexShader, String fragmentShader) {
/*  44 */       super(vertexShader, fragmentShader);
/*     */     }
/*     */   }
/*     */   
/*  48 */   private static String defaultVertexShader = null;
/*     */   
/*     */   public static final String getDefaultVertexShader() {
/*  51 */     if (defaultVertexShader == null)
/*  52 */       defaultVertexShader = Gdx.files.classpath("com/badlogic/gdx/graphics/g3d/shaders/depth.vertex.glsl").readString(); 
/*  53 */     return defaultVertexShader;
/*     */   }
/*     */   
/*  56 */   private static String defaultFragmentShader = null; public final int numBones;
/*     */   
/*     */   public static final String getDefaultFragmentShader() {
/*  59 */     if (defaultFragmentShader == null)
/*  60 */       defaultFragmentShader = Gdx.files.classpath("com/badlogic/gdx/graphics/g3d/shaders/depth.fragment.glsl").readString(); 
/*  61 */     return defaultFragmentShader;
/*     */   }
/*     */   public final int weights; private final FloatAttribute alphaTestAttribute;
/*     */   public static String createPrefix(Renderable renderable, Config config) {
/*  65 */     String prefix = DefaultShader.createPrefix(renderable, config);
/*  66 */     if (!config.depthBufferOnly) prefix = prefix + "#define PackedDepthFlag\n"; 
/*  67 */     return prefix;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DepthShader(Renderable renderable) {
/*  75 */     this(renderable, new Config());
/*     */   }
/*     */   
/*     */   public DepthShader(Renderable renderable, Config config) {
/*  79 */     this(renderable, config, createPrefix(renderable, config));
/*     */   }
/*     */   
/*     */   public DepthShader(Renderable renderable, Config config, String prefix) {
/*  83 */     this(renderable, config, prefix, (config.vertexShader != null) ? config.vertexShader : getDefaultVertexShader(), (config.fragmentShader != null) ? config.fragmentShader : 
/*  84 */         getDefaultFragmentShader());
/*     */   }
/*     */ 
/*     */   
/*     */   public DepthShader(Renderable renderable, Config config, String prefix, String vertexShader, String fragmentShader) {
/*  89 */     this(renderable, config, new ShaderProgram(prefix + vertexShader, prefix + fragmentShader));
/*     */   }
/*     */   
/*     */   public DepthShader(Renderable renderable, Config config, ShaderProgram shaderProgram) {
/*  93 */     super(renderable, config, shaderProgram);
/*  94 */     Attributes attributes = combineAttributes(renderable);
/*     */     
/*  96 */     if (renderable.bones != null && renderable.bones.length > config.numBones) {
/*  97 */       throw new GdxRuntimeException("too many bones: " + renderable.bones.length + ", max configured: " + config.numBones);
/*     */     }
/*     */     
/* 100 */     this.numBones = (renderable.bones == null) ? 0 : config.numBones;
/* 101 */     int w = 0;
/* 102 */     int n = renderable.meshPart.mesh.getVertexAttributes().size();
/* 103 */     for (int i = 0; i < n; i++) {
/* 104 */       VertexAttribute attr = renderable.meshPart.mesh.getVertexAttributes().get(i);
/* 105 */       if (attr.usage == 64) w |= 1 << attr.unit; 
/*     */     } 
/* 107 */     this.weights = w;
/* 108 */     this.alphaTestAttribute = new FloatAttribute(FloatAttribute.AlphaTest, config.defaultAlphaTest);
/*     */   }
/*     */ 
/*     */   
/*     */   public void begin(Camera camera, RenderContext context) {
/* 113 */     super.begin(camera, context);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void end() {
/* 120 */     super.end();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canRender(Renderable renderable) {
/* 126 */     if (renderable.bones != null && renderable.bones.length > this.numBones) return false; 
/* 127 */     Attributes attributes = combineAttributes(renderable);
/* 128 */     if (attributes.has(BlendingAttribute.Type)) {
/* 129 */       if ((this.attributesMask & BlendingAttribute.Type) != BlendingAttribute.Type)
/* 130 */         return false; 
/* 131 */       if (attributes.has(TextureAttribute.Diffuse) != (((this.attributesMask & TextureAttribute.Diffuse) == TextureAttribute.Diffuse)))
/* 132 */         return false; 
/*     */     } 
/* 134 */     boolean skinned = ((renderable.meshPart.mesh.getVertexAttributes().getMask() & 0x40L) == 64L);
/* 135 */     return (skinned == ((this.weights > 0)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void render(Renderable renderable, Attributes combinedAttributes) {
/* 140 */     if (combinedAttributes.has(BlendingAttribute.Type)) {
/* 141 */       BlendingAttribute blending = (BlendingAttribute)combinedAttributes.get(BlendingAttribute.Type);
/* 142 */       combinedAttributes.remove(BlendingAttribute.Type);
/* 143 */       boolean hasAlphaTest = combinedAttributes.has(FloatAttribute.AlphaTest);
/* 144 */       if (!hasAlphaTest)
/* 145 */         combinedAttributes.set((Attribute)this.alphaTestAttribute); 
/* 146 */       if (blending.opacity >= ((FloatAttribute)combinedAttributes.get(FloatAttribute.AlphaTest)).value)
/* 147 */         super.render(renderable, combinedAttributes); 
/* 148 */       if (!hasAlphaTest)
/* 149 */         combinedAttributes.remove(FloatAttribute.AlphaTest); 
/* 150 */       combinedAttributes.set((Attribute)blending);
/*     */     } else {
/* 152 */       super.render(renderable, combinedAttributes);
/*     */     } 
/*     */   }
/* 155 */   private static final Attributes tmpAttributes = new Attributes();
/*     */   
/*     */   private static final Attributes combineAttributes(Renderable renderable) {
/* 158 */     tmpAttributes.clear();
/* 159 */     if (renderable.environment != null) tmpAttributes.set((Iterable)renderable.environment); 
/* 160 */     if (renderable.material != null) tmpAttributes.set((Iterable)renderable.material); 
/* 161 */     return tmpAttributes;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\shaders\DepthShader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */