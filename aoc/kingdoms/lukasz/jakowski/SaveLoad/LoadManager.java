/*     */ package aoc.kingdoms.lukasz.jakowski.SaveLoad;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorder;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceCut;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNameData;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNamesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData10;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData2;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData3;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData4;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData5;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData6;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData7;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData8;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData9;
/*     */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData_Population;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LoadManager
/*     */ {
/*     */   public static class ConfigJson
/*     */   {
/*     */     public String Age_of_History;
/*     */     public ArrayList Data;
/*     */   }
/*     */   
/*     */   public static class Data_ProvincePoints
/*     */   {
/*     */     List<Short> pX;
/*     */     List<Short> pY;
/*     */   }
/*  49 */   public static int loadProvincePointsFileID = 0;
/*     */   
/*     */   public static final boolean loadProvincePoints() {
/*     */     try {
/*  53 */       if (loadProvincePoints(loadProvincePointsFileID++)) {
/*  54 */         return true;
/*     */       }
/*     */       
/*  57 */       Game.iProvincesSize = Game.lProvinces.size();
/*  58 */     } catch (Exception ex) {
/*  59 */       CFG.LOG(ex);
/*     */     } 
/*     */     
/*  62 */     return false;
/*     */   }
/*     */   
/*     */   private static final boolean loadProvincePoints(int id) {
/*     */     try {
/*  67 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvincePoints/ProvincePoints" + ((id > 0) ? ("_" + id) : "") + ".json");
/*     */       
/*  69 */       String fileContent = fileList.readString();
/*  70 */       Json json = new Json();
/*     */       
/*  72 */       json.setElementType(ConfigJson.class, "Data", Data_ProvincePoints.class);
/*  73 */       ConfigJson data = (ConfigJson)json.fromJson(ConfigJson.class, fileContent);
/*     */       
/*  75 */       int tempProvinceID = Game.lProvinces.size();
/*     */       
/*  77 */       for (Object e : data.Data) {
/*  78 */         Data_ProvincePoints tempData = (Data_ProvincePoints)e;
/*     */         
/*  80 */         Game.lProvinces.add(new Province(tempProvinceID++, tempData.pX, tempData.pY));
/*  81 */         Game.lProvincesData.add(new ProvinceData());
/*  82 */         Game.lProvincesData2.add(new ProvinceData2());
/*  83 */         Game.lProvincesData3.add(new ProvinceData3());
/*  84 */         Game.lProvincesData4.add(new ProvinceData4());
/*  85 */         Game.lProvincesData5.add(new ProvinceData5());
/*  86 */         Game.lProvincesData6.add(new ProvinceData6());
/*  87 */         Game.lProvincesData7.add(new ProvinceData7());
/*  88 */         Game.lProvincesData8.add(new ProvinceData8());
/*  89 */         Game.lProvincesData9.add(new ProvinceData9());
/*  90 */         Game.lProvincesData10.add(new ProvinceData10());
/*  91 */         Game.lProvincesPopulation.add(new ProvinceData_Population());
/*     */         
/*  93 */         tempData = null;
/*     */       } 
/*     */       
/*  96 */       data = null;
/*  97 */       fileList = null;
/*  98 */       fileContent = null;
/*  99 */       return true;
/* 100 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 104 */       return false;
/*     */     } 
/*     */   }
/*     */   public static final void loadProvincePoints_Cut() {
/* 108 */     Game.cutProvinces = new ArrayList();
/*     */     
/*     */     try {
/* 111 */       for (int i = 0; i < 5000 && 
/* 112 */         loadProvincePoints_Cut(i); i++);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 117 */     catch (GdxRuntimeException ex) {
/* 118 */       CFG.LOG((Throwable)ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final boolean loadProvincePoints_Cut(int id) {
/*     */     try {
/* 124 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvincePoints_Cut/ProvincePoints_Cut" + ((id > 0) ? ("_" + id) : "") + ".json");
/*     */       
/* 126 */       String fileContent = fileList.readString();
/* 127 */       Json json = new Json();
/*     */       
/* 129 */       json.setElementType(ConfigJson.class, "Data", Data_ProvincePoints.class);
/* 130 */       ConfigJson data = (ConfigJson)json.fromJson(ConfigJson.class, fileContent);
/*     */       
/* 132 */       for (Object e : data.Data) {
/* 133 */         Data_ProvincePoints tempData = (Data_ProvincePoints)e;
/*     */         
/* 135 */         Game.cutProvinces.add(new ProvinceCut(tempData.pX, tempData.pY));
/*     */         
/* 137 */         tempData = null;
/*     */       } 
/*     */       
/* 140 */       data = null;
/*     */       
/* 142 */       return true;
/* 143 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 147 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Data_ProvinceBorder
/*     */   {
/*     */     public int pid;
/*     */     
/*     */     public int wp;
/*     */     
/*     */     public List<Integer> px;
/*     */     
/*     */     public List<Integer> py;
/*     */   }
/*     */   
/* 164 */   public static int loadProvinceBorderFileID = 0;
/*     */ 
/*     */   
/*     */   public static final boolean loadProvinceBorder() {
/*     */     try {
/* 169 */       int id = loadProvinceBorderFileID++;
/*     */       
/* 171 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceNeighboringProvinces/ProvinceNeighboringProvinces" + ((id > 0) ? ("_" + id) : "") + ".json");
/*     */       
/* 173 */       Json json = new Json();
/* 174 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 176 */       for (JsonValue jValue : tempArrayData) {
/* 177 */         Data_ProvinceBorder tempData = (Data_ProvinceBorder)json.readValue(Data_ProvinceBorder.class, jValue);
/*     */         
/* 179 */         Game.getProvince(tempData.pid).addProvinceBorder(tempData.wp, tempData.px, tempData.py);
/*     */         
/* 181 */         tempData = null;
/*     */       } 
/*     */       
/* 184 */       tempArrayData.clear();
/* 185 */       tempArrayData = null;
/*     */       
/* 187 */       fileList = null;
/* 188 */       return true;
/* 189 */     } catch (Exception exception) {
/*     */ 
/*     */     
/* 192 */     } catch (GdxRuntimeException ex) {
/* 193 */       CFG.LOG((Throwable)ex);
/*     */     } 
/*     */     
/* 196 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadScenarioArmies() {
/*     */     try {
/* 203 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Armies.json");
/*     */       
/* 205 */       Json json = new Json();
/* 206 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 208 */       for (JsonValue jValue : tempArrayData) {
/* 209 */         SaveManager.ScenarioData_Army tempData = (SaveManager.ScenarioData_Army)json.readValue(SaveManager.ScenarioData_Army.class, jValue);
/*     */         
/* 211 */         if (tempData.ProvinceID >= 0 && tempData.ProvinceID < Game.getProvincesSize() && Game.getProvince(tempData.ProvinceID).getCivID() > 0) {
/* 212 */           List<ArmyRegiment> nArmyRegiment = new ArrayList<>();
/*     */           
/* 214 */           for (int i = 0, iSize = tempData.UnitTypeID.size(); i < iSize; i++) {
/* 215 */             nArmyRegiment.add(new ArmyRegiment(((Integer)tempData.UnitTypeID.get(i)).intValue(), ((Integer)tempData.ArmyID.get(i)).intValue()));
/*     */           }
/*     */           
/* 218 */           if (nArmyRegiment.size() > 0) {
/* 219 */             Game.getProvince(tempData.ProvinceID).addArmy(new ArmyDivision(Game.getProvince(tempData.ProvinceID).getCivID(), tempData.ProvinceID, nArmyRegiment));
/*     */           }
/*     */         } 
/*     */         
/* 223 */         tempData = null;
/*     */       } 
/*     */       
/* 226 */       tempArrayData.clear();
/* 227 */       tempArrayData = null;
/* 228 */     } catch (Exception ex) {
/* 229 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadScenarioBuildings() {
/*     */     try {
/* 237 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Buildings.json");
/*     */       
/* 239 */       Json json = new Json();
/* 240 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 242 */       for (JsonValue jValue : tempArrayData) {
/* 243 */         SaveManager.ScenarioData_Buildings tempData = (SaveManager.ScenarioData_Buildings)json.readValue(SaveManager.ScenarioData_Buildings.class, jValue);
/*     */         
/* 245 */         if (tempData.pid >= 0 && tempData.pid < Game.getProvincesSize() && Game.getProvince(tempData.pid).getCivID() > 0) {
/* 246 */           for (int i = 0, iSize = tempData.b0.size(); i < iSize; i++) {
/* 247 */             Game.getProvince(tempData.pid).addNewBuilding_LoadScenario(new ProvinceConstructedBuilding(((Integer)tempData.b0.get(i)).intValue(), ((Integer)tempData.b1.get(i)).intValue()));
/*     */           }
/*     */         }
/*     */       } 
/*     */       
/* 252 */       tempArrayData.clear();
/* 253 */       tempArrayData = null;
/* 254 */     } catch (Exception ex) {
/* 255 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadScenarioRelations() {
/*     */     try {
/* 263 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Relations.json");
/*     */       
/* 265 */       Json json = new Json();
/* 266 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 268 */       for (JsonValue jValue : tempArrayData) {
/* 269 */         SaveManager.ScenarioData_Relations tempData = (SaveManager.ScenarioData_Relations)json.readValue(SaveManager.ScenarioData_Relations.class, jValue);
/*     */         
/* 271 */         if (tempData.c > 0 && tempData.c < Game.getCivsSize()) {
/* 272 */           for (int i = tempData.w.size() - 1; i >= 0; i--) {
/* 273 */             (Game.getCiv(tempData.c)).diplomacy.setRelation(tempData.c, ((Integer)tempData.w.get(i)).intValue(), ((Integer)tempData.r.get(i)).intValue());
/*     */           }
/*     */         }
/*     */         
/* 277 */         tempData = null;
/*     */       } 
/*     */       
/* 280 */       tempArrayData.clear();
/* 281 */       tempArrayData = null;
/* 282 */     } catch (Exception ex) {
/* 283 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadScenarioAlliances() {
/*     */     try {
/* 291 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Alliances.json");
/*     */       
/* 293 */       Json json = new Json();
/* 294 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 296 */       for (JsonValue jValue : tempArrayData) {
/* 297 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*     */         
/* 299 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 300 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 301 */             (Game.getCiv(tempData.pid)).diplomacy.addAlliance(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 302 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addAlliance(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 307 */       tempArrayData.clear();
/* 308 */       tempArrayData = null;
/* 309 */     } catch (Exception ex) {
/* 310 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadScenarioDefensive() {
/*     */     try {
/* 316 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Defensive.json");
/*     */       
/* 318 */       Json json = new Json();
/* 319 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 321 */       for (JsonValue jValue : tempArrayData) {
/* 322 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*     */         
/* 324 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 325 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 326 */             (Game.getCiv(tempData.pid)).diplomacy.addDefensivePact(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 327 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addDefensivePact(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 332 */       tempArrayData.clear();
/* 333 */       tempArrayData = null;
/* 334 */     } catch (Exception ex) {
/* 335 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadScenarioTruces() {
/*     */     try {
/* 341 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Truces.json");
/*     */       
/* 343 */       Json json = new Json();
/* 344 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 346 */       for (JsonValue jValue : tempArrayData) {
/* 347 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*     */         
/* 349 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 350 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 351 */             (Game.getCiv(tempData.pid)).diplomacy.addTruce(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 352 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addTruce(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 357 */       tempArrayData.clear();
/* 358 */       tempArrayData = null;
/* 359 */     } catch (Exception ex) {
/* 360 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadScenarioAlliancesSpecial() {
/*     */     try {
/* 366 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "AlliancesSpecial.json");
/*     */       
/* 368 */       Json json = new Json();
/* 369 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 371 */       if (tempArrayData != null && tempArrayData.size() > 0) {
/* 372 */         for (JsonValue jValue : tempArrayData) {
/* 373 */           Alliance tempData = (Alliance)json.readValue(Alliance.class, jValue);
/*     */           
/* 375 */           Game.alliancesSpecial.add(tempData);
/*     */         } 
/*     */       }
/*     */       
/* 379 */       Game.alliancesSpecialSize = Game.alliancesSpecial.size();
/*     */       
/* 381 */       tempArrayData.clear();
/* 382 */       tempArrayData = null;
/* 383 */     } catch (Exception ex) {
/* 384 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadScenarioNonAggression() {
/*     */     try {
/* 390 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "NonAggression.json");
/*     */       
/* 392 */       Json json = new Json();
/* 393 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 395 */       for (JsonValue jValue : tempArrayData) {
/* 396 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*     */         
/* 398 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 399 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 400 */             (Game.getCiv(tempData.pid)).diplomacy.addNonAggressionPact(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 401 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addNonAggressionPact(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 406 */       tempArrayData.clear();
/* 407 */       tempArrayData = null;
/* 408 */     } catch (Exception ex) {
/* 409 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadScenarioMilitaryAccess() {
/*     */     try {
/* 415 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "MilitaryAccess.json");
/*     */       
/* 417 */       Json json = new Json();
/* 418 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 420 */       for (JsonValue jValue : tempArrayData) {
/* 421 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*     */         
/* 423 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 424 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 425 */             (Game.getCiv(tempData.pid)).diplomacy.addMilitaryAccess(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/*     */           }
/*     */         }
/*     */       } 
/*     */       
/* 430 */       tempArrayData.clear();
/* 431 */       tempArrayData = null;
/* 432 */     } catch (Exception ex) {
/* 433 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadScenarioGuarantee() {
/*     */     try {
/* 439 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + (String)Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID) + "/" + "Guarantee.json");
/*     */       
/* 441 */       Json json = new Json();
/* 442 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 444 */       for (JsonValue jValue : tempArrayData) {
/* 445 */         SaveManager.ScenarioData_Diplomacy tempData = (SaveManager.ScenarioData_Diplomacy)json.readValue(SaveManager.ScenarioData_Diplomacy.class, jValue);
/*     */         
/* 447 */         if (tempData.pid > 0 && tempData.pid < Game.getCivsSize()) {
/* 448 */           for (int i = tempData.w0.size() - 1; i >= 0; i--) {
/* 449 */             (Game.getCiv(tempData.pid)).diplomacy.addGuarantee(((Integer)tempData.w0.get(i)).intValue(), ((Integer)tempData.t0.get(i)).intValue());
/* 450 */             (Game.getCiv(((Integer)tempData.w0.get(i)).intValue())).diplomacy.addGuaranteeByCivID(tempData.pid, ((Integer)tempData.t0.get(i)).intValue());
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 455 */       tempArrayData.clear();
/* 456 */       tempArrayData = null;
/* 457 */     } catch (Exception ex) {
/* 458 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected static class ProvinceDetails
/*     */   {
/*     */     int pid;
/*     */ 
/*     */     
/*     */     int co;
/*     */     
/*     */     int re;
/*     */     
/*     */     int tr;
/*     */     
/*     */     int lp;
/*     */     
/* 477 */     int rs = -1;
/*     */     
/*     */     float gr;
/*     */     
/*     */     float bd;
/*     */     
/*     */     int sx;
/*     */     
/*     */     int sy;
/*     */   }
/*     */   
/*     */   public static final void loadProvinceMapData() {
/* 489 */     loadProvinceDetails();
/* 490 */     buildLevelOfPort();
/*     */   }
/*     */   
/*     */   public static class ConfigJson2 {
/*     */     public ArrayList Data;
/*     */   }
/*     */   
/*     */   public static final void loadProvinceDetails() {
/*     */     try {
/* 499 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 500 */         Game.getProvince(i).setShiftX(0);
/* 501 */         Game.getProvince(i).setShiftY(0);
/*     */       } 
/*     */       
/* 504 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceDetails.json").exists()) {
/* 505 */         FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceDetails.json");
/*     */         
/* 507 */         Json json = new Json();
/* 508 */         ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */         
/* 510 */         for (JsonValue jValue : tempArrayData) {
/* 511 */           ProvinceDetails tempData = (ProvinceDetails)json.readValue(ProvinceDetails.class, jValue);
/*     */           
/* 513 */           if (tempData.pid >= Game.getProvincesSize()) {
/*     */             continue;
/*     */           }
/*     */           
/* 517 */           Game.getProvince(tempData.pid).setContinent(tempData.co);
/* 518 */           Game.getProvince(tempData.pid).setGeoRegion(tempData.re);
/* 519 */           Game.getProvince(tempData.pid).setTerrainID(tempData.tr);
/* 520 */           Game.getProvince(tempData.pid).setLevelOfPort(tempData.lp);
/* 521 */           Game.getProvince(tempData.pid).setResourceID(tempData.rs);
/*     */           
/* 523 */           (Game.getProvince(tempData.pid)).BaseDevelopment = tempData.bd;
/* 524 */           Game.getProvince(tempData.pid).setGrowthRate(tempData.gr);
/*     */           
/* 526 */           Game.getProvince(tempData.pid).setShiftX(tempData.sx * Game.mapBG.iMapScale);
/* 527 */           Game.getProvince(tempData.pid).setShiftY(tempData.sy * Game.mapBG.iMapScale);
/*     */           
/* 529 */           Game.getProvince(tempData.pid).updateSeaProvince();
/*     */           
/* 531 */           if (Game.getProvince(tempData.pid).getSeaProvince()) {
/* 532 */             Game.getProvince(tempData.pid).setTerrainID(0);
/*     */           }
/* 534 */           else if (Game.getProvince(tempData.pid).getTerrainID() == 0) {
/* 535 */             Game.getProvince(tempData.pid).setTerrainID(1);
/*     */           } 
/*     */           
/* 538 */           tempData = null;
/*     */         } 
/*     */         
/* 541 */         tempArrayData.clear();
/* 542 */         tempArrayData = null;
/*     */       } 
/* 544 */     } catch (GdxRuntimeException ex) {
/* 545 */       CFG.LOG((Throwable)ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void buildNeighboringProvinces() {
/* 550 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 551 */       int j; for (j = 0; j < Game.getProvince(i).getProvinceBordersLandByLandSize(); j++) {
/* 552 */         update(i, ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandByLand().get(j)).getWithProvinceID());
/*     */       }
/*     */       
/* 555 */       for (j = 0; j < Game.getProvince(i).getProvinceBordersLandBySeaSize(); j++) {
/* 556 */         update(i, ((ProvinceBorder)Game.getProvince(i).getProvinceBordersLandBySea().get(j)).getWithProvinceID());
/*     */       }
/*     */       
/* 559 */       for (j = 0; j < Game.getProvince(i).getProvinceBordersSeaBySeaSize(); j++) {
/* 560 */         update(i, ((ProvinceBorder)Game.getProvince(i).getProvinceBordersSeaBySea().get(j)).getWithProvinceID());
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void update(int province1, int province2) {
/* 566 */     if (Game.getProvince(province1).getSeaProvince()) {
/* 567 */       Game.getProvince(province1).addNeighboringProvince(province2);
/*     */     
/*     */     }
/* 570 */     else if (Game.getProvince(province2).getSeaProvince()) {
/* 571 */       Game.getProvince(province1).addNeighboringSeaProvince(province2);
/* 572 */       Game.getProvince(province1).setLevelOfPort(1);
/*     */     } else {
/*     */       
/* 575 */       Game.getProvince(province1).addNeighboringProvince(province2);
/*     */     } 
/*     */ 
/*     */     
/* 579 */     if (Game.getProvince(province2).getSeaProvince()) {
/* 580 */       Game.getProvince(province2).addNeighboringProvince(province1);
/*     */     
/*     */     }
/* 583 */     else if (Game.getProvince(province1).getSeaProvince()) {
/* 584 */       Game.getProvince(province2).addNeighboringSeaProvince(province1);
/* 585 */       Game.getProvince(province2).setLevelOfPort(1);
/*     */     } else {
/*     */       
/* 588 */       Game.getProvince(province2).addNeighboringProvince(province1);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void buildLevelOfPort() {
/* 594 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 595 */       if (Game.getProvince(i).getNeighboringSeaProvincesSize() > 0) {
/* 596 */         Game.getProvince(i).setLevelOfPort(0);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected static class ScenarioData
/*     */   {
/*     */     String sCivTAG;
/*     */     
/*     */     int iCapitalProvinceID;
/*     */     
/*     */     int[] lProvinces;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static class ProvinceNamesPoints
/*     */   {
/*     */     int pid;
/*     */     
/*     */     float fX;
/*     */     
/*     */     float fY;
/*     */     float fX2;
/*     */     float fY2;
/*     */     float cx;
/*     */     float cy;
/*     */   }
/*     */   
/*     */   public static final void loadProvinceNamesPoints() {
/*     */     try {
/* 627 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceNamePoints.json").exists()) {
/* 628 */         FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceNamePoints.json");
/*     */         
/* 630 */         Json json = new Json();
/* 631 */         ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */         
/* 633 */         for (JsonValue jValue : tempArrayData) {
/* 634 */           ProvinceNameData nData; ProvinceNamesPoints tempData = (ProvinceNamesPoints)json.readValue(ProvinceNamesPoints.class, jValue);
/*     */ 
/*     */ 
/*     */           
/* 638 */           if (tempData.fX == ProvinceNamesManager.NULL_INDICATOR) {
/* 639 */             nData = null;
/*     */           } else {
/*     */             
/* 642 */             nData = new ProvinceNameData();
/*     */             
/* 644 */             nData.fX = tempData.fX * Game.mapBG.iMapScale;
/* 645 */             nData.fX2 = tempData.fX2 * Game.mapBG.iMapScale;
/* 646 */             nData.fY = tempData.fY * Game.mapBG.iMapScale;
/* 647 */             nData.fY2 = tempData.fY2 * Game.mapBG.iMapScale;
/* 648 */             nData.fCenterX = tempData.cx * Game.mapBG.iMapScale;
/* 649 */             nData.fCenterY = tempData.cy * Game.mapBG.iMapScale;
/*     */           } 
/*     */           
/* 652 */           ProvinceNamesManager.provinceNames.add(nData);
/*     */           
/* 654 */           tempData = null;
/*     */         } 
/*     */         
/* 657 */         tempArrayData.clear();
/* 658 */         tempArrayData = null;
/*     */       } 
/* 660 */     } catch (GdxRuntimeException ex) {
/* 661 */       CFG.LOG((Throwable)ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\LoadManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */