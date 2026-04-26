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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsMarket;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class TextIcon_Resource2
/*     */   extends Button
/*     */ {
/*     */   public int resourceID;
/*     */   public int maxWidth;
/*     */   
/*     */   public TextIcon_Resource2(String sText, int resourceID, int nPosX, int nPosY, int nWidth, int nHeight, int maxWidth) {
/*  38 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*  39 */     this.resourceID = resourceID;
/*     */     
/*  41 */     this.maxWidth = maxWidth;
/*     */   }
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
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  56 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.65F));
/*  57 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxWidth, getHeight(), 1.0F);
/*  58 */     oSB.setColor(Color.WHITE);
/*     */     
/*  60 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.6F));
/*  61 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxWidth, getHeight());
/*     */     
/*  63 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.9F : 0.65F));
/*  64 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  65 */     oSB.setColor(Color.WHITE);
/*     */     
/*  67 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  68 */     Images.gradientFull.draw(oSB, getPosX() + this.maxWidth + iTranslateX, getPosY() + iTranslateY, getWidth() - this.maxWidth, getHeight());
/*     */     
/*  70 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  71 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  73 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  74 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/*  77 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  78 */     Images.gradientXY.draw(oSB, getPosX() + this.maxWidth + iTranslateX, getPosY() + iTranslateY, getWidth() - this.maxWidth, CFG.PADDING * 2, false, true);
/*  79 */     Images.gradientXY.draw(oSB, getPosX() + this.maxWidth + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth() - this.maxWidth, CFG.PADDING * 2);
/*     */     
/*  81 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  82 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  84 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  85 */     Images.gradientFull.draw(oSB, getPosX() + this.maxWidth + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth() - this.maxWidth, 1);
/*  86 */     Images.gradientFull.draw(oSB, getPosX() + this.maxWidth + iTranslateX, getPosY() + iTranslateY, getWidth() - this.maxWidth, 1);
/*     */     
/*  88 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.85F));
/*  89 */     Images.gradientFull.draw(oSB, getPosX() + this.maxWidth + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - this.maxWidth, 1);
/*  90 */     Images.gradientFull.draw(oSB, getPosX() + this.maxWidth + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - this.maxWidth, 1);
/*     */ 
/*     */     
/*  93 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  94 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  95 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/*  97 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  98 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  99 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 102 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 107 */     ((Image)ResourcesManager.resourceImages.get(this.resourceID)).draw(oSB, getPosX() + getWidth() / 2 - ((Image)ResourcesManager.resourceImages.get(this.resourceID)).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ((Image)ResourcesManager.resourceImages.get(this.resourceID)).getHeight() / 2 + iTranslateY);
/*     */     
/* 109 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() - CFG.PADDING - this.iTextWidth + iTranslateX, getPosY() + getHeight() - this.iTextHeight - CFG.PADDING + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 114 */     return this.resourceID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 119 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 120 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 122 */     if (this.resourceID >= 0) {
/* 123 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Resource") + ": ", ResourcesManager.getResourceName(this.resourceID), this.resourceID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 124 */       nElements.add(new MenuElement_HoverElement(nData));
/* 125 */       nData.clear();
/*     */       
/* 127 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Position") + ": ", getText().equals("#1") ? Game.lang.get("LargestProducer") : getText(), this.resourceID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 128 */       nElements.add(new MenuElement_HoverElement(nData));
/* 129 */       nData.clear();
/*     */     } else {
/*     */       
/* 132 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource") + ": ", CFG.FONT_BOLD));
/* 133 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("None"), CFG.FONT_BOLD, Colors.HOVER_RIGHT));
/* 134 */       nElements.add(new MenuElement_HoverElement(nData));
/* 135 */       nData.clear();
/*     */     } 
/*     */     
/* 138 */     if (this.resourceID >= 0) {
/* 139 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 140 */       nElements.add(new MenuElement_HoverElement(nData));
/* 141 */       nData.clear();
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
/* 157 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Price") + ": ", CFG.FONT_BOLD_SMALL));
/* 158 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ResourcesManager.getPrice(this.resourceID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 159 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 160 */       nElements.add(new MenuElement_HoverElement(nData));
/* 161 */       nData.clear();
/*     */       
/* 163 */       if (((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).uniqueBuildingID >= 0) {
/* 164 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 165 */         nElements.add(new MenuElement_HoverElement(nData));
/* 166 */         nData.clear();
/*     */         
/* 168 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UniqueBuilding") + ": ", CFG.FONT_REGULAR_SMALL));
/* 169 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).uniqueBuildingID)).Name[0], CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 170 */         nData.add(new MenuElement_HoverElement_Type_Resource(this.resourceID, CFG.PADDING, 0));
/* 171 */         nElements.add(new MenuElement_HoverElement(nData));
/* 172 */         nData.clear();
/*     */       } 
/*     */       
/* 175 */       nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceGroupName(((ResourcesManager.Resources)ResourcesManager.lResources.get(this.resourceID)).GroupID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 176 */       nElements.add(new MenuElement_HoverElement(nData));
/* 177 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 181 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 182 */     nElements.add(new MenuElement_HoverElement(nData));
/* 183 */     nData.clear();
/*     */     
/* 185 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_GoodsMarket.iActiveCivID).getCivName() + ": "));
/* 186 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(ResourcesManager.getResourceName(this.resourceID), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 187 */     nElements.add(new MenuElement_HoverElement(nData));
/* 188 */     nData.clear();
/*     */     
/* 190 */     this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon_Resource2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */