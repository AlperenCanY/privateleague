/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2_Special;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Core;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_Core
/*     */   extends Menu
/*     */ {
/*  42 */   public static int iSortID = 0;
/*     */   
/*  44 */   public int iNumOfProvinces = 0;
/*     */   
/*     */   public InGame_Court_Core() {
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  51 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  54 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  55 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  57 */     int buttonYPadding = CFG.PADDING * 2;
/*  58 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  59 */     int buttonY = CFG.PADDING;
/*     */     
/*  61 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  63 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.25F);
/*  64 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.25F);
/*     */     
/*  66 */     if (Game.settingsManager.COUNCIL_TIPS) {
/*  67 */       menuElements.add(new Text_Desc2_Special(Game.lang.get("CoreIsALegitimatePartOfCivilization"), paddingLeft, buttonY, menuWidth - paddingLeft * 2) {
/*     */             protected Color getColor(boolean isActive) {
/*  69 */               return Colors.getColorButton(isActive, getIsHovered());
/*     */             }
/*     */           });
/*  72 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/*  75 */     menuElements.add(new ButtonGame(Game.lang.get("AddCore") + ": " + Game.lang.get("AllProvinces"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) * 7 / 10, true)
/*     */         {
/*     */           public void actionElement() {
/*  78 */             Dialog.setDialogType(Dialog.DialogType.CORE_ALL_PROVINCES);
/*     */           }
/*     */ 
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  84 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  85 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  87 */             float fCost = 0.0F;
/*  88 */             int numOfProvinces = 0;
/*     */             
/*  90 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  91 */               if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).coreCreation == null && !Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).haveACore(Game.player.iCivID)) {
/*  92 */                 numOfProvinces++;
/*  93 */                 fCost += Game.getCoreCreationCost(Game.getCiv(Game.player.iCivID).getProvinceID(i));
/*     */               } 
/*     */             } 
/*     */             
/*  97 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AddCore") + ": " + Game.lang.get("AllProvinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  98 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.core, CFG.PADDING, 0));
/*  99 */             nElements.add(new MenuElement_HoverElement(nData));
/* 100 */             nData.clear();
/*     */             
/* 102 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 103 */             nData.add(new MenuElement_HoverElement_Type_Text("" + numOfProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 104 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 105 */             nElements.add(new MenuElement_HoverElement(nData));
/* 106 */             nData.clear();
/*     */             
/* 108 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 109 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fCost, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 110 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 111 */             nElements.add(new MenuElement_HoverElement(nData));
/* 112 */             nData.clear();
/*     */             
/* 114 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 119 */             return (InGame_Court_Core.this.iNumOfProvinces > 0);
/*     */           }
/*     */         });
/*     */     
/* 123 */     float tCost = 0.0F;
/*     */     
/* 125 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 126 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).coreCreation == null && !Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).haveACore(Game.player.iCivID)) {
/* 127 */         tCost += Game.getCoreCreationCost(Game.getCiv(Game.player.iCivID).getProvinceID(i));
/*     */       }
/*     */     } 
/*     */     
/* 131 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getNumberWithSpaces(CFG.getPrecision2((int)Math.ceil(tCost), 1)), Images.gold, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) * 7 / 10, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) * 3 / 10, CFG.BUTTON_HEIGHT2, ImageManager.getImage(Images.gold).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/* 134 */             Dialog.setDialogType(Dialog.DialogType.CORE_ALL_PROVINCES);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 139 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 140 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 142 */             float fCost = 0.0F;
/* 143 */             int numOfProvinces = 0;
/*     */             
/* 145 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 146 */               if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).coreCreation == null && !Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).haveACore(Game.player.iCivID)) {
/* 147 */                 numOfProvinces++;
/* 148 */                 fCost += Game.getCoreCreationCost(Game.getCiv(Game.player.iCivID).getProvinceID(i));
/*     */               } 
/*     */             } 
/*     */             
/* 152 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AddCore") + ": " + Game.lang.get("AllProvinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 153 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.core, CFG.PADDING, 0));
/* 154 */             nElements.add(new MenuElement_HoverElement(nData));
/* 155 */             nData.clear();
/*     */             
/* 157 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 158 */             nData.add(new MenuElement_HoverElement_Type_Text("" + numOfProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 159 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 160 */             nElements.add(new MenuElement_HoverElement(nData));
/* 161 */             nData.clear();
/*     */             
/* 163 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 164 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fCost, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 165 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 166 */             nElements.add(new MenuElement_HoverElement(nData));
/* 167 */             nData.clear();
/*     */             
/* 169 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 174 */             return (InGame_Court_Core.this.iNumOfProvinces > 0);
/*     */           }
/*     */         });
/* 177 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 179 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 185 */             if (InGame_Court_Core.iSortID == 0) {
/* 186 */               InGame_Court_Core.iSortID = 1;
/*     */             } else {
/* 188 */               InGame_Court_Core.iSortID = 0;
/*     */             } 
/*     */             
/* 191 */             Game.menuManager.rebuildInGame_Core();
/* 192 */             Game.menuManager.setVisibleInGame_Court(true);
/* 193 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 198 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 199 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 201 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 202 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 203 */             nElements.add(new MenuElement_HoverElement(nData));
/* 204 */             nData.clear();
/*     */             
/* 206 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 209 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 210 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Economy"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 216 */             if (InGame_Court_Core.iSortID == 2) {
/* 217 */               InGame_Court_Core.iSortID = 3;
/*     */             } else {
/* 219 */               InGame_Court_Core.iSortID = 2;
/*     */             } 
/*     */             
/* 222 */             Game.menuManager.rebuildInGame_Core();
/* 223 */             Game.menuManager.setVisibleInGame_Court(true);
/* 224 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 229 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 230 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 232 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 233 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 234 */             nElements.add(new MenuElement_HoverElement(nData));
/* 235 */             nData.clear();
/*     */             
/* 237 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 240 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 241 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("ConstructionTime"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 247 */             if (InGame_Court_Core.iSortID == 4) {
/* 248 */               InGame_Court_Core.iSortID = 5;
/*     */             } else {
/* 250 */               InGame_Court_Core.iSortID = 4;
/*     */             } 
/*     */             
/* 253 */             Game.menuManager.rebuildInGame_Core();
/* 254 */             Game.menuManager.setVisibleInGame_Court(true);
/* 255 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 260 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 261 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 263 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 264 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ConstructionTime"), Colors.HOVER_GOLD));
/* 265 */             nElements.add(new MenuElement_HoverElement(nData));
/* 266 */             nData.clear();
/*     */             
/* 268 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 271 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 272 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Cost"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 278 */             if (InGame_Court_Core.iSortID == 6) {
/* 279 */               InGame_Court_Core.iSortID = 7;
/*     */             } else {
/* 281 */               InGame_Court_Core.iSortID = 6;
/*     */             } 
/*     */             
/* 284 */             Game.menuManager.rebuildInGame_Core();
/* 285 */             Game.menuManager.setVisibleInGame_Court(true);
/* 286 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 291 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 292 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 294 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 295 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost"), Colors.HOVER_GOLD));
/* 296 */             nElements.add(new MenuElement_HoverElement(nData));
/* 297 */             nData.clear();
/*     */             
/* 299 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 303 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 306 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.25F);
/* 307 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.25F);
/*     */ 
/*     */     
/* 310 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 312 */     for (int j = 0; j < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); j++) {
/* 313 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(j)).isOccupied() && !Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(j)).haveACore(Game.player.iCivID)) {
/* 314 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(j)));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 319 */     if (tProvinces.size() == 0) {
/* 320 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 321 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 324 */       while (tProvinces.size() > 0) {
/* 325 */         int toAddID = 0;
/*     */         
/* 327 */         if (iSortID == 0) {
/* 328 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 329 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 330 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 334 */         } else if (iSortID == 1) {
/* 335 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 336 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 337 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 341 */         } else if (iSortID == 2) {
/* 342 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 343 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() > Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/* 344 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 348 */         } else if (iSortID == 3) {
/* 349 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 350 */             if (Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getEconomyWithBonuses() < Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses()) {
/* 351 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 355 */         } else if (iSortID == 4) {
/* 356 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 357 */             if (Game.getCoreCreationTime(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getCoreCreationTime(((Integer)tProvinces.get(o)).intValue())) {
/* 358 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 362 */         } else if (iSortID == 5) {
/* 363 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 364 */             if (Game.getCoreCreationTime(((Integer)tProvinces.get(o)).intValue()) > Game.getCoreCreationTime(((Integer)tProvinces.get(toAddID)).intValue())) {
/* 365 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 369 */         } else if (iSortID == 6) {
/* 370 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 371 */             if (Game.getCoreCreationCost(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getCoreCreationCost(((Integer)tProvinces.get(o)).intValue())) {
/* 372 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 376 */         } else if (iSortID == 7) {
/* 377 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 378 */             if (Game.getCoreCreationCost(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getCoreCreationCost(((Integer)tProvinces.get(o)).intValue())) {
/* 379 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 384 */         buttonX = paddingLeft;
/*     */         
/* 386 */         menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 389 */                 if (Game.iActiveProvince == getCurrent()) {
/* 390 */                   Game.menuManager.hideCourtCiv();
/* 391 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                   
/* 393 */                   Game.setActiveProvinceID(getCurrent());
/* 394 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 395 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 398 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 400 */                   Game.setActiveProvinceID(getCurrent());
/* 401 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 407 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */               }
/*     */             });
/* 410 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 412 */         menuElements.add(new Text_StaticBG("" + CFG.getPrecision2(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getEconomyWithBonuses(), 100), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH));
/* 413 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 415 */         menuElements.add(new Text_StaticBG_Core("" + CFG.getPrecision2(Game.getCoreCreationTime(((Integer)tProvinces.get(toAddID)).intValue()), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 418 */                 if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID && 
/* 419 */                   (Game.getProvince(getCurrent())).coreCreation == null) {
/* 420 */                   if (!Game.getProvince(getCurrent()).addCoreCreation()) {
/* 421 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getCoreCreationCost(getCurrent()), 100), Images.gold);
/*     */                   } else {
/*     */                     
/* 424 */                     MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Core.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Core.this.getMenuPosY(), getWidth(), getHeight())
/*     */                         {
/*     */                           public Color getColor() {
/* 427 */                             return Colors.HOVER_POSITIVE;
/*     */                           }
/*     */                         });
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 437 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverCores(getCurrent(), false);
/*     */               }
/*     */             });
/* 440 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 442 */         menuElements.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2(Game.getCoreCreationCost(((Integer)tProvinces.get(toAddID)).intValue()), 100), Images.gold, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 445 */                 if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID && 
/* 446 */                   (Game.getProvince(getCurrent())).coreCreation == null) {
/* 447 */                   if (!Game.getProvince(getCurrent()).addCoreCreation()) {
/* 448 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getCoreCreationCost(getCurrent()), 100), Images.gold);
/*     */                   } else {
/*     */                     
/* 451 */                     MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Core.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Core.this.getMenuPosY(), getWidth(), getHeight())
/*     */                         {
/*     */                           public Color getColor() {
/* 454 */                             return Colors.HOVER_POSITIVE;
/*     */                           }
/*     */                         });
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 464 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverCores(getCurrent(), false);
/*     */               }
/*     */ 
/*     */               
/*     */               public String getTextToDraw() {
/* 469 */                 if (this.lastValue != Game.getCoreCreationCost(this.id)) {
/* 470 */                   setText("" + CFG.getPrecision2(Game.getCoreCreationCost(this.id), 100));
/* 471 */                   this.lastValue = Game.getCoreCreationCost(this.id);
/*     */                 } 
/*     */                 
/* 474 */                 return this.sText;
/*     */               }
/*     */             });
/* 477 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 479 */         if ((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).coreCreation == null) {
/* 480 */           this.iNumOfProvinces++;
/*     */         }
/*     */         
/* 483 */         tProvinces.remove(toAddID);
/*     */       } 
/*     */     } 
/*     */     
/* 487 */     menuY += InGame_CourtOptions.menuH;
/* 488 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 490 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 492 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 494 */     this.drawScrollPositionAlways = false;
/*     */     
/* 496 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("CoreConstruction"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 501 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 502 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 505 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 506 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 507 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 509 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 514 */     super.setVisible(visible);
/* 515 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 516 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 521 */     super.onHovered();
/* 522 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Core.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */