/*      */ package aoc.kingdoms.lukasz.jakowski.SaveLoad;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.events.EventsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Budget;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_CivDiplomacy;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Manager;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameThreads.GameThread_Events;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats3;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Synchronize.M_GameState;
/*      */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*      */ import aoc.kingdoms.lukasz.map.LawsManager;
/*      */ import aoc.kingdoms.lukasz.map.Loan;
/*      */ import aoc.kingdoms.lukasz.map.Ruler;
/*      */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*      */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*      */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationEventsData_Variables;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationGoldenAge;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationLegacy;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData2;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData3;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData4;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData2;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData3;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.plague.Plague;
/*      */ import aoc.kingdoms.lukasz.map.plague.PlagueManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructionBuilding;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData10;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData2;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData3;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData4;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData5;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData6;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData7;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData8;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData9;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData_Population;
/*      */ import aoc.kingdoms.lukasz.map.rebels.RevolutionManager;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyResearch;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.utils.Json;
/*      */ import com.badlogic.gdx.utils.JsonValue;
/*      */ import java.util.ArrayList;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class LoadSavedGameManager
/*      */ {
/*   68 */   public static String key = "";
/*   69 */   public static String playerKey = "";
/*      */   
/*      */   public static final SaveGameManager.SaveDetails loadSave_Details(String paramString) {
/*      */     try {
/*   73 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Details.json");
/*      */       
/*   75 */       Json json = new Json();
/*   76 */       return (SaveGameManager.SaveDetails)json.fromJson(SaveGameManager.SaveDetails.class, fileHandle);
/*      */     
/*      */     }
/*   79 */     catch (Exception exception) {
/*   80 */       CFG.exceptionStack(exception);
/*      */ 
/*      */       
/*   83 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_Details() {
/*      */     try {
/*   90 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Details.json");
/*      */       
/*   92 */       Json json = new Json();
/*   93 */       SaveGameManager.SaveDetails saveDetails = (SaveGameManager.SaveDetails)json.fromJson(SaveGameManager.SaveDetails.class, fileHandle);
/*      */       
/*   95 */       playerKey = saveDetails.sCivTag;
/*      */       
/*   97 */       Game_Calendar.TURN_ID = saveDetails.iTurnID;
/*   98 */       Game_Calendar.TURN_ID_HOST = saveDetails.iTurnID;
/*   99 */       SaveGameManager.AUTO_SAVE_LAST_TURN_ID = saveDetails.iTurnID;
/*      */       
/*  101 */       Game_Calendar.currentDay = saveDetails.iDay;
/*  102 */       Game_Calendar.currentMonth = saveDetails.iMonth;
/*  103 */       Game_Calendar.currentYear = saveDetails.iYear;
/*      */       
/*  105 */       Game.mapScenarios.sActiveScenarioTag = saveDetails.scenarioTAG;
/*  106 */       EventsManager.loadScenarioEventsTag = saveDetails.scenarioTAG;
/*      */       
/*  108 */       Game.difficultyID = saveDetails.DIFFICULTY;
/*  109 */       Game.FOG_OF_WAR = saveDetails.FOG_OF_WAR;
/*  110 */       Game.SPECTATOR_MODE = saveDetails.SPECTATOR_MODE;
/*  111 */       Game.SANDBOX = saveDetails.SANDBOX;
/*  112 */       Game.ENABLE_CALL_VASSALS = saveDetails.ENABLE_CALL_VASSALS;
/*  113 */       Game.SCENARIO_EVENTS = saveDetails.SCENARIO_EVENTS;
/*      */       
/*  115 */       Game.HOURS_PER_TURN = 24;
/*      */       
/*  117 */       Game.aiAggressivnes = saveDetails.AI_AGGRESSIVENESS;
/*      */       
/*  119 */       Game.gameThreadTurns.THREAD_TURN_ID = Game_Calendar.TURN_ID;
/*  120 */       Game.gameThreadTurns.iLastUpdateTurnID = Game_Calendar.TURN_ID;
/*      */ 
/*      */       
/*  123 */       Game_Calendar.updateManpowerImg();
/*  124 */       Game_Calendar.updateAge(false);
/*      */       
/*  126 */       GameThread_Events.THREAD_TURN_ID = Game_Calendar.TURN_ID;
/*      */       
/*  128 */       M_GameState.initChannelsTurns();
/*  129 */     } catch (Exception exception) {
/*  130 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_UpdatePlayersCivID() {
/*  137 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  138 */       if (Game.getCiv(b).getCivTag().equals(playerKey)) {
/*  139 */         Game.player.iCivID = b;
/*      */         break;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_InitCivsData() {
/*  146 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  147 */       Game.getCiv(b).initTechTree();
/*  148 */       Game.getCiv(b).initGoodsProduced();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_BuildTechTree() {
/*  154 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  155 */       Game.getCiv(b).buildTechTree_Load();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void loadSave_UpdateDiplomacyPerMonth() {
/*  160 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  161 */       Game.getCiv(b).updateDiplomacyPerMonth();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void loadSave_InitCivsData_CoresReligionGenerals() {
/*  166 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  167 */       (Game.getCiv(b)).convertReligion.buildProvincesConvertReligion(b);
/*  168 */       (Game.getCiv(b)).civilizationCores.buildProvincesNonCore(b);
/*  169 */       (Game.getCiv(b)).armiesWithoutGenerals.buildArmiesWithoutGenerals(b);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_Population() {
/*      */     try {
/*  178 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Population.json");
/*      */       
/*  180 */       Json json = new Json();
/*  181 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  183 */       byte b = 0;
/*      */       
/*  185 */       for (JsonValue jsonValue : arrayList) {
/*  186 */         ProvinceData_Population provinceData_Population = (ProvinceData_Population)json.readValue(ProvinceData_Population.class, jsonValue);
/*      */         
/*  188 */         Game.lProvincesPopulation.set(b++, provinceData_Population);
/*      */       } 
/*      */       
/*  191 */       arrayList.clear();
/*  192 */       arrayList = null;
/*  193 */     } catch (Exception exception) {
/*  194 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvincePopulationData() {
/*      */     try {
/*  200 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  201 */         Game.getProvince(b).buildPopulation_LoadGame();
/*      */       }
/*  203 */     } catch (Exception exception) {
/*  204 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvinceCores() {
/*      */     try {
/*  210 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  211 */         Game.getProvince(b).updateCoresSize();
/*  212 */         Game.getProvince(b).updateHaveACore();
/*      */       } 
/*  214 */     } catch (Exception exception) {
/*  215 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvinceData() {
/*      */     try {
/*  221 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  222 */         Game.getProvince(b).updateBuildingLimit();
/*  223 */         Game.getProvince(b).updateInfrastructureMax();
/*      */       } 
/*  225 */     } catch (Exception exception) {
/*  226 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_Vassals() {
/*      */     try {
/*  234 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Vassals.json").exists()) {
/*  235 */         FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Vassals.json");
/*      */         
/*  237 */         Json json = new Json();
/*  238 */         ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */         
/*  240 */         for (JsonValue jsonValue : arrayList) {
/*  241 */           Vassal vassal = (Vassal)json.readValue(Vassal.class, jsonValue);
/*      */           
/*  243 */           (Game.getCiv(Game.getCiv(vassal.c).getPuppetOfCivID())).diplomacy.setVassal_LoadData(vassal.c, vassal.tL, vassal.mL, vassal.cW, vassal.lD);
/*      */         } 
/*      */         
/*  246 */         arrayList.clear();
/*  247 */         arrayList = null;
/*  248 */         return true;
/*      */       } 
/*      */       
/*  251 */       return false;
/*      */     }
/*  253 */     catch (Exception exception) {
/*  254 */       CFG.exceptionStack(exception);
/*      */ 
/*      */       
/*  257 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_ProvincesBuildings(int paramInt) {
/*      */     try {
/*  264 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Buildings_" + paramInt + ".json").exists()) {
/*  265 */         FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Buildings_" + paramInt + ".json");
/*      */         
/*  267 */         Json json = new Json();
/*  268 */         ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */         
/*  270 */         for (JsonValue jsonValue : arrayList) {
/*  271 */           SaveManager.ScenarioData_Buildings scenarioData_Buildings = (SaveManager.ScenarioData_Buildings)json.readValue(SaveManager.ScenarioData_Buildings.class, jsonValue);
/*      */           
/*  273 */           if (scenarioData_Buildings.pid >= 0 && scenarioData_Buildings.pid < Game.getProvincesSize()) {
/*  274 */             byte b; int i; for (b = 0, i = scenarioData_Buildings.b0.size(); b < i; b++) {
/*      */               try {
/*  276 */                 Game.getProvince(scenarioData_Buildings.pid).addNewBuilding(new ProvinceConstructedBuilding(((Integer)scenarioData_Buildings.b0.get(b)).intValue(), ((Integer)scenarioData_Buildings.b1.get(b)).intValue()));
/*  277 */               } catch (Exception exception) {
/*  278 */                 CFG.exceptionStack(exception);
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */         
/*  284 */         arrayList.clear();
/*  285 */         arrayList = null;
/*  286 */         return true;
/*      */       } 
/*      */       
/*  289 */       return false;
/*      */     }
/*  291 */     catch (Exception exception) {
/*  292 */       CFG.exceptionStack(exception);
/*      */ 
/*      */       
/*  295 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceConstructionBuilding() {
/*      */     try {
/*  302 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_BuildingsConstruction.json");
/*      */       
/*  304 */       Json json = new Json();
/*  305 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  307 */       for (JsonValue jsonValue : arrayList) {
/*  308 */         SaveGameManager.ScenarioData_ProvinceConstructionBuilding scenarioData_ProvinceConstructionBuilding = (SaveGameManager.ScenarioData_ProvinceConstructionBuilding)json.readValue(SaveGameManager.ScenarioData_ProvinceConstructionBuilding.class, jsonValue);
/*      */         
/*  310 */         if (scenarioData_ProvinceConstructionBuilding.p >= 0 && scenarioData_ProvinceConstructionBuilding.p < Game.getProvincesSize()) {
/*  311 */           byte b; int i; for (b = 0, i = scenarioData_ProvinceConstructionBuilding.b0.size(); b < i; b++) {
/*  312 */             Game.getProvince(scenarioData_ProvinceConstructionBuilding.p).addBuildingConstruction_Load(new ProvinceConstructionBuilding(((Integer)scenarioData_ProvinceConstructionBuilding.b0.get(b)).intValue(), ((Integer)scenarioData_ProvinceConstructionBuilding.b1.get(b)).intValue(), ((Integer)scenarioData_ProvinceConstructionBuilding.ct.get(b)).intValue(), ((Integer)scenarioData_ProvinceConstructionBuilding.ctL.get(b)).intValue()));
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  317 */       arrayList.clear();
/*  318 */       arrayList = null;
/*  319 */     } catch (Exception exception) {
/*  320 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestDaysLeft() {
/*      */     try {
/*  328 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestEconomy.json");
/*      */       
/*  330 */       Json json = new Json();
/*  331 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  333 */       for (JsonValue jsonValue : arrayList) {
/*  334 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  336 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  337 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  338 */             Game.getProvince(save_ProvinceInvest.p).addInvestInProvince_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  343 */       arrayList.clear();
/*  344 */       arrayList = null;
/*  345 */     } catch (Exception exception) {
/*  346 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestTax() {
/*      */     try {
/*  354 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestTax.json");
/*      */       
/*  356 */       Json json = new Json();
/*  357 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  359 */       for (JsonValue jsonValue : arrayList) {
/*  360 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  362 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  363 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  364 */             Game.getProvince(save_ProvinceInvest.p).addIncreaseTaxEfficiencyInProvince_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  369 */       arrayList.clear();
/*  370 */       arrayList = null;
/*  371 */     } catch (Exception exception) {
/*  372 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestManpower() {
/*      */     try {
/*  380 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestManpower.json");
/*      */       
/*  382 */       Json json = new Json();
/*  383 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  385 */       for (JsonValue jsonValue : arrayList) {
/*  386 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  388 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  389 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  390 */             Game.getProvince(save_ProvinceInvest.p).addIncreaseManpowerInProvince_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  395 */       arrayList.clear();
/*  396 */       arrayList = null;
/*  397 */     } catch (Exception exception) {
/*  398 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestGrowthRate() {
/*      */     try {
/*  406 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestGrowth.json");
/*      */       
/*  408 */       Json json = new Json();
/*  409 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  411 */       for (JsonValue jsonValue : arrayList) {
/*  412 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  414 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  415 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  416 */             Game.getProvince(save_ProvinceInvest.p).addIncreaseGrowthRateInProvince_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  421 */       arrayList.clear();
/*  422 */       arrayList = null;
/*  423 */     } catch (Exception exception) {
/*  424 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestInfrastructure() {
/*      */     try {
/*  432 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestInfrastructure.json");
/*      */       
/*  434 */       Json json = new Json();
/*  435 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  437 */       for (JsonValue jsonValue : arrayList) {
/*  438 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  440 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  441 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  442 */             Game.getProvince(save_ProvinceInvest.p).addDevelopInfrastructure_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  447 */       arrayList.clear();
/*  448 */       arrayList = null;
/*  449 */     } catch (Exception exception) {
/*  450 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceCoreCreation() {
/*      */     try {
/*  458 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_CoreCreation.json");
/*      */       
/*  460 */       Json json = new Json();
/*  461 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  463 */       for (JsonValue jsonValue : arrayList) {
/*  464 */         SaveGameManager.Save_ProvinceInvest_Single save_ProvinceInvest_Single = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jsonValue);
/*      */         
/*  466 */         if (save_ProvinceInvest_Single.p >= 0 && save_ProvinceInvest_Single.p < Game.getProvincesSize()) {
/*  467 */           Game.getProvince(save_ProvinceInvest_Single.p).addCoreCreation_Load(save_ProvinceInvest_Single.d, save_ProvinceInvest_Single.n);
/*      */         }
/*      */       } 
/*      */       
/*  471 */       arrayList.clear();
/*  472 */       arrayList = null;
/*  473 */     } catch (Exception exception) {
/*  474 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceReligionConversion() {
/*      */     try {
/*  482 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Conversion.json");
/*      */       
/*  484 */       Json json = new Json();
/*  485 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  487 */       for (JsonValue jsonValue : arrayList) {
/*  488 */         SaveGameManager.Save_ProvinceInvest_Single save_ProvinceInvest_Single = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jsonValue);
/*      */         
/*  490 */         if (save_ProvinceInvest_Single.p >= 0 && save_ProvinceInvest_Single.p < Game.getProvincesSize()) {
/*  491 */           Game.getProvince(save_ProvinceInvest_Single.p).addReligionConversion_Load(save_ProvinceInvest_Single.d, save_ProvinceInvest_Single.n);
/*      */         }
/*      */       } 
/*      */       
/*  495 */       arrayList.clear();
/*  496 */       arrayList = null;
/*  497 */     } catch (Exception exception) {
/*  498 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceWonderConstruction() {
/*      */     try {
/*  506 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_WonderConstruction.json");
/*      */       
/*  508 */       Json json = new Json();
/*  509 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  511 */       for (JsonValue jsonValue : arrayList) {
/*  512 */         SaveGameManager.Save_ProvinceInvest_Single save_ProvinceInvest_Single = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jsonValue);
/*      */         
/*  514 */         if (save_ProvinceInvest_Single.p >= 0 && save_ProvinceInvest_Single.p < Game.getProvincesSize()) {
/*  515 */           Game.getProvince(save_ProvinceInvest_Single.p).addWonderConstruction_Load(save_ProvinceInvest_Single.d, save_ProvinceInvest_Single.n);
/*      */         }
/*      */       } 
/*      */       
/*  519 */       arrayList.clear();
/*  520 */       arrayList = null;
/*  521 */     } catch (Exception exception) {
/*  522 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsNukesProduction() {
/*      */     try {
/*  530 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/NukesProduction.json");
/*      */       
/*  532 */       Json json = new Json();
/*  533 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  535 */       for (JsonValue jsonValue : arrayList) {
/*  536 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  538 */         if (save_ProvinceInvest.p > 0 && save_ProvinceInvest.p < Game.getCivsSize()) {
/*  539 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  540 */             Game.getCiv(save_ProvinceInvest.p).addNukeProduction_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  545 */       arrayList.clear();
/*  546 */       arrayList = null;
/*  547 */     } catch (Exception exception) {
/*  548 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_Civs() {
/*  556 */     Game.lCivs.add(Game.getNeutralCivilization());
/*  557 */     ((Civilization)Game.lCivs.get(0)).iCivID = 0;
/*      */     
/*      */     try {
/*  560 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Civs.json");
/*      */       
/*  562 */       Json json = new Json();
/*  563 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  565 */       byte b = 1;
/*      */       
/*  567 */       for (JsonValue jsonValue : arrayList) {
/*  568 */         CivData civData = (CivData)json.readValue(CivData.class, jsonValue);
/*      */         
/*  570 */         Game.LoadCivilizationData loadCivilizationData = Game.loadCivilization(civData.t);
/*      */         
/*  572 */         Game.lCivs.add(new Civilization(b, civData.t, civData.p, loadCivilizationData.iR, loadCivilizationData.iG, loadCivilizationData.iB, civData.c, civData.r, loadCivilizationData.GroupID, true));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  579 */         b++;
/*  580 */         civData = null;
/*      */       } 
/*      */       
/*  583 */       arrayList.clear();
/*  584 */       arrayList = null;
/*  585 */     } catch (Exception exception) {
/*  586 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  589 */     Game.iCivsSize = Game.lCivs.size();
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs2() {
/*      */     try {
/*  594 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Civs2.json");
/*      */       
/*  596 */       Json json = new Json();
/*  597 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  599 */       byte b = 1;
/*      */       
/*  601 */       for (JsonValue jsonValue : arrayList) {
/*  602 */         CivData2 civData2 = (CivData2)json.readValue(CivData2.class, jsonValue);
/*      */         
/*  604 */         civData2.update(b);
/*      */         
/*  606 */         b++;
/*  607 */         civData2 = null;
/*      */       } 
/*      */       
/*  610 */       arrayList.clear();
/*  611 */       arrayList = null;
/*  612 */     } catch (Exception exception) {
/*  613 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs3() {
/*      */     try {
/*  619 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Civs3.json");
/*      */       
/*  621 */       Json json = new Json();
/*  622 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  624 */       byte b = 1;
/*      */       
/*  626 */       for (JsonValue jsonValue : arrayList) {
/*  627 */         CivData3 civData3 = (CivData3)json.readValue(CivData3.class, jsonValue);
/*      */         
/*  629 */         (Game.getCiv(b)).civData3 = civData3;
/*      */         
/*  631 */         b++;
/*  632 */         civData3 = null;
/*      */       } 
/*      */       
/*  635 */       arrayList.clear();
/*  636 */       arrayList = null;
/*  637 */     } catch (Exception exception) {
/*  638 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs4() {
/*      */     try {
/*  644 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Civs4.json");
/*      */       
/*  646 */       Json json = new Json();
/*  647 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  649 */       byte b = 1;
/*      */       
/*  651 */       for (JsonValue jsonValue : arrayList) {
/*  652 */         CivData4 civData4 = (CivData4)json.readValue(CivData4.class, jsonValue);
/*      */         
/*  654 */         (Game.getCiv(b)).civData4 = civData4;
/*      */         
/*  656 */         b++;
/*  657 */         civData4 = null;
/*      */       } 
/*      */       
/*  660 */       arrayList.clear();
/*  661 */       arrayList = null;
/*  662 */     } catch (Exception exception) {
/*  663 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsUnlockedTechnologies() {
/*      */     try {
/*  671 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/UnlockedTechnologies.json");
/*      */       
/*  673 */       Json json = new Json();
/*  674 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  676 */       byte b = 1;
/*      */       
/*  678 */       for (JsonValue jsonValue : arrayList) {
/*  679 */         SaveGameManager.Save_Civ_UnlockedTechnologies save_Civ_UnlockedTechnologies = (SaveGameManager.Save_Civ_UnlockedTechnologies)json.readValue(SaveGameManager.Save_Civ_UnlockedTechnologies.class, jsonValue);
/*      */         
/*      */         byte b1;
/*  682 */         for (b1 = 0; b1 < save_Civ_UnlockedTechnologies.a; b1++) {
/*  683 */           Game.getCiv(b).setTechnologyResearched(b1, true);
/*      */         }
/*      */         
/*      */         int i;
/*  687 */         for (b1 = 0, i = save_Civ_UnlockedTechnologies.u.size(); b1 < i; b1++) {
/*  688 */           Game.getCiv(b).setTechnologyResearched(((Integer)save_Civ_UnlockedTechnologies.u.get(b1)).intValue(), true);
/*      */         }
/*      */         
/*  691 */         b++;
/*  692 */         save_Civ_UnlockedTechnologies = null;
/*      */       } 
/*      */       
/*  695 */       arrayList.clear();
/*  696 */       arrayList = null;
/*  697 */     } catch (Exception exception) {
/*  698 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsResearchProgress() {
/*      */     try {
/*  706 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/ResearchProgress.json");
/*      */       
/*  708 */       Json json = new Json();
/*  709 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  711 */       byte b = 1;
/*      */       
/*  713 */       for (JsonValue jsonValue : arrayList) {
/*  714 */         SaveGameManager.Save_Civ_ResearchProgress save_Civ_ResearchProgress = (SaveGameManager.Save_Civ_ResearchProgress)json.readValue(SaveGameManager.Save_Civ_ResearchProgress.class, jsonValue);
/*      */         
/*  716 */         for (byte b1 = 0; b1 < save_Civ_ResearchProgress.t.size(); b1++) {
/*  717 */           (Game.getCiv(b)).lResearching.add(new TechnologyResearch(((Integer)save_Civ_ResearchProgress.t.get(b1)).intValue(), ((Integer)save_Civ_ResearchProgress.p.get(b1)).intValue() / 1000.0F));
/*      */         }
/*      */         
/*  720 */         b++;
/*  721 */         save_Civ_ResearchProgress = null;
/*      */       } 
/*      */       
/*  724 */       arrayList.clear();
/*  725 */       arrayList = null;
/*  726 */     } catch (Exception exception) {
/*  727 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLaws() {
/*      */     try {
/*  735 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Laws.json");
/*      */       
/*  737 */       Json json = new Json();
/*  738 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  740 */       byte b = 1;
/*      */       
/*  742 */       for (JsonValue jsonValue : arrayList) {
/*  743 */         SaveGameManager.Save_Civ_Laws save_Civ_Laws = (SaveGameManager.Save_Civ_Laws)json.readValue(SaveGameManager.Save_Civ_Laws.class, jsonValue); byte b1;
/*      */         int i;
/*  745 */         for (b1 = 0, i = save_Civ_Laws.l.size(); b1 < i; b1++) {
/*  746 */           (Game.getCiv(b)).laws.set(b1, save_Civ_Laws.l.get(b1));
/*      */           
/*  748 */           LawsManager.updateCivBonuses(b1, ((Integer)save_Civ_Laws.l.get(b1)).intValue(), b, 1.0F);
/*      */         } 
/*      */         
/*  751 */         b++;
/*  752 */         save_Civ_Laws = null;
/*      */       } 
/*      */       
/*  755 */       arrayList.clear();
/*  756 */       arrayList = null;
/*  757 */     } catch (Exception exception) {
/*  758 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsRecruitArmyCreate() {
/*      */     try {
/*  766 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RecruitArmyCreate.json");
/*      */       
/*  768 */       Json json = new Json();
/*  769 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  771 */       for (JsonValue jsonValue : arrayList) {
/*  772 */         SaveGameManager.Save_Civ_RecruitArmyCreate save_Civ_RecruitArmyCreate = (SaveGameManager.Save_Civ_RecruitArmyCreate)json.readValue(SaveGameManager.Save_Civ_RecruitArmyCreate.class, jsonValue); byte b;
/*      */         int i;
/*  774 */         for (b = 0, i = save_Civ_RecruitArmyCreate.k.size(); b < i; b++) {
/*  775 */           (Game.getCiv(save_Civ_RecruitArmyCreate.c)).lCreateNewArmy.put(save_Civ_RecruitArmyCreate.k.get(b), save_Civ_RecruitArmyCreate.p.get(b));
/*      */         }
/*      */         
/*  778 */         save_Civ_RecruitArmyCreate = null;
/*      */       } 
/*      */       
/*  781 */       arrayList.clear();
/*  782 */       arrayList = null;
/*  783 */     } catch (Exception exception) {
/*  784 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsRecruitArmy() {
/*      */     try {
/*  790 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RecruitArmy.json");
/*      */       
/*  792 */       Json json = new Json();
/*  793 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  795 */       for (JsonValue jsonValue : arrayList) {
/*  796 */         SaveGameManager.Save_Civ_RecruitArmy save_Civ_RecruitArmy = (SaveGameManager.Save_Civ_RecruitArmy)json.readValue(SaveGameManager.Save_Civ_RecruitArmy.class, jsonValue); byte b;
/*      */         int i;
/*  798 */         for (b = 0, i = save_Civ_RecruitArmy.a.size(); b < i; b++) {
/*  799 */           Game.getCiv(save_Civ_RecruitArmy.c).addRecruitArmy_Load(save_Civ_RecruitArmy.a.get(b));
/*      */         }
/*      */         
/*  802 */         Game.getCiv(save_Civ_RecruitArmy.c).addRecruitArmy_LoadUpdateSize();
/*      */         
/*  804 */         save_Civ_RecruitArmy = null;
/*      */       } 
/*      */       
/*  807 */       arrayList.clear();
/*  808 */       arrayList = null;
/*  809 */     } catch (Exception exception) {
/*  810 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_ProvincesArmy_MoreFiles(int paramInt) {
/*      */     try {
/*  818 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Armies_" + paramInt + ".json").exists()) {
/*  819 */         FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Armies_" + paramInt + ".json");
/*      */         
/*  821 */         Json json = new Json();
/*  822 */         ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */         
/*  824 */         for (JsonValue jsonValue : arrayList) {
/*  825 */           SaveGameManager.Save_Provinces_ArmyDivision save_Provinces_ArmyDivision = (SaveGameManager.Save_Provinces_ArmyDivision)json.readValue(SaveGameManager.Save_Provinces_ArmyDivision.class, jsonValue);
/*      */           
/*  827 */           Game.getProvince(save_Provinces_ArmyDivision.p).addArmy_Load(new ArmyDivision(save_Provinces_ArmyDivision));
/*      */           
/*  829 */           save_Provinces_ArmyDivision = null;
/*      */         } 
/*      */         
/*  832 */         arrayList.clear();
/*  833 */         arrayList = null;
/*      */         
/*  835 */         return true;
/*      */       } 
/*      */       
/*  838 */       return false;
/*      */     }
/*  840 */     catch (Exception exception) {
/*  841 */       CFG.exceptionStack(exception);
/*      */ 
/*      */       
/*  844 */       return false;
/*      */     } 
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
/*      */   public static final void loadSave_MapPlagues() {
/*      */     try {
/*  895 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Plagues.json");
/*      */       
/*  897 */       Json json = new Json();
/*  898 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  900 */       PlagueManager.activePlagues.clear();
/*      */       
/*  902 */       for (JsonValue jsonValue : arrayList) {
/*  903 */         Plague plague = (Plague)json.readValue(Plague.class, jsonValue);
/*      */         
/*  905 */         PlagueManager.activePlagues.add(plague);
/*      */         
/*  907 */         plague = null;
/*      */       } 
/*      */       
/*  910 */       arrayList.clear();
/*  911 */       arrayList = null;
/*  912 */     } catch (Exception exception) {
/*  913 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvincesPlagues() {
/*      */     try {
/*  921 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Plagues.json");
/*      */       
/*  923 */       Json json = new Json();
/*  924 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  926 */       for (JsonValue jsonValue : arrayList) {
/*  927 */         SaveGameManager.Save_Province_Plague save_Province_Plague = (SaveGameManager.Save_Province_Plague)json.readValue(SaveGameManager.Save_Province_Plague.class, jsonValue);
/*      */         
/*  929 */         (Game.getProvince(save_Province_Plague.p)).provincePlague = save_Province_Plague.l;
/*      */         
/*  931 */         save_Province_Plague = null;
/*      */       } 
/*      */       
/*  934 */       arrayList.clear();
/*  935 */       arrayList = null;
/*  936 */     } catch (Exception exception) {
/*  937 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsUnlockedAdvantages() {
/*      */     try {
/*  945 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Advantages.json");
/*      */       
/*  947 */       Json json = new Json();
/*  948 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  950 */       byte b = 1;
/*      */       
/*  952 */       for (JsonValue jsonValue : arrayList) {
/*  953 */         SaveGameManager.Save_Civ_UnlockedAdvantages save_Civ_UnlockedAdvantages = (SaveGameManager.Save_Civ_UnlockedAdvantages)json.readValue(SaveGameManager.Save_Civ_UnlockedAdvantages.class, jsonValue); byte b1;
/*      */         int i;
/*  955 */         for (b1 = 0, i = save_Civ_UnlockedAdvantages.a.size(); b1 < i; b1++) {
/*  956 */           (Game.getCiv(b)).lAdvantages.add(new CivilizationLegacy(((Integer)save_Civ_UnlockedAdvantages.a.get(b1)).intValue(), ((Integer)save_Civ_UnlockedAdvantages.l.get(b1)).intValue()));
/*      */           
/*      */           try {
/*  959 */             for (int j = ((Integer)save_Civ_UnlockedAdvantages.l.get(b1)).intValue(); j >= 0; j--) {
/*  960 */               AdvantagesManager.updateCivBonuses(((Integer)save_Civ_UnlockedAdvantages.a.get(b1)).intValue(), j, b, true);
/*      */             }
/*  962 */           } catch (Exception exception) {
/*  963 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/*  967 */         (Game.getCiv(b)).iAdvantagesSize = (Game.getCiv(b)).lAdvantages.size();
/*      */         
/*  969 */         b++;
/*  970 */         save_Civ_UnlockedAdvantages = null;
/*      */       } 
/*      */       
/*  973 */       arrayList.clear();
/*  974 */       arrayList = null;
/*  975 */     } catch (Exception exception) {
/*  976 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsRulers() {
/*      */     try {
/*  985 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Rulers.json");
/*      */       
/*  987 */       Json json = new Json();
/*  988 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  990 */       byte b = 1;
/*      */       
/*  992 */       for (JsonValue jsonValue : arrayList) {
/*  993 */         SaveGameManager.Save_Civ_Ruler save_Civ_Ruler = (SaveGameManager.Save_Civ_Ruler)json.readValue(SaveGameManager.Save_Civ_Ruler.class, jsonValue);
/*      */         
/*  995 */         (Game.getCiv(b)).ruler = new Ruler(save_Civ_Ruler);
/*      */         
/*  997 */         b++;
/*  998 */         save_Civ_Ruler = null;
/*      */       } 
/*      */       
/* 1001 */       arrayList.clear();
/* 1002 */       arrayList = null;
/* 1003 */     } catch (Exception exception) {
/* 1004 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsRulers_Bonuses() {
/*      */     try {
/* 1010 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RulersBonuses.json");
/*      */       
/* 1012 */       Json json = new Json();
/* 1013 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1015 */       byte b = 1;
/*      */       
/* 1017 */       for (JsonValue jsonValue : arrayList) {
/* 1018 */         CivilizationBonuses civilizationBonuses = (CivilizationBonuses)json.readValue(CivilizationBonuses.class, jsonValue);
/*      */         
/* 1020 */         if ((Game.getCiv(b)).ruler != null) {
/* 1021 */           (Game.getCiv(b)).ruler.initRulerBonuses_Load(b, civilizationBonuses);
/*      */         }
/*      */         
/* 1024 */         b++;
/* 1025 */         civilizationBonuses = null;
/*      */       } 
/*      */       
/* 1028 */       arrayList.clear();
/* 1029 */       arrayList = null;
/* 1030 */     } catch (Exception exception) {
/* 1031 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsAdmBonuses() {
/*      */     try {
/* 1039 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorAdministrationBonuses.json");
/*      */       
/* 1041 */       Json json = new Json();
/* 1042 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1044 */       byte b = 1;
/*      */       
/* 1046 */       for (JsonValue jsonValue : arrayList) {
/* 1047 */         Advisor advisor = (Advisor)json.readValue(Advisor.class, jsonValue);
/*      */         
/* 1049 */         if (advisor != null) {
/* 1050 */           (Game.getCiv(b)).advisorAdministration = advisor;
/*      */         }
/*      */         
/* 1053 */         b++;
/* 1054 */         advisor = null;
/*      */       } 
/*      */       
/* 1057 */       arrayList.clear();
/* 1058 */       arrayList = null;
/* 1059 */     } catch (Exception exception) {
/* 1060 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsAdm() {
/*      */     try {
/* 1067 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorAdministration.json");
/*      */       
/* 1069 */       Json json = new Json();
/* 1070 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1072 */       byte b = 1;
/*      */       
/* 1074 */       for (JsonValue jsonValue : arrayList) {
/* 1075 */         SaveGameManager.Save_Civ_Advisor save_Civ_Advisor = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jsonValue);
/*      */         
/* 1077 */         if (save_Civ_Advisor != null) {
/* 1078 */           (Game.getCiv(b)).advisorAdministration.sName = save_Civ_Advisor.n;
/*      */           
/* 1080 */           (Game.getCiv(b)).advisorAdministration.iYearOfBirth = save_Civ_Advisor.y;
/* 1081 */           (Game.getCiv(b)).advisorAdministration.iMonthOfBirth = save_Civ_Advisor.m;
/* 1082 */           (Game.getCiv(b)).advisorAdministration.iDayOfBirth = save_Civ_Advisor.d;
/*      */           
/* 1084 */           (Game.getCiv(b)).advisorAdministration.sIMG = save_Civ_Advisor.g;
/* 1085 */           (Game.getCiv(b)).advisorAdministration.imageID = save_Civ_Advisor.e;
/*      */           
/* 1087 */           (Game.getCiv(b)).advisorAdministration.iLevel = save_Civ_Advisor.l;
/*      */           
/*      */           try {
/* 1090 */             AdvisorManager.updateCivBonuses((Game.getCiv(b)).advisorAdministration, b, 1);
/* 1091 */           } catch (Exception exception) {
/* 1092 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/* 1096 */         b++;
/* 1097 */         save_Civ_Advisor = null;
/*      */       } 
/*      */       
/* 1100 */       arrayList.clear();
/* 1101 */       arrayList = null;
/* 1102 */     } catch (Exception exception) {
/* 1103 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsEconomyBonuses() {
/*      */     try {
/* 1111 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorEconomyBonuses.json");
/*      */       
/* 1113 */       Json json = new Json();
/* 1114 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1116 */       byte b = 1;
/*      */       
/* 1118 */       for (JsonValue jsonValue : arrayList) {
/* 1119 */         Advisor advisor = (Advisor)json.readValue(Advisor.class, jsonValue);
/*      */         
/* 1121 */         if (advisor != null) {
/* 1122 */           (Game.getCiv(b)).advisorEconomy = advisor;
/*      */         }
/*      */         
/* 1125 */         b++;
/* 1126 */         advisor = null;
/*      */       } 
/*      */       
/* 1129 */       arrayList.clear();
/* 1130 */       arrayList = null;
/* 1131 */     } catch (Exception exception) {
/* 1132 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsEconomy() {
/*      */     try {
/* 1139 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorEconomy.json");
/*      */       
/* 1141 */       Json json = new Json();
/* 1142 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1144 */       byte b = 1;
/*      */       
/* 1146 */       for (JsonValue jsonValue : arrayList) {
/* 1147 */         SaveGameManager.Save_Civ_Advisor save_Civ_Advisor = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jsonValue);
/*      */         
/* 1149 */         if (save_Civ_Advisor != null) {
/* 1150 */           (Game.getCiv(b)).advisorEconomy.sName = save_Civ_Advisor.n;
/*      */           
/* 1152 */           (Game.getCiv(b)).advisorEconomy.iYearOfBirth = save_Civ_Advisor.y;
/* 1153 */           (Game.getCiv(b)).advisorEconomy.iMonthOfBirth = save_Civ_Advisor.m;
/* 1154 */           (Game.getCiv(b)).advisorEconomy.iDayOfBirth = save_Civ_Advisor.d;
/*      */           
/* 1156 */           (Game.getCiv(b)).advisorEconomy.sIMG = save_Civ_Advisor.g;
/* 1157 */           (Game.getCiv(b)).advisorEconomy.imageID = save_Civ_Advisor.e;
/*      */           
/* 1159 */           (Game.getCiv(b)).advisorEconomy.iLevel = save_Civ_Advisor.l;
/*      */           
/*      */           try {
/* 1162 */             AdvisorManager.updateCivBonuses((Game.getCiv(b)).advisorEconomy, b, 1);
/* 1163 */           } catch (Exception exception) {
/* 1164 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/* 1168 */         b++;
/* 1169 */         save_Civ_Advisor = null;
/*      */       } 
/*      */       
/* 1172 */       arrayList.clear();
/* 1173 */       arrayList = null;
/* 1174 */     } catch (Exception exception) {
/* 1175 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsInnovationBonuses() {
/*      */     try {
/* 1183 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorInnovationBonuses.json");
/*      */       
/* 1185 */       Json json = new Json();
/* 1186 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1188 */       byte b = 1;
/*      */       
/* 1190 */       for (JsonValue jsonValue : arrayList) {
/* 1191 */         Advisor advisor = (Advisor)json.readValue(Advisor.class, jsonValue);
/*      */         
/* 1193 */         if (advisor != null) {
/* 1194 */           (Game.getCiv(b)).advisorTechnology = advisor;
/*      */         }
/*      */         
/* 1197 */         b++;
/* 1198 */         advisor = null;
/*      */       } 
/*      */       
/* 1201 */       arrayList.clear();
/* 1202 */       arrayList = null;
/* 1203 */     } catch (Exception exception) {
/* 1204 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsInnovation() {
/*      */     try {
/* 1211 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorInnovation.json");
/*      */       
/* 1213 */       Json json = new Json();
/* 1214 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1216 */       byte b = 1;
/*      */       
/* 1218 */       for (JsonValue jsonValue : arrayList) {
/* 1219 */         SaveGameManager.Save_Civ_Advisor save_Civ_Advisor = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jsonValue);
/*      */         
/* 1221 */         if (save_Civ_Advisor != null) {
/* 1222 */           (Game.getCiv(b)).advisorTechnology.sName = save_Civ_Advisor.n;
/*      */           
/* 1224 */           (Game.getCiv(b)).advisorTechnology.iYearOfBirth = save_Civ_Advisor.y;
/* 1225 */           (Game.getCiv(b)).advisorTechnology.iMonthOfBirth = save_Civ_Advisor.m;
/* 1226 */           (Game.getCiv(b)).advisorTechnology.iDayOfBirth = save_Civ_Advisor.d;
/*      */           
/* 1228 */           (Game.getCiv(b)).advisorTechnology.sIMG = save_Civ_Advisor.g;
/* 1229 */           (Game.getCiv(b)).advisorTechnology.imageID = save_Civ_Advisor.e;
/*      */           
/* 1231 */           (Game.getCiv(b)).advisorTechnology.iLevel = save_Civ_Advisor.l;
/*      */           
/*      */           try {
/* 1234 */             AdvisorManager.updateCivBonuses((Game.getCiv(b)).advisorTechnology, b, 1);
/* 1235 */           } catch (Exception exception) {
/* 1236 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/* 1240 */         b++;
/* 1241 */         save_Civ_Advisor = null;
/*      */       } 
/*      */       
/* 1244 */       arrayList.clear();
/* 1245 */       arrayList = null;
/* 1246 */     } catch (Exception exception) {
/* 1247 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsMilitaryBonuses() {
/*      */     try {
/* 1255 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorMilitaryBonuses.json");
/*      */       
/* 1257 */       Json json = new Json();
/* 1258 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1260 */       byte b = 1;
/*      */       
/* 1262 */       for (JsonValue jsonValue : arrayList) {
/* 1263 */         Advisor advisor = (Advisor)json.readValue(Advisor.class, jsonValue);
/*      */         
/* 1265 */         if (advisor != null) {
/* 1266 */           (Game.getCiv(b)).advisorMilitary = advisor;
/*      */         }
/*      */         
/* 1269 */         b++;
/* 1270 */         advisor = null;
/*      */       } 
/*      */       
/* 1273 */       arrayList.clear();
/* 1274 */       arrayList = null;
/* 1275 */     } catch (Exception exception) {
/* 1276 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsMilitary() {
/*      */     try {
/* 1283 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorMilitary.json");
/*      */       
/* 1285 */       Json json = new Json();
/* 1286 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1288 */       byte b = 1;
/*      */       
/* 1290 */       for (JsonValue jsonValue : arrayList) {
/* 1291 */         SaveGameManager.Save_Civ_Advisor save_Civ_Advisor = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jsonValue);
/*      */         
/* 1293 */         if (save_Civ_Advisor != null) {
/* 1294 */           (Game.getCiv(b)).advisorMilitary.sName = save_Civ_Advisor.n;
/*      */           
/* 1296 */           (Game.getCiv(b)).advisorMilitary.iYearOfBirth = save_Civ_Advisor.y;
/* 1297 */           (Game.getCiv(b)).advisorMilitary.iMonthOfBirth = save_Civ_Advisor.m;
/* 1298 */           (Game.getCiv(b)).advisorMilitary.iDayOfBirth = save_Civ_Advisor.d;
/*      */           
/* 1300 */           (Game.getCiv(b)).advisorMilitary.sIMG = save_Civ_Advisor.g;
/* 1301 */           (Game.getCiv(b)).advisorMilitary.imageID = save_Civ_Advisor.e;
/*      */           
/* 1303 */           (Game.getCiv(b)).advisorMilitary.iLevel = save_Civ_Advisor.l;
/*      */           
/*      */           try {
/* 1306 */             AdvisorManager.updateCivBonuses((Game.getCiv(b)).advisorMilitary, b, 1);
/* 1307 */           } catch (Exception exception) {
/* 1308 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/* 1312 */         b++;
/* 1313 */         save_Civ_Advisor = null;
/*      */       } 
/*      */       
/* 1316 */       arrayList.clear();
/* 1317 */       arrayList = null;
/* 1318 */     } catch (Exception exception) {
/* 1319 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsGeneralsNotAssigned() {
/*      */     try {
/* 1327 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/GeneralsNotAssigned.json");
/*      */       
/* 1329 */       Json json = new Json();
/* 1330 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1332 */       for (JsonValue jsonValue : arrayList) {
/* 1333 */         ArmyGeneral armyGeneral = (ArmyGeneral)json.readValue(ArmyGeneral.class, jsonValue);
/*      */         
/* 1335 */         if (armyGeneral != null) {
/* 1336 */           Game.getCiv(armyGeneral.c).addGeneral(armyGeneral);
/*      */         }
/*      */         
/* 1339 */         armyGeneral = null;
/*      */       } 
/*      */       
/* 1342 */       arrayList.clear();
/* 1343 */       arrayList = null;
/* 1344 */     } catch (Exception exception) {
/* 1345 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsEventsData() {
/*      */     try {
/* 1353 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsData.json");
/*      */       
/* 1355 */       Json json = new Json();
/* 1356 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1358 */       byte b = 1;
/*      */       
/* 1360 */       for (JsonValue jsonValue : arrayList) {
/* 1361 */         CivilizationEventsData civilizationEventsData = (CivilizationEventsData)json.readValue(CivilizationEventsData.class, jsonValue);
/*      */         
/* 1363 */         (Game.getCiv(b)).eventsData = civilizationEventsData;
/*      */         
/* 1365 */         b++;
/* 1366 */         civilizationEventsData = null;
/*      */       } 
/*      */       
/* 1369 */       arrayList.clear();
/* 1370 */       arrayList = null;
/* 1371 */     } catch (Exception exception) {
/* 1372 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsEventsData2() {
/*      */     try {
/* 1378 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsData2.json");
/*      */       
/* 1380 */       Json json = new Json();
/* 1381 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1383 */       byte b = 1;
/*      */       
/* 1385 */       for (JsonValue jsonValue : arrayList) {
/* 1386 */         CivilizationEventsData2 civilizationEventsData2 = (CivilizationEventsData2)json.readValue(CivilizationEventsData2.class, jsonValue);
/*      */         
/* 1388 */         (Game.getCiv(b)).eventsData2 = civilizationEventsData2;
/*      */         
/* 1390 */         b++;
/* 1391 */         civilizationEventsData2 = null;
/*      */       } 
/*      */       
/* 1394 */       arrayList.clear();
/* 1395 */       arrayList = null;
/* 1396 */     } catch (Exception exception) {
/* 1397 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsEventsData3() {
/*      */     try {
/* 1403 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsData3.json");
/*      */       
/* 1405 */       Json json = new Json();
/* 1406 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1408 */       byte b = 1;
/*      */       
/* 1410 */       for (JsonValue jsonValue : arrayList) {
/* 1411 */         CivilizationEventsData3 civilizationEventsData3 = (CivilizationEventsData3)json.readValue(CivilizationEventsData3.class, jsonValue);
/*      */         
/* 1413 */         (Game.getCiv(b)).eventsData3 = civilizationEventsData3;
/*      */         
/* 1415 */         b++;
/* 1416 */         civilizationEventsData3 = null;
/*      */       } 
/*      */       
/* 1419 */       arrayList.clear();
/* 1420 */       arrayList = null;
/* 1421 */     } catch (Exception exception) {
/* 1422 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsTemporaryBonuses() {
/*      */     try {
/* 1430 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/BonusesTemp.json");
/*      */       
/* 1432 */       Json json = new Json();
/* 1433 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1435 */       byte b = 1;
/*      */       
/* 1437 */       for (JsonValue jsonValue : arrayList) {
/* 1438 */         SaveGameManager.Save_Civ_TemporaryBonuses save_Civ_TemporaryBonuses = (SaveGameManager.Save_Civ_TemporaryBonuses)json.readValue(SaveGameManager.Save_Civ_TemporaryBonuses.class, jsonValue);
/*      */         
/* 1440 */         if (save_Civ_TemporaryBonuses != null) {
/* 1441 */           for (byte b1 = 0; b1 < save_Civ_TemporaryBonuses.b.size(); b1++) {
/* 1442 */             Game.getCiv(b).addCivilizationBonus_Temporary(save_Civ_TemporaryBonuses.b.get(b1));
/*      */           }
/*      */         }
/*      */         
/* 1446 */         b++;
/* 1447 */         save_Civ_TemporaryBonuses = null;
/*      */       } 
/*      */       
/* 1450 */       arrayList.clear();
/* 1451 */       arrayList = null;
/* 1452 */     } catch (Exception exception) {
/* 1453 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsEventsVariables() {
/*      */     try {
/* 1461 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsVariables.json");
/*      */       
/* 1463 */       Json json = new Json();
/* 1464 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1466 */       byte b = 1;
/*      */       
/* 1468 */       for (JsonValue jsonValue : arrayList) {
/* 1469 */         CivilizationEventsData_Variables civilizationEventsData_Variables = (CivilizationEventsData_Variables)json.readValue(CivilizationEventsData_Variables.class, jsonValue);
/*      */         
/* 1471 */         if (civilizationEventsData_Variables != null) {
/* 1472 */           (Game.getCiv(b)).eventsDataVariables = civilizationEventsData_Variables;
/*      */         }
/*      */         
/* 1475 */         b++;
/* 1476 */         civilizationEventsData_Variables = null;
/*      */       } 
/*      */       
/* 1479 */       arrayList.clear();
/* 1480 */       arrayList = null;
/* 1481 */     } catch (Exception exception) {
/* 1482 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsEventsVariables2() {
/*      */     try {
/* 1488 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsVariables2.json");
/*      */       
/* 1490 */       Json json = new Json();
/* 1491 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1493 */       int i = (int)Math.floor((Game.getCivsSize() / 2.0F));
/*      */       
/* 1495 */       for (JsonValue jsonValue : arrayList) {
/* 1496 */         CivilizationEventsData_Variables civilizationEventsData_Variables = (CivilizationEventsData_Variables)json.readValue(CivilizationEventsData_Variables.class, jsonValue);
/*      */         
/* 1498 */         if (civilizationEventsData_Variables != null) {
/* 1499 */           (Game.getCiv(i)).eventsDataVariables = civilizationEventsData_Variables;
/*      */         }
/*      */         
/* 1502 */         i++;
/* 1503 */         civilizationEventsData_Variables = null;
/*      */       } 
/*      */       
/* 1506 */       arrayList.clear();
/* 1507 */       arrayList = null;
/* 1508 */     } catch (Exception exception) {
/* 1509 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsGoldenAges() {
/*      */     try {
/* 1517 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/GoldenAge.json");
/*      */       
/* 1519 */       Json json = new Json();
/* 1520 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1522 */       byte b = 1;
/*      */       
/* 1524 */       for (JsonValue jsonValue : arrayList) {
/* 1525 */         CivilizationGoldenAge civilizationGoldenAge = (CivilizationGoldenAge)json.readValue(CivilizationGoldenAge.class, jsonValue);
/*      */         
/* 1527 */         if (civilizationGoldenAge != null) {
/* 1528 */           (Game.getCiv(b)).goldenAge = civilizationGoldenAge;
/*      */         }
/*      */         
/* 1531 */         b++;
/* 1532 */         civilizationGoldenAge = null;
/*      */       } 
/*      */       
/* 1535 */       arrayList.clear();
/* 1536 */       arrayList = null;
/* 1537 */     } catch (Exception exception) {
/* 1538 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLoans() {
/*      */     try {
/* 1546 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Loans.json");
/*      */       
/* 1548 */       Json json = new Json();
/* 1549 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1551 */       for (JsonValue jsonValue : arrayList) {
/* 1552 */         SaveGameManager.Save_Civ_Loan save_Civ_Loan = (SaveGameManager.Save_Civ_Loan)json.readValue(SaveGameManager.Save_Civ_Loan.class, jsonValue);
/*      */         
/* 1554 */         Game.getCiv(save_Civ_Loan.c).addLoan_Load(new Loan(save_Civ_Loan));
/* 1555 */         save_Civ_Loan = null;
/*      */       } 
/*      */       
/* 1558 */       arrayList.clear();
/* 1559 */       arrayList = null;
/* 1560 */     } catch (Exception exception) {
/* 1561 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLegacies() {
/*      */     try {
/* 1569 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Legacies.json");
/*      */       
/* 1571 */       Json json = new Json();
/* 1572 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1574 */       byte b = 1;
/*      */       
/* 1576 */       for (JsonValue jsonValue : arrayList) {
/* 1577 */         SaveGameManager.Save_Civ_Legacies save_Civ_Legacies = (SaveGameManager.Save_Civ_Legacies)json.readValue(SaveGameManager.Save_Civ_Legacies.class, jsonValue);
/*      */         
/* 1579 */         if (save_Civ_Legacies.b.size() > 0) {
/* 1580 */           for (byte b1 = 0; b1 < save_Civ_Legacies.b.size(); b1++) {
/* 1581 */             Game.getCiv(b).addLegacy_Load(((CivilizationLegacy)save_Civ_Legacies.b.get(b1)).id, ((CivilizationLegacy)save_Civ_Legacies.b.get(b1)).lvl);
/*      */           }
/*      */         }
/*      */         
/* 1585 */         b++;
/* 1586 */         save_Civ_Legacies = null;
/*      */       } 
/*      */       
/* 1589 */       arrayList.clear();
/* 1590 */       arrayList = null;
/* 1591 */     } catch (Exception exception) {
/* 1592 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsMoveUnits() {
/*      */     try {
/* 1600 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/MoveUnits.json");
/*      */       
/* 1602 */       Json json = new Json();
/* 1603 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1605 */       for (JsonValue jsonValue : arrayList) {
/* 1606 */         SaveGameManager.Save_Civ_MoveUnits save_Civ_MoveUnits = (SaveGameManager.Save_Civ_MoveUnits)json.readValue(SaveGameManager.Save_Civ_MoveUnits.class, jsonValue);
/*      */         
/* 1608 */         ArmyDivision armyDivision = Game.getProvince(save_Civ_MoveUnits.f).getArmy(save_Civ_MoveUnits.k);
/*      */         
/* 1610 */         if (armyDivision != null && 
/* 1611 */           Game.getCiv(save_Civ_MoveUnits.c).newMove(save_Civ_MoveUnits.f, save_Civ_MoveUnits.t, save_Civ_MoveUnits.k, 0, armyDivision.inRetreat)) {
/* 1612 */           Game.getCiv(save_Civ_MoveUnits.c).updateMoveUnits_Load(save_Civ_MoveUnits, armyDivision.inRetreat, armyDivision.inBattle);
/*      */         }
/*      */ 
/*      */         
/* 1616 */         save_Civ_MoveUnits = null;
/*      */       } 
/*      */       
/* 1619 */       arrayList.clear();
/* 1620 */       arrayList = null;
/* 1621 */     } catch (Exception exception) {
/* 1622 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_RebelsMoveUnits() {
/*      */     try {
/* 1630 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RebelsMoveUnits.json");
/*      */       
/* 1632 */       Json json = new Json();
/* 1633 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1635 */       for (JsonValue jsonValue : arrayList) {
/* 1636 */         SaveGameManager.Save_Civ_MoveUnits save_Civ_MoveUnits = (SaveGameManager.Save_Civ_MoveUnits)json.readValue(SaveGameManager.Save_Civ_MoveUnits.class, jsonValue);
/*      */         
/* 1638 */         ArmyDivision armyDivision = Game.getProvince(save_Civ_MoveUnits.f).getArmy(save_Civ_MoveUnits.k);
/*      */         
/* 1640 */         if (armyDivision != null && Game.revolutionMoveUnits
/* 1641 */           .newMove(save_Civ_MoveUnits.f, save_Civ_MoveUnits.t, save_Civ_MoveUnits.k, 0, false)) {
/* 1642 */           Game.revolutionMoveUnits.updateMoveUnits_Load(save_Civ_MoveUnits, false, armyDivision.inBattle);
/*      */         }
/*      */ 
/*      */         
/* 1646 */         save_Civ_MoveUnits = null;
/*      */       } 
/*      */       
/* 1649 */       arrayList.clear();
/* 1650 */       arrayList = null;
/* 1651 */     } catch (Exception exception) {
/* 1652 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Rebels() {
/*      */     try {
/* 1658 */       Json json = new Json();
/* 1659 */       Game.revolutionManager = (RevolutionManager)json.fromJson(RevolutionManager.class, FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Rebels.json"));
/* 1660 */     } catch (Exception exception) {
/* 1661 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_MapBattles() {
/*      */     try {
/* 1669 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Battles.json");
/*      */       
/* 1671 */       Json json = new Json();
/* 1672 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1674 */       for (JsonValue jsonValue : arrayList) {
/* 1675 */         Battle battle = (Battle)json.readValue(Battle.class, jsonValue);
/*      */         
/* 1677 */         battle.attackingArmy.updateLoaded_Load();
/* 1678 */         battle.defendingArmy.updateLoaded_Load();
/*      */         
/* 1680 */         Game.battleManager.lBattle.add(battle);
/*      */         
/* 1682 */         battle = null;
/*      */       } 
/*      */       
/* 1685 */       arrayList.clear();
/* 1686 */       arrayList = null;
/* 1687 */     } catch (Exception exception) {
/* 1688 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/* 1691 */     Game.battleManager.iBattleSize = Game.battleManager.lBattle.size();
/*      */   }
/*      */   
/*      */   public static final void loadSave_MapBattles_Update() {
/* 1695 */     for (byte b = 0; b < Game.battleManager.iBattleSize; b++) {
/* 1696 */       ((Battle)Game.battleManager.lBattle.get(b)).attackingArmy.updateInBattle_Load(((Battle)Game.battleManager.lBattle.get(b)).provinceID);
/* 1697 */       ((Battle)Game.battleManager.lBattle.get(b)).defendingArmy.updateInBattle_Load(((Battle)Game.battleManager.lBattle.get(b)).provinceID);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSaveRelations() {
/*      */     try {
/* 1706 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Relations.json");
/*      */       
/* 1708 */       Json json = new Json();
/* 1709 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1711 */       for (JsonValue jsonValue : arrayList) {
/* 1712 */         SaveManager.ScenarioData_Relations scenarioData_Relations = (SaveManager.ScenarioData_Relations)json.readValue(SaveManager.ScenarioData_Relations.class, jsonValue);
/*      */         
/* 1714 */         if (scenarioData_Relations.c > 0 && scenarioData_Relations.c < Game.getCivsSize()) {
/* 1715 */           for (int i = scenarioData_Relations.w.size() - 1; i >= 0; i--) {
/* 1716 */             (Game.getCiv(scenarioData_Relations.c)).diplomacy.setRelation_Load(((Integer)scenarioData_Relations.w.get(i)).intValue(), ((Integer)scenarioData_Relations.r.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1721 */       arrayList.clear();
/* 1722 */       arrayList = null;
/* 1723 */     } catch (Exception exception) {
/* 1724 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRelations2() {
/*      */     try {
/* 1730 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Relations2.json");
/*      */       
/* 1732 */       Json json = new Json();
/* 1733 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1735 */       for (JsonValue jsonValue : arrayList) {
/* 1736 */         SaveManager.ScenarioData_Relations scenarioData_Relations = (SaveManager.ScenarioData_Relations)json.readValue(SaveManager.ScenarioData_Relations.class, jsonValue);
/*      */         
/* 1738 */         if (scenarioData_Relations.c > 0 && scenarioData_Relations.c < Game.getCivsSize()) {
/* 1739 */           for (int i = scenarioData_Relations.w.size() - 1; i >= 0; i--) {
/* 1740 */             (Game.getCiv(scenarioData_Relations.c)).diplomacy.setRelation_Load(((Integer)scenarioData_Relations.w.get(i)).intValue(), ((Integer)scenarioData_Relations.r.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1745 */       arrayList.clear();
/* 1746 */       arrayList = null;
/* 1747 */     } catch (Exception exception) {
/* 1748 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSaveAlliances() {
/*      */     try {
/* 1756 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Alliances.json");
/*      */       
/* 1758 */       Json json = new Json();
/* 1759 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1761 */       for (JsonValue jsonValue : arrayList) {
/* 1762 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1764 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1765 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1766 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addAlliance(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1767 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addAlliance(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1772 */       arrayList.clear();
/* 1773 */       arrayList = null;
/* 1774 */     } catch (Exception exception) {
/* 1775 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRivals() {
/*      */     try {
/* 1781 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Rivals.json");
/*      */       
/* 1783 */       Json json = new Json();
/* 1784 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1786 */       for (JsonValue jsonValue : arrayList) {
/* 1787 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1789 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1790 */           byte b; int i; for (b = 0, i = scenarioData_Diplomacy.w0.size(); b < i; b++) {
/* 1791 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addRival_load(((Integer)scenarioData_Diplomacy.w0.get(b)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/* 1796 */       arrayList.clear();
/* 1797 */       arrayList = null;
/* 1798 */     } catch (Exception exception) {
/* 1799 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRelationsImprove() {
/*      */     try {
/* 1805 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RelationsImprove.json");
/*      */       
/* 1807 */       Json json = new Json();
/* 1808 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1810 */       for (JsonValue jsonValue : arrayList) {
/* 1811 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1813 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1814 */           byte b; int i; for (b = 0, i = scenarioData_Diplomacy.w0.size(); b < i; b++) {
/* 1815 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addImproveRelations_Load(((Integer)scenarioData_Diplomacy.w0.get(b)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(b)).intValue());
/*      */           }
/*      */           
/* 1818 */           (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.iImprovingRelationsSize = (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.improvingRelations.size();
/*      */         } 
/*      */       } 
/*      */       
/* 1822 */       arrayList.clear();
/* 1823 */       arrayList = null;
/* 1824 */     } catch (Exception exception) {
/* 1825 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSaveRelationsDamage() {
/*      */     try {
/* 1832 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RelationsDamage.json");
/*      */       
/* 1834 */       Json json = new Json();
/* 1835 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1837 */       for (JsonValue jsonValue : arrayList) {
/* 1838 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1840 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1841 */           byte b; int i; for (b = 0, i = scenarioData_Diplomacy.w0.size(); b < i; b++) {
/* 1842 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addDamageRelations_Load(((Integer)scenarioData_Diplomacy.w0.get(b)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(b)).intValue());
/*      */           }
/*      */           
/* 1845 */           (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.iDamagingRelationsSize = (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.damagingRelations.size();
/*      */         } 
/*      */       } 
/*      */       
/* 1849 */       arrayList.clear();
/* 1850 */       arrayList = null;
/* 1851 */     } catch (Exception exception) {
/* 1852 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveDefensive() {
/*      */     try {
/* 1858 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Defensive.json");
/*      */       
/* 1860 */       Json json = new Json();
/* 1861 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1863 */       for (JsonValue jsonValue : arrayList) {
/* 1864 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1866 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1867 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1868 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addDefensivePact(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1869 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addDefensivePact(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1874 */       arrayList.clear();
/* 1875 */       arrayList = null;
/* 1876 */     } catch (Exception exception) {
/* 1877 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveTruce() {
/*      */     try {
/* 1883 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Trcues.json");
/*      */       
/* 1885 */       Json json = new Json();
/* 1886 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1888 */       for (JsonValue jsonValue : arrayList) {
/* 1889 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1891 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1892 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1893 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addTruce(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1894 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addTruce(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1899 */       arrayList.clear();
/* 1900 */       arrayList = null;
/* 1901 */     } catch (Exception exception) {
/* 1902 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveNonAggression() {
/*      */     try {
/* 1908 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/NonAggression.json");
/*      */       
/* 1910 */       Json json = new Json();
/* 1911 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1913 */       for (JsonValue jsonValue : arrayList) {
/* 1914 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1916 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1917 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1918 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addNonAggressionPact(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1919 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addNonAggressionPact(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1924 */       arrayList.clear();
/* 1925 */       arrayList = null;
/* 1926 */     } catch (Exception exception) {
/* 1927 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveMilitaryAccess() {
/*      */     try {
/* 1933 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/MilitaryAccess.json");
/*      */       
/* 1935 */       Json json = new Json();
/* 1936 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1938 */       for (JsonValue jsonValue : arrayList) {
/* 1939 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1941 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1942 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1943 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addMilitaryAccess(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1948 */       arrayList.clear();
/* 1949 */       arrayList = null;
/* 1950 */     } catch (Exception exception) {
/* 1951 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveGuarantee() {
/*      */     try {
/* 1957 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Guarantee.json");
/*      */       
/* 1959 */       Json json = new Json();
/* 1960 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1962 */       for (JsonValue jsonValue : arrayList) {
/* 1963 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1965 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1966 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1967 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addGuarantee(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1968 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addGuaranteeByCivID(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1973 */       arrayList.clear();
/* 1974 */       arrayList = null;
/* 1975 */     } catch (Exception exception) {
/* 1976 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_AllianceSpecial() {
/*      */     try {
/* 1983 */       Game.alliancesSpecial.clear();
/* 1984 */       Game.alliancesSpecialSize = 0;
/*      */       
/* 1986 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AllianceSpecial.json");
/*      */       
/* 1988 */       Json json = new Json();
/* 1989 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1991 */       for (JsonValue jsonValue : arrayList) {
/* 1992 */         Alliance alliance = (Alliance)json.readValue(Alliance.class, jsonValue);
/*      */         
/* 1994 */         Game.alliancesSpecial.add(alliance);
/*      */         
/* 1996 */         alliance = null;
/*      */       } 
/*      */       
/* 1999 */       arrayList.clear();
/* 2000 */       arrayList = null;
/* 2001 */     } catch (Exception exception) {
/* 2002 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/* 2005 */     Game.alliancesSpecialSize = Game.alliancesSpecial.size();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_AI_Merge() {
/*      */     try {
/* 2012 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AI_Merge.json");
/*      */       
/* 2014 */       Json json = new Json();
/* 2015 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */ 
/*      */       
/* 2018 */       for (JsonValue jsonValue : arrayList) {
/* 2019 */         SaveGameManager.Save_Civ_AI_Merge save_Civ_AI_Merge = (SaveGameManager.Save_Civ_AI_Merge)json.readValue(SaveGameManager.Save_Civ_AI_Merge.class, jsonValue);
/*      */         
/* 2021 */         (Game.getCiv(save_Civ_AI_Merge.c)).aiMerge = save_Civ_AI_Merge.a;
/*      */         
/* 2023 */         save_Civ_AI_Merge = null;
/*      */       } 
/*      */       
/* 2026 */       arrayList.clear();
/* 2027 */       arrayList = null;
/* 2028 */     } catch (Exception exception) {
/* 2029 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_CreateNewArmy() {
/*      */     try {
/* 2035 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AI_CreateNewArmy.json");
/*      */       
/* 2037 */       Json json = new Json();
/* 2038 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */ 
/*      */       
/* 2041 */       for (JsonValue jsonValue : arrayList) {
/* 2042 */         SaveGameManager.Save_Civ_AI_CreateNewArmy save_Civ_AI_CreateNewArmy = (SaveGameManager.Save_Civ_AI_CreateNewArmy)json.readValue(SaveGameManager.Save_Civ_AI_CreateNewArmy.class, jsonValue);
/*      */         
/* 2044 */         (Game.getCiv(save_Civ_AI_CreateNewArmy.c)).aiCivCreateNewArmy = save_Civ_AI_CreateNewArmy.a;
/*      */         
/* 2046 */         save_Civ_AI_CreateNewArmy = null;
/*      */       } 
/*      */       
/* 2049 */       arrayList.clear();
/* 2050 */       arrayList = null;
/* 2051 */     } catch (Exception exception) {
/* 2052 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_Diplomacy() {
/*      */     try {
/* 2058 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AI_Diplomacy.json");
/*      */       
/* 2060 */       Json json = new Json();
/* 2061 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2063 */       byte b = 1;
/*      */       
/* 2065 */       for (JsonValue jsonValue : arrayList) {
/* 2066 */         AI_CivDiplomacy aI_CivDiplomacy = (AI_CivDiplomacy)json.readValue(AI_CivDiplomacy.class, jsonValue);
/*      */         
/* 2068 */         (Game.getCiv(b++)).aiCivDiplomacy = aI_CivDiplomacy;
/*      */         
/* 2070 */         aI_CivDiplomacy = null;
/*      */       } 
/*      */       
/* 2073 */       arrayList.clear();
/* 2074 */       arrayList = null;
/* 2075 */     } catch (Exception exception) {
/* 2076 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_Budget() {
/*      */     try {
/* 2082 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AI_Budget.json");
/*      */       
/* 2084 */       Json json = new Json();
/* 2085 */       AI_Budget aI_Budget = (AI_Budget)json.fromJson(AI_Budget.class, fileHandle);
/*      */       
/* 2087 */       AI_Manager.aiBudget = aI_Budget;
/*      */       
/* 2089 */       aI_Budget = null;
/* 2090 */     } catch (Exception exception) {
/* 2091 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void loadBuildColonization() {
/* 2098 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2099 */       Game.getCiv(b).buildColonizationProvince();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void loadBuild_ProvincesUnderSiege() {
/* 2104 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2105 */       Game.getCiv(b).buildUnderSiege();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void loadBuild_ProvincesOccupied() {
/* 2110 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2111 */       Game.getCiv(b).buildOccupiedProvinces();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSaveWars() {
/*      */     try {
/* 2119 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Wars.json");
/*      */       
/* 2121 */       Json json = new Json();
/* 2122 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2124 */       WarManager.lWars.clear();
/*      */       
/* 2126 */       for (JsonValue jsonValue : arrayList) {
/* 2127 */         War war = (War)json.readValue(War.class, jsonValue);
/*      */         
/* 2129 */         WarManager.lWars.put(war.key, war);
/*      */         
/* 2131 */         war.loadSave_AddInWar();
/*      */       } 
/*      */       
/* 2134 */       arrayList.clear();
/* 2135 */       arrayList = null;
/* 2136 */     } catch (Exception exception) {
/* 2137 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/* 2140 */     WarManager.iWarsSize = WarManager.lWars.size();
/*      */   }
/*      */   
/*      */   public static final void loadSaveWars_BuildData() {
/*      */     try {
/* 2145 */       WarManager.buildWars_Load();
/* 2146 */     } catch (Exception exception) {
/* 2147 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadPlayer_Data() {
/*      */     try {
/* 2155 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/PlayerData.json");
/*      */       
/* 2157 */       Json json = new Json();
/* 2158 */       PlayerData playerData = (PlayerData)json.fromJson(PlayerData.class, fileHandle);
/*      */       
/* 2160 */       Game.player.playerData = playerData;
/*      */       
/* 2162 */       playerData = null;
/* 2163 */     } catch (Exception exception) {
/* 2164 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/* 2167 */     Game.player.iPinnedArmiesSize = Game.player.playerData.pinnedArmies.size();
/* 2168 */     Game.player.iPinnedProvincesSize = Game.player.playerData.pinnedProvinces.size();
/* 2169 */     Game.player.iActiveEventsSize = Game.player.playerData.activeEvents.size();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadPlayer_Stats() {
/*      */     try {
/* 2176 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/PlayerStats.json");
/*      */       
/* 2178 */       Json json = new Json();
/* 2179 */       PlayerStats playerStats = (PlayerStats)json.fromJson(PlayerStats.class, fileHandle);
/*      */       
/* 2181 */       Game.player.playerStats = playerStats;
/*      */       
/* 2183 */       playerStats = null;
/* 2184 */     } catch (Exception exception) {
/* 2185 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadPlayer_Stats2() {
/*      */     try {
/* 2191 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/PlayerStats2.json");
/*      */       
/* 2193 */       Json json = new Json();
/* 2194 */       PlayerStats2 playerStats2 = (PlayerStats2)json.fromJson(PlayerStats2.class, fileHandle);
/*      */       
/* 2196 */       Game.player.playerStats2 = playerStats2;
/*      */       
/* 2198 */       playerStats2 = null;
/* 2199 */     } catch (Exception exception) {
/* 2200 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadPlayer_Stats3() {
/*      */     try {
/* 2206 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/PlayerStats3.json");
/*      */       
/* 2208 */       Json json = new Json();
/* 2209 */       PlayerStats3 playerStats3 = (PlayerStats3)json.fromJson(PlayerStats3.class, fileHandle);
/*      */       
/* 2211 */       Game.player.playerStats3 = playerStats3;
/*      */       
/* 2213 */       playerStats3 = null;
/* 2214 */     } catch (Exception exception) {
/* 2215 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceData() {
/*      */     try {
/* 2223 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data.json");
/*      */       
/* 2225 */       Json json = new Json();
/* 2226 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2228 */       byte b = 0;
/*      */       
/* 2230 */       for (JsonValue jsonValue : arrayList) {
/* 2231 */         ProvinceData provinceData = (ProvinceData)json.readValue(ProvinceData.class, jsonValue);
/*      */         
/* 2233 */         Game.lProvincesData.set(b, provinceData);
/*      */         
/* 2235 */         b++;
/*      */       } 
/*      */       
/* 2238 */       arrayList.clear();
/* 2239 */       arrayList = null;
/* 2240 */     } catch (Exception exception) {
/* 2241 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData2() {
/*      */     try {
/* 2247 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data2.json");
/*      */       
/* 2249 */       Json json = new Json();
/* 2250 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2252 */       byte b = 0;
/*      */       
/* 2254 */       for (JsonValue jsonValue : arrayList) {
/* 2255 */         ProvinceData2 provinceData2 = (ProvinceData2)json.readValue(ProvinceData2.class, jsonValue);
/*      */         
/* 2257 */         Game.lProvincesData2.set(b, provinceData2);
/*      */         
/* 2259 */         b++;
/*      */       } 
/*      */       
/* 2262 */       arrayList.clear();
/* 2263 */       arrayList = null;
/* 2264 */     } catch (Exception exception) {
/* 2265 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData3() {
/*      */     try {
/* 2271 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data3.json");
/*      */       
/* 2273 */       Json json = new Json();
/* 2274 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2276 */       byte b = 0;
/*      */       
/* 2278 */       for (JsonValue jsonValue : arrayList) {
/* 2279 */         ProvinceData3 provinceData3 = (ProvinceData3)json.readValue(ProvinceData3.class, jsonValue);
/*      */         
/* 2281 */         Game.lProvincesData3.set(b, provinceData3);
/*      */         
/* 2283 */         b++;
/*      */       } 
/*      */       
/* 2286 */       arrayList.clear();
/* 2287 */       arrayList = null;
/* 2288 */     } catch (Exception exception) {
/* 2289 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData4() {
/*      */     try {
/* 2295 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data4.json");
/*      */       
/* 2297 */       Json json = new Json();
/* 2298 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2300 */       byte b = 0;
/*      */       
/* 2302 */       for (JsonValue jsonValue : arrayList) {
/* 2303 */         ProvinceData4 provinceData4 = (ProvinceData4)json.readValue(ProvinceData4.class, jsonValue);
/*      */         
/* 2305 */         Game.lProvincesData4.set(b, provinceData4);
/*      */         
/* 2307 */         b++;
/*      */       } 
/*      */       
/* 2310 */       arrayList.clear();
/* 2311 */       arrayList = null;
/* 2312 */     } catch (Exception exception) {
/* 2313 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData5() {
/*      */     try {
/* 2319 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data5.json");
/*      */       
/* 2321 */       Json json = new Json();
/* 2322 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2324 */       byte b = 0;
/*      */       
/* 2326 */       for (JsonValue jsonValue : arrayList) {
/* 2327 */         ProvinceData5 provinceData5 = (ProvinceData5)json.readValue(ProvinceData5.class, jsonValue);
/*      */         
/* 2329 */         Game.lProvincesData5.set(b, provinceData5);
/*      */         
/* 2331 */         b++;
/*      */       } 
/*      */       
/* 2334 */       arrayList.clear();
/* 2335 */       arrayList = null;
/* 2336 */     } catch (Exception exception) {
/* 2337 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData6() {
/*      */     try {
/* 2343 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data6.json");
/*      */       
/* 2345 */       Json json = new Json();
/* 2346 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2348 */       byte b = 0;
/*      */       
/* 2350 */       for (JsonValue jsonValue : arrayList) {
/* 2351 */         ProvinceData6 provinceData6 = (ProvinceData6)json.readValue(ProvinceData6.class, jsonValue);
/*      */         
/* 2353 */         Game.lProvincesData6.set(b, provinceData6);
/*      */         
/* 2355 */         b++;
/*      */       } 
/*      */       
/* 2358 */       arrayList.clear();
/* 2359 */       arrayList = null;
/* 2360 */     } catch (Exception exception) {
/* 2361 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData7() {
/*      */     try {
/* 2367 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data7.json");
/*      */       
/* 2369 */       Json json = new Json();
/* 2370 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2372 */       byte b = 0;
/*      */       
/* 2374 */       for (JsonValue jsonValue : arrayList) {
/* 2375 */         ProvinceData7 provinceData7 = (ProvinceData7)json.readValue(ProvinceData7.class, jsonValue);
/*      */         
/* 2377 */         Game.lProvincesData7.set(b, provinceData7);
/*      */         
/* 2379 */         b++;
/*      */       } 
/*      */       
/* 2382 */       arrayList.clear();
/* 2383 */       arrayList = null;
/* 2384 */     } catch (Exception exception) {
/* 2385 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData8() {
/*      */     try {
/* 2391 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data8.json");
/*      */       
/* 2393 */       Json json = new Json();
/* 2394 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2396 */       byte b = 0;
/*      */       
/* 2398 */       for (JsonValue jsonValue : arrayList) {
/* 2399 */         ProvinceData8 provinceData8 = (ProvinceData8)json.readValue(ProvinceData8.class, jsonValue);
/*      */         
/* 2401 */         Game.lProvincesData8.set(b, provinceData8);
/*      */         
/* 2403 */         b++;
/*      */       } 
/*      */       
/* 2406 */       arrayList.clear();
/* 2407 */       arrayList = null;
/* 2408 */     } catch (Exception exception) {
/* 2409 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData9() {
/*      */     try {
/* 2415 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data9.json");
/*      */       
/* 2417 */       Json json = new Json();
/* 2418 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2420 */       byte b = 0;
/*      */       
/* 2422 */       for (JsonValue jsonValue : arrayList) {
/* 2423 */         ProvinceData9 provinceData9 = (ProvinceData9)json.readValue(ProvinceData9.class, jsonValue);
/*      */         
/* 2425 */         Game.lProvincesData9.set(b, provinceData9);
/*      */         
/* 2427 */         b++;
/*      */       } 
/*      */       
/* 2430 */       arrayList.clear();
/* 2431 */       arrayList = null;
/* 2432 */     } catch (Exception exception) {
/* 2433 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData10() {
/*      */     try {
/* 2439 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data10.json");
/*      */       
/* 2441 */       Json json = new Json();
/* 2442 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2444 */       byte b = 0;
/*      */       
/* 2446 */       for (JsonValue jsonValue : arrayList) {
/* 2447 */         ProvinceData10 provinceData10 = (ProvinceData10)json.readValue(ProvinceData10.class, jsonValue);
/*      */         
/* 2449 */         Game.lProvincesData10.set(b, provinceData10);
/*      */         
/* 2451 */         b++;
/*      */       } 
/*      */       
/* 2454 */       arrayList.clear();
/* 2455 */       arrayList = null;
/* 2456 */     } catch (Exception exception) {
/* 2457 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\LoadSavedGameManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */