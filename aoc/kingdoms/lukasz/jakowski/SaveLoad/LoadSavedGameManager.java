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
/*      */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
/*      */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalSaveData;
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
/*   70 */   public static String key = "";
/*   71 */   public static String playerKey = "";
/*      */   
/*      */   public static final SaveGameManager.SaveDetails loadSave_Details(String paramString) {
/*      */     try {
/*   75 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Details.json");
/*      */       
/*   77 */       Json json = new Json();
/*   78 */       return (SaveGameManager.SaveDetails)json.fromJson(SaveGameManager.SaveDetails.class, fileHandle);
/*      */     
/*      */     }
/*   81 */     catch (Exception exception) {
/*   82 */       CFG.exceptionStack(exception);
/*      */ 
/*      */       
/*   85 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_Details() {
/*      */     try {
/*   92 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Details.json");
/*      */       
/*   94 */       Json json = new Json();
/*   95 */       SaveGameManager.SaveDetails saveDetails = (SaveGameManager.SaveDetails)json.fromJson(SaveGameManager.SaveDetails.class, fileHandle);
/*      */       
/*   97 */       playerKey = saveDetails.sCivTag;
/*      */       
/*   99 */       Game_Calendar.TURN_ID = saveDetails.iTurnID;
/*  100 */       Game_Calendar.TURN_ID_HOST = saveDetails.iTurnID;
/*  101 */       SaveGameManager.AUTO_SAVE_LAST_TURN_ID = saveDetails.iTurnID;
/*      */       
/*  103 */       Game_Calendar.currentDay = saveDetails.iDay;
/*  104 */       Game_Calendar.currentMonth = saveDetails.iMonth;
/*  105 */       Game_Calendar.currentYear = saveDetails.iYear;
/*      */       
/*  107 */       Game.mapScenarios.sActiveScenarioTag = saveDetails.scenarioTAG;
/*  108 */       EventsManager.loadScenarioEventsTag = saveDetails.scenarioTAG;
/*      */       
/*  110 */       Game.difficultyID = saveDetails.DIFFICULTY;
/*  111 */       Game.FOG_OF_WAR = saveDetails.FOG_OF_WAR;
/*  112 */       Game.SPECTATOR_MODE = saveDetails.SPECTATOR_MODE;
/*  113 */       Game.SANDBOX = saveDetails.SANDBOX;
/*  114 */       Game.ENABLE_CALL_VASSALS = saveDetails.ENABLE_CALL_VASSALS;
/*  115 */       Game.SCENARIO_EVENTS = saveDetails.SCENARIO_EVENTS;
/*      */       
/*  117 */       Game.HOURS_PER_TURN = 24;
/*      */       
/*  119 */       Game.aiAggressivnes = saveDetails.AI_AGGRESSIVENESS;
/*      */       
/*  121 */       Game.gameThreadTurns.THREAD_TURN_ID = Game_Calendar.TURN_ID;
/*  122 */       Game.gameThreadTurns.iLastUpdateTurnID = Game_Calendar.TURN_ID;
/*      */ 
/*      */       
/*  125 */       Game_Calendar.updateManpowerImg();
/*  126 */       Game_Calendar.updateAge(false);
/*      */       
/*  128 */       GameThread_Events.THREAD_TURN_ID = Game_Calendar.TURN_ID;
/*      */       
/*  130 */       M_GameState.initChannelsTurns();
/*  131 */     } catch (Exception exception) {
/*  132 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_UpdatePlayersCivID() {
/*  139 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  140 */       if (Game.getCiv(b).getCivTag().equals(playerKey)) {
/*  141 */         Game.player.iCivID = b;
/*      */         break;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_InitCivsData() {
/*  148 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  149 */       Game.getCiv(b).initTechTree();
/*  150 */       Game.getCiv(b).initGoodsProduced();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_BuildTechTree() {
/*  156 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  157 */       Game.getCiv(b).buildTechTree_Load();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void loadSave_UpdateDiplomacyPerMonth() {
/*  162 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  163 */       Game.getCiv(b).updateDiplomacyPerMonth();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void loadSave_InitCivsData_CoresReligionGenerals() {
/*  168 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  169 */       (Game.getCiv(b)).convertReligion.buildProvincesConvertReligion(b);
/*  170 */       (Game.getCiv(b)).civilizationCores.buildProvincesNonCore(b);
/*  171 */       (Game.getCiv(b)).armiesWithoutGenerals.buildArmiesWithoutGenerals(b);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_Population() {
/*      */     try {
/*  180 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Population.json");
/*      */       
/*  182 */       Json json = new Json();
/*  183 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  185 */       byte b = 0;
/*      */       
/*  187 */       for (JsonValue jsonValue : arrayList) {
/*  188 */         ProvinceData_Population provinceData_Population = (ProvinceData_Population)json.readValue(ProvinceData_Population.class, jsonValue);
/*      */         
/*  190 */         Game.lProvincesPopulation.set(b++, provinceData_Population);
/*      */       } 
/*      */       
/*  193 */       arrayList.clear();
/*  194 */       arrayList = null;
/*  195 */     } catch (Exception exception) {
/*  196 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvincePopulationData() {
/*      */     try {
/*  202 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  203 */         Game.getProvince(b).buildPopulation_LoadGame();
/*      */       }
/*  205 */     } catch (Exception exception) {
/*  206 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvinceCores() {
/*      */     try {
/*  212 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  213 */         Game.getProvince(b).updateCoresSize();
/*  214 */         Game.getProvince(b).updateHaveACore();
/*      */       } 
/*  216 */     } catch (Exception exception) {
/*  217 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvinceData() {
/*      */     try {
/*  223 */       for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  224 */         Game.getProvince(b).updateBuildingLimit();
/*  225 */         Game.getProvince(b).updateInfrastructureMax();
/*      */       } 
/*  227 */     } catch (Exception exception) {
/*  228 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_Vassals() {
/*      */     try {
/*  236 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Vassals.json").exists()) {
/*  237 */         FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Vassals.json");
/*      */         
/*  239 */         Json json = new Json();
/*  240 */         ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */         
/*  242 */         for (JsonValue jsonValue : arrayList) {
/*  243 */           Vassal vassal = (Vassal)json.readValue(Vassal.class, jsonValue);
/*      */           
/*  245 */           (Game.getCiv(Game.getCiv(vassal.c).getPuppetOfCivID())).diplomacy.setVassal_LoadData(vassal.c, vassal.tL, vassal.mL, vassal.cW, vassal.tO, vassal.lD);
/*      */         } 
/*      */         
/*  248 */         arrayList.clear();
/*  249 */         arrayList = null;
/*  250 */         return true;
/*      */       } 
/*      */       
/*  253 */       return false;
/*      */     }
/*  255 */     catch (Exception exception) {
/*  256 */       CFG.exceptionStack(exception);
/*      */ 
/*      */       
/*  259 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_StrategicCanals() {
/*      */     try {
/*  266 */       StrategicCanalManager.ensureLoaded();
/*  267 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/StrategicCanals.json").exists()) {
/*  268 */         FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/StrategicCanals.json");
/*  269 */         Json json = new Json();
/*  270 */         ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*  271 */         ArrayList<StrategicCanalSaveData> arrayList1 = new ArrayList();
/*  272 */         for (JsonValue jsonValue : arrayList) {
/*  273 */           StrategicCanalSaveData strategicCanalSaveData = (StrategicCanalSaveData)json.readValue(StrategicCanalSaveData.class, jsonValue);
/*  274 */           if (strategicCanalSaveData != null) {
/*  275 */             arrayList1.add(strategicCanalSaveData);
/*      */           }
/*      */         } 
/*  278 */         StrategicCanalManager.restoreSaveData(arrayList1);
/*  279 */         arrayList.clear();
/*  280 */         arrayList1.clear();
/*  281 */         return true;
/*      */       } 
/*  283 */       StrategicCanalManager.UpdateCanalControllers();
/*  284 */       return false;
/*      */     }
/*  286 */     catch (Exception exception) {
/*  287 */       CFG.exceptionStack(exception);
/*  288 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_ProvincesBuildings(int paramInt) {
/*      */     try {
/*  295 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Buildings_" + paramInt + ".json").exists()) {
/*  296 */         FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Buildings_" + paramInt + ".json");
/*      */         
/*  298 */         Json json = new Json();
/*  299 */         ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */         
/*  301 */         for (JsonValue jsonValue : arrayList) {
/*  302 */           SaveManager.ScenarioData_Buildings scenarioData_Buildings = (SaveManager.ScenarioData_Buildings)json.readValue(SaveManager.ScenarioData_Buildings.class, jsonValue);
/*      */           
/*  304 */           if (scenarioData_Buildings.pid >= 0 && scenarioData_Buildings.pid < Game.getProvincesSize()) {
/*  305 */             byte b; int i; for (b = 0, i = scenarioData_Buildings.b0.size(); b < i; b++) {
/*  306 */               Game.getProvince(scenarioData_Buildings.pid).addNewBuilding_LoadScenario(new ProvinceConstructedBuilding(((Integer)scenarioData_Buildings.b0.get(b)).intValue(), ((Integer)scenarioData_Buildings.b1.get(b)).intValue()));
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/*  311 */         arrayList.clear();
/*  312 */         arrayList = null;
/*  313 */         return true;
/*      */       } 
/*      */       
/*  316 */       return false;
/*      */     }
/*  318 */     catch (Exception exception) {
/*  319 */       CFG.exceptionStack(exception);
/*      */ 
/*      */       
/*  322 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceConstructionBuilding() {
/*      */     try {
/*  329 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_BuildingsConstruction.json");
/*      */       
/*  331 */       Json json = new Json();
/*  332 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  334 */       for (JsonValue jsonValue : arrayList) {
/*  335 */         SaveGameManager.ScenarioData_ProvinceConstructionBuilding scenarioData_ProvinceConstructionBuilding = (SaveGameManager.ScenarioData_ProvinceConstructionBuilding)json.readValue(SaveGameManager.ScenarioData_ProvinceConstructionBuilding.class, jsonValue);
/*      */         
/*  337 */         if (scenarioData_ProvinceConstructionBuilding.p >= 0 && scenarioData_ProvinceConstructionBuilding.p < Game.getProvincesSize()) {
/*  338 */           byte b; int i; for (b = 0, i = scenarioData_ProvinceConstructionBuilding.b0.size(); b < i; b++) {
/*  339 */             Game.getProvince(scenarioData_ProvinceConstructionBuilding.p).addBuildingConstruction_Load(new ProvinceConstructionBuilding(((Integer)scenarioData_ProvinceConstructionBuilding.b0.get(b)).intValue(), ((Integer)scenarioData_ProvinceConstructionBuilding.b1.get(b)).intValue(), ((Integer)scenarioData_ProvinceConstructionBuilding.ct.get(b)).intValue(), ((Integer)scenarioData_ProvinceConstructionBuilding.ctL.get(b)).intValue()));
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  344 */       arrayList.clear();
/*  345 */       arrayList = null;
/*  346 */     } catch (Exception exception) {
/*  347 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestDaysLeft() {
/*      */     try {
/*  355 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestEconomy.json");
/*      */       
/*  357 */       Json json = new Json();
/*  358 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  360 */       for (JsonValue jsonValue : arrayList) {
/*  361 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  363 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  364 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  365 */             Game.getProvince(save_ProvinceInvest.p).addInvestInProvince_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  370 */       arrayList.clear();
/*  371 */       arrayList = null;
/*  372 */     } catch (Exception exception) {
/*  373 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestTax() {
/*      */     try {
/*  381 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestTax.json");
/*      */       
/*  383 */       Json json = new Json();
/*  384 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  386 */       for (JsonValue jsonValue : arrayList) {
/*  387 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  389 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  390 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  391 */             Game.getProvince(save_ProvinceInvest.p).addIncreaseTaxEfficiencyInProvince_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  396 */       arrayList.clear();
/*  397 */       arrayList = null;
/*  398 */     } catch (Exception exception) {
/*  399 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestManpower() {
/*      */     try {
/*  407 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestManpower.json");
/*      */       
/*  409 */       Json json = new Json();
/*  410 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  412 */       for (JsonValue jsonValue : arrayList) {
/*  413 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  415 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  416 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  417 */             Game.getProvince(save_ProvinceInvest.p).addIncreaseManpowerInProvince_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  422 */       arrayList.clear();
/*  423 */       arrayList = null;
/*  424 */     } catch (Exception exception) {
/*  425 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestGrowthRate() {
/*      */     try {
/*  433 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestGrowth.json");
/*      */       
/*  435 */       Json json = new Json();
/*  436 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  438 */       for (JsonValue jsonValue : arrayList) {
/*  439 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  441 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  442 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  443 */             Game.getProvince(save_ProvinceInvest.p).addIncreaseGrowthRateInProvince_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  448 */       arrayList.clear();
/*  449 */       arrayList = null;
/*  450 */     } catch (Exception exception) {
/*  451 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestInfrastructure() {
/*      */     try {
/*  459 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_InvestInfrastructure.json");
/*      */       
/*  461 */       Json json = new Json();
/*  462 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  464 */       for (JsonValue jsonValue : arrayList) {
/*  465 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  467 */         if (save_ProvinceInvest.p >= 0 && save_ProvinceInvest.p < Game.getProvincesSize()) {
/*  468 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  469 */             Game.getProvince(save_ProvinceInvest.p).addDevelopInfrastructure_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  474 */       arrayList.clear();
/*  475 */       arrayList = null;
/*  476 */     } catch (Exception exception) {
/*  477 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceCoreCreation() {
/*      */     try {
/*  485 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_CoreCreation.json");
/*      */       
/*  487 */       Json json = new Json();
/*  488 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  490 */       for (JsonValue jsonValue : arrayList) {
/*  491 */         SaveGameManager.Save_ProvinceInvest_Single save_ProvinceInvest_Single = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jsonValue);
/*      */         
/*  493 */         if (save_ProvinceInvest_Single.p >= 0 && save_ProvinceInvest_Single.p < Game.getProvincesSize()) {
/*  494 */           Game.getProvince(save_ProvinceInvest_Single.p).addCoreCreation_Load(save_ProvinceInvest_Single.d, save_ProvinceInvest_Single.n);
/*      */         }
/*      */       } 
/*      */       
/*  498 */       arrayList.clear();
/*  499 */       arrayList = null;
/*  500 */     } catch (Exception exception) {
/*  501 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceReligionConversion() {
/*      */     try {
/*  509 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Conversion.json");
/*      */       
/*  511 */       Json json = new Json();
/*  512 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  514 */       for (JsonValue jsonValue : arrayList) {
/*  515 */         SaveGameManager.Save_ProvinceInvest_Single save_ProvinceInvest_Single = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jsonValue);
/*      */         
/*  517 */         if (save_ProvinceInvest_Single.p >= 0 && save_ProvinceInvest_Single.p < Game.getProvincesSize()) {
/*  518 */           Game.getProvince(save_ProvinceInvest_Single.p).addReligionConversion_Load(save_ProvinceInvest_Single.d, save_ProvinceInvest_Single.n);
/*      */         }
/*      */       } 
/*      */       
/*  522 */       arrayList.clear();
/*  523 */       arrayList = null;
/*  524 */     } catch (Exception exception) {
/*  525 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceWonderConstruction() {
/*      */     try {
/*  533 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_WonderConstruction.json");
/*      */       
/*  535 */       Json json = new Json();
/*  536 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  538 */       for (JsonValue jsonValue : arrayList) {
/*  539 */         SaveGameManager.Save_ProvinceInvest_Single save_ProvinceInvest_Single = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jsonValue);
/*      */         
/*  541 */         if (save_ProvinceInvest_Single.p >= 0 && save_ProvinceInvest_Single.p < Game.getProvincesSize()) {
/*  542 */           Game.getProvince(save_ProvinceInvest_Single.p).addWonderConstruction_Load(save_ProvinceInvest_Single.d, save_ProvinceInvest_Single.n);
/*      */         }
/*      */       } 
/*      */       
/*  546 */       arrayList.clear();
/*  547 */       arrayList = null;
/*  548 */     } catch (Exception exception) {
/*  549 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsNukesProduction() {
/*      */     try {
/*  557 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/NukesProduction.json");
/*      */       
/*  559 */       Json json = new Json();
/*  560 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  562 */       for (JsonValue jsonValue : arrayList) {
/*  563 */         SaveGameManager.Save_ProvinceInvest save_ProvinceInvest = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jsonValue);
/*      */         
/*  565 */         if (save_ProvinceInvest.p > 0 && save_ProvinceInvest.p < Game.getCivsSize()) {
/*  566 */           byte b; int i; for (b = 0, i = save_ProvinceInvest.d.size(); b < i; b++) {
/*  567 */             Game.getCiv(save_ProvinceInvest.p).addNukeProduction_Load(((Integer)save_ProvinceInvest.d.get(b)).intValue(), ((Integer)save_ProvinceInvest.n.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  572 */       arrayList.clear();
/*  573 */       arrayList = null;
/*  574 */     } catch (Exception exception) {
/*  575 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_Civs() {
/*  583 */     Game.lCivs.add(Game.getNeutralCivilization());
/*  584 */     ((Civilization)Game.lCivs.get(0)).iCivID = 0;
/*      */     
/*      */     try {
/*  587 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Civs.json");
/*      */       
/*  589 */       Json json = new Json();
/*  590 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  592 */       byte b = 1;
/*      */       
/*  594 */       for (JsonValue jsonValue : arrayList) {
/*  595 */         CivData civData = (CivData)json.readValue(CivData.class, jsonValue);
/*      */         
/*  597 */         Game.LoadCivilizationData loadCivilizationData = Game.loadCivilization(civData.t);
/*      */         
/*  599 */         Game.lCivs.add(new Civilization(b, civData.t, civData.p, loadCivilizationData.iR, loadCivilizationData.iG, loadCivilizationData.iB, civData.c, civData.r, loadCivilizationData.GroupID, true));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  606 */         b++;
/*  607 */         civData = null;
/*      */       } 
/*      */       
/*  610 */       arrayList.clear();
/*  611 */       arrayList = null;
/*  612 */     } catch (Exception exception) {
/*  613 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  616 */     Game.iCivsSize = Game.lCivs.size();
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs2() {
/*      */     try {
/*  621 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Civs2.json");
/*      */       
/*  623 */       Json json = new Json();
/*  624 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  626 */       byte b = 1;
/*      */       
/*  628 */       for (JsonValue jsonValue : arrayList) {
/*  629 */         CivData2 civData2 = (CivData2)json.readValue(CivData2.class, jsonValue);
/*      */         
/*  631 */         civData2.update(b);
/*      */         
/*  633 */         b++;
/*  634 */         civData2 = null;
/*      */       } 
/*      */       
/*  637 */       arrayList.clear();
/*  638 */       arrayList = null;
/*  639 */     } catch (Exception exception) {
/*  640 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs3() {
/*      */     try {
/*  646 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Civs3.json");
/*      */       
/*  648 */       Json json = new Json();
/*  649 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  651 */       byte b = 1;
/*      */       
/*  653 */       for (JsonValue jsonValue : arrayList) {
/*  654 */         CivData3 civData3 = (CivData3)json.readValue(CivData3.class, jsonValue);
/*      */         
/*  656 */         (Game.getCiv(b)).civData3 = civData3;
/*      */         
/*  658 */         b++;
/*  659 */         civData3 = null;
/*      */       } 
/*      */       
/*  662 */       arrayList.clear();
/*  663 */       arrayList = null;
/*  664 */     } catch (Exception exception) {
/*  665 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs4() {
/*      */     try {
/*  671 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Civs4.json");
/*      */       
/*  673 */       Json json = new Json();
/*  674 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  676 */       byte b = 1;
/*      */       
/*  678 */       for (JsonValue jsonValue : arrayList) {
/*  679 */         CivData4 civData4 = (CivData4)json.readValue(CivData4.class, jsonValue);
/*      */         
/*  681 */         (Game.getCiv(b)).civData4 = civData4;
/*      */         
/*  683 */         b++;
/*  684 */         civData4 = null;
/*      */       } 
/*      */       
/*  687 */       arrayList.clear();
/*  688 */       arrayList = null;
/*  689 */     } catch (Exception exception) {
/*  690 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsUnlockedTechnologies() {
/*      */     try {
/*  698 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/UnlockedTechnologies.json");
/*      */       
/*  700 */       Json json = new Json();
/*  701 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  703 */       byte b = 1;
/*      */       
/*  705 */       for (JsonValue jsonValue : arrayList) {
/*  706 */         SaveGameManager.Save_Civ_UnlockedTechnologies save_Civ_UnlockedTechnologies = (SaveGameManager.Save_Civ_UnlockedTechnologies)json.readValue(SaveGameManager.Save_Civ_UnlockedTechnologies.class, jsonValue);
/*      */         
/*      */         byte b1;
/*  709 */         for (b1 = 0; b1 < save_Civ_UnlockedTechnologies.a; b1++) {
/*  710 */           Game.getCiv(b).setTechnologyResearched(b1, true);
/*      */         }
/*      */         
/*      */         int i;
/*  714 */         for (b1 = 0, i = save_Civ_UnlockedTechnologies.u.size(); b1 < i; b1++) {
/*  715 */           Game.getCiv(b).setTechnologyResearched(((Integer)save_Civ_UnlockedTechnologies.u.get(b1)).intValue(), true);
/*      */         }
/*      */         
/*  718 */         b++;
/*  719 */         save_Civ_UnlockedTechnologies = null;
/*      */       } 
/*      */       
/*  722 */       arrayList.clear();
/*  723 */       arrayList = null;
/*  724 */     } catch (Exception exception) {
/*  725 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsResearchProgress() {
/*      */     try {
/*  733 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/ResearchProgress.json");
/*      */       
/*  735 */       Json json = new Json();
/*  736 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  738 */       byte b = 1;
/*      */       
/*  740 */       for (JsonValue jsonValue : arrayList) {
/*  741 */         SaveGameManager.Save_Civ_ResearchProgress save_Civ_ResearchProgress = (SaveGameManager.Save_Civ_ResearchProgress)json.readValue(SaveGameManager.Save_Civ_ResearchProgress.class, jsonValue);
/*      */         
/*  743 */         for (byte b1 = 0; b1 < save_Civ_ResearchProgress.t.size(); b1++) {
/*  744 */           (Game.getCiv(b)).lResearching.add(new TechnologyResearch(((Integer)save_Civ_ResearchProgress.t.get(b1)).intValue(), ((Integer)save_Civ_ResearchProgress.p.get(b1)).intValue() / 1000.0F));
/*      */         }
/*      */         
/*  747 */         b++;
/*  748 */         save_Civ_ResearchProgress = null;
/*      */       } 
/*      */       
/*  751 */       arrayList.clear();
/*  752 */       arrayList = null;
/*  753 */     } catch (Exception exception) {
/*  754 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLaws() {
/*      */     try {
/*  762 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Laws.json");
/*      */       
/*  764 */       Json json = new Json();
/*  765 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  767 */       byte b = 1;
/*      */       
/*  769 */       for (JsonValue jsonValue : arrayList) {
/*  770 */         SaveGameManager.Save_Civ_Laws save_Civ_Laws = (SaveGameManager.Save_Civ_Laws)json.readValue(SaveGameManager.Save_Civ_Laws.class, jsonValue); byte b1;
/*      */         int i;
/*  772 */         for (b1 = 0, i = save_Civ_Laws.l.size(); b1 < i; b1++) {
/*  773 */           (Game.getCiv(b)).laws.set(b1, save_Civ_Laws.l.get(b1));
/*      */           
/*  775 */           LawsManager.updateCivBonuses(b1, ((Integer)save_Civ_Laws.l.get(b1)).intValue(), b, 1.0F);
/*      */         } 
/*      */         
/*  778 */         b++;
/*  779 */         save_Civ_Laws = null;
/*      */       } 
/*      */       
/*  782 */       arrayList.clear();
/*  783 */       arrayList = null;
/*  784 */     } catch (Exception exception) {
/*  785 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsRecruitArmyCreate() {
/*      */     try {
/*  793 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RecruitArmyCreate.json");
/*      */       
/*  795 */       Json json = new Json();
/*  796 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  798 */       for (JsonValue jsonValue : arrayList) {
/*  799 */         SaveGameManager.Save_Civ_RecruitArmyCreate save_Civ_RecruitArmyCreate = (SaveGameManager.Save_Civ_RecruitArmyCreate)json.readValue(SaveGameManager.Save_Civ_RecruitArmyCreate.class, jsonValue); byte b;
/*      */         int i;
/*  801 */         for (b = 0, i = save_Civ_RecruitArmyCreate.k.size(); b < i; b++) {
/*  802 */           (Game.getCiv(save_Civ_RecruitArmyCreate.c)).lCreateNewArmy.put(save_Civ_RecruitArmyCreate.k.get(b), save_Civ_RecruitArmyCreate.p.get(b));
/*      */         }
/*      */         
/*  805 */         save_Civ_RecruitArmyCreate = null;
/*      */       } 
/*      */       
/*  808 */       arrayList.clear();
/*  809 */       arrayList = null;
/*  810 */     } catch (Exception exception) {
/*  811 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsRecruitArmy() {
/*      */     try {
/*  817 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RecruitArmy.json");
/*      */       
/*  819 */       Json json = new Json();
/*  820 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  822 */       for (JsonValue jsonValue : arrayList) {
/*  823 */         SaveGameManager.Save_Civ_RecruitArmy save_Civ_RecruitArmy = (SaveGameManager.Save_Civ_RecruitArmy)json.readValue(SaveGameManager.Save_Civ_RecruitArmy.class, jsonValue); byte b;
/*      */         int i;
/*  825 */         for (b = 0, i = save_Civ_RecruitArmy.a.size(); b < i; b++) {
/*  826 */           Game.getCiv(save_Civ_RecruitArmy.c).addRecruitArmy_Load(save_Civ_RecruitArmy.a.get(b));
/*      */         }
/*      */         
/*  829 */         Game.getCiv(save_Civ_RecruitArmy.c).addRecruitArmy_LoadUpdateSize();
/*      */         
/*  831 */         save_Civ_RecruitArmy = null;
/*      */       } 
/*      */       
/*  834 */       arrayList.clear();
/*  835 */       arrayList = null;
/*  836 */     } catch (Exception exception) {
/*  837 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_ProvincesArmy_MoreFiles(int paramInt) {
/*      */     try {
/*  845 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Armies_" + paramInt + ".json").exists()) {
/*  846 */         FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Armies_" + paramInt + ".json");
/*      */         
/*  848 */         Json json = new Json();
/*  849 */         ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */         
/*  851 */         for (JsonValue jsonValue : arrayList) {
/*  852 */           SaveGameManager.Save_Provinces_ArmyDivision save_Provinces_ArmyDivision = (SaveGameManager.Save_Provinces_ArmyDivision)json.readValue(SaveGameManager.Save_Provinces_ArmyDivision.class, jsonValue);
/*      */           
/*  854 */           Game.getProvince(save_Provinces_ArmyDivision.p).addArmy_Load(new ArmyDivision(save_Provinces_ArmyDivision));
/*      */           
/*  856 */           save_Provinces_ArmyDivision = null;
/*      */         } 
/*      */         
/*  859 */         arrayList.clear();
/*  860 */         arrayList = null;
/*      */         
/*  862 */         return true;
/*      */       } 
/*      */       
/*  865 */       return false;
/*      */     }
/*  867 */     catch (Exception exception) {
/*  868 */       CFG.exceptionStack(exception);
/*      */ 
/*      */       
/*  871 */       return false;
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
/*  922 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Plagues.json");
/*      */       
/*  924 */       Json json = new Json();
/*  925 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  927 */       PlagueManager.activePlagues.clear();
/*      */       
/*  929 */       for (JsonValue jsonValue : arrayList) {
/*  930 */         Plague plague = (Plague)json.readValue(Plague.class, jsonValue);
/*      */         
/*  932 */         PlagueManager.activePlagues.add(plague);
/*      */         
/*  934 */         plague = null;
/*      */       } 
/*      */       
/*  937 */       arrayList.clear();
/*  938 */       arrayList = null;
/*  939 */     } catch (Exception exception) {
/*  940 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvincesPlagues() {
/*      */     try {
/*  948 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Plagues.json");
/*      */       
/*  950 */       Json json = new Json();
/*  951 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  953 */       for (JsonValue jsonValue : arrayList) {
/*  954 */         SaveGameManager.Save_Province_Plague save_Province_Plague = (SaveGameManager.Save_Province_Plague)json.readValue(SaveGameManager.Save_Province_Plague.class, jsonValue);
/*      */         
/*  956 */         (Game.getProvince(save_Province_Plague.p)).provincePlague = save_Province_Plague.l;
/*      */         
/*  958 */         save_Province_Plague = null;
/*      */       } 
/*      */       
/*  961 */       arrayList.clear();
/*  962 */       arrayList = null;
/*  963 */     } catch (Exception exception) {
/*  964 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsUnlockedAdvantages() {
/*      */     try {
/*  972 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Advantages.json");
/*      */       
/*  974 */       Json json = new Json();
/*  975 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/*  977 */       byte b = 1;
/*      */       
/*  979 */       for (JsonValue jsonValue : arrayList) {
/*  980 */         SaveGameManager.Save_Civ_UnlockedAdvantages save_Civ_UnlockedAdvantages = (SaveGameManager.Save_Civ_UnlockedAdvantages)json.readValue(SaveGameManager.Save_Civ_UnlockedAdvantages.class, jsonValue); byte b1;
/*      */         int i;
/*  982 */         for (b1 = 0, i = save_Civ_UnlockedAdvantages.a.size(); b1 < i; b1++) {
/*  983 */           (Game.getCiv(b)).lAdvantages.add(new CivilizationLegacy(((Integer)save_Civ_UnlockedAdvantages.a.get(b1)).intValue(), ((Integer)save_Civ_UnlockedAdvantages.l.get(b1)).intValue()));
/*      */           
/*      */           try {
/*  986 */             for (int j = ((Integer)save_Civ_UnlockedAdvantages.l.get(b1)).intValue(); j >= 0; j--) {
/*  987 */               AdvantagesManager.updateCivBonuses(((Integer)save_Civ_UnlockedAdvantages.a.get(b1)).intValue(), j, b, true);
/*      */             }
/*  989 */           } catch (Exception exception) {
/*  990 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/*  994 */         (Game.getCiv(b)).iAdvantagesSize = (Game.getCiv(b)).lAdvantages.size();
/*      */         
/*  996 */         b++;
/*  997 */         save_Civ_UnlockedAdvantages = null;
/*      */       } 
/*      */       
/* 1000 */       arrayList.clear();
/* 1001 */       arrayList = null;
/* 1002 */     } catch (Exception exception) {
/* 1003 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsRulers() {
/*      */     try {
/* 1012 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Rulers.json");
/*      */       
/* 1014 */       Json json = new Json();
/* 1015 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1017 */       byte b = 1;
/*      */       
/* 1019 */       for (JsonValue jsonValue : arrayList) {
/* 1020 */         SaveGameManager.Save_Civ_Ruler save_Civ_Ruler = (SaveGameManager.Save_Civ_Ruler)json.readValue(SaveGameManager.Save_Civ_Ruler.class, jsonValue);
/*      */         
/* 1022 */         (Game.getCiv(b)).ruler = new Ruler(save_Civ_Ruler);
/*      */         
/* 1024 */         b++;
/* 1025 */         save_Civ_Ruler = null;
/*      */       } 
/*      */       
/* 1028 */       arrayList.clear();
/* 1029 */       arrayList = null;
/* 1030 */     } catch (Exception exception) {
/* 1031 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsRulers_Bonuses() {
/*      */     try {
/* 1037 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RulersBonuses.json");
/*      */       
/* 1039 */       Json json = new Json();
/* 1040 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1042 */       byte b = 1;
/*      */       
/* 1044 */       for (JsonValue jsonValue : arrayList) {
/* 1045 */         CivilizationBonuses civilizationBonuses = (CivilizationBonuses)json.readValue(CivilizationBonuses.class, jsonValue);
/*      */         
/* 1047 */         if ((Game.getCiv(b)).ruler != null) {
/* 1048 */           (Game.getCiv(b)).ruler.initRulerBonuses_Load(b, civilizationBonuses);
/*      */         }
/*      */         
/* 1051 */         b++;
/* 1052 */         civilizationBonuses = null;
/*      */       } 
/*      */       
/* 1055 */       arrayList.clear();
/* 1056 */       arrayList = null;
/* 1057 */     } catch (Exception exception) {
/* 1058 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsAdmBonuses() {
/*      */     try {
/* 1066 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorAdministrationBonuses.json");
/*      */       
/* 1068 */       Json json = new Json();
/* 1069 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1071 */       byte b = 1;
/*      */       
/* 1073 */       for (JsonValue jsonValue : arrayList) {
/* 1074 */         Advisor advisor = (Advisor)json.readValue(Advisor.class, jsonValue);
/*      */         
/* 1076 */         if (advisor != null) {
/* 1077 */           (Game.getCiv(b)).advisorAdministration = advisor;
/*      */         }
/*      */         
/* 1080 */         b++;
/* 1081 */         advisor = null;
/*      */       } 
/*      */       
/* 1084 */       arrayList.clear();
/* 1085 */       arrayList = null;
/* 1086 */     } catch (Exception exception) {
/* 1087 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsAdm() {
/*      */     try {
/* 1094 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorAdministration.json");
/*      */       
/* 1096 */       Json json = new Json();
/* 1097 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1099 */       byte b = 1;
/*      */       
/* 1101 */       for (JsonValue jsonValue : arrayList) {
/* 1102 */         SaveGameManager.Save_Civ_Advisor save_Civ_Advisor = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jsonValue);
/*      */         
/* 1104 */         if (save_Civ_Advisor != null) {
/* 1105 */           (Game.getCiv(b)).advisorAdministration.sName = save_Civ_Advisor.n;
/*      */           
/* 1107 */           (Game.getCiv(b)).advisorAdministration.iYearOfBirth = save_Civ_Advisor.y;
/* 1108 */           (Game.getCiv(b)).advisorAdministration.iMonthOfBirth = save_Civ_Advisor.m;
/* 1109 */           (Game.getCiv(b)).advisorAdministration.iDayOfBirth = save_Civ_Advisor.d;
/*      */           
/* 1111 */           (Game.getCiv(b)).advisorAdministration.sIMG = save_Civ_Advisor.g;
/* 1112 */           (Game.getCiv(b)).advisorAdministration.imageID = save_Civ_Advisor.e;
/*      */           
/* 1114 */           (Game.getCiv(b)).advisorAdministration.iLevel = save_Civ_Advisor.l;
/*      */           
/*      */           try {
/* 1117 */             AdvisorManager.updateCivBonuses((Game.getCiv(b)).advisorAdministration, b, 1);
/* 1118 */           } catch (Exception exception) {
/* 1119 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/* 1123 */         b++;
/* 1124 */         save_Civ_Advisor = null;
/*      */       } 
/*      */       
/* 1127 */       arrayList.clear();
/* 1128 */       arrayList = null;
/* 1129 */     } catch (Exception exception) {
/* 1130 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsEconomyBonuses() {
/*      */     try {
/* 1138 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorEconomyBonuses.json");
/*      */       
/* 1140 */       Json json = new Json();
/* 1141 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1143 */       byte b = 1;
/*      */       
/* 1145 */       for (JsonValue jsonValue : arrayList) {
/* 1146 */         Advisor advisor = (Advisor)json.readValue(Advisor.class, jsonValue);
/*      */         
/* 1148 */         if (advisor != null) {
/* 1149 */           (Game.getCiv(b)).advisorEconomy = advisor;
/*      */         }
/*      */         
/* 1152 */         b++;
/* 1153 */         advisor = null;
/*      */       } 
/*      */       
/* 1156 */       arrayList.clear();
/* 1157 */       arrayList = null;
/* 1158 */     } catch (Exception exception) {
/* 1159 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsEconomy() {
/*      */     try {
/* 1166 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorEconomy.json");
/*      */       
/* 1168 */       Json json = new Json();
/* 1169 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1171 */       byte b = 1;
/*      */       
/* 1173 */       for (JsonValue jsonValue : arrayList) {
/* 1174 */         SaveGameManager.Save_Civ_Advisor save_Civ_Advisor = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jsonValue);
/*      */         
/* 1176 */         if (save_Civ_Advisor != null) {
/* 1177 */           (Game.getCiv(b)).advisorEconomy.sName = save_Civ_Advisor.n;
/*      */           
/* 1179 */           (Game.getCiv(b)).advisorEconomy.iYearOfBirth = save_Civ_Advisor.y;
/* 1180 */           (Game.getCiv(b)).advisorEconomy.iMonthOfBirth = save_Civ_Advisor.m;
/* 1181 */           (Game.getCiv(b)).advisorEconomy.iDayOfBirth = save_Civ_Advisor.d;
/*      */           
/* 1183 */           (Game.getCiv(b)).advisorEconomy.sIMG = save_Civ_Advisor.g;
/* 1184 */           (Game.getCiv(b)).advisorEconomy.imageID = save_Civ_Advisor.e;
/*      */           
/* 1186 */           (Game.getCiv(b)).advisorEconomy.iLevel = save_Civ_Advisor.l;
/*      */           
/*      */           try {
/* 1189 */             AdvisorManager.updateCivBonuses((Game.getCiv(b)).advisorEconomy, b, 1);
/* 1190 */           } catch (Exception exception) {
/* 1191 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/* 1195 */         b++;
/* 1196 */         save_Civ_Advisor = null;
/*      */       } 
/*      */       
/* 1199 */       arrayList.clear();
/* 1200 */       arrayList = null;
/* 1201 */     } catch (Exception exception) {
/* 1202 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsInnovationBonuses() {
/*      */     try {
/* 1210 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorInnovationBonuses.json");
/*      */       
/* 1212 */       Json json = new Json();
/* 1213 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1215 */       byte b = 1;
/*      */       
/* 1217 */       for (JsonValue jsonValue : arrayList) {
/* 1218 */         Advisor advisor = (Advisor)json.readValue(Advisor.class, jsonValue);
/*      */         
/* 1220 */         if (advisor != null) {
/* 1221 */           (Game.getCiv(b)).advisorTechnology = advisor;
/*      */         }
/*      */         
/* 1224 */         b++;
/* 1225 */         advisor = null;
/*      */       } 
/*      */       
/* 1228 */       arrayList.clear();
/* 1229 */       arrayList = null;
/* 1230 */     } catch (Exception exception) {
/* 1231 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsInnovation() {
/*      */     try {
/* 1238 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorInnovation.json");
/*      */       
/* 1240 */       Json json = new Json();
/* 1241 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1243 */       byte b = 1;
/*      */       
/* 1245 */       for (JsonValue jsonValue : arrayList) {
/* 1246 */         SaveGameManager.Save_Civ_Advisor save_Civ_Advisor = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jsonValue);
/*      */         
/* 1248 */         if (save_Civ_Advisor != null) {
/* 1249 */           (Game.getCiv(b)).advisorTechnology.sName = save_Civ_Advisor.n;
/*      */           
/* 1251 */           (Game.getCiv(b)).advisorTechnology.iYearOfBirth = save_Civ_Advisor.y;
/* 1252 */           (Game.getCiv(b)).advisorTechnology.iMonthOfBirth = save_Civ_Advisor.m;
/* 1253 */           (Game.getCiv(b)).advisorTechnology.iDayOfBirth = save_Civ_Advisor.d;
/*      */           
/* 1255 */           (Game.getCiv(b)).advisorTechnology.sIMG = save_Civ_Advisor.g;
/* 1256 */           (Game.getCiv(b)).advisorTechnology.imageID = save_Civ_Advisor.e;
/*      */           
/* 1258 */           (Game.getCiv(b)).advisorTechnology.iLevel = save_Civ_Advisor.l;
/*      */           
/*      */           try {
/* 1261 */             AdvisorManager.updateCivBonuses((Game.getCiv(b)).advisorTechnology, b, 1);
/* 1262 */           } catch (Exception exception) {
/* 1263 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/* 1267 */         b++;
/* 1268 */         save_Civ_Advisor = null;
/*      */       } 
/*      */       
/* 1271 */       arrayList.clear();
/* 1272 */       arrayList = null;
/* 1273 */     } catch (Exception exception) {
/* 1274 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsMilitaryBonuses() {
/*      */     try {
/* 1282 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorMilitaryBonuses.json");
/*      */       
/* 1284 */       Json json = new Json();
/* 1285 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1287 */       byte b = 1;
/*      */       
/* 1289 */       for (JsonValue jsonValue : arrayList) {
/* 1290 */         Advisor advisor = (Advisor)json.readValue(Advisor.class, jsonValue);
/*      */         
/* 1292 */         if (advisor != null) {
/* 1293 */           (Game.getCiv(b)).advisorMilitary = advisor;
/*      */         }
/*      */         
/* 1296 */         b++;
/* 1297 */         advisor = null;
/*      */       } 
/*      */       
/* 1300 */       arrayList.clear();
/* 1301 */       arrayList = null;
/* 1302 */     } catch (Exception exception) {
/* 1303 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsMilitary() {
/*      */     try {
/* 1310 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AdvisorMilitary.json");
/*      */       
/* 1312 */       Json json = new Json();
/* 1313 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1315 */       byte b = 1;
/*      */       
/* 1317 */       for (JsonValue jsonValue : arrayList) {
/* 1318 */         SaveGameManager.Save_Civ_Advisor save_Civ_Advisor = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jsonValue);
/*      */         
/* 1320 */         if (save_Civ_Advisor != null) {
/* 1321 */           (Game.getCiv(b)).advisorMilitary.sName = save_Civ_Advisor.n;
/*      */           
/* 1323 */           (Game.getCiv(b)).advisorMilitary.iYearOfBirth = save_Civ_Advisor.y;
/* 1324 */           (Game.getCiv(b)).advisorMilitary.iMonthOfBirth = save_Civ_Advisor.m;
/* 1325 */           (Game.getCiv(b)).advisorMilitary.iDayOfBirth = save_Civ_Advisor.d;
/*      */           
/* 1327 */           (Game.getCiv(b)).advisorMilitary.sIMG = save_Civ_Advisor.g;
/* 1328 */           (Game.getCiv(b)).advisorMilitary.imageID = save_Civ_Advisor.e;
/*      */           
/* 1330 */           (Game.getCiv(b)).advisorMilitary.iLevel = save_Civ_Advisor.l;
/*      */           
/*      */           try {
/* 1333 */             AdvisorManager.updateCivBonuses((Game.getCiv(b)).advisorMilitary, b, 1);
/* 1334 */           } catch (Exception exception) {
/* 1335 */             CFG.exceptionStack(exception);
/*      */           } 
/*      */         } 
/*      */         
/* 1339 */         b++;
/* 1340 */         save_Civ_Advisor = null;
/*      */       } 
/*      */       
/* 1343 */       arrayList.clear();
/* 1344 */       arrayList = null;
/* 1345 */     } catch (Exception exception) {
/* 1346 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsGeneralsNotAssigned() {
/*      */     try {
/* 1354 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/GeneralsNotAssigned.json");
/*      */       
/* 1356 */       Json json = new Json();
/* 1357 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1359 */       for (JsonValue jsonValue : arrayList) {
/* 1360 */         ArmyGeneral armyGeneral = (ArmyGeneral)json.readValue(ArmyGeneral.class, jsonValue);
/*      */         
/* 1362 */         if (armyGeneral != null) {
/* 1363 */           Game.getCiv(armyGeneral.c).addGeneral(armyGeneral);
/*      */         }
/*      */         
/* 1366 */         armyGeneral = null;
/*      */       } 
/*      */       
/* 1369 */       arrayList.clear();
/* 1370 */       arrayList = null;
/* 1371 */     } catch (Exception exception) {
/* 1372 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsEventsData() {
/*      */     try {
/* 1380 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsData.json");
/*      */       
/* 1382 */       Json json = new Json();
/* 1383 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1385 */       byte b = 1;
/*      */       
/* 1387 */       for (JsonValue jsonValue : arrayList) {
/* 1388 */         CivilizationEventsData civilizationEventsData = (CivilizationEventsData)json.readValue(CivilizationEventsData.class, jsonValue);
/*      */         
/* 1390 */         (Game.getCiv(b)).eventsData = civilizationEventsData;
/*      */         
/* 1392 */         b++;
/* 1393 */         civilizationEventsData = null;
/*      */       } 
/*      */       
/* 1396 */       arrayList.clear();
/* 1397 */       arrayList = null;
/* 1398 */     } catch (Exception exception) {
/* 1399 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsEventsData2() {
/*      */     try {
/* 1405 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsData2.json");
/*      */       
/* 1407 */       Json json = new Json();
/* 1408 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1410 */       byte b = 1;
/*      */       
/* 1412 */       for (JsonValue jsonValue : arrayList) {
/* 1413 */         CivilizationEventsData2 civilizationEventsData2 = (CivilizationEventsData2)json.readValue(CivilizationEventsData2.class, jsonValue);
/*      */         
/* 1415 */         (Game.getCiv(b)).eventsData2 = civilizationEventsData2;
/*      */         
/* 1417 */         b++;
/* 1418 */         civilizationEventsData2 = null;
/*      */       } 
/*      */       
/* 1421 */       arrayList.clear();
/* 1422 */       arrayList = null;
/* 1423 */     } catch (Exception exception) {
/* 1424 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsEventsData3() {
/*      */     try {
/* 1430 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsData3.json");
/*      */       
/* 1432 */       Json json = new Json();
/* 1433 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1435 */       byte b = 1;
/*      */       
/* 1437 */       for (JsonValue jsonValue : arrayList) {
/* 1438 */         CivilizationEventsData3 civilizationEventsData3 = (CivilizationEventsData3)json.readValue(CivilizationEventsData3.class, jsonValue);
/*      */         
/* 1440 */         (Game.getCiv(b)).eventsData3 = civilizationEventsData3;
/*      */         
/* 1442 */         b++;
/* 1443 */         civilizationEventsData3 = null;
/*      */       } 
/*      */       
/* 1446 */       arrayList.clear();
/* 1447 */       arrayList = null;
/* 1448 */     } catch (Exception exception) {
/* 1449 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsTemporaryBonuses() {
/*      */     try {
/* 1457 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/BonusesTemp.json");
/*      */       
/* 1459 */       Json json = new Json();
/* 1460 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1462 */       byte b = 1;
/*      */       
/* 1464 */       for (JsonValue jsonValue : arrayList) {
/* 1465 */         SaveGameManager.Save_Civ_TemporaryBonuses save_Civ_TemporaryBonuses = (SaveGameManager.Save_Civ_TemporaryBonuses)json.readValue(SaveGameManager.Save_Civ_TemporaryBonuses.class, jsonValue);
/*      */         
/* 1467 */         if (save_Civ_TemporaryBonuses != null) {
/* 1468 */           for (byte b1 = 0; b1 < save_Civ_TemporaryBonuses.b.size(); b1++) {
/* 1469 */             Game.getCiv(b).addCivilizationBonus_Temporary(save_Civ_TemporaryBonuses.b.get(b1));
/*      */           }
/*      */         }
/*      */         
/* 1473 */         b++;
/* 1474 */         save_Civ_TemporaryBonuses = null;
/*      */       } 
/*      */       
/* 1477 */       arrayList.clear();
/* 1478 */       arrayList = null;
/* 1479 */     } catch (Exception exception) {
/* 1480 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsEventsVariables() {
/*      */     try {
/* 1488 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsVariables.json");
/*      */       
/* 1490 */       Json json = new Json();
/* 1491 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1493 */       byte b = 1;
/*      */       
/* 1495 */       for (JsonValue jsonValue : arrayList) {
/* 1496 */         CivilizationEventsData_Variables civilizationEventsData_Variables = (CivilizationEventsData_Variables)json.readValue(CivilizationEventsData_Variables.class, jsonValue);
/*      */         
/* 1498 */         if (civilizationEventsData_Variables != null) {
/* 1499 */           (Game.getCiv(b)).eventsDataVariables = civilizationEventsData_Variables;
/*      */         }
/*      */         
/* 1502 */         b++;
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
/*      */   public static final void loadSave_CivsEventsVariables2() {
/*      */     try {
/* 1515 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/EventsVariables2.json");
/*      */       
/* 1517 */       Json json = new Json();
/* 1518 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1520 */       int i = (int)Math.floor((Game.getCivsSize() / 2.0F));
/*      */       
/* 1522 */       for (JsonValue jsonValue : arrayList) {
/* 1523 */         CivilizationEventsData_Variables civilizationEventsData_Variables = (CivilizationEventsData_Variables)json.readValue(CivilizationEventsData_Variables.class, jsonValue);
/*      */         
/* 1525 */         if (civilizationEventsData_Variables != null) {
/* 1526 */           (Game.getCiv(i)).eventsDataVariables = civilizationEventsData_Variables;
/*      */         }
/*      */         
/* 1529 */         i++;
/* 1530 */         civilizationEventsData_Variables = null;
/*      */       } 
/*      */       
/* 1533 */       arrayList.clear();
/* 1534 */       arrayList = null;
/* 1535 */     } catch (Exception exception) {
/* 1536 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsGoldenAges() {
/*      */     try {
/* 1544 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/GoldenAge.json");
/*      */       
/* 1546 */       Json json = new Json();
/* 1547 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1549 */       byte b = 1;
/*      */       
/* 1551 */       for (JsonValue jsonValue : arrayList) {
/* 1552 */         CivilizationGoldenAge civilizationGoldenAge = (CivilizationGoldenAge)json.readValue(CivilizationGoldenAge.class, jsonValue);
/*      */         
/* 1554 */         if (civilizationGoldenAge != null) {
/* 1555 */           (Game.getCiv(b)).goldenAge = civilizationGoldenAge;
/*      */         }
/*      */         
/* 1558 */         b++;
/* 1559 */         civilizationGoldenAge = null;
/*      */       } 
/*      */       
/* 1562 */       arrayList.clear();
/* 1563 */       arrayList = null;
/* 1564 */     } catch (Exception exception) {
/* 1565 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLoans() {
/*      */     try {
/* 1573 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Loans.json");
/*      */       
/* 1575 */       Json json = new Json();
/* 1576 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1578 */       for (JsonValue jsonValue : arrayList) {
/* 1579 */         SaveGameManager.Save_Civ_Loan save_Civ_Loan = (SaveGameManager.Save_Civ_Loan)json.readValue(SaveGameManager.Save_Civ_Loan.class, jsonValue);
/*      */         
/* 1581 */         Game.getCiv(save_Civ_Loan.c).addLoan_Load(new Loan(save_Civ_Loan));
/* 1582 */         save_Civ_Loan = null;
/*      */       } 
/*      */       
/* 1585 */       arrayList.clear();
/* 1586 */       arrayList = null;
/* 1587 */     } catch (Exception exception) {
/* 1588 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLegacies() {
/*      */     try {
/* 1596 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Legacies.json");
/*      */       
/* 1598 */       Json json = new Json();
/* 1599 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1601 */       byte b = 1;
/*      */       
/* 1603 */       for (JsonValue jsonValue : arrayList) {
/* 1604 */         SaveGameManager.Save_Civ_Legacies save_Civ_Legacies = (SaveGameManager.Save_Civ_Legacies)json.readValue(SaveGameManager.Save_Civ_Legacies.class, jsonValue);
/*      */         
/* 1606 */         if (save_Civ_Legacies.b.size() > 0) {
/* 1607 */           for (byte b1 = 0; b1 < save_Civ_Legacies.b.size(); b1++) {
/* 1608 */             Game.getCiv(b).addLegacy_Load(((CivilizationLegacy)save_Civ_Legacies.b.get(b1)).id, ((CivilizationLegacy)save_Civ_Legacies.b.get(b1)).lvl);
/*      */           }
/*      */         }
/*      */         
/* 1612 */         b++;
/* 1613 */         save_Civ_Legacies = null;
/*      */       } 
/*      */       
/* 1616 */       arrayList.clear();
/* 1617 */       arrayList = null;
/* 1618 */     } catch (Exception exception) {
/* 1619 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsMoveUnits() {
/*      */     try {
/* 1627 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/MoveUnits.json");
/*      */       
/* 1629 */       Json json = new Json();
/* 1630 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1632 */       for (JsonValue jsonValue : arrayList) {
/* 1633 */         SaveGameManager.Save_Civ_MoveUnits save_Civ_MoveUnits = (SaveGameManager.Save_Civ_MoveUnits)json.readValue(SaveGameManager.Save_Civ_MoveUnits.class, jsonValue);
/*      */         
/* 1635 */         ArmyDivision armyDivision = Game.getProvince(save_Civ_MoveUnits.f).getArmy(save_Civ_MoveUnits.k);
/*      */         
/* 1637 */         if (armyDivision != null && 
/* 1638 */           Game.getCiv(save_Civ_MoveUnits.c).newMove(save_Civ_MoveUnits.f, save_Civ_MoveUnits.t, save_Civ_MoveUnits.k, 0, armyDivision.inRetreat)) {
/* 1639 */           Game.getCiv(save_Civ_MoveUnits.c).updateMoveUnits_Load(save_Civ_MoveUnits, armyDivision.inRetreat, armyDivision.inBattle);
/*      */         }
/*      */ 
/*      */         
/* 1643 */         save_Civ_MoveUnits = null;
/*      */       } 
/*      */       
/* 1646 */       arrayList.clear();
/* 1647 */       arrayList = null;
/* 1648 */     } catch (Exception exception) {
/* 1649 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_RebelsMoveUnits() {
/*      */     try {
/* 1657 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RebelsMoveUnits.json");
/*      */       
/* 1659 */       Json json = new Json();
/* 1660 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1662 */       for (JsonValue jsonValue : arrayList) {
/* 1663 */         SaveGameManager.Save_Civ_MoveUnits save_Civ_MoveUnits = (SaveGameManager.Save_Civ_MoveUnits)json.readValue(SaveGameManager.Save_Civ_MoveUnits.class, jsonValue);
/*      */         
/* 1665 */         ArmyDivision armyDivision = Game.getProvince(save_Civ_MoveUnits.f).getArmy(save_Civ_MoveUnits.k);
/*      */         
/* 1667 */         if (armyDivision != null && Game.revolutionMoveUnits
/* 1668 */           .newMove(save_Civ_MoveUnits.f, save_Civ_MoveUnits.t, save_Civ_MoveUnits.k, 0, false)) {
/* 1669 */           Game.revolutionMoveUnits.updateMoveUnits_Load(save_Civ_MoveUnits, false, armyDivision.inBattle);
/*      */         }
/*      */ 
/*      */         
/* 1673 */         save_Civ_MoveUnits = null;
/*      */       } 
/*      */       
/* 1676 */       arrayList.clear();
/* 1677 */       arrayList = null;
/* 1678 */     } catch (Exception exception) {
/* 1679 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Rebels() {
/*      */     try {
/* 1685 */       Json json = new Json();
/* 1686 */       Game.revolutionManager = (RevolutionManager)json.fromJson(RevolutionManager.class, FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Rebels.json"));
/* 1687 */     } catch (Exception exception) {
/* 1688 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_MapBattles() {
/*      */     try {
/* 1696 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Battles.json");
/*      */       
/* 1698 */       Json json = new Json();
/* 1699 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1701 */       for (JsonValue jsonValue : arrayList) {
/* 1702 */         Battle battle = (Battle)json.readValue(Battle.class, jsonValue);
/*      */         
/* 1704 */         battle.attackingArmy.updateLoaded_Load();
/* 1705 */         battle.defendingArmy.updateLoaded_Load();
/*      */         
/* 1707 */         Game.battleManager.lBattle.add(battle);
/*      */         
/* 1709 */         battle = null;
/*      */       } 
/*      */       
/* 1712 */       arrayList.clear();
/* 1713 */       arrayList = null;
/* 1714 */     } catch (Exception exception) {
/* 1715 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/* 1718 */     Game.battleManager.iBattleSize = Game.battleManager.lBattle.size();
/*      */   }
/*      */   
/*      */   public static final void loadSave_MapBattles_Update() {
/* 1722 */     for (byte b = 0; b < Game.battleManager.iBattleSize; b++) {
/* 1723 */       ((Battle)Game.battleManager.lBattle.get(b)).attackingArmy.updateInBattle_Load(((Battle)Game.battleManager.lBattle.get(b)).provinceID);
/* 1724 */       ((Battle)Game.battleManager.lBattle.get(b)).defendingArmy.updateInBattle_Load(((Battle)Game.battleManager.lBattle.get(b)).provinceID);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSaveRelations() {
/*      */     try {
/* 1733 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Relations.json");
/*      */       
/* 1735 */       Json json = new Json();
/* 1736 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1738 */       for (JsonValue jsonValue : arrayList) {
/* 1739 */         SaveManager.ScenarioData_Relations scenarioData_Relations = (SaveManager.ScenarioData_Relations)json.readValue(SaveManager.ScenarioData_Relations.class, jsonValue);
/*      */         
/* 1741 */         if (scenarioData_Relations.c > 0 && scenarioData_Relations.c < Game.getCivsSize()) {
/* 1742 */           for (int i = scenarioData_Relations.w.size() - 1; i >= 0; i--) {
/* 1743 */             (Game.getCiv(scenarioData_Relations.c)).diplomacy.setRelation_Load(((Integer)scenarioData_Relations.w.get(i)).intValue(), ((Integer)scenarioData_Relations.r.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1748 */       arrayList.clear();
/* 1749 */       arrayList = null;
/* 1750 */     } catch (Exception exception) {
/* 1751 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRelations2() {
/*      */     try {
/* 1757 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Relations2.json");
/*      */       
/* 1759 */       Json json = new Json();
/* 1760 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1762 */       for (JsonValue jsonValue : arrayList) {
/* 1763 */         SaveManager.ScenarioData_Relations scenarioData_Relations = (SaveManager.ScenarioData_Relations)json.readValue(SaveManager.ScenarioData_Relations.class, jsonValue);
/*      */         
/* 1765 */         if (scenarioData_Relations.c > 0 && scenarioData_Relations.c < Game.getCivsSize()) {
/* 1766 */           for (int i = scenarioData_Relations.w.size() - 1; i >= 0; i--) {
/* 1767 */             (Game.getCiv(scenarioData_Relations.c)).diplomacy.setRelation_Load(((Integer)scenarioData_Relations.w.get(i)).intValue(), ((Integer)scenarioData_Relations.r.get(i)).intValue());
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
/*      */ 
/*      */   
/*      */   public static final void loadSaveAlliances() {
/*      */     try {
/* 1783 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Alliances.json");
/*      */       
/* 1785 */       Json json = new Json();
/* 1786 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1788 */       for (JsonValue jsonValue : arrayList) {
/* 1789 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1791 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1792 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1793 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addAlliance(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1794 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addAlliance(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1799 */       arrayList.clear();
/* 1800 */       arrayList = null;
/* 1801 */     } catch (Exception exception) {
/* 1802 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRivals() {
/*      */     try {
/* 1808 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Rivals.json");
/*      */       
/* 1810 */       Json json = new Json();
/* 1811 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1813 */       for (JsonValue jsonValue : arrayList) {
/* 1814 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1816 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1817 */           byte b; int i; for (b = 0, i = scenarioData_Diplomacy.w0.size(); b < i; b++) {
/* 1818 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addRival_load(((Integer)scenarioData_Diplomacy.w0.get(b)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(b)).intValue());
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/* 1823 */       arrayList.clear();
/* 1824 */       arrayList = null;
/* 1825 */     } catch (Exception exception) {
/* 1826 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRelationsImprove() {
/*      */     try {
/* 1832 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RelationsImprove.json");
/*      */       
/* 1834 */       Json json = new Json();
/* 1835 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1837 */       for (JsonValue jsonValue : arrayList) {
/* 1838 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1840 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1841 */           byte b; int i; for (b = 0, i = scenarioData_Diplomacy.w0.size(); b < i; b++) {
/* 1842 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addImproveRelations_Load(((Integer)scenarioData_Diplomacy.w0.get(b)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(b)).intValue());
/*      */           }
/*      */           
/* 1845 */           (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.iImprovingRelationsSize = (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.improvingRelations.size();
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
/*      */   
/*      */   public static final void loadSaveRelationsDamage() {
/*      */     try {
/* 1859 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/RelationsDamage.json");
/*      */       
/* 1861 */       Json json = new Json();
/* 1862 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1864 */       for (JsonValue jsonValue : arrayList) {
/* 1865 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1867 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1868 */           byte b; int i; for (b = 0, i = scenarioData_Diplomacy.w0.size(); b < i; b++) {
/* 1869 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addDamageRelations_Load(((Integer)scenarioData_Diplomacy.w0.get(b)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(b)).intValue());
/*      */           }
/*      */           
/* 1872 */           (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.iDamagingRelationsSize = (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.damagingRelations.size();
/*      */         } 
/*      */       } 
/*      */       
/* 1876 */       arrayList.clear();
/* 1877 */       arrayList = null;
/* 1878 */     } catch (Exception exception) {
/* 1879 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveDefensive() {
/*      */     try {
/* 1885 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Defensive.json");
/*      */       
/* 1887 */       Json json = new Json();
/* 1888 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1890 */       for (JsonValue jsonValue : arrayList) {
/* 1891 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1893 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1894 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1895 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addDefensivePact(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1896 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addDefensivePact(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1901 */       arrayList.clear();
/* 1902 */       arrayList = null;
/* 1903 */     } catch (Exception exception) {
/* 1904 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveTruce() {
/*      */     try {
/* 1910 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Trcues.json");
/*      */       
/* 1912 */       Json json = new Json();
/* 1913 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1915 */       for (JsonValue jsonValue : arrayList) {
/* 1916 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1918 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1919 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1920 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addTruce(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1921 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addTruce(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1926 */       arrayList.clear();
/* 1927 */       arrayList = null;
/* 1928 */     } catch (Exception exception) {
/* 1929 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveNonAggression() {
/*      */     try {
/* 1935 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/NonAggression.json");
/*      */       
/* 1937 */       Json json = new Json();
/* 1938 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1940 */       for (JsonValue jsonValue : arrayList) {
/* 1941 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1943 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1944 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1945 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addNonAggressionPact(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1946 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addNonAggressionPact(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1951 */       arrayList.clear();
/* 1952 */       arrayList = null;
/* 1953 */     } catch (Exception exception) {
/* 1954 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveMilitaryAccess() {
/*      */     try {
/* 1960 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/MilitaryAccess.json");
/*      */       
/* 1962 */       Json json = new Json();
/* 1963 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1965 */       for (JsonValue jsonValue : arrayList) {
/* 1966 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1968 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1969 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1970 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addMilitaryAccess(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1975 */       arrayList.clear();
/* 1976 */       arrayList = null;
/* 1977 */     } catch (Exception exception) {
/* 1978 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveGuarantee() {
/*      */     try {
/* 1984 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Guarantee.json");
/*      */       
/* 1986 */       Json json = new Json();
/* 1987 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 1989 */       for (JsonValue jsonValue : arrayList) {
/* 1990 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jsonValue);
/*      */         
/* 1992 */         if (scenarioData_Diplomacy.pid > 0 && scenarioData_Diplomacy.pid < Game.getCivsSize()) {
/* 1993 */           for (int i = scenarioData_Diplomacy.w0.size() - 1; i >= 0; i--) {
/* 1994 */             (Game.getCiv(scenarioData_Diplomacy.pid)).diplomacy.addGuarantee(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue(), ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/* 1995 */             (Game.getCiv(((Integer)scenarioData_Diplomacy.w0.get(i)).intValue())).diplomacy.addGuaranteeByCivID(scenarioData_Diplomacy.pid, ((Integer)scenarioData_Diplomacy.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 2000 */       arrayList.clear();
/* 2001 */       arrayList = null;
/* 2002 */     } catch (Exception exception) {
/* 2003 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_AllianceSpecial() {
/*      */     try {
/* 2010 */       Game.alliancesSpecial.clear();
/* 2011 */       Game.alliancesSpecialSize = 0;
/*      */       
/* 2013 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AllianceSpecial.json");
/*      */       
/* 2015 */       Json json = new Json();
/* 2016 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2018 */       for (JsonValue jsonValue : arrayList) {
/* 2019 */         Alliance alliance = (Alliance)json.readValue(Alliance.class, jsonValue);
/*      */         
/* 2021 */         Game.alliancesSpecial.add(alliance);
/*      */         
/* 2023 */         alliance = null;
/*      */       } 
/*      */       
/* 2026 */       arrayList.clear();
/* 2027 */       arrayList = null;
/* 2028 */     } catch (Exception exception) {
/* 2029 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/* 2032 */     Game.alliancesSpecialSize = Game.alliancesSpecial.size();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_AI_Merge() {
/*      */     try {
/* 2039 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AI_Merge.json");
/*      */       
/* 2041 */       Json json = new Json();
/* 2042 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */ 
/*      */       
/* 2045 */       for (JsonValue jsonValue : arrayList) {
/* 2046 */         SaveGameManager.Save_Civ_AI_Merge save_Civ_AI_Merge = (SaveGameManager.Save_Civ_AI_Merge)json.readValue(SaveGameManager.Save_Civ_AI_Merge.class, jsonValue);
/*      */         
/* 2048 */         (Game.getCiv(save_Civ_AI_Merge.c)).aiMerge = save_Civ_AI_Merge.a;
/*      */         
/* 2050 */         save_Civ_AI_Merge = null;
/*      */       } 
/*      */       
/* 2053 */       arrayList.clear();
/* 2054 */       arrayList = null;
/* 2055 */     } catch (Exception exception) {
/* 2056 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_CreateNewArmy() {
/*      */     try {
/* 2062 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AI_CreateNewArmy.json");
/*      */       
/* 2064 */       Json json = new Json();
/* 2065 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */ 
/*      */       
/* 2068 */       for (JsonValue jsonValue : arrayList) {
/* 2069 */         SaveGameManager.Save_Civ_AI_CreateNewArmy save_Civ_AI_CreateNewArmy = (SaveGameManager.Save_Civ_AI_CreateNewArmy)json.readValue(SaveGameManager.Save_Civ_AI_CreateNewArmy.class, jsonValue);
/*      */         
/* 2071 */         (Game.getCiv(save_Civ_AI_CreateNewArmy.c)).aiCivCreateNewArmy = save_Civ_AI_CreateNewArmy.a;
/*      */         
/* 2073 */         save_Civ_AI_CreateNewArmy = null;
/*      */       } 
/*      */       
/* 2076 */       arrayList.clear();
/* 2077 */       arrayList = null;
/* 2078 */     } catch (Exception exception) {
/* 2079 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_Diplomacy() {
/*      */     try {
/* 2085 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AI_Diplomacy.json");
/*      */       
/* 2087 */       Json json = new Json();
/* 2088 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2090 */       byte b = 1;
/*      */       
/* 2092 */       for (JsonValue jsonValue : arrayList) {
/* 2093 */         AI_CivDiplomacy aI_CivDiplomacy = (AI_CivDiplomacy)json.readValue(AI_CivDiplomacy.class, jsonValue);
/*      */         
/* 2095 */         (Game.getCiv(b++)).aiCivDiplomacy = aI_CivDiplomacy;
/*      */         
/* 2097 */         aI_CivDiplomacy = null;
/*      */       } 
/*      */       
/* 2100 */       arrayList.clear();
/* 2101 */       arrayList = null;
/* 2102 */     } catch (Exception exception) {
/* 2103 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_Budget() {
/*      */     try {
/* 2109 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/AI_Budget.json");
/*      */       
/* 2111 */       Json json = new Json();
/* 2112 */       AI_Budget aI_Budget = (AI_Budget)json.fromJson(AI_Budget.class, fileHandle);
/*      */       
/* 2114 */       AI_Manager.aiBudget = aI_Budget;
/*      */       
/* 2116 */       aI_Budget = null;
/* 2117 */     } catch (Exception exception) {
/* 2118 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void loadBuildColonization() {
/* 2125 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2126 */       Game.getCiv(b).buildColonizationProvince();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void loadBuild_ProvincesUnderSiege() {
/* 2131 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2132 */       Game.getCiv(b).buildUnderSiege();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void loadBuild_ProvincesOccupied() {
/* 2137 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2138 */       Game.getCiv(b).buildOccupiedProvinces();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSaveWars() {
/*      */     try {
/* 2146 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Wars.json");
/*      */       
/* 2148 */       Json json = new Json();
/* 2149 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2151 */       WarManager.lWars.clear();
/*      */       
/* 2153 */       for (JsonValue jsonValue : arrayList) {
/* 2154 */         War war = (War)json.readValue(War.class, jsonValue);
/*      */         
/* 2156 */         WarManager.lWars.put(war.key, war);
/*      */         
/* 2158 */         war.loadSave_AddInWar();
/*      */       } 
/*      */       
/* 2161 */       arrayList.clear();
/* 2162 */       arrayList = null;
/* 2163 */     } catch (Exception exception) {
/* 2164 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/* 2167 */     WarManager.iWarsSize = WarManager.lWars.size();
/*      */   }
/*      */   
/*      */   public static final void loadSaveWars_BuildData() {
/*      */     try {
/* 2172 */       WarManager.buildWars_Load();
/* 2173 */     } catch (Exception exception) {
/* 2174 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadPlayer_Data() {
/*      */     try {
/* 2182 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/PlayerData.json");
/*      */       
/* 2184 */       Json json = new Json();
/* 2185 */       PlayerData playerData = (PlayerData)json.fromJson(PlayerData.class, fileHandle);
/*      */       
/* 2187 */       Game.player.playerData = playerData;
/*      */       
/* 2189 */       playerData = null;
/* 2190 */     } catch (Exception exception) {
/* 2191 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/* 2194 */     Game.player.iPinnedArmiesSize = Game.player.playerData.pinnedArmies.size();
/* 2195 */     Game.player.iPinnedProvincesSize = Game.player.playerData.pinnedProvinces.size();
/* 2196 */     Game.player.iActiveEventsSize = Game.player.playerData.activeEvents.size();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadPlayer_Stats() {
/*      */     try {
/* 2203 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/PlayerStats.json");
/*      */       
/* 2205 */       Json json = new Json();
/* 2206 */       PlayerStats playerStats = (PlayerStats)json.fromJson(PlayerStats.class, fileHandle);
/*      */       
/* 2208 */       Game.player.playerStats = playerStats;
/*      */       
/* 2210 */       playerStats = null;
/* 2211 */     } catch (Exception exception) {
/* 2212 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadPlayer_Stats2() {
/*      */     try {
/* 2218 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/PlayerStats2.json");
/*      */       
/* 2220 */       Json json = new Json();
/* 2221 */       PlayerStats2 playerStats2 = (PlayerStats2)json.fromJson(PlayerStats2.class, fileHandle);
/*      */       
/* 2223 */       Game.player.playerStats2 = playerStats2;
/*      */       
/* 2225 */       playerStats2 = null;
/* 2226 */     } catch (Exception exception) {
/* 2227 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadPlayer_Stats3() {
/*      */     try {
/* 2233 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/PlayerStats3.json");
/*      */       
/* 2235 */       Json json = new Json();
/* 2236 */       PlayerStats3 playerStats3 = (PlayerStats3)json.fromJson(PlayerStats3.class, fileHandle);
/*      */       
/* 2238 */       Game.player.playerStats3 = playerStats3;
/*      */       
/* 2240 */       playerStats3 = null;
/* 2241 */     } catch (Exception exception) {
/* 2242 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceData() {
/*      */     try {
/* 2250 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data.json");
/*      */       
/* 2252 */       Json json = new Json();
/* 2253 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2255 */       byte b = 0;
/*      */       
/* 2257 */       for (JsonValue jsonValue : arrayList) {
/* 2258 */         ProvinceData provinceData = (ProvinceData)json.readValue(ProvinceData.class, jsonValue);
/*      */         
/* 2260 */         Game.lProvincesData.set(b, provinceData);
/*      */         
/* 2262 */         b++;
/*      */       } 
/*      */       
/* 2265 */       arrayList.clear();
/* 2266 */       arrayList = null;
/* 2267 */     } catch (Exception exception) {
/* 2268 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData2() {
/*      */     try {
/* 2274 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data2.json");
/*      */       
/* 2276 */       Json json = new Json();
/* 2277 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2279 */       byte b = 0;
/*      */       
/* 2281 */       for (JsonValue jsonValue : arrayList) {
/* 2282 */         ProvinceData2 provinceData2 = (ProvinceData2)json.readValue(ProvinceData2.class, jsonValue);
/*      */         
/* 2284 */         Game.lProvincesData2.set(b, provinceData2);
/*      */         
/* 2286 */         b++;
/*      */       } 
/*      */       
/* 2289 */       arrayList.clear();
/* 2290 */       arrayList = null;
/* 2291 */     } catch (Exception exception) {
/* 2292 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData3() {
/*      */     try {
/* 2298 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data3.json");
/*      */       
/* 2300 */       Json json = new Json();
/* 2301 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2303 */       byte b = 0;
/*      */       
/* 2305 */       for (JsonValue jsonValue : arrayList) {
/* 2306 */         ProvinceData3 provinceData3 = (ProvinceData3)json.readValue(ProvinceData3.class, jsonValue);
/*      */         
/* 2308 */         Game.lProvincesData3.set(b, provinceData3);
/*      */         
/* 2310 */         b++;
/*      */       } 
/*      */       
/* 2313 */       arrayList.clear();
/* 2314 */       arrayList = null;
/* 2315 */     } catch (Exception exception) {
/* 2316 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData4() {
/*      */     try {
/* 2322 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data4.json");
/*      */       
/* 2324 */       Json json = new Json();
/* 2325 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2327 */       byte b = 0;
/*      */       
/* 2329 */       for (JsonValue jsonValue : arrayList) {
/* 2330 */         ProvinceData4 provinceData4 = (ProvinceData4)json.readValue(ProvinceData4.class, jsonValue);
/*      */         
/* 2332 */         Game.lProvincesData4.set(b, provinceData4);
/*      */         
/* 2334 */         b++;
/*      */       } 
/*      */       
/* 2337 */       arrayList.clear();
/* 2338 */       arrayList = null;
/* 2339 */     } catch (Exception exception) {
/* 2340 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData5() {
/*      */     try {
/* 2346 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data5.json");
/*      */       
/* 2348 */       Json json = new Json();
/* 2349 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2351 */       byte b = 0;
/*      */       
/* 2353 */       for (JsonValue jsonValue : arrayList) {
/* 2354 */         ProvinceData5 provinceData5 = (ProvinceData5)json.readValue(ProvinceData5.class, jsonValue);
/*      */         
/* 2356 */         Game.lProvincesData5.set(b, provinceData5);
/*      */         
/* 2358 */         b++;
/*      */       } 
/*      */       
/* 2361 */       arrayList.clear();
/* 2362 */       arrayList = null;
/* 2363 */     } catch (Exception exception) {
/* 2364 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData6() {
/*      */     try {
/* 2370 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data6.json");
/*      */       
/* 2372 */       Json json = new Json();
/* 2373 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2375 */       byte b = 0;
/*      */       
/* 2377 */       for (JsonValue jsonValue : arrayList) {
/* 2378 */         ProvinceData6 provinceData6 = (ProvinceData6)json.readValue(ProvinceData6.class, jsonValue);
/*      */         
/* 2380 */         Game.lProvincesData6.set(b, provinceData6);
/*      */         
/* 2382 */         b++;
/*      */       } 
/*      */       
/* 2385 */       arrayList.clear();
/* 2386 */       arrayList = null;
/* 2387 */     } catch (Exception exception) {
/* 2388 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData7() {
/*      */     try {
/* 2394 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data7.json");
/*      */       
/* 2396 */       Json json = new Json();
/* 2397 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2399 */       byte b = 0;
/*      */       
/* 2401 */       for (JsonValue jsonValue : arrayList) {
/* 2402 */         ProvinceData7 provinceData7 = (ProvinceData7)json.readValue(ProvinceData7.class, jsonValue);
/*      */         
/* 2404 */         Game.lProvincesData7.set(b, provinceData7);
/*      */         
/* 2406 */         b++;
/*      */       } 
/*      */       
/* 2409 */       arrayList.clear();
/* 2410 */       arrayList = null;
/* 2411 */     } catch (Exception exception) {
/* 2412 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData8() {
/*      */     try {
/* 2418 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data8.json");
/*      */       
/* 2420 */       Json json = new Json();
/* 2421 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2423 */       byte b = 0;
/*      */       
/* 2425 */       for (JsonValue jsonValue : arrayList) {
/* 2426 */         ProvinceData8 provinceData8 = (ProvinceData8)json.readValue(ProvinceData8.class, jsonValue);
/*      */         
/* 2428 */         Game.lProvincesData8.set(b, provinceData8);
/*      */         
/* 2430 */         b++;
/*      */       } 
/*      */       
/* 2433 */       arrayList.clear();
/* 2434 */       arrayList = null;
/* 2435 */     } catch (Exception exception) {
/* 2436 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData9() {
/*      */     try {
/* 2442 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data9.json");
/*      */       
/* 2444 */       Json json = new Json();
/* 2445 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2447 */       byte b = 0;
/*      */       
/* 2449 */       for (JsonValue jsonValue : arrayList) {
/* 2450 */         ProvinceData9 provinceData9 = (ProvinceData9)json.readValue(ProvinceData9.class, jsonValue);
/*      */         
/* 2452 */         Game.lProvincesData9.set(b, provinceData9);
/*      */         
/* 2454 */         b++;
/*      */       } 
/*      */       
/* 2457 */       arrayList.clear();
/* 2458 */       arrayList = null;
/* 2459 */     } catch (Exception exception) {
/* 2460 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData10() {
/*      */     try {
/* 2466 */       FileHandle fileHandle = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/Provinces_Data10.json");
/*      */       
/* 2468 */       Json json = new Json();
/* 2469 */       ArrayList arrayList = (ArrayList)json.fromJson(ArrayList.class, fileHandle);
/*      */       
/* 2471 */       byte b = 0;
/*      */       
/* 2473 */       for (JsonValue jsonValue : arrayList) {
/* 2474 */         ProvinceData10 provinceData10 = (ProvinceData10)json.readValue(ProvinceData10.class, jsonValue);
/*      */         
/* 2476 */         Game.lProvincesData10.set(b, provinceData10);
/*      */         
/* 2478 */         b++;
/*      */       } 
/*      */       
/* 2481 */       arrayList.clear();
/* 2482 */       arrayList = null;
/* 2483 */     } catch (Exception exception) {
/* 2484 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\LoadSavedGameManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */