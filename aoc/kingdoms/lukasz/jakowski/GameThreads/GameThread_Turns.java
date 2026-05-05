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
/*     */ import aoc.kingdoms.lukasz.league.canals.StrategicCanalManager;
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
/*  30 */   public int iLastUpdateTurnID = 0;
/*     */   
/*     */   public long timeSleep;
/*     */   
/*  34 */   public int THREAD_TURN_ID = 0;
/*  35 */   private int lastOilMonth = -1;
/*  36 */   private int lastOilYear = -1;
/*     */   
/*  38 */   public ConcurrentLinkedDeque<Integer> civsUpdateMaxManpower = new ConcurrentLinkedDeque<>();
/*  39 */   public ConcurrentLinkedDeque<Integer> provincesWonderConstruction = new ConcurrentLinkedDeque<>();
/*  40 */   public ConcurrentLinkedDeque<Integer> provincesCoreCreation = new ConcurrentLinkedDeque<>();
/*  41 */   public ConcurrentLinkedDeque<Integer> provincesConvertReligion = new ConcurrentLinkedDeque<>();
/*  42 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseManpower = new ConcurrentLinkedDeque<>();
/*  43 */   public ConcurrentLinkedDeque<Integer> provincesDevelopInfrastructure = new ConcurrentLinkedDeque<>();
/*  44 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseGrowthRate = new ConcurrentLinkedDeque<>();
/*  45 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseTaxEfficiency = new ConcurrentLinkedDeque<>();
/*  46 */   public ConcurrentLinkedDeque<Integer> provincesInvest = new ConcurrentLinkedDeque<>();
/*  47 */   public ConcurrentLinkedDeque<Integer> provincesBuildingsUnderConstruction = new ConcurrentLinkedDeque<>();
/*  48 */   public ConcurrentLinkedDeque<Integer> civsNukes = new ConcurrentLinkedDeque<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearData() {
/*  53 */     this.provincesBuildingsUnderConstruction.clear();
/*  54 */     this.provincesInvest.clear();
/*  55 */     this.provincesIncreaseTaxEfficiency.clear();
/*  56 */     this.provincesIncreaseGrowthRate.clear();
/*  57 */     this.provincesDevelopInfrastructure.clear();
/*  58 */     this.provincesIncreaseManpower.clear();
/*  59 */     this.provincesConvertReligion.clear();
/*  60 */     this.provincesCoreCreation.clear();
/*  61 */     this.provincesWonderConstruction.clear();
/*  62 */     this.civsUpdateMaxManpower.clear();
/*  63 */     this.civsNukes.clear();
/*     */     
/*  65 */     this.iLastUpdateTurnID = 0;
/*  66 */     this.THREAD_TURN_ID = 0;
/*  67 */     this.lastOilMonth = -1;
/*  68 */     this.lastOilYear = -1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*  74 */     while (this.running) {
/*     */       try {
/*     */         try {
/*  77 */           this.timeSleep = System.currentTimeMillis();
/*  78 */           LeagueOilHudInjector.ensureHud();
/*     */           
/*  80 */           if ((Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) && Game_Calendar.TURN_ID != this.iLastUpdateTurnID)
/*     */           {
/*  82 */             int i = Math.max(1, Game_Calendar.TURN_ID - this.iLastUpdateTurnID);
/*  83 */             this.THREAD_TURN_ID++;
/*     */             
/*  85 */             updateBuildingsUnderConstruction(i);
/*     */             
/*  87 */             updateProvinceConvertReligion(i);
/*  88 */             updateProvinceCoreCreation(i);
/*     */             
/*  90 */             updateProvinceInvestEconomy();
/*  91 */             updateProvinceIncreaseManpower();
/*  92 */             updateProvinceIncreaseTaxEfficiency();
/*  93 */             updateProvinceIncreaseGrowthRate();
/*  94 */             updateProvinceWonderConstruction();
/*  95 */             updateProvinceDevelopInfrastructure();
/*     */             
/*  97 */             updateMaxManpower();
/*     */             
/*  99 */             updateUnrest();
/*     */             
/* 101 */             updateDevastation();
/*     */             
/* 103 */             updateProvinceValues();
/*     */             
/* 105 */             updateColonization();
/*     */ 
/*     */             
/* 108 */             updateRelations();
/* 109 */             updateDiplomacy();
/*     */             
/* 111 */             AI_Player.update();
/*     */             
/* 113 */             if (Game_Calendar.TURN_ID > GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_MIN_TURN_ID) {
/* 114 */               updateDeathOfAdvisors_Administrative();
/* 115 */               updateDeathOfAdvisors_Economic();
/* 116 */               updateDeathOfAdvisors_Innovation();
/* 117 */               updateDeathOfAdvisors_Military();
/*     */               
/* 119 */               updateDeathOfAGenerals_NotAssigned();
/* 120 */               updateDeathOfAGenerals_Assigned();
/*     */               
/* 122 */               updateDeathOfRulers();
/*     */             } 
/*     */             
/* 125 */             updateRegimentsLimit();
/*     */             
/* 127 */             updateGoldenAge();
/*     */             
/* 129 */             PlagueManager.runPlagues();
/* 130 */             PlagueManager.startDisease();
/*     */             
/* 132 */             updateCivsNukes(i);
/*     */             
/* 134 */             updateLeagueOilMonth();
/* 135 */             this.iLastUpdateTurnID = Game_Calendar.TURN_ID;
/*     */           }
/*     */         
/*     */         }
/* 139 */         catch (Exception exception) {
/* 140 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */         
/*     */         try {
/* 144 */           Thread.sleep(Math.max(1L, 15L - System.currentTimeMillis() - this.timeSleep));
/* 145 */         } catch (InterruptedException interruptedException) {}
/*     */       
/*     */       }
/* 148 */       catch (Exception exception) {
/* 149 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateLeagueOilMonth() {
/*     */     try {
/* 156 */       if (this.lastOilMonth < 0 || this.lastOilYear < 0) {
/* 157 */         this.lastOilMonth = Game_Calendar.currentMonth;
/* 158 */         this.lastOilYear = Game_Calendar.currentYear;
/*     */         return;
/*     */       } 
/* 161 */       if (this.lastOilMonth != Game_Calendar.currentMonth || this.lastOilYear != Game_Calendar.currentYear) {
/* 162 */         this.lastOilMonth = Game_Calendar.currentMonth;
/* 163 */         this.lastOilYear = Game_Calendar.currentYear;
/* 164 */         LeagueOilManager.applyMonthlyProduction();
/* 165 */         StrategicCanalManager.MonthlyTick();
/*     */       } 
/* 167 */     } catch (Exception exception) {
/* 168 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 176 */       if (this.provincesBuildingsUnderConstruction.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 180 */       this.provincesBuildingsUnderConstruction.add(Integer.valueOf(paramInt));
/* 181 */     } catch (Exception exception) {
/* 182 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 188 */       this.provincesBuildingsUnderConstruction.remove(Integer.valueOf(paramInt));
/* 189 */     } catch (Exception exception) {
/* 190 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateBuildingsUnderConstruction(int paramInt) {
/*     */     try {
/* 196 */       for (Integer integer : this.provincesBuildingsUnderConstruction) {
/*     */         try {
/* 198 */           if ((Game.getProvince(integer.intValue())).iBuildingsConstructionSize > 0) {
/* 199 */             Game.getProvince(integer.intValue()).updateBuildingsUnderConstrucion(paramInt);
/*     */             continue;
/*     */           } 
/* 202 */           this.provincesBuildingsUnderConstruction.remove(integer);
/*     */         }
/* 204 */         catch (Exception exception) {
/* 205 */           CFG.exceptionStack(exception);
/* 206 */           this.provincesBuildingsUnderConstruction.remove(integer);
/*     */         } 
/*     */       } 
/* 209 */     } catch (Exception exception) {
/* 210 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceInvest(int paramInt) {
/*     */     try {
/* 218 */       if (this.provincesInvest.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 222 */       this.provincesInvest.add(Integer.valueOf(paramInt));
/* 223 */     } catch (Exception exception) {
/* 224 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceInvest(int paramInt) {
/*     */     try {
/* 230 */       this.provincesInvest.remove(Integer.valueOf(paramInt));
/* 231 */     } catch (Exception exception) {
/* 232 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceInvestEconomy() {
/*     */     try {
/* 238 */       for (Integer integer : this.provincesInvest) {
/* 239 */         Game.getProvince(integer.intValue()).updateInvestEconomy();
/*     */       }
/* 241 */     } catch (Exception exception) {
/* 242 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseTaxEfficiency(int paramInt) {
/*     */     try {
/* 250 */       if (this.provincesIncreaseTaxEfficiency.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 254 */       this.provincesIncreaseTaxEfficiency.add(Integer.valueOf(paramInt));
/* 255 */     } catch (Exception exception) {
/* 256 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseTaxEfficiency(int paramInt) {
/*     */     try {
/* 262 */       this.provincesIncreaseTaxEfficiency.remove(Integer.valueOf(paramInt));
/* 263 */     } catch (Exception exception) {
/* 264 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseTaxEfficiency() {
/*     */     try {
/* 270 */       for (Integer integer : this.provincesIncreaseTaxEfficiency) {
/* 271 */         Game.getProvince(integer.intValue()).updateIncreaseTaxEfficiency();
/*     */       }
/* 273 */     } catch (Exception exception) {
/* 274 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseGrowthRate(int paramInt) {
/*     */     try {
/* 282 */       if (this.provincesIncreaseGrowthRate.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 286 */       this.provincesIncreaseGrowthRate.add(Integer.valueOf(paramInt));
/* 287 */     } catch (Exception exception) {
/* 288 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseGrowthRate(int paramInt) {
/*     */     try {
/* 294 */       this.provincesIncreaseGrowthRate.remove(Integer.valueOf(paramInt));
/* 295 */     } catch (Exception exception) {
/* 296 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseGrowthRate() {
/*     */     try {
/* 302 */       for (Integer integer : this.provincesIncreaseGrowthRate) {
/* 303 */         Game.getProvince(integer.intValue()).updateIncreaseGrowthRate();
/*     */       }
/* 305 */     } catch (Exception exception) {
/* 306 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceDevelopInfrastructure(int paramInt) {
/*     */     try {
/* 314 */       if (this.provincesDevelopInfrastructure.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 318 */       this.provincesDevelopInfrastructure.add(Integer.valueOf(paramInt));
/* 319 */     } catch (Exception exception) {
/* 320 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceDevelopInfrastructure(int paramInt) {
/*     */     try {
/* 326 */       this.provincesDevelopInfrastructure.remove(Integer.valueOf(paramInt));
/* 327 */     } catch (Exception exception) {
/* 328 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceDevelopInfrastructure() {
/*     */     try {
/* 334 */       Iterator<Integer> iterator = this.provincesDevelopInfrastructure.iterator();
/* 335 */       while (iterator.hasNext()) {
/* 336 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateDevelopInfrastructure();
/*     */       }
/* 338 */     } catch (Exception exception) {
/* 339 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseManpower(int paramInt) {
/*     */     try {
/* 347 */       if (this.provincesIncreaseManpower.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 351 */       this.provincesIncreaseManpower.add(Integer.valueOf(paramInt));
/* 352 */     } catch (Exception exception) {
/* 353 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseManpower(int paramInt) {
/*     */     try {
/* 359 */       this.provincesIncreaseManpower.remove(Integer.valueOf(paramInt));
/* 360 */     } catch (Exception exception) {
/* 361 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseManpower() {
/*     */     try {
/* 367 */       Iterator<Integer> iterator = this.provincesIncreaseManpower.iterator();
/* 368 */       while (iterator.hasNext()) {
/* 369 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateIncreaseManpower();
/*     */       }
/* 371 */     } catch (Exception exception) {
/* 372 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 380 */       if (this.provincesConvertReligion.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 384 */       this.provincesConvertReligion.add(Integer.valueOf(paramInt));
/* 385 */     } catch (Exception exception) {
/* 386 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 392 */       this.provincesConvertReligion.remove(Integer.valueOf(paramInt));
/* 393 */     } catch (Exception exception) {
/* 394 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceConvertReligion(int paramInt) {
/*     */     try {
/* 400 */       Iterator<Integer> iterator = this.provincesConvertReligion.iterator();
/* 401 */       while (iterator.hasNext()) {
/* 402 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateReligionConversion(paramInt);
/*     */       }
/* 404 */     } catch (Exception exception) {
/* 405 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 413 */       if (this.provincesCoreCreation.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 417 */       this.provincesCoreCreation.add(Integer.valueOf(paramInt));
/* 418 */     } catch (Exception exception) {
/* 419 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 425 */       this.provincesCoreCreation.remove(Integer.valueOf(paramInt));
/* 426 */     } catch (Exception exception) {
/* 427 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceCoreCreation(int paramInt) {
/*     */     try {
/* 433 */       Iterator<Integer> iterator = this.provincesCoreCreation.iterator();
/* 434 */       while (iterator.hasNext()) {
/* 435 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateCoreCreation(paramInt);
/*     */       }
/* 437 */     } catch (Exception exception) {
/* 438 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceWonderConstruction(int paramInt) {
/*     */     try {
/* 446 */       if (this.provincesWonderConstruction.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 450 */       this.provincesWonderConstruction.add(Integer.valueOf(paramInt));
/* 451 */     } catch (Exception exception) {
/* 452 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceWonderConstruction(int paramInt) {
/*     */     try {
/* 458 */       this.provincesWonderConstruction.remove(Integer.valueOf(paramInt));
/* 459 */     } catch (Exception exception) {
/* 460 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceWonderConstruction() {
/*     */     try {
/* 466 */       Iterator<Integer> iterator = this.provincesWonderConstruction.iterator();
/* 467 */       while (iterator.hasNext()) {
/* 468 */         Game.getProvince(((Integer)iterator.next()).intValue()).updateWonderConstruction();
/*     */       }
/* 470 */     } catch (Exception exception) {
/* 471 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAdvisors_Administrative() {
/*     */     try {
/* 479 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 481 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 482 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Administrative(i);
/*     */           }
/* 484 */         } catch (Exception exception) {
/* 485 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 488 */     } catch (Exception exception) {
/* 489 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAdvisors_Economic() {
/*     */     try {
/* 495 */       for (int i = (this.THREAD_TURN_ID + 90) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 497 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 498 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Economic(i);
/*     */           }
/* 500 */         } catch (Exception exception) {
/* 501 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 504 */     } catch (Exception exception) {
/* 505 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAdvisors_Innovation() {
/*     */     try {
/* 511 */       for (int i = (this.THREAD_TURN_ID + 180) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 513 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 514 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Innovation(i);
/*     */           }
/* 516 */         } catch (Exception exception) {
/* 517 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 520 */     } catch (Exception exception) {
/* 521 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAdvisors_Military() {
/*     */     try {
/* 528 */       for (int i = (this.THREAD_TURN_ID + 270) % GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_ADVISOR_EVERY_X_DAYS) {
/*     */         try {
/* 530 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 531 */             Game.advisorManager.update_ChanceOfDeathAdvisor_Military(i);
/*     */           }
/* 533 */         } catch (Exception exception) {
/* 534 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 537 */     } catch (Exception exception) {
/* 538 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfAGenerals_NotAssigned() {
/*     */     try {
/* 546 */       for (int i = 1 + this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS_NOT_ASSIGNED; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS_NOT_ASSIGNED) {
/*     */         try {
/* 548 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 549 */             Game.getCiv(i).update_ChanceOfGeneral_NotAssigned();
/*     */           }
/* 551 */         } catch (Exception exception) {
/* 552 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 555 */     } catch (Exception exception) {
/* 556 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDeathOfAGenerals_Assigned() {
/*     */     try {
/* 562 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_GENERAL_EVERY_X_DAYS) {
/*     */         try {
/* 564 */           for (int j = Game.getProvince(i).getArmySize() - 1; j >= 0; j--) {
/* 565 */             if ((Game.getProvince(i).getArmy(j)).armyGeneral != null && 
/* 566 */               RulersManager.characterDies((Game.getProvince(i).getArmy(j)).civID, (Game.getProvince(i).getArmy(j)).armyGeneral.y)) {
/* 567 */               if ((Game.getProvince(i).getArmy(j)).civID == Game.player.iCivID) {
/* 568 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + Game.lang.get("GeneralDied"), Images.general, this.THREAD_TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */               }
/*     */ 
/*     */ 
/*     */               
/* 573 */               M_GeneralDied.serializeCommand(i, (Game.getProvince(i).getArmy(j)).key, (Game.getProvince(i).getArmy(j)).civID);
/*     */               
/* 575 */               Game.getProvince(i).getArmy(j).setArmyGeneral(null);
/*     */             }
/*     */           
/*     */           } 
/* 579 */         } catch (Exception exception) {
/* 580 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 583 */     } catch (Exception exception) {
/* 584 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void generalDied_Multi(int paramInt1, String paramString, int paramInt2) {
/*     */     try {
/* 590 */       ArmyDivision armyDivision = Game.getProvince(paramInt1).getArmyKey(paramString);
/*     */       
/* 592 */       if (armyDivision == null) {
/* 593 */         Game.ArmyPos armyPos = Game.findArmy(paramInt2, paramString);
/*     */         
/* 595 */         if (armyPos != null) {
/* 596 */           armyDivision = Game.getProvince(armyPos.iProvinceID).getArmy(armyPos.iID);
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 603 */       if (armyDivision != null) {
/* 604 */         if (armyDivision.civID == Game.player.iCivID) {
/* 605 */           Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + Game.lang.get("GeneralDied"), Images.general, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */         }
/*     */ 
/*     */         
/* 609 */         armyDivision.setArmyGeneral(null);
/*     */       } 
/* 611 */     } catch (Exception exception) {
/* 612 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDeathOfRulers() {
/*     */     try {
/* 621 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_EVERY_X_DAYS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEATH_RULER_EVERY_X_DAYS) {
/*     */         try {
/* 623 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 624 */             RulersManager.update_ChanceOfDeathOfRuler(i);
/*     */           }
/* 626 */         } catch (Exception exception) {
/* 627 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 630 */     } catch (Exception exception) {
/* 631 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDevastation() {
/*     */     try {
/* 639 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DEVASTATION_STEPS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_DEVASTATION_STEPS) {
/* 640 */         if (!Game.getProvince(i).getSeaProvince()) {
/* 641 */           Game.getProvince(i).updateDevastation();
/* 642 */           Game.getProvince(i).updateLoot();
/*     */         } 
/*     */       } 
/* 645 */     } catch (Exception exception) {
/* 646 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateProvinceValues() {
/*     */     try {
/* 654 */       for (int i = this.THREAD_TURN_ID % 365; i < Game.getProvincesSize(); i += 365) {
/* 655 */         if (!Game.getProvince(i).getSeaProvince()) {
/* 656 */           Game.getProvince(i).updateProvinceValue();
/*     */         }
/*     */       } 
/* 659 */     } catch (Exception exception) {
/* 660 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateUnrest() {
/*     */     try {
/* 668 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_UNREST_STEPS; i < Game.getProvincesSize(); i += GameValues.gameUpdate.GAME_UPDATE_UNREST_STEPS) {
/* 669 */         if (Game.getProvince(i).getCivID() > 0) {
/* 670 */           Game.getProvince(i).updateRevolutionaryRisk();
/*     */         }
/*     */       } 
/* 673 */     } catch (Exception exception) {
/* 674 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCivsNukes(int paramInt) {
/*     */     try {
/* 682 */       if (this.civsNukes.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 686 */       this.civsNukes.add(Integer.valueOf(paramInt));
/* 687 */     } catch (Exception exception) {
/* 688 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeCivsNukes(int paramInt) {
/*     */     try {
/* 694 */       this.civsNukes.remove(Integer.valueOf(paramInt));
/* 695 */     } catch (Exception exception) {
/* 696 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateCivsNukes(int paramInt) {
/*     */     try {
/* 702 */       Iterator<Integer> iterator = this.civsNukes.iterator();
/* 703 */       while (iterator.hasNext()) {
/* 704 */         Game.getCiv(((Integer)iterator.next()).intValue()).updateNukeProduction(paramInt);
/*     */       }
/* 706 */     } catch (Exception exception) {
/* 707 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDiplomacy() {
/*     */     try {
/* 715 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED;
/*     */       
/* 717 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED) {
/* 718 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 719 */           updateDiplomacy(i);
/*     */         }
/*     */       } 
/* 722 */     } catch (Exception exception) {
/* 723 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDiplomacy(int paramInt) {
/* 728 */     (Game.getCiv(paramInt)).diplomacy.updateTruces(paramInt);
/* 729 */     (Game.getCiv(paramInt)).diplomacy.updateDefensivePact(paramInt);
/* 730 */     (Game.getCiv(paramInt)).diplomacy.updateNonAggressionPact(paramInt);
/* 731 */     (Game.getCiv(paramInt)).diplomacy.updateGuarantee(paramInt);
/* 732 */     (Game.getCiv(paramInt)).diplomacy.updateAlliance(paramInt);
/* 733 */     (Game.getCiv(paramInt)).diplomacy.updateMilitaryAccess(paramInt);
/* 734 */     (Game.getCiv(paramInt)).diplomacy.updateRivals(paramInt);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateRelations() {
/*     */     try {
/* 741 */       for (int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_EXPIRED; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_DIPLOMACY_IMPROVE_DAMAGE_RELATIONS) {
/* 742 */         (Game.getCiv(i)).diplomacy.updateImproveRelations(i);
/* 743 */         (Game.getCiv(i)).diplomacy.updateDamageRelations(i);
/*     */       } 
/* 745 */     } catch (Exception exception) {
/* 746 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateColonization() {
/*     */     try {
/* 754 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS) {
/* 755 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 756 */           Game.getCiv(i).updateColonizationProvince();
/*     */         }
/*     */       } 
/* 759 */     } catch (Exception exception) {
/* 760 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCivUpdateMaxManpower(int paramInt) {
/*     */     try {
/* 768 */       if (this.civsUpdateMaxManpower.contains(Integer.valueOf(paramInt))) {
/*     */         return;
/*     */       }
/*     */       
/* 772 */       this.civsUpdateMaxManpower.add(Integer.valueOf(paramInt));
/* 773 */     } catch (Exception exception) {
/* 774 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMaxManpower() {
/*     */     try {
/* 780 */       for (int i = this.civsUpdateMaxManpower.size() - 1; i >= 0; i--) {
/* 781 */         int j = ((Integer)this.civsUpdateMaxManpower.remove()).intValue();
/*     */         
/* 783 */         Game.getCiv(j).updateManpowerPerMonth();
/*     */       } 
/* 785 */     } catch (Exception exception) {
/* 786 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateRegimentsLimit() {
/*     */     try {
/* 794 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_REGIMENTS_LIMIT_STEPS; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_REGIMENTS_LIMIT_STEPS) {
/*     */         try {
/* 796 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 797 */             Game.getCiv(i).updateRegimentsLimit();
/*     */           }
/* 799 */         } catch (Exception exception) {
/* 800 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/* 803 */     } catch (Exception exception) {
/* 804 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge() {
/*     */     try {
/* 812 */       for (int i = this.THREAD_TURN_ID % GameValues.gameUpdate.GAME_UPDATE_GOLDEN_AGE; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_GOLDEN_AGE) {
/* 813 */         if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 814 */           updateGoldenAge_Prosperity(i);
/* 815 */           updateGoldenAge_Military(i);
/* 816 */           updateGoldenAge_Science(i);
/*     */         }
/*     */       
/*     */       } 
/* 820 */     } catch (Exception exception) {
/* 821 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Prosperity(int paramInt) {
/*     */     try {
/* 829 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity() < GameValues.iGoldenAge_ProsperitySize && 
/* 830 */         (Game.getCiv(paramInt)).eventsData.getInvestedInEconomy() / 100.0F >= GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()] && 
/* 831 */         (Game.getCiv(paramInt)).eventsData2.getEconomyBuildingsConstructed() >= GameValues.goldenAge.GA_PROSPERITY_ECONOMY_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()]) {
/* 832 */         unlockGoldenAge_Prosperity(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 836 */     catch (Exception exception) {
/* 837 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Prosperity(int paramInt) {
/* 842 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 844 */     civilizationBonuses.MonthlyIncome = GameValues.goldenAge.GA_PROSPERITY_MONTHLY_INCOME[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/* 845 */     civilizationBonuses.IncomeProduction = GameValues.goldenAge.GA_PROSPERITY_INCOME_PRODUCTION[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/*     */     
/* 847 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_PROSPERITY_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity()];
/*     */     
/* 849 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 851 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeProsperity((Game.getCiv(paramInt)).goldenAge.getGoldenAgeProsperity() + 1);
/*     */     
/* 853 */     if (paramInt == Game.player.iCivID) {
/* 854 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeProsperity(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 856 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_PROSPERITY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Military(int paramInt) {
/*     */     try {
/* 864 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary() < GameValues.iGoldenAge_MilitarySize && 
/* 865 */         (Game.getCiv(paramInt)).eventsData.getIncreasedManpower() / 100.0F >= GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()] && 
/* 866 */         (Game.getCiv(paramInt)).eventsData2.getMilitaryBuildingsConstructed() >= GameValues.goldenAge.GA_MILITARY_MILITARY_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()]) {
/* 867 */         unlockGoldenAge_Military(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 871 */     catch (Exception exception) {
/* 872 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Military(int paramInt) {
/* 877 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 879 */     civilizationBonuses.UnitsAttack = GameValues.goldenAge.GA_MILITARY_UNITS_ATTACK[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/* 880 */     civilizationBonuses.UnitsDefense = GameValues.goldenAge.GA_MILITARY_UNITS_DEFENSE[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/* 881 */     civilizationBonuses.MaxManpower_Percentage = GameValues.goldenAge.GA_MILITARY_MAX_MANPOWER_PERC[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/*     */     
/* 883 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_MILITARY_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary()];
/*     */     
/* 885 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 887 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeMilitary((Game.getCiv(paramInt)).goldenAge.getGoldenAgeMilitary() + 1);
/*     */     
/* 889 */     if (paramInt == Game.player.iCivID) {
/* 890 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeMilitary(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 892 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_MILITARY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Science(int paramInt) {
/*     */     try {
/* 900 */       if ((Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience() < GameValues.iGoldenAge_ScienceSize && 
/* 901 */         (Game.getCiv(paramInt)).eventsData.getDevelopedInfrastructure() >= GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()] && 
/* 902 */         (Game.getCiv(paramInt)).eventsData2.getAdministrativeBuildingsConstructed() >= GameValues.goldenAge.GA_SCIENCE_ADMINISTRATIVE_BUILDINGS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()]) {
/* 903 */         unlockGoldenAge_Science(paramInt);
/*     */       
/*     */       }
/*     */     }
/* 907 */     catch (Exception exception) {
/* 908 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Science(int paramInt) {
/* 913 */     CivilizationBonuses civilizationBonuses = new CivilizationBonuses();
/*     */     
/* 915 */     civilizationBonuses.ResearchPoints = GameValues.goldenAge.GA_SCIENCE_RESEARCH[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/* 916 */     civilizationBonuses.MonthlyLegacy = GameValues.goldenAge.GA_SCIENCE_LEGACY[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/*     */     
/* 918 */     civilizationBonuses.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_SCIENCE_DURATION_DAYS[(Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience()];
/*     */     
/* 920 */     Game.getCiv(paramInt).addCivilizationBonus_Temporary(civilizationBonuses);
/*     */     
/* 922 */     (Game.getCiv(paramInt)).goldenAge.setGoldenAgeScience((Game.getCiv(paramInt)).goldenAge.getGoldenAgeScience() + 1);
/*     */     
/* 924 */     if (paramInt == Game.player.iCivID) {
/* 925 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeScience(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 927 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_SCIENCE);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread_Turns.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */