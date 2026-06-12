/*     */ package aoc.kingdoms.lukasz.jakowski.GameThreads;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGoldenAgeMilitary;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGoldenAgeProsperity;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGoldenAgeScience;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilHudInjector;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*     */ import aoc.kingdoms.lukasz.map.plague.PlagueManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.Iterator;
/*     */ import java.util.concurrent.ConcurrentLinkedDeque;
/*     */ 
/*     */ public class GameThread_Turns
/*     */   extends Thread
/*     */ {
/*     */   public boolean running = true;
/*  29 */   public int iLastUpdateTurnID = 0;
/*     */   
/*     */   public long timeSleep;
/*     */   
/*  33 */   public int THREAD_TURN_ID = 0;
/*  34 */   private int lastOilMonth = -1;
/*  35 */   private int lastOilYear = -1;
/*     */   
/*  37 */   public ConcurrentLinkedDeque<Integer> civsUpdateMaxManpower = new ConcurrentLinkedDeque<>();
/*  38 */   public ConcurrentLinkedDeque<Integer> provincesWonderConstruction = new ConcurrentLinkedDeque<>();
/*  39 */   public ConcurrentLinkedDeque<Integer> provincesCoreCreation = new ConcurrentLinkedDeque<>();
/*  40 */   public ConcurrentLinkedDeque<Integer> provincesConvertReligion = new ConcurrentLinkedDeque<>();
/*  41 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseManpower = new ConcurrentLinkedDeque<>();
/*  42 */   public ConcurrentLinkedDeque<Integer> provincesDevelopInfrastructure = new ConcurrentLinkedDeque<>();
/*  43 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseGrowthRate = new ConcurrentLinkedDeque<>();
/*  44 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseTaxEfficiency = new ConcurrentLinkedDeque<>();
/*  45 */   public ConcurrentLinkedDeque<Integer> provincesInvest = new ConcurrentLinkedDeque<>();
/*  46 */   public ConcurrentLinkedDeque<Integer> provincesBuildingsUnderConstruction = new ConcurrentLinkedDeque<>();
/*  47 */   public ConcurrentLinkedDeque<Integer> civsNukes = new ConcurrentLinkedDeque<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearData() {
/*  52 */     this.provincesBuildingsUnderConstruction.clear();
/*  53 */     this.provincesInvest.clear();
/*  54 */     this.provincesIncreaseTaxEfficiency.clear();
/*  55 */     this.provincesIncreaseGrowthRate.clear();
/*  56 */     this.provincesDevelopInfrastructure.clear();
/*  57 */     this.provincesIncreaseManpower.clear();
/*  58 */     this.provincesConvertReligion.clear();
/*  59 */     this.provincesCoreCreation.clear();
/*  60 */     this.provincesWonderConstruction.clear();
/*  61 */     this.civsUpdateMaxManpower.clear();
/*  62 */     this.civsNukes.clear();
/*     */     
/*  64 */     this.iLastUpdateTurnID = 0;
/*  65 */     this.THREAD_TURN_ID = 0;
/*  66 */     this.lastOilMonth = -1;
/*  67 */     this.lastOilYear = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*  73 */     while (this.running) {
/*     */       try {
/*     */         try {
/*  76 */           this.timeSleep = System.currentTimeMillis();
/*  77 */           LeagueOilHudInjector.ensureHud();
/*     */           
/*  79 */           if ((Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) && Game_Calendar.TURN_ID != this.iLastUpdateTurnID)
/*     */           {
/*  81 */             int i = Math.max(1, Game_Calendar.TURN_ID - this.iLastUpdateTurnID);
/*  82 */             this.THREAD_TURN_ID++;
/*     */             
/*  84 */             updateBuildingsUnderConstruction(i);
/*     */             
/*  86 */             updateProvinceConvertReligion(i);
/*  87 */             updateProvinceCoreCreation(i);
/*     */             
/*  89 */             updateProvinceInvestEconomy();
/*  90 */             updateProvinceIncreaseManpower();
/*  91 */             updateProvinceIncreaseTaxEfficiency();
/*  92 */             updateProvinceIncreaseGrowthRate();
/*  93 */             updateProvinceWonderConstruction();
/*  94 */             updateProvinceDevelopInfrastructure();
/*     */             
/*  96 */             updateMaxManpower();
/*     */             
/*  98 */             updateUnrest();
/*     */             
/* 100 */             updateDevastation();
/*     */             
/* 102 */             updateProvinceValues();
/*     */             
/* 104 */             updateColonization();
/*     */ 
/*     */             
/* 107 */             updateRelations();
/* 108 */             updateDiplomacy();
/*     */             
/* 110 */             AI_Player.update();
/*     */             
/* 112 */             if (Game_Calendar.TURN_ID > GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_MIN_TURN_ID) {
/* 113 */               updateDeathOfAdvisors_Administrative();
/* 114 */               updateDeathOfAdvisors_Economic();
/* 115 */               updateDeathOfAdvisors_Innovation();
/* 116 */               updateDeathOfAdvisors_Military();
/*     */               
/* 118 */               updateDeathOfAGenerals_NotAssigned();
/* 119 */               updateDeathOfAGenerals_Assigned();
/*     */               
/* 121 */               updateDeathOfRulers();
/*     */             } 
/*     */             
/* 124 */             updateRegimentsLimit();
/*     */             
/* 126 */             updateGoldenAge();
/*     */             
/* 128 */             PlagueManager.runPlagues();
/* 129 */             PlagueManager.startDisease();
/*     */             
/* 131 */             updateCivsNukes(i);
/*     */             
/* 133 */             updateLeagueOilMonth();
/* 134 */             this.iLastUpdateTurnID = Game_Calendar.TURN_ID;
/*     */           }
/*     */         
/*     */         }
/* 138 */         catch (Exception exception) {
/* 139 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */         
/*     */         try {
/* 143 */           Thread.sleep(Math.max(1L, 15L - System.currentTimeMillis() - this.timeSleep));
/* 144 */         } catch (InterruptedException interruptedException) {}
/*     */       
/*     */       }
/* 147 */       catch (Exception exception) {
/* 148 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateLeagueOilMonth() {
/*     */     try {
/* 155 */       if (this.lastOilMonth < 0 || this.lastOilYear < 0) {
/* 156 */         this.lastOilMonth = Game_Calendar.currentMonth;
/* 157 */         this.lastOilYear = Game_Calendar.currentYear;
/*     */         return;
/*     */       } 
/* 160 */       if (this.lastOilMonth != Game_Calendar.currentMonth || this.lastOilYear != Game_Calendar.currentYear) {
/* 161 */         this.lastOilMonth = Game_Calendar.currentMonth;
/* 162 */         this.lastOilYear = Game_Calendar.currentYear;
/* 163 */         LeagueOilManager.applyMonthlyProduction();
/*     */       } 
/* 165 */     } catch (Exception exception) {
/* 166 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 174 */       if (this.provincesBuildingsUnderConstruction.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 178 */       this.provincesBuildingsUnderConstruction.add(Integer.valueOf(paramInt));
/* 179 */     } catch (Exception exception) {
/* 180 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 186 */       this.provincesBuildingsUnderConstruction.remove(Integer.valueOf(paramInt));
/* 187 */     } catch (Exception exception) {
/* 188 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 194 */       for (Integer integer : this.provincesBuildingsUnderConstruction) {
/*     */         try {
/* 196 */           if ((Game.getProvince(integer.intValue())).iBuildingsConstructionSize > 0) {
/* 197 */             Game.getProvince(integer.intValue()).updateBuildingsUnderConstrucion(paramInt);
/*     */             continue;
/*     */           } 
/* 200 */           this.provincesBuildingsUnderConstruction.remove(integer);
/*     */         }
/* 202 */         catch (Exception exception) {
/* 203 */           CFG.exceptionStack(exception);
/* 204 */           this.provincesBuildingsUnderConstruction.remove(integer);
/*     */         } 
/*     */       } 
/* 207 */     } catch (Exception exception) {
/* 208 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceInvest(int paramInt) {
/*     */     try {
/* 216 */       if (this.provincesInvest.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 220 */       this.provincesInvest.add(Integer.valueOf(paramInt));
/* 221 */     } catch (Exception exception) {
/* 222 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceInvest(int paramInt) {
/*     */     try {
/* 228 */       this.provincesInvest.remove(Integer.valueOf(paramInt));
/* 229 */     } catch (Exception exception) {
/* 230 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceInvestEconomy() {
/*     */     try {
/* 236 */       for (Integer integer : this.provincesInvest) {
/* 237 */         Game.getProvince(integer.intValue()).updateInvestEconomy();
/*     */       }
/* 239 */     } catch (Exception exception) {
/* 240 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseTaxEfficiency(int paramInt) {
/*     */     try {
/* 248 */       if (this.provincesIncreaseTaxEfficiency.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 252 */       this.provincesIncreaseTaxEfficiency.add(Integer.valueOf(paramInt));
/* 253 */     } catch (Exception exception) {
/* 254 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseTaxEfficiency(int paramInt) {
/*     */     try {
/* 260 */       this.provincesIncreaseTaxEfficiency.remove(Integer.valueOf(paramInt));
/* 261 */     } catch (Exception exception) {
/* 262 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseTaxEfficiency() {
/*     */     try {
/* 268 */       for (Integer integer : this.provincesIncreaseTaxEfficiency) {
/* 269 */         Game.getProvince(integer.intValue()).updateIncreaseTaxEfficiency();
/*     */       }
/* 271 */     } catch (Exception exception) {
/* 272 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseGrowthRate(int paramInt) {
/*     */     try {
/* 280 */       if (this.provincesIncreaseGrowthRate.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 284 */       this.provincesIncreaseGrowthRate.add(Integer.valueOf(paramInt));
/* 285 */     } catch (Exception exception) {
/* 286 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseGrowthRate(int paramInt) {
/*     */     try {
/* 292 */       this.provincesIncreaseGrowthRate.remove(Integer.valueOf(paramInt));
/* 293 */     } catch (Exception exception) {
/* 294 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseGrowthRate() {
/*     */     try {
/* 300 */       for (Integer integer : this.provincesIncreaseGrowthRate) {
/* 301 */         Game.getProvince(integer.intValue()).updateIncreaseGrowthRate();
/*     */       }
/* 303 */     } catch (Exception exception) {
/* 304 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceDevelopInfrastructure(int paramInt) {
/*     */     try {
/* 312 */       if (this.provincesDevelopInfrastructure.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 316 */       this.provincesDevelopInfrastructure.add(Integer.valueOf(paramInt));
/* 317 */     } catch (Exception exception) {
/* 318 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceDevelopInfrastructure(int paramInt) {
/*     */     try {
/* 324 */       this.provincesDevelopInfrastructure.remove(Integer.valueOf(paramInt));
/* 325 */     } catch (Exception exception) {
/* 326 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceDevelopInfrastructure() {
/*     */     try {
/* 332 */       Iterator<Integer> iterator = this.provincesDevelopInfrastructure.iterator();
/* 333 */       while (iterator.hasNext()) {
/* 334 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateDevelopInfrastructure();
/*     */       }
/* 336 */     } catch (Exception exception) {
/* 337 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseManpower(int paramInt) {
/*     */     try {
/* 345 */       if (this.provincesIncreaseManpower.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 349 */       this.provincesIncreaseManpower.add(Integer.valueOf(paramInt));
/* 350 */     } catch (Exception exception) {
/* 351 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseManpower(int paramInt) {
/*     */     try {
/* 357 */       this.provincesIncreaseManpower.remove(Integer.valueOf(paramInt));
/* 358 */     } catch (Exception exception) {
/* 359 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseManpower() {
/*     */     try {
/* 365 */       Iterator<Integer> iterator = this.provincesIncreaseManpower.iterator();
/* 366 */       while (iterator.hasNext()) {
/* 367 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateIncreaseManpower();
/*     */       }
/* 369 */     } catch (Exception exception) {
/* 370 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 378 */       if (this.provincesConvertReligion.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 382 */       this.provincesConvertReligion.add(Integer.valueOf(paramInt));
/* 383 */     } catch (Exception exception) {
/* 384 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 390 */       this.provincesConvertReligion.remove(Integer.valueOf(paramInt));
/* 391 */     } catch (Exception exception) {
/* 392 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 398 */       Iterator<Integer> iterator = this.provincesConvertReligion.iterator();
/* 399 */       while (iterator.hasNext()) {
/* 400 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateReligionConversion(paramInt);
/*     */       }
/* 402 */     } catch (Exception exception) {
/* 403 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 411 */       if (this.provincesCoreCreation.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 415 */       this.provincesCoreCreation.add(Integer.valueOf(paramInt));
/* 416 */     } catch (Exception exception) {
/* 417 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 423 */       this.provincesCoreCreation.remove(Integer.valueOf(paramInt));
/* 424 */     } catch (Exception exception) {
/* 425 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 431 */       Iterator<Integer> iterator = this.provincesCoreCreation.iterator();
/* 432 */       while (iterator.hasNext()) {
/* 433 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateCoreCreation(paramInt);
/*     */       }
/* 435 */     } catch (Exception exception) {
/* 436 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceWonderConstruction(int paramInt) {
/*     */     try {
/* 444 */       if (this.provincesWonderConstruction.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 448 */       this.provincesWonderConstruction.add(Integer.valueOf(paramInt));
/* 449 */     } catch (Exception exception) {
/* 450 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceWonderConstruction(int paramInt) {
/*     */     try {
/* 456 */       this.provincesWonderConstruction.remove(Integer.valueOf(paramInt));
/* 457 */     } catch (Exception exception) {
/* 458 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceWonderConstruction() {
/*     */     try {
/* 464 */       Iterator<Integer> iterator = this.provincesWonderConstruction.iterator();
/* 465 */       while (iterator.hasNext()) {
/* 466 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateWonderConstruction();
/*     */       }
/* 468 */     } catch (Exception exception) {
/* 469 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAdvisors_Administrative() {
/*     */     try {
/* 477 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 479 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 480 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Administrative(i);
/*     */           }
/* 482 */         } catch (Exception exception) {
/* 483 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 486 */     } catch (Exception exception) {
/* 487 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAdvisors_Economic() {
/*     */     try {
/* 493 */       for (int i = (this.THREAD_TURN_ID + 90) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 495 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 496 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Economic(i);
/*     */           }
/* 498 */         } catch (Exception exception) {
/* 499 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 502 */     } catch (Exception exception) {
/* 503 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAdvisors_Innovation() {
/*     */     try {
/* 509 */       for (int i = (this.THREAD_TURN_ID + 180) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 511 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 512 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Innovation(i);
/*     */           }
/* 514 */         } catch (Exception exception) {
/* 515 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 518 */     } catch (Exception exception) {
/* 519 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAdvisors_Military() {
/*     */     try {
/* 526 */       for (int i = (this.THREAD_TURN_ID + 270) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 528 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 529 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Military(i);
/*     */           }
/* 531 */         } catch (Exception exception) {
/* 532 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 535 */     } catch (Exception exception) {
/* 536 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAGenerals_NotAssigned() {
/*     */     try {
/* 544 */       for (int i = 1 + this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS_NOT_ASSIGNED; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS_NOT_ASSIGNED) {
/*     */         try {
/* 546 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 547 */             Game.getCiv(i).update_ChanceOfGeneral_NotAssigned();
/*     */           }
/* 549 */         } catch (Exception exception) {
/* 550 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 553 */     } catch (Exception exception) {
/* 554 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAGenerals_Assigned() {
/*     */     try {
/* 560 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS) {
/*     */         try {
/* 562 */           for (int j = Game.getProvince(i).getArmySize() - 1; j >= 0; j--) {
/* 563 */             if ((Game.getProvince(i).getArmy(j)).armyGeneral != null && 
/* 564 */               RulersManager.characterDies((Game.getProvince(i).getArmy(j)).civID, (Game.getProvince(i).getArmy(j)).armyGeneral.y)) {
/* 565 */               if ((Game.getProvince(i).getArmy(j)).civID == Game.player.iCivID) {
/* 566 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + Game.lang.get("GeneralDied"), Images.general, this.THREAD_TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 571 */               M_GeneralDied.serializeCommand(i, (Game.getProvince(i).getArmy(j)).key, (Game.getProvince(i).getArmy(j)).civID);
/*     */               
/* 573 */               Game.getProvince(i).getArmy(j).setArmyGeneral(null);
/*     */             }
/*     */           
/*     */           } 
/* 577 */         } catch (Exception exception) {
/* 578 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 581 */     } catch (Exception exception) {
/* 582 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void generalDied_Multi(int paramInt1, String paramString, int paramInt2) {
/*     */     try {
/* 588 */       ArmyDivision armyDivision = Game.getProvince(paramInt1).getArmyKey(paramString);
/*     */       
/* 590 */       if (armyDivision == null) {
/* 591 */         Game.ArmyPos armyPos = Game.findArmy(paramInt2, paramString);
/*     */         
/* 593 */         if (armyPos != null) {
/* 594 */           armyDivision = Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID);
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 601 */       if (armyDivision != null) {
/* 602 */         if (armyDivision.civID == Game.player.iCivID) {
/* 603 */           Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + Game.lang.get("GeneralDied"), Images.general, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */         }
/*     */ 
/*     */         
/* 607 */         armyDivision.setArmyGeneral(null);
/*     */       } 
/* 609 */     } catch (Exception exception) {
/* 610 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfRulers() {
/*     */     try {
/* 619 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_EVERY_X_DAYS) {
/*     */         try {
/* 621 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 622 */             RulersManager.update_ChanceOfDeathOfRuler(i);
/*     */           }
/* 624 */         } catch (Exception exception) {
/* 625 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 628 */     } catch (Exception exception) {
/* 629 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDevastation() {
/*     */     try {
/* 637 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEVASTATION_STEPS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEVASTATION_STEPS) {
/* 638 */         if (!Game.getProvince(i).getSeaProvince()) {
/* 639 */           Game.getProvince(i).updateDevastation();
/* 640 */           Game.getProvince(i).updateLoot();
/*     */         } 
/*     */       } 
/* 643 */     } catch (Exception exception) {
/* 644 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateProvinceValues() {
/*     */     try {
/* 652 */       for (int i = this.THREAD_TURN_ID % 365; i < Game.getProvincesSize(); i += 365) {
/* 653 */         if (!Game.getProvince(i).getSeaProvince()) {
/* 654 */           Game.getProvince(i).updateProvinceValue();
/*     */         }
/*     */       } 
/* 657 */     } catch (Exception exception) {
/* 658 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateUnrest() {
/*     */     try {
/* 666 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_UNREST_STEPS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_UNREST_STEPS) {
/* 667 */         if (Game.getProvince(i).getCivID() > 0) {
/* 668 */           Game.getProvince(i).updateRevolutionaryRisk();
/*     */         }
/*     */       } 
/* 671 */     } catch (Exception exception) {
/* 672 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCivsNukes(int paramInt) {
/*     */     try {
/* 680 */       if (this.civsNukes.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 684 */       this.civsNukes.add(Integer.valueOf(paramInt));
/* 685 */     } catch (Exception exception) {
/* 686 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeCivsNukes(int paramInt) {
/*     */     try {
/* 692 */       this.civsNukes.remove(Integer.valueOf(paramInt));
/* 693 */     } catch (Exception exception) {
/* 694 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateCivsNukes(int paramInt) {
/*     */     try {
/* 700 */       Iterator<Integer> iterator = this.civsNukes.iterator();
/* 701 */       while (iterator.hasNext()) {
/* 702 */         Game.getCiv(((Integer)iterator.next()).intValue()).updateNukeProduction(paramInt);
/*     */       }
/* 704 */     } catch (Exception exception) {
/* 705 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDiplomacy() {
/*     */     try {
/* 713 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED;
/*     */       
/* 715 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED) {
/* 716 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 717 */           updateDiplomacy(i);
/*     */         }
/*     */       } 
/* 720 */     } catch (Exception exception) {
/* 721 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDiplomacy(int paramInt) {
/* 726 */     (Game.getCiv(paramInt)).diplomacy.updateTruces(paramInt);
/* 727 */     (Game.getCiv(paramInt)).diplomacy.updateDefensivePact(paramInt);
/* 728 */     (Game.getCiv(paramInt)).diplomacy.updateNonAggressionPact(paramInt);
/* 729 */     (Game.getCiv(paramInt)).diplomacy.updateGuarantee(paramInt);
/* 730 */     (Game.getCiv(paramInt)).diplomacy.updateAlliance(paramInt);
/* 731 */     (Game.getCiv(paramInt)).diplomacy.updateMilitaryAccess(paramInt);
/* 732 */     (Game.getCiv(paramInt)).diplomacy.updateRivals(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateRelations() {
/*     */     try {
/* 739 */       for (int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_IMPROVE_DAMAGE_RELATIONS) {
/* 740 */         (Game.getCiv(i)).diplomacy.updateImproveRelations(i);
/* 741 */         (Game.getCiv(i)).diplomacy.updateDamageRelations(i);
/*     */       } 
/* 743 */     } catch (Exception exception) {
/* 744 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateColonization() {
/*     */     try {
/* 752 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS) {
/* 753 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 754 */           Game.getCiv(i).updateColonizationProvince();
/*     */         }
/*     */       } 
/* 757 */     } catch (Exception exception) {
/* 758 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCivUpdateMaxManpower(int paramInt) {
/*     */     try {
/* 766 */       if (this.civsUpdateMaxManpower.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 770 */       this.civsUpdateMaxManpower.add(Integer.valueOf(paramInt));
/* 771 */     } catch (Exception exception) {
/* 772 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMaxManpower() {
/*     */     try {
/* 778 */       for (int i = this.civsUpdateMaxManpower.size() - 1; i >= 0; i--) {
/* 779 */         int j = ((Integer)this.civsUpdateMaxManpower.remove()).intValue();
/*     */         
/* 781 */         Game.getCiv(j).updateManpowerPerMonth();
/*     */       } 
/* 783 */     } catch (Exception exception) {
/* 784 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateRegimentsLimit() {
/*     */     try {
/* 792 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_REGIMENTS_LIMIT_STEPS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_REGIMENTS_LIMIT_STEPS) {
/*     */         try {
/* 794 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 795 */             Game.getCiv(i).updateRegimentsLimit();
/*     */           }
/* 797 */         } catch (Exception exception) {
/* 798 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 801 */     } catch (Exception exception) {
/* 802 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge() {
/*     */     try {
/* 810 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_GOLDEN_AGE; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_GOLDEN_AGE) {
/* 811 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 812 */           updateGoldenAge_Prosperity(i);
/* 813 */           updateGoldenAge_Military(i);
/* 814 */           updateGoldenAge_Science(i);
/*     */         }
/*     */       
/*     */       } 
/* 818 */     } catch (Exception exception) {
/* 819 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Prosperity(int paramInt) {
/*     */     try {
/* 827 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity() < GameValues.iGoldenAge_ProsperitySize && 
/* 828 */         (Game.getCiv(paramInt)).eventsData.getInvestedInEconomy() / 100.0F >= GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()] && 
/* 829 */         (Game.getCiv(paramInt)).eventsData2.getEconomyBuildingsConstructed() >= GameValues.goldenAge.GA_PROSPERITY_ECONOMY_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()]) {
/* 830 */         unlockGoldenAge_Prosperity(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 834 */     catch (Exception exception) {
/* 835 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Prosperity(int paramInt) {
/* 840 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 842 */     civilizationBonuses.MonthlyIncome = GameValues.goldenAge.GA_PROSPERITY_MONTHLY_INCOME[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/* 843 */     civilizationBonuses.IncomeProduction = GameValues.goldenAge.GA_PROSPERITY_INCOME_PRODUCTION[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/*     */     
/* 845 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_PROSPERITY_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/*     */     
/* 847 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 849 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeProsperity((Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity() + 1);
/*     */     
/* 851 */     if (paramInt == Game.player.iCivID) {
/* 852 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeProsperity(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 854 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_PROSPERITY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Military(int paramInt) {
/*     */     try {
/* 862 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary() < GameValues.iGoldenAge_MilitarySize && 
/* 863 */         (Game.getCiv(paramInt)).eventsData.getIncreasedManpower() / 100.0F >= GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()] && 
/* 864 */         (Game.getCiv(paramInt)).eventsData2.getMilitaryBuildingsConstructed() >= GameValues.goldenAge.GA_MILITARY_MILITARY_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()]) {
/* 865 */         unlockGoldenAge_Military(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 869 */     catch (Exception exception) {
/* 870 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Military(int paramInt) {
/* 875 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 877 */     civilizationBonuses.UnitsAttack = GameValues.goldenAge.GA_MILITARY_UNITS_ATTACK[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/* 878 */     civilizationBonuses.UnitsDefense = GameValues.goldenAge.GA_MILITARY_UNITS_DEFENSE[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/* 879 */     civilizationBonuses.MaxManpower_Percentage = GameValues.goldenAge.GA_MILITARY_MAX_MANPOWER_PERC[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/*     */     
/* 881 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_MILITARY_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/*     */     
/* 883 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 885 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeMilitary((Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary() + 1);
/*     */     
/* 887 */     if (paramInt == Game.player.iCivID) {
/* 888 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeMilitary(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 890 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_MILITARY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Science(int paramInt) {
/*     */     try {
/* 898 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience() < GameValues.iGoldenAge_ScienceSize && 
/* 899 */         (Game.getCiv(paramInt)).eventsData.getDevelopedInfrastructure() >= GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()] && 
/* 900 */         (Game.getCiv(paramInt)).eventsData2.getAdministrativeBuildingsConstructed() >= GameValues.goldenAge.GA_SCIENCE_ADMINISTRATIVE_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()]) {
/* 901 */         unlockGoldenAge_Science(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 905 */     catch (Exception exception) {
/* 906 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Science(int paramInt) {
/* 911 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 913 */     civilizationBonuses.ResearchPoints = GameValues.goldenAge.GA_SCIENCE_RESEARCH[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/* 914 */     civilizationBonuses.MonthlyLegacy = GameValues.goldenAge.GA_SCIENCE_LEGACY[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/*     */     
/* 916 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_SCIENCE_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/*     */     
/* 918 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 920 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeScience((Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience() + 1);
/*     */     
/* 922 */     if (paramInt == Game.player.iCivID) {
/* 923 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeScience(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 925 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_SCIENCE);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread_Turns.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */