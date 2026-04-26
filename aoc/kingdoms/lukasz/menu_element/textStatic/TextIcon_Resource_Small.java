/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ResourceTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class TextIcon_Resource_Small
/*     */   extends Button
/*     */ {
/*     */   public int resourceID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int iProvinceID;
/*     */   
/*     */   public TextIcon_Resource_Small(int iProvinceID, String sText, int resourceID, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  40 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*  41 */     this.resourceID = resourceID;
/*     */     
/*  43 */     this.iProvinceID = iProvinceID;
/*     */     
/*  45 */     if (resourceID >= 0) {
/*  46 */       float iconScale = Math.min(1.0F, ImageManager.getImage(Images.gold).getHeight() / ((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight());
/*  47 */       this.iconWidth = (int)(((Image)ResourcesManager.resourceImages.get(resourceID)).getWidth() * iconScale);
/*  48 */       this.iconHeight = (int)(((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight() * iconScale);
/*     */     } else {
/*     */       
/*  51 */       float iconScale = Math.min(1.0F, ImageManager.getImage(Images.gold).getHeight() / ImageManager.getImage(Images.resourceNone).getHeight());
/*  52 */       this.iconWidth = (int)(ImageManager.getImage(Images.resourceNone).getWidth() * iconScale);
/*  53 */       this.iconHeight = (int)(ImageManager.getImage(Images.resourceNone).getHeight() * iconScale);
/*     */     } 
/*     */     
/*  56 */     nWidth = getWidth() - CFG.PADDING / 2;
/*     */     
/*  58 */     int tWMax = 0;
/*     */     try {
/*  60 */       while (this.iTextWidth > nWidth && getText().length() > 5 && ++tWMax < 100) {
/*  61 */         setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */       }
/*  63 */     } catch (Exception ex) {
/*  64 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  73 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/*  74 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  75 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/*  76 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*  77 */     oSB.setColor(Color.WHITE);
/*     */     
/*  79 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/*  80 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*     */     
/*  82 */     oSB.setColor(TextIcon2.getColor_gradientFull());
/*  83 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/*  84 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  85 */     oSB.setColor(Color.WHITE);
/*     */     
/*  87 */     if (getIsHovered() || isActive) {
/*  88 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  89 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  90 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  93 */     if (this.resourceID >= 0) {
/*  94 */       ((Image)ResourcesManager.resourceImages.get(this.resourceID)).draw(oSB, getPosX() + getWidth() / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     } else {
/*  96 */       ImageManager.getImage(Images.resourceNone).draw(oSB, getPosX() + getWidth() / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     } 
/*     */     
/*  99 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public int getTextH() {
/* 103 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 108 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 113 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 114 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 116 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource") + ": ", CFG.FONT_BOLD));
/*     */     
/* 118 */     if (this.resourceID >= 0) {
/* 119 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 120 */       nData.add(new MenuElement_HoverElement_Type_ResourceTitle(this.resourceID, CFG.PADDING, 0));
/*     */     } else {
/*     */       
/* 123 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("None"), CFG.FONT_BOLD, Colors.HOVER_RIGHT));
/*     */     } 
/*     */     
/* 126 */     nElements.add(new MenuElement_HoverElement(nData));
/* 127 */     nData.clear();
/*     */     
/* 129 */     if (this.resourceID >= 0) {
/* 130 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 131 */       nElements.add(new MenuElement_HoverElement(nData));
/* 132 */       nData.clear();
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
/* 148 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Price") + ": ", CFG.FONT_BOLD_SMALL));
/* 149 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ResourcesManager.getPrice(this.resourceID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 150 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 151 */       nElements.add(new MenuElement_HoverElement(nData));
/* 152 */       nData.clear();
/*     */       
/* 154 */       if (((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).uniqueBuildingID >= 0) {
/* 155 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 156 */         nElements.add(new MenuElement_HoverElement(nData));
/* 157 */         nData.clear();
/*     */         
/* 159 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UniqueBuilding") + ": ", CFG.FONT_REGULAR_SMALL));
/* 160 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).uniqueBuildingID)).Name[0], CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 161 */         nData.add(new MenuElement_HoverElement_Type_Resource(this.resourceID, CFG.PADDING, 0));
/* 162 */         nElements.add(new MenuElement_HoverElement(nData));
/* 163 */         nData.clear();
/*     */       } 
/*     */       
/* 166 */       nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceGroupName(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).GroupID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 167 */       nElements.add(new MenuElement_HoverElement(nData));
/* 168 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 172 */     if (Game.menuManager.getVisibleInGame_Goods()) {
/* 173 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 174 */       nElements.add(new MenuElement_HoverElement(nData));
/* 175 */       nData.clear();
/*     */       
/* 177 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces") + ": " + ((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 178 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 179 */       nElements.add(new MenuElement_HoverElement(nData));
/* 180 */       nData.clear();
/*     */       
/* 182 */       this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */     } else {
/*     */       
/* 185 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 191 */     return this.resourceID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon_Resource_Small.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */