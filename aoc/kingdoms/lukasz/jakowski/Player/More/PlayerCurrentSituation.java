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
/*  20 */   public int currentSituationNum = 0;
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
/*  31 */   public int newLawAvailableNum = 0;
/*     */   
/*  33 */   public int noAdvisor = 0;
/*  34 */   public int promoteAdvisor = 0;
/*     */   
/*     */   public boolean upgradeCapitalCity = false;
/*     */   
/*     */   public boolean militaryAcademyCanBeUpgraded = false;
/*     */   public boolean militaryAcademyForGeneralsCanBeUpgraded = false;
/*     */   public boolean upgradeSupremeCourt = false;
/*     */   public boolean upgradeNuclearReactor = false;
/*     */   public boolean nonCoreProvinces = false;
/*  43 */   public int nonCoreProvincesNum = 0;
/*     */   public boolean differentReligionProvinces = false;
/*  45 */   public int differentReligionProvincesNum = 0;
/*     */   
/*     */   public boolean maxAmountOfGold = false;
/*     */   
/*     */   public boolean highInflation = false;
/*     */   
/*     */   public boolean chooseRivals = false;
/*     */   
/*     */   public boolean allMissionsUnlocked = false;
/*     */   public boolean missionCanBeUnlocked = false;
/*  55 */   public int missionCanBeUnlockedNum = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateCurrentSituation() {
/*  60 */     if (M_StartGame.isStartInProgress() || HotJoinManager.isInProgress()) {
/*  61 */       this.currentSituationNum = 0;
/*     */       return;
/*     */     } 
/*  64 */     updateCurrentSituation(Game.player.iCivID);
/*     */   }
/*     */   
/*     */   public final void updateCurrentSituation(int paramInt) {
/*  68 */     if (M_StartGame.isStartInProgress() || HotJoinManager.isInProgress()) {
/*  69 */       this.currentSituationNum = 0;
/*     */       return;
/*     */     } 
/*  72 */     if (paramInt <= 0 || paramInt >= Game.getCivsSize() || Game.getCiv(paramInt).getNumOfProvinces() <= 0) {
/*  73 */       this.currentSituationNum = 0;
/*     */       return;
/*     */     } 
/*     */     try {
/*  77 */       this.currentSituationNum = 0;
/*     */       
/*  79 */       if (Game.getCiv(Game.player.iCivID).getActiveTechResearch() < 0) {
/*  80 */         this.noActiveResearch = true;
/*  81 */         this.currentSituationNum++;
/*     */       } else {
/*  83 */         this.noActiveResearch = false;
/*     */       } 
/*     */       
/*  86 */       if (Game.getCiv(Game.player.iCivID).getAdvantagePoints() > 0) {
/*  87 */         this.availableAdvantage = true;
/*  88 */         this.currentSituationNum++;
/*     */       } else {
/*     */         
/*  91 */         this.availableAdvantage = false;
/*     */       } 
/*     */       
/*  94 */       updateLackOfGeneral(paramInt);
/*     */       
/*  96 */       updateAvailableCivilizationLegacy(paramInt);
/*     */       
/*  98 */       updateWonderCanBeBuild(paramInt);
/*     */       
/* 100 */       updateMilitaryAcademyCanBeUpgraded(paramInt);
/*     */       
/* 102 */       updateMilitaryAcademyForGeneralsCanBeUpgraded(paramInt);
/*     */       
/* 104 */       updateNonCoreProvinces(paramInt);
/*     */       
/* 106 */       updateDifferentReligion(paramInt);
/*     */       
/* 108 */       updateNoAdvisor(paramInt);
/*     */       
/* 110 */       updateNewLaw(paramInt);
/*     */       
/* 112 */       updateChooseRivals(paramInt);
/*     */       
/* 114 */       this.highInflation = (Game.getCiv(paramInt).getInflation() >= GameValues.inflation.INFLATION_CURRENT_SITUATION_INFO);
/* 115 */       if (this.highInflation) {
/* 116 */         this.currentSituationNum++;
/*     */       }
/*     */       
/* 119 */       this.maxAmountOfGold = ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getMaxAmountOfGold(paramInt));
/*     */       
/* 121 */       if (this.maxAmountOfGold) {
/* 122 */         this.currentSituationNum++;
/*     */       }
/*     */       
/* 125 */       this.upgradeSupremeCourt = false;
/* 126 */       if (Game.getCiv(paramInt).getCorruption() > 0.005F && Game.getCiv(paramInt).getSupremeCourtLevel() < Game.getSupremeCourt_MaxLvl(paramInt) && (Game.getCiv(paramInt)).fGold > Game.getSupremeCourt_Cost(paramInt)) {
/* 127 */         this.upgradeSupremeCourt = true;
/* 128 */         this.currentSituationNum++;
/*     */       } 
/*     */       
/* 131 */       this.upgradeNuclearReactor = false;
/* 132 */       if ((Game.getCiv(paramInt)).canBuildNuke && Game.getCiv(paramInt).getNuclearReactorLevel() < Game.getNuclearReactor_MaxLvl(paramInt) && (Game.getCiv(paramInt)).fGold > Game.getNuclearReactor_Cost(paramInt)) {
/* 133 */         this.upgradeNuclearReactor = true;
/* 134 */         this.currentSituationNum++;
/*     */       } 
/*     */       
/* 137 */       this.upgradeCapitalCity = false;
/* 138 */       if (Game.getCiv(paramInt).getCapitalLevel() < Game.getCapital_MaxLvl(paramInt) && (Game.getCiv(paramInt)).fGold > Game.getCapital_Cost(paramInt)) {
/* 139 */         this.upgradeCapitalCity = true;
/* 140 */         this.currentSituationNum++;
/*     */       } 
/*     */       
/* 143 */       updateMissionsCanBeUnlocked(paramInt);
/* 144 */     } catch (Exception exception) {
/* 145 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateNewLaw(int paramInt) {
/* 152 */     this.newLawAvailable = false;
/* 153 */     this.newLawAvailableNum = 0;
/*     */     
/* 155 */     for (byte b = 0; b < LawsManager.iLawsSize; b++) {
/* 156 */       for (int i = ((LawsManager.Law)LawsManager.laws.get(b)).RequiredTechID.length - 1; i > 0; ) {
/* 157 */         if (!Game.getCiv(paramInt).getTechResearched(((LawsManager.Law)LawsManager.laws.get(b)).RequiredTechID[i]) || (((LawsManager.Law)LawsManager.laws
/* 158 */           .get(b)).RequiredGovernmentID != null && ((LawsManager.Law)LawsManager.laws
/* 159 */           .get(b)).RequiredGovernmentID[i] >= 0 && ((LawsManager.Law)LawsManager.laws.get(b)).RequiredGovernmentID[i] != Game.getCiv(paramInt).getIdeologyID())) {
/* 160 */           i--;
/*     */           
/*     */           continue;
/*     */         } 
/* 164 */         if (((Integer)(Game.getCiv(paramInt)).laws.get(b)).intValue() < i) {
/* 165 */           if (!this.newLawAvailable) {
/* 166 */             this.currentSituationNum++;
/*     */           }
/* 168 */           this.newLawAvailable = true;
/* 169 */           this.newLawAvailableNum++;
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
/*     */   public final void updateChooseRivals(int paramInt) {
/* 181 */     this.chooseRivals = false;
/*     */     
/* 183 */     if ((Game.getCiv(paramInt)).diplomacy.rivals.size() < GameValues.rivals.RIVALS_LIMIT) {
/* 184 */       this.chooseRivals = true;
/* 185 */       this.currentSituationNum++;
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void updateNoAdvisor(int paramInt) {
/*     */     try {
/* 191 */       this.noAdvisor = 0;
/* 192 */       this.promoteAdvisor = 0;
/*     */       
/* 194 */       int i = AdvisorManager.getAdvisorMaxLevel(paramInt);
/*     */       
/* 196 */       if ((Game.getCiv(paramInt)).advisorAdministration.sName == null) {
/* 197 */         this.noAdvisor++;
/*     */       
/*     */       }
/* 200 */       else if ((Game.getCiv(paramInt)).advisorAdministration.iLevel < i) {
/* 201 */         this.promoteAdvisor++;
/*     */       } 
/*     */ 
/*     */       
/* 205 */       if ((Game.getCiv(paramInt)).advisorEconomy.sName == null) {
/* 206 */         this.noAdvisor++;
/*     */       
/*     */       }
/* 209 */       else if ((Game.getCiv(paramInt)).advisorEconomy.iLevel < i) {
/* 210 */         this.promoteAdvisor++;
/*     */       } 
/*     */ 
/*     */       
/* 214 */       if ((Game.getCiv(paramInt)).advisorTechnology.sName == null) {
/* 215 */         this.noAdvisor++;
/*     */       
/*     */       }
/* 218 */       else if ((Game.getCiv(paramInt)).advisorTechnology.iLevel < i) {
/* 219 */         this.promoteAdvisor++;
/*     */       } 
/*     */ 
/*     */       
/* 223 */       if ((Game.getCiv(paramInt)).advisorMilitary.sName == null) {
/* 224 */         this.noAdvisor++;
/*     */       
/*     */       }
/* 227 */       else if ((Game.getCiv(paramInt)).advisorMilitary.iLevel < i) {
/* 228 */         this.promoteAdvisor++;
/*     */       } 
/*     */ 
/*     */       
/* 232 */       if (this.noAdvisor > 0) {
/* 233 */         this.currentSituationNum++;
/*     */       }
/*     */       
/* 236 */       if (this.promoteAdvisor > 0) {
/* 237 */         this.currentSituationNum++;
/*     */       }
/* 239 */     } catch (Exception exception) {
/* 240 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void updateLackOfGeneral(int paramInt) {
/*     */     try {
/* 246 */       this.lackOfGeneral = false;
/*     */       
/* 248 */       for (byte b = 0; b < (Game.getCiv(paramInt)).iArmyPositionSize; b++) {
/* 249 */         for (byte b1 = 0; b1 < Game.getProvince(Game.getCiv(paramInt).getArmyPosition(b)).getArmySize(); b1++) {
/* 250 */           if ((Game.getProvince(Game.getCiv(paramInt).getArmyPosition(b)).getArmy(b1)).civID == paramInt && 
/* 251 */             (Game.getProvince(Game.getCiv(paramInt).getArmyPosition(b)).getArmy(b1)).armyGeneral == null) {
/* 252 */             this.lackOfGeneral = true;
/* 253 */             this.currentSituationNum++;
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/*     */       } 
/* 259 */     } catch (Exception exception) {
/* 260 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void updateAvailableCivilizationLegacy(int paramInt) {
/*     */     try {
/* 266 */       this.availableCivilizationLegacy = false;
/*     */       
/* 268 */       if (this.playerLegaciesLVL.size() < LegacyManager.iLegaciesSize) {
/* 269 */         buildPlayerLegaciesLVL(paramInt);
/*     */       }
/* 271 */       for (byte b = 0; b < LegacyManager.iLegaciesSize && 
/* 272 */         b < this.playerLegaciesLVL.size(); b++) {
/*     */ 
/*     */         
/* 275 */         if (((Integer)this.playerLegaciesLVL.get(b)).intValue() >= 0 && 
/* 276 */           (Game.getCiv(paramInt)).fLegacy >= ((LegacyManager.Legacy)LegacyManager.legacies.get(b)).CostLegacy[((Integer)this.playerLegaciesLVL.get(b)).intValue()]) {
/* 277 */           this.availableCivilizationLegacy = true;
/* 278 */           this.currentSituationNum++;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 283 */     } catch (Exception exception) {
/* 284 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/* 288 */   public List<Integer> playerLegaciesLVL = new ArrayList<>();
/*     */   
/*     */   public final void buildPlayerLegaciesLVL() {
/* 291 */     buildPlayerLegaciesLVL(Game.player.iCivID);
/*     */   }
/*     */   
/*     */   public final void buildPlayerLegaciesLVL(int paramInt) {
/*     */     try {
/* 296 */       this.playerLegaciesLVL.clear();
/*     */       
/* 298 */       for (byte b = 0; b < LegacyManager.iLegaciesSize; b++) {
/* 299 */         int i = Game.getCiv(paramInt).getLegacyLevel(b) + 1;
/*     */         
/* 301 */         if (i >= ((LegacyManager.Legacy)LegacyManager.legacies.get(b)).CostLegacy.length) {
/* 302 */           i = -1;
/*     */         }
/*     */         
/* 305 */         this.playerLegaciesLVL.add(Integer.valueOf(i));
/*     */       } 
/* 307 */     } catch (Exception exception) {
/* 308 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateWonderCanBeBuild(int paramInt) {
/*     */     try {
/* 314 */       this.wonderCanBeBuilt = false;
/*     */       
/* 316 */       for (byte b = 0; b < Game.getCiv(paramInt).getNumOfProvinces(); b++) {
/* 317 */         if ((Game.getProvince(Game.getCiv(paramInt).getProvinceID(b))).wonderID >= 0 && !Game.getProvince(Game.getCiv(paramInt).getProvinceID(b)).getWonderBuilt() && (Game.getProvince(Game.getCiv(paramInt).getProvinceID(b))).wonderConstruction == null && 
/* 318 */           (Game.getCiv(paramInt)).fGold >= WondersManager.getWonderConstructionCost(Game.getCiv(paramInt).getProvinceID(b), (Game.getProvince(Game.getCiv(paramInt).getProvinceID(b))).wonderID)) {
/* 319 */           this.wonderCanBeBuilt = true;
/* 320 */           this.currentSituationNum++;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 325 */     } catch (Exception exception) {
/* 326 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMilitaryAcademyCanBeUpgraded(int paramInt) {
/*     */     try {
/* 332 */       this.militaryAcademyCanBeUpgraded = false;
/*     */       
/* 334 */       if (Game.getCiv(paramInt).getMilitaryAcademyLevel() < Game.getMilitaryAcademy_MaxLvl(paramInt) && 
/* 335 */         (Game.getCiv(paramInt)).fGold >= Game.getMilitaryAcademy_Cost(paramInt)) {
/* 336 */         this.militaryAcademyCanBeUpgraded = true;
/* 337 */         this.currentSituationNum++;
/*     */       }
/*     */     
/* 340 */     } catch (Exception exception) {
/* 341 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMilitaryAcademyForGeneralsCanBeUpgraded(int paramInt) {
/*     */     try {
/* 347 */       this.militaryAcademyForGeneralsCanBeUpgraded = false;
/*     */       
/* 349 */       if (Game.getCiv(paramInt).getMilitaryAcademyForGeneralsLevel() < Game.getMilitaryAcademyForGenerals_MaxLvl(paramInt) && 
/* 350 */         (Game.getCiv(paramInt)).fGold >= Game.getMilitaryAcademyForGenerals_Cost(paramInt)) {
/* 351 */         this.militaryAcademyForGeneralsCanBeUpgraded = true;
/* 352 */         this.currentSituationNum++;
/*     */       }
/*     */     
/* 355 */     } catch (Exception exception) {
/* 356 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateNonCoreProvinces(int paramInt) {
/*     */     try {
/* 362 */       this.nonCoreProvinces = false;
/* 363 */       this.nonCoreProvincesNum = 0;
/*     */       
/* 365 */       for (int i = Game.getCiv(paramInt).getNumOfProvinces() - 1; i >= 0; i--) {
/* 366 */         if (!Game.getProvince(Game.getCiv(paramInt).getProvinceID(i)).isOccupied() && !Game.getProvince(Game.getCiv(paramInt).getProvinceID(i)).haveACore(paramInt) && (Game.getProvince(Game.getCiv(paramInt).getProvinceID(i))).coreCreation == null) {
/* 367 */           if (!this.nonCoreProvinces) {
/* 368 */             this.currentSituationNum++;
/*     */           }
/* 370 */           this.nonCoreProvinces = true;
/* 371 */           this.nonCoreProvincesNum++;
/*     */         } 
/*     */       } 
/* 374 */     } catch (Exception exception) {
/* 375 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateDifferentReligion(int paramInt) {
/*     */     try {
/* 381 */       this.differentReligionProvinces = false;
/* 382 */       this.differentReligionProvincesNum = 0;
/*     */       
/* 384 */       for (int i = Game.getCiv(paramInt).getNumOfProvinces() - 1; i >= 0; i--) {
/* 385 */         if (!Game.getProvince(Game.getCiv(paramInt).getProvinceID(i)).isOccupied() && Game.getProvince(Game.getCiv(paramInt).getProvinceID(i)).getReligion() != Game.getCiv(paramInt).getReligionID() && (Game.getProvince(Game.getCiv(paramInt).getProvinceID(i))).religionConversion == null) {
/* 386 */           if (!this.differentReligionProvinces) {
/* 387 */             this.currentSituationNum++;
/*     */           }
/* 389 */           this.differentReligionProvinces = true;
/* 390 */           this.differentReligionProvincesNum++;
/*     */         } 
/*     */       } 
/* 393 */     } catch (Exception exception) {
/* 394 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateMissionsCanBeUnlocked(int paramInt) {
/*     */     try {
/* 400 */       this.missionCanBeUnlocked = false;
/* 401 */       this.missionCanBeUnlockedNum = 0;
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
/* 436 */     catch (Exception exception) {
/* 437 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerCurrentSituation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */