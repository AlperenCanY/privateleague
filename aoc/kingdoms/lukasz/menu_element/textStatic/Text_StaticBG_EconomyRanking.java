/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_EconomyRanking
/*     */   extends Text_StaticBG
/*     */ {
/*     */   public int id;
/*  26 */   public static int activeID = 0;
/*  27 */   public static int resourceID = 0;
/*     */   
/*     */   public Text_StaticBG_EconomyRanking(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int id) {
/*  30 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*     */     
/*  32 */     this.id = id;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  37 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  38 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  39 */     oSB.setColor(Color.WHITE);
/*     */     
/*  41 */     if (getIsHovered()) {
/*  42 */       if (activeID != this.id) {
/*  43 */         activeID = this.id;
/*  44 */         resourceID = ResourcesManager.getLargestGoodsProducedByCiv(this.id);
/*     */       } 
/*     */       
/*  47 */       if (resourceID >= 0) {
/*  48 */         float tempScale = (CFG.TEXT_HEIGHT + CFG.PADDING * 2) / ((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight();
/*     */         
/*  50 */         int resW = (int)(((Image)ResourcesManager.resourceImages.get(resourceID)).getWidth() * tempScale);
/*  51 */         int resH = (int)(((Image)ResourcesManager.resourceImages.get(resourceID)).getHeight() * tempScale);
/*     */         
/*  53 */         ((Image)ResourcesManager.resourceImages.get(resourceID)).draw(oSB, getPosX() + getWidth() / 2 - resW / 2 + iTranslateX, getPosY() + getHeight() / 2 - resH / 2 + iTranslateY, resW, resH);
/*     */       } else {
/*     */         
/*  56 */         Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */       } 
/*     */     } else {
/*     */       
/*  60 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  66 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  67 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  69 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.id, Game.lang.get("ProducedGoods")));
/*  70 */     nElements.add(new MenuElement_HoverElement(nData));
/*  71 */     nData.clear();
/*     */     
/*  73 */     List<Float> goodsProduced = new ArrayList<>();
/*     */     
/*  75 */     for (int i = 0; i < ResourcesManager.iResourcesSize; i++) {
/*  76 */       goodsProduced.add(Float.valueOf(0.0F));
/*     */     }
/*     */     
/*  79 */     int bestResourceID = -1;
/*     */     
/*  81 */     for (int j = 0; j < Game.getCiv(this.id).getNumOfProvinces(); j++) {
/*  82 */       if (Game.getProvince(Game.getCiv(this.id).getProvinceID(j)).getResourceID() >= 0) {
/*  83 */         goodsProduced.set(Game.getProvince(Game.getCiv(this.id).getProvinceID(j)).getResourceID(), Float.valueOf(((Float)goodsProduced.get(Game.getProvince(Game.getCiv(this.id).getProvinceID(j)).getResourceID())).floatValue() + ResourcesManager.getProducedGoods(Game.getCiv(this.id).getProvinceID(j))));
/*  84 */         bestResourceID = Game.getProvince(Game.getCiv(this.id).getProvinceID(j)).getResourceID();
/*     */       } 
/*     */     } 
/*     */     
/*  88 */     if (bestResourceID >= 0) {
/*  89 */       int numAdded = 0;
/*     */       
/*  91 */       while (numAdded++ < 6) {
/*  92 */         for (int k = 0; k < ResourcesManager.iResourcesSize; k++) {
/*  93 */           if (((Float)goodsProduced.get(bestResourceID)).floatValue() < ((Float)goodsProduced.get(k)).floatValue()) {
/*  94 */             bestResourceID = k;
/*     */           }
/*     */         } 
/*     */         
/*  98 */         if (((Float)goodsProduced.get(bestResourceID)).floatValue() > 0.0F) {
/*  99 */           nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(bestResourceID) + ": ", CFG.getPrecision2(((Float)goodsProduced.get(bestResourceID)).floatValue(), 10), bestResourceID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 100 */           nElements.add(new MenuElement_HoverElement(nData));
/* 101 */           nData.clear();
/*     */           
/* 103 */           goodsProduced.set(bestResourceID, Float.valueOf(0.0F));
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 113 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("None"), "", Images.resourceNone, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 114 */       nElements.add(new MenuElement_HoverElement(nData));
/* 115 */       nData.clear();
/*     */     } 
/*     */     
/* 118 */     goodsProduced.clear();
/*     */     
/* 120 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_EconomyRanking.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */