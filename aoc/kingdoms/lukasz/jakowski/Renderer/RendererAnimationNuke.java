/*    */ package aoc.kingdoms.lukasz.jakowski.Renderer;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RendererAnimationNuke
/*    */ {
/* 18 */   public int iProvinceID = 0;
/*    */   
/* 20 */   public int iPosX = 0;
/* 21 */   public int iPosY = 0;
/*    */   
/* 23 */   public long lTime = 0L;
/*    */   
/* 25 */   public int currentIMG = 0;
/*    */   
/* 27 */   public int TURN_ID = 0;
/*    */   public boolean remove = false;
/*    */   
/*    */   public RendererAnimationNuke(int iProvinceID) {
/* 31 */     this.iProvinceID = iProvinceID;
/*    */     
/* 33 */     if (Game.getProvince(iProvinceID).getCitiesSize() > 0) {
/* 34 */       this.iPosX = Game.getProvince(iProvinceID).getCity(0).getPosX();
/* 35 */       this.iPosY = Game.getProvince(iProvinceID).getCity(0).getPosY();
/*    */     } else {
/*    */       
/* 38 */       this.iPosX = (Game.getProvince(iProvinceID)).iCenterShiftX;
/* 39 */       this.iPosY = (Game.getProvince(iProvinceID)).iCenterShiftY;
/*    */     } 
/*    */     
/* 42 */     this.TURN_ID = Game_Calendar.TURN_ID;
/*    */   }
/*    */   
/* 45 */   public static long lastTimeNukePlayed = 0L;
/*    */   
/*    */   public void draw(SpriteBatch oSB) {
/* 48 */     if (Game_Calendar.TURN_ID - this.TURN_ID > 60) {
/* 49 */       this.remove = true;
/*    */     }
/*    */     
/* 52 */     if (Game.getProvince(this.iProvinceID).getDrawProvince() && !this.remove) {
/* 53 */       if (this.lTime == 0L) {
/* 54 */         this.lTime = CFG.currentTimeMillis;
/*    */         
/* 56 */         if (lastTimeNukePlayed + GameValues.atomic.ATOMIC_BOMB_SOUND_EFFECT_LOCK_TIME < CFG.currentTimeMillis) {
/* 57 */           lastTimeNukePlayed = CFG.currentTimeMillis;
/* 58 */           Game.soundsManager.playSound(SoundsManager.SOUND_NUKE, Game.soundsManager.getSoundsVolumeMaster());
/*    */         } 
/*    */       } 
/*    */       
/* 62 */       float fProgress = 0.1F + 0.9F * Math.min(1.0F, (float)(CFG.currentTimeMillis - this.lTime) / GameValues.atomic.ATOMIC_BOMB_ANIMATION_TIME);
/*    */       
/* 64 */       int currentW = (int)(ImageManager.getImage(((Integer)Images.nukeImg.get(0)).intValue()).getWidth() * Game.mapScale.getCurrentScale());
/* 65 */       int currentH = (int)(ImageManager.getImage(((Integer)Images.nukeImg.get(0)).intValue()).getHeight() * Game.mapScale.getCurrentScale());
/*    */       
/* 67 */       int nPosX = (int)((this.iPosX + Game.getProvince(this.iProvinceID).getTranslateProvincePosX()) * Game.mapScale.getCurrentScale());
/* 68 */       int nPosY = (int)((this.iPosY + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale());
/*    */       
/* 70 */       float fProgress2 = 1.0F - 0.9F * Math.min(1.0F, this.currentIMG / Images.nukeIMGSize);
/*    */       
/* 72 */       oSB.setColor(new Color(Colors.HOVER_YELLOW.r, Colors.HOVER_YELLOW.g, Colors.HOVER_YELLOW.b, 0.2F * fProgress2));
/* 73 */       Images.gradientXY.draw(oSB, nPosX - currentW, nPosY - currentH, currentW * 2, currentH);
/* 74 */       Images.gradientXY.draw(oSB, nPosX - currentW, nPosY + currentH - currentH, currentW * 2, currentH, false, true);
/*    */       
/* 76 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 77 */       ImageManager.getImage(((Integer)Images.nukeImg.get(this.currentIMG)).intValue()).draw(oSB, nPosX - currentW / 2, nPosY - currentH / 2, currentW, currentH);
/*    */       
/* 79 */       if (fProgress >= 1.0F) {
/* 80 */         this.currentIMG++;
/* 81 */         this.lTime = CFG.currentTimeMillis;
/*    */         
/* 83 */         if (this.currentIMG >= Images.nukeIMGSize) {
/* 84 */           this.currentIMG = 0;
/* 85 */           this.remove = true;
/*    */         } 
/*    */       } 
/*    */       
/* 89 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Renderer\RendererAnimationNuke.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */