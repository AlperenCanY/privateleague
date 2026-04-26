/*     */ package aoc.kingdoms.lukasz.map.clouds;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Cloud
/*     */ {
/*     */   private boolean animationStart = true;
/*     */   public int iCloudImageID;
/*     */   public boolean isInView;
/*     */   public float iPosX;
/*     */   public int iPosX_SecondSideOfMap;
/*     */   public float iPosY;
/*     */   public float fScale;
/*     */   public int iRotate;
/*     */   public float fAlpha;
/*     */   public float fFinalAlpha;
/*     */   public int iShadowX;
/*     */   public int iShadowY;
/*     */   private long lTime;
/*  30 */   public int iMax_WidthHeight = 0;
/*  31 */   public int iHeight_RemoveCloud = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Cloud(int iCloudImageID, int nPosX, int nPosY, float fScale, int iRotate) {
/*  37 */     init(iCloudImageID, nPosX, nPosY, fScale, iRotate);
/*     */   }
/*     */   
/*     */   public final void init(int iCloudImageID, int nPosX, int nPosY, float fScale, int iRotate) {
/*  41 */     this.iCloudImageID = iCloudImageID;
/*  42 */     this.iRotate = iRotate;
/*     */     
/*  44 */     this.iPosX = nPosX;
/*  45 */     this.iPosY = nPosY;
/*     */     
/*  47 */     this.fScale = fScale;
/*     */     
/*  49 */     this.fFinalAlpha = Game.cloudsAnimation.cloudsSettings.minAlpha + Game.oR.nextInt(Math.max(1, (int)(Game.cloudsAnimation.cloudsSettings.randomAlpha * 1000.0F))) / 1000.0F;
/*  50 */     this.fAlpha = 0.0F;
/*     */     
/*  52 */     this.iShadowX = (int)(Game.cloudsAnimation.cloudsSettings.shadowX * Math.max(1.0F, fScale));
/*  53 */     this.iShadowY = (int)(Game.cloudsAnimation.cloudsSettings.shadowY * Math.max(1.0F, fScale));
/*     */     
/*  55 */     this.lTime = CFG.currentTimeMillis;
/*     */     
/*  57 */     this.iMax_WidthHeight = (int)(((Integer)Game.cloudsAnimation.imageCloudMaxDimension.get(iCloudImageID)).intValue() * fScale);
/*  58 */     this.iHeight_RemoveCloud = (int)(-((Image)Game.cloudsAnimation.imageCloud.get(iCloudImageID)).getHeight() * fScale);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update() {
/*  64 */     this.iPosX += Game.cloudsAnimation.cloudsSettings.moveSpeedX;
/*  65 */     this.iPosY -= Game.cloudsAnimation.cloudsSettings.moveSpeedY;
/*     */     
/*  67 */     if (this.iPosX + ((Image)Game.cloudsAnimation.imageCloud.get(this.iCloudImageID)).getWidth() * this.fScale > Game.mapBG.getWidth()) {
/*  68 */       this.iPosX -= Game.mapBG.getWidth();
/*     */     }
/*     */     
/*  71 */     if (this.animationStart) {
/*  72 */       this.fAlpha = Math.min(this.fFinalAlpha * (float)(CFG.currentTimeMillis - this.lTime) / Game.cloudsAnimation.cloudsSettings.spawnAnimationTime, this.fFinalAlpha);
/*     */       
/*  74 */       if (CFG.currentTimeMillis - this.lTime > Game.cloudsAnimation.cloudsSettings.spawnAnimationTime) {
/*  75 */         this.animationStart = false;
/*  76 */         this.fAlpha = this.fFinalAlpha;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateIsInView() {
/*  82 */     if (inViewY()) {
/*  83 */       if (inViewX()) {
/*  84 */         this.isInView = true;
/*  85 */         this.iPosX_SecondSideOfMap = 0;
/*     */         return;
/*     */       } 
/*  88 */       if (Game.mapCoords.getSecondSideOfMap() && 
/*  89 */         inViewX2()) {
/*  90 */         this.isInView = true;
/*  91 */         this.iPosX_SecondSideOfMap = Game.mapBG.getWidth();
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*     */     
/*  97 */     this.isInView = false;
/*     */   }
/*     */   
/*     */   public final boolean inViewY() {
/* 101 */     return ((Game.inViewY_CordsY_Height + this.iMax_WidthHeight) >= this.iPosY && (Game.inViewY_CordsY - this.iMax_WidthHeight) <= this.iPosY + this.iMax_WidthHeight);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean inViewX() {
/* 106 */     return ((Game.inViewX_CordsX_Width + this.iMax_WidthHeight) >= this.iPosX && (Game.inViewX_CordsX - this.iMax_WidthHeight) <= this.iPosX + this.iMax_WidthHeight);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean inViewX2() {
/* 111 */     return ((Game.inViewX_CordsX_Width + this.iMax_WidthHeight) >= this.iPosX + Game.mapBG.getWidth() && (Game.inViewX_CordsX - this.iMax_WidthHeight) <= this.iPosX + Game.mapBG
/* 112 */       .getWidth() + this.iMax_WidthHeight);
/*     */   }
/*     */   
/*     */   public final boolean removeCloud() {
/* 116 */     if (this.iPosY < this.iHeight_RemoveCloud) {
/* 117 */       return true;
/*     */     }
/*     */     
/* 120 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\clouds\Cloud.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */