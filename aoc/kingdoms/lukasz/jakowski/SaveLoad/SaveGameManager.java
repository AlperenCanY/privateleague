/*      */ package aoc.kingdoms.lukasz.jakowski.SaveLoad;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_CivDiplomacy;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Civ_CreateNewArmy;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Manager;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_Merge;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats3;
/*      */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
/*      */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalSaveData;
/*      */ import aoc.kingdoms.lukasz.map.Loan;
/*      */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*      */ import aoc.kingdoms.lukasz.map.advisors.AdvisorSerializer;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonusesSerializer;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationEventsData_Variables;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationGoldenAge;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationLegacy;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData2;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData3;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData3Serializer;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData4;
/*      */ import aoc.kingdoms.lukasz.map.civilization.save.CivData4Serializer;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData2;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData2Serializer;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData3;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsData3Serializer;
/*      */ import aoc.kingdoms.lukasz.map.civilization.stats.CivilizationEventsDataSerializer;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy_RelationsAction;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*      */ import aoc.kingdoms.lukasz.map.plague.PlagueManager;
/*      */ import aoc.kingdoms.lukasz.map.plague.ProvincePlague;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData10;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData2;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData2Serializer;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData3;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData4;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData4Serializer;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData5;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData6;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData6Serializer;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData7;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData8;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData8Serializer;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData9;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData9Serializer;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceDataSerializer;
/*      */ import aoc.kingdoms.lukasz.map.rebels.RevolutionManager;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyResearch;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.utils.Json;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ 
/*      */ public class SaveGameManager
/*      */ {
/*   80 */   public static String saveKey = "SAVE_KEY";
/*   81 */   public static String deleteSavedGameKey = "";
/*      */ 
/*      */ 
/*      */   
/*   85 */   public static int AUTO_SAVE_LAST_TURN_ID = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float RESEARCH_PROGRESS_MULTIPLIER = 1000.0F;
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
/*      */   public static void autosave() {}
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
/*      */   public static class SaveDetails
/*      */   {
/*      */     public String sCivTag;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int iTurnID;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int iDay;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int iMonth;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int iYear;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public String scenarioTAG;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean SCENARIO_EVENTS = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean AOC_MODE = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  192 */     public int HOURS_PER_TURN = 24;
/*      */     
/*      */     public int DIFFICULTY;
/*      */     
/*      */     public boolean FOG_OF_WAR;
/*      */     public boolean SPECTATOR_MODE;
/*      */     public boolean SANDBOX;
/*      */     public boolean ENABLE_CALL_VASSALS;
/*      */     public int AI_AGGRESSIVENESS;
/*      */     public long time;
/*      */   }
/*      */   
/*      */   public static final void Save_1() {
/*      */     FileHandle fileHandle;
/*  206 */     SaveDetails saveDetails = new SaveDetails();
/*      */     
/*  208 */     saveDetails.sCivTag = Game.getCiv(Game.player.iCivID).getCivTag();
/*      */     
/*  210 */     saveDetails.iTurnID = Game_Calendar.TURN_ID;
/*  211 */     saveDetails.iDay = Game_Calendar.currentDay;
/*  212 */     saveDetails.iMonth = Game_Calendar.currentMonth;
/*  213 */     saveDetails.iYear = Game_Calendar.currentYear;
/*  214 */     saveDetails.time = System.currentTimeMillis();
/*      */     
/*  216 */     saveDetails.scenarioTAG = Game.mapScenarios.sActiveScenarioTag;
/*      */     
/*  218 */     saveDetails.DIFFICULTY = Game.difficultyID;
/*  219 */     saveDetails.FOG_OF_WAR = Game.FOG_OF_WAR;
/*  220 */     saveDetails.SPECTATOR_MODE = Game.SPECTATOR_MODE;
/*  221 */     saveDetails.SANDBOX = Game.SANDBOX;
/*  222 */     saveDetails.ENABLE_CALL_VASSALS = Game.ENABLE_CALL_VASSALS;
/*  223 */     saveDetails.SCENARIO_EVENTS = Game.SCENARIO_EVENTS;
/*  224 */     saveDetails.HOURS_PER_TURN = Game.HOURS_PER_TURN;
/*  225 */     saveDetails.AI_AGGRESSIVENESS = Game.aiAggressivnes;
/*      */ 
/*      */     
/*  228 */     Json json = SaveManager.getJson();
/*      */     
/*  230 */     json.setElementType(LoadManager.ConfigJson.class, "Data", SaveDetails.class);
/*      */ 
/*      */     
/*  233 */     if (FileManager.IS_MAC) {
/*  234 */       fileHandle = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Details.json");
/*      */     } else {
/*  236 */       fileHandle = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Details.json");
/*      */     } 
/*  238 */     fileHandle.writeString(json.prettyPrint(saveDetails), false);
/*      */     
/*  240 */     saveDetails = null;
/*      */     
/*  242 */     updateSavesList();
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void updateSavesList() {
/*      */     try {
/*      */       FileHandle fileHandle;
/*  249 */       if (FileManager.IS_MAC) {
/*  250 */         fileHandle = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       }
/*  252 */       else if (CFG.readLocalFiles()) {
/*  253 */         fileHandle = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       } else {
/*      */         
/*  256 */         fileHandle = Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       } 
/*      */       
/*  259 */       String str = fileHandle.readString();
/*      */       
/*  261 */       if (str.indexOf(saveKey) < 0) {
/*      */         FileHandle fileHandle1;
/*  263 */         if (FileManager.IS_MAC) {
/*  264 */           fileHandle1 = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         } else {
/*  266 */           fileHandle1 = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         } 
/*      */         
/*  269 */         fileHandle1.writeString(str + str + ";", false);
/*      */       } 
/*  271 */     } catch (Exception exception) {
/*      */       FileHandle fileHandle;
/*  273 */       if (FileManager.IS_MAC) {
/*  274 */         fileHandle = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       } else {
/*      */         
/*  277 */         fileHandle = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       } 
/*      */       
/*  280 */       fileHandle.writeString(saveKey + ";", false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data() {
/*  288 */     Json json = SaveManager.getJson();
/*  289 */     json.setSerializer(ProvinceData.class, (Json.Serializer)new ProvinceDataSerializer());
/*      */     
/*  291 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData.class);
/*      */     
/*  293 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data.json");
/*  294 */     fileHandle.writeString(json.toJson(Game.lProvincesData), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data2() {
/*  300 */     Json json = SaveManager.getJson();
/*  301 */     json.setSerializer(ProvinceData2.class, (Json.Serializer)new ProvinceData2Serializer());
/*      */     
/*  303 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData2.class);
/*      */     
/*  305 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data2.json");
/*  306 */     fileHandle.writeString(json.toJson(Game.lProvincesData2), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data3() {
/*  312 */     Json json = SaveManager.getJson();
/*      */     
/*  314 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData3.class);
/*      */     
/*  316 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data3.json");
/*  317 */     fileHandle.writeString(json.toJson(Game.lProvincesData3), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data4() {
/*  323 */     Json json = SaveManager.getJson();
/*  324 */     json.setSerializer(ProvinceData4.class, (Json.Serializer)new ProvinceData4Serializer());
/*      */     
/*  326 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData4.class);
/*      */     
/*  328 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data4.json");
/*  329 */     fileHandle.writeString(json.toJson(Game.lProvincesData4), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data5() {
/*  335 */     Json json = SaveManager.getJson();
/*      */     
/*  337 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData5.class);
/*      */     
/*  339 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data5.json");
/*  340 */     fileHandle.writeString(json.toJson(Game.lProvincesData5), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data6() {
/*  346 */     Json json = SaveManager.getJson();
/*  347 */     json.setSerializer(ProvinceData6.class, (Json.Serializer)new ProvinceData6Serializer());
/*      */     
/*  349 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData6.class);
/*      */     
/*  351 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data6.json");
/*  352 */     fileHandle.writeString(json.toJson(Game.lProvincesData6), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data7() {
/*  358 */     Json json = SaveManager.getJson();
/*      */     
/*  360 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData7.class);
/*      */     
/*  362 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data7.json");
/*  363 */     fileHandle.writeString(json.toJson(Game.lProvincesData7), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data8() {
/*  369 */     Json json = SaveManager.getJson();
/*  370 */     json.setSerializer(ProvinceData8.class, (Json.Serializer)new ProvinceData8Serializer());
/*      */     
/*  372 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData8.class);
/*      */     
/*  374 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data8.json");
/*  375 */     fileHandle.writeString(json.toJson(Game.lProvincesData8), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data9() {
/*  381 */     Json json = SaveManager.getJson();
/*  382 */     json.setSerializer(ProvinceData9.class, (Json.Serializer)new ProvinceData9Serializer());
/*      */     
/*  384 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData9.class);
/*      */     
/*  386 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data9.json");
/*  387 */     fileHandle.writeString(json.toJson(Game.lProvincesData9), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data10() {
/*  393 */     Json json = SaveManager.getJson();
/*      */     
/*  395 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData10.class);
/*      */     
/*  397 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Data10.json");
/*  398 */     fileHandle.writeString(json.toJson(Game.lProvincesData10), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_Population() {
/*  404 */     Json json = SaveManager.getJson();
/*      */     
/*  406 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData.class);
/*      */     
/*  408 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Population.json");
/*  409 */     fileHandle.writeString(json.toJson(Game.lProvincesPopulation), false);
/*      */   }
/*      */   
/*      */   public static final void Save_Provinces_Data_Vassals() {
/*  413 */     ArrayList<Vassal> arrayList = new ArrayList();
/*      */     
/*  415 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  416 */       if ((Game.getCiv(b)).diplomacy.iVassalsSize > 0) {
/*  417 */         for (byte b1 = 0; b1 < (Game.getCiv(b)).diplomacy.lVassals.size(); b1++) {
/*  418 */           arrayList.add((Game.getCiv(b)).diplomacy.lVassals.get(b1));
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/*  423 */     Json json = SaveManager.getJson();
/*      */     
/*  425 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Vassals.json");
/*  426 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  428 */     arrayList.clear();
/*  429 */     arrayList = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void Save_StrategicCanals() {
/*  434 */     Json json = SaveManager.getJson();
/*  435 */     json.setElementType(LoadManager.ConfigJson.class, "Data", StrategicCanalSaveData.class);
/*  436 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/StrategicCanals.json");
/*  437 */     fileHandle.writeString(json.toJson(StrategicCanalManager.buildSaveData()), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_Buildings(int paramInt) {
/*  443 */     ArrayList<SaveManager.ScenarioData_Buildings> arrayList = new ArrayList();
/*      */     
/*  445 */     for (int i = paramInt * GameValues.value.SAVE_PROVINCES_BUILDINGS_PER_FILE, j = Math.min(Game.getProvincesSize(), (paramInt + 1) * GameValues.value.SAVE_PROVINCES_BUILDINGS_PER_FILE); i < j; i++) {
/*  446 */       if (Game.getProvince(i).getCivID() > 0 && (Game.getProvince(i)).iBuildingsSize > 0) {
/*      */         try {
/*  448 */           SaveManager.ScenarioData_Buildings scenarioData_Buildings = new SaveManager.ScenarioData_Buildings();
/*      */           
/*  450 */           scenarioData_Buildings.pid = i;
/*      */           
/*  452 */           for (byte b = 0; b < (Game.getProvince(i)).iBuildingsSize; b++) {
/*  453 */             scenarioData_Buildings.b0.add(Integer.valueOf(Game.getProvince(i).getBuildings(b).getBuilding()));
/*  454 */             scenarioData_Buildings.b1.add(Integer.valueOf(Game.getProvince(i).getBuildings(b).getBuildingID()));
/*      */           } 
/*      */           
/*  457 */           if (scenarioData_Buildings.b0.size() > 0) {
/*  458 */             arrayList.add(scenarioData_Buildings);
/*      */           }
/*  460 */         } catch (Exception exception) {
/*  461 */           CFG.exceptionStack(exception);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  466 */     Json json = SaveManager.getJson();
/*      */     
/*  468 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Buildings_" + paramInt + ".json");
/*  469 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  471 */     arrayList.clear();
/*  472 */     arrayList = null;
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
/*      */   public static final void saveRelations() {
/*  511 */     ArrayList<SaveManager.ScenarioData_Relations> arrayList = new ArrayList(); byte b;
/*      */     int i;
/*  513 */     for (b = 1, i = (int)Math.floor((Game.getCivsSize() / 2.0F)); b < i; b++) {
/*  514 */       if ((Game.getCiv(b)).diplomacy.relation.size() > 0) {
/*  515 */         SaveManager.ScenarioData_Relations scenarioData_Relations = new SaveManager.ScenarioData_Relations();
/*  516 */         scenarioData_Relations.c = b;
/*      */         
/*  518 */         for (Map.Entry entry : (Game.getCiv(b)).diplomacy.relation.entrySet()) {
/*  519 */           scenarioData_Relations.w.add((Integer)entry.getKey());
/*  520 */           scenarioData_Relations.r.add(Integer.valueOf(((Float)entry.getValue()).intValue()));
/*      */         } 
/*      */         
/*  523 */         arrayList.add(scenarioData_Relations);
/*      */       } 
/*      */     } 
/*      */     
/*  527 */     Json json = SaveManager.getJson();
/*      */     
/*  529 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Relations.json");
/*  530 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  532 */     arrayList.clear();
/*  533 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveRelations2() {
/*  537 */     ArrayList<SaveManager.ScenarioData_Relations> arrayList = new ArrayList();
/*      */     
/*  539 */     for (int i = (int)Math.max(1.0D, Math.floor((Game.getCivsSize() / 2.0F))); i < Game.getCivsSize(); i++) {
/*  540 */       if ((Game.getCiv(i)).diplomacy.relation.size() > 0) {
/*  541 */         SaveManager.ScenarioData_Relations scenarioData_Relations = new SaveManager.ScenarioData_Relations();
/*  542 */         scenarioData_Relations.c = i;
/*      */         
/*  544 */         for (Map.Entry entry : (Game.getCiv(i)).diplomacy.relation.entrySet()) {
/*  545 */           scenarioData_Relations.w.add((Integer)entry.getKey());
/*  546 */           scenarioData_Relations.r.add(Integer.valueOf(((Float)entry.getValue()).intValue()));
/*      */         } 
/*      */         
/*  549 */         arrayList.add(scenarioData_Relations);
/*      */       } 
/*      */     } 
/*      */     
/*  553 */     Json json = SaveManager.getJson();
/*      */     
/*  555 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Relations2.json");
/*  556 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  558 */     arrayList.clear();
/*  559 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveAlliances() {
/*  563 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  565 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  566 */       if ((Game.getCiv(b)).diplomacy.alliance.size() > 0) {
/*  567 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  568 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  570 */         for (Diplomacy.DiplomacyData diplomacyData : (Game.getCiv(b)).diplomacy.alliance.values()) {
/*  571 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(diplomacyData.iCivID));
/*  572 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(diplomacyData.iTurnID));
/*      */         } 
/*      */         
/*  575 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  579 */     Json json = SaveManager.getJson();
/*      */     
/*  581 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Alliances.json");
/*  582 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  584 */     arrayList.clear();
/*  585 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveRivals() {
/*  589 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  591 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  592 */       if ((Game.getCiv(b)).diplomacy.rivals.size() > 0) {
/*  593 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  594 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  596 */         for (Diplomacy.DiplomacyData diplomacyData : (Game.getCiv(b)).diplomacy.rivals.values()) {
/*  597 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(diplomacyData.iCivID));
/*  598 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(diplomacyData.iTurnID));
/*      */         } 
/*      */         
/*  601 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  605 */     Json json = SaveManager.getJson();
/*      */     
/*  607 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Rivals.json");
/*  608 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  610 */     arrayList.clear();
/*  611 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveRelationsImprove() {
/*  615 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  617 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  618 */       if ((Game.getCiv(b)).diplomacy.iImprovingRelationsSize > 0) {
/*  619 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  620 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  622 */         for (byte b1 = 0; b1 < (Game.getCiv(b)).diplomacy.iImprovingRelationsSize; b1++) {
/*  623 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(((Diplomacy_RelationsAction)(Game.getCiv(b)).diplomacy.improvingRelations.get(b1)).iCivID));
/*  624 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(((Diplomacy_RelationsAction)(Game.getCiv(b)).diplomacy.improvingRelations.get(b1)).iTurnID));
/*      */         } 
/*      */         
/*  627 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  631 */     Json json = SaveManager.getJson();
/*      */     
/*  633 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/RelationsImprove.json");
/*  634 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  636 */     arrayList.clear();
/*  637 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveRelationsDamage() {
/*  641 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  643 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  644 */       if ((Game.getCiv(b)).diplomacy.iDamagingRelationsSize > 0) {
/*  645 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  646 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  648 */         for (byte b1 = 0; b1 < (Game.getCiv(b)).diplomacy.iDamagingRelationsSize; b1++) {
/*  649 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(((Diplomacy_RelationsAction)(Game.getCiv(b)).diplomacy.damagingRelations.get(b1)).iCivID));
/*  650 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(((Diplomacy_RelationsAction)(Game.getCiv(b)).diplomacy.damagingRelations.get(b1)).iTurnID));
/*      */         } 
/*      */         
/*  653 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  657 */     Json json = SaveManager.getJson();
/*      */     
/*  659 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/RelationsDamage.json");
/*  660 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  662 */     arrayList.clear();
/*  663 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveDefensive() {
/*  667 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  669 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  670 */       if ((Game.getCiv(b)).diplomacy.defensivePact.size() > 0) {
/*  671 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  672 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  674 */         for (Diplomacy.DiplomacyData diplomacyData : (Game.getCiv(b)).diplomacy.defensivePact.values()) {
/*  675 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(diplomacyData.iCivID));
/*  676 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(diplomacyData.iTurnID));
/*      */         } 
/*      */         
/*  679 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  683 */     Json json = SaveManager.getJson();
/*      */     
/*  685 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Defensive.json");
/*  686 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  688 */     arrayList.clear();
/*  689 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveTruces() {
/*  693 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  695 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  696 */       if ((Game.getCiv(b)).diplomacy.truce.size() > 0) {
/*  697 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  698 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  700 */         for (Diplomacy.DiplomacyData diplomacyData : (Game.getCiv(b)).diplomacy.truce.values()) {
/*  701 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(diplomacyData.iCivID));
/*  702 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(diplomacyData.iTurnID));
/*      */         } 
/*      */         
/*  705 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  709 */     Json json = SaveManager.getJson();
/*      */     
/*  711 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Trcues.json");
/*  712 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  714 */     arrayList.clear();
/*  715 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveNonAggression() {
/*  719 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  721 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  722 */       if ((Game.getCiv(b)).diplomacy.nonAggressionPact.size() > 0) {
/*  723 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  724 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  726 */         for (Diplomacy.DiplomacyData diplomacyData : (Game.getCiv(b)).diplomacy.nonAggressionPact.values()) {
/*  727 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(diplomacyData.iCivID));
/*  728 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(diplomacyData.iTurnID));
/*      */         } 
/*      */         
/*  731 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  735 */     Json json = SaveManager.getJson();
/*      */     
/*  737 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/NonAggression.json");
/*  738 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  740 */     arrayList.clear();
/*  741 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveMilitaryAccess() {
/*  745 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  747 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  748 */       if ((Game.getCiv(b)).diplomacy.militaryAccess.size() > 0) {
/*  749 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  750 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  752 */         for (Diplomacy.DiplomacyData diplomacyData : (Game.getCiv(b)).diplomacy.militaryAccess.values()) {
/*  753 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(diplomacyData.iCivID));
/*  754 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(diplomacyData.iTurnID));
/*      */         } 
/*      */         
/*  757 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  761 */     Json json = SaveManager.getJson();
/*      */     
/*  763 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/MilitaryAccess.json");
/*  764 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  766 */     arrayList.clear();
/*  767 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void saveGuarantee() {
/*  771 */     ArrayList<SaveManager.ScenarioData_Diplomacy> arrayList = new ArrayList();
/*      */     
/*  773 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  774 */       if ((Game.getCiv(b)).diplomacy.guarantee.size() > 0) {
/*  775 */         SaveManager.ScenarioData_Diplomacy scenarioData_Diplomacy = new SaveManager.ScenarioData_Diplomacy();
/*  776 */         scenarioData_Diplomacy.pid = b;
/*      */         
/*  778 */         for (Diplomacy.DiplomacyData diplomacyData : (Game.getCiv(b)).diplomacy.guarantee.values()) {
/*  779 */           scenarioData_Diplomacy.w0.add(Integer.valueOf(diplomacyData.iCivID));
/*  780 */           scenarioData_Diplomacy.t0.add(Integer.valueOf(diplomacyData.iTurnID));
/*      */         } 
/*      */         
/*  783 */         arrayList.add(scenarioData_Diplomacy);
/*      */       } 
/*      */     } 
/*      */     
/*  787 */     Json json = SaveManager.getJson();
/*      */     
/*  789 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Guarantee.json");
/*  790 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  792 */     arrayList.clear();
/*  793 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void saveWars() {
/*  799 */     ArrayList<War> arrayList = new ArrayList();
/*      */     
/*  801 */     for (War war : WarManager.lWars.values()) {
/*  802 */       arrayList.add(war);
/*      */     }
/*      */     
/*  805 */     Json json = SaveManager.getJson();
/*      */     
/*  807 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Wars.json");
/*  808 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  810 */     arrayList.clear();
/*  811 */     arrayList = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class ScenarioData_ProvinceConstructionBuilding
/*      */   {
/*      */     public int p;
/*      */     
/*  819 */     public List<Integer> b0 = new ArrayList<>();
/*  820 */     public List<Integer> b1 = new ArrayList<>();
/*  821 */     public List<Integer> ct = new ArrayList<>();
/*  822 */     public List<Integer> ctL = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Provinces_Data_ConstructionBuilding() {
/*  826 */     ArrayList<ScenarioData_ProvinceConstructionBuilding> arrayList = new ArrayList();
/*      */     
/*  828 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  829 */       if (Game.getProvince(b).getCivID() > 0 && (Game.getProvince(b)).iBuildingsConstructionSize > 0) {
/*      */         try {
/*  831 */           ScenarioData_ProvinceConstructionBuilding scenarioData_ProvinceConstructionBuilding = new ScenarioData_ProvinceConstructionBuilding();
/*      */           
/*  833 */           scenarioData_ProvinceConstructionBuilding.p = b;
/*      */           
/*  835 */           for (byte b1 = 0; b1 < (Game.getProvince(b)).iBuildingsConstructionSize; b1++) {
/*  836 */             scenarioData_ProvinceConstructionBuilding.b0.add(Integer.valueOf(Game.getProvince(b).getBuildingsConstruction(b1).getBuilding()));
/*  837 */             scenarioData_ProvinceConstructionBuilding.b1.add(Integer.valueOf(Game.getProvince(b).getBuildingsConstruction(b1).getBuildingID()));
/*  838 */             scenarioData_ProvinceConstructionBuilding.ct.add(Integer.valueOf(Game.getProvince(b).getBuildingsConstruction(b1).getConstructionTime()));
/*  839 */             scenarioData_ProvinceConstructionBuilding.ctL.add(Integer.valueOf(Game.getProvince(b).getBuildingsConstruction(b1).getConstructionTimeLeft()));
/*      */           } 
/*      */           
/*  842 */           if (scenarioData_ProvinceConstructionBuilding.b0.size() > 0) {
/*  843 */             arrayList.add(scenarioData_ProvinceConstructionBuilding);
/*      */           }
/*      */         }
/*  846 */         catch (Exception exception) {
/*  847 */           CFG.exceptionStack(exception);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  852 */     Json json = SaveManager.getJson();
/*      */     
/*  854 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_BuildingsConstruction.json");
/*  855 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  857 */     arrayList.clear();
/*  858 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_ProvinceInvest
/*      */   {
/*      */     public int p;
/*      */ 
/*      */     
/*  868 */     public List<Integer> d = new ArrayList<>();
/*      */ 
/*      */     
/*  871 */     public List<Integer> n = new ArrayList<>();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_InvestDaysLeft() {
/*  877 */     ArrayList<Save_ProvinceInvest> arrayList = new ArrayList();
/*      */     
/*  879 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  880 */       if (Game.getProvince(b).getCivID() > 0 && 
/*  881 */         (Game.getProvince(b)).iProvinceInvestSize > 0) {
/*  882 */         Save_ProvinceInvest save_ProvinceInvest = new Save_ProvinceInvest();
/*  883 */         save_ProvinceInvest.p = b;
/*      */         
/*  885 */         for (byte b1 = 0; b1 < (Game.getProvince(b)).iProvinceInvestSize; b1++) {
/*  886 */           save_ProvinceInvest.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceInvestDaysLeft.get(b1)).daysLeft));
/*  887 */           save_ProvinceInvest.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceInvestDaysLeft.get(b1)).investTime));
/*      */         } 
/*      */         
/*  890 */         arrayList.add(save_ProvinceInvest);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  895 */     Json json = SaveManager.getJson();
/*      */     
/*  897 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_InvestEconomy.json");
/*  898 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  900 */     arrayList.clear();
/*  901 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_InvestTax() {
/*  907 */     ArrayList<Save_ProvinceInvest> arrayList = new ArrayList();
/*      */     
/*  909 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  910 */       if (Game.getProvince(b).getCivID() > 0 && 
/*  911 */         (Game.getProvince(b)).iProvinceIncreaseTaxEfficiencySize > 0) {
/*  912 */         Save_ProvinceInvest save_ProvinceInvest = new Save_ProvinceInvest();
/*  913 */         save_ProvinceInvest.p = b;
/*      */         
/*  915 */         for (byte b1 = 0; b1 < (Game.getProvince(b)).iProvinceIncreaseTaxEfficiencySize; b1++) {
/*  916 */           save_ProvinceInvest.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceIncreasTaxEfficiencyDaysLeft.get(b1)).daysLeft));
/*  917 */           save_ProvinceInvest.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceIncreasTaxEfficiencyDaysLeft.get(b1)).investTime));
/*      */         } 
/*      */         
/*  920 */         arrayList.add(save_ProvinceInvest);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  925 */     Json json = SaveManager.getJson();
/*      */     
/*  927 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_InvestTax.json");
/*  928 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  930 */     arrayList.clear();
/*  931 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_InvestManpower() {
/*  937 */     ArrayList<Save_ProvinceInvest> arrayList = new ArrayList();
/*      */     
/*  939 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  940 */       if (Game.getProvince(b).getCivID() > 0 && 
/*  941 */         (Game.getProvince(b)).iProvinceIncreaseManpowerSize > 0) {
/*  942 */         Save_ProvinceInvest save_ProvinceInvest = new Save_ProvinceInvest();
/*  943 */         save_ProvinceInvest.p = b;
/*      */         
/*  945 */         for (byte b1 = 0; b1 < (Game.getProvince(b)).iProvinceIncreaseManpowerSize; b1++) {
/*  946 */           save_ProvinceInvest.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceIncreaseManpowerDaysLeft.get(b1)).daysLeft));
/*  947 */           save_ProvinceInvest.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceIncreaseManpowerDaysLeft.get(b1)).investTime));
/*      */         } 
/*      */         
/*  950 */         arrayList.add(save_ProvinceInvest);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  955 */     Json json = SaveManager.getJson();
/*      */     
/*  957 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_InvestManpower.json");
/*  958 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  960 */     arrayList.clear();
/*  961 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_InvestGrowthRate() {
/*  967 */     ArrayList<Save_ProvinceInvest> arrayList = new ArrayList();
/*      */     
/*  969 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/*  970 */       if (Game.getProvince(b).getCivID() > 0 && 
/*  971 */         (Game.getProvince(b)).iProvinceIncreaseGrowthRateSize > 0) {
/*  972 */         Save_ProvinceInvest save_ProvinceInvest = new Save_ProvinceInvest();
/*  973 */         save_ProvinceInvest.p = b;
/*      */         
/*  975 */         for (byte b1 = 0; b1 < (Game.getProvince(b)).iProvinceIncreaseGrowthRateSize; b1++) {
/*  976 */           save_ProvinceInvest.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceIncreaseGrowthRateDaysLeft.get(b1)).daysLeft));
/*  977 */           save_ProvinceInvest.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceIncreaseGrowthRateDaysLeft.get(b1)).investTime));
/*      */         } 
/*      */         
/*  980 */         arrayList.add(save_ProvinceInvest);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  985 */     Json json = SaveManager.getJson();
/*      */     
/*  987 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_InvestGrowth.json");
/*  988 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/*  990 */     arrayList.clear();
/*  991 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_Infrastructure() {
/*  997 */     ArrayList<Save_ProvinceInvest> arrayList = new ArrayList();
/*      */     
/*  999 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 1000 */       if (Game.getProvince(b).getCivID() > 0 && 
/* 1001 */         (Game.getProvince(b)).iProvinceDevelopInfrastructureSize > 0) {
/* 1002 */         Save_ProvinceInvest save_ProvinceInvest = new Save_ProvinceInvest();
/* 1003 */         save_ProvinceInvest.p = b;
/*      */         
/* 1005 */         for (byte b1 = 0; b1 < (Game.getProvince(b)).iProvinceDevelopInfrastructureSize; b1++) {
/* 1006 */           save_ProvinceInvest.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceDevelopInfrastructureDaysLeft.get(b1)).daysLeft));
/* 1007 */           save_ProvinceInvest.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(b)).provinceDevelopInfrastructureDaysLeft.get(b1)).investTime));
/*      */         } 
/*      */         
/* 1010 */         arrayList.add(save_ProvinceInvest);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1015 */     Json json = SaveManager.getJson();
/*      */     
/* 1017 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_InvestInfrastructure.json");
/* 1018 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1020 */     arrayList.clear();
/* 1021 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_ProvinceInvest_Single
/*      */   {
/*      */     public int p;
/*      */ 
/*      */     
/*      */     public int d;
/*      */ 
/*      */     
/*      */     public int n;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_CoreConstruction() {
/* 1040 */     ArrayList<Save_ProvinceInvest_Single> arrayList = new ArrayList();
/*      */     
/* 1042 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 1043 */       if (Game.getProvince(b).getCivID() > 0 && 
/* 1044 */         (Game.getProvince(b)).coreCreation != null) {
/* 1045 */         Save_ProvinceInvest_Single save_ProvinceInvest_Single = new Save_ProvinceInvest_Single();
/* 1046 */         save_ProvinceInvest_Single.p = b;
/*      */         
/* 1048 */         save_ProvinceInvest_Single.d = (Game.getProvince(b)).coreCreation.daysLeft;
/* 1049 */         save_ProvinceInvest_Single.n = (Game.getProvince(b)).coreCreation.investTime;
/*      */         
/* 1051 */         arrayList.add(save_ProvinceInvest_Single);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1056 */     Json json = SaveManager.getJson();
/*      */     
/* 1058 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_CoreCreation.json");
/* 1059 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1061 */     arrayList.clear();
/* 1062 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_ReligionConversion() {
/* 1068 */     ArrayList<Save_ProvinceInvest_Single> arrayList = new ArrayList();
/*      */     
/* 1070 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 1071 */       if (Game.getProvince(b).getCivID() > 0 && 
/* 1072 */         (Game.getProvince(b)).religionConversion != null) {
/* 1073 */         Save_ProvinceInvest_Single save_ProvinceInvest_Single = new Save_ProvinceInvest_Single();
/* 1074 */         save_ProvinceInvest_Single.p = b;
/*      */         
/* 1076 */         save_ProvinceInvest_Single.d = (Game.getProvince(b)).religionConversion.daysLeft;
/* 1077 */         save_ProvinceInvest_Single.n = (Game.getProvince(b)).religionConversion.investTime;
/*      */         
/* 1079 */         arrayList.add(save_ProvinceInvest_Single);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1084 */     Json json = SaveManager.getJson();
/*      */     
/* 1086 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Conversion.json");
/* 1087 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1089 */     arrayList.clear();
/* 1090 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_WondersConstruction() {
/* 1096 */     ArrayList<Save_ProvinceInvest_Single> arrayList = new ArrayList();
/*      */     
/* 1098 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 1099 */       if (Game.getProvince(b).getCivID() > 0 && 
/* 1100 */         (Game.getProvince(b)).wonderConstruction != null) {
/* 1101 */         Save_ProvinceInvest_Single save_ProvinceInvest_Single = new Save_ProvinceInvest_Single();
/* 1102 */         save_ProvinceInvest_Single.p = b;
/*      */         
/* 1104 */         save_ProvinceInvest_Single.d = (Game.getProvince(b)).wonderConstruction.daysLeft;
/* 1105 */         save_ProvinceInvest_Single.n = (Game.getProvince(b)).wonderConstruction.investTime;
/*      */         
/* 1107 */         arrayList.add(save_ProvinceInvest_Single);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1112 */     Json json = SaveManager.getJson();
/*      */     
/* 1114 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_WonderConstruction.json");
/* 1115 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1117 */     arrayList.clear();
/* 1118 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Provinces_ArmyDivision
/*      */   {
/*      */     public String k;
/*      */ 
/*      */     
/* 1128 */     public List<SaveGameManager.Save_Provinces_ArmyRegiment> r = new ArrayList<>();
/*      */ 
/*      */     
/*      */     public int c;
/*      */ 
/*      */     
/*      */     public int p;
/*      */ 
/*      */     
/*      */     public ArmyGeneral g;
/*      */ 
/*      */     
/*      */     public boolean t;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Provinces_ArmyRegiment
/*      */   {
/*      */     public String k;
/*      */     
/*      */     public int u;
/*      */     
/*      */     public int a;
/*      */     
/*      */     public int n;
/*      */     
/*      */     public float m;
/*      */ 
/*      */     
/*      */     public Save_Provinces_ArmyRegiment() {}
/*      */ 
/*      */     
/*      */     public Save_Provinces_ArmyRegiment(ArmyRegiment param1ArmyRegiment) {
/* 1162 */       this.k = param1ArmyRegiment.key;
/* 1163 */       this.u = param1ArmyRegiment.uID;
/* 1164 */       this.a = param1ArmyRegiment.aID;
/* 1165 */       this.n = param1ArmyRegiment.num;
/* 1166 */       this.m = param1ArmyRegiment.mo;
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void Save_Provinces_Data_Armies_MoreFiles(int paramInt) {
/* 1171 */     ArrayList<Save_Provinces_ArmyDivision> arrayList = new ArrayList();
/*      */     
/* 1173 */     for (int i = paramInt * GameValues.value.SAVE_PROVINCES_ARMIES_PER_FILE, j = Math.min(Game.getProvincesSize(), (paramInt + 1) * GameValues.value.SAVE_PROVINCES_ARMIES_PER_FILE); i < j; i++) {
/* 1174 */       if (Game.getProvince(i).getArmySize() > 0) {
/* 1175 */         for (byte b = 0; b < Game.getProvince(i).getArmySize(); b++) {
/* 1176 */           Save_Provinces_ArmyDivision save_Provinces_ArmyDivision = new Save_Provinces_ArmyDivision();
/*      */           
/* 1178 */           save_Provinces_ArmyDivision.k = (Game.getProvince(i).getArmy(b)).key;
/*      */           
/* 1180 */           for (byte b1 = 0; b1 < (Game.getProvince(i).getArmy(b)).iArmyRegimentSize; b1++) {
/* 1181 */             save_Provinces_ArmyDivision.r.add(new Save_Provinces_ArmyRegiment((Game.getProvince(i).getArmy(b)).lArmyRegiment.get(b1)));
/*      */           }
/*      */           
/* 1184 */           save_Provinces_ArmyDivision.c = (Game.getProvince(i).getArmy(b)).civID;
/* 1185 */           save_Provinces_ArmyDivision.p = (Game.getProvince(i).getArmy(b)).provinceID;
/*      */           
/* 1187 */           save_Provinces_ArmyDivision.g = (Game.getProvince(i).getArmy(b)).armyGeneral;
/* 1188 */           save_Provinces_ArmyDivision.t = (Game.getProvince(i).getArmy(b)).inRetreat;
/*      */           
/* 1190 */           arrayList.add(save_Provinces_ArmyDivision);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/* 1195 */     Json json = SaveManager.getJson();
/*      */     
/* 1197 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Armies_" + paramInt + ".json");
/* 1198 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1200 */     arrayList.clear();
/* 1201 */     arrayList = null;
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
/*      */   public static final void Save_Civ_Data_NukeProduction() {
/* 1276 */     ArrayList<Save_ProvinceInvest> arrayList = new ArrayList();
/*      */     
/* 1278 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1279 */       if (Game.getCiv(b).getNumOfProvinces() > 0 && 
/* 1280 */         (Game.getCiv(b)).iNukesSize > 0) {
/* 1281 */         Save_ProvinceInvest save_ProvinceInvest = new Save_ProvinceInvest();
/* 1282 */         save_ProvinceInvest.p = b;
/*      */         
/* 1284 */         for (byte b1 = 0; b1 < (Game.getCiv(b)).iNukesSize; b1++) {
/* 1285 */           save_ProvinceInvest.d.add(Integer.valueOf(((ProvinceInvest)(Game.getCiv(b)).nukesDaysLeft.get(b1)).daysLeft));
/* 1286 */           save_ProvinceInvest.n.add(Integer.valueOf(((ProvinceInvest)(Game.getCiv(b)).nukesDaysLeft.get(b1)).investTime));
/*      */         } 
/*      */         
/* 1289 */         arrayList.add(save_ProvinceInvest);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1294 */     Json json = SaveManager.getJson();
/*      */     
/* 1296 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/NukesProduction.json");
/* 1297 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1299 */     arrayList.clear();
/* 1300 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_UnlockedTechnologies
/*      */   {
/*      */     public int a;
/*      */ 
/*      */     
/* 1310 */     public List<Integer> u = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_UnlockedTechnologies() {
/* 1314 */     ArrayList<Save_Civ_UnlockedTechnologies> arrayList = new ArrayList();
/*      */     
/* 1316 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1317 */       Save_Civ_UnlockedTechnologies save_Civ_UnlockedTechnologies = new Save_Civ_UnlockedTechnologies();
/*      */       
/* 1319 */       save_Civ_UnlockedTechnologies.a = TechnologyTree.iTechnologySize; int i;
/* 1320 */       for (i = 0; i < TechnologyTree.iTechnologySize; i++) {
/* 1321 */         if (!Game.getCiv(b).getTechResearched(i)) {
/* 1322 */           save_Civ_UnlockedTechnologies.a = i;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/* 1327 */       for (i = save_Civ_UnlockedTechnologies.a; i < TechnologyTree.iTechnologySize; i++) {
/* 1328 */         if (Game.getCiv(b).getTechResearched(i)) {
/* 1329 */           save_Civ_UnlockedTechnologies.u.add(Integer.valueOf(i));
/*      */         }
/*      */       } 
/*      */       
/* 1333 */       arrayList.add(save_Civ_UnlockedTechnologies);
/*      */     } 
/*      */     
/* 1336 */     Json json = SaveManager.getJson();
/*      */     
/* 1338 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/UnlockedTechnologies.json");
/* 1339 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1341 */     arrayList.clear();
/* 1342 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_ResearchProgress
/*      */   {
/* 1351 */     public List<Integer> t = new ArrayList<>();
/*      */ 
/*      */     
/* 1354 */     public List<Integer> p = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_ResearchProgress() {
/* 1358 */     ArrayList<Save_Civ_ResearchProgress> arrayList = new ArrayList();
/*      */     
/* 1360 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1361 */       Save_Civ_ResearchProgress save_Civ_ResearchProgress = new Save_Civ_ResearchProgress(); byte b1;
/*      */       int i;
/* 1363 */       for (b1 = 0, i = (Game.getCiv(b)).lResearching.size(); b1 < i; b1++) {
/* 1364 */         save_Civ_ResearchProgress.t.add(Integer.valueOf(((TechnologyResearch)(Game.getCiv(b)).lResearching.get(b1)).iTechID));
/* 1365 */         save_Civ_ResearchProgress.p.add(Integer.valueOf((int)(((TechnologyResearch)(Game.getCiv(b)).lResearching.get(b1)).fProgress * 1000.0F)));
/*      */       } 
/*      */       
/* 1368 */       arrayList.add(save_Civ_ResearchProgress);
/*      */     } 
/*      */     
/* 1371 */     Json json = SaveManager.getJson();
/*      */     
/* 1373 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/ResearchProgress.json");
/* 1374 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1376 */     arrayList.clear();
/* 1377 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_Laws
/*      */   {
/* 1384 */     public List<Integer> l = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_Laws() {
/* 1388 */     ArrayList<Save_Civ_Laws> arrayList = new ArrayList();
/*      */     
/* 1390 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1391 */       Save_Civ_Laws save_Civ_Laws = new Save_Civ_Laws(); byte b1;
/*      */       int i;
/* 1393 */       for (b1 = 0, i = (Game.getCiv(b)).laws.size(); b1 < i; b1++) {
/* 1394 */         save_Civ_Laws.l.add((Game.getCiv(b)).laws.get(b1));
/*      */       }
/*      */       
/* 1397 */       arrayList.add(save_Civ_Laws);
/*      */     } 
/*      */     
/* 1400 */     Json json = SaveManager.getJson();
/*      */     
/* 1402 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Laws.json");
/* 1403 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1405 */     arrayList.clear();
/* 1406 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_RecruitArmy
/*      */   {
/*      */     public int c;
/*      */     
/* 1415 */     public List<ArmyRecruit> a = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_RecruitingArmy() {
/* 1419 */     ArrayList<Save_Civ_RecruitArmy> arrayList = new ArrayList();
/*      */     
/* 1421 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1422 */       if ((Game.getCiv(b)).iArmyRecruitSize > 0) {
/* 1423 */         Save_Civ_RecruitArmy save_Civ_RecruitArmy = new Save_Civ_RecruitArmy();
/*      */         
/* 1425 */         save_Civ_RecruitArmy.c = b;
/*      */         
/* 1427 */         for (byte b1 = 0; b1 < (Game.getCiv(b)).iArmyRecruitSize; b1++) {
/* 1428 */           for (byte b2 = 0; b2 < ((ArrayList)(Game.getCiv(b)).lArmyRecruit.get(b1)).size(); b2++) {
/* 1429 */             save_Civ_RecruitArmy.a.add(((ArrayList<ArmyRecruit>)(Game.getCiv(b)).lArmyRecruit.get(b1)).get(b2));
/*      */           }
/*      */         } 
/*      */         
/* 1433 */         arrayList.add(save_Civ_RecruitArmy);
/*      */       } 
/*      */     } 
/*      */     
/* 1437 */     Json json = SaveManager.getJson();
/*      */     
/* 1439 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/RecruitArmy.json");
/* 1440 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1442 */     arrayList.clear();
/* 1443 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_RecruitArmyCreate
/*      */   {
/*      */     public int c;
/*      */     
/* 1452 */     public List<String> k = new ArrayList<>();
/* 1453 */     public List<Integer> p = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_RecruitArmyCreate() {
/* 1457 */     ArrayList<Save_Civ_RecruitArmyCreate> arrayList = new ArrayList();
/*      */     
/* 1459 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1460 */       if ((Game.getCiv(b)).lCreateNewArmy.size() > 0) {
/* 1461 */         Save_Civ_RecruitArmyCreate save_Civ_RecruitArmyCreate = new Save_Civ_RecruitArmyCreate();
/*      */         
/* 1463 */         save_Civ_RecruitArmyCreate.c = b;
/*      */         
/* 1465 */         for (Map.Entry entry : (Game.getCiv(b)).lCreateNewArmy.entrySet()) {
/* 1466 */           save_Civ_RecruitArmyCreate.k.add((String)entry.getKey());
/* 1467 */           save_Civ_RecruitArmyCreate.p.add((Integer)entry.getValue());
/*      */         } 
/*      */         
/* 1470 */         arrayList.add(save_Civ_RecruitArmyCreate);
/*      */       } 
/*      */     } 
/*      */     
/* 1474 */     Json json = SaveManager.getJson();
/*      */     
/* 1476 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/RecruitArmyCreate.json");
/* 1477 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1479 */     arrayList.clear();
/* 1480 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_UnlockedAdvantages
/*      */   {
/* 1487 */     public List<Integer> a = new ArrayList<>();
/*      */ 
/*      */     
/* 1490 */     public List<Integer> l = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_UnlockedAdvantages() {
/* 1494 */     ArrayList<Save_Civ_UnlockedAdvantages> arrayList = new ArrayList();
/*      */     
/* 1496 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1497 */       Save_Civ_UnlockedAdvantages save_Civ_UnlockedAdvantages = new Save_Civ_UnlockedAdvantages();
/*      */       
/* 1499 */       for (byte b1 = 0; b1 < (Game.getCiv(b)).iAdvantagesSize; b1++) {
/* 1500 */         save_Civ_UnlockedAdvantages.a.add(Integer.valueOf(((CivilizationLegacy)(Game.getCiv(b)).lAdvantages.get(b1)).id));
/* 1501 */         save_Civ_UnlockedAdvantages.l.add(Integer.valueOf(((CivilizationLegacy)(Game.getCiv(b)).lAdvantages.get(b1)).lvl));
/*      */       } 
/*      */       
/* 1504 */       arrayList.add(save_Civ_UnlockedAdvantages);
/*      */     } 
/*      */     
/* 1507 */     Json json = SaveManager.getJson();
/*      */     
/* 1509 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Advantages.json");
/* 1510 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1512 */     arrayList.clear();
/* 1513 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Map_Data_Plagues() {
/* 1519 */     Json json = SaveManager.getJson();
/*      */     
/* 1521 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Plagues.json");
/* 1522 */     fileHandle.writeString(json.toJson(PlagueManager.activePlagues), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Province_Plague
/*      */   {
/*      */     public int p;
/*      */     
/*      */     public ProvincePlague l;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_Plagues() {
/* 1536 */     ArrayList<Save_Province_Plague> arrayList = new ArrayList();
/*      */     
/* 1538 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 1539 */       if ((Game.getProvince(b)).provincePlague != null) {
/* 1540 */         Save_Province_Plague save_Province_Plague = new Save_Province_Plague();
/*      */         
/* 1542 */         save_Province_Plague.p = b;
/* 1543 */         save_Province_Plague.l = (Game.getProvince(b)).provincePlague;
/*      */         
/* 1545 */         arrayList.add(save_Province_Plague);
/*      */       } 
/*      */     } 
/*      */     
/* 1549 */     Json json = SaveManager.getJson();
/*      */     
/* 1551 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Provinces_Plagues.json");
/* 1552 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1554 */     arrayList.clear();
/* 1555 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_Ruler
/*      */   {
/*      */     public String n;
/*      */ 
/*      */     
/*      */     public String a;
/*      */ 
/*      */     
/*      */     public boolean k;
/*      */ 
/*      */     
/*      */     public int d;
/*      */ 
/*      */     
/*      */     public int m;
/*      */ 
/*      */     
/*      */     public int y;
/*      */     
/*      */     public boolean r;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_Rulers() {
/* 1584 */     Json json = SaveManager.getJson();
/*      */     
/* 1586 */     ArrayList<Save_Civ_Ruler> arrayList = new ArrayList();
/*      */     
/* 1588 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1589 */       Save_Civ_Ruler save_Civ_Ruler = new Save_Civ_Ruler();
/*      */       
/* 1591 */       if ((Game.getCiv(b)).ruler == null) {
/* 1592 */         save_Civ_Ruler = null;
/*      */       } else {
/*      */         
/* 1595 */         save_Civ_Ruler.n = (Game.getCiv(b)).ruler.Name;
/*      */         
/* 1597 */         save_Civ_Ruler.a = (Game.getCiv(b)).ruler.ImageID;
/* 1598 */         save_Civ_Ruler.k = (Game.getCiv(b)).ruler.kingImage;
/* 1599 */         save_Civ_Ruler.d = (Game.getCiv(b)).ruler.BornDay;
/* 1600 */         save_Civ_Ruler.m = (Game.getCiv(b)).ruler.BornMonth;
/* 1601 */         save_Civ_Ruler.y = (Game.getCiv(b)).ruler.BornYear;
/*      */         
/* 1603 */         save_Civ_Ruler.r = (Game.getCiv(b)).ruler.isRandom;
/*      */       } 
/*      */       
/* 1606 */       arrayList.add(save_Civ_Ruler);
/*      */     } 
/*      */     
/* 1609 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Rulers.json");
/* 1610 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1612 */     arrayList.clear();
/* 1613 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_RulersBonuses() {
/* 1617 */     Json json = SaveManager.getJson();
/* 1618 */     json.setSerializer(CivilizationBonuses.class, (Json.Serializer)new CivilizationBonusesSerializer());
/*      */     
/* 1620 */     ArrayList<CivilizationBonuses> arrayList = new ArrayList();
/*      */     
/* 1622 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1623 */       Save_Civ_Ruler save_Civ_Ruler = new Save_Civ_Ruler();
/*      */       
/* 1625 */       if ((Game.getCiv(b)).ruler == null) {
/* 1626 */         arrayList.add(null);
/*      */       } else {
/*      */         
/* 1629 */         arrayList.add((Game.getCiv(b)).ruler.rulerBonuses);
/*      */       } 
/*      */     } 
/*      */     
/* 1633 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/RulersBonuses.json");
/* 1634 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1636 */     arrayList.clear();
/* 1637 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_Advisor
/*      */   {
/*      */     public String n;
/*      */ 
/*      */     
/*      */     public int y;
/*      */ 
/*      */     
/*      */     public int m;
/*      */ 
/*      */     
/*      */     public int d;
/*      */ 
/*      */     
/*      */     public String g;
/*      */ 
/*      */     
/*      */     public int e;
/*      */ 
/*      */     
/*      */     public int l;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsAdm() {
/* 1668 */     Json json = SaveManager.getJson();
/*      */     
/* 1670 */     ArrayList<Save_Civ_Advisor> arrayList = new ArrayList();
/*      */     
/* 1672 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1673 */       Save_Civ_Advisor save_Civ_Advisor = new Save_Civ_Advisor();
/*      */       
/* 1675 */       if ((Game.getCiv(b)).advisorAdministration.sName == null) {
/* 1676 */         save_Civ_Advisor = null;
/*      */       } else {
/*      */         
/* 1679 */         save_Civ_Advisor.n = (Game.getCiv(b)).advisorAdministration.sName;
/*      */         
/* 1681 */         save_Civ_Advisor.y = (Game.getCiv(b)).advisorAdministration.iYearOfBirth;
/* 1682 */         save_Civ_Advisor.m = (Game.getCiv(b)).advisorAdministration.iMonthOfBirth;
/* 1683 */         save_Civ_Advisor.d = (Game.getCiv(b)).advisorAdministration.iDayOfBirth;
/*      */         
/* 1685 */         save_Civ_Advisor.g = (Game.getCiv(b)).advisorAdministration.sIMG;
/* 1686 */         save_Civ_Advisor.e = (Game.getCiv(b)).advisorAdministration.imageID;
/*      */         
/* 1688 */         save_Civ_Advisor.l = (Game.getCiv(b)).advisorAdministration.iLevel;
/*      */       } 
/*      */       
/* 1691 */       arrayList.add(save_Civ_Advisor);
/*      */     } 
/*      */     
/* 1694 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AdvisorAdministration.json");
/* 1695 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1697 */     arrayList.clear();
/* 1698 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsAdmBonuses() {
/* 1702 */     Json json = SaveManager.getJson();
/* 1703 */     json.setSerializer(Advisor.class, (Json.Serializer)new AdvisorSerializer());
/*      */     
/* 1705 */     ArrayList<Advisor> arrayList = new ArrayList();
/*      */     
/* 1707 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1708 */       Save_Civ_Ruler save_Civ_Ruler = new Save_Civ_Ruler();
/*      */       
/* 1710 */       if ((Game.getCiv(b)).advisorAdministration.sName == null) {
/* 1711 */         arrayList.add(null);
/*      */       } else {
/*      */         
/* 1714 */         arrayList.add((Game.getCiv(b)).advisorAdministration);
/*      */       } 
/*      */     } 
/*      */     
/* 1718 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AdvisorAdministrationBonuses.json");
/* 1719 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1721 */     arrayList.clear();
/* 1722 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsEconomy() {
/* 1728 */     Json json = SaveManager.getJson();
/*      */     
/* 1730 */     ArrayList<Save_Civ_Advisor> arrayList = new ArrayList();
/*      */     
/* 1732 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1733 */       Save_Civ_Advisor save_Civ_Advisor = new Save_Civ_Advisor();
/*      */       
/* 1735 */       if ((Game.getCiv(b)).advisorEconomy.sName == null) {
/* 1736 */         save_Civ_Advisor = null;
/*      */       } else {
/*      */         
/* 1739 */         save_Civ_Advisor.n = (Game.getCiv(b)).advisorEconomy.sName;
/*      */         
/* 1741 */         save_Civ_Advisor.y = (Game.getCiv(b)).advisorEconomy.iYearOfBirth;
/* 1742 */         save_Civ_Advisor.m = (Game.getCiv(b)).advisorEconomy.iMonthOfBirth;
/* 1743 */         save_Civ_Advisor.d = (Game.getCiv(b)).advisorEconomy.iDayOfBirth;
/*      */         
/* 1745 */         save_Civ_Advisor.g = (Game.getCiv(b)).advisorEconomy.sIMG;
/* 1746 */         save_Civ_Advisor.e = (Game.getCiv(b)).advisorEconomy.imageID;
/*      */         
/* 1748 */         save_Civ_Advisor.l = (Game.getCiv(b)).advisorEconomy.iLevel;
/*      */       } 
/*      */       
/* 1751 */       arrayList.add(save_Civ_Advisor);
/*      */     } 
/*      */     
/* 1754 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AdvisorEconomy.json");
/* 1755 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1757 */     arrayList.clear();
/* 1758 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsEconomyBonuses() {
/* 1762 */     Json json = SaveManager.getJson();
/* 1763 */     json.setSerializer(Advisor.class, (Json.Serializer)new AdvisorSerializer());
/*      */     
/* 1765 */     ArrayList<Advisor> arrayList = new ArrayList();
/*      */     
/* 1767 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1768 */       Save_Civ_Ruler save_Civ_Ruler = new Save_Civ_Ruler();
/*      */       
/* 1770 */       if ((Game.getCiv(b)).advisorEconomy.sName == null) {
/* 1771 */         arrayList.add(null);
/*      */       } else {
/*      */         
/* 1774 */         arrayList.add((Game.getCiv(b)).advisorEconomy);
/*      */       } 
/*      */     } 
/*      */     
/* 1778 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AdvisorEconomyBonuses.json");
/* 1779 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1781 */     arrayList.clear();
/* 1782 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsInnovation() {
/* 1788 */     Json json = SaveManager.getJson();
/*      */     
/* 1790 */     ArrayList<Save_Civ_Advisor> arrayList = new ArrayList();
/*      */     
/* 1792 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1793 */       Save_Civ_Advisor save_Civ_Advisor = new Save_Civ_Advisor();
/*      */       
/* 1795 */       if ((Game.getCiv(b)).advisorTechnology.sName == null) {
/* 1796 */         save_Civ_Advisor = null;
/*      */       } else {
/*      */         
/* 1799 */         save_Civ_Advisor.n = (Game.getCiv(b)).advisorTechnology.sName;
/*      */         
/* 1801 */         save_Civ_Advisor.y = (Game.getCiv(b)).advisorTechnology.iYearOfBirth;
/* 1802 */         save_Civ_Advisor.m = (Game.getCiv(b)).advisorTechnology.iMonthOfBirth;
/* 1803 */         save_Civ_Advisor.d = (Game.getCiv(b)).advisorTechnology.iDayOfBirth;
/*      */         
/* 1805 */         save_Civ_Advisor.g = (Game.getCiv(b)).advisorTechnology.sIMG;
/* 1806 */         save_Civ_Advisor.e = (Game.getCiv(b)).advisorTechnology.imageID;
/*      */         
/* 1808 */         save_Civ_Advisor.l = (Game.getCiv(b)).advisorTechnology.iLevel;
/*      */       } 
/*      */       
/* 1811 */       arrayList.add(save_Civ_Advisor);
/*      */     } 
/*      */     
/* 1814 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AdvisorInnovation.json");
/* 1815 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1817 */     arrayList.clear();
/* 1818 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsInnovationBonuses() {
/* 1822 */     Json json = SaveManager.getJson();
/* 1823 */     json.setSerializer(Advisor.class, (Json.Serializer)new AdvisorSerializer());
/*      */     
/* 1825 */     ArrayList<Advisor> arrayList = new ArrayList();
/*      */     
/* 1827 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1828 */       Save_Civ_Ruler save_Civ_Ruler = new Save_Civ_Ruler();
/*      */       
/* 1830 */       if ((Game.getCiv(b)).advisorTechnology.sName == null) {
/* 1831 */         arrayList.add(null);
/*      */       } else {
/*      */         
/* 1834 */         arrayList.add((Game.getCiv(b)).advisorTechnology);
/*      */       } 
/*      */     } 
/*      */     
/* 1838 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AdvisorInnovationBonuses.json");
/* 1839 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1841 */     arrayList.clear();
/* 1842 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsMilitary() {
/* 1848 */     Json json = SaveManager.getJson();
/*      */     
/* 1850 */     ArrayList<Save_Civ_Advisor> arrayList = new ArrayList();
/*      */     
/* 1852 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1853 */       Save_Civ_Advisor save_Civ_Advisor = new Save_Civ_Advisor();
/*      */       
/* 1855 */       if ((Game.getCiv(b)).advisorMilitary.sName == null) {
/* 1856 */         save_Civ_Advisor = null;
/*      */       } else {
/*      */         
/* 1859 */         save_Civ_Advisor.n = (Game.getCiv(b)).advisorMilitary.sName;
/*      */         
/* 1861 */         save_Civ_Advisor.y = (Game.getCiv(b)).advisorMilitary.iYearOfBirth;
/* 1862 */         save_Civ_Advisor.m = (Game.getCiv(b)).advisorMilitary.iMonthOfBirth;
/* 1863 */         save_Civ_Advisor.d = (Game.getCiv(b)).advisorMilitary.iDayOfBirth;
/*      */         
/* 1865 */         save_Civ_Advisor.g = (Game.getCiv(b)).advisorMilitary.sIMG;
/* 1866 */         save_Civ_Advisor.e = (Game.getCiv(b)).advisorMilitary.imageID;
/*      */         
/* 1868 */         save_Civ_Advisor.l = (Game.getCiv(b)).advisorMilitary.iLevel;
/*      */       } 
/*      */       
/* 1871 */       arrayList.add(save_Civ_Advisor);
/*      */     } 
/*      */     
/* 1874 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AdvisorMilitary.json");
/* 1875 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1877 */     arrayList.clear();
/* 1878 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsMilitaryBonuses() {
/* 1882 */     Json json = SaveManager.getJson();
/* 1883 */     json.setSerializer(Advisor.class, (Json.Serializer)new AdvisorSerializer());
/*      */     
/* 1885 */     ArrayList<Advisor> arrayList = new ArrayList();
/*      */     
/* 1887 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1888 */       Save_Civ_Ruler save_Civ_Ruler = new Save_Civ_Ruler();
/*      */       
/* 1890 */       if ((Game.getCiv(b)).advisorMilitary.sName == null) {
/* 1891 */         arrayList.add(null);
/*      */       } else {
/*      */         
/* 1894 */         arrayList.add((Game.getCiv(b)).advisorMilitary);
/*      */       } 
/*      */     } 
/*      */     
/* 1898 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AdvisorMilitaryBonuses.json");
/* 1899 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1901 */     arrayList.clear();
/* 1902 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_GeneralsNotAssigned() {
/* 1908 */     ArrayList<ArmyGeneral> arrayList = new ArrayList();
/*      */     
/* 1910 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1911 */       if (Game.getCiv(b).getNumOfProvinces() > 0 && 
/* 1912 */         Game.getCiv(b).getGeneralsNotAssignedSize() > 0) {
/* 1913 */         for (byte b1 = 0; b1 < Game.getCiv(b).getGeneralsNotAssignedSize(); b1++) {
/* 1914 */           arrayList.add(Game.getCiv(b).getGeneralNotAssigned(b1));
/*      */         }
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1920 */     Json json = SaveManager.getJson();
/*      */     
/* 1922 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/GeneralsNotAssigned.json");
/* 1923 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1925 */     arrayList.clear();
/* 1926 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsData() {
/* 1932 */     Json json = SaveManager.getJson();
/* 1933 */     json.setSerializer(CivilizationEventsData.class, (Json.Serializer)new CivilizationEventsDataSerializer());
/*      */     
/* 1935 */     ArrayList<CivilizationEventsData> arrayList = new ArrayList();
/*      */     
/* 1937 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1938 */       arrayList.add((Game.getCiv(b)).eventsData);
/*      */     }
/*      */     
/* 1941 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/EventsData.json");
/* 1942 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1944 */     arrayList.clear();
/* 1945 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsData2() {
/* 1951 */     Json json = SaveManager.getJson();
/* 1952 */     json.setSerializer(CivilizationEventsData2.class, (Json.Serializer)new CivilizationEventsData2Serializer());
/*      */     
/* 1954 */     ArrayList<CivilizationEventsData2> arrayList = new ArrayList();
/*      */     
/* 1956 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1957 */       arrayList.add((Game.getCiv(b)).eventsData2);
/*      */     }
/*      */     
/* 1960 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/EventsData2.json");
/* 1961 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1963 */     arrayList.clear();
/* 1964 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsData3() {
/* 1970 */     Json json = SaveManager.getJson();
/* 1971 */     json.setSerializer(CivilizationEventsData3.class, (Json.Serializer)new CivilizationEventsData3Serializer());
/*      */     
/* 1973 */     ArrayList<CivilizationEventsData3> arrayList = new ArrayList();
/*      */     
/* 1975 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1976 */       arrayList.add((Game.getCiv(b)).eventsData3);
/*      */     }
/*      */     
/* 1979 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/EventsData3.json");
/* 1980 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 1982 */     arrayList.clear();
/* 1983 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data() {
/* 1989 */     Json json = SaveManager.getJson();
/*      */     
/* 1991 */     ArrayList<CivData> arrayList = new ArrayList();
/*      */     
/* 1993 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 1994 */       arrayList.add((Game.getCiv(b)).civData);
/*      */     }
/*      */     
/* 1997 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Civs.json");
/* 1998 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2000 */     arrayList.clear();
/* 2001 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data2() {
/* 2005 */     Json json = SaveManager.getJson();
/*      */     
/* 2007 */     ArrayList<CivData2> arrayList = new ArrayList();
/*      */     
/* 2009 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2010 */       arrayList.add(new CivData2(b));
/*      */     }
/*      */     
/* 2013 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Civs2.json");
/* 2014 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2016 */     arrayList.clear();
/* 2017 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data3() {
/* 2021 */     Json json = SaveManager.getJson();
/* 2022 */     json.setSerializer(CivData3.class, (Json.Serializer)new CivData3Serializer());
/*      */     
/* 2024 */     ArrayList<CivData3> arrayList = new ArrayList();
/*      */     
/* 2026 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2027 */       arrayList.add((Game.getCiv(b)).civData3);
/*      */     }
/*      */     
/* 2030 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Civs3.json");
/* 2031 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2033 */     arrayList.clear();
/* 2034 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data4() {
/* 2038 */     Json json = SaveManager.getJson();
/* 2039 */     json.setSerializer(CivData4.class, (Json.Serializer)new CivData4Serializer());
/*      */     
/* 2041 */     ArrayList<CivData4> arrayList = new ArrayList();
/*      */     
/* 2043 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2044 */       arrayList.add((Game.getCiv(b)).civData4);
/*      */     }
/*      */     
/* 2047 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Civs4.json");
/* 2048 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2050 */     arrayList.clear();
/* 2051 */     arrayList = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class Save_Civ_TemporaryBonuses
/*      */   {
/* 2057 */     public List<CivilizationBonuses> b = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_TemporaryBonuses() {
/* 2061 */     Json json = SaveManager.getJson();
/* 2062 */     json.setSerializer(CivilizationBonuses.class, (Json.Serializer)new CivilizationBonusesSerializer());
/*      */     
/* 2064 */     ArrayList<Save_Civ_TemporaryBonuses> arrayList = new ArrayList();
/*      */     
/* 2066 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2067 */       Save_Civ_TemporaryBonuses save_Civ_TemporaryBonuses = new Save_Civ_TemporaryBonuses();
/*      */       
/* 2069 */       if ((Game.getCiv(b)).iCivBonusesTemporarySize > 0) {
/* 2070 */         for (byte b1 = 0; b1 < (Game.getCiv(b)).iCivBonusesTemporarySize; b1++) {
/* 2071 */           save_Civ_TemporaryBonuses.b.add((Game.getCiv(b)).civBonusesTemporary.get(b1));
/*      */         }
/*      */       }
/*      */       
/* 2075 */       arrayList.add(save_Civ_TemporaryBonuses);
/*      */     } 
/*      */     
/* 2078 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/BonusesTemp.json");
/* 2079 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2081 */     arrayList.clear();
/* 2082 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsVariables() {
/* 2088 */     Json json = SaveManager.getJson();
/*      */     
/* 2090 */     ArrayList<CivilizationEventsData_Variables> arrayList = new ArrayList(); byte b;
/*      */     int i;
/* 2092 */     for (b = 1, i = (int)Math.floor((Game.getCivsSize() / 2.0F)); b < i; b++) {
/* 2093 */       arrayList.add((Game.getCiv(b)).eventsDataVariables);
/*      */     }
/*      */     
/* 2096 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/EventsVariables.json");
/* 2097 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2099 */     arrayList.clear();
/* 2100 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsVariables2() {
/* 2106 */     Json json = SaveManager.getJson();
/*      */     
/* 2108 */     ArrayList<CivilizationEventsData_Variables> arrayList = new ArrayList();
/*      */     
/* 2110 */     for (int i = (int)Math.floor((Game.getCivsSize() / 2.0F)); i < Game.getCivsSize(); i++) {
/* 2111 */       arrayList.add((Game.getCiv(i)).eventsDataVariables);
/*      */     }
/*      */     
/* 2114 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/EventsVariables2.json");
/* 2115 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2117 */     arrayList.clear();
/* 2118 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_GoldenAges() {
/* 2124 */     Json json = SaveManager.getJson();
/*      */     
/* 2126 */     ArrayList<CivilizationGoldenAge> arrayList = new ArrayList();
/*      */     
/* 2128 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2129 */       arrayList.add((Game.getCiv(b)).goldenAge);
/*      */     }
/*      */     
/* 2132 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/GoldenAge.json");
/* 2133 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2135 */     arrayList.clear();
/* 2136 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_Loan
/*      */   {
/*      */     public int c;
/*      */ 
/*      */     
/*      */     public float l;
/*      */     
/*      */     public float n;
/*      */     
/*      */     public int e;
/*      */ 
/*      */     
/*      */     public Save_Civ_Loan() {}
/*      */ 
/*      */     
/*      */     public Save_Civ_Loan(int param1Int, Loan param1Loan) {
/* 2157 */       this.c = param1Int;
/* 2158 */       this.l = param1Loan.fLoanValue;
/* 2159 */       this.n = param1Loan.fInterestPerMonth;
/* 2160 */       this.e = param1Loan.iExpires_TurnID;
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_Loans() {
/* 2165 */     Json json = SaveManager.getJson();
/*      */     
/* 2167 */     ArrayList<Save_Civ_Loan> arrayList = new ArrayList();
/*      */     
/* 2169 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2170 */       if ((Game.getCiv(b)).iLoansSize > 0) {
/* 2171 */         for (byte b1 = 0; b1 < (Game.getCiv(b)).iLoansSize; b1++) {
/* 2172 */           arrayList.add(new Save_Civ_Loan(b, (Game.getCiv(b)).loans.get(b1)));
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/* 2177 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Loans.json");
/* 2178 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2180 */     arrayList.clear();
/* 2181 */     arrayList = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class Save_Civ_Legacies
/*      */   {
/* 2187 */     public List<CivilizationLegacy> b = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_Legacies() {
/* 2191 */     Json json = SaveManager.getJson();
/*      */     
/* 2193 */     ArrayList<Save_Civ_Legacies> arrayList = new ArrayList();
/*      */     
/* 2195 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2196 */       Save_Civ_Legacies save_Civ_Legacies = new Save_Civ_Legacies();
/*      */       
/* 2198 */       if (Game.getCiv(b).getLegaciesSize() > 0) {
/* 2199 */         for (byte b1 = 0; b1 < Game.getCiv(b).getLegaciesSize(); b1++) {
/* 2200 */           save_Civ_Legacies.b.add(Game.getCiv(b).getCivLegacy(b1));
/*      */         }
/*      */       }
/*      */       
/* 2204 */       arrayList.add(save_Civ_Legacies);
/*      */     } 
/*      */     
/* 2207 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Legacies.json");
/* 2208 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2210 */     arrayList.clear();
/* 2211 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_MoveUnits
/*      */   {
/*      */     public int c;
/*      */ 
/*      */     
/*      */     public String k;
/*      */ 
/*      */     
/*      */     public int f;
/*      */ 
/*      */     
/*      */     public int t;
/*      */     
/*      */     public float m;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_MoveUnits() {
/* 2234 */     Json json = SaveManager.getJson();
/*      */     
/* 2236 */     ArrayList<Save_Civ_MoveUnits> arrayList = new ArrayList();
/*      */     
/* 2238 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2239 */       if (Game.getCiv(b).getMoveUnitsSize() > 0) {
/* 2240 */         for (byte b1 = 0; b1 < Game.getCiv(b).getMoveUnitsSize(); b1++) {
/* 2241 */           Save_Civ_MoveUnits save_Civ_MoveUnits = new Save_Civ_MoveUnits();
/* 2242 */           save_Civ_MoveUnits.c = b;
/*      */           
/* 2244 */           save_Civ_MoveUnits.k = (Game.getCiv(b).getMoveUnits(b1)).key;
/*      */           
/* 2246 */           save_Civ_MoveUnits.f = Game.getCiv(b).getMoveUnits(b1).getFromProvinceID();
/* 2247 */           save_Civ_MoveUnits.t = Game.getCiv(b).getMoveUnits(b1).getToProvinceLastID();
/*      */           
/* 2249 */           save_Civ_MoveUnits.m = (Game.getCiv(b).getMoveUnits(b1)).currentMovementProgressWidth;
/*      */           
/* 2251 */           arrayList.add(save_Civ_MoveUnits);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/* 2256 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/MoveUnits.json");
/* 2257 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2259 */     arrayList.clear();
/* 2260 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Rebels_Data_MoveUnits() {
/* 2266 */     Json json = SaveManager.getJson();
/*      */     
/* 2268 */     ArrayList<Save_Civ_MoveUnits> arrayList = new ArrayList();
/*      */     
/* 2270 */     for (byte b = 0; b < Game.revolutionMoveUnits.iMoveUnitsSize; b++) {
/* 2271 */       Save_Civ_MoveUnits save_Civ_MoveUnits = new Save_Civ_MoveUnits();
/* 2272 */       save_Civ_MoveUnits.c = -1;
/*      */       
/* 2274 */       save_Civ_MoveUnits.k = ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(b)).key;
/*      */       
/* 2276 */       save_Civ_MoveUnits.f = ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(b)).getFromProvinceID();
/* 2277 */       save_Civ_MoveUnits.t = ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(b)).getToProvinceLastID();
/*      */       
/* 2279 */       save_Civ_MoveUnits.m = ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(b)).currentMovementProgressWidth;
/*      */       
/* 2281 */       arrayList.add(save_Civ_MoveUnits);
/*      */     } 
/*      */     
/* 2284 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/RebelsMoveUnits.json");
/* 2285 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2287 */     arrayList.clear();
/* 2288 */     arrayList = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Rebels_Data() {
/* 2292 */     Json json = SaveManager.getJson();
/*      */     
/* 2294 */     json.setElementType(LoadManager.ConfigJson.class, "Data", RevolutionManager.class);
/*      */     
/* 2296 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Rebels.json");
/* 2297 */     fileHandle.writeString(json.toJson(Game.revolutionManager), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Map_Data_Battles() {
/* 2303 */     Json json = SaveManager.getJson();
/*      */     
/* 2305 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/Battles.json");
/* 2306 */     fileHandle.writeString(json.toJson(Game.battleManager.lBattle), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Player_Data() {
/* 2312 */     Json json = SaveManager.getJson();
/*      */     
/* 2314 */     json.setElementType(LoadManager.ConfigJson.class, "Data", PlayerData.class);
/*      */     
/* 2316 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/PlayerData.json");
/* 2317 */     fileHandle.writeString(json.toJson(Game.player.playerData), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Player_Stats() {
/* 2323 */     Json json = SaveManager.getJson();
/*      */     
/* 2325 */     json.setElementType(LoadManager.ConfigJson.class, "Data", PlayerStats.class);
/*      */     
/* 2327 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/PlayerStats.json");
/* 2328 */     fileHandle.writeString(json.toJson(Game.player.playerStats), false);
/*      */   }
/*      */   
/*      */   public static final void Save_Player_Stats2() {
/* 2332 */     Json json = SaveManager.getJson();
/*      */     
/* 2334 */     json.setElementType(LoadManager.ConfigJson.class, "Data", PlayerStats2.class);
/*      */     
/* 2336 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/PlayerStats2.json");
/* 2337 */     fileHandle.writeString(json.toJson(Game.player.playerStats2), false);
/*      */   }
/*      */   
/*      */   public static final void Save_Player_Stats3() {
/* 2341 */     Json json = SaveManager.getJson();
/*      */     
/* 2343 */     json.setElementType(LoadManager.ConfigJson.class, "Data", PlayerStats3.class);
/*      */     
/* 2345 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/PlayerStats3.json");
/* 2346 */     fileHandle.writeString(json.toJson(Game.player.playerStats3), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Map_AlliancesSpecial() {
/* 2352 */     Json json = SaveManager.getJson();
/*      */     
/* 2354 */     json.setElementType(LoadManager.ConfigJson.class, "Data", Alliance.class);
/*      */     
/* 2356 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AllianceSpecial.json");
/* 2357 */     fileHandle.writeString(json.toJson(Game.alliancesSpecial), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_AI_Merge
/*      */   {
/*      */     public int c;
/*      */ 
/*      */     
/*      */     public AI_Merge a;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AI_Merge() {
/* 2373 */     ArrayList<Save_Civ_AI_Merge> arrayList = new ArrayList();
/*      */     
/* 2375 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2376 */       if ((Game.getCiv(b)).aiMerge.aiMergeTasks.size() > 0) {
/* 2377 */         Save_Civ_AI_Merge save_Civ_AI_Merge = new Save_Civ_AI_Merge();
/*      */         
/* 2379 */         save_Civ_AI_Merge.c = b;
/* 2380 */         save_Civ_AI_Merge.a = (Game.getCiv(b)).aiMerge;
/*      */         
/* 2382 */         arrayList.add(save_Civ_AI_Merge);
/*      */       } 
/*      */     } 
/*      */     
/* 2386 */     Json json = SaveManager.getJson();
/*      */     
/* 2388 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AI_Merge.json");
/* 2389 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2391 */     arrayList.clear();
/* 2392 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_AI_CreateNewArmy
/*      */   {
/*      */     public int c;
/*      */ 
/*      */     
/*      */     public AI_Civ_CreateNewArmy a;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AI_CreateNewArmy() {
/* 2407 */     ArrayList<Save_Civ_AI_CreateNewArmy> arrayList = new ArrayList();
/*      */     
/* 2409 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2410 */       if ((Game.getCiv(b)).aiCivCreateNewArmy.cNA.size() > 0) {
/* 2411 */         Save_Civ_AI_CreateNewArmy save_Civ_AI_CreateNewArmy = new Save_Civ_AI_CreateNewArmy();
/*      */         
/* 2413 */         save_Civ_AI_CreateNewArmy.c = b;
/* 2414 */         save_Civ_AI_CreateNewArmy.a = (Game.getCiv(b)).aiCivCreateNewArmy;
/*      */         
/* 2416 */         arrayList.add(save_Civ_AI_CreateNewArmy);
/*      */       } 
/*      */     } 
/*      */     
/* 2420 */     Json json = SaveManager.getJson();
/*      */     
/* 2422 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AI_CreateNewArmy.json");
/* 2423 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2425 */     arrayList.clear();
/* 2426 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AI_Diplomacy() {
/* 2432 */     ArrayList<AI_CivDiplomacy> arrayList = new ArrayList();
/*      */     
/* 2434 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 2435 */       arrayList.add((Game.getCiv(b)).aiCivDiplomacy);
/*      */     }
/*      */     
/* 2438 */     Json json = SaveManager.getJson();
/*      */     
/* 2440 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AI_Diplomacy.json");
/* 2441 */     fileHandle.writeString(json.toJson(arrayList), false);
/*      */     
/* 2443 */     arrayList.clear();
/* 2444 */     arrayList = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AI_Budget() {
/* 2450 */     Json json = SaveManager.getJson();
/*      */     
/* 2452 */     FileHandle fileHandle = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/AI_Budget.json");
/* 2453 */     fileHandle.writeString(json.toJson(AI_Manager.aiBudget), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void deleteFile(String paramString) {
/*      */     try {
/* 2460 */       if (Gdx.files.local(paramString).exists()) {
/* 2461 */         Gdx.files.local(paramString).delete();
/*      */       }
/* 2463 */     } catch (Exception exception) {
/* 2464 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/* 2468 */       if (Gdx.files.internal(paramString).exists()) {
/* 2469 */         Gdx.files.internal(paramString).delete();
/*      */       }
/* 2471 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/* 2475 */     if (FileManager.IS_MAC) {
/*      */       try {
/* 2477 */         if (Gdx.files.external(paramString).exists()) {
/* 2478 */           Gdx.files.external(paramString).delete();
/*      */         }
/* 2480 */       } catch (Exception exception) {}
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void deleteSavedGame(String paramString, boolean paramBoolean) {
/*      */     try {
/* 2489 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Details.json");
/*      */       
/* 2491 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data.json");
/* 2492 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data2.json");
/* 2493 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data3.json");
/* 2494 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data4.json");
/* 2495 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data5.json");
/* 2496 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data6.json");
/* 2497 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data7.json");
/* 2498 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data8.json");
/* 2499 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data9.json");
/* 2500 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Data10.json");
/*      */       
/* 2502 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Population.json");
/*      */       byte b;
/* 2504 */       for (b = 0; b < 'Ϩ'; b++) {
/* 2505 */         if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Buildings_" + b + ".json").exists()) {
/* 2506 */           deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Buildings_" + b + ".json");
/*      */         }
/*      */       } 
/*      */       
/* 2510 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_BuildingsConstruction.json");
/*      */       
/* 2512 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_InvestEconomy.json");
/* 2513 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_InvestTax.json");
/* 2514 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_InvestManpower.json");
/* 2515 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_InvestGrowth.json");
/* 2516 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_InvestInfrastructure.json");
/*      */       
/* 2518 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_CoreCreation.json");
/* 2519 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Conversion.json");
/* 2520 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_WonderConstruction.json");
/*      */       
/* 2522 */       for (b = 0; b < 'Ϩ'; b++) {
/* 2523 */         if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Armies_" + b + ".json").exists()) {
/* 2524 */           deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Armies_" + b + ".json");
/*      */         }
/*      */       } 
/*      */       
/* 2528 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Provinces_Plagues.json");
/*      */ 
/*      */       
/* 2531 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/PlayerData.json");
/* 2532 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/PlayerStats.json");
/* 2533 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/PlayerStats2.json");
/* 2534 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/PlayerStats3.json");
/*      */ 
/*      */ 
/*      */       
/* 2538 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/UnlockedTechnologies.json");
/* 2539 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/ResearchProgress.json");
/* 2540 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Advantages.json");
/* 2541 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Laws.json");
/* 2542 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/RecruitArmy.json");
/* 2543 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/RecruitArmyCreate.json");
/*      */       
/* 2545 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/NukesProduction.json");
/*      */       
/* 2547 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Rulers.json");
/* 2548 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/RulersBonuses.json");
/*      */       
/* 2550 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AdvisorAdministration.json");
/* 2551 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AdvisorAdministrationBonuses.json");
/*      */       
/* 2553 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AdvisorEconomy.json");
/* 2554 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AdvisorEconomyBonuses.json");
/*      */       
/* 2556 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AdvisorInnovation.json");
/* 2557 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AdvisorInnovationBonuses.json");
/*      */       
/* 2559 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AdvisorMilitary.json");
/* 2560 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AdvisorMilitaryBonuses.json");
/*      */       
/* 2562 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/GeneralsNotAssigned.json");
/*      */       
/* 2564 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/EventsVariables.json");
/* 2565 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/EventsVariables2.json");
/*      */       
/* 2567 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Civs.json");
/* 2568 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Civs2.json");
/* 2569 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Civs3.json");
/* 2570 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Civs4.json");
/*      */       
/* 2572 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/EventsData.json");
/* 2573 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/EventsData2.json");
/* 2574 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/EventsData3.json");
/*      */       
/* 2576 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/BonusesTemp.json");
/*      */       
/* 2578 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/GoldenAge.json");
/* 2579 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Loans.json");
/* 2580 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Legacies.json");
/*      */       
/* 2582 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/MoveUnits.json");
/*      */       
/* 2584 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Battles.json");
/*      */       
/* 2586 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Plagues.json");
/*      */       
/* 2588 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Relations.json");
/* 2589 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Relations2.json");
/* 2590 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Alliances.json");
/* 2591 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Guarantee.json");
/* 2592 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Defensive.json");
/* 2593 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Trcues.json");
/* 2594 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/NonAggression.json");
/* 2595 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/MilitaryAccess.json");
/* 2596 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AllianceSpecial.json");
/* 2597 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Rivals.json");
/* 2598 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/RelationsImprove.json");
/* 2599 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/RelationsDamage.json");
/* 2600 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Vassals.json");
/* 2601 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/StrategicCanals.json");
/*      */       
/* 2603 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Wars.json");
/*      */       
/* 2605 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AI_Merge.json");
/* 2606 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AI_CreateNewArmy.json");
/* 2607 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AI_Diplomacy.json");
/* 2608 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/AI_Budget.json");
/*      */       
/* 2610 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/Rebels.json");
/* 2611 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString + "/RebelsMoveUnits.json");
/*      */       
/* 2613 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + paramString);
/*      */     
/*      */     }
/* 2616 */     catch (Exception exception) {
/* 2617 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/* 2622 */       if (paramBoolean) {
/*      */         FileHandle fileHandle;
/*      */         
/* 2625 */         if (FileManager.IS_MAC) {
/* 2626 */           fileHandle = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         }
/* 2628 */         else if (CFG.readLocalFiles()) {
/* 2629 */           fileHandle = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         } else {
/*      */           
/* 2632 */           fileHandle = Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         } 
/*      */         
/* 2635 */         if (fileHandle.exists()) {
/* 2636 */           String[] arrayOfString = fileHandle.readString().split(";");
/*      */           
/* 2638 */           if (arrayOfString.length > 1) {
/* 2639 */             String str = "";
/*      */             
/* 2641 */             for (byte b = 0; b < arrayOfString.length; b++) {
/* 2642 */               if (!arrayOfString[b].equals(paramString)) {
/* 2643 */                 str = str + str + ";";
/*      */               }
/*      */             } 
/*      */             
/* 2647 */             FileHandle fileHandle1 = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/* 2648 */             fileHandle1.writeString(str, false);
/*      */           
/*      */           }
/* 2651 */           else if (Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").exists()) {
/* 2652 */             Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").delete();
/* 2653 */           } else if (Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").exists()) {
/* 2654 */             Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").delete();
/* 2655 */           } else if (Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").exists()) {
/* 2656 */             Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").delete();
/*      */           }
/*      */         
/*      */         } 
/*      */       } 
/* 2661 */     } catch (Exception exception) {
/* 2662 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\SaveGameManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */