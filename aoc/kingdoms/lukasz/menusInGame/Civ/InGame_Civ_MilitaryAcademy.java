/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Civ_MilitaryAcademy
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  47 */   public static long lTime = 0L;
/*  48 */   public static long lTime2 = 0L;
/*     */   
/*  50 */   public static int iSortID = 4;
/*     */   
/*     */   public InGame_Civ_MilitaryAcademy() {
/*  53 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  55 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  57 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  59 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  60 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  62 */     int buttonYPadding = CFG.PADDING * 2;
/*  63 */     int buttonX = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  64 */     int buttonY = buttonYPadding;
/*     */     
/*  66 */     int buttonH = CFG.BUTTON_HEIGHT3;
/*     */     
/*  68 */     if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  69 */       InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*  71 */     else if (InGame_Civ.iActiveCivID <= 0) {
/*  72 */       InGame_Civ.iActiveCivID = Game.player.iCivID;
/*     */     } 
/*     */     
/*  75 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.4F);
/*  76 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/*     */     
/*  78 */     buttonX = paddingLeft + CFG.PADDING;
/*     */     
/*  80 */     List<Integer> tCivs = new ArrayList<>();
/*     */     
/*  82 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  83 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*  84 */         tCivs.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */     
/*  88 */     menuElements.add(new ButtonStatsRectIMG_Bonuses_Style(Game.lang
/*  89 */           .get("Civilizations") + ": ", "" + tCivs
/*  90 */           .size(), Images.council, buttonX, buttonY, menuWidth - paddingLeft * 2, buttonH, 
/*     */           
/*  92 */           ImageManager.getImage(Images.battleWidth).getWidth())
/*     */         {
/*     */           public void actionElement() {
/*  95 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public Color getColorBonus() {
/* 100 */             return Colors.HOVER_GOLD;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 105 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 106 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 108 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/* 109 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/* 110 */             nElements.add(new MenuElement_HoverElement(nData));
/* 111 */             nData.clear();
/*     */             
/* 113 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Civilizations") + ": ", this.sText2, Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 114 */             nElements.add(new MenuElement_HoverElement(nData));
/* 115 */             nData.clear();
/*     */             
/* 117 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 120 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 122 */     buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/* 124 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 130 */             if (InGame_Civ_MilitaryAcademy.iSortID == 0) {
/* 131 */               InGame_Civ_MilitaryAcademy.iSortID = 1;
/*     */             } else {
/* 133 */               InGame_Civ_MilitaryAcademy.iSortID = 0;
/*     */             } 
/*     */             
/* 136 */             Game.menuManager.rebuildInGame_Civ_MilitaryAcademy();
/* 137 */             InGame_Civ_MilitaryAcademy.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 142 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 143 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 145 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 146 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 147 */             nElements.add(new MenuElement_HoverElement(nData));
/* 148 */             nData.clear();
/*     */             
/* 150 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 153 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 154 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("MilitaryAcademy"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 160 */             if (InGame_Civ_MilitaryAcademy.iSortID == 2) {
/* 161 */               InGame_Civ_MilitaryAcademy.iSortID = 3;
/*     */             } else {
/* 163 */               InGame_Civ_MilitaryAcademy.iSortID = 2;
/*     */             } 
/*     */             
/* 166 */             Game.menuManager.rebuildInGame_Civ_MilitaryAcademy();
/* 167 */             InGame_Civ_MilitaryAcademy.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 172 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 173 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 175 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 176 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MilitaryAcademy"), Colors.HOVER_GOLD));
/* 177 */             nElements.add(new MenuElement_HoverElement(nData));
/* 178 */             nData.clear();
/*     */             
/* 180 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 183 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 184 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("MilitaryAcademyForGenerals"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 190 */             if (InGame_Civ_MilitaryAcademy.iSortID == 4) {
/* 191 */               InGame_Civ_MilitaryAcademy.iSortID = 5;
/*     */             } else {
/* 193 */               InGame_Civ_MilitaryAcademy.iSortID = 4;
/*     */             } 
/*     */             
/* 196 */             Game.menuManager.rebuildInGame_Civ_MilitaryAcademy();
/* 197 */             InGame_Civ_MilitaryAcademy.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 202 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 203 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 205 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 206 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MilitaryAcademyForGenerals"), Colors.HOVER_GOLD));
/* 207 */             nElements.add(new MenuElement_HoverElement(nData));
/* 208 */             nData.clear();
/*     */             
/* 210 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 214 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 217 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.4F);
/* 218 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/*     */ 
/*     */     
/* 221 */     while (!tCivs.isEmpty()) {
/* 222 */       int toAddID = 0;
/*     */       
/* 224 */       if (iSortID == 0) {
/* 225 */         for (int o = 1; o < tCivs.size(); o++) {
/* 226 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 227 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 231 */       } else if (iSortID == 1) {
/* 232 */         for (int o = 1; o < tCivs.size(); o++) {
/* 233 */           if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName())) {
/* 234 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 238 */       } else if (iSortID == 2) {
/* 239 */         for (int o = 1; o < tCivs.size(); o++) {
/* 240 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getMilitaryAcademyLevel() < Game.getCiv(((Integer)tCivs.get(o)).intValue()).getMilitaryAcademyLevel()) {
/* 241 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 245 */       } else if (iSortID == 3) {
/* 246 */         for (int o = 1; o < tCivs.size(); o++) {
/* 247 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getMilitaryAcademyLevel() > Game.getCiv(((Integer)tCivs.get(o)).intValue()).getMilitaryAcademyLevel()) {
/* 248 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 252 */       } else if (iSortID == 4) {
/* 253 */         for (int o = 1; o < tCivs.size(); o++) {
/* 254 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getMilitaryAcademyForGeneralsLevel() < Game.getCiv(((Integer)tCivs.get(o)).intValue()).getMilitaryAcademyForGeneralsLevel()) {
/* 255 */             toAddID = o;
/*     */           }
/*     */         }
/*     */       
/* 259 */       } else if (iSortID == 5) {
/* 260 */         for (int o = 1; o < tCivs.size(); o++) {
/* 261 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getMilitaryAcademyForGeneralsLevel() > Game.getCiv(((Integer)tCivs.get(o)).intValue()).getMilitaryAcademyForGeneralsLevel()) {
/* 262 */             toAddID = o;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 267 */       buttonX = paddingLeft;
/*     */       
/* 269 */       menuElements.add(new Text_StaticBG_ID_FlagCiv(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 272 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 273 */                 if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() == getCurrent()) {
/* 274 */                   Game.menuManager.rebuildInGame_Civ();
/*     */                 } else {
/*     */                   
/* 277 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                   
/* 279 */                   Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 280 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 287 */               this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */             }
/*     */           });
/* 290 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 292 */       menuElements.add(new Text_StaticBG_ID("" + Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getMilitaryAcademyLevel() + " / " + Game.getMilitaryAcademy_MaxLvl(((Integer)tCivs.get(toAddID)).intValue()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 295 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 296 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 298 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 299 */               nElements.add(new MenuElement_HoverElement(nData));
/* 300 */               nData.clear();
/*     */               
/* 302 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryAcademy") + ": ", Game.lang.get("Level") + ": " + getText(), Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 303 */               nElements.add(new MenuElement_HoverElement(nData));
/* 304 */               nData.clear();
/*     */               
/* 306 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 309 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 311 */       menuElements.add(new Text_StaticBG_ID("" + Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getMilitaryAcademyForGeneralsLevel() + " / " + Game.getMilitaryAcademyForGenerals_MaxLvl(((Integer)tCivs.get(toAddID)).intValue()), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tCivs.get(toAddID)).intValue())
/*     */           {
/*     */             public void buildElementHover() {
/* 314 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 315 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 317 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 318 */               nElements.add(new MenuElement_HoverElement(nData));
/* 319 */               nData.clear();
/*     */               
/* 321 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MilitaryAcademyForGenerals") + ": ", Game.lang.get("Level") + ": " + getText(), Images.general, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 322 */               nElements.add(new MenuElement_HoverElement(nData));
/* 323 */               nData.clear();
/*     */               
/* 325 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 328 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 330 */       tCivs.remove(toAddID);
/*     */     } 
/*     */ 
/*     */     
/* 334 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 336 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 338 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("MilitaryAcademy"), Game.lang.get("MilitaryAcademyForGenerals"), false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 341 */             return InGame_Civ_MilitaryAcademy.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 348 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 349 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 352 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 353 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 354 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 356 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 361 */     super.setVisible(visible);
/* 362 */     lTime = CFG.currentTimeMillis;
/* 363 */     lTime2 = lTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 368 */     super.actionCloseMenu();
/* 369 */     InGame_Civ.actionOnClose();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_MilitaryAcademy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */