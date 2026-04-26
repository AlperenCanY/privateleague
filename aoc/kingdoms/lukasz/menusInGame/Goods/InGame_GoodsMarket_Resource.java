/*     */ package aoc.kingdoms.lukasz.menusInGame.Goods;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Right2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_GoodsMarket_Resource
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  39 */   public static long lTime = 0L;
/*  40 */   public static long lTime2 = 0L;
/*     */   
/*     */   public static int iActiveCivID;
/*     */   
/*     */   public static int iResourceID;
/*  45 */   public static int iSortID = 0;
/*     */   
/*     */   public InGame_GoodsMarket_Resource() {
/*  48 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  50 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  52 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  54 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  55 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  57 */     int buttonYPadding = CFG.PADDING;
/*  58 */     int buttonX = paddingLeft;
/*  59 */     int buttonY = 0;
/*     */     
/*  61 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  63 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.4F);
/*  64 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  66 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  72 */             if (InGame_GoodsMarket_Resource.iSortID == 0) {
/*  73 */               InGame_GoodsMarket_Resource.iSortID = 1;
/*     */             } else {
/*  75 */               InGame_GoodsMarket_Resource.iSortID = 0;
/*     */             } 
/*     */             
/*  78 */             Game.menuManager.rebuildInGame_GoodsMarketResource();
/*  79 */             InGame_GoodsMarket_Resource.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  84 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  85 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  87 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  88 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/*  89 */             nElements.add(new MenuElement_HoverElement(nData));
/*  90 */             nData.clear();
/*     */             
/*  92 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  95 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*  96 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("ProductionEfficiency"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 102 */             if (InGame_GoodsMarket_Resource.iSortID == 2) {
/* 103 */               InGame_GoodsMarket_Resource.iSortID = 3;
/*     */             } else {
/* 105 */               InGame_GoodsMarket_Resource.iSortID = 2;
/*     */             } 
/*     */             
/* 108 */             Game.menuManager.rebuildInGame_GoodsMarketResource();
/* 109 */             InGame_GoodsMarket_Resource.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 114 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 115 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 117 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 118 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ProductionEfficiency"), Colors.HOVER_GOLD));
/* 119 */             nElements.add(new MenuElement_HoverElement(nData));
/* 120 */             nData.clear();
/*     */             
/* 122 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 125 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 126 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Production"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 132 */             if (InGame_GoodsMarket_Resource.iSortID == 4) {
/* 133 */               InGame_GoodsMarket_Resource.iSortID = 5;
/*     */             } else {
/* 135 */               InGame_GoodsMarket_Resource.iSortID = 4;
/*     */             } 
/*     */             
/* 138 */             Game.menuManager.rebuildInGame_GoodsMarketResource();
/* 139 */             InGame_GoodsMarket_Resource.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 144 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 145 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 147 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 148 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Production"), Colors.HOVER_GOLD));
/* 149 */             nElements.add(new MenuElement_HoverElement(nData));
/* 150 */             nData.clear();
/*     */             
/* 152 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 155 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 156 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Income"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 162 */             if (InGame_GoodsMarket_Resource.iSortID == 6) {
/* 163 */               InGame_GoodsMarket_Resource.iSortID = 7;
/*     */             } else {
/* 165 */               InGame_GoodsMarket_Resource.iSortID = 6;
/*     */             } 
/*     */             
/* 168 */             Game.menuManager.rebuildInGame_GoodsMarketResource();
/* 169 */             InGame_GoodsMarket_Resource.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 174 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 175 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 177 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 178 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncomeProduction"), Colors.HOVER_GOLD));
/* 179 */             nElements.add(new MenuElement_HoverElement(nData));
/* 180 */             nData.clear();
/*     */             
/* 182 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 186 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 189 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/* 190 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.4F);
/* 191 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */     
/* 193 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 195 */     for (int i = 0; i < Game.getCiv(iActiveCivID).getNumOfProvinces(); i++) {
/* 196 */       if (Game.getProvince(Game.getCiv(iActiveCivID).getProvinceID(i)).getResourceID() == iResourceID) {
/* 197 */         tProvinces.add(Integer.valueOf(Game.getCiv(iActiveCivID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */     
/* 201 */     int tID = 1;
/*     */     
/* 203 */     if (tProvinces.size() > 0) {
/* 204 */       while (tProvinces.size() > 0) {
/* 205 */         int toAddID = 0;
/*     */         
/* 207 */         if (iSortID == 0) {
/* 208 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 209 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 210 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 214 */         } else if (iSortID == 1) {
/* 215 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 216 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 217 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 221 */         } else if (iSortID == 2) {
/* 222 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 223 */             if (ResourcesManager.getProductionEfficiency(((Integer)tProvinces.get(o)).intValue()) > ResourcesManager.getProductionEfficiency(((Integer)tProvinces.get(toAddID)).intValue())) {
/* 224 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 228 */         } else if (iSortID == 3) {
/* 229 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 230 */             if (ResourcesManager.getProductionEfficiency(((Integer)tProvinces.get(o)).intValue()) < ResourcesManager.getProductionEfficiency(((Integer)tProvinces.get(toAddID)).intValue())) {
/* 231 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 235 */         } else if (iSortID == 4) {
/* 236 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 237 */             if (ResourcesManager.getProducedGoods(((Integer)tProvinces.get(o)).intValue()) > ResourcesManager.getProducedGoods(((Integer)tProvinces.get(toAddID)).intValue())) {
/* 238 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 242 */         } else if (iSortID == 5) {
/* 243 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 244 */             if (ResourcesManager.getProducedGoods(((Integer)tProvinces.get(o)).intValue()) < ResourcesManager.getProducedGoods(((Integer)tProvinces.get(toAddID)).intValue())) {
/* 245 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 249 */         } else if (iSortID == 6) {
/* 250 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 251 */             if (ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(o)).intValue()) > ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue())) {
/* 252 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 256 */         } else if (iSortID == 7) {
/* 257 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 258 */             if (ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(o)).intValue()) < ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue())) {
/* 259 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 264 */         buttonX = paddingLeft;
/*     */         
/* 266 */         menuElements.add(new Text_StaticBG_ID("" + tID++ + ". " + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).isCapital ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 269 */                 if (Game.iActiveProvince == getCurrent()) {
/* 270 */                   Game.menuManager.setVisibleInGame_GoodsMarket(false);
/*     */                   
/* 272 */                   Game.setActiveProvinceID(getCurrent());
/* 273 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 274 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 277 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 279 */                   Game.setActiveProvinceID(getCurrent());
/* 280 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 286 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */               }
/*     */             });
/* 289 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 291 */         menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(ResourcesManager.getProductionEfficiency(((Integer)tProvinces.get(toAddID)).intValue()) * 100.0F, 10) + "%", CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 294 */                 Game.menuManager.rebuildInGame_GoodsMarket();
/* 295 */                 InGame_GoodsMarket.lTime = 0L;
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 300 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 301 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 303 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", getText(), Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 304 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 305 */                 nData.clear();
/*     */                 
/* 307 */                 nData.add(new MenuElement_HoverElement_Type_Empty());
/* 308 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 309 */                 nData.clear();
/*     */                 
/* 311 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 312 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 313 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 314 */                 nData.clear();
/*     */                 
/* 316 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 319 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 321 */         menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(ResourcesManager.getProducedGoods(((Integer)tProvinces.get(toAddID)).intValue()), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 324 */                 Game.menuManager.rebuildInGame_GoodsMarket();
/* 325 */                 InGame_GoodsMarket.lTime = 0L;
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 330 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 331 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 333 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProducedGoods") + ": ", getText(), Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 334 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 335 */                 nData.clear();
/*     */                 
/* 337 */                 nData.add(new MenuElement_HoverElement_Type_Empty());
/* 338 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 339 */                 nData.clear();
/*     */                 
/* 341 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 342 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 343 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 344 */                 nData.clear();
/*     */                 
/* 346 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 349 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 351 */         float fGold = ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue());
/* 352 */         menuElements.add(new ButtonStatsBudget_Right2(((fGold > 0.0F) ? "+" : "") + CFG.getPrecision2(fGold, 100), buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 355 */                 Game.menuManager.rebuildInGame_GoodsMarket();
/* 356 */                 InGame_GoodsMarket.lTime = 0L;
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 361 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 362 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 364 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", getText(), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 365 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 366 */                 nData.clear();
/*     */                 
/* 368 */                 nData.add(new MenuElement_HoverElement_Type_Empty());
/* 369 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 370 */                 nData.clear();
/*     */                 
/* 372 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 373 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 374 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 375 */                 nData.clear();
/*     */                 
/* 377 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 380 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 382 */         tProvinces.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 386 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */           {
/*     */             public void actionElement() {
/* 389 */               Game.menuManager.rebuildInGame_GoodsMarket();
/* 390 */               InGame_GoodsMarket.lTime = 0L;
/*     */             }
/*     */           });
/* 393 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 396 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 398 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 400 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(ResourcesManager.getResourceName(iResourceID), Game.getCiv(iActiveCivID).getCivName(), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 403 */             return InGame_GoodsMarket_Resource.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 408 */             return InGame_GoodsMarket_Resource.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 415 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 416 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 419 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 420 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 421 */     ImageManager.getImage(Images.goodsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.goodsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.goodsOver).getHeight()));
/*     */     
/* 423 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 428 */     super.setVisible(visible);
/* 429 */     lTime = CFG.currentTimeMillis;
/* 430 */     lTime2 = lTime;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Goods\InGame_GoodsMarket_Resource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */