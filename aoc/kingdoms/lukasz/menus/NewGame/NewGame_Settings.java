/*     */ package aoc.kingdoms.lukasz.menus.NewGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class NewGame_Settings
/*     */   extends Menu
/*     */ {
/*     */   public NewGame_Settings() {
/*  36 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  38 */     int paddingLeft = CFG.PADDING * 2;
/*  39 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  41 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 4 / 5;
/*  42 */     int menuX = CFG.PADDING * 2;
/*  43 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 3 + titleHeight;
/*     */     
/*  45 */     int buttonYPadding = CFG.PADDING + CFG.PADDING / 2;
/*  46 */     int buttonY = buttonYPadding;
/*     */     
/*  48 */     menuElements.add(new ButtonGame2(Game.lang.get("Fogofwar"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void buildElementHover() {
/*  51 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  52 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  54 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Fogofwar") + ": ", Game.FOG_OF_WAR ? Game.lang.get("On") : Game.lang.get("Off"), Images.settings, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  55 */             nElements.add(new MenuElement_HoverElement(nData));
/*  56 */             nData.clear();
/*     */             
/*  58 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  63 */             Game.FOG_OF_WAR = !Game.FOG_OF_WAR;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/*  68 */             return Game.FOG_OF_WAR;
/*     */           }
/*     */         });
/*  71 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/*  74 */     menuElements.add(new ButtonGame2(Game.lang.get("Difficulty") + ": " + Game.lang.get(GameValues.difficulty.NAME[Game.difficultyID]), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT3) {
/*  75 */           int id = 0;
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  79 */             this.menuElementHover = NewGame_Settings.getHover_Difficulty(Game.difficultyID);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/*  84 */             if (this.id != Game.difficultyID) {
/*  85 */               this.id = Game.difficultyID;
/*  86 */               setText(Game.lang.get("Difficulty") + ": " + Game.lang.get(GameValues.difficulty.NAME[Game.difficultyID]));
/*     */             } 
/*     */             
/*  89 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/*  92 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  94 */     menuElements.add(new ButtonGame2("<<", 1, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public void buildElementHover() {
/*  97 */             this.menuElementHover = NewGame_Settings.getHover_Difficulty(Math.max(0, Game.difficultyID - 1));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 102 */             Game.difficultyID = Math.max(0, Game.difficultyID - 1);
/*     */           }
/*     */         });
/*     */     
/* 106 */     menuElements.add(new ButtonGame2(">>", 1, -1, paddingLeft + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public void buildElementHover() {
/* 109 */             this.menuElementHover = NewGame_Settings.getHover_Difficulty(Math.min(GameValues.difficulty.NAME.length - 1, Game.difficultyID + 1));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 114 */             Game.difficultyID = Math.min(GameValues.difficulty.NAME.length - 1, Game.difficultyID + 1);
/*     */           }
/*     */         });
/* 117 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 119 */     menuElements.add(new ButtonGame2(Game.lang.get("Scenario") + ": " + Game.lang.get("Events"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void buildElementHover() {
/* 122 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 123 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 125 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Scenario") + ": " + Game.lang.get("Events") + ": ", Game.SCENARIO_EVENTS ? Game.lang.get("On") : Game.lang.get("Off"), Images.settings, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 126 */             nElements.add(new MenuElement_HoverElement(nData));
/* 127 */             nData.clear();
/*     */             
/* 129 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 134 */             Game.SCENARIO_EVENTS = !Game.SCENARIO_EVENTS;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 139 */             return Game.SCENARIO_EVENTS;
/*     */           }
/*     */         });
/* 142 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 144 */     menuElements.add(new ButtonGame2(Game.lang.get("CallAllies") + ": " + Game.lang.get(Game_Ages.getVassals()), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void buildElementHover() {
/* 147 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 148 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 150 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CallAllies") + ": " + Game.lang.get(Game_Ages.getVassals()) + ": ", Game.ENABLE_CALL_VASSALS ? Game.lang.get("On") : Game.lang.get("Off"), Images.vassal, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 151 */             nElements.add(new MenuElement_HoverElement(nData));
/* 152 */             nData.clear();
/*     */             
/* 154 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 159 */             Game.ENABLE_CALL_VASSALS = !Game.ENABLE_CALL_VASSALS;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 164 */             return Game.ENABLE_CALL_VASSALS;
/*     */           }
/*     */         });
/* 167 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 170 */     menuElements.add(new ButtonGame2(Game.lang.get("AIAggressiveness") + ": " + Game.aiAggressivnes, 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT3) {
/* 171 */           int id = 0;
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 175 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 176 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 178 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("AIAggressiveness"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 179 */             nElements.add(new MenuElement_HoverElement(nData));
/* 180 */             nData.clear();
/*     */             
/* 182 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Default") + ": ", "" + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHANCE + " + " + Game.lang.get("Extra") + " / " + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_RANDOM_MAX, Images.ai, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 183 */             nElements.add(new MenuElement_HoverElement(nData));
/* 184 */             nData.clear();
/*     */             
/* 186 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 187 */             nElements.add(new MenuElement_HoverElement(nData));
/* 188 */             nData.clear();
/*     */             
/* 190 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AIAggressiveness") + ", " + Game.lang.get("Extra") + ": ", "" + Game.aiAggressivnes, Images.ai, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 191 */             nElements.add(new MenuElement_HoverElement(nData));
/* 192 */             nData.clear();
/*     */             
/* 194 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public String getTextToDraw() {
/* 199 */             if (this.id != Game.aiAggressivnes) {
/* 200 */               this.id = Game.aiAggressivnes;
/* 201 */               setText(Game.lang.get("AIAggressiveness") + ": " + Game.aiAggressivnes);
/*     */             } 
/*     */             
/* 204 */             return super.getTextToDraw();
/*     */           }
/*     */         });
/* 207 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 209 */     menuElements.add(new ButtonGame2("<<", 1, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public void buildElementHover() {
/* 212 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 213 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 215 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AIAggressiveness") + ", " + Game.lang.get("Extra") + ": -" + GameValues.newGame.NEW_GAME_AI_AGGRESSIVENESS_PER_CLICK, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 216 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.ai, CFG.PADDING, 0));
/* 217 */             nElements.add(new MenuElement_HoverElement(nData));
/* 218 */             nData.clear();
/*     */             
/* 220 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("CTRL: ", "-" + (GameValues.newGame.NEW_GAME_AI_AGGRESSIVENESS_PER_CLICK * 10), Images.ai, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 221 */             nElements.add(new MenuElement_HoverElement(nData));
/* 222 */             nData.clear();
/*     */             
/* 224 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 225 */             nElements.add(new MenuElement_HoverElement(nData));
/* 226 */             nData.clear();
/*     */             
/* 228 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Default") + ": ", "" + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHANCE + " + " + Game.lang.get("Extra") + " / " + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_RANDOM_MAX, Images.ai, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 229 */             nElements.add(new MenuElement_HoverElement(nData));
/* 230 */             nData.clear();
/*     */             
/* 232 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 237 */             if (AA_KeyManager.CTRL_HOLD) {
/* 238 */               Game.aiAggressivnes -= GameValues.newGame.NEW_GAME_AI_AGGRESSIVENESS_PER_CLICK * 10;
/*     */             } else {
/*     */               
/* 241 */               Game.aiAggressivnes -= GameValues.newGame.NEW_GAME_AI_AGGRESSIVENESS_PER_CLICK;
/*     */             } 
/*     */           }
/*     */         });
/* 245 */     menuElements.add(new ButtonGame2(">>", 1, -1, paddingLeft + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true, CFG.BUTTON_HEIGHT2)
/*     */         {
/*     */           public void buildElementHover() {
/* 248 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 249 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 251 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AIAggressiveness") + ", " + Game.lang.get("Extra") + ": +" + GameValues.newGame.NEW_GAME_AI_AGGRESSIVENESS_PER_CLICK, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 252 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.ai, CFG.PADDING, 0));
/* 253 */             nElements.add(new MenuElement_HoverElement(nData));
/* 254 */             nData.clear();
/*     */             
/* 256 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("CTRL: ", "+" + (GameValues.newGame.NEW_GAME_AI_AGGRESSIVENESS_PER_CLICK * 10), Images.ai, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 257 */             nElements.add(new MenuElement_HoverElement(nData));
/* 258 */             nData.clear();
/*     */             
/* 260 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 261 */             nElements.add(new MenuElement_HoverElement(nData));
/* 262 */             nData.clear();
/*     */             
/* 264 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Default") + ": ", "" + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHANCE + " + " + Game.lang.get("Extra") + " / " + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_RANDOM_MAX, Images.ai, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 265 */             nElements.add(new MenuElement_HoverElement(nData));
/* 266 */             nData.clear();
/*     */             
/* 268 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 273 */             if (AA_KeyManager.CTRL_HOLD) {
/* 274 */               Game.aiAggressivnes += GameValues.newGame.NEW_GAME_AI_AGGRESSIVENESS_PER_CLICK * 10;
/*     */             } else {
/*     */               
/* 277 */               Game.aiAggressivnes += GameValues.newGame.NEW_GAME_AI_AGGRESSIVENESS_PER_CLICK;
/*     */             } 
/*     */           }
/*     */         });
/* 281 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 283 */     menuElements.add(new ButtonGame2(Game.lang.get("SpectatorMode"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void buildElementHover() {
/* 286 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 287 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 289 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("SpectatorMode") + ": ", Game.SPECTATOR_MODE ? Game.lang.get("On") : Game.lang.get("Off"), Images.settings, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 290 */             nElements.add(new MenuElement_HoverElement(nData));
/* 291 */             nData.clear();
/*     */             
/* 293 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 298 */             Game.SPECTATOR_MODE = !Game.SPECTATOR_MODE;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 303 */             return Game.SPECTATOR_MODE;
/*     */           }
/*     */         });
/* 306 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 308 */     menuElements.add(new ButtonGame2(Game.lang.get("Sandbox"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void buildElementHover() {
/* 311 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 312 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 314 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Sandbox") + ": ", Game.SANDBOX ? Game.lang.get("On") : Game.lang.get("Off"), Images.sandbox, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 315 */             nElements.add(new MenuElement_HoverElement(nData));
/* 316 */             nData.clear();
/*     */             
/* 318 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 323 */             Game.SANDBOX = !Game.SANDBOX;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 328 */             return Game.SANDBOX;
/*     */           }
/*     */         });
/* 331 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 333 */     initMenu(new MenuTitle(Game.lang.get("Settings"), 1.0F, titleHeight, true, true), menuX, menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 338 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 339 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 340 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHover_Difficulty(int id) {
/* 344 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 345 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 347 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Difficulty") + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 348 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear("" + Game.lang.get(GameValues.difficulty.NAME[id]), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 349 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.world, CFG.PADDING, 0));
/* 350 */     nElements.add(new MenuElement_HoverElement(nData));
/* 351 */     nData.clear();
/*     */     
/* 353 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Player") + ": ", "" + Game.lang.get("Bonuses"), Images.population, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 354 */     nElements.add(new MenuElement_HoverElement(nData));
/* 355 */     nData.clear();
/*     */     
/* 357 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 358 */     nElements.add(new MenuElement_HoverElement(nData));
/* 359 */     nData.clear();
/*     */ 
/*     */ 
/*     */     
/* 363 */     float value = GameValues.difficulty.MONTHLY_INCOME[id];
/* 364 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 365 */     nElements.add(new MenuElement_HoverElement(nData));
/* 366 */     nData.clear();
/*     */     
/* 368 */     value = GameValues.difficulty.INCOME_PRODUCTION[id];
/* 369 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 370 */     nElements.add(new MenuElement_HoverElement(nData));
/* 371 */     nData.clear();
/*     */     
/* 373 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 374 */     nElements.add(new MenuElement_HoverElement(nData));
/* 375 */     nData.clear();
/*     */     
/* 377 */     value = GameValues.difficulty.LEGACY[id] * 100.0F;
/* 378 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Legacy") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100) + "%", Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 379 */     nElements.add(new MenuElement_HoverElement(nData));
/* 380 */     nData.clear();
/*     */     
/* 382 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 383 */     nElements.add(new MenuElement_HoverElement(nData));
/* 384 */     nData.clear();
/*     */     
/* 386 */     value = GameValues.difficulty.MANPOWER[id] * 100.0F;
/* 387 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Manpower") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 388 */     nElements.add(new MenuElement_HoverElement(nData));
/* 389 */     nData.clear();
/*     */     
/* 391 */     value = GameValues.difficulty.RECRUIT_ARMY_COST[id];
/* 392 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyRecruitmentCost") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 393 */     nElements.add(new MenuElement_HoverElement(nData));
/* 394 */     nData.clear();
/*     */     
/* 396 */     value = GameValues.difficulty.RECRUIT_ARMY_COST[id];
/* 397 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RecruitmentTime") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 398 */     nElements.add(new MenuElement_HoverElement(nData));
/* 399 */     nData.clear();
/*     */     
/* 401 */     value = GameValues.difficulty.REGIMENTS_LIMIT[id];
/* 402 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RegimentsLimit") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100), Images.regimentsLimit, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 403 */     nElements.add(new MenuElement_HoverElement(nData));
/* 404 */     nData.clear();
/*     */     
/* 406 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 407 */     nElements.add(new MenuElement_HoverElement(nData));
/* 408 */     nData.clear();
/*     */     
/* 410 */     value = GameValues.difficulty.CONSTRUCTION_COST[id] * 100.0F;
/* 411 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 412 */     nElements.add(new MenuElement_HoverElement(nData));
/* 413 */     nData.clear();
/*     */     
/* 415 */     value = GameValues.difficulty.CORE_COST[id];
/* 416 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CoreConstruction") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100) + "%", Images.core, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 417 */     nElements.add(new MenuElement_HoverElement(nData));
/* 418 */     nData.clear();
/*     */     
/* 420 */     value = GameValues.difficulty.RELIGION_COST[id];
/* 421 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ReligionConversionCost") + ": ", ((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 100) + "%", Images.religion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 422 */     nElements.add(new MenuElement_HoverElement(nData));
/* 423 */     nData.clear();
/*     */     
/* 425 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 426 */     nElements.add(new MenuElement_HoverElement(nData));
/* 427 */     nData.clear();
/*     */     
/* 429 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game_Ages.getVassals() + ": ", Game.lang.get("ProclaimIndependence"), GameValues.difficulty.CAN_VASSAL_PROCLAIM_INDEPENDENCE_AGAINST_PLAYER[id] ? Images.v : Images.x, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 430 */     nElements.add(new MenuElement_HoverElement(nData));
/* 431 */     nData.clear();
/*     */     
/* 433 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("FormACoalitionAgainst") + ": ", Game.lang.get("Player"), (id > GameValues.difficulty.NORMAL_ID) ? Images.v : Images.x, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 434 */     nElements.add(new MenuElement_HoverElement(nData));
/* 435 */     nData.clear();
/*     */ 
/*     */     
/* 438 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\NewGame\NewGame_Settings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */