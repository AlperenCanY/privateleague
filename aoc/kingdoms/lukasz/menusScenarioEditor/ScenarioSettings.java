/*      */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadSaveScenario;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioAlliancesList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDefensiveList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDiplomacy;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioGuaranteeList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioMilitaryAccessList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioNonAggressionList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioRelationsList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioTrucesList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioVassalsList;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ScenarioSettings
/*      */   extends Menu
/*      */ {
/*   54 */   public static String sName = "";
/*   55 */   public static String sAuthor = "";
/*   56 */   public static String sTag = "";
/*   57 */   public static String sWiki = "";
/*      */   
/*   59 */   public static String sGold = "";
/*   60 */   public static String sGoldRandom = "";
/*      */   
/*   62 */   public static String sLegacy = "";
/*   63 */   public static String sLegacyRandom = "";
/*      */   
/*   65 */   public static String sManpower = "";
/*      */   
/*   67 */   public static String sProvinceDefault_Population = "";
/*   68 */   public static String sProvinceDefault_Economy = "";
/*   69 */   public static String sProvinceDefault_TaxEfficiency = "";
/*   70 */   public static String sProvinceDefault_Manpower = "";
/*      */   
/*      */   public ScenarioSettings() {
/*   73 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   75 */     int paddingLeft = CFG.PADDING * 2;
/*   76 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*      */     
/*   78 */     int menuX = CFG.GAME_WIDTH / 10;
/*   79 */     int menuY = CFG.GAME_HEIGHT / 10;
/*      */     
/*   81 */     int buttonYPadding = CFG.PADDING * 2;
/*   82 */     int buttonY = buttonYPadding;
/*      */     
/*   84 */     int textPosX = CFG.PADDING * 4;
/*      */     
/*   86 */     sGold = "" + MapScenarios.scenarioEditorDetails.CivDefault_Gold;
/*   87 */     sGoldRandom = "" + MapScenarios.scenarioEditorDetails.CivDefault_GoldRandom;
/*   88 */     sLegacy = "" + MapScenarios.scenarioEditorDetails.CivDefault_Legacy;
/*   89 */     sLegacyRandom = "" + MapScenarios.scenarioEditorDetails.CivDefault_LegacyRandom;
/*   90 */     sManpower = "" + MapScenarios.scenarioEditorDetails.CivDefault_ManpowerPercentage;
/*      */     
/*   92 */     sProvinceDefault_Population = "" + MapScenarios.scenarioEditorDetails.ProvinceDefault_Population;
/*   93 */     sProvinceDefault_Economy = "" + MapScenarios.scenarioEditorDetails.ProvinceDefault_Economy;
/*   94 */     sProvinceDefault_TaxEfficiency = "" + MapScenarios.scenarioEditorDetails.ProvinceDefault_TaxEfficiency;
/*   95 */     sProvinceDefault_Manpower = "" + MapScenarios.scenarioEditorDetails.ProvinceDefault_Manpower;
/*      */     
/*   97 */     menuElements.add(new ButtonGame(null, 1, -1, paddingLeft, buttonY, (CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  100 */             setText(Game.lang.get("Back"));
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  105 */             Game.menuManager.setViewID(View.SCENARIO_ASSIGN);
/*      */           }
/*      */         });
/*  108 */     menuElements.add(new ButtonGame(null, 1, -1, paddingLeft + CFG.PADDING + (CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  111 */             setText(Game.lang.get("Save"));
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  116 */             if (ScenarioSettings.sTag.length() == 0) {
/*  117 */               Game.menuManager.addToast_Error(Game.lang.get("Error") + " -> " + Game.lang.get("Tag") + " is null");
/*      */             } else {
/*      */               
/*  120 */               Menu_LoadSaveScenario.goToMenu = View.SCENARIO_PREVIEW;
/*      */               
/*  122 */               Game.menuManager.setViewID(View.LOAD_SAVE_SCENARIO);
/*      */             } 
/*      */           }
/*      */         });
/*  126 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  128 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  131 */             setText(Game.lang.get("ScenarioName") + ": ");
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  136 */             return super.getTextToDraw() + ScenarioSettings.sName + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_NAME) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  141 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_NAME, ScenarioSettings.sName);
/*      */           }
/*      */         });
/*  144 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */ 
/*      */     
/*  147 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  150 */             setText(Game.lang.get("Date") + ": ");
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  155 */             if (Game.menuManager.getVisibleScenario_Calendar()) {
/*  156 */               Game.menuManager.setVisibleScenario_Calendar(false);
/*      */             } else {
/*      */               
/*  159 */               Game.menuManager.rebuildScenario_Calendar();
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  165 */             return super.getTextToDraw() + Game_Calendar.getCurrentDate();
/*      */           }
/*      */         });
/*  168 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  170 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  173 */             setText(Game.lang.get("Author") + ": ");
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  178 */             return super.getTextToDraw() + ScenarioSettings.sAuthor + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_AUTHOR) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  183 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_AUTHOR, ScenarioSettings.sAuthor);
/*      */           }
/*      */         });
/*  186 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  188 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  191 */             setText(Game.lang.get("Scenario") + ": " + Game.lang.get("Tag") + ": ");
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  196 */             return super.getTextToDraw() + ScenarioSettings.sTag + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_TAG) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  201 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_TAG, ScenarioSettings.sTag);
/*      */           }
/*      */         });
/*  204 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */ 
/*      */ 
/*      */     
/*  208 */     menuElements.add(new ButtonMain("<<", 1, -1, paddingLeft, buttonY, CFG.BUTTON_WIDTH, true)
/*      */         {
/*      */           public void actionElement() {
/*  211 */             MapScenarios.scenarioEditorDetails.HoursPerTurn = Math.max(1, Math.min(24, MapScenarios.scenarioEditorDetails.HoursPerTurn - 1));
/*      */           }
/*      */         });
/*  214 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft + CFG.BUTTON_WIDTH, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2 - CFG.BUTTON_WIDTH * 2, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  217 */             setText(Game.lang.get("HoursPerTurn") + ": ");
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  222 */             return super.getTextToDraw() + MapScenarios.scenarioEditorDetails.HoursPerTurn;
/*      */           }
/*      */         });
/*  225 */     menuElements.add(new ButtonMain(">>", 1, -1, CFG.LEFT_MENU_WIDTH2 - paddingLeft - CFG.BUTTON_WIDTH, buttonY, CFG.BUTTON_WIDTH, true)
/*      */         {
/*      */           public void actionElement() {
/*  228 */             MapScenarios.scenarioEditorDetails.HoursPerTurn = Math.max(1, Math.min(24, MapScenarios.scenarioEditorDetails.HoursPerTurn + 1));
/*      */           }
/*      */         });
/*  231 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */ 
/*      */ 
/*      */     
/*  235 */     menuElements.add(new ButtonMain(null, 1, textPosX, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*      */         {
/*      */           public void updateLanguage() {
/*  238 */             setText(Game.lang.get("Campaign") + ": ");
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  243 */             return super.getTextToDraw() + Game.mapScenarios.scenarioEditor_isCampaign;
/*      */           }
/*      */ 
/*      */           
/*      */           public void actionElement() {
/*  248 */             Game.mapScenarios.scenarioEditor_isCampaign = !Game.mapScenarios.scenarioEditor_isCampaign;
/*      */           }
/*      */         });
/*  251 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  253 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("UnlockedTechnologies"), Images.technology, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  256 */             for (int i = 0; i < Game.getCivsSize(); i++) {
/*  257 */               Game.getCiv(i).buildTechTree();
/*      */             }
/*      */             
/*  260 */             Game.menuManager.setViewID(View.SCENARIO_TECHNOLOGIES);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  265 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  266 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  268 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UnlockedTechnologies"), Colors.HOVER_GOLD));
/*  269 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.technology, CFG.PADDING, 0));
/*  270 */             nElements.add(new MenuElement_HoverElement(nData));
/*  271 */             nData.clear();
/*      */             
/*  273 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  276 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  278 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Provinces") + ": " + Game.lang.get("Population") + ": ", Images.population, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  281 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_PROVINCE_POPULATION, ScenarioSettings.sProvinceDefault_Population);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  286 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  287 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  289 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Province default starting Population", Colors.HOVER_GOLD));
/*  290 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.population, CFG.PADDING, 0));
/*  291 */             nElements.add(new MenuElement_HoverElement(nData));
/*  292 */             nData.clear();
/*      */             
/*  294 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Value * the province's Growth Rate"));
/*  295 */             nElements.add(new MenuElement_HoverElement(nData));
/*  296 */             nData.clear();
/*      */             
/*  298 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  303 */             return super.getTextToDraw() + ScenarioSettings.sProvinceDefault_Population + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_PROVINCE_POPULATION) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  306 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  308 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("Population"), Images.population, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  311 */             Game.menuManager.setViewID(View.SCENARIO_POPULATION);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  316 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  317 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  319 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Population"), Colors.HOVER_GOLD));
/*  320 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.population, CFG.PADDING, 0));
/*  321 */             nElements.add(new MenuElement_HoverElement(nData));
/*  322 */             nData.clear();
/*      */             
/*  324 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  327 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  329 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Armies"), Images.manpower, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  332 */             for (int i = 0; i < Game.getCivsSize(); i++) {
/*  333 */               Game.getCiv(i).buildTechTree();
/*      */             }
/*      */             
/*  336 */             Renderer.drawArmyInProvince = true;
/*      */             
/*  338 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/*  339 */             Game.menuManager.setViewID(View.SCENARIO_ARMIES);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  344 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  345 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  347 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Armies"), Colors.HOVER_GOLD));
/*  348 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.manpower, CFG.PADDING, 0));
/*  349 */             nElements.add(new MenuElement_HoverElement(nData));
/*  350 */             nData.clear();
/*      */             
/*  352 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  355 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */ 
/*      */     
/*  358 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Gold") + ": " + Game.lang.get("Default") + ": ", Images.gold, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  361 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_GOLD, ScenarioSettings.sGold);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  366 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  367 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  369 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Starting Gold", Colors.HOVER_GOLD));
/*  370 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/*  371 */             nElements.add(new MenuElement_HoverElement(nData));
/*  372 */             nData.clear();
/*      */             
/*  374 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  379 */             return super.getTextToDraw() + ScenarioSettings.sGold + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_GOLD) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  382 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  384 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Gold") + ": " + Game.lang.get("Random") + ": ", Images.gold, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  387 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_GOLD_RANDOM, ScenarioSettings.sGoldRandom);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  392 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  393 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  395 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Starting Gold - Extra Random", Colors.HOVER_GOLD));
/*  396 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/*  397 */             nElements.add(new MenuElement_HoverElement(nData));
/*  398 */             nData.clear();
/*      */             
/*  400 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  405 */             return super.getTextToDraw() + ScenarioSettings.sGoldRandom + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_GOLD_RANDOM) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  408 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  410 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Legacy") + ": " + Game.lang.get("Default") + ": ", Images.legacy, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  413 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_LEGACY, ScenarioSettings.sLegacy);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  418 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  419 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  421 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Starting Legacy", Colors.HOVER_GOLD));
/*  422 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.legacy, CFG.PADDING, 0));
/*  423 */             nElements.add(new MenuElement_HoverElement(nData));
/*  424 */             nData.clear();
/*      */             
/*  426 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  431 */             return super.getTextToDraw() + ScenarioSettings.sLegacy + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_LEGACY) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  434 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  436 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Legacy") + ": " + Game.lang.get("Random") + ": ", Images.legacy, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  439 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_LEGACY_RANDOM, ScenarioSettings.sLegacyRandom);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  444 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  445 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  447 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Starting Legacy - Extra Random", Colors.HOVER_GOLD));
/*  448 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.legacy, CFG.PADDING, 0));
/*  449 */             nElements.add(new MenuElement_HoverElement(nData));
/*  450 */             nData.clear();
/*      */             
/*  452 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  457 */             return super.getTextToDraw() + ScenarioSettings.sLegacyRandom + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_LEGACY_RANDOM) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  460 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  462 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("Manpower") + ": ", Images.manpower, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  465 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_MANPOWER_PERC, ScenarioSettings.sLegacyRandom);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  470 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  471 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  473 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Starting Manpower Percentage of 100%", Colors.HOVER_GOLD));
/*  474 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.manpower, CFG.PADDING, 0));
/*  475 */             nElements.add(new MenuElement_HoverElement(nData));
/*  476 */             nData.clear();
/*      */             
/*  478 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  483 */             return super.getTextToDraw() + ScenarioSettings.sManpower + "%" + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_MANPOWER_PERC) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  486 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*      */     
/*  488 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Provinces") + ": " + Game.lang.get("Economy") + ": ", Game_Calendar.IMG_ECONOMY, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  491 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_PROVINCE_ECONOMY, ScenarioSettings.sProvinceDefault_Economy);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  496 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  497 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  499 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Province Starting Economy", Colors.HOVER_GOLD));
/*  500 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/*  501 */             nElements.add(new MenuElement_HoverElement(nData));
/*  502 */             nData.clear();
/*      */             
/*  504 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Value * the province Base Development"));
/*  505 */             nElements.add(new MenuElement_HoverElement(nData));
/*  506 */             nData.clear();
/*      */             
/*  508 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  513 */             return super.getTextToDraw() + ScenarioSettings.sProvinceDefault_Economy + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_PROVINCE_ECONOMY) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  516 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  518 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Provinces") + ": " + Game.lang.get("TaxEfficiency") + ": ", Images.tax, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  521 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_PROVINCE_TAX_EFFICIENCY, ScenarioSettings.sProvinceDefault_TaxEfficiency);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  526 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  527 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  529 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Province Starting Tax Efficiency", Colors.HOVER_GOLD));
/*  530 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.tax, CFG.PADDING, 0));
/*  531 */             nElements.add(new MenuElement_HoverElement(nData));
/*  532 */             nData.clear();
/*      */             
/*  534 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Value * the province Base Development"));
/*  535 */             nElements.add(new MenuElement_HoverElement(nData));
/*  536 */             nData.clear();
/*      */             
/*  538 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  543 */             return super.getTextToDraw() + ScenarioSettings.sProvinceDefault_TaxEfficiency + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_PROVINCE_TAX_EFFICIENCY) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  546 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  548 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Provinces") + ": " + Game.lang.get("Manpower") + ": ", Images.manpower, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  551 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_PROVINCE_MANPOWER, ScenarioSettings.sProvinceDefault_Manpower);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  556 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  557 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  559 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Province Starting Manpower", Colors.HOVER_GOLD));
/*  560 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.manpower, CFG.PADDING, 0));
/*  561 */             nElements.add(new MenuElement_HoverElement(nData));
/*  562 */             nData.clear();
/*      */             
/*  564 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Value * the province Base Development"));
/*  565 */             nElements.add(new MenuElement_HoverElement(nData));
/*  566 */             nData.clear();
/*      */             
/*  568 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */ 
/*      */           
/*      */           public String getTextToDraw() {
/*  573 */             return super.getTextToDraw() + ScenarioSettings.sProvinceDefault_Manpower + ((Keyboard.keyboardActionType == Keyboard.KeyboardActionType.SCENARIO_PROVINCE_MANPOWER) ? Keyboard.getKeyboardVerticalLine() : "");
/*      */           }
/*      */         });
/*  576 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding * 2;
/*      */ 
/*      */     
/*  579 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("Economy"), Game_Calendar.IMG_ECONOMY, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  582 */             ScenarioEconomy_List.listMode = ScenarioEconomy_List.ListMode.ECONOMY;
/*  583 */             Game.menuManager.setViewID(View.SCENARIO_ECONOMY);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  588 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  589 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  591 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Economy"), Colors.HOVER_GOLD));
/*  592 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/*  593 */             nElements.add(new MenuElement_HoverElement(nData));
/*  594 */             nData.clear();
/*      */             
/*  596 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  599 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  601 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("TaxEfficiency"), Images.tax, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  604 */             ScenarioEconomy_List.listMode = ScenarioEconomy_List.ListMode.TAX_EFFICIENCY;
/*  605 */             Game.menuManager.setViewID(View.SCENARIO_ECONOMY);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  610 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  611 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  613 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("TaxEfficiency"), Colors.HOVER_GOLD));
/*  614 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.tax, CFG.PADDING, 0));
/*  615 */             nElements.add(new MenuElement_HoverElement(nData));
/*  616 */             nData.clear();
/*      */             
/*  618 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  621 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  623 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("Manpower"), Images.manpower, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  626 */             ScenarioEconomy_List.listMode = ScenarioEconomy_List.ListMode.MANPOWER;
/*  627 */             Game.menuManager.setViewID(View.SCENARIO_ECONOMY);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  632 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  633 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  635 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Manpower"), Colors.HOVER_GOLD));
/*  636 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.manpower, CFG.PADDING, 0));
/*  637 */             nElements.add(new MenuElement_HoverElement(nData));
/*  638 */             nData.clear();
/*      */             
/*  640 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  643 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  645 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("Gold"), Images.gold, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  648 */             ScenarioEconomy_List.listMode = ScenarioEconomy_List.ListMode.GOLD;
/*  649 */             Game.menuManager.setViewID(View.SCENARIO_ECONOMY);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  654 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  655 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  657 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Gold"), Colors.HOVER_GOLD));
/*  658 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/*  659 */             nElements.add(new MenuElement_HoverElement(nData));
/*  660 */             nData.clear();
/*      */             
/*  662 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  665 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  667 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("Legacy"), Game_Calendar.IMG_ECONOMY, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  670 */             ScenarioEconomy_List.listMode = ScenarioEconomy_List.ListMode.LEGACY;
/*  671 */             Game.menuManager.setViewID(View.SCENARIO_ECONOMY);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  676 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  677 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  679 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Legacy"), Colors.HOVER_GOLD));
/*  680 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.legacy, CFG.PADDING, 0));
/*  681 */             nElements.add(new MenuElement_HoverElement(nData));
/*  682 */             nData.clear();
/*      */             
/*  684 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  687 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  689 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("AIAggressiveness"), Images.ai, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  692 */             ScenarioEconomy_List.listMode = ScenarioEconomy_List.ListMode.AI_AGGRESSIVENESS;
/*  693 */             Game.menuManager.setViewID(View.SCENARIO_ECONOMY);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  698 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  699 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  701 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AIAggressiveness"), Colors.HOVER_GOLD));
/*  702 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.ai, CFG.PADDING, 0));
/*  703 */             nElements.add(new MenuElement_HoverElement(nData));
/*  704 */             nData.clear();
/*      */             
/*  706 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Default") + ": ", "" + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_CHANCE + " + " + Game.lang.get("Extra") + " / " + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_RANDOM_MAX, Images.ai, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  707 */             nElements.add(new MenuElement_HoverElement(nData));
/*  708 */             nData.clear();
/*      */             
/*  710 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  713 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  715 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("AtomicBombs"), Images.nuke, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  718 */             ScenarioEconomy_List.listMode = ScenarioEconomy_List.ListMode.NUKES;
/*  719 */             Game.menuManager.setViewID(View.SCENARIO_ECONOMY);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  724 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  725 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  727 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AtomicBombs"), Colors.HOVER_GOLD));
/*  728 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.nuke, CFG.PADDING, 0));
/*  729 */             nElements.add(new MenuElement_HoverElement(nData));
/*  730 */             nData.clear();
/*      */             
/*  732 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  735 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  737 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Civilizations") + ": " + Game.lang.get("Government"), Images.government, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  740 */             Game.menuManager.setViewID(View.SCENARIO_GOVERNMENT);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  745 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  746 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  748 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Government"), Colors.HOVER_GOLD));
/*  749 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/*  750 */             nElements.add(new MenuElement_HoverElement(nData));
/*  751 */             nData.clear();
/*      */             
/*  753 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  756 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  758 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Provinces") + ": " + Game.lang.get("Buildings"), Images.buildings, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  761 */             CFG.brushTool = false;
/*  762 */             CFG.selectMode = true;
/*  763 */             EditorSelectProvinces.selectedProvinces.clear();
/*  764 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/*      */             
/*  766 */             Game.menuManager.setViewID(View.SCENARIO_BUILDINGS);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  771 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  772 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  774 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Buildings"), Colors.HOVER_GOLD));
/*  775 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.buildings, CFG.PADDING, 0));
/*  776 */             nElements.add(new MenuElement_HoverElement(nData));
/*  777 */             nData.clear();
/*      */             
/*  779 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  782 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  784 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Provinces") + ": " + Game.lang.get("Cores"), Images.core, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  787 */             CFG.brushTool = false;
/*  788 */             CFG.selectMode = true;
/*  789 */             EditorSelectProvinces.selectedProvinces.clear();
/*      */             
/*  791 */             Renderer.drawArmyInProvince = false;
/*      */             
/*  793 */             ProvinceDrawDetails.updateDrawProvinceDetails_ScenarioCores();
/*      */             
/*  795 */             Game.menuManager.setViewID(View.SCENARIO_CORES);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  800 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  801 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  803 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AddCore"), Colors.HOVER_GOLD));
/*  804 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/*  805 */             nElements.add(new MenuElement_HoverElement(nData));
/*  806 */             nData.clear();
/*      */             
/*  808 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  811 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  813 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Provinces") + ": " + Game.lang.get("Religion"), Images.religion, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  816 */             CFG.brushTool = false;
/*  817 */             CFG.selectMode = true;
/*  818 */             EditorSelectProvinces.selectedProvinces.clear();
/*      */             
/*  820 */             Renderer.drawArmyInProvince = false;
/*      */             
/*  822 */             ProvinceDrawDetails.updateDrawProvinceDetails_ScenarioReligion();
/*      */             
/*  824 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/*  825 */             Game.menuManager.setViewID(View.SCENARIO_RELIGION);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  830 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  831 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  833 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/*  834 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/*  835 */             nElements.add(new MenuElement_HoverElement(nData));
/*  836 */             nData.clear();
/*      */             
/*  838 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc("Change the religion in the capital province to change the Civilization's religion.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  839 */             nElements.add(new MenuElement_HoverElement(nData));
/*  840 */             nData.clear();
/*      */             
/*  842 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  845 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  847 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get("CreateAlliance"), Images.hre, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  850 */             Game.menuManager.setViewID(View.SCENARIO_CREATE_ALLIANCE);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  855 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  856 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  858 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CreateAlliance"), Colors.HOVER_GOLD));
/*  859 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.hre, CFG.PADDING, 0));
/*  860 */             nElements.add(new MenuElement_HoverElement(nData));
/*  861 */             nData.clear();
/*      */             
/*  863 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("HolyRomanEmpire"), Colors.HOVER_GOLD));
/*  864 */             nElements.add(new MenuElement_HoverElement(nData));
/*  865 */             nData.clear();
/*      */             
/*  867 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*      */           }
/*      */         });
/*  870 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  872 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get("Relations"), Images.relations, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  875 */             ScenarioRelationsList.activeCivID = 0;
/*      */             
/*  877 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/*  878 */             Game.menuManager.setViewID(View.SCENARIO_RELATIONS);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  883 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  884 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  886 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Relations"), Colors.HOVER_GOLD));
/*  887 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.relations, CFG.PADDING, 0));
/*  888 */             nElements.add(new MenuElement_HoverElement(nData));
/*  889 */             nData.clear();
/*      */             
/*  891 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  894 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  896 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get("Alliances"), Images.alliance, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  899 */             ScenarioAlliancesList.activeCivID = 0;
/*  900 */             ScenarioAlliancesList.activeCivID2 = 0;
/*      */             
/*  902 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/*  903 */             Game.menuManager.setViewID(View.SCENARIO_ALLIANCES);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  908 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  909 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  911 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Alliances"), Colors.HOVER_GOLD));
/*  912 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/*  913 */             nElements.add(new MenuElement_HoverElement(nData));
/*  914 */             nData.clear();
/*      */             
/*  916 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  919 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  921 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get("DefensivePacts"), Images.defensivePact, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  924 */             ScenarioDefensiveList.activeCivID = 0;
/*  925 */             ScenarioDefensiveList.activeCivID2 = 0;
/*      */             
/*  927 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/*  928 */             Game.menuManager.setViewID(View.SCENARIO_DEFENSIVE);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  933 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  934 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  936 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DefensivePacts"), Colors.HOVER_GOLD));
/*  937 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.defensivePact, CFG.PADDING, 0));
/*  938 */             nElements.add(new MenuElement_HoverElement(nData));
/*  939 */             nData.clear();
/*      */             
/*  941 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  944 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  946 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get("NonAggressionPacts"), Images.nonAggression, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  949 */             ScenarioNonAggressionList.activeCivID = 0;
/*  950 */             ScenarioNonAggressionList.activeCivID2 = 0;
/*      */             
/*  952 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/*  953 */             Game.menuManager.setViewID(View.SCENARIO_NON_AGGRESSION);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  958 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  959 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  961 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("NonAggressionPacts"), Colors.HOVER_GOLD));
/*  962 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.nonAggression, CFG.PADDING, 0));
/*  963 */             nElements.add(new MenuElement_HoverElement(nData));
/*  964 */             nData.clear();
/*      */             
/*  966 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  969 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  971 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get("GuaranteeIndependence"), Images.guaranteeIndependence, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  974 */             ScenarioGuaranteeList.activeCivID = 0;
/*  975 */             ScenarioGuaranteeList.activeCivID2 = 0;
/*      */             
/*  977 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/*  978 */             Game.menuManager.setViewID(View.SCENARIO_GUARANTEE);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/*  983 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  984 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  986 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("GuaranteeIndependence"), Colors.HOVER_GOLD));
/*  987 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.guaranteeIndependence, CFG.PADDING, 0));
/*  988 */             nElements.add(new MenuElement_HoverElement(nData));
/*  989 */             nData.clear();
/*      */             
/*  991 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/*  994 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/*  996 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get("MilitaryAccess"), Images.militaryAccess, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/*  999 */             ScenarioMilitaryAccessList.activeCivID = 0;
/* 1000 */             ScenarioMilitaryAccessList.activeCivID2 = 0;
/*      */             
/* 1002 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/* 1003 */             Game.menuManager.setViewID(View.SCENARIO_MILITARY_ACCESS);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1008 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1009 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1011 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MilitaryAccess"), Colors.HOVER_GOLD));
/* 1012 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.militaryAccess, CFG.PADDING, 0));
/* 1013 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1014 */             nData.clear();
/*      */             
/* 1016 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/* 1019 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/* 1021 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get("Truces"), Images.truce, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/* 1024 */             ScenarioTrucesList.activeCivID = 0;
/* 1025 */             ScenarioTrucesList.activeCivID2 = 0;
/*      */             
/* 1027 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/* 1028 */             Game.menuManager.setViewID(View.SCENARIO_TRUCES);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1033 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1034 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1036 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Truces"), Colors.HOVER_GOLD));
/* 1037 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.truce, CFG.PADDING, 0));
/* 1038 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1039 */             nData.clear();
/*      */             
/* 1041 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/* 1044 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */     
/* 1046 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Diplomacy") + ": " + Game.lang.get(Game_Ages.getVassals()), Images.vassal, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */         {
/*      */           public void actionElement() {
/* 1049 */             ScenarioVassalsList.activeCivID = 0;
/* 1050 */             ScenarioVassalsList.activeCivID2 = 0;
/*      */             
/* 1052 */             ScenarioDiplomacy.goBackTo = View.SCENARIO_SETTINGS;
/* 1053 */             Game.menuManager.setViewID(View.SCENARIO_VASSALS);
/*      */           }
/*      */ 
/*      */           
/*      */           public void buildElementHover() {
/* 1058 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1059 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1061 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(Game_Ages.getVassals()), Colors.HOVER_GOLD));
/* 1062 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/* 1063 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1064 */             nData.clear();
/*      */             
/* 1066 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */           }
/*      */         });
/* 1069 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1089 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH2, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true, false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 1094 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 1095 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 1096 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateLanguage() {
/* 1101 */     super.updateLanguage();
/*      */     
/* 1103 */     getTitle().setText(Game.lang.get("ScenarioSettings"));
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioSettings.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */