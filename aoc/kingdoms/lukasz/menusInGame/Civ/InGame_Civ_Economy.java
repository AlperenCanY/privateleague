/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilAssets;
/*     */ import aoc.kingdoms.lukasz.league.puppet.LeaguePuppetControlsMenu;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_WithStatsResources;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Ranking;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_Civ_Economy
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  49 */   public static long lTime = 0L;
/*  50 */   public static long lTime2 = 0L;
/*     */   
/*  52 */   public static int iSortID = 2;
/*     */   
/*     */   public static boolean goBackToRank = false;
/*     */   
/*     */   public InGame_Civ_Economy() {
/*  57 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  59 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  61 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  63 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  64 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  66 */     int buttonYPadding = CFG.PADDING * 2;
/*  67 */     int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  68 */     int buttonY = buttonYPadding;
/*     */     
/*  70 */     int buttonH = CFG.BUTTON_HEIGHT3;
/*     */     
/*  72 */     if (goBackToRank) {
/*  73 */       if (InGame_Civ.iActiveCivID <= 0) {
/*  74 */         InGame_Civ.iActiveCivID = Game.player.iCivID;
/*     */       
/*     */       }
/*     */     }
/*  78 */     else if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  79 */       InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*  81 */     else if (InGame_Civ.iActiveCivID <= 0) {
/*  82 */       InGame_Civ.iActiveCivID = Game.player.iCivID;
/*     */     } 
/*     */ 
/*     */     
/*  86 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*  87 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  89 */     int c0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 4) / 3.0F);
/*  90 */     boolean hasPuppetControls = (InGame_Civ.iActiveCivID > 0 && InGame_Civ.iActiveCivID != Game.player.iCivID && Game.getCiv(InGame_Civ.iActiveCivID).getPuppetOfCivID() == Game.player.iCivID);
/*  91 */     boolean hasStrategicCanals = (InGame_Civ.iActiveCivID == Game.player.iCivID);
/*     */     
/*  92 */     if (hasPuppetControls) {
/*  93 */       final int oilImage = LeagueOilAssets.getOilBarImage();
/*  94 */       menuElements.add(new ButtonStatsRectIMG_Active_Click("Puppet Kontrolleri", oilImage, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(oilImage).getWidth(), 0)
/*     */           {
/*     */             public void actionElement() {
/*  97 */               LeaguePuppetControlsMenu.open();
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 102 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 103 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 105 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Puppet Kontrolleri", Colors.HOVER_GOLD));
/* 106 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(oilImage, CFG.PADDING, 0));
/* 107 */               nElements.add(new MenuElement_HoverElement(nData));
/* 108 */               nData.clear();
/*     */               
/* 110 */               nData.add(new MenuElement_HoverElement_Type_Text("Puppet olan ulkenin petrolunu kendi ulkene yonlendir.", CFG.FONT_REGULAR_SMALL));
/* 111 */               nElements.add(new MenuElement_HoverElement(nData, false));
/* 112 */               nData.clear();
/*     */               
/* 114 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 117 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     }
/*     */     
/* 120 */     if (hasStrategicCanals) {
/* 121 */       menuElements.add(new ButtonStatsRectIMG_Active_Click("Stratejik Kanallar", Images.diplomacy, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(Images.diplomacy).getWidth(), 0)
/*     */           {
/*     */             public void actionElement() {
/* 124 */               StrategicCanalPopup.open(new aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanals());
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 129 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 130 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 132 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Stratejik Kanallar", Colors.HOVER_GOLD));
/* 133 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 134 */               nElements.add(new MenuElement_HoverElement(nData));
/* 135 */               nData.clear();
/*     */               
/* 137 */               nData.add(new MenuElement_HoverElement_Type_Text("Suveys ve Panama gibi stratejik kanallarin durumlarini, gelirlerini ve kararlarini yonet.", CFG.FONT_REGULAR_SMALL));
/* 138 */               nElements.add(new MenuElement_HoverElement(nData, false));
/* 139 */               nData.clear();
/*     */               
/* 141 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 144 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     List<Integer> lResources = new ArrayList<>();
/*  96 */     List<Float> lProduction = new ArrayList<>();
/*     */ 
/*     */     
/*  99 */     for (int i = 0; i < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); i++) {
/* 100 */       if (Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getResourceID() >= 0) {
/* 101 */         boolean tAdded = false;
/*     */         
/* 103 */         for (int m = lResources.size() - 1; m >= 0; m--) {
/* 104 */           if (((Integer)lResources.get(m)).intValue() == Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getResourceID()) {
/* 105 */             tAdded = true;
/*     */             
/* 107 */             lProduction.set(m, Float.valueOf(((Float)lProduction.get(m)).floatValue() + ResourcesManager.getProducedGoods(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i))));
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 112 */         if (!tAdded) {
/* 113 */           lResources.add(Integer.valueOf(Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i)).getResourceID()));
/* 114 */           lProduction.add(Float.valueOf(ResourcesManager.getProducedGoods(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(i))));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     PieChart_Data nPieChartData = new PieChart_Data() {
/*     */         public float getPieChartValue_ColorR(int i) {
/* 121 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[0];
/*     */         }
/*     */         
/*     */         public float getPieChartValue_ColorG(int i) {
/* 125 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[1];
/*     */         }
/*     */         
/*     */         public float getPieChartValue_ColorB(int i) {
/* 129 */           return ((ResourcesManager.Resources)ResourcesManager.lResources.get(getPieChartValue(i).getDataID())).Color[2];
/*     */         }
/*     */       };
/*     */     
/* 133 */     for (int j = lResources.size() - 1; j >= 0; j--) {
/* 134 */       if (((Float)lProduction.get(j)).floatValue() > 0.001F) {
/* 135 */         nPieChartData.addPieChartValues(new PieChart_Value(((Integer)lResources.get(j)).intValue(), ((Float)lProduction.get(j)).floatValue()));
/*     */       }
/*     */     } 
/*     */     
/* 139 */     int pieDim = CFG.BUTTON_HEIGHT3 * 3 + CFG.PADDING * 2;
/* 140 */     menuElements.add(new PieChart_WithStatsResources(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null)
/*     */         {
/*     */           protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) {
/* 143 */             oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 144 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F);
/* 145 */             oSB.setColor(Color.WHITE);
/*     */             
/* 147 */             super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT);
/*     */           }
/*     */           
/*     */           protected float animationPerc() {
/* 151 */             return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 156 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 157 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 159 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(InGame_Civ.iActiveCivID).getCivName() + ": ", Colors.HOVER_LEFT));
/* 160 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("ProducedGoods"), Colors.HOVER_GOLD));
/* 161 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 162 */             nElements.add(new MenuElement_HoverElement(nData));
/* 163 */             nData.clear();
/*     */             
/* 165 */             for (int i = 0; i < this.pieChartData.getPieChartValuesSize() && i < 10; i++) {
/* 166 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(ResourcesManager.getResourceName(this.pieChartData.getCivID(i)) + ": ", CFG.getPrecision2(this.pieChartData.getPieChartValue(i).getPercentage(), 10) + "%", this.pieChartData.getCivID(i), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 167 */               nElements.add(new MenuElement_HoverElement(nData));
/* 168 */               nData.clear();
/*     */             } 
/*     */             
/* 171 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement() {}
/*     */         });
/* 180 */     int nY = buttonY;
/* 181 */     int nX = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2;
/* 182 */     int nW = menuWidth - paddingLeft - nX;
/*     */     
/* 184 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 189 */     float fGold = Game.getCiv(InGame_Civ.iActiveCivID).getEconomyTotal();
/* 190 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/* 191 */           .get("Economy") + ": ", "" + 
/* 192 */           CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), Game_Calendar.IMG_ECONOMY, nX, nY, nW, CFG.BUTTON_HEIGHT3, 
/*     */           
/* 194 */           ImageManager.getImage(Game_Calendar.IMG_ECONOMY).getWidth() + CFG.PADDING * 2)
/*     */         {
/*     */           public void actionElement() {
/* 197 */             if (InGame_Civ_Economy.goBackToRank) {
/* 198 */               InGame_Ranking.sSearch = "";
/* 199 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*     */             } else {
/* 201 */               Game.menuManager.rebuildInGame_Civ();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorBonus() {
/* 207 */             return Colors.COLOR_TEXT_ECONOMY;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 212 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 213 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 215 */             if (InGame_Civ_Economy.goBackToRank) {
/* 216 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 217 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
/* 218 */               nElements.add(new MenuElement_HoverElement(nData));
/* 219 */               nData.clear();
/*     */             } else {
/* 221 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 222 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 223 */               nElements.add(new MenuElement_HoverElement(nData));
/* 224 */               nData.clear();
/*     */             } 
/*     */             
/* 227 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 228 */             nElements.add(new MenuElement_HoverElement(nData));
/* 229 */             nData.clear();
/*     */             
/* 231 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getEconomyTotal(), 100), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 232 */             nElements.add(new MenuElement_HoverElement(nData));
/* 233 */             nData.clear();
/*     */             
/* 235 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 238 */     nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 240 */     fGold = Game.getCiv(InGame_Civ.iActiveCivID).getTotalIncomeFromEconomy();
/* 241 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), Images.gold, nX, nY, nW, buttonH, ImageManager.getImage(Images.gold).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/* 244 */             if (InGame_Civ_Economy.goBackToRank) {
/* 245 */               InGame_Ranking.sSearch = "";
/* 246 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*     */             } else {
/* 248 */               Game.menuManager.rebuildInGame_Civ();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 254 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 255 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 257 */             if (InGame_Civ_Economy.goBackToRank) {
/* 258 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 259 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
/* 260 */               nElements.add(new MenuElement_HoverElement(nData));
/* 261 */               nData.clear();
/*     */             } else {
/* 263 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 264 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 265 */               nElements.add(new MenuElement_HoverElement(nData));
/* 266 */               nData.clear();
/*     */             } 
/*     */             
/* 269 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 270 */             nElements.add(new MenuElement_HoverElement(nData));
/* 271 */             nData.clear();
/*     */             
/* 273 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncomeEconomy") + ": ", CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getTotalIncomeFromEconomy(), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 274 */             nElements.add(new MenuElement_HoverElement(nData));
/* 275 */             nData.clear();
/*     */             
/* 277 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 280 */     nY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 282 */     fGold = Game.getCiv(InGame_Civ.iActiveCivID).getTotalIncomeFromProduction();
/* 283 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), Images.goods, nX, nY, nW, buttonH, ImageManager.getImage(Images.goods).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/* 286 */             if (InGame_Civ_Economy.goBackToRank) {
/* 287 */               InGame_Ranking.sSearch = "";
/* 288 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*     */             } else {
/* 290 */               Game.menuManager.rebuildInGame_Civ();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 296 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 297 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 299 */             if (InGame_Civ_Economy.goBackToRank) {
/* 300 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), Colors.HOVER_GOLD));
/* 301 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rank, CFG.PADDING, 0));
/* 302 */               nElements.add(new MenuElement_HoverElement(nData));
/* 303 */               nData.clear();
/*     */             } else {
/* 305 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 306 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 307 */               nElements.add(new MenuElement_HoverElement(nData));
/* 308 */               nData.clear();
/*     */             } 
/*     */             
/* 311 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", CFG.getPrecision2(Game.getCiv(InGame_Civ.iActiveCivID).getTotalIncomeFromProduction(), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 312 */             nElements.add(new MenuElement_HoverElement(nData));
/* 313 */             nData.clear();
/*     */             
/* 315 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 319 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 321 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 327 */             if (InGame_Civ_Economy.iSortID == 0) {
/* 328 */               InGame_Civ_Economy.iSortID = 1;
/*     */             } else {
/* 330 */               InGame_Civ_Economy.iSortID = 0;
/*     */             } 
/*     */             
/* 333 */             Game.menuManager.rebuildInGame_Civ_Economy();
/* 334 */             InGame_Civ_Economy.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 339 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 340 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 342 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 343 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 344 */             nElements.add(new MenuElement_HoverElement(nData));
/* 345 */             nData.clear();
/*     */             
/* 347 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 350 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 351 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Economy"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 357 */             if (InGame_Civ_Economy.iSortID == 2) {
/* 358 */               InGame_Civ_Economy.iSortID = 3;
/*     */             } else {
/* 360 */               InGame_Civ_Economy.iSortID = 2;
/*     */             } 
/*     */             
/* 363 */             Game.menuManager.rebuildInGame_Civ_Economy();
/* 364 */             InGame_Civ_Economy.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 369 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 370 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 372 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 373 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 374 */             nElements.add(new MenuElement_HoverElement(nData));
/* 375 */             nData.clear();
/*     */             
/* 377 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 380 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 381 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Income"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 387 */             if (InGame_Civ_Economy.iSortID == 4) {
/* 388 */               InGame_Civ_Economy.iSortID = 5;
/*     */             } else {
/* 390 */               InGame_Civ_Economy.iSortID = 4;
/*     */             } 
/*     */             
/* 393 */             Game.menuManager.rebuildInGame_Civ_Economy();
/* 394 */             InGame_Civ_Economy.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 399 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 400 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 402 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 403 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyIncomeEconomy"), Colors.HOVER_GOLD));
/* 404 */             nElements.add(new MenuElement_HoverElement(nData));
/* 405 */             nData.clear();
/*     */             
/* 407 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 410 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 411 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Resource"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 417 */             if (InGame_Civ_Economy.iSortID == 6) {
/* 418 */               InGame_Civ_Economy.iSortID = 7;
/*     */             } else {
/* 420 */               InGame_Civ_Economy.iSortID = 6;
/*     */             } 
/*     */             
/* 423 */             Game.menuManager.rebuildInGame_Civ_Economy();
/* 424 */             InGame_Civ_Economy.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 429 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 430 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 432 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 433 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Resource"), Colors.HOVER_GOLD));
/* 434 */             nElements.add(new MenuElement_HoverElement(nData));
/* 435 */             nData.clear();
/*     */             
/* 437 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 440 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 441 */     menuElements.add(new Text_TitleBlueSort((iSortID == 8 || iSortID == 9), (iSortID == 9), Game.lang.get("IncomeProduction"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 447 */             if (InGame_Civ_Economy.iSortID == 8) {
/* 448 */               InGame_Civ_Economy.iSortID = 9;
/*     */             } else {
/* 450 */               InGame_Civ_Economy.iSortID = 8;
/*     */             } 
/*     */             
/* 453 */             Game.menuManager.rebuildInGame_Civ_Economy();
/* 454 */             InGame_Civ_Economy.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 459 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 460 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 462 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 463 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("IncomeProduction"), Colors.HOVER_GOLD));
/* 464 */             nElements.add(new MenuElement_HoverElement(nData));
/* 465 */             nData.clear();
/*     */             
/* 467 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 470 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 473 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.2F);
/* 474 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 6) * 0.2F);
/*     */ 
/*     */     
/* 477 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 479 */     for (int k = 0; k < Game.getCiv(InGame_Civ.iActiveCivID).getNumOfProvinces(); k++) {
/* 480 */       if (!Game.getProvince(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(k)).isOccupied()) {
/* 481 */         tProvinces.add(Integer.valueOf(Game.getCiv(InGame_Civ.iActiveCivID).getProvinceID(k)));
/*     */       }
/*     */     } 
/*     */     
/* 485 */     while (tProvinces.size() > 0) {
/* 486 */       int toAddID = 0;
/*     */       
/* 488 */       if (iSortID == 0) {
/* 489 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 490 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 491 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 495 */       } else if (iSortID == 1) {
/* 496 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 497 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 498 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 502 */       } else if (iSortID == 2) {
/* 503 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 504 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses()) {
/* 505 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 509 */       } else if (iSortID == 3) {
/* 510 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 511 */           if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses()) {
/* 512 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 516 */       } else if (iSortID == 4) {
/* 517 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 518 */           if (Game.getIncomeFromEconomy(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getIncomeFromEconomy(((Integer)tProvinces.get(o)).intValue())) {
/* 519 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 523 */       } else if (iSortID == 5) {
/* 524 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 525 */           if (Game.getIncomeFromEconomy(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getIncomeFromEconomy(((Integer)tProvinces.get(o)).intValue())) {
/* 526 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 530 */       } else if (iSortID == 6) {
/* 531 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 532 */           if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()))) {
/* 533 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 537 */       } else if (iSortID == 7) {
/* 538 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 539 */           if (CFG.compareAlphabetic_TwoString(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getResourceID()), ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()))) {
/* 540 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 544 */       } else if (iSortID == 8) {
/* 545 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 546 */           if (ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue()) < ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(o)).intValue())) {
/* 547 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 551 */       } else if (iSortID == 9) {
/* 552 */         for (int o = 1; o < tProvinces.size(); o++) {
/* 553 */           if (ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue()) > ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(o)).intValue())) {
/* 554 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 559 */       buttonX = paddingLeft;
/*     */       
/* 561 */       menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 564 */               if (Game.iActiveProvince == getCurrent()) {
/* 565 */                 Game.menuManager.hideCourtCiv();
/* 566 */                 Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 
/* 568 */                 Game.setActiveProvinceID(getCurrent());
/* 569 */                 Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 570 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } else {
/*     */                 
/* 573 */                 Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                 
/* 575 */                 Game.setActiveProvinceID(getCurrent());
/* 576 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 582 */               this.menuElementHover = InGame_ProvinceInfo.getHoverProvince(this.id);
/*     */             }
/*     */           });
/* 585 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 587 */       fGold = Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses();
/* 588 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 591 */               this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 594 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 596 */       fGold = Game.getIncomeFromEconomy(((Integer)tProvinces.get(toAddID)).intValue());
/* 597 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), CFG.FONT_BOLD_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 600 */               this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(getCurrent(), false, false);
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 605 */               if (isActive)
/* 606 */                 return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE; 
/* 607 */               if (getIsHovered()) {
/* 608 */                 return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */               }
/* 610 */               return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */             }
/*     */           });
/* 613 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 615 */       if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID() >= 0) {
/* 616 */         menuElements.add(new ButtonStatsRectIMG_Resource(ResourcesManager.getResourceName(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID()), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getResourceID(), buttonX, buttonY, r0W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void buildElementHover() {
/* 619 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverResource(getCurrent(), getValue1(), false);
/*     */               }
/*     */             });
/*     */       } else {
/* 623 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH));
/*     */       } 
/* 625 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 627 */       fGold = ResourcesManager.getMonthlyIncome(((Integer)tProvinces.get(toAddID)).intValue());
/* 628 */       menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(fGold, (fGold < 10.0F) ? 100 : ((fGold < 100.0F) ? 10 : 1)), CFG.FONT_BOLD_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 631 */               this.menuElementHover = InGame_ProvinceInfo.getHoverResource(getCurrent(), Game.getProvince(getCurrent()).getResourceID(), false);
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 636 */               if (isActive)
/* 637 */                 return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE; 
/* 638 */               if (getIsHovered()) {
/* 639 */                 return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */               }
/* 641 */               return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */             }
/*     */           });
/* 644 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 646 */       tProvinces.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 650 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 652 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 654 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Game.lang.get("Economy"), false, false, Images.title500)
/*     */         {
/*     */           public int getFlagCivID() {
/* 657 */             return InGame_Civ.iActiveCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 662 */             return InGame_Civ_Economy.lTime2;
/*     */           }
/*     */         }, menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 669 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 670 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 673 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 674 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 675 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 677 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 682 */     super.setVisible(visible);
/* 683 */     lTime = CFG.currentTimeMillis;
/* 684 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 689 */     super.actionCloseMenu();
/* 690 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_Economy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
