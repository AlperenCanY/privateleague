/*     */ package aoc.kingdoms.lukasz.menus;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Stats.Stats;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.Icon;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Formable;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Stats;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title_Stats;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc_Simple;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MainMenu_Stats
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  55 */   public static long lTime = 0L;
/*  56 */   public static long lTime2 = 0L;
/*     */   
/*  58 */   public static List<Image> lFlags = new ArrayList<>();
/*     */   
/*  60 */   public static List<Stats> statsData = new ArrayList<>();
/*     */   
/*  62 */   public static int modeID = 1;
/*     */   
/*  64 */   public static int hideReview = 5;
/*     */   
/*     */   public MainMenu_Stats() {
/*  67 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  69 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  70 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  72 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  74 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  76 */     int menuX = (int)(CFG.GAME_WIDTH / 10.0F * CFG.GUI_SCALE);
/*  77 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  79 */     int buttonY = 0;
/*  80 */     int buttonX = paddingLeft;
/*     */     
/*  82 */     int topHeight = ButtonRuler_Diplomacy.getButtonHeight() + CFG.PADDING * 2;
/*  83 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*     */ 
/*     */     
/*  86 */     if (statsData.size() >= 4 && hideReview > 0) {
/*  87 */       buttonY = CFG.PADDING;
/*  88 */       menuElements.add(new Text_Desc_Simple(Game.lang.get("Review0"), paddingLeft + ImageManager.getImage(Images.heart).getWidth() + CFG.PADDING * 3, buttonY, menuWidth - paddingLeft * 2 - ImageManager.getImage(Images.heart).getWidth() + CFG.PADDING * 3)
/*     */           {
/*     */             public void actionElement() {
/*  91 */               MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + MainMenu_Stats.this.getMenuPosX(), getPosY() + getHeight() / 2 + MainMenu_Stats.this.getMenuPosY(), getWidth(), getHeight())
/*     */                   {
/*     */                     public Color getColor() {
/*  94 */                       return DiplomacyManager.COLOR_GREEN;
/*     */                     }
/*     */                   });
/*     */               
/*  98 */               MainMenu_Stats.hideReview--;
/*  99 */               if (MainMenu_Stats.hideReview <= 0) {
/* 100 */                 Game.menuManager.rebuildMainMenu_Stats();
/* 101 */                 Game.menuManager.addToastGold(":P", Images.heart);
/*     */               } 
/*     */             }
/*     */           });
/*     */       
/* 106 */       menuElements.add(new Icon(Images.heart, paddingLeft, buttonY, ImageManager.getImage(Images.heart).getWidth() + CFG.PADDING * 2, ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight(), 0)
/*     */           {
/*     */             protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 109 */               oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/* 110 */               Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 111 */               oSB.setColor(Color.WHITE);
/*     */               
/* 113 */               super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 118 */               MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + MainMenu_Stats.this.getMenuPosX(), getPosY() + getHeight() / 2 + MainMenu_Stats.this.getMenuPosY(), getWidth(), getHeight())
/*     */                   {
/*     */                     public Color getColor() {
/* 121 */                       return DiplomacyManager.COLOR_GREEN;
/*     */                     }
/*     */                   });
/*     */               
/* 125 */               MainMenu_Stats.hideReview--;
/* 126 */               if (MainMenu_Stats.hideReview <= 0) {
/* 127 */                 Game.menuManager.rebuildMainMenu_Stats();
/* 128 */                 Game.menuManager.addToastGold(":P", Images.heart);
/*     */               } 
/*     */             }
/*     */           });
/*     */ 
/*     */ 
/*     */       
/* 135 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 2)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 138 */     int titleButtonW = (menuWidth - Images.boxTitleBORDERWIDTH * 2) / 4;
/*     */ 
/*     */     
/* 141 */     menuElements.add(new Text_TitleBlueSort((modeID == 0), false, Game.lang.get("Name"), -1, Images.boxTitleBORDERWIDTH, buttonY, titleButtonW, CFG.BUTTON_HEIGHT4)
/*     */         {
/*     */           public void actionElement() {
/* 144 */             if (MainMenu_Stats.modeID != 0) {
/* 145 */               MainMenu_Stats.modeID = 0;
/* 146 */               Game.menuManager.rebuildMainMenu_Stats();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 152 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 153 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 155 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Name"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 156 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/* 157 */             nElements.add(new MenuElement_HoverElement(nData));
/* 158 */             nData.clear();
/*     */             
/* 160 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 165 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 168 */     menuElements.add(new Text_TitleBlueSort((modeID == 1), false, Game.lang.get("PlayingTime"), -1, Images.boxTitleBORDERWIDTH + titleButtonW, buttonY, titleButtonW, CFG.BUTTON_HEIGHT4)
/*     */         {
/*     */           public void actionElement() {
/* 171 */             if (MainMenu_Stats.modeID != 1) {
/* 172 */               MainMenu_Stats.modeID = 1;
/* 173 */               Game.menuManager.rebuildMainMenu_Stats();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 179 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 180 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 182 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("PlayingTime"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 183 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.play, CFG.PADDING, 0));
/* 184 */             nElements.add(new MenuElement_HoverElement(nData));
/* 185 */             nData.clear();
/*     */             
/* 187 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 192 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 195 */     menuElements.add(new Text_TitleBlueSort((modeID == 2), false, Game.lang.get("RecruitedArmy"), -1, Images.boxTitleBORDERWIDTH + titleButtonW * 2, buttonY, titleButtonW, CFG.BUTTON_HEIGHT4)
/*     */         {
/*     */           public void actionElement() {
/* 198 */             if (MainMenu_Stats.modeID != 2) {
/* 199 */               MainMenu_Stats.modeID = 2;
/* 200 */               Game.menuManager.rebuildMainMenu_Stats();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 206 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 207 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 209 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RecruitedArmy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 210 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 211 */             nElements.add(new MenuElement_HoverElement(nData));
/* 212 */             nData.clear();
/*     */             
/* 214 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 219 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 222 */     menuElements.add(new Text_TitleBlueSort((modeID == 3), false, Game.lang.get("Wars"), -1, Images.boxTitleBORDERWIDTH + titleButtonW * 3, buttonY, titleButtonW, CFG.BUTTON_HEIGHT4)
/*     */         {
/*     */           public void actionElement() {
/* 225 */             if (MainMenu_Stats.modeID != 3) {
/* 226 */               MainMenu_Stats.modeID = 3;
/* 227 */               Game.menuManager.rebuildMainMenu_Stats();
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 233 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 234 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 236 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Wars"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 237 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 238 */             nElements.add(new MenuElement_HoverElement(nData));
/* 239 */             nData.clear();
/*     */             
/* 241 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 246 */             return Game.soundsManager.getTab();
/*     */           }
/*     */         });
/* 249 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 251 */     int statH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */     
/* 253 */     statsData.clear();
/* 254 */     statsData = Game.stats.loadAllStats();
/*     */     
/* 256 */     loadFlags();
/*     */     
/* 258 */     List<Integer> ids = new ArrayList<>();
/* 259 */     List<String> names = new ArrayList<>();
/*     */     
/* 261 */     for (int i = 0; i < statsData.size(); i++) {
/* 262 */       ids.add(Integer.valueOf(i));
/* 263 */       names.add(Game.lang.getCiv(((Stats)statsData.get(i)).tg));
/*     */     } 
/*     */     
/* 266 */     int statsRightW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 5) / 6;
/* 267 */     int statsRightH = CFG.BUTTON_HEIGHT;
/*     */     
/* 269 */     if (ids.isEmpty()) {
/* 270 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2)
/*     */           {
/*     */             public void actionElement() {
/* 273 */               MainMenu_Stats.disposeFlags();
/* 274 */               Game.menuManager.setViewID(View.MAINMENU);
/*     */             }
/*     */           });
/* 277 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 280 */     while (!ids.isEmpty()) {
/* 281 */       int bestID = 0;
/*     */       
/* 283 */       if (modeID == 0) {
/* 284 */         for (int j = 1; j < ids.size(); j++) {
/* 285 */           if (CFG.compareAlphabetic_TwoString(names.get(bestID), names.get(j))) {
/* 286 */             bestID = j;
/*     */           }
/*     */         }
/*     */       
/* 290 */       } else if (modeID == 1) {
/* 291 */         for (int j = 1; j < ids.size(); j++) {
/* 292 */           if (((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).tr < ((Stats)statsData.get(((Integer)ids.get(j)).intValue())).tr) {
/* 293 */             bestID = j;
/*     */           }
/*     */         }
/*     */       
/* 297 */       } else if (modeID == 2) {
/* 298 */         for (int j = 1; j < ids.size(); j++) {
/* 299 */           if (((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).rr < ((Stats)statsData.get(((Integer)ids.get(j)).intValue())).rr) {
/* 300 */             bestID = j;
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 305 */         for (int j = 1; j < ids.size(); j++) {
/* 306 */           if (((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).nw < ((Stats)statsData.get(((Integer)ids.get(j)).intValue())).nw) {
/* 307 */             bestID = j;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 312 */       int startY = buttonY;
/*     */       
/* 314 */       buttonX = paddingLeft2;
/* 315 */       buttonY += CFG.PADDING;
/*     */       
/* 317 */       menuElements.add(new ButtonFlag_Stats(((Integer)ids.get(bestID)).intValue(), buttonX, buttonY)
/*     */           {
/*     */             public void actionElement() {}
/*     */           });
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 325 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 327 */       int bHeight = (ButtonFlag_Formable.getButtonHeight() - CFG.PADDING) / 2;
/*     */       
/* 329 */       menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.getCiv(((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).tg), buttonX, buttonY, menuWidth - buttonX - paddingLeft2, bHeight)
/*     */           {
/*     */             int id;
/*     */             
/*     */             public int getCurrent() {
/* 334 */               return this.id;
/*     */             }
/*     */ 
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/* 339 */               this.id = nCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 344 */               this.menuElementHover = MainMenu_Stats.getHover(this.id);
/*     */             }
/*     */           });
/* 347 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)ids.get(bestID)).intValue());
/*     */       
/* 349 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 350 */             .get("Games") + ": ", 
/* 351 */             CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).ga), Images.play, buttonX, buttonY + bHeight + CFG.PADDING, menuWidth - buttonX - paddingLeft2, bHeight, maxIconW)
/*     */           {
/*     */             int id;
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public int getCurrent() {
/* 359 */               return this.id;
/*     */             }
/*     */ 
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/* 364 */               this.id = nCurrent;
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 369 */               this.menuElementHover = MainMenu_Stats.getHover(this.id);
/*     */             }
/*     */ 
/*     */             
/*     */             public Color getColorBonus() {
/* 374 */               return Colors.HOVER_RIGHT;
/*     */             }
/*     */           });
/* 377 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)ids.get(bestID)).intValue());
/*     */       
/* 379 */       buttonY += ButtonFlag_Stats.getButtonHeight() + CFG.PADDING;
/* 380 */       buttonX = paddingLeft;
/*     */       
/* 382 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 383 */             .get("PlayingTime") + ": ", "" + 
/* 384 */             Game_Calendar.getNumOfDays_ByTurnsPlayed(((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).tr), Images.time, paddingLeft2, buttonY, menuWidth - paddingLeft2 * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, maxIconW)
/*     */           {
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 389 */               return Colors.HOVER_RIGHT;
/*     */             }
/*     */           });
/* 392 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 394 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 395 */             .get("NumberOfProvinces") + ": ", 
/* 396 */             CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).lp), Images.provinces, paddingLeft2, buttonY, menuWidth - paddingLeft2 * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, maxIconW)
/*     */           {
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 401 */               return Colors.HOVER_RIGHT;
/*     */             }
/*     */           });
/* 404 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 406 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 407 */             .get("MonthlyIncome") + ": ", 
/* 408 */             CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).li), Images.gold, paddingLeft2, buttonY, menuWidth - paddingLeft2 * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, maxIconW)
/*     */           {
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 413 */               return Colors.HOVER_RIGHT;
/*     */             }
/*     */           });
/* 416 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 418 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 419 */             .get("ReinforceArmyCost") + ": ", 
/* 420 */             CFG.getNumberWithSpaces("" + (int)(((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).rf / 100.0F)), Game_Calendar.IMG_MANPOWER_UP, paddingLeft2, buttonY, menuWidth - paddingLeft2 * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, maxIconW)
/*     */           {
/*     */             
/*     */             public Color getColorBonus()
/*     */             {
/* 425 */               return Colors.HOVER_RIGHT;
/*     */             }
/*     */           });
/* 428 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/* 430 */       buttonX = paddingLeft2;
/*     */       
/* 432 */       menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).nw), Images.war, buttonX, buttonY, statsRightW, statsRightH)
/*     */           {
/*     */             public void buildElementHover() {
/* 435 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 436 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 438 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Wars") + ": ", getText(), this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 439 */               nElements.add(new MenuElement_HoverElement(nData));
/* 440 */               nData.clear();
/*     */               
/* 442 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 445 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 447 */       menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).cp), Images.provinces, buttonX, buttonY, statsRightW, statsRightH)
/*     */           {
/*     */             public void buildElementHover() {
/* 450 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 451 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 453 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConqueredProvinces") + ": ", getText(), this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 454 */               nElements.add(new MenuElement_HoverElement(nData));
/* 455 */               nData.clear();
/*     */               
/* 457 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 460 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 462 */       menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).rr), Game_Calendar.IMG_MANPOWER, buttonX, buttonY, statsRightW, statsRightH)
/*     */           {
/*     */             public void buildElementHover() {
/* 465 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 466 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 468 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitedArmy") + ", " + Game.lang.get("Regiments") + ": ", getText(), this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 469 */               nElements.add(new MenuElement_HoverElement(nData));
/* 470 */               nData.clear();
/*     */               
/* 472 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 475 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 477 */       menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).rg), Images.general, buttonX, buttonY, statsRightW, statsRightH)
/*     */           {
/*     */             public void buildElementHover() {
/* 480 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 481 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 483 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Generals") + ": ", getText(), this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 484 */               nElements.add(new MenuElement_HoverElement(nData));
/* 485 */               nData.clear();
/*     */               
/* 487 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 490 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 492 */       menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).ra), Images.council, buttonX, buttonY, statsRightW, statsRightH)
/*     */           {
/*     */             public void buildElementHover() {
/* 495 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 496 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 498 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Advisors") + ": ", getText(), this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 499 */               nElements.add(new MenuElement_HoverElement(nData));
/* 500 */               nData.clear();
/*     */               
/* 502 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 505 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 507 */       menuElements.add(new TextIcon2("" + CFG.getNumberWithSpaces("" + ((Stats)statsData.get(((Integer)ids.get(bestID)).intValue())).bc), Images.buildings, buttonX, buttonY, statsRightW, statsRightH)
/*     */           {
/*     */             public void buildElementHover() {
/* 510 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 511 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 513 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingsConstructed") + ": ", getText(), this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 514 */               nElements.add(new MenuElement_HoverElement(nData));
/* 515 */               nData.clear();
/*     */               
/* 517 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/*     */       
/* 521 */       buttonX = paddingLeft2;
/* 522 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 544 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, startY, menuWidth - paddingLeft * 2, buttonY - startY));
/*     */       
/* 546 */       buttonX = paddingLeft;
/* 547 */       buttonY += CFG.PADDING;
/*     */       
/* 549 */       ids.remove(bestID);
/* 550 */       names.remove(bestID);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 562 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 563 */           .get("Close"), "", Images.x, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT3, maxIconW)
/*     */         {
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 570 */             MainMenu_Stats.disposeFlags();
/* 571 */             Game.menuManager.setViewID(View.MAINMENU);
/*     */           }
/*     */         });
/* 574 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 591 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 593 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 595 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("HallofFame"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 598 */             return MainMenu_Stats.lTime2;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, true, false);
/*     */     
/* 602 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void beginClip(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive) {
/*     */     try {
/* 608 */       if (MainMenu.bgAlpha < 1.0F) {
/* 609 */         oSB.setColor(0.0F, 0.0F, 0.0F, 1.0F);
/* 610 */         Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */         
/* 612 */         MainMenu.bgAlpha = Math.min(1.0F, (float)(CFG.currentTimeMillis - MainMenu.bgTIME) / GameValues.text.MAIN_MENU_BG_ANIMATION_TIME);
/*     */       } 
/*     */       
/* 615 */       oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F * MainMenu.bgAlpha));
/* 616 */       InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/* 617 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, MainMenu.bgAlpha));
/*     */       
/* 619 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/* 621 */       InitGame.background.getTexture().bind(1);
/* 622 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 624 */       ImageManager.getImage(Images.gradientHorizontal2).draw(oSB, (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/* 626 */       oSB.flush();
/* 627 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 629 */       oSB.setColor(MainMenu.sparksColors);
/* 630 */       MenuManager.sparksAnimation.draw2(oSB, iTranslateX, CFG.GAME_HEIGHT - Images.sparkHeight + iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight);
/* 631 */       oSB.setColor(Color.WHITE);
/*     */ 
/*     */       
/* 634 */       if (((CFG.isDesktop() && GameValues.text.MAIN_MENU_BG_ENABLE_AUTO_BG_CHANGE) || (!CFG.isDesktop() && GameValues.text.MAIN_MENU_BG_ENABLE_AUTO_BG_CHANGE_MOBILE)) && 
/* 635 */         CFG.currentTimeMillis > MainMenu.bgTIME_CHANGE + GameValues.text.MAIN_MENU_BG_CHANGE_BG_EVERY_X_MS) {
/* 636 */         MainMenu.bgTIME_CHANGE = CFG.currentTimeMillis;
/*     */         
/* 638 */         Game.addSimpleTask(new Game.SimpleTask("loadBackground")
/*     */             {
/*     */               public void update() {
/* 641 */                 InitGame.loadBackground();
/*     */                 
/* 643 */                 MainMenu.bgTIME = System.currentTimeMillis();
/* 644 */                 MainMenu.bgTIME_CHANGE = System.currentTimeMillis();
/* 645 */                 MainMenu.bgAlpha = 0.0F;
/*     */               }
/*     */             });
/*     */       }
/*     */     
/* 650 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 654 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 655 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 656 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 658 */     super.beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 663 */     super.setVisible(visible);
/* 664 */     lTime = CFG.currentTimeMillis;
/* 665 */     lTime2 = lTime;
/*     */     
/* 667 */     if (!visible) {
/* 668 */       disposeFlags();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 674 */     super.onHovered();
/* 675 */     Game.menuManager.setOrderOfMenu_MainMenu_Stats();
/*     */   }
/*     */   
/*     */   public final void loadFlags() {
/* 679 */     disposeFlags();
/*     */     
/* 681 */     for (int i = 0; i < statsData.size(); i++) {
/*     */       try {
/*     */         try {
/*     */           try {
/* 685 */             lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + ((Stats)statsData.get(i)).tg + ".png")), Texture.TextureFilter.Nearest));
/* 686 */           } catch (GdxRuntimeException e) {
/* 687 */             lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(((Stats)statsData.get(i)).tg) + ".png")), Texture.TextureFilter.Nearest));
/*     */           } 
/* 689 */         } catch (GdxRuntimeException ex) {
/*     */           try {
/* 691 */             lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + ((Stats)statsData.get(i)).tg + ".png")), Texture.TextureFilter.Nearest));
/* 692 */           } catch (GdxRuntimeException e) {
/* 693 */             lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(((Stats)statsData.get(i)).tg) + ".png")), Texture.TextureFilter.Nearest));
/*     */           } 
/*     */         } 
/* 696 */       } catch (GdxRuntimeException e) {
/* 697 */         lFlags.add(new Image(new Texture(FileManager.loadFile("gfx/flags/ran.png")), Texture.TextureFilter.Nearest));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void disposeFlags() {
/* 703 */     for (int i = 0; i < lFlags.size(); i++) {
/* 704 */       ((Image)lFlags.get(i)).getTexture().dispose();
/*     */     }
/*     */     
/* 707 */     lFlags.clear();
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHover(int id) {
/* 711 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 712 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 714 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title_Stats(id, Game.lang.get("Games") + ": " + ((Stats)statsData.get(id)).ga));
/* 715 */     nElements.add(new MenuElement_HoverElement(nData));
/* 716 */     nData.clear();
/*     */ 
/*     */     
/* 719 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\MainMenu_Stats.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */