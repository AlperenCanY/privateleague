/*     */ package com.badlogic.gdx.graphics.g3d.shaders;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Camera;
/*     */ import com.badlogic.gdx.graphics.VertexAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.Attribute;
/*     */ import com.badlogic.gdx.graphics.g3d.Attributes;
/*     */ import com.badlogic.gdx.graphics.g3d.Environment;
/*     */ import com.badlogic.gdx.graphics.g3d.Renderable;
/*     */ import com.badlogic.gdx.graphics.g3d.Shader;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.BlendingAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.CubemapAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.DepthTestAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.DirectionalLightsAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.FloatAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.IntAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.PointLightsAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.SpotLightsAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.TextureAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.AmbientCubemap;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.PointLight;
/*     */ import com.badlogic.gdx.graphics.g3d.environment.SpotLight;
/*     */ import com.badlogic.gdx.graphics.g3d.utils.RenderContext;
/*     */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*     */ import com.badlogic.gdx.math.Matrix3;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.utils.Array;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DefaultShader
/*     */   extends BaseShader
/*     */ {
/*     */   public static class Config
/*     */   {
/*  54 */     public String vertexShader = null;
/*     */     
/*  56 */     public String fragmentShader = null;
/*     */     
/*  58 */     public int numDirectionalLights = 2;
/*     */     
/*  60 */     public int numPointLights = 5;
/*     */     
/*  62 */     public int numSpotLights = 0;
/*     */     
/*  64 */     public int numBones = 12;
/*     */     
/*     */     public boolean ignoreUnimplemented = true;
/*     */     
/*  68 */     public int defaultCullFace = -1;
/*     */     
/*  70 */     public int defaultDepthFunc = -1;
/*     */ 
/*     */     
/*     */     public Config() {}
/*     */     
/*     */     public Config(String vertexShader, String fragmentShader) {
/*  76 */       this.vertexShader = vertexShader;
/*  77 */       this.fragmentShader = fragmentShader;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Inputs {
/*  82 */     public static final BaseShader.Uniform projTrans = new BaseShader.Uniform("u_projTrans");
/*  83 */     public static final BaseShader.Uniform viewTrans = new BaseShader.Uniform("u_viewTrans");
/*  84 */     public static final BaseShader.Uniform projViewTrans = new BaseShader.Uniform("u_projViewTrans");
/*  85 */     public static final BaseShader.Uniform cameraPosition = new BaseShader.Uniform("u_cameraPosition");
/*  86 */     public static final BaseShader.Uniform cameraDirection = new BaseShader.Uniform("u_cameraDirection");
/*  87 */     public static final BaseShader.Uniform cameraUp = new BaseShader.Uniform("u_cameraUp");
/*  88 */     public static final BaseShader.Uniform cameraNearFar = new BaseShader.Uniform("u_cameraNearFar");
/*     */     
/*  90 */     public static final BaseShader.Uniform worldTrans = new BaseShader.Uniform("u_worldTrans");
/*  91 */     public static final BaseShader.Uniform viewWorldTrans = new BaseShader.Uniform("u_viewWorldTrans");
/*  92 */     public static final BaseShader.Uniform projViewWorldTrans = new BaseShader.Uniform("u_projViewWorldTrans");
/*  93 */     public static final BaseShader.Uniform normalMatrix = new BaseShader.Uniform("u_normalMatrix");
/*  94 */     public static final BaseShader.Uniform bones = new BaseShader.Uniform("u_bones");
/*     */     
/*  96 */     public static final BaseShader.Uniform shininess = new BaseShader.Uniform("u_shininess", FloatAttribute.Shininess);
/*  97 */     public static final BaseShader.Uniform opacity = new BaseShader.Uniform("u_opacity", BlendingAttribute.Type);
/*  98 */     public static final BaseShader.Uniform diffuseColor = new BaseShader.Uniform("u_diffuseColor", ColorAttribute.Diffuse);
/*  99 */     public static final BaseShader.Uniform diffuseTexture = new BaseShader.Uniform("u_diffuseTexture", TextureAttribute.Diffuse);
/* 100 */     public static final BaseShader.Uniform diffuseUVTransform = new BaseShader.Uniform("u_diffuseUVTransform", TextureAttribute.Diffuse);
/* 101 */     public static final BaseShader.Uniform specularColor = new BaseShader.Uniform("u_specularColor", ColorAttribute.Specular);
/* 102 */     public static final BaseShader.Uniform specularTexture = new BaseShader.Uniform("u_specularTexture", TextureAttribute.Specular);
/* 103 */     public static final BaseShader.Uniform specularUVTransform = new BaseShader.Uniform("u_specularUVTransform", TextureAttribute.Specular);
/* 104 */     public static final BaseShader.Uniform emissiveColor = new BaseShader.Uniform("u_emissiveColor", ColorAttribute.Emissive);
/* 105 */     public static final BaseShader.Uniform emissiveTexture = new BaseShader.Uniform("u_emissiveTexture", TextureAttribute.Emissive);
/* 106 */     public static final BaseShader.Uniform emissiveUVTransform = new BaseShader.Uniform("u_emissiveUVTransform", TextureAttribute.Emissive);
/* 107 */     public static final BaseShader.Uniform reflectionColor = new BaseShader.Uniform("u_reflectionColor", ColorAttribute.Reflection);
/* 108 */     public static final BaseShader.Uniform reflectionTexture = new BaseShader.Uniform("u_reflectionTexture", TextureAttribute.Reflection);
/* 109 */     public static final BaseShader.Uniform reflectionUVTransform = new BaseShader.Uniform("u_reflectionUVTransform", TextureAttribute.Reflection);
/* 110 */     public static final BaseShader.Uniform normalTexture = new BaseShader.Uniform("u_normalTexture", TextureAttribute.Normal);
/* 111 */     public static final BaseShader.Uniform normalUVTransform = new BaseShader.Uniform("u_normalUVTransform", TextureAttribute.Normal);
/* 112 */     public static final BaseShader.Uniform ambientTexture = new BaseShader.Uniform("u_ambientTexture", TextureAttribute.Ambient);
/* 113 */     public static final BaseShader.Uniform ambientUVTransform = new BaseShader.Uniform("u_ambientUVTransform", TextureAttribute.Ambient);
/* 114 */     public static final BaseShader.Uniform alphaTest = new BaseShader.Uniform("u_alphaTest");
/*     */     
/* 116 */     public static final BaseShader.Uniform ambientCube = new BaseShader.Uniform("u_ambientCubemap");
/* 117 */     public static final BaseShader.Uniform dirLights = new BaseShader.Uniform("u_dirLights");
/* 118 */     public static final BaseShader.Uniform pointLights = new BaseShader.Uniform("u_pointLights");
/* 119 */     public static final BaseShader.Uniform spotLights = new BaseShader.Uniform("u_spotLights");
/* 120 */     public static final BaseShader.Uniform environmentCubemap = new BaseShader.Uniform("u_environmentCubemap");
/*     */   }
/*     */   
/*     */   public static class Setters {
/* 124 */     public static final BaseShader.Setter projTrans = new BaseShader.GlobalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 127 */           shader.set(inputID, shader.camera.projection);
/*     */         }
/*     */       };
/* 130 */     public static final BaseShader.Setter viewTrans = new BaseShader.GlobalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 133 */           shader.set(inputID, shader.camera.view);
/*     */         }
/*     */       };
/* 136 */     public static final BaseShader.Setter projViewTrans = new BaseShader.GlobalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 139 */           shader.set(inputID, shader.camera.combined);
/*     */         }
/*     */       };
/* 142 */     public static final BaseShader.Setter cameraPosition = new BaseShader.GlobalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 145 */           shader.set(inputID, shader.camera.position.x, shader.camera.position.y, shader.camera.position.z, 1.1881F / shader.camera.far * shader.camera.far);
/*     */         }
/*     */       };
/*     */     
/* 149 */     public static final BaseShader.Setter cameraDirection = new BaseShader.GlobalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 152 */           shader.set(inputID, shader.camera.direction);
/*     */         }
/*     */       };
/* 155 */     public static final BaseShader.Setter cameraUp = new BaseShader.GlobalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 158 */           shader.set(inputID, shader.camera.up);
/*     */         }
/*     */       };
/* 161 */     public static final BaseShader.Setter cameraNearFar = new BaseShader.GlobalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 164 */           shader.set(inputID, shader.camera.near, shader.camera.far);
/*     */         }
/*     */       };
/* 167 */     public static final BaseShader.Setter worldTrans = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 170 */           shader.set(inputID, renderable.worldTransform);
/*     */         }
/*     */       };
/* 173 */     public static final BaseShader.Setter viewWorldTrans = new BaseShader.LocalSetter() {
/* 174 */         final Matrix4 temp = new Matrix4();
/*     */ 
/*     */         
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 178 */           shader.set(inputID, this.temp.set(shader.camera.view).mul(renderable.worldTransform));
/*     */         }
/*     */       };
/* 181 */     public static final BaseShader.Setter projViewWorldTrans = new BaseShader.LocalSetter() {
/* 182 */         final Matrix4 temp = new Matrix4();
/*     */ 
/*     */         
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 186 */           shader.set(inputID, this.temp.set(shader.camera.combined).mul(renderable.worldTransform));
/*     */         }
/*     */       };
/* 189 */     public static final BaseShader.Setter normalMatrix = new BaseShader.LocalSetter() {
/* 190 */         private final Matrix3 tmpM = new Matrix3();
/*     */ 
/*     */         
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 194 */           shader.set(inputID, this.tmpM.set(renderable.worldTransform).inv().transpose());
/*     */         }
/*     */       };
/*     */     
/*     */     public static class Bones extends BaseShader.LocalSetter {
/* 199 */       private static final Matrix4 idtMatrix = new Matrix4();
/*     */       public final float[] bones;
/*     */       
/*     */       public Bones(int numBones) {
/* 203 */         this.bones = new float[numBones * 16];
/*     */       }
/*     */ 
/*     */       
/*     */       public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 208 */         for (int i = 0; i < this.bones.length; i += 16) {
/* 209 */           int idx = i / 16;
/* 210 */           if (renderable.bones == null || idx >= renderable.bones.length || renderable.bones[idx] == null) {
/* 211 */             System.arraycopy(idtMatrix.val, 0, this.bones, i, 16);
/*     */           } else {
/* 213 */             System.arraycopy((renderable.bones[idx]).val, 0, this.bones, i, 16);
/*     */           } 
/* 215 */         }  shader.program.setUniformMatrix4fv(shader.loc(inputID), this.bones, 0, this.bones.length);
/*     */       }
/*     */     }
/*     */     
/* 219 */     public static final BaseShader.Setter shininess = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 222 */           shader.set(inputID, ((FloatAttribute)combinedAttributes.get(FloatAttribute.Shininess)).value);
/*     */         }
/*     */       };
/* 225 */     public static final BaseShader.Setter diffuseColor = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 228 */           shader.set(inputID, ((ColorAttribute)combinedAttributes.get(ColorAttribute.Diffuse)).color);
/*     */         }
/*     */       };
/* 231 */     public static final BaseShader.Setter diffuseTexture = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 234 */           int unit = shader.context.textureBinder.bind(((TextureAttribute)combinedAttributes
/* 235 */               .get(TextureAttribute.Diffuse)).textureDescription);
/* 236 */           shader.set(inputID, unit);
/*     */         }
/*     */       };
/* 239 */     public static final BaseShader.Setter diffuseUVTransform = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 242 */           TextureAttribute ta = (TextureAttribute)combinedAttributes.get(TextureAttribute.Diffuse);
/* 243 */           shader.set(inputID, ta.offsetU, ta.offsetV, ta.scaleU, ta.scaleV);
/*     */         }
/*     */       };
/* 246 */     public static final BaseShader.Setter specularColor = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 249 */           shader.set(inputID, ((ColorAttribute)combinedAttributes.get(ColorAttribute.Specular)).color);
/*     */         }
/*     */       };
/* 252 */     public static final BaseShader.Setter specularTexture = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 255 */           int unit = shader.context.textureBinder.bind(((TextureAttribute)combinedAttributes
/* 256 */               .get(TextureAttribute.Specular)).textureDescription);
/* 257 */           shader.set(inputID, unit);
/*     */         }
/*     */       };
/* 260 */     public static final BaseShader.Setter specularUVTransform = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 263 */           TextureAttribute ta = (TextureAttribute)combinedAttributes.get(TextureAttribute.Specular);
/* 264 */           shader.set(inputID, ta.offsetU, ta.offsetV, ta.scaleU, ta.scaleV);
/*     */         }
/*     */       };
/* 267 */     public static final BaseShader.Setter emissiveColor = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 270 */           shader.set(inputID, ((ColorAttribute)combinedAttributes.get(ColorAttribute.Emissive)).color);
/*     */         }
/*     */       };
/* 273 */     public static final BaseShader.Setter emissiveTexture = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 276 */           int unit = shader.context.textureBinder.bind(((TextureAttribute)combinedAttributes
/* 277 */               .get(TextureAttribute.Emissive)).textureDescription);
/* 278 */           shader.set(inputID, unit);
/*     */         }
/*     */       };
/* 281 */     public static final BaseShader.Setter emissiveUVTransform = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 284 */           TextureAttribute ta = (TextureAttribute)combinedAttributes.get(TextureAttribute.Emissive);
/* 285 */           shader.set(inputID, ta.offsetU, ta.offsetV, ta.scaleU, ta.scaleV);
/*     */         }
/*     */       };
/* 288 */     public static final BaseShader.Setter reflectionColor = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 291 */           shader.set(inputID, ((ColorAttribute)combinedAttributes.get(ColorAttribute.Reflection)).color);
/*     */         }
/*     */       };
/* 294 */     public static final BaseShader.Setter reflectionTexture = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 297 */           int unit = shader.context.textureBinder.bind(((TextureAttribute)combinedAttributes
/* 298 */               .get(TextureAttribute.Reflection)).textureDescription);
/* 299 */           shader.set(inputID, unit);
/*     */         }
/*     */       };
/* 302 */     public static final BaseShader.Setter reflectionUVTransform = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 305 */           TextureAttribute ta = (TextureAttribute)combinedAttributes.get(TextureAttribute.Reflection);
/* 306 */           shader.set(inputID, ta.offsetU, ta.offsetV, ta.scaleU, ta.scaleV);
/*     */         }
/*     */       };
/* 309 */     public static final BaseShader.Setter normalTexture = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 312 */           int unit = shader.context.textureBinder.bind(((TextureAttribute)combinedAttributes
/* 313 */               .get(TextureAttribute.Normal)).textureDescription);
/* 314 */           shader.set(inputID, unit);
/*     */         }
/*     */       };
/* 317 */     public static final BaseShader.Setter normalUVTransform = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 320 */           TextureAttribute ta = (TextureAttribute)combinedAttributes.get(TextureAttribute.Normal);
/* 321 */           shader.set(inputID, ta.offsetU, ta.offsetV, ta.scaleU, ta.scaleV);
/*     */         }
/*     */       };
/* 324 */     public static final BaseShader.Setter ambientTexture = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 327 */           int unit = shader.context.textureBinder.bind(((TextureAttribute)combinedAttributes
/* 328 */               .get(TextureAttribute.Ambient)).textureDescription);
/* 329 */           shader.set(inputID, unit);
/*     */         }
/*     */       };
/* 332 */     public static final BaseShader.Setter ambientUVTransform = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 335 */           TextureAttribute ta = (TextureAttribute)combinedAttributes.get(TextureAttribute.Ambient);
/* 336 */           shader.set(inputID, ta.offsetU, ta.offsetV, ta.scaleU, ta.scaleV);
/*     */         }
/*     */       };
/*     */     
/*     */     public static class ACubemap extends BaseShader.LocalSetter {
/* 341 */       private static final float[] ones = new float[] { 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F };
/* 342 */       private final AmbientCubemap cacheAmbientCubemap = new AmbientCubemap();
/* 343 */       private static final Vector3 tmpV1 = new Vector3();
/*     */       public final int dirLightsOffset;
/*     */       public final int pointLightsOffset;
/*     */       
/*     */       public ACubemap(int dirLightsOffset, int pointLightsOffset) {
/* 348 */         this.dirLightsOffset = dirLightsOffset;
/* 349 */         this.pointLightsOffset = pointLightsOffset;
/*     */       }
/*     */ 
/*     */       
/*     */       public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 354 */         if (renderable.environment == null) {
/* 355 */           shader.program.setUniform3fv(shader.loc(inputID), ones, 0, ones.length);
/*     */         } else {
/* 357 */           renderable.worldTransform.getTranslation(tmpV1);
/* 358 */           if (combinedAttributes.has(ColorAttribute.AmbientLight)) {
/* 359 */             this.cacheAmbientCubemap.set(((ColorAttribute)combinedAttributes.get(ColorAttribute.AmbientLight)).color);
/*     */           }
/* 361 */           if (combinedAttributes.has(DirectionalLightsAttribute.Type)) {
/*     */             
/* 363 */             Array<DirectionalLight> lights = ((DirectionalLightsAttribute)combinedAttributes.get(DirectionalLightsAttribute.Type)).lights;
/* 364 */             for (int i = this.dirLightsOffset; i < lights.size; i++) {
/* 365 */               this.cacheAmbientCubemap.add(((DirectionalLight)lights.get(i)).color, ((DirectionalLight)lights.get(i)).direction);
/*     */             }
/*     */           } 
/* 368 */           if (combinedAttributes.has(PointLightsAttribute.Type)) {
/* 369 */             Array<PointLight> lights = ((PointLightsAttribute)combinedAttributes.get(PointLightsAttribute.Type)).lights;
/* 370 */             for (int i = this.pointLightsOffset; i < lights.size; i++) {
/* 371 */               this.cacheAmbientCubemap.add(((PointLight)lights.get(i)).color, ((PointLight)lights.get(i)).position, tmpV1, ((PointLight)lights.get(i)).intensity);
/*     */             }
/*     */           } 
/* 374 */           this.cacheAmbientCubemap.clamp();
/* 375 */           shader.program.setUniform3fv(shader.loc(inputID), this.cacheAmbientCubemap.data, 0, this.cacheAmbientCubemap.data.length);
/*     */         } 
/*     */       }
/*     */     }
/*     */     
/* 380 */     public static final BaseShader.Setter environmentCubemap = new BaseShader.LocalSetter()
/*     */       {
/*     */         public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) {
/* 383 */           if (combinedAttributes.has(CubemapAttribute.EnvironmentMap))
/* 384 */             shader.set(inputID, shader.context.textureBinder.bind(((CubemapAttribute)combinedAttributes
/* 385 */                   .get(CubemapAttribute.EnvironmentMap)).textureDescription)); 
/*     */         }
/*     */       }; } public static class Bones extends BaseShader.LocalSetter { private static final Matrix4 idtMatrix = new Matrix4(); public final float[] bones; public Bones(int numBones) { this.bones = new float[numBones * 16]; }
/*     */     public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) { for (int i = 0; i < this.bones.length; i += 16) { int idx = i / 16; if (renderable.bones == null || idx >= renderable.bones.length || renderable.bones[idx] == null) { System.arraycopy(idtMatrix.val, 0, this.bones, i, 16); } else { System.arraycopy((renderable.bones[idx]).val, 0, this.bones, i, 16); }  }  shader.program.setUniformMatrix4fv(shader.loc(inputID), this.bones, 0, this.bones.length); } }
/*     */   public static class ACubemap extends BaseShader.LocalSetter { private static final float[] ones = new float[] { 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F }; private final AmbientCubemap cacheAmbientCubemap = new AmbientCubemap(); private static final Vector3 tmpV1 = new Vector3(); public final int dirLightsOffset; public final int pointLightsOffset;
/*     */     public ACubemap(int dirLightsOffset, int pointLightsOffset) { this.dirLightsOffset = dirLightsOffset; this.pointLightsOffset = pointLightsOffset; }
/* 391 */     public void set(BaseShader shader, int inputID, Renderable renderable, Attributes combinedAttributes) { if (renderable.environment == null) { shader.program.setUniform3fv(shader.loc(inputID), ones, 0, ones.length); } else { renderable.worldTransform.getTranslation(tmpV1); if (combinedAttributes.has(ColorAttribute.AmbientLight)) this.cacheAmbientCubemap.set(((ColorAttribute)combinedAttributes.get(ColorAttribute.AmbientLight)).color);  if (combinedAttributes.has(DirectionalLightsAttribute.Type)) { Array<DirectionalLight> lights = ((DirectionalLightsAttribute)combinedAttributes.get(DirectionalLightsAttribute.Type)).lights; for (int i = this.dirLightsOffset; i < lights.size; i++) this.cacheAmbientCubemap.add(((DirectionalLight)lights.get(i)).color, ((DirectionalLight)lights.get(i)).direction);  }  if (combinedAttributes.has(PointLightsAttribute.Type)) { Array<PointLight> lights = ((PointLightsAttribute)combinedAttributes.get(PointLightsAttribute.Type)).lights; for (int i = this.pointLightsOffset; i < lights.size; i++) this.cacheAmbientCubemap.add(((PointLight)lights.get(i)).color, ((PointLight)lights.get(i)).position, tmpV1, ((PointLight)lights.get(i)).intensity);  }  this.cacheAmbientCubemap.clamp(); shader.program.setUniform3fv(shader.loc(inputID), this.cacheAmbientCubemap.data, 0, this.cacheAmbientCubemap.data.length); }  } } private static String defaultVertexShader = null;
/*     */   
/*     */   public static String getDefaultVertexShader() {
/* 394 */     if (defaultVertexShader == null)
/* 395 */       defaultVertexShader = Gdx.files.classpath("com/badlogic/gdx/graphics/g3d/shaders/default.vertex.glsl").readString(); 
/* 396 */     return defaultVertexShader;
/*     */   }
/*     */   
/* 399 */   private static String defaultFragmentShader = null;
/*     */   
/*     */   public static String getDefaultFragmentShader() {
/* 402 */     if (defaultFragmentShader == null)
/* 403 */       defaultFragmentShader = Gdx.files.classpath("com/badlogic/gdx/graphics/g3d/shaders/default.fragment.glsl").readString(); 
/* 404 */     return defaultFragmentShader;
/*     */   }
/*     */   
/* 407 */   protected static long implementedFlags = BlendingAttribute.Type | TextureAttribute.Diffuse | ColorAttribute.Diffuse | ColorAttribute.Specular | FloatAttribute.Shininess;
/*     */ 
/*     */   
/*     */   @Deprecated
/* 411 */   public static int defaultCullFace = 1029;
/*     */   @Deprecated
/* 413 */   public static int defaultDepthFunc = 515;
/*     */   
/*     */   public final int u_projTrans;
/*     */   
/*     */   public final int u_viewTrans;
/*     */   
/*     */   public final int u_projViewTrans;
/*     */   
/*     */   public final int u_cameraPosition;
/*     */   
/*     */   public final int u_cameraDirection;
/*     */   public final int u_cameraUp;
/*     */   public final int u_cameraNearFar;
/*     */   public final int u_time;
/*     */   public final int u_worldTrans;
/*     */   public final int u_viewWorldTrans;
/*     */   public final int u_projViewWorldTrans;
/*     */   public final int u_normalMatrix;
/*     */   public final int u_bones;
/*     */   public final int u_shininess;
/*     */   public final int u_opacity;
/*     */   public final int u_diffuseColor;
/*     */   public final int u_diffuseTexture;
/*     */   public final int u_diffuseUVTransform;
/*     */   public final int u_specularColor;
/*     */   public final int u_specularTexture;
/*     */   public final int u_specularUVTransform;
/*     */   public final int u_emissiveColor;
/*     */   public final int u_emissiveTexture;
/*     */   public final int u_emissiveUVTransform;
/*     */   public final int u_reflectionColor;
/*     */   public final int u_reflectionTexture;
/*     */   public final int u_reflectionUVTransform;
/*     */   public final int u_normalTexture;
/*     */   public final int u_normalUVTransform;
/*     */   public final int u_ambientTexture;
/*     */   public final int u_ambientUVTransform;
/*     */   public final int u_alphaTest;
/*     */   protected final int u_ambientCubemap;
/*     */   protected final int u_environmentCubemap;
/* 453 */   protected final int u_dirLights0color = register(new BaseShader.Uniform("u_dirLights[0].color"));
/* 454 */   protected final int u_dirLights0direction = register(new BaseShader.Uniform("u_dirLights[0].direction"));
/* 455 */   protected final int u_dirLights1color = register(new BaseShader.Uniform("u_dirLights[1].color"));
/* 456 */   protected final int u_pointLights0color = register(new BaseShader.Uniform("u_pointLights[0].color"));
/* 457 */   protected final int u_pointLights0position = register(new BaseShader.Uniform("u_pointLights[0].position"));
/* 458 */   protected final int u_pointLights0intensity = register(new BaseShader.Uniform("u_pointLights[0].intensity"));
/* 459 */   protected final int u_pointLights1color = register(new BaseShader.Uniform("u_pointLights[1].color"));
/* 460 */   protected final int u_spotLights0color = register(new BaseShader.Uniform("u_spotLights[0].color"));
/* 461 */   protected final int u_spotLights0position = register(new BaseShader.Uniform("u_spotLights[0].position"));
/* 462 */   protected final int u_spotLights0intensity = register(new BaseShader.Uniform("u_spotLights[0].intensity"));
/* 463 */   protected final int u_spotLights0direction = register(new BaseShader.Uniform("u_spotLights[0].direction"));
/* 464 */   protected final int u_spotLights0cutoffAngle = register(new BaseShader.Uniform("u_spotLights[0].cutoffAngle"));
/* 465 */   protected final int u_spotLights0exponent = register(new BaseShader.Uniform("u_spotLights[0].exponent"));
/* 466 */   protected final int u_spotLights1color = register(new BaseShader.Uniform("u_spotLights[1].color"));
/* 467 */   protected final int u_fogColor = register(new BaseShader.Uniform("u_fogColor"));
/* 468 */   protected final int u_shadowMapProjViewTrans = register(new BaseShader.Uniform("u_shadowMapProjViewTrans"));
/* 469 */   protected final int u_shadowTexture = register(new BaseShader.Uniform("u_shadowTexture"));
/* 470 */   protected final int u_shadowPCFOffset = register(new BaseShader.Uniform("u_shadowPCFOffset"));
/*     */   
/*     */   protected int dirLightsLoc;
/*     */   
/*     */   protected int dirLightsColorOffset;
/*     */   
/*     */   protected int dirLightsDirectionOffset;
/*     */   protected int dirLightsSize;
/*     */   protected int pointLightsLoc;
/*     */   protected int pointLightsColorOffset;
/*     */   protected int pointLightsPositionOffset;
/*     */   protected int pointLightsIntensityOffset;
/*     */   protected int pointLightsSize;
/*     */   protected int spotLightsLoc;
/*     */   protected int spotLightsColorOffset;
/*     */   protected int spotLightsPositionOffset;
/*     */   protected int spotLightsDirectionOffset;
/*     */   protected int spotLightsIntensityOffset;
/*     */   protected int spotLightsCutoffAngleOffset;
/*     */   protected int spotLightsExponentOffset;
/*     */   protected int spotLightsSize;
/*     */   protected final boolean lighting;
/*     */   protected final boolean environmentCubemap;
/*     */   protected final boolean shadowMap;
/* 494 */   protected final AmbientCubemap ambientCubemap = new AmbientCubemap();
/*     */   
/*     */   protected final DirectionalLight[] directionalLights;
/*     */   
/*     */   protected final PointLight[] pointLights;
/*     */   
/*     */   protected final SpotLight[] spotLights;
/*     */   
/*     */   private Renderable renderable;
/*     */   protected final long attributesMask;
/*     */   private final long vertexMask;
/*     */   protected final Config config;
/* 506 */   private static final long optionalAttributes = IntAttribute.CullFace | DepthTestAttribute.Type;
/*     */   
/*     */   public DefaultShader(Renderable renderable) {
/* 509 */     this(renderable, new Config());
/*     */   }
/*     */   
/*     */   public DefaultShader(Renderable renderable, Config config) {
/* 513 */     this(renderable, config, createPrefix(renderable, config));
/*     */   }
/*     */   
/*     */   public DefaultShader(Renderable renderable, Config config, String prefix) {
/* 517 */     this(renderable, config, prefix, (config.vertexShader != null) ? config.vertexShader : getDefaultVertexShader(), (config.fragmentShader != null) ? config.fragmentShader : 
/* 518 */         getDefaultFragmentShader());
/*     */   }
/*     */ 
/*     */   
/*     */   public DefaultShader(Renderable renderable, Config config, String prefix, String vertexShader, String fragmentShader) {
/* 523 */     this(renderable, config, new ShaderProgram(prefix + vertexShader, prefix + fragmentShader));
/*     */   }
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void init() {
/* 599 */     ShaderProgram program = this.program;
/* 600 */     this.program = null;
/* 601 */     init(program, this.renderable);
/* 602 */     this.renderable = null;
/*     */     
/* 604 */     this.dirLightsLoc = loc(this.u_dirLights0color);
/* 605 */     this.dirLightsColorOffset = loc(this.u_dirLights0color) - this.dirLightsLoc;
/* 606 */     this.dirLightsDirectionOffset = loc(this.u_dirLights0direction) - this.dirLightsLoc;
/* 607 */     this.dirLightsSize = loc(this.u_dirLights1color) - this.dirLightsLoc;
/* 608 */     if (this.dirLightsSize < 0) this.dirLightsSize = 0;
/*     */     
/* 610 */     this.pointLightsLoc = loc(this.u_pointLights0color);
/* 611 */     this.pointLightsColorOffset = loc(this.u_pointLights0color) - this.pointLightsLoc;
/* 612 */     this.pointLightsPositionOffset = loc(this.u_pointLights0position) - this.pointLightsLoc;
/* 613 */     this.pointLightsIntensityOffset = has(this.u_pointLights0intensity) ? (loc(this.u_pointLights0intensity) - this.pointLightsLoc) : -1;
/* 614 */     this.pointLightsSize = loc(this.u_pointLights1color) - this.pointLightsLoc;
/* 615 */     if (this.pointLightsSize < 0) this.pointLightsSize = 0;
/*     */     
/* 617 */     this.spotLightsLoc = loc(this.u_spotLights0color);
/* 618 */     this.spotLightsColorOffset = loc(this.u_spotLights0color) - this.spotLightsLoc;
/* 619 */     this.spotLightsPositionOffset = loc(this.u_spotLights0position) - this.spotLightsLoc;
/* 620 */     this.spotLightsDirectionOffset = loc(this.u_spotLights0direction) - this.spotLightsLoc;
/* 621 */     this.spotLightsIntensityOffset = has(this.u_spotLights0intensity) ? (loc(this.u_spotLights0intensity) - this.spotLightsLoc) : -1;
/* 622 */     this.spotLightsCutoffAngleOffset = loc(this.u_spotLights0cutoffAngle) - this.spotLightsLoc;
/* 623 */     this.spotLightsExponentOffset = loc(this.u_spotLights0exponent) - this.spotLightsLoc;
/* 624 */     this.spotLightsSize = loc(this.u_spotLights1color) - this.spotLightsLoc;
/* 625 */     if (this.spotLightsSize < 0) this.spotLightsSize = 0; 
/*     */   }
/*     */   
/*     */   private static final boolean and(long mask, long flag) {
/* 629 */     return ((mask & flag) == flag);
/*     */   }
/*     */   
/*     */   private static final boolean or(long mask, long flag) {
/* 633 */     return ((mask & flag) != 0L);
/*     */   }
/*     */   
/* 636 */   private static final Attributes tmpAttributes = new Attributes(); private final Matrix3 normalMatrix; private float time; private boolean lightsSet;
/*     */   private final Vector3 tmpV1;
/*     */   
/*     */   private static final Attributes combineAttributes(Renderable renderable) {
/* 640 */     tmpAttributes.clear();
/* 641 */     if (renderable.environment != null) tmpAttributes.set((Iterable)renderable.environment); 
/* 642 */     if (renderable.material != null) tmpAttributes.set((Iterable)renderable.material); 
/* 643 */     return tmpAttributes;
/*     */   }
/*     */   
/*     */   private static final long combineAttributeMasks(Renderable renderable) {
/* 647 */     long mask = 0L;
/* 648 */     if (renderable.environment != null) mask |= renderable.environment.getMask(); 
/* 649 */     if (renderable.material != null) mask |= renderable.material.getMask(); 
/* 650 */     return mask;
/*     */   }
/*     */   
/*     */   public static String createPrefix(Renderable renderable, Config config) {
/* 654 */     Attributes attributes = combineAttributes(renderable);
/* 655 */     String prefix = "";
/* 656 */     long attributesMask = attributes.getMask();
/* 657 */     long vertexMask = renderable.meshPart.mesh.getVertexAttributes().getMask();
/* 658 */     if (and(vertexMask, 1L)) prefix = prefix + "#define positionFlag\n"; 
/* 659 */     if (or(vertexMask, 6L)) prefix = prefix + "#define colorFlag\n"; 
/* 660 */     if (and(vertexMask, 256L)) prefix = prefix + "#define binormalFlag\n"; 
/* 661 */     if (and(vertexMask, 128L)) prefix = prefix + "#define tangentFlag\n"; 
/* 662 */     if (and(vertexMask, 8L)) prefix = prefix + "#define normalFlag\n"; 
/* 663 */     if ((and(vertexMask, 8L) || and(vertexMask, 384L)) && 
/* 664 */       renderable.environment != null) {
/* 665 */       prefix = prefix + "#define lightingFlag\n";
/* 666 */       prefix = prefix + "#define ambientCubemapFlag\n";
/* 667 */       prefix = prefix + "#define numDirectionalLights " + config.numDirectionalLights + "\n";
/* 668 */       prefix = prefix + "#define numPointLights " + config.numPointLights + "\n";
/* 669 */       prefix = prefix + "#define numSpotLights " + config.numSpotLights + "\n";
/* 670 */       if (attributes.has(ColorAttribute.Fog)) {
/* 671 */         prefix = prefix + "#define fogFlag\n";
/*     */       }
/* 673 */       if (renderable.environment.shadowMap != null) prefix = prefix + "#define shadowMapFlag\n"; 
/* 674 */       if (attributes.has(CubemapAttribute.EnvironmentMap)) prefix = prefix + "#define environmentCubemapFlag\n";
/*     */     
/*     */     } 
/* 677 */     int n = renderable.meshPart.mesh.getVertexAttributes().size();
/* 678 */     for (int i = 0; i < n; i++) {
/* 679 */       VertexAttribute attr = renderable.meshPart.mesh.getVertexAttributes().get(i);
/* 680 */       if (attr.usage == 64)
/* 681 */       { prefix = prefix + "#define boneWeight" + attr.unit + "Flag\n"; }
/* 682 */       else if (attr.usage == 16) { prefix = prefix + "#define texCoord" + attr.unit + "Flag\n"; }
/*     */     
/* 684 */     }  if ((attributesMask & BlendingAttribute.Type) == BlendingAttribute.Type)
/* 685 */       prefix = prefix + "#define blendedFlag\n"; 
/* 686 */     if ((attributesMask & TextureAttribute.Diffuse) == TextureAttribute.Diffuse) {
/* 687 */       prefix = prefix + "#define diffuseTextureFlag\n";
/* 688 */       prefix = prefix + "#define diffuseTextureCoord texCoord0\n";
/*     */     } 
/* 690 */     if ((attributesMask & TextureAttribute.Specular) == TextureAttribute.Specular) {
/* 691 */       prefix = prefix + "#define specularTextureFlag\n";
/* 692 */       prefix = prefix + "#define specularTextureCoord texCoord0\n";
/*     */     } 
/* 694 */     if ((attributesMask & TextureAttribute.Normal) == TextureAttribute.Normal) {
/* 695 */       prefix = prefix + "#define normalTextureFlag\n";
/* 696 */       prefix = prefix + "#define normalTextureCoord texCoord0\n";
/*     */     } 
/* 698 */     if ((attributesMask & TextureAttribute.Emissive) == TextureAttribute.Emissive) {
/* 699 */       prefix = prefix + "#define emissiveTextureFlag\n";
/* 700 */       prefix = prefix + "#define emissiveTextureCoord texCoord0\n";
/*     */     } 
/* 702 */     if ((attributesMask & TextureAttribute.Reflection) == TextureAttribute.Reflection) {
/* 703 */       prefix = prefix + "#define reflectionTextureFlag\n";
/* 704 */       prefix = prefix + "#define reflectionTextureCoord texCoord0\n";
/*     */     } 
/* 706 */     if ((attributesMask & TextureAttribute.Ambient) == TextureAttribute.Ambient) {
/* 707 */       prefix = prefix + "#define ambientTextureFlag\n";
/* 708 */       prefix = prefix + "#define ambientTextureCoord texCoord0\n";
/*     */     } 
/* 710 */     if ((attributesMask & ColorAttribute.Diffuse) == ColorAttribute.Diffuse)
/* 711 */       prefix = prefix + "#define diffuseColorFlag\n"; 
/* 712 */     if ((attributesMask & ColorAttribute.Specular) == ColorAttribute.Specular)
/* 713 */       prefix = prefix + "#define specularColorFlag\n"; 
/* 714 */     if ((attributesMask & ColorAttribute.Emissive) == ColorAttribute.Emissive)
/* 715 */       prefix = prefix + "#define emissiveColorFlag\n"; 
/* 716 */     if ((attributesMask & ColorAttribute.Reflection) == ColorAttribute.Reflection)
/* 717 */       prefix = prefix + "#define reflectionColorFlag\n"; 
/* 718 */     if ((attributesMask & FloatAttribute.Shininess) == FloatAttribute.Shininess)
/* 719 */       prefix = prefix + "#define shininessFlag\n"; 
/* 720 */     if ((attributesMask & FloatAttribute.AlphaTest) == FloatAttribute.AlphaTest)
/* 721 */       prefix = prefix + "#define alphaTestFlag\n"; 
/* 722 */     if (renderable.bones != null && config.numBones > 0) prefix = prefix + "#define numBones " + config.numBones + "\n"; 
/* 723 */     return prefix;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canRender(Renderable renderable) {
/* 728 */     if (renderable.bones != null && renderable.bones.length > this.config.numBones) return false; 
/* 729 */     long renderableMask = combineAttributeMasks(renderable);
/* 730 */     return (this.attributesMask == (renderableMask | optionalAttributes) && this.vertexMask == renderable.meshPart.mesh
/* 731 */       .getVertexAttributes().getMaskWithSizePacked() && ((renderable.environment != null)) == this.lighting);
/*     */   }
/*     */ 
/*     */   
/*     */   public int compareTo(Shader other) {
/* 736 */     if (other == null) return -1; 
/* 737 */     if (other == this) return 0; 
/* 738 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 743 */     return (obj instanceof DefaultShader && equals((DefaultShader)obj));
/*     */   }
/*     */   
/*     */   public boolean equals(DefaultShader obj) {
/* 747 */     return (obj == this);
/*     */   } public void begin(Camera camera, RenderContext context) { super.begin(camera, context); for (DirectionalLight dirLight : this.directionalLights) dirLight.set(0.0F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F);  for (PointLight pointLight : this.pointLights) pointLight.set(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);  for (SpotLight spotLight : this.spotLights)
/*     */       spotLight.set(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, 1.0F, 0.0F);  this.lightsSet = false; if (has(this.u_time))
/* 750 */       set(this.u_time, this.time += Gdx.graphics.getDeltaTime());  } public DefaultShader(Renderable renderable, Config config, ShaderProgram shaderProgram) { this.normalMatrix = new Matrix3();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 813 */     this.tmpV1 = new Vector3(); Attributes attributes = combineAttributes(renderable); this.config = config; this.program = shaderProgram; this.lighting = (renderable.environment != null); this.environmentCubemap = (attributes.has(CubemapAttribute.EnvironmentMap) || (this.lighting && attributes.has(CubemapAttribute.EnvironmentMap))); this.shadowMap = (this.lighting && renderable.environment.shadowMap != null); this.renderable = renderable; this.attributesMask = attributes.getMask() | optionalAttributes; this.vertexMask = renderable.meshPart.mesh.getVertexAttributes().getMaskWithSizePacked(); this.directionalLights = new DirectionalLight[(this.lighting && config.numDirectionalLights > 0) ? config.numDirectionalLights : 0]; int i; for (i = 0; i < this.directionalLights.length; i++) this.directionalLights[i] = new DirectionalLight();  this.pointLights = new PointLight[(this.lighting && config.numPointLights > 0) ? config.numPointLights : 0]; for (i = 0; i < this.pointLights.length; i++) this.pointLights[i] = new PointLight();  this.spotLights = new SpotLight[(this.lighting && config.numSpotLights > 0) ? config.numSpotLights : 0]; for (i = 0; i < this.spotLights.length; i++) this.spotLights[i] = new SpotLight();  if (!config.ignoreUnimplemented && (implementedFlags & this.attributesMask) != this.attributesMask) throw new GdxRuntimeException("Some attributes not implemented yet (" + this.attributesMask + ")");  if (renderable.bones != null && renderable.bones.length > config.numBones) throw new GdxRuntimeException("too many bones: " + renderable.bones.length + ", max configured: " + config.numBones);  this.u_projTrans = register(Inputs.projTrans, Setters.projTrans); this.u_viewTrans = register(Inputs.viewTrans, Setters.viewTrans); this.u_projViewTrans = register(Inputs.projViewTrans, Setters.projViewTrans); this.u_cameraPosition = register(Inputs.cameraPosition, Setters.cameraPosition); this.u_cameraDirection = register(Inputs.cameraDirection, Setters.cameraDirection); this.u_cameraUp = register(Inputs.cameraUp, Setters.cameraUp); this.u_cameraNearFar = register(Inputs.cameraNearFar, Setters.cameraNearFar); this.u_time = register(new BaseShader.Uniform("u_time")); this.u_worldTrans = register(Inputs.worldTrans, Setters.worldTrans); this.u_viewWorldTrans = register(Inputs.viewWorldTrans, Setters.viewWorldTrans); this.u_projViewWorldTrans = register(Inputs.projViewWorldTrans, Setters.projViewWorldTrans); this.u_normalMatrix = register(Inputs.normalMatrix, Setters.normalMatrix); this.u_bones = (renderable.bones != null && config.numBones > 0) ? register(Inputs.bones, new Setters.Bones(config.numBones)) : -1; this.u_shininess = register(Inputs.shininess, Setters.shininess); this.u_opacity = register(Inputs.opacity); this.u_diffuseColor = register(Inputs.diffuseColor, Setters.diffuseColor); this.u_diffuseTexture = register(Inputs.diffuseTexture, Setters.diffuseTexture); this.u_diffuseUVTransform = register(Inputs.diffuseUVTransform, Setters.diffuseUVTransform); this.u_specularColor = register(Inputs.specularColor, Setters.specularColor); this.u_specularTexture = register(Inputs.specularTexture, Setters.specularTexture); this.u_specularUVTransform = register(Inputs.specularUVTransform, Setters.specularUVTransform); this.u_emissiveColor = register(Inputs.emissiveColor, Setters.emissiveColor); this.u_emissiveTexture = register(Inputs.emissiveTexture, Setters.emissiveTexture); this.u_emissiveUVTransform = register(Inputs.emissiveUVTransform, Setters.emissiveUVTransform); this.u_reflectionColor = register(Inputs.reflectionColor, Setters.reflectionColor); this.u_reflectionTexture = register(Inputs.reflectionTexture, Setters.reflectionTexture); this.u_reflectionUVTransform = register(Inputs.reflectionUVTransform, Setters.reflectionUVTransform); this.u_normalTexture = register(Inputs.normalTexture, Setters.normalTexture); this.u_normalUVTransform = register(Inputs.normalUVTransform, Setters.normalUVTransform); this.u_ambientTexture = register(Inputs.ambientTexture, Setters.ambientTexture); this.u_ambientUVTransform = register(Inputs.ambientUVTransform, Setters.ambientUVTransform); this.u_alphaTest = register(Inputs.alphaTest); this.u_ambientCubemap = this.lighting ? register(Inputs.ambientCube, new Setters.ACubemap(config.numDirectionalLights, config.numPointLights)) : -1; this.u_environmentCubemap = this.environmentCubemap ? register(Inputs.environmentCubemap, Setters.environmentCubemap) : -1; }
/*     */   public void render(Renderable renderable, Attributes combinedAttributes) { if (!combinedAttributes.has(BlendingAttribute.Type))
/*     */       this.context.setBlending(false, 770, 771);  bindMaterial(combinedAttributes); if (this.lighting)
/* 816 */       bindLights(renderable, combinedAttributes);  super.render(renderable, combinedAttributes); } protected void bindLights(Renderable renderable, Attributes attributes) { Environment lights = renderable.environment;
/* 817 */     DirectionalLightsAttribute dla = (DirectionalLightsAttribute)attributes.get(DirectionalLightsAttribute.class, DirectionalLightsAttribute.Type);
/* 818 */     Array<DirectionalLight> dirs = (dla == null) ? null : dla.lights;
/* 819 */     PointLightsAttribute pla = (PointLightsAttribute)attributes.get(PointLightsAttribute.class, PointLightsAttribute.Type);
/* 820 */     Array<PointLight> points = (pla == null) ? null : pla.lights;
/* 821 */     SpotLightsAttribute sla = (SpotLightsAttribute)attributes.get(SpotLightsAttribute.class, SpotLightsAttribute.Type);
/* 822 */     Array<SpotLight> spots = (sla == null) ? null : sla.lights;
/*     */     
/* 824 */     if (this.dirLightsLoc >= 0)
/* 825 */       for (int i = 0; i < this.directionalLights.length; i++) {
/* 826 */         if (dirs == null || i >= dirs.size)
/* 827 */         { if (this.lightsSet && (this.directionalLights[i]).color.r == 0.0F && (this.directionalLights[i]).color.g == 0.0F && (this.directionalLights[i]).color.b == 0.0F)
/*     */             continue; 
/* 829 */           (this.directionalLights[i]).color.set(0.0F, 0.0F, 0.0F, 1.0F); }
/* 830 */         else { if (this.lightsSet && this.directionalLights[i].equals((DirectionalLight)dirs.get(i))) {
/*     */             continue;
/*     */           }
/* 833 */           this.directionalLights[i].set((DirectionalLight)dirs.get(i)); }
/*     */         
/* 835 */         int idx = this.dirLightsLoc + i * this.dirLightsSize;
/* 836 */         this.program.setUniformf(idx + this.dirLightsColorOffset, (this.directionalLights[i]).color.r, (this.directionalLights[i]).color.g, (this.directionalLights[i]).color.b);
/*     */         
/* 838 */         this.program.setUniformf(idx + this.dirLightsDirectionOffset, (this.directionalLights[i]).direction.x, (this.directionalLights[i]).direction.y, (this.directionalLights[i]).direction.z);
/*     */         
/* 840 */         if (this.dirLightsSize <= 0)
/*     */           break; 
/*     */         continue;
/*     */       }  
/* 844 */     if (this.pointLightsLoc >= 0)
/* 845 */       for (int i = 0; i < this.pointLights.length; i++) {
/* 846 */         if (points == null || i >= points.size)
/* 847 */         { if (this.lightsSet && (this.pointLights[i]).intensity == 0.0F)
/* 848 */             continue;  (this.pointLights[i]).intensity = 0.0F; }
/* 849 */         else { if (this.lightsSet && this.pointLights[i].equals((PointLight)points.get(i))) {
/*     */             continue;
/*     */           }
/* 852 */           this.pointLights[i].set((PointLight)points.get(i)); }
/*     */         
/* 854 */         int idx = this.pointLightsLoc + i * this.pointLightsSize;
/* 855 */         this.program.setUniformf(idx + this.pointLightsColorOffset, (this.pointLights[i]).color.r * (this.pointLights[i]).intensity, (this.pointLights[i]).color.g * (this.pointLights[i]).intensity, (this.pointLights[i]).color.b * (this.pointLights[i]).intensity);
/*     */         
/* 857 */         this.program.setUniformf(idx + this.pointLightsPositionOffset, (this.pointLights[i]).position.x, (this.pointLights[i]).position.y, (this.pointLights[i]).position.z);
/*     */         
/* 859 */         if (this.pointLightsIntensityOffset >= 0) this.program.setUniformf(idx + this.pointLightsIntensityOffset, (this.pointLights[i]).intensity); 
/* 860 */         if (this.pointLightsSize <= 0)
/*     */           break; 
/*     */         continue;
/*     */       }  
/* 864 */     if (this.spotLightsLoc >= 0)
/* 865 */       for (int i = 0; i < this.spotLights.length; i++) {
/* 866 */         if (spots == null || i >= spots.size)
/* 867 */         { if (this.lightsSet && (this.spotLights[i]).intensity == 0.0F)
/* 868 */             continue;  (this.spotLights[i]).intensity = 0.0F; }
/* 869 */         else { if (this.lightsSet && this.spotLights[i].equals((SpotLight)spots.get(i))) {
/*     */             continue;
/*     */           }
/* 872 */           this.spotLights[i].set((SpotLight)spots.get(i)); }
/*     */         
/* 874 */         int idx = this.spotLightsLoc + i * this.spotLightsSize;
/* 875 */         this.program.setUniformf(idx + this.spotLightsColorOffset, (this.spotLights[i]).color.r * (this.spotLights[i]).intensity, (this.spotLights[i]).color.g * (this.spotLights[i]).intensity, (this.spotLights[i]).color.b * (this.spotLights[i]).intensity);
/*     */         
/* 877 */         this.program.setUniformf(idx + this.spotLightsPositionOffset, (this.spotLights[i]).position);
/* 878 */         this.program.setUniformf(idx + this.spotLightsDirectionOffset, (this.spotLights[i]).direction);
/* 879 */         this.program.setUniformf(idx + this.spotLightsCutoffAngleOffset, (this.spotLights[i]).cutoffAngle);
/* 880 */         this.program.setUniformf(idx + this.spotLightsExponentOffset, (this.spotLights[i]).exponent);
/* 881 */         if (this.spotLightsIntensityOffset >= 0)
/* 882 */           this.program.setUniformf(idx + this.spotLightsIntensityOffset, (this.spotLights[i]).intensity); 
/* 883 */         if (this.spotLightsSize <= 0)
/*     */           break; 
/*     */         continue;
/*     */       }  
/* 887 */     if (attributes.has(ColorAttribute.Fog)) {
/* 888 */       set(this.u_fogColor, ((ColorAttribute)attributes.get(ColorAttribute.Fog)).color);
/*     */     }
/*     */     
/* 891 */     if (lights != null && lights.shadowMap != null) {
/* 892 */       set(this.u_shadowMapProjViewTrans, lights.shadowMap.getProjViewTrans());
/* 893 */       set(this.u_shadowTexture, lights.shadowMap.getDepthMap());
/* 894 */       set(this.u_shadowPCFOffset, 1.0F / 2.0F * (lights.shadowMap.getDepthMap()).texture.getWidth());
/*     */     } 
/*     */     
/* 897 */     this.lightsSet = true; } public void end() { super.end(); }
/*     */   protected void bindMaterial(Attributes attributes) { int cullFace = (this.config.defaultCullFace == -1) ? defaultCullFace : this.config.defaultCullFace; int depthFunc = (this.config.defaultDepthFunc == -1) ? defaultDepthFunc : this.config.defaultDepthFunc; float depthRangeNear = 0.0F; float depthRangeFar = 1.0F; boolean depthMask = true; for (Attribute attr : attributes) { long t = attr.type; if (BlendingAttribute.is(t)) { this.context.setBlending(true, ((BlendingAttribute)attr).sourceFunction, ((BlendingAttribute)attr).destFunction); set(this.u_opacity, ((BlendingAttribute)attr).opacity); continue; }  if ((t & IntAttribute.CullFace) == IntAttribute.CullFace) { cullFace = ((IntAttribute)attr).value; continue; }  if ((t & FloatAttribute.AlphaTest) == FloatAttribute.AlphaTest) { set(this.u_alphaTest, ((FloatAttribute)attr).value); continue; }  if ((t & DepthTestAttribute.Type) == DepthTestAttribute.Type) { DepthTestAttribute dta = (DepthTestAttribute)attr; depthFunc = dta.depthFunc; depthRangeNear = dta.depthRangeNear; depthRangeFar = dta.depthRangeFar; depthMask = dta.depthMask; continue; }
/*     */        if (!this.config.ignoreUnimplemented)
/*     */         throw new GdxRuntimeException("Unknown material attribute: " + attr.toString());  }
/*     */      this.context.setCullFace(cullFace); this.context.setDepthTest(depthFunc, depthRangeNear, depthRangeFar); this.context.setDepthMask(depthMask); }
/* 902 */   public void dispose() { this.program.dispose();
/* 903 */     super.dispose(); }
/*     */ 
/*     */   
/*     */   public int getDefaultCullFace() {
/* 907 */     return (this.config.defaultCullFace == -1) ? defaultCullFace : this.config.defaultCullFace;
/*     */   }
/*     */   
/*     */   public void setDefaultCullFace(int cullFace) {
/* 911 */     this.config.defaultCullFace = cullFace;
/*     */   }
/*     */   
/*     */   public int getDefaultDepthFunc() {
/* 915 */     return (this.config.defaultDepthFunc == -1) ? defaultDepthFunc : this.config.defaultDepthFunc;
/*     */   }
/*     */   
/*     */   public void setDefaultDepthFunc(int depthFunc) {
/* 919 */     this.config.defaultDepthFunc = depthFunc;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\shaders\DefaultShader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */