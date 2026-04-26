/*     */ package aoc.kingdoms.lukasz.textures;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Image
/*     */ {
/*     */   private Texture texture;
/*     */   private int iWidth;
/*     */   private int iHeight;
/*     */   
/*     */   public Image(Texture texture) {
/*  16 */     init(texture, Texture.TextureFilter.Linear, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
/*     */   }
/*     */   
/*     */   public Image(Texture texture, Texture.TextureFilter nTextureFilter) {
/*  20 */     init(texture, nTextureFilter, nTextureFilter, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
/*     */   }
/*     */   
/*     */   public Image(Texture texture, Texture.TextureFilter nTextureFilter, Texture.TextureWrap nTextureWrap) {
/*  24 */     init(texture, nTextureFilter, nTextureFilter, nTextureWrap, nTextureWrap);
/*     */   }
/*     */   
/*     */   public Image(Texture texture, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter) {
/*  28 */     init(texture, minFilter, magFilter, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
/*     */   }
/*     */   
/*     */   public Image(Texture texture, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, Texture.TextureWrap wrapU, Texture.TextureWrap wrapV) {
/*  32 */     init(texture, minFilter, magFilter, wrapU, wrapV);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init(Texture texture, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, Texture.TextureWrap wrapU, Texture.TextureWrap wrapV) {
/*  38 */     this.texture = texture;
/*     */     
/*  40 */     this.texture.setFilter(minFilter, magFilter);
/*  41 */     this.texture.setWrap(wrapU, wrapV);
/*     */     
/*  43 */     this.iWidth = texture.getWidth();
/*  44 */     this.iHeight = texture.getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/*  50 */     oSB.draw(this.texture, nPosX, -(nPosY + this.iHeight));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, boolean flipX, boolean flipY) {
/*  56 */     draw_1(oSB, nPosX, nPosY, this.iWidth, this.iHeight, 0, 0, this.iWidth, this.iHeight, flipX, flipY);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, float scale) {
/*  60 */     draw(oSB, nPosX, nPosY + (int)(this.iHeight * scale - this.iHeight), 0, 0, this.iWidth, this.iHeight, scale, scale, 0.0F, 0, 0, this.iWidth, this.iHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void drawProvince(SpriteBatch oSB, int nPosX, int nPosY, float scale) {
/*  64 */     draw(oSB, nPosX, nPosY, 0, 0, this.iWidth, this.iHeight, scale, scale, 0.0F, 0, 0, this.iWidth, this.iHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, float scale, float rotation) {
/*  68 */     draw(oSB, nPosX, nPosY + (int)(this.iHeight * scale - this.iHeight), 0, 0, this.iWidth, this.iHeight, scale, scale, rotation, 0, 0, this.iWidth, this.iHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/*  72 */     oSB.draw(this.texture, nPosX, (-nPosY - this.iHeight), nWidth, this.iHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  78 */     oSB.draw(this.texture, nPosX, -(nPosY + nHeight), nWidth, nHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int srcX, int srcY) {
/*  84 */     draw2_2(oSB, nPosX, nPosY, nWidth, nHeight, srcX, srcY, this.iWidth, this.iHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float rotation) {
/*  88 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, 1.0F, 1.0F, rotation, 0, 0, nWidth, nHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipX, boolean flipY) {
/*  92 */     draw2_2(oSB, nPosX, nPosY, nWidth, nHeight, 0, 0, this.iWidth, this.iHeight, flipX, flipY);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float rotation, int srcX) {
/*  96 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, 1.0F, 1.0F, rotation, srcX, 0, nWidth, nHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float rotation, int srcX, boolean flipX) {
/* 100 */     draw(oSB, nPosX, nPosY, 0, 0, nWidth, -nHeight, 1.0F, 1.0F, rotation, srcX, 0, nWidth, nHeight, flipX, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/* 106 */     draw_1(oSB, nPosX, nPosY, nWidth, this.iHeight, 0, 0, nWidth, this.iHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 110 */     draw2_2(oSB, nPosX, nPosY, nWidth, nHeight, 0, 0, nWidth, nHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw2_Scale(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float fScale) {
/* 114 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, fScale, fScale, 0.0F, 0, 0, nWidth, nHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw2_Scale(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipX, boolean flipY, float fScale) {
/* 118 */     draw(oSB, nPosX, nPosY + (int)(nHeight * fScale) - this.iHeight, 0, 0, nWidth, nHeight, fScale, fScale, 0.0F, 0, 0, nWidth, nHeight, flipX, flipY);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float fRotate) {
/* 122 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, 1.0F, 1.0F, fRotate, 0, 0, nWidth, nHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float fRotate, int srcX) {
/* 126 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, 1.0F, 1.0F, fRotate, srcX, 0, nWidth, nHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float fRotate, boolean flipX, boolean flipY) {
/* 130 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, 1.0F, 1.0F, fRotate, 0, 0, nWidth, nHeight, flipX, flipY);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, float fRotate, boolean flipX, boolean flipY, int srcX) {
/* 134 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, 1.0F, 1.0F, fRotate, srcX, 0, nWidth, nHeight, flipX, flipY);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int srcX, int srcY) {
/* 138 */     draw2_2(oSB, nPosX, nPosY, nWidth, nHeight, srcX, srcY, nWidth, nHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int srcX, int srcY, float fRotate) {
/* 142 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, 1.0F, 1.0F, fRotate, srcX, srcY, nWidth, nHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int srcX, int srcY, float fRotate, boolean flipX, boolean flipY) {
/* 146 */     draw2(oSB, nPosX, nPosY, 0, 0, nWidth, nHeight, 1.0F, 1.0F, fRotate, srcX, srcY, nWidth, nHeight, flipX, flipY);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipX) {
/* 150 */     draw2_2(oSB, nPosX, nPosY, nWidth, nHeight, 0, 0, nWidth, nHeight, flipX, false);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, boolean flipX, boolean flipY) {
/* 154 */     draw2_2(oSB, nPosX, nPosY, nWidth, nHeight, 0, 0, nWidth, nHeight, flipX, flipY);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int srcX, int srcY, boolean flipX, boolean flipY) {
/* 158 */     draw2_2(oSB, nPosX, nPosY, nWidth, nHeight, srcX, srcY, nWidth, nHeight, flipX, flipY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void draw(SpriteBatch oSB, int nPosX, int nPosY, int originX, int originY, int nWidth, int nHeight, float scaleX, float scaleY, float rotation, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/* 164 */     oSB.draw(this.texture, nPosX, -(nPosY + this.iHeight), originX, originY, nWidth, nHeight, scaleX, scaleY, rotation, srcX, srcY, srcWidth, srcHeight, flipX, flipY);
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
/*     */   private final void draw_1(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/* 176 */     oSB.draw(this.texture, nPosX, -(nPosY + this.iHeight), nWidth, nHeight, srcX, srcY, srcWidth, srcHeight, flipX, flipY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int originX, int originY, int nWidth, int nHeight, float scaleX, float scaleY, float rotation, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/* 185 */     oSB.draw(this.texture, nPosX, -(nPosY + nHeight), originX, originY, nWidth, nHeight, scaleX, scaleY, rotation, srcX, srcY, srcWidth, srcHeight, flipX, flipY);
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
/*     */   private final void draw2_2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/* 197 */     oSB.draw(this.texture, nPosX, -(nPosY + nHeight), nWidth, nHeight, srcX, srcY, srcWidth, srcHeight, flipX, flipY);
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
/*     */   public final Texture getTexture() {
/* 209 */     return this.texture;
/*     */   }
/*     */   
/*     */   public final int getWidth() {
/* 213 */     return this.iWidth;
/*     */   }
/*     */   
/*     */   public final int getHeight() {
/* 217 */     return this.iHeight;
/*     */   }
/*     */   
/*     */   public final void dispose() {
/* 221 */     if (this.texture != null) {
/* 222 */       this.texture.dispose();
/*     */     }
/* 224 */     this.texture = null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\textures\Image.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */