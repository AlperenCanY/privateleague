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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Text_StaticBG_LargestProducer
/*     */   extends Text_StaticBG
/*     */ {
/*     */   public int iResourceID;
/*     */   
/*     */   public Text_StaticBG_LargestProducer(String sText, int iResourceID, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  32 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*  33 */     this.iResourceID = iResourceID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  38 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  39 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  40 */     oSB.setColor(Color.WHITE);
/*     */     
/*  42 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  47 */     this.menuElementHover = getHoverLargestProducers(getCurrent(), true);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverLargestProducers(int resourceID, boolean addResourceName) {
/*     */     try {
/*  52 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  53 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */       
/*  55 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Resource") + ": ", ResourcesManager.getResourceName(resourceID), resourceID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  56 */       nElements.add(new MenuElement_HoverElement(nData));
/*  57 */       nData.clear();
/*     */       
/*  59 */       nData.add(new MenuElement_HoverElement_Type_Line());
/*  60 */       nElements.add(new MenuElement_HoverElement(nData));
/*  61 */       nData.clear();
/*     */       
/*  63 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LargestProducer") + ": ", CFG.FONT_REGULAR_SMALL));
/*  64 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((Integer)ResourcesManager.worldResources_LargestProducer_Amount.get(resourceID)).intValue() / 100.0F, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/*  65 */       nData.add(new MenuElement_HoverElement_Type_Resource(resourceID, CFG.PADDING, 0));
/*  66 */       nData.add(new MenuElement_HoverElement_Type_Flag(((Integer)ResourcesManager.worldResources_LargestProducer.get(resourceID)).intValue(), CFG.PADDING, 0));
/*  67 */       nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2((float)Math.min(100.0D, Math.floor((((Integer)ResourcesManager.worldResources_LargestProducer_Amount.get(resourceID)).intValue() / ((Integer)ResourcesManager.worldResourcesProduced.get(resourceID)).intValue() * 100.0F))), 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  68 */       nElements.add(new MenuElement_HoverElement(nData));
/*  69 */       nData.clear();
/*     */       
/*  71 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WorldProduction") + ": ", CFG.FONT_REGULAR_SMALL));
/*  72 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((Integer)ResourcesManager.worldResourcesProduced.get(resourceID)).intValue() / 100.0F, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/*  73 */       nData.add(new MenuElement_HoverElement_Type_Resource(resourceID, CFG.PADDING, 0));
/*  74 */       nElements.add(new MenuElement_HoverElement(nData));
/*  75 */       nData.clear();
/*     */       
/*  77 */       if (((Integer)ResourcesManager.worldResourcesProduced.get(resourceID)).intValue() > 0) {
/*  78 */         nData.add(new MenuElement_HoverElement_Type_Line());
/*  79 */         nElements.add(new MenuElement_HoverElement(nData));
/*  80 */         nData.clear();
/*     */         
/*  82 */         List<Integer> productionCivID = new ArrayList<>();
/*  83 */         List<Integer> production = new ArrayList<>();
/*     */         int i;
/*  85 */         for (i = 0; i < Game.getCivsSize(); i++) {
/*  86 */           production.add(Integer.valueOf(0));
/*  87 */           productionCivID.add(Integer.valueOf(i));
/*     */         } 
/*     */         
/*  90 */         for (i = 0; i < Game.getProvincesSize(); i++) {
/*  91 */           if (Game.getProvince(i).getResourceID() == resourceID && !Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getCivID() > 0) {
/*  92 */             production.set(Game.getProvince(i).getCivID(), Integer.valueOf(((Integer)production.get(Game.getProvince(i).getCivID())).intValue() + (int)(ResourcesManager.getProducedGoods(i) * 100.0F)));
/*     */           }
/*     */         } 
/*     */         
/*  96 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Production") + ": ", ResourcesManager.getResourceName(resourceID), resourceID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  97 */         nElements.add(new MenuElement_HoverElement(nData));
/*  98 */         nData.clear();
/*     */         
/* 100 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 101 */         nElements.add(new MenuElement_HoverElement(nData));
/* 102 */         nData.clear();
/*     */         
/* 104 */         for (i = 0; i < 10 && i < production.size(); i++) {
/* 105 */           int toAdd = 0;
/*     */           
/* 107 */           for (int j = 1; j < production.size(); j++) {
/* 108 */             if (((Integer)production.get(toAdd)).intValue() < ((Integer)production.get(j)).intValue()) {
/* 109 */               toAdd = j;
/*     */             }
/*     */           } 
/*     */           
/* 113 */           if (((Integer)production.get(toAdd)).intValue() == 0) {
/*     */             break;
/*     */           }
/*     */           
/* 117 */           nData.add(new MenuElement_HoverElement_Type_Text("" + (i + 1) + ".", CFG.FONT_BOLD));
/* 118 */           nData.add(new MenuElement_HoverElement_Type_Flag(((Integer)productionCivID.get(toAdd)).intValue(), CFG.PADDING, CFG.PADDING));
/* 119 */           nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((Integer)production.get(toAdd)).intValue() / 100.0F, 100), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 120 */           nData.add(new MenuElement_HoverElement_Type_Resource(resourceID, CFG.PADDING, CFG.PADDING));
/* 121 */           nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((float)Math.min(100.0D, Math.floor((((Integer)production.get(toAdd)).intValue() / ((Integer)ResourcesManager.worldResourcesProduced.get(resourceID)).intValue() * 100.0F))), 10) + "%", CFG.FONT_REGULAR, Colors.HOVER_RIGHT2));
/* 122 */           nData.add(new MenuElement_HoverElement_Type_Text(" " + Game.getCiv(((Integer)productionCivID.get(toAdd)).intValue()).getCivName(), CFG.FONT_REGULAR, Colors.HOVER_RIGHT3));
/* 123 */           nElements.add(new MenuElement_HoverElement(nData));
/* 124 */           nData.clear();
/*     */           
/* 126 */           production.remove(toAdd);
/* 127 */           productionCivID.remove(toAdd);
/*     */         } 
/*     */         
/* 130 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 131 */         nElements.add(new MenuElement_HoverElement(nData));
/* 132 */         nData.clear();
/*     */         
/* 134 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers") + (addResourceName ? (": " + ResourcesManager.getResourceName(resourceID)) : ""), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 135 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 136 */         nElements.add(new MenuElement_HoverElement(nData));
/* 137 */         nData.clear();
/*     */       } 
/*     */       
/* 140 */       return new MenuElement_Hover(nElements, true);
/* 141 */     } catch (Exception ex) {
/* 142 */       CFG.exceptionStack(ex);
/*     */ 
/*     */       
/* 145 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getCurrent() {
/* 150 */     return this.iResourceID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticBG_LargestProducer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */