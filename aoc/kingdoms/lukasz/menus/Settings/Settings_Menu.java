/*      */ package aoc.kingdoms.lukasz.menus.Settings;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvinceNames;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsDesktop;
/*      */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.setting.SettingsProvince;
/*      */ import aoc.kingdoms.lukasz.map.map.Ship.ShipManager;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Slider;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*      */ import aoc.kingdoms.lukasz.menus.Init_SelectLanguage;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Settings_Menu
/*      */   extends Menu
/*      */ {
/*   45 */   public static View goBackToMenu = View.MAINMENU;
/*      */   
/*   47 */   public static long provinceInView_Time = 0L;
/*   48 */   public static long drawProvinces_Time = 0L;
/*   49 */   public static long drawProvincesFBO_Time = 0L;
/*      */   
/*   51 */   public static long drawArmies_Time = 0L;
/*      */   
/*   53 */   public static long drawProvincesBorder_Time = 0L;
/*      */   
/*   55 */   public static long drawProvincesNames_Time = 0L;
/*   56 */   public static long drawCivsNames_Time = 0L;
/*      */   
/*   58 */   public static long drawCities_Time = 0L;
/*      */   
/*   60 */   public static long drawMoveUnits_Time = 0L;
/*      */   
/*   62 */   public static long drawClouds_Time = 0L;
/*   63 */   public static long drawShips_Time = 0L;
/*   64 */   public static long drawShips2_Time = 0L;
/*      */   
/*   66 */   public static long drawMapBorder_Time = 0L;
/*      */   
/*      */   public static boolean updateTimes = true;
/*   69 */   public static long lastUpdateTime = 0L;
/*      */   
/*   71 */   public int statTextW = 0;
/*   72 */   public int statTextPercW = 0;
/*   73 */   public int nanoW = 0;
/*      */   
/*      */   public Settings_Menu() {
/*   76 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   78 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*   79 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*      */     
/*   81 */     int menuWidth = ImageManager.getImage(Images.title600).getWidth();
/*      */     
/*   83 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*   84 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title600).getHeight();
/*      */     
/*   86 */     int buttonYPadding = CFG.PADDING;
/*      */     
/*   88 */     int buttonY = buttonYPadding * 2;
/*   89 */     int buttonX = paddingLeft;
/*      */ 
/*      */     
/*   92 */     menuElements.add(new ButtonGame2(Game.lang.get("Back"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT2)
/*      */         {
/*      */           public void actionElement() {
/*   95 */             Game.saveSettings();
/*      */             
/*   97 */             Renderer.drawArmyInProvince = true;
/*   98 */             Game.menuManager.setViewID(Settings_Menu.goBackToMenu);
/*      */           }
/*      */         });
/*  101 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*      */     
/*  103 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Graphics"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  104 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  106 */     if (CFG.isDesktop()) {
/*  107 */       menuElements.add(new ButtonGame2(Game.lang.get("Fullscreen"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT, true)
/*      */           {
/*      */             public boolean getCheckboxState() {
/*  110 */               return SettingsDesktop.fullscreen;
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  115 */               SettingsDesktop.fullscreen = !SettingsDesktop.fullscreen;
/*  116 */               SettingsDesktop.saveConfig();
/*      */               
/*  118 */               Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*      */             }
/*      */           });
/*  121 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  123 */       menuElements.add(new ButtonGame2(Game.lang.get("Resolution") + ": " + ((SettingsDesktop.iWidth <= 0 || SettingsDesktop.iHeight <= 0) ? (CFG.GAME_WIDTH + "x" + CFG.GAME_HEIGHT) : (SettingsDesktop.iWidth + " x " + SettingsDesktop.iHeight)), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void updateLanguage() {
/*  126 */               setText(Game.lang.get("Resolution") + ": " + ((SettingsDesktop.iWidth <= 0 || SettingsDesktop.iHeight <= 0) ? (CFG.GAME_WIDTH + "x" + CFG.GAME_HEIGHT) : (SettingsDesktop.iWidth + " x " + SettingsDesktop.iHeight)));
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  131 */               Game.menuManager.setViewID(View.SETTINGS_RESOLUTION);
/*      */             }
/*      */           });
/*  134 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  137 */     menuElements.add(new ButtonGame2(Game.lang.get("UIScale"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  140 */             Game.menuManager.setViewID(View.SETTINGS_UI);
/*      */           }
/*      */         });
/*  143 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  145 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Game"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  146 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  148 */     menuElements.add(new ButtonGame2(Game.lang.get("SelectLanguage"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  151 */             Init_SelectLanguage.goBackToMenu = View.SETTINGS;
/*      */             
/*  153 */             Game.menuManager.setViewIDWithoutAnimation(View.INIT_GAME_MENU_LANGUAGE);
/*      */           }
/*      */         });
/*  156 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  158 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_Double(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH + CFG.PADDING, true, CFG.BUTTON_HEIGHT, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  161 */             setText(Game.lang.get("Sidebar") + ": " + (Game.settingsManager.enableHideSideMenu ? Game.lang.get("Off") : Game.lang.get("On")));
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean getCheckboxState() {
/*  166 */             return !Game.settingsManager.enableHideSideMenu;
/*      */           }
/*      */         });
/*  169 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  172 */             Game.settingsManager.enableHideSideMenu = !Game.settingsManager.enableHideSideMenu;
/*  173 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  176 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */     
/*  180 */     menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  183 */             boolean changed = false;
/*  184 */             for (int i = 0; i < GameValues.value.AUTO_SAVE_DAYS.length; i++) {
/*  185 */               if (GameValues.value.AUTO_SAVE_DAYS[i] == Game.settingsManager.AUTO_SAVE_DAYS) {
/*  186 */                 Game.settingsManager.AUTO_SAVE_DAYS = GameValues.value.AUTO_SAVE_DAYS[Math.max(0, i - 1)];
/*  187 */                 changed = true;
/*      */                 
/*      */                 break;
/*      */               } 
/*      */             } 
/*  192 */             if (!changed) {
/*  193 */               Game.settingsManager.AUTO_SAVE_DAYS = GameValues.value.AUTO_SAVE_DAYS[0];
/*      */             }
/*      */             
/*  196 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  199 */     menuElements.add(new ButtonGame2(Game.lang.get("Autosave") + ": " + ((Game.settingsManager.AUTO_SAVE_DAYS == 0) ? Game.lang.get("Off") : Game.lang.get("DaysX", Game.settingsManager.AUTO_SAVE_DAYS)), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  202 */             setText(Game.lang.get("Autosave") + ": " + ((Game.settingsManager.AUTO_SAVE_DAYS == 0) ? Game.lang.get("Off") : Game.lang.get("DaysX", Game.settingsManager.AUTO_SAVE_DAYS)));
/*      */           }
/*      */         });
/*      */     
/*  206 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  209 */             boolean changed = false;
/*  210 */             for (int i = 0; i < GameValues.value.AUTO_SAVE_DAYS.length; i++) {
/*  211 */               if (GameValues.value.AUTO_SAVE_DAYS[i] == Game.settingsManager.AUTO_SAVE_DAYS) {
/*  212 */                 Game.settingsManager.AUTO_SAVE_DAYS = GameValues.value.AUTO_SAVE_DAYS[Math.min(GameValues.value.AUTO_SAVE_DAYS.length - 1, i + 1)];
/*  213 */                 changed = true;
/*      */                 
/*      */                 break;
/*      */               } 
/*      */             } 
/*  218 */             if (!changed) {
/*  219 */               Game.settingsManager.AUTO_SAVE_DAYS = GameValues.value.AUTO_SAVE_DAYS[0];
/*      */             }
/*      */             
/*  222 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  225 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */     
/*  229 */     if (!CFG.isDesktop()) {
/*  230 */       menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void actionElement() {
/*  233 */               Game.settingsManager.IN_GAME_LEFT_PADDING_EXTRA--;
/*      */               
/*  235 */               Settings_Menu.this.updateLanguage();
/*  236 */               Game.menuManager.rebuildInGame_CourtOptions();
/*      */             }
/*      */           });
/*  239 */       menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_InGamePaddingLeft(), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void updateLanguage() {
/*  242 */               setText(SettingsProvince.getSettingsText_InGamePaddingLeft());
/*      */             }
/*      */           });
/*      */       
/*  246 */       menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void actionElement() {
/*  249 */               Game.settingsManager.IN_GAME_LEFT_PADDING_EXTRA++;
/*      */               
/*  251 */               Settings_Menu.this.updateLanguage();
/*  252 */               Game.menuManager.rebuildInGame_CourtOptions();
/*      */             }
/*      */           });
/*  255 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  258 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Audio"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  259 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  261 */     menuElements.add(new ButtonGame2(Game.lang.get("Audio"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  264 */             if (Game.menuManager.getVisibleSettingsAudio()) {
/*  265 */               Game.menuManager.setVisibleSettingsAudio(false);
/*      */             } else {
/*      */               
/*  268 */               Game.menuManager.rebuildSettingsAudio();
/*      */             } 
/*      */           }
/*      */         });
/*  272 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  274 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Provinces"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, "")
/*      */         {
/*      */           
/*      */           public void buildElementHover()
/*      */           {
/*  279 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  280 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  282 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center("Render Time Details", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  283 */             nElements.add(new MenuElement_HoverElement(nData));
/*  284 */             nData.clear();
/*      */             
/*  286 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("On the right side of the menu, in a black box, you can check which elements take the most render time.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  287 */             nElements.add(new MenuElement_HoverElement(nData));
/*  288 */             nData.clear();
/*      */             
/*  290 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  291 */             nElements.add(new MenuElement_HoverElement(nData));
/*  292 */             nData.clear();
/*      */             
/*  294 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Typically, these are:", CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*  295 */             nElements.add(new MenuElement_HoverElement(nData));
/*  296 */             nData.clear();
/*      */             
/*  298 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Province Borders", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  299 */             nElements.add(new MenuElement_HoverElement(nData));
/*  300 */             nData.clear();
/*      */             
/*  302 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Province Names", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  303 */             nElements.add(new MenuElement_HoverElement(nData));
/*  304 */             nData.clear();
/*      */             
/*  306 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  307 */             nElements.add(new MenuElement_HoverElement(nData));
/*  308 */             nData.clear();
/*      */             
/*  310 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("After each change, check the FPS to see if the improvements are sufficient.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  311 */             nElements.add(new MenuElement_HoverElement(nData));
/*  312 */             nData.clear();
/*      */             
/*  314 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  315 */             nElements.add(new MenuElement_HoverElement(nData));
/*  316 */             nData.clear();
/*      */             
/*  318 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Steps to Improve FPS", CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*  319 */             nElements.add(new MenuElement_HoverElement(nData));
/*  320 */             nData.clear();
/*      */             
/*  322 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Decrease Province Names to: Medium -> Turn off Double Border -> Decrease Civilization Names to: Low -> Decrease Province Borders to: Medium -> If needed, further decrease Province Borders to: Low -> Continue adjusting other settings as required.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  323 */             nElements.add(new MenuElement_HoverElement(nData));
/*  324 */             nData.clear();
/*      */             
/*  326 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  329 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  332 */     menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  335 */             SettingsProvince.updateSettingsProvinceBorder(-1);
/*  336 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  339 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText(), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  342 */             setText(SettingsProvince.getSettingsText());
/*      */           }
/*      */         });
/*      */     
/*  346 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  349 */             SettingsProvince.updateSettingsProvinceBorder(1);
/*  350 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  353 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */     
/*  357 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_Double(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH + CFG.PADDING, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  360 */             setText(SettingsProvince.getSettingsText_Double());
/*      */           }
/*      */         });
/*  363 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  366 */             SettingsProvince.updateSettings_Double();
/*  367 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  370 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  375 */     menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  378 */             SettingsProvince.updateSettingsProvinceNames(-1);
/*  379 */             Settings_Menu.this.updateLanguage();
/*      */             
/*  381 */             FBOProvinceNames.redrawnProvinceNames();
/*      */           }
/*      */         });
/*  384 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_Names(), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  387 */             setText(SettingsProvince.getSettingsText_Names());
/*      */           }
/*      */         });
/*  390 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  393 */             SettingsProvince.updateSettingsProvinceNames(1);
/*  394 */             Settings_Menu.this.updateLanguage();
/*      */             
/*  396 */             FBOProvinceNames.redrawnProvinceNames();
/*      */           }
/*      */         });
/*  399 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  401 */     menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  404 */             SettingsProvince.updateSettingsProvinceNames_Scale(-1);
/*  405 */             Settings_Menu.this.updateLanguage();
/*      */             
/*  407 */             FBOProvinceNames.redrawnProvinceNames();
/*      */           }
/*      */         });
/*  410 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_Names(), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  413 */             setText(Game.lang.get("ProvinceNamesMinScale") + ": " + CFG.getPrecision2(Game.settingsManager.PROVINCE_NAMES_SCALE, 1000));
/*      */           }
/*      */         });
/*  416 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  419 */             SettingsProvince.updateSettingsProvinceNames_Scale(1);
/*  420 */             Settings_Menu.this.updateLanguage();
/*      */             
/*  422 */             FBOProvinceNames.redrawnProvinceNames();
/*      */           }
/*      */         });
/*  425 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  428 */     menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  431 */             SettingsProvince.updateSettingsCivNames(-1);
/*  432 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  435 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_CivNames(), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  438 */             setText(SettingsProvince.getSettingsText_CivNames());
/*      */           }
/*      */         });
/*  441 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  444 */             SettingsProvince.updateSettingsCivNames(1);
/*  445 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  448 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  450 */     menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  453 */             SettingsProvince.updateSettings_ProvinceFlags(-1);
/*  454 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  457 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_ProvinceFlags(), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  460 */             setText(SettingsProvince.getSettingsText_ProvinceFlags());
/*      */           }
/*      */         });
/*      */     
/*  464 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  467 */             SettingsProvince.updateSettings_ProvinceFlags(1);
/*  468 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  471 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  474 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_Cities(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH + CFG.PADDING, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  477 */             setText(SettingsProvince.getSettingsText_Cities());
/*      */           }
/*      */         });
/*      */     
/*  481 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  484 */             SettingsProvince.updateSettings_Cities();
/*  485 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  488 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  490 */     menuElements.add(new Slider(Game.lang.get("Ships") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, 0, 100, Game.settingsManager.SHIPS_ON_MAP)
/*      */         {
/*      */           public void actionElement() {
/*  493 */             Game.settingsManager.SHIPS_ON_MAP = getCurrent();
/*  494 */             ShipManager.updateLimitOfShipsAtSea();
/*      */           }
/*      */ 
/*      */           
/*      */           public String getDrawText() {
/*  499 */             return this.sText + Game.settingsManager.SHIPS_ON_MAP + "%";
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean getScrollable() {
/*  504 */             return false;
/*      */           }
/*      */         });
/*  507 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  510 */     if (Game.cloudsAnimation.loadClouds()) {
/*  511 */       menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_Clouds(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH + CFG.PADDING, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void updateLanguage() {
/*  514 */               setText(SettingsProvince.getSettingsText_Clouds());
/*      */             }
/*      */           });
/*      */       
/*  518 */       menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void actionElement() {
/*  521 */               SettingsProvince.updateSettings_Clouds();
/*  522 */               Settings_Menu.this.updateLanguage();
/*      */             }
/*      */           });
/*  525 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  529 */     menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  532 */             Game.DRAW_ARMY_MIN_SCALE = Math.max(0.05F, Game.DRAW_ARMY_MIN_SCALE - 0.05F);
/*  533 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  536 */     menuElements.add(new ButtonGame2(Game.lang.get("DrawArmyScale") + ": " + CFG.getPrecision2(Game.DRAW_ARMY_MIN_SCALE, 100), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  539 */             setText(Game.lang.get("DrawArmyScale") + ": " + CFG.getPrecision2(Game.DRAW_ARMY_MIN_SCALE, 100));
/*      */           }
/*      */         });
/*  542 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  545 */             Game.DRAW_ARMY_MIN_SCALE = Math.min(1.0F, Game.DRAW_ARMY_MIN_SCALE + 0.05F);
/*  546 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  549 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  551 */     if (CFG.isDesktop() || !GameValues.value.MOBILE_DISABLE_FBO) {
/*      */       
/*  553 */       menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_FBO(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH + CFG.PADDING, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void updateLanguage() {
/*  556 */               setText(SettingsProvince.getSettingsText_FBO());
/*      */             }
/*      */           });
/*      */       
/*  560 */       menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void actionElement() {
/*  563 */               SettingsProvince.updateSettings_FBO();
/*  564 */               Settings_Menu.this.updateLanguage();
/*      */             }
/*      */           });
/*  567 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/*  570 */       menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_FBO_Provinces(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH + CFG.PADDING, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void updateLanguage() {
/*  573 */               setText(SettingsProvince.getSettingsText_FBO_Provinces());
/*      */             }
/*      */           });
/*      */       
/*  577 */       menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */           {
/*      */             public void actionElement() {
/*  580 */               SettingsProvince.updateSettings_FBO_Provinces();
/*  581 */               Settings_Menu.this.updateLanguage();
/*      */             }
/*      */           });
/*  584 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */ 
/*      */     
/*  588 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("ProvinceBorder") + ": " + Game.lang.get("Extra"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  589 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  592 */     menuElements.add(new ButtonGame2("<<", CFG.FONT_BOLD, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  595 */             Game.settingsManager.BORDER_EXTRA_WIDTH = Math.max(0.0F, Game.settingsManager.BORDER_EXTRA_WIDTH - 0.25F);
/*      */             
/*  597 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  600 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_ProvincesBorderExtra(), CFG.FONT_REGULAR, -1, paddingLeft + CFG.BUTTON_WIDTH + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void updateLanguage() {
/*  603 */             setText(SettingsProvince.getSettingsText_ProvincesBorderExtra());
/*      */           }
/*      */         });
/*  606 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  609 */             Game.settingsManager.BORDER_EXTRA_WIDTH = Math.max(0.0F, Game.settingsManager.BORDER_EXTRA_WIDTH + 0.25F);
/*      */             
/*  611 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  614 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  616 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Provinces") + ": " + Game.lang.get("Alpha"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  617 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  619 */     menuElements.add(new Slider(Game.lang.get("ProvinceAlpha") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, 10, 255, (int)(Game.settingsManager.PROVINCE_ALPHA * 255.0F))
/*      */         {
/*      */           public void actionElement() {
/*  622 */             Game.settingsManager.PROVINCE_ALPHA = getCurrent() / 255.0F;
/*      */           }
/*      */ 
/*      */           
/*      */           public String getDrawText() {
/*  627 */             return this.sText + CFG.getPrecision2(getCurrent() / 255.0F * 100.0F, 1) + "%";
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean getScrollable() {
/*  632 */             return false;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  637 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  638 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  640 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Default") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  641 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(31.372551F, 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  642 */             nElements.add(new MenuElement_HoverElement(nData));
/*  643 */             nData.clear();
/*      */             
/*  645 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  648 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  650 */     menuElements.add(new Slider(Game.lang.get("Alpha") + ", " + Game.lang.get("OccupiedProvinces") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, 10, 100, (int)(Game.settingsManager.PROVINCE_OCCUPIED_ALPHA_EXTRA * 100.0F))
/*      */         {
/*      */           public void actionElement() {
/*  653 */             Game.settingsManager.PROVINCE_OCCUPIED_ALPHA_EXTRA = getCurrent() / 100.0F;
/*      */           }
/*      */ 
/*      */           
/*      */           public String getDrawText() {
/*  658 */             return this.sText + CFG.getPrecision2(Game.settingsManager.PROVINCE_OCCUPIED_ALPHA_EXTRA * 100.0F, 1) + "%";
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean getScrollable() {
/*  663 */             return false;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  668 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  669 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  671 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Default") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  672 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(25.0F, 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  673 */             nElements.add(new MenuElement_HoverElement(nData));
/*  674 */             nData.clear();
/*      */             
/*  676 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  679 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  681 */     menuElements.add(new Slider(Game.lang.get("Alpha") + ", " + Game.lang.get("Wasteland") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, 10, 255, (int)(Game.settingsManager.PROVINCE_ALPHA_WASTELAND * 255.0F))
/*      */         {
/*      */           public void actionElement() {
/*  684 */             Game.settingsManager.PROVINCE_ALPHA_WASTELAND = getCurrent() / 255.0F;
/*      */           }
/*      */ 
/*      */           
/*      */           public String getDrawText() {
/*  689 */             return this.sText + CFG.getPrecision2(getCurrent() / 255.0F * 100.0F, 1) + "%";
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean getScrollable() {
/*  694 */             return false;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  699 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  700 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  702 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Default") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  703 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(30.000002F, 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  704 */             nElements.add(new MenuElement_HoverElement(nData));
/*  705 */             nData.clear();
/*      */             
/*  707 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  710 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  712 */     menuElements.add(new Slider(Game.lang.get("Alpha") + ", " + Game.lang.get("ProvinceNames") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, 10, 255, (int)(Game.settingsManager.PROVINCE_NAMES_ALPHA * 255.0F))
/*      */         {
/*      */           public void actionElement() {
/*  715 */             Game.settingsManager.PROVINCE_NAMES_ALPHA = getCurrent() / 255.0F;
/*      */           }
/*      */ 
/*      */           
/*      */           public String getDrawText() {
/*  720 */             return this.sText + CFG.getPrecision2(getCurrent() / 255.0F * 100.0F, 1) + "%";
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean getScrollable() {
/*  725 */             return false;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  730 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  731 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  733 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Default") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  734 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(45.0F, 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  735 */             nElements.add(new MenuElement_HoverElement(nData));
/*  736 */             nData.clear();
/*      */             
/*  738 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  741 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  744 */     menuElements.add(new Slider(Game.lang.get("Alpha") + ", " + Game.lang.get("CivilizationsNames") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, 10, 255, (int)(Game.settingsManager.CIV_NAMES_TEXT_ALPHA * 255.0F))
/*      */         {
/*      */           public void actionElement() {
/*  747 */             Game.settingsManager.CIV_NAMES_TEXT_ALPHA = getCurrent() / 255.0F;
/*      */           }
/*      */ 
/*      */           
/*      */           public String getDrawText() {
/*  752 */             return this.sText + CFG.getPrecision2(getCurrent() / 255.0F * 100.0F, 1) + "%";
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean getScrollable() {
/*  757 */             return false;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  762 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  763 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  765 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Default") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  766 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(50.0F, 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  767 */             nElements.add(new MenuElement_HoverElement(nData));
/*  768 */             nData.clear();
/*      */             
/*  770 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  773 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  776 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("TexturesQuality"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  777 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  779 */     menuElements.add(new ButtonGame2(SettingsProvince.getSettingsText_Double(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH + CFG.PADDING, true, CFG.BUTTON_HEIGHT, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  782 */             setText(Game.lang.get("TexturesQuality") + ": " + (Game.highTextureSettings ? Game.lang.get("High") : Game.lang.get("Low")));
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean getCheckboxState() {
/*  787 */             return Game.highTextureSettings;
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  792 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  793 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  795 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Reduce texture quality for better performance on graphics cards with low VRAM. Additionally, consider disabling FBO.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  796 */             nElements.add(new MenuElement_HoverElement(nData));
/*  797 */             nData.clear();
/*      */             
/*  799 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  802 */     menuElements.add(new ButtonGame2(">>", CFG.FONT_BOLD, -1, paddingLeft + menuWidth - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + CFG.PADDING * 2 + CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  805 */             Game.highTextureSettings = !Game.highTextureSettings;
/*      */             
/*  807 */             Game.saveTextueSettings();
/*  808 */             Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*      */             
/*  810 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  815 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  816 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  818 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Reduce texture quality for better performance on graphics cards with low VRAM. Additionally, consider disabling FBO.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  819 */             nElements.add(new MenuElement_HoverElement(nData));
/*  820 */             nData.clear();
/*      */             
/*  822 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  825 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  827 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("More"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/*  828 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  830 */     menuElements.add(new ButtonGame2(Game.lang.get("Council") + ": " + Game.lang.get("Tip"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT, true)
/*      */         {
/*      */           public boolean getCheckboxState() {
/*  833 */             return Game.settingsManager.COUNCIL_TIPS;
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  838 */             Game.settingsManager.COUNCIL_TIPS = !Game.settingsManager.COUNCIL_TIPS;
/*      */           }
/*      */         });
/*  841 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  843 */     menuElements.add(new ButtonGame2(Game.lang.get("EdgeScrolling"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT, true)
/*      */         {
/*      */           public boolean getCheckboxState() {
/*  846 */             return Game.settingsManager.ENABLE_EDGE_SCROLL;
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  851 */             Game.settingsManager.ENABLE_EDGE_SCROLL = !Game.settingsManager.ENABLE_EDGE_SCROLL;
/*      */           }
/*      */         });
/*  854 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     
/*  856 */     if (CFG.isDesktop()) {
/*  857 */       menuElements.add(new ButtonGame2(Game.lang.get("VSync"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT, true)
/*      */           {
/*      */             public boolean getCheckboxState() {
/*  860 */               return SettingsDesktop.vSync;
/*      */             }
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  865 */               SettingsDesktop.vSync = !SettingsDesktop.vSync;
/*  866 */               SettingsDesktop.saveConfig();
/*      */               
/*  868 */               Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*      */             }
/*      */           });
/*  871 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/*  874 */     menuElements.add(new ButtonGame2(Game.lang.get("Reset"), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, CFG.BUTTON_HEIGHT)
/*      */         {
/*      */           public void actionElement() {
/*  877 */             Game.settingsManager = new SettingsManager();
/*      */             
/*  879 */             Game.loadSettingsDefault();
/*  880 */             GameValues.updateSettingsFBO();
/*      */             
/*  882 */             Settings_Menu.this.updateLanguage();
/*      */           }
/*      */         });
/*  885 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */     
/*  888 */     buttonY = 0;
/*      */     
/*  890 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/*  891 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/*  892 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*      */       }
/*      */     } 
/*      */     
/*  896 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - CFG.GAME_HEIGHT / 8 - CFG.PADDING * 2);
/*      */     
/*  898 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*      */     
/*  900 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("Settings"), false, false, Images.title600), CFG.GAME_WIDTH / 10, CFG.GAME_HEIGHT / 8, menuWidth, tMenuHeight, menuElements, true, false);
/*      */     
/*  902 */     this.drawScrollPositionAlways = false;
/*      */     
/*  904 */     this.statTextW = Renderer.getTextWidth("Provinces Border: 12", CFG.FONT_REGULAR_SMALL);
/*  905 */     this.statTextPercW = Renderer.getTextWidth("1000%", CFG.FONT_REGULAR_SMALL);
/*  906 */     this.nanoW = Renderer.getTextWidth("X16 666 667", CFG.FONT_REGULAR_SMALL);
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  911 */     if (GameValues.value.SETTINGS_MENU_DRAW_TIMES) {
/*      */       
/*  913 */       int paddingL = CFG.PADDING * 4;
/*  914 */       int extraY = 0;
/*  915 */       long totalTime = drawProvinces_Time + drawProvincesFBO_Time + drawArmies_Time + drawProvincesBorder_Time + drawProvincesNames_Time + drawCivsNames_Time + drawCities_Time + drawMoveUnits_Time + drawClouds_Time + drawShips_Time + drawShips2_Time + drawMapBorder_Time;
/*      */       
/*  917 */       Renderer.drawBoxCorner(oSB, getPosX() + getWidth() + paddingL - CFG.PADDING * 2 + iTranslateX, getPosY() + extraY - CFG.PADDING * 2 + iTranslateY, CFG.PADDING * 4 + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + this.nanoW, (CFG.TEXT_HEIGHT_SMALL + CFG.PADDING) * 16 + CFG.PADDING * 2);
/*      */       
/*  919 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Draw", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  920 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Perc", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  921 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Nanotime", getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  922 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  924 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Update Provinces ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  925 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)provinceInView_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  926 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + provinceInView_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  927 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  929 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Draw Provinces ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  930 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawProvinces_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  931 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawProvinces_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  932 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  934 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Provinces FBO ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  935 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawProvincesFBO_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  936 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawProvincesFBO_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  937 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  939 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Provinces Border ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  940 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawProvincesBorder_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  941 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawProvincesBorder_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  942 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  944 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Provinces Names ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  945 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawProvincesNames_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  946 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawProvincesNames_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  947 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  949 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Civs Names ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  950 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawCivsNames_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  951 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawCivsNames_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  952 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  954 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Cities & Flags ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  955 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawCities_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  956 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawCities_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  957 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  959 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Clouds ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  960 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawClouds_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  961 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawClouds_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  962 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  964 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Ships ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  965 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawShips_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  966 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawShips_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  967 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  969 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Ships 2 ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  970 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawShips2_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  971 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawShips2_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  972 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  974 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Armies ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  975 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawArmies_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  976 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawArmies_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  977 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  979 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Move Units ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  980 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawMoveUnits_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  981 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawMoveUnits_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  982 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  984 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "Map Border ", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  985 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "" + CFG.getPrecision2((float)drawMapBorder_Time / (float)totalTime * 100.0F, 1) + "%", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  986 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, CFG.getNumberWithSpaces("" + drawMapBorder_Time), getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  987 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*  988 */       extraY += CFG.TEXT_HEIGHT_SMALL + CFG.PADDING;
/*      */       
/*  990 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "1 FPS", getPosX() + getWidth() + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*  991 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "", getPosX() + getWidth() + this.statTextW + CFG.PADDING * 2 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*      */       
/*  993 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, "16 666 667", getPosX() + getWidth() + this.statTextW + this.statTextPercW + CFG.PADDING * 3 + paddingL + iTranslateX, getPosY() + extraY + iTranslateY, Colors.HOVER_LEFT);
/*      */     } 
/*      */     
/*  996 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/*  997 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*  998 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*      */     
/* 1000 */     oSB.setColor(Color.WHITE);
/*      */     
/* 1002 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateLanguage() {
/* 1007 */     super.updateLanguage();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\Settings\Settings_Menu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */