/*     */ package aoc.kingdoms.lukasz.menus;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadSaveFlow;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2Sparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2Sparks_Hovered;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2_IMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMainTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_LoadGame_MainMenu;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_MainMenuIcon;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menus.Multi.MultiGames;
/*     */ import aoc.kingdoms.lukasz.menus.Settings.Settings_Menu;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MainMenu
/*     */   extends Menu
/*     */ {
/*  59 */   public static Color sparksColors = new Color(1.0F, 1.0F, 1.0F, 0.25F);
/*     */   
/*  61 */   private int iXPos = 0;
/*  62 */   private int iYPos = 0;
/*  63 */   private int iWidth = 480;
/*  64 */   private int iHeight = 480;
/*     */   
/*     */   public static boolean canContinue = false;
/*     */   
/*  68 */   public static Image flag = null;
/*     */   
/*  70 */   public static SaveGameManager.SaveDetails savedGame = null;
/*  71 */   public static String savedGameKey = null;
/*     */   
/*  73 */   public static float bgAlpha = 0.0F;
/*     */   public static long bgTIME;
/*     */   public static long bgTIME_CHANGE;
/*     */   
/*     */   public MainMenu() {
/*  78 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  80 */     int paddingTopBot = CFG.PADDING * 2 + CFG.PADDING / 2;
/*  81 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2 + CFG.PADDING / 2;
/*     */     
/*  83 */     this.iXPos = (int)(CFG.GAME_WIDTH / 10.0F * CFG.GUI_SCALE);
/*  84 */     this.iWidth = (int)Math.max(CFG.LEFT_MENU_WIDTH, Math.min(this.iWidth, CFG.GAME_WIDTH / 4) * CFG.GUI_SCALE);
/*  85 */     this.iHeight = paddingTopBot * 2 + paddingTopBot / 2 + (CFG.BUTTON_HEIGHT + CFG.PADDING * 2) * 6;
/*     */     
/*  87 */     this.iYPos = (int)(0.5F * (CFG.GAME_HEIGHT - this.iHeight - ImageManager.getImage(Images.mainTitle).getHeight()));
/*     */     
/*  89 */     if (this.iXPos + this.iWidth > CFG.GAME_WIDTH) {
/*  90 */       this.iXPos = CFG.PADDING * 2;
/*     */     }
/*     */     
/*  93 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), GameValues.text.VERSION);
/*  94 */     Game.versionWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  96 */     menuElements.add(new ButtonMainTitle("", 0, -1, this.iXPos, this.iYPos, this.iWidth, true)
/*     */         {
/*     */           public void actionElement() {
/*  99 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + MainMenu.this.getMenuPosX(), getPosY() + getHeight() / 2 + MainMenu.this.getMenuPosY(), getWidth(), getHeight())
/*     */                 {
/*     */                   public Color getColor() {
/* 102 */                     return DiplomacyManager.COLOR_WAR;
/*     */                   }
/*     */                 });
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElementPPM() {
/* 109 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + MainMenu.this.getMenuPosX(), getPosY() + getHeight() / 2 + MainMenu.this.getMenuPosY(), getWidth(), getHeight())
/*     */                 {
/*     */                   public Color getColor() {
/* 112 */                     return DiplomacyManager.COLOR_ALLIANCE;
/*     */                   }
/*     */                 });
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 119 */             this.menuElementHover = MainMenu.getHoverAbout();
/*     */           }
/*     */         });
/*     */     
/* 123 */     int buttonY = this.iYPos + ImageManager.getImage(Images.mainTitle).getHeight() + paddingTopBot;
/*     */     
/*     */     try {
/* 126 */       if (canContinue) {
/* 127 */         menuElements.add(new Button_LoadGame_MainMenu(Game.lang.get("Continue") + ": " + Game.getCiv(Game.player.iCivID).getCivName(), "" + Game_Calendar.currentDay + " " + 
/* 128 */               Game_Calendar.getMonthName(Game_Calendar.currentMonth) + " " + Game.gameAges.getYear(Game_Calendar.currentYear), this.iXPos + paddingLeft, buttonY, this.iWidth - paddingLeft * 2)
/*     */             {
/*     */               
/*     */               public void actionElement()
/*     */               {
/* 133 */                 Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/*     */                 
/* 135 */                 Game.menuManager.setOrderOfMenu_InGame();
/*     */                 
/* 137 */                 if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DEFAULT) {
/* 138 */                   Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */                 }
/*     */                 
/* 141 */                 ProvinceDraw.updateDrawExtraDetails();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 146 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 147 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 149 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Continue"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 150 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 151 */                 nData.clear();
/*     */                 
/* 153 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.getCiv(Game.player.iCivID).getCivName(), "", Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 154 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 155 */                 nData.clear();
/*     */                 
/* 157 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 158 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 159 */                 nData.clear();
/*     */                 
/* 161 */                 nData.add(new MenuElement_HoverElement_Type_Text(this.sText2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 162 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 163 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 164 */                 nData.clear();
/*     */                 
/* 166 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */ 
/*     */               
/*     */               protected void drawImage(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */                 try {
/* 172 */                   if (Game.getCiv(Game.player.iCivID).getFlag() != null) {
/* 173 */                     oSB.setShader(Renderer.shaderAlpha);
/*     */                     
/*     */                     try {
/* 176 */                       Game.getCiv(Game.player.iCivID).getFlag().getTexture().bind(1);
/* 177 */                       Gdx.gl.glActiveTexture(33984);
/*     */                       
/* 179 */                       ImageManager.getImage(Images.flagMaskDefault).draw(oSB, 
/* 180 */                           getPosX() + getPaddingIMG() + iTranslateX + (ImageManager.getImage(Images.flagOverDefault).getWidth() - ImageManager.getImage(Images.flagMaskDefault).getWidth()) / 2, 
/* 181 */                           getPosY() + getPaddingIMG() + iTranslateY + (ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.flagMaskDefault).getHeight()) / 2, 
/* 182 */                           ImageManager.getImage(Images.flagMaskDefault).getWidth(), ImageManager.getImage(Images.flagMaskDefault).getHeight());
/* 183 */                     } catch (Exception ex) {
/* 184 */                       CFG.exceptionStack(ex);
/*     */                     } 
/*     */                     
/* 187 */                     oSB.flush();
/* 188 */                     oSB.setShader(Renderer.shaderDefault);
/*     */                     
/* 190 */                     ImageManager.getImage(Images.flagOverDefault).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */                   } 
/* 192 */                 } catch (Exception ex) {
/* 193 */                   CFG.exceptionStack(ex);
/*     */                 } 
/*     */               }
/*     */             });
/* 197 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       } else {
/*     */         
/* 200 */         menuElements.add(new ButtonGame2(Game.lang.get("Continue"), 1, -1, this.iXPos + paddingLeft, buttonY, this.iWidth - paddingLeft * 2, false) {  });
/* 201 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 261 */     catch (Exception ex) {
/* 262 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 265 */     menuElements.add(new ButtonGame2Sparks_Hovered(Game.lang.get("NewGame"), 1, -1, this.iXPos + paddingLeft, buttonY, (this.iWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 273 */             Game.menuManager.setViewID(View.SCENARIOS);
/* 274 */             Game.menuManager.setOrderOfMenu_Scenarios();
/*     */           }
/*     */         });
/*     */     
/* 278 */     menuElements.add(new ButtonGame2Sparks_Hovered(Game.lang.get("Campaign"), 1, -1, this.iXPos + paddingLeft + (this.iWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (this.iWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 281 */             Game.menuManager.setViewID(View.SCENARIOS_CAMPAIGN);
/* 282 */             Game.menuManager.setOrderOfMenu_Scenarios();
/*     */           }
/*     */         });
/* 285 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 287 */     menuElements.add(new ButtonGame2Sparks(Game.lang.get("LoadGame"), 1, -1, this.iXPos + paddingLeft, buttonY, this.iWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 290 */             LoadSaveFlow.clear();
/* 291 */             Game.menuManager.setViewID(View.LOAD_GAMES_LIST);
/*     */           }
/*     */         });
/* 294 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 296 */     int statsW = CFG.BUTTON_WIDTH;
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
/* 301 */     menuElements.add(new ButtonGame2Sparks(Game.lang.get("Multiplayer"), 1, -1, this.iXPos + paddingLeft, buttonY, this.iWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 304 */             MainMenu.actionMultiplayer();
/*     */           }
/*     */         });
/*     */     
/* 308 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2 + paddingTopBot / 2;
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
/* 320 */     menuElements.add(new ButtonGame2(Game.lang.get("Editor"), 1, -1, this.iXPos + paddingLeft, buttonY, (this.iWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 323 */             ProvinceBorderManager.clearProvinceBorder();
/* 324 */             Game.menuManager.setViewID(View.EDITOR);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 329 */             if (SteamManager.modsFolders.size() > 0 || SteamManager.itemsInstalledSize > 0) {
/* 330 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 331 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 333 */               if (SteamManager.modsFolders.size() > 0) {
/* 334 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InstalledMods") + ": ", "" + SteamManager.modsFolders.size(), Images.technology2, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 335 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 336 */                 nData.clear();
/*     */               } 
/*     */               
/* 339 */               if (SteamManager.itemsInstalledSize > 0) {
/* 340 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Steam, " + Game.lang.get("InstalledMods") + ": ", "" + SteamManager.itemsInstalledSize, Images.technology2, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 341 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 342 */                 nData.clear();
/*     */               } 
/*     */               
/* 345 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             } else {
/*     */               
/* 348 */               this.menuElementHover = null;
/*     */             } 
/*     */           }
/*     */         });
/*     */     
/* 353 */     menuElements.add(new ButtonGame2(Game.lang.get("Settings"), 1, -1, this.iXPos + paddingLeft + (this.iWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (this.iWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 356 */             Settings_Menu.goBackToMenu = View.MAINMENU;
/* 357 */             Game.menuManager.setViewID(View.SETTINGS);
/*     */           }
/*     */         });
/* 360 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 362 */     menuElements.add(new ButtonGame2(Game.lang.get("ExitGame"), 1, -1, this.iXPos + paddingLeft, buttonY, this.iWidth - paddingLeft * 2 - CFG.PADDING - statsW, true)
/*     */         {
/*     */           public void actionElement() {
/* 365 */             Dialog.setDialogType(Dialog.DialogType.EXIT_GAME);
/*     */           }
/*     */         });
/*     */     
/* 369 */     menuElements.add(new ButtonGame2_IMG(null, 1, -1, this.iXPos + paddingLeft + this.iWidth - paddingLeft * 2 - statsW, buttonY, statsW, true, Images.development)
/*     */         {
/*     */           public void actionElement() {
/* 372 */             Game.menuManager.setViewID(View.MAINMENU_STATS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 377 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 378 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 380 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Civilizations") + ": ", Game.lang.get("HallofFame"), Images.development, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 381 */             nElements.add(new MenuElement_HoverElement(nData));
/* 382 */             nData.clear();
/*     */             
/* 384 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 387 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 389 */     menuElements.add(new Text_Static(GameValues.text.VERSION, CFG.FONT_REGULAR_SMALL, -1, CFG.GAME_WIDTH - CFG.BUTTON_HEIGHT3, 0, CFG.BUTTON_HEIGHT3, CFG.BUTTON_HEIGHT3)
/*     */         {
/*     */           public void actionElement() {
/* 392 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + MainMenu.this.getMenuPosX(), getPosY() + getHeight() / 2 + MainMenu.this.getMenuPosY(), getWidth(), getHeight())
/*     */                 {
/*     */                   public Color getColor() {
/* 395 */                     return DiplomacyManager.COLOR_WAR;
/*     */                   }
/*     */                 });
/*     */             
/* 399 */             Game.addSimpleTask(new Game.SimpleTask("loadBackground")
/*     */                 {
/*     */                   public void update() {
/* 402 */                     InitGame.loadBackground();
/*     */                     
/* 404 */                     MainMenu.bgTIME = System.currentTimeMillis();
/* 405 */                     MainMenu.bgTIME_CHANGE = System.currentTimeMillis();
/* 406 */                     MainMenu.bgAlpha = 0.0F;
/*     */                   }
/*     */                 });
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 413 */     int buttonsY = CFG.GAME_HEIGHT - CFG.BUTTON_HEIGHT * 4;
/*     */     
/* 415 */     menuElements.add(new Button_MainMenuIcon(Images.yt, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, buttonsY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/* 418 */             Dialog.GO_TO_LINK = "https://www.youtube.com/channel/UCppKzood12fbJhZClXfukFw";
/* 419 */             Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 424 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 425 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 427 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("YouTube: ", "Age of History 3", Images.yt, CFG.FONT_BOLD, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 428 */             nElements.add(new MenuElement_HoverElement(nData));
/* 429 */             nData.clear();
/*     */             
/* 431 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 434 */     buttonsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 436 */     menuElements.add(new Button_MainMenuIcon(Images.android, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, buttonsY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/* 439 */             Dialog.GO_TO_LINK = "https://play.google.com/store/apps/details?id=age.of.history3.lukasz.jakowski";
/* 440 */             Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 445 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 446 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 448 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Android: ", "Age of History 3", Images.android, CFG.FONT_BOLD, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 449 */             nElements.add(new MenuElement_HoverElement(nData));
/* 450 */             nData.clear();
/*     */             
/* 452 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 455 */     buttonsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 457 */     menuElements.add(new Button_MainMenuIcon(Images.app, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, buttonsY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/* 460 */             Dialog.GO_TO_LINK = "https://apps.apple.com/app/age-of-history-3/id6686394372";
/* 461 */             Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 466 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 467 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 469 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("iOS: ", "Age of History 3", Images.app, CFG.FONT_BOLD, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 470 */             nElements.add(new MenuElement_HoverElement(nData));
/* 471 */             nData.clear();
/*     */             
/* 473 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 476 */     buttonsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 478 */     menuElements.add(new Button_MainMenuIcon(Images.pc, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH, buttonsY, CFG.BUTTON_WIDTH, CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void actionElement() {
/* 481 */             Dialog.GO_TO_LINK = "https://store.steampowered.com/app/2772750/Age_of_History_3/";
/* 482 */             Dialog.setDialogType(Dialog.DialogType.GO_TO_LINK);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 487 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 488 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 490 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Steam: ", "Age of History 3", Images.pc, CFG.FONT_BOLD, CFG.FONT_REGULAR, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 491 */             nElements.add(new MenuElement_HoverElement(nData));
/* 492 */             nData.clear();
/*     */             
/* 494 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 497 */     buttonsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     
/* 499 */     menuElements.add(new Text_Static("Lukasz Jakowski", CFG.PADDING * 3, CFG.GAME_HEIGHT - CFG.TEXT_HEIGHT - CFG.PADDING * 3, CFG.FONT_REGULAR_SMALL)
/*     */         {
/*     */           public void actionElement() {
/* 502 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + MainMenu.this.getMenuPosX(), getPosY() + getHeight() / 2 + MainMenu.this.getMenuPosY(), getWidth(), getHeight())
/*     */                 {
/*     */                   public Color getColor() {
/* 505 */                     return DiplomacyManager.COLOR_WAR;
/*     */                   }
/*     */                 });
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 512 */             this.menuElementHover = MainMenu.getHoverAbout();
/*     */           }
/*     */ 
/*     */           
/*     */           protected Color getColor(boolean isActive) {
/* 517 */             if (getIsHovered() || isActive) {
/* 518 */               return Colors.HOVER_LEFT;
/*     */             }
/*     */             
/* 521 */             return Colors.HOVER_RIGHT3;
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 526 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */     
/* 528 */     bgTIME = System.currentTimeMillis();
/* 529 */     bgTIME_CHANGE = System.currentTimeMillis();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 536 */     if (bgAlpha < 1.0F) {
/* 537 */       oSB.setColor(0.0F, 0.0F, 0.0F, 1.0F);
/* 538 */       Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/* 540 */       bgAlpha = Math.min(1.0F, (float)(CFG.currentTimeMillis - bgTIME) / GameValues.text.MAIN_MENU_BG_ANIMATION_TIME);
/*     */     } 
/*     */     
/* 543 */     oSB.setColor(new Color(0.050980393F, 0.08627451F, 0.13333334F, 1.0F * bgAlpha));
/* 544 */     InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/* 545 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, bgAlpha));
/*     */     
/* 547 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 549 */     InitGame.background.getTexture().bind(1);
/* 550 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 552 */     ImageManager.getImage(Images.gradientHorizontal2).draw(oSB, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */     
/* 554 */     oSB.flush();
/* 555 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 557 */     oSB.setColor(sparksColors);
/* 558 */     MenuManager.sparksAnimation.draw2(oSB, iTranslateX, CFG.GAME_HEIGHT - Images.sparkHeight + iTranslateY, CFG.GAME_WIDTH, Images.sparkHeight);
/* 559 */     oSB.setColor(Color.WHITE);
/*     */     
/* 561 */     Renderer.drawBoxCorner(oSB, iTranslateX + this.iXPos, iTranslateY + this.iYPos, this.iWidth, this.iHeight + ImageManager.getImage(Images.mainTitle).getHeight());
/* 562 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, this.iXPos + iTranslateX, this.iYPos + ImageManager.getImage(Images.mainTitle).getHeight() + iTranslateY, this.iWidth, this.iHeight, true);
/*     */     
/* 564 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.3F));
/* 565 */     Images.gradientXY.draw(oSB, this.iXPos + iTranslateX, this.iYPos + ImageManager.getImage(Images.mainTitle).getHeight() + iTranslateY, this.iWidth, this.iHeight, false, true);
/*     */     
/* 567 */     oSB.setColor(Color.WHITE);
/*     */     
/* 569 */     if (((CFG.isDesktop() && GameValues.text.MAIN_MENU_BG_ENABLE_AUTO_BG_CHANGE) || (!CFG.isDesktop() && GameValues.text.MAIN_MENU_BG_ENABLE_AUTO_BG_CHANGE_MOBILE)) && 
/* 570 */       CFG.currentTimeMillis > bgTIME_CHANGE + GameValues.text.MAIN_MENU_BG_CHANGE_BG_EVERY_X_MS) {
/* 571 */       bgTIME_CHANGE = CFG.currentTimeMillis;
/*     */       
/* 573 */       Game.addSimpleTask(new Game.SimpleTask("loadBackground")
/*     */           {
/*     */             public void update() {
/* 576 */               InitGame.loadBackground();
/*     */               
/* 578 */               MainMenu.bgTIME = System.currentTimeMillis();
/* 579 */               MainMenu.bgTIME_CHANGE = System.currentTimeMillis();
/* 580 */               MainMenu.bgAlpha = 0.0F;
/*     */             }
/*     */           });
/*     */     } 
/*     */ 
/*     */     
/* 586 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public static void loadFlag(String sCivTag) {
/* 590 */     disposeData();
/*     */     
/* 592 */     if (FileManager.loadFile("gfx/flagsXH/" + sCivTag + ".png").exists()) {
/* 593 */       flag = new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + sCivTag + ".png")), Texture.TextureFilter.Linear);
/*     */     }
/* 595 */     else if (FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png").exists()) {
/* 596 */       flag = new Image(new Texture(FileManager.loadFile("gfx/flagsXH/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png")), Texture.TextureFilter.Linear);
/*     */     }
/* 598 */     else if (FileManager.loadFile("gfx/flagsH/" + sCivTag + ".png").exists()) {
/* 599 */       flag = new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + sCivTag + ".png")), Texture.TextureFilter.Linear);
/*     */     }
/* 601 */     else if (FileManager.loadFile("gfx/flagsH/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png").exists()) {
/* 602 */       flag = new Image(new Texture(FileManager.loadFile("gfx/flagsH/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png")), Texture.TextureFilter.Linear);
/*     */     }
/* 604 */     else if (FileManager.loadFile("gfx/flags/" + sCivTag + ".png").exists()) {
/* 605 */       flag = new Image(new Texture(FileManager.loadFile("gfx/flags/" + sCivTag + ".png")), Texture.TextureFilter.Nearest);
/*     */     }
/* 607 */     else if (FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png").exists()) {
/* 608 */       flag = new Image(new Texture(FileManager.loadFile("gfx/flags/" + Game.ideologiesManager.getRealTag(sCivTag) + ".png")), Texture.TextureFilter.Nearest);
/*     */     } else {
/*     */       
/* 611 */       flag = new Image(new Texture(FileManager.loadFile("gfx/flagsXH/ran.png")), Texture.TextureFilter.Nearest);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 617 */     disposeData();
/*     */   }
/*     */   
/*     */   public static void disposeData() {
/* 621 */     if (flag != null) {
/* 622 */       flag.getTexture().dispose();
/* 623 */       flag = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverAbout_Short() {
/* 628 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 629 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 631 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center("Programmer and Designer", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 632 */     nElements.add(new MenuElement_HoverElement(nData));
/* 633 */     nData.clear();
/*     */     
/* 635 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Lukasz Jakowski", "", Images.world, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 636 */     nElements.add(new MenuElement_HoverElement(nData));
/* 637 */     nData.clear();
/*     */     
/* 639 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("One Man Army!", "", Game_Calendar.IMG_MANPOWER, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 640 */     nElements.add(new MenuElement_HoverElement(nData));
/* 641 */     nData.clear();
/*     */     
/* 643 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverAbout() {
/* 647 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 648 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 650 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center("Programmer and Designer", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 651 */     nElements.add(new MenuElement_HoverElement(nData));
/* 652 */     nData.clear();
/*     */     
/* 654 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Lukasz Jakowski", "", Images.world, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 655 */     nElements.add(new MenuElement_HoverElement(nData));
/* 656 */     nData.clear();
/*     */     
/* 658 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("One Man Army!", "", Game_Calendar.IMG_MANPOWER, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 659 */     nElements.add(new MenuElement_HoverElement(nData));
/* 660 */     nData.clear();
/*     */     
/* 662 */     boolean lineAdded = false;
/*     */     
/* 664 */     if (GameValues.text.MAIN_MENU_LOGO_HOVER_TEXT != null) {
/* 665 */       for (int i = 0; i < GameValues.text.MAIN_MENU_LOGO_HOVER_TEXT.length; i++) {
/* 666 */         if (GameValues.text.MAIN_MENU_LOGO_HOVER_TEXT[i] != null && 
/* 667 */           !lineAdded) {
/* 668 */           lineAdded = true;
/*     */           
/* 670 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 671 */           nElements.add(new MenuElement_HoverElement(nData));
/* 672 */           nData.clear();
/*     */         } 
/*     */ 
/*     */         
/* 676 */         nData.add(new MenuElement_HoverElement_Type_Text_Desc(GameValues.text.MAIN_MENU_LOGO_HOVER_TEXT[i], CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 677 */         nElements.add(new MenuElement_HoverElement(nData));
/* 678 */         nData.clear();
/*     */       } 
/*     */     }
/*     */     
/* 682 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static void actionMultiplayer() {
/* 686 */     LoadSaveFlow.clear();
/*     */     
/* 688 */     SteamMultiManager.updatePlayerID();
/*     */     
/* 690 */     SteamMultiManager.steamMatchmaking.requestLobbyList();
/*     */     
/* 692 */     MultiGames.sSearch = "";
/*     */     
/* 694 */     Game.menuManager.setViewID(View.MULTIPLAYER);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\MainMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
