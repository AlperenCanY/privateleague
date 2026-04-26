/*     */ package aoc.kingdoms.lukasz.map.civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.General.M_General_Recruit_Player;
/*     */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral_Assign;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Generals;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class CivilizationGeneralsPool
/*     */ {
/*  18 */   public List<ArmyGeneral> lGenerals = new ArrayList<>();
/*  19 */   public int generateYear = -55000;
/*     */   
/*     */   public final void generateGenerals(int iCivID) {
/*  22 */     for (int i = this.lGenerals.size(); i < getPoolOfGenerals(iCivID); i++) {
/*  23 */       int generalIMG = getRandomImage(iCivID);
/*     */       
/*  25 */       this.lGenerals.add(new ArmyGeneral(Game.generalManager
/*  26 */             .getGeneralRandomName(iCivID) + " " + Game.generalManager.getGeneralRandomSurname(iCivID), generalIMG, GameValues.generals.GENERAL_ATTACK_BASE_VALUE + Game.oR
/*     */             
/*  28 */             .nextInt(GameValues.generals.GENERAL_ATTACK_RANDOM) + Game.oR.nextInt(GameValues.generals.GENERAL_ATTACK_RANDOM2), GameValues.generals.GENERAL_DEFENSE_BASE_VALUE + Game.oR
/*  29 */             .nextInt(GameValues.generals.GENERAL_DEFENSE_RANDOM) + Game.oR.nextInt(GameValues.generals.GENERAL_DEFENSE_RANDOM2), Game_Calendar.currentYear - GameValues.generals.GENERAL_YEARS_OLD_MIN - Game.oR
/*  30 */             .nextInt(GameValues.generals.GENERAL_YEARS_OLD_RANDOM), iCivID, null));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final ArmyGeneral getGeneral_Random(int iCivID) {
/*  36 */     int generalIMG = getRandomImage_Just(iCivID);
/*     */     
/*  38 */     return new ArmyGeneral(Game.generalManager
/*  39 */         .getGeneralRandomName(iCivID) + " " + Game.generalManager.getGeneralRandomSurname(iCivID), generalIMG, GameValues.generals.GENERAL_ATTACK_BASE_VALUE + Game.oR
/*     */         
/*  41 */         .nextInt(GameValues.generals.GENERAL_ATTACK_RANDOM) + Game.oR.nextInt(GameValues.generals.GENERAL_ATTACK_RANDOM2), GameValues.generals.GENERAL_DEFENSE_BASE_VALUE + Game.oR
/*  42 */         .nextInt(GameValues.generals.GENERAL_DEFENSE_RANDOM) + Game.oR.nextInt(GameValues.generals.GENERAL_DEFENSE_RANDOM2), Game_Calendar.currentYear - GameValues.generals.GENERAL_YEARS_OLD_MIN - Game.oR
/*  43 */         .nextInt(GameValues.generals.GENERAL_YEARS_OLD_RANDOM), iCivID, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updatePoolOfGenerals(int iCivID) {
/*  48 */     if (this.lGenerals.size() == 0) {
/*  49 */       generateGenerals(iCivID);
/*  50 */       this.generateYear = Game_Calendar.currentYear;
/*     */     
/*     */     }
/*  53 */     else if (this.generateYear + GameValues.generals.GENERALS_REGENERATE_YEARS <= Game_Calendar.currentYear) {
/*  54 */       this.lGenerals.clear();
/*     */       
/*  56 */       generateGenerals(iCivID);
/*  57 */       this.generateYear = Game_Calendar.currentYear;
/*     */     }
/*  59 */     else if (this.lGenerals.size() < getPoolOfGenerals(iCivID)) {
/*  60 */       generateGenerals(iCivID);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPoolOfGenerals(int iCivID) {
/*  66 */     return GameValues.generals.GENERALS_DEFAULT_POOL_SIZE;
/*     */   }
/*     */   
/*     */   public void clearData() {
/*  70 */     this.lGenerals.clear();
/*  71 */     this.generateYear = -55000;
/*     */   }
/*     */   
/*     */   public final boolean recruitGeneralID(int iCivID, int id, boolean assignGeneral) {
/*  75 */     if (id < this.lGenerals.size()) {
/*  76 */       if ((Game.getCiv(iCivID)).fGold < GeneralManager.getRecruitGoldCost(iCivID)) {
/*  77 */         return false;
/*     */       }
/*     */       
/*  80 */       if ((Game.getCiv(iCivID)).fLegacy < GeneralManager.getRecruitLegacyCost(iCivID)) {
/*  81 */         return false;
/*     */       }
/*     */       
/*  84 */       (Game.getCiv(iCivID)).fGold -= GeneralManager.getRecruitGoldCost(iCivID);
/*  85 */       (Game.getCiv(iCivID)).fLegacy -= GeneralManager.getRecruitLegacyCost(iCivID);
/*     */       
/*  87 */       ArmyGeneral armyGeneral = this.lGenerals.get(id);
/*     */       
/*  89 */       Game.getCiv(iCivID).addGeneral(armyGeneral);
/*     */       
/*     */       try {
/*  92 */         if (assignGeneral) {
/*  93 */           ButtonArmyGeneral_Assign.assignGeneral(iCivID, armyGeneral.key, false);
/*     */         }
/*  95 */       } catch (Exception ex) {
/*  96 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/*  99 */       if (assignGeneral) {
/* 100 */         M_General_Recruit_Player.serializeCommand(iCivID, InGame_Generals.assignProvinceID, InGame_Generals.assignArmyKey, armyGeneral, assignGeneral);
/*     */       } else {
/*     */         
/* 103 */         M_General_Recruit_Player.serializeCommand(iCivID, -1, "Q", armyGeneral, assignGeneral);
/*     */       } 
/*     */       
/* 106 */       this.lGenerals.remove(id);
/* 107 */       generateGenerals(iCivID);
/*     */       
/* 109 */       if (iCivID == Game.player.iCivID) {
/* 110 */         Game.player.playerStats.recruitedGenerals++;
/* 111 */         Game.stats.civStats.rg++;
/*     */       } 
/*     */       
/* 114 */       return true;
/*     */     } 
/*     */     
/* 117 */     return false;
/*     */   }
/*     */   
/*     */   public static final void recruitGeneralID_Multi(int civID, int provinceID, String armyKey, ArmyGeneral armyGeneral, boolean assignGeneral) {
/* 121 */     (Game.getCiv(civID)).fGold -= GeneralManager.getRecruitGoldCost(civID);
/* 122 */     (Game.getCiv(civID)).fLegacy -= GeneralManager.getRecruitLegacyCost(civID);
/*     */     
/* 124 */     Game.getCiv(civID).addGeneral(armyGeneral);
/*     */     
/*     */     try {
/* 127 */       if (assignGeneral && provinceID >= 0 && provinceID < Game.getProvincesSize()) {
/* 128 */         ButtonArmyGeneral_Assign.assignGeneral(civID, armyGeneral.key, false, provinceID, armyKey, true);
/*     */       }
/* 130 */     } catch (Exception ex) {
/* 131 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getRandomImage_Just(int iCivID) {
/* 136 */     return Game.oR.nextInt(((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue());
/*     */   }
/*     */   
/*     */   public int getRandomImage(int iCivID) {
/* 140 */     List<Boolean> isUsed = new ArrayList<>();
/*     */     int i;
/* 142 */     for (i = 0; i < ((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); i++) {
/* 143 */       isUsed.add(Boolean.valueOf(false));
/*     */     }
/*     */     int iSize;
/* 146 */     for (i = 0, iSize = this.lGenerals.size(); i < iSize; i++) {
/* 147 */       isUsed.set(((ArmyGeneral)this.lGenerals.get(i)).g, Boolean.valueOf(true));
/*     */     }
/*     */     
/* 150 */     for (i = 0; i < (Game.getCiv(iCivID)).iGeneralsSize; i++) {
/* 151 */       isUsed.set((Game.getCiv(iCivID).getGeneralNotAssigned(i)).g, Boolean.valueOf(true));
/*     */     }
/*     */     
/*     */     try {
/* 155 */       for (i = 0; i < (Game.getCiv(iCivID)).iArmyPositionSize; i++) {
/* 156 */         for (int m = 0; m < Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmySize(); m++) {
/* 157 */           if ((Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(m)).civID == iCivID && 
/* 158 */             (Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(m)).armyGeneral != null) {
/* 159 */             isUsed.set((Game.getProvince(Game.getCiv(iCivID).getArmyPosition(i)).getArmy(m)).armyGeneral.g, Boolean.valueOf(true));
/*     */           }
/*     */         }
/*     */       
/*     */       } 
/* 164 */     } catch (Exception ex) {
/* 165 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 168 */     List<Integer> out = new ArrayList<>();
/*     */     int j, k;
/* 170 */     for (j = 0, k = ((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); j < k; j++) {
/* 171 */       if (!((Boolean)isUsed.get(j)).booleanValue()) {
/* 172 */         out.add(Integer.valueOf(j));
/*     */       }
/*     */     } 
/*     */     
/* 176 */     if (out.size() == 0) {
/* 177 */       for (j = 0, k = ((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); j < k; j++) {
/* 178 */         isUsed.set(j, Boolean.valueOf(false));
/*     */       }
/*     */       
/* 181 */       for (j = 0, k = this.lGenerals.size(); j < k; j++) {
/* 182 */         isUsed.set(((ArmyGeneral)this.lGenerals.get(j)).g, Boolean.valueOf(true));
/*     */       }
/*     */       
/* 185 */       for (j = 0, k = ((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue(); j < k; j++) {
/* 186 */         if (!((Boolean)isUsed.get(j)).booleanValue()) {
/* 187 */           out.add(Integer.valueOf(j));
/*     */         }
/*     */       } 
/*     */       
/* 191 */       if (out.size() == 0) {
/* 192 */         return Game.oR.nextInt(((Integer)Game.generalManager.generalsImagesSize.get((Game.getCiv(iCivID)).iGroupID)).intValue());
/*     */       }
/*     */       
/* 195 */       return ((Integer)out.get(Game.oR.nextInt(out.size()))).intValue();
/*     */     } 
/*     */     
/* 198 */     return ((Integer)out.get(Game.oR.nextInt(out.size()))).intValue();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\CivilizationGeneralsPool.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */