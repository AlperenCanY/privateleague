/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class ButtonArmyIcon_Green
/*    */   extends ButtonArmyIcon
/*    */ {
/*    */   public ButtonArmyIcon_Green(int imageID, int iPosX, int iPosY) {
/* 14 */     super(imageID, iPosX, iPosY);
/*    */   }
/*    */   
/*    */   public ButtonArmyIcon_Green(int imageID, int iPosX, int iPosY, boolean checkbox) {
/* 18 */     super(imageID, iPosX, iPosY, checkbox);
/*    */   }
/*    */   
/*    */   public ButtonArmyIcon_Green(int imageID, int iPosX, int iPosY, boolean checkbox, String armyKey) {
/* 22 */     super(imageID, iPosX, iPosY, checkbox, armyKey);
/*    */   }
/*    */   
/*    */   public ButtonArmyIcon_Green(int imageID, int iPosX, int iPosY, boolean checkbox, String armyKey, int buttonH) {
/* 26 */     super(imageID, iPosX, iPosY, checkbox, armyKey, buttonH);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 33 */     if (this.checkbox) {
/* 34 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG_GREEN.r, Colors.COLOR_NOTIFICATION_BG_GREEN.g, Colors.COLOR_NOTIFICATION_BG_GREEN.b, 0.5F));
/* 35 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 36 */       oSB.setColor(Color.WHITE);
/*    */       
/* 38 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG_GREEN.r, Colors.COLOR_NOTIFICATION_BG_GREEN.g, Colors.COLOR_NOTIFICATION_BG_GREEN.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/* 39 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 40 */       oSB.setColor(Color.WHITE);
/*    */       
/* 42 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.3F));
/* 43 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */       
/* 45 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.35F));
/* 46 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */       
/* 48 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.3F));
/* 49 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */ 
/*    */       
/* 52 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 53 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 54 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*    */       
/* 56 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 57 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */       
/* 59 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 60 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 61 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*    */       
/* 63 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.85F));
/* 64 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 65 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*    */ 
/*    */       
/* 68 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 69 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 70 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*    */       
/* 72 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_GREEN.r, Colors.COLOR_NOTIFICATION_OVER_GREEN.g, Colors.COLOR_NOTIFICATION_OVER_GREEN.b, 0.9F));
/* 73 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 74 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*    */       
/* 76 */       oSB.setColor(Color.WHITE);
/*    */       
/* 78 */       if (getIsHovered() || isActive) {
/* 79 */         oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.8F));
/* 80 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */         
/* 82 */         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 83 */         Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 84 */         oSB.setColor(Color.WHITE);
/*    */       } 
/*    */       
/* 87 */       oSB.setColor(Color.WHITE);
/*    */     } else {
/* 89 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, ButtonArmyID.getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 90 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 91 */       oSB.setColor(Color.WHITE);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyIcon_Green.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */