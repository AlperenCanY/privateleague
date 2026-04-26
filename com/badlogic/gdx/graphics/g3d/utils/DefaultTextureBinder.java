/*     */ package com.badlogic.gdx.graphics.g3d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.GLTexture;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.nio.IntBuffer;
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
/*     */ public final class DefaultTextureBinder
/*     */   implements TextureBinder
/*     */ {
/*     */   public static final int ROUNDROBIN = 0;
/*     */   public static final int LRU = 1;
/*     */   public static final int MAX_GLES_UNITS = 32;
/*     */   private final int offset;
/*     */   private final int count;
/*     */   private final GLTexture[] textures;
/*     */   private int[] unitsLRU;
/*     */   private final int method;
/*     */   private boolean reused;
/*  48 */   private int reuseCount = 0;
/*  49 */   private int bindCount = 0; private final TextureDescriptor tempDesc;
/*     */   private int currentTexture;
/*     */   
/*     */   public DefaultTextureBinder(int method) {
/*  53 */     this(method, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public DefaultTextureBinder(int method, int offset) {
/*  58 */     this(method, offset, -1);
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
/*     */   private static int getMaxTextureUnits() {
/*  74 */     IntBuffer buffer = BufferUtils.newIntBuffer(16);
/*  75 */     Gdx.gl.glGetIntegerv(34930, buffer);
/*  76 */     return buffer.get(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void begin() {
/*  81 */     for (int i = 0; i < this.count; i++) {
/*  82 */       this.textures[i] = null;
/*  83 */       if (this.unitsLRU != null) this.unitsLRU[i] = i;
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void end() {
/*  94 */     Gdx.gl.glActiveTexture(33984);
/*     */   }
/*     */ 
/*     */   
/*     */   public final int bind(TextureDescriptor textureDesc) {
/*  99 */     return bindTexture(textureDesc, false);
/*     */   }
/*     */   
/* 102 */   public DefaultTextureBinder(int method, int offset, int count) { this.tempDesc = new TextureDescriptor<>();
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
/* 139 */     this.currentTexture = 0; int max = Math.min(getMaxTextureUnits(), 32); if (count < 0)
/*     */       count = max - offset;  if (offset < 0 || count < 0 || offset + count > max)
/*     */       throw new GdxRuntimeException("Illegal arguments");  this.method = method; this.offset = offset; this.count = count; this.textures = new GLTexture[count]; this.unitsLRU = (method == 1) ? new int[count] : null; }
/* 142 */   public final int bind(GLTexture texture) { this.tempDesc.set(texture, null, null, null, null); return bindTexture(this.tempDesc, false); } private final int bindTextureRoundRobin(GLTexture texture) { for (int i = 0; i < this.count; i++) {
/* 143 */       int idx = (this.currentTexture + i) % this.count;
/* 144 */       if (this.textures[idx] == texture) {
/* 145 */         this.reused = true;
/* 146 */         return idx;
/*     */       } 
/*     */     } 
/* 149 */     this.currentTexture = (this.currentTexture + 1) % this.count;
/* 150 */     this.textures[this.currentTexture] = texture;
/* 151 */     texture.bind(this.offset + this.currentTexture);
/* 152 */     return this.currentTexture; }
/*     */   private final int bindTexture(TextureDescriptor textureDesc, boolean rebind) { int idx, result; T t = textureDesc.texture; this.reused = false; switch (this.method) { case 0: result = this.offset + (idx = bindTextureRoundRobin((GLTexture)t)); break;
/*     */       case 1:
/*     */         result = this.offset + (idx = bindTextureLRU((GLTexture)t)); break;
/*     */       default:
/* 157 */         return -1; }  if (this.reused) { this.reuseCount++; if (rebind) { t.bind(result); } else { Gdx.gl.glActiveTexture(33984 + result); }  } else { this.bindCount++; }  t.unsafeSetWrap(textureDesc.uWrap, textureDesc.vWrap); t.unsafeSetFilter(textureDesc.minFilter, textureDesc.magFilter); return result; } private final int bindTextureLRU(GLTexture texture) { int i; for (i = 0; i < this.count; i++) {
/* 158 */       int j = this.unitsLRU[i];
/* 159 */       if (this.textures[j] == texture) {
/* 160 */         this.reused = true;
/*     */         break;
/*     */       } 
/* 163 */       if (this.textures[j] == null) {
/*     */         break;
/*     */       }
/*     */     } 
/* 167 */     if (i >= this.count) i = this.count - 1; 
/* 168 */     int idx = this.unitsLRU[i];
/* 169 */     while (i > 0) {
/* 170 */       this.unitsLRU[i] = this.unitsLRU[i - 1];
/* 171 */       i--;
/*     */     } 
/* 173 */     this.unitsLRU[0] = idx;
/* 174 */     if (!this.reused) {
/* 175 */       this.textures[idx] = texture;
/* 176 */       texture.bind(this.offset + idx);
/*     */     } 
/* 178 */     return idx; }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getBindCount() {
/* 183 */     return this.bindCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public final int getReuseCount() {
/* 188 */     return this.reuseCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public final void resetCounts() {
/* 193 */     this.bindCount = this.reuseCount = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\DefaultTextureBinder.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */