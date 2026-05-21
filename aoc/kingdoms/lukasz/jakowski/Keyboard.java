/*      */ package aoc.kingdoms.lukasz.jakowski;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvinceNames;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceNamesManager;
/*      */ import aoc.kingdoms.lukasz.menu.ColorPicker;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiGames;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobby;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiLobbyCreate;
/*      */ import aoc.kingdoms.lukasz.menus.Multi.MultiPassword;
/*      */ import aoc.kingdoms.lukasz.menusEditor.CreateCiv;
/*      */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*      */ import aoc.kingdoms.lukasz.menusEditor.GameCivsEdit;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Provinces;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldCivs;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.World.InGame_Court_WorldSearch;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Encyclopedia;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Notifications;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Ranking;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_SaveGame;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioCreateAllianceList;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioPopulation_List;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioSettings;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Scenario_Calendar;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.Input;
/*      */ 
/*      */ public class Keyboard
/*      */ {
/*      */   public static boolean keyboardMode = false;
/*   38 */   public static String keyboardMessage = "";
/*      */   private static boolean keyboardSelectAll = false;
/*      */   private static String clipboardFallback = "";
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean keyboardVerticalLine = false;
/*      */ 
/*      */   
/*   45 */   public static int VERTICAL_LINE_UPDATE_TIME = 375;
/*   46 */   public static long verticalLineTime = CFG.currentTimeMillis;
/*      */   
/*      */   public static void updateKeyboardVerticalLine() {
/*   49 */     if (keyboardMode && verticalLineTime + VERTICAL_LINE_UPDATE_TIME < CFG.currentTimeMillis) {
/*   50 */       keyboardVerticalLine = !keyboardVerticalLine;
/*   51 */       verticalLineTime = CFG.currentTimeMillis;
/*      */     } 
/*      */   }
/*      */   public static Keyboard_Action keyboardAction;
/*      */   public static String getKeyboardVerticalLine() {
/*   56 */     return keyboardVerticalLine ? "|" : "";
/*      */   }
/*      */   
/*      */   public static void selectAll() {
/*      */     if (keyboardMode && keyboardMessage != null && keyboardMessage.length() > 0) {
/*      */       keyboardSelectAll = true;
/*      */     }
/*      */   }
/*      */   
/*      */   public static void clearSelectedTextForTyping() {
/*      */     if (keyboardSelectAll) {
/*      */       keyboardMessage = "";
/*      */       keyboardSelectAll = false;
/*      */     }
/*      */   }
/*      */   
/*      */   public static void clearSelection() {
/*      */     keyboardSelectAll = false;
/*      */   }
/*      */   
/*      */   public static void copySelection() {
/*      */     if (!keyboardMode) {
/*      */       return;
/*      */     }
/*      */     String text = (keyboardMessage == null) ? "" : keyboardMessage;
/*      */     clipboardFallback = text;
/*      */     try {
/*      */       Gdx.app.getClipboard().setContents(text);
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     }
/*      */   }
/*      */   
/*      */   public static void pasteClipboard() {
/*      */     if (!keyboardMode || keyboardAction == null) {
/*      */       return;
/*      */     }
/*      */     String text = clipboardFallback;
/*      */     try {
/*      */       String clipboardText = Gdx.app.getClipboard().getContents();
/*      */       if (clipboardText != null) {
/*      */         text = clipboardText;
/*      */       }
/*      */     } catch (Exception ex) {
/*      */       CFG.exceptionStack(ex);
/*      */     }
/*      */     text = sanitizeClipboardText(text);
/*      */     if (text.length() <= 0) {
/*      */       return;
/*      */     }
/*      */     clearSelectedTextForTyping();
/*      */     keyboardAction.actionType(text);
/*      */   }
/*      */   
/*      */   private static String sanitizeClipboardText(String text) {
/*      */     if (text == null) {
/*      */       return "";
/*      */     }
/*      */     StringBuilder out = new StringBuilder(text.length());
/*      */     for (int i = 0; i < text.length(); i++) {
/*      */       char c = text.charAt(i);
/*      */       if (c == '\r' || c == '\n' || c == '\t') {
/*      */         out.append(' ');
/*      */       } else if (!Character.isISOControl(c)) {
/*      */         out.append(c);
/*      */       }
/*      */     }
/*      */     return out.toString();
/*      */   }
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
/*   69 */   public static KeyboardActionType keyboardActionType = KeyboardActionType.NONE;
/*      */   
/*      */   public enum KeyboardActionType {
/*   72 */     NONE,
/*   73 */     SEARCH_GAMECIVS,
/*      */     
/*   75 */     GAMECIVS_EDIT,
/*   76 */     GAMECIVS_EDIT_NAME,
/*   77 */     GAMECIVS_EDIT_WIKI,
/*      */     
/*   79 */     CREATE_CIV_EDIT,
/*   80 */     CREATE_CIV_EDIT_NAME,
/*   81 */     CREATE_CIV_EDIT_WIKI,
/*      */     
/*   83 */     SEARCH_SCENARIO_CIVS,
/*   84 */     SEARCH_SCENARIO_CORES_CIVS,
/*   85 */     SEARCH_CIV_SELECT,
/*      */     
/*   87 */     CONSOLE,
/*   88 */     SAVE_NAME,
/*   89 */     SCENARIO_YEAR,
/*      */     
/*   91 */     SEARCH_COURT_PROVINCES,
/*   92 */     SEARCH_COURT_ALL_PROVINCES,
/*   93 */     SEARCH_COURT_ALL_CIVS,
/*      */     
/*   95 */     SEARCH_ENCYCLOPEDIA,
/*   96 */     SEARCH_RANKING,
/*      */     
/*   98 */     SEARCH_MULTI_GAMES,
/*      */     
/*  100 */     INGAME_RENAME_CIV,
/*  101 */     INGAME_RENAME_PROVINCE,
/*      */     
/*  103 */     INGAME_RULER_NAME,
/*      */     
/*  105 */     INGAME_ADVISOR_ADMINISTRATIVE_NAME,
/*  106 */     INGAME_ADVISOR_ECONOMIC_NAME,
/*  107 */     INGAME_ADVISOR_INNOVATION_NAME,
/*  108 */     INGAME_ADVISOR_MILITARY_NAME,
/*      */     
/*  110 */     SCENARIO_GOLD,
/*  111 */     SCENARIO_GOLD_RANDOM,
/*  112 */     SCENARIO_LEGACY,
/*  113 */     SCENARIO_LEGACY_RANDOM,
/*  114 */     SCENARIO_MANPOWER_PERC,
/*      */     
/*  116 */     SCENARIO_PROVINCE_POPULATION,
/*  117 */     SCENARIO_PROVINCE_ECONOMY,
/*  118 */     SCENARIO_PROVINCE_TAX_EFFICIENCY,
/*  119 */     SCENARIO_PROVINCE_MANPOWER,
/*      */     
/*  121 */     SCENARIO_CIV_POPULATION,
/*  122 */     SCENARIO_CIV_ECONOMY,
/*  123 */     SCENARIO_CIV_TAX_EFFICIENCY,
/*  124 */     SCENARIO_CIV_MANPOWER,
/*  125 */     SCENARIO_CIV_GOLD,
/*  126 */     SCENARIO_CIV_LEGACY,
/*  127 */     SCENARIO_CIV_AI_AGGRESSIVENESS,
/*  128 */     SCENARIO_CIV_NUKES,
/*      */     
/*  130 */     SCENARIO_CREATE_ALLIANCE_NAME,
/*  131 */     SCENARIO_CREATE_ALLIANCE_LEADER,
/*  132 */     SCENARIO_CREATE_ALLIANCE_FIRST_TIER,
/*  133 */     SCENARIO_CREATE_ALLIANCE_REST,
/*  134 */     SCENARIO_CREATE_ALLIANCE_FLAG,
/*      */ 
/*      */     
/*  137 */     SCENARIO_NAME,
/*  138 */     SCENARIO_AUTHOR,
/*  139 */     SCENARIO_TAG,
/*  140 */     SCENARIO_WIKI,
/*      */     
/*  142 */     LOBBY_NAME,
/*  143 */     LOBBY_MESSAGE,
/*  144 */     MULTI_CREATE_LOBBY_PASSWORD,
/*  145 */     MULTI_JOIN_LOBBY_PASSWORD,
/*      */     
/*  147 */     IN_GAME_MESSAGE,
/*      */     
/*  149 */     COLORPICKER;
/*      */   }
/*      */   
/*      */   public final void showKeyboard(KeyboardActionType actionType, String nMessage) {
/*  153 */     keyboardMode = true;
/*  154 */     keyboardMessage = nMessage;
/*      */     keyboardSelectAll = false;
/*      */     
/*  156 */     verticalLineTime = CFG.currentTimeMillis;
/*  157 */     keyboardVerticalLine = true;
/*  158 */     keyboardActionType = actionType;
/*      */     
/*  160 */     if (!CFG.isDesktop()) {
/*      */       try {
/*  162 */         Gdx.input.setOnscreenKeyboardVisible(true, Input.OnscreenKeyboardType.Default);
/*      */       }
/*  164 */       catch (Exception ex) {
/*  165 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */     
/*  169 */     switch (actionType) {
/*      */       case SEARCH_GAMECIVS:
/*  171 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  174 */               Keyboard.keyboardMessage += nChar;
/*  175 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/*  176 */               GameCivs.chosen_AlphabetCharachter = "";
/*  177 */               Game.menuManager.rebuildEditorGameCivs();
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  182 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  183 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  185 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  188 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/*  189 */               Game.menuManager.rebuildEditorGameCivs();
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  194 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/*  195 */               Game.menuManager.rebuildEditorGameCivs();
/*  196 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_COURT_ALL_CIVS:
/*  202 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  205 */               Keyboard.keyboardMessage += nChar;
/*  206 */               InGame_Court_WorldCivs.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  208 */               Game.menuManager.rebuildInGame_CourtSearchCivs();
/*  209 */               Game.menuManager.setVisibleInGame_Court(true);
/*  210 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  215 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  216 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  218 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  221 */               InGame_Court_WorldCivs.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  223 */               Game.menuManager.rebuildInGame_CourtSearchCivs();
/*  224 */               Game.menuManager.setVisibleInGame_Court(true);
/*  225 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  230 */               InGame_Court_WorldCivs.sSearch = Keyboard.keyboardMessage;
/*      */ 
/*      */               
/*  233 */               if (Game.menuManager.getVisibleInGame_Court()) {
/*  234 */                 Game.menuManager.rebuildInGame_CourtSearchCivs();
/*  235 */                 Game.menuManager.setVisibleInGame_Court(true);
/*  236 */                 InGame_Court.lTime = 0L;
/*      */               } 
/*      */               
/*  239 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_ENCYCLOPEDIA:
/*  245 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  248 */               Keyboard.keyboardMessage += nChar;
/*  249 */               InGame_Encyclopedia.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  251 */               Game.menuManager.rebuildInGame_Encyclopedia();
/*  252 */               InGame_Encyclopedia.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  257 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  258 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  260 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  263 */               InGame_Encyclopedia.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  265 */               Game.menuManager.rebuildInGame_Encyclopedia();
/*  266 */               InGame_Encyclopedia.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  271 */               InGame_Court_WorldSearch.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  273 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 15) {
/*  274 */                 InGame_Encyclopedia.sSearch = Keyboard.keyboardMessage;
/*      */                 
/*  276 */                 Game.menuManager.rebuildInGame_Encyclopedia();
/*  277 */                 InGame_Encyclopedia.lTime = 0L;
/*      */               } 
/*      */               
/*  280 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_RANKING:
/*  286 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  289 */               Keyboard.keyboardMessage += nChar;
/*  290 */               InGame_Ranking.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  292 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*  293 */               InGame_Ranking.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  298 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  299 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  301 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  304 */               InGame_Ranking.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  306 */               Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*  307 */               InGame_Ranking.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  312 */               InGame_Court_WorldSearch.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  314 */               if (Game.menuManager.getVisibleInGame_CurrentSituation_Ranking()) {
/*  315 */                 InGame_Ranking.sSearch = Keyboard.keyboardMessage;
/*      */                 
/*  317 */                 Game.menuManager.rebuildInGame_CurrentSituation_Ranking();
/*  318 */                 InGame_Ranking.lTime = 0L;
/*      */               } 
/*      */               
/*  321 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_MULTI_GAMES:
/*  327 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  330 */               Keyboard.keyboardMessage += nChar;
/*  331 */               MultiGames.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  333 */               Game.menuManager.rebuildMultiGames();
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  338 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  339 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  341 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  344 */               MultiGames.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  346 */               Game.menuManager.rebuildMultiGames();
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  351 */               InGame_Court_WorldSearch.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  353 */               MultiGames.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  355 */               Game.menuManager.rebuildMultiGames();
/*      */               
/*  357 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_COURT_ALL_PROVINCES:
/*  363 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  366 */               Keyboard.keyboardMessage += nChar;
/*  367 */               InGame_Court_WorldSearch.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  369 */               Game.menuManager.rebuildInGame_CourtSearch();
/*  370 */               Game.menuManager.setVisibleInGame_Court(true);
/*  371 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  376 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  377 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  379 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  382 */               InGame_Court_WorldSearch.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  384 */               Game.menuManager.rebuildInGame_CourtSearch();
/*  385 */               Game.menuManager.setVisibleInGame_Court(true);
/*  386 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  391 */               InGame_Court_WorldSearch.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  393 */               if (Game.menuManager.getVisibleInGame_Court()) {
/*  394 */                 Game.menuManager.rebuildInGame_CourtSearch();
/*  395 */                 Game.menuManager.setVisibleInGame_Court(true);
/*  396 */                 InGame_Court.lTime = 0L;
/*      */               } 
/*      */               
/*  399 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case INGAME_RENAME_PROVINCE:
/*  405 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  408 */               Keyboard.keyboardMessage += nChar;
/*  409 */               InGame_ProvinceInfo.renameProvince = Keyboard.keyboardMessage;
/*      */               
/*  411 */               if (InGame_ProvinceInfo.renameProvince.length() > 2) {
/*  412 */                 if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCitiesSize() > 0) {
/*  413 */                   Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCity(0).setCityName(InGame_ProvinceInfo.iProvinceID, InGame_ProvinceInfo.renameProvince);
/*      */                 } else {
/*  415 */                   Game.getProvince(InGame_ProvinceInfo.iProvinceID).setProvinceName(InGame_ProvinceInfo.renameProvince);
/*      */                   
/*  417 */                   Game.addSimpleTask(new Game.SimpleTask("rebuildProvNameData" + InGame_ProvinceInfo.iProvinceID, InGame_ProvinceInfo.iProvinceID)
/*      */                       {
/*      */                         public void update() {
/*  420 */                           ProvinceNamesManager.buildProvNameData(this.id, true);
/*      */                         }
/*      */                       });
/*      */                 } 
/*      */               }
/*      */               
/*  426 */               Game.menuManager.getInGame_ProvinceInfo_updateLanguage();
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  431 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  432 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  434 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  437 */               InGame_ProvinceInfo.renameProvince = Keyboard.keyboardMessage;
/*      */               
/*  439 */               if (InGame_ProvinceInfo.renameProvince.length() > 2) {
/*  440 */                 if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCitiesSize() > 0) {
/*  441 */                   Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCity(0).setCityName(InGame_ProvinceInfo.iProvinceID, InGame_ProvinceInfo.renameProvince);
/*      */                 } else {
/*  443 */                   Game.getProvince(InGame_ProvinceInfo.iProvinceID).setProvinceName(InGame_ProvinceInfo.renameProvince);
/*  444 */                   Game.addSimpleTask(new Game.SimpleTask("rebuildProvNameData" + InGame_ProvinceInfo.iProvinceID, InGame_ProvinceInfo.iProvinceID)
/*      */                       {
/*      */                         public void update() {
/*  447 */                           ProvinceNamesManager.buildProvNameData(this.id, true);
/*      */                         }
/*      */                       });
/*      */                 } 
/*      */               }
/*      */               
/*  453 */               Game.menuManager.getInGame_ProvinceInfo_updateLanguage();
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  458 */               InGame_ProvinceInfo.renameProvince = Keyboard.keyboardMessage;
/*      */               
/*  460 */               if (InGame_ProvinceInfo.renameProvince.length() > 2) {
/*  461 */                 if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCitiesSize() > 0) {
/*  462 */                   Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCity(0).setCityName(InGame_ProvinceInfo.iProvinceID, InGame_ProvinceInfo.renameProvince);
/*      */                 } else {
/*  464 */                   Game.getProvince(InGame_ProvinceInfo.iProvinceID).setProvinceName(InGame_ProvinceInfo.renameProvince);
/*  465 */                   Game.addSimpleTask(new Game.SimpleTask("rebuildProvNameData" + InGame_ProvinceInfo.iProvinceID, InGame_ProvinceInfo.iProvinceID)
/*      */                       {
/*      */                         public void update() {
/*  468 */                           ProvinceNamesManager.buildProvNameData(this.id, true);
/*      */                         }
/*      */                       });
/*      */                 } 
/*      */               }
/*      */               
/*  474 */               FBOProvinceNames.redrawnProvinceNames();
/*      */               
/*  476 */               Game.menuManager.getInGame_ProvinceInfo_updateLanguage();
/*      */               
/*  478 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case INGAME_RENAME_CIV:
/*  484 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  487 */               Keyboard.keyboardMessage += nChar;
/*  488 */               InGame_Civ.renameCiv = Keyboard.keyboardMessage;
/*      */               
/*  490 */               if (InGame_Civ.renameCiv.length() > 2) {
/*  491 */                 Game.getCiv(InGame_Civ.iActiveCivID).setCivName(InGame_Civ.renameCiv);
/*      */               }
/*      */               
/*  494 */               Game.menuManager.getInGame_Civ_updateLanguage();
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  499 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  500 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  502 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  505 */               InGame_Civ.renameCiv = Keyboard.keyboardMessage;
/*      */               
/*  507 */               if (InGame_Civ.renameCiv.length() > 2) {
/*  508 */                 Game.getCiv(InGame_Civ.iActiveCivID).setCivName(InGame_Civ.renameCiv);
/*      */               }
/*      */               
/*  511 */               Game.menuManager.getInGame_Civ_updateLanguage();
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  516 */               InGame_Civ.renameCiv = Keyboard.keyboardMessage;
/*      */               
/*  518 */               if (InGame_Civ.renameCiv.length() > 2) {
/*  519 */                 Game.getCiv(InGame_Civ.iActiveCivID).setCivName(InGame_Civ.renameCiv);
/*      */                 
/*  521 */                 Renderer.addSimpleTaskCivsNames(new Game.SimpleTask("" + InGame_Civ.iActiveCivID, InGame_Civ.iActiveCivID)
/*      */                     {
/*      */                       public void update() {
/*  524 */                         CivilizationRegionsManager.buildCivilizationsRegions_TextOver(this.id);
/*      */                       }
/*      */                     });
/*      */               } 
/*      */               
/*  529 */               Game.menuManager.getInGame_Civ_updateLanguage();
/*      */               
/*  531 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_COURT_PROVINCES:
/*  537 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  540 */               Keyboard.keyboardMessage += nChar;
/*  541 */               InGame_Court_Provinces.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  543 */               Game.menuManager.rebuildInGame_CourtProvinces();
/*  544 */               Game.menuManager.setVisibleInGame_Court(true);
/*  545 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  550 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  551 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  553 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  556 */               InGame_Court_Provinces.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  558 */               Game.menuManager.rebuildInGame_CourtProvinces();
/*  559 */               Game.menuManager.setVisibleInGame_Court(true);
/*  560 */               InGame_Court.lTime = 0L;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  565 */               InGame_Court_Provinces.sSearch = Keyboard.keyboardMessage;
/*      */               
/*  567 */               if (Game.menuManager.getVisibleInGame_Court()) {
/*  568 */                 Game.menuManager.rebuildInGame_CourtProvinces();
/*  569 */                 Game.menuManager.setVisibleInGame_Court(true);
/*  570 */                 InGame_Court.lTime = 0L;
/*      */               } 
/*      */               
/*  573 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CREATE_ALLIANCE_REST:
/*  579 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  582 */               Keyboard.keyboardMessage += nChar;
/*  583 */               ScenarioCreateAllianceList.sMessageRest = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  588 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  589 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  591 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  594 */               ScenarioCreateAllianceList.sMessageRest = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  599 */               ScenarioCreateAllianceList.sMessageRest = Keyboard.keyboardMessage;
/*      */               
/*  601 */               ScenarioCreateAllianceList.editAlliance.Name_Rest = ScenarioCreateAllianceList.sMessageRest;
/*  602 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CREATE_ALLIANCE_FIRST_TIER:
/*  608 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  611 */               Keyboard.keyboardMessage += nChar;
/*  612 */               ScenarioCreateAllianceList.sMessageFirstTier = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  617 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  618 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  620 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  623 */               ScenarioCreateAllianceList.sMessageFirstTier = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  628 */               ScenarioCreateAllianceList.sMessageFirstTier = Keyboard.keyboardMessage;
/*      */               
/*  630 */               ScenarioCreateAllianceList.editAlliance.Name_FirstTier = ScenarioCreateAllianceList.sMessageFirstTier;
/*  631 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CREATE_ALLIANCE_FLAG:
/*  637 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  640 */               Keyboard.keyboardMessage += nChar;
/*  641 */               ScenarioCreateAllianceList.sMessageFlag = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  646 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  647 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  649 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  652 */               ScenarioCreateAllianceList.sMessageFlag = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  657 */               ScenarioCreateAllianceList.sMessageFlag = Keyboard.keyboardMessage;
/*      */               
/*  659 */               ScenarioCreateAllianceList.editAlliance.FlagTag = ScenarioCreateAllianceList.sMessageFlag;
/*  660 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CREATE_ALLIANCE_LEADER:
/*  666 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  669 */               Keyboard.keyboardMessage += nChar;
/*  670 */               ScenarioCreateAllianceList.sMessageLeader = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  675 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  676 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  678 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  681 */               ScenarioCreateAllianceList.sMessageLeader = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  686 */               ScenarioCreateAllianceList.sMessageLeader = Keyboard.keyboardMessage;
/*      */               
/*  688 */               ScenarioCreateAllianceList.editAlliance.Name_Leader = ScenarioCreateAllianceList.sMessageLeader;
/*  689 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CREATE_ALLIANCE_NAME:
/*  695 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  698 */               Keyboard.keyboardMessage += nChar;
/*  699 */               ScenarioCreateAllianceList.sMessageName = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  704 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  705 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  707 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  710 */               ScenarioCreateAllianceList.sMessageName = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  715 */               ScenarioCreateAllianceList.sMessageName = Keyboard.keyboardMessage;
/*      */               
/*  717 */               ScenarioCreateAllianceList.editAlliance.Name_Alliance = ScenarioCreateAllianceList.sMessageName;
/*  718 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case IN_GAME_MESSAGE:
/*  724 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  727 */               Keyboard.keyboardMessage += nChar;
/*  728 */               InGame_Notifications.sMessage = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  733 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  734 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  736 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  739 */               InGame_Notifications.sMessage = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  744 */               InGame_Notifications.sMessage = Keyboard.keyboardMessage;
/*      */               
/*  746 */               if (InGame_Notifications.sMessage.length() > 0) {
/*  747 */                 SteamMultiManager.sendLobbyMessage_InGame(SteamMultiManager.lobbyData.lobbyID, InGame_Notifications.sMessage);
/*  748 */                 InGame_Notifications.sMessage = "";
/*  749 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  752 */               Game.menuManager.rebuildInGame_Notifications();
/*  753 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SAVE_NAME:
/*  759 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  762 */               Keyboard.keyboardMessage += nChar;
/*  763 */               InGame_SaveGame.sSaveName = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  768 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  769 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  771 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  774 */               InGame_SaveGame.sSaveName = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  779 */               InGame_SaveGame.sSaveName = Keyboard.keyboardMessage;
/*      */               
/*  781 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_YEAR:
/*  787 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  790 */               Keyboard.keyboardMessage += nChar;
/*  791 */               Scenario_Calendar.sYear = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  796 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  797 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  799 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  802 */               Scenario_Calendar.sYear = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  807 */               Scenario_Calendar.sYear = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/*  810 */                 int tYear = Integer.parseInt(Scenario_Calendar.sYear);
/*      */                 
/*  812 */                 Game_Calendar.currentYear = tYear;
/*  813 */               } catch (Exception ex) {
/*  814 */                 Scenario_Calendar.sYear = "" + Game_Calendar.currentYear;
/*      */               } 
/*      */               
/*  817 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_GOLD:
/*  823 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  826 */               Keyboard.keyboardMessage += nChar;
/*  827 */               ScenarioSettings.sGold = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  832 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  833 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  835 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  838 */               ScenarioSettings.sGold = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  843 */               ScenarioSettings.sGold = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/*  846 */                 int tYear = Integer.parseInt(ScenarioSettings.sGold);
/*      */                 
/*  848 */                 MapScenarios.scenarioEditorDetails.CivDefault_Gold = tYear;
/*  849 */               } catch (Exception ex) {
/*  850 */                 ScenarioSettings.sGold = "" + MapScenarios.scenarioEditorDetails.CivDefault_Gold;
/*      */               } 
/*      */               
/*  853 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_GOLD_RANDOM:
/*  859 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  862 */               Keyboard.keyboardMessage += nChar;
/*  863 */               ScenarioSettings.sGoldRandom = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  868 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  869 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  871 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  874 */               ScenarioSettings.sGoldRandom = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  879 */               ScenarioSettings.sGoldRandom = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/*  882 */                 int tYear = Integer.parseInt(ScenarioSettings.sGoldRandom);
/*      */                 
/*  884 */                 MapScenarios.scenarioEditorDetails.CivDefault_GoldRandom = tYear;
/*  885 */               } catch (Exception ex) {
/*  886 */                 ScenarioSettings.sGoldRandom = "" + MapScenarios.scenarioEditorDetails.CivDefault_GoldRandom;
/*      */               } 
/*      */               
/*  889 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_LEGACY:
/*  895 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  898 */               Keyboard.keyboardMessage += nChar;
/*  899 */               ScenarioSettings.sLegacy = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  904 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  905 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  907 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  910 */               ScenarioSettings.sLegacy = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  915 */               ScenarioSettings.sLegacy = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/*  918 */                 int tYear = Integer.parseInt(ScenarioSettings.sLegacy);
/*      */                 
/*  920 */                 MapScenarios.scenarioEditorDetails.CivDefault_Legacy = tYear;
/*  921 */               } catch (Exception ex) {
/*  922 */                 ScenarioSettings.sLegacy = "" + MapScenarios.scenarioEditorDetails.CivDefault_Legacy;
/*      */               } 
/*      */               
/*  925 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_LEGACY_RANDOM:
/*  931 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  934 */               Keyboard.keyboardMessage += nChar;
/*  935 */               ScenarioSettings.sLegacyRandom = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  940 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  941 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  943 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  946 */               ScenarioSettings.sLegacyRandom = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  951 */               ScenarioSettings.sLegacyRandom = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/*  954 */                 int tYear = Integer.parseInt(ScenarioSettings.sLegacyRandom);
/*      */                 
/*  956 */                 MapScenarios.scenarioEditorDetails.CivDefault_LegacyRandom = tYear;
/*  957 */               } catch (Exception ex) {
/*  958 */                 ScenarioSettings.sLegacyRandom = "" + MapScenarios.scenarioEditorDetails.CivDefault_LegacyRandom;
/*      */               } 
/*      */               
/*  961 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_MANPOWER_PERC:
/*  967 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*  970 */               Keyboard.keyboardMessage += nChar;
/*  971 */               ScenarioSettings.sManpower = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/*  976 */               if (Keyboard.keyboardMessage.length() > 1) {
/*  977 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/*  979 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*  982 */               ScenarioSettings.sManpower = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/*  987 */               ScenarioSettings.sManpower = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/*  990 */                 int tYear = Integer.parseInt(ScenarioSettings.sManpower);
/*      */                 
/*  992 */                 MapScenarios.scenarioEditorDetails.CivDefault_ManpowerPercentage = tYear;
/*  993 */               } catch (Exception ex) {
/*  994 */                 ScenarioSettings.sManpower = "" + MapScenarios.scenarioEditorDetails.CivDefault_ManpowerPercentage;
/*      */               } 
/*      */               
/*  997 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CIV_NUKES:
/* 1003 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1006 */               Keyboard.keyboardMessage += nChar;
/* 1007 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1010 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1012 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Nukes = tYear;
/* 1013 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1020 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1021 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1023 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1026 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1029 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1031 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Nukes = tYear;
/* 1032 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 1039 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1042 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1044 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Nukes = tYear;
/* 1045 */               } catch (Exception ex) {
/* 1046 */                 ScenarioPopulation_List.sPopulation = "0";
/*      */               } 
/*      */               
/* 1049 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CIV_LEGACY:
/* 1055 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1058 */               Keyboard.keyboardMessage += nChar;
/* 1059 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1062 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1064 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Legacy = tYear;
/* 1065 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1072 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1073 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1075 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1078 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1081 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1083 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Legacy = tYear;
/* 1084 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 1091 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1094 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1096 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Legacy = tYear;
/* 1097 */               } catch (Exception ex) {
/* 1098 */                 ScenarioPopulation_List.sPopulation = "0";
/*      */               } 
/*      */               
/* 1101 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CIV_AI_AGGRESSIVENESS:
/* 1107 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1110 */               Keyboard.keyboardMessage += nChar;
/* 1111 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1114 */                 int tYear = Integer.parseInt(ScenarioPopulation_List.sPopulation);
/*      */                 
/* 1116 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.v = tYear;
/* 1117 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1124 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1125 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1127 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1130 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1133 */                 int tYear = Integer.parseInt(ScenarioPopulation_List.sPopulation);
/*      */                 
/* 1135 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.v = tYear;
/* 1136 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 1143 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1146 */                 int tYear = Integer.parseInt(ScenarioPopulation_List.sPopulation);
/*      */                 
/* 1148 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.v = tYear;
/* 1149 */               } catch (Exception ex) {
/* 1150 */                 ScenarioPopulation_List.sPopulation = "0";
/*      */               } 
/*      */               
/* 1153 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CIV_GOLD:
/* 1159 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1162 */               Keyboard.keyboardMessage += nChar;
/* 1163 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1166 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1168 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Gold = tYear;
/* 1169 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1176 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1177 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1179 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1182 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1185 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1187 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Gold = tYear;
/* 1188 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 1195 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1198 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1200 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Gold = tYear;
/* 1201 */               } catch (Exception ex) {
/* 1202 */                 ScenarioPopulation_List.sPopulation = "0";
/*      */               } 
/*      */               
/* 1205 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CIV_MANPOWER:
/* 1211 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1214 */               Keyboard.keyboardMessage += nChar;
/* 1215 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1218 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1220 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Manpower = tYear;
/* 1221 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1228 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1229 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1231 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1234 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1237 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1239 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Manpower = tYear;
/* 1240 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 1247 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1250 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1252 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Manpower = tYear;
/* 1253 */               } catch (Exception ex) {
/* 1254 */                 ScenarioPopulation_List.sPopulation = "0";
/*      */               } 
/*      */               
/* 1257 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CIV_TAX_EFFICIENCY:
/* 1263 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1266 */               Keyboard.keyboardMessage += nChar;
/* 1267 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1270 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1272 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.TaxEff = tYear;
/* 1273 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1280 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1281 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1283 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1286 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1289 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1291 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.TaxEff = tYear;
/* 1292 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 1299 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1302 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1304 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.TaxEff = tYear;
/* 1305 */               } catch (Exception ex) {
/* 1306 */                 ScenarioPopulation_List.sPopulation = "0";
/*      */               } 
/*      */               
/* 1309 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CIV_ECONOMY:
/* 1315 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1318 */               Keyboard.keyboardMessage += nChar;
/* 1319 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1322 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1324 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Economy = tYear;
/* 1325 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1332 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1333 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1335 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1338 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1341 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1343 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Economy = tYear;
/* 1344 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 1351 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1354 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1356 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Economy = tYear;
/* 1357 */               } catch (Exception ex) {
/* 1358 */                 ScenarioPopulation_List.sPopulation = "0";
/*      */               } 
/*      */               
/* 1361 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_CIV_POPULATION:
/* 1367 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1370 */               Keyboard.keyboardMessage += nChar;
/* 1371 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1374 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1376 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Population = tYear;
/* 1377 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1384 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1385 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1387 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1390 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1393 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1395 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Population = tYear;
/* 1396 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 1403 */               ScenarioPopulation_List.sPopulation = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1406 */                 int tYear = Math.max(0, Integer.parseInt(ScenarioPopulation_List.sPopulation));
/*      */                 
/* 1408 */                 (Game.getCiv(ScenarioPopulation_List.iCivID)).scenarioEditorData.Population = tYear;
/* 1409 */               } catch (Exception ex) {
/* 1410 */                 ScenarioPopulation_List.sPopulation = "0";
/*      */               } 
/*      */               
/* 1413 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_PROVINCE_POPULATION:
/* 1419 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1422 */               Keyboard.keyboardMessage += nChar;
/* 1423 */               ScenarioSettings.sProvinceDefault_Population = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1428 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1429 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1431 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1434 */               ScenarioSettings.sProvinceDefault_Population = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1439 */               ScenarioSettings.sProvinceDefault_Population = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1442 */                 int tYear = Integer.parseInt(ScenarioSettings.sProvinceDefault_Population);
/*      */                 
/* 1444 */                 MapScenarios.scenarioEditorDetails.ProvinceDefault_Population = tYear;
/* 1445 */               } catch (Exception ex) {
/* 1446 */                 ScenarioSettings.sProvinceDefault_Population = "" + MapScenarios.scenarioEditorDetails.ProvinceDefault_Population;
/*      */               } 
/*      */               
/* 1449 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_PROVINCE_ECONOMY:
/* 1455 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1458 */               Keyboard.keyboardMessage += nChar;
/* 1459 */               ScenarioSettings.sProvinceDefault_Economy = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1464 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1465 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1467 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1470 */               ScenarioSettings.sProvinceDefault_Economy = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1475 */               ScenarioSettings.sProvinceDefault_Economy = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1478 */                 int tYear = Integer.parseInt(ScenarioSettings.sProvinceDefault_Economy);
/*      */                 
/* 1480 */                 MapScenarios.scenarioEditorDetails.ProvinceDefault_Economy = tYear;
/* 1481 */               } catch (Exception ex) {
/* 1482 */                 ScenarioSettings.sProvinceDefault_Economy = "" + MapScenarios.scenarioEditorDetails.ProvinceDefault_Economy;
/*      */               } 
/*      */               
/* 1485 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_PROVINCE_TAX_EFFICIENCY:
/* 1491 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1494 */               Keyboard.keyboardMessage += nChar;
/* 1495 */               ScenarioSettings.sProvinceDefault_TaxEfficiency = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1500 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1501 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1503 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1506 */               ScenarioSettings.sProvinceDefault_TaxEfficiency = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1511 */               ScenarioSettings.sProvinceDefault_TaxEfficiency = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1514 */                 int tYear = Integer.parseInt(ScenarioSettings.sProvinceDefault_TaxEfficiency);
/*      */                 
/* 1516 */                 MapScenarios.scenarioEditorDetails.ProvinceDefault_TaxEfficiency = tYear;
/* 1517 */               } catch (Exception ex) {
/* 1518 */                 ScenarioSettings.sProvinceDefault_TaxEfficiency = "" + MapScenarios.scenarioEditorDetails.ProvinceDefault_TaxEfficiency;
/*      */               } 
/*      */               
/* 1521 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_PROVINCE_MANPOWER:
/* 1527 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1530 */               Keyboard.keyboardMessage += nChar;
/* 1531 */               ScenarioSettings.sProvinceDefault_Manpower = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1536 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1537 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1539 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1542 */               ScenarioSettings.sProvinceDefault_Manpower = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1547 */               ScenarioSettings.sProvinceDefault_Manpower = Keyboard.keyboardMessage;
/*      */               
/*      */               try {
/* 1550 */                 int tYear = Integer.parseInt(ScenarioSettings.sProvinceDefault_Manpower);
/*      */                 
/* 1552 */                 MapScenarios.scenarioEditorDetails.ProvinceDefault_Manpower = tYear;
/* 1553 */               } catch (Exception ex) {
/* 1554 */                 ScenarioSettings.sProvinceDefault_Manpower = "" + MapScenarios.scenarioEditorDetails.ProvinceDefault_Manpower;
/*      */               } 
/*      */               
/* 1557 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case CREATE_CIV_EDIT:
/* 1563 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1566 */               Keyboard.keyboardMessage += nChar;
/* 1567 */               CreateCiv.nCiv.Tag = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1572 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1573 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1575 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1578 */               CreateCiv.nCiv.Tag = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1583 */               CreateCiv.nCiv.Tag = Keyboard.keyboardMessage;
/* 1584 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case GAMECIVS_EDIT:
/* 1590 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1593 */               Keyboard.keyboardMessage += nChar;
/* 1594 */               GameCivsEdit.nCiv.Tag = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1599 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1600 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1602 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1605 */               GameCivsEdit.nCiv.Tag = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1610 */               GameCivsEdit.nCiv.Tag = Keyboard.keyboardMessage;
/* 1611 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case GAMECIVS_EDIT_NAME:
/* 1617 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1620 */               Keyboard.keyboardMessage += nChar;
/* 1621 */               GameCivsEdit.nCiv.Name = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1626 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1627 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1629 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1632 */               GameCivsEdit.nCiv.Name = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1637 */               GameCivsEdit.nCiv.Name = Keyboard.keyboardMessage;
/* 1638 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case CREATE_CIV_EDIT_NAME:
/* 1644 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1647 */               Keyboard.keyboardMessage += nChar;
/* 1648 */               CreateCiv.nCiv.Name = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1653 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1654 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1656 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1659 */               CreateCiv.nCiv.Name = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1664 */               CreateCiv.nCiv.Name = Keyboard.keyboardMessage;
/* 1665 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case MULTI_CREATE_LOBBY_PASSWORD:
/* 1671 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1674 */               Keyboard.keyboardMessage += nChar;
/* 1675 */               MultiLobbyCreate.password = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1680 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1681 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1683 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1686 */               MultiLobbyCreate.password = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1691 */               MultiLobbyCreate.password = Keyboard.keyboardMessage;
/* 1692 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case MULTI_JOIN_LOBBY_PASSWORD:
/* 1698 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1701 */               Keyboard.keyboardMessage += nChar;
/* 1702 */               MultiPassword.password = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1707 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1708 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1710 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1713 */               MultiPassword.password = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1718 */               MultiPassword.password = Keyboard.keyboardMessage;
/* 1719 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case GAMECIVS_EDIT_WIKI:
/* 1725 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1728 */               Keyboard.keyboardMessage += nChar;
/* 1729 */               GameCivsEdit.nCiv.Wiki = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1734 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1735 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1737 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1740 */               GameCivsEdit.nCiv.Wiki = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1745 */               GameCivsEdit.nCiv.Wiki = Keyboard.keyboardMessage;
/* 1746 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case CREATE_CIV_EDIT_WIKI:
/* 1752 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1755 */               Keyboard.keyboardMessage += nChar;
/* 1756 */               CreateCiv.nCiv.Wiki = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1761 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1762 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1764 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1767 */               CreateCiv.nCiv.Wiki = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1772 */               CreateCiv.nCiv.Wiki = Keyboard.keyboardMessage;
/* 1773 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_SCENARIO_CIVS:
/* 1779 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1782 */               Keyboard.keyboardMessage += nChar;
/* 1783 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1784 */               GameCivs.chosen_AlphabetCharachter = "";
/* 1785 */               Game.menuManager.rebuildScenarioCivilizationsList();
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1790 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1791 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1793 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1796 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1797 */               Game.menuManager.rebuildScenarioCivilizationsList();
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1802 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1803 */               Game.menuManager.rebuildScenarioCivilizationsList();
/* 1804 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_SCENARIO_CORES_CIVS:
/* 1810 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1813 */               Keyboard.keyboardMessage += nChar;
/* 1814 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1815 */               GameCivs.chosen_AlphabetCharachter = "";
/* 1816 */               Game.menuManager.rebuildScenarioCoresList();
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1821 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1822 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1824 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1827 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1828 */               Game.menuManager.rebuildScenarioCoresList();
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1833 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1834 */               Game.menuManager.rebuildScenarioCoresList();
/* 1835 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SEARCH_CIV_SELECT:
/* 1841 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1844 */               Keyboard.keyboardMessage += nChar;
/* 1845 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1846 */               GameCivs.chosen_AlphabetCharachter = "";
/* 1847 */               Game.menuManager.rebuildEditorCivSelect();
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1852 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1853 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1855 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1858 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1859 */               Game.menuManager.rebuildEditorCivSelect();
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1864 */               GameCivs.sSearch = Keyboard.keyboardMessage;
/* 1865 */               Game.menuManager.rebuildEditorCivSelect();
/* 1866 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_NAME:
/* 1872 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1875 */               Keyboard.keyboardMessage += nChar;
/* 1876 */               ScenarioSettings.sName = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1881 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1882 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1884 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1887 */               ScenarioSettings.sName = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1892 */               ScenarioSettings.sName = Keyboard.keyboardMessage;
/* 1893 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case LOBBY_NAME:
/* 1899 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1902 */               Keyboard.keyboardMessage += nChar;
/* 1903 */               MultiLobbyCreate.sName = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1908 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1909 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1911 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1914 */               MultiLobbyCreate.sName = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1919 */               MultiLobbyCreate.sName = Keyboard.keyboardMessage;
/* 1920 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case LOBBY_MESSAGE:
/* 1926 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1929 */               Keyboard.keyboardMessage += nChar;
/* 1930 */               MultiLobby.sendMessage = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1935 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1936 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1938 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1941 */               MultiLobby.sendMessage = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1946 */               MultiLobby.sendMessage = Keyboard.keyboardMessage;
/* 1947 */               Keyboard.this.hideKeyboard();
/*      */               
/* 1949 */               if (MultiLobby.sendMessage.length() > 0) {
/* 1950 */                 SteamMultiManager.sendLobbyMessage(SteamMultiManager.lobbyData.lobbyID, MultiLobby.sendMessage);
/* 1951 */                 MultiLobby.sendMessage = "";
/*      */               } 
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case INGAME_RULER_NAME:
/* 1958 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1961 */               Keyboard.keyboardMessage += nChar;
/* 1962 */               (Game.getCiv(InGame_Court.iActiveCivID)).ruler.Name = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1967 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 1968 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 1970 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 1973 */               (Game.getCiv(InGame_Court.iActiveCivID)).ruler.Name = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 1978 */               (Game.getCiv(InGame_Court.iActiveCivID)).ruler.Name = Keyboard.keyboardMessage;
/* 1979 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case INGAME_ADVISOR_ADMINISTRATIVE_NAME:
/* 1985 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 1988 */               Keyboard.keyboardMessage += nChar;
/*      */               
/*      */               try {
/* 1991 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName = Keyboard.keyboardMessage;
/* 1992 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 1999 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 2000 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 2002 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*      */               try {
/* 2006 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName = Keyboard.keyboardMessage;
/* 2007 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/*      */               try {
/* 2015 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorAdministration.sName = Keyboard.keyboardMessage;
/* 2016 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 2020 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case INGAME_ADVISOR_ECONOMIC_NAME:
/* 2026 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 2029 */               Keyboard.keyboardMessage += nChar;
/*      */               
/*      */               try {
/* 2032 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName = Keyboard.keyboardMessage;
/* 2033 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 2040 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 2041 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 2043 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*      */               try {
/* 2047 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName = Keyboard.keyboardMessage;
/* 2048 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/*      */               try {
/* 2056 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorEconomy.sName = Keyboard.keyboardMessage;
/* 2057 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 2061 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case INGAME_ADVISOR_INNOVATION_NAME:
/* 2067 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 2070 */               Keyboard.keyboardMessage += nChar;
/*      */               
/*      */               try {
/* 2073 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName = Keyboard.keyboardMessage;
/* 2074 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 2081 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 2082 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 2084 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*      */               try {
/* 2088 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName = Keyboard.keyboardMessage;
/* 2089 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/*      */               try {
/* 2097 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorTechnology.sName = Keyboard.keyboardMessage;
/* 2098 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 2102 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case INGAME_ADVISOR_MILITARY_NAME:
/* 2108 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 2111 */               Keyboard.keyboardMessage += nChar;
/*      */               
/*      */               try {
/* 2114 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName = Keyboard.keyboardMessage;
/* 2115 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 2122 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 2123 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 2125 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/*      */               try {
/* 2129 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName = Keyboard.keyboardMessage;
/* 2130 */               } catch (Exception exception) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/*      */               try {
/* 2138 */                 (Game.getCiv(InGame_Court.iActiveCivID)).advisorMilitary.sName = Keyboard.keyboardMessage;
/* 2139 */               } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */               
/* 2143 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_AUTHOR:
/* 2149 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 2152 */               Keyboard.keyboardMessage += nChar;
/* 2153 */               ScenarioSettings.sAuthor = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 2158 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 2159 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 2161 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 2164 */               ScenarioSettings.sAuthor = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 2169 */               ScenarioSettings.sAuthor = Keyboard.keyboardMessage;
/* 2170 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_WIKI:
/* 2176 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 2179 */               Keyboard.keyboardMessage += nChar;
/* 2180 */               ScenarioSettings.sWiki = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 2185 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 2186 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 2188 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 2191 */               ScenarioSettings.sWiki = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 2196 */               ScenarioSettings.sWiki = Keyboard.keyboardMessage;
/* 2197 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case SCENARIO_TAG:
/* 2203 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/* 2206 */               Keyboard.keyboardMessage += nChar;
/* 2207 */               ScenarioSettings.sTag = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void delete() {
/* 2212 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 2213 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 2215 */                 Keyboard.keyboardMessage = "";
/*      */               } 
/*      */               
/* 2218 */               ScenarioSettings.sTag = Keyboard.keyboardMessage;
/*      */             }
/*      */ 
/*      */             
/*      */             public void save() {
/* 2223 */               ScenarioSettings.sTag = Keyboard.keyboardMessage;
/* 2224 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */       
/*      */       case COLORPICKER:
/* 2230 */         keyboardAction = new Keyboard_Action()
/*      */           {
/*      */             public void actionType(String nChar) {
/*      */               try {
/* 2234 */                 if (nChar.charAt(0) >= '0' && nChar.charAt(0) <= '9') {
/* 2235 */                   if (Keyboard.keyboardMessage.charAt(0) == '0') {
/* 2236 */                     Keyboard.keyboardMessage = nChar;
/*      */                   } else {
/*      */                     
/* 2239 */                     Keyboard.keyboardMessage += nChar;
/*      */                   } 
/*      */                   
/*      */                   try {
/* 2243 */                     if (Integer.parseInt(Keyboard.keyboardMessage) > 255) {
/* 2244 */                       Keyboard.keyboardMessage = "255";
/*      */                     }
/* 2246 */                   } catch (IllegalArgumentException e) {
/* 2247 */                     Keyboard.keyboardMessage = "255";
/*      */                   } 
/*      */                   
/* 2250 */                   Game.menuManager.getColorPicker(); switch (ColorPicker.activeRGB) {
/*      */                     case 0:
/* 2252 */                       (Game.menuManager.getColorPicker().getActiveColor()).r = Integer.parseInt(Keyboard.keyboardMessage) / 255.0F;
/*      */                       break;
/*      */                     case 1:
/* 2255 */                       (Game.menuManager.getColorPicker().getActiveColor()).g = Integer.parseInt(Keyboard.keyboardMessage) / 255.0F;
/*      */                       break;
/*      */                     case 2:
/* 2258 */                       (Game.menuManager.getColorPicker().getActiveColor()).b = Integer.parseInt(Keyboard.keyboardMessage) / 255.0F;
/*      */                       break;
/*      */                   } 
/*      */                   
/* 2262 */                   Game.menuManager.getColorPicker().RGBtoHSV(
/* 2263 */                       (int)((Game.menuManager.getColorPicker().getActiveColor()).r * 255.0F), 
/* 2264 */                       (int)((Game.menuManager.getColorPicker().getActiveColor()).g * 255.0F), 
/* 2265 */                       (int)((Game.menuManager.getColorPicker().getActiveColor()).b * 255.0F));
/*      */                   
/* 2267 */                   Game.menuManager.getColorPicker().getColorPickerAction().update();
/* 2268 */                   Game.menuManager.getColorPicker().updateRGBWidth();
/*      */                 } 
/* 2270 */               } catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
/*      */             }
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void delete() {
/* 2277 */               if (Keyboard.keyboardMessage.length() > 1) {
/* 2278 */                 Keyboard.keyboardMessage = Keyboard.keyboardMessage.substring(0, Keyboard.keyboardMessage.length() - 1);
/*      */               } else {
/* 2280 */                 Keyboard.keyboardMessage = "0";
/*      */               } 
/*      */               
/* 2283 */               Game.menuManager.getColorPicker(); switch (ColorPicker.activeRGB) {
/*      */                 case 0:
/* 2285 */                   (Game.menuManager.getColorPicker().getActiveColor()).r = Integer.parseInt(Keyboard.keyboardMessage) / 255.0F;
/*      */                   break;
/*      */                 case 1:
/* 2288 */                   (Game.menuManager.getColorPicker().getActiveColor()).g = Integer.parseInt(Keyboard.keyboardMessage) / 255.0F;
/*      */                   break;
/*      */                 case 2:
/* 2291 */                   (Game.menuManager.getColorPicker().getActiveColor()).b = Integer.parseInt(Keyboard.keyboardMessage) / 255.0F;
/*      */                   break;
/*      */               } 
/*      */               
/* 2295 */               Game.menuManager.getColorPicker().RGBtoHSV(
/* 2296 */                   (int)((Game.menuManager.getColorPicker().getActiveColor()).r * 255.0F), 
/* 2297 */                   (int)((Game.menuManager.getColorPicker().getActiveColor()).g * 255.0F), 
/* 2298 */                   (int)((Game.menuManager.getColorPicker().getActiveColor()).b * 255.0F));
/*      */               
/* 2300 */               Game.menuManager.getColorPicker().getColorPickerAction().update();
/* 2301 */               Game.menuManager.getColorPicker().updateRGBWidth();
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void save() {
/* 2307 */               Keyboard.this.hideKeyboard();
/*      */             }
/*      */           };
/*      */         return;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void hideKeyboard() {
/* 2318 */     if (keyboardMode) {
/*      */       try {
/* 2320 */         if (keyboardAction != null && keyboardActionType != KeyboardActionType.NONE) {
/* 2321 */           KeyboardActionType tempAction = keyboardActionType;
/* 2322 */           keyboardActionType = KeyboardActionType.NONE;
/*      */           
/* 2324 */           if (tempAction != KeyboardActionType.CONSOLE) {
/* 2325 */             keyboardAction.save();
/*      */           }
/*      */         } 
/* 2328 */       } catch (Exception ex) {
/* 2329 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/* 2332 */       keyboardMode = false;
/* 2333 */       keyboardMessage = "";
/*      */       keyboardSelectAll = false;
/* 2334 */       keyboardVerticalLine = false;
/*      */       
/* 2336 */       keyboardActionType = KeyboardActionType.NONE;
/*      */       
/* 2338 */       keyboardAction = new Keyboard_Action()
/*      */         {
/*      */           public void actionType(String nChar) {}
/*      */ 
/*      */ 
/*      */           
/*      */           public void delete() {}
/*      */ 
/*      */ 
/*      */           
/*      */           public void save() {}
/*      */         };
/* 2350 */       if (!CFG.isDesktop())
/*      */         try {
/* 2352 */           Gdx.input.setOnscreenKeyboardVisible(false);
/*      */         }
/* 2354 */         catch (Exception ex) {
/* 2355 */           CFG.exceptionStack(ex);
/*      */         }  
/*      */     } 
/*      */   }
/*      */   
/*      */   public static interface Keyboard_Action {
/*      */     void actionType(String param1String);
/*      */     
/*      */     void delete();
/*      */     
/*      */     void save();
/*      */   }
/*      */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\Keyboard.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
