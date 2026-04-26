/*      */ package aoc.kingdoms.lukasz.map.map;
/*      */ import aoc.kingdoms.lukasz.events.EventsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Budget;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.CharactersManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Missions.MissionTree;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*      */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*      */ import aoc.kingdoms.lukasz.map.BonusesManager;
/*      */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.RulersManager;
/*      */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationAdvisorsPool;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationGeneralsPool;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorder;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadScenario;
/*      */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*      */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioSettings;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.utils.Json;
/*      */ import com.badlogic.gdx.utils.JsonValue;
/*      */ import com.codedisaster.steamworks.SteamUGC;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class MapScenarios {
/*   60 */   public List<String> lScenarios_TagsList = new ArrayList<>(); public int SCENARIOS_SIZE;
/*   61 */   public List<Image> lScenarios_Preview = new ArrayList<>();
/*      */   
/*   63 */   public String sActiveScenarioTag = "";
/*      */ 
/*      */   
/*      */   public boolean scenarioEditor_isCampaign = false;
/*      */   
/*   68 */   public List<Integer> editorProvinceReligion = new ArrayList<>();
/*      */ 
/*      */   
/*      */   public static class Details
/*      */   {
/*      */     public String Name;
/*      */     
/*      */     public String Author;
/*      */     
/*      */     public int Civs;
/*      */     
/*      */     public int Age;
/*      */     
/*      */     public int Day;
/*      */     public int Month;
/*      */     public int Year;
/*      */     public boolean Campaign = false;
/*   85 */     public int CivDefault_Gold = 100;
/*   86 */     public int CivDefault_GoldRandom = 50;
/*   87 */     public int CivDefault_Legacy = 100;
/*   88 */     public int CivDefault_LegacyRandom = 50;
/*   89 */     public int CivDefault_ManpowerPercentage = 60;
/*   90 */     public int CivDefault_Technology = -1;
/*      */     
/*   92 */     public int ProvinceDefault_Population = 200000;
/*   93 */     public int ProvinceDefault_Economy = 10;
/*   94 */     public int ProvinceDefault_TaxEfficiency = 10;
/*   95 */     public int ProvinceDefault_Manpower = 3;
/*      */     
/*   97 */     public int HoursPerTurn = 24;
/*      */   }
/*      */   
/*  100 */   public List<Details> details = new ArrayList<>();
/*      */ 
/*      */ 
/*      */   
/*      */   public final void loadScenarios(boolean updateDefaultScenario) {
/*  105 */     if (!updateDefaultScenario) {
/*  106 */       clearScenarios();
/*      */     }
/*      */     
/*  109 */     List<String> tempScenarios_TagsList = new ArrayList<>();
/*  110 */     List<Details> tempDetails = new ArrayList<>();
/*      */     
/*  112 */     if (CFG.isDesktop()) {
/*      */       try {
/*  114 */         FileHandle[] files; if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "Scenarios.txt").exists()) {
/*      */           
/*  116 */           FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "Scenarios.txt");
/*  117 */           String tempT = tempFileT.readString();
/*  118 */           String[] tagsSPLITED = tempT.split(";");
/*      */ 
/*      */           
/*  121 */           for (int j = 0, k = tagsSPLITED.length; j < k; j++) {
/*  122 */             Json json = new Json();
/*      */             
/*  124 */             FileHandle file = null;
/*      */             int a;
/*  126 */             for (a = 0; a < SteamManager.modsFoldersSize; a++) {
/*  127 */               if (FileManager.IS_MAC) {
/*  128 */                 if (Gdx.files.external((String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tagsSPLITED[j] + "/" + "Details.json").exists()) {
/*  129 */                   file = Gdx.files.external((String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tagsSPLITED[j] + "/" + "Details.json");
/*      */                   
/*      */                   break;
/*      */                 } 
/*  133 */               } else if (Gdx.files.internal((String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tagsSPLITED[j] + "/" + "Details.json").exists()) {
/*  134 */                 file = Gdx.files.internal((String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tagsSPLITED[j] + "/" + "Details.json");
/*      */                 
/*      */                 break;
/*      */               } 
/*      */             } 
/*      */             
/*  140 */             if (file == null) {
/*  141 */               for (a = 0; a < SteamManager.itemsInstalledSize; a++) {
/*  142 */                 if (Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(a)).getFolder() + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tagsSPLITED[j] + "/" + "Details.json").exists()) {
/*  143 */                   file = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(a)).getFolder() + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tagsSPLITED[j] + "/" + "Details.json");
/*      */                   
/*      */                   break;
/*      */                 } 
/*      */               } 
/*      */             }
/*      */             try {
/*  150 */               if (file == null) {
/*  151 */                 file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tagsSPLITED[j] + "/" + "Details.json");
/*      */               }
/*  153 */             } catch (Exception ex) {
/*  154 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */             
/*  157 */             if (file != null && file.exists()) {
/*  158 */               tempScenarios_TagsList.add(tagsSPLITED[j]);
/*  159 */               tempDetails.add((Details)json.fromJson(Details.class, file));
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/*  164 */         int listBegin = tempScenarios_TagsList.size();
/*      */ 
/*      */         
/*  167 */         if (FileManager.IS_MAC) {
/*  168 */           files = Gdx.files.external("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/").list();
/*      */         } else {
/*  170 */           files = Gdx.files.internal("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/").list();
/*      */         } 
/*      */         
/*  173 */         for (FileHandle file : files) {
/*  174 */           if (!tempScenarios_TagsList.contains(file.name())) {
/*  175 */             tempScenarios_TagsList.add(file.name());
/*      */           }
/*      */         } 
/*      */         int i;
/*  179 */         for (i = 0; i < SteamManager.modsFoldersSize; i++) {
/*  180 */           if (FileManager.IS_MAC) {
/*  181 */             files = Gdx.files.external((String)SteamManager.modsFolders.get(i) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/").list();
/*      */           } else {
/*  183 */             files = Gdx.files.internal((String)SteamManager.modsFolders.get(i) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/").list();
/*      */           } 
/*      */           
/*  186 */           for (FileHandle file : files) {
/*  187 */             if (!tempScenarios_TagsList.contains(file.name())) {
/*  188 */               tempScenarios_TagsList.add(file.name());
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/*  193 */         for (i = 0; i < SteamManager.itemsInstalledSize; i++) {
/*  194 */           files = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/").list();
/*      */           
/*  196 */           for (FileHandle file : files) {
/*  197 */             if (!tempScenarios_TagsList.contains(file.name())) {
/*  198 */               tempScenarios_TagsList.add(file.name());
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/*      */         int iSize;
/*  204 */         for (i = listBegin, iSize = tempScenarios_TagsList.size(); i < iSize; i++) {
/*      */           try {
/*  206 */             Json json = new Json();
/*      */             
/*  208 */             FileHandle file2 = null;
/*      */             int a;
/*  210 */             for (a = 0; a < SteamManager.modsFoldersSize; a++) {
/*  211 */               if (FileManager.IS_MAC) {
/*  212 */                 if (Gdx.files.external((String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)tempScenarios_TagsList.get(i) + "/" + "Details.json").exists()) {
/*  213 */                   file2 = Gdx.files.external((String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)tempScenarios_TagsList.get(i) + "/" + "Details.json");
/*      */                   
/*      */                   break;
/*      */                 } 
/*  217 */               } else if (Gdx.files.internal((String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)tempScenarios_TagsList.get(i) + "/" + "Details.json").exists()) {
/*  218 */                 CFG.LOG("" + (String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)tempScenarios_TagsList.get(i) + "/" + "Details.json");
/*  219 */                 file2 = Gdx.files.internal((String)SteamManager.modsFolders.get(a) + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)tempScenarios_TagsList.get(i) + "/" + "Details.json");
/*      */                 
/*      */                 break;
/*      */               } 
/*      */             } 
/*      */             
/*  225 */             if (file2 == null) {
/*  226 */               for (a = 0; a < SteamManager.itemsInstalledSize; a++) {
/*  227 */                 if (Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(a)).getFolder() + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)tempScenarios_TagsList.get(i) + "/" + "Details.json").exists()) {
/*  228 */                   file2 = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(a)).getFolder() + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)tempScenarios_TagsList.get(i) + "/" + "Details.json");
/*      */                   
/*      */                   break;
/*      */                 } 
/*      */               } 
/*      */             }
/*      */             try {
/*  235 */               if (file2 == null) {
/*  236 */                 file2 = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)tempScenarios_TagsList.get(i) + "/" + "Details.json");
/*      */               }
/*  238 */             } catch (Exception ex) {
/*  239 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */             
/*  242 */             if (file2 != null && file2.exists()) {
/*  243 */               tempDetails.add((Details)json.fromJson(Details.class, file2));
/*      */             }
/*  245 */           } catch (Exception ex) {
/*  246 */             tempScenarios_TagsList.remove(i--);
/*  247 */             iSize = tempScenarios_TagsList.size();
/*  248 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*  251 */       } catch (Exception ex) {
/*  252 */         CFG.exceptionStack(ex);
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  257 */       FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "Scenarios.txt");
/*  258 */       String tempT = tempFileT.readString();
/*  259 */       String[] tagsSPLITED = tempT.split(";");
/*      */ 
/*      */       
/*  262 */       for (int i = 0, iSize = tagsSPLITED.length; i < iSize; i++) {
/*      */         try {
/*  264 */           Json json = new Json();
/*  265 */           FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + tagsSPLITED[i] + "/" + "Details.json");
/*      */           
/*  267 */           tempScenarios_TagsList.add(tagsSPLITED[i]);
/*  268 */           tempDetails.add((Details)json.fromJson(Details.class, file));
/*  269 */         } catch (Exception ex) {
/*  270 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  276 */     while (tempScenarios_TagsList.size() > 0) {
/*  277 */       int nAdd = 0;
/*      */       
/*  279 */       for (int i = 1; i < tempScenarios_TagsList.size(); i++) {
/*  280 */         if (((Details)tempDetails.get(nAdd)).Year < ((Details)tempDetails.get(i)).Year) {
/*  281 */           nAdd = i;
/*      */         }
/*      */       } 
/*      */       
/*  285 */       this.lScenarios_TagsList.add(tempScenarios_TagsList.get(nAdd));
/*  286 */       tempScenarios_TagsList.remove(nAdd);
/*      */       
/*  288 */       this.details.add(tempDetails.get(nAdd));
/*  289 */       tempDetails.remove(nAdd);
/*      */     } 
/*      */     
/*  292 */     this.SCENARIOS_SIZE = this.lScenarios_TagsList.size();
/*      */     
/*  294 */     if (updateDefaultScenario) {
/*  295 */       Game.updateDaultScenarioID();
/*      */     }
/*      */     
/*  298 */     loadPreviews();
/*      */     
/*  300 */     tempScenarios_TagsList.clear();
/*  301 */     tempDetails.clear();
/*      */   }
/*      */   
/*      */   public final void clearScenarios() {
/*  305 */     this.lScenarios_TagsList.clear();
/*  306 */     this.details.clear();
/*  307 */     this.SCENARIOS_SIZE = 0;
/*      */   }
/*      */   
/*      */   public final void loadPreviews() {
/*  311 */     if (this.lScenarios_Preview.size() > 0) {
/*  312 */       for (int j = 0; j < this.lScenarios_Preview.size(); j++) {
/*  313 */         ((Image)this.lScenarios_Preview.get(j)).dispose();
/*  314 */         this.lScenarios_Preview.set(j, null);
/*      */       } 
/*      */       
/*  317 */       this.lScenarios_Preview.clear();
/*      */     } 
/*      */     
/*  320 */     for (int i = 0; i < this.lScenarios_TagsList.size(); i++) {
/*      */       try {
/*  322 */         if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(i) + "/" + "previewSpecial.png").exists()) {
/*  323 */           this.lScenarios_Preview.add(new Image(ImageManager.loadTexture_RGB888("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(i) + "/" + "previewSpecial.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*      */         } else {
/*      */           
/*  326 */           this.lScenarios_Preview.add(new Image(ImageManager.loadTexture_RGB888("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(i) + "/" + "preview.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*      */         } 
/*  328 */       } catch (Exception ex) {
/*  329 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  336 */   public static Details scenarioEditorDetails = new Details();
/*      */   
/*      */   public final void saveScenario_1() {
/*  339 */     Details nDetails = new Details();
/*      */     
/*  341 */     nDetails.Name = ScenarioSettings.sName;
/*  342 */     nDetails.Author = ScenarioSettings.sAuthor;
/*  343 */     nDetails.Day = Game_Calendar.currentDay;
/*  344 */     nDetails.Month = Game_Calendar.currentMonth;
/*  345 */     nDetails.Year = Game_Calendar.currentYear;
/*  346 */     nDetails.Civs = Game.getCivsSize() - 1;
/*  347 */     nDetails.Age = Game.gameAges.getAgeOfYear(Game_Calendar.currentYear);
/*  348 */     nDetails.Campaign = this.scenarioEditor_isCampaign;
/*      */     
/*  350 */     nDetails.CivDefault_Gold = scenarioEditorDetails.CivDefault_Gold;
/*  351 */     nDetails.CivDefault_GoldRandom = scenarioEditorDetails.CivDefault_GoldRandom;
/*  352 */     nDetails.CivDefault_Legacy = scenarioEditorDetails.CivDefault_Legacy;
/*  353 */     nDetails.CivDefault_LegacyRandom = scenarioEditorDetails.CivDefault_LegacyRandom;
/*  354 */     nDetails.CivDefault_ManpowerPercentage = scenarioEditorDetails.CivDefault_ManpowerPercentage;
/*  355 */     nDetails.CivDefault_Technology = scenarioEditorDetails.CivDefault_Technology;
/*  356 */     nDetails.HoursPerTurn = scenarioEditorDetails.HoursPerTurn;
/*      */     
/*  358 */     nDetails.ProvinceDefault_Population = scenarioEditorDetails.ProvinceDefault_Population;
/*  359 */     nDetails.ProvinceDefault_Economy = scenarioEditorDetails.ProvinceDefault_Economy;
/*  360 */     nDetails.ProvinceDefault_TaxEfficiency = scenarioEditorDetails.ProvinceDefault_TaxEfficiency;
/*  361 */     nDetails.ProvinceDefault_Manpower = scenarioEditorDetails.ProvinceDefault_Manpower;
/*      */     
/*  363 */     Json json = SaveManager.getJson();
/*      */     
/*  365 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Details.json");
/*  366 */     file.writeString(json.prettyPrint(nDetails), false);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveScenario_2() {}
/*      */ 
/*      */   
/*      */   public final void saveScenario_3() {
/*  374 */     SaveManager.saveScenarioDetails();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveScenario_4() {}
/*      */ 
/*      */   
/*      */   public final void saveScenario_5() {
/*  382 */     SaveManager.saveScenarioDetailsProvinces();
/*      */   }
/*      */   
/*      */   public final void saveScenario_6() {
/*  386 */     saveWasteland();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveScenario_7() {}
/*      */ 
/*      */   
/*      */   public final void saveScenario_8() {
/*  394 */     SaveManager.saveScenarioArmies();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveScenario_9() {}
/*      */ 
/*      */   
/*      */   public final void saveScenario_10() {
/*  402 */     SaveManager.saveScenarioBuildings();
/*      */   }
/*      */   
/*      */   public final void saveScenario_11() {
/*  406 */     SaveManager.saveScenariosList();
/*      */   }
/*      */   
/*      */   public final void saveScenario_12() {
/*  410 */     SaveManager.saveScenarioAlliances();
/*      */   }
/*      */   
/*      */   public final void saveScenario_13() {
/*  414 */     SaveManager.saveScenarioRelations();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveScenario_14() {}
/*      */ 
/*      */   
/*      */   public final void saveScenario_15() {
/*  422 */     SaveManager.saveScenarioGuarantee();
/*      */   }
/*      */   
/*      */   public final void saveScenario_16() {
/*  426 */     SaveManager.saveScenarioDefensive();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveScenario_17() {}
/*      */ 
/*      */   
/*      */   public final void saveScenario_18() {
/*  434 */     SaveManager.saveScenarioMilitaryAccess();
/*      */   }
/*      */   
/*      */   public final void saveScenario_19() {
/*  438 */     SaveManager.saveScenarioNonAggression();
/*      */   }
/*      */   
/*      */   public final void saveScenario_20() {
/*  442 */     SaveManager.saveScenarioTruces();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveScenario_21() {}
/*      */ 
/*      */   
/*      */   public final void saveScenario_22() {
/*  450 */     SaveManager.saveScenarioAlliancesSpecial();
/*      */   }
/*      */   
/*      */   public final void saveScenario_23() {
/*  454 */     SaveManager.saveScenarioCores();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveScenario_24() {}
/*      */ 
/*      */   
/*      */   public final void saveScenario_25() {
/*  462 */     SaveManager.saveScenarioReligion();
/*  463 */     Game.mapScenarios.editorProvinceReligion.clear();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  468 */   public static int DEFAULT_VALUE = -2;
/*      */ 
/*      */   
/*      */   public static class ScenarioCivData
/*      */   {
/*      */     public String CivTAG;
/*      */     
/*      */     public int CivID;
/*      */     public int PCID;
/*      */     public int CPID;
/*  478 */     public int Gold = MapScenarios.DEFAULT_VALUE;
/*  479 */     public int Legacy = MapScenarios.DEFAULT_VALUE;
/*  480 */     public int TechnologyID = MapScenarios.DEFAULT_VALUE;
/*      */     
/*  482 */     public int Population = 0;
/*  483 */     public int Economy = 0;
/*      */     
/*  485 */     public int TaxEff = 0;
/*  486 */     public int Manpower = 0;
/*      */ 
/*      */     
/*  489 */     public int CCL = 0;
/*      */ 
/*      */     
/*  492 */     public int MAL = 0;
/*      */ 
/*      */     
/*  495 */     public int MAGL = 0;
/*      */ 
/*      */     
/*  498 */     public int SCL = 0;
/*      */ 
/*      */     
/*  501 */     public int NRL = 0;
/*      */     
/*  503 */     public int Nukes = 0;
/*      */ 
/*      */     
/*  506 */     public int v = 0;
/*      */   }
/*      */   
/*      */   public static class ScenarioCivDataSerializer
/*      */     implements Json.Serializer<ScenarioCivData>
/*      */   {
/*      */     public void write(Json json, MapScenarios.ScenarioCivData data, Class knownType) {
/*  513 */       json.writeObjectStart();
/*  514 */       json.writeValue("CivTAG", data.CivTAG);
/*  515 */       json.writeValue("CivID", Integer.valueOf(data.CivID));
/*  516 */       json.writeValue("PCID", Integer.valueOf(data.PCID));
/*  517 */       json.writeValue("CPID", Integer.valueOf(data.CPID));
/*      */       
/*  519 */       if (data.Gold != MapScenarios.DEFAULT_VALUE) json.writeValue("Gold", Integer.valueOf(data.Gold)); 
/*  520 */       if (data.Legacy != MapScenarios.DEFAULT_VALUE) json.writeValue("Legacy", Integer.valueOf(data.Legacy)); 
/*  521 */       if (data.TechnologyID != MapScenarios.DEFAULT_VALUE) json.writeValue("TechnologyID", Integer.valueOf(data.TechnologyID));
/*      */       
/*  523 */       if (data.Population != 0) json.writeValue("Population", Integer.valueOf(data.Population)); 
/*  524 */       if (data.Economy != 0) json.writeValue("Economy", Integer.valueOf(data.Economy)); 
/*  525 */       if (data.TaxEff != 0) json.writeValue("TaxEff", Integer.valueOf(data.TaxEff)); 
/*  526 */       if (data.Manpower != 0) json.writeValue("Manpower", Integer.valueOf(data.Manpower));
/*      */       
/*  528 */       if (data.CCL != 0) json.writeValue("CCL", Integer.valueOf(data.CCL)); 
/*  529 */       if (data.MAL != 0) json.writeValue("MAL", Integer.valueOf(data.MAL)); 
/*  530 */       if (data.MAGL != 0) json.writeValue("MAGL", Integer.valueOf(data.MAGL)); 
/*  531 */       if (data.SCL != 0) json.writeValue("SCL", Integer.valueOf(data.SCL));
/*      */       
/*  533 */       if (data.NRL != 0) json.writeValue("NRL", Integer.valueOf(data.NRL)); 
/*  534 */       if (data.Nukes != 0) json.writeValue("Nukes", Integer.valueOf(data.Nukes));
/*      */       
/*  536 */       if (data.v != 0) json.writeValue("v", Integer.valueOf(data.v));
/*      */       
/*  538 */       json.writeObjectEnd();
/*      */     }
/*      */ 
/*      */     
/*      */     public MapScenarios.ScenarioCivData read(Json json, JsonValue jsonData, Class type) {
/*  543 */       MapScenarios.ScenarioCivData out = new MapScenarios.ScenarioCivData();
/*      */       
/*  545 */       return out;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class ScenarioCivData_Provinces
/*      */   {
/*      */     public int[] Provinces;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class ScenarioCoresData
/*      */   {
/*      */     public int id;
/*      */ 
/*      */     
/*      */     public List<Integer> Cores;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class ScenarioReligionData
/*      */   {
/*      */     public int id;
/*      */     
/*      */     public int rel;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void saveWasteland() {
/*  576 */     FileHandle fileWrite = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Wasteland.txt");
/*  577 */     fileWrite.writeString("", false);
/*      */     
/*  579 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  580 */       if (Game.getProvince(i).getWasteland() >= 0) {
/*  581 */         fileWrite.writeString(i + ";", true);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void loadWasteland() {
/*      */     try {
/*  588 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Wasteland.txt").exists()) {
/*  589 */         FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Wasteland.txt");
/*  590 */         String tempT = tempFileT.readString();
/*      */         
/*  592 */         if (tempT.length() > 0) {
/*  593 */           String[] tagsSPLITED = tempT.split(";");
/*      */           
/*  595 */           for (int i = 0, iSize = tagsSPLITED.length; i < iSize; i++) {
/*  596 */             Game.getProvince(Integer.parseInt(tagsSPLITED[i])).setWasteland(0);
/*      */           }
/*      */           
/*  599 */           tagsSPLITED = null;
/*      */         } 
/*      */       } 
/*  602 */     } catch (Exception ex) {
/*  603 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final List<Civilization> loadCivilizations(boolean nEditor) {
/*  610 */     List<Civilization> lCivs = new ArrayList<>();
/*      */ 
/*      */     
/*  613 */     lCivs.add(Game.getNeutralCivilization());
/*  614 */     ((Civilization)lCivs.get(0)).iCivID = 0;
/*      */     
/*      */     try {
/*      */       FileHandle fileList;
/*      */       
/*  619 */       if (Game.settingsManager.LANGUAGE_TAG == null || Game.settingsManager.LANGUAGE_TAG
/*  620 */         .length() == 0 || 
/*  621 */         !FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Data_" + Game.settingsManager.LANGUAGE_TAG + ".json").exists()) {
/*      */         
/*  623 */         fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Data.json");
/*      */       } else {
/*      */         
/*  626 */         fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Data_" + Game.settingsManager.LANGUAGE_TAG + ".json");
/*      */       } 
/*      */       
/*  629 */       Json json = new Json();
/*  630 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  632 */       int tCivID = 1;
/*      */       
/*  634 */       for (JsonValue jValue : tempArrayData) {
/*  635 */         ScenarioCivData tempData = (ScenarioCivData)json.readValue(ScenarioCivData.class, jValue);
/*      */         
/*  637 */         Game.LoadCivilizationData civData = Game.loadCivilization(tempData.CivTAG);
/*      */         
/*  639 */         lCivs.add(new Civilization(tCivID, tempData.CivTAG, tempData.PCID, civData.iR, civData.iG, civData.iB, tempData.CPID, civData.ReligionID, civData.GroupID, true));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  646 */         ((Civilization)lCivs.get(tCivID)).scenarioEditorData = tempData;
/*      */         
/*  648 */         tCivID++;
/*  649 */         tempData = null;
/*      */       } 
/*      */       
/*  652 */       tempArrayData.clear();
/*  653 */       tempArrayData = null;
/*  654 */     } catch (Exception ex) {
/*  655 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  659 */       this.sActiveScenarioTag = this.lScenarios_TagsList.get(Game.scenarioID);
/*  660 */     } catch (Exception ex) {
/*  661 */       this.sActiveScenarioTag = "";
/*      */     } 
/*      */     
/*  664 */     return lCivs;
/*      */   }
/*      */   
/*      */   public final void loadCivilizationsProvinces() {
/*      */     try {
/*  669 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "DataProvinces.json");
/*      */       
/*  671 */       Json json = new Json();
/*  672 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  674 */       int tCivID = 1;
/*      */       
/*  676 */       for (JsonValue jValue : tempArrayData) {
/*  677 */         ScenarioCivData_Provinces tempData = (ScenarioCivData_Provinces)json.readValue(ScenarioCivData_Provinces.class, jValue);
/*      */         
/*  679 */         for (int i = 0, iSize = tempData.Provinces.length; i < iSize; i++) {
/*  680 */           Game.getProvince(tempData.Provinces[i]).setCivID_LoadScenario(tCivID);
/*      */         }
/*      */         
/*  683 */         tCivID++;
/*      */       } 
/*      */       
/*  686 */       tempArrayData.clear();
/*  687 */       tempArrayData = null;
/*  688 */     } catch (Exception ex) {
/*  689 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void loadCores() {
/*      */     try {
/*  697 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Cores.json").exists()) {
/*  698 */         FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Cores.json");
/*      */         
/*  700 */         Json json = new Json();
/*  701 */         ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */         
/*  703 */         for (JsonValue jValue : tempArrayData) {
/*  704 */           ScenarioCoresData tempData = (ScenarioCoresData)json.readValue(ScenarioCoresData.class, jValue);
/*      */           
/*  706 */           if (tempData.id >= 0 && tempData.id < Game.getProvincesSize()) {
/*  707 */             Game.getProvince(tempData.id).clearCores();
/*      */             
/*  709 */             for (int i = 0; i < tempData.Cores.size(); i++) {
/*  710 */               if (((Integer)tempData.Cores.get(i)).intValue() > 0 && ((Integer)tempData.Cores.get(i)).intValue() < Game.getCivsSize()) {
/*  711 */                 Game.getProvince(tempData.id).addCore_Just(((Integer)tempData.Cores.get(i)).intValue());
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/*  717 */         tempArrayData.clear();
/*  718 */         tempArrayData = null;
/*      */       } 
/*  720 */     } catch (Exception ex) {
/*  721 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void loadReligions_JustBuild(boolean editorMode) {
/*  728 */     if (editorMode) {
/*  729 */       this.editorProvinceReligion.clear();
/*  730 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  731 */         this.editorProvinceReligion.add(Integer.valueOf(-1));
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void loadReligions(boolean editorMode) {
/*      */     try {
/*  738 */       loadReligions_JustBuild(editorMode);
/*      */       
/*  740 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Religions.json");
/*      */       
/*  742 */       Json json = new Json();
/*  743 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  745 */       for (JsonValue jValue : tempArrayData) {
/*  746 */         ScenarioReligionData tempData = (ScenarioReligionData)json.readValue(ScenarioReligionData.class, jValue);
/*      */         
/*  748 */         if (tempData.id >= 0 && tempData.id < Game.getProvincesSize()) {
/*  749 */           Game.getProvince(tempData.id).setReligion(tempData.rel);
/*      */           
/*  751 */           if (!editorMode && (Game.getProvince(tempData.id)).isCapital && Game.getProvince(tempData.id).getCivID() > 0 && Game.getCiv(Game.getProvince(tempData.id).getCivID()).getCapitalProvinceID() == tempData.id) {
/*  752 */             Game.getCiv(Game.getProvince(tempData.id).getCivID()).setReligionID_UpdateBonuses(tempData.rel);
/*      */           }
/*      */           
/*  755 */           if (editorMode) {
/*  756 */             this.editorProvinceReligion.set(tempData.id, Integer.valueOf(tempData.rel));
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  761 */       tempArrayData.clear();
/*  762 */       tempArrayData = null;
/*  763 */     } catch (Exception ex) {
/*  764 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void loadScenarioCharacters(boolean nEditor) {
/*  771 */     if (!nEditor) {
/*      */       try {
/*  773 */         if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Characters.json").exists()) {
/*  774 */           FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)this.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Characters.json");
/*      */           
/*  776 */           Json json = new Json();
/*  777 */           ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */           
/*  779 */           for (JsonValue jValue : tempArrayData) {
/*      */             try {
/*  781 */               CharactersManager.ScenarioCharacters tData = (CharactersManager.ScenarioCharacters)json.readValue(CharactersManager.ScenarioCharacters.class, jValue);
/*      */               
/*  783 */               int civID = Game.getCivID(tData.CivTAG);
/*      */               
/*  785 */               if (civID > 0) {
/*  786 */                 if (tData.Administrative != null && tData.Administrative.length() > 0) {
/*  787 */                   CharactersManager.loadAdvisor(civID, tData.Administrative, 0);
/*      */                 }
/*      */                 
/*  790 */                 if (tData.Economic != null && tData.Economic.length() > 0) {
/*  791 */                   CharactersManager.loadAdvisor(civID, tData.Economic, 1);
/*      */                 }
/*      */                 
/*  794 */                 if (tData.Innovation != null && tData.Innovation.length() > 0) {
/*  795 */                   CharactersManager.loadAdvisor(civID, tData.Innovation, 2);
/*      */                 }
/*      */                 
/*  798 */                 if (tData.Military != null && tData.Military.length() > 0) {
/*  799 */                   CharactersManager.loadAdvisor(civID, tData.Military, 3);
/*      */                 }
/*      */                 
/*  802 */                 if (tData.Generals != null && tData.Generals.length > 0) {
/*  803 */                   for (int i = tData.Generals.length - 1; i >= 0; i--) {
/*  804 */                     if (tData.Generals[i].length() > 0) {
/*  805 */                       CharactersManager.loadGeneral(civID, tData.Generals[i], -99, -99);
/*      */                     }
/*      */                   } 
/*      */                 }
/*      */               } 
/*  810 */             } catch (Exception ex) {
/*  811 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           } 
/*      */           
/*  815 */           tempArrayData.clear();
/*  816 */           tempArrayData = null;
/*      */         } 
/*  818 */       } catch (Exception ex) {
/*  819 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void createScenario() {
/*  828 */     Game.disposeCivilizations();
/*  829 */     Game.clearAllianceSpecial();
/*      */     
/*  831 */     scenarioEditorDetails = new Details();
/*  832 */     Game_Calendar.TURN_ID = 1;
/*  833 */     Game_Calendar.TURN_ID_HOST = 1;
/*  834 */     SaveGameManager.AUTO_SAVE_LAST_TURN_ID = Game_Calendar.TURN_ID;
/*  835 */     Game_Calendar.HOUR = 0;
/*      */     
/*      */     try {
/*  838 */       Game_Calendar.currentDay = ((Details)this.details.get(Game.scenarioID)).Day;
/*  839 */       Game_Calendar.currentMonth = ((Details)this.details.get(Game.scenarioID)).Month;
/*  840 */       Game_Calendar.currentYear = ((Details)this.details.get(Game.scenarioID)).Year;
/*  841 */     } catch (Exception ex) {
/*  842 */       CFG.exceptionStack(ex);
/*      */     } 
/*  844 */     Game_Calendar.CURRENT_AGEID = Game.gameAges.getAgeOfYear(Game_Calendar.currentYear);
/*  845 */     Game_Calendar.updateManpowerImg();
/*      */     
/*  847 */     scenarioEditorDetails = new Details();
/*      */     
/*  849 */     ScenarioSettings.sAuthor = "";
/*  850 */     ScenarioSettings.sTag = "";
/*  851 */     ScenarioSettings.sName = "";
/*      */     int i;
/*  853 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/*  854 */       Game.getProvince(i).clearData();
/*      */     }
/*      */     
/*  857 */     WondersManager.initProvinceWonders();
/*      */ 
/*      */     
/*  860 */     Game.lCivs.add(Game.getNeutralCivilization());
/*  861 */     ((Civilization)Game.lCivs.get(0)).iCivID = 0;
/*      */     
/*  863 */     Game.iCivsSize = Game.lCivs.size();
/*      */ 
/*      */     
/*  866 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/*  867 */       for (int j = 0; j < Game.getProvince(i).getProvinceBordersLandByLandSize(); j++) {
/*  868 */         ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandByLand().get(j)).setIsCivilizationBorder((Game.getProvince(i).getCivID() != Game.getProvince(((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandByLand().get(j)).getWithProvinceID()).getCivID()), i);
/*      */       }
/*      */       
/*  871 */       if (Game.getProvince(i).getCivID() > 0) {
/*  872 */         Game.getCiv(Game.getProvince(i).getCivID()).addProvince_Just(i);
/*      */       }
/*      */     } 
/*      */     
/*  876 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/*  877 */       Game.updateProvinceBorder(i);
/*      */     }
/*      */     
/*  880 */     Game.player = new Player();
/*      */     
/*  882 */     M_GameState.initChannelsTurns();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void clearData() {
/*  888 */     SaveGameManager.AUTO_SAVE_LAST_TURN_ID = 0;
/*      */     
/*  890 */     loadScenario_1_ClearData();
/*      */     
/*  892 */     ResourcesManager.resetPriceChangePerc();
/*      */     
/*  894 */     Game.player = new Player();
/*      */     
/*  896 */     Game.player.fog.initFogOfWar();
/*  897 */     Game.battleManager.clearData();
/*      */     
/*  899 */     SiegeManager.clearData();
/*      */     
/*  901 */     Game.revolutionManager.clearData();
/*      */     
/*  903 */     Game.gameThread.clearData();
/*  904 */     Game.gameThreadTurns.clearData();
/*      */     
/*  906 */     Game.gameThreadTurns.iLastUpdateTurnID = 0;
/*  907 */     Game.gameThreadTurns.THREAD_TURN_ID = 0;
/*      */     
/*  909 */     Game.gameThreadUpdate.clearData();
/*      */     
/*  911 */     WarManager.clearData();
/*      */     
/*  913 */     AI_Manager.aiBudget = new AI_Budget();
/*      */     
/*  915 */     Game.aiAggressivnes = 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void loadScenario_1_ClearData() {
/*  922 */     Game.disposeCivilizations();
/*  923 */     Game.clearAllianceSpecial();
/*      */     
/*  925 */     Game_Calendar.TURN_ID = 1;
/*  926 */     Game_Calendar.TURN_ID_HOST = 1;
/*  927 */     Game_Calendar.HOUR = 0;
/*      */     
/*  929 */     Game_Calendar.currentDay = ((Details)this.details.get(Game.scenarioID)).Day;
/*  930 */     Game_Calendar.currentMonth = ((Details)this.details.get(Game.scenarioID)).Month;
/*  931 */     Game_Calendar.currentYear = ((Details)this.details.get(Game.scenarioID)).Year;
/*  932 */     Game_Calendar.CURRENT_AGEID = Game.gameAges.getAgeOfYear(Game_Calendar.currentYear);
/*      */     
/*  934 */     M_GameState.initChannelsTurns();
/*      */   }
/*      */   
/*      */   public final void loadScenario_1() {
/*  938 */     MainMenu.canContinue = false;
/*      */     
/*  940 */     loadScenario_1_ClearData();
/*      */     
/*  942 */     Game_Calendar.updateManpowerImg();
/*  943 */     Game_Calendar.updateAge(false);
/*      */     
/*  945 */     this.scenarioEditor_isCampaign = ((Details)this.details.get(Game.scenarioID)).Campaign;
/*      */     
/*  947 */     scenarioEditorDetails = new Details();
/*      */     
/*  949 */     scenarioEditorDetails.CivDefault_Gold = ((Details)this.details.get(Game.scenarioID)).CivDefault_Gold;
/*  950 */     scenarioEditorDetails.CivDefault_GoldRandom = ((Details)this.details.get(Game.scenarioID)).CivDefault_GoldRandom;
/*  951 */     scenarioEditorDetails.CivDefault_Legacy = ((Details)this.details.get(Game.scenarioID)).CivDefault_Legacy;
/*  952 */     scenarioEditorDetails.CivDefault_LegacyRandom = ((Details)this.details.get(Game.scenarioID)).CivDefault_LegacyRandom;
/*  953 */     scenarioEditorDetails.CivDefault_ManpowerPercentage = ((Details)this.details.get(Game.scenarioID)).CivDefault_ManpowerPercentage;
/*  954 */     scenarioEditorDetails.CivDefault_Technology = ((Details)this.details.get(Game.scenarioID)).CivDefault_Technology;
/*  955 */     scenarioEditorDetails.HoursPerTurn = ((Details)this.details.get(Game.scenarioID)).HoursPerTurn;
/*      */     
/*  957 */     scenarioEditorDetails.ProvinceDefault_Population = ((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Population;
/*  958 */     scenarioEditorDetails.ProvinceDefault_Economy = ((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Economy;
/*  959 */     scenarioEditorDetails.ProvinceDefault_TaxEfficiency = ((Details)this.details.get(Game.scenarioID)).ProvinceDefault_TaxEfficiency;
/*  960 */     scenarioEditorDetails.ProvinceDefault_Manpower = ((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Manpower;
/*      */     
/*  962 */     Game.SCENARIO_EVENTS = true;
/*      */ 
/*      */     
/*  965 */     Game.HOURS_PER_TURN = 24;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void loadScenario_2() {
/*  970 */     loadWasteland();
/*      */   }
/*      */   
/*      */   public final void loadScenario_3(boolean nEditor) {
/*  974 */     Game.lCivs = loadCivilizations(nEditor);
/*  975 */     Game.iCivsSize = Game.lCivs.size();
/*      */     
/*  977 */     if (nEditor) {
/*  978 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  979 */         (Game.getProvince(i)).fogDrawArmy = true;
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_3_A() {
/*  985 */     for (int i = 1; i < Game.iCivsSize; i++) {
/*  986 */       Game.getCiv(i).loadScenario_A();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_3_B() {
/*  991 */     for (int i = 1; i < Game.iCivsSize; i++) {
/*  992 */       Game.getCiv(i).loadScenario_B();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_3_C() {
/*  997 */     loadCivilizationsProvinces();
/*      */   }
/*      */   
/*      */   public final void loadScenario_4() {
/* 1001 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 1002 */       Game.getCiv(i).buildTechTree();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_5() {
/* 1007 */     Game.buildProvinceIsCapital();
/*      */   }
/*      */   
/*      */   public final void loadScenario_6() {
/* 1011 */     Game.initProvinceData();
/*      */   }
/*      */   
/*      */   public final void loadScenario_7() {
/*      */     int i;
/* 1016 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/* 1017 */       for (int j = 0; j < Game.getProvince(i).getProvinceBordersLandByLandSize(); j++) {
/* 1018 */         ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandByLand().get(j)).setIsCivilizationBorder((Game.getProvince(i).getCivID() != Game.getProvince(((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandByLand().get(j)).getWithProvinceID()).getCivID()), i);
/*      */       }
/*      */       
/* 1021 */       if (Game.getProvince(i).getCivID() > 0) {
/* 1022 */         Game.getCiv(Game.getProvince(i).getCivID()).addProvince_LoadScenario(i);
/*      */       }
/*      */     } 
/*      */     
/* 1026 */     for (i = 0; i < Game.getCivsSize(); i++) {
/* 1027 */       Game.getCiv(i).updateNumOfProvinces();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_8() {
/* 1032 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 1033 */       (Game.getCiv(i)).diplomacy = new Diplomacy();
/*      */       
/* 1035 */       (Game.getCiv(i)).fDiplomacy = GameValues.diplomacy.STARTING_DIPLOMACY_POINTS;
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void loadScenario_9() {
/* 1040 */     Game.buildWastelandLevels();
/*      */   }
/*      */   
/*      */   public final void loadScenario_10() {
/* 1044 */     RulersManager.loadRulers(1, (int)Math.floor((Game.getCivsSize() / 2.0F)));
/*      */   }
/*      */   
/*      */   public final void loadScenario_11() {
/* 1048 */     RulersManager.loadRulers((int)Math.floor((Game.getCivsSize() / 2.0F)), Game.getCivsSize());
/*      */   }
/*      */   
/*      */   public final void loadScenario_12() {
/* 1052 */     Game.addSimpleTask(new Game.SimpleTask("buildCivilizationsRegions")
/*      */         {
/*      */           public void update() {
/* 1055 */             CivilizationRegionsManager.buildCivilizationsRegions();
/*      */           }
/*      */         });
/*      */     
/* 1059 */     AdvantagesManager.initRandomAdvantages();
/* 1060 */     AdvantagesManager.initAdvantagePoints();
/*      */   }
/*      */   
/*      */   public final void loadScenario_13() {
/* 1064 */     buildProvincesReligion();
/*      */   }
/*      */   
/*      */   public final void loadScenario_14() {
/* 1068 */     buildProvincesCores();
/*      */   }
/*      */   
/*      */   public final void loadScenario_15() {
/* 1072 */     LoadManager.loadScenarioArmies();
/*      */   }
/*      */   
/*      */   public final void loadScenario_16() {
/* 1076 */     buildProvincesEconomy();
/*      */   }
/*      */   
/*      */   public final void loadScenario_17() {
/* 1080 */     buildProvincesTaxEfficiency();
/*      */   }
/*      */   
/*      */   public final void loadScenario_18() {
/* 1084 */     buildProvincesManpower();
/*      */   }
/*      */   
/*      */   public final void loadScenario_19() {
/* 1088 */     buildCivsGovernmentBuildings();
/*      */   }
/*      */   
/*      */   public final void loadScenario_20() {
/* 1092 */     LoadManager.loadScenarioBuildings();
/*      */   }
/*      */   
/*      */   public final void loadScenario_21() {
/* 1096 */     buildProvinceData();
/*      */   }
/*      */   
/*      */   public final void loadScenario_22() {
/* 1100 */     buildCivData();
/*      */   }
/*      */   
/*      */   public final void loadScenario_23() {
/* 1104 */     loadCores();
/*      */   }
/*      */   
/*      */   public final void loadScenario_24() {
/* 1108 */     buildProvincesPopulation();
/*      */   }
/*      */   
/*      */   public final void loadScenario_25(boolean nEditor) {
/* 1112 */     loadReligions(nEditor);
/*      */   }
/*      */   
/*      */   public final void loadScenario_26() {
/* 1116 */     buildCivsGold();
/*      */   }
/*      */   
/*      */   public final void loadScenario_27() {
/* 1120 */     buildCivsManpower();
/*      */   }
/*      */   
/*      */   public final void loadScenario_28() {
/* 1124 */     ResourcesManager.updateWorldResourcesProduced(true);
/*      */   }
/*      */   
/*      */   public final void loadScenario_29() {
/* 1128 */     ResourcesManager.initUniqueCivsGoods();
/*      */     
/* 1130 */     Game.buildDistanceToCapital();
/*      */   }
/*      */   
/*      */   public final void loadScenario_30() {
/* 1134 */     LoadManager.loadScenarioRelations();
/*      */   }
/*      */   
/*      */   public final void loadScenario_31() {
/* 1138 */     LoadManager.loadScenarioMilitaryAccess();
/*      */   }
/*      */   
/*      */   public final void loadScenario_32() {
/* 1142 */     LoadManager.loadScenarioAlliances();
/*      */   }
/*      */   
/*      */   public final void loadScenario_33() {
/* 1146 */     LoadManager.loadScenarioDefensive();
/*      */   }
/*      */   
/*      */   public final void loadScenario_34() {
/* 1150 */     LoadManager.loadScenarioTruces();
/*      */   }
/*      */   
/*      */   public final void loadScenario_35() {
/* 1154 */     LoadManager.loadScenarioNonAggression();
/*      */   }
/*      */   
/*      */   public final void loadScenario_36(boolean nEditor) {
/* 1158 */     if (!nEditor) {
/* 1159 */       buildStartingRelationsRandom();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_37() {
/* 1164 */     LoadManager.loadScenarioGuarantee();
/*      */   }
/*      */   
/*      */   public final void loadScenario_38(boolean editorMode) {
/* 1168 */     loadScenarioCharacters(editorMode);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void loadScenario_39(boolean editorMode) {}
/*      */ 
/*      */   
/*      */   public final void loadScenario_40(boolean editorMode) {
/* 1176 */     if (!editorMode) {
/* 1177 */       buildStartingAdvisors(1, (int)Math.floor((Game.getCivsSize() / 2.0F)));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_41(boolean editorMode) {
/* 1182 */     if (!editorMode) {
/* 1183 */       buildStartingAdvisors((int)Math.floor((Game.getCivsSize() / 2.0F)), Game.getCivsSize());
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_42() {
/* 1188 */     LoadManager.loadScenarioAlliancesSpecial();
/* 1189 */     Game.loadAlliancesSpecial_Images();
/*      */   }
/*      */   
/*      */   public final void loadScenario_43() {
/* 1193 */     buildAlliancesSpecial();
/*      */   }
/*      */   
/*      */   public final void loadScenario_44() {
/* 1197 */     buildManpower();
/*      */   }
/*      */   
/*      */   public final void loadScenario_45() {
/* 1201 */     CivilizationRanking.buildCivilizationRanking();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void loadScenario_46() {}
/*      */ 
/*      */   
/*      */   public final void loadScenario_47() {
/* 1209 */     Game.mapCities.updateCities();
/*      */   }
/*      */   
/*      */   public final void loadScenario_48() {
/* 1213 */     Game.addSimpleTask(new Game.SimpleTask("loadScenario_48")
/*      */         {
/*      */           public void update() {
/* 1216 */             for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1217 */               Game.mapCities.updateNameToNewTrueOwner_Civ(i, false);
/*      */             }
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   public final void loadScenario_49(boolean editorMode) {
/* 1224 */     if (!editorMode) {
/* 1225 */       buildStartingGenerals(1, (int)Math.floor((Game.getCivsSize() / 2.0F)));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_50(boolean editorMode) {
/* 1230 */     if (!editorMode) {
/* 1231 */       buildStartingGenerals((int)Math.floor((Game.getCivsSize() / 2.0F)), Game.getCivsSize());
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_51(boolean editorMode) {
/* 1236 */     if (!editorMode) {
/* 1237 */       buildStartingArmy();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void loadScenario_52() {
/* 1242 */     buildArmyPosition();
/*      */   }
/*      */   
/*      */   public final void loadScenario_53() {
/* 1246 */     buildCivsStability();
/*      */   }
/*      */   
/*      */   public final void loadScenario_54() {
/* 1250 */     buildCivsLegacy_Nukes_Aggressiveness();
/*      */   }
/*      */   
/*      */   public final void loadScenario_55() {
/* 1254 */     buildIncome();
/*      */   }
/*      */   
/*      */   public final void loadScenario_56() {
/* 1258 */     initCivilizations_ConvertReligion();
/* 1259 */     initCivilizations_NonCore();
/*      */   }
/*      */   
/*      */   public final void loadScenario_57() {
/* 1263 */     initCivilizations_ArmiesWithoutGenerals();
/*      */   }
/*      */   
/*      */   public final void loadScenario_58() {
/* 1267 */     updateUQ_UI();
/* 1268 */     buildCivsColors();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void loadScenario_59() {
/* 1273 */     EventsManager.clearEventsScenario();
/* 1274 */     EventsManager.loadEvents_Scenario();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void loadScenario_60() {
/* 1279 */     buildCivsNeighbors();
/*      */   }
/*      */ 
/*      */   
/*      */   public final void loadScenario_61() {}
/*      */ 
/*      */   
/*      */   public final void loadScenario_62(boolean nEditor) {
/* 1287 */     if (!nEditor) {
/* 1288 */       FormableCivManager.buildFormableCivilizations();
/* 1289 */       Game.player.loadFormableCivs();
/*      */       
/* 1291 */       InGame_Court_Government.reloadFlags = true;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void loadScenario_63() {}
/*      */ 
/*      */   
/*      */   public final void loadScenario_64() {
/* 1300 */     MissionTree.loadMissions_Civs();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void buildCivsColors() {
/* 1306 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 1307 */       Game.getCiv(i).updateColorMap();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateUQ_UI() {
/* 1312 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).UQ_UI) {
/* 1313 */       Images.flagBG = Images.flagBGUQ;
/* 1314 */       Images.topStats = Images.topStatsUQ;
/* 1315 */       Images.topStats2 = Images.topStats2UQ;
/* 1316 */       Images.leftSideBar = Images.leftSideBarUQ;
/*      */       
/* 1318 */       InGame.outlinerExtraX = InGame.outlinerExtraUQ;
/*      */     } else {
/*      */       
/* 1321 */       Images.flagBG = Images.flagBGClassic;
/* 1322 */       Images.topStats = Images.topStatsClassic;
/* 1323 */       Images.topStats2 = Images.topStats2Classic;
/* 1324 */       Images.leftSideBar = Images.leftSideBarClassic;
/*      */       
/* 1326 */       InGame.outlinerExtraX = InGame.outlinerExtraClassic;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildCivsNeighbors() {
/* 1333 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1334 */       (Game.getCiv(i)).civNeighbors.buildNeighbors(i);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void initCivilizations_ConvertReligion() {
/* 1341 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 1342 */       (Game.getCiv(i)).convertReligion.buildProvincesConvertReligion(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void initCivilizations_NonCore() {
/* 1347 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 1348 */       (Game.getCiv(i)).civilizationCores.buildProvincesNonCore(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public final void initCivilizations_ArmiesWithoutGenerals() {
/* 1353 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 1354 */       (Game.getCiv(i)).armiesWithoutGenerals.buildArmiesWithoutGenerals(i);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildProvincesCores() {
/* 1361 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1362 */       if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getCivID() > 0) {
/* 1363 */         Game.getProvince(i).addCore(Game.getProvince(i).getCivID());
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildProvincesReligion() {
/* 1369 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1370 */       if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getCivID() > 0)
/* 1371 */         Game.getProvince(i).setReligion_LoadScenario(Game.getCiv(Game.getProvince(i).getCivID()).getReligionID()); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildProvincesPopulation() {
/*      */     int i;
/* 1377 */     for (i = 1; i < Game.getCivsSize(); i++) {
/* 1378 */       if ((Game.getCiv(i)).scenarioEditorData.Population != 0) {
/*      */         
/* 1380 */         (Game.getCiv(i)).fDiplomacyMax = 0.0F;
/*      */         
/* 1382 */         for (int j = 0; j < Game.getCiv(i).getNumOfProvinces(); j++) {
/* 1383 */           (Game.getCiv(i)).fDiplomacyMax += Math.max(1.0F, Game.getProvince(Game.getCiv(i).getProvinceID(j)).getGrowthRateWithBonuses() + ((Game.getProvince(Game.getCiv(i).getProvinceID(j))).isCapital ? -GameValues.capital.CAPITAL_GROWTH_RATE : 0.0F) + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.getCiv(i).getProvinceID(j)).getTerrainID())).BasePopulation);
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*      */     try {
/* 1389 */       for (i = 0; i < Game.getProvincesSize(); i++) {
/* 1390 */         if (!Game.getProvince(i).getSeaProvince()) {
/* 1391 */           if (Game.getProvince(i).getCivID() == 0) {
/* 1392 */             Game.getProvince(i).setPopulationOfCivID(Game.getProvince(i).getCivID(), (int)((((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Population + Game.oR.nextInt(((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Population) / 100.0F) * Math.max(1.0F, Game.getProvince(i).getGrowthRateWithBonuses() + ((Game.getProvince(i)).isCapital ? -GameValues.capital.CAPITAL_GROWTH_RATE : 0.0F) + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BasePopulation) / 10000.0F));
/*      */           } else {
/*      */             int population;
/*      */ 
/*      */             
/* 1397 */             if ((Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.Population == 0) {
/* 1398 */               population = (int)((((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Population + Game.oR.nextInt(((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Population) / 100.0F) * Math.max(1.0F, Game.getProvince(i).getGrowthRateWithBonuses() + ((Game.getProvince(i)).isCapital ? -GameValues.capital.CAPITAL_GROWTH_RATE : 0.0F) + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BasePopulation) / 100.0F);
/*      */             } else {
/*      */               
/* 1401 */               population = (int)Math.max(1.0F, (Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.Population * Math.max(1.0F, Game.getProvince(i).getGrowthRateWithBonuses() + ((Game.getProvince(i)).isCapital ? -GameValues.capital.CAPITAL_GROWTH_RATE : 0.0F) + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BasePopulation) / (Game.getCiv(Game.getProvince(i).getCivID())).fDiplomacyMax);
/*      */             } 
/*      */             
/* 1404 */             if ((Game.getProvince(i)).iCoresSize == 0) {
/* 1405 */               Game.getProvince(i).setPopulationOfCivID(Game.getProvince(i).getCivID(), population);
/*      */             
/*      */             }
/* 1408 */             else if ((Game.getProvince(i)).iCoresSize == 1) {
/* 1409 */               Game.getProvince(i).setPopulationOfCivID(Game.getProvince(i).getCore(0), population);
/*      */             } else {
/*      */               
/* 1412 */               List<Integer> tPop = new ArrayList<>();
/*      */               
/* 1414 */               for (int a = 0; a < (Game.getProvince(i)).iCoresSize; a++) {
/* 1415 */                 tPop.add(Integer.valueOf(GameValues.province.CORES_STARTING_POPULATION_MIN + Game.oR.nextInt(Math.max(1, GameValues.province.CORES_STARTING_POPULATION_RANDOM))));
/*      */               }
/*      */               
/* 1418 */               int sum = 0; int j;
/* 1419 */               for (j = 0; j < (Game.getProvince(i)).iCoresSize; j++) {
/* 1420 */                 sum += ((Integer)tPop.get(j)).intValue();
/*      */               }
/*      */               
/* 1423 */               for (j = 0; j < (Game.getProvince(i)).iCoresSize; j++) {
/* 1424 */                 Game.getProvince(i).setPopulationOfCivID(Game.getProvince(i).getCore(j), (int)(population * ((Integer)tPop.get(j)).intValue() / sum));
/*      */               }
/*      */               
/* 1427 */               tPop.clear();
/*      */             }
/*      */           
/*      */           } 
/*      */         }
/*      */       } 
/* 1433 */     } catch (Exception ex) {
/* 1434 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1437 */     for (i = 1; i < Game.getCivsSize(); i++) {
/* 1438 */       Game.getCiv(i).updateDiplomacyPerMonth();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void buildProvincesEconomy() {
/* 1443 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1444 */       if (!Game.getProvince(i).getSeaProvince()) {
/* 1445 */         if (Game.getProvince(i).getCivID() == 0) {
/* 1446 */           Game.getProvince(i).setEconomy(((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Economy * GameValues.economy.BASE_ECONOMY_NEUTRAL * 
/* 1447 */               Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         
/*      */         }
/* 1450 */         else if ((Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.Economy == 0) {
/* 1451 */           Game.getProvince(i).setEconomy(((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Economy * 
/* 1452 */               Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         } else {
/*      */           
/* 1455 */           Game.getProvince(i).setEconomy(Math.max(1, (Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.Economy) * 
/* 1456 */               Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void buildProvincesTaxEfficiency() {
/* 1464 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1465 */       if (!Game.getProvince(i).getSeaProvince()) {
/* 1466 */         if (Game.getProvince(i).getCivID() == 0) {
/* 1467 */           Game.getProvince(i).setTaxEfficiency(((Details)this.details.get(Game.scenarioID)).ProvinceDefault_TaxEfficiency * GameValues.tax.BASE_TAX_EFFICIENCY_NEUTRAL * 
/* 1468 */               Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         
/*      */         }
/* 1471 */         else if ((Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.TaxEff == 0) {
/* 1472 */           Game.getProvince(i).setTaxEfficiency(((Details)this.details.get(Game.scenarioID)).ProvinceDefault_TaxEfficiency * Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         } else {
/*      */           
/* 1475 */           Game.getProvince(i).setTaxEfficiency(Math.max(1, (Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.TaxEff) * Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void buildProvincesManpower() {
/* 1483 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1484 */       if (!Game.getProvince(i).getSeaProvince()) {
/* 1485 */         if (Game.getProvince(i).getCivID() == 0) {
/* 1486 */           Game.getProvince(i).setManpower(((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Manpower * GameValues.manpower.BASE_MANPOWER_NEUTRAL * 
/* 1487 */               Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         
/*      */         }
/* 1490 */         else if ((Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.Manpower == 0) {
/* 1491 */           Game.getProvince(i).setManpower(((Details)this.details.get(Game.scenarioID)).ProvinceDefault_Manpower * 
/* 1492 */               Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         } else {
/*      */           
/* 1495 */           Game.getProvince(i).setManpower(Math.max(1, (Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.Manpower) * 
/* 1496 */               Math.max(0.0F, (Game.getProvince(i)).BaseDevelopment + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(i).getTerrainID())).BaseEconomy) / 100.0F);
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildCivsGold() {
/* 1506 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1507 */       if ((Game.getCiv(i)).scenarioEditorData.Gold != DEFAULT_VALUE) {
/* 1508 */         (Game.getCiv(i)).fGold = (Game.getCiv(i)).scenarioEditorData.Gold;
/*      */       } else {
/*      */         
/* 1511 */         (Game.getCiv(i)).fGold = (((Details)this.details.get(Game.scenarioID)).CivDefault_Gold + Game.oR.nextInt(Math.max(1, ((Details)this.details.get(Game.scenarioID)).CivDefault_GoldRandom)));
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildCivsLegacy_Nukes_Aggressiveness() {
/* 1517 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1518 */       if ((Game.getCiv(i)).scenarioEditorData.Legacy != DEFAULT_VALUE) {
/* 1519 */         (Game.getCiv(i)).fLegacy = (Game.getCiv(i)).scenarioEditorData.Legacy;
/*      */       } else {
/*      */         
/* 1522 */         (Game.getCiv(i)).fLegacy = (((Details)this.details.get(Game.scenarioID)).CivDefault_Legacy + Game.oR.nextInt(Math.max(1, ((Details)this.details.get(Game.scenarioID)).CivDefault_LegacyRandom)));
/*      */       } 
/*      */       
/* 1525 */       if ((Game.getCiv(i)).scenarioEditorData.Nukes > 0) {
/* 1526 */         Game.getCiv(i).setNukes((Game.getCiv(i)).scenarioEditorData.Nukes);
/*      */       }
/*      */       
/* 1529 */       if ((Game.getCiv(i)).scenarioEditorData.v != 0) {
/* 1530 */         Game.getCiv(i).setExtraAggressiveness((Game.getCiv(i)).scenarioEditorData.v);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildCivsManpower() {
/* 1536 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1537 */       (Game.getCiv(i)).fManpower = Math.max(0.0D, (Game.getCiv(i)).fManpowerMax * (((Details)this.details.get(Game.scenarioID)).CivDefault_ManpowerPercentage / 100.0F));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void buildCivsGovernmentBuildings() {
/* 1542 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1543 */       Game.getCiv(i).setCapitalLevel(Math.max(0, (Game.getCiv(i)).scenarioEditorData.CCL));
/* 1544 */       Game.getCiv(i).setMilitaryAcademyLevel(Math.max(0, (Game.getCiv(i)).scenarioEditorData.MAL));
/* 1545 */       Game.getCiv(i).setMilitaryAcademyForGeneralsLevel(Math.max(0, (Game.getCiv(i)).scenarioEditorData.MAGL));
/* 1546 */       Game.getCiv(i).setSupremeCourtLevel(Math.max(0, (Game.getCiv(i)).scenarioEditorData.SCL));
/* 1547 */       Game.getCiv(i).setNuclearReactorLevel(Math.max(0, (Game.getCiv(i)).scenarioEditorData.NRL));
/*      */       
/* 1549 */       Game.getCiv(i).buildCapitalCity_Bonuses();
/* 1550 */       Game.getCiv(i).buildMilitaryAcademy_Bonuses();
/* 1551 */       Game.getCiv(i).buildMilitaryAcademyForGenerals_Bonuses();
/* 1552 */       Game.getCiv(i).buildSupremeCourt_Bonuses();
/* 1553 */       Game.getCiv(i).buildNuclearReactor_Bonuses();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildCivsGovernmentBuildings_LoadSavedGame() {
/* 1558 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1559 */       Game.getCiv(i).buildCapitalCity_Bonuses();
/* 1560 */       Game.getCiv(i).buildMilitaryAcademy_Bonuses();
/* 1561 */       Game.getCiv(i).buildMilitaryAcademyForGenerals_Bonuses();
/*      */ 
/*      */       
/* 1564 */       Game.getCiv(i).buildNuclearReactor_Bonuses();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void buildArmyPosition() {
/*      */     int i;
/* 1571 */     for (i = 0; i < Game.getCivsSize(); i++) {
/* 1572 */       Game.getCiv(i).clearArmyPosition();
/*      */     }
/*      */     
/* 1575 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/* 1576 */       for (int j = 0; j < Game.getProvince(i).getArmySize(); j++) {
/* 1577 */         Game.getCiv((Game.getProvince(i).getArmy(j)).civID).addArmyPosition(i, (Game.getProvince(i).getArmy(j)).key);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void buildProvinceData() {
/* 1583 */     BonusesManager.initAndBuildProvinceBonuses();
/* 1584 */     Game.initProvinceData();
/*      */   }
/*      */   
/*      */   public static void buildCivData_Load() {
/* 1588 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*      */       try {
/* 1590 */         Game.ideologiesManager.updateCivBonuses(i, Game.getCiv(i).getIdeologyID(), 1, true);
/* 1591 */         Game.religionManager.updateCivBonuses(i, Game.getCiv(i).getReligionID(), 1, true);
/*      */       
/*      */       }
/* 1594 */       catch (Exception ex) {
/* 1595 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void buildCivData_Load2() {
/* 1601 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*      */       try {
/* 1603 */         Game.getCiv(i).updateRegimentsLimit();
/*      */         
/* 1605 */         Game.getCiv(i).updateResearchPerMonth();
/* 1606 */         Game.getCiv(i).updateLegacyPerMonth();
/* 1607 */         Game.getCiv(i).updateManpowerPerMonth();
/*      */         
/* 1609 */         Game.getCiv(i).updateDiplomacyPerMonth();
/* 1610 */       } catch (Exception ex) {
/* 1611 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public static void buildCivData() {
/*      */     int i;
/* 1617 */     for (i = 1; i < Game.getCivsSize(); i++) {
/*      */       try {
/* 1619 */         Game.ideologiesManager.updateCivBonuses(i, Game.getCiv(i).getIdeologyID(), 1, true);
/* 1620 */         Game.religionManager.updateCivBonuses(i, Game.getCiv(i).getReligionID(), 1, true);
/* 1621 */       } catch (Exception ex) {
/* 1622 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */     
/* 1626 */     buildVassals();
/*      */     
/* 1628 */     for (i = 1; i < Game.getCivsSize(); i++) {
/*      */       try {
/* 1630 */         Game.getCiv(i).setTaxationLevel(1);
/* 1631 */         Game.getCiv(i).setResearchLevel(1);
/* 1632 */         Game.getCiv(i).setCorruption(GameValues.supremeCourt.CORRUPTION_BASE_VALUE);
/*      */         
/* 1634 */         Game.getCiv(i).updateRegimentsLimit();
/*      */         
/* 1636 */         Game.getCiv(i).updateResearchPerMonth();
/* 1637 */         Game.getCiv(i).updateLegacyPerMonth();
/* 1638 */         Game.getCiv(i).updateManpowerPerMonth();
/*      */         
/* 1640 */         Game.getCiv(i).updateDiplomacyPerMonth();
/* 1641 */       } catch (Exception ex) {
/* 1642 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildManpower() {
/* 1648 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1649 */       Game.getCiv(i).updateManpowerPerMonth();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void buildIncome() {
/* 1654 */     Game.buildProsperity_AverageEconomy();
/*      */     int i;
/* 1656 */     for (i = 1; i < Game.getCivsSize(); i++) {
/* 1657 */       Game.getCiv(i).updateRegimentsLimit();
/* 1658 */       Game.getCiv(i).updateArmyMaintenance();
/*      */     } 
/*      */     
/* 1661 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/* 1662 */       Game.getProvince(i).updateProvinceIncome();
/*      */     }
/*      */ 
/*      */     
/* 1666 */     for (i = 1; i < Game.getCivsSize(); i++) {
/* 1667 */       if (Game.getCiv(i).getPuppetOfCivID() != i) {
/* 1668 */         Game.getCiv(i).updateIncome();
/*      */       }
/*      */     } 
/*      */     
/* 1672 */     for (i = 1; i < Game.getCivsSize(); i++) {
/* 1673 */       if (Game.getCiv(i).getPuppetOfCivID() == i) {
/* 1674 */         Game.getCiv(i).updateIncome();
/*      */       }
/*      */     } 
/*      */     
/* 1678 */     for (i = 1; i < Game.getCivsSize(); i++) {
/* 1679 */       Game.getCiv(i).updateTotalIncomePerMonth();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void buildVassals() {
/*      */     try {
/* 1685 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1686 */         if (Game.getCiv(i).getPuppetOfCivID() != Game.getCiv(i).getCivID()) {
/* 1687 */           Game.getCiv(Game.getCiv(i).getPuppetOfCivID()).addVassal(Game.getCiv(i).getCivID());
/*      */         }
/*      */       } 
/* 1690 */     } catch (Exception ex) {
/* 1691 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildAlliancesSpecial() {
/* 1696 */     for (int i = 0; i < Game.alliancesSpecialSize; i++) {
/*      */       try {
/* 1698 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(i)).iLeaderCivID).addInAllianceSpecial(i);
/*      */         int j;
/* 1700 */         for (j = ((Alliance)Game.alliancesSpecial.get(i)).firstTier.size() - 1; j >= 0; j--) {
/* 1701 */           Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(i)).firstTier.get(j)).intValue()).addInAllianceSpecial(i);
/*      */         }
/*      */         
/* 1704 */         for (j = ((Alliance)Game.alliancesSpecial.get(i)).secondTier.size() - 1; j >= 0; j--) {
/* 1705 */           Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(i)).secondTier.get(j)).intValue()).addInAllianceSpecial(i);
/*      */         }
/* 1707 */       } catch (Exception ex) {
/* 1708 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildCivsStability() {
/* 1714 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1715 */       Game.getCiv(i).updateCivStability();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void buildStartingRelationsRandom() {
/* 1722 */     if (GameValues.diplomacy.STARTING_RANDOM_RELATIONS_CHANCE > 0) {
/* 1723 */       List<Integer> lCivs = new ArrayList<>();
/*      */ 
/*      */       
/* 1726 */       for (int civID = 1; civID < Game.getCivsSize(); civID++) {
/* 1727 */         if (Game.getCiv(civID).getNumOfProvinces() > 0) {
/* 1728 */           for (int i = civID + 1; i < Game.getCivsSize(); i++) {
/* 1729 */             if ((Game.getCiv(civID)).diplomacy.getRelation(i) == 0.0F && buildStartingRelationsRandom_IsInDistance(civID, i) && 
/* 1730 */               GameValues.diplomacy.STARTING_RANDOM_RELATIONS_CHANCE > Game.oR.nextInt(100)) {
/* 1731 */               lCivs.add(Integer.valueOf(i));
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/* 1736 */           for (int j = lCivs.size() - 1; j >= 0; j--) {
/* 1737 */             float relation = Game.oR.nextInt(GameValues.diplomacy.STARTING_RANDOM_RELATIONS) - GameValues.diplomacy.STARTING_RANDOM_RELATIONS / 2.0F;
/* 1738 */             relation += ((relation > 0.0F) ? GameValues.diplomacy.STARTING_RANDOM_RELATIONS_MIN : -GameValues.diplomacy.STARTING_RANDOM_RELATIONS_MIN);
/*      */             
/* 1740 */             (Game.getCiv(civID)).diplomacy.setRelation(civID, ((Integer)lCivs.get(j)).intValue(), relation);
/* 1741 */             (Game.getCiv(((Integer)lCivs.get(j)).intValue())).diplomacy.setRelation(((Integer)lCivs.get(j)).intValue(), civID, relation);
/*      */           } 
/*      */           
/* 1744 */           lCivs.clear();
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static boolean buildStartingRelationsRandom_IsInDistance(int civID, int rivalID) {
/* 1751 */     if (Game.getCiv(rivalID).getNumOfProvinces() <= 0) {
/* 1752 */       return false;
/*      */     }
/*      */     
/* 1755 */     if (Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(rivalID).getCapitalProvinceID()) > GameValues.diplomacy.RANDOM_RELATIONS_DISTANCE) {
/* 1756 */       return false;
/*      */     }
/*      */     
/* 1759 */     return true;
/*      */   }
/*      */   
/*      */   public final void buildStartingAdvisors(int startID, int endID) {
/* 1763 */     for (int i = startID; i < endID; i++) {
/* 1764 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1765 */         if ((Game.getCiv(i)).advisorAdministration.sName == null && Game.oR.nextInt(100) < GameValues.civRank.CIV_RANK_STARTING_ADVISOR_ADMINISTRATIVE_CHANCE[(Game.getCiv(i)).iCivRankID]) {
/* 1766 */           (Game.getCiv(i)).advisorAdministration = CivilizationAdvisorsPool.generateAdvisor_Random(i, 0);
/*      */           
/* 1768 */           AdvisorManager.updateCivBonuses((Game.getCiv(i)).advisorAdministration, i, 1);
/*      */         } 
/*      */         
/* 1771 */         if ((Game.getCiv(i)).advisorEconomy.sName == null && Game.oR.nextInt(100) < GameValues.civRank.CIV_RANK_STARTING_ADVISOR_ECONOMY_CHANCE[(Game.getCiv(i)).iCivRankID]) {
/* 1772 */           (Game.getCiv(i)).advisorEconomy = CivilizationAdvisorsPool.generateAdvisor_Random(i, 1);
/*      */           
/* 1774 */           AdvisorManager.updateCivBonuses((Game.getCiv(i)).advisorEconomy, i, 1);
/*      */         } 
/*      */         
/* 1777 */         if ((Game.getCiv(i)).advisorTechnology.sName == null && Game.oR.nextInt(100) < GameValues.civRank.CIV_RANK_STARTING_ADVISOR_INNOVATION_CHANCE[(Game.getCiv(i)).iCivRankID]) {
/* 1778 */           (Game.getCiv(i)).advisorTechnology = CivilizationAdvisorsPool.generateAdvisor_Random(i, 2);
/*      */           
/* 1780 */           AdvisorManager.updateCivBonuses((Game.getCiv(i)).advisorTechnology, i, 1);
/*      */         } 
/*      */         
/* 1783 */         if ((Game.getCiv(i)).advisorMilitary.sName == null && Game.oR.nextInt(100) < GameValues.civRank.CIV_RANK_STARTING_ADVISOR_MILITARY_CHANCE[(Game.getCiv(i)).iCivRankID]) {
/* 1784 */           (Game.getCiv(i)).advisorMilitary = CivilizationAdvisorsPool.generateAdvisor_Random(i, 3);
/*      */           
/* 1786 */           AdvisorManager.updateCivBonuses((Game.getCiv(i)).advisorMilitary, i, 1);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildStartingGenerals(int startID, int endID) {
/* 1793 */     for (int i = startID; i < endID; i++) {
/* 1794 */       if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 1795 */         for (int j = 0; j < GameValues.civRank.CIV_RANK_NUM_OF_STARTING_GENERALS[(Game.getCiv(i)).iCivRankID]; j++) {
/* 1796 */           if (Game.oR.nextInt(100) < GameValues.civRank.CIV_RANK_STARTING_GENERAL_CHANCE[(Game.getCiv(i)).iCivRankID]) {
/* 1797 */             Game.getCiv(i).addGeneral(CivilizationGeneralsPool.getGeneral_Random(i));
/*      */           }
/*      */         } 
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildStartingArmy() {
/*      */     try {
/* 1806 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1807 */         buildStartingArmy(i);
/*      */       }
/* 1809 */     } catch (Exception ex) {
/* 1810 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void buildStartingArmy(int i) {
/* 1815 */     if (Game.getCiv(i).getNumOfProvinces() > 0) {
/*      */       try {
/* 1817 */         int units = (int)((GameValues.civRank.CIV_RANK_STARTING_ARMY[(Game.getCiv(i)).iCivRankID] + ((GameValues.civRank.CIV_RANK_STARTING_ARMY_RANDOM[(Game.getCiv(i)).iCivRankID] > 0) ? Game.oR.nextInt(GameValues.civRank.CIV_RANK_STARTING_ARMY_RANDOM[(Game.getCiv(i)).iCivRankID] + 1) : 0)) * (Game.ideologiesManager.getIdeology(Game.getCiv(i).getIdeologyID())).STARTING_ARMY);
/*      */         
/* 1819 */         if (Game.getCiv(i).getPuppetOfCivID() != i) {
/* 1820 */           units = (int)(units * GameValues.civRank.CIV_RANK_STARTING_ARMY_VASSAL);
/*      */         }
/*      */         
/* 1823 */         if (units > 0) {
/* 1824 */           List<ArmyRegiment> nArmyRegiment = new ArrayList<>();
/*      */           
/* 1826 */           int firstLine = (int)Math.ceil((units / 2.0F));
/* 1827 */           int secondLine = (int)Math.floor((units / 2.0F));
/*      */           
/* 1829 */           if ((Game.getCiv(i)).unitsBest_SupportSize == 0) {
/* 1830 */             firstLine = units;
/* 1831 */             secondLine = 0;
/*      */           } 
/*      */           
/* 1834 */           if ((Game.getCiv(i)).unitsBest_FirstLineSize == 0 && (Game.getCiv(i)).unitsBest_FlankSize == 0) {
/* 1835 */             firstLine = 0;
/* 1836 */             secondLine = units;
/*      */           } 
/*      */           
/* 1839 */           int flankUnits = 0;
/*      */           
/* 1841 */           if ((Game.getCiv(i)).unitsBest_FlankSize > 0) {
/* 1842 */             if ((Game.getCiv(i)).unitsBest_FirstLineSize == 0) {
/* 1843 */               flankUnits = firstLine;
/* 1844 */               firstLine = 0;
/*      */             } else {
/*      */               
/* 1847 */               flankUnits = (int)Math.floor((firstLine / 2.0F));
/* 1848 */               firstLine = (int)Math.ceil((firstLine / 2.0F));
/*      */             } 
/*      */           }
/*      */           
/* 1852 */           if ((Game.getCiv(i)).unitsBest_FirstLineSize > 0) {
/* 1853 */             for (int a = 0; a < firstLine; a++) {
/* 1854 */               int rand = Game.oR.nextInt((Game.getCiv(i)).unitsBest_FirstLineSize);
/* 1855 */               nArmyRegiment.add(new ArmyRegiment(((TechnologyTree.Unit)(Game.getCiv(i)).unitsBest_FirstLine.get(rand)).unitID, ((TechnologyTree.Unit)(Game.getCiv(i)).unitsBest_FirstLine.get(rand)).armyID));
/*      */             } 
/*      */           }
/*      */           
/* 1859 */           if ((Game.getCiv(i)).unitsBest_FlankSize > 0) {
/* 1860 */             for (int a = 0; a < flankUnits; a++) {
/* 1861 */               int rand = Game.oR.nextInt((Game.getCiv(i)).unitsBest_FlankSize);
/* 1862 */               nArmyRegiment.add(new ArmyRegiment(((TechnologyTree.Unit)(Game.getCiv(i)).unitsBest_Flank.get(rand)).unitID, ((TechnologyTree.Unit)(Game.getCiv(i)).unitsBest_Flank.get(rand)).armyID));
/*      */             } 
/*      */           }
/*      */           
/* 1866 */           int siegeUnits = 0;
/*      */           
/* 1868 */           if ((Game.getCiv(i)).unitsBest_SiegeSize > 0) {
/* 1869 */             siegeUnits = (int)(secondLine * GameValues.civRank.STARTING_ARMY_SIEGE_UNITS_PERC[(Game.getCiv(i)).iCivRankID]);
/* 1870 */             secondLine -= siegeUnits;
/*      */           } 
/*      */           
/* 1873 */           if ((Game.getCiv(i)).unitsBest_SupportSize > 0) {
/* 1874 */             for (int a = 0; a < secondLine; a++) {
/* 1875 */               int rand = Game.oR.nextInt((Game.getCiv(i)).unitsBest_SupportSize);
/* 1876 */               nArmyRegiment.add(new ArmyRegiment(((TechnologyTree.Unit)(Game.getCiv(i)).unitsBest_Support.get(rand)).unitID, ((TechnologyTree.Unit)(Game.getCiv(i)).unitsBest_Support.get(rand)).armyID));
/*      */             } 
/*      */           }
/*      */           
/* 1880 */           if ((Game.getCiv(i)).unitsBest_SiegeSize > 0) {
/* 1881 */             for (int a = 0; a < siegeUnits; a++) {
/* 1882 */               int rand = Game.oR.nextInt((Game.getCiv(i)).unitsBest_SiegeSize);
/* 1883 */               nArmyRegiment.add(new ArmyRegiment(((TechnologyTree.Unit)(Game.getCiv(i)).unitsBest_Siege.get(rand)).unitID, ((TechnologyTree.Unit)(Game.getCiv(i)).unitsBest_Siege.get(rand)).armyID));
/*      */             } 
/*      */           }
/*      */           
/* 1887 */           int inProvinceID = (Game.getCiv(i).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getCivID() == i) ? Game.getCiv(i).getCapitalProvinceID() : Game.getCiv(i).getProvinceID(Game.oR.nextInt(Game.getCiv(i).getNumOfProvinces()));
/*      */           
/* 1889 */           ArmyGeneral armyGeneral = CivilizationGeneralsPool.getGeneral_Random(i);
/*      */           
/* 1891 */           if (nArmyRegiment.size() > 0) {
/* 1892 */             Game.getProvince(inProvinceID).addArmy(new ArmyDivision(i, inProvinceID, nArmyRegiment, armyGeneral));
/*      */           }
/*      */         }
/*      */       
/* 1896 */       } catch (Exception ex) {
/* 1897 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static void loadRandomScenario() {
/* 1903 */     int scenarioID = Game.oR.nextInt(Game.mapScenarios.SCENARIOS_SIZE);
/*      */     
/* 1905 */     if (Game.scenarioID != scenarioID || Game_Calendar.TURN_ID != 1 || Game.reloadScenario || MainMenu.canContinue) {
/* 1906 */       Game.scenarioID = scenarioID;
/* 1907 */       Game.reloadScenario = false;
/*      */       
/* 1909 */       Menu_LoadScenario.editorMode = false;
/* 1910 */       Menu_LoadScenario.goToMenu = View.CLOUDS_MENU;
/* 1911 */       Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*      */     } else {
/*      */       
/* 1914 */       Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
/* 1915 */       Game.mapScale.setCurrentScale(1.0F);
/* 1916 */       NewGame.setRandomCiv();
/* 1917 */       Game.menuManager.setViewIDWithoutAnimation(View.CLOUDS_MENU);
/*      */     } 
/*      */     
/* 1920 */     Game.menuManager.addToastGold(Game.lang.get(((Details)Game.mapScenarios.details.get(scenarioID)).Name), Images.dice);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapScenarios.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */