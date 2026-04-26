/*     */ package com.badlogic.gdx.graphics;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.glutils.MipMapGenerator;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import java.nio.FloatBuffer;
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
/*     */ public abstract class GLTexture
/*     */   implements Disposable
/*     */ {
/*     */   public final int glTarget;
/*     */   protected int glHandle;
/*  39 */   protected Texture.TextureFilter minFilter = Texture.TextureFilter.Nearest;
/*  40 */   protected Texture.TextureFilter magFilter = Texture.TextureFilter.Nearest;
/*  41 */   protected Texture.TextureWrap uWrap = Texture.TextureWrap.ClampToEdge;
/*  42 */   protected Texture.TextureWrap vWrap = Texture.TextureWrap.ClampToEdge;
/*  43 */   protected float anisotropicFilterLevel = 1.0F;
/*  44 */   private static float maxAnisotropicFilterLevel = 0.0F;
/*     */ 
/*     */   
/*     */   public abstract int getWidth();
/*     */ 
/*     */   
/*     */   public abstract int getHeight();
/*     */ 
/*     */   
/*     */   public abstract int getDepth();
/*     */ 
/*     */   
/*     */   public GLTexture(int glTarget) {
/*  57 */     this(glTarget, Gdx.gl.glGenTexture());
/*     */   }
/*     */   
/*     */   public GLTexture(int glTarget, int glHandle) {
/*  61 */     this.glTarget = glTarget;
/*  62 */     this.glHandle = glHandle;
/*     */   }
/*     */ 
/*     */   
/*     */   public abstract boolean isManaged();
/*     */ 
/*     */   
/*     */   protected abstract void reload();
/*     */ 
/*     */   
/*     */   public void bind() {
/*  73 */     Gdx.gl.glBindTexture(this.glTarget, this.glHandle);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind(int unit) {
/*  79 */     Gdx.gl.glActiveTexture(33984 + unit);
/*  80 */     Gdx.gl.glBindTexture(this.glTarget, this.glHandle);
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture.TextureFilter getMinFilter() {
/*  85 */     return this.minFilter;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture.TextureFilter getMagFilter() {
/*  90 */     return this.magFilter;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture.TextureWrap getUWrap() {
/*  95 */     return this.uWrap;
/*     */   }
/*     */ 
/*     */   
/*     */   public Texture.TextureWrap getVWrap() {
/* 100 */     return this.vWrap;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextureObjectHandle() {
/* 105 */     return this.glHandle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsafeSetWrap(Texture.TextureWrap u, Texture.TextureWrap v) {
/* 112 */     unsafeSetWrap(u, v, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsafeSetWrap(Texture.TextureWrap u, Texture.TextureWrap v, boolean force) {
/* 120 */     if (u != null && (force || this.uWrap != u)) {
/* 121 */       Gdx.gl.glTexParameteri(this.glTarget, 10242, u.getGLEnum());
/* 122 */       this.uWrap = u;
/*     */     } 
/* 124 */     if (v != null && (force || this.vWrap != v)) {
/* 125 */       Gdx.gl.glTexParameteri(this.glTarget, 10243, v.getGLEnum());
/* 126 */       this.vWrap = v;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWrap(Texture.TextureWrap u, Texture.TextureWrap v) {
/* 134 */     this.uWrap = u;
/* 135 */     this.vWrap = v;
/* 136 */     bind();
/* 137 */     Gdx.gl.glTexParameteri(this.glTarget, 10242, u.getGLEnum());
/* 138 */     Gdx.gl.glTexParameteri(this.glTarget, 10243, v.getGLEnum());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsafeSetFilter(Texture.TextureFilter minFilter, Texture.TextureFilter magFilter) {
/* 145 */     unsafeSetFilter(minFilter, magFilter, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unsafeSetFilter(Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, boolean force) {
/* 153 */     if (minFilter != null && (force || this.minFilter != minFilter)) {
/* 154 */       Gdx.gl.glTexParameteri(this.glTarget, 10241, minFilter.getGLEnum());
/* 155 */       this.minFilter = minFilter;
/*     */     } 
/* 157 */     if (magFilter != null && (force || this.magFilter != magFilter)) {
/* 158 */       Gdx.gl.glTexParameteri(this.glTarget, 10240, magFilter.getGLEnum());
/* 159 */       this.magFilter = magFilter;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFilter(Texture.TextureFilter minFilter, Texture.TextureFilter magFilter) {
/* 167 */     this.minFilter = minFilter;
/* 168 */     this.magFilter = magFilter;
/* 169 */     bind();
/* 170 */     Gdx.gl.glTexParameteri(this.glTarget, 10241, minFilter.getGLEnum());
/* 171 */     Gdx.gl.glTexParameteri(this.glTarget, 10240, magFilter.getGLEnum());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float unsafeSetAnisotropicFilter(float level) {
/* 181 */     return unsafeSetAnisotropicFilter(level, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float unsafeSetAnisotropicFilter(float level, boolean force) {
/* 192 */     float max = getMaxAnisotropicFilterLevel();
/* 193 */     if (max == 1.0F)
/* 194 */       return 1.0F; 
/* 195 */     level = Math.min(level, max);
/* 196 */     if (!force && MathUtils.isEqual(level, this.anisotropicFilterLevel, 0.1F))
/* 197 */       return this.anisotropicFilterLevel; 
/* 198 */     Gdx.gl20.glTexParameterf(3553, 34046, level);
/* 199 */     return this.anisotropicFilterLevel = level;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float setAnisotropicFilter(float level) {
/* 209 */     float max = getMaxAnisotropicFilterLevel();
/* 210 */     if (max == 1.0F)
/* 211 */       return 1.0F; 
/* 212 */     level = Math.min(level, max);
/* 213 */     if (MathUtils.isEqual(level, this.anisotropicFilterLevel, 0.1F))
/* 214 */       return level; 
/* 215 */     bind();
/* 216 */     Gdx.gl20.glTexParameterf(3553, 34046, level);
/* 217 */     return this.anisotropicFilterLevel = level;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAnisotropicFilter() {
/* 224 */     return this.anisotropicFilterLevel;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getMaxAnisotropicFilterLevel() {
/* 231 */     if (maxAnisotropicFilterLevel > 0.0F)
/* 232 */       return maxAnisotropicFilterLevel; 
/* 233 */     if (Gdx.graphics.supportsExtension("GL_EXT_texture_filter_anisotropic")) {
/* 234 */       FloatBuffer buffer = BufferUtils.newFloatBuffer(16);
/* 235 */       buffer.position(0);
/* 236 */       buffer.limit(buffer.capacity());
/* 237 */       Gdx.gl20.glGetFloatv(34047, buffer);
/* 238 */       return maxAnisotropicFilterLevel = buffer.get(0);
/*     */     } 
/* 240 */     return maxAnisotropicFilterLevel = 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void delete() {
/* 245 */     if (this.glHandle != 0) {
/* 246 */       Gdx.gl.glDeleteTexture(this.glHandle);
/* 247 */       this.glHandle = 0;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 253 */     delete();
/*     */   }
/*     */   
/*     */   protected static void uploadImageData(int target, TextureData data) {
/* 257 */     uploadImageData(target, data, 0);
/*     */   }
/*     */   
/*     */   public static void uploadImageData(int target, TextureData data, int miplevel) {
/* 261 */     if (data == null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 266 */     if (!data.isPrepared()) data.prepare();
/*     */     
/* 268 */     TextureData.TextureDataType type = data.getType();
/* 269 */     if (type == TextureData.TextureDataType.Custom) {
/* 270 */       data.consumeCustomData(target);
/*     */       
/*     */       return;
/*     */     } 
/* 274 */     Pixmap pixmap = data.consumePixmap();
/* 275 */     boolean disposePixmap = data.disposePixmap();
/* 276 */     if (data.getFormat() != pixmap.getFormat()) {
/* 277 */       Pixmap tmp = new Pixmap(pixmap.getWidth(), pixmap.getHeight(), data.getFormat());
/* 278 */       tmp.setBlending(Pixmap.Blending.None);
/* 279 */       tmp.drawPixmap(pixmap, 0, 0, 0, 0, pixmap.getWidth(), pixmap.getHeight());
/* 280 */       if (data.disposePixmap()) {
/* 281 */         pixmap.dispose();
/*     */       }
/* 283 */       pixmap = tmp;
/* 284 */       disposePixmap = true;
/*     */     } 
/*     */     
/* 287 */     Gdx.gl.glPixelStorei(3317, 1);
/* 288 */     if (data.useMipMaps()) {
/* 289 */       MipMapGenerator.generateMipMap(target, pixmap, pixmap.getWidth(), pixmap.getHeight());
/*     */     } else {
/* 291 */       Gdx.gl.glTexImage2D(target, miplevel, pixmap.getGLInternalFormat(), pixmap.getWidth(), pixmap.getHeight(), 0, pixmap
/* 292 */           .getGLFormat(), pixmap.getGLType(), pixmap.getPixels());
/*     */     } 
/* 294 */     if (disposePixmap) pixmap.dispose(); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\GLTexture.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */