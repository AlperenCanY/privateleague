/*     */ package aoc.kingdoms.lukasz.menu_element.graph;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Religion;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods_LargestProducers;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightReligion;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Graph_Vertical_Data
/*     */ {
/*     */   private int iCivID;
/*  23 */   private List<Graph_Vertical_Data_Value> lValues = new ArrayList<>();
/*     */ 
/*     */   
/*     */   private boolean inView = true;
/*     */ 
/*     */   
/*  29 */   private long lTime = 0L;
/*     */   
/*     */   private static final int ANIMATION_TIME = 300;
/*     */ 
/*     */   
/*     */   public Graph_Vertical_Data(int iCivID) {
/*  35 */     this.iCivID = iCivID;
/*     */   }
/*     */   
/*     */   protected final void buildContinentData() {
/*  39 */     this.lValues.clear();
/*     */     
/*  41 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     int i;
/*  43 */     for (i = 1; i < Game.continents.iContinentsSize; i++) {
/*  44 */       numOfProvincesByContinents.add(Integer.valueOf(0));
/*     */     }
/*     */     
/*     */     try {
/*  48 */       for (i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/*  49 */         int tID = Math.max(0, Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getContinent() - 1);
/*  50 */         numOfProvincesByContinents.set(tID, Integer.valueOf(((Integer)numOfProvincesByContinents.get(tID)).intValue() + 1));
/*     */       } 
/*  52 */     } catch (Exception ex) {
/*  53 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  56 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/*  59 */       for (int j = 0; j < numOfProvincesByContinents.size(); j++) {
/*  60 */         if (((Integer)numOfProvincesByContinents.get(j)).intValue() > 0) {
/*  61 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(j)).intValue(), j));
/*     */         }
/*     */       } 
/*  64 */     } catch (Exception ex) {
/*  65 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  68 */     while (tempValues.size() > 0) {
/*  69 */       int tempMaxID = 0;
/*     */       
/*  71 */       for (int j = 1; j < tempValues.size(); j++) {
/*  72 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(j)).getValue()) {
/*  73 */           tempMaxID = j;
/*     */         }
/*     */       } 
/*     */       
/*  77 */       this.lValues.add(tempValues.get(tempMaxID));
/*  78 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_Population() {
/*  83 */     this.lValues.clear();
/*     */     
/*  85 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     int i;
/*  87 */     for (i = 1; i < Game.continents.iContinentsSize; i++) {
/*  88 */       numOfProvincesByContinents.add(Integer.valueOf(0));
/*     */     }
/*     */     
/*     */     try {
/*  92 */       for (i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/*  93 */         int tID = Math.max(0, Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getContinent() - 1);
/*  94 */         numOfProvincesByContinents.set(tID, Integer.valueOf(((Integer)numOfProvincesByContinents.get(tID)).intValue() + Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getPopulationTotal()));
/*     */       } 
/*  96 */     } catch (Exception ex) {
/*  97 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 100 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 103 */       for (int j = 0; j < numOfProvincesByContinents.size(); j++) {
/* 104 */         if (((Integer)numOfProvincesByContinents.get(j)).intValue() > 0) {
/* 105 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(j)).intValue(), j));
/*     */         }
/*     */       } 
/* 108 */     } catch (Exception ex) {
/* 109 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 112 */     while (tempValues.size() > 0) {
/* 113 */       int tempMaxID = 0;
/*     */       
/* 115 */       for (int j = 1; j < tempValues.size(); j++) {
/* 116 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(j)).getValue()) {
/* 117 */           tempMaxID = j;
/*     */         }
/*     */       } 
/*     */       
/* 121 */       this.lValues.add(tempValues.get(tempMaxID));
/* 122 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_GovernmentCivs() {
/* 127 */     this.lValues.clear();
/*     */     
/* 129 */     List<Integer> populationData = new ArrayList<>();
/*     */     
/* 131 */     populationData.add(Integer.valueOf((int)Game.getCiv(this.iCivID).getPopulationTotal()));
/*     */     
/* 133 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 136 */       for (int i = 0; i < populationData.size(); i++) {
/* 137 */         if (((Integer)populationData.get(i)).intValue() > 0) {
/* 138 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)populationData.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 141 */     } catch (Exception ex) {
/* 142 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 145 */     while (tempValues.size() > 0) {
/* 146 */       int tempMaxID = 0;
/*     */       
/* 148 */       for (int i = 1; i < tempValues.size(); i++) {
/* 149 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 150 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 154 */       this.lValues.add(tempValues.get(tempMaxID));
/* 155 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_ReligionCivs() {
/* 160 */     this.lValues.clear();
/*     */     
/* 162 */     List<Integer> populationReligion = new ArrayList<>();
/*     */     
/* 164 */     populationReligion.add(Integer.valueOf(0));
/*     */     
/*     */     try {
/* 167 */       for (int i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/* 168 */         if (Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getReligion() == InGame_Civ_Religion.iReligionID) {
/* 169 */           populationReligion.set(0, Integer.valueOf(((Integer)populationReligion.get(0)).intValue() + Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getPopulationTotal()));
/*     */         }
/*     */       } 
/* 172 */     } catch (Exception ex) {
/* 173 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 176 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 179 */       for (int i = 0; i < populationReligion.size(); i++) {
/* 180 */         if (((Integer)populationReligion.get(i)).intValue() > 0) {
/* 181 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)populationReligion.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 184 */     } catch (Exception ex) {
/* 185 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 188 */     while (tempValues.size() > 0) {
/* 189 */       int tempMaxID = 0;
/*     */       
/* 191 */       for (int i = 1; i < tempValues.size(); i++) {
/* 192 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 193 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 197 */       this.lValues.add(tempValues.get(tempMaxID));
/* 198 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_ReligionCivs_Right() {
/* 203 */     this.lValues.clear();
/*     */     
/* 205 */     List<Integer> populationReligion = new ArrayList<>();
/*     */     
/* 207 */     populationReligion.add(Integer.valueOf(0));
/*     */     
/*     */     try {
/* 210 */       for (int i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/* 211 */         if (Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getReligion() == InGame_RightReligion.iReligionID) {
/* 212 */           populationReligion.set(0, Integer.valueOf(((Integer)populationReligion.get(0)).intValue() + Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getPopulationTotal()));
/*     */         }
/*     */       } 
/* 215 */     } catch (Exception ex) {
/* 216 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 219 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 222 */       for (int i = 0; i < populationReligion.size(); i++) {
/* 223 */         if (((Integer)populationReligion.get(i)).intValue() > 0) {
/* 224 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)populationReligion.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 227 */     } catch (Exception ex) {
/* 228 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 231 */     while (tempValues.size() > 0) {
/* 232 */       int tempMaxID = 0;
/*     */       
/* 234 */       for (int i = 1; i < tempValues.size(); i++) {
/* 235 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 236 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 240 */       this.lValues.add(tempValues.get(tempMaxID));
/* 241 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_ConstructedBuildings() {
/* 246 */     this.lValues.clear();
/*     */     
/* 248 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     int i;
/* 250 */     for (i = 1; i < Game.continents.iContinentsSize; i++) {
/* 251 */       numOfProvincesByContinents.add(Integer.valueOf(0));
/*     */     }
/*     */     
/*     */     try {
/* 255 */       for (i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/* 256 */         int tID = Math.max(0, Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getContinent() - 1);
/* 257 */         numOfProvincesByContinents.set(tID, Integer.valueOf(((Integer)numOfProvincesByContinents.get(tID)).intValue() + (Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i))).iBuildingsSize));
/*     */       } 
/* 259 */     } catch (Exception ex) {
/* 260 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 263 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 266 */       for (int j = 0; j < numOfProvincesByContinents.size(); j++) {
/* 267 */         if (((Integer)numOfProvincesByContinents.get(j)).intValue() > 0) {
/* 268 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(j)).intValue(), j));
/*     */         }
/*     */       } 
/* 271 */     } catch (Exception ex) {
/* 272 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 275 */     while (tempValues.size() > 0) {
/* 276 */       int tempMaxID = 0;
/*     */       
/* 278 */       for (int j = 1; j < tempValues.size(); j++) {
/* 279 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(j)).getValue()) {
/* 280 */           tempMaxID = j;
/*     */         }
/*     */       } 
/*     */       
/* 284 */       this.lValues.add(tempValues.get(tempMaxID));
/* 285 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_Infrastructure() {
/* 290 */     this.lValues.clear();
/*     */     
/* 292 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     int i;
/* 294 */     for (i = 1; i < Game.continents.iContinentsSize; i++) {
/* 295 */       numOfProvincesByContinents.add(Integer.valueOf(0));
/*     */     }
/*     */     
/*     */     try {
/* 299 */       for (i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/* 300 */         int tID = Math.max(0, Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getContinent() - 1);
/* 301 */         numOfProvincesByContinents.set(tID, Integer.valueOf(((Integer)numOfProvincesByContinents.get(tID)).intValue() + Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getInfrastructure()));
/*     */       } 
/* 303 */     } catch (Exception ex) {
/* 304 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 307 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 310 */       for (int j = 0; j < numOfProvincesByContinents.size(); j++) {
/* 311 */         if (((Integer)numOfProvincesByContinents.get(j)).intValue() > 0) {
/* 312 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(j)).intValue(), j));
/*     */         }
/*     */       } 
/* 315 */     } catch (Exception ex) {
/* 316 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 319 */     while (tempValues.size() > 0) {
/* 320 */       int tempMaxID = 0;
/*     */       
/* 322 */       for (int j = 1; j < tempValues.size(); j++) {
/* 323 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(j)).getValue()) {
/* 324 */           tempMaxID = j;
/*     */         }
/*     */       } 
/*     */       
/* 328 */       this.lValues.add(tempValues.get(tempMaxID));
/* 329 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_UnlockedTechnologies() {
/* 334 */     this.lValues.clear();
/*     */     
/* 336 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     
/* 338 */     numOfProvincesByContinents.add(Integer.valueOf(Game.getCiv(this.iCivID).getResearchedTechnologies()));
/*     */     
/* 340 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 343 */       for (int i = 0; i < numOfProvincesByContinents.size(); i++) {
/* 344 */         if (((Integer)numOfProvincesByContinents.get(i)).intValue() > 0) {
/* 345 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 348 */     } catch (Exception ex) {
/* 349 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 352 */     while (tempValues.size() > 0) {
/* 353 */       int tempMaxID = 0;
/*     */       
/* 355 */       for (int i = 1; i < tempValues.size(); i++) {
/* 356 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 357 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 361 */       this.lValues.add(tempValues.get(tempMaxID));
/* 362 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_Prestige() {
/* 367 */     this.lValues.clear();
/*     */     
/* 369 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     
/* 371 */     numOfProvincesByContinents.add(Integer.valueOf((int)(Game.getCiv(this.iCivID)).iCivRankScore));
/*     */     
/* 373 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 376 */       for (int i = 0; i < numOfProvincesByContinents.size(); i++) {
/* 377 */         if (((Integer)numOfProvincesByContinents.get(i)).intValue() > 0) {
/* 378 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 381 */     } catch (Exception ex) {
/* 382 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 385 */     while (tempValues.size() > 0) {
/* 386 */       int tempMaxID = 0;
/*     */       
/* 388 */       for (int i = 1; i < tempValues.size(); i++) {
/* 389 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 390 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 394 */       this.lValues.add(tempValues.get(tempMaxID));
/* 395 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_CivsProvinces() {
/* 400 */     this.lValues.clear();
/*     */     
/* 402 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     
/* 404 */     numOfProvincesByContinents.add(Integer.valueOf(Game.getCiv(this.iCivID).getNumOfProvinces()));
/*     */     
/* 406 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 409 */       for (int i = 0; i < numOfProvincesByContinents.size(); i++) {
/* 410 */         if (((Integer)numOfProvincesByContinents.get(i)).intValue() > 0) {
/* 411 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 414 */     } catch (Exception ex) {
/* 415 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 418 */     while (tempValues.size() > 0) {
/* 419 */       int tempMaxID = 0;
/*     */       
/* 421 */       for (int i = 1; i < tempValues.size(); i++) {
/* 422 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 423 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 427 */       this.lValues.add(tempValues.get(tempMaxID));
/* 428 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_CivsPopulation() {
/* 433 */     this.lValues.clear();
/*     */     
/* 435 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     
/* 437 */     numOfProvincesByContinents.add(Integer.valueOf((int)Game.getCiv(this.iCivID).getPopulationTotal()));
/*     */     
/* 439 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 442 */       for (int i = 0; i < numOfProvincesByContinents.size(); i++) {
/* 443 */         if (((Integer)numOfProvincesByContinents.get(i)).intValue() > 0) {
/* 444 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 447 */     } catch (Exception ex) {
/* 448 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 451 */     while (tempValues.size() > 0) {
/* 452 */       int tempMaxID = 0;
/*     */       
/* 454 */       for (int i = 1; i < tempValues.size(); i++) {
/* 455 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 456 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 460 */       this.lValues.add(tempValues.get(tempMaxID));
/* 461 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_ResourceProduction() {
/* 466 */     this.lValues.clear();
/*     */     
/* 468 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     
/* 470 */     numOfProvincesByContinents.add(Integer.valueOf((int)ResourcesManager.getProducedGoods_ResourceCiv(this.iCivID, InGame_Goods_LargestProducers.RESOURCE_ID)));
/*     */     
/* 472 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 475 */       for (int i = 0; i < numOfProvincesByContinents.size(); i++) {
/* 476 */         if (((Integer)numOfProvincesByContinents.get(i)).intValue() > 0) {
/* 477 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 480 */     } catch (Exception ex) {
/* 481 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 484 */     while (tempValues.size() > 0) {
/* 485 */       int tempMaxID = 0;
/*     */       
/* 487 */       for (int i = 1; i < tempValues.size(); i++) {
/* 488 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 489 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 493 */       this.lValues.add(tempValues.get(tempMaxID));
/* 494 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_RegimentsLimit() {
/* 499 */     this.lValues.clear();
/*     */     
/* 501 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/*     */     
/* 503 */     numOfProvincesByContinents.add(Integer.valueOf((Game.getCiv(this.iCivID)).iRegimentsLimit));
/*     */     
/* 505 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 508 */       for (int i = 0; i < numOfProvincesByContinents.size(); i++) {
/* 509 */         if (((Integer)numOfProvincesByContinents.get(i)).intValue() > 0) {
/* 510 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(i)).intValue(), i));
/*     */         }
/*     */       } 
/* 513 */     } catch (Exception ex) {
/* 514 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 517 */     while (tempValues.size() > 0) {
/* 518 */       int tempMaxID = 0;
/*     */       
/* 520 */       for (int i = 1; i < tempValues.size(); i++) {
/* 521 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(i)).getValue()) {
/* 522 */           tempMaxID = i;
/*     */         }
/*     */       } 
/*     */       
/* 526 */       this.lValues.add(tempValues.get(tempMaxID));
/* 527 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void buildContinentData_Economy() {
/* 532 */     this.lValues.clear();
/*     */     
/* 534 */     List<Integer> numOfProvincesByContinents = new ArrayList<>();
/* 535 */     List<Float> FloatNumOfProvincesByContinents = new ArrayList<>();
/*     */     int i;
/* 537 */     for (i = 1; i < Game.continents.iContinentsSize; i++) {
/* 538 */       FloatNumOfProvincesByContinents.add(Float.valueOf(0.0F));
/*     */     }
/*     */     
/*     */     try {
/* 542 */       for (i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/* 543 */         int tID = Math.max(0, Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getContinent() - 1);
/* 544 */         FloatNumOfProvincesByContinents.set(tID, Float.valueOf(((Float)FloatNumOfProvincesByContinents.get(tID)).floatValue() + Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i)).getEconomyWithBonuses()));
/*     */       } 
/* 546 */     } catch (Exception ex) {
/* 547 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 550 */     for (i = 1; i < Game.continents.iContinentsSize; i++) {
/* 551 */       numOfProvincesByContinents.add(Integer.valueOf((int)((Float)FloatNumOfProvincesByContinents.get(i - 1)).floatValue()));
/*     */     }
/*     */     
/* 554 */     List<Graph_Vertical_Data_Value> tempValues = new ArrayList<>();
/*     */     
/*     */     try {
/* 557 */       for (int j = 0; j < numOfProvincesByContinents.size(); j++) {
/* 558 */         if (((Integer)numOfProvincesByContinents.get(j)).intValue() > 0) {
/* 559 */           tempValues.add(new Graph_Vertical_Data_Value(((Integer)numOfProvincesByContinents.get(j)).intValue(), j));
/*     */         }
/*     */       } 
/* 562 */     } catch (Exception ex) {
/* 563 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 566 */     while (tempValues.size() > 0) {
/* 567 */       int tempMaxID = 0;
/*     */       
/* 569 */       for (int j = 1; j < tempValues.size(); j++) {
/* 570 */         if (((Graph_Vertical_Data_Value)tempValues.get(tempMaxID)).getValue() < ((Graph_Vertical_Data_Value)tempValues.get(j)).getValue()) {
/* 571 */           tempMaxID = j;
/*     */         }
/*     */       } 
/*     */       
/* 575 */       this.lValues.add(tempValues.get(tempMaxID));
/* 576 */       tempValues.remove(tempMaxID);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void drawData(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight, List<Color> nColors, List<Integer> tSorted) {
/* 583 */     if (this.lTime == 0L) {
/* 584 */       this.lTime = CFG.currentTimeMillis;
/*     */     }
/*     */     
/* 587 */     int tempValuesHeight = 0;
/*     */     
/* 589 */     if (this.lTime + 300L > CFG.currentTimeMillis) {
/* 590 */       int tempHeight = 0;
/*     */       int i;
/* 592 */       for (i = 0; i < this.lValues.size(); i++) {
/* 593 */         tempHeight += ((Graph_Vertical_Data_Value)this.lValues.get(i)).getHeight();
/*     */       }
/*     */       
/* 596 */       tempHeight = (int)(tempHeight * (float)(CFG.currentTimeMillis - this.lTime) / 300.0F);
/* 597 */       tempValuesHeight = tempHeight;
/*     */       int tempAnimationHeight;
/* 599 */       for (i = 0, tempAnimationHeight = 0; i < this.lValues.size(); i++) {
/* 600 */         if (((Graph_Vertical_Data_Value)this.lValues.get(i)).getValue() > 0) {
/*     */           try {
/* 602 */             ((Graph_Vertical_Data_Value)this.lValues.get(i)).draw(oSB, iPosX, iPosY + iHeight, iWidth, tempAnimationHeight, (tempHeight >= ((Graph_Vertical_Data_Value)this.lValues.get(i)).getHeight()) ? ((Graph_Vertical_Data_Value)this.lValues.get(i)).getHeight() : tempHeight, nColors.get(((Integer)tSorted.get(((Graph_Vertical_Data_Value)this.lValues.get(i)).getDataTypeID())).intValue()));
/* 603 */           } catch (Exception ex) {
/* 604 */             ((Graph_Vertical_Data_Value)this.lValues.get(i)).draw(oSB, iPosX, iPosY + iHeight, iWidth, tempAnimationHeight, (tempHeight >= ((Graph_Vertical_Data_Value)this.lValues.get(i)).getHeight()) ? ((Graph_Vertical_Data_Value)this.lValues.get(i)).getHeight() : tempHeight, Color.WHITE);
/*     */           } 
/* 606 */           tempAnimationHeight += ((Graph_Vertical_Data_Value)this.lValues.get(i)).getHeight();
/* 607 */           tempHeight -= ((Graph_Vertical_Data_Value)this.lValues.get(i)).getHeight();
/*     */           
/* 609 */           if (tempHeight <= 0) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 616 */       for (int i = 0; i < this.lValues.size(); i++) {
/* 617 */         if (((Graph_Vertical_Data_Value)this.lValues.get(i)).getValue() > 0) {
/*     */           try {
/* 619 */             ((Graph_Vertical_Data_Value)this.lValues.get(i)).draw(oSB, iPosX, iPosY + iHeight, iWidth, tempValuesHeight, nColors.get(((Integer)tSorted.get(((Graph_Vertical_Data_Value)this.lValues.get(i)).getDataTypeID())).intValue()));
/* 620 */           } catch (Exception ex) {
/* 621 */             ((Graph_Vertical_Data_Value)this.lValues.get(i)).draw(oSB, iPosX, iPosY + iHeight, iWidth, tempValuesHeight, Color.WHITE);
/*     */           } 
/* 623 */           tempValuesHeight += ((Graph_Vertical_Data_Value)this.lValues.get(i)).getHeight();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 629 */     oSB.setColor(Color.WHITE);
/*     */     try {
/* 631 */       Game.getCiv(this.iCivID).getFlag().draw(oSB, iPosX, iPosY + iHeight - tempValuesHeight - CFG.PADDING - CFG.CIV_FLAG_HEIGHT, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 632 */     } catch (Exception ex) {
/* 633 */       ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, iPosX, iPosY + iHeight - tempValuesHeight - CFG.PADDING - CFG.CIV_FLAG_HEIGHT, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/*     */     } 
/*     */     
/* 636 */     ImageManager.getImage(Images.flag_rect).draw(oSB, iPosX, iPosY + iHeight - tempValuesHeight - CFG.PADDING - CFG.CIV_FLAG_HEIGHT, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/*     */   }
/*     */   
/*     */   protected final void drawDataTextValue(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 640 */     Renderer.drawTextRotated(oSB, "" + getValue(), iPosX + iWidth / 2 - CFG.TEXT_HEIGHT / 2, iPosY + iHeight - CFG.PADDING, new Color(1.0F, 1.0F, 1.0F, 0.85F), 90.0F);
/*     */   }
/*     */   
/*     */   protected final void drawDataTextValue_Splitted(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 644 */     Renderer.drawTextRotated(oSB, "" + (getValue() / 100.0F), iPosX + iWidth / 2 - CFG.TEXT_HEIGHT / 2, iPosY + iHeight - CFG.PADDING, new Color(1.0F, 1.0F, 1.0F, 0.45F), 90.0F);
/*     */   }
/*     */   
/*     */   protected final void drawDataTextValue_Short(SpriteBatch oSB, int iPosX, int iPosY, int iWidth, int iHeight) {
/*     */     try {
/* 649 */       Renderer.drawTextRotated(oSB, "" + CFG.getShortNumber(getValue()), iPosX + iWidth / 2 - CFG.TEXT_HEIGHT / 2, iPosY + iHeight - CFG.PADDING, new Color(1.0F, 1.0F, 1.0F, 0.45F), 90.0F);
/* 650 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void buildHeights(int nGraphHeight, int nMaxValue) {
/* 658 */     for (int i = 0; i < this.lValues.size(); i++) {
/* 659 */       ((Graph_Vertical_Data_Value)this.lValues.get(i)).setHeight((int)(((Graph_Vertical_Data_Value)this.lValues.get(i)).getValue() / nMaxValue * nGraphHeight));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getCivID() {
/* 666 */     return this.iCivID;
/*     */   }
/*     */   
/*     */   protected final int getValue() {
/* 670 */     int tOut = 0;
/*     */     
/* 672 */     for (int i = 0; i < this.lValues.size(); i++) {
/* 673 */       tOut += ((Graph_Vertical_Data_Value)this.lValues.get(i)).getValue();
/*     */     }
/*     */     
/* 676 */     return tOut;
/*     */   }
/*     */   
/*     */   protected final boolean getInView() {
/* 680 */     return this.inView;
/*     */   }
/*     */   
/*     */   protected final void setInView(boolean inView) {
/* 684 */     this.inView = inView;
/*     */   }
/*     */   
/*     */   protected final void resetAnimation() {
/* 688 */     this.lTime = 0L;
/*     */   }
/*     */   
/*     */   protected final int getValuesSize() {
/* 692 */     return this.lValues.size();
/*     */   }
/*     */   
/*     */   protected final int getValue(int i) {
/* 696 */     return ((Graph_Vertical_Data_Value)this.lValues.get(i)).getValue();
/*     */   }
/*     */   
/*     */   protected final int getValueDataTypeID(int i) {
/* 700 */     return ((Graph_Vertical_Data_Value)this.lValues.get(i)).getDataTypeID();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\graph\Graph_Vertical_Data.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */