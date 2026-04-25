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
/*     */   
/*  33 */   public ConcurrentLinkedDeque<Integer> civsUpdateMaxManpower = new ConcurrentLinkedDeque<>();
/*  34 */   public ConcurrentLinkedDeque<Integer> provincesWonderConstruction = new ConcurrentLinkedDeque<>();
/*  35 */   public ConcurrentLinkedDeque<Integer> provincesCoreCreation = new ConcurrentLinkedDeque<>();
/*  36 */   public ConcurrentLinkedDeque<Integer> provincesConvertReligion = new ConcurrentLinkedDeque<>();
/*  37 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseManpower = new ConcurrentLinkedDeque<>();
/*  38 */   public ConcurrentLinkedDeque<Integer> provincesDevelopInfrastructure = new ConcurrentLinkedDeque<>();
/*  39 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseGrowthRate = new ConcurrentLinkedDeque<>();
/*  40 */   public ConcurrentLinkedDeque<Integer> provincesIncreaseTaxEfficiency = new ConcurrentLinkedDeque<>();
/*  41 */   public ConcurrentLinkedDeque<Integer> provincesInvest = new ConcurrentLinkedDeque<>();
/*  42 */   public ConcurrentLinkedDeque<Integer> provincesBuildingsUnderConstruction = new ConcurrentLinkedDeque<>();
/*  43 */   public ConcurrentLinkedDeque<Integer> civsNukes = new ConcurrentLinkedDeque<>();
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
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*  67 */     while (this.running) {
/*     */       try {
/*     */         try {
/*  70 */           this.timeSleep = System.currentTimeMillis();
/*     */           
/*  72 */           if ((Game.menuManager.getInGame() || Game.menuManager.getInGameLegacies()) && 
/*  73 */             Game_Calendar.TURN_ID != this.iLastUpdateTurnID) {
/*  74 */             int turns = Math.max(1, Game_Calendar.TURN_ID - this.iLastUpdateTurnID);
/*  75 */             this.THREAD_TURN_ID++;
/*     */             
/*  77 */             updateBuildingsUnderConstruction(turns);
/*     */             
/*  79 */             updateProvinceConvertReligion(turns);
/*  80 */             updateProvinceCoreCreation(turns);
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
/* 124 */             updateCivsNukes(turns);
/*     */             
/* 126 */             this.iLastUpdateTurnID = Game_Calendar.TURN_ID;
/*     */           }
/*     */         
/*     */         }
/* 130 */         catch (Exception ex) {
/* 131 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */         
/*     */         try {
/* 135 */           Thread.sleep(Math.max(1L, 15L - (System.currentTimeMillis() - this.timeSleep)));
/* 136 */         } catch (InterruptedException interruptedException) {}
/*     */       
/*     */       }
/* 139 */       catch (Exception ex) {
/* 140 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceBuildingsUnderConstruction(int iProvinceID) {
/*     */     try {
/* 149 */       if (this.provincesBuildingsUnderConstruction.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 153 */       this.provincesBuildingsUnderConstruction.add(Integer.valueOf(iProvinceID));
/* 154 */     } catch (Exception ex) {
/* 155 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceBuildingsUnderConstruction(int iProvinceID) {
/*     */     try {
/* 161 */       this.provincesBuildingsUnderConstruction.remove(Integer.valueOf(iProvinceID));
/* 162 */     } catch (Exception ex) {
/* 163 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateBuildingsUnderConstruction(int turns) {
/*     */     try {
/* 169 */       for (Integer provinceID : this.provincesBuildingsUnderConstruction) {
/*     */         try {
/* 171 */           if ((Game.getProvince(provinceID.intValue())).iBuildingsConstructionSize > 0) {
/* 172 */             Game.getProvince(provinceID.intValue()).updateBuildingsUnderConstrucion(turns);
/*     */             continue;
/*     */           } 
/* 175 */           this.provincesBuildingsUnderConstruction.remove(provinceID);
/*     */         }
/* 177 */         catch (Exception ex) {
/* 178 */           CFG.exceptionStack(ex);
/* 179 */           this.provincesBuildingsUnderConstruction.remove(provinceID);
/*     */         } 
/*     */       } 
/* 182 */     } catch (Exception ex) {
/* 183 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceInvest(int iProvinceID) {
/*     */     try {
/* 191 */       if (this.provincesInvest.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 195 */       this.provincesInvest.add(Integer.valueOf(iProvinceID));
/* 196 */     } catch (Exception ex) {
/* 197 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceInvest(int iProvinceID) {
/*     */     try {
/* 203 */       this.provincesInvest.remove(Integer.valueOf(iProvinceID));
/* 204 */     } catch (Exception ex) {
/* 205 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceInvestEconomy() {
/*     */     try {
/* 211 */       for (Integer provinceID : this.provincesInvest) {
/* 212 */         Game.getProvince(provinceID.intValue()).updateInvestEconomy();
/*     */       }
/* 214 */     } catch (Exception ex) {
/* 215 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseTaxEfficiency(int iProvinceID) {
/*     */     try {
/* 223 */       if (this.provincesIncreaseTaxEfficiency.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 227 */       this.provincesIncreaseTaxEfficiency.add(Integer.valueOf(iProvinceID));
/* 228 */     } catch (Exception ex) {
/* 229 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseTaxEfficiency(int iProvinceID) {
/*     */     try {
/* 235 */       this.provincesIncreaseTaxEfficiency.remove(Integer.valueOf(iProvinceID));
/* 236 */     } catch (Exception ex) {
/* 237 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseTaxEfficiency() {
/*     */     try {
/* 243 */       for (Integer provinceID : this.provincesIncreaseTaxEfficiency) {
/* 244 */         Game.getProvince(provinceID.intValue()).updateIncreaseTaxEfficiency();
/*     */       }
/* 246 */     } catch (Exception ex) {
/* 247 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseGrowthRate(int iProvinceID) {
/*     */     try {
/* 255 */       if (this.provincesIncreaseGrowthRate.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 259 */       this.provincesIncreaseGrowthRate.add(Integer.valueOf(iProvinceID));
/* 260 */     } catch (Exception ex) {
/* 261 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseGrowthRate(int iProvinceID) {
/*     */     try {
/* 267 */       this.provincesIncreaseGrowthRate.remove(Integer.valueOf(iProvinceID));
/* 268 */     } catch (Exception ex) {
/* 269 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseGrowthRate() {
/*     */     try {
/* 275 */       for (Integer provinceID : this.provincesIncreaseGrowthRate) {
/* 276 */         Game.getProvince(provinceID.intValue()).updateIncreaseGrowthRate();
/*     */       }
/* 278 */     } catch (Exception ex) {
/* 279 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceDevelopInfrastructure(int iProvinceID) {
/*     */     try {
/* 287 */       if (this.provincesDevelopInfrastructure.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 291 */       this.provincesDevelopInfrastructure.add(Integer.valueOf(iProvinceID));
/* 292 */     } catch (Exception ex) {
/* 293 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceDevelopInfrastructure(int iProvinceID) {
/*     */     try {
/* 299 */       this.provincesDevelopInfrastructure.remove(Integer.valueOf(iProvinceID));
/* 300 */     } catch (Exception ex) {
/* 301 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceDevelopInfrastructure() {
/*     */     try {
/* 307 */       Iterator<Integer> it = this.provincesDevelopInfrastructure.iterator();
/* 308 */       while (it.hasNext()) {
/* 309 */         Game.getProvince(((Integer)it.next()).intValue()).updateDevelopInfrastructure();
/*     */       }
/* 311 */     } catch (Exception ex) {
/* 312 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceIncreaseManpower(int iProvinceID) {
/*     */     try {
/* 320 */       if (this.provincesIncreaseManpower.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 324 */       this.provincesIncreaseManpower.add(Integer.valueOf(iProvinceID));
/* 325 */     } catch (Exception ex) {
/* 326 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceIncreaseManpower(int iProvinceID) {
/*     */     try {
/* 332 */       this.provincesIncreaseManpower.remove(Integer.valueOf(iProvinceID));
/* 333 */     } catch (Exception ex) {
/* 334 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceIncreaseManpower() {
/*     */     try {
/* 340 */       Iterator<Integer> it = this.provincesIncreaseManpower.iterator();
/* 341 */       while (it.hasNext()) {
/* 342 */         Game.getProvince(((Integer)it.next()).intValue()).updateIncreaseManpower();
/*     */       }
/* 344 */     } catch (Exception ex) {
/* 345 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceConvertReligion(int iProvinceID) {
/*     */     try {
/* 353 */       if (this.provincesConvertReligion.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 357 */       this.provincesConvertReligion.add(Integer.valueOf(iProvinceID));
/* 358 */     } catch (Exception ex) {
/* 359 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceConvertReligion(int iProvinceID) {
/*     */     try {
/* 365 */       this.provincesConvertReligion.remove(Integer.valueOf(iProvinceID));
/* 366 */     } catch (Exception ex) {
/* 367 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceConvertReligion(int turns) {
/*     */     try {
/* 373 */       Iterator<Integer> it = this.provincesConvertReligion.iterator();
/* 374 */       while (it.hasNext()) {
/* 375 */         Game.getProvince(((Integer)it.next()).intValue()).updateReligionConversion(turns);
/*     */       }
/* 377 */     } catch (Exception ex) {
/* 378 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceCoreCreation(int iProvinceID) {
/*     */     try {
/* 386 */       if (this.provincesCoreCreation.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 390 */       this.provincesCoreCreation.add(Integer.valueOf(iProvinceID));
/* 391 */     } catch (Exception ex) {
/* 392 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceCoreCreation(int iProvinceID) {
/*     */     try {
/* 398 */       this.provincesCoreCreation.remove(Integer.valueOf(iProvinceID));
/* 399 */     } catch (Exception ex) {
/* 400 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceCoreCreation(int turns) {
/*     */     try {
/* 406 */       Iterator<Integer> it = this.provincesCoreCreation.iterator();
/* 407 */       while (it.hasNext()) {
/* 408 */         Game.getProvince(((Integer)it.next()).intValue()).updateCoreCreation(turns);
/*     */       }
/* 410 */     } catch (Exception ex) {
/* 411 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvinceWonderConstruction(int iProvinceID) {
/*     */     try {
/* 419 */       if (this.provincesWonderConstruction.contains(Integer.valueOf(iProvinceID))) {
/*     */         return;
/*     */       }
/*     */       
/* 423 */       this.provincesWonderConstruction.add(Integer.valueOf(iProvinceID));
/* 424 */     } catch (Exception ex) {
/* 425 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvinceWonderConstruction(int iProvinceID) {
/*     */     try {
/* 431 */       this.provincesWonderConstruction.remove(Integer.valueOf(iProvinceID));
/* 432 */     } catch (Exception ex) {
/* 433 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateProvinceWonderConstruction() {
/*     */     try {
/* 439 */       Iterator<Integer> it = this.provincesWonderConstruction.iterator();
/* 440 */       while (it.hasNext()) {
/* 441 */         Game.getProvince(((Integer)it.next()).intValue()).updateWonderConstruction();
/*     */       }
/* 443 */     } catch (Exception ex) {
/* 444 */       CFG.exceptionStack(ex);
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
/* 457 */         } catch (Exception ex) {
/* 458 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 461 */     } catch (Exception ex) {
/* 462 */       CFG.exceptionStack(ex);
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
/* 473 */         } catch (Exception ex) {
/* 474 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 477 */     } catch (Exception ex) {
/* 478 */       CFG.exceptionStack(ex);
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
/* 489 */         } catch (Exception ex) {
/* 490 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 493 */     } catch (Exception ex) {
/* 494 */       CFG.exceptionStack(ex);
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
/* 506 */         } catch (Exception ex) {
/* 507 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 510 */     } catch (Exception ex) {
/* 511 */       CFG.exceptionStack(ex);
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
/* 524 */         } catch (Exception ex) {
/* 525 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 528 */     } catch (Exception ex) {
/* 529 */       CFG.exceptionStack(ex);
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
/* 541 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + (Game.getProvince(i).getArmy(j)).armyGeneral.n, Images.general, this.THREAD_TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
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
/* 552 */         } catch (Exception ex) {
/* 553 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 556 */     } catch (Exception ex) {
/* 557 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void generalDied_Multi(int provinceID, String armyKey, int civID) {
/*     */     try {
/* 563 */       ArmyDivision armyDivision = Game.getProvince(provinceID).getArmyKey(armyKey);
/*     */       
/* 565 */       if (armyDivision == null) {
/* 566 */         Game.ArmyPos armyPos = Game.findArmy(civID, armyKey);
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
/* 578 */           Game.player.addNotification(new Notification(Notification.Notification_Type.GENERAL_DIED, Game.lang.get("GeneralDied") + ": " + armyDivision.armyGeneral.n, Images.general, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */         }
/*     */ 
/*     */         
/* 582 */         armyDivision.setArmyGeneral(null);
/*     */       } 
/* 584 */     } catch (Exception ex) {
/* 585 */       CFG.exceptionStack(ex);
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
/* 599 */         } catch (Exception ex) {
/* 600 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 603 */     } catch (Exception ex) {
/* 604 */       CFG.exceptionStack(ex);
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
/* 618 */     } catch (Exception ex) {
/* 619 */       CFG.exceptionStack(ex);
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
/* 632 */     } catch (Exception ex) {
/* 633 */       CFG.exceptionStack(ex);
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
/* 646 */     } catch (Exception ex) {
/* 647 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCivsNukes(int iCivID) {
/*     */     try {
/* 655 */       if (this.civsNukes.contains(Integer.valueOf(iCivID))) {
/*     */         return;
/*     */       }
/*     */       
/* 659 */       this.civsNukes.add(Integer.valueOf(iCivID));
/* 660 */     } catch (Exception ex) {
/* 661 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeCivsNukes(int iCivID) {
/*     */     try {
/* 667 */       this.civsNukes.remove(Integer.valueOf(iCivID));
/* 668 */     } catch (Exception ex) {
/* 669 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateCivsNukes(int turns) {
/*     */     try {
/* 675 */       Iterator<Integer> it = this.civsNukes.iterator();
/* 676 */       while (it.hasNext()) {
/* 677 */         Game.getCiv(((Integer)it.next()).intValue()).updateNukeProduction(turns);
/*     */       }
/* 679 */     } catch (Exception ex) {
/* 680 */       CFG.exceptionStack(ex);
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
/* 695 */     } catch (Exception ex) {
/* 696 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDiplomacy(int civID) {
/* 701 */     (Game.getCiv(civID)).diplomacy.updateTruces(civID);
/* 702 */     (Game.getCiv(civID)).diplomacy.updateDefensivePact(civID);
/* 703 */     (Game.getCiv(civID)).diplomacy.updateNonAggressionPact(civID);
/* 704 */     (Game.getCiv(civID)).diplomacy.updateGuarantee(civID);
/* 705 */     (Game.getCiv(civID)).diplomacy.updateAlliance(civID);
/* 706 */     (Game.getCiv(civID)).diplomacy.updateMilitaryAccess(civID);
/* 707 */     (Game.getCiv(civID)).diplomacy.updateRivals(civID);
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
/* 718 */     } catch (Exception ex) {
/* 719 */       CFG.exceptionStack(ex);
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
/* 732 */     } catch (Exception ex) {
/* 733 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addCivUpdateMaxManpower(int iCivID) {
/*     */     try {
/* 741 */       if (this.civsUpdateMaxManpower.contains(Integer.valueOf(iCivID))) {
/*     */         return;
/*     */       }
/*     */       
/* 745 */       this.civsUpdateMaxManpower.add(Integer.valueOf(iCivID));
/* 746 */     } catch (Exception ex) {
/* 747 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMaxManpower() {
/*     */     try {
/* 753 */       for (int i = this.civsUpdateMaxManpower.size() - 1; i >= 0; i--) {
/* 754 */         int nCivID = ((Integer)this.civsUpdateMaxManpower.remove()).intValue();
/*     */         
/* 756 */         Game.getCiv(nCivID).updateManpowerPerMonth();
/*     */       } 
/* 758 */     } catch (Exception ex) {
/* 759 */       CFG.exceptionStack(ex);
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
/* 772 */         } catch (Exception ex) {
/* 773 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/* 776 */     } catch (Exception ex) {
/* 777 */       CFG.exceptionStack(ex);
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
/* 793 */     } catch (Exception ex) {
/* 794 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Prosperity(int i) {
/*     */     try {
/* 802 */       if ((Game.getCiv(i)).goldenAge.getGoldenAgeProsperity() < GameValues.iGoldenAge_ProsperitySize && 
/* 803 */         (Game.getCiv(i)).eventsData.getInvestedInEconomy() / 100.0F >= GameValues.goldenAge.GA_PROSPERITY_INVESTED_IN_ECONOMY[(Game.getCiv(i)).goldenAge.getGoldenAgeProsperity()] && 
/* 804 */         (Game.getCiv(i)).eventsData2.getEconomyBuildingsConstructed() >= GameValues.goldenAge.GA_PROSPERITY_ECONOMY_BUILDINGS[(Game.getCiv(i)).goldenAge.getGoldenAgeProsperity()]) {
/* 805 */         unlockGoldenAge_Prosperity(i);
/*     */       
/*     */       }
/*     */     }
/* 809 */     catch (Exception ex) {
/* 810 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Prosperity(int i) {
/* 815 */     CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */     
/* 817 */     nCivBonus.MonthlyIncome = GameValues.goldenAge.GA_PROSPERITY_MONTHLY_INCOME[(Game.getCiv(i)).goldenAge.getGoldenAgeProsperity()];
/* 818 */     nCivBonus.IncomeProduction = GameValues.goldenAge.GA_PROSPERITY_INCOME_PRODUCTION[(Game.getCiv(i)).goldenAge.getGoldenAgeProsperity()];
/*     */     
/* 820 */     nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_PROSPERITY_DURATION_DAYS[(Game.getCiv(i)).goldenAge.getGoldenAgeProsperity()];
/*     */     
/* 822 */     Game.getCiv(i).addCivilizationBonus_Temporary(nCivBonus);
/*     */     
/* 824 */     (Game.getCiv(i)).goldenAge.setGoldenAgeProsperity((Game.getCiv(i)).goldenAge.getGoldenAgeProsperity() + 1);
/*     */     
/* 826 */     if (i == Game.player.iCivID) {
/* 827 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeProsperity(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 829 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_PROSPERITY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Military(int i) {
/*     */     try {
/* 837 */       if ((Game.getCiv(i)).goldenAge.getGoldenAgeMilitary() < GameValues.iGoldenAge_MilitarySize && 
/* 838 */         (Game.getCiv(i)).eventsData.getIncreasedManpower() / 100.0F >= GameValues.goldenAge.GA_MILITARY_INCREASED_MANPOWER[(Game.getCiv(i)).goldenAge.getGoldenAgeMilitary()] && 
/* 839 */         (Game.getCiv(i)).eventsData2.getMilitaryBuildingsConstructed() >= GameValues.goldenAge.GA_MILITARY_MILITARY_BUILDINGS[(Game.getCiv(i)).goldenAge.getGoldenAgeMilitary()]) {
/* 840 */         unlockGoldenAge_Military(i);
/*     */       
/*     */       }
/*     */     }
/* 844 */     catch (Exception ex) {
/* 845 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Military(int i) {
/* 850 */     CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */     
/* 852 */     nCivBonus.UnitsAttack = GameValues.goldenAge.GA_MILITARY_UNITS_ATTACK[(Game.getCiv(i)).goldenAge.getGoldenAgeMilitary()];
/* 853 */     nCivBonus.UnitsDefense = GameValues.goldenAge.GA_MILITARY_UNITS_DEFENSE[(Game.getCiv(i)).goldenAge.getGoldenAgeMilitary()];
/* 854 */     nCivBonus.MaxManpower_Percentage = GameValues.goldenAge.GA_MILITARY_MAX_MANPOWER_PERC[(Game.getCiv(i)).goldenAge.getGoldenAgeMilitary()];
/*     */     
/* 856 */     nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_MILITARY_DURATION_DAYS[(Game.getCiv(i)).goldenAge.getGoldenAgeMilitary()];
/*     */     
/* 858 */     Game.getCiv(i).addCivilizationBonus_Temporary(nCivBonus);
/*     */     
/* 860 */     (Game.getCiv(i)).goldenAge.setGoldenAgeMilitary((Game.getCiv(i)).goldenAge.getGoldenAgeMilitary() + 1);
/*     */     
/* 862 */     if (i == Game.player.iCivID) {
/* 863 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeMilitary(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 865 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_MILITARY);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateGoldenAge_Science(int i) {
/*     */     try {
/* 873 */       if ((Game.getCiv(i)).goldenAge.getGoldenAgeScience() < GameValues.iGoldenAge_ScienceSize && 
/* 874 */         (Game.getCiv(i)).eventsData.getDevelopedInfrastructure() >= GameValues.goldenAge.GA_SCIENCE_DEVELOPED_INFRASTRUCTURE[(Game.getCiv(i)).goldenAge.getGoldenAgeScience()] && 
/* 875 */         (Game.getCiv(i)).eventsData2.getAdministrativeBuildingsConstructed() >= GameValues.goldenAge.GA_SCIENCE_ADMINISTRATIVE_BUILDINGS[(Game.getCiv(i)).goldenAge.getGoldenAgeScience()]) {
/* 876 */         unlockGoldenAge_Science(i);
/*     */       
/*     */       }
/*     */     }
/* 880 */     catch (Exception ex) {
/* 881 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void unlockGoldenAge_Science(int i) {
/* 886 */     CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */     
/* 888 */     nCivBonus.ResearchPoints = GameValues.goldenAge.GA_SCIENCE_RESEARCH[(Game.getCiv(i)).goldenAge.getGoldenAgeScience()];
/* 889 */     nCivBonus.MonthlyLegacy = GameValues.goldenAge.GA_SCIENCE_LEGACY[(Game.getCiv(i)).goldenAge.getGoldenAgeScience()];
/*     */     
/* 891 */     nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.goldenAge.GA_SCIENCE_DURATION_DAYS[(Game.getCiv(i)).goldenAge.getGoldenAgeScience()];
/*     */     
/* 893 */     Game.getCiv(i).addCivilizationBonus_Temporary(nCivBonus);
/*     */     
/* 895 */     (Game.getCiv(i)).goldenAge.setGoldenAgeScience((Game.getCiv(i)).goldenAge.getGoldenAgeScience() + 1);
/*     */     
/* 897 */     if (i == Game.player.iCivID) {
/* 898 */       Game.player.addMessage((PMessage)new PMessageGoldenAgeScience(Game.player.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*     */       
/* 900 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.GOLDEN_SCIENCE);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\jakowski\GameThreads\GameThread_Turns.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
