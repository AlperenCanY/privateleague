/*     */ package aoc.kingdoms.lukasz.map.advisors;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorDied;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor.M_AdvisorPromote;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AdvisorManager
/*     */ {
/*     */   public static int getRecruitGoldCost(int iCivID) {
/*  27 */     return (int)(GameValues.advisors.RECRUIT_ADVISOR_GOLD_COST * Math.max(0.0F, 1.0F + (Game.getCiv(iCivID)).civBonuses.AdvisorCost + GameValues.civRank.CIV_RANK_ADVISOR_COST[(Game.getCiv(iCivID)).iCivRankID]));
/*     */   }
/*     */   
/*     */   public static int getRecruitCostLegacy(int iCivID) {
/*  31 */     return (int)(GameValues.advisors.RECRUIT_ADVISOR_LEGACY_COST * Math.max(0.0F, 1.0F + (Game.getCiv(iCivID)).civBonuses.AdvisorCost + GameValues.civRank.CIV_RANK_ADVISOR_COST[(Game.getCiv(iCivID)).iCivRankID]));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  36 */   public List<Integer> advisorsImagesSize = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update_ChanceOfDeathAdvisor_Administrative(int iCivID) {
/*     */     try {
/*  42 */       if ((Game.getCiv(iCivID)).advisorAdministration.sName != null && 
/*  43 */         RulersManager.characterDies(iCivID, (Game.getCiv(iCivID)).advisorAdministration.iYearOfBirth)) {
/*  44 */         advisorDied(iCivID, 0);
/*     */       }
/*     */     }
/*  47 */     catch (Exception ex) {
/*  48 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void update_ChanceOfDeathAdvisor_Economic(int iCivID) {
/*     */     try {
/*  54 */       if ((Game.getCiv(iCivID)).advisorEconomy.sName != null && 
/*  55 */         RulersManager.characterDies(iCivID, (Game.getCiv(iCivID)).advisorEconomy.iYearOfBirth)) {
/*  56 */         advisorDied(iCivID, 1);
/*     */       }
/*     */     }
/*  59 */     catch (Exception ex) {
/*  60 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void update_ChanceOfDeathAdvisor_Innovation(int iCivID) {
/*     */     try {
/*  66 */       if ((Game.getCiv(iCivID)).advisorTechnology.sName != null && 
/*  67 */         RulersManager.characterDies(iCivID, (Game.getCiv(iCivID)).advisorTechnology.iYearOfBirth)) {
/*  68 */         advisorDied(iCivID, 2);
/*     */       }
/*     */     }
/*  71 */     catch (Exception ex) {
/*  72 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void update_ChanceOfDeathAdvisor_Military(int iCivID) {
/*     */     try {
/*  78 */       if ((Game.getCiv(iCivID)).advisorMilitary.sName != null && 
/*  79 */         RulersManager.characterDies(iCivID, (Game.getCiv(iCivID)).advisorMilitary.iYearOfBirth)) {
/*  80 */         advisorDied(iCivID, 3);
/*     */       }
/*     */     }
/*  83 */     catch (Exception ex) {
/*  84 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void advisorDied(int iCivID, int iAdvisorTypeID) {
/*  91 */     advisorDied(iCivID, iAdvisorTypeID, false);
/*     */   }
/*     */   
/*     */   public final void advisorDied(int iCivID, int iAdvisorTypeID, boolean fromMulti) {
/*  95 */     if (!fromMulti && 
/*  96 */       SteamMultiManager.isHost()) {
/*  97 */       M_AdvisorDied.serializeCommand(iCivID, iAdvisorTypeID);
/*     */     }
/*     */ 
/*     */     
/* 101 */     switch (iAdvisorTypeID) {
/*     */       case 0:
/* 103 */         if ((Game.getCiv(iCivID)).advisorAdministration.sName != null) {
/* 104 */           if (iCivID == Game.player.iCivID) {
/* 105 */             Game.player.addNotification(new Notification(Notification.Notification_Type.ADVISOR_DIED, Game.lang.get("AdvisorDied") + ": " + (Game.getCiv(iCivID)).advisorAdministration.sName, Images.council, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */ 
/*     */             
/* 108 */             Game.addSimpleTask(new Game.SimpleTask("rebuildCourt")
/*     */                 {
/*     */                   public void update() {
/* 111 */                     if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions2.idCourt) {
/* 112 */                       Game.menuManager.rebuildInGame_CourtSavePos();
/* 113 */                       Game.menuManager.setVisibleInGame_Court(true);
/* 114 */                       InGame_Court.lTime = 0L;
/*     */                     } 
/*     */                   }
/*     */                 });
/*     */           } 
/*     */ 
/*     */           
/* 121 */           updateCivBonuses((Game.getCiv(iCivID)).advisorAdministration, iCivID, -1);
/*     */           
/* 123 */           (Game.getCiv(iCivID)).advisorAdministration = new Advisor();
/*     */         } 
/*     */         return;
/*     */       
/*     */       case 1:
/* 128 */         if ((Game.getCiv(iCivID)).advisorEconomy.sName != null) {
/* 129 */           if (iCivID == Game.player.iCivID) {
/* 130 */             Game.player.addNotification(new Notification(Notification.Notification_Type.ADVISOR_DIED, Game.lang.get("AdvisorDied") + ": " + (Game.getCiv(iCivID)).advisorEconomy.sName, Images.council, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */ 
/*     */             
/* 133 */             Game.addSimpleTask(new Game.SimpleTask("rebuildCourt")
/*     */                 {
/*     */                   public void update() {
/* 136 */                     if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions2.idCourt) {
/* 137 */                       Game.menuManager.rebuildInGame_CourtSavePos();
/* 138 */                       Game.menuManager.setVisibleInGame_Court(true);
/* 139 */                       InGame_Court.lTime = 0L;
/*     */                     } 
/*     */                   }
/*     */                 });
/*     */           } 
/*     */           
/* 145 */           updateCivBonuses((Game.getCiv(iCivID)).advisorEconomy, iCivID, -1);
/*     */           
/* 147 */           (Game.getCiv(iCivID)).advisorEconomy = new Advisor();
/*     */         } 
/*     */         return;
/*     */       case 2:
/* 151 */         if ((Game.getCiv(iCivID)).advisorTechnology.sName != null) {
/* 152 */           if (iCivID == Game.player.iCivID) {
/* 153 */             Game.player.addNotification(new Notification(Notification.Notification_Type.ADVISOR_DIED, Game.lang.get("AdvisorDied") + ": " + (Game.getCiv(iCivID)).advisorTechnology.sName, Images.council, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */ 
/*     */             
/* 156 */             Game.addSimpleTask(new Game.SimpleTask("rebuildCourt")
/*     */                 {
/*     */                   public void update() {
/* 159 */                     if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions2.idCourt) {
/* 160 */                       Game.menuManager.rebuildInGame_CourtSavePos();
/* 161 */                       Game.menuManager.setVisibleInGame_Court(true);
/* 162 */                       InGame_Court.lTime = 0L;
/*     */                     } 
/*     */                   }
/*     */                 });
/*     */           } 
/*     */ 
/*     */           
/* 169 */           updateCivBonuses((Game.getCiv(iCivID)).advisorTechnology, iCivID, -1);
/*     */           
/* 171 */           (Game.getCiv(iCivID)).advisorTechnology = new Advisor();
/*     */         } 
/*     */         return;
/*     */       case 3:
/* 175 */         if ((Game.getCiv(iCivID)).advisorMilitary.sName != null) {
/* 176 */           if (iCivID == Game.player.iCivID) {
/* 177 */             Game.player.addNotification(new Notification(Notification.Notification_Type.ADVISOR_DIED, Game.lang.get("AdvisorDied") + ": " + (Game.getCiv(iCivID)).advisorMilitary.sName, Images.council, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, Game.player.iCivID));
/*     */ 
/*     */             
/* 180 */             Game.addSimpleTask(new Game.SimpleTask("rebuildCourt")
/*     */                 {
/*     */                   public void update() {
/* 183 */                     if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions2.idCourt) {
/* 184 */                       Game.menuManager.rebuildInGame_CourtSavePos();
/* 185 */                       Game.menuManager.setVisibleInGame_Court(true);
/* 186 */                       InGame_Court.lTime = 0L;
/*     */                     } 
/*     */                   }
/*     */                 });
/*     */           } 
/*     */           
/* 192 */           updateCivBonuses((Game.getCiv(iCivID)).advisorMilitary, iCivID, -1);
/*     */           
/* 194 */           (Game.getCiv(iCivID)).advisorMilitary = new Advisor();
/*     */         } 
/*     */         return;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadAdvisors() {
/* 206 */     for (int i = 0; i < RulersManager.iGroupsSize; i++) {
/* 207 */       int numOfImages = 0;
/*     */       
/*     */       try {
/* 210 */         FileHandle tempFileT = FileManager.loadFile("game/advisors/advisors/" + CFG.getRescouresPath_Short() + i + "/numImages.txt");
/* 211 */         numOfImages = Integer.parseInt(tempFileT.readString());
/* 212 */       } catch (GdxRuntimeException ex) {
/* 213 */         CFG.exceptionStack((Throwable)ex);
/*     */       } 
/*     */       
/* 216 */       this.advisorsImagesSize.add(Integer.valueOf(numOfImages));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String getAdvisorsImgPath() {
/* 221 */     if (!((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).ENABLE_NON_KINGS_IMG && !((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FORCE_NON_KINGS_IMG) {
/* 222 */       return "advisors/";
/*     */     }
/*     */     
/* 225 */     return "advisors2/";
/*     */   }
/*     */   
/*     */   public static String getAdvisorsImgPath(int iCivID) {
/* 229 */     if (((Game.ideologiesManager.getIdeology(Game.getCiv(iCivID).getIdeologyID())).KingsImages || !((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).ENABLE_NON_KINGS_IMG) && !((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FORCE_NON_KINGS_IMG) {
/* 230 */       return "advisors/";
/*     */     }
/*     */     
/* 233 */     return "advisors2/";
/*     */   }
/*     */   
/*     */   public int getRandomGeneralImage(int iCivID) {
/* 237 */     if (Game.player.iCivID != iCivID) {
/* 238 */       return Game.oR.nextInt(((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue());
/*     */     }
/*     */     
/* 241 */     List<Boolean> isUsed = new ArrayList<>();
/*     */     int i;
/* 243 */     for (i = 0; i < ((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); i++) {
/* 244 */       isUsed.add(Boolean.valueOf(false));
/*     */     }
/*     */     int iSize;
/* 247 */     for (i = 0, iSize = Game.player.civAdvisorsPool_Military.lAdvisors.size(); i < iSize; i++) {
/* 248 */       isUsed.set(((Advisor)Game.player.civAdvisorsPool_Military.lAdvisors.get(i)).imageID, Boolean.valueOf(true));
/*     */     }
/*     */     
/* 251 */     List<Integer> out = new ArrayList<>();
/*     */     
/* 253 */     for (int j = 0, k = ((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); j < k; j++) {
/* 254 */       if (!((Boolean)isUsed.get(j)).booleanValue()) {
/* 255 */         out.add(Integer.valueOf(j));
/*     */       }
/*     */     } 
/*     */     
/* 259 */     if (out.size() == 0) {
/* 260 */       return Game.oR.nextInt(((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue());
/*     */     }
/*     */     
/* 263 */     return ((Integer)out.get(Game.oR.nextInt(out.size()))).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRandomImage(int iCivID, int iAdvisorType) {
/* 268 */     List<Boolean> isUsed = new ArrayList<>();
/*     */     int i;
/* 270 */     for (i = 0; i < ((Integer)this.advisorsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); i++) {
/* 271 */       isUsed.add(Boolean.valueOf(false));
/*     */     }
/*     */     
/* 274 */     if (iCivID == Game.player.iCivID) {
/* 275 */       for (i = 0; i < Game.player.civAdvisorsPool_Administration.lAdvisors.size(); i++) {
/*     */         try {
/* 277 */           isUsed.set(((Advisor)Game.player.civAdvisorsPool_Administration.lAdvisors.get(i)).imageID, Boolean.valueOf(true));
/* 278 */         } catch (Exception ex) {
/* 279 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */       
/* 283 */       for (i = 0; i < Game.player.civAdvisorsPool_Economy.lAdvisors.size(); i++) {
/*     */         try {
/* 285 */           isUsed.set(((Advisor)Game.player.civAdvisorsPool_Economy.lAdvisors.get(i)).imageID, Boolean.valueOf(true));
/* 286 */         } catch (Exception ex) {
/* 287 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */       
/* 291 */       for (i = 0; i < Game.player.civAdvisorsPool_Technology.lAdvisors.size(); i++) {
/*     */         try {
/* 293 */           isUsed.set(((Advisor)Game.player.civAdvisorsPool_Technology.lAdvisors.get(i)).imageID, Boolean.valueOf(true));
/* 294 */         } catch (Exception ex) {
/* 295 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 308 */     if ((Game.getCiv(iCivID)).advisorAdministration.sName != null) {
/*     */       try {
/* 310 */         isUsed.set((Game.getCiv(iCivID)).advisorAdministration.imageID, Boolean.valueOf(true));
/* 311 */       } catch (Exception ex) {
/* 312 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 316 */     if ((Game.getCiv(iCivID)).advisorEconomy.sName != null) {
/*     */       try {
/* 318 */         isUsed.set((Game.getCiv(iCivID)).advisorEconomy.imageID, Boolean.valueOf(true));
/* 319 */       } catch (Exception ex) {
/* 320 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 324 */     if ((Game.getCiv(iCivID)).advisorTechnology.sName != null) {
/*     */       try {
/* 326 */         isUsed.set((Game.getCiv(iCivID)).advisorTechnology.imageID, Boolean.valueOf(true));
/* 327 */       } catch (Exception ex) {
/* 328 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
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
/* 341 */     List<Integer> out = new ArrayList<>();
/*     */     int j, iSize;
/* 343 */     for (j = 0, iSize = ((Integer)this.advisorsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); j < iSize; j++) {
/* 344 */       if (!((Boolean)isUsed.get(j)).booleanValue()) {
/* 345 */         out.add(Integer.valueOf(j));
/*     */       }
/*     */     } 
/*     */     
/* 349 */     if (out.size() == 0) {
/* 350 */       if (iCivID == Game.player.iCivID) {
/* 351 */         for (j = 0; j < ((Integer)this.advisorsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); j++) {
/* 352 */           isUsed.set(j, Boolean.valueOf(false));
/*     */         }
/*     */         
/* 355 */         if (iAdvisorType == 0) {
/* 356 */           for (j = 0, iSize = Game.player.civAdvisorsPool_Administration.lAdvisors.size(); j < iSize; j++) {
/* 357 */             isUsed.set(((Advisor)Game.player.civAdvisorsPool_Administration.lAdvisors.get(j)).imageID, Boolean.valueOf(true));
/*     */           }
/*     */         }
/* 360 */         else if (iAdvisorType == 1) {
/* 361 */           for (j = 0, iSize = Game.player.civAdvisorsPool_Economy.lAdvisors.size(); j < iSize; j++) {
/* 362 */             isUsed.set(((Advisor)Game.player.civAdvisorsPool_Economy.lAdvisors.get(j)).imageID, Boolean.valueOf(true));
/*     */           }
/*     */         }
/* 365 */         else if (iAdvisorType == 2) {
/* 366 */           for (j = 0, iSize = Game.player.civAdvisorsPool_Technology.lAdvisors.size(); j < iSize; j++) {
/* 367 */             isUsed.set(((Advisor)Game.player.civAdvisorsPool_Technology.lAdvisors.get(j)).imageID, Boolean.valueOf(true));
/*     */           }
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 376 */         for (j = 0, iSize = ((Integer)this.advisorsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); j < iSize; j++) {
/* 377 */           if (!((Boolean)isUsed.get(j)).booleanValue()) {
/* 378 */             out.add(Integer.valueOf(j));
/*     */           }
/*     */         } 
/*     */         
/* 382 */         if (out.size() == 0) {
/* 383 */           return Game.oR.nextInt(((Integer)this.advisorsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue());
/*     */         }
/*     */         
/* 386 */         return ((Integer)out.get(Game.oR.nextInt(out.size()))).intValue();
/*     */       } 
/*     */       
/* 389 */       return Game.oR.nextInt(((Integer)this.advisorsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue());
/*     */     } 
/*     */ 
/*     */     
/* 393 */     return ((Integer)out.get(Game.oR.nextInt(out.size()))).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getAdvisorGroupName(int iAdvisorTypeID) {
/* 398 */     switch (iAdvisorTypeID) {
/*     */       case 0:
/* 400 */         return Game.lang.get(GameValues.court.ADVISOR_NAME_ADMINISTRATIVE);
/*     */       case 1:
/* 402 */         return Game.lang.get(GameValues.court.ADVISOR_NAME_ECONOMIC);
/*     */       case 2:
/* 404 */         return Game.lang.get(GameValues.court.ADVISOR_NAME_INNOVATION);
/*     */       case 3:
/* 406 */         return Game.lang.get(GameValues.court.ADVISOR_NAME_MILITARY);
/*     */     } 
/* 408 */     return Game.lang.get(GameValues.court.ADVISOR_NAME_DIPLOMATIC);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Advisor getAdvisor(int iAdvisorTypeID) {
/* 413 */     return getAdvisor(Game.player.iCivID, iAdvisorTypeID);
/*     */   }
/*     */   
/*     */   public static Advisor getAdvisor(int iCivID, int iAdvisorTypeID) {
/* 417 */     switch (iAdvisorTypeID) {
/*     */       case 0:
/* 419 */         return (Game.getCiv(iCivID)).advisorAdministration;
/*     */       case 1:
/* 421 */         return (Game.getCiv(iCivID)).advisorEconomy;
/*     */       case 2:
/* 423 */         return (Game.getCiv(iCivID)).advisorTechnology;
/*     */     } 
/* 425 */     return (Game.getCiv(iCivID)).advisorMilitary;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean advisorIsRecruited(int iCivID, int iAdvisorTypeID) {
/* 432 */     switch (iAdvisorTypeID) {
/*     */       case 0:
/* 434 */         return ((Game.getCiv(iCivID)).advisorAdministration.sName != null);
/*     */       case 1:
/* 436 */         return ((Game.getCiv(iCivID)).advisorEconomy.sName != null);
/*     */       case 2:
/* 438 */         return ((Game.getCiv(iCivID)).advisorTechnology.sName != null);
/*     */     } 
/* 440 */     return ((Game.getCiv(iCivID)).advisorMilitary.sName != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateCivBonuses(Advisor nAdvisor, int iCivID, int mod) {
/* 449 */     (Game.getCiv(iCivID)).civBonuses.TaxEfficiency += nAdvisor.TaxEfficiency * mod;
/* 450 */     (Game.getCiv(iCivID)).civBonuses.ProvinceMaintenance += nAdvisor.ProvinceMaintenance * mod;
/*     */     
/* 452 */     if (nAdvisor.GrowthRate != 0.0F) {
/* 453 */       (Game.getCiv(iCivID)).civBonuses.GrowthRate += nAdvisor.GrowthRate * mod;
/*     */       
/* 455 */       Game.getCiv(iCivID).updateResearchPerMonth();
/* 456 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/*     */     
/* 459 */     (Game.getCiv(iCivID)).civBonuses.ProductionEfficiency += nAdvisor.ProductionEfficiency * mod;
/* 460 */     (Game.getCiv(iCivID)).civBonuses.IncomeProduction += nAdvisor.IncomeProduction * mod;
/*     */     
/* 462 */     if (nAdvisor.MonthlyLegacy != 0.0F) {
/* 463 */       Game.gameThread.addCivUpdateLegacyPerMonth(iCivID);
/*     */     }
/* 465 */     (Game.getCiv(iCivID)).civBonuses.MonthlyLegacy += nAdvisor.MonthlyLegacy * mod;
/*     */     
/* 467 */     if (nAdvisor.MaxManpower != 0.0F) {
/* 468 */       Game.gameThreadTurns.addCivUpdateMaxManpower(iCivID);
/*     */     }
/* 470 */     (Game.getCiv(iCivID)).civBonuses.MaxManpower += nAdvisor.MaxManpower * mod;
/*     */     
/* 472 */     if (nAdvisor.ArmyMaintenance != 0.0F) {
/* 473 */       (Game.getCiv(iCivID)).civBonuses.ArmyMaintenance += nAdvisor.ArmyMaintenance * mod;
/*     */       
/* 475 */       Game.gameThread.addCivUpdateArmyMaintenance(iCivID);
/*     */     } 
/*     */     
/* 478 */     (Game.getCiv(iCivID)).civBonuses.RecruitmentTime += nAdvisor.RecruitmentTime * mod;
/*     */     
/* 480 */     (Game.getCiv(iCivID)).civBonuses.RecruitArmyCost += nAdvisor.RecruitArmyCost * mod;
/*     */     
/* 482 */     if (nAdvisor.Research != 0.0F) {
/* 483 */       Game.gameThread.addCivUpdateResearchPerMonth(iCivID);
/* 484 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(iCivID);
/*     */     } 
/* 486 */     (Game.getCiv(iCivID)).civBonuses.ResearchPoints += nAdvisor.Research * mod;
/*     */     
/* 488 */     (Game.getCiv(iCivID)).civBonuses.ConstructionCost += nAdvisor.ConstructionCost * mod;
/* 489 */     (Game.getCiv(iCivID)).civBonuses.AdministrationBuildingsCost += nAdvisor.AdministrationBuildingsCost * mod;
/* 490 */     (Game.getCiv(iCivID)).civBonuses.EconomyBuildingsCost += nAdvisor.EconomyBuildingsCost * mod;
/* 491 */     (Game.getCiv(iCivID)).civBonuses.MilitaryBuildingsCost += nAdvisor.MilitaryBuildingsCost * mod;
/*     */     
/* 493 */     (Game.getCiv(iCivID)).civBonuses.ConstructionTime += nAdvisor.ConstructionTime * mod;
/*     */     
/* 495 */     (Game.getCiv(iCivID)).civBonuses.InvestInEconomyCost += nAdvisor.InvestInEconomyCost * mod;
/* 496 */     (Game.getCiv(iCivID)).civBonuses.IncreaseManpowerCost += nAdvisor.IncreaseManpowerCost * mod;
/* 497 */     (Game.getCiv(iCivID)).civBonuses.IncreaseTaxEfficiencyCost += nAdvisor.IncreaseTaxEfficiencyCost * mod;
/* 498 */     (Game.getCiv(iCivID)).civBonuses.IncreaseGrowthRateCost += nAdvisor.IncreaseGrowthRateCost * mod;
/* 499 */     (Game.getCiv(iCivID)).civBonuses.DevelopInfrastructureCost += nAdvisor.DevelopInfrastructureCost * mod;
/*     */     
/* 501 */     (Game.getCiv(iCivID)).civBonuses.GeneralAttack = (int)((Game.getCiv(iCivID)).civBonuses.GeneralAttack + nAdvisor.GeneralAttack * mod);
/* 502 */     (Game.getCiv(iCivID)).civBonuses.GeneralDefense = (int)((Game.getCiv(iCivID)).civBonuses.GeneralDefense + nAdvisor.GeneralDefense * mod);
/*     */     
/* 504 */     (Game.getCiv(iCivID)).civBonuses.UnitsAttack = (int)((Game.getCiv(iCivID)).civBonuses.UnitsAttack + nAdvisor.UnitsAttack * mod);
/* 505 */     (Game.getCiv(iCivID)).civBonuses.UnitsDefense = (int)((Game.getCiv(iCivID)).civBonuses.UnitsDefense + nAdvisor.UnitsDefense * mod);
/*     */     
/* 507 */     if (nAdvisor.RegimentsLimit != 0) {
/* 508 */       (Game.getCiv(iCivID)).civBonuses.RegimentsLimit += nAdvisor.RegimentsLimit * mod;
/* 509 */       Game.getCiv(iCivID).updateRegimentsLimit();
/*     */     } 
/*     */     
/* 512 */     (Game.getCiv(iCivID)).civBonuses.MaxMorale += nAdvisor.MaxMorale * mod;
/* 513 */     (Game.getCiv(iCivID)).civBonuses.ArmyMovementSpeed += nAdvisor.ArmyMovementSpeed * mod;
/*     */     
/* 515 */     (Game.getCiv(iCivID)).civBonuses.SiegeEffectiveness += nAdvisor.SiegeEffectiveness * mod;
/*     */ 
/*     */     
/* 518 */     (Game.getCiv(iCivID)).civBonuses.ImproveRelationsModifier += nAdvisor.ImproveRelationsModifier * mod;
/* 519 */     (Game.getCiv(iCivID)).civBonuses.LoanInterest += nAdvisor.LoanInterest * mod;
/*     */     
/* 521 */     (Game.getCiv(iCivID)).civBonuses.CoreCost += nAdvisor.CoreCost * mod;
/* 522 */     (Game.getCiv(iCivID)).civBonuses.ReligionCost += nAdvisor.ReligionCost * mod;
/*     */ 
/*     */     
/* 525 */     Game.getCiv(iCivID).updateProvincesIncomeAndExpenses();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int getAdvisorMaxLevel(int iCivID) {
/* 531 */     return GameValues.advisors.ADVISOR_MAX_LVL + (Game.getCiv(iCivID)).civBonuses.AdvisorMaxLevel;
/*     */   }
/*     */   
/*     */   public static final int getAdvisorPromoteCost(int iCivID, int iLevel) {
/* 535 */     return (int)(GameValues.advisors.ADVISOR_PROMOTE_COST_PER_LEVEL * iLevel);
/*     */   }
/*     */   
/*     */   public static final int getAdvisorPromoteCostLegacy(int iCivID, int iLevel) {
/* 539 */     return (int)(GameValues.advisors.ADVISOR_PROMOTE_COST_LEGACY_PER_LEVEL * iLevel);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean promoteAdvisor(int iCivID, int iAdvisorTypeID, boolean free) {
/* 545 */     return promoteAdvisor(iCivID, iAdvisorTypeID, free, false);
/*     */   }
/*     */   
/*     */   public static final boolean promoteAdvisor(int iCivID, int iAdvisorTypeID, boolean free, boolean fromMulti) {
/*     */     try {
/* 550 */       if (getAdvisor(iCivID, iAdvisorTypeID) != null && (
/* 551 */         (getAdvisor(iCivID, iAdvisorTypeID)).iLevel < getAdvisorMaxLevel(iCivID) || free) && advisorIsRecruited(iCivID, iAdvisorTypeID)) {
/* 552 */         if (!free) {
/* 553 */           if (!fromMulti) {
/* 554 */             if ((Game.getCiv(iCivID)).fGold < getAdvisorPromoteCost(iCivID, (getAdvisor(iCivID, iAdvisorTypeID)).iLevel)) {
/* 555 */               return false;
/*     */             }
/*     */             
/* 558 */             if ((Game.getCiv(iCivID)).fLegacy < getAdvisorPromoteCostLegacy(iCivID, (getAdvisor(iCivID, iAdvisorTypeID)).iLevel)) {
/* 559 */               return false;
/*     */             }
/*     */           } 
/*     */ 
/*     */           
/* 564 */           (Game.getCiv(iCivID)).fGold -= getAdvisorPromoteCost(iCivID, (getAdvisor(iCivID, iAdvisorTypeID)).iLevel);
/* 565 */           (Game.getCiv(iCivID)).fLegacy -= getAdvisorPromoteCostLegacy(iCivID, (getAdvisor(iCivID, iAdvisorTypeID)).iLevel);
/*     */         } 
/*     */         
/* 568 */         if (!fromMulti) {
/* 569 */           if (SteamMultiManager.isHost()) {
/* 570 */             M_AdvisorPromote.serializeCommand(iCivID, iAdvisorTypeID, free);
/*     */           } else {
/*     */             
/* 573 */             M_AdvisorPromote.requestCommand(iCivID, iAdvisorTypeID, free);
/* 574 */             return true;
/*     */           } 
/*     */         }
/*     */         
/* 578 */         updateCivBonuses(getAdvisor(iCivID, iAdvisorTypeID), iCivID, -1);
/*     */         
/* 580 */         (getAdvisor(iCivID, iAdvisorTypeID)).iLevel++;
/*     */         
/*     */         try {
/* 583 */           float mod = 1.0F + GameValues.advisors.ADVISOR_BONUSES_UPGRADE_PER_LEVEL;
/*     */           
/* 585 */           (getAdvisor(iCivID, iAdvisorTypeID)).TaxEfficiency *= mod;
/* 586 */           (getAdvisor(iCivID, iAdvisorTypeID)).ProvinceMaintenance *= mod;
/* 587 */           (getAdvisor(iCivID, iAdvisorTypeID)).GrowthRate *= mod;
/*     */           
/* 589 */           (getAdvisor(iCivID, iAdvisorTypeID)).ProductionEfficiency *= mod;
/* 590 */           (getAdvisor(iCivID, iAdvisorTypeID)).IncomeProduction *= mod;
/*     */           
/* 592 */           (getAdvisor(iCivID, iAdvisorTypeID)).MonthlyLegacy *= mod;
/*     */           
/* 594 */           (getAdvisor(iCivID, iAdvisorTypeID)).MaxManpower *= mod;
/*     */           
/* 596 */           (getAdvisor(iCivID, iAdvisorTypeID)).ArmyMaintenance *= mod;
/* 597 */           (getAdvisor(iCivID, iAdvisorTypeID)).RecruitmentTime *= mod;
/*     */           
/* 599 */           (getAdvisor(iCivID, iAdvisorTypeID)).RecruitArmyCost *= mod;
/*     */           
/* 601 */           (getAdvisor(iCivID, iAdvisorTypeID)).Research *= mod;
/*     */           
/* 603 */           (getAdvisor(iCivID, iAdvisorTypeID)).ConstructionCost *= mod;
/* 604 */           (getAdvisor(iCivID, iAdvisorTypeID)).AdministrationBuildingsCost *= mod;
/* 605 */           (getAdvisor(iCivID, iAdvisorTypeID)).EconomyBuildingsCost *= mod;
/* 606 */           (getAdvisor(iCivID, iAdvisorTypeID)).MilitaryBuildingsCost *= mod;
/*     */           
/* 608 */           (getAdvisor(iCivID, iAdvisorTypeID)).ConstructionTime *= mod;
/*     */           
/* 610 */           (getAdvisor(iCivID, iAdvisorTypeID)).DevelopInfrastructureCost *= mod;
/* 611 */           (getAdvisor(iCivID, iAdvisorTypeID)).IncreaseTaxEfficiencyCost *= mod;
/* 612 */           (getAdvisor(iCivID, iAdvisorTypeID)).IncreaseGrowthRateCost *= mod;
/* 613 */           (getAdvisor(iCivID, iAdvisorTypeID)).InvestInEconomyCost *= mod;
/* 614 */           (getAdvisor(iCivID, iAdvisorTypeID)).IncreaseManpowerCost *= mod;
/*     */           
/* 616 */           if ((getAdvisor(iCivID, iAdvisorTypeID)).GeneralAttack != 0.0F) {
/* 617 */             (getAdvisor(iCivID, iAdvisorTypeID)).GeneralAttack = (int)Math.max(((getAdvisor(iCivID, iAdvisorTypeID)).GeneralAttack + 1.0F), Math.ceil(((getAdvisor(iCivID, iAdvisorTypeID)).GeneralAttack * mod)));
/*     */           }
/* 619 */           if ((getAdvisor(iCivID, iAdvisorTypeID)).GeneralDefense != 0.0F) {
/* 620 */             (getAdvisor(iCivID, iAdvisorTypeID)).GeneralDefense = (int)Math.max(((getAdvisor(iCivID, iAdvisorTypeID)).GeneralDefense + 1.0F), Math.ceil(((getAdvisor(iCivID, iAdvisorTypeID)).GeneralDefense * mod)));
/*     */           }
/*     */           
/* 623 */           if ((getAdvisor(iCivID, iAdvisorTypeID)).UnitsAttack != 0.0F) {
/* 624 */             (getAdvisor(iCivID, iAdvisorTypeID)).UnitsAttack = (int)Math.max(((getAdvisor(iCivID, iAdvisorTypeID)).UnitsAttack + 1.0F), Math.ceil(((getAdvisor(iCivID, iAdvisorTypeID)).UnitsAttack * mod)));
/*     */           }
/*     */           
/* 627 */           if ((getAdvisor(iCivID, iAdvisorTypeID)).UnitsDefense != 0.0F) {
/* 628 */             (getAdvisor(iCivID, iAdvisorTypeID)).UnitsDefense = (int)Math.max(((getAdvisor(iCivID, iAdvisorTypeID)).UnitsDefense + 1.0F), Math.ceil(((getAdvisor(iCivID, iAdvisorTypeID)).UnitsDefense * mod)));
/*     */           }
/*     */           
/* 631 */           if ((getAdvisor(iCivID, iAdvisorTypeID)).RegimentsLimit != 0) {
/* 632 */             (getAdvisor(iCivID, iAdvisorTypeID)).RegimentsLimit = (int)Math.max(((getAdvisor(iCivID, iAdvisorTypeID)).RegimentsLimit + 1), Math.ceil(((getAdvisor(iCivID, iAdvisorTypeID)).RegimentsLimit * mod)));
/*     */           }
/*     */           
/* 635 */           (getAdvisor(iCivID, iAdvisorTypeID)).MaxMorale *= mod;
/* 636 */           (getAdvisor(iCivID, iAdvisorTypeID)).ArmyMovementSpeed *= mod;
/*     */           
/* 638 */           (getAdvisor(iCivID, iAdvisorTypeID)).SiegeEffectiveness *= mod;
/*     */ 
/*     */           
/* 641 */           (getAdvisor(iCivID, iAdvisorTypeID)).ImproveRelationsModifier *= mod;
/* 642 */           (getAdvisor(iCivID, iAdvisorTypeID)).LoanInterest *= mod;
/*     */           
/* 644 */           (getAdvisor(iCivID, iAdvisorTypeID)).CoreCost *= mod;
/* 645 */           (getAdvisor(iCivID, iAdvisorTypeID)).ReligionCost *= mod;
/* 646 */         } catch (Exception ex) {
/* 647 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 652 */         updateCivBonuses(getAdvisor(iCivID, iAdvisorTypeID), iCivID, 1);
/*     */         
/* 654 */         return true;
/*     */       }
/*     */     
/* 657 */     } catch (Exception ex) {
/* 658 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 661 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\advisors\AdvisorManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */