/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Infrastructure;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_DevelopInfrastructure
/*     */   extends Menu
/*     */ {
/*  35 */   public static int iSortID = 2;
/*     */   
/*     */   public InGame_Court_DevelopInfrastructure() {
/*  38 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  40 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  42 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  45 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  46 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  48 */     int buttonYPadding = CFG.PADDING * 2;
/*  49 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  50 */     int buttonY = 0;
/*     */     
/*  52 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  54 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/*  55 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  57 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  63 */             if (InGame_Court_DevelopInfrastructure.iSortID == 0) {
/*  64 */               InGame_Court_DevelopInfrastructure.iSortID = 1;
/*     */             } else {
/*  66 */               InGame_Court_DevelopInfrastructure.iSortID = 0;
/*     */             } 
/*     */             
/*  69 */             Game.menuManager.rebuildInGame_DevelopInfrastructure();
/*  70 */             Game.menuManager.setVisibleInGame_Court(true);
/*  71 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  76 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  77 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  79 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/*  80 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/*  81 */             nElements.add(new MenuElement_HoverElement(nData));
/*  82 */             nData.clear();
/*     */             
/*  84 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  87 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*  88 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Infrastructure"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  94 */             if (InGame_Court_DevelopInfrastructure.iSortID == 2) {
/*  95 */               InGame_Court_DevelopInfrastructure.iSortID = 3;
/*     */             } else {
/*  97 */               InGame_Court_DevelopInfrastructure.iSortID = 2;
/*     */             } 
/*     */             
/* 100 */             Game.menuManager.rebuildInGame_DevelopInfrastructure();
/* 101 */             Game.menuManager.setVisibleInGame_Court(true);
/* 102 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 107 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 108 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 110 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 111 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Infrastructure"), Colors.HOVER_GOLD));
/* 112 */             nElements.add(new MenuElement_HoverElement(nData));
/* 113 */             nData.clear();
/*     */             
/* 115 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 118 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 119 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("Cost") + ": " + Game.lang.get("LegacyPoints"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 125 */             if (InGame_Court_DevelopInfrastructure.iSortID == 4) {
/* 126 */               InGame_Court_DevelopInfrastructure.iSortID = 5;
/*     */             } else {
/* 128 */               InGame_Court_DevelopInfrastructure.iSortID = 4;
/*     */             } 
/*     */             
/* 131 */             Game.menuManager.rebuildInGame_DevelopInfrastructure();
/* 132 */             Game.menuManager.setVisibleInGame_Court(true);
/* 133 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 138 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 139 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 141 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 142 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost") + ": " + Game.lang.get("LegacyPoints"), Colors.HOVER_GOLD));
/* 143 */             nElements.add(new MenuElement_HoverElement(nData));
/* 144 */             nData.clear();
/*     */             
/* 146 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 149 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 150 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Cost"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 156 */             if (InGame_Court_DevelopInfrastructure.iSortID == 6) {
/* 157 */               InGame_Court_DevelopInfrastructure.iSortID = 7;
/*     */             } else {
/* 159 */               InGame_Court_DevelopInfrastructure.iSortID = 6;
/*     */             } 
/*     */             
/* 162 */             Game.menuManager.rebuildInGame_DevelopInfrastructure();
/* 163 */             Game.menuManager.setVisibleInGame_Court(true);
/* 164 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 169 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 170 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 172 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 173 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost"), Colors.HOVER_GOLD));
/* 174 */             nElements.add(new MenuElement_HoverElement(nData));
/* 175 */             nData.clear();
/*     */             
/* 177 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 181 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 184 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 185 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */ 
/*     */     
/* 188 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 190 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 191 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && 
/* 192 */         (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).iInfrastructureMax > Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getInfrastructure() + (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).iProvinceDevelopInfrastructureSize) {
/* 193 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(i)));
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 199 */     if (tProvinces.size() > 0) {
/* 200 */       while (tProvinces.size() > 0) {
/* 201 */         int toAddID = 0;
/*     */         
/* 203 */         if (iSortID == 0) {
/* 204 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 205 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 206 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 210 */         } else if (iSortID == 1) {
/* 211 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 212 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 213 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 217 */         } else if (iSortID == 2) {
/* 218 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 219 */             if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure() < Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getInfrastructure() || (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure() == Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getInfrastructure() && (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iInfrastructureMax < (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).iInfrastructureMax)) {
/* 220 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 224 */         } else if (iSortID == 3) {
/* 225 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 226 */             if (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure() > Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getInfrastructure() || (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure() == Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getInfrastructure() && (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iInfrastructureMax > (Game.getProvince(((Integer)tProvinces.get(o)).intValue())).iInfrastructureMax)) {
/* 227 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 231 */         } else if (iSortID == 4) {
/* 232 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 233 */             if (Game.getDevelopInfrastructureCostLegacy(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getDevelopInfrastructureCostLegacy(((Integer)tProvinces.get(o)).intValue())) {
/* 234 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 238 */         } else if (iSortID == 5) {
/* 239 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 240 */             if (Game.getDevelopInfrastructureCostLegacy(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getDevelopInfrastructureCostLegacy(((Integer)tProvinces.get(o)).intValue())) {
/* 241 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 245 */         } else if (iSortID == 6) {
/* 246 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 247 */             if (Game.getDevelopInfrastructureCost(((Integer)tProvinces.get(toAddID)).intValue()) < Game.getDevelopInfrastructureCost(((Integer)tProvinces.get(o)).intValue())) {
/* 248 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 252 */         } else if (iSortID == 7) {
/* 253 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 254 */             if (Game.getDevelopInfrastructureCost(((Integer)tProvinces.get(toAddID)).intValue()) > Game.getDevelopInfrastructureCost(((Integer)tProvinces.get(o)).intValue())) {
/* 255 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 260 */         buttonX = paddingLeft;
/*     */         
/* 262 */         menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 265 */                 if (Game.iActiveProvince == getCurrent()) {
/* 266 */                   Game.menuManager.hideCourtCiv();
/* 267 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                   
/* 269 */                   Game.setActiveProvinceID(getCurrent());
/* 270 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 271 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 274 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 276 */                   Game.setActiveProvinceID(getCurrent());
/* 277 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 283 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */               }
/*     */             });
/* 286 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 288 */         menuElements.add(new Text_StaticBG_ID_Infrastructure("" + Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getInfrastructure() + " / " + (Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).iInfrastructureMax, CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue()));
/* 289 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 291 */         menuElements.add(new ButtonStatsRectIMG_Active_Value("" + Game.getDevelopInfrastructureCostLegacy(((Integer)tProvinces.get(toAddID)).intValue()), Images.legacy, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 294 */                 if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID && 
/* 295 */                   Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID && 
/* 296 */                   InGame_ProvinceInfo.addDevelopInfrastructureCost(getCurrent())) {
/* 297 */                   ProvinceDraw.addProvinceDot_Infrastructure(getCurrent());
/*     */                   
/* 299 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_DevelopInfrastructure.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_DevelopInfrastructure.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 302 */                           return Colors.HOVER_LEFT;
/*     */                         }
/*     */                       });
/*     */                 } 
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 312 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverInfrastructure(getCurrent(), false);
/*     */               }
/*     */ 
/*     */               
/*     */               public String getTextToDraw() {
/* 317 */                 if (this.lastValue != Game.getDevelopInfrastructureCostLegacy(this.id)) {
/* 318 */                   setText("" + CFG.getPrecision2(Game.getDevelopInfrastructureCostLegacy(this.id), 10));
/* 319 */                   this.lastValue = Game.getDevelopInfrastructureCostLegacy(this.id);
/*     */                 } 
/*     */                 
/* 322 */                 return this.sText;
/*     */               }
/*     */             });
/* 325 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 327 */         menuElements.add(new ButtonStatsRectIMG_Active_Value("" + Game.getDevelopInfrastructureCost(((Integer)tProvinces.get(toAddID)).intValue()), Images.gold, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 330 */                 if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID && 
/* 331 */                   InGame_ProvinceInfo.addDevelopInfrastructureCost(getCurrent())) {
/* 332 */                   ProvinceDraw.addProvinceDot_Infrastructure(getCurrent());
/*     */                   
/* 334 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_DevelopInfrastructure.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_DevelopInfrastructure.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 337 */                           return Colors.HOVER_LEFT;
/*     */                         }
/*     */                       });
/*     */                 } 
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 346 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverInfrastructure(getCurrent(), false);
/*     */               }
/*     */ 
/*     */               
/*     */               public String getTextToDraw() {
/* 351 */                 if (this.lastValue != Game.getDevelopInfrastructureCost(this.id)) {
/* 352 */                   setText("" + CFG.getPrecision2(Game.getDevelopInfrastructureCost(this.id), 10));
/* 353 */                   this.lastValue = Game.getDevelopInfrastructureCost(this.id);
/*     */                 } 
/*     */                 
/* 356 */                 return this.sText;
/*     */               }
/*     */             });
/* 359 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 361 */         tProvinces.remove(toAddID);
/*     */       } 
/*     */     } else {
/*     */       
/* 365 */       menuElements.add(new Text_StaticBG(Game.lang.get("MaximumInfrastructureLevel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 366 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 370 */     menuY += InGame_CourtOptions.menuH;
/* 371 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 373 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 375 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 377 */     this.drawScrollPositionAlways = false;
/*     */     
/* 379 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("DevelopInfrastructure"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 384 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 385 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 388 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 389 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 390 */     ImageManager.getImage(Images.civOptionsOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civOptionsOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civOptionsOver).getHeight()));
/*     */     
/* 392 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 397 */     super.setVisible(visible);
/* 398 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 399 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 404 */     super.onHovered();
/* 405 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_DevelopInfrastructure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */