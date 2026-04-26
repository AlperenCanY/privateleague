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
/*     */ public class TextIcon_Resource
/*     */   extends Button
/*     */ {
/*     */   public int resourceID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   
/*     */   public TextIcon_Resource(String sText, int resourceID, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  38 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*  39 */     this.resourceID = resourceID;
/*     */     
/*  41 */     if (resourceID >= 0) {
/*  42 */       float iconScale = Math.min(1.0F, (getHeight() - getTextH() - CFG.PADDING * 2) / ((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight());
/*  43 */       this.iconWidth = (int)(((Image)ResourcesManager.resourceImages.get(resourceID)).getWidth() * iconScale);
/*  44 */       this.iconHeight = (int)(((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight() * iconScale);
/*     */     } else {
/*     */       
/*  47 */       float iconScale = Math.min(1.0F, (getHeight() - getTextH() - CFG.PADDING * 2) / ImageManager.getImage(Images.resourceNone).getHeight());
/*  48 */       this.iconWidth = (int)(ImageManager.getImage(Images.resourceNone).getWidth() * iconScale);
/*  49 */       this.iconHeight = (int)(ImageManager.getImage(Images.resourceNone).getHeight() * iconScale);
/*     */     } 
/*     */     
/*  52 */     int tWMax = 0;
/*  53 */     while (this.iTextWidth > getWidth() - CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/*  54 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  68 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/*  69 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  70 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/*  71 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*  72 */     oSB.setColor(Color.WHITE);
/*     */     
/*  74 */     oSB.setColor(TextIcon2.getColor_gradientXY());
/*  75 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*     */     
/*  77 */     oSB.setColor(TextIcon2.getColor_gradientFull());
/*  78 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/*  79 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  80 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/*  83 */     if (getIsHovered() || isActive) {
/*  84 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  85 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  86 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  89 */     if (this.resourceID >= 0) {
/*  90 */       ((Image)ResourcesManager.resourceImages.get(this.resourceID)).draw(oSB, getPosX() + getWidth() / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     } else {
/*  92 */       ImageManager.getImage(Images.resourceNone).draw(oSB, getPosX() + getWidth() / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     } 
/*     */     
/*  95 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public int getTextH() {
/*  99 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 104 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 109 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 110 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 112 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource") + ": ", CFG.FONT_BOLD));
/*     */     
/* 114 */     if (this.resourceID >= 0) {
/* 115 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 116 */       nData.add(new MenuElement_HoverElement_Type_ResourceTitle(this.resourceID, CFG.PADDING, 0));
/*     */     } else {
/*     */       
/* 119 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("None"), CFG.FONT_BOLD, Colors.HOVER_RIGHT));
/*     */     } 
/*     */     
/* 122 */     nElements.add(new MenuElement_HoverElement(nData));
/* 123 */     nData.clear();
/*     */     
/* 125 */     if (this.resourceID >= 0) {
/* 126 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 127 */       nElements.add(new MenuElement_HoverElement(nData));
/* 128 */       nData.clear();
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
/* 144 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Price") + ": ", CFG.FONT_BOLD_SMALL));
/* 145 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ResourcesManager.getPrice(this.resourceID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 146 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 147 */       nElements.add(new MenuElement_HoverElement(nData));
/* 148 */       nData.clear();
/*     */       
/* 150 */       if (((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).uniqueBuildingID >= 0) {
/* 151 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 152 */         nElements.add(new MenuElement_HoverElement(nData));
/* 153 */         nData.clear();
/*     */         
/* 155 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UniqueBuilding") + ": ", CFG.FONT_REGULAR_SMALL));
/* 156 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).uniqueBuildingID)).Name[0], CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 157 */         nData.add(new MenuElement_HoverElement_Type_Resource(this.resourceID, CFG.PADDING, 0));
/* 158 */         nElements.add(new MenuElement_HoverElement(nData));
/* 159 */         nData.clear();
/*     */       } 
/*     */       
/* 162 */       nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceGroupName(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).GroupID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 163 */       nElements.add(new MenuElement_HoverElement(nData));
/* 164 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 168 */     if (Game.menuManager.getVisibleInGame_Goods()) {
/* 169 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 170 */       nElements.add(new MenuElement_HoverElement(nData));
/* 171 */       nData.clear();
/*     */       
/* 173 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces") + ": " + ((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 174 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 175 */       nElements.add(new MenuElement_HoverElement(nData));
/* 176 */       nData.clear();
/*     */       
/* 178 */       this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */     } else {
/*     */       
/* 181 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 187 */     return this.resourceID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon_Resource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */