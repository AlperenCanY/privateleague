/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Button_Advantage_Title
/*    */   extends Button
/*    */ {
/*    */   public boolean unlocked;
/*    */   
/*    */   public Button_Advantage_Title(boolean unlocked, String sText, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 17 */     init(sText, CFG.FONT_BOLD_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 19 */     this.unlocked = unlocked;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 24 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.75F));
/* 25 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */     
/* 27 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE3.r, Colors.COLOR_GRADIENT_OVER_BLUE3.g, Colors.COLOR_GRADIENT_OVER_BLUE3.b, 0.75F));
/*    */     
/* 29 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */ 
/*    */     
/* 32 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/* 33 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 34 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/* 35 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*    */     
/* 37 */     if (this.unlocked) {
/* 38 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.35F));
/* 39 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 40 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*    */       
/* 42 */       if (getIsHovered() || isActive) {
/* 43 */         oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.35F));
/* 44 */         Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2);
/*    */       }
/*    */     
/*    */     }
/* 48 */     else if (getIsHovered() || isActive) {
/* 49 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 50 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/*    */     } 
/*    */ 
/*    */     
/* 54 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 55 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() + iTranslateY, getWidth(), CFG.PADDING);
/*    */     
/* 57 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 58 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 59 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*    */     
/* 61 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 62 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/* 63 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*    */     
/* 65 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 66 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 67 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*    */     
/* 69 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 73 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 78 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public Color getColorBonus() {
/* 82 */     return getIsHovered() ? Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER : Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*    */   }
/*    */   
/*    */   public final float getImageScale(int iImageID) {
/* 86 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 90 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Advantage_Title.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */