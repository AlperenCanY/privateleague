/*     */ package aoc.kingdoms.lukasz.jakowski.GameThreads;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_Player;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilHudInjector;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGoldenAgeMilitary;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGoldenAgeProsperity;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGoldenAgeScience;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_GeneralDied;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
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
/*  27 */   public int iLastUpdateTurnID = 0;
/*     */   
/*     */   public long timeSleep;
/*     */   
/*  31 */   public int THREAD_TURN_ID = 0;
/*  32 */   private int lastOilMonth = -1;
/*  33 */   private int lastOilYear = -1;
/*     */   
/*  35 */   public ConcurrentLinkedDeque<Integer> civsUpdateMaxManpower = new ConcurrentLinkedDeque<>();
/*  36 */   public ConcurrentLinkedDeque<Integer> provincesWonderConstruction = new ConcurrentLinkedDeque<>();
/*  37 */   public ConcurrentLinkedDeque<Integer> provincesCoreCreation = new ConcurrentLinkedDeque<>();
/*  38 */   public ConcurrentLinkedDeque<Integer> provincesConvertReligion = new ConcurrentLinkedDeque<>();
/*  39 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseManpower = new ConcurrentLinkedDeque<>();
/*  40 */   public ConcurrentLinkedDeque<Integer> provincesDevelopInfrastructure = new ConcurrentLinkedDeque<>();
/*  41 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseGrowthRate = new ConcurrentLinkedDeque<>();
/*  42 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseTaxEfficiency = new ConcurrentLinkedDeque<>();
/*  43 */   public ConcurrentLinkedDeque<Integer> provincesInvest = new ConcurrentLinkedDeque<>();
/*  44 */   public ConcurrentLinkedDeque<Integer> provincesBuildingsUnderConstruction = new ConcurrentLinkedDeque<>();
/*  45 */   public ConcurrentLinkedDeque<Integer> civsNukes = new ConcurrentLinkedDeque<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearData() {
/*  48 */     this.provincesBuildingsUnderConstruction.clear();
/*  49 */     this.provincesInvest.clear();
/*  50 */     this.provincesIncreaseTaxEfficiency.clear();
/*  51 */     this.provincesIncreaseGrowthRate.clear();
/*  52 */     this.provincesDevelopInfrastructure.clear();
/*  53 */     this.provincesIncreaseManpower.clear();
/*  54 */     this.provincesConvertReligion.clear();
/*  55 */     this.provincesCoreCreation.clear();
/*  56 */     this.provincesWonderConstruction.clear();
/*  57 */     this.civsUpdateMaxManpower.clear();
/*  58 */     this.civsNukes.clear();
/*     */     
/*  60 */     this.iLastUpdateTurnID = 0;
/*  61 */     this.THREAD_TURN_ID = 0;
/*  62 */     this.lastOilMonth = -1;
/*  63 */     this.lastOilYear = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*  67 */     while (this.running) {
/*     */       try {
/*     */         try {
/*  70 */           this.timeSleep = System.currentTimeMillis();
/*  71 */           LeagueOilHudInjector.ensureHud();
/*     */           
/*  73 */           if ((Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) && Game_Calendar.TURN_ID != this.iLastUpdateTurnID)
/*     */           {
/*  75 */             int i = Math.max(1, Game_Calendar.TURN_ID - this.iLastUpdateTurnID);
/*  76 */             this.THREAD_TURN_ID++;
/*     */             
/*  77 */             updateBuildingsUnderConstruction(i);
/*     */             
/*  79 */             updateProvinceConvertReligion(i);
/*  80 */             updateProvinceCoreCreation(i);
/*     */             
/*  82 */             updateProvinceInvestEconomy();
/*  83 */             updateProvinceIncreaseManpower();
/*  84 */             updateProvinceIncreaseTaxEfficiency();
/*  85 */             updateProvinceIncreaseGrowthRate();
/*  86 */             updateProvinceWonderConstruction();
/*  87 */             updateProvinceDevelopInfrastructure();
/*     */             
/*  89 */             updateMaxManpower();
/*     */             
/*  91 */             updateUnrest();
/*     */             
/*  93 */             updateDevastation();
/*     */             
/*  95 */             updateProvinceValues();
/*     */             
/*  97 */             updateColonization();
/*     */ 
/*     */             
/* 100 */             updateRelations();
/* 101 */             updateDiplomacy();
/*     */             
/* 103 */             AI_Player.update();
/*     */             
/* 105 */             if (Game_Calendar.TURN_ID > GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_MIN_TURN_ID) {
/* 106 */               updateDeathOfAdvisors_Administrative();
/* 107 */               updateDeathOfAdvisors_Economic();
/* 108 */               updateDeathOfAdvisors_Innovation();
/* 109 */               updateDeathOfAdvisors_Military();
/*     */               
/* 111 */               updateDeathOfAGenerals_NotAssigned();
/* 112 */               updateDeathOfAGenerals_Assigned();
/*     */               
/* 114 */               updateDeathOfRulers();
/*     */             } 
/*     */             
/* 117 */             updateRegimentsLimit();
/*     */             
/* 119 */             updateGoldenAge();
/*     */             
/* 121 */             PlagueManager.runPlagues();
/* 122 */             PlagueManager.startDisease();
/*     */             
/* 124 */             updateCivsNukes(i);
/*     */             
/* 127 */             updateLeagueOilMonth();
/* 128 */             this.iLastUpdateTurnID = Game_Calendar.TURN_ID;
/*     */           }
/*     */         
/*     */         }
/* 130 */         catch (Exception exception) {
/* 131 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */         
/*     */         try {
/* 135 */           Thread.sleep(Math.max(1L, 15L - System.currentTimeMillis() - this.timeSleep));
/* 136 */         } catch (InterruptedException interruptedException) {}
/*     */       
/*     */       }
/* 139 */       catch (Exception exception) {
/* 140 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateLeagueOilMonth() {
/*     */     try {
/* 146 */       if (this.lastOilMonth < 0 || this.lastOilYear < 0) {
/* 147 */         this.lastOilMonth = Game_Calendar.currentMonth;
/* 148 */         this.lastOilYear = Game_Calendar.currentYear;
/*     */         return;
/*     */       } 
/* 151 */       if (this.lastOilMonth != Game_Calendar.currentMonth || this.lastOilYear != Game_Calendar.currentYear) {
/* 152 */         this.lastOilMonth = Game_Calendar.currentMonth;
/* 153 */         this.lastOilYear = Game_Calendar.currentYear;
/* 154 */         LeagueOilManager.applyMonthlyProduction();
/* 155 */         StrategicCanalManager.MonthlyTick();
/*     */       } 
/* 157 */     } catch (Exception exception) {
/* 158 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 149 */       if (this.provincesBuildingsUnderConstruction.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 153 */       this.provincesBuildingsUnderConstruction.add(Integer.valueOf(paramInt));
/* 154 */     } catch (Exception exception) {
/* 155 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 161 */       this.provincesBuildingsUnderConstruction.remove(Integer.valueOf(paramInt));
/* 162 */     } catch (Exception exception) {
/* 163 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 169 */       for (Integer integer : this.provincesBuildingsUnderConstruction) {
/*     */         try {
/* 171 */           if ((Game.getProvince(integer.intValue())).iBuildingsConstructionSize > 0) {
/* 172 */             Game.getProvince(integer.intValue()).updateBuildingsUnderConstrucion(paramInt);
/*     */             continue;
/*     */           } 
/* 175 */           this.provincesBuildingsUnderConstruction.remove(integer);
/*     */         }
/* 177 */         catch (Exception exception) {
/* 178 */           CFG.exceptionStack(exception);
/* 179 */           this.provincesBuildingsUnderConstruction.remove(integer);
/*     */         } 
/*     */       } 
/* 182 */     } catch (Exception exception) {
/* 183 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceInvest(int paramInt) {
/*     */     try {
/* 191 */       if (this.provincesInvest.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 195 */       this.provincesInvest.add(Integer.valueOf(paramInt));
/* 196 */     } catch (Exception exception) {
/* 197 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceInvest(int paramInt) {
/*     */     try {
/* 203 */       this.provincesInvest.remove(Integer.valueOf(paramInt));
/* 204 */     } catch (Exception exception) {
/* 205 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceInvestEconomy() {
/*     */     try {
/* 211 */       for (Integer integer : this.provincesInvest) {
/* 212 */         Game.getProvince(integer.intValue()).updateInvestEconomy();
/*     */       }
/* 214 */     } catch (Exception exception) {
/* 215 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseTaxEfficiency(int paramInt) {
/*     */     try {
/* 223 */       if (this.provincesIncreaseTaxEfficiency.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 227 */       this.provincesIncreaseTaxEfficiency.add(Integer.valueOf(paramInt));
/* 228 */     } catch (Exception exception) {
/* 229 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseTaxEfficiency(int paramInt) {
/*     */     try {
/* 235 */       this.provincesIncreaseTaxEfficiency.remove(Integer.valueOf(paramInt));
/* 236 */     } catch (Exception exception) {
/* 237 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseTaxEfficiency() {
/*     */     try {
/* 243 */       for (Integer integer : this.provincesIncreaseTaxEfficiency) {
/* 244 */         Game.getProvince(integer.intValue()).updateIncreaseTaxEfficiency();
/*     */       }
/* 246 */     } catch (Exception exception) {
/* 247 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseGrowthRate(int paramInt) {
/*     */     try {
/* 255 */       if (this.provincesIncreaseGrowthRate.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 259 */       this.provincesIncreaseGrowthRate.add(Integer.valueOf(paramInt));
/* 260 */     } catch (Exception exception) {
/* 261 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseGrowthRate(int paramInt) {
/*     */     try {
/* 267 */       this.provincesIncreaseGrowthRate.remove(Integer.valueOf(paramInt));
/* 268 */     } catch (Exception exception) {
/* 269 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseGrowthRate() {
/*     */     try {
/* 275 */       for (Integer integer : this.provincesIncreaseGrowthRate) {
/* 276 */         Game.getProvince(integer.intValue()).updateIncreaseGrowthRate();
/*     */       }
/* 278 */     } catch (Exception exception) {
/* 279 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceDevelopInfrastructure(int paramInt) {
/*     */     try {
/* 287 */       if (this.provincesDevelopInfrastructure.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 291 */       this.provincesDevelopInfrastructure.add(Integer.valueOf(paramInt));
/* 292 */     } catch (Exception exception) {
/* 293 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceDevelopInfrastructure(int paramInt) {
/*     */     try {
/* 299 */       this.provincesDevelopInfrastructure.remove(Integer.valueOf(paramInt));
/* 300 */     } catch (Exception exception) {
/* 301 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceDevelopInfrastructure() {
/*     */     try {
/* 307 */       Iterator<Integer> iterator = this.provincesDevelopInfrastructure.iterator();
/* 308 */       while (iterator.hasNext()) {
/* 309 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateDevelopInfrastructure();
/*     */       }
/* 311 */     } catch (Exception exception) {
/* 312 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseManpower(int paramInt) {
/*     */     try {
/* 320 */       if (this.provincesIncreaseManpower.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 324 */       this.provincesIncreaseManpower.add(Integer.valueOf(paramInt));
/* 325 */     } catch (Exception exception) {
/* 326 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseManpower(int paramInt) {
/*     */     try {
/* 332 */       this.provincesIncreaseManpower.remove(Integer.valueOf(paramInt));
/* 333 */     } catch (Exception exception) {
/* 334 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseManpower() {
/*     */     try {
/* 340 */       Iterator<Integer> iterator = this.provincesIncreaseManpower.iterator();
/* 341 */       while (iterator.hasNext()) {
/* 342 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateIncreaseManpower();
/*     */       }
/* 344 */     } catch (Exception exception) {
/* 345 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 353 */       if (this.provincesConvertReligion.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 357 */       this.provincesConvertReligion.add(Integer.valueOf(paramInt));
/* 358 */     } catch (Exception exception) {
/* 359 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 365 */       this.provincesConvertReligion.remove(Integer.valueOf(paramInt));
/* 366 */     } catch (Exception exception) {
/* 367 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 373 */       Iterator<Integer> iterator = this.provincesConvertReligion.iterator();
/* 374 */       while (iterator.hasNext()) {
/* 375 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateReligionConversion(paramInt);
/*     */       }
/* 377 */     } catch (Exception exception) {
/* 378 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 386 */       if (this.provincesCoreCreation.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 390 */       this.provincesCoreCreation.add(Integer.valueOf(paramInt));
/* 391 */     } catch (Exception exception) {
/* 392 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 398 */       this.provincesCoreCreation.remove(Integer.valueOf(paramInt));
/* 399 */     } catch (Exception exception) {
/* 400 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 406 */       Iterator<Integer> iterator = this.provincesCoreCreation.iterator();
/* 407 */       while (iterator.hasNext()) {
/* 408 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateCoreCreation(paramInt);
/*     */       }
/* 410 */     } catch (Exception exception) {
/* 411 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceWonderConstruction(int paramInt) {
/*     */     try {
/* 419 */       if (this.provincesWonderConstruction.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 423 */       this.provincesWonderConstruction.add(Integer.valueOf(paramInt));
/* 424 */     } catch (Exception exception) {
/* 425 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceWonderConstruction(int paramInt) {
/*     */     try {
/* 431 */       this.provincesWonderConstruction.remove(Integer.valueOf(paramInt));
/* 432 */     } catch (Exception exception) {
/* 433 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceWonderConstruction() {
/*     */     try {
/* 439 */       Iterator<Integer> iterator = this.provincesWonderConstruction.iterator();
/* 440 */       while (iterator.hasNext()) {
/* 441 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateWonderConstruction();
/*     */       }
/* 443 */     } catch (Exception exception) {
/* 444 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAdvisors_Administrative() {
/*     */     try {
/* 452 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 454 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 455 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Administrative(i);
/*     */           }
/* 457 */         } catch (Exception exception) {
/* 458 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 461 */     } catch (Exception exception) {
/* 462 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAdvisors_Economic() {
/*     */     try {
/* 468 */       for (int i = (this.THREAD_TURN_ID + 90) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 470 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 471 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Economic(i);
/*     */           }
/* 473 */         } catch (Exception exception) {
/* 474 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 477 */     } catch (Exception exception) {
/* 478 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAdvisors_Innovation() {
/*     */     try {
/* 484 */       for (int i = (this.THREAD_TURN_ID + 180) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 486 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 487 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Innovation(i);
/*     */           }
/* 489 */         } catch (Exception exception) {
/* 490 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 493 */     } catch (Exception exception) {
/* 494 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAdvisors_Military() {
/*     */     try {
/* 501 */       for (int i = (this.THREAD_TURN_ID + 270) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 503 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 504 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Military(i);
/*     */           }
/* 506 */         } catch (Exception exception) {
/* 507 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 510 */     } catch (Exception exception) {
/* 511 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAGenerals_NotAssigned() {
/*     */     try {
/* 519 */       for (int i = 1 + this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS_NOT_ASSIGNED; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS_NOT_ASSIGNED) {
/*     */         try {
/* 521 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 522 */             Game.getCiv(i).update_ChanceOfGeneral_NotAssigned();
/*     */           }
/* 524 */         } catch (Exception exception) {
/* 525 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 528 */     } catch (Exception exception) {
/* 529 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAGenerals_Assigned() {
/*     */     try {
/* 535 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS) {
/*     */         try {
/* 537 */           for (int j = Game.getProvince(i).getArmySize() - 1; j >= 0; j--) {
/* 538 */             if ((Game.getProvince(i).getArmy(j)).armyGeneral != null && 
/* 539 */               RulersManager.characterDies((Game.getProvince(i).getArmy(j)).civID, (Game.getProvince(i).getArmy(j)).armyGeneral.y)) {
/* 540 */               if ((Game.getProvince(i).getArmy(j)).civID == Game.player.iCivID) {
/* 541 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + Game.lang.get("GeneralDied"), Images.general, this.THREAD_TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 546 */               M_GeneralDied.serializeCommand(i, (Game.getProvince(i).getArmy(j)).key, (Game.getProvince(i).getArmy(j)).civID);
/*     */               
/* 548 */               Game.getProvince(i).getArmy(j).setArmyGeneral(null);
/*     */             }
/*     */           
/*     */           } 
/* 552 */         } catch (Exception exception) {
/* 553 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 556 */     } catch (Exception exception) {
/* 557 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void generalDied_Multi(int paramInt1, String paramString, int paramInt2) {
/*     */     try {
/* 563 */       ArmyDivision armyDivision = Game.getProvince(paramInt1).getArmyKey(paramString);
/*     */       
/* 565 */       if (armyDivision == null) {
/* 566 */         Game.ArmyPos armyPos = Game.findArmy(paramInt2, paramString);
/*     */         
/* 568 */         if (armyPos != null) {
/* 569 */           armyDivision = Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID);
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 576 */       if (armyDivision != null) {
/* 577 */         if (armyDivision.civID == Game.player.iCivID) {
/* 578 */           Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + Game.lang.get("GeneralDied"), Images.general, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */         }
/*     */ 
/*     */         
/* 582 */         armyDivision.setArmyGeneral(null);
/*     */       } 
/* 584 */     } catch (Exception exception) {
/* 585 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfRulers() {
/*     */     try {
/* 594 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_EVERY_X_DAYS) {
/*     */         try {
/* 596 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 597 */             RulersManager.update_ChanceOfDeathOfRuler(i);
/*     */           }
/* 599 */         } catch (Exception exception) {
/* 600 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 603 */     } catch (Exception exception) {
/* 604 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDevastation() {
/*     */     try {
/* 612 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEVASTATION_STEPS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEVASTATION_STEPS) {
/* 613 */         if (!Game.getProvince(i).getSeaProvince()) {
/* 614 */           Game.getProvince(i).updateDevastation();
/* 615 */           Game.getProvince(i).updateLoot();
/*     */         } 
/*     */       } 
/* 618 */     } catch (Exception exception) {
/* 619 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateProvinceValues() {
/*     */     try {
/* 627 */       for (int i = this.THREAD_TURN_ID % 365; i < Game.getProvincesSize(); i += 365) {
/* 628 */         if (!Game.getProvince(i).getSeaProvince()) {
/* 629 */           Game.getProvince(i).updateProvinceValue();
/*     */         }
/*     */       } 
/* 632 */     } catch (Exception exception) {
/* 633 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateUnrest() {
/*     */     try {
/* 641 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_UNREST_STEPS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_UNREST_STEPS) {
/* 642 */         if (Game.getProvince(i).getCivID() > 0) {
/* 643 */           Game.getProvince(i).updateRevolutionaryRisk();
/*     */         }
/*     */       } 
/* 646 */     } catch (Exception exception) {
/* 647 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCivsNukes(int paramInt) {
/*     */     try {
/* 655 */       if (this.civsNukes.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 659 */       this.civsNukes.add(Integer.valueOf(paramInt));
/* 660 */     } catch (Exception exception) {
/* 661 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeCivsNukes(int paramInt) {
/*     */     try {
/* 667 */       this.civsNukes.remove(Integer.valueOf(paramInt));
/* 668 */     } catch (Exception exception) {
/* 669 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateCivsNukes(int paramInt) {
/*     */     try {
/* 675 */       Iterator<Integer> iterator = this.civsNukes.iterator();
/* 676 */       while (iterator.hasNext()) {
/* 677 */         Game.getCiv(((Integer)iterator.next()).intValue()).updateNukeProduction(paramInt);
/*     */       }
/* 679 */     } catch (Exception exception) {
/* 680 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDiplomacy() {
/*     */     try {
/* 688 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED;
/*     */       
/* 690 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED) {
/* 691 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 692 */           updateDiplomacy(i);
/*     */         }
/*     */       } 
/* 695 */     } catch (Exception exception) {
/* 696 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDiplomacy(int paramInt) {
/* 701 */     (Game.getCiv(paramInt)).diplomacy.updateTruces(paramInt);
/* 702 */     (Game.getCiv(paramInt)).diplomacy.updateDefensivePact(paramInt);
/* 703 */     (Game.getCiv(paramInt)).diplomacy.updateNonAggressionPact(paramInt);
/* 704 */     (Game.getCiv(paramInt)).diplomacy.updateGuarantee(paramInt);
/* 705 */     (Game.getCiv(paramInt)).diplomacy.updateAlliance(paramInt);
/* 706 */     (Game.getCiv(paramInt)).diplomacy.updateMilitaryAccess(paramInt);
/* 707 */     (Game.getCiv(paramInt)).diplomacy.updateRivals(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateRelations() {
/*     */     try {
/* 714 */       for (int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_IMPROVE_DAMAGE_RELATIONS) {
/* 715 */         (Game.getCiv(i)).diplomacy.updateImproveRelations(i);
/* 716 */         (Game.getCiv(i)).diplomacy.updateDamageRelations(i);
/*     */       } 
/* 718 */     } catch (Exception exception) {
/* 719 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateColonization() {
/*     */     try {
/* 727 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS) {
/* 728 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 729 */           Game.getCiv(i).updateColonizationProvince();
/*     */         }
/*     */       } 
/* 732 */     } catch (Exception exception) {
/* 733 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCivUpdateMaxManpower(int paramInt) {
/*     */     try {
/* 741 */       if (this.civsUpdateMaxManpower.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 745 */       this.civsUpdateMaxManpower.add(Integer.valueOf(paramInt));
/* 746 */     } catch (Exception exception) {
/* 747 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMaxManpower() {
/*     */     try {
/* 753 */       for (int i = this.civsUpdateMaxManpower.size() - 1; i >= 0; i--) {
/* 754 */         int j = ((Integer)this.civsUpdateMaxManpower.remove()).intValue();
/*     */         
/* 756 */         Game.getCiv(j).updateManpowerPerMonth();
/*     */       } 
/* 758 */     } catch (Exception exception) {
/* 759 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateRegimentsLimit() {
/*     */     try {
/* 767 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_REGIMENTS_LIMIT_STEPS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_REGIMENTS_LIMIT_STEPS) {
/*     */         try {
/* 769 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 770 */             Game.getCiv(i).updateRegimentsLimit();
/*     */           }
/* 772 */         } catch (Exception exception) {
/* 773 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 776 */     } catch (Exception exception) {
/* 777 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge() {
/*     */     try {
/* 785 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_GOLDEN_AGE; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_GOLDEN_AGE) {
/* 786 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 787 */           updateGoldenAge_Prosperity(i);
/* 788 */           updateGoldenAge_Military(i);
/* 789 */           updateGoldenAge_Science(i);
/*     */         }
/*     */       
/*     */       } 
/* 793 */     } catch (Exception exception) {
/* 794 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Prosperity(int paramInt) {
/*     */     try {
/* 802 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity() < GameValues.iGoldenAge_ProsperitySize && 
/* 803 */         (Game.getCiv(paramInt)).eventsData.getInvestedInEconomy() / 100.0F >= GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()] && 
/* 804 */         (Game.getCiv(paramInt)).eventsData2.getEconomyBuildingsConstructed() >= GameValues.goldenAge.GA_PROSPERITY_ECONOMY_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()]) {
/* 805 */         unlockGoldenAge_Prosperity(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 809 */     catch (Exception exception) {
/* 810 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Prosperity(int paramInt) {
/* 815 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 817 */     civilizationBonuses.MonthlyIncome = GameValues.goldenAge.GA_PROSPERITY_MONTHLY_INCOME[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/* 818 */     civilizationBonuses.IncomeProduction = GameValues.goldenAge.GA_PROSPERITY_INCOME_PRODUCTION[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/*     */     
/* 820 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_PROSPERITY_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/*     */     
/* 822 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 824 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeProsperity((Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity() + 1);
/*     */     
/* 826 */     if (paramInt == Game.player.iCivID) {
/* 827 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeProsperity(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 829 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_PROSPERITY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Military(int paramInt) {
/*     */     try {
/* 837 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary() < GameValues.iGoldenAge_MilitarySize && 
/* 838 */         (Game.getCiv(paramInt)).eventsData.getIncreasedManpower() / 100.0F >= GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()] && 
/* 839 */         (Game.getCiv(paramInt)).eventsData2.getMilitaryBuildingsConstructed() >= GameValues.goldenAge.GA_MILITARY_MILITARY_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()]) {
/* 840 */         unlockGoldenAge_Military(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 844 */     catch (Exception exception) {
/* 845 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Military(int paramInt) {
/* 850 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 852 */     civilizationBonuses.UnitsAttack = GameValues.goldenAge.GA_MILITARY_UNITS_ATTACK[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/* 853 */     civilizationBonuses.UnitsDefense = GameValues.goldenAge.GA_MILITARY_UNITS_DEFENSE[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/* 854 */     civilizationBonuses.MaxManpower_Percentage = GameValues.goldenAge.GA_MILITARY_MAX_MANPOWER_PERC[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/*     */     
/* 856 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_MILITARY_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/*     */     
/* 858 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 860 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeMilitary((Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary() + 1);
/*     */     
/* 862 */     if (paramInt == Game.player.iCivID) {
/* 863 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeMilitary(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 865 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_MILITARY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Science(int paramInt) {
/*     */     try {
/* 873 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience() < GameValues.iGoldenAge_ScienceSize && 
/* 874 */         (Game.getCiv(paramInt)).eventsData.getDevelopedInfrastructure() >= GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()] && 
/* 875 */         (Game.getCiv(paramInt)).eventsData2.getAdministrativeBuildingsConstructed() >= GameValues.goldenAge.GA_SCIENCE_ADMINISTRATIVE_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()]) {
/* 876 */         unlockGoldenAge_Science(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 880 */     catch (Exception exception) {
/* 881 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Science(int paramInt) {
/* 886 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 888 */     civilizationBonuses.ResearchPoints = GameValues.goldenAge.GA_SCIENCE_RESEARCH[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/* 889 */     civilizationBonuses.MonthlyLegacy = GameValues.goldenAge.GA_SCIENCE_LEGACY[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/*     */     
/* 891 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_SCIENCE_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/*     */     
/* 893 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 895 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeScience((Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience() + 1);
/*     */     
/* 897 */     if (paramInt == Game.player.iCivID) {
/* 898 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeScience(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 900 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_SCIENCE);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread_Turns.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */
