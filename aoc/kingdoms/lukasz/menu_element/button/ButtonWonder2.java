/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.WondersManager;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonWonder2
/*    */   extends Button {
/*    */   public int wonderID;
/*    */   public int iProvinceID;
/*    */   
/*    */   public ButtonWonder2(int iPosX, int iPosY, int wonderID, int iProvinceID) {
/* 19 */     this.wonderID = wonderID;
/* 20 */     this.iProvinceID = iProvinceID;
/*    */     
/* 22 */     init((String)null, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 27 */     ((Image)WondersManager.wonderImages.get(((WondersManager.Wonders)WondersManager.wonders.get(this.wonderID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.wonderFrame).getWidth(), ImageManager.getImage(Images.wonderFrame).getHeight());
/*    */     
/* 29 */     ImageManager.getImage(Images.wonderFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/* 30 */     oSB.setColor(Color.WHITE);
/*    */     
/* 32 */     if ((Game.getProvince(this.iProvinceID)).wonderConstruction != null) {
/* 33 */       float fUnderConstruction = (Game.getProvince(this.iProvinceID)).wonderConstruction.daysLeft / (Game.getProvince(this.iProvinceID)).wonderConstruction.investTime;
/*    */       
/* 35 */       if (fUnderConstruction < 0.0F) {
/* 36 */         fUnderConstruction = 0.0F;
/*    */       }
/*    */       
/* 39 */       oSB.setColor(new Color(ProvinceDraw.progressBarBG));
/* 40 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY);
/*    */       
/* 42 */       oSB.setColor(new Color(ProvinceDraw.progressBar));
/* 43 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY, (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * (1.0F - fUnderConstruction)), ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*    */       
/* 45 */       oSB.setColor(Color.WHITE);
/* 46 */       ImageManager.getImage(Images.progressBarFrame).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrame).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() + iTranslateY);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*    */   
/*    */   public static int getButtonHeight() {
/* 54 */     return ImageManager.getImage(Images.wonderFrame).getHeight();
/*    */   }
/*    */   
/*    */   public static int getButtonWidth() {
/* 58 */     return ImageManager.getImage(Images.wonderFrame).getWidth();
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 63 */     this.menuElementHover = ButtonWonderProvince.getHoverWonder(this.iProvinceID, this.wonderID, false);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonWonder2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */