/*     */ package aoc.kingdoms.lukasz.jakowski.SaveLoad;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorder;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNameData;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNamesManager;
/*     */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioSettings;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonWriter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class SaveManager
/*     */ {
/*     */   public static final Json getJson() {
/*  24 */     Json json = new Json();
/*  25 */     json.setTypeName(null);
/*  26 */     json.setUsePrototypes(false);
/*  27 */     json.setIgnoreUnknownFields(true);
/*  28 */     json.setOutputType(JsonWriter.OutputType.javascript);
/*     */     
/*  30 */     return json;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int iNeighboringProvincesPerFile = 2000;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class ScenarioData_Army
/*     */   {
/*     */     public int ProvinceID;
/*     */ 
/*     */ 
/*     */     
/*  47 */     public List<Integer> UnitTypeID = new ArrayList<>();
/*  48 */     public List<Integer> ArmyID = new ArrayList<>();
/*     */   }
/*     */   
/*     */   public static final void saveScenarioArmies() {
/*  52 */     ArrayList<ScenarioData_Army> tempDetails = new ArrayList<>();
/*     */     
/*  54 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  55 */       if (Game.getProvince(i).getCivID() > 0 && Game.getProvince(i).getArmySize() > 0) {
/*     */         try {
/*  57 */           ScenarioData_Army tArmy = new ScenarioData_Army();
/*     */           
/*  59 */           tArmy.ProvinceID = i;
/*     */           
/*  61 */           for (int j = 0; j < (Game.getProvince(i).getArmy(0)).iArmyRegimentSize; j++) {
/*  62 */             tArmy.UnitTypeID.add(Integer.valueOf(((ArmyRegiment)(Game.getProvince(i).getArmy(0)).lArmyRegiment.get(j)).uID));
/*  63 */             tArmy.ArmyID.add(Integer.valueOf(((ArmyRegiment)(Game.getProvince(i).getArmy(0)).lArmyRegiment.get(j)).aID));
/*     */           } 
/*     */           
/*  66 */           if (tArmy.UnitTypeID.size() > 0) {
/*  67 */             tempDetails.add(tArmy);
/*     */           }
/*  69 */         } catch (Exception ex) {
/*  70 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/*  75 */     Json json = getJson();
/*     */     
/*  77 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Armies.json");
/*  78 */     file.writeString(json.prettyPrint(tempDetails), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ScenarioData_Buildings
/*     */   {
/*     */     public int pid;
/*     */     
/*  86 */     public List<Integer> b0 = new ArrayList<>();
/*  87 */     public List<Integer> b1 = new ArrayList<>();
/*     */   }
/*     */   
/*     */   public static final void saveScenarioBuildings() {
/*  91 */     ArrayList<ScenarioData_Buildings> tempDetails = new ArrayList<>();
/*     */     
/*  93 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  94 */       if (Game.getProvince(i).getCivID() > 0 && (Game.getProvince(i)).iBuildingsSize > 0) {
/*     */         try {
/*  96 */           ScenarioData_Buildings tData = new ScenarioData_Buildings();
/*     */           
/*  98 */           tData.pid = i;
/*     */           
/* 100 */           for (int j = 0; j < (Game.getProvince(i)).iBuildingsSize; j++) {
/* 101 */             tData.b0.add(Integer.valueOf(Game.getProvince(i).getBuildings(j).getBuilding()));
/* 102 */             tData.b1.add(Integer.valueOf(Game.getProvince(i).getBuildings(j).getBuildingID()));
/*     */           } 
/*     */           
/* 105 */           if (tData.b0.size() > 0) {
/* 106 */             tempDetails.add(tData);
/*     */           }
/* 108 */         } catch (Exception ex) {
/* 109 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 114 */     Json json = getJson();
/*     */     
/* 116 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Buildings.json");
/* 117 */     file.writeString(json.prettyPrint(tempDetails), false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class ScenarioData_Relations
/*     */   {
/*     */     public int c;
/*     */ 
/*     */     
/* 127 */     public List<Integer> w = new ArrayList<>();
/*     */     
/* 129 */     public List<Integer> r = new ArrayList<>();
/*     */   }
/*     */   
/*     */   public static final void saveScenarioRelations() {
/* 133 */     ArrayList<ScenarioData_Relations> tData = new ArrayList<>();
/*     */     
/* 135 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 136 */       if ((Game.getCiv(i)).diplomacy.relation.size() > 0) {
/* 137 */         ScenarioData_Relations nData = new ScenarioData_Relations();
/* 138 */         nData.c = i;
/*     */         
/* 140 */         for (Map.Entry<Integer, Float> entry : (Iterable<Map.Entry<Integer, Float>>)(Game.getCiv(i)).diplomacy.relation.entrySet()) {
/* 141 */           nData.w.add(entry.getKey());
/* 142 */           nData.r.add(Integer.valueOf(((Float)entry.getValue()).intValue()));
/*     */         } 
/*     */         
/* 145 */         tData.add(nData);
/*     */       } 
/*     */     } 
/*     */     
/* 149 */     Json json = getJson();
/*     */     
/* 151 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Relations.json");
/* 152 */     file.writeString(json.toJson(tData), false);
/*     */     
/* 154 */     tData.clear();
/* 155 */     tData = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class ScenarioData_Diplomacy
/*     */   {
/*     */     public int pid;
/*     */ 
/*     */     
/* 165 */     public List<Integer> w0 = new ArrayList<>();
/*     */     
/* 167 */     public List<Integer> t0 = new ArrayList<>();
/*     */   }
/*     */   
/*     */   public static final void saveScenarioAlliances() {
/* 171 */     ArrayList<ScenarioData_Diplomacy> tData = new ArrayList<>();
/*     */     
/* 173 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 174 */       if ((Game.getCiv(i)).diplomacy.alliance.size() > 0) {
/* 175 */         ScenarioData_Diplomacy nData = new ScenarioData_Diplomacy();
/* 176 */         nData.pid = i;
/*     */         
/* 178 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.alliance.values()) {
/* 179 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/* 180 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*     */         } 
/*     */         
/* 183 */         tData.add(nData);
/*     */       } 
/*     */     } 
/*     */     
/* 187 */     Json json = getJson();
/*     */     
/* 189 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Alliances.json");
/* 190 */     file.writeString(json.toJson(tData), false);
/*     */     
/* 192 */     tData.clear();
/* 193 */     tData = null;
/*     */   }
/*     */   
/*     */   public static final void saveScenarioDefensive() {
/* 197 */     ArrayList<ScenarioData_Diplomacy> tData = new ArrayList<>();
/*     */     
/* 199 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 200 */       if ((Game.getCiv(i)).diplomacy.defensivePact.size() > 0) {
/* 201 */         ScenarioData_Diplomacy nData = new ScenarioData_Diplomacy();
/* 202 */         nData.pid = i;
/*     */         
/* 204 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.defensivePact.values()) {
/* 205 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/* 206 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*     */         } 
/*     */         
/* 209 */         tData.add(nData);
/*     */       } 
/*     */     } 
/*     */     
/* 213 */     Json json = getJson();
/*     */     
/* 215 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Defensive.json");
/* 216 */     file.writeString(json.toJson(tData), false);
/*     */     
/* 218 */     tData.clear();
/* 219 */     tData = null;
/*     */   }
/*     */   
/*     */   public static final void saveScenarioAlliancesSpecial() {
/* 223 */     Json json = getJson();
/*     */     
/* 225 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "AlliancesSpecial.json");
/* 226 */     file.writeString(json.toJson(Game.alliancesSpecial), false);
/*     */   }
/*     */   
/*     */   public static final void saveScenarioTruces() {
/* 230 */     ArrayList<ScenarioData_Diplomacy> tData = new ArrayList<>();
/*     */     
/* 232 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 233 */       if ((Game.getCiv(i)).diplomacy.truce.size() > 0) {
/* 234 */         ScenarioData_Diplomacy nData = new ScenarioData_Diplomacy();
/* 235 */         nData.pid = i;
/*     */         
/* 237 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.truce.values()) {
/* 238 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/* 239 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*     */         } 
/*     */         
/* 242 */         tData.add(nData);
/*     */       } 
/*     */     } 
/*     */     
/* 246 */     Json json = getJson();
/*     */     
/* 248 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Truces.json");
/* 249 */     file.writeString(json.toJson(tData), false);
/*     */     
/* 251 */     tData.clear();
/* 252 */     tData = null;
/*     */   }
/*     */   
/*     */   public static final void saveScenarioNonAggression() {
/* 256 */     ArrayList<ScenarioData_Diplomacy> tData = new ArrayList<>();
/*     */     
/* 258 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 259 */       if ((Game.getCiv(i)).diplomacy.nonAggressionPact.size() > 0) {
/* 260 */         ScenarioData_Diplomacy nData = new ScenarioData_Diplomacy();
/* 261 */         nData.pid = i;
/*     */         
/* 263 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.nonAggressionPact.values()) {
/* 264 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/* 265 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*     */         } 
/*     */         
/* 268 */         tData.add(nData);
/*     */       } 
/*     */     } 
/*     */     
/* 272 */     Json json = getJson();
/*     */     
/* 274 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "NonAggression.json");
/* 275 */     file.writeString(json.toJson(tData), false);
/*     */     
/* 277 */     tData.clear();
/* 278 */     tData = null;
/*     */   }
/*     */   
/*     */   public static final void saveScenarioMilitaryAccess() {
/* 282 */     ArrayList<ScenarioData_Diplomacy> tData = new ArrayList<>();
/*     */     
/* 284 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 285 */       if ((Game.getCiv(i)).diplomacy.militaryAccess.size() > 0) {
/* 286 */         ScenarioData_Diplomacy nData = new ScenarioData_Diplomacy();
/* 287 */         nData.pid = i;
/*     */         
/* 289 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.militaryAccess.values()) {
/* 290 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/* 291 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*     */         } 
/*     */         
/* 294 */         tData.add(nData);
/*     */       } 
/*     */     } 
/*     */     
/* 298 */     Json json = getJson();
/*     */     
/* 300 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "MilitaryAccess.json");
/* 301 */     file.writeString(json.toJson(tData), false);
/*     */     
/* 303 */     tData.clear();
/* 304 */     tData = null;
/*     */   }
/*     */   
/*     */   public static final void saveScenarioGuarantee() {
/* 308 */     ArrayList<ScenarioData_Diplomacy> tData = new ArrayList<>();
/*     */     
/* 310 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 311 */       if ((Game.getCiv(i)).diplomacy.guarantee.size() > 0) {
/* 312 */         ScenarioData_Diplomacy nData = new ScenarioData_Diplomacy();
/* 313 */         nData.pid = i;
/*     */         
/* 315 */         for (Diplomacy.DiplomacyData dData : (Game.getCiv(i)).diplomacy.guarantee.values()) {
/* 316 */           nData.w0.add(Integer.valueOf(dData.iCivID));
/* 317 */           nData.t0.add(Integer.valueOf(dData.iTurnID));
/*     */         } 
/*     */         
/* 320 */         tData.add(nData);
/*     */       } 
/*     */     } 
/*     */     
/* 324 */     Json json = getJson();
/*     */     
/* 326 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Guarantee.json");
/* 327 */     file.writeString(json.toJson(tData), false);
/*     */     
/* 329 */     tData.clear();
/* 330 */     tData = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void saveProvinceDetails() {
/* 336 */     ArrayList<LoadManager.ProvinceDetails> tempDetails = new ArrayList<>();
/*     */     
/* 338 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 339 */       LoadManager.ProvinceDetails provinceDetails = new LoadManager.ProvinceDetails();
/*     */       
/* 341 */       if (Game.getProvince(i).getLevelOfPort() >= -1) {
/* 342 */         if (Game.getProvince(i).getTerrainID() == 0) {
/* 343 */           Game.getProvince(i).setTerrainID(1);
/*     */         }
/*     */         
/* 346 */         if (Game.getProvince(i).getContinent() == 0) {
/* 347 */           Game.getProvince(i).setContinent(1);
/*     */         }
/*     */       } 
/*     */       
/* 351 */       provinceDetails.pid = i;
/* 352 */       provinceDetails.co = Game.getProvince(i).getContinent();
/* 353 */       provinceDetails.re = Game.getProvince(i).getGeoRegion();
/* 354 */       provinceDetails.tr = Game.getProvince(i).getTerrainID();
/* 355 */       provinceDetails.lp = Math.min(Game.getProvince(i).getLevelOfPort(), -1);
/* 356 */       provinceDetails.gr = Game.getProvince(i).getGrowthRate();
/* 357 */       provinceDetails.bd = (Game.getProvince(i)).BaseDevelopment;
/* 358 */       provinceDetails.rs = Game.getProvince(i).getResourceID();
/* 359 */       provinceDetails.sx = Game.getProvince(i).getShiftX() / Game.mapBG.iMapScale;
/* 360 */       provinceDetails.sy = Game.getProvince(i).getShiftY() / Game.mapBG.iMapScale;
/*     */       
/* 362 */       tempDetails.add(provinceDetails);
/*     */     } 
/*     */     
/* 365 */     Json json = getJson();
/*     */     
/* 367 */     json.setElementType(LoadManager.ConfigJson.class, "Data", LoadManager.Data_ProvincePoints.class);
/*     */     
/* 369 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceDetails.json");
/*     */     
/* 371 */     file.writeString(json.toJson(tempDetails), false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void saveProvinceNeighboringProvinces() {
/* 379 */     ArrayList<LoadManager.Data_ProvinceBorder> tempDetails = new ArrayList<>();
/*     */     
/* 381 */     int tAdded = 0;
/* 382 */     int fileID = 0;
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
/* 395 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 396 */       int j; for (j = 0; j < Game.getProvince(i).getProvinceBordersLandByLandSize(); j++) {
/* 397 */         LoadManager.Data_ProvinceBorder provinceNeighboringProvince = new LoadManager.Data_ProvinceBorder();
/*     */         
/* 399 */         provinceNeighboringProvince.pid = i;
/* 400 */         provinceNeighboringProvince.wp = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandByLand().get(j)).withProvinceID;
/*     */         
/* 402 */         provinceNeighboringProvince.px = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandByLand().get(j)).lPointsX;
/* 403 */         provinceNeighboringProvince.py = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandByLand().get(j)).lPointsY;
/*     */         
/* 405 */         tempDetails.add(provinceNeighboringProvince);
/*     */         
/* 407 */         tAdded++;
/*     */       } 
/*     */       
/* 410 */       for (j = 0; j < Game.getProvince(i).getProvinceBordersLandBySeaSize(); j++) {
/* 411 */         LoadManager.Data_ProvinceBorder provinceNeighboringProvince = new LoadManager.Data_ProvinceBorder();
/*     */         
/* 413 */         provinceNeighboringProvince.pid = i;
/* 414 */         provinceNeighboringProvince.wp = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandBySea().get(j)).withProvinceID;
/*     */         
/* 416 */         provinceNeighboringProvince.px = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandBySea().get(j)).lPointsX;
/* 417 */         provinceNeighboringProvince.py = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandBySea().get(j)).lPointsY;
/*     */         
/* 419 */         tempDetails.add(provinceNeighboringProvince);
/*     */         
/* 421 */         tAdded++;
/*     */       } 
/*     */       
/* 424 */       for (j = 0; j < Game.getProvince(i).getProvinceBordersSeaBySeaSize(); j++) {
/* 425 */         LoadManager.Data_ProvinceBorder provinceNeighboringProvince = new LoadManager.Data_ProvinceBorder();
/*     */         
/* 427 */         provinceNeighboringProvince.pid = i;
/* 428 */         provinceNeighboringProvince.wp = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersSeaBySea().get(j)).withProvinceID;
/*     */         
/* 430 */         provinceNeighboringProvince.px = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersSeaBySea().get(j)).lPointsX;
/* 431 */         provinceNeighboringProvince.py = ((ProvinceBorder)Game.getProvince(i).getProvinceBordersSeaBySea().get(j)).lPointsY;
/*     */         
/* 433 */         tempDetails.add(provinceNeighboringProvince);
/*     */         
/* 435 */         tAdded++;
/*     */       } 
/*     */       
/* 438 */       if (tAdded >= 2000) {
/* 439 */         Json json = getJson();
/*     */         
/* 441 */         json.setElementType(LoadManager.ConfigJson.class, "Data", LoadManager.Data_ProvinceBorder.class);
/*     */         
/* 443 */         FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceNeighboringProvinces/ProvinceNeighboringProvinces" + ((fileID > 0) ? ("_" + fileID) : "") + ".json");
/*     */         
/* 445 */         file.writeString(json.toJson(tempDetails), false);
/*     */         
/* 447 */         tempDetails.clear();
/* 448 */         tAdded = 0;
/* 449 */         fileID++;
/*     */       } 
/*     */     } 
/*     */     
/* 453 */     if (tAdded > 0) {
/* 454 */       Json json = getJson();
/*     */       
/* 456 */       json.setElementType(LoadManager.ConfigJson.class, "Data", LoadManager.Data_ProvinceBorder.class);
/*     */       
/* 458 */       FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceNeighboringProvinces/ProvinceNeighboringProvinces" + ((fileID > 0) ? ("_" + fileID) : "") + ".json");
/*     */       
/* 460 */       file.writeString(json.toJson(tempDetails), false);
/*     */       
/* 462 */       tempDetails.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void saveScenarioDetails() {
/*     */     try {
/* 468 */       ArrayList<MapScenarios.ScenarioCivData> tempDetails = new ArrayList<>();
/*     */       
/* 470 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 471 */         MapScenarios.ScenarioCivData tCivID = (Game.getCiv(i)).scenarioEditorData;
/*     */         
/* 473 */         tCivID.CivTAG = Game.getCiv(i).getCivTag();
/* 474 */         tCivID.CivID = Game.getCiv(i).getCivID();
/* 475 */         tCivID.CPID = Game.getCiv(i).getCapitalProvinceID();
/* 476 */         tCivID.PCID = Game.getCiv(i).getPuppetOfCivID();
/*     */         
/* 478 */         tempDetails.add(tCivID);
/*     */       } 
/*     */       
/* 481 */       Json json = getJson();
/* 482 */       json.setSerializer(MapScenarios.ScenarioCivData.class, (Json.Serializer)new MapScenarios.ScenarioCivDataSerializer());
/*     */       
/* 484 */       FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Data.json");
/* 485 */       file.writeString(json.prettyPrint(tempDetails), false);
/* 486 */     } catch (Exception ex) {
/* 487 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void saveScenarioDetailsProvinces() {
/*     */     try {
/* 493 */       ArrayList<MapScenarios.ScenarioCivData_Provinces> tempDetails = new ArrayList<>();
/*     */       
/* 495 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 496 */         MapScenarios.ScenarioCivData_Provinces tCivID = new MapScenarios.ScenarioCivData_Provinces();
/*     */         
/* 498 */         int[] tempProvinces = new int[Game.getCiv(i).getNumOfProvinces()];
/*     */         
/* 500 */         for (int j = 0; j < Game.getCiv(i).getNumOfProvinces(); j++) {
/* 501 */           tempProvinces[j] = Game.getCiv(i).getProvinceID(j);
/*     */         }
/*     */         
/* 504 */         tCivID.Provinces = tempProvinces;
/* 505 */         tempDetails.add(tCivID);
/*     */       } 
/*     */       
/* 508 */       Json json = getJson();
/*     */       
/* 510 */       FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "DataProvinces.json");
/* 511 */       file.writeString(json.prettyPrint(tempDetails), false);
/* 512 */     } catch (Exception ex) {
/* 513 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void saveScenarioCores() {
/*     */     try {
/* 519 */       ArrayList<MapScenarios.ScenarioCoresData> tempDetails = new ArrayList<>();
/*     */       
/* 521 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 522 */         if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getWasteland() < 0 && Game.getProvince(i).getCivID() > 0) {
/* 523 */           Game.getProvince(i).updateHaveACore();
/*     */           
/* 525 */           if (!(Game.getProvince(i)).haveACore || (Game.getProvince(i)).iCoresSize > 1) {
/* 526 */             MapScenarios.ScenarioCoresData tCores = new MapScenarios.ScenarioCoresData();
/*     */             
/* 528 */             tCores.id = i;
/* 529 */             tCores.Cores = new ArrayList();
/*     */             
/* 531 */             if ((Game.getProvince(i)).iCoresSize == 0) {
/* 532 */               tCores.Cores.add(Integer.valueOf(0));
/*     */             } else {
/*     */               
/* 535 */               for (int j = 0; j < (Game.getProvince(i)).iCoresSize; j++) {
/* 536 */                 tCores.Cores.add(Integer.valueOf(Game.getProvince(i).getCore(j)));
/*     */               }
/*     */             } 
/*     */             
/* 540 */             if (tCores.Cores.size() > 0) {
/* 541 */               tempDetails.add(tCores);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 547 */       Json json = getJson();
/*     */       
/* 549 */       FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Cores.json");
/* 550 */       file.writeString(json.prettyPrint(tempDetails), false);
/* 551 */     } catch (Exception ex) {
/* 552 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void saveScenarioReligion() {
/*     */     try {
/* 558 */       ArrayList<MapScenarios.ScenarioReligionData> tempDetails = new ArrayList<>();
/*     */       
/* 560 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 561 */         if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getWasteland() < 0 && 
/* 562 */           Game.getCiv(Game.getProvince(i).getCivID()).getReligionID() != ((Integer)Game.mapScenarios.editorProvinceReligion.get(i)).intValue() && ((Integer)Game.mapScenarios.editorProvinceReligion.get(i)).intValue() >= 0) {
/* 563 */           MapScenarios.ScenarioReligionData tReligion = new MapScenarios.ScenarioReligionData();
/*     */           
/* 565 */           tReligion.id = i;
/* 566 */           tReligion.rel = ((Integer)Game.mapScenarios.editorProvinceReligion.get(i)).intValue();
/*     */           
/* 568 */           tempDetails.add(tReligion);
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 573 */       Json json = getJson();
/*     */       
/* 575 */       FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "Religions.json");
/* 576 */       file.writeString(json.prettyPrint(tempDetails), false);
/* 577 */     } catch (Exception ex) {
/* 578 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void saveProvinceNamesPoints() {
/* 585 */     ArrayList<LoadManager.ProvinceNamesPoints> tempData = new ArrayList<>();
/*     */     
/* 587 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 588 */       LoadManager.ProvinceNamesPoints provincePoints = new LoadManager.ProvinceNamesPoints();
/*     */       
/* 590 */       if (ProvinceNamesManager.provinceNames.get(i) != null) {
/* 591 */         provincePoints.pid = i;
/* 592 */         provincePoints.fX = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(i)).fX / Game.mapBG.iMapScale;
/* 593 */         provincePoints.fY = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(i)).fY / Game.mapBG.iMapScale;
/* 594 */         provincePoints.fX2 = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(i)).fX2 / Game.mapBG.iMapScale;
/* 595 */         provincePoints.fY2 = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(i)).fY2 / Game.mapBG.iMapScale;
/* 596 */         provincePoints.cx = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(i)).fCenterX / Game.mapBG.iMapScale;
/* 597 */         provincePoints.cy = ((ProvinceNameData)ProvinceNamesManager.provinceNames.get(i)).fCenterY / Game.mapBG.iMapScale;
/*     */       }
/*     */       else {
/*     */         
/* 601 */         provincePoints.pid = i;
/* 602 */         provincePoints.fX = ProvinceNamesManager.NULL_INDICATOR;
/* 603 */         provincePoints.fY = ProvinceNamesManager.NULL_INDICATOR;
/* 604 */         provincePoints.fX2 = ProvinceNamesManager.NULL_INDICATOR;
/* 605 */         provincePoints.fY2 = ProvinceNamesManager.NULL_INDICATOR;
/* 606 */         provincePoints.cx = ProvinceNamesManager.NULL_INDICATOR;
/* 607 */         provincePoints.cy = ProvinceNamesManager.NULL_INDICATOR;
/*     */       } 
/*     */       
/* 610 */       tempData.add(provincePoints);
/*     */     } 
/*     */     
/* 613 */     Json json = getJson();
/*     */     
/* 615 */     json.setElementType(LoadManager.ConfigJson.class, "Data", LoadManager.ProvinceNamesPoints.class);
/*     */     
/* 617 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceNamePoints.json");
/*     */     
/* 619 */     file.writeString(json.toJson(tempData), false);
/*     */   }
/*     */   
/*     */   public static final void saveScenariosList() {
/* 623 */     String tList = "";
/*     */     
/* 625 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "Scenarios.txt").exists()) {
/* 626 */       FileHandle file2 = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "Scenarios.txt");
/*     */       
/* 628 */       String tempTags = file2.readString();
/* 629 */       tList = tempTags;
/*     */       
/* 631 */       String[] tSplited = tempTags.split(";");
/*     */       
/* 633 */       boolean add = true;
/*     */       
/* 635 */       for (int i = 0, iSize = tSplited.length; i < iSize; i++) {
/* 636 */         if (tSplited[i].equals(ScenarioSettings.sTag)) {
/* 637 */           add = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 642 */       if (add) {
/* 643 */         tList = tList + ScenarioSettings.sTag + ";";
/*     */       }
/*     */     } else {
/*     */       
/* 647 */       tList = tList + ScenarioSettings.sTag + ";";
/*     */     } 
/*     */     
/* 650 */     FileHandle fileSave = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "Scenarios.txt");
/* 651 */     fileSave.writeString(tList, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void saveFormableCiv() {
/* 657 */     Json json = getJson();
/*     */     
/* 659 */     json.setElementType(FormableCivManager.ConfigJson.class, "Data", FormableCivManager.FormableCiv.class);
/*     */     
/* 661 */     FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "data/" + FormableCivManager.activeFormableCiv.FormableCivTag + ".txt");
/* 662 */     file.writeString(json.prettyPrint(FormableCivManager.activeFormableCiv), false);
/*     */ 
/*     */ 
/*     */     
/* 666 */     String tList = "";
/*     */     
/* 668 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt").exists()) {
/* 669 */       FileHandle file2 = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt");
/*     */       
/* 671 */       String tempTags = file2.readString();
/* 672 */       tList = tempTags;
/*     */       
/* 674 */       String[] tSplited = tempTags.split(";");
/*     */       
/* 676 */       boolean add = true;
/*     */       
/* 678 */       for (int i = 0, iSize = tSplited.length; i < iSize; i++) {
/* 679 */         if (tSplited[i].equals(FormableCivManager.activeFormableCiv.FormableCivTag + ".txt")) {
/* 680 */           add = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 685 */       if (add) {
/* 686 */         tList = tList + FormableCivManager.activeFormableCiv.FormableCivTag + ".txt;";
/*     */       }
/*     */     } else {
/*     */       
/* 690 */       tList = tList + FormableCivManager.activeFormableCiv.FormableCivTag + ".txt;";
/*     */     } 
/*     */     
/* 693 */     FileHandle fileSave = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt");
/* 694 */     fileSave.writeString(tList, false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\SaveManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */