/*     */ package aoc.kingdoms.lukasz.map.clouds;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CloudsManager
/*     */ {
/*  20 */   public List<Image> imageCloud = new ArrayList<>();
/*  21 */   public List<Integer> imageCloudMaxDimension = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*  25 */   private List<Cloud> lClouds = new ArrayList<>();
/*  26 */   private int iCloudsSize = 0;
/*     */   
/*  28 */   private long lTimeDimOutAlpha = 0L;
/*  29 */   private long lTimeDimInAlpha = 0L; public CloudsSettings cloudsSettings; public static class CloudsSettings {
/*  30 */     public int numOfCloudImages; public int maxNumOfCloudsInTheGame; public float spawnCloudChance; public int spawnAnimationTime; public float moveSpeedX; public float moveSpeedY; public int shadowX; public int shadowY; public float minAlpha; public float randomAlpha; public float drawCloudsMinScale; public float drawCloudsMaxScale; } public boolean loadClouds() { return (CFG.isDesktop() || GameValues.value.MOBILE_LOAD_CLOUDS); } private float fDimAlpha = 1.0F;
/*     */   public final void loadCloudsImages() { if (loadClouds()) { int i; for (i = 0; i < this.cloudsSettings.numOfCloudImages; i++)
/*     */         this.imageCloud.add(ImageManager.loadImage("gfx/clouds/" + i + ".png"));  for (i = 0; i < this.cloudsSettings.numOfCloudImages; i++)
/*     */         this.imageCloudMaxDimension.add(Integer.valueOf(Math.max(((Image)this.imageCloud.get(i)).getWidth(), ((Image)this.imageCloud.get(i)).getHeight())));  for (i = 0; i < 25; i++)
/*     */         addCloud();  }
/*     */      }
/*     */   public final void readSettings() { Json json = new Json(); FileHandle file = FileManager.loadFile("gfx/clouds/" + (Game.highTextureSettings ? "Config.json" : "ConfigLow.json")); this.cloudsSettings = (CloudsSettings)json.fromJson(CloudsSettings.class, file); this.cloudsSettings.moveSpeedY = Math.max(0.1F, this.cloudsSettings.moveSpeedY); this.cloudsSettings.randomAlpha = Math.min(1.0F, this.cloudsSettings.randomAlpha); if (!loadClouds())
/*     */       this.cloudsSettings.numOfCloudImages = 0;  }
/*  38 */   public final void addCloud() { addCloud(Game.oR.nextInt(Game.mapBG.getWidth()), Game.oR.nextInt(Game.mapBG.getHeight())); } public CloudsManager() { this.cloudsSettings = new CloudsSettings();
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
/* 149 */     this.cloudsInterface = new CloudsInterface() { public void drawCloudsInterface(SpriteBatch oSB) {} }
/*     */       ; readSettings(); } public final void addCloud(int nPosX, int nPosY) { if (this.iCloudsSize < this.cloudsSettings.maxNumOfCloudsInTheGame && this.cloudsSettings.numOfCloudImages > 0) { int tempID = Game.oR.nextInt(this.imageCloud.size()); this.lClouds.add(new Cloud(tempID, nPosX, nPosY, (10 + Game.oR.nextInt(20) + Game.oR.nextInt(25) + Game.oR.nextInt(25) + Game.oR.nextInt(46)) / 100.0F, Game.oR.nextInt(360))); this.iCloudsSize = this.lClouds.size(); }  } public static int updateInViewID = 0; public CloudsInterface cloudsInterface; public final void updateClouds() { int i; for (i = this.lClouds.size() - 1; i >= 0; i--) { if (((Cloud)this.lClouds.get(i)).removeCloud()) { this.lClouds.remove(i); this.iCloudsSize = this.lClouds.size(); }  }  randomSpawnCloud(); for (i = 0; i < this.iCloudsSize; i++)
/*     */       ((Cloud)this.lClouds.get(i)).update();  updateInViewID = (updateInViewID + 1) % 8; for (i = updateInViewID; i < this.iCloudsSize; i += 8)
/*     */       ((Cloud)this.lClouds.get(i)).updateIsInView();  }
/*     */   public final void randomSpawnCloud() { if (Game.oR.nextFloat() < this.cloudsSettings.spawnCloudChance)
/*     */       addCloud();  }
/* 155 */   public final void updateCloudsInterface() { if (!Game.settingsManager.CLOUDS) {
/* 156 */       this.cloudsInterface = new CloudsInterface()
/*     */         {
/*     */           public void drawCloudsInterface(SpriteBatch oSB) {}
/*     */         };
/*     */       
/* 161 */       this.lClouds.clear();
/* 162 */       this.iCloudsSize = 0;
/*     */     } else {
/*     */       
/* 165 */       this.cloudsInterface = new CloudsInterface()
/*     */         {
/*     */           public void drawCloudsInterface(SpriteBatch oSB) {
/* 168 */             CloudsManager.this.drawClouds(oSB);
/*     */           }
/*     */         };
/*     */     }  }
/*     */   
/*     */   public static interface CloudsInterface {
/*     */     void drawCloudsInterface(SpriteBatch param1SpriteBatch); }
/*     */   
/*     */   public final void drawClouds(SpriteBatch oSB) {
/* 177 */     if (Game.mapScale.getCurrentScale() > this.cloudsSettings.drawCloudsMinScale && Game.mapScale
/* 178 */       .getCurrentScale() < this.cloudsSettings.drawCloudsMaxScale) {
/*     */       
/* 180 */       this.lTimeDimOutAlpha = CFG.currentTimeMillis;
/*     */       
/* 182 */       if (this.fDimAlpha < 1.0F) {
/* 183 */         this.fDimAlpha = Math.max(1.0F * (float)(CFG.currentTimeMillis - this.lTimeDimInAlpha) / Game.cloudsAnimation.cloudsSettings.spawnAnimationTime, 0.0F);
/* 184 */         this.fDimAlpha = Math.min(this.fDimAlpha, 1.0F);
/*     */       } 
/*     */       
/* 187 */       drawClouds(oSB, this.fDimAlpha);
/*     */     } else {
/*     */       
/* 190 */       this.fDimAlpha = Math.max(1.0F - 1.0F * (float)(CFG.currentTimeMillis - this.lTimeDimOutAlpha) / Game.cloudsAnimation.cloudsSettings.spawnAnimationTime, 0.0F);
/*     */       
/* 192 */       this.lTimeDimInAlpha = CFG.currentTimeMillis - (long)(Game.cloudsAnimation.cloudsSettings.spawnAnimationTime * this.fDimAlpha);
/*     */       
/* 194 */       if (this.fDimAlpha > 0.01F) {
/* 195 */         drawClouds(oSB, this.fDimAlpha);
/*     */       }
/*     */     } 
/*     */     
/* 199 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void drawClouds(SpriteBatch oSB, float modAlpha) {
/* 203 */     updateClouds();
/*     */     
/*     */     int i;
/* 206 */     for (i = 0; i < this.iCloudsSize; i++) {
/* 207 */       if (((Cloud)this.lClouds.get(i)).isInView) {
/* 208 */         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, ((Cloud)this.lClouds.get(i)).fAlpha * modAlpha));
/*     */         
/* 210 */         ((Image)this.imageCloud.get(((Cloud)this.lClouds.get(i)).iCloudImageID)).draw(oSB, 
/* 211 */             (int)((Cloud)this.lClouds.get(i)).iPosX + ((Cloud)this.lClouds.get(i)).iPosX_SecondSideOfMap + Game.mapCoords.getPosX() + ((Cloud)this.lClouds.get(i)).iShadowX, 
/* 212 */             (int)((Cloud)this.lClouds.get(i)).iPosY + Game.mapCoords.getPosY() + ((Cloud)this.lClouds.get(i)).iShadowY, ((Cloud)this.lClouds.get(i)).fScale * 0.75F, ((Cloud)this.lClouds.get(i)).iRotate);
/*     */       } 
/*     */     } 
/*     */     
/* 216 */     if (Game.mapScale.getCurrentScale() < 1.0F) {
/* 217 */       modAlpha *= 1.0F + (1.0F - Game.mapScale.getCurrentScale()) / 2.0F;
/*     */     }
/*     */ 
/*     */     
/* 221 */     for (i = 0; i < this.iCloudsSize; i++) {
/* 222 */       if (((Cloud)this.lClouds.get(i)).isInView) {
/* 223 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, ((Cloud)this.lClouds.get(i)).fAlpha * modAlpha));
/*     */         
/* 225 */         ((Image)this.imageCloud.get(((Cloud)this.lClouds.get(i)).iCloudImageID)).draw(oSB, 
/* 226 */             (int)((Cloud)this.lClouds.get(i)).iPosX + ((Cloud)this.lClouds.get(i)).iPosX_SecondSideOfMap + Game.mapCoords.getPosX(), 
/* 227 */             (int)((Cloud)this.lClouds.get(i)).iPosY + Game.mapCoords.getPosY(), ((Cloud)this.lClouds.get(i)).fScale, ((Cloud)this.lClouds.get(i)).iRotate);
/*     */       } 
/*     */     } 
/*     */     
/* 231 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\clouds\CloudsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */