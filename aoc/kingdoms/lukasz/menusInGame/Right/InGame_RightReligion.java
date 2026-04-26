/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusReligion;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsReligion;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_RightReligion
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  53 */   public static long lTime = 0L;
/*  54 */   public static long lTime2 = 0L;
/*     */   
/*  56 */   public static int iSortID = 2;
/*     */   
/*  58 */   public static int iReligionID = -1;
/*     */   
/*     */   public InGame_RightReligion() {
/*  61 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  63 */     int paddingLeft = CFG.PADDING;
/*  64 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  66 */     int extraX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  68 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  70 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  71 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  73 */     int buttonYPadding = CFG.PADDING;
/*  74 */     int buttonY = 0;
/*  75 */     int buttonX = paddingLeft + Images.boxTitleBORDERWIDTH;
/*     */     
/*  77 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  79 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.35F);
/*  80 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.65F);
/*     */     
/*  82 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 3) * 0.35F);
/*  83 */     int r1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 3) * 0.65F);
/*     */     
/*  85 */     int p0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.6F);
/*  86 */     int p1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.4F);
/*     */     
/*  88 */     int p0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 3) * 0.6F);
/*  89 */     int p1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 3) * 0.4F);
/*     */     
/*  91 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  93 */     int religionH = CFG.BUTTON_HEIGHT;
/*  94 */     int popH = (CFG.BUTTON_HEIGHT - CFG.PADDING) / 2;
/*     */ 
/*     */     
/*  97 */     if (iReligionID < 0) {
/*  98 */       buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */       
/* 100 */       List<Integer> tReligionID = new ArrayList<>();
/* 101 */       List<Long> tPopulation = new ArrayList<>();
/*     */       int j;
/* 103 */       for (j = 0; j < Game.religionManager.getReligionsSize(); j++) {
/* 104 */         tReligionID.add(Integer.valueOf(j));
/* 105 */         tPopulation.add(Long.valueOf(0L));
/*     */       } 
/*     */       
/* 108 */       for (j = 0; j < Game.getProvincesSize(); j++) {
/* 109 */         if (Game.getProvince(j).getCivID() > 0) {
/* 110 */           tPopulation.set(Game.getProvince(j).getReligion(), Long.valueOf(((Long)tPopulation.get(Game.getProvince(j).getReligion())).longValue() + Game.getProvince(j).getPopulationTotal()));
/*     */         }
/*     */       } 
/*     */       
/* 114 */       PieChart_Data nPieChartData = new PieChart_Data() {
/*     */           public float getPieChartValue_ColorR(int i) {
/* 116 */             return (Game.religionManager.getReligion(getPieChartValue(i).getDataID())).Color[0];
/*     */           }
/*     */           
/*     */           public float getPieChartValue_ColorG(int i) {
/* 120 */             return (Game.religionManager.getReligion(getPieChartValue(i).getDataID())).Color[1];
/*     */           }
/*     */           
/*     */           public float getPieChartValue_ColorB(int i) {
/* 124 */             return (Game.religionManager.getReligion(getPieChartValue(i).getDataID())).Color[2];
/*     */           }
/*     */         };
/*     */       
/* 128 */       for (int k = tReligionID.size() - 1; k >= 0; k--) {
/* 129 */         if ((float)((Long)tPopulation.get(k)).longValue() > 0.001F) {
/* 130 */           nPieChartData.addPieChartValues(new PieChart_Value(((Integer)tReligionID.get(k)).intValue(), (float)((Long)tPopulation.get(k)).longValue()));
/*     */         }
/*     */       } 
/*     */       
/* 134 */       int pieDim = CFG.BUTTON_HEIGHT3 * 3 + CFG.PADDING * 2;
/* 135 */       menuElements.add(new PieChart_WithStatsReligion(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */           {
/*     */             protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 138 */               oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 139 */               Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 140 */               oSB.setColor(Color.WHITE);
/*     */               
/* 142 */               super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */             }
/*     */             
/*     */             protected float animationPerc() {
/* 146 */               return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 151 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 152 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 154 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).mapData.Name) + ": ", Colors.HOVER_LEFT));
/* 155 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 156 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 157 */               nElements.add(new MenuElement_HoverElement(nData));
/* 158 */               nData.clear();
/*     */               
/* 160 */               for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 161 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion((Game.religionManager.getReligion(this.pieChartData.getCivID(i))).Name + ": ", CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 10) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 162 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 163 */                 nData.clear();
/*     */               } 
/*     */               
/* 166 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void actionElement() {}
/*     */           });
/* 174 */       int nY = buttonY;
/* 175 */       int nX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/* 176 */       int nW = menuWidth - paddingLeft - nX;
/*     */       
/* 178 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/*     */       
/*     */       try {
/* 181 */         List<Integer> rightList = new ArrayList<>(tReligionID);
/* 182 */         List<Long> rightListPop = new ArrayList<>(tPopulation);
/*     */         
/* 184 */         for (int m = 0; !rightList.isEmpty() && m < 3; m++) {
/* 185 */           int bestID = 0;
/*     */           
/* 187 */           for (int o = 1; o < rightList.size(); o++) {
/* 188 */             if (((Long)rightListPop.get(bestID)).longValue() < ((Long)rightListPop.get(o)).longValue()) {
/* 189 */               bestID = o;
/*     */             }
/*     */           } 
/*     */           
/* 193 */           menuElements.add(new ButtonStatsRectIMG_Religion("" + (Game.religionManager.getReligion(((Integer)rightList.get(bestID)).intValue())).Name, ((Integer)rightList.get(bestID)).intValue(), nX, nY, nW, buttonH, ImageManager.getImage(Images.religion).getWidth(), 0)
/*     */               {
/*     */                 public void actionElement() {
/* 196 */                   InGame_RightReligion.iReligionID = this.imageID;
/*     */                   
/* 198 */                   Game.menuManager.rebuildInGame_RightReligion();
/* 199 */                   InGame_RightReligion.lTime = 0L;
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 204 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 205 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 207 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion") + ": ", CFG.FONT_BOLD));
/* 208 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear((Game.religionManager.getReligion(this.imageID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 209 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 210 */                   nData.clear();
/*     */                   
/* 212 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */                 }
/*     */               });
/* 215 */           nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 217 */           rightList.remove(bestID);
/* 218 */           rightListPop.remove(bestID);
/*     */         } 
/* 220 */       } catch (Exception ex) {
/* 221 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 224 */       menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 230 */               if (InGame_RightReligion.iSortID == 0) {
/* 231 */                 InGame_RightReligion.iSortID = 1;
/*     */               } else {
/* 233 */                 InGame_RightReligion.iSortID = 0;
/*     */               } 
/*     */               
/* 236 */               Game.menuManager.rebuildInGame_RightReligion();
/* 237 */               InGame_RightReligion.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 242 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 243 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 245 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 246 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 247 */               nElements.add(new MenuElement_HoverElement(nData));
/* 248 */               nData.clear();
/*     */               
/* 250 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 253 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 254 */       menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 260 */               if (InGame_RightReligion.iSortID == 2) {
/* 261 */                 InGame_RightReligion.iSortID = 3;
/*     */               } else {
/* 263 */                 InGame_RightReligion.iSortID = 2;
/*     */               } 
/*     */               
/* 266 */               Game.menuManager.rebuildInGame_RightReligion();
/* 267 */               InGame_RightReligion.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 272 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 273 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 275 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 276 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 277 */               nElements.add(new MenuElement_HoverElement(nData));
/* 278 */               nData.clear();
/*     */               
/* 280 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 283 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/* 286 */       while (tReligionID.size() > 0) {
/* 287 */         int toAddID = 0;
/*     */         
/* 289 */         if (iSortID == 0) {
/* 290 */           for (int o = 1; o < tReligionID.size(); o++) {
/* 291 */             if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligionID.get(toAddID)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligionID.get(o)).intValue())).Name)) {
/* 292 */               toAddID = o;
/*     */             }
/*     */           } 
/* 295 */         } else if (iSortID == 1) {
/* 296 */           for (int o = 1; o < tReligionID.size(); o++) {
/* 297 */             if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligionID.get(o)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligionID.get(toAddID)).intValue())).Name)) {
/* 298 */               toAddID = o;
/*     */             }
/*     */           } 
/* 301 */         } else if (iSortID == 2) {
/* 302 */           for (int o = 1; o < tReligionID.size(); o++) {
/* 303 */             if (((Long)tPopulation.get(toAddID)).longValue() < ((Long)tPopulation.get(o)).longValue()) {
/* 304 */               toAddID = o;
/*     */             }
/*     */           } 
/* 307 */         } else if (iSortID == 3) {
/* 308 */           for (int o = 1; o < tReligionID.size(); o++) {
/* 309 */             if (((Long)tPopulation.get(toAddID)).longValue() > ((Long)tPopulation.get(o)).longValue()) {
/* 310 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 315 */         buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */         
/* 317 */         menuElements.add(new ButtonReligion2(((Integer)tReligionID.get(toAddID)).intValue(), buttonX, buttonY, r0W2, religionH)
/*     */             {
/*     */               public void actionElement() {
/* 320 */                 InGame_RightReligion.iReligionID = getCurrent();
/*     */                 
/* 322 */                 Game.menuManager.rebuildInGame_RightReligion();
/* 323 */                 InGame_RightReligion.lTime = 0L;
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 328 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 329 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 331 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion") + ": ", CFG.FONT_BOLD));
/* 332 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear((Game.religionManager.getReligion(this.religionID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 333 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 334 */                 nData.clear();
/*     */                 
/* 336 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 339 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 341 */         menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPopulation.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, popH)
/*     */             {
/*     */               public void buildElementHover() {
/* 344 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 345 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 347 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", getText(), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 348 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 349 */                 nData.clear();
/*     */                 
/* 351 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */         
/* 355 */         List<Integer> largestCiv = new ArrayList<>(); int m;
/* 356 */         for (m = 0; m < Game.getCivsSize(); m++) {
/* 357 */           largestCiv.add(Integer.valueOf(0));
/*     */         }
/*     */         
/* 360 */         for (m = 0; m < Game.getProvincesSize(); m++) {
/* 361 */           if (Game.getProvince(m).getCivID() > 0 && Game.getProvince(m).getReligion() == ((Integer)tReligionID.get(toAddID)).intValue()) {
/* 362 */             largestCiv.set(Game.getProvince(m).getCivID(), Integer.valueOf(((Integer)largestCiv.get(Game.getProvince(m).getCivID())).intValue() + Game.getProvince(m).getPopulationTotal()));
/*     */           }
/*     */         } 
/*     */         
/* 366 */         int bestCiv = 0;
/*     */         
/* 368 */         for (int n = 1; n < Game.getCivsSize(); n++) {
/* 369 */           if (((Integer)largestCiv.get(bestCiv)).intValue() < ((Integer)largestCiv.get(n)).intValue()) {
/* 370 */             bestCiv = n;
/*     */           }
/*     */         } 
/*     */         
/* 374 */         if (bestCiv > 0) {
/* 375 */           menuElements.add(new Text_StaticBG_ID_FlagCiv_Center(Game.getCiv(bestCiv).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY + CFG.PADDING + popH, r1W2, popH, bestCiv)
/*     */               {
/*     */                 public void actionElement() {
/* 378 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 379 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 380 */                       Game.menuManager.rebuildInGame_Civ();
/*     */                     } else {
/*     */                       
/* 383 */                       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                       
/* 385 */                       Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 386 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                       
/* 388 */                       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 389 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                       }
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 397 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 398 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 400 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), (Game.religionManager.getReligion(Game.getCiv(getCurrent()).getReligionID())).Name));
/* 401 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 402 */                   nData.clear();
/*     */                   
/* 404 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 405 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 406 */                   nData.clear();
/*     */                   
/* 408 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 413 */           menuElements.add(new Text_StaticBG("-", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY + CFG.PADDING + popH, r1W2, popH));
/*     */         } 
/*     */ 
/*     */         
/* 417 */         buttonY += religionH + CFG.PADDING;
/*     */         
/* 419 */         tReligionID.remove(toAddID);
/* 420 */         tPopulation.remove(toAddID);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 425 */       buttonY = CFG.PADDING;
/* 426 */       buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */       
/* 428 */       menuElements.add(new ButtonReligion2(iReligionID, buttonX, buttonY, menuWidth - buttonX - CFG.PADDING, religionH)
/*     */           {
/*     */             public void actionElement() {
/* 431 */               InGame_RightReligion.iReligionID = -1;
/*     */               
/* 433 */               Game.menuManager.rebuildInGame_RightReligion();
/* 434 */               InGame_RightReligion.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 439 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 440 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 442 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 443 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 444 */               nElements.add(new MenuElement_HoverElement(nData));
/* 445 */               nData.clear();
/*     */               
/* 447 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 450 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */       
/* 454 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.RELIGION_CIVS_RIGHT, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuWidth / 2, true)
/*     */         {
/*     */         
/*     */         };
/*     */ 
/*     */ 
/*     */       
/* 461 */       menuElements.add(graphVertical);
/* 462 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 464 */       buttonX = Images.boxTitleBORDERWIDTH;
/*     */       
/* 466 */       menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, p0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 472 */               if (InGame_RightReligion.iSortID == 0) {
/* 473 */                 InGame_RightReligion.iSortID = 1;
/*     */               } else {
/* 475 */                 InGame_RightReligion.iSortID = 0;
/*     */               } 
/*     */               
/* 478 */               Game.menuManager.rebuildInGame_RightReligion();
/* 479 */               InGame_RightReligion.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 484 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 485 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 487 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 488 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 489 */               nElements.add(new MenuElement_HoverElement(nData));
/* 490 */               nData.clear();
/*     */               
/* 492 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 495 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 496 */       menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, p1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 502 */               if (InGame_RightReligion.iSortID == 2) {
/* 503 */                 InGame_RightReligion.iSortID = 3;
/*     */               } else {
/* 505 */                 InGame_RightReligion.iSortID = 2;
/*     */               } 
/*     */               
/* 508 */               Game.menuManager.rebuildInGame_RightReligion();
/* 509 */               InGame_RightReligion.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 514 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 515 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 517 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 518 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 519 */               nElements.add(new MenuElement_HoverElement(nData));
/* 520 */               nData.clear();
/*     */               
/* 522 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 525 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 527 */       List<Integer> tCivsID = new ArrayList<>();
/* 528 */       List<Integer> tPop = new ArrayList<>();
/*     */       int j;
/* 530 */       for (j = 0; j < Game.getCivsSize(); j++) {
/* 531 */         tCivsID.add(Integer.valueOf(j));
/* 532 */         tPop.add(Integer.valueOf(0));
/*     */       } 
/*     */       
/* 535 */       for (j = 0; j < Game.getProvincesSize(); j++) {
/* 536 */         if (Game.getProvince(j).getCivID() > 0 && Game.getProvince(j).getReligion() == iReligionID) {
/* 537 */           tPop.set(Game.getProvince(j).getCivID(), Integer.valueOf(((Integer)tPop.get(Game.getProvince(j).getCivID())).intValue() + Game.getProvince(j).getPopulationTotal()));
/*     */         }
/*     */       } 
/*     */       
/* 541 */       for (j = tCivsID.size() - 1; j >= 0; j--) {
/* 542 */         if (((Integer)tPop.get(j)).intValue() <= 0) {
/* 543 */           tCivsID.remove(j);
/* 544 */           tPop.remove(j);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 549 */       if (tCivsID.size() > 0) {
/* 550 */         while (tCivsID.size() > 0) {
/* 551 */           int toAddID = 0;
/*     */           
/* 553 */           if (iSortID == 0) {
/* 554 */             for (int o = 1; o < tCivsID.size(); o++) {
/* 555 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivsID.get(o)).intValue()).getCivName())) {
/* 556 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 559 */           } else if (iSortID == 1) {
/* 560 */             for (int o = 1; o < tCivsID.size(); o++) {
/* 561 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivsID.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName())) {
/* 562 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 565 */           } else if (iSortID == 2) {
/* 566 */             for (int o = 1; o < tCivsID.size(); o++) {
/* 567 */               if (((Integer)tPop.get(toAddID)).intValue() < ((Integer)tPop.get(o)).intValue()) {
/* 568 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 571 */           } else if (iSortID == 3) {
/* 572 */             for (int o = 1; o < tCivsID.size(); o++) {
/* 573 */               if (((Integer)tPop.get(toAddID)).intValue() > ((Integer)tPop.get(o)).intValue()) {
/* 574 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 579 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 582 */           menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, p0W2, buttonH, ((Integer)tCivsID.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 585 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 586 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 587 */                       Game.menuManager.rebuildInGame_Civ();
/*     */                     } else {
/*     */                       
/* 590 */                       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                       
/* 592 */                       Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 593 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                       
/* 595 */                       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 596 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                       }
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 604 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 605 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 607 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), (Game.religionManager.getReligion(Game.getCiv(getCurrent()).getReligionID())).Name));
/* 608 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 609 */                   nData.clear();
/*     */                   
/* 611 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 612 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 613 */                   nData.clear();
/*     */                   
/* 615 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 618 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 620 */           menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPop.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, p1W2, buttonH)
/*     */               {
/*     */                 public void buildElementHover() {
/* 623 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 624 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 626 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", getText(), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 627 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 628 */                   nData.clear();
/*     */                   
/* 630 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 633 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */           
/* 636 */           tCivsID.remove(toAddID);
/* 637 */           tPop.remove(toAddID);
/*     */         } 
/*     */       } else {
/*     */         
/* 641 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH + CFG.PADDING * 2, CFG.BUTTON_HEIGHT2));
/* 642 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 646 */     buttonY = 0;
/*     */     
/* 648 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 649 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 650 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 654 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 656 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 658 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Religion"), false, false, Images.title600)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 661 */             ImageManager.getImage(this.imageID).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */             
/* 663 */             drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 664 */             drawText(oSB, nPosX + Images.boxTitleBORDERWIDTH / 2, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 669 */             return InGame_RightReligion.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 673 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 678 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 679 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 682 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 683 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 685 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 686 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 687 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/* 691 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 696 */     super.setVisible(visible);
/* 697 */     lTime = CFG.currentTimeMillis;
/* 698 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 703 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */