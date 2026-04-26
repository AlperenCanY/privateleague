/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonRuler_Diplomacy
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonRuler_Diplomacy(int iCivID, int iPosX, int iPosY) {
/*  33 */     this.iCivID = iCivID;
/*     */     
/*  35 */     init((Game.getCiv(iCivID)).ruler.Name, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  37 */     int tWMax = 0;
/*  38 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/*  39 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  45 */     if (getIsHovered() || isActive) {
/*  46 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */     }
/*     */     
/*  49 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  50 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  51 */     oSB.setColor(Color.WHITE);
/*     */     
/*  53 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/*  54 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), getTextHeightBG());
/*     */     
/*  56 */     oSB.setColor(TextIcon2.getColor_gradientFull());
/*  57 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextHeightBG() + iTranslateY, getWidth(), 1);
/*  58 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  59 */     oSB.setColor(Color.WHITE);
/*     */     
/*     */     try {
/*  62 */       if (getRulerImage() != null) {
/*  63 */         getRulerImage().draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.rulerFrame).getWidth(), ImageManager.getImage(Images.rulerFrame).getHeight());
/*     */       }
/*  65 */     } catch (Exception ex) {
/*  66 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  69 */     ImageManager.getImage(Images.rulerFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  70 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  75 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.rulerFrame).getHeight() + getTextHeightBG() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/*  79 */     return ImageManager.getImage(Images.rulerFrame).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  83 */     return ImageManager.getImage(Images.rulerFrame).getHeight() + getTextHeightBG();
/*     */   }
/*     */   
/*     */   public static int getTextHeightBG() {
/*  87 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  92 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */   
/*     */   public Image getRulerImage() {
/*  96 */     return RulersManager.rulerIMG_DiplomacyLeft;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 101 */     if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0) {
/* 102 */       Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 108 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 109 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 111 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, (Game.ideologiesManager.getIdeology(Game.getCiv(this.iCivID).getIdeologyID())).RulerTitle + ": " + (Game.getCiv(this.iCivID)).ruler.Name));
/* 112 */     nElements.add(new MenuElement_HoverElement(nData));
/* 113 */     nData.clear();
/*     */     
/* 115 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationRank") + ": ", CFG.FONT_REGULAR_SMALL));
/* 116 */     nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getCiv(this.iCivID)).iCivRankPosition, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 117 */     nData.add(new MenuElement_HoverElement_Type_Image(CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(this.iCivID), CFG.PADDING, 0));
/* 118 */     nData.add(new MenuElement_HoverElement_Type_Text(" / " + CivilizationRanking.rankingMaxCivs, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT3));
/* 119 */     nElements.add(new MenuElement_HoverElement(nData));
/* 120 */     nData.clear();
/*     */     
/* 122 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 123 */     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getCiv(this.iCivID).getNumOfProvinces(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 124 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 125 */     nElements.add(new MenuElement_HoverElement(nData));
/* 126 */     nData.clear();
/*     */     
/* 128 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 133 */     if (Game.menuManager.getVisibleInGame_Civ() && InGame_Civ.iActiveCivID == this.iCivID) {
/* 134 */       Game.menuManager.setVisibleInGame_Civ(false);
/*     */     
/*     */     }
/* 137 */     else if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0) {
/* 138 */       Game.setActiveProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/* 139 */       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */       
/* 141 */       Game.menuManager.rebuildInGame_Civ();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonRuler_Diplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */