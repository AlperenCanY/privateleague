/*     */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.HotJoin.HotJoinManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_StartGame;
/*     */ import aoc.kingdoms.lukasz.map.LawsManager;
/*     */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*     */ import aoc.kingdoms.lukasz.map.WondersManager;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PlayerCurrentSituation
/*     */ {
/*  18 */   public int currentSituationNum = 0;
/*     */   
/*     */   public boolean noActiveResearch = false;
/*     */   
/*     */   public boolean lackOfGeneral = false;
/*     */   
/*     */   public boolean availableCivilizationLegacy = false;
/*     */   
/*     */   public boolean availableAdvantage = false;
/*     */   public boolean wonderCanBeBuilt = false;
/*     */   public boolean newLawAvailable = false;
/*  29 */   public int newLawAvailableNum = 0;
/*     */   
/*  31 */   public int noAdvisor = 0;
/*  32 */   public int promoteAdvisor = 0;
/*     */   
/*     */   public boolean upgradeCapitalCity = false;
/*     */   
/*     */   public boolean militaryAcademyCanBeUpgraded = false;
/*     */   public boolean militaryAcademyForGeneralsCanBeUpgraded = false;
/*     */   public boolean upgradeSupremeCourt = false;
/*     */   public boolean upgradeNuclearReactor = false;
/*     */   public boolean nonCoreProvinces = false;
/*  41 */   public int nonCoreProvincesNum = 0;
/*     */   public boolean differentReligionProvinces = false;
/*  43 */   public int differentReligionProvincesNum = 0;
/*     */   
/*     */   public boolean maxAmountOfGold = false;
/*     */   
/*     */   public boolean highInflation = false;
/*     */   
/*     */   public boolean chooseRivals = false;
/*     */   
/*     */   public boolean allMissionsUnlocked = false;
/*     */   public boolean missionCanBeUnlocked = false;
/*  53 */   public int missionCanBeUnlockedNum = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateCurrentSituation() {
/*     */     if (M_StartGame.isStartInProgress() || HotJoinManager.isInProgress()) {
/*     */       this.currentSituationNum = 0;
/*     */       return;
/*     */     }
/*  58 */     updateCurrentSituation(Game.player.iCivID);
/*     */   }
/*     */   
/*     */   public final void updateCurrentSituation(int iCivID) {
/*     */     if (M_StartGame.isStartInProgress() || HotJoinManager.isInProgress()) {
/*     */       this.currentSituationNum = 0;
/*     */       return;
/*     */     }
/*     */     if (iCivID <= 0 || iCivID >= Game.getCivsSize() || Game.getCiv(iCivID).getNumOfProvinces() <= 0) {
/*     */       this.currentSituationNum = 0;
/*     */       return;
/*     */     }
/*     */     try {
/*  63 */       this.currentSituationNum = 0;
/*     */       
/*  65 */       if (Game.getCiv(Game.player.iCivID).getActiveTechResearch() < 0) {
/*  66 */         this.noActiveResearch = true;
/*  67 */         this.currentSituationNum++;
/*     */       } else {
/*  69 */         this.noActiveResearch = false;
/*     */       } 
/*     */       
/*  72 */       if (Game.getCiv(Game.player.iCivID).getAdvantagePoints() > 0) {
/*  73 */         this.availableAdvantage = true;
/*  74 */         this.currentSituationNum++;
/*     */       } else {
/*     */         
/*  77 */         this.availableAdvantage = false;
/*     */       } 
/*     */       
/*  80 */       updateLackOfGeneral(iCivID);
/*     */       
/*  82 */       updateAvailableCivilizationLegacy(iCivID);
/*     */       
/*  84 */       updateWonderCanBeBuild(iCivID);
/*     */       
/*  86 */       updateMilitaryAcademyCanBeUpgraded(iCivID);
/*     */       
/*  88 */       updateMilitaryAcademyForGeneralsCanBeUpgraded(iCivID);
/*     */       
/*  90 */       updateNonCoreProvinces(iCivID);
/*     */       
/*  92 */       updateDifferentReligion(iCivID);
/*     */       
/*  94 */       updateNoAdvisor(iCivID);
/*     */       
/*  96 */       updateNewLaw(iCivID);
/*     */       
/*  98 */       updateChooseRivals(iCivID);
/*     */       
/* 100 */       this.highInflation = (Game.getCiv(iCivID).getInflation() >= GameValues.inflation.INFLATION_CURRENT_SITUATION_INFO);
/* 101 */       if (this.highInflation) {
/* 102 */         this.currentSituationNum++;
/*     */       }
/*     */       
/* 105 */       this.maxAmountOfGold = ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getMaxAmountOfGold(iCivID));
/*     */       
/* 107 */       if (this.maxAmountOfGold) {
/* 108 */         this.currentSituationNum++;
/*     */       }
/*     */       
/* 111 */       this.upgradeSupremeCourt = false;
/* 112 */       if (Game.getCiv(iCivID).getCorruption() > 0.005F && Game.getCiv(iCivID).getSupremeCourtLevel() < Game.getSupremeCourt_MaxLvl(iCivID) && (Game.getCiv(iCivID)).fGold > Game.getSupremeCourt_Cost(iCivID)) {
/* 113 */         this.upgradeSupremeCourt = true;
/* 114 */         this.currentSituationNum++;
/*     */       } 
/*     */       
/* 117 */       this.upgradeNuclearReactor = false;
/* 118 */       if ((Game.getCiv(iCivID)).canBuildNuke && Game.getCiv(iCivID).getNuclearReactorLevel() < Game.getNuclearReactor_MaxLvl(iCivID) && (Game.getCiv(iCivID)).fGold > Game.getNuclearReactor_Cost(iCivID)) {
/* 119 */         this.upgradeNuclearReactor = true;
/* 120 */         this.currentSituationNum++;
/*     */       } 
/*     */       
/* 123 */       this.upgradeCapitalCity = false;
/* 124 */       if (Game.getCiv(iCivID).getCapitalLevel() < Game.getCapital_MaxLvl(iCivID) && (Game.getCiv(iCivID)).fGold > Game.getCapital_Cost(iCivID)) {
/* 125 */         this.upgradeCapitalCity = true;
/* 126 */         this.currentSituationNum++;
/*     */       } 
/*     */       
/* 129 */       updateMissionsCanBeUnlocked(iCivID);
/* 130 */     } catch (Exception ex) {
/* 131 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateNewLaw(int iCivID) {
/* 138 */     this.newLawAvailable = false;
/* 139 */     this.newLawAvailableNum = 0;
/*     */     
/* 141 */     for (int i = 0; i < LawsManager.iLawsSize; i++) {
/* 142 */       for (int j = ((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID.length - 1; j > 0; ) {
/* 143 */         if (!Game.getCiv(iCivID).getTechResearched(((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID[j]) || (
/* 144 */           ((LawsManager.Law)LawsManager.laws.get(i)).RequiredGovernmentID != null && 
/* 145 */           ((LawsManager.Law)LawsManager.laws.get(i)).RequiredGovernmentID[j] >= 0 && ((LawsManager.Law)LawsManager.laws.get(i)).RequiredGovernmentID[j] != Game.getCiv(iCivID).getIdeologyID())) {
/*     */           j--;
/*     */           
/*     */           continue;
/*     */         } 
/* 150 */         if (((Integer)(Game.getCiv(iCivID)).laws.get(i)).intValue() < j) {
/* 151 */           if (!this.newLawAvailable) {
/* 152 */             this.currentSituationNum++;
/*     */           }
/* 154 */           this.newLawAvailable = true;
/* 155 */           this.newLawAvailableNum++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateChooseRivals(int iCivID) {
/* 167 */     this.chooseRivals = false;
/*     */     
/* 169 */     if ((Game.getCiv(iCivID)).diplomacy.rivals.size() < GameValues.rivals.RIVALS_LIMIT) {
/* 170 */       this.chooseRivals = true;
/* 171 */       this.currentSituationNum++;
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void updateNoAdvisor(int iCivID) {
/*     */     try {
/* 177 */       this.noAdvisor = 0;
/* 178 */       this.promoteAdvisor = 0;
/*     */       
/* 180 */       int maxLevel = AdvisorManager.getAdvisorMaxLevel(iCivID);
/*     */       
/* 182 */       if ((Game.getCiv(iCivID)).advisorAdministration.sName == null) {
/* 183 */         this.noAdvisor++;
/*     */       
/*     */       }
/* 186 */       else if ((Game.getCiv(iCivID)).advisorAdministration.iLevel < maxLevel) {
/* 187 */         this.promoteAdvisor++;
/*     */       } 
/*     */ 
/*     */       
/* 191 */       if ((Game.getCiv(iCivID)).advisorEconomy.sName == null) {
/* 192 */         this.noAdvisor++;
/*     */       
/*     */       }
/* 195 */       else if ((Game.getCiv(iCivID)).advisorEconomy.iLevel < maxLevel) {
/* 196 */         this.promoteAdvisor++;
/*     */       } 
/*     */ 
/*     */       
/* 200 */       if ((Game.getCiv(iCivID)).advisorTechnology.sName == null) {
/* 201 */         this.noAdvisor++;
/*     */       
/*     */       }
/* 204 */       else if ((Game.getCiv(iCivID)).advisorTechnology.iLevel < maxLevel) {
/* 205 */         this.promoteAdvisor++;
/*     */       } 
/*     */ 
/*     */       
/* 209 */       if ((Game.getCiv(iCivID)).advisorMilitary.sName == null) {
/* 210 */         this.noAdvisor++;
/*     */       
/*     */       }
/* 213 */       else if ((Game.getCiv(iCivID)).advisorMilitary.iLevel < maxLevel) {
/* 214 */         this.promoteAdvisor++;
/*     */       } 
/*     */ 
/*     */       
/* 218 */       if (this.noAdvisor > 0) {
/* 219 */         this.currentSituationNum++;
/*     */       }
/*     */       
/* 222 */       if (this.promoteAdvisor > 0) {
/* 223 */         this.currentSituationNum++;
/*     */       }
/* 225 */     } catch (Exception ex) {
/* 226 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void updateLackOfGeneral(int iCivID) {
/*     */     try {
/* 232 */       this.lackOfGeneral = false;
/*     */       
/* 234 */       for (int i = 0; i < (Game.getCiv(iCivID)).iArmyPositionSize; i++) {
/* 235 */         for (int j = 0; j < Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmySize(); j++) {
/* 236 */           if ((Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).civID == iCivID && 
/* 237 */             (Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(j)).armyGeneral == null) {
/* 238 */             this.lackOfGeneral = true;
/* 239 */             this.currentSituationNum++;
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/*     */       } 
/* 245 */     } catch (Exception ex) {
/* 246 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void updateAvailableCivilizationLegacy(int iCivID) {
/*     */     try {
/* 252 */       this.availableCivilizationLegacy = false;
/*     */       
/*     */       if (this.playerLegaciesLVL.size() < LegacyManager.iLegaciesSize) {
/*     */         buildPlayerLegaciesLVL(iCivID);
/*     */       }
/* 254 */       for (int i = 0; i < LegacyManager.iLegaciesSize; i++) {
/*     */         if (i >= this.playerLegaciesLVL.size()) {
/*     */           break;
/*     */         }
/* 255 */         if (((Integer)this.playerLegaciesLVL.get(i)).intValue() >= 0 && 
/* 256 */           (Game.getCiv(iCivID)).fLegacy >= ((LegacyManager.Legacy)LegacyManager.legacies.get(i)).CostLegacy[((Integer)this.playerLegaciesLVL.get(i)).intValue()]) {
/* 257 */           this.availableCivilizationLegacy = true;
/* 258 */           this.currentSituationNum++;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 263 */     } catch (Exception ex) {
/* 264 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/* 268 */   public List<Integer> playerLegaciesLVL = new ArrayList<>();
/*     */   
/*     */   public final void buildPlayerLegaciesLVL() {
/* 271 */     buildPlayerLegaciesLVL(Game.player.iCivID);
/*     */   }
/*     */   
/*     */   public final void buildPlayerLegaciesLVL(int iCivID) {
/*     */     try {
/* 276 */       this.playerLegaciesLVL.clear();
/*     */       
/* 278 */       for (int i = 0; i < LegacyManager.iLegaciesSize; i++) {
/* 279 */         int tLevel = Game.getCiv(iCivID).getLegacyLevel(i) + 1;
/*     */         
/* 281 */         if (tLevel >= ((LegacyManager.Legacy)LegacyManager.legacies.get(i)).CostLegacy.length) {
/* 282 */           tLevel = -1;
/*     */         }
/*     */         
/* 285 */         this.playerLegaciesLVL.add(Integer.valueOf(tLevel));
/*     */       } 
/* 287 */     } catch (Exception ex) {
/* 288 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateWonderCanBeBuild(int iCivID) {
/*     */     try {
/* 294 */       this.wonderCanBeBuilt = false;
/*     */       
/* 296 */       for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 297 */         if ((Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).wonderID >= 0 && !Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getWonderBuilt() && (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).wonderConstruction == null && 
/* 298 */           (Game.getCiv(iCivID)).fGold >= WondersManager.getWonderConstructionCost(Game.getCiv(iCivID).getProvinceID(i), (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).wonderID)) {
/* 299 */           this.wonderCanBeBuilt = true;
/* 300 */           this.currentSituationNum++;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 305 */     } catch (Exception ex) {
/* 306 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMilitaryAcademyCanBeUpgraded(int iCivID) {
/*     */     try {
/* 312 */       this.militaryAcademyCanBeUpgraded = false;
/*     */       
/* 314 */       if (Game.getCiv(iCivID).getMilitaryAcademyLevel() < Game.getMilitaryAcademy_MaxLvl(iCivID) && 
/* 315 */         (Game.getCiv(iCivID)).fGold >= Game.getMilitaryAcademy_Cost(iCivID)) {
/* 316 */         this.militaryAcademyCanBeUpgraded = true;
/* 317 */         this.currentSituationNum++;
/*     */       }
/*     */     
/* 320 */     } catch (Exception ex) {
/* 321 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMilitaryAcademyForGeneralsCanBeUpgraded(int iCivID) {
/*     */     try {
/* 327 */       this.militaryAcademyForGeneralsCanBeUpgraded = false;
/*     */       
/* 329 */       if (Game.getCiv(iCivID).getMilitaryAcademyForGeneralsLevel() < Game.getMilitaryAcademyForGenerals_MaxLvl(iCivID) && 
/* 330 */         (Game.getCiv(iCivID)).fGold >= Game.getMilitaryAcademyForGenerals_Cost(iCivID)) {
/* 331 */         this.militaryAcademyForGeneralsCanBeUpgraded = true;
/* 332 */         this.currentSituationNum++;
/*     */       }
/*     */     
/* 335 */     } catch (Exception ex) {
/* 336 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateNonCoreProvinces(int iCivID) {
/*     */     try {
/* 342 */       this.nonCoreProvinces = false;
/* 343 */       this.nonCoreProvincesNum = 0;
/*     */       
/* 345 */       for (int i = Game.getCiv(iCivID).getNumOfProvinces() - 1; i >= 0; i--) {
/* 346 */         if (!Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).isOccupied() && !Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).haveACore(iCivID) && (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).coreCreation == null) {
/* 347 */           if (!this.nonCoreProvinces) {
/* 348 */             this.currentSituationNum++;
/*     */           }
/* 350 */           this.nonCoreProvinces = true;
/* 351 */           this.nonCoreProvincesNum++;
/*     */         } 
/*     */       } 
/* 354 */     } catch (Exception ex) {
/* 355 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDifferentReligion(int iCivID) {
/*     */     try {
/* 361 */       this.differentReligionProvinces = false;
/* 362 */       this.differentReligionProvincesNum = 0;
/*     */       
/* 364 */       for (int i = Game.getCiv(iCivID).getNumOfProvinces() - 1; i >= 0; i--) {
/* 365 */         if (!Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).isOccupied() && Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getReligion() != Game.getCiv(iCivID).getReligionID() && (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).religionConversion == null) {
/* 366 */           if (!this.differentReligionProvinces) {
/* 367 */             this.currentSituationNum++;
/*     */           }
/* 369 */           this.differentReligionProvinces = true;
/* 370 */           this.differentReligionProvincesNum++;
/*     */         } 
/*     */       } 
/* 373 */     } catch (Exception ex) {
/* 374 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMissionsCanBeUnlocked(int iCivID) {
/*     */     try {
/* 380 */       this.missionCanBeUnlocked = false;
/* 381 */       this.missionCanBeUnlockedNum = 0;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 416 */     catch (Exception ex) {
/* 417 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerCurrentSituation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
