/*     */ package aoc.kingdoms.lukasz.jakowski.SaveLoad;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.map.WondersManager;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExportData
/*     */ {
/*     */   public static class Save_ProvinceData_3M
/*     */   {
/*     */     public int iX;
/*     */     public int iY;
/*     */     public int terrainID;
/*     */     public int resourceID;
/*     */     public float baseDevelopment;
/*     */   }
/*     */   
/*     */   public static final void Save_Save_ProvinceData_3M() {
/*  32 */     ArrayList<Save_ProvinceData_3M> tSaveDetails = new ArrayList<>();
/*     */     
/*  34 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  35 */       if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getCitiesSize() > 0) {
/*  36 */         Save_ProvinceData_3M tData = new Save_ProvinceData_3M();
/*     */         
/*  38 */         tData.iX = Game.getProvince(i).getCity(0).getPosX() / Game.mapBG.iMapScale;
/*  39 */         tData.iY = Game.getProvince(i).getCity(0).getPosY() / Game.mapBG.iMapScale;
/*     */         
/*  41 */         tData.terrainID = Game.getProvince(i).getTerrainID();
/*     */         
/*  43 */         tData.resourceID = Game.getProvince(i).getResourceID();
/*     */         
/*  45 */         tData.baseDevelopment = (Game.getProvince(i)).BaseDevelopment;
/*     */ 
/*     */         
/*  48 */         tSaveDetails.add(tData);
/*     */       } 
/*     */     } 
/*     */     
/*  52 */     Json json = SaveManager.getJson();
/*     */     
/*  54 */     FileHandle file = Gdx.files.local("P3M.json");
/*  55 */     file.writeString(json.toJson(tSaveDetails), false);
/*     */     
/*  57 */     tSaveDetails.clear();
/*  58 */     tSaveDetails = null;
/*     */   }
/*     */   
/*     */   public static final void loadSave_ProvinceData_3M() {
/*     */     try {
/*  63 */       FileHandle fileList = FileManager.loadFile("P3M.json");
/*     */       
/*  65 */       Json json = new Json();
/*  66 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/*  68 */       for (JsonValue jValue : tempArrayData) {
/*  69 */         Save_ProvinceData_3M tempData = (Save_ProvinceData_3M)json.readValue(Save_ProvinceData_3M.class, jValue);
/*     */         
/*  71 */         int provID = Game.setProvinceID_Point(tempData.iX * Game.mapBG.iMapScale, tempData.iY * Game.mapBG.iMapScale);
/*     */         
/*  73 */         if (provID >= 0 && !Game.getProvince(provID).getSeaProvince()) {
/*  74 */           if (Game.getProvince(provID).getResourceID() >= 0) {
/*  75 */             if (Game.oR.nextInt(100) < 25) {
/*  76 */               Game.getProvince(provID).setTerrainID(tempData.terrainID);
/*  77 */               Game.getProvince(provID).setResourceID(tempData.resourceID);
/*  78 */               (Game.getProvince(provID)).BaseDevelopment = tempData.baseDevelopment;
/*     */             } 
/*     */           } else {
/*     */             
/*  82 */             Game.getProvince(provID).setTerrainID(tempData.terrainID);
/*  83 */             Game.getProvince(provID).setResourceID(tempData.resourceID);
/*  84 */             (Game.getProvince(provID)).BaseDevelopment = tempData.baseDevelopment;
/*     */           } 
/*     */         }
/*     */         
/*  88 */         tempData = null;
/*     */       } 
/*     */       
/*  91 */       tempArrayData.clear();
/*  92 */       tempArrayData = null;
/*  93 */     } catch (Exception ex) {
/*  94 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Save_ProvinceData_Images
/*     */   {
/*     */     public int iX;
/*     */     
/*     */     public int iY;
/*     */     public int imgID;
/*     */   }
/*     */   
/*     */   public static final void Save_Save_ProvinceData_Images() {
/* 108 */     ArrayList<Save_ProvinceData_Images> tSaveDetails = new ArrayList<>();
/*     */     
/* 110 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 111 */       if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getCitiesSize() > 0 && 
/* 112 */         FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "provinces/" + i + ".png").exists()) {
/* 113 */         Save_ProvinceData_Images tData = new Save_ProvinceData_Images();
/*     */         
/* 115 */         tData.iX = Game.getProvince(i).getCity(0).getPosX() / Game.mapBG.iMapScale;
/* 116 */         tData.iY = Game.getProvince(i).getCity(0).getPosY() / Game.mapBG.iMapScale;
/*     */         
/* 118 */         tData.imgID = i;
/*     */         
/* 120 */         tSaveDetails.add(tData);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 125 */     Json json = SaveManager.getJson();
/*     */     
/* 127 */     FileHandle file = Gdx.files.local("P_IMG.json");
/* 128 */     file.writeString(json.toJson(tSaveDetails), false);
/*     */     
/* 130 */     tSaveDetails.clear();
/* 131 */     tSaveDetails = null;
/*     */   }
/*     */   
/*     */   public static final void loadSave_ProvinceData_Images() {
/*     */     try {
/* 136 */       FileHandle fileList = FileManager.loadFile("P_IMG.json");
/*     */       
/* 138 */       Json json = new Json();
/* 139 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 141 */       for (JsonValue jValue : tempArrayData) {
/* 142 */         Save_ProvinceData_Images tempData = (Save_ProvinceData_Images)json.readValue(Save_ProvinceData_Images.class, jValue);
/*     */         
/* 144 */         int provID = Game.setProvinceID_Point(tempData.iX * Game.mapBG.iMapScale, tempData.iY * Game.mapBG.iMapScale);
/*     */         
/* 146 */         if (provID >= 0 && !Game.getProvince(provID).getSeaProvince()) {
/* 147 */           CFG.LOG("" + tempData.imgID + ".png -----> " + provID);
/*     */         }
/*     */         
/* 150 */         tempData = null;
/*     */       } 
/*     */       
/* 153 */       tempArrayData.clear();
/* 154 */       tempArrayData = null;
/* 155 */     } catch (Exception ex) {
/* 156 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void Save_Save_ProvinceData_Wonders() {
/* 163 */     ArrayList<Save_ProvinceData_Images> tSaveDetails = new ArrayList<>();
/*     */     
/* 165 */     for (int i = 0; i < WondersManager.wondersSize; i++) {
/* 166 */       Save_ProvinceData_Images tData = new Save_ProvinceData_Images();
/*     */       
/* 168 */       tData.iX = Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(i)).ProvinceID).getCity(0).getPosX() / Game.mapBG.iMapScale;
/* 169 */       tData.iY = Game.getProvince(((WondersManager.Wonders)WondersManager.wonders.get(i)).ProvinceID).getCity(0).getPosY() / Game.mapBG.iMapScale;
/*     */       
/* 171 */       tData.imgID = ((WondersManager.Wonders)WondersManager.wonders.get(i)).ProvinceID;
/*     */       
/* 173 */       tSaveDetails.add(tData);
/*     */     } 
/*     */     
/* 176 */     Json json = SaveManager.getJson();
/*     */     
/* 178 */     FileHandle file = Gdx.files.local("P_WOND.json");
/* 179 */     file.writeString(json.toJson(tSaveDetails), false);
/*     */     
/* 181 */     tSaveDetails.clear();
/* 182 */     tSaveDetails = null;
/*     */   }
/*     */   
/*     */   public static final void loadSave_ProvinceData_Wonders() {
/*     */     try {
/* 187 */       FileHandle fileList = FileManager.loadFile("P_WOND.json");
/*     */       
/* 189 */       Json json = new Json();
/* 190 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 192 */       for (JsonValue jValue : tempArrayData) {
/* 193 */         Save_ProvinceData_Images tempData = (Save_ProvinceData_Images)json.readValue(Save_ProvinceData_Images.class, jValue);
/*     */         
/* 195 */         int provID = Game.setProvinceID_Point(tempData.iX * Game.mapBG.iMapScale, tempData.iY * Game.mapBG.iMapScale);
/*     */         
/* 197 */         if (provID >= 0 && !Game.getProvince(provID).getSeaProvince()) {
/* 198 */           CFG.LOG("Old prov: " + tempData.imgID + " -----> New: " + provID);
/*     */         }
/*     */         
/* 201 */         tempData = null;
/*     */       } 
/*     */       
/* 204 */       tempArrayData.clear();
/* 205 */       tempArrayData = null;
/* 206 */     } catch (Exception ex) {
/* 207 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Save_ProvinceData_ScenarioCivs
/*     */   {
/*     */     public int iX;
/*     */     
/*     */     public int iY;
/*     */     
/*     */     public String sTag;
/*     */     public int numOfProvinces;
/*     */   }
/*     */   
/*     */   public static final void Save_Save_ProvinceData_ScenarioCivs() {
/* 223 */     ArrayList<Save_ProvinceData_ScenarioCivs> tSaveDetails = new ArrayList<>();
/*     */     
/* 225 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 226 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && 
/* 227 */         Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getCitiesSize() > 0) {
/* 228 */         Save_ProvinceData_ScenarioCivs tData = new Save_ProvinceData_ScenarioCivs();
/*     */         
/* 230 */         tData.iX = Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getCity(0).getPosX() / Game.mapBG.iMapScale;
/* 231 */         tData.iY = Game.getProvince(Game.getCiv(i).getCapitalProvinceID()).getCity(0).getPosY() / Game.mapBG.iMapScale;
/*     */         
/* 233 */         tData.sTag = Game.getCiv(i).getCivTag();
/* 234 */         tData.numOfProvinces = Game.getCiv(i).getNumOfProvinces();
/*     */         
/* 236 */         tSaveDetails.add(tData);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 241 */     Json json = SaveManager.getJson();
/*     */     
/* 243 */     FileHandle file = Gdx.files.local("P_SCEN.json");
/* 244 */     file.writeString(json.toJson(tSaveDetails), false);
/*     */     
/* 246 */     tSaveDetails.clear();
/* 247 */     tSaveDetails = null;
/*     */   }
/*     */   
/*     */   public static final void Save_Save_ProvinceData_ScenarioCivsAssign() {
/* 251 */     ArrayList<Save_ProvinceData_ScenarioCivs> tSaveDetails = new ArrayList<>();
/*     */     
/* 253 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 254 */       if (Game.getProvince(i).getCivID() > 0 && 
/* 255 */         Game.getProvince(i).getCitiesSize() > 0) {
/* 256 */         Save_ProvinceData_ScenarioCivs tData = new Save_ProvinceData_ScenarioCivs();
/*     */         
/* 258 */         tData.iX = Game.getProvince(i).getCity(0).getPosX() / Game.mapBG.iMapScale;
/* 259 */         tData.iY = Game.getProvince(i).getCity(0).getPosY() / Game.mapBG.iMapScale;
/*     */         
/* 261 */         tData.sTag = Game.getCiv(Game.getProvince(i).getCivID()).getCivTag();
/* 262 */         tData.numOfProvinces = Game.getCiv(Game.getProvince(i).getCivID()).getNumOfProvinces();
/*     */         
/* 264 */         tSaveDetails.add(tData);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 269 */     Json json = SaveManager.getJson();
/*     */     
/* 271 */     FileHandle file = Gdx.files.local("P_SCEN_ASSI.json");
/* 272 */     file.writeString(json.toJson(tSaveDetails), false);
/*     */     
/* 274 */     tSaveDetails.clear();
/* 275 */     tSaveDetails = null;
/*     */   }
/*     */   
/*     */   public static final void loadSave_ProvinceData_ScenarioCivs() {
/*     */     try {
/* 280 */       FileHandle fileList = FileManager.loadFile("P_SCEN.json");
/*     */       
/* 282 */       Json json = new Json();
/* 283 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 285 */       Game.mapScenarios.createScenario();
/* 286 */       Game.mapBG.requestToDisposeMinimap = true;
/*     */       
/* 288 */       CFG.iCreateScenario_AssignProvinces_Civ = 0;
/* 289 */       Game.mapScenarios.loadReligions_JustBuild(true);
/* 290 */       Game.mapScenarios.scenarioEditor_isCampaign = false;
/*     */       
/* 292 */       Game.menuManager.setViewID(View.SCENARIO_WASTELAND_CONTINENTS);
/*     */ 
/*     */ 
/*     */       
/* 296 */       for (JsonValue jValue : tempArrayData) {
/* 297 */         Save_ProvinceData_ScenarioCivs tempData = (Save_ProvinceData_ScenarioCivs)json.readValue(Save_ProvinceData_ScenarioCivs.class, jValue);
/*     */         
/* 299 */         int provID = Game.setProvinceID_Point(tempData.iX * Game.mapBG.iMapScale, tempData.iY * Game.mapBG.iMapScale);
/*     */         
/* 301 */         if (Game.getProvince(provID).getCivID() > 0) {
/* 302 */           CFG.LOG("NOT ADDED: " + Game.lang.getCiv(tempData.sTag));
/*     */         } else {
/*     */           
/* 305 */           Game.addCivilization(tempData.sTag, provID, true, true, false, true, false);
/*     */         } 
/*     */         
/* 308 */         tempData = null;
/*     */       } 
/*     */       
/* 311 */       Game.iCivsSize = Game.lCivs.size();
/*     */       
/* 313 */       tempArrayData.clear();
/* 314 */       tempArrayData = null;
/* 315 */     } catch (Exception ex) {
/* 316 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void loadSave_ProvinceData_ScenarioCivs_Assign() {
/*     */     try {
/* 323 */       FileHandle fileList = FileManager.loadFile("P_SCEN_ASSI.json");
/*     */       
/* 325 */       Json json = new Json();
/* 326 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */ 
/*     */       
/* 329 */       for (JsonValue jValue : tempArrayData) {
/* 330 */         Save_ProvinceData_ScenarioCivs tempData = (Save_ProvinceData_ScenarioCivs)json.readValue(Save_ProvinceData_ScenarioCivs.class, jValue);
/*     */         
/* 332 */         int provID = Game.setProvinceID_Point(tempData.iX * Game.mapBG.iMapScale, tempData.iY * Game.mapBG.iMapScale);
/*     */         
/* 334 */         if (provID >= 0 && Game.getProvince(provID).getCivID() <= 0) {
/* 335 */           int civID = Game.getCivID(tempData.sTag);
/*     */           
/* 337 */           if (civID > 0) {
/* 338 */             Game.getProvince(provID).setCivID_RemoveOldAddNewToCiv(civID);
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 344 */         tempData = null;
/*     */       } 
/*     */       
/* 347 */       tempArrayData.clear();
/* 348 */       tempArrayData = null;
/* 349 */     } catch (Exception ex) {
/* 350 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static class FormableCiv_Export {
/* 355 */     public String FormableCivTag = null;
/* 356 */     public List<String> ClaimantsTag = new ArrayList<>();
/*     */     
/* 358 */     public List<Integer> ProvincesX = new ArrayList<>();
/* 359 */     public List<Integer> ProvincesY = new ArrayList<>();
/*     */     
/* 361 */     public int CapitalProvinceID_X = 0;
/* 362 */     public int CapitalProvinceID_Y = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void exportFormableCivs() {
/* 368 */     List<FormableCiv_Export> exportData = new ArrayList<>();
/*     */ 
/*     */     
/* 371 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt").exists()) {
/* 372 */       FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt");
/* 373 */       String tempT = tempFileT.readString();
/* 374 */       String[] tagsSPLITED = tempT.split(";");
/*     */       
/* 376 */       for (int i = 0, iSize = tagsSPLITED.length; i < iSize; i++) {
/*     */         try {
/* 378 */           FormableCivManager.loadActiveFormableCivilization(tagsSPLITED[i]);
/*     */           
/* 380 */           if (FormableCivManager.activeFormableCiv.CapitalProvinceID >= 0) {
/* 381 */             FormableCiv_Export data = new FormableCiv_Export();
/*     */             
/* 383 */             data.FormableCivTag = FormableCivManager.activeFormableCiv.FormableCivTag;
/*     */             int j, jSize;
/* 385 */             for (j = 0, jSize = FormableCivManager.activeFormableCiv.ClaimantsTag.size(); j < jSize; j++) {
/* 386 */               data.ClaimantsTag.add(FormableCivManager.activeFormableCiv.ClaimantsTag.get(j));
/*     */             }
/*     */ 
/*     */             
/* 390 */             for (j = 0, jSize = FormableCivManager.activeFormableCiv.Provinces.size(); j < jSize; j++) {
/* 391 */               if (Game.getProvince(((Integer)FormableCivManager.activeFormableCiv.Provinces.get(j)).intValue()).getCitiesSize() > 0) {
/* 392 */                 data.ProvincesX.add(Integer.valueOf(Game.getProvince(((Integer)FormableCivManager.activeFormableCiv.Provinces.get(j)).intValue()).getCity(0).getPosX() / Game.mapBG.iMapScale));
/* 393 */                 data.ProvincesY.add(Integer.valueOf(Game.getProvince(((Integer)FormableCivManager.activeFormableCiv.Provinces.get(j)).intValue()).getCity(0).getPosY() / Game.mapBG.iMapScale));
/*     */               } 
/*     */             } 
/*     */             
/* 397 */             data.CapitalProvinceID_X = Game.getProvince(FormableCivManager.activeFormableCiv.CapitalProvinceID).getCity(0).getPosX() / Game.mapBG.iMapScale;
/* 398 */             data.CapitalProvinceID_Y = Game.getProvince(FormableCivManager.activeFormableCiv.CapitalProvinceID).getCity(0).getPosY() / Game.mapBG.iMapScale;
/*     */ 
/*     */             
/* 401 */             if (data.ProvincesX.size() > 0) {
/* 402 */               exportData.add(data);
/*     */             }
/*     */           } 
/* 405 */         } catch (Exception ex) {
/* 406 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 411 */     Json json = SaveManager.getJson();
/*     */     
/* 413 */     FileHandle file = Gdx.files.local("P_FORMABLE.json");
/* 414 */     file.writeString(json.toJson(exportData), false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadExported_Formables() {
/*     */     try {
/* 421 */       FileHandle fileList = FileManager.loadFile("P_FORMABLE.json");
/*     */       
/* 423 */       Json json = new Json();
/* 424 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */ 
/*     */       
/* 427 */       for (JsonValue jValue : tempArrayData) {
/* 428 */         FormableCiv_Export tempData = (FormableCiv_Export)json.readValue(FormableCiv_Export.class, jValue);
/*     */         
/* 430 */         FormableCivManager.activeFormableCiv = new FormableCivManager.FormableCiv();
/*     */         
/* 432 */         FormableCivManager.activeFormableCiv.FormableCivTag = tempData.FormableCivTag;
/* 433 */         for (int a = 0; a < tempData.ClaimantsTag.size(); a++) {
/* 434 */           FormableCivManager.activeFormableCiv.ClaimantsTag.add(tempData.ClaimantsTag.get(a));
/*     */         }
/*     */ 
/*     */         
/* 438 */         int provID = Game.setProvinceID_Point(tempData.CapitalProvinceID_X * Game.mapBG.iMapScale, tempData.CapitalProvinceID_Y * Game.mapBG.iMapScale);
/*     */         
/* 440 */         FormableCivManager.activeFormableCiv.CapitalProvinceID = provID;
/*     */         
/* 442 */         for (int i = 0; i < tempData.ProvincesX.size(); i++) {
/* 443 */           provID = Game.setProvinceID_Point(((Integer)tempData.ProvincesX.get(i)).intValue() * Game.mapBG.iMapScale, ((Integer)tempData.ProvincesY.get(i)).intValue() * Game.mapBG.iMapScale);
/*     */           
/* 445 */           if (provID >= 0 && !Game.getProvince(provID).getSeaProvince()) {
/* 446 */             FormableCivManager.activeFormableCiv.addProvince(provID);
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 451 */         if (FormableCivManager.activeFormableCiv.CapitalProvinceID >= 0 && !Game.getProvince(FormableCivManager.activeFormableCiv.CapitalProvinceID).getSeaProvince() && FormableCivManager.activeFormableCiv.Provinces.size() > 0) {
/* 452 */           SaveManager.saveFormableCiv();
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 459 */         tempData = null;
/*     */       } 
/*     */       
/* 462 */       tempArrayData.clear();
/* 463 */       tempArrayData = null;
/* 464 */     } catch (Exception ex) {
/* 465 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\SaveLoad\ExportData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */