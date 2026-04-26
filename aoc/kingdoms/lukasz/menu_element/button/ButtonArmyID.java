/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ButtonArmyID
/*    */   extends Button
/*    */ {
/* 26 */   public int iCivID = 0;
/* 27 */   public int iProvinceID = 0;
/*    */   
/*    */   public ButtonArmyID(int iCivID, int iProvinceID, String nArmy, int iPosX, int iPosY, int nID) {
/* 30 */     init(nArmy, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, 75, getButtonHeight(), true, true, false, false);
/* 31 */     setCurrent(nID);
/* 32 */     this.iCivID = iCivID;
/* 33 */     this.iProvinceID = iProvinceID;
/*    */     
/* 35 */     setWidth(ImageManager.getImage(Images.flag_rect).getWidth() + getTextWidth() + CFG.PADDING * 3);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 41 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, isArmyActive() ? 1.0F : getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/* 42 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 43 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 47 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.5F)) : 0.2F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 52 */     if (this.iCivID < 0) {
/* 53 */       ImageManager.getImage(Images.rebelsFlag).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flag_rect).getWidth(), ImageManager.getImage(Images.flag_rect).getHeight());
/*    */     } else {
/*    */       
/* 56 */       Game.getCiv(this.iCivID).getFlag().draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flag_rect).getWidth(), ImageManager.getImage(Images.flag_rect).getHeight());
/*    */     } 
/*    */     
/* 59 */     ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flag_rect).getHeight() / 2 + iTranslateY);
/*    */     
/* 61 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + ImageManager.getImage(Images.flag_rect).getWidth() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*    */   }
/*    */   
/*    */   public static int getButtonHeight() {
/* 65 */     return CFG.BUTTON_HEIGHT / 2 + CFG.PADDING;
/*    */   }
/*    */   
/*    */   public boolean isArmyActive() {
/* 69 */     return (InGame_ProvinceArmy.iActiveID == getCurrent());
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 74 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 75 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 77 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(this.iProvinceID).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 78 */     nElements.add(new MenuElement_HoverElement(nData));
/* 79 */     nData.clear();
/*    */     
/* 81 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 82 */     nElements.add(new MenuElement_HoverElement(nData));
/* 83 */     nData.clear();
/*    */     
/* 85 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getText() + " ", CFG.FONT_BOLD, Colors.HOVER_IMPORTANT));
/* 86 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Units"), CFG.FONT_BOLD));
/* 87 */     if (this.iCivID < 0) {
/* 88 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.rebelsFlag, CFG.PADDING, 0));
/*    */     } else {
/* 90 */       nData.add(new MenuElement_HoverElement_Type_FlagTitle(this.iCivID, CFG.PADDING, 0));
/*    */     } 
/* 92 */     nElements.add(new MenuElement_HoverElement(nData));
/* 93 */     nData.clear();
/*    */     
/* 95 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */