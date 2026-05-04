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
/*      */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
/*      */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalSaveData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats3;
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
/*   78 */   public static String saveKey = "SAVE_KEY";
/*   79 */   public static String deleteSavedGameKey = "";
/*      */ 
/*      */ 
/*      */   
/*   83 */   public static int AUTO_SAVE_LAST_TURN_ID = 0;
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
/*  190 */     public int HOURS_PER_TURN = 24;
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
/*      */     FileHandle file;
/*  204 */     SaveDetails saveDetails = new SaveDetails();
/*      */     
/*  206 */     saveDetails.sCivTag = Game.getCiv(Game.player.iCivID).getCivTag();
/*      */     
/*  208 */     saveDetails.iTurnID = Game_Calendar.TURN_ID;
/*  209 */     saveDetails.iDay = Game_Calendar.currentDay;
/*  210 */     saveDetails.iMonth = Game_Calendar.currentMonth;
/*  211 */     saveDetails.iYear = Game_Calendar.currentYear;
/*  212 */     saveDetails.time = System.currentTimeMillis();
/*      */     
/*  214 */     saveDetails.scenarioTAG = Game.mapScenarios.sActiveScenarioTag;
/*      */     
/*  216 */     saveDetails.DIFFICULTY = Game.difficultyID;
/*  217 */     saveDetails.FOG_OF_WAR = Game.FOG_OF_WAR;
/*  218 */     saveDetails.SPECTATOR_MODE = Game.SPECTATOR_MODE;
/*  219 */     saveDetails.SANDBOX = Game.SANDBOX;
/*  220 */     saveDetails.ENABLE_CALL_VASSALS = Game.ENABLE_CALL_VASSALS;
/*  221 */     saveDetails.SCENARIO_EVENTS = Game.SCENARIO_EVENTS;
/*  222 */     saveDetails.HOURS_PER_TURN = Game.HOURS_PER_TURN;
/*  223 */     saveDetails.AI_AGGRESSIVENESS = Game.aiAggressivnes;
/*      */ 
/*      */     
/*  226 */     Json json = SaveManager.getJson();
/*      */     
/*  228 */     json.setElementType(LoadManager.ConfigJson.class, "Data", SaveDetails.class);
/*      */ 
/*      */     
/*  231 */     if (FileManager.IS_MAC) {
/*  232 */       file = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Details.json");
/*      */     } else {
/*  234 */       file = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Details.json");
/*      */     } 
/*  236 */     file.writeString(json.prettyPrint(saveDetails), false);
/*      */     
/*  238 */     saveDetails = null;
/*      */     
/*  240 */     updateSavesList();
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void updateSavesList() {
/*      */     try {
/*      */       FileHandle file;
/*  247 */       if (FileManager.IS_MAC) {
/*  248 */         file = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       }
/*  250 */       else if (CFG.readLocalFiles()) {
/*  251 */         file = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       } else {
/*      */         
/*  254 */         file = Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       } 
/*      */       
/*  257 */       String tempTags = file.readString();
/*      */       
/*  259 */       if (tempTags.indexOf(saveKey) < 0) {
/*      */         FileHandle fileSave;
/*  261 */         if (FileManager.IS_MAC) {
/*  262 */           fileSave = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         } else {
/*  264 */           fileSave = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         } 
/*      */         
/*  267 */         fileSave.writeString(tempTags + saveKey + ";", false);
/*      */       } 
/*  269 */     } catch (Exception ex) {
/*      */       FileHandle fileSave;
/*  271 */       if (FileManager.IS_MAC) {
/*  272 */         fileSave = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       } else {
/*      */         
/*  275 */         fileSave = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */       } 
/*      */       
/*  278 */       fileSave.writeString(saveKey + ";", false);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data() {
/*  286 */     Json json = SaveManager.getJson();
/*  287 */     json.setSerializer(ProvinceData.class, (Json.Serializer)new ProvinceDataSerializer());
/*      */     
/*  289 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData.class);
/*      */     
/*  291 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data.json");
/*  292 */     file.writeString(json.toJson(Game.lProvincesData), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data2() {
/*  298 */     Json json = SaveManager.getJson();
/*  299 */     json.setSerializer(ProvinceData2.class, (Json.Serializer)new ProvinceData2Serializer());
/*      */     
/*  301 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData2.class);
/*      */     
/*  303 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data2.json");
/*  304 */     file.writeString(json.toJson(Game.lProvincesData2), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data3() {
/*  310 */     Json json = SaveManager.getJson();
/*      */     
/*  312 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData3.class);
/*      */     
/*  314 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data3.json");
/*  315 */     file.writeString(json.toJson(Game.lProvincesData3), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data4() {
/*  321 */     Json json = SaveManager.getJson();
/*  322 */     json.setSerializer(ProvinceData4.class, (Json.Serializer)new ProvinceData4Serializer());
/*      */     
/*  324 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData4.class);
/*      */     
/*  326 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data4.json");
/*  327 */     file.writeString(json.toJson(Game.lProvincesData4), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data5() {
/*  333 */     Json json = SaveManager.getJson();
/*      */     
/*  335 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData5.class);
/*      */     
/*  337 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data5.json");
/*  338 */     file.writeString(json.toJson(Game.lProvincesData5), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data6() {
/*  344 */     Json json = SaveManager.getJson();
/*  345 */     json.setSerializer(ProvinceData6.class, (Json.Serializer)new ProvinceData6Serializer());
/*      */     
/*  347 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData6.class);
/*      */     
/*  349 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data6.json");
/*  350 */     file.writeString(json.toJson(Game.lProvincesData6), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data7() {
/*  356 */     Json json = SaveManager.getJson();
/*      */     
/*  358 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData7.class);
/*      */     
/*  360 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data7.json");
/*  361 */     file.writeString(json.toJson(Game.lProvincesData7), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data8() {
/*  367 */     Json json = SaveManager.getJson();
/*  368 */     json.setSerializer(ProvinceData8.class, (Json.Serializer)new ProvinceData8Serializer());
/*      */     
/*  370 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData8.class);
/*      */     
/*  372 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data8.json");
/*  373 */     file.writeString(json.toJson(Game.lProvincesData8), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data9() {
/*  379 */     Json json = SaveManager.getJson();
/*  380 */     json.setSerializer(ProvinceData9.class, (Json.Serializer)new ProvinceData9Serializer());
/*      */     
/*  382 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData9.class);
/*      */     
/*  384 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data9.json");
/*  385 */     file.writeString(json.toJson(Game.lProvincesData9), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data10() {
/*  391 */     Json json = SaveManager.getJson();
/*      */     
/*  393 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData10.class);
/*      */     
/*  395 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Data10.json");
/*  396 */     file.writeString(json.toJson(Game.lProvincesData10), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_Population() {
/*  402 */     Json json = SaveManager.getJson();
/*      */     
/*  404 */     json.setElementType(LoadManager.ConfigJson.class, "Data", ProvinceData.class);
/*      */     
/*  406 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Population.json");
/*  407 */     file.writeString(json.toJson(Game.lProvincesPopulation), false);
/*      */   }
/*      */   
/*      */   public static final void Save_Provinces_Data_Vassals() {
/*  411 */     ArrayList<Vassal> tSaveDetails = new ArrayList<>();
/*      */     
/*  413 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  414 */       if ((Game.getCiv(i)).diplomacy.iVassalsSize > 0) {
/*  415 */         for (int a = 0; a < (Game.getCiv(i)).diplomacy.lVassals.size(); a++) {
/*  416 */           tSaveDetails.add((Game.getCiv(i)).diplomacy.lVassals.get(a));
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/*  421 */     Json json = SaveManager.getJson();
/*      */     
/*  423 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Vassals.json");
/*  424 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/*  426 */     tSaveDetails.clear();
/*  427 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void Save_StrategicCanals() {
/*  431 */     Json json = SaveManager.getJson();
/*  432 */     json.setElementType(LoadManager.ConfigJson.class, "Data", StrategicCanalSaveData.class);
/*  433 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "StrategicCanals.json");
/*  434 */     file.writeString(json.toJson(StrategicCanalManager.buildSaveData()), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_Buildings(int id) {
/*  433 */     ArrayList<SaveManager.ScenarioData_Buildings> tSaveDetails = new ArrayList<>();
/*      */     
/*  435 */     for (int i = id * GameValues.value.SAVE_PROVINCES_BUILDINGS_PER_FILE, iSize = Math.min(Game.getProvincesSize(), (id + 1) * GameValues.value.SAVE_PROVINCES_BUILDINGS_PER_FILE); i < iSize; i++) {
/*  436 */       if (Game.getProvince(i).getCivID() > 0 && (Game.getProvince(i)).iBuildingsSize > 0) {
/*      */         try {
/*  438 */           SaveManager.ScenarioData_Buildings tData = new SaveManager.ScenarioData_Buildings();
/*      */           
/*  440 */           tData.pid = i;
/*      */           
/*  442 */           for (int j = 0; j < (Game.getProvince(i)).iBuildingsSize; j++) {
/*  443 */             tData.b0.add(Integer.valueOf(Game.getProvince(i).getBuildings(j).getBuilding()));
/*  444 */             tData.b1.add(Integer.valueOf(Game.getProvince(i).getBuildings(j).getBuildingID()));
/*      */           } 
/*      */           
/*  447 */           if (tData.b0.size() > 0) {
/*  448 */             tSaveDetails.add(tData);
/*      */           }
/*  450 */         } catch (Exception ex) {
/*  451 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  456 */     Json json = SaveManager.getJson();
/*      */     
/*  458 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Buildings_" + id + ".json");
/*  459 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/*  461 */     tSaveDetails.clear();
/*  462 */     tSaveDetails = null;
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
/*  501 */     ArrayList<SaveManager.ScenarioData_Relations> tData = new ArrayList<>();
/*      */     
/*  503 */     for (int i = 1, iSize = (int)Math.floor((Game.getCivsSize() / 2.0F)); i < iSize; i++) {
/*  504 */       if ((Game.getCiv(i)).diplomacy.relation.size() > 0) {
/*  505 */         SaveManager.ScenarioData_Relations nData = new SaveManager.ScenarioData_Relations();
/*  506 */         nData.c = i;
/*      */         
/*  508 */         for (Map.Entry<Integer, Float> entry : (Iterable<Map.Entry<Integer, Float>>)(Game.getCiv(i)).diplomacy.relation.entrySet()) {
/*  509 */           nData.w.add(entry.getKey());
/*  510 */           nData.r.add(Integer.valueOf(((Float)entry.getValue()).intValue()));
/*      */         } 
/*      */         
/*  513 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  517 */     Json json = SaveManager.getJson();
/*      */     
/*  519 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Relations.json");
/*  520 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  522 */     tData.clear();
/*  523 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveRelations2() {
/*  527 */     ArrayList<SaveManager.ScenarioData_Relations> tData = new ArrayList<>();
/*      */     
/*  529 */     for (int i = (int)Math.max(1.0D, Math.floor((Game.getCivsSize() / 2.0F))); i < Game.getCivsSize(); i++) {
/*  530 */       if ((Game.getCiv(i)).diplomacy.relation.size() > 0) {
/*  531 */         SaveManager.ScenarioData_Relations nData = new SaveManager.ScenarioData_Relations();
/*  532 */         nData.c = i;
/*      */         
/*  534 */         for (Map.Entry<Integer, Float> entry : (Iterable<Map.Entry<Integer, Float>>)(Game.getCiv(i)).diplomacy.relation.entrySet()) {
/*  535 */           nData.w.add(entry.getKey());
/*  536 */           nData.r.add(Integer.valueOf(((Float)entry.getValue()).intValue()));
/*      */         } 
/*      */         
/*  539 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  543 */     Json json = SaveManager.getJson();
/*      */     
/*  545 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Relations2.json");
/*  546 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  548 */     tData.clear();
/*  549 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveAlliances() {
/*  553 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  555 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  556 */       if ((Game.getCiv(i)).diplomacy.alliance.size() > 0) {
/*  557 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  558 */         nData.pid = i;
/*      */         
/*  560 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.alliance.values()) {
/*  561 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/*  562 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*      */         } 
/*      */         
/*  565 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  569 */     Json json = SaveManager.getJson();
/*      */     
/*  571 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Alliances.json");
/*  572 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  574 */     tData.clear();
/*  575 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveRivals() {
/*  579 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  581 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  582 */       if ((Game.getCiv(i)).diplomacy.rivals.size() > 0) {
/*  583 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  584 */         nData.pid = i;
/*      */         
/*  586 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.rivals.values()) {
/*  587 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/*  588 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*      */         } 
/*      */         
/*  591 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  595 */     Json json = SaveManager.getJson();
/*      */     
/*  597 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Rivals.json");
/*  598 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  600 */     tData.clear();
/*  601 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveRelationsImprove() {
/*  605 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  607 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  608 */       if ((Game.getCiv(i)).diplomacy.iImprovingRelationsSize > 0) {
/*  609 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  610 */         nData.pid = i;
/*      */         
/*  612 */         for (int j = 0; j < (Game.getCiv(i)).diplomacy.iImprovingRelationsSize; j++) {
/*  613 */           nData.w0.add(Integer.valueOf(((Diplomacy_RelationsAction)(Game.getCiv(i)).diplomacy.improvingRelations.get(j)).iCivID));
/*  614 */           nData.t0.add(Integer.valueOf(((Diplomacy_RelationsAction)(Game.getCiv(i)).diplomacy.improvingRelations.get(j)).iTurnID));
/*      */         } 
/*      */         
/*  617 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  621 */     Json json = SaveManager.getJson();
/*      */     
/*  623 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "RelationsImprove.json");
/*  624 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  626 */     tData.clear();
/*  627 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveRelationsDamage() {
/*  631 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  633 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  634 */       if ((Game.getCiv(i)).diplomacy.iDamagingRelationsSize > 0) {
/*  635 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  636 */         nData.pid = i;
/*      */         
/*  638 */         for (int j = 0; j < (Game.getCiv(i)).diplomacy.iDamagingRelationsSize; j++) {
/*  639 */           nData.w0.add(Integer.valueOf(((Diplomacy_RelationsAction)(Game.getCiv(i)).diplomacy.damagingRelations.get(j)).iCivID));
/*  640 */           nData.t0.add(Integer.valueOf(((Diplomacy_RelationsAction)(Game.getCiv(i)).diplomacy.damagingRelations.get(j)).iTurnID));
/*      */         } 
/*      */         
/*  643 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  647 */     Json json = SaveManager.getJson();
/*      */     
/*  649 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "RelationsDamage.json");
/*  650 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  652 */     tData.clear();
/*  653 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveDefensive() {
/*  657 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  659 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  660 */       if ((Game.getCiv(i)).diplomacy.defensivePact.size() > 0) {
/*  661 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  662 */         nData.pid = i;
/*      */         
/*  664 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.defensivePact.values()) {
/*  665 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/*  666 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*      */         } 
/*      */         
/*  669 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  673 */     Json json = SaveManager.getJson();
/*      */     
/*  675 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Defensive.json");
/*  676 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  678 */     tData.clear();
/*  679 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveTruces() {
/*  683 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  685 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  686 */       if ((Game.getCiv(i)).diplomacy.truce.size() > 0) {
/*  687 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  688 */         nData.pid = i;
/*      */         
/*  690 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.truce.values()) {
/*  691 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/*  692 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*      */         } 
/*      */         
/*  695 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  699 */     Json json = SaveManager.getJson();
/*      */     
/*  701 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Trcues.json");
/*  702 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  704 */     tData.clear();
/*  705 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveNonAggression() {
/*  709 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  711 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  712 */       if ((Game.getCiv(i)).diplomacy.nonAggressionPact.size() > 0) {
/*  713 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  714 */         nData.pid = i;
/*      */         
/*  716 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.nonAggressionPact.values()) {
/*  717 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/*  718 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*      */         } 
/*      */         
/*  721 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  725 */     Json json = SaveManager.getJson();
/*      */     
/*  727 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "NonAggression.json");
/*  728 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  730 */     tData.clear();
/*  731 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveMilitaryAccess() {
/*  735 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  737 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  738 */       if ((Game.getCiv(i)).diplomacy.militaryAccess.size() > 0) {
/*  739 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  740 */         nData.pid = i;
/*      */         
/*  742 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.militaryAccess.values()) {
/*  743 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/*  744 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*      */         } 
/*      */         
/*  747 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  751 */     Json json = SaveManager.getJson();
/*      */     
/*  753 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "MilitaryAccess.json");
/*  754 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  756 */     tData.clear();
/*  757 */     tData = null;
/*      */   }
/*      */   
/*      */   public static final void saveGuarantee() {
/*  761 */     ArrayList<SaveManager.ScenarioData_Diplomacy> tData = new ArrayList<>();
/*      */     
/*  763 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*  764 */       if ((Game.getCiv(i)).diplomacy.guarantee.size() > 0) {
/*  765 */         SaveManager.ScenarioData_Diplomacy nData = new SaveManager.ScenarioData_Diplomacy();
/*  766 */         nData.pid = i;
/*      */         
/*  768 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.guarantee.values()) {
/*  769 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/*  770 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*      */         } 
/*      */         
/*  773 */         tData.add(nData);
/*      */       } 
/*      */     } 
/*      */     
/*  777 */     Json json = SaveManager.getJson();
/*      */     
/*  779 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Guarantee.json");
/*  780 */     file.writeString(json.toJson(tData), false);
/*      */     
/*  782 */     tData.clear();
/*  783 */     tData = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void saveWars() {
/*  789 */     ArrayList<War> tSaveDetails = new ArrayList<>();
/*      */     
/*  791 */     for (War nWar : WarManager.lWars.values()) {
/*  792 */       tSaveDetails.add(nWar);
/*      */     }
/*      */     
/*  795 */     Json json = SaveManager.getJson();
/*      */     
/*  797 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Wars.json");
/*  798 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/*  800 */     tSaveDetails.clear();
/*  801 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class ScenarioData_ProvinceConstructionBuilding
/*      */   {
/*      */     public int p;
/*      */     
/*  809 */     public List<Integer> b0 = new ArrayList<>();
/*  810 */     public List<Integer> b1 = new ArrayList<>();
/*  811 */     public List<Integer> ct = new ArrayList<>();
/*  812 */     public List<Integer> ctL = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Provinces_Data_ConstructionBuilding() {
/*  816 */     ArrayList<ScenarioData_ProvinceConstructionBuilding> tSaveDetails = new ArrayList<>();
/*      */     
/*  818 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  819 */       if (Game.getProvince(i).getCivID() > 0 && (Game.getProvince(i)).iBuildingsConstructionSize > 0) {
/*      */         try {
/*  821 */           ScenarioData_ProvinceConstructionBuilding tData = new ScenarioData_ProvinceConstructionBuilding();
/*      */           
/*  823 */           tData.p = i;
/*      */           
/*  825 */           for (int j = 0; j < (Game.getProvince(i)).iBuildingsConstructionSize; j++) {
/*  826 */             tData.b0.add(Integer.valueOf(Game.getProvince(i).getBuildingsConstruction(j).getBuilding()));
/*  827 */             tData.b1.add(Integer.valueOf(Game.getProvince(i).getBuildingsConstruction(j).getBuildingID()));
/*  828 */             tData.ct.add(Integer.valueOf(Game.getProvince(i).getBuildingsConstruction(j).getConstructionTime()));
/*  829 */             tData.ctL.add(Integer.valueOf(Game.getProvince(i).getBuildingsConstruction(j).getConstructionTimeLeft()));
/*      */           } 
/*      */           
/*  832 */           if (tData.b0.size() > 0) {
/*  833 */             tSaveDetails.add(tData);
/*      */           }
/*      */         }
/*  836 */         catch (Exception ex) {
/*  837 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  842 */     Json json = SaveManager.getJson();
/*      */     
/*  844 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_BuildingsConstruction.json");
/*  845 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/*  847 */     tSaveDetails.clear();
/*  848 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_ProvinceInvest
/*      */   {
/*      */     public int p;
/*      */ 
/*      */     
/*  858 */     public List<Integer> d = new ArrayList<>();
/*      */ 
/*      */     
/*  861 */     public List<Integer> n = new ArrayList<>();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_InvestDaysLeft() {
/*  867 */     ArrayList<Save_ProvinceInvest> tSaveDetails = new ArrayList<>();
/*      */     
/*  869 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  870 */       if (Game.getProvince(i).getCivID() > 0 && 
/*  871 */         (Game.getProvince(i)).iProvinceInvestSize > 0) {
/*  872 */         Save_ProvinceInvest tData = new Save_ProvinceInvest();
/*  873 */         tData.p = i;
/*      */         
/*  875 */         for (int j = 0; j < (Game.getProvince(i)).iProvinceInvestSize; j++) {
/*  876 */           tData.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceInvestDaysLeft.get(j)).daysLeft));
/*  877 */           tData.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceInvestDaysLeft.get(j)).investTime));
/*      */         } 
/*      */         
/*  880 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  885 */     Json json = SaveManager.getJson();
/*      */     
/*  887 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_InvestEconomy.json");
/*  888 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/*  890 */     tSaveDetails.clear();
/*  891 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_InvestTax() {
/*  897 */     ArrayList<Save_ProvinceInvest> tSaveDetails = new ArrayList<>();
/*      */     
/*  899 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  900 */       if (Game.getProvince(i).getCivID() > 0 && 
/*  901 */         (Game.getProvince(i)).iProvinceIncreaseTaxEfficiencySize > 0) {
/*  902 */         Save_ProvinceInvest tData = new Save_ProvinceInvest();
/*  903 */         tData.p = i;
/*      */         
/*  905 */         for (int j = 0; j < (Game.getProvince(i)).iProvinceIncreaseTaxEfficiencySize; j++) {
/*  906 */           tData.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceIncreasTaxEfficiencyDaysLeft.get(j)).daysLeft));
/*  907 */           tData.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceIncreasTaxEfficiencyDaysLeft.get(j)).investTime));
/*      */         } 
/*      */         
/*  910 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  915 */     Json json = SaveManager.getJson();
/*      */     
/*  917 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_InvestTax.json");
/*  918 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/*  920 */     tSaveDetails.clear();
/*  921 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_InvestManpower() {
/*  927 */     ArrayList<Save_ProvinceInvest> tSaveDetails = new ArrayList<>();
/*      */     
/*  929 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  930 */       if (Game.getProvince(i).getCivID() > 0 && 
/*  931 */         (Game.getProvince(i)).iProvinceIncreaseManpowerSize > 0) {
/*  932 */         Save_ProvinceInvest tData = new Save_ProvinceInvest();
/*  933 */         tData.p = i;
/*      */         
/*  935 */         for (int j = 0; j < (Game.getProvince(i)).iProvinceIncreaseManpowerSize; j++) {
/*  936 */           tData.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceIncreaseManpowerDaysLeft.get(j)).daysLeft));
/*  937 */           tData.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceIncreaseManpowerDaysLeft.get(j)).investTime));
/*      */         } 
/*      */         
/*  940 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  945 */     Json json = SaveManager.getJson();
/*      */     
/*  947 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_InvestManpower.json");
/*  948 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/*  950 */     tSaveDetails.clear();
/*  951 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_InvestGrowthRate() {
/*  957 */     ArrayList<Save_ProvinceInvest> tSaveDetails = new ArrayList<>();
/*      */     
/*  959 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  960 */       if (Game.getProvince(i).getCivID() > 0 && 
/*  961 */         (Game.getProvince(i)).iProvinceIncreaseGrowthRateSize > 0) {
/*  962 */         Save_ProvinceInvest tData = new Save_ProvinceInvest();
/*  963 */         tData.p = i;
/*      */         
/*  965 */         for (int j = 0; j < (Game.getProvince(i)).iProvinceIncreaseGrowthRateSize; j++) {
/*  966 */           tData.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceIncreaseGrowthRateDaysLeft.get(j)).daysLeft));
/*  967 */           tData.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceIncreaseGrowthRateDaysLeft.get(j)).investTime));
/*      */         } 
/*      */         
/*  970 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  975 */     Json json = SaveManager.getJson();
/*      */     
/*  977 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_InvestGrowth.json");
/*  978 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/*  980 */     tSaveDetails.clear();
/*  981 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_Infrastructure() {
/*  987 */     ArrayList<Save_ProvinceInvest> tSaveDetails = new ArrayList<>();
/*      */     
/*  989 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  990 */       if (Game.getProvince(i).getCivID() > 0 && 
/*  991 */         (Game.getProvince(i)).iProvinceDevelopInfrastructureSize > 0) {
/*  992 */         Save_ProvinceInvest tData = new Save_ProvinceInvest();
/*  993 */         tData.p = i;
/*      */         
/*  995 */         for (int j = 0; j < (Game.getProvince(i)).iProvinceDevelopInfrastructureSize; j++) {
/*  996 */           tData.d.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceDevelopInfrastructureDaysLeft.get(j)).daysLeft));
/*  997 */           tData.n.add(Integer.valueOf(((ProvinceInvest)(Game.getProvince(i)).provinceDevelopInfrastructureDaysLeft.get(j)).investTime));
/*      */         } 
/*      */         
/* 1000 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1005 */     Json json = SaveManager.getJson();
/*      */     
/* 1007 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_InvestInfrastructure.json");
/* 1008 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1010 */     tSaveDetails.clear();
/* 1011 */     tSaveDetails = null;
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
/* 1030 */     ArrayList<Save_ProvinceInvest_Single> tSaveDetails = new ArrayList<>();
/*      */     
/* 1032 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1033 */       if (Game.getProvince(i).getCivID() > 0 && 
/* 1034 */         (Game.getProvince(i)).coreCreation != null) {
/* 1035 */         Save_ProvinceInvest_Single tData = new Save_ProvinceInvest_Single();
/* 1036 */         tData.p = i;
/*      */         
/* 1038 */         tData.d = (Game.getProvince(i)).coreCreation.daysLeft;
/* 1039 */         tData.n = (Game.getProvince(i)).coreCreation.investTime;
/*      */         
/* 1041 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1046 */     Json json = SaveManager.getJson();
/*      */     
/* 1048 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_CoreCreation.json");
/* 1049 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1051 */     tSaveDetails.clear();
/* 1052 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_ReligionConversion() {
/* 1058 */     ArrayList<Save_ProvinceInvest_Single> tSaveDetails = new ArrayList<>();
/*      */     
/* 1060 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1061 */       if (Game.getProvince(i).getCivID() > 0 && 
/* 1062 */         (Game.getProvince(i)).religionConversion != null) {
/* 1063 */         Save_ProvinceInvest_Single tData = new Save_ProvinceInvest_Single();
/* 1064 */         tData.p = i;
/*      */         
/* 1066 */         tData.d = (Game.getProvince(i)).religionConversion.daysLeft;
/* 1067 */         tData.n = (Game.getProvince(i)).religionConversion.investTime;
/*      */         
/* 1069 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1074 */     Json json = SaveManager.getJson();
/*      */     
/* 1076 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Conversion.json");
/* 1077 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1079 */     tSaveDetails.clear();
/* 1080 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Provinces_Data_WondersConstruction() {
/* 1086 */     ArrayList<Save_ProvinceInvest_Single> tSaveDetails = new ArrayList<>();
/*      */     
/* 1088 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1089 */       if (Game.getProvince(i).getCivID() > 0 && 
/* 1090 */         (Game.getProvince(i)).wonderConstruction != null) {
/* 1091 */         Save_ProvinceInvest_Single tData = new Save_ProvinceInvest_Single();
/* 1092 */         tData.p = i;
/*      */         
/* 1094 */         tData.d = (Game.getProvince(i)).wonderConstruction.daysLeft;
/* 1095 */         tData.n = (Game.getProvince(i)).wonderConstruction.investTime;
/*      */         
/* 1097 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1102 */     Json json = SaveManager.getJson();
/*      */     
/* 1104 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_WonderConstruction.json");
/* 1105 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1107 */     tSaveDetails.clear();
/* 1108 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Provinces_ArmyDivision
/*      */   {
/*      */     public String k;
/*      */ 
/*      */     
/* 1118 */     public List<SaveGameManager.Save_Provinces_ArmyRegiment> r = new ArrayList<>();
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
/*      */     public Save_Provinces_ArmyRegiment(ArmyRegiment armyRegiment) {
/* 1152 */       this.k = armyRegiment.key;
/* 1153 */       this.u = armyRegiment.uID;
/* 1154 */       this.a = armyRegiment.aID;
/* 1155 */       this.n = armyRegiment.num;
/* 1156 */       this.m = armyRegiment.mo;
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void Save_Provinces_Data_Armies_MoreFiles(int id) {
/* 1161 */     ArrayList<Save_Provinces_ArmyDivision> tSaveDetails = new ArrayList<>();
/*      */     
/* 1163 */     for (int i = id * GameValues.value.SAVE_PROVINCES_ARMIES_PER_FILE, iSize = Math.min(Game.getProvincesSize(), (id + 1) * GameValues.value.SAVE_PROVINCES_ARMIES_PER_FILE); i < iSize; i++) {
/* 1164 */       if (Game.getProvince(i).getArmySize() > 0) {
/* 1165 */         for (int j = 0; j < Game.getProvince(i).getArmySize(); j++) {
/* 1166 */           Save_Provinces_ArmyDivision tData = new Save_Provinces_ArmyDivision();
/*      */           
/* 1168 */           tData.k = (Game.getProvince(i).getArmy(j)).key;
/*      */           
/* 1170 */           for (int k = 0; k < (Game.getProvince(i).getArmy(j)).iArmyRegimentSize; k++) {
/* 1171 */             tData.r.add(new Save_Provinces_ArmyRegiment((Game.getProvince(i).getArmy(j)).lArmyRegiment.get(k)));
/*      */           }
/*      */           
/* 1174 */           tData.c = (Game.getProvince(i).getArmy(j)).civID;
/* 1175 */           tData.p = (Game.getProvince(i).getArmy(j)).provinceID;
/*      */           
/* 1177 */           tData.g = (Game.getProvince(i).getArmy(j)).armyGeneral;
/* 1178 */           tData.t = (Game.getProvince(i).getArmy(j)).inRetreat;
/*      */           
/* 1180 */           tSaveDetails.add(tData);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/* 1185 */     Json json = SaveManager.getJson();
/*      */     
/* 1187 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Armies_" + id + ".json");
/* 1188 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1190 */     tSaveDetails.clear();
/* 1191 */     tSaveDetails = null;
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
/* 1266 */     ArrayList<Save_ProvinceInvest> tSaveDetails = new ArrayList<>();
/*      */     
/* 1268 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1269 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && 
/* 1270 */         (Game.getCiv(i)).iNukesSize > 0) {
/* 1271 */         Save_ProvinceInvest tData = new Save_ProvinceInvest();
/* 1272 */         tData.p = i;
/*      */         
/* 1274 */         for (int j = 0; j < (Game.getCiv(i)).iNukesSize; j++) {
/* 1275 */           tData.d.add(Integer.valueOf(((ProvinceInvest)(Game.getCiv(i)).nukesDaysLeft.get(j)).daysLeft));
/* 1276 */           tData.n.add(Integer.valueOf(((ProvinceInvest)(Game.getCiv(i)).nukesDaysLeft.get(j)).investTime));
/*      */         } 
/*      */         
/* 1279 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1284 */     Json json = SaveManager.getJson();
/*      */     
/* 1286 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "NukesProduction.json");
/* 1287 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1289 */     tSaveDetails.clear();
/* 1290 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_UnlockedTechnologies
/*      */   {
/*      */     public int a;
/*      */ 
/*      */     
/* 1300 */     public List<Integer> u = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_UnlockedTechnologies() {
/* 1304 */     ArrayList<Save_Civ_UnlockedTechnologies> tSaveDetails = new ArrayList<>();
/*      */     
/* 1306 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1307 */       Save_Civ_UnlockedTechnologies tData = new Save_Civ_UnlockedTechnologies();
/*      */       
/* 1309 */       tData.a = TechnologyTree.iTechnologySize; int j;
/* 1310 */       for (j = 0; j < TechnologyTree.iTechnologySize; j++) {
/* 1311 */         if (!Game.getCiv(i).getTechResearched(j)) {
/* 1312 */           tData.a = j;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/* 1317 */       for (j = tData.a; j < TechnologyTree.iTechnologySize; j++) {
/* 1318 */         if (Game.getCiv(i).getTechResearched(j)) {
/* 1319 */           tData.u.add(Integer.valueOf(j));
/*      */         }
/*      */       } 
/*      */       
/* 1323 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1326 */     Json json = SaveManager.getJson();
/*      */     
/* 1328 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "UnlockedTechnologies.json");
/* 1329 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1331 */     tSaveDetails.clear();
/* 1332 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_ResearchProgress
/*      */   {
/* 1341 */     public List<Integer> t = new ArrayList<>();
/*      */ 
/*      */     
/* 1344 */     public List<Integer> p = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_ResearchProgress() {
/* 1348 */     ArrayList<Save_Civ_ResearchProgress> tSaveDetails = new ArrayList<>();
/*      */     
/* 1350 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1351 */       Save_Civ_ResearchProgress tData = new Save_Civ_ResearchProgress();
/*      */       
/* 1353 */       for (int j = 0, jSize = (Game.getCiv(i)).lResearching.size(); j < jSize; j++) {
/* 1354 */         tData.t.add(Integer.valueOf(((TechnologyResearch)(Game.getCiv(i)).lResearching.get(j)).iTechID));
/* 1355 */         tData.p.add(Integer.valueOf((int)(((TechnologyResearch)(Game.getCiv(i)).lResearching.get(j)).fProgress * 1000.0F)));
/*      */       } 
/*      */       
/* 1358 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1361 */     Json json = SaveManager.getJson();
/*      */     
/* 1363 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "ResearchProgress.json");
/* 1364 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1366 */     tSaveDetails.clear();
/* 1367 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_Laws
/*      */   {
/* 1374 */     public List<Integer> l = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_Laws() {
/* 1378 */     ArrayList<Save_Civ_Laws> tSaveDetails = new ArrayList<>();
/*      */     
/* 1380 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1381 */       Save_Civ_Laws tData = new Save_Civ_Laws();
/*      */       
/* 1383 */       for (int j = 0, jSize = (Game.getCiv(i)).laws.size(); j < jSize; j++) {
/* 1384 */         tData.l.add((Game.getCiv(i)).laws.get(j));
/*      */       }
/*      */       
/* 1387 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1390 */     Json json = SaveManager.getJson();
/*      */     
/* 1392 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Laws.json");
/* 1393 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1395 */     tSaveDetails.clear();
/* 1396 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_RecruitArmy
/*      */   {
/*      */     public int c;
/*      */     
/* 1405 */     public List<ArmyRecruit> a = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_RecruitingArmy() {
/* 1409 */     ArrayList<Save_Civ_RecruitArmy> tSaveDetails = new ArrayList<>();
/*      */     
/* 1411 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1412 */       if ((Game.getCiv(i)).iArmyRecruitSize > 0) {
/* 1413 */         Save_Civ_RecruitArmy tData = new Save_Civ_RecruitArmy();
/*      */         
/* 1415 */         tData.c = i;
/*      */         
/* 1417 */         for (int j = 0; j < (Game.getCiv(i)).iArmyRecruitSize; j++) {
/* 1418 */           for (int k = 0; k < ((ArrayList)(Game.getCiv(i)).lArmyRecruit.get(j)).size(); k++) {
/* 1419 */             tData.a.add(((ArrayList<ArmyRecruit>)(Game.getCiv(i)).lArmyRecruit.get(j)).get(k));
/*      */           }
/*      */         } 
/*      */         
/* 1423 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */     
/* 1427 */     Json json = SaveManager.getJson();
/*      */     
/* 1429 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "RecruitArmy.json");
/* 1430 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1432 */     tSaveDetails.clear();
/* 1433 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_RecruitArmyCreate
/*      */   {
/*      */     public int c;
/*      */     
/* 1442 */     public List<String> k = new ArrayList<>();
/* 1443 */     public List<Integer> p = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_RecruitArmyCreate() {
/* 1447 */     ArrayList<Save_Civ_RecruitArmyCreate> tSaveDetails = new ArrayList<>();
/*      */     
/* 1449 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1450 */       if ((Game.getCiv(i)).lCreateNewArmy.size() > 0) {
/* 1451 */         Save_Civ_RecruitArmyCreate tData = new Save_Civ_RecruitArmyCreate();
/*      */         
/* 1453 */         tData.c = i;
/*      */         
/* 1455 */         for (Map.Entry<String, Integer> entry : (Iterable<Map.Entry<String, Integer>>)(Game.getCiv(i)).lCreateNewArmy.entrySet()) {
/* 1456 */           tData.k.add(entry.getKey());
/* 1457 */           tData.p.add(entry.getValue());
/*      */         } 
/*      */         
/* 1460 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */     
/* 1464 */     Json json = SaveManager.getJson();
/*      */     
/* 1466 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "RecruitArmyCreate.json");
/* 1467 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1469 */     tSaveDetails.clear();
/* 1470 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static class Save_Civ_UnlockedAdvantages
/*      */   {
/* 1477 */     public List<Integer> a = new ArrayList<>();
/*      */ 
/*      */     
/* 1480 */     public List<Integer> l = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civ_Data_UnlockedAdvantages() {
/* 1484 */     ArrayList<Save_Civ_UnlockedAdvantages> tSaveDetails = new ArrayList<>();
/*      */     
/* 1486 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1487 */       Save_Civ_UnlockedAdvantages tData = new Save_Civ_UnlockedAdvantages();
/*      */       
/* 1489 */       for (int j = 0; j < (Game.getCiv(i)).iAdvantagesSize; j++) {
/* 1490 */         tData.a.add(Integer.valueOf(((CivilizationLegacy)(Game.getCiv(i)).lAdvantages.get(j)).id));
/* 1491 */         tData.l.add(Integer.valueOf(((CivilizationLegacy)(Game.getCiv(i)).lAdvantages.get(j)).lvl));
/*      */       } 
/*      */       
/* 1494 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1497 */     Json json = SaveManager.getJson();
/*      */     
/* 1499 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Advantages.json");
/* 1500 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1502 */     tSaveDetails.clear();
/* 1503 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Map_Data_Plagues() {
/* 1509 */     Json json = SaveManager.getJson();
/*      */     
/* 1511 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Plagues.json");
/* 1512 */     file.writeString(json.toJson(PlagueManager.activePlagues), false);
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
/* 1526 */     ArrayList<Save_Province_Plague> tSaveDetails = new ArrayList<>();
/*      */     
/* 1528 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1529 */       if ((Game.getProvince(i)).provincePlague != null) {
/* 1530 */         Save_Province_Plague tData = new Save_Province_Plague();
/*      */         
/* 1532 */         tData.p = i;
/* 1533 */         tData.l = (Game.getProvince(i)).provincePlague;
/*      */         
/* 1535 */         tSaveDetails.add(tData);
/*      */       } 
/*      */     } 
/*      */     
/* 1539 */     Json json = SaveManager.getJson();
/*      */     
/* 1541 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Provinces_Plagues.json");
/* 1542 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1544 */     tSaveDetails.clear();
/* 1545 */     tSaveDetails = null;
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
/* 1574 */     Json json = SaveManager.getJson();
/*      */     
/* 1576 */     ArrayList<Save_Civ_Ruler> tSaveDetails = new ArrayList<>();
/*      */     
/* 1578 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1579 */       Save_Civ_Ruler tData = new Save_Civ_Ruler();
/*      */       
/* 1581 */       if ((Game.getCiv(i)).ruler == null) {
/* 1582 */         tData = null;
/*      */       } else {
/*      */         
/* 1585 */         tData.n = (Game.getCiv(i)).ruler.Name;
/*      */         
/* 1587 */         tData.a = (Game.getCiv(i)).ruler.ImageID;
/* 1588 */         tData.k = (Game.getCiv(i)).ruler.kingImage;
/* 1589 */         tData.d = (Game.getCiv(i)).ruler.BornDay;
/* 1590 */         tData.m = (Game.getCiv(i)).ruler.BornMonth;
/* 1591 */         tData.y = (Game.getCiv(i)).ruler.BornYear;
/*      */         
/* 1593 */         tData.r = (Game.getCiv(i)).ruler.isRandom;
/*      */       } 
/*      */       
/* 1596 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1599 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Rulers.json");
/* 1600 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1602 */     tSaveDetails.clear();
/* 1603 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_RulersBonuses() {
/* 1607 */     Json json = SaveManager.getJson();
/* 1608 */     json.setSerializer(CivilizationBonuses.class, (Json.Serializer)new CivilizationBonusesSerializer());
/*      */     
/* 1610 */     ArrayList<CivilizationBonuses> tSaveDetails = new ArrayList<>();
/*      */     
/* 1612 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1613 */       Save_Civ_Ruler tData = new Save_Civ_Ruler();
/*      */       
/* 1615 */       if ((Game.getCiv(i)).ruler == null) {
/* 1616 */         tSaveDetails.add(null);
/*      */       } else {
/*      */         
/* 1619 */         tSaveDetails.add((Game.getCiv(i)).ruler.rulerBonuses);
/*      */       } 
/*      */     } 
/*      */     
/* 1623 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "RulersBonuses.json");
/* 1624 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1626 */     tSaveDetails.clear();
/* 1627 */     tSaveDetails = null;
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
/* 1658 */     Json json = SaveManager.getJson();
/*      */     
/* 1660 */     ArrayList<Save_Civ_Advisor> tSaveDetails = new ArrayList<>();
/*      */     
/* 1662 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1663 */       Save_Civ_Advisor tData = new Save_Civ_Advisor();
/*      */       
/* 1665 */       if ((Game.getCiv(i)).advisorAdministration.sName == null) {
/* 1666 */         tData = null;
/*      */       } else {
/*      */         
/* 1669 */         tData.n = (Game.getCiv(i)).advisorAdministration.sName;
/*      */         
/* 1671 */         tData.y = (Game.getCiv(i)).advisorAdministration.iYearOfBirth;
/* 1672 */         tData.m = (Game.getCiv(i)).advisorAdministration.iMonthOfBirth;
/* 1673 */         tData.d = (Game.getCiv(i)).advisorAdministration.iDayOfBirth;
/*      */         
/* 1675 */         tData.g = (Game.getCiv(i)).advisorAdministration.sIMG;
/* 1676 */         tData.e = (Game.getCiv(i)).advisorAdministration.imageID;
/*      */         
/* 1678 */         tData.l = (Game.getCiv(i)).advisorAdministration.iLevel;
/*      */       } 
/*      */       
/* 1681 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1684 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AdvisorAdministration.json");
/* 1685 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1687 */     tSaveDetails.clear();
/* 1688 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsAdmBonuses() {
/* 1692 */     Json json = SaveManager.getJson();
/* 1693 */     json.setSerializer(Advisor.class, (Json.Serializer)new AdvisorSerializer());
/*      */     
/* 1695 */     ArrayList<Advisor> tSaveDetails = new ArrayList<>();
/*      */     
/* 1697 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1698 */       Save_Civ_Ruler tData = new Save_Civ_Ruler();
/*      */       
/* 1700 */       if ((Game.getCiv(i)).advisorAdministration.sName == null) {
/* 1701 */         tSaveDetails.add(null);
/*      */       } else {
/*      */         
/* 1704 */         tSaveDetails.add((Game.getCiv(i)).advisorAdministration);
/*      */       } 
/*      */     } 
/*      */     
/* 1708 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AdvisorAdministrationBonuses.json");
/* 1709 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1711 */     tSaveDetails.clear();
/* 1712 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsEconomy() {
/* 1718 */     Json json = SaveManager.getJson();
/*      */     
/* 1720 */     ArrayList<Save_Civ_Advisor> tSaveDetails = new ArrayList<>();
/*      */     
/* 1722 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1723 */       Save_Civ_Advisor tData = new Save_Civ_Advisor();
/*      */       
/* 1725 */       if ((Game.getCiv(i)).advisorEconomy.sName == null) {
/* 1726 */         tData = null;
/*      */       } else {
/*      */         
/* 1729 */         tData.n = (Game.getCiv(i)).advisorEconomy.sName;
/*      */         
/* 1731 */         tData.y = (Game.getCiv(i)).advisorEconomy.iYearOfBirth;
/* 1732 */         tData.m = (Game.getCiv(i)).advisorEconomy.iMonthOfBirth;
/* 1733 */         tData.d = (Game.getCiv(i)).advisorEconomy.iDayOfBirth;
/*      */         
/* 1735 */         tData.g = (Game.getCiv(i)).advisorEconomy.sIMG;
/* 1736 */         tData.e = (Game.getCiv(i)).advisorEconomy.imageID;
/*      */         
/* 1738 */         tData.l = (Game.getCiv(i)).advisorEconomy.iLevel;
/*      */       } 
/*      */       
/* 1741 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1744 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AdvisorEconomy.json");
/* 1745 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1747 */     tSaveDetails.clear();
/* 1748 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsEconomyBonuses() {
/* 1752 */     Json json = SaveManager.getJson();
/* 1753 */     json.setSerializer(Advisor.class, (Json.Serializer)new AdvisorSerializer());
/*      */     
/* 1755 */     ArrayList<Advisor> tSaveDetails = new ArrayList<>();
/*      */     
/* 1757 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1758 */       Save_Civ_Ruler tData = new Save_Civ_Ruler();
/*      */       
/* 1760 */       if ((Game.getCiv(i)).advisorEconomy.sName == null) {
/* 1761 */         tSaveDetails.add(null);
/*      */       } else {
/*      */         
/* 1764 */         tSaveDetails.add((Game.getCiv(i)).advisorEconomy);
/*      */       } 
/*      */     } 
/*      */     
/* 1768 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AdvisorEconomyBonuses.json");
/* 1769 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1771 */     tSaveDetails.clear();
/* 1772 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsInnovation() {
/* 1778 */     Json json = SaveManager.getJson();
/*      */     
/* 1780 */     ArrayList<Save_Civ_Advisor> tSaveDetails = new ArrayList<>();
/*      */     
/* 1782 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1783 */       Save_Civ_Advisor tData = new Save_Civ_Advisor();
/*      */       
/* 1785 */       if ((Game.getCiv(i)).advisorTechnology.sName == null) {
/* 1786 */         tData = null;
/*      */       } else {
/*      */         
/* 1789 */         tData.n = (Game.getCiv(i)).advisorTechnology.sName;
/*      */         
/* 1791 */         tData.y = (Game.getCiv(i)).advisorTechnology.iYearOfBirth;
/* 1792 */         tData.m = (Game.getCiv(i)).advisorTechnology.iMonthOfBirth;
/* 1793 */         tData.d = (Game.getCiv(i)).advisorTechnology.iDayOfBirth;
/*      */         
/* 1795 */         tData.g = (Game.getCiv(i)).advisorTechnology.sIMG;
/* 1796 */         tData.e = (Game.getCiv(i)).advisorTechnology.imageID;
/*      */         
/* 1798 */         tData.l = (Game.getCiv(i)).advisorTechnology.iLevel;
/*      */       } 
/*      */       
/* 1801 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1804 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AdvisorInnovation.json");
/* 1805 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1807 */     tSaveDetails.clear();
/* 1808 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsInnovationBonuses() {
/* 1812 */     Json json = SaveManager.getJson();
/* 1813 */     json.setSerializer(Advisor.class, (Json.Serializer)new AdvisorSerializer());
/*      */     
/* 1815 */     ArrayList<Advisor> tSaveDetails = new ArrayList<>();
/*      */     
/* 1817 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1818 */       Save_Civ_Ruler tData = new Save_Civ_Ruler();
/*      */       
/* 1820 */       if ((Game.getCiv(i)).advisorTechnology.sName == null) {
/* 1821 */         tSaveDetails.add(null);
/*      */       } else {
/*      */         
/* 1824 */         tSaveDetails.add((Game.getCiv(i)).advisorTechnology);
/*      */       } 
/*      */     } 
/*      */     
/* 1828 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AdvisorInnovationBonuses.json");
/* 1829 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1831 */     tSaveDetails.clear();
/* 1832 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsMilitary() {
/* 1838 */     Json json = SaveManager.getJson();
/*      */     
/* 1840 */     ArrayList<Save_Civ_Advisor> tSaveDetails = new ArrayList<>();
/*      */     
/* 1842 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1843 */       Save_Civ_Advisor tData = new Save_Civ_Advisor();
/*      */       
/* 1845 */       if ((Game.getCiv(i)).advisorMilitary.sName == null) {
/* 1846 */         tData = null;
/*      */       } else {
/*      */         
/* 1849 */         tData.n = (Game.getCiv(i)).advisorMilitary.sName;
/*      */         
/* 1851 */         tData.y = (Game.getCiv(i)).advisorMilitary.iYearOfBirth;
/* 1852 */         tData.m = (Game.getCiv(i)).advisorMilitary.iMonthOfBirth;
/* 1853 */         tData.d = (Game.getCiv(i)).advisorMilitary.iDayOfBirth;
/*      */         
/* 1855 */         tData.g = (Game.getCiv(i)).advisorMilitary.sIMG;
/* 1856 */         tData.e = (Game.getCiv(i)).advisorMilitary.imageID;
/*      */         
/* 1858 */         tData.l = (Game.getCiv(i)).advisorMilitary.iLevel;
/*      */       } 
/*      */       
/* 1861 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 1864 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AdvisorMilitary.json");
/* 1865 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1867 */     tSaveDetails.clear();
/* 1868 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_AdvisorsMilitaryBonuses() {
/* 1872 */     Json json = SaveManager.getJson();
/* 1873 */     json.setSerializer(Advisor.class, (Json.Serializer)new AdvisorSerializer());
/*      */     
/* 1875 */     ArrayList<Advisor> tSaveDetails = new ArrayList<>();
/*      */     
/* 1877 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1878 */       Save_Civ_Ruler tData = new Save_Civ_Ruler();
/*      */       
/* 1880 */       if ((Game.getCiv(i)).advisorMilitary.sName == null) {
/* 1881 */         tSaveDetails.add(null);
/*      */       } else {
/*      */         
/* 1884 */         tSaveDetails.add((Game.getCiv(i)).advisorMilitary);
/*      */       } 
/*      */     } 
/*      */     
/* 1888 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AdvisorMilitaryBonuses.json");
/* 1889 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1891 */     tSaveDetails.clear();
/* 1892 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_GeneralsNotAssigned() {
/* 1898 */     ArrayList<ArmyGeneral> tSaveDetails = new ArrayList<>();
/*      */     
/* 1900 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1901 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && 
/* 1902 */         Game.getCiv(i).getGeneralsNotAssignedSize() > 0) {
/* 1903 */         for (int j = 0; j < Game.getCiv(i).getGeneralsNotAssignedSize(); j++) {
/* 1904 */           tSaveDetails.add(Game.getCiv(i).getGeneralNotAssigned(j));
/*      */         }
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 1910 */     Json json = SaveManager.getJson();
/*      */     
/* 1912 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "GeneralsNotAssigned.json");
/* 1913 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1915 */     tSaveDetails.clear();
/* 1916 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsData() {
/* 1922 */     Json json = SaveManager.getJson();
/* 1923 */     json.setSerializer(CivilizationEventsData.class, (Json.Serializer)new CivilizationEventsDataSerializer());
/*      */     
/* 1925 */     ArrayList<CivilizationEventsData> tSaveDetails = new ArrayList<>();
/*      */     
/* 1927 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1928 */       tSaveDetails.add((Game.getCiv(i)).eventsData);
/*      */     }
/*      */     
/* 1931 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "EventsData.json");
/* 1932 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1934 */     tSaveDetails.clear();
/* 1935 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsData2() {
/* 1941 */     Json json = SaveManager.getJson();
/* 1942 */     json.setSerializer(CivilizationEventsData2.class, (Json.Serializer)new CivilizationEventsData2Serializer());
/*      */     
/* 1944 */     ArrayList<CivilizationEventsData2> tSaveDetails = new ArrayList<>();
/*      */     
/* 1946 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1947 */       tSaveDetails.add((Game.getCiv(i)).eventsData2);
/*      */     }
/*      */     
/* 1950 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "EventsData2.json");
/* 1951 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1953 */     tSaveDetails.clear();
/* 1954 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsData3() {
/* 1960 */     Json json = SaveManager.getJson();
/* 1961 */     json.setSerializer(CivilizationEventsData3.class, (Json.Serializer)new CivilizationEventsData3Serializer());
/*      */     
/* 1963 */     ArrayList<CivilizationEventsData3> tSaveDetails = new ArrayList<>();
/*      */     
/* 1965 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1966 */       tSaveDetails.add((Game.getCiv(i)).eventsData3);
/*      */     }
/*      */     
/* 1969 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "EventsData3.json");
/* 1970 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1972 */     tSaveDetails.clear();
/* 1973 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data() {
/* 1979 */     Json json = SaveManager.getJson();
/*      */     
/* 1981 */     ArrayList<CivData> tSaveDetails = new ArrayList<>();
/*      */     
/* 1983 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1984 */       tSaveDetails.add((Game.getCiv(i)).civData);
/*      */     }
/*      */     
/* 1987 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Civs.json");
/* 1988 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 1990 */     tSaveDetails.clear();
/* 1991 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data2() {
/* 1995 */     Json json = SaveManager.getJson();
/*      */     
/* 1997 */     ArrayList<CivData2> tSaveDetails = new ArrayList<>();
/*      */     
/* 1999 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2000 */       tSaveDetails.add(new CivData2(i));
/*      */     }
/*      */     
/* 2003 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Civs2.json");
/* 2004 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2006 */     tSaveDetails.clear();
/* 2007 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data3() {
/* 2011 */     Json json = SaveManager.getJson();
/* 2012 */     json.setSerializer(CivData3.class, (Json.Serializer)new CivData3Serializer());
/*      */     
/* 2014 */     ArrayList<CivData3> tSaveDetails = new ArrayList<>();
/*      */     
/* 2016 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2017 */       tSaveDetails.add((Game.getCiv(i)).civData3);
/*      */     }
/*      */     
/* 2020 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Civs3.json");
/* 2021 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2023 */     tSaveDetails.clear();
/* 2024 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data4() {
/* 2028 */     Json json = SaveManager.getJson();
/* 2029 */     json.setSerializer(CivData4.class, (Json.Serializer)new CivData4Serializer());
/*      */     
/* 2031 */     ArrayList<CivData4> tSaveDetails = new ArrayList<>();
/*      */     
/* 2033 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2034 */       tSaveDetails.add((Game.getCiv(i)).civData4);
/*      */     }
/*      */     
/* 2037 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Civs4.json");
/* 2038 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2040 */     tSaveDetails.clear();
/* 2041 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class Save_Civ_TemporaryBonuses
/*      */   {
/* 2047 */     public List<CivilizationBonuses> b = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_TemporaryBonuses() {
/* 2051 */     Json json = SaveManager.getJson();
/* 2052 */     json.setSerializer(CivilizationBonuses.class, (Json.Serializer)new CivilizationBonusesSerializer());
/*      */     
/* 2054 */     ArrayList<Save_Civ_TemporaryBonuses> tSaveDetails = new ArrayList<>();
/*      */     
/* 2056 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2057 */       Save_Civ_TemporaryBonuses tData = new Save_Civ_TemporaryBonuses();
/*      */       
/* 2059 */       if ((Game.getCiv(i)).iCivBonusesTemporarySize > 0) {
/* 2060 */         for (int j = 0; j < (Game.getCiv(i)).iCivBonusesTemporarySize; j++) {
/* 2061 */           tData.b.add((Game.getCiv(i)).civBonusesTemporary.get(j));
/*      */         }
/*      */       }
/*      */       
/* 2065 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 2068 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "BonusesTemp.json");
/* 2069 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2071 */     tSaveDetails.clear();
/* 2072 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsVariables() {
/* 2078 */     Json json = SaveManager.getJson();
/*      */     
/* 2080 */     ArrayList<CivilizationEventsData_Variables> tSaveDetails = new ArrayList<>();
/*      */     
/* 2082 */     for (int i = 1, iSize = (int)Math.floor((Game.getCivsSize() / 2.0F)); i < iSize; i++) {
/* 2083 */       tSaveDetails.add((Game.getCiv(i)).eventsDataVariables);
/*      */     }
/*      */     
/* 2086 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "EventsVariables.json");
/* 2087 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2089 */     tSaveDetails.clear();
/* 2090 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_EventsVariables2() {
/* 2096 */     Json json = SaveManager.getJson();
/*      */     
/* 2098 */     ArrayList<CivilizationEventsData_Variables> tSaveDetails = new ArrayList<>();
/*      */     
/* 2100 */     for (int i = (int)Math.floor((Game.getCivsSize() / 2.0F)); i < Game.getCivsSize(); i++) {
/* 2101 */       tSaveDetails.add((Game.getCiv(i)).eventsDataVariables);
/*      */     }
/*      */     
/* 2104 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "EventsVariables2.json");
/* 2105 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2107 */     tSaveDetails.clear();
/* 2108 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_GoldenAges() {
/* 2114 */     Json json = SaveManager.getJson();
/*      */     
/* 2116 */     ArrayList<CivilizationGoldenAge> tSaveDetails = new ArrayList<>();
/*      */     
/* 2118 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2119 */       tSaveDetails.add((Game.getCiv(i)).goldenAge);
/*      */     }
/*      */     
/* 2122 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "GoldenAge.json");
/* 2123 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2125 */     tSaveDetails.clear();
/* 2126 */     tSaveDetails = null;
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
/*      */     public Save_Civ_Loan(int civID, Loan loan) {
/* 2147 */       this.c = civID;
/* 2148 */       this.l = loan.fLoanValue;
/* 2149 */       this.n = loan.fInterestPerMonth;
/* 2150 */       this.e = loan.iExpires_TurnID;
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_Loans() {
/* 2155 */     Json json = SaveManager.getJson();
/*      */     
/* 2157 */     ArrayList<Save_Civ_Loan> tSaveDetails = new ArrayList<>();
/*      */     
/* 2159 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2160 */       if ((Game.getCiv(i)).iLoansSize > 0) {
/* 2161 */         for (int j = 0; j < (Game.getCiv(i)).iLoansSize; j++) {
/* 2162 */           tSaveDetails.add(new Save_Civ_Loan(i, (Game.getCiv(i)).loans.get(j)));
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/* 2167 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Loans.json");
/* 2168 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2170 */     tSaveDetails.clear();
/* 2171 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static class Save_Civ_Legacies
/*      */   {
/* 2177 */     public List<CivilizationLegacy> b = new ArrayList<>();
/*      */   }
/*      */   
/*      */   public static final void Save_Civs_Data_Legacies() {
/* 2181 */     Json json = SaveManager.getJson();
/*      */     
/* 2183 */     ArrayList<Save_Civ_Legacies> tSaveDetails = new ArrayList<>();
/*      */     
/* 2185 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2186 */       Save_Civ_Legacies tData = new Save_Civ_Legacies();
/*      */       
/* 2188 */       if (Game.getCiv(i).getLegaciesSize() > 0) {
/* 2189 */         for (int j = 0; j < Game.getCiv(i).getLegaciesSize(); j++) {
/* 2190 */           tData.b.add(Game.getCiv(i).getCivLegacy(j));
/*      */         }
/*      */       }
/*      */       
/* 2194 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 2197 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Legacies.json");
/* 2198 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2200 */     tSaveDetails.clear();
/* 2201 */     tSaveDetails = null;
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
/* 2224 */     Json json = SaveManager.getJson();
/*      */     
/* 2226 */     ArrayList<Save_Civ_MoveUnits> tSaveDetails = new ArrayList<>();
/*      */     
/* 2228 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2229 */       if (Game.getCiv(i).getMoveUnitsSize() > 0) {
/* 2230 */         for (int j = 0; j < Game.getCiv(i).getMoveUnitsSize(); j++) {
/* 2231 */           Save_Civ_MoveUnits tData = new Save_Civ_MoveUnits();
/* 2232 */           tData.c = i;
/*      */           
/* 2234 */           tData.k = (Game.getCiv(i).getMoveUnits(j)).key;
/*      */           
/* 2236 */           tData.f = Game.getCiv(i).getMoveUnits(j).getFromProvinceID();
/* 2237 */           tData.t = Game.getCiv(i).getMoveUnits(j).getToProvinceLastID();
/*      */           
/* 2239 */           tData.m = (Game.getCiv(i).getMoveUnits(j)).currentMovementProgressWidth;
/*      */           
/* 2241 */           tSaveDetails.add(tData);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/* 2246 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "MoveUnits.json");
/* 2247 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2249 */     tSaveDetails.clear();
/* 2250 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Rebels_Data_MoveUnits() {
/* 2256 */     Json json = SaveManager.getJson();
/*      */     
/* 2258 */     ArrayList<Save_Civ_MoveUnits> tSaveDetails = new ArrayList<>();
/*      */     
/* 2260 */     for (int i = 0; i < Game.revolutionMoveUnits.iMoveUnitsSize; i++) {
/* 2261 */       Save_Civ_MoveUnits tData = new Save_Civ_MoveUnits();
/* 2262 */       tData.c = -1;
/*      */       
/* 2264 */       tData.k = ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(i)).key;
/*      */       
/* 2266 */       tData.f = ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(i)).getFromProvinceID();
/* 2267 */       tData.t = ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(i)).getToProvinceLastID();
/*      */       
/* 2269 */       tData.m = ((MoveUnits)Game.revolutionMoveUnits.lMoveUnits.get(i)).currentMovementProgressWidth;
/*      */       
/* 2271 */       tSaveDetails.add(tData);
/*      */     } 
/*      */     
/* 2274 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "RebelsMoveUnits.json");
/* 2275 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2277 */     tSaveDetails.clear();
/* 2278 */     tSaveDetails = null;
/*      */   }
/*      */   
/*      */   public static final void Save_Rebels_Data() {
/* 2282 */     Json json = SaveManager.getJson();
/*      */     
/* 2284 */     json.setElementType(LoadManager.ConfigJson.class, "Data", RevolutionManager.class);
/*      */     
/* 2286 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Rebels.json");
/* 2287 */     file.writeString(json.toJson(Game.revolutionManager), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Map_Data_Battles() {
/* 2293 */     Json json = SaveManager.getJson();
/*      */     
/* 2295 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "Battles.json");
/* 2296 */     file.writeString(json.toJson(Game.battleManager.lBattle), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Player_Data() {
/* 2302 */     Json json = SaveManager.getJson();
/*      */     
/* 2304 */     json.setElementType(LoadManager.ConfigJson.class, "Data", PlayerData.class);
/*      */     
/* 2306 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "PlayerData.json");
/* 2307 */     file.writeString(json.toJson(Game.player.playerData), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Player_Stats() {
/* 2313 */     Json json = SaveManager.getJson();
/*      */     
/* 2315 */     json.setElementType(LoadManager.ConfigJson.class, "Data", PlayerStats.class);
/*      */     
/* 2317 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "PlayerStats.json");
/* 2318 */     file.writeString(json.toJson(Game.player.playerStats), false);
/*      */   }
/*      */   
/*      */   public static final void Save_Player_Stats2() {
/* 2322 */     Json json = SaveManager.getJson();
/*      */     
/* 2324 */     json.setElementType(LoadManager.ConfigJson.class, "Data", PlayerStats2.class);
/*      */     
/* 2326 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "PlayerStats2.json");
/* 2327 */     file.writeString(json.toJson(Game.player.playerStats2), false);
/*      */   }
/*      */   
/*      */   public static final void Save_Player_Stats3() {
/* 2331 */     Json json = SaveManager.getJson();
/*      */     
/* 2333 */     json.setElementType(LoadManager.ConfigJson.class, "Data", PlayerStats3.class);
/*      */     
/* 2335 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "PlayerStats3.json");
/* 2336 */     file.writeString(json.toJson(Game.player.playerStats3), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Map_AlliancesSpecial() {
/* 2342 */     Json json = SaveManager.getJson();
/*      */     
/* 2344 */     json.setElementType(LoadManager.ConfigJson.class, "Data", Alliance.class);
/*      */     
/* 2346 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AllianceSpecial.json");
/* 2347 */     file.writeString(json.toJson(Game.alliancesSpecial), false);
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
/* 2363 */     ArrayList<Save_Civ_AI_Merge> tSaveDetails = new ArrayList<>();
/*      */     
/* 2365 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2366 */       if ((Game.getCiv(i)).aiMerge.aiMergeTasks.size() > 0) {
/* 2367 */         Save_Civ_AI_Merge saveCivAiMerge = new Save_Civ_AI_Merge();
/*      */         
/* 2369 */         saveCivAiMerge.c = i;
/* 2370 */         saveCivAiMerge.a = (Game.getCiv(i)).aiMerge;
/*      */         
/* 2372 */         tSaveDetails.add(saveCivAiMerge);
/*      */       } 
/*      */     } 
/*      */     
/* 2376 */     Json json = SaveManager.getJson();
/*      */     
/* 2378 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AI_Merge.json");
/* 2379 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2381 */     tSaveDetails.clear();
/* 2382 */     tSaveDetails = null;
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
/* 2397 */     ArrayList<Save_Civ_AI_CreateNewArmy> tSaveDetails = new ArrayList<>();
/*      */     
/* 2399 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2400 */       if ((Game.getCiv(i)).aiCivCreateNewArmy.cNA.size() > 0) {
/* 2401 */         Save_Civ_AI_CreateNewArmy saveAI = new Save_Civ_AI_CreateNewArmy();
/*      */         
/* 2403 */         saveAI.c = i;
/* 2404 */         saveAI.a = (Game.getCiv(i)).aiCivCreateNewArmy;
/*      */         
/* 2406 */         tSaveDetails.add(saveAI);
/*      */       } 
/*      */     } 
/*      */     
/* 2410 */     Json json = SaveManager.getJson();
/*      */     
/* 2412 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AI_CreateNewArmy.json");
/* 2413 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2415 */     tSaveDetails.clear();
/* 2416 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AI_Diplomacy() {
/* 2422 */     ArrayList<AI_CivDiplomacy> tSaveDetails = new ArrayList<>();
/*      */     
/* 2424 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 2425 */       tSaveDetails.add((Game.getCiv(i)).aiCivDiplomacy);
/*      */     }
/*      */     
/* 2428 */     Json json = SaveManager.getJson();
/*      */     
/* 2430 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AI_Diplomacy.json");
/* 2431 */     file.writeString(json.toJson(tSaveDetails), false);
/*      */     
/* 2433 */     tSaveDetails.clear();
/* 2434 */     tSaveDetails = null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void Save_Civs_Data_AI_Budget() {
/* 2440 */     Json json = SaveManager.getJson();
/*      */     
/* 2442 */     FileHandle file = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + saveKey + "/" + "AI_Budget.json");
/* 2443 */     file.writeString(json.toJson(AI_Manager.aiBudget), false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void deleteFile(String path) {
/*      */     try {
/* 2450 */       if (Gdx.files.local(path).exists()) {
/* 2451 */         Gdx.files.local(path).delete();
/*      */       }
/* 2453 */     } catch (Exception ex) {
/* 2454 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/* 2458 */       if (Gdx.files.internal(path).exists()) {
/* 2459 */         Gdx.files.internal(path).delete();
/*      */       }
/* 2461 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/* 2465 */     if (FileManager.IS_MAC) {
/*      */       try {
/* 2467 */         if (Gdx.files.external(path).exists()) {
/* 2468 */           Gdx.files.external(path).delete();
/*      */         }
/* 2470 */       } catch (Exception exception) {}
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void deleteSavedGame(String deleteKey, boolean updateList) {
/*      */     try {
/* 2479 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Details.json");
/*      */       
/* 2481 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data.json");
/* 2482 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data2.json");
/* 2483 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data3.json");
/* 2484 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data4.json");
/* 2485 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data5.json");
/* 2486 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data6.json");
/* 2487 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data7.json");
/* 2488 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data8.json");
/* 2489 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data9.json");
/* 2490 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Data10.json");
/*      */       
/* 2492 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Population.json");
/*      */       int i;
/* 2494 */       for (i = 0; i < 1000; i++) {
/* 2495 */         if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Buildings_" + i + ".json").exists()) {
/* 2496 */           deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Buildings_" + i + ".json");
/*      */         }
/*      */       } 
/*      */       
/* 2500 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_BuildingsConstruction.json");
/*      */       
/* 2502 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_InvestEconomy.json");
/* 2503 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_InvestTax.json");
/* 2504 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_InvestManpower.json");
/* 2505 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_InvestGrowth.json");
/* 2506 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_InvestInfrastructure.json");
/*      */       
/* 2508 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_CoreCreation.json");
/* 2509 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Conversion.json");
/* 2510 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_WonderConstruction.json");
/*      */       
/* 2512 */       for (i = 0; i < 1000; i++) {
/* 2513 */         if (FileManager.loadFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Armies_" + i + ".json").exists()) {
/* 2514 */           deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Armies_" + i + ".json");
/*      */         }
/*      */       } 
/*      */       
/* 2518 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Provinces_Plagues.json");
/*      */ 
/*      */       
/* 2521 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "PlayerData.json");
/* 2522 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "PlayerStats.json");
/* 2523 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "PlayerStats2.json");
/* 2524 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "PlayerStats3.json");
/*      */ 
/*      */ 
/*      */       
/* 2528 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "UnlockedTechnologies.json");
/* 2529 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "ResearchProgress.json");
/* 2530 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Advantages.json");
/* 2531 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Laws.json");
/* 2532 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "RecruitArmy.json");
/* 2533 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "RecruitArmyCreate.json");
/*      */       
/* 2535 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "NukesProduction.json");
/*      */       
/* 2537 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Rulers.json");
/* 2538 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "RulersBonuses.json");
/*      */       
/* 2540 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AdvisorAdministration.json");
/* 2541 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AdvisorAdministrationBonuses.json");
/*      */       
/* 2543 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AdvisorEconomy.json");
/* 2544 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AdvisorEconomyBonuses.json");
/*      */       
/* 2546 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AdvisorInnovation.json");
/* 2547 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AdvisorInnovationBonuses.json");
/*      */       
/* 2549 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AdvisorMilitary.json");
/* 2550 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AdvisorMilitaryBonuses.json");
/*      */       
/* 2552 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "GeneralsNotAssigned.json");
/*      */       
/* 2554 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "EventsVariables.json");
/* 2555 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "EventsVariables2.json");
/*      */       
/* 2557 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Civs.json");
/* 2558 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Civs2.json");
/* 2559 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Civs3.json");
/* 2560 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Civs4.json");
/*      */       
/* 2562 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "EventsData.json");
/* 2563 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "EventsData2.json");
/* 2564 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "EventsData3.json");
/*      */       
/* 2566 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "BonusesTemp.json");
/*      */       
/* 2568 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "GoldenAge.json");
/* 2569 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Loans.json");
/* 2570 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Legacies.json");
/*      */       
/* 2572 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "MoveUnits.json");
/*      */       
/* 2574 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Battles.json");
/*      */       
/* 2576 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Plagues.json");
/*      */       
/* 2578 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Relations.json");
/* 2579 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Relations2.json");
/* 2580 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Alliances.json");
/* 2581 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Guarantee.json");
/* 2582 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Defensive.json");
/* 2583 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Trcues.json");
/* 2584 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "NonAggression.json");
/* 2585 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "MilitaryAccess.json");
/* 2586 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AllianceSpecial.json");
/* 2587 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Rivals.json");
/* 2588 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "RelationsImprove.json");
/* 2589 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "RelationsDamage.json");
/* 2590 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Vassals.json");
/* 2591 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "StrategicCanals.json");
/*      */       
/* 2593 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Wars.json");
/*      */       
/* 2594 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AI_Merge.json");
/* 2595 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AI_CreateNewArmy.json");
/* 2596 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AI_Diplomacy.json");
/* 2597 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "AI_Budget.json");
/*      */       
/* 2599 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "Rebels.json");
/* 2600 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey + "/" + "RebelsMoveUnits.json");
/*      */       
/* 2602 */       deleteFile("saves/" + Game.map.getFile_ActiveMap_Path() + deleteKey);
/*      */     
/*      */     }
/* 2605 */     catch (Exception ex) {
/* 2606 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/* 2611 */       if (updateList) {
/*      */         FileHandle fileList;
/*      */         
/* 2614 */         if (FileManager.IS_MAC) {
/* 2615 */           fileList = Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         }
/* 2617 */         else if (CFG.readLocalFiles()) {
/* 2618 */           fileList = Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         } else {
/*      */           
/* 2621 */           fileList = Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/*      */         } 
/*      */         
/* 2624 */         if (fileList.exists()) {
/* 2625 */           String[] tempTags = fileList.readString().split(";");
/*      */           
/* 2627 */           if (tempTags.length > 1) {
/* 2628 */             String nListKeys = "";
/*      */             
/* 2630 */             for (int i = 0; i < tempTags.length; i++) {
/* 2631 */               if (!tempTags[i].equals(deleteKey)) {
/* 2632 */                 nListKeys = nListKeys + tempTags[i] + ";";
/*      */               }
/*      */             } 
/*      */             
/* 2636 */             FileHandle fileSave = FileManager.getSaveType("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt");
/* 2637 */             fileSave.writeString(nListKeys, false);
/*      */           
/*      */           }
/* 2640 */           else if (Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").exists()) {
/* 2641 */             Gdx.files.external("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").delete();
/* 2642 */           } else if (Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").exists()) {
/* 2643 */             Gdx.files.local("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").delete();
/* 2644 */           } else if (Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").exists()) {
/* 2645 */             Gdx.files.internal("saves/" + Game.map.getFile_ActiveMap_Path() + "AoH.txt").delete();
/*      */           }
/*      */         
/*      */         } 
/*      */       } 
/* 2650 */     } catch (Exception ex) {
/* 2651 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\SaveGameManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
