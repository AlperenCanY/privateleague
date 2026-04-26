/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.Continents;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ReligionTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_RightProvinceIncome
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  43 */   public static long lTime = 0L;
/*  44 */   public static long lTime2 = 0L;
/*     */   
/*  46 */   public static int iModeID = 0;
/*  47 */   public static int iSortID = 2;
/*     */   
/*  49 */   public static float totalIncome = 0.0F;
/*     */   
/*     */   public InGame_RightProvinceIncome() {
/*  52 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  54 */     int paddingLeft = CFG.PADDING;
/*  55 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  57 */     int extraX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  59 */     int menuWidth = ImageManager.getImage(Images.title1Red).getWidth();
/*     */     
/*  61 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  62 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  64 */     int buttonYPadding = CFG.PADDING;
/*  65 */     int buttonY = buttonYPadding;
/*  66 */     int buttonX = paddingLeft + Images.boxTitleBORDERWIDTH;
/*     */     
/*  68 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*  69 */     int c0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING - Images.boxTitleBORDERWIDTH) / 2.0F);
/*     */     
/*  71 */     totalIncome = 0.0F;
/*  72 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  73 */       if (Game.getProvince(i).getCivID() > 0) {
/*  74 */         totalIncome += Game.getProvince(i).getProvinceIncome();
/*     */       }
/*     */     } 
/*     */     
/*  78 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Civilizations"), buttonX, buttonY, c0W, buttonH, (iModeID == 0) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/*  81 */             if (InGame_RightProvinceIncome.iModeID != 0) {
/*  82 */               InGame_RightProvinceIncome.iModeID = 0;
/*  83 */               Game.menuManager.rebuildInGame_RightProvinceIncome();
/*  84 */               InGame_RightProvinceIncome.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  90 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  91 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  93 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Civilizations"), Colors.HOVER_GOLD));
/*  94 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  95 */             nElements.add(new MenuElement_HoverElement(nData));
/*  96 */             nData.clear();
/*     */             
/*  98 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 103 */             if (InGame_RightProvinceIncome.iModeID == 0) {
/* 104 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 107 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 110 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Provinces"), buttonX + CFG.PADDING + c0W, buttonY, c0W, buttonH, (iModeID == 1) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 113 */             if (InGame_RightProvinceIncome.iModeID != 1) {
/* 114 */               InGame_RightProvinceIncome.iModeID = 1;
/* 115 */               Game.menuManager.rebuildInGame_RightProvinceIncome();
/* 116 */               InGame_RightProvinceIncome.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 122 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 123 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 125 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 126 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 127 */             nElements.add(new MenuElement_HoverElement(nData));
/* 128 */             nData.clear();
/*     */             
/* 130 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 135 */             if (InGame_RightProvinceIncome.iModeID == 1) {
/* 136 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 139 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 142 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 145 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Continents"), buttonX, buttonY, c0W, buttonH, (iModeID == 2) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 148 */             if (InGame_RightProvinceIncome.iModeID != 2) {
/* 149 */               InGame_RightProvinceIncome.iModeID = 2;
/* 150 */               Game.menuManager.rebuildInGame_RightProvinceIncome();
/* 151 */               InGame_RightProvinceIncome.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 157 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 158 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 160 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Continents"), Colors.HOVER_GOLD));
/* 161 */             nElements.add(new MenuElement_HoverElement(nData));
/* 162 */             nData.clear();
/*     */             
/* 164 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 169 */             if (InGame_RightProvinceIncome.iModeID == 2) {
/* 170 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 173 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 176 */     menuElements.add(new ButtonStatsRect_Active(Game.lang.get("Religion"), buttonX + CFG.PADDING + c0W, buttonY, c0W, buttonH, (iModeID == 3) ? CFG.FONT_BOLD_SMALL : CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 179 */             if (InGame_RightProvinceIncome.iModeID != 3) {
/* 180 */               InGame_RightProvinceIncome.iModeID = 3;
/* 181 */               Game.menuManager.rebuildInGame_RightProvinceIncome();
/* 182 */               InGame_RightProvinceIncome.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 188 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 189 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 191 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 192 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/* 193 */             nElements.add(new MenuElement_HoverElement(nData));
/* 194 */             nData.clear();
/*     */             
/* 196 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 201 */             if (InGame_RightProvinceIncome.iModeID == 3) {
/* 202 */               return Colors.HOVER_GOLD;
/*     */             }
/*     */             
/* 205 */             return super.getColor(isActive);
/*     */           }
/*     */         });
/* 208 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 211 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.5F);
/* 212 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/* 213 */     int r2W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/*     */     
/* 215 */     int r0W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.5F);
/* 216 */     int r1W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/* 217 */     int r2W2 = (int)((menuWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING * 4) * 0.25F);
/*     */     
/* 219 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 221 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 227 */             if (InGame_RightProvinceIncome.iSortID == 0) {
/* 228 */               InGame_RightProvinceIncome.iSortID = 1;
/*     */             } else {
/* 230 */               InGame_RightProvinceIncome.iSortID = 0;
/*     */             } 
/*     */             
/* 233 */             Game.menuManager.rebuildInGame_RightProvinceIncome();
/* 234 */             InGame_RightProvinceIncome.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 239 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 240 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 242 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 243 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 244 */             nElements.add(new MenuElement_HoverElement(nData));
/* 245 */             nData.clear();
/*     */             
/* 247 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 250 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 251 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Income"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 257 */             if (InGame_RightProvinceIncome.iSortID == 2) {
/* 258 */               InGame_RightProvinceIncome.iSortID = 3;
/*     */             } else {
/* 260 */               InGame_RightProvinceIncome.iSortID = 2;
/*     */             } 
/*     */             
/* 263 */             Game.menuManager.rebuildInGame_RightProvinceIncome();
/* 264 */             InGame_RightProvinceIncome.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 269 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 270 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 272 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 273 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Income"), Colors.HOVER_GOLD));
/* 274 */             nElements.add(new MenuElement_HoverElement(nData));
/* 275 */             nData.clear();
/*     */             
/* 277 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 280 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 281 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Balance"), -1, buttonX, buttonY, r2W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 287 */             if (InGame_RightProvinceIncome.iSortID == 4) {
/* 288 */               InGame_RightProvinceIncome.iSortID = 5;
/*     */             } else {
/* 290 */               InGame_RightProvinceIncome.iSortID = 4;
/*     */             } 
/*     */             
/* 293 */             Game.menuManager.rebuildInGame_RightProvinceIncome();
/* 294 */             InGame_RightProvinceIncome.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 299 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 300 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 302 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 303 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Balance"), Colors.HOVER_GOLD));
/* 304 */             nElements.add(new MenuElement_HoverElement(nData));
/* 305 */             nData.clear();
/*     */             
/* 307 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 310 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*     */     try {
/* 313 */       if (iModeID == 0) {
/* 314 */         List<Integer> tCivs = new ArrayList<>();
/* 315 */         List<Float> tIncome = new ArrayList<>();
/* 316 */         List<Float> tBalance = new ArrayList<>();
/*     */         
/* 318 */         for (int k = 1; k < Game.getCivsSize(); k++) {
/* 319 */           if (Game.getCiv(k).getNumOfProvinces() > 0) {
/* 320 */             tCivs.add(Integer.valueOf(k));
/* 321 */             tIncome.add(Float.valueOf((Game.getCiv(k)).fTotalIncomePerMonth + (Game.getCiv(k)).civBonuses.MonthlyIncome));
/* 322 */             tBalance.add(Float.valueOf(Game.getCiv(k).getBalance()));
/*     */           } 
/*     */         } 
/*     */         
/* 326 */         while (tCivs.size() > 0) {
/* 327 */           int toAddID = 0;
/*     */           
/* 329 */           if (iSortID == 0) {
/* 330 */             for (int o = 1; o < tCivs.size(); o++) {
/* 331 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 332 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 335 */           } else if (iSortID == 1) {
/* 336 */             for (int o = 1; o < tCivs.size(); o++) {
/* 337 */               if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 338 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 341 */           } else if (iSortID == 2) {
/* 342 */             for (int o = 1; o < tCivs.size(); o++) {
/* 343 */               if (((Float)tIncome.get(toAddID)).floatValue() < ((Float)tIncome.get(o)).floatValue()) {
/* 344 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 347 */           } else if (iSortID == 3) {
/* 348 */             for (int o = 1; o < tCivs.size(); o++) {
/* 349 */               if (((Float)tIncome.get(toAddID)).floatValue() > ((Float)tIncome.get(o)).floatValue()) {
/* 350 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 353 */           } else if (iSortID == 4) {
/* 354 */             for (int o = 1; o < tCivs.size(); o++) {
/* 355 */               if (((Float)tBalance.get(toAddID)).floatValue() < ((Float)tBalance.get(o)).floatValue()) {
/* 356 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 359 */           } else if (iSortID == 5) {
/* 360 */             for (int o = 1; o < tCivs.size(); o++) {
/* 361 */               if (((Float)tBalance.get(toAddID)).floatValue() > ((Float)tBalance.get(o)).floatValue()) {
/* 362 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 367 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */ 
/*     */           
/* 371 */           menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 374 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 375 */                     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 376 */                       Game.menuManager.rebuildInGame_Civ();
/*     */                     } else {
/*     */                       
/* 379 */                       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                       
/* 381 */                       Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 382 */                       ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                       
/* 384 */                       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 385 */                         Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                       }
/*     */                     } 
/*     */                   }
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 393 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 394 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 396 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(getCurrent(), Game.lang.get("Provinces") + ": " + CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getNumOfProvinces())));
/* 397 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 398 */                   nData.clear();
/*     */                   
/* 400 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceIncome") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getCiv(getCurrent()).getTotalProvinceIncome(), 1)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 401 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 402 */                   nData.clear();
/*     */                   
/* 404 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Balance") + ": ", CFG.getNumberWithSpaces("" + CFG.getPrecision2(Game.getCiv(getCurrent()).getTotalIncome(), 1)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 405 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 406 */                   nData.clear();
/*     */                   
/* 408 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 409 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 410 */                   nData.clear();
/*     */                   
/* 412 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("World") + ": ", CFG.getPrecision2(Game.getCiv(getCurrent()).getTotalIncome() / InGame_RightProvinceIncome.totalIncome * 100.0F, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 413 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 414 */                   nData.clear();
/*     */                   
/* 416 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 419 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 421 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tIncome.get(toAddID)).floatValue(), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 422 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 424 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tBalance.get(toAddID)).floatValue(), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 425 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 427 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 429 */           tCivs.remove(toAddID);
/* 430 */           tIncome.remove(toAddID);
/* 431 */           tBalance.remove(toAddID);
/*     */         }
/*     */       
/* 434 */       } else if (iModeID == 1) {
/* 435 */         List<Integer> tProvinces = new ArrayList<>();
/* 436 */         List<Float> tIncome = new ArrayList<>();
/* 437 */         List<Float> tBalance = new ArrayList<>();
/*     */         
/* 439 */         for (int k = 0; k < Game.getProvincesSize(); k++) {
/* 440 */           if (Game.getProvince(k).getCivID() > 0) {
/* 441 */             tProvinces.add(Integer.valueOf(k));
/* 442 */             tIncome.add(Float.valueOf(Game.getProvince(k).getProvinceIncome()));
/* 443 */             tBalance.add(Float.valueOf(Game.getProvince(k).getProvinceIncome() - (Game.getProvince(k)).fProvinceMaintenance));
/*     */           } 
/*     */         } 
/*     */         
/* 447 */         int maxProvinces = 250;
/*     */         
/* 449 */         while (tProvinces.size() > 0 && maxProvinces-- > 0) {
/* 450 */           int toAddID = 0;
/*     */           
/* 452 */           if (iSortID == 0) {
/* 453 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 454 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 455 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 458 */           } else if (iSortID == 1) {
/* 459 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 460 */               if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 461 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 464 */           } else if (iSortID == 2) {
/* 465 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 466 */               if (((Float)tIncome.get(toAddID)).floatValue() < ((Float)tIncome.get(o)).floatValue()) {
/* 467 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 470 */           } else if (iSortID == 3) {
/* 471 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 472 */               if (((Float)tIncome.get(toAddID)).floatValue() > ((Float)tIncome.get(o)).floatValue()) {
/* 473 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 476 */           } else if (iSortID == 4) {
/* 477 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 478 */               if (((Float)tBalance.get(toAddID)).floatValue() < ((Float)tBalance.get(o)).floatValue()) {
/* 479 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 482 */           } else if (iSortID == 5) {
/* 483 */             for (int o = 1; o < tProvinces.size(); o++) {
/* 484 */               if (((Float)tBalance.get(toAddID)).floatValue() > ((Float)tBalance.get(o)).floatValue()) {
/* 485 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 490 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 493 */           menuElements.add(new Text_StaticBG_ID_Flag(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 496 */                   if (Game.iActiveProvince == getCurrent()) {
/* 497 */                     Game.menuManager.hideCourtCiv();
/* 498 */                     Game.menuManager.setVisibleInGame_Civ(false);
/*     */                     
/* 500 */                     Game.setActiveProvinceID(getCurrent());
/* 501 */                     Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 502 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                   } else {
/*     */                     
/* 505 */                     Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                     
/* 507 */                     Game.setActiveProvinceID(getCurrent());
/* 508 */                     ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                     
/* 510 */                     if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 511 */                       Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                     }
/*     */                   } 
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 518 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 519 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 521 */                   nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(getCurrent()).getCivID(), Game.getProvince(getCurrent()).getProvinceName()));
/* 522 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 523 */                   nData.clear();
/*     */                   
/* 525 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceIncome") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getProvinceIncome(), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 526 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 527 */                   nData.clear();
/*     */                   
/* 529 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Balance") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getProvinceIncome() - (Game.getProvince(getCurrent())).fProvinceMaintenance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 530 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 531 */                   nData.clear();
/*     */                   
/* 533 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 536 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 538 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tIncome.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 539 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 541 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tBalance.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 542 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 544 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 546 */           tProvinces.remove(toAddID);
/* 547 */           tIncome.remove(toAddID);
/* 548 */           tBalance.remove(toAddID);
/*     */         }
/*     */       
/* 551 */       } else if (iModeID == 2) {
/* 552 */         List<Integer> tContinents = new ArrayList<>();
/* 553 */         List<Float> tIncome = new ArrayList<>();
/* 554 */         List<Float> tBalance = new ArrayList<>();
/*     */         int k;
/* 556 */         for (k = 0; k < Game.continents.iContinentsSize; k++) {
/* 557 */           tContinents.add(Integer.valueOf(k));
/* 558 */           tIncome.add(Float.valueOf(0.0F));
/* 559 */           tBalance.add(Float.valueOf(0.0F));
/*     */         } 
/*     */         
/* 562 */         for (k = 0; k < Game.getProvincesSize(); k++) {
/* 563 */           if (Game.getProvince(k).getCivID() > 0) {
/* 564 */             tIncome.set(Game.getProvince(k).getContinent(), Float.valueOf(((Float)tIncome.get(Game.getProvince(k).getContinent())).floatValue() + Game.getProvince(k).getProvinceIncome()));
/* 565 */             tBalance.set(Game.getProvince(k).getContinent(), Float.valueOf(((Float)tBalance.get(Game.getProvince(k).getContinent())).floatValue() + Game.getProvince(k).getProvinceIncome() + (Game.getProvince(k)).fProvinceMaintenance));
/*     */           } 
/*     */         } 
/*     */         
/* 569 */         tContinents.remove(0);
/* 570 */         tIncome.remove(0);
/* 571 */         tBalance.remove(0);
/*     */         
/* 573 */         while (tContinents.size() > 0) {
/* 574 */           int toAddID = 0;
/*     */           
/* 576 */           if (iSortID == 0) {
/* 577 */             for (int o = 1; o < tContinents.size(); o++) {
/* 578 */               if (CFG.compareAlphabetic_TwoString(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName, ((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(o)).intValue())).sName)) {
/* 579 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 582 */           } else if (iSortID == 1) {
/* 583 */             for (int o = 1; o < tContinents.size(); o++) {
/* 584 */               if (CFG.compareAlphabetic_TwoString(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(o)).intValue())).sName, ((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName)) {
/* 585 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 588 */           } else if (iSortID == 2) {
/* 589 */             for (int o = 1; o < tContinents.size(); o++) {
/* 590 */               if (((Float)tIncome.get(toAddID)).floatValue() < ((Float)tIncome.get(o)).floatValue()) {
/* 591 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 594 */           } else if (iSortID == 3) {
/* 595 */             for (int o = 1; o < tContinents.size(); o++) {
/* 596 */               if (((Float)tIncome.get(toAddID)).floatValue() > ((Float)tIncome.get(o)).floatValue()) {
/* 597 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 600 */           } else if (iSortID == 4) {
/* 601 */             for (int o = 1; o < tContinents.size(); o++) {
/* 602 */               if (((Float)tBalance.get(toAddID)).floatValue() < ((Float)tBalance.get(o)).floatValue()) {
/* 603 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 606 */           } else if (iSortID == 5) {
/* 607 */             for (int o = 1; o < tContinents.size(); o++) {
/* 608 */               if (((Float)tBalance.get(toAddID)).floatValue() > ((Float)tBalance.get(o)).floatValue()) {
/* 609 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 614 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 617 */           menuElements.add(new Text_StaticBG_ID(((Continents.Continent)Game.continents.lContinents.get(((Integer)tContinents.get(toAddID)).intValue())).sName, CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonH, ((Integer)tContinents.get(toAddID)).intValue())
/*     */               {
/*     */                 public void buildElementHover() {
/* 620 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 621 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 623 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle(((Continents.Continent)Game.continents.lContinents.get(getCurrent())).sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 624 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 625 */                   nData.clear();
/*     */                   
/* 627 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 628 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 629 */                   nData.clear();
/*     */                   
/* 631 */                   float tIncome = 0.0F;
/* 632 */                   float tBalance = 0.0F;
/*     */                   
/* 634 */                   for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 635 */                     if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getContinent() == getCurrent()) {
/* 636 */                       tIncome += Game.getProvince(i).getProvinceIncome();
/* 637 */                       tBalance += Game.getProvince(i).getProvinceIncome() + (Game.getProvince(i)).fProvinceMaintenance;
/*     */                     } 
/*     */                   } 
/*     */                   
/* 641 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", CFG.getPrecision2(tIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 642 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 643 */                   nData.clear();
/*     */                   
/* 645 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Balance") + ": ", CFG.getPrecision2(tBalance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 646 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 647 */                   nData.clear();
/*     */                   
/* 649 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 650 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 651 */                   nData.clear();
/*     */                   
/* 653 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("World") + ": ", CFG.getPrecision2(tIncome / InGame_RightProvinceIncome.totalIncome * 100.0F, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 654 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 655 */                   nData.clear();
/*     */                   
/* 657 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 660 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 662 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tIncome.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 663 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 665 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tBalance.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 666 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 668 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 670 */           tContinents.remove(toAddID);
/* 671 */           tIncome.remove(toAddID);
/* 672 */           tBalance.remove(toAddID);
/*     */         }
/*     */       
/* 675 */       } else if (iModeID == 3) {
/* 676 */         List<Integer> tReligion = new ArrayList<>();
/* 677 */         List<Float> tIncome = new ArrayList<>();
/* 678 */         List<Float> tBalance = new ArrayList<>();
/*     */         int k;
/* 680 */         for (k = 0; k < Game.religionManager.getReligionsSize(); k++) {
/* 681 */           tReligion.add(Integer.valueOf(k));
/* 682 */           tIncome.add(Float.valueOf(0.0F));
/* 683 */           tBalance.add(Float.valueOf(0.0F));
/*     */         } 
/*     */         
/* 686 */         for (k = 0; k < Game.getProvincesSize(); k++) {
/* 687 */           if (Game.getProvince(k).getCivID() > 0) {
/* 688 */             tIncome.set(Game.getProvince(k).getReligion(), Float.valueOf(((Float)tIncome.get(Game.getProvince(k).getReligion())).floatValue() + Game.getProvince(k).getProvinceIncome()));
/* 689 */             tBalance.set(Game.getProvince(k).getReligion(), Float.valueOf(((Float)tBalance.get(Game.getProvince(k).getReligion())).floatValue() + Game.getProvince(k).getProvinceIncome() + (Game.getProvince(k)).fProvinceMaintenance));
/*     */           } 
/*     */         } 
/*     */         
/* 693 */         while (tReligion.size() > 0) {
/* 694 */           int toAddID = 0;
/*     */           
/* 696 */           if (iSortID == 0) {
/* 697 */             for (int o = 1; o < tReligion.size(); o++) {
/* 698 */               if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligion.get(o)).intValue())).Name)) {
/* 699 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 702 */           } else if (iSortID == 1) {
/* 703 */             for (int o = 1; o < tReligion.size(); o++) {
/* 704 */               if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(((Integer)tReligion.get(o)).intValue())).Name, (Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name)) {
/* 705 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 708 */           } else if (iSortID == 2) {
/* 709 */             for (int o = 1; o < tReligion.size(); o++) {
/* 710 */               if (((Float)tIncome.get(toAddID)).floatValue() < ((Float)tIncome.get(o)).floatValue()) {
/* 711 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 714 */           } else if (iSortID == 3) {
/* 715 */             for (int o = 1; o < tReligion.size(); o++) {
/* 716 */               if (((Float)tIncome.get(toAddID)).floatValue() > ((Float)tIncome.get(o)).floatValue()) {
/* 717 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 720 */           } else if (iSortID == 4) {
/* 721 */             for (int o = 1; o < tReligion.size(); o++) {
/* 722 */               if (((Float)tBalance.get(toAddID)).floatValue() < ((Float)tBalance.get(o)).floatValue()) {
/* 723 */                 toAddID = o;
/*     */               }
/*     */             } 
/* 726 */           } else if (iSortID == 5) {
/* 727 */             for (int o = 1; o < tReligion.size(); o++) {
/* 728 */               if (((Float)tBalance.get(toAddID)).floatValue() > ((Float)tBalance.get(o)).floatValue()) {
/* 729 */                 toAddID = o;
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 734 */           buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */ 
/*     */           
/* 737 */           menuElements.add(new ButtonStatsRectIMG_Religion((Game.religionManager.getReligion(((Integer)tReligion.get(toAddID)).intValue())).Name, ((Integer)tReligion.get(toAddID)).intValue(), buttonX, buttonY, r0W2, buttonH, ImageManager.getImage(Images.religion).getWidth(), 0)
/*     */               {
/*     */                 public void buildElementHover() {
/* 740 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 741 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 743 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle((Game.religionManager.getReligion(this.imageID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 744 */                   nData.add(new MenuElement_HoverElement_Type_ReligionTitle(this.imageID, CFG.PADDING, 0));
/* 745 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 746 */                   nData.clear();
/*     */                   
/* 748 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 749 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 750 */                   nData.clear();
/*     */                   
/* 752 */                   float tIncome = 0.0F;
/* 753 */                   float tBalance = 0.0F;
/*     */                   
/* 755 */                   for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 756 */                     if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getReligion() == this.imageID) {
/* 757 */                       tIncome += Game.getProvince(i).getProvinceIncome();
/* 758 */                       tBalance += Game.getProvince(i).getProvinceIncome() + (Game.getProvince(i)).fProvinceMaintenance;
/*     */                     } 
/*     */                   } 
/*     */                   
/* 762 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", CFG.getPrecision2(tIncome, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 763 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 764 */                   nData.clear();
/*     */                   
/* 766 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Balance") + ": ", CFG.getPrecision2(tBalance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 767 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 768 */                   nData.clear();
/*     */                   
/* 770 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 771 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 772 */                   nData.clear();
/*     */                   
/* 774 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("World") + ": ", CFG.getPrecision2(tIncome / InGame_RightProvinceIncome.totalIncome * 100.0F, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 775 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 776 */                   nData.clear();
/*     */                   
/* 778 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*     */                 }
/*     */               });
/* 781 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 783 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tIncome.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W2, buttonH));
/* 784 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 786 */           menuElements.add(new Text_StaticBG(CFG.getPrecision2(((Float)tBalance.get(toAddID)).floatValue(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r2W2, buttonH));
/* 787 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */           
/* 789 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           
/* 791 */           tReligion.remove(toAddID);
/* 792 */           tIncome.remove(toAddID);
/* 793 */           tBalance.remove(toAddID);
/*     */         } 
/*     */       } 
/* 796 */     } catch (Exception ex) {
/* 797 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 800 */     buttonY = 0;
/*     */     
/* 802 */     for (int j = 0, iSize = menuElements.size(); j < iSize; j++) {
/* 803 */       if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING) {
/* 804 */         buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 808 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3);
/*     */     
/* 810 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 812 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("ProvinceIncome"), Game.lang.get("Total") + ": " + CFG.getNumberWithSpaces("" + CFG.getPrecision2(totalIncome, 1)), false, false, Images.title600)
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 815 */             ImageManager.getImage(this.imageID).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */             
/* 817 */             drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/* 818 */             drawText(oSB, nPosX + Images.boxTitleBORDERWIDTH / 2, nPosY, nWidth, titleStatus);
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 823 */             return InGame_RightProvinceIncome.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */     
/* 827 */     this.scrollExtraPosX = Images.boxTitleBORDERWIDTH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 832 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 833 */       iTranslateX = iTranslateX + CFG.BUTTON_WIDTH - (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 836 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 837 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 839 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 840 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 841 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/* 845 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 850 */     super.setVisible(visible);
/* 851 */     lTime = CFG.currentTimeMillis;
/* 852 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 857 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_RightProvinceIncome.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */