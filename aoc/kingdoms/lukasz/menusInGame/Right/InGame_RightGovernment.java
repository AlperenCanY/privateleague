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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph_Vertical_Data_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusIdeology;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsGovernment;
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
/*     */ 
/*     */ 
/*     */ public class InGame_RightGovernment
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  57 */   public static long lTime = 0L;
/*  58 */   public static long lTime2 = 0L;
/*     */   
/*  60 */   public static int iSortID = 2;
/*     */   
/*  62 */   public static int iGovID = -1;
/*     */   
/*     */   public InGame_RightGovernment() {
/*  65 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  67 */     int paddingLeft = CFG.PADDING;
/*  68 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  70 */     int extraX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  72 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  74 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  75 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  77 */     int buttonYPadding = CFG.PADDING;
/*  78 */     int buttonY = 0;
/*  79 */     int buttonX = paddingLeft + Images.boxTitleBORDERWIDTH;
/*     */     
/*  81 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  83 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.35F);
/*  84 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.65F);
/*     */     
/*  86 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 3) * 0.35F);
/*  87 */     int r1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 3) * 0.65F);
/*     */     
/*  89 */     int p0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.6F);
/*  90 */     int p1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.4F);
/*     */     
/*  92 */     int p0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 3) * 0.6F);
/*  93 */     int p1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 3) * 0.4F);
/*     */     
/*  95 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  97 */     int religionH = CFG.BUTTON_HEIGHT;
/*  98 */     int popH = (CFG.BUTTON_HEIGHT - CFG.PADDING) / 2;
/*     */ 
/*     */     
/* 101 */     if (iGovID < 0) {
/* 102 */       buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */       
/* 104 */       List<Integer> tIdeologyID = new ArrayList<>();
/* 105 */       List<Long> tPopulation = new ArrayList<>();
/*     */       int j;
/* 107 */       for (j = 0; j < Game.ideologiesManager.getIdeologiesSize(); j++) {
/* 108 */         tIdeologyID.add(Integer.valueOf(j));
/* 109 */         tPopulation.add(Long.valueOf(0L));
/*     */       } 
/*     */       
/* 112 */       for (j = 0; j < Game.getProvincesSize(); j++) {
/* 113 */         if (Game.getProvince(j).getCivID() > 0) {
/* 114 */           tPopulation.set(Game.getCiv(Game.getProvince(j).getCivID()).getIdeologyID(), Long.valueOf(((Long)tPopulation.get(Game.getCiv(Game.getProvince(j).getCivID()).getIdeologyID())).longValue() + Game.getProvince(j).getPopulationTotal()));
/*     */         }
/*     */       } 
/*     */       
/* 118 */       PieChart_Data nPieChartData = new PieChart_Data() {
/*     */           public float getPieChartValue_ColorR(int i) {
/* 120 */             return (Game.ideologiesManager.getIdeology(getPieChartValue(i).getDataID())).Color[0];
/*     */           }
/*     */           
/*     */           public float getPieChartValue_ColorG(int i) {
/* 124 */             return (Game.ideologiesManager.getIdeology(getPieChartValue(i).getDataID())).Color[1];
/*     */           }
/*     */           
/*     */           public float getPieChartValue_ColorB(int i) {
/* 128 */             return (Game.ideologiesManager.getIdeology(getPieChartValue(i).getDataID())).Color[2];
/*     */           }
/*     */         };
/*     */       
/* 132 */       long populationTotal = 0L;
/*     */       
/* 134 */       for (int k = tIdeologyID.size() - 1; k >= 0; k--) {
/* 135 */         if ((float)((Long)tPopulation.get(k)).longValue() > 0.001F) {
/* 136 */           nPieChartData.addPieChartValues(new PieChart_Value(((Integer)tIdeologyID.get(k)).intValue(), (float)((Long)tPopulation.get(k)).longValue()));
/*     */           
/* 138 */           populationTotal += ((Long)tPopulation.get(k)).longValue();
/*     */         } 
/*     */       } 
/*     */       
/* 142 */       int pieDim = CFG.BUTTON_HEIGHT3 * 2 + CFG.PADDING;
/* 143 */       menuElements.add(new PieChart_WithStatsGovernment(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */           {
/*     */             protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 146 */               oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 147 */               Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 148 */               oSB.setColor(Color.WHITE);
/*     */               
/* 150 */               super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */             }
/*     */             
/*     */             protected float animationPerc() {
/* 154 */               return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 159 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 160 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 162 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.iActiveMapID)).mapData.Name) + ": ", Colors.HOVER_LEFT));
/* 163 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Governments"), Colors.HOVER_GOLD));
/* 164 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/* 165 */               nElements.add(new MenuElement_HoverElement(nData));
/* 166 */               nData.clear();
/*     */               
/* 168 */               for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 169 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonusIdeology((Game.ideologiesManager.getIdeology(this.pieChartData.getCivID(i))).Name + ": ", CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 10) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 170 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 171 */                 nData.clear();
/*     */               } 
/*     */               
/* 174 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void actionElement() {}
/*     */           });
/* 182 */       int nY = buttonY;
/* 183 */       int nX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/* 184 */       int nW = menuWidth - paddingLeft - nX;
/*     */       
/* 186 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/*     */       
/* 188 */       menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 189 */             .get("Governments") + ": ", "" + Game.ideologiesManager
/* 190 */             .getIdeologiesSize(), Images.government, nX, nY, nW, CFG.BUTTON_HEIGHT3, 
/*     */             
/* 192 */             ImageManager.getImage(Images.battleWidth).getWidth()) {  }
/*     */         );
/* 194 */       nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 196 */       menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("", "" + 
/*     */             
/* 198 */             CFG.getShortNumber(populationTotal), Images.population, nX, nY, nW, CFG.BUTTON_HEIGHT3, 
/*     */             
/* 200 */             ImageManager.getImage(Images.battleWidth).getWidth())
/*     */           {
/*     */             public Color getColorBonus()
/*     */             {
/* 204 */               return Colors.COLOR_POPULATION;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 209 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 210 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 212 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Population") + ": ", CFG.FONT_BOLD));
/* 213 */               nData.add(new MenuElement_HoverElement_Type_Text(this.sText2, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 214 */               nData.add(new MenuElement_HoverElement_Type_Image(this.imageID, CFG.PADDING, 0));
/* 215 */               nElements.add(new MenuElement_HoverElement(nData));
/* 216 */               nData.clear();
/*     */               
/* 218 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */ 
/*     */       
/* 223 */       menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 229 */               if (InGame_RightGovernment.iSortID == 0) {
/* 230 */                 InGame_RightGovernment.iSortID = 1;
/*     */               } else {
/* 232 */                 InGame_RightGovernment.iSortID = 0;
/*     */               } 
/*     */               
/* 235 */               Game.menuManager.rebuildInGame_RightGovernment();
/* 236 */               InGame_RightGovernment.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 241 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 242 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 244 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 245 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 246 */               nElements.add(new MenuElement_HoverElement(nData));
/* 247 */               nData.clear();
/*     */               
/* 249 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 252 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 253 */       menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Population"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */           {
/*     */             public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 259 */               if (InGame_RightGovernment.iSortID == 2) {
/* 260 */                 InGame_RightGovernment.iSortID = 3;
/*     */               } else {
/* 262 */                 InGame_RightGovernment.iSortID = 2;
/*     */               } 
/*     */               
/* 265 */               Game.menuManager.rebuildInGame_RightGovernment();
/* 266 */               InGame_RightGovernment.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 271 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 272 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 274 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 275 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 276 */               nElements.add(new MenuElement_HoverElement(nData));
/* 277 */               nData.clear();
/*     */               
/* 279 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 282 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */       
/* 285 */       while (tIdeologyID.size() > 0) {
/* 286 */         int toAddID = 0;
/*     */         
/* 288 */         if (iSortID == 0) {
/* 289 */           for (int o = 1; o < tIdeologyID.size(); o++) {
/* 290 */             if (CFG.compareAlphabetic_TwoString((Game.ideologiesManager.getIdeology(((Integer)tIdeologyID.get(toAddID)).intValue())).Name, (Game.ideologiesManager.getIdeology(((Integer)tIdeologyID.get(o)).intValue())).Name)) {
/* 291 */               toAddID = o;
/*     */             }
/*     */           } 
/* 294 */         } else if (iSortID == 1) {
/* 295 */           for (int o = 1; o < tIdeologyID.size(); o++) {
/* 296 */             if (CFG.compareAlphabetic_TwoString((Game.ideologiesManager.getIdeology(((Integer)tIdeologyID.get(o)).intValue())).Name, (Game.ideologiesManager.getIdeology(((Integer)tIdeologyID.get(toAddID)).intValue())).Name)) {
/* 297 */               toAddID = o;
/*     */             }
/*     */           } 
/* 300 */         } else if (iSortID == 2) {
/* 301 */           for (int o = 1; o < tIdeologyID.size(); o++) {
/* 302 */             if (((Long)tPopulation.get(toAddID)).longValue() < ((Long)tPopulation.get(o)).longValue()) {
/* 303 */               toAddID = o;
/*     */             }
/*     */           } 
/* 306 */         } else if (iSortID == 3) {
/* 307 */           for (int o = 1; o < tIdeologyID.size(); o++) {
/* 308 */             if (((Long)tPopulation.get(toAddID)).longValue() > ((Long)tPopulation.get(o)).longValue()) {
/* 309 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 314 */         buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */         
/* 316 */         menuElements.add(new ButtonIdeology2(((Integer)tIdeologyID.get(toAddID)).intValue(), buttonX, buttonY, r0W2, religionH)
/*     */             {
/*     */               public void actionElement() {
/* 319 */                 InGame_RightGovernment.iGovID = this.ideologyID;
/*     */                 
/* 321 */                 Game.menuManager.rebuildInGame_RightGovernment();
/* 322 */                 InGame_RightGovernment.lTime = 0L;
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 327 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 328 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 330 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Government") + ": ", CFG.FONT_BOLD));
/* 331 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear((Game.ideologiesManager.getIdeology(this.ideologyID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 332 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 333 */                 nData.clear();
/*     */                 
/* 335 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/* 338 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 340 */         menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPopulation.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, popH)
/*     */             {
/*     */               public void buildElementHover() {
/* 343 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 344 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 346 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", getText(), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 347 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 348 */                 nData.clear();
/*     */                 
/* 350 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */         
/* 354 */         List<Long> largestCiv = new ArrayList<>();
/* 355 */         for (int m = 0; m < Game.getCivsSize(); m++) {
/* 356 */           if (Game.getCiv(m).getIdeologyID() == ((Integer)tIdeologyID.get(toAddID)).intValue()) {
/* 357 */             largestCiv.add(Long.valueOf(Game.getCiv(m).getPopulationTotal()));
/*     */           } else {
/*     */             
/* 360 */             largestCiv.add(Long.valueOf(0L));
/*     */           } 
/*     */         } 
/*     */         
/* 364 */         int bestCiv = 0;
/*     */         
/* 366 */         for (int n = 1; n < Game.getCivsSize(); n++) {
/* 367 */           if (((Long)largestCiv.get(bestCiv)).longValue() < ((Long)largestCiv.get(n)).longValue()) {
/* 368 */             bestCiv = n;
/*     */           }
/*     */         } 
/*     */         
/* 372 */         if (bestCiv > 0) {
/* 373 */           menuElements.add(new Text_StaticBG_ID_FlagCiv_Center(Game.getCiv(bestCiv).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY + CFG.PADDING + popH, r1W2, popH, bestCiv)
/*     */               {
/*     */                 public void actionElement() {
/* 376 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 377 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 378 */                       Game.menuManager.rebuildInGame_Civ();
/*     */                     } else {
/*     */                       
/* 381 */                       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                       
/* 383 */                       Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 384 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                       
/* 386 */                       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 387 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                       }
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 395 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 396 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 398 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), (Game.ideologiesManager.getIdeology(Game.getCiv(getCurrent()).getIdeologyID())).Name));
/* 399 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 400 */                   nData.clear();
/*     */                   
/* 402 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 403 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 404 */                   nData.clear();
/*     */                   
/* 406 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 411 */           menuElements.add(new Text_StaticBG("-", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY + CFG.PADDING + popH, r1W2, popH));
/*     */         } 
/*     */ 
/*     */         
/* 415 */         largestCiv.clear();
/*     */         
/* 417 */         buttonY += religionH + CFG.PADDING;
/*     */         
/* 419 */         tIdeologyID.remove(toAddID);
/* 420 */         tPopulation.remove(toAddID);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 425 */       buttonY = CFG.PADDING;
/* 426 */       buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */       
/* 428 */       menuElements.add(new ButtonIdeology2(iGovID, buttonX, buttonY, menuWidth - buttonX - CFG.PADDING, religionH)
/*     */           {
/*     */             public void actionElement() {
/* 431 */               InGame_RightGovernment.iGovID = -1;
/*     */               
/* 433 */               Game.menuManager.rebuildInGame_RightGovernment();
/* 434 */               InGame_RightGovernment.lTime = 0L;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 439 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 440 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 442 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Government"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 443 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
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
/* 454 */       Graph_Vertical graphVertical = new Graph_Vertical(Graph_Vertical_Data_Type.GOVERNMENTS_CIVS_RIGHT, Game.lang.get("Civilizations"), Game.lang.get("Civilizations"), paddingLeft, buttonY, menuWidth - paddingLeft * 2, menuWidth / 2, true)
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
/* 472 */               if (InGame_RightGovernment.iSortID == 0) {
/* 473 */                 InGame_RightGovernment.iSortID = 1;
/*     */               } else {
/* 475 */                 InGame_RightGovernment.iSortID = 0;
/*     */               } 
/*     */               
/* 478 */               Game.menuManager.rebuildInGame_RightGovernment();
/* 479 */               InGame_RightGovernment.lTime = 0L;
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
/* 502 */               if (InGame_RightGovernment.iSortID == 2) {
/* 503 */                 InGame_RightGovernment.iSortID = 3;
/*     */               } else {
/* 505 */                 InGame_RightGovernment.iSortID = 2;
/*     */               } 
/*     */               
/* 508 */               Game.menuManager.rebuildInGame_RightGovernment();
/* 509 */               InGame_RightGovernment.lTime = 0L;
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
/* 528 */       List<Long> tPop = new ArrayList<>();
/*     */       int j;
/* 530 */       for (j = 0; j < Game.getCivsSize(); j++) {
/* 531 */         tCivsID.add(Integer.valueOf(j));
/*     */         
/* 533 */         if (Game.getCiv(j).getIdeologyID() == iGovID) {
/* 534 */           tPop.add(Long.valueOf(Game.getCiv(j).getPopulationTotal()));
/*     */         } else {
/*     */           
/* 537 */           tPop.add(Long.valueOf(0L));
/*     */         } 
/*     */       } 
/*     */       
/* 541 */       for (j = tCivsID.size() - 1; j >= 0; j--) {
/* 542 */         if (((Long)tPop.get(j)).longValue() <= 0L) {
/* 543 */           tCivsID.remove(j);
/* 544 */           tPop.remove(j);
/*     */         } 
/*     */       } 
/*     */       
/* 548 */       if (tCivsID.size() > 0) {
/* 549 */         while (tCivsID.size() > 0) {
/* 550 */           int toAddID = 0;
/*     */           
/* 552 */           if (iSortID == 0) {
/* 553 */             for (int o = 1; o < tCivsID.size(); o++) {
/* 554 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivsID.get(o)).intValue()).getCivName())) {
/* 555 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 558 */           } else if (iSortID == 1) {
/* 559 */             for (int o = 1; o < tCivsID.size(); o++) {
/* 560 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivsID.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName())) {
/* 561 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 564 */           } else if (iSortID == 2) {
/* 565 */             for (int o = 1; o < tCivsID.size(); o++) {
/* 566 */               if (((Long)tPop.get(toAddID)).longValue() < ((Long)tPop.get(o)).longValue()) {
/* 567 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 570 */           } else if (iSortID == 3) {
/* 571 */             for (int o = 1; o < tCivsID.size(); o++) {
/* 572 */               if (((Long)tPop.get(toAddID)).longValue() > ((Long)tPop.get(o)).longValue()) {
/* 573 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 578 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 581 */           menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivsID.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, p0W2, buttonH, ((Integer)tCivsID.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 584 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 585 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 586 */                       Game.menuManager.rebuildInGame_Civ();
/*     */                     } else {
/*     */                       
/* 589 */                       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                       
/* 591 */                       Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 592 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                       
/* 594 */                       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 595 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                       }
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 603 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 604 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 606 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), (Game.ideologiesManager.getIdeology(Game.getCiv(getCurrent()).getIdeologyID())).Name));
/* 607 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 608 */                   nData.clear();
/*     */                   
/* 610 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 611 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 612 */                   nData.clear();
/*     */                   
/* 614 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 617 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 619 */           menuElements.add(new Text_StaticBG(CFG.getNumberWithSpaces("" + tPop.get(toAddID)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, p1W2, buttonH)
/*     */               {
/*     */                 public void buildElementHover() {
/* 622 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 623 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 625 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", getText(), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 626 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 627 */                   nData.clear();
/*     */                   
/* 629 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 632 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */           
/* 635 */           tCivsID.remove(toAddID);
/* 636 */           tPop.remove(toAddID);
/*     */         } 
/*     */       } else {
/*     */         
/* 640 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH + CFG.PADDING * 2, CFG.BUTTON_HEIGHT2));
/* 641 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 645 */     buttonY = 0;
/*     */     
/* 647 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 648 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 649 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 653 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 655 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 657 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Government"), false, false, Images.title600)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 660 */             ImageManager.getImage(this.imageID).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */             
/* 662 */             drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 663 */             drawText(oSB, nPosX + Images.boxTitleBORDERWIDTH / 2, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 668 */             return InGame_RightGovernment.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 672 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 677 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 678 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 681 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 682 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 684 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 685 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 686 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/* 690 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 695 */     super.setVisible(visible);
/* 696 */     lTime = CFG.currentTimeMillis;
/* 697 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 702 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightGovernment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */