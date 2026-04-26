/*     */ package aoc.kingdoms.lukasz.menusInGame.Goods;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag2;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_LargestProducer;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_Goods_LargestProducers
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  44 */   public static long lTime = 0L;
/*  45 */   public static long lTime2 = 0L;
/*     */   
/*  47 */   public static int RESOURCE_ID = 0;
/*     */   
/*     */   public InGame_Goods_LargestProducers() {
/*  50 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  52 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  54 */     int menuWidth = ImageManager.getImage(Images.title928).getWidth();
/*     */     
/*  56 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*     */     
/*  58 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  60 */     int buttonYPadding = CFG.PADDING * 2;
/*  61 */     int buttonY = CFG.PADDING;
/*     */     
/*  63 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  65 */     int buttonResW = (int)(CFG.BUTTON_WIDTH * 1.25F);
/*  66 */     int buttonResH = ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */     
/*  68 */     int elementWidth = menuWidth - paddingLeft * 2 - buttonResW - ImageManager.getImage(Images.flagOverDefault).getWidth() - CFG.PADDING * 6;
/*  69 */     int elementWidth2 = menuWidth - paddingLeft * 2 - buttonResW - ImageManager.getImage(Images.flagOverDefault).getWidth();
/*     */     
/*  71 */     InGame_Goods.inGoods = false;
/*     */ 
/*     */ 
/*     */     
/*  75 */     Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.RESOURCE_PRODUCTION, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, (int)(CFG.BUTTON_HEIGHT * 3.0F), true)
/*     */       {
/*     */       
/*     */       };
/*     */ 
/*     */     
/*  81 */     menuElements.add(graphVertical);
/*  82 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  84 */     menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("Name"), -1, buttonX, buttonY, buttonResW + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*  88 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/*  90 */     menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("Provinces"), -1, buttonX, buttonY, (int)(elementWidth2 * 0.25F), CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*  94 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/*  96 */     menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("Economy"), -1, buttonX, buttonY, (int)(elementWidth2 * 0.2F), CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 102 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 103 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 105 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": " + Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 106 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.goods, CFG.PADDING, 0));
/* 107 */             nElements.add(new MenuElement_HoverElement(nData));
/* 108 */             nData.clear();
/*     */             
/* 110 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 113 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 115 */     menuElements.add(new Text_TitleBlueSort(false, false, Game.lang.get("ProductionEfficiency"), -1, buttonX, buttonY, (int)(elementWidth2 * 0.2F), CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 121 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 122 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 124 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": " + Game.lang.get("ProductionEfficiency"), Colors.HOVER_GOLD));
/* 125 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.goods, CFG.PADDING, 0));
/* 126 */             nElements.add(new MenuElement_HoverElement(nData));
/* 127 */             nData.clear();
/*     */             
/* 129 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 132 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/* 134 */     menuElements.add(new Text_TitleBlueSort(true, false, Game.lang.get("LargestProducer"), -1, buttonX, buttonY, menuWidth - buttonX - Images.boxTitleBORDERWIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 6)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */         });
/*     */ 
/*     */     
/* 140 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/* 141 */     buttonX = paddingLeft;
/*     */     
/* 143 */     List<Integer> productionCivID = new ArrayList<>();
/* 144 */     List<Integer> production = new ArrayList<>();
/* 145 */     List<Integer> productionProvinces = new ArrayList<>();
/* 146 */     List<Float> productionEconomy = new ArrayList<>();
/* 147 */     List<Float> productionProductionEfficiency = new ArrayList<>();
/*     */     int i;
/* 149 */     for (i = 0; i < Game.getCivsSize(); i++) {
/* 150 */       production.add(Integer.valueOf(0));
/* 151 */       productionCivID.add(Integer.valueOf(i));
/* 152 */       productionProvinces.add(Integer.valueOf(0));
/* 153 */       productionEconomy.add(Float.valueOf(0.0F));
/* 154 */       productionProductionEfficiency.add(Float.valueOf(0.0F));
/*     */     } 
/*     */     
/* 157 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/* 158 */       if (Game.getProvince(i).getResourceID() == RESOURCE_ID && !Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getCivID() > 0) {
/* 159 */         production.set(Game.getProvince(i).getCivID(), Integer.valueOf(((Integer)production.get(Game.getProvince(i).getCivID())).intValue() + (int)(ResourcesManager.getProducedGoods(i) * 100.0F)));
/* 160 */         productionProvinces.set(Game.getProvince(i).getCivID(), Integer.valueOf(((Integer)productionProvinces.get(Game.getProvince(i).getCivID())).intValue() + 1));
/* 161 */         productionEconomy.set(Game.getProvince(i).getCivID(), Float.valueOf(((Float)productionEconomy.get(Game.getProvince(i).getCivID())).floatValue() + Game.getProvince(i).getEconomyWithBonuses()));
/* 162 */         productionProductionEfficiency.set(Game.getProvince(i).getCivID(), Float.valueOf(((Float)productionProductionEfficiency.get(Game.getProvince(i).getCivID())).floatValue() + ResourcesManager.getProductionEfficiency(i)));
/*     */       } 
/*     */     } 
/*     */     
/* 166 */     for (i = production.size() - 1; i >= 0; i--) {
/* 167 */       if (((Integer)production.get(i)).intValue() == 0) {
/* 168 */         production.remove(i);
/* 169 */         productionCivID.remove(i);
/* 170 */         productionProvinces.remove(i);
/* 171 */         productionEconomy.remove(i);
/* 172 */         productionProductionEfficiency.remove(i);
/*     */       } 
/*     */     } 
/*     */     
/* 176 */     int nPosition = 1;
/*     */     
/* 178 */     while (production.size() > 0) {
/* 179 */       int toAddID = 0;
/*     */       
/* 181 */       for (int k = production.size() - 1; k > 0; k--) {
/* 182 */         if (((Integer)production.get(toAddID)).intValue() < ((Integer)production.get(k)).intValue()) {
/* 183 */           toAddID = k;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 188 */       menuElements.add(new TextIcon_Resource("#" + nPosition++, RESOURCE_ID, buttonX, buttonY, buttonResW, buttonResH)
/*     */           {
/*     */             public void actionElement() {
/* 191 */               InGame_Goods_Provinces.RESOURCE_ID = getCurrent();
/* 192 */               InGame_Goods_Provinces.lTime = 0L;
/* 193 */               InGame_Goods_LargestProducers.lTime = 0L;
/* 194 */               Game.menuManager.rebuildInGame_Goods_Provinces();
/*     */             }
/*     */           });
/* 197 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */ 
/*     */       
/* 200 */       menuElements.add(new Text_StaticBG("" + productionProvinces.get(toAddID), CFG.FONT_REGULAR, -1, buttonX, buttonY, (int)(elementWidth * 0.25F), buttonResH)
/*     */           {
/*     */             public void buildElementHover() {
/* 203 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 204 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 206 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Provinces") + ": "));
/* 207 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), Colors.HOVER_GOLD));
/* 208 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.provinces, CFG.PADDING, 0));
/* 209 */               nElements.add(new MenuElement_HoverElement(nData));
/* 210 */               nData.clear();
/*     */               
/* 212 */               nData.add(new MenuElement_HoverElement_Type_Empty());
/* 213 */               nElements.add(new MenuElement_HoverElement(nData));
/* 214 */               nData.clear();
/*     */               
/* 216 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 217 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 218 */               nElements.add(new MenuElement_HoverElement(nData));
/* 219 */               nData.clear();
/*     */               
/* 221 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 226 */               Game.menuManager.rebuildInGame_Goods();
/* 227 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 228 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */           });
/* 231 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 233 */       menuElements.add(new Text_StaticBG("" + CFG.getPrecision2(((Float)productionEconomy.get(toAddID)).floatValue() / ((Integer)productionProvinces.get(toAddID)).intValue(), 10), CFG.FONT_REGULAR, -1, buttonX, buttonY, (int)(elementWidth * 0.2F), buttonResH)
/*     */           {
/*     */             public void buildElementHover() {
/* 236 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 237 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 239 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": "));
/* 240 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), Colors.HOVER_GOLD));
/* 241 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 242 */               nElements.add(new MenuElement_HoverElement(nData));
/* 243 */               nData.clear();
/*     */               
/* 245 */               nData.add(new MenuElement_HoverElement_Type_Empty());
/* 246 */               nElements.add(new MenuElement_HoverElement(nData));
/* 247 */               nData.clear();
/*     */               
/* 249 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 250 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 251 */               nElements.add(new MenuElement_HoverElement(nData));
/* 252 */               nData.clear();
/*     */               
/* 254 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 259 */               Game.menuManager.rebuildInGame_Goods();
/* 260 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 261 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */           });
/* 264 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 266 */       menuElements.add(new Text_StaticBG("" + CFG.getPrecision2(((Float)productionProductionEfficiency.get(toAddID)).floatValue() * 100.0F / ((Integer)productionProvinces.get(toAddID)).intValue(), 10) + "%", CFG.FONT_REGULAR, -1, buttonX, buttonY, (int)(elementWidth * 0.2F), buttonResH)
/*     */           {
/*     */             public void buildElementHover() {
/* 269 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 270 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 272 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Average") + ": "));
/* 273 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), Colors.HOVER_GOLD));
/* 274 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.goods, CFG.PADDING, 0));
/* 275 */               nElements.add(new MenuElement_HoverElement(nData));
/* 276 */               nData.clear();
/*     */               
/* 278 */               nData.add(new MenuElement_HoverElement_Type_Empty());
/* 279 */               nElements.add(new MenuElement_HoverElement(nData));
/* 280 */               nData.clear();
/*     */               
/* 282 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("LargestGoodsProducers"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 283 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 284 */               nElements.add(new MenuElement_HoverElement(nData));
/* 285 */               nData.clear();
/*     */               
/* 287 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 292 */               Game.menuManager.rebuildInGame_Goods();
/* 293 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 294 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */           });
/* 297 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 299 */       menuElements.add(new Text_StaticBG_LargestProducer("" + CFG.getPrecision2(((Integer)production.get(toAddID)).intValue() / 100.0F, 10) + " / " + CFG.getPrecision2(((Integer)ResourcesManager.worldResourcesProduced.get(RESOURCE_ID)).intValue() / 100.0F, 10), RESOURCE_ID, CFG.FONT_REGULAR, -1, buttonX, buttonY, (int)(elementWidth * 0.25F), buttonResH)
/*     */           {
/*     */ 
/*     */             
/*     */             public void actionElement()
/*     */             {
/* 305 */               Game.menuManager.rebuildInGame_Goods();
/* 306 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 307 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */           });
/* 310 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 312 */       menuElements.add(new Text_StaticBG_LargestProducer("" + CFG.getPrecision2((float)Math.min(100.0D, Math.floor((((Integer)production.get(toAddID)).intValue() / ((Integer)ResourcesManager.worldResourcesProduced.get(RESOURCE_ID)).intValue() * 100.0F))), 10) + "%", RESOURCE_ID, CFG.FONT_BOLD, -1, buttonX, buttonY, (int)(elementWidth * 0.1F), buttonResH)
/*     */           {
/*     */ 
/*     */             
/*     */             public void actionElement()
/*     */             {
/* 318 */               Game.menuManager.rebuildInGame_Goods();
/* 319 */               Game.menuManager.setVisibleInGame_Goods(true);
/* 320 */               InGame_Goods.lTime = 0L;
/*     */             }
/*     */           });
/* 323 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 325 */       menuElements.add(new ButtonFlag2(((Integer)productionCivID.get(toAddID)).intValue(), buttonX, buttonY, true)
/*     */           {
/*     */             public void actionElement() {
/* 328 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/* 329 */                 if (!Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getDrawProvince()) {
/* 330 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                 }
/*     */                 
/* 333 */                 Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 334 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 
/* 336 */                 Game.menuManager.setVisibleInGame_Goods(false);
/*     */                 
/* 338 */                 Game.menuManager.rebuildInGame_Civ();
/*     */               } 
/*     */             }
/*     */           });
/* 342 */       menuElements.add(new Text_StaticBG(Game.getCiv(((Integer)productionCivID.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY + ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.PADDING, ImageManager.getImage(Images.flagOverDefault).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/*     */       
/* 344 */       buttonY += buttonResH + buttonYPadding;
/* 345 */       buttonX = paddingLeft;
/*     */ 
/*     */       
/* 348 */       production.remove(toAddID);
/* 349 */       productionCivID.remove(toAddID);
/* 350 */       productionProvinces.remove(toAddID);
/* 351 */       productionEconomy.remove(toAddID);
/* 352 */       productionProductionEfficiency.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 356 */     buttonY = 0;
/*     */     
/* 358 */     for (int j = 0, iSize = menuElements.size(); j < iSize; j++) {
/* 359 */       if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2) {
/* 360 */         buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 364 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 366 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 368 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText("", Game.lang.get("Year") + ": " + Game_Calendar.currentYear, false, false, Images.title928)
/*     */         {
/*     */           public long getTime() {
/* 371 */             return InGame_Goods_LargestProducers.lTime2;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 375 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 380 */     float fA = 1.0F;
/* 381 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.2F * fA));
/*     */     
/* 383 */     Images.pix.draw2(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 387 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.65F * fA));
/*     */     
/* 389 */     Images.gradientFull.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */ 
/*     */ 
/*     */     
/* 393 */     oSB.setColor(Color.WHITE);
/*     */     
/* 395 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 396 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop928, Images.insideBot928);
/*     */     
/* 398 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 399 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 400 */     oSB.setColor(Color.WHITE);
/*     */     
/* 402 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 407 */     super.updateLanguage();
/*     */     
/* 409 */     getTitle().setText(Game.lang.get("LargestGoodsProducers") + ": " + ((ResourcesManager.Resources)ResourcesManager.lResources.get(RESOURCE_ID)).Name);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 414 */     super.setVisible(visible);
/* 415 */     lTime = CFG.currentTimeMillis;
/* 416 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 421 */     super.onHovered();
/* 422 */     Game.menuManager.setOrderOfMenu_InGameGoods();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 427 */     super.actionCloseMenu();
/* 428 */     Game.menuManager.setVisibleInGame_Goods(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Goods\InGame_Goods_LargestProducers.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */