/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Minimap;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button32Padd;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button32Padd_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_MapModes
/*     */   extends Menu
/*     */ {
/*  32 */   public static int maxWidth = 0;
/*     */   
/*     */   public static void updateMaxWidth(int imgID) {
/*  35 */     if (ImageManager.getImage(imgID).getWidth() > maxWidth) {
/*  36 */       maxWidth = ImageManager.getImage(imgID).getWidth();
/*     */     }
/*     */   }
/*     */   
/*     */   public InGame_MapModes() {
/*  41 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  43 */     int nY = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  44 */     int nX = CFG.PADDING;
/*     */     
/*  46 */     updateMaxWidth(Images.mapModesCivs);
/*  47 */     updateMaxWidth(Images.population);
/*  48 */     updateMaxWidth(Game_Calendar.IMG_ECONOMY);
/*  49 */     updateMaxWidth(Images.tax);
/*  50 */     updateMaxWidth(Images.mapModesTerrain);
/*  51 */     updateMaxWidth(Images.goldPositive);
/*     */ 
/*     */     
/*  54 */     for (int a = 0; a < GameValues.mapModes.MAP_MODES_ORDER.length; a++) {
/*  55 */       if (GameValues.mapModes.MAP_MODES_ORDER[a] == 0) {
/*  56 */         menuElements.add(new Button32Padd(Images.mapModesCivs, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/*  59 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/*  64 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/*  69 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  70 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/*  72 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/*  73 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Political"), Colors.HOVER_GOLD));
/*  74 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mapModesCivs, CFG.PADDING, 0));
/*  75 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  76 */                 nData.clear();
/*     */                 
/*  78 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/*  82 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 1) {
/*  83 */         menuElements.add(new Button32Padd(Images.mapModesTerrain, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/*  86 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_TERRAIN);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/*  91 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_TERRAIN);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/*  96 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  97 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/*  99 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 100 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("TerrainType"), Colors.HOVER_GOLD));
/* 101 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mapModesTerrain, CFG.PADDING, 0));
/* 102 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 103 */                 nData.clear();
/*     */                 
/* 105 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 109 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 2) {
/* 110 */         menuElements.add(new Button32Padd(Images.mapModesGoods, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 113 */                 InGame_MapModes.actionGoods();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 118 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_GOODS);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 123 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 124 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 126 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 127 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Resources"), Colors.HOVER_GOLD));
/* 128 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mapModesGoods, CFG.PADDING, 0));
/* 129 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 130 */                 nData.clear();
/*     */                 
/* 132 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 136 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 3) {
/* 137 */         menuElements.add(new Button32Padd(Images.mapModesWonders, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 140 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_WONDERS);
/*     */                 
/* 142 */                 if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WONDERS) {
/* 143 */                   Game.gameActiveProvince.resetLastActiveProvince();
/* 144 */                   Game.setActiveProvinceID(-1);
/*     */                   
/* 146 */                   Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 152 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WONDERS);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 157 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 158 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 160 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 161 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Wonders"), Colors.HOVER_GOLD));
/* 162 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mapModesWonders, CFG.PADDING, 0));
/* 163 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 164 */                 nData.clear();
/*     */                 
/* 166 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 170 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 4) {
/* 171 */         menuElements.add(new Button32Padd(Images.population, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 174 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_POPULATION);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 179 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_POPULATION);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 184 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 185 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 187 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 188 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Population"), Colors.HOVER_GOLD));
/* 189 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.population, CFG.PADDING, 0));
/* 190 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 191 */                 nData.clear();
/*     */                 
/* 193 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("PopulationMapModeDesc"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 194 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 195 */                 nData.clear();
/*     */                 
/* 197 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("PopulationMapModeDesc2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 198 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 199 */                 nData.clear();
/*     */                 
/* 201 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */       }
/* 205 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 5) {
/* 206 */         menuElements.add(new Button32Padd(Game_Calendar.IMG_ECONOMY, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 209 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_ECONOMY);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 214 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_ECONOMY);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 219 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 220 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 222 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 223 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/* 224 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 225 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 226 */                 nData.clear();
/*     */                 
/* 228 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("EconomyMapModeDesc"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 229 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 230 */                 nData.clear();
/*     */                 
/* 232 */                 nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("EconomyMapModeDesc2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 233 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 234 */                 nData.clear();
/*     */                 
/* 236 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/*     */       }
/* 240 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 6) {
/* 241 */         menuElements.add(new Button32Padd(Images.tax, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 244 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_TAX);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 249 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_TAX);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 254 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 255 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 257 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 258 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("TaxEfficiency"), Colors.HOVER_GOLD));
/* 259 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.tax, CFG.PADDING, 0));
/* 260 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 261 */                 nData.clear();
/*     */                 
/* 263 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 267 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 7) {
/* 268 */         menuElements.add(new Button32Padd(Images.government, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 271 */                 InGame_MapModes.actionGovernment();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 276 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_GOVERNMENT);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 281 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 282 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 284 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 285 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Government"), Colors.HOVER_GOLD));
/* 286 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/* 287 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 288 */                 nData.clear();
/*     */                 
/* 290 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 294 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 8) {
/* 295 */         menuElements.add(new Button32Padd(Images.mapModesReligion, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 298 */                 InGame_MapModes.actionReligion();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 303 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RELIGION);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 308 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 309 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 311 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 312 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 313 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mapModesReligion, CFG.PADDING, 0));
/* 314 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 315 */                 nData.clear();
/*     */                 
/* 317 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 321 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 9) {
/* 322 */         menuElements.add(new Button32Padd(Images.revolutionRisk, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 325 */                 InGame_MapModes.actionUnrest();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 330 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_UNREST);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 335 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 336 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 338 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 339 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Unrest"), Colors.HOVER_GOLD));
/* 340 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.revolutionRisk, CFG.PADDING, 0));
/* 341 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 342 */                 nData.clear();
/*     */                 
/* 344 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 348 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 10) {
/* 349 */         menuElements.add(new Button32Padd(Images.mapModesInfrastructure, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 352 */                 InGame_MapModes.actionInfrastructure();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 357 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INFRASTRUCTURE);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 362 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 363 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 365 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 366 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Infrastructure"), Colors.HOVER_GOLD));
/* 367 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mapModesInfrastructure, CFG.PADDING, 0));
/* 368 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 369 */                 nData.clear();
/*     */                 
/* 371 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 375 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 11) {
/* 376 */         menuElements.add(new Button32Padd(Images.fort, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 379 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFENSE_LEVEL);
/*     */                 
/* 381 */                 if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFENSE_LEVEL) {
/* 382 */                   Game.gameActiveProvince.resetLastActiveProvince();
/* 383 */                   Game.setActiveProvinceID(-1);
/*     */                   
/* 385 */                   Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 391 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFENSE_LEVEL);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 396 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 397 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 399 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 400 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("DefenseLevel"), Colors.HOVER_GOLD));
/* 401 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.fort, CFG.PADDING, 0));
/* 402 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 403 */                 nData.clear();
/*     */                 
/* 405 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 409 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 12) {
/* 410 */         menuElements.add(new Button32Padd(Images.disease, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 413 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DISEASES);
/*     */                 
/* 415 */                 if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DISEASES) {
/* 416 */                   Game.gameActiveProvince.resetLastActiveProvince();
/* 417 */                   Game.setActiveProvinceID(-1);
/*     */                   
/* 419 */                   Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 425 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DISEASES);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 430 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 431 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 433 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 434 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Diseases"), Colors.HOVER_GOLD));
/* 435 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.disease, CFG.PADDING, 0));
/* 436 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 437 */                 nData.clear();
/*     */                 
/* 439 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 443 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 13) {
/* 444 */         menuElements.add(new Button32Padd(Images.loot, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 447 */                 InGame_MapModes.actionLoot();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 452 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_LOOT);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 457 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 458 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 460 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 461 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Loot"), Colors.HOVER_GOLD));
/* 462 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.loot, CFG.PADDING, 0));
/* 463 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 464 */                 nData.clear();
/*     */                 
/* 466 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 470 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 14) {
/* 471 */         menuElements.add(new Button32Padd(Images.devastation, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 474 */                 InGame_MapModes.actionDevastation();
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 479 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVASTATION);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 484 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 485 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 487 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 488 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Devastation"), Colors.HOVER_GOLD));
/* 489 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.devastation, CFG.PADDING, 0));
/* 490 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 491 */                 nData.clear();
/*     */                 
/* 493 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 497 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 15) {
/* 498 */         menuElements.add(new Button32Padd_Text(Images.war, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 501 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_WARS);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 506 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WARS);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 511 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 512 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 514 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 515 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("CurrentWars"), Colors.HOVER_GOLD));
/* 516 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 517 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 518 */                 nData.clear();
/*     */                 
/* 520 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Wars") + ": ", CFG.getNumberWithSpaces("" + WarManager.iWarsSize), Images.war, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 521 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 522 */                 nData.clear();
/*     */                 
/* 524 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */ 
/*     */               
/*     */               public String getTextToDraw() {
/* 529 */                 if (this.value != WarManager.iWarsSize) {
/* 530 */                   this.value = WarManager.iWarsSize;
/*     */                   
/* 532 */                   if (this.value <= 0) {
/* 533 */                     setText("");
/*     */                   } else {
/* 535 */                     setText("" + Math.min(GameValues.mapModes.WAR_BUTTON_WARS_MAX, this.value));
/*     */                   } 
/*     */                 } 
/*     */                 
/* 539 */                 return super.getTextToDraw();
/*     */               }
/*     */             });
/*     */       
/*     */       }
/* 544 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 16) {
/* 545 */         menuElements.add(new Button32Padd_Text(Images.alliance, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 548 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_ALLIANCES);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 553 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_ALLIANCES);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 558 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 559 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 561 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 562 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("Alliances"), Colors.HOVER_GOLD));
/* 563 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 564 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 565 */                 nData.clear();
/*     */                 
/* 567 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       
/*     */       }
/* 572 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 17) {
/* 573 */         menuElements.add(new Button32Padd_Text(Images.defensivePact, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 576 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFENSIVE_PACTS);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 581 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFENSIVE_PACTS);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 586 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 587 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 589 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 590 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("DefensivePacts"), Colors.HOVER_GOLD));
/* 591 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.defensivePact, CFG.PADDING, 0));
/* 592 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 593 */                 nData.clear();
/*     */                 
/* 595 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       }
/* 599 */       else if (GameValues.mapModes.MAP_MODES_ORDER[a] == 18) {
/* 600 */         menuElements.add(new Button32Padd_Text(Images.nonAggression, nX, nY)
/*     */             {
/*     */               public void actionElement() {
/* 603 */                 Game.mapModes.setActiveViewID(Game.mapModes.MODE_NON_AGGRESSION_PACTS);
/*     */               }
/*     */ 
/*     */               
/*     */               public boolean isActiveView() {
/* 608 */                 return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_NON_AGGRESSION_PACTS);
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 613 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 614 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 616 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 617 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("NonAggressionPacts"), Colors.HOVER_GOLD));
/* 618 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.nonAggression, CFG.PADDING, 0));
/* 619 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 620 */                 nData.clear();
/*     */                 
/* 622 */                 this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */               }
/*     */             });
/*     */       } 
/* 626 */       nX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     } 
/*     */     
/* 629 */     if (GameValues.mapModes.ENABLE_PROVINCE_INCOME_MAP_MODE) {
/* 630 */       menuElements.add(new Button32Padd(Images.goldPositive, nX, nY)
/*     */           {
/*     */             public boolean getClickable() {
/* 633 */               return true;
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 638 */               Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_INCOME);
/*     */             }
/*     */ 
/*     */             
/*     */             public boolean isActiveView() {
/* 643 */               return (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_INCOME);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 648 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 649 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 651 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MapMode") + ": "));
/* 652 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.lang.get("ProvinceIncome"), Colors.HOVER_GOLD));
/* 653 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goldPositive, CFG.PADDING, 0));
/* 654 */               nElements.add(new MenuElement_HoverElement(nData));
/* 655 */               nData.clear();
/*     */               
/* 657 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ProvinceIncomeMapModeDesc"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 658 */               nElements.add(new MenuElement_HoverElement(nData));
/* 659 */               nData.clear();
/*     */               
/* 661 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ProvinceIncomeMapModeDesc2"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 662 */               nElements.add(new MenuElement_HoverElement(nData));
/* 663 */               nData.clear();
/*     */               
/* 665 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 668 */       nX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */     } 
/*     */     
/* 671 */     initMenu(null, CFG.GAME_WIDTH - Game.mapBG.minimapOfCivilizations.getWidth() - Minimap.getPadding() * 2, 150, Game.mapBG.minimapOfCivilizations
/*     */         
/* 673 */         .getWidth() + Minimap.getPadding() * 2 - ImageManager.getImage(Images.arrowUpDown).getWidth() - CFG.PADDING * 4, 
/* 674 */         ImageManager.getImage(Images.arrowUpDown).getHeight() + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH, menuElements, true);
/*     */     
/* 676 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 681 */     return CFG.GAME_HEIGHT - Game.mapBG.minimapOfCivilizations.getHeight() - Minimap.getPadding() * 2 - getHeight() + InGame.iMinimapPosY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 686 */     return CFG.GAME_HEIGHT - Game.mapBG.minimapOfCivilizations.getHeight() - Minimap.getPadding() * 2 - getHeight() + InGame.iMinimapPosY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 691 */     super.onHovered();
/*     */     
/* 693 */     Game.menuManager.setOrderOfMenu_InGame();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 699 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*     */   }
/*     */   
/*     */   public static void actionReligion() {
/* 703 */     Game.mapModes.setActiveViewID(Game.mapModes.MODE_RELIGION);
/*     */     
/* 705 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_RELIGION) {
/* 706 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 707 */       Game.setActiveProvinceID(-1);
/*     */       
/* 709 */       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void actionGovernment() {
/* 714 */     Game.mapModes.setActiveViewID(Game.mapModes.MODE_GOVERNMENT);
/*     */     
/* 716 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_GOVERNMENT) {
/* 717 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 718 */       Game.setActiveProvinceID(-1);
/*     */       
/* 720 */       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void actionGoods() {
/* 725 */     Game.mapModes.setActiveViewID(Game.mapModes.MODE_GOODS);
/*     */     
/* 727 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_GOODS) {
/* 728 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 729 */       Game.setActiveProvinceID(-1);
/*     */       
/* 731 */       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void actionUnrest() {
/* 736 */     Game.mapModes.setActiveViewID(Game.mapModes.MODE_UNREST);
/*     */     
/* 738 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_UNREST) {
/* 739 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 740 */       Game.setActiveProvinceID(-1);
/*     */       
/* 742 */       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void actionInfrastructure() {
/* 747 */     Game.mapModes.setActiveViewID(Game.mapModes.MODE_INFRASTRUCTURE);
/*     */     
/* 749 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_INFRASTRUCTURE) {
/* 750 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 751 */       Game.setActiveProvinceID(-1);
/*     */       
/* 753 */       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void actionLoot() {
/* 758 */     Game.mapModes.setActiveViewID(Game.mapModes.MODE_LOOT);
/*     */     
/* 760 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_LOOT) {
/* 761 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 762 */       Game.setActiveProvinceID(-1);
/*     */       
/* 764 */       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void actionDevastation() {
/* 769 */     Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEVASTATION);
/*     */     
/* 771 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEVASTATION) {
/* 772 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 773 */       Game.setActiveProvinceID(-1);
/*     */       
/* 775 */       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_MapModes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */