/*     */ package aoc.kingdoms.lukasz.textures;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ 
/*     */ public class ImageRegion
/*     */ {
/*   9 */   private TextureRegion textureRegion = new TextureRegion();
/*     */   
/*     */   private int iWidth;
/*     */   
/*     */   private int iHeight;
/*  14 */   private int iRegionWidth = 1;
/*  15 */   private int iRegionHeight = 1;
/*     */ 
/*     */ 
/*     */   
/*     */   protected ImageRegion(Texture texture, int regionWidth, int regionHeight) {
/*  20 */     init(texture, Texture.TextureFilter.Linear, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge, regionWidth, regionHeight);
/*     */   }
/*     */   
/*     */   protected ImageRegion(Texture texture, Texture.TextureFilter nTextureFilter, int regionWidth, int regionHeight) {
/*  24 */     init(texture, nTextureFilter, nTextureFilter, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge, regionWidth, regionHeight);
/*     */   }
/*     */   
/*     */   protected ImageRegion(Texture texture, Texture.TextureFilter nTextureFilter, int regionHeight) {
/*  28 */     init(texture, nTextureFilter, nTextureFilter, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge, regionHeight);
/*     */   }
/*     */   
/*     */   protected ImageRegion(Texture texture, Texture.TextureFilter nTextureFilter, Texture.TextureWrap nTextureWrap, int regionWidth, int regionHeight) {
/*  32 */     init(texture, nTextureFilter, nTextureFilter, nTextureWrap, nTextureWrap, regionWidth, regionHeight);
/*     */   }
/*     */   
/*     */   protected ImageRegion(Texture texture, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, int regionWidth, int regionHeight) {
/*  36 */     init(texture, minFilter, magFilter, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge, regionWidth, regionHeight);
/*     */   }
/*     */   
/*     */   protected ImageRegion(Texture texture, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, Texture.TextureWrap wrapU, Texture.TextureWrap wrapV, int regionWidth, int regionHeight) {
/*  40 */     init(texture, minFilter, magFilter, wrapU, wrapV, regionWidth, regionHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init(Texture texture, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, Texture.TextureWrap wrapU, Texture.TextureWrap wrapV, int regionHeight) {
/*  46 */     this.textureRegion.setTexture(texture);
/*     */     
/*  48 */     this.textureRegion.getTexture().setFilter(minFilter, magFilter);
/*  49 */     this.textureRegion.getTexture().setWrap(wrapU, wrapV);
/*     */     
/*  51 */     this.iRegionWidth = this.textureRegion.getTexture().getWidth();
/*  52 */     this.iRegionHeight = regionHeight;
/*     */     
/*  54 */     this.iWidth = texture.getWidth();
/*  55 */     this.iHeight = texture.getHeight();
/*     */   }
/*     */   
/*     */   public final void init(Texture texture, Texture.TextureFilter minFilter, Texture.TextureFilter magFilter, Texture.TextureWrap wrapU, Texture.TextureWrap wrapV, int regionWidth, int regionHeight) {
/*  59 */     this.textureRegion.setTexture(texture);
/*     */     
/*  61 */     this.textureRegion.getTexture().setFilter(minFilter, magFilter);
/*  62 */     this.textureRegion.getTexture().setWrap(wrapU, wrapV);
/*     */     
/*  64 */     this.iRegionWidth = regionWidth;
/*  65 */     this.iRegionHeight = regionHeight;
/*     */     
/*  67 */     this.iWidth = texture.getWidth();
/*  68 */     this.iHeight = texture.getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB) {
/*  74 */     draw(oSB, 0, 0, 0, 0, this.iWidth, this.iHeight, 1.0F, 1.0F, 0.0F, 0, 0, this.iWidth, this.iHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/*  78 */     draw(oSB, nPosX, nPosY, 0, 0, this.iWidth, this.iHeight, 1.0F, 1.0F, 0.0F, 0, 0, this.iWidth, this.iHeight, false, false);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, boolean flipX) {
/*  82 */     draw(oSB, nPosX, nPosY, 0, 0, this.iWidth, this.iHeight, 1.0F, 1.0F, 0.0F, 0, 0, this.iWidth, this.iHeight, flipX, false);
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, boolean flipX, boolean flipY) {
/*  86 */     draw(oSB, nPosX, nPosY, 0, 0, this.iWidth, this.iHeight, 1.0F, 1.0F, 0.0F, 0, 0, this.iWidth, this.iHeight, flipX, flipY);
/*     */   }
/*     */   
/*     */   public final void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  90 */     draw(oSB, nPosX, nPosY + nHeight - this.iHeight, 0, 0, nWidth, nHeight, 1.0F, 1.0F, 0.0F, 0, 0, nWidth, nHeight, false, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, int originX, int originY, int nWidth, int nHeight, float scaleX, float scaleY, float rotation, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/*  96 */     oSB.draw(this.textureRegion.getTexture(), nPosX, (-nPosY - this.iHeight), originX, originY, nWidth, nHeight, scaleX, scaleY, rotation, srcX, srcY, srcWidth, srcHeight, flipX, flipY);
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
/*     */   public final void drawRegion(SpriteBatch oSB) {
/* 110 */     drawRegion(oSB, 0, 0);
/*     */   }
/*     */   
/*     */   public final void drawRegion(SpriteBatch oSB, int nPosX, int nPosY) {
/* 114 */     drawRegion(oSB, nPosX, nPosY, this.iRegionWidth, this.iRegionHeight);
/*     */   }
/*     */   
/*     */   public final void drawRegion(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
/* 118 */     oSB.draw(this.textureRegion, nPosX, (-nPosY - nHeight), nWidth, nHeight);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final TextureRegion getTextureRegion() {
/* 125 */     return this.textureRegion;
/*     */   }
/*     */   
/*     */   public final Texture getTexture() {
/* 129 */     return this.textureRegion.getTexture();
/*     */   }
/*     */   
/*     */   public final int getWidth() {
/* 133 */     return this.iWidth;
/*     */   }
/*     */   
/*     */   public final int getHeight() {
/* 137 */     return this.iHeight;
/*     */   }
/*     */   
/*     */   public final int getRegionWidth() {
/* 141 */     return this.iRegionWidth;
/*     */   }
/*     */   
/*     */   public final int getRegionHeight() {
/* 145 */     return this.iRegionHeight;
/*     */   }
/*     */   
/*     */   public final void dispose() {
/* 149 */     if (this.textureRegion.getTexture() != null) {
/* 150 */       this.textureRegion.getTexture().dispose();
/*     */     }
/* 152 */     this.textureRegion = null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\textures\ImageRegion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */