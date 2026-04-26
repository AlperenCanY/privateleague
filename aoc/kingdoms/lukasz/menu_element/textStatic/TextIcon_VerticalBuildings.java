/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class TextIcon_VerticalBuildings
/*    */   extends Button
/*    */ {
/*    */   public int imageID;
/*    */   public int iconWidth;
/*    */   public int iconHeight;
/* 20 */   public int lastValue = -997654;
/* 21 */   public int lastValue2 = -997654;
/*    */   
/* 23 */   public Color mainTextColor = Colors.BUTTON_TEXT;
/*    */   
/*    */   public TextIcon_VerticalBuildings(String sText, int imageID, int iPosX, int iPosY, int nWidth, int nHeight) {
/* 26 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, iPosX, iPosY, nWidth, nHeight, true, true, false, false);
/*    */     
/* 28 */     this.imageID = imageID;
/*    */     
/* 30 */     float iconScale = getImageScale(imageID) * 1.2F;
/* 31 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/* 32 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 37 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 38 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 39 */     oSB.setColor(Color.WHITE);
/*    */     
/* 41 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, getBoxAlpha(getClickable(), getIsHovered(), isActive) / 2.0F));
/* 42 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - this.iconHeight - CFG.PADDING * 2 + iTranslateY, getWidth(), this.iconHeight + CFG.PADDING * 2, 1.0F);
/* 43 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 47 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 52 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING - this.iconHeight + iTranslateY, this.iconWidth, this.iconHeight);
/*    */     
/* 54 */     Renderer.drawTextWithShadowRotated(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING + iTranslateX, getPosY() + (getHeight() - CFG.PADDING * 2 - this.iconHeight) / 2 + getTextWidth() / 2 + iTranslateY, getColor(isActive), 90.0F);
/*    */   }
/*    */   
/*    */   private final float getImageScale(int iImageID) {
/* 58 */     return CFG.TEXT_HEIGHT_SMALL / ImageManager.getImage(iImageID).getWidth();
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTextToDraw() {
/* 63 */     if (this.lastValue != (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsLimit || this.lastValue2 != Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots()) {
/* 64 */       setText("" + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots() + " / " + (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsLimit);
/*    */       
/* 66 */       this.lastValue = (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).iBuildingsLimit;
/* 67 */       this.lastValue2 = Game.getProvince(InGame_ProvinceInfo.iProvinceID).getUsedBuildingsSlots();
/*    */       
/* 69 */       if (this.lastValue == this.lastValue2) {
/* 70 */         this.mainTextColor = Colors.COLOR_TEXT_NEGATIVE;
/*    */       } else {
/* 72 */         this.mainTextColor = Colors.BUTTON_TEXT;
/*    */       } 
/*    */     } 
/*    */     
/* 76 */     return super.getTextToDraw();
/*    */   }
/*    */ 
/*    */   
/*    */   protected Color getColor(boolean isActive) {
/* 81 */     if (isActive) {
/* 82 */       return Colors.BUTTON_TEXT_ACTIVE;
/*    */     }
/* 84 */     if (getIsHovered()) {
/* 85 */       return Colors.BUTTON_TEXT_HOVERED;
/*    */     }
/*    */     
/* 88 */     return getClickable() ? this.mainTextColor : Colors.BUTTON_TEXT_DISABLED;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon_VerticalBuildings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */