/*    */ package aoc.kingdoms.lukasz.menu_element;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivilizationAdvantages;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Empty_AdvantageBG
/*    */   extends Empty
/*    */ {
/*    */   public Empty_AdvantageBG(int iPosX, int iPosY, int iWidth, int iHeight) {
/* 15 */     super(iPosX, iPosY, iWidth, iHeight);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 20 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.3F));
/* 21 */     Images.pix.draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, getHeight());
/*    */     
/* 23 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/* 24 */     Images.gradientFull.draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, getHeight(), false, true);
/*    */     
/* 26 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 27 */     Images.gradientFull.draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + 1 + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, 1);
/* 28 */     Images.gradientFull.draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, 1);
/*    */     
/* 30 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 31 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, CFG.PADDING * 2);
/* 32 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, CFG.PADDING * 2, false, true);
/*    */     
/* 34 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 35 */     Images.gradientFull.draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, 1);
/* 36 */     Images.gradientFull.draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, 1);
/*    */     
/* 38 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 39 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() - InGame_CivilizationAdvantages.iMenuWidth + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, InGame_CivilizationAdvantages.iMenuWidth, CFG.PADDING, false, true);
/*    */     
/* 41 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean playSFX_Hovered() {
/* 46 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\Empty_AdvantageBG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */