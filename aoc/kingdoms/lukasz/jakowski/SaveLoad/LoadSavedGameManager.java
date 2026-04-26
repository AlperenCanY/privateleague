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
/*   70 */   public static int loadMode = 0;
/*   71 */   public static String loadModeLobbyName = "";
/*      */   public static final int LOAD_MODE_NORMAL = 0;
/*      */   public static final int LOAD_MODE_MULTI_HOST = 1;
/*      */   public static final int LOAD_MODE_MULTI_JOIN = 2;
/*      */   
/*      */   public static final SaveGameManager.SaveDetails loadSave_Details(String nKey) {
/*      */     try {
/*   73 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + nKey + "/" + "Details.json");
/*      */       
/*   75 */       Json json = new Json();
/*   76 */       SaveGameManager.SaveDetails tempDetailsData = (SaveGameManager.SaveDetails)json.fromJson(SaveGameManager.SaveDetails.class, fileList);
/*      */       
/*   78 */       return tempDetailsData;
/*   79 */     } catch (Exception ex) {
/*   80 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/*   83 */       return null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   public static final void prepareLoad(String nKey) {
/*   87 */     key = nKey;
/*   88 */     loadMode = 0;
/*   89 */     loadModeLobbyName = "";
/*      */   }
/*      */ 
/*      */   public static final void prepareLoad_MultiHost(String nKey) {
/*   93 */     key = nKey;
/*   94 */     loadMode = 1;
/*   95 */     loadModeLobbyName = buildSaveLobbyName(loadSave_Details(nKey));
/*      */   }
/*      */ 
/*      */   public static final void prepareLoad_MultiJoin(String nKey) {
/*   99 */     key = nKey;
/*  100 */     loadMode = 2;
/*  101 */     loadModeLobbyName = buildSaveLobbyName(loadSave_Details(nKey));
/*      */   }
/*      */ 
/*      */   public static final void clearLoadMode() {
/*  105 */     loadMode = 0;
/*  106 */     loadModeLobbyName = "";
/*      */   }
/*      */ 
/*      */   public static final String buildSaveLobbyName(SaveGameManager.SaveDetails details) {
/*      */     try {
/*  111 */       if (details == null) {
/*  112 */         return "Save Lobby";
/*      */       }
/*  114 */       String civName = Game.lang.getCiv(details.sCivTag);
/*  115 */       if (civName == null || civName.length() == 0) {
/*  116 */         civName = details.sCivTag;
/*      */       }
/*  118 */       return civName + " - " + details.iDay + " " + Game_Calendar.getMonthName(details.iMonth) + " " + Game.gameAges.getYear(details.iYear);
/*  119 */     } catch (Exception ex) {
/*  120 */       CFG.exceptionStack(ex);
/*  121 */       return "Save Lobby";
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_Details() {
/*      */     try {
/*   90 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Details.json");
/*      */       
/*   92 */       Json json = new Json();
/*   93 */       SaveGameManager.SaveDetails tempDetailsData = (SaveGameManager.SaveDetails)json.fromJson(SaveGameManager.SaveDetails.class, fileList);
/*      */       
/*   95 */       playerKey = tempDetailsData.sCivTag;
/*      */       
/*   97 */       Game_Calendar.TURN_ID = tempDetailsData.iTurnID;
/*   98 */       Game_Calendar.TURN_ID_HOST = tempDetailsData.iTurnID;
/*   99 */       SaveGameManager.AUTO_SAVE_LAST_TURN_ID = tempDetailsData.iTurnID;
/*      */       
/*  101 */       Game_Calendar.currentDay = tempDetailsData.iDay;
/*  102 */       Game_Calendar.currentMonth = tempDetailsData.iMonth;
/*  103 */       Game_Calendar.currentYear = tempDetailsData.iYear;
/*      */       
/*  105 */       Game.mapScenarios.sActiveScenarioTag = tempDetailsData.scenarioTAG;
/*  106 */       EventsManager.loadScenarioEventsTag = tempDetailsData.scenarioTAG;
/*      */       
/*  108 */       Game.difficultyID = tempDetailsData.DIFFICULTY;
/*  109 */       Game.FOG_OF_WAR = tempDetailsData.FOG_OF_WAR;
/*  110 */       Game.SPECTATOR_MODE = tempDetailsData.SPECTATOR_MODE;
/*  111 */       Game.SANDBOX = tempDetailsData.SANDBOX;
/*  112 */       Game.ENABLE_CALL_VASSALS = tempDetailsData.ENABLE_CALL_VASSALS;
/*  113 */       Game.SCENARIO_EVENTS = tempDetailsData.SCENARIO_EVENTS;
/*      */       
/*  115 */       Game.HOURS_PER_TURN = 24;
/*      */       
/*  117 */       Game.aiAggressivnes = tempDetailsData.AI_AGGRESSIVENESS;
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
/*  129 */     } catch (Exception ex) {
/*  130 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_UpdatePlayersCivID() {
/*  137 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  138 */       if (Game.getCiv(i).getCivTag().equals(playerKey)) {
/*  139 */         Game.player.iCivID = i;
/*      */         break;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_InitCivsData() {
/*  146 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  147 */       Game.getCiv(i).initTechTree();
/*  148 */       Game.getCiv(i).initGoodsProduced();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_BuildTechTree() {
/*  154 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  155 */       Game.getCiv(i).buildTechTree_Load();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void loadSave_UpdateDiplomacyPerMonth() {
/*  160 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  161 */       Game.getCiv(i).updateDiplomacyPerMonth();
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void loadSave_InitCivsData_CoresReligionGenerals() {
/*  166 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  167 */       (Game.getCiv(i)).convertReligion.buildProvincesConvertReligion(i);
/*  168 */       (Game.getCiv(i)).civilizationCores.buildProvincesNonCore(i);
/*  169 */       (Game.getCiv(i)).armiesWithoutGenerals.buildArmiesWithoutGenerals(i);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_Population() {
/*      */     try {
/*  178 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Population.json");
/*      */       
/*  180 */       Json json = new Json();
/*  181 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  183 */       int id = 0;
/*      */       
/*  185 */       for (JsonValue jValue : tempArrayData) {
/*  186 */         ProvinceData_Population tempData = (ProvinceData_Population)json.readValue(ProvinceData_Population.class, jValue);
/*      */         
/*  188 */         Game.lProvincesPopulation.set(id++, tempData);
/*      */       } 
/*      */       
/*  191 */       tempArrayData.clear();
/*  192 */       tempArrayData = null;
/*  193 */     } catch (Exception ex) {
/*  194 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvincePopulationData() {
/*      */     try {
/*  200 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  201 */         Game.getProvince(i).buildPopulation_LoadGame();
/*      */       }
/*  203 */     } catch (Exception ex) {
/*  204 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvinceCores() {
/*      */     try {
/*  210 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  211 */         Game.getProvince(i).updateCoresSize();
/*  212 */         Game.getProvince(i).updateHaveACore();
/*      */       } 
/*  214 */     } catch (Exception ex) {
/*  215 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void buildProvinceData() {
/*      */     try {
/*  221 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  222 */         Game.getProvince(i).updateBuildingLimit();
/*  223 */         Game.getProvince(i).updateInfrastructureMax();
/*      */       } 
/*  225 */     } catch (Exception ex) {
/*  226 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_Vassals() {
/*      */     try {
/*  234 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Vassals.json").exists()) {
/*  235 */         FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Vassals.json");
/*      */         
/*  237 */         Json json = new Json();
/*  238 */         ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */         
/*  240 */         for (JsonValue jValue : tempArrayData) {
/*  241 */           Vassal tempData = (Vassal)json.readValue(Vassal.class, jValue);
/*      */           
/*  243 */           (Game.getCiv(Game.getCiv(tempData.c).getPuppetOfCivID())).diplomacy.setVassal_LoadData(tempData.c, tempData.tL, tempData.mL, tempData.cW, tempData.lD);
/*      */         } 
/*      */         
/*  246 */         tempArrayData.clear();
/*  247 */         tempArrayData = null;
/*  248 */         return true;
/*      */       } 
/*      */       
/*  251 */       return false;
/*      */     }
/*  253 */     catch (Exception ex) {
/*  254 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/*  257 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_ProvincesBuildings(int id) {
/*      */     try {
/*  264 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Buildings_" + id + ".json").exists()) {
/*  265 */         FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Buildings_" + id + ".json");
/*      */         
/*  267 */         Json json = new Json();
/*  268 */         ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */         
/*  270 */         for (JsonValue jValue : tempArrayData) {
/*  271 */           SaveManager.ScenarioData_Buildings tempData = (SaveManager.ScenarioData_Buildings)json.readValue(SaveManager.ScenarioData_Buildings.class, jValue);
/*      */           
/*  273 */           if (tempData.pid >= 0 && tempData.pid < Game.getProvincesSize()) {
/*  274 */             for (int i = 0, iSize = tempData.b0.size(); i < iSize; i++) {
/*  275 */               Game.getProvince(tempData.pid).addNewBuilding_LoadScenario(new ProvinceConstructedBuilding(((Integer)tempData.b0.get(i)).intValue(), ((Integer)tempData.b1.get(i)).intValue()));
/*      */             }
/*      */           }
/*      */         } 
/*      */         
/*  280 */         tempArrayData.clear();
/*  281 */         tempArrayData = null;
/*  282 */         return true;
/*      */       } 
/*      */       
/*  285 */       return false;
/*      */     }
/*  287 */     catch (Exception ex) {
/*  288 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/*  291 */       return false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceConstructionBuilding() {
/*      */     try {
/*  298 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_BuildingsConstruction.json");
/*      */       
/*  300 */       Json json = new Json();
/*  301 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  303 */       for (JsonValue jValue : tempArrayData) {
/*  304 */         SaveGameManager.ScenarioData_ProvinceConstructionBuilding tempData = (SaveGameManager.ScenarioData_ProvinceConstructionBuilding)json.readValue(SaveGameManager.ScenarioData_ProvinceConstructionBuilding.class, jValue);
/*      */         
/*  306 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  307 */           for (int i = 0, iSize = tempData.b0.size(); i < iSize; i++) {
/*  308 */             Game.getProvince(tempData.p).addBuildingConstruction_Load(new ProvinceConstructionBuilding(((Integer)tempData.b0.get(i)).intValue(), ((Integer)tempData.b1.get(i)).intValue(), ((Integer)tempData.ct.get(i)).intValue(), ((Integer)tempData.ctL.get(i)).intValue()));
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/*  313 */       tempArrayData.clear();
/*  314 */       tempArrayData = null;
/*  315 */     } catch (Exception ex) {
/*  316 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestDaysLeft() {
/*      */     try {
/*  324 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_InvestEconomy.json");
/*      */       
/*  326 */       Json json = new Json();
/*  327 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  329 */       for (JsonValue jValue : tempArrayData) {
/*  330 */         SaveGameManager.Save_ProvinceInvest tempData = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jValue);
/*      */         
/*  332 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  333 */           for (int i = 0, iSize = tempData.d.size(); i < iSize; i++) {
/*  334 */             Game.getProvince(tempData.p).addInvestInProvince_Load(((Integer)tempData.d.get(i)).intValue(), ((Integer)tempData.n.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/*  339 */       tempArrayData.clear();
/*  340 */       tempArrayData = null;
/*  341 */     } catch (Exception ex) {
/*  342 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestTax() {
/*      */     try {
/*  350 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_InvestTax.json");
/*      */       
/*  352 */       Json json = new Json();
/*  353 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  355 */       for (JsonValue jValue : tempArrayData) {
/*  356 */         SaveGameManager.Save_ProvinceInvest tempData = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jValue);
/*      */         
/*  358 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  359 */           for (int i = 0, iSize = tempData.d.size(); i < iSize; i++) {
/*  360 */             Game.getProvince(tempData.p).addIncreaseTaxEfficiencyInProvince_Load(((Integer)tempData.d.get(i)).intValue(), ((Integer)tempData.n.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/*  365 */       tempArrayData.clear();
/*  366 */       tempArrayData = null;
/*  367 */     } catch (Exception ex) {
/*  368 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestManpower() {
/*      */     try {
/*  376 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_InvestManpower.json");
/*      */       
/*  378 */       Json json = new Json();
/*  379 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  381 */       for (JsonValue jValue : tempArrayData) {
/*  382 */         SaveGameManager.Save_ProvinceInvest tempData = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jValue);
/*      */         
/*  384 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  385 */           for (int i = 0, iSize = tempData.d.size(); i < iSize; i++) {
/*  386 */             Game.getProvince(tempData.p).addIncreaseManpowerInProvince_Load(((Integer)tempData.d.get(i)).intValue(), ((Integer)tempData.n.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/*  391 */       tempArrayData.clear();
/*  392 */       tempArrayData = null;
/*  393 */     } catch (Exception ex) {
/*  394 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestGrowthRate() {
/*      */     try {
/*  402 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_InvestGrowth.json");
/*      */       
/*  404 */       Json json = new Json();
/*  405 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  407 */       for (JsonValue jValue : tempArrayData) {
/*  408 */         SaveGameManager.Save_ProvinceInvest tempData = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jValue);
/*      */         
/*  410 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  411 */           for (int i = 0, iSize = tempData.d.size(); i < iSize; i++) {
/*  412 */             Game.getProvince(tempData.p).addIncreaseGrowthRateInProvince_Load(((Integer)tempData.d.get(i)).intValue(), ((Integer)tempData.n.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/*  417 */       tempArrayData.clear();
/*  418 */       tempArrayData = null;
/*  419 */     } catch (Exception ex) {
/*  420 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceInvestInfrastructure() {
/*      */     try {
/*  428 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_InvestInfrastructure.json");
/*      */       
/*  430 */       Json json = new Json();
/*  431 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  433 */       for (JsonValue jValue : tempArrayData) {
/*  434 */         SaveGameManager.Save_ProvinceInvest tempData = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jValue);
/*      */         
/*  436 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  437 */           for (int i = 0, iSize = tempData.d.size(); i < iSize; i++) {
/*  438 */             Game.getProvince(tempData.p).addDevelopInfrastructure_Load(((Integer)tempData.d.get(i)).intValue(), ((Integer)tempData.n.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/*  443 */       tempArrayData.clear();
/*  444 */       tempArrayData = null;
/*  445 */     } catch (Exception ex) {
/*  446 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceCoreCreation() {
/*      */     try {
/*  454 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_CoreCreation.json");
/*      */       
/*  456 */       Json json = new Json();
/*  457 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  459 */       for (JsonValue jValue : tempArrayData) {
/*  460 */         SaveGameManager.Save_ProvinceInvest_Single tempData = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jValue);
/*      */         
/*  462 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  463 */           Game.getProvince(tempData.p).addCoreCreation_Load(tempData.d, tempData.n);
/*      */         }
/*      */       } 
/*      */       
/*  467 */       tempArrayData.clear();
/*  468 */       tempArrayData = null;
/*  469 */     } catch (Exception ex) {
/*  470 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceReligionConversion() {
/*      */     try {
/*  478 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Conversion.json");
/*      */       
/*  480 */       Json json = new Json();
/*  481 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  483 */       for (JsonValue jValue : tempArrayData) {
/*  484 */         SaveGameManager.Save_ProvinceInvest_Single tempData = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jValue);
/*      */         
/*  486 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  487 */           Game.getProvince(tempData.p).addReligionConversion_Load(tempData.d, tempData.n);
/*      */         }
/*      */       } 
/*      */       
/*  491 */       tempArrayData.clear();
/*  492 */       tempArrayData = null;
/*  493 */     } catch (Exception ex) {
/*  494 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceWonderConstruction() {
/*      */     try {
/*  502 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_WonderConstruction.json");
/*      */       
/*  504 */       Json json = new Json();
/*  505 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  507 */       for (JsonValue jValue : tempArrayData) {
/*  508 */         SaveGameManager.Save_ProvinceInvest_Single tempData = (SaveGameManager.Save_ProvinceInvest_Single)json.readValue(SaveGameManager.Save_ProvinceInvest_Single.class, jValue);
/*      */         
/*  510 */         if (tempData.p >= 0 && tempData.p < Game.getProvincesSize()) {
/*  511 */           Game.getProvince(tempData.p).addWonderConstruction_Load(tempData.d, tempData.n);
/*      */         }
/*      */       } 
/*      */       
/*  515 */       tempArrayData.clear();
/*  516 */       tempArrayData = null;
/*  517 */     } catch (Exception ex) {
/*  518 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsNukesProduction() {
/*      */     try {
/*  526 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "NukesProduction.json");
/*      */       
/*  528 */       Json json = new Json();
/*  529 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  531 */       for (JsonValue jValue : tempArrayData) {
/*  532 */         SaveGameManager.Save_ProvinceInvest tempData = (SaveGameManager.Save_ProvinceInvest)json.readValue(SaveGameManager.Save_ProvinceInvest.class, jValue);
/*      */         
/*  534 */         if (tempData.p > 0 && tempData.p < Game.getCivsSize()) {
/*  535 */           for (int i = 0, iSize = tempData.d.size(); i < iSize; i++) {
/*  536 */             Game.getCiv(tempData.p).addNukeProduction_Load(((Integer)tempData.d.get(i)).intValue(), ((Integer)tempData.n.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/*  541 */       tempArrayData.clear();
/*  542 */       tempArrayData = null;
/*  543 */     } catch (Exception ex) {
/*  544 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_Civs() {
/*  552 */     Game.lCivs.add(Game.getNeutralCivilization());
/*  553 */     ((Civilization)Game.lCivs.get(0)).iCivID = 0;
/*      */     
/*      */     try {
/*  556 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Civs.json");
/*      */       
/*  558 */       Json json = new Json();
/*  559 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  561 */       int tCivID = 1;
/*      */       
/*  563 */       for (JsonValue jValue : tempArrayData) {
/*  564 */         CivData tempData = (CivData)json.readValue(CivData.class, jValue);
/*      */         
/*  566 */         Game.LoadCivilizationData civData = Game.loadCivilization(tempData.t);
/*      */         
/*  568 */         Game.lCivs.add(new Civilization(tCivID, tempData.t, tempData.p, civData.iR, civData.iG, civData.iB, tempData.c, tempData.r, civData.GroupID, true));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  575 */         tCivID++;
/*  576 */         tempData = null;
/*      */       } 
/*      */       
/*  579 */       tempArrayData.clear();
/*  580 */       tempArrayData = null;
/*  581 */     } catch (Exception ex) {
/*  582 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  585 */     Game.iCivsSize = Game.lCivs.size();
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs2() {
/*      */     try {
/*  590 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Civs2.json");
/*      */       
/*  592 */       Json json = new Json();
/*  593 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  595 */       int tCivID = 1;
/*      */       
/*  597 */       for (JsonValue jValue : tempArrayData) {
/*  598 */         CivData2 tempData = (CivData2)json.readValue(CivData2.class, jValue);
/*      */         
/*  600 */         tempData.update(tCivID);
/*      */         
/*  602 */         tCivID++;
/*  603 */         tempData = null;
/*      */       } 
/*      */       
/*  606 */       tempArrayData.clear();
/*  607 */       tempArrayData = null;
/*  608 */     } catch (Exception ex) {
/*  609 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs3() {
/*      */     try {
/*  615 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Civs3.json");
/*      */       
/*  617 */       Json json = new Json();
/*  618 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  620 */       int tCivID = 1;
/*      */       
/*  622 */       for (JsonValue jValue : tempArrayData) {
/*  623 */         CivData3 tempData = (CivData3)json.readValue(CivData3.class, jValue);
/*      */         
/*  625 */         (Game.getCiv(tCivID)).civData3 = tempData;
/*      */         
/*  627 */         tCivID++;
/*  628 */         tempData = null;
/*      */       } 
/*      */       
/*  631 */       tempArrayData.clear();
/*  632 */       tempArrayData = null;
/*  633 */     } catch (Exception ex) {
/*  634 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Civs4() {
/*      */     try {
/*  640 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Civs4.json");
/*      */       
/*  642 */       Json json = new Json();
/*  643 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  645 */       int tCivID = 1;
/*      */       
/*  647 */       for (JsonValue jValue : tempArrayData) {
/*  648 */         CivData4 tempData = (CivData4)json.readValue(CivData4.class, jValue);
/*      */         
/*  650 */         (Game.getCiv(tCivID)).civData4 = tempData;
/*      */         
/*  652 */         tCivID++;
/*  653 */         tempData = null;
/*      */       } 
/*      */       
/*  656 */       tempArrayData.clear();
/*  657 */       tempArrayData = null;
/*  658 */     } catch (Exception ex) {
/*  659 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsUnlockedTechnologies() {
/*      */     try {
/*  667 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "UnlockedTechnologies.json");
/*      */       
/*  669 */       Json json = new Json();
/*  670 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  672 */       int tCivID = 1;
/*      */       
/*  674 */       for (JsonValue jValue : tempArrayData) {
/*  675 */         SaveGameManager.Save_Civ_UnlockedTechnologies tempData = (SaveGameManager.Save_Civ_UnlockedTechnologies)json.readValue(SaveGameManager.Save_Civ_UnlockedTechnologies.class, jValue);
/*      */         
/*      */         int i;
/*  678 */         for (i = 0; i < tempData.a; i++) {
/*  679 */           Game.getCiv(tCivID).setTechnologyResearched(i, true);
/*      */         }
/*      */         
/*      */         int iSize;
/*  683 */         for (i = 0, iSize = tempData.u.size(); i < iSize; i++) {
/*  684 */           Game.getCiv(tCivID).setTechnologyResearched(((Integer)tempData.u.get(i)).intValue(), true);
/*      */         }
/*      */         
/*  687 */         tCivID++;
/*  688 */         tempData = null;
/*      */       } 
/*      */       
/*  691 */       tempArrayData.clear();
/*  692 */       tempArrayData = null;
/*  693 */     } catch (Exception ex) {
/*  694 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsResearchProgress() {
/*      */     try {
/*  702 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "ResearchProgress.json");
/*      */       
/*  704 */       Json json = new Json();
/*  705 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  707 */       int tCivID = 1;
/*      */       
/*  709 */       for (JsonValue jValue : tempArrayData) {
/*  710 */         SaveGameManager.Save_Civ_ResearchProgress tempData = (SaveGameManager.Save_Civ_ResearchProgress)json.readValue(SaveGameManager.Save_Civ_ResearchProgress.class, jValue);
/*      */         
/*  712 */         for (int i = 0; i < tempData.t.size(); i++) {
/*  713 */           (Game.getCiv(tCivID)).lResearching.add(new TechnologyResearch(((Integer)tempData.t.get(i)).intValue(), ((Integer)tempData.p.get(i)).intValue() / 1000.0F));
/*      */         }
/*      */         
/*  716 */         tCivID++;
/*  717 */         tempData = null;
/*      */       } 
/*      */       
/*  720 */       tempArrayData.clear();
/*  721 */       tempArrayData = null;
/*  722 */     } catch (Exception ex) {
/*  723 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLaws() {
/*      */     try {
/*  731 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Laws.json");
/*      */       
/*  733 */       Json json = new Json();
/*  734 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  736 */       int tCivID = 1;
/*      */       
/*  738 */       for (JsonValue jValue : tempArrayData) {
/*  739 */         SaveGameManager.Save_Civ_Laws tempData = (SaveGameManager.Save_Civ_Laws)json.readValue(SaveGameManager.Save_Civ_Laws.class, jValue);
/*      */         
/*  741 */         for (int i = 0, iSize = tempData.l.size(); i < iSize; i++) {
/*  742 */           (Game.getCiv(tCivID)).laws.set(i, tempData.l.get(i));
/*      */           
/*  744 */           LawsManager.updateCivBonuses(i, ((Integer)tempData.l.get(i)).intValue(), tCivID, 1.0F);
/*      */         } 
/*      */         
/*  747 */         tCivID++;
/*  748 */         tempData = null;
/*      */       } 
/*      */       
/*  751 */       tempArrayData.clear();
/*  752 */       tempArrayData = null;
/*  753 */     } catch (Exception ex) {
/*  754 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsRecruitArmyCreate() {
/*      */     try {
/*  762 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "RecruitArmyCreate.json");
/*      */       
/*  764 */       Json json = new Json();
/*  765 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  767 */       for (JsonValue jValue : tempArrayData) {
/*  768 */         SaveGameManager.Save_Civ_RecruitArmyCreate tempData = (SaveGameManager.Save_Civ_RecruitArmyCreate)json.readValue(SaveGameManager.Save_Civ_RecruitArmyCreate.class, jValue);
/*      */         
/*  770 */         for (int i = 0, iSize = tempData.k.size(); i < iSize; i++) {
/*  771 */           (Game.getCiv(tempData.c)).lCreateNewArmy.put(tempData.k.get(i), tempData.p.get(i));
/*      */         }
/*      */         
/*  774 */         tempData = null;
/*      */       } 
/*      */       
/*  777 */       tempArrayData.clear();
/*  778 */       tempArrayData = null;
/*  779 */     } catch (Exception ex) {
/*  780 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsRecruitArmy() {
/*      */     try {
/*  786 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "RecruitArmy.json");
/*      */       
/*  788 */       Json json = new Json();
/*  789 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  791 */       for (JsonValue jValue : tempArrayData) {
/*  792 */         SaveGameManager.Save_Civ_RecruitArmy tempData = (SaveGameManager.Save_Civ_RecruitArmy)json.readValue(SaveGameManager.Save_Civ_RecruitArmy.class, jValue);
/*      */         
/*  794 */         for (int i = 0, iSize = tempData.a.size(); i < iSize; i++) {
/*  795 */           Game.getCiv(tempData.c).addRecruitArmy_Load(tempData.a.get(i));
/*      */         }
/*      */         
/*  798 */         Game.getCiv(tempData.c).addRecruitArmy_LoadUpdateSize();
/*      */         
/*  800 */         tempData = null;
/*      */       } 
/*      */       
/*  803 */       tempArrayData.clear();
/*  804 */       tempArrayData = null;
/*  805 */     } catch (Exception ex) {
/*  806 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean loadSave_ProvincesArmy_MoreFiles(int id) {
/*      */     try {
/*  814 */       if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Armies_" + id + ".json").exists()) {
/*  815 */         FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Armies_" + id + ".json");
/*      */         
/*  817 */         Json json = new Json();
/*  818 */         ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */         
/*  820 */         for (JsonValue jValue : tempArrayData) {
/*  821 */           SaveGameManager.Save_Provinces_ArmyDivision tempData = (SaveGameManager.Save_Provinces_ArmyDivision)json.readValue(SaveGameManager.Save_Provinces_ArmyDivision.class, jValue);
/*      */           
/*  823 */           Game.getProvince(tempData.p).addArmy_Load(new ArmyDivision(tempData));
/*      */           
/*  825 */           tempData = null;
/*      */         } 
/*      */         
/*  828 */         tempArrayData.clear();
/*  829 */         tempArrayData = null;
/*      */         
/*  831 */         return true;
/*      */       } 
/*      */       
/*  834 */       return false;
/*      */     }
/*  836 */     catch (Exception ex) {
/*  837 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/*  840 */       return false;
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
/*  891 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Plagues.json");
/*      */       
/*  893 */       Json json = new Json();
/*  894 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  896 */       PlagueManager.activePlagues.clear();
/*      */       
/*  898 */       for (JsonValue jValue : tempArrayData) {
/*  899 */         Plague tempData = (Plague)json.readValue(Plague.class, jValue);
/*      */         
/*  901 */         PlagueManager.activePlagues.add(tempData);
/*      */         
/*  903 */         tempData = null;
/*      */       } 
/*      */       
/*  906 */       tempArrayData.clear();
/*  907 */       tempArrayData = null;
/*  908 */     } catch (Exception ex) {
/*  909 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvincesPlagues() {
/*      */     try {
/*  917 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Plagues.json");
/*      */       
/*  919 */       Json json = new Json();
/*  920 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  922 */       for (JsonValue jValue : tempArrayData) {
/*  923 */         SaveGameManager.Save_Province_Plague tempData = (SaveGameManager.Save_Province_Plague)json.readValue(SaveGameManager.Save_Province_Plague.class, jValue);
/*      */         
/*  925 */         (Game.getProvince(tempData.p)).provincePlague = tempData.l;
/*      */         
/*  927 */         tempData = null;
/*      */       } 
/*      */       
/*  930 */       tempArrayData.clear();
/*  931 */       tempArrayData = null;
/*  932 */     } catch (Exception ex) {
/*  933 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsUnlockedAdvantages() {
/*      */     try {
/*  941 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Advantages.json");
/*      */       
/*  943 */       Json json = new Json();
/*  944 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  946 */       int tCivID = 1;
/*      */       
/*  948 */       for (JsonValue jValue : tempArrayData) {
/*  949 */         SaveGameManager.Save_Civ_UnlockedAdvantages tempData = (SaveGameManager.Save_Civ_UnlockedAdvantages)json.readValue(SaveGameManager.Save_Civ_UnlockedAdvantages.class, jValue);
/*      */         
/*  951 */         for (int i = 0, iSize = tempData.a.size(); i < iSize; i++) {
/*  952 */           (Game.getCiv(tCivID)).lAdvantages.add(new CivilizationLegacy(((Integer)tempData.a.get(i)).intValue(), ((Integer)tempData.l.get(i)).intValue()));
/*      */           
/*      */           try {
/*  955 */             for (int a = ((Integer)tempData.l.get(i)).intValue(); a >= 0; a--) {
/*  956 */               AdvantagesManager.updateCivBonuses(((Integer)tempData.a.get(i)).intValue(), a, tCivID, true);
/*      */             }
/*  958 */           } catch (Exception ex) {
/*  959 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */         
/*  963 */         (Game.getCiv(tCivID)).iAdvantagesSize = (Game.getCiv(tCivID)).lAdvantages.size();
/*      */         
/*  965 */         tCivID++;
/*  966 */         tempData = null;
/*      */       } 
/*      */       
/*  969 */       tempArrayData.clear();
/*  970 */       tempArrayData = null;
/*  971 */     } catch (Exception ex) {
/*  972 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsRulers() {
/*      */     try {
/*  981 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Rulers.json");
/*      */       
/*  983 */       Json json = new Json();
/*  984 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/*  986 */       int tCivID = 1;
/*      */       
/*  988 */       for (JsonValue jValue : tempArrayData) {
/*  989 */         SaveGameManager.Save_Civ_Ruler tempData = (SaveGameManager.Save_Civ_Ruler)json.readValue(SaveGameManager.Save_Civ_Ruler.class, jValue);
/*      */         
/*  991 */         (Game.getCiv(tCivID)).ruler = new Ruler(tempData);
/*      */         
/*  993 */         tCivID++;
/*  994 */         tempData = null;
/*      */       } 
/*      */       
/*  997 */       tempArrayData.clear();
/*  998 */       tempArrayData = null;
/*  999 */     } catch (Exception ex) {
/* 1000 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsRulers_Bonuses() {
/*      */     try {
/* 1006 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "RulersBonuses.json");
/*      */       
/* 1008 */       Json json = new Json();
/* 1009 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1011 */       int tCivID = 1;
/*      */       
/* 1013 */       for (JsonValue jValue : tempArrayData) {
/* 1014 */         CivilizationBonuses tempData = (CivilizationBonuses)json.readValue(CivilizationBonuses.class, jValue);
/*      */         
/* 1016 */         if ((Game.getCiv(tCivID)).ruler != null) {
/* 1017 */           (Game.getCiv(tCivID)).ruler.initRulerBonuses_Load(tCivID, tempData);
/*      */         }
/*      */         
/* 1020 */         tCivID++;
/* 1021 */         tempData = null;
/*      */       } 
/*      */       
/* 1024 */       tempArrayData.clear();
/* 1025 */       tempArrayData = null;
/* 1026 */     } catch (Exception ex) {
/* 1027 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsAdmBonuses() {
/*      */     try {
/* 1035 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AdvisorAdministrationBonuses.json");
/*      */       
/* 1037 */       Json json = new Json();
/* 1038 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1040 */       int tCivID = 1;
/*      */       
/* 1042 */       for (JsonValue jValue : tempArrayData) {
/* 1043 */         Advisor tempData = (Advisor)json.readValue(Advisor.class, jValue);
/*      */         
/* 1045 */         if (tempData != null) {
/* 1046 */           (Game.getCiv(tCivID)).advisorAdministration = tempData;
/*      */         }
/*      */         
/* 1049 */         tCivID++;
/* 1050 */         tempData = null;
/*      */       } 
/*      */       
/* 1053 */       tempArrayData.clear();
/* 1054 */       tempArrayData = null;
/* 1055 */     } catch (Exception ex) {
/* 1056 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsAdm() {
/*      */     try {
/* 1063 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AdvisorAdministration.json");
/*      */       
/* 1065 */       Json json = new Json();
/* 1066 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1068 */       int tCivID = 1;
/*      */       
/* 1070 */       for (JsonValue jValue : tempArrayData) {
/* 1071 */         SaveGameManager.Save_Civ_Advisor tempData = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jValue);
/*      */         
/* 1073 */         if (tempData != null) {
/* 1074 */           (Game.getCiv(tCivID)).advisorAdministration.sName = tempData.n;
/*      */           
/* 1076 */           (Game.getCiv(tCivID)).advisorAdministration.iYearOfBirth = tempData.y;
/* 1077 */           (Game.getCiv(tCivID)).advisorAdministration.iMonthOfBirth = tempData.m;
/* 1078 */           (Game.getCiv(tCivID)).advisorAdministration.iDayOfBirth = tempData.d;
/*      */           
/* 1080 */           (Game.getCiv(tCivID)).advisorAdministration.sIMG = tempData.g;
/* 1081 */           (Game.getCiv(tCivID)).advisorAdministration.imageID = tempData.e;
/*      */           
/* 1083 */           (Game.getCiv(tCivID)).advisorAdministration.iLevel = tempData.l;
/*      */           
/*      */           try {
/* 1086 */             AdvisorManager.updateCivBonuses((Game.getCiv(tCivID)).advisorAdministration, tCivID, 1);
/* 1087 */           } catch (Exception ex) {
/* 1088 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */         
/* 1092 */         tCivID++;
/* 1093 */         tempData = null;
/*      */       } 
/*      */       
/* 1096 */       tempArrayData.clear();
/* 1097 */       tempArrayData = null;
/* 1098 */     } catch (Exception ex) {
/* 1099 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsEconomyBonuses() {
/*      */     try {
/* 1107 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AdvisorEconomyBonuses.json");
/*      */       
/* 1109 */       Json json = new Json();
/* 1110 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1112 */       int tCivID = 1;
/*      */       
/* 1114 */       for (JsonValue jValue : tempArrayData) {
/* 1115 */         Advisor tempData = (Advisor)json.readValue(Advisor.class, jValue);
/*      */         
/* 1117 */         if (tempData != null) {
/* 1118 */           (Game.getCiv(tCivID)).advisorEconomy = tempData;
/*      */         }
/*      */         
/* 1121 */         tCivID++;
/* 1122 */         tempData = null;
/*      */       } 
/*      */       
/* 1125 */       tempArrayData.clear();
/* 1126 */       tempArrayData = null;
/* 1127 */     } catch (Exception ex) {
/* 1128 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsEconomy() {
/*      */     try {
/* 1135 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AdvisorEconomy.json");
/*      */       
/* 1137 */       Json json = new Json();
/* 1138 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1140 */       int tCivID = 1;
/*      */       
/* 1142 */       for (JsonValue jValue : tempArrayData) {
/* 1143 */         SaveGameManager.Save_Civ_Advisor tempData = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jValue);
/*      */         
/* 1145 */         if (tempData != null) {
/* 1146 */           (Game.getCiv(tCivID)).advisorEconomy.sName = tempData.n;
/*      */           
/* 1148 */           (Game.getCiv(tCivID)).advisorEconomy.iYearOfBirth = tempData.y;
/* 1149 */           (Game.getCiv(tCivID)).advisorEconomy.iMonthOfBirth = tempData.m;
/* 1150 */           (Game.getCiv(tCivID)).advisorEconomy.iDayOfBirth = tempData.d;
/*      */           
/* 1152 */           (Game.getCiv(tCivID)).advisorEconomy.sIMG = tempData.g;
/* 1153 */           (Game.getCiv(tCivID)).advisorEconomy.imageID = tempData.e;
/*      */           
/* 1155 */           (Game.getCiv(tCivID)).advisorEconomy.iLevel = tempData.l;
/*      */           
/*      */           try {
/* 1158 */             AdvisorManager.updateCivBonuses((Game.getCiv(tCivID)).advisorEconomy, tCivID, 1);
/* 1159 */           } catch (Exception ex) {
/* 1160 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */         
/* 1164 */         tCivID++;
/* 1165 */         tempData = null;
/*      */       } 
/*      */       
/* 1168 */       tempArrayData.clear();
/* 1169 */       tempArrayData = null;
/* 1170 */     } catch (Exception ex) {
/* 1171 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsInnovationBonuses() {
/*      */     try {
/* 1179 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AdvisorInnovationBonuses.json");
/*      */       
/* 1181 */       Json json = new Json();
/* 1182 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1184 */       int tCivID = 1;
/*      */       
/* 1186 */       for (JsonValue jValue : tempArrayData) {
/* 1187 */         Advisor tempData = (Advisor)json.readValue(Advisor.class, jValue);
/*      */         
/* 1189 */         if (tempData != null) {
/* 1190 */           (Game.getCiv(tCivID)).advisorTechnology = tempData;
/*      */         }
/*      */         
/* 1193 */         tCivID++;
/* 1194 */         tempData = null;
/*      */       } 
/*      */       
/* 1197 */       tempArrayData.clear();
/* 1198 */       tempArrayData = null;
/* 1199 */     } catch (Exception ex) {
/* 1200 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsInnovation() {
/*      */     try {
/* 1207 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AdvisorInnovation.json");
/*      */       
/* 1209 */       Json json = new Json();
/* 1210 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1212 */       int tCivID = 1;
/*      */       
/* 1214 */       for (JsonValue jValue : tempArrayData) {
/* 1215 */         SaveGameManager.Save_Civ_Advisor tempData = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jValue);
/*      */         
/* 1217 */         if (tempData != null) {
/* 1218 */           (Game.getCiv(tCivID)).advisorTechnology.sName = tempData.n;
/*      */           
/* 1220 */           (Game.getCiv(tCivID)).advisorTechnology.iYearOfBirth = tempData.y;
/* 1221 */           (Game.getCiv(tCivID)).advisorTechnology.iMonthOfBirth = tempData.m;
/* 1222 */           (Game.getCiv(tCivID)).advisorTechnology.iDayOfBirth = tempData.d;
/*      */           
/* 1224 */           (Game.getCiv(tCivID)).advisorTechnology.sIMG = tempData.g;
/* 1225 */           (Game.getCiv(tCivID)).advisorTechnology.imageID = tempData.e;
/*      */           
/* 1227 */           (Game.getCiv(tCivID)).advisorTechnology.iLevel = tempData.l;
/*      */           
/*      */           try {
/* 1230 */             AdvisorManager.updateCivBonuses((Game.getCiv(tCivID)).advisorTechnology, tCivID, 1);
/* 1231 */           } catch (Exception ex) {
/* 1232 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */         
/* 1236 */         tCivID++;
/* 1237 */         tempData = null;
/*      */       } 
/*      */       
/* 1240 */       tempArrayData.clear();
/* 1241 */       tempArrayData = null;
/* 1242 */     } catch (Exception ex) {
/* 1243 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsMilitaryBonuses() {
/*      */     try {
/* 1251 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AdvisorMilitaryBonuses.json");
/*      */       
/* 1253 */       Json json = new Json();
/* 1254 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1256 */       int tCivID = 1;
/*      */       
/* 1258 */       for (JsonValue jValue : tempArrayData) {
/* 1259 */         Advisor tempData = (Advisor)json.readValue(Advisor.class, jValue);
/*      */         
/* 1261 */         if (tempData != null) {
/* 1262 */           (Game.getCiv(tCivID)).advisorMilitary = tempData;
/*      */         }
/*      */         
/* 1265 */         tCivID++;
/* 1266 */         tempData = null;
/*      */       } 
/*      */       
/* 1269 */       tempArrayData.clear();
/* 1270 */       tempArrayData = null;
/* 1271 */     } catch (Exception ex) {
/* 1272 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsAdvisorsMilitary() {
/*      */     try {
/* 1279 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AdvisorMilitary.json");
/*      */       
/* 1281 */       Json json = new Json();
/* 1282 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1284 */       int tCivID = 1;
/*      */       
/* 1286 */       for (JsonValue jValue : tempArrayData) {
/* 1287 */         SaveGameManager.Save_Civ_Advisor tempData = (SaveGameManager.Save_Civ_Advisor)json.readValue(SaveGameManager.Save_Civ_Advisor.class, jValue);
/*      */         
/* 1289 */         if (tempData != null) {
/* 1290 */           (Game.getCiv(tCivID)).advisorMilitary.sName = tempData.n;
/*      */           
/* 1292 */           (Game.getCiv(tCivID)).advisorMilitary.iYearOfBirth = tempData.y;
/* 1293 */           (Game.getCiv(tCivID)).advisorMilitary.iMonthOfBirth = tempData.m;
/* 1294 */           (Game.getCiv(tCivID)).advisorMilitary.iDayOfBirth = tempData.d;
/*      */           
/* 1296 */           (Game.getCiv(tCivID)).advisorMilitary.sIMG = tempData.g;
/* 1297 */           (Game.getCiv(tCivID)).advisorMilitary.imageID = tempData.e;
/*      */           
/* 1299 */           (Game.getCiv(tCivID)).advisorMilitary.iLevel = tempData.l;
/*      */           
/*      */           try {
/* 1302 */             AdvisorManager.updateCivBonuses((Game.getCiv(tCivID)).advisorMilitary, tCivID, 1);
/* 1303 */           } catch (Exception ex) {
/* 1304 */             CFG.exceptionStack(ex);
/*      */           } 
/*      */         } 
/*      */         
/* 1308 */         tCivID++;
/* 1309 */         tempData = null;
/*      */       } 
/*      */       
/* 1312 */       tempArrayData.clear();
/* 1313 */       tempArrayData = null;
/* 1314 */     } catch (Exception ex) {
/* 1315 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsGeneralsNotAssigned() {
/*      */     try {
/* 1323 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "GeneralsNotAssigned.json");
/*      */       
/* 1325 */       Json json = new Json();
/* 1326 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1328 */       for (JsonValue jValue : tempArrayData) {
/* 1329 */         ArmyGeneral tempData = (ArmyGeneral)json.readValue(ArmyGeneral.class, jValue);
/*      */         
/* 1331 */         if (tempData != null) {
/* 1332 */           Game.getCiv(tempData.c).addGeneral(tempData);
/*      */         }
/*      */         
/* 1335 */         tempData = null;
/*      */       } 
/*      */       
/* 1338 */       tempArrayData.clear();
/* 1339 */       tempArrayData = null;
/* 1340 */     } catch (Exception ex) {
/* 1341 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsEventsData() {
/*      */     try {
/* 1349 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "EventsData.json");
/*      */       
/* 1351 */       Json json = new Json();
/* 1352 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1354 */       int tCivID = 1;
/*      */       
/* 1356 */       for (JsonValue jValue : tempArrayData) {
/* 1357 */         CivilizationEventsData tempData = (CivilizationEventsData)json.readValue(CivilizationEventsData.class, jValue);
/*      */         
/* 1359 */         (Game.getCiv(tCivID)).eventsData = tempData;
/*      */         
/* 1361 */         tCivID++;
/* 1362 */         tempData = null;
/*      */       } 
/*      */       
/* 1365 */       tempArrayData.clear();
/* 1366 */       tempArrayData = null;
/* 1367 */     } catch (Exception ex) {
/* 1368 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsEventsData2() {
/*      */     try {
/* 1374 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "EventsData2.json");
/*      */       
/* 1376 */       Json json = new Json();
/* 1377 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1379 */       int tCivID = 1;
/*      */       
/* 1381 */       for (JsonValue jValue : tempArrayData) {
/* 1382 */         CivilizationEventsData2 tempData = (CivilizationEventsData2)json.readValue(CivilizationEventsData2.class, jValue);
/*      */         
/* 1384 */         (Game.getCiv(tCivID)).eventsData2 = tempData;
/*      */         
/* 1386 */         tCivID++;
/* 1387 */         tempData = null;
/*      */       } 
/*      */       
/* 1390 */       tempArrayData.clear();
/* 1391 */       tempArrayData = null;
/* 1392 */     } catch (Exception ex) {
/* 1393 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsEventsData3() {
/*      */     try {
/* 1399 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "EventsData3.json");
/*      */       
/* 1401 */       Json json = new Json();
/* 1402 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1404 */       int tCivID = 1;
/*      */       
/* 1406 */       for (JsonValue jValue : tempArrayData) {
/* 1407 */         CivilizationEventsData3 tempData = (CivilizationEventsData3)json.readValue(CivilizationEventsData3.class, jValue);
/*      */         
/* 1409 */         (Game.getCiv(tCivID)).eventsData3 = tempData;
/*      */         
/* 1411 */         tCivID++;
/* 1412 */         tempData = null;
/*      */       } 
/*      */       
/* 1415 */       tempArrayData.clear();
/* 1416 */       tempArrayData = null;
/* 1417 */     } catch (Exception ex) {
/* 1418 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsTemporaryBonuses() {
/*      */     try {
/* 1426 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "BonusesTemp.json");
/*      */       
/* 1428 */       Json json = new Json();
/* 1429 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1431 */       int tCivID = 1;
/*      */       
/* 1433 */       for (JsonValue jValue : tempArrayData) {
/* 1434 */         SaveGameManager.Save_Civ_TemporaryBonuses tempData = (SaveGameManager.Save_Civ_TemporaryBonuses)json.readValue(SaveGameManager.Save_Civ_TemporaryBonuses.class, jValue);
/*      */         
/* 1436 */         if (tempData != null) {
/* 1437 */           for (int i = 0; i < tempData.b.size(); i++) {
/* 1438 */             Game.getCiv(tCivID).addCivilizationBonus_Temporary(tempData.b.get(i));
/*      */           }
/*      */         }
/*      */         
/* 1442 */         tCivID++;
/* 1443 */         tempData = null;
/*      */       } 
/*      */       
/* 1446 */       tempArrayData.clear();
/* 1447 */       tempArrayData = null;
/* 1448 */     } catch (Exception ex) {
/* 1449 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsEventsVariables() {
/*      */     try {
/* 1457 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "EventsVariables.json");
/*      */       
/* 1459 */       Json json = new Json();
/* 1460 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1462 */       int tCivID = 1;
/*      */       
/* 1464 */       for (JsonValue jValue : tempArrayData) {
/* 1465 */         CivilizationEventsData_Variables tempData = (CivilizationEventsData_Variables)json.readValue(CivilizationEventsData_Variables.class, jValue);
/*      */         
/* 1467 */         if (tempData != null) {
/* 1468 */           (Game.getCiv(tCivID)).eventsDataVariables = tempData;
/*      */         }
/*      */         
/* 1471 */         tCivID++;
/* 1472 */         tempData = null;
/*      */       } 
/*      */       
/* 1475 */       tempArrayData.clear();
/* 1476 */       tempArrayData = null;
/* 1477 */     } catch (Exception ex) {
/* 1478 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_CivsEventsVariables2() {
/*      */     try {
/* 1484 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "EventsVariables2.json");
/*      */       
/* 1486 */       Json json = new Json();
/* 1487 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1489 */       int tCivID = (int)Math.floor((Game.getCivsSize() / 2.0F));
/*      */       
/* 1491 */       for (JsonValue jValue : tempArrayData) {
/* 1492 */         CivilizationEventsData_Variables tempData = (CivilizationEventsData_Variables)json.readValue(CivilizationEventsData_Variables.class, jValue);
/*      */         
/* 1494 */         if (tempData != null) {
/* 1495 */           (Game.getCiv(tCivID)).eventsDataVariables = tempData;
/*      */         }
/*      */         
/* 1498 */         tCivID++;
/* 1499 */         tempData = null;
/*      */       } 
/*      */       
/* 1502 */       tempArrayData.clear();
/* 1503 */       tempArrayData = null;
/* 1504 */     } catch (Exception ex) {
/* 1505 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsGoldenAges() {
/*      */     try {
/* 1513 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "GoldenAge.json");
/*      */       
/* 1515 */       Json json = new Json();
/* 1516 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1518 */       int tCivID = 1;
/*      */       
/* 1520 */       for (JsonValue jValue : tempArrayData) {
/* 1521 */         CivilizationGoldenAge tempData = (CivilizationGoldenAge)json.readValue(CivilizationGoldenAge.class, jValue);
/*      */         
/* 1523 */         if (tempData != null) {
/* 1524 */           (Game.getCiv(tCivID)).goldenAge = tempData;
/*      */         }
/*      */         
/* 1527 */         tCivID++;
/* 1528 */         tempData = null;
/*      */       } 
/*      */       
/* 1531 */       tempArrayData.clear();
/* 1532 */       tempArrayData = null;
/* 1533 */     } catch (Exception ex) {
/* 1534 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLoans() {
/*      */     try {
/* 1542 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Loans.json");
/*      */       
/* 1544 */       Json json = new Json();
/* 1545 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1547 */       for (JsonValue jValue : tempArrayData) {
/* 1548 */         SaveGameManager.Save_Civ_Loan tempData = (SaveGameManager.Save_Civ_Loan)json.readValue(SaveGameManager.Save_Civ_Loan.class, jValue);
/*      */         
/* 1550 */         Game.getCiv(tempData.c).addLoan_Load(new Loan(tempData));
/* 1551 */         tempData = null;
/*      */       } 
/*      */       
/* 1554 */       tempArrayData.clear();
/* 1555 */       tempArrayData = null;
/* 1556 */     } catch (Exception ex) {
/* 1557 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsLegacies() {
/*      */     try {
/* 1565 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Legacies.json");
/*      */       
/* 1567 */       Json json = new Json();
/* 1568 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1570 */       int tCivID = 1;
/*      */       
/* 1572 */       for (JsonValue jValue : tempArrayData) {
/* 1573 */         SaveGameManager.Save_Civ_Legacies tempData = (SaveGameManager.Save_Civ_Legacies)json.readValue(SaveGameManager.Save_Civ_Legacies.class, jValue);
/*      */         
/* 1575 */         if (tempData.b.size() > 0) {
/* 1576 */           for (int i = 0; i < tempData.b.size(); i++) {
/* 1577 */             Game.getCiv(tCivID).addLegacy_Load(((CivilizationLegacy)tempData.b.get(i)).id, ((CivilizationLegacy)tempData.b.get(i)).lvl);
/*      */           }
/*      */         }
/*      */         
/* 1581 */         tCivID++;
/* 1582 */         tempData = null;
/*      */       } 
/*      */       
/* 1585 */       tempArrayData.clear();
/* 1586 */       tempArrayData = null;
/* 1587 */     } catch (Exception ex) {
/* 1588 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_CivsMoveUnits() {
/*      */     try {
/* 1596 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "MoveUnits.json");
/*      */       
/* 1598 */       Json json = new Json();
/* 1599 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1601 */       for (JsonValue jValue : tempArrayData) {
/* 1602 */         SaveGameManager.Save_Civ_MoveUnits tempData = (SaveGameManager.Save_Civ_MoveUnits)json.readValue(SaveGameManager.Save_Civ_MoveUnits.class, jValue);
/*      */         
/* 1604 */         ArmyDivision armyDivision = Game.getProvince(tempData.f).getArmy(tempData.k);
/*      */         
/* 1606 */         if (armyDivision != null && 
/* 1607 */           Game.getCiv(tempData.c).newMove(tempData.f, tempData.t, tempData.k, 0, armyDivision.inRetreat)) {
/* 1608 */           Game.getCiv(tempData.c).updateMoveUnits_Load(tempData, armyDivision.inRetreat, armyDivision.inBattle);
/*      */         }
/*      */ 
/*      */         
/* 1612 */         tempData = null;
/*      */       } 
/*      */       
/* 1615 */       tempArrayData.clear();
/* 1616 */       tempArrayData = null;
/* 1617 */     } catch (Exception ex) {
/* 1618 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_RebelsMoveUnits() {
/*      */     try {
/* 1626 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "RebelsMoveUnits.json");
/*      */       
/* 1628 */       Json json = new Json();
/* 1629 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1631 */       for (JsonValue jValue : tempArrayData) {
/* 1632 */         SaveGameManager.Save_Civ_MoveUnits tempData = (SaveGameManager.Save_Civ_MoveUnits)json.readValue(SaveGameManager.Save_Civ_MoveUnits.class, jValue);
/*      */         
/* 1634 */         ArmyDivision armyDivision = Game.getProvince(tempData.f).getArmy(tempData.k);
/*      */         
/* 1636 */         if (armyDivision != null && 
/* 1637 */           Game.revolutionMoveUnits.newMove(tempData.f, tempData.t, tempData.k, 0, false)) {
/* 1638 */           Game.revolutionMoveUnits.updateMoveUnits_Load(tempData, false, armyDivision.inBattle);
/*      */         }
/*      */ 
/*      */         
/* 1642 */         tempData = null;
/*      */       } 
/*      */       
/* 1645 */       tempArrayData.clear();
/* 1646 */       tempArrayData = null;
/* 1647 */     } catch (Exception ex) {
/* 1648 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_Rebels() {
/*      */     try {
/* 1654 */       Json json = new Json();
/* 1655 */       Game.revolutionManager = (RevolutionManager)json.fromJson(RevolutionManager.class, FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Rebels.json"));
/* 1656 */     } catch (Exception ex) {
/* 1657 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_MapBattles() {
/*      */     try {
/* 1665 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Battles.json");
/*      */       
/* 1667 */       Json json = new Json();
/* 1668 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1670 */       for (JsonValue jValue : tempArrayData) {
/* 1671 */         Battle tempData = (Battle)json.readValue(Battle.class, jValue);
/*      */         
/* 1673 */         tempData.attackingArmy.updateLoaded_Load();
/* 1674 */         tempData.defendingArmy.updateLoaded_Load();
/*      */         
/* 1676 */         Game.battleManager.lBattle.add(tempData);
/*      */         
/* 1678 */         tempData = null;
/*      */       } 
/*      */       
/* 1681 */       tempArrayData.clear();
/* 1682 */       tempArrayData = null;
/* 1683 */     } catch (Exception ex) {
/* 1684 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1687 */     Game.battleManager.iBattleSize = Game.battleManager.lBattle.size();
/*      */   }
/*      */   
/*      */   public static final void loadSave_MapBattles_Update() {
/* 1691 */     for (int i = 0; i < Game.battleManager.iBattleSize; i++) {
/* 1692 */       ((Battle)Game.battleManager.lBattle.get(i)).attackingArmy.updateInBattle_Load(((Battle)Game.battleManager.lBattle.get(i)).provinceID);
/* 1693 */       ((Battle)Game.battleManager.lBattle.get(i)).defendingArmy.updateInBattle_Load(((Battle)Game.battleManager.lBattle.get(i)).provinceID);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSaveRelations() {
/*      */     try {
/* 1702 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Relations.json");
/*      */       
/* 1704 */       Json json = new Json();
/* 1705 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1707 */       for (JsonValue jValue : tempArrayData) {
/* 1708 */         SaveManager.ScenarioData_Relations tempData = (SaveManager.ScenarioData_Relations)json.readValue(SaveManager.ScenarioData_Relations.class, jValue);
/*      */         
/* 1710 */         if (tempData.c > 0 && tempData.c < Game.getCivsSize()) {
/* 1711 */           for (int i = tempData.w.size() - 1; i >= 0; i--) {
/* 1712 */             (Game.getCiv(tempData.c)).diplomacy.setRelation_Load(((Integer)tempData.w.get(i)).intValue(), ((Integer)tempData.r.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1717 */       tempArrayData.clear();
/* 1718 */       tempArrayData = null;
/* 1719 */     } catch (Exception ex) {
/* 1720 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRelations2() {
/*      */     try {
/* 1726 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Relations2.json");
/*      */       
/* 1728 */       Json json = new Json();
/* 1729 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1731 */       for (JsonValue jValue : tempArrayData) {
/* 1732 */         SaveManager.ScenarioData_Relations tempData = (SaveManager.ScenarioData_Relations)json.readValue(SaveManager.ScenarioData_Relations.class, jValue);
/*      */         
/* 1734 */         if (tempData.c > 0 && tempData.c < Game.getCivsSize()) {
/* 1735 */           for (int i = tempData.w.size() - 1; i >= 0; i--) {
/* 1736 */             (Game.getCiv(tempData.c)).diplomacy.setRelation_Load(((Integer)tempData.w.get(i)).intValue(), ((Integer)tempData.r.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1741 */       tempArrayData.clear();
/* 1742 */       tempArrayData = null;
/* 1743 */     } catch (Exception ex) {
/* 1744 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSaveAlliances() {
/*      */     try {
/* 1752 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Alliances.json");
/*      */       
/* 1754 */       Json json = new Json();
/* 1755 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1757 */       for (JsonValue jValue : tempArrayData) {
/* 1758 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1760 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1761 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 1762 */             (Game.getCiv(tempData.pid)).diplomacy.addAlliance(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 1763 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addAlliance(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1768 */       tempArrayData.clear();
/* 1769 */       tempArrayData = null;
/* 1770 */     } catch (Exception ex) {
/* 1771 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRivals() {
/*      */     try {
/* 1777 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Rivals.json");
/*      */       
/* 1779 */       Json json = new Json();
/* 1780 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1782 */       for (JsonValue jValue : tempArrayData) {
/* 1783 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1785 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1786 */           for (int i = 0, iSize = tempData.w0.size(); i < iSize; i++) {
/* 1787 */             (Game.getCiv(tempData.pid)).diplomacy.addRival_load(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1792 */       tempArrayData.clear();
/* 1793 */       tempArrayData = null;
/* 1794 */     } catch (Exception ex) {
/* 1795 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveRelationsImprove() {
/*      */     try {
/* 1801 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "RelationsImprove.json");
/*      */       
/* 1803 */       Json json = new Json();
/* 1804 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1806 */       for (JsonValue jValue : tempArrayData) {
/* 1807 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1809 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1810 */           for (int i = 0, iSize = tempData.w0.size(); i < iSize; i++) {
/* 1811 */             (Game.getCiv(tempData.pid)).diplomacy.addImproveRelations_Load(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/*      */           }
/*      */           
/* 1814 */           (Game.getCiv(tempData.pid)).diplomacy.iImprovingRelationsSize = (Game.getCiv(tempData.pid)).diplomacy.improvingRelations.size();
/*      */         } 
/*      */       } 
/*      */       
/* 1818 */       tempArrayData.clear();
/* 1819 */       tempArrayData = null;
/* 1820 */     } catch (Exception ex) {
/* 1821 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSaveRelationsDamage() {
/*      */     try {
/* 1828 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "RelationsDamage.json");
/*      */       
/* 1830 */       Json json = new Json();
/* 1831 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1833 */       for (JsonValue jValue : tempArrayData) {
/* 1834 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1836 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1837 */           for (int i = 0, iSize = tempData.w0.size(); i < iSize; i++) {
/* 1838 */             (Game.getCiv(tempData.pid)).diplomacy.addDamageRelations_Load(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/*      */           }
/*      */           
/* 1841 */           (Game.getCiv(tempData.pid)).diplomacy.iDamagingRelationsSize = (Game.getCiv(tempData.pid)).diplomacy.damagingRelations.size();
/*      */         } 
/*      */       } 
/*      */       
/* 1845 */       tempArrayData.clear();
/* 1846 */       tempArrayData = null;
/* 1847 */     } catch (Exception ex) {
/* 1848 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveDefensive() {
/*      */     try {
/* 1854 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Defensive.json");
/*      */       
/* 1856 */       Json json = new Json();
/* 1857 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1859 */       for (JsonValue jValue : tempArrayData) {
/* 1860 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1862 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1863 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 1864 */             (Game.getCiv(tempData.pid)).diplomacy.addDefensivePact(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 1865 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addDefensivePact(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1870 */       tempArrayData.clear();
/* 1871 */       tempArrayData = null;
/* 1872 */     } catch (Exception ex) {
/* 1873 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveTruce() {
/*      */     try {
/* 1879 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Trcues.json");
/*      */       
/* 1881 */       Json json = new Json();
/* 1882 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1884 */       for (JsonValue jValue : tempArrayData) {
/* 1885 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1887 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1888 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 1889 */             (Game.getCiv(tempData.pid)).diplomacy.addTruce(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 1890 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addTruce(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1895 */       tempArrayData.clear();
/* 1896 */       tempArrayData = null;
/* 1897 */     } catch (Exception ex) {
/* 1898 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveNonAggression() {
/*      */     try {
/* 1904 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "NonAggression.json");
/*      */       
/* 1906 */       Json json = new Json();
/* 1907 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1909 */       for (JsonValue jValue : tempArrayData) {
/* 1910 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1912 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1913 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 1914 */             (Game.getCiv(tempData.pid)).diplomacy.addNonAggressionPact(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 1915 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addNonAggressionPact(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1920 */       tempArrayData.clear();
/* 1921 */       tempArrayData = null;
/* 1922 */     } catch (Exception ex) {
/* 1923 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveMilitaryAccess() {
/*      */     try {
/* 1929 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "MilitaryAccess.json");
/*      */       
/* 1931 */       Json json = new Json();
/* 1932 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1934 */       for (JsonValue jValue : tempArrayData) {
/* 1935 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1937 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1938 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 1939 */             (Game.getCiv(tempData.pid)).diplomacy.addMilitaryAccess(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/*      */           }
/*      */         }
/*      */       } 
/*      */       
/* 1944 */       tempArrayData.clear();
/* 1945 */       tempArrayData = null;
/* 1946 */     } catch (Exception ex) {
/* 1947 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSaveGuarantee() {
/*      */     try {
/* 1953 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Guarantee.json");
/*      */       
/* 1955 */       Json json = new Json();
/* 1956 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1958 */       for (JsonValue jValue : tempArrayData) {
/* 1959 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*      */         
/* 1961 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 1962 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 1963 */             (Game.getCiv(tempData.pid)).diplomacy.addGuarantee(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 1964 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addGuaranteeByCivID(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/* 1969 */       tempArrayData.clear();
/* 1970 */       tempArrayData = null;
/* 1971 */     } catch (Exception ex) {
/* 1972 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void loadSave_AllianceSpecial() {
/*      */     try {
/* 1979 */       Game.alliancesSpecial.clear();
/* 1980 */       Game.alliancesSpecialSize = 0;
/*      */       
/* 1982 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AllianceSpecial.json");
/*      */       
/* 1984 */       Json json = new Json();
/* 1985 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 1987 */       for (JsonValue jValue : tempArrayData) {
/* 1988 */         Alliance tempData = (Alliance)json.readValue(Alliance.class, jValue);
/*      */         
/* 1990 */         Game.alliancesSpecial.add(tempData);
/*      */         
/* 1992 */         tempData = null;
/*      */       } 
/*      */       
/* 1995 */       tempArrayData.clear();
/* 1996 */       tempArrayData = null;
/* 1997 */     } catch (Exception ex) {
/* 1998 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 2001 */     Game.alliancesSpecialSize = Game.alliancesSpecial.size();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_AI_Merge() {
/*      */     try {
/* 2008 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AI_Merge.json");
/*      */       
/* 2010 */       Json json = new Json();
/* 2011 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */ 
/*      */       
/* 2014 */       for (JsonValue jValue : tempArrayData) {
/* 2015 */         SaveGameManager.Save_Civ_AI_Merge tempData = (SaveGameManager.Save_Civ_AI_Merge)json.readValue(SaveGameManager.Save_Civ_AI_Merge.class, jValue);
/*      */         
/* 2017 */         (Game.getCiv(tempData.c)).aiMerge = tempData.a;
/*      */         
/* 2019 */         tempData = null;
/*      */       } 
/*      */       
/* 2022 */       tempArrayData.clear();
/* 2023 */       tempArrayData = null;
/* 2024 */     } catch (Exception ex) {
/* 2025 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_CreateNewArmy() {
/*      */     try {
/* 2031 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AI_CreateNewArmy.json");
/*      */       
/* 2033 */       Json json = new Json();
/* 2034 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */ 
/*      */       
/* 2037 */       for (JsonValue jValue : tempArrayData) {
/* 2038 */         SaveGameManager.Save_Civ_AI_CreateNewArmy tempData = (SaveGameManager.Save_Civ_AI_CreateNewArmy)json.readValue(SaveGameManager.Save_Civ_AI_CreateNewArmy.class, jValue);
/*      */         
/* 2040 */         (Game.getCiv(tempData.c)).aiCivCreateNewArmy = tempData.a;
/*      */         
/* 2042 */         tempData = null;
/*      */       } 
/*      */       
/* 2045 */       tempArrayData.clear();
/* 2046 */       tempArrayData = null;
/* 2047 */     } catch (Exception ex) {
/* 2048 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_Diplomacy() {
/*      */     try {
/* 2054 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AI_Diplomacy.json");
/*      */       
/* 2056 */       Json json = new Json();
/* 2057 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2059 */       int civID = 1;
/*      */       
/* 2061 */       for (JsonValue jValue : tempArrayData) {
/* 2062 */         AI_CivDiplomacy tempData = (AI_CivDiplomacy)json.readValue(AI_CivDiplomacy.class, jValue);
/*      */         
/* 2064 */         (Game.getCiv(civID++)).aiCivDiplomacy = tempData;
/*      */         
/* 2066 */         tempData = null;
/*      */       } 
/*      */       
/* 2069 */       tempArrayData.clear();
/* 2070 */       tempArrayData = null;
/* 2071 */     } catch (Exception ex) {
/* 2072 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_AI_Budget() {
/*      */     try {
/* 2078 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "AI_Budget.json");
/*      */       
/* 2080 */       Json json = new Json();
/* 2081 */       AI_Budget tempData = (AI_Budget)json.fromJson(AI_Budget.class, fileList);
/*      */       
/* 2083 */       AI_Manager.aiBudget = tempData;
/*      */       
/* 2085 */       tempData = null;
/* 2086 */     } catch (Exception ex) {
/* 2087 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void loadBuildColonization() {
/* 2094 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2095 */       Game.getCiv(i).buildColonizationProvince();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void loadBuild_ProvincesUnderSiege() {
/* 2100 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2101 */       Game.getCiv(i).buildUnderSiege();
/*      */     }
/*      */   }
/*      */   
/*      */   public static void loadBuild_ProvincesOccupied() {
/* 2106 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2107 */       Game.getCiv(i).buildOccupiedProvinces();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSaveWars() {
/*      */     try {
/* 2115 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Wars.json");
/*      */       
/* 2117 */       Json json = new Json();
/* 2118 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2120 */       WarManager.lWars.clear();
/*      */       
/* 2122 */       for (JsonValue jValue : tempArrayData) {
/* 2123 */         War tempData = (War)json.readValue(War.class, jValue);
/*      */         
/* 2125 */         WarManager.lWars.put(tempData.key, tempData);
/*      */         
/* 2127 */         tempData.loadSave_AddInWar();
/*      */       } 
/*      */       
/* 2130 */       tempArrayData.clear();
/* 2131 */       tempArrayData = null;
/* 2132 */     } catch (Exception ex) {
/* 2133 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 2136 */     WarManager.iWarsSize = WarManager.lWars.size();
/*      */   }
/*      */   
/*      */   public static final void loadSaveWars_BuildData() {
/*      */     try {
/* 2141 */       WarManager.buildWars_Load();
/* 2142 */     } catch (Exception ex) {
/* 2143 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadPlayer_Data() {
/*      */     try {
/* 2151 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "PlayerData.json");
/*      */       
/* 2153 */       Json json = new Json();
/* 2154 */       PlayerData tempData = (PlayerData)json.fromJson(PlayerData.class, fileList);
/*      */       
/* 2156 */       Game.player.playerData = tempData;
/*      */       
/* 2158 */       tempData = null;
/* 2159 */     } catch (Exception ex) {
/* 2160 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 2163 */     Game.player.iPinnedArmiesSize = Game.player.playerData.pinnedArmies.size();
/* 2164 */     Game.player.iPinnedProvincesSize = Game.player.playerData.pinnedProvinces.size();
/* 2165 */     Game.player.iActiveEventsSize = Game.player.playerData.activeEvents.size();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadPlayer_Stats() {
/*      */     try {
/* 2172 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "PlayerStats.json");
/*      */       
/* 2174 */       Json json = new Json();
/* 2175 */       PlayerStats tempData = (PlayerStats)json.fromJson(PlayerStats.class, fileList);
/*      */       
/* 2177 */       Game.player.playerStats = tempData;
/*      */       
/* 2179 */       tempData = null;
/* 2180 */     } catch (Exception ex) {
/* 2181 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadPlayer_Stats2() {
/*      */     try {
/* 2187 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "PlayerStats2.json");
/*      */       
/* 2189 */       Json json = new Json();
/* 2190 */       PlayerStats2 tempData = (PlayerStats2)json.fromJson(PlayerStats2.class, fileList);
/*      */       
/* 2192 */       Game.player.playerStats2 = tempData;
/*      */       
/* 2194 */       tempData = null;
/* 2195 */     } catch (Exception ex) {
/* 2196 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadPlayer_Stats3() {
/*      */     try {
/* 2202 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "PlayerStats3.json");
/*      */       
/* 2204 */       Json json = new Json();
/* 2205 */       PlayerStats3 tempData = (PlayerStats3)json.fromJson(PlayerStats3.class, fileList);
/*      */       
/* 2207 */       Game.player.playerStats3 = tempData;
/*      */       
/* 2209 */       tempData = null;
/* 2210 */     } catch (Exception ex) {
/* 2211 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void loadSave_ProvinceData() {
/*      */     try {
/* 2219 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data.json");
/*      */       
/* 2221 */       Json json = new Json();
/* 2222 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2224 */       int tID = 0;
/*      */       
/* 2226 */       for (JsonValue jValue : tempArrayData) {
/* 2227 */         ProvinceData tempData = (ProvinceData)json.readValue(ProvinceData.class, jValue);
/*      */         
/* 2229 */         Game.lProvincesData.set(tID, tempData);
/*      */         
/* 2231 */         tID++;
/*      */       } 
/*      */       
/* 2234 */       tempArrayData.clear();
/* 2235 */       tempArrayData = null;
/* 2236 */     } catch (Exception ex) {
/* 2237 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData2() {
/*      */     try {
/* 2243 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data2.json");
/*      */       
/* 2245 */       Json json = new Json();
/* 2246 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2248 */       int tID = 0;
/*      */       
/* 2250 */       for (JsonValue jValue : tempArrayData) {
/* 2251 */         ProvinceData2 tempData = (ProvinceData2)json.readValue(ProvinceData2.class, jValue);
/*      */         
/* 2253 */         Game.lProvincesData2.set(tID, tempData);
/*      */         
/* 2255 */         tID++;
/*      */       } 
/*      */       
/* 2258 */       tempArrayData.clear();
/* 2259 */       tempArrayData = null;
/* 2260 */     } catch (Exception ex) {
/* 2261 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData3() {
/*      */     try {
/* 2267 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data3.json");
/*      */       
/* 2269 */       Json json = new Json();
/* 2270 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2272 */       int tID = 0;
/*      */       
/* 2274 */       for (JsonValue jValue : tempArrayData) {
/* 2275 */         ProvinceData3 tempData = (ProvinceData3)json.readValue(ProvinceData3.class, jValue);
/*      */         
/* 2277 */         Game.lProvincesData3.set(tID, tempData);
/*      */         
/* 2279 */         tID++;
/*      */       } 
/*      */       
/* 2282 */       tempArrayData.clear();
/* 2283 */       tempArrayData = null;
/* 2284 */     } catch (Exception ex) {
/* 2285 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData4() {
/*      */     try {
/* 2291 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data4.json");
/*      */       
/* 2293 */       Json json = new Json();
/* 2294 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2296 */       int tID = 0;
/*      */       
/* 2298 */       for (JsonValue jValue : tempArrayData) {
/* 2299 */         ProvinceData4 tempData = (ProvinceData4)json.readValue(ProvinceData4.class, jValue);
/*      */         
/* 2301 */         Game.lProvincesData4.set(tID, tempData);
/*      */         
/* 2303 */         tID++;
/*      */       } 
/*      */       
/* 2306 */       tempArrayData.clear();
/* 2307 */       tempArrayData = null;
/* 2308 */     } catch (Exception ex) {
/* 2309 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData5() {
/*      */     try {
/* 2315 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data5.json");
/*      */       
/* 2317 */       Json json = new Json();
/* 2318 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2320 */       int tID = 0;
/*      */       
/* 2322 */       for (JsonValue jValue : tempArrayData) {
/* 2323 */         ProvinceData5 tempData = (ProvinceData5)json.readValue(ProvinceData5.class, jValue);
/*      */         
/* 2325 */         Game.lProvincesData5.set(tID, tempData);
/*      */         
/* 2327 */         tID++;
/*      */       } 
/*      */       
/* 2330 */       tempArrayData.clear();
/* 2331 */       tempArrayData = null;
/* 2332 */     } catch (Exception ex) {
/* 2333 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData6() {
/*      */     try {
/* 2339 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data6.json");
/*      */       
/* 2341 */       Json json = new Json();
/* 2342 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2344 */       int tID = 0;
/*      */       
/* 2346 */       for (JsonValue jValue : tempArrayData) {
/* 2347 */         ProvinceData6 tempData = (ProvinceData6)json.readValue(ProvinceData6.class, jValue);
/*      */         
/* 2349 */         Game.lProvincesData6.set(tID, tempData);
/*      */         
/* 2351 */         tID++;
/*      */       } 
/*      */       
/* 2354 */       tempArrayData.clear();
/* 2355 */       tempArrayData = null;
/* 2356 */     } catch (Exception ex) {
/* 2357 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData7() {
/*      */     try {
/* 2363 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data7.json");
/*      */       
/* 2365 */       Json json = new Json();
/* 2366 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2368 */       int tID = 0;
/*      */       
/* 2370 */       for (JsonValue jValue : tempArrayData) {
/* 2371 */         ProvinceData7 tempData = (ProvinceData7)json.readValue(ProvinceData7.class, jValue);
/*      */         
/* 2373 */         Game.lProvincesData7.set(tID, tempData);
/*      */         
/* 2375 */         tID++;
/*      */       } 
/*      */       
/* 2378 */       tempArrayData.clear();
/* 2379 */       tempArrayData = null;
/* 2380 */     } catch (Exception ex) {
/* 2381 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData8() {
/*      */     try {
/* 2387 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data8.json");
/*      */       
/* 2389 */       Json json = new Json();
/* 2390 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2392 */       int tID = 0;
/*      */       
/* 2394 */       for (JsonValue jValue : tempArrayData) {
/* 2395 */         ProvinceData8 tempData = (ProvinceData8)json.readValue(ProvinceData8.class, jValue);
/*      */         
/* 2397 */         Game.lProvincesData8.set(tID, tempData);
/*      */         
/* 2399 */         tID++;
/*      */       } 
/*      */       
/* 2402 */       tempArrayData.clear();
/* 2403 */       tempArrayData = null;
/* 2404 */     } catch (Exception ex) {
/* 2405 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData9() {
/*      */     try {
/* 2411 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data9.json");
/*      */       
/* 2413 */       Json json = new Json();
/* 2414 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2416 */       int tID = 0;
/*      */       
/* 2418 */       for (JsonValue jValue : tempArrayData) {
/* 2419 */         ProvinceData9 tempData = (ProvinceData9)json.readValue(ProvinceData9.class, jValue);
/*      */         
/* 2421 */         Game.lProvincesData9.set(tID, tempData);
/*      */         
/* 2423 */         tID++;
/*      */       } 
/*      */       
/* 2426 */       tempArrayData.clear();
/* 2427 */       tempArrayData = null;
/* 2428 */     } catch (Exception ex) {
/* 2429 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void loadSave_ProvinceData10() {
/*      */     try {
/* 2435 */       FileHandle fileList = FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + key + "/" + "Provinces_Data10.json");
/*      */       
/* 2437 */       Json json = new Json();
/* 2438 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*      */       
/* 2440 */       int tID = 0;
/*      */       
/* 2442 */       for (JsonValue jValue : tempArrayData) {
/* 2443 */         ProvinceData10 tempData = (ProvinceData10)json.readValue(ProvinceData10.class, jValue);
/*      */         
/* 2445 */         Game.lProvincesData10.set(tID, tempData);
/*      */         
/* 2447 */         tID++;
/*      */       } 
/*      */       
/* 2450 */       tempArrayData.clear();
/* 2451 */       tempArrayData = null;
/* 2452 */     } catch (Exception ex) {
/* 2453 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\LoadSavedGameManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
