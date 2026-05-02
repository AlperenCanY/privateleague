/*      */ package aoc.kingdoms.lukasz.map;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Remove;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Peace.M_PeaceTreaty;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.moveUnits.MoveUnits;
/*      */ import aoc.kingdoms.lukasz.map.province.Province;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class PeaceTreaty
/*      */ {
/*      */   public String warKey;
/*      */   public int iCivID;
/*      */   public int iCivID2;
/*      */   public List<Integer> lProvinceRecipients = new ArrayList<>();
/*      */   public float fScore;
/*      */   public float fScoreTotal;
/*      */   public float fTotalProvinceWarScore_CivLost;
/*   38 */   public List<Integer> lProvinces = new ArrayList<>();
/*   39 */   public List<Integer> lProvinces_Liberate = new ArrayList<>();
/*      */   
/*   41 */   public List<Integer> lSubjectTransfer = new ArrayList<>();
/*      */   public List<Integer> lSubjectTransferRecipients = new ArrayList<>();
/*   42 */   public List<Integer> lLiberateCiv = new ArrayList<>();
/*      */   
/*   44 */   public int demandGold = 0;
/*      */   
/*   46 */   public float fAggressiveExpansion = 0.0F;
/*      */   
/*      */   public boolean demandWarReparations = false;
/*      */   
/*      */   public boolean demandVassalization = false;
/*      */   
/*      */   public boolean demandGovernmentChange = false;
/*      */   
/*      */   public boolean demandReligionConversion = false;
/*      */   
/*      */   public boolean demandMilitaryAccess = false;
/*      */   
/*      */   public boolean demandHumiliate = false;
/*      */   public boolean demandReturnProvinces = false;
/*      */   public int currentDemandTargetCivID = 0;
/*      */   public int currentDemandRecipientCivID = 0;
/*   62 */   public List<PeaceTreaty_DemandData> lCivDemands = new ArrayList<>();
/*      */   
/*      */   public PeaceTreaty() {}
/*      */   
/*      */   public PeaceTreaty(int iCivID, String nWarKey, boolean player) {
/*   64 */     this.warKey = nWarKey;
/*   65 */     this.iCivID = iCivID;
/*      */     
/*      */     try {
/*   68 */       if (((War)WarManager.lWars.get(this.warKey)).isDefender(iCivID)) {
/*   69 */         this.iCivID2 = ((WarCivilization)((War)WarManager.lWars.get(this.warKey)).lAggressors.get(0)).iCivID;
/*      */       } else {
/*      */         
/*   72 */         this.iCivID2 = ((WarCivilization)((War)WarManager.lWars.get(this.warKey)).lDefenders.get(0)).iCivID;
/*      */       } 
/*   74 */     } catch (Exception ex) {
/*   75 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*   78 */     this.fTotalProvinceWarScore_CivLost = getTotalProvinceValue(this.iCivID2);
/*      */     
/*   80 */     buildScore();
/*      */     
/*   82 */     if (!player) {
/*   83 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/*   84 */         (Game.getProvince(i)).aiPeaceCivID = Game.getProvince(i).getCivID();
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void buildScore() {
/*   92 */     float scoreCivID = 0.0F;
/*   93 */     float scoreCivID2 = 0.0F;
/*      */     int i;
/*   95 */     for (i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/*   96 */       scoreCivID += (Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i))).fProvinceValue;
/*      */     }
/*      */     
/*      */     try {
/*  100 */       for (i = 0; i < (Game.getCiv(this.iCivID)).diplomacy.iVassalsSize; i++) {
/*      */         try {
/*  102 */           for (int j = 0; j < Game.getCiv(((Vassal)(Game.getCiv(this.iCivID)).diplomacy.lVassals.get(i)).c).getNumOfProvinces(); j++) {
/*  103 */             scoreCivID += (Game.getProvince(Game.getCiv(((Vassal)(Game.getCiv(this.iCivID)).diplomacy.lVassals.get(i)).c).getProvinceID(j))).fProvinceValue * GameValues.peace.PEACE_SCORE_WINNING_SIDE_VASSALS;
/*      */           }
/*  105 */         } catch (Exception ex) {
/*  106 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       } 
/*  109 */     } catch (Exception ex) {
/*  110 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  113 */     for (i = 0; i < Game.getCiv(this.iCivID2).getNumOfProvinces(); i++) {
/*  114 */       scoreCivID2 += (Game.getProvince(Game.getCiv(this.iCivID2).getProvinceID(i))).fProvinceValue;
/*      */     }
/*      */     
/*  117 */     this.fScoreTotal = scoreCivID2;
/*      */     
/*  119 */     this.fScore = Math.max(scoreCivID * GameValues.peace.PEACE_SCORE_WINNING_SIDE, scoreCivID2 * GameValues.peace.PEACE_SCORE_LOSING_SIDE);
/*      */     
/*      */     try {
/*  122 */       if (Game.getCiv(this.iCivID2).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(this.iCivID2).getCapitalProvinceID()).getCivID() == this.iCivID2) {
/*  123 */         this.fScore = Math.max(this.fScore, (Game.getProvince(Game.getCiv(this.iCivID2).getCapitalProvinceID())).fProvinceValue + 0.5F);
/*      */       }
/*  125 */     } catch (Exception ex) {
/*  126 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  129 */     if (((War)WarManager.lWars.get(this.warKey)).isCoalition) {
/*  130 */       this.fScore *= GameValues.peace.PEACE_SCORE_COALITION_WAR;
/*      */     }
/*  132 */     if (((War)WarManager.lWars.get(this.warKey)).conquerVassal) {
/*  133 */       this.fScore *= GameValues.peace.PEACE_SCORE_CONQUER_VASSAL_WAR;
/*      */     }
/*      */     
/*  136 */     this.fScore *= Math.max(0.05F, 1.0F + ((Game.getCiv(this.iCivID)).civBonuses.WarScoreCost + (Game.getCiv(this.iCivID)).civStability_LostFrom100 * GameValues.civStability.CS_WARSCORE_COST_PER_POINT + GameValues.civRank.CIV_RANK_WAR_SCORE_COST[(Game.getCiv(this.iCivID)).iCivRankID]) * -1.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void buildAggressiveExpansion() {
/*  142 */     this.fAggressiveExpansion = 0.0F;
/*      */     
/*      */     try {
/*  145 */       for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  146 */         this.fAggressiveExpansion += Math.min(GameValues.aggressiveExpansion.AE_PROVINCE_MAX, (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue())).fProvinceValue * GameValues.aggressiveExpansion.AE_PER_PROVINCE_VALUE * 
/*  147 */             getAggressiveExpansion_Extra(((Integer)this.lProvinces.get(i)).intValue()));
/*      */       }
/*  149 */     } catch (Exception ex) {
/*  150 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  153 */     if (this.demandVassalization) {
/*      */       try {
/*  155 */         for (int i = 0; i < Game.getCiv(this.iCivID2).getNumOfProvinces(); i++) {
/*      */           
/*  157 */           if (!(Game.getProvince(Game.getCiv(this.iCivID2).getProvinceID(i))).peaceTreatyIsTaken) {
/*  158 */             this.fAggressiveExpansion += Math.min(GameValues.aggressiveExpansion.AE_PROVINCE_MAX, (Game.getProvince(Game.getCiv(this.iCivID2).getProvinceID(i))).fProvinceValue * GameValues.aggressiveExpansion.AE_PER_PROVINCE_VALUE_VASSALIZATION * 
/*  159 */                 getAggressiveExpansion_Extra(Game.getCiv(this.iCivID2).getProvinceID(i)));
/*      */           }
/*      */         } 
/*  162 */       } catch (Exception ex) {
/*  163 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */     
/*  167 */     for (int a = 0; a < this.lSubjectTransfer.size(); a++) {
/*      */       try {
/*  169 */         for (int i = 0; i < Game.getCiv(((Integer)this.lSubjectTransfer.get(a)).intValue()).getNumOfProvinces(); i++) {
/*  170 */           this.fAggressiveExpansion += Math.min(GameValues.aggressiveExpansion.AE_PROVINCE_MAX, (Game.getProvince(Game.getCiv(((Integer)this.lSubjectTransfer.get(a)).intValue()).getProvinceID(i))).fProvinceValue * GameValues.aggressiveExpansion.AE_PER_PROVINCE_VALUE_SUBJECT_TRANSFER * 
/*  171 */               getAggressiveExpansion_Extra(Game.getCiv(((Integer)this.lSubjectTransfer.get(a)).intValue()).getProvinceID(i)));
/*      */         }
/*  173 */       } catch (Exception ex) {
/*  174 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */     
/*  178 */     if (this.demandHumiliate) {
/*  179 */       this.fAggressiveExpansion += GameValues.peace.PEACE_HUMILIATE_AGGRESSIVE_EXPANSION_GAIN;
/*      */     }
/*      */     
/*  182 */     this.fAggressiveExpansion *= Math.max(0.0F, 1.0F + (Game.getCiv(this.iCivID)).civBonuses.AggressiveExpansion / 100.0F);
/*      */   }
/*      */   
/*      */   public float getAggressiveExpansion_Extra(int provinceID) {
/*  186 */     return 1.0F + ((Game.getCiv(this.iCivID).getReligionID() == Game.getProvince(provinceID).getReligion()) ? GameValues.aggressiveExpansion.AE_SAME_RELIGION : GameValues.aggressiveExpansion.AE_DIFFERENT_RELIGION) + 
/*  187 */       Game.getDistance_PercOfMax(Game.getCiv(this.iCivID).getCapitalProvinceID(), provinceID) * GameValues.aggressiveExpansion.AE_DISTANCE;
/*      */   }
/*      */ 
/*      */ 
/*      */   private int getCurrentProvinceRecipient() {
/*  191 */     return (this.currentDemandRecipientCivID > 0) ? this.currentDemandRecipientCivID : this.iCivID;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void takeProvince(int iProvinceID) {
/*  196 */     int provinceRecipient = getCurrentProvinceRecipient();
/*  197 */     if (isProvinceTaken(iProvinceID)) {
/*  198 */       if (Game.getProvince(iProvinceID).aiPeaceCivID != provinceRecipient) {
/*  199 */         (Game.getProvince(iProvinceID)).peaceTreatyIsTaken = true;
/*  200 */         (Game.getProvince(iProvinceID)).aiPeaceCivID = provinceRecipient;
/*      */       } else {
/*  202 */         removeProvince(iProvinceID);
/*  203 */         (Game.getProvince(iProvinceID)).peaceTreatyIsTaken = false;
/*  204 */         (Game.getProvince(iProvinceID)).aiPeaceCivID = Game.getProvince(iProvinceID).getCivID();
/*      */       } 
/*      */     
/*      */     }
/*  207 */     else if (addProvince(iProvinceID)) {
/*  208 */       (Game.getProvince(iProvinceID)).peaceTreatyIsTaken = true;
/*  209 */       (Game.getProvince(iProvinceID)).aiPeaceCivID = provinceRecipient;
/*      */     } 
/*      */ 
/*      */     
/*  212 */     buildAggressiveExpansion();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isProvinceTaken(int iProvinceID) {
/*  209 */     for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  210 */       if (((Integer)this.lProvinces.get(i)).intValue() == iProvinceID) {
/*  211 */         return true;
/*      */       }
/*      */     } 
/*      */     
/*  215 */     return false;
/*      */   }
/*      */   
/*      */   public boolean addProvince(int iProvinceID) {
/*  219 */     if (this.fScore >= (Game.getProvince(iProvinceID)).fProvinceValue) {
/*  220 */       for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  221 */         if (((Integer)this.lProvinces.get(i)).intValue() == iProvinceID) {
/*  222 */           return true;
/*      */         }
/*      */       } 
/*      */       
/*  226 */       if (this.fScore >= (Game.getProvince(iProvinceID)).fProvinceValue) {
/*  227 */         this.lProvinces.add(Integer.valueOf(iProvinceID));
/*  228 */         this.fScore -= (Game.getProvince(iProvinceID)).fProvinceValue;
/*  229 */         return true;
/*      */       } 
/*      */     } else {
/*      */       
/*  233 */       return false;
/*      */     } 
/*      */     
/*  236 */     return false;
/*      */   }
/*      */   
/*      */   public void removeProvince(int iProvinceID) {
/*  240 */     for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  241 */       if (((Integer)this.lProvinces.get(i)).intValue() == iProvinceID) {
/*  242 */         (Game.getProvince(iProvinceID)).peaceTreatyIsTaken = false;
/*  243 */         (Game.getProvince(iProvinceID)).aiPeaceCivID = Game.getProvince(iProvinceID).getCivID();
/*  243 */         this.lProvinces.remove(i);
/*  244 */         this.fScore += (Game.getProvince(iProvinceID)).fProvinceValue;
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void resetProvinces() {
/*  253 */     for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  254 */       this.fScore += (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue())).fProvinceValue;
/*  255 */       (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue())).peaceTreatyIsTaken = false;
/*  256 */       (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue())).aiPeaceCivID = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID();
/*  256 */       this.lProvinces.remove(i);
/*      */     } 
/*  258 */     this.lProvinceRecipients.clear();
/*      */     
/*  259 */     buildAggressiveExpansion();
/*      */   }
/*      */   
/*      */   public PeaceTreaty_DemandData getOrCreateDemandData(int targetCivID) {
/*  263 */     if (targetCivID <= 0) {
/*  264 */       targetCivID = this.iCivID2;
/*      */     }
/*  266 */     int recipientCivID = getDemandRecipientCivID();
/*  267 */     PeaceTreaty_DemandData demandData = getDemandData(targetCivID, recipientCivID);
/*  268 */     if (demandData == null) {
/*  269 */       demandData = new PeaceTreaty_DemandData(targetCivID);
/*  270 */       demandData.iRecipientCivID = recipientCivID;
/*  271 */       this.lCivDemands.add(demandData);
/*      */     } 
/*  273 */     return demandData;
/*      */   }
/*      */   
/*      */   private PeaceTreaty_DemandData getDemandData(int targetCivID, int recipientCivID) {
/*  263 */     for (int i = 0; i < this.lCivDemands.size(); i++) {
/*  264 */       PeaceTreaty_DemandData demandData = this.lCivDemands.get(i);
/*  265 */       if (demandData.iCivID2 == targetCivID && (recipientCivID <= 0 || demandData.iRecipientCivID == recipientCivID)) {
/*  266 */         return demandData;
/*      */       }
/*      */     } 
/*      */     
/*  270 */     return null;
/*      */   }
/*      */   
/*      */   public void refreshSelectableProvinces() {
/*  274 */     syncCurrentDemandData();
/*  275 */     refreshProvinceTakenFlags();
/*      */   }
/*      */   
/*      */   public void refreshProvinceTakenFlags() {
/*  279 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  280 */       (Game.getProvince(i)).peaceTreatyIsTaken = false;
/*  281 */       (Game.getProvince(i)).aiPeaceCivID = Game.getProvince(i).getCivID();
/*      */     } 
/*  283 */     for (int i = 0; i < this.lCivDemands.size(); i++) {
/*  284 */       PeaceTreaty_DemandData demandData = this.lCivDemands.get(i);
/*  285 */       for (int j = 0; j < demandData.lProvinces.size(); j++) {
/*  286 */         int provinceID = ((Integer)demandData.lProvinces.get(j)).intValue();
/*  287 */         (Game.getProvince(provinceID)).peaceTreatyIsTaken = true;
/*  288 */         int provinceRecipient = (demandData.iRecipientCivID > 0) ? demandData.iRecipientCivID : this.iCivID;
/*  289 */         if (j < demandData.lProvinceRecipients.size() && ((Integer)demandData.lProvinceRecipients.get(j)).intValue() > 0) {
/*  290 */           provinceRecipient = ((Integer)demandData.lProvinceRecipients.get(j)).intValue();
/*      */         }
/*  292 */         (Game.getProvince(provinceID)).aiPeaceCivID = provinceRecipient;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void rebuildAllDemandedProvinceLists() {
/*  296 */     List<Integer> allDemandedProvinces = new ArrayList<>();
/*  297 */     List<Integer> allProvinceRecipients = new ArrayList<>();
/*      */     
/*  299 */     for (int i = 0; i < this.lCivDemands.size(); i++) {
/*  300 */       PeaceTreaty_DemandData demandData = this.lCivDemands.get(i);
/*  301 */       int fallbackRecipient = (demandData.iRecipientCivID > 0) ? demandData.iRecipientCivID : this.iCivID;
/*      */       
/*  303 */       for (int j = 0; j < demandData.lProvinces.size(); j++) {
/*  304 */         int provinceID = ((Integer)demandData.lProvinces.get(j)).intValue();
/*  305 */         int provinceRecipient = fallbackRecipient;
/*  306 */         if (j < demandData.lProvinceRecipients.size() && ((Integer)demandData.lProvinceRecipients.get(j)).intValue() > 0) {
/*  307 */           provinceRecipient = ((Integer)demandData.lProvinceRecipients.get(j)).intValue();
/*      */         }
/*  309 */         int existingIndex = allDemandedProvinces.indexOf(Integer.valueOf(provinceID));
/*  310 */         if (existingIndex >= 0) {
/*  311 */           allProvinceRecipients.set(existingIndex, Integer.valueOf(provinceRecipient));
/*      */         } else {
/*  313 */           allDemandedProvinces.add(Integer.valueOf(provinceID));
/*  314 */           allProvinceRecipients.add(Integer.valueOf(provinceRecipient));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  319 */     this.lProvinces.clear();
/*  320 */     this.lProvinces.addAll(allDemandedProvinces);
/*  321 */     this.lProvinceRecipients.clear();
/*  322 */     this.lProvinceRecipients.addAll(allProvinceRecipients);
/*      */   }
/*      */   
/*      */   public float getBaseScore() {
/*  298 */     float scoreCivID = 0.0F;
/*  299 */     float scoreCivID2 = 0.0F;
/*  300 */     for (int i = 0; i < Game.getCiv(this.iCivID).getNumOfProvinces(); i++) {
/*  301 */       scoreCivID += (Game.getProvince(Game.getCiv(this.iCivID).getProvinceID(i))).fProvinceValue;
/*      */     } 
/*      */     try {
/*  304 */       for (int i = 0; i < (Game.getCiv(this.iCivID)).diplomacy.iVassalsSize; i++) {
/*  305 */         for (int j = 0; j < Game.getCiv(((Vassal)(Game.getCiv(this.iCivID)).diplomacy.lVassals.get(i)).c).getNumOfProvinces(); j++) {
/*  306 */           scoreCivID += (Game.getProvince(Game.getCiv(((Vassal)(Game.getCiv(this.iCivID)).diplomacy.lVassals.get(i)).c).getProvinceID(j))).fProvinceValue * GameValues.peace.PEACE_SCORE_WINNING_SIDE_VASSALS;
/*      */         } 
/*      */       } 
/*  309 */     } catch (Exception ex) {
/*  310 */       CFG.exceptionStack(ex);
/*      */     } 
/*  312 */     int targetCivID = (this.currentDemandTargetCivID > 0) ? this.currentDemandTargetCivID : this.iCivID2;
/*  313 */     for (int i = 0; i < Game.getCiv(targetCivID).getNumOfProvinces(); i++) {
/*  314 */       scoreCivID2 += (Game.getProvince(Game.getCiv(targetCivID).getProvinceID(i))).fProvinceValue;
/*      */     } 
/*  316 */     float out = Math.max(scoreCivID * GameValues.peace.PEACE_SCORE_WINNING_SIDE, scoreCivID2 * GameValues.peace.PEACE_SCORE_LOSING_SIDE);
/*      */     try {
/*  318 */       if (Game.getCiv(targetCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(targetCivID).getCapitalProvinceID()).getCivID() == targetCivID) {
/*  319 */         out = Math.max(out, (Game.getProvince(Game.getCiv(targetCivID).getCapitalProvinceID())).fProvinceValue + 0.5F);
/*      */       }
/*  321 */     } catch (Exception ex) {
/*  322 */       CFG.exceptionStack(ex);
/*      */     } 
/*  324 */     if (((War)WarManager.lWars.get(this.warKey)).isCoalition) {
/*  325 */       out *= GameValues.peace.PEACE_SCORE_COALITION_WAR;
/*      */     }
/*  327 */     if (((War)WarManager.lWars.get(this.warKey)).conquerVassal) {
/*  328 */       out *= GameValues.peace.PEACE_SCORE_CONQUER_VASSAL_WAR;
/*      */     }
/*  330 */     out *= Math.max(0.05F, 1.0F + ((Game.getCiv(this.iCivID)).civBonuses.WarScoreCost + (Game.getCiv(this.iCivID)).civStability_LostFrom100 * GameValues.civStability.CS_WARSCORE_COST_PER_POINT + GameValues.civRank.CIV_RANK_WAR_SCORE_COST[(Game.getCiv(this.iCivID)).iCivRankID]) * -1.0F);
/*  331 */     return out;
/*      */   }
/*      */   
/*      */   public void updateCurrentTargetScoreTotals() {
/*  335 */     int targetCivID = (this.currentDemandTargetCivID > 0) ? this.currentDemandTargetCivID : this.iCivID2;
/*  336 */     this.fTotalProvinceWarScore_CivLost = getTotalProvinceValue(targetCivID);
/*  337 */     this.fScoreTotal = this.fTotalProvinceWarScore_CivLost;
/*  338 */     this.fScore = calculateRemainingScore();
/*      */   }
/*      */   
/*      */   public float calculateRemainingScore() {
/*  342 */     float remainingScore = getBaseScore();
/*  343 */     for (int i = 0; i < this.lProvinces.size(); i++) {
/*  344 */       remainingScore -= (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue())).fProvinceValue;
/*      */     } 
/*  346 */     remainingScore -= getScore_DemandGold() * this.demandGold;
/*  347 */     if (this.demandWarReparations) {
/*  348 */       remainingScore -= getScore_DemandWarReparations();
/*      */     }
/*  350 */     if (this.demandMilitaryAccess) {
/*  351 */       remainingScore -= getScore_DemandMilitaryAccess();
/*      */     }
/*  353 */     if (this.demandHumiliate) {
/*  354 */       remainingScore -= getScore_DemandHumiliate();
/*      */     }
/*  356 */     if (this.demandVassalization) {
/*  357 */       remainingScore -= getScore_DemandVassalization();
/*      */     }
/*  359 */     if (this.demandReligionConversion) {
/*  360 */       remainingScore -= getScore_DemandReligionConversion();
/*      */     }
/*  362 */     if (this.demandGovernmentChange) {
/*  363 */       remainingScore -= getScore_DemandGovernmentChange();
/*      */     }
/*  365 */     for (int i = 0; i < this.lSubjectTransfer.size(); i++) {
/*  366 */       remainingScore -= getScore_SubjectTransfer(((Integer)this.lSubjectTransfer.get(i)).intValue());
/*      */     } 
/*  368 */     for (int i = 0; i < this.lLiberateCiv.size(); i++) {
/*  369 */       remainingScore -= getScore_LiberateCiv((this.currentDemandTargetCivID > 0) ? this.currentDemandTargetCivID : this.iCivID2, ((Integer)this.lLiberateCiv.get(i)).intValue());
/*      */     } 
/*  371 */     return remainingScore;
/*      */   }
/*      */   
/*      */   public void syncCurrentDemandData() {
/*  274 */     if (this.currentDemandTargetCivID <= 0) {
/*  275 */       this.currentDemandTargetCivID = this.iCivID2;
/*      */     }
/*  277 */     if (this.currentDemandRecipientCivID <= 0) {
/*  278 */       this.currentDemandRecipientCivID = this.iCivID;
/*      */     }
/*      */     
/*  281 */     PeaceTreaty_DemandData demandData = getDemandData(this.currentDemandTargetCivID, this.currentDemandRecipientCivID);
/*  282 */     if (demandData == null) {
/*  283 */       demandData = new PeaceTreaty_DemandData(this.currentDemandTargetCivID);
/*  284 */       demandData.iRecipientCivID = this.currentDemandRecipientCivID;
/*  285 */       this.lCivDemands.add(demandData);
/*      */     } else {
/*  287 */       demandData.iCivID2 = this.currentDemandTargetCivID;
/*  288 */       demandData.iRecipientCivID = this.currentDemandRecipientCivID;
/*  289 */       demandData.lProvinces.clear();
/*  290 */       demandData.lProvinceRecipients.clear();
/*  291 */       demandData.lProvinces_Liberate.clear();
/*  292 */       demandData.lSubjectTransfer.clear();
/*  293 */       demandData.lSubjectTransferRecipients.clear();
/*  294 */       demandData.lLiberateCiv.clear();
/*      */     } 
/*      */     
/*  297 */     demandData.lProvinces.addAll(this.lProvinces);
/*  298 */     this.lProvinceRecipients.clear();
/*  298 */     for (int i = 0; i < this.lProvinces.size(); i++) {
/*  299 */       int provinceRecipient = this.currentDemandRecipientCivID;
/*  300 */       int provinceID = ((Integer)this.lProvinces.get(i)).intValue();
/*      */       try {
/*  302 */         if (Game.getProvince(provinceID).aiPeaceCivID > 0) {
/*  303 */           provinceRecipient = Game.getProvince(provinceID).aiPeaceCivID;
/*      */         }
/*  305 */       } catch (Exception ex) {
/*  306 */         CFG.exceptionStack(ex);
/*      */       } 
/*  308 */       demandData.lProvinceRecipients.add(Integer.valueOf(provinceRecipient));
/*  309 */       this.lProvinceRecipients.add(Integer.valueOf(provinceRecipient));
/*      */     } 
/*      */     
/*  311 */     demandData.lProvinces_Liberate.addAll(this.lProvinces_Liberate);
/*  312 */     demandData.lSubjectTransfer.addAll(this.lSubjectTransfer);
/*  313 */     this.lSubjectTransferRecipients.clear();
/*  313 */     for (int i = 0; i < this.lSubjectTransfer.size(); i++) {
/*  314 */       demandData.lSubjectTransferRecipients.add(Integer.valueOf(this.currentDemandRecipientCivID));
/*  315 */       this.lSubjectTransferRecipients.add(Integer.valueOf(this.currentDemandRecipientCivID));
/*      */     }
/*  316 */     demandData.lLiberateCiv.addAll(this.lLiberateCiv);
/*  317 */     demandData.demandGold = this.demandGold;
/*  318 */     demandData.demandWarReparations = this.demandWarReparations;
/*  319 */     demandData.demandVassalization = this.demandVassalization;
/*  320 */     demandData.demandGovernmentChange = this.demandGovernmentChange;
/*  321 */     demandData.demandReligionConversion = this.demandReligionConversion;
/*  322 */     demandData.demandMilitaryAccess = this.demandMilitaryAccess;
/*  323 */     demandData.demandHumiliate = this.demandHumiliate;
/*  324 */     demandData.demandReturnProvinces = this.demandReturnProvinces;
/*      */   }
/*      */   
/*      */   public void loadDemandData(int targetCivID) {
/*  328 */     if (this.lCivDemands.isEmpty()) {
/*  329 */       syncCurrentDemandData();
/*      */     }
/*  331 */     if (targetCivID <= 0) {
/*  332 */       targetCivID = this.iCivID2;
/*      */     }
/*  334 */     if (this.currentDemandRecipientCivID <= 0) {
/*  335 */       this.currentDemandRecipientCivID = this.iCivID;
/*      */     }
/*      */     
/*  335 */     PeaceTreaty_DemandData demandData = getDemandData(targetCivID, this.currentDemandRecipientCivID);
/*  342 */     if (demandData == null) {
/*  343 */       resetProvinces();
/*  344 */       this.lProvinces_Liberate.clear();
/*  345 */       this.lSubjectTransfer.clear();
/*  346 */       this.lSubjectTransferRecipients.clear();
/*  347 */       this.lLiberateCiv.clear();
/*  348 */       this.demandGold = 0;
/*  349 */       this.demandWarReparations = false;
/*  350 */       this.demandVassalization = false;
/*  351 */       this.demandGovernmentChange = false;
/*  352 */       this.demandReligionConversion = false;
/*  353 */       this.demandMilitaryAccess = false;
/*  354 */       this.demandHumiliate = false;
/*  355 */       this.demandReturnProvinces = false;
/*  356 */       buildScore();
/*  343 */       this.currentDemandTargetCivID = targetCivID;
/*  344 */       if (this.currentDemandRecipientCivID <= 0) {
/*  345 */         this.currentDemandRecipientCivID = this.iCivID;
/*      */       }
/*  347 */       buildAggressiveExpansion();
/*      */       return;
/*      */     } 
/*      */     
/*  346 */     resetProvinces();
/*  347 */     this.lProvinces_Liberate.clear();
/*  348 */     this.lSubjectTransfer.clear();
/*  349 */     this.lLiberateCiv.clear();
/*  350 */     this.demandGold = 0;
/*  351 */     this.demandWarReparations = false;
/*  352 */     this.demandVassalization = false;
/*  353 */     this.demandGovernmentChange = false;
/*  354 */     this.demandReligionConversion = false;
/*  355 */     this.demandMilitaryAccess = false;
/*  356 */     this.demandHumiliate = false;
/*  357 */     this.demandReturnProvinces = false;
/*  358 */     buildScore();
/*      */     
/*  360 */     this.currentDemandTargetCivID = demandData.iCivID2;
/*  361 */     this.currentDemandRecipientCivID = ((demandData.iRecipientCivID > 0) ? demandData.iRecipientCivID : this.iCivID);
/*  362 */     this.lProvinceRecipients.clear();
/*  363 */     this.lSubjectTransferRecipients.clear();
/*      */     
/*  363 */     for (int i = 0; i < demandData.lProvinces.size(); i++) {
/*  364 */       int provinceID = ((Integer)demandData.lProvinces.get(i)).intValue();
/*  365 */       this.lProvinces.add(Integer.valueOf(provinceID));
/*  366 */       this.fScore -= (Game.getProvince(provinceID)).fProvinceValue;
/*  367 */       (Game.getProvince(provinceID)).peaceTreatyIsTaken = true;
/*  368 */       int provinceRecipient = this.currentDemandRecipientCivID;
/*  369 */       if (i < demandData.lProvinceRecipients.size() && ((Integer)demandData.lProvinceRecipients.get(i)).intValue() > 0) {
/*  370 */         provinceRecipient = ((Integer)demandData.lProvinceRecipients.get(i)).intValue();
/*      */       }
/*  372 */       (Game.getProvince(provinceID)).aiPeaceCivID = provinceRecipient;
/*  373 */       this.lProvinceRecipients.add(Integer.valueOf(provinceRecipient));
/*      */     } 
/*      */     
/*  375 */     this.lProvinces_Liberate.addAll(demandData.lProvinces_Liberate);
/*  376 */     this.lSubjectTransfer.addAll(demandData.lSubjectTransfer);
/*  377 */     for (int i = 0; i < this.lSubjectTransfer.size(); i++) {
/*  378 */       int subjectRecipient = this.currentDemandRecipientCivID;
/*  379 */       if (i < demandData.lSubjectTransferRecipients.size() && ((Integer)demandData.lSubjectTransferRecipients.get(i)).intValue() > 0) {
/*  380 */         subjectRecipient = ((Integer)demandData.lSubjectTransferRecipients.get(i)).intValue();
/*      */       }
/*  382 */       this.lSubjectTransferRecipients.add(Integer.valueOf(subjectRecipient));
/*      */     } 
/*  377 */     this.lLiberateCiv.addAll(demandData.lLiberateCiv);
/*  378 */     this.demandGold = demandData.demandGold;
/*  379 */     this.demandWarReparations = demandData.demandWarReparations;
/*  380 */     this.demandVassalization = demandData.demandVassalization;
/*  381 */     this.demandGovernmentChange = demandData.demandGovernmentChange;
/*  382 */     this.demandReligionConversion = demandData.demandReligionConversion;
/*  383 */     this.demandMilitaryAccess = demandData.demandMilitaryAccess;
/*  384 */     this.demandHumiliate = demandData.demandHumiliate;
/*  385 */     this.demandReturnProvinces = demandData.demandReturnProvinces;
/*  386 */     buildAggressiveExpansion();
/*      */   }
/*      */   
/*      */   public void setDemandTargetCivID(int targetCivID) {
/*  390 */     syncCurrentDemandData();
/*  391 */     this.currentDemandTargetCivID = targetCivID;
/*  392 */     loadDemandData(targetCivID);
/*  393 */     buildAggressiveExpansion();
/*      */   }
/*      */   
/*      */   public void setDemandRecipientCivID(int recipientCivID) {
/*  397 */     int targetCivID = (this.currentDemandTargetCivID > 0) ? this.currentDemandTargetCivID : this.iCivID2;
/*  398 */     syncCurrentDemandData();
/*  399 */     this.currentDemandRecipientCivID = recipientCivID;
/*  400 */     loadDemandData(targetCivID);
/*  401 */     buildAggressiveExpansion();
/*      */   }
/*      */   
/*      */   public int getDemandRecipientCivID() {
/*  412 */     return (this.currentDemandRecipientCivID > 0) ? this.currentDemandRecipientCivID : this.iCivID;
/*      */   }
/*      */   
/*      */   public int getProvinceRecipient(int provinceID) {
/*  416 */     syncCurrentDemandData();
/*  417 */     for (int i = 0; i < this.lCivDemands.size(); i++) {
/*  418 */       PeaceTreaty_DemandData demandData = this.lCivDemands.get(i);
/*  419 */       for (int j = 0; j < demandData.lProvinces.size(); j++) {
/*  420 */         if (((Integer)demandData.lProvinces.get(j)).intValue() == provinceID) {
/*  421 */           if (j < demandData.lProvinceRecipients.size() && ((Integer)demandData.lProvinceRecipients.get(j)).intValue() > 0) {
/*  422 */             return ((Integer)demandData.lProvinceRecipients.get(j)).intValue();
/*      */           }
/*  424 */           if (demandData.iRecipientCivID > 0) {
/*  425 */             return demandData.iRecipientCivID;
/*      */           }
/*  427 */           return this.iCivID;
/*      */         } 
/*      */       } 
/*      */     } 
/*  431 */     return (Game.getProvince(provinceID).aiPeaceCivID > 0) ? Game.getProvince(provinceID).aiPeaceCivID : this.iCivID;
/*      */   }
/*      */   
/*      */   public int getSubjectTransferRecipient(int civID) {
/*  435 */     syncCurrentDemandData();
/*  436 */     for (int i = 0; i < this.lCivDemands.size(); i++) {
/*  437 */       PeaceTreaty_DemandData demandData = this.lCivDemands.get(i);
/*  438 */       for (int j = 0; j < demandData.lSubjectTransfer.size(); j++) {
/*  439 */         if (((Integer)demandData.lSubjectTransfer.get(j)).intValue() == civID) {
/*  440 */           if (j < demandData.lSubjectTransferRecipients.size() && ((Integer)demandData.lSubjectTransferRecipients.get(j)).intValue() > 0) {
/*  441 */             return ((Integer)demandData.lSubjectTransferRecipients.get(j)).intValue();
/*      */           }
/*  443 */           if (demandData.iRecipientCivID > 0) {
/*  444 */             return demandData.iRecipientCivID;
/*      */           }
/*  446 */           return this.iCivID;
/*      */         } 
/*      */       } 
/*      */     } 
/*  450 */     return this.iCivID;
/*      */   }
/*      */   
/*      */   public boolean canTakeProvince(int provinceID) {
/*  454 */     return (isProvinceTaken(provinceID) || Game.getProvince(provinceID).getCivID() == this.currentDemandTargetCivID);
/*      */   }
/*      */   
/*      */   public int getAllDemandedProvincesSize() {
/*  458 */     syncCurrentDemandData();
/*  459 */     int out = 0;
/*  460 */     for (int i = 0; i < this.lCivDemands.size(); i++) {
/*  461 */       out += ((PeaceTreaty_DemandData)this.lCivDemands.get(i)).lProvinces.size();
/*      */     }
/*  463 */     return out;
/*      */   }
/*      */   
/*      */   public int getAllDemandedPopulation() {
/*  467 */     syncCurrentDemandData();
/*  468 */     int out = 0;
/*  469 */     for (int i = 0; i < this.lCivDemands.size(); i++) {
/*  470 */       PeaceTreaty_DemandData demandData = this.lCivDemands.get(i);
/*  471 */       for (int j = 0; j < demandData.lProvinces.size(); j++) {
/*  472 */         out = (int)(out + Game.getProvince(((Integer)demandData.lProvinces.get(j)).intValue()).getPopulationTotal());
/*      */       }
/*      */     } 
/*  475 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean demandGold() {
/*  265 */     if (this.demandGold < GameValues.peace.PEACE_GOLD_MAX && 
/*  266 */       this.fScore >= getScore_DemandGold()) {
/*  267 */       this.demandGold++;
/*  268 */       this.fScore -= getScore_DemandGold();
/*      */       
/*  270 */       return true;
/*      */     } 
/*      */ 
/*      */     
/*  274 */     return false;
/*      */   }
/*      */   
/*      */   public final void demandGold_Cancel() {
/*  278 */     if (this.demandGold > 0) {
/*  279 */       this.demandGold--;
/*  280 */       this.fScore += getScore_DemandGold();
/*      */     } 
/*      */   }
/*      */   
/*      */   public final float getScore_DemandGold() {
/*  285 */     return this.fScoreTotal * GameValues.peace.PEACE_GOLD_COST_SCORE;
/*      */   }
/*      */   
/*      */   public float getGold_PerDemand() {
/*  289 */     return getGold_PerDemand_One() * this.demandGold;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getGold_PerDemand_One() {
/*  294 */     return Game.getLoanValue(this.iCivID2) * GameValues.peace.PEACE_GOLD_MODIFIER;
/*      */   }
/*      */   
/*      */   public float getGold_PerDemand_One(int civID) {
/*  298 */     return Game.getLoanValue(civID) * GameValues.peace.PEACE_GOLD_MODIFIER;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void demandWarReparations() {
/*  300 */     if (this.demandWarReparations) {
/*  301 */       this.demandWarReparations = false;
/*  302 */       this.fScore += getScore_DemandWarReparations();
/*      */     
/*      */     }
/*  305 */     else if (this.fScore >= getScore_DemandWarReparations()) {
/*  306 */       this.demandWarReparations = true;
/*  307 */       this.fScore -= getScore_DemandWarReparations();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getScore_DemandWarReparations() {
/*  313 */     return this.fScoreTotal * GameValues.peace.PEACE_WAR_REPARATIONS_COST_SCORE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void demandMilitaryAccess() {
/*  319 */     if (this.demandMilitaryAccess) {
/*  320 */       this.demandMilitaryAccess = false;
/*  321 */       this.fScore += getScore_DemandMilitaryAccess();
/*      */     
/*      */     }
/*  324 */     else if (this.fScore >= getScore_DemandMilitaryAccess()) {
/*  325 */       this.demandMilitaryAccess = true;
/*  326 */       this.fScore -= getScore_DemandMilitaryAccess();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getScore_DemandMilitaryAccess() {
/*  332 */     return this.fScoreTotal * GameValues.peace.PEACE_MILITARY_ACCESS_COST_SCORE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void demandHumiliate() {
/*  338 */     if (this.demandHumiliate) {
/*  339 */       this.demandHumiliate = false;
/*  340 */       this.fScore += getScore_DemandHumiliate();
/*      */     
/*      */     }
/*  343 */     else if (this.fScore >= getScore_DemandHumiliate()) {
/*  344 */       this.demandHumiliate = true;
/*  345 */       this.fScore -= getScore_DemandHumiliate();
/*      */     } 
/*      */ 
/*      */     
/*  349 */     buildAggressiveExpansion();
/*      */   }
/*      */   
/*      */   public final float getScore_DemandHumiliate() {
/*  353 */     return GameValues.peace.PEACE_HUMILIATE_COST_SCORE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void demandVassalization() {
/*  359 */     if (this.demandVassalization) {
/*  360 */       this.demandVassalization = false;
/*  361 */       this.fScore += getScore_DemandVassalization();
/*      */     
/*      */     }
/*  364 */     else if (this.fScore >= getScore_DemandVassalization()) {
/*  365 */       this.demandVassalization = true;
/*  366 */       this.fScore -= getScore_DemandVassalization();
/*      */     } 
/*      */ 
/*      */     
/*  370 */     buildAggressiveExpansion();
/*      */   }
/*      */   
/*      */   public final float getScore_DemandVassalization() {
/*  374 */     return this.fTotalProvinceWarScore_CivLost * GameValues.peace.PEACE_VASSALIZATION_COST_SCORE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void demandSubjectTransfer(int civID) {
/*  380 */     if (this.lSubjectTransfer.contains(Integer.valueOf(civID))) {
/*  381 */       for (int i = 0; i < this.lSubjectTransfer.size(); i++) {
/*  382 */         if (((Integer)this.lSubjectTransfer.get(i)).intValue() == civID) {
/*  383 */           this.lSubjectTransfer.remove(i);
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*  388 */       this.fScore += getScore_SubjectTransfer(civID);
/*      */     
/*      */     }
/*  391 */     else if (this.fScore >= getScore_SubjectTransfer(civID)) {
/*  392 */       this.lSubjectTransfer.add(Integer.valueOf(civID));
/*  393 */       this.fScore -= getScore_SubjectTransfer(civID);
/*      */     } 
/*      */ 
/*      */     
/*  397 */     buildAggressiveExpansion();
/*      */   }
/*      */   
/*      */   public final float getScore_SubjectTransfer(int civID) {
/*  401 */     return getTotalProvinceValue(civID) * GameValues.peace.PEACE_SUBJECT_TRANSFER_COST_SCORE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void demandLiberateCiv(int civID, int liberateCivID) {
/*  407 */     if (this.lLiberateCiv.contains(Integer.valueOf(liberateCivID))) {
/*  408 */       for (int i = 0; i < this.lLiberateCiv.size(); i++) {
/*  409 */         if (((Integer)this.lLiberateCiv.get(i)).intValue() == liberateCivID) {
/*  410 */           this.lLiberateCiv.remove(i);
/*  411 */           removeProvinces_LiberateCiv(civID, liberateCivID);
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*  416 */       this.fScore += getScore_LiberateCiv(civID, liberateCivID);
/*      */     
/*      */     }
/*  419 */     else if (this.fScore >= getScore_LiberateCiv(civID, liberateCivID)) {
/*  420 */       this.lLiberateCiv.add(Integer.valueOf(liberateCivID));
/*  421 */       addProvinces_LiberateCiv(civID, liberateCivID);
/*  422 */       this.fScore -= getScore_LiberateCiv(civID, liberateCivID);
/*      */     } 
/*      */ 
/*      */     
/*  426 */     buildAggressiveExpansion();
/*      */   }
/*      */   
/*      */   public final float getScore_LiberateCiv(int civID, int liberateCivID) {
/*  430 */     return getTotalProvinceValue_Liberate(civID, liberateCivID) * GameValues.peace.PEACE_LIBERATE_CIV_COST_SCORE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addProvinces_LiberateCiv(int civID, int liberateCivID) {
/*  436 */     for (int i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/*  437 */       if (Game.getProvince(Game.getCiv(civID).getProvinceID(i)).haveACore(liberateCivID) && 
/*  438 */         !this.lProvinces_Liberate.contains(Integer.valueOf(Game.getCiv(civID).getProvinceID(i)))) {
/*  439 */         this.lProvinces_Liberate.add(Integer.valueOf(Game.getCiv(civID).getProvinceID(i)));
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void removeProvinces_LiberateCiv(int civID, int liberateCivID) {
/*  448 */     int liberateCivSize = this.lLiberateCiv.size();
/*      */     
/*  450 */     for (int i = this.lProvinces_Liberate.size() - 1; i >= 0; i--) {
/*  451 */       boolean remove = true;
/*      */       
/*  453 */       for (int j = 0; j < liberateCivSize; j++) {
/*  454 */         if (Game.getProvince(((Integer)this.lProvinces_Liberate.get(i)).intValue()).haveACore(((Integer)this.lLiberateCiv.get(j)).intValue())) {
/*  455 */           remove = false;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*  460 */       if (remove) {
/*  461 */         this.lProvinces_Liberate.remove(i);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void demandReligionConversion() {
/*  469 */     if (this.demandReligionConversion) {
/*  470 */       this.demandReligionConversion = false;
/*  471 */       this.fScore += getScore_DemandReligionConversion();
/*      */     
/*      */     }
/*  474 */     else if (this.fScore >= getScore_DemandReligionConversion()) {
/*  475 */       this.demandReligionConversion = true;
/*  476 */       this.fScore -= getScore_DemandReligionConversion();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getScore_DemandReligionConversion() {
/*  482 */     return this.fTotalProvinceWarScore_CivLost * GameValues.peace.PEACE_RELIGION_CONVERSION_COST_SCORE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void demandGovernmentChange() {
/*  488 */     if (this.demandGovernmentChange) {
/*  489 */       this.demandGovernmentChange = false;
/*  490 */       this.fScore += getScore_DemandGovernmentChange();
/*      */     
/*      */     }
/*  493 */     else if (this.fScore >= getScore_DemandGovernmentChange()) {
/*  494 */       this.demandGovernmentChange = true;
/*  495 */       this.fScore -= getScore_DemandGovernmentChange();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getScore_DemandGovernmentChange() {
/*  501 */     return this.fTotalProvinceWarScore_CivLost * GameValues.peace.PEACE_GOVERNMENT_CHANGE_COST_SCORE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public int getPopulation() {
/*  507 */     int out = 0;
/*      */     
/*  509 */     for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  510 */       out += Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getPopulationTotal();
/*      */     }
/*      */     
/*  513 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean enforceDemands(boolean byPlayer) {
/*  519 */     return enforceDemands(byPlayer, false);
/*      */   }
/*      */   
/*      */   public boolean enforceDemands(boolean byPlayer, boolean fromMulti) {
/*  523 */     boolean updateFOG = (DiplomacyManager.isAlly(this.iCivID, Game.player.iCivID) || DiplomacyManager.isAlly(this.iCivID2, Game.player.iCivID));
/*      */     
/*  525 */     Civilization civ = Game.getCiv(this.iCivID);
/*  526 */     Civilization civ2 = Game.getCiv(this.iCivID2);
/*  527 */     syncCurrentDemandData();
/*  528 */     rebuildAllDemandedProvinceLists();
/*      */     
/*  530 */     if (!fromMulti) {
/*  531 */       if (SteamMultiManager.isHost()) {
/*  532 */         M_PeaceTreaty.serializeCommand(this, byPlayer, false);
/*      */       } else {
/*      */         
/*  535 */         M_PeaceTreaty.serializeCommand(this, byPlayer, true);
/*  536 */         return true;
/*      */       } 
/*      */     }
/*      */     
/*  538 */     boolean updatePlayersWars = false;
/*      */     
/*      */     try {
/*  541 */       updatePlayersWars = (!byPlayer && ((War)WarManager.lWars.get(this.warKey)).isInThisWar(Game.player.iCivID));
/*  542 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*      */       int j;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  634 */       for (j = this.lProvinces.size() - 1; j >= 0; j--) {
/*  635 */         int provID = ((Integer)this.lProvinces.get(j)).intValue();
/*  636 */         int provinceRecipient = getProvinceRecipient(provID);
/*  637 */         Civilization provinceRecipientCiv = Game.getCiv(provinceRecipient);
/*      */         
/*  639 */         Game.getProvince(provID).setCivID(provinceRecipient);
/*      */         
/*  641 */         if (!Game.getProvince(provID).haveACore(provinceRecipient)) {
/*  640 */           Game.getProvince(provID).setEconomy(Game.getProvince(provID).getEconomy() * GameValues.peace.PEACE_ANNEX_PROVINCE_ECONOMY_CHANGE);
/*  641 */           Game.getProvince(provID).setTaxEfficiency(Game.getProvince(provID).getTaxEfficiency() * GameValues.peace.PEACE_ANNEX_PROVINCE_TAX_CHANGE);
/*  642 */           Game.getProvince(provID).setGrowthRate(Game.getProvince(provID).getGrowthRate() * GameValues.peace.PEACE_ANNEX_PROVINCE_GROWTH_RATE_CHANGE);
/*  643 */           Game.getProvince(provID).setManpower(Game.getProvince(provID).getManpower() * GameValues.peace.PEACE_ANNEX_PROVINCE_MANPOWER_CHANGE);
/*      */         } 
/*      */         
/*  646 */         Game.getProvince(provID).setRevulutionaryRisk(Math.min(Game.getProvince(provID).getRevulutionaryRisk(), GameValues.peace.PEACE_ANNEX_PROVINCE_MAX_UNREST));
/*      */         
/*  648 */         provinceRecipientCiv.eventsData3.addConqueredProvinces(1);
/*      */         
/*  650 */         if (provinceRecipientCiv.getCivID() == Game.player.iCivID) {
/*  651 */           Game.stats.civStats.cp++;
/*      */         }
/*      */       } 
/*      */       
/*  655 */       if (!byPlayer && 
/*  656 */         !this.lProvinces.isEmpty() && civ2.getNumOfProvinces() > 2 && 
/*  657 */         GameValues.peace.AI_PEACE_EXTRA_DEMAND_SURROUNDED_PROVINCES) {
/*  658 */         List<Integer> extraDemand = new ArrayList<>();
/*      */         int k;
/*  660 */         for (k = 0; k < civ2.getNumOfProvinces(); k++) {
/*  661 */           if (civ2.getCapitalProvinceID() != civ2.getProvinceID(k)) {
/*  662 */             Province province = Game.getProvince(civ2.getProvinceID(k));
/*      */             
/*  664 */             int numOfConnectionWithCivID = 0;
/*      */             
/*  666 */             for (int m = 0; m < province.getNeighboringProvincesSize(); m++) {
/*  667 */               if (Game.getProvince(province.getNeighboringProvinces(m)).getCivID() == this.iCivID2) {
/*  668 */                 numOfConnectionWithCivID = 0;
/*      */                 break;
/*      */               } 
/*  671 */               if (Game.getProvince(province.getNeighboringProvinces(m)).getCivID() == this.iCivID) {
/*  672 */                 numOfConnectionWithCivID++;
/*      */               }
/*      */             } 
/*      */             
/*  676 */             if (numOfConnectionWithCivID > 0) {
/*  677 */               extraDemand.add(Integer.valueOf(civ2.getProvinceID(k)));
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/*  682 */         for (k = extraDemand.size() - 1; k >= 0; k--) {
/*  683 */           int provinceID = ((Integer)extraDemand.get(k)).intValue();
/*  684 */           int provinceRecipient = getProvinceRecipient(provinceID);
/*  685 */           Civilization provinceRecipientCiv = Game.getCiv(provinceRecipient);
/*  686 */           Game.getProvince(provinceID).setCivID(provinceRecipient);
/*  687 */           this.lProvinces.add(extraDemand.get(k));
/*  688 */           provinceRecipientCiv.eventsData3.addConqueredProvinces(1);
/*      */           
/*  690 */           if (provinceRecipientCiv.getCivID() == Game.player.iCivID) {
/*  688 */             Game.stats.civStats.cp++;
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  695 */       if (Game.FOG_OF_WAR && updateFOG) {
/*  696 */         for (j = this.lProvinces.size() - 1; j >= 0; j--) {
/*  697 */           Game.player.fog.updateFogOfWar_All(((Integer)this.lProvinces.get(j)).intValue());
/*      */         }
/*      */       }
/*      */       
/*  701 */       if (this.demandVassalization && civ2.getNumOfProvinces() > 0) {
/*  702 */         int puppetBefore = civ2.getPuppetOfCivID();
/*      */         
/*  704 */         civ2.setPuppetOfCivID(getDemandRecipientCivID());
/*      */         
/*  706 */         Game.getCiv(puppetBefore).updateArmyImgID();
/*      */       } 
/*      */       
/*  709 */       if (this.demandWarReparations && civ2.getNumOfProvinces() > 0) {
/*  710 */         CivilizationBonuses tBonus = new CivilizationBonuses();
/*  711 */         tBonus.MonthlyIncome = getWarReparationsPerMonth(this.iCivID2);
/*  712 */         tBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_REPARATIONS_TURNS;
/*      */         
/*  714 */         civ.addCivilizationBonus_Temporary(tBonus);
/*      */         
/*  716 */         CivilizationBonuses tBonus2 = new CivilizationBonuses();
/*  717 */         tBonus2.MonthlyIncome = getWarReparationsPerMonth(this.iCivID2) * -1.0F;
/*  718 */         tBonus2.TempTurnID = Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_REPARATIONS_TURNS;
/*      */         
/*  720 */         civ2.addCivilizationBonus_Temporary(tBonus2);
/*      */       } 
/*      */ 
/*      */       
/*  724 */       if (this.demandGovernmentChange && 
/*  725 */         civ2.getIdeologyID() != civ.getIdeologyID()) {
/*  726 */         Game.addSimpleTask(new Game.SimpleTask("changeGovernmentType" + this.iCivID2 + "_" + civ.getIdeologyID(), this.iCivID2, civ.getIdeologyID())
/*      */             {
/*      */               public void update() {
/*  729 */                 Game.ideologiesManager.changeGovernmentType(this.id, this.id2, true);
/*      */                 
/*  731 */                 (Game.getCiv(this.id)).fGold += GameValues.government.CHANGE_GOVERNMENT_COST;
/*  732 */                 (Game.getCiv(this.id)).fLegacy += GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY;
/*      */               }
/*      */             });
/*      */       }
/*      */ 
/*      */       
/*      */       try {
/*  739 */         ((War)WarManager.lWars.get(this.warKey)).updateCapitalProvinceID();
/*  740 */       } catch (Exception ex) {
/*  741 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/*  744 */       if (this.demandGold > 0) {
/*  745 */         float demandedGold = getGold_PerDemand();
/*      */         
/*  747 */         civ.fGold += demandedGold;
/*  748 */         civ2.fGold -= demandedGold;
/*      */       } 
/*      */       
/*  751 */       if (this.demandHumiliate) {
/*  752 */         civ.fLegacy += GameValues.peace.PEACE_HUMILIATE_LEGACY_GAIN;
/*  753 */         civ2.fLegacy -= GameValues.peace.PEACE_HUMILIATE_LEGACY_LOSER;
/*      */       } 
/*      */       
/*  756 */       if (this.demandReligionConversion && 
/*  757 */         civ2.getReligionID() != civ.getReligionID()) {
/*  758 */         civ2.setReligionID_UpdateBonuses(civ.getReligionID());
/*      */         
/*      */         try {
/*  761 */           if (civ2.getCapitalProvinceID() >= 0 && Game.getProvince(civ2.getCapitalProvinceID()).getCivID() == this.iCivID2 && 
/*  762 */             Game.getProvince(civ2.getCapitalProvinceID()).getReligion() != civ2.getReligionID()) {
/*  763 */             Game.getProvince(civ2.getCapitalProvinceID()).setReligion(civ2.getReligionID());
/*      */           }
/*      */         }
/*  766 */         catch (Exception ex) {
/*  767 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */         
/*      */         try {
/*  771 */           int toConvert = (int)Math.floor((civ2.getNumOfProvinces() * GameValues.peace.PEACE_RELIGION_CONVERSION_PROVINCES_CONVERT)) - 1;
/*      */           
/*  773 */           if (toConvert > 0) {
/*  774 */             List<Integer> tProvinces = new ArrayList<>();
/*      */             int k;
/*  776 */             for (k = 0; k < civ2.getNumOfProvinces(); k++) {
/*  777 */               tProvinces.add(Integer.valueOf(civ2.getProvinceID(k)));
/*      */             }
/*      */             
/*  780 */             for (k = tProvinces.size() - 1; k >= 0; k--) {
/*  781 */               if (Game.getProvince(((Integer)tProvinces.get(k)).intValue()).getCivID() == this.iCivID2 && 
/*  782 */                 Game.getProvince(((Integer)tProvinces.get(k)).intValue()).getReligion() != civ2.getReligionID()) {
/*  783 */                 Game.getProvince(((Integer)tProvinces.get(k)).intValue()).setReligion(civ2.getReligionID());
/*      */               }
/*      */ 
/*      */               
/*  787 */               tProvinces.remove(k);
/*      */             } 
/*      */           } 
/*  790 */         } catch (Exception ex) {
/*  791 */           CFG.exceptionStack(ex);
/*      */         }
/*      */       
/*      */       } 
/*  795 */     } catch (Exception ex) {
/*  796 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */ 
/*      */     
/*  800 */     civ.setAggressiveExpansion(civ.getAggressiveExpansion() + Math.min(GameValues.aggressiveExpansion.PEACE_TREATY_AE_FROM_WAR_LIMIT, this.fAggressiveExpansion));
/*      */     int i;
/*  802 */     for (i = 0; i < this.lSubjectTransfer.size(); i++) {
/*  803 */       if (Game.getCiv(((Integer)this.lSubjectTransfer.get(i)).intValue()).getPuppetOfCivID() == this.iCivID2) {
/*  804 */         Game.getCiv(((Integer)this.lSubjectTransfer.get(i)).intValue()).setPuppetOfCivID(getSubjectTransferRecipient(((Integer)this.lSubjectTransfer.get(i)).intValue()));
/*      */         
/*  806 */         if (this.iCivID2 == Game.player.iCivID) {
/*  807 */           Game.getCiv(((Integer)this.lSubjectTransfer.get(i)).intValue()).updateArmyImgID();
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  812 */     for (i = 0; i < this.lLiberateCiv.size(); i++) {
/*  813 */       boolean liberated = false;
/*      */       
/*  815 */       for (int j = civ2.getNumOfProvinces() - 1; j >= 0; j--) {
/*  816 */         if (Game.getProvince(civ2.getProvinceID(j)).haveACore(((Integer)this.lLiberateCiv.get(i)).intValue())) {
/*  817 */           Game.getProvince(civ2.getProvinceID(j)).setCivID(((Integer)this.lLiberateCiv.get(i)).intValue());
/*  818 */           liberated = true;
/*      */         } 
/*      */       } 
/*      */       
/*  822 */       if (liberated && 
/*  823 */         Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).getNumOfProvinces() > 0) {
/*  824 */         if (Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).getPuppetOfCivID() != ((Integer)this.lLiberateCiv.get(i)).intValue()) {
/*  825 */           Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).setPuppetOfCivID(((Integer)this.lLiberateCiv.get(i)).intValue());
/*      */         }
/*      */         
/*  828 */         if (Game.getProvince(Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).getCapitalProvinceID()).getCivID() == ((Integer)this.lLiberateCiv.get(i)).intValue()) {
/*  829 */           Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).setCapitalProvinceID(Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).getCapitalProvinceID());
/*      */         }
/*  831 */         else if (Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).getCapitalProvinceID() < 0 || Game.getProvince(Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).getCapitalProvinceID()).getCivID() != ((Integer)this.lLiberateCiv.get(i)).intValue()) {
/*  832 */           Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).moveCapital_ToLargestProvince();
/*      */         } 
/*      */         
/*  835 */         civ.diplomacy.setRelation(civ.getCivID(), ((Integer)this.lLiberateCiv.get(i)).intValue(), GameValues.peace.PEACE_LIBERATE_CIV_RELATIONS);
/*  836 */         (Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue())).diplomacy.setRelation(((Integer)this.lLiberateCiv.get(i)).intValue(), this.iCivID, GameValues.peace.PEACE_LIBERATE_CIV_RELATIONS);
/*      */         
/*  838 */         civ.fLegacy += GameValues.peace.PEACE_LIBERATE_CIV_LEGACY;
/*      */         
/*  840 */         if (Game.getCiv(this.iCivID).getResearchedTechnologies() > Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).getResearchedTechnologies()) {
/*  841 */           for (int a = 0; a < TechnologyTree.iTechnologySize; a++) {
/*  842 */             if (Game.getCiv(this.iCivID).getTechResearched(a)) {
/*  843 */               Game.getCiv(((Integer)this.lLiberateCiv.get(i)).intValue()).addTechnology(a, false);
/*      */             }
/*      */           } 
/*      */         }
/*      */         
/*  848 */         DiplomacyManager.addGuarantee(this.iCivID, ((Integer)this.lLiberateCiv.get(i)).intValue());
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/*  854 */       ((War)WarManager.lWars.get(this.warKey)).peaceTreaty();
/*  855 */     } catch (Exception ex) {
/*  856 */       CFG.LOG("enforceDemands");
/*  857 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  860 */     if (Game.FOG_OF_WAR && updateFOG) {
/*  861 */       if (this.demandVassalization && civ2.getNumOfProvinces() > 0) {
/*  862 */         for (i = 0; i < civ2.getNumOfProvinces(); i++) {
/*  863 */           Game.player.fog.updateFogOfWar_All(civ2.getProvinceID(i));
/*      */         }
/*      */       }
/*      */       
/*  867 */       for (i = 0; i < this.lSubjectTransfer.size(); i++) {
/*  868 */         for (int j = 0; j < Game.getCiv(((Integer)this.lSubjectTransfer.get(i)).intValue()).getNumOfProvinces(); j++) {
/*  869 */           Game.player.fog.updateFogOfWar_All(Game.getCiv(((Integer)this.lSubjectTransfer.get(i)).intValue()).getProvinceID(j));
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  874 */     if (this.demandReturnProvinces) {
/*  875 */       List<Integer> returnProvinces = new ArrayList<>();
/*      */       int j;
/*  877 */       for (j = 0; j < civ2.getNumOfProvinces(); j++) {
/*  878 */         if (civ2.getProvinceID(j) != civ2.getCapitalProvinceID() && Game.getProvince(civ2.getProvinceID(j)).getCivID() == this.iCivID2 && 
/*  879 */           (Game.getProvince(civ2.getProvinceID(j))).iCoresSize > 0 && Game.getProvince(civ2.getProvinceID(j)).getCore(0) != this.iCivID2) {
/*  880 */           returnProvinces.add(Integer.valueOf(civ2.getProvinceID(j)));
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*  885 */       for (j = returnProvinces.size() - 1; j >= 0; j--) {
/*  886 */         Game.getProvince(((Integer)returnProvinces.get(j)).intValue()).setCivID(Game.getProvince(((Integer)returnProvinces.get(j)).intValue()).getCore(0));
/*      */       }
/*      */     } 
/*      */     
/*  890 */     WarManager.lWars.remove(this.warKey);
/*  891 */     WarManager.iWarsSize = WarManager.lWars.size();
/*      */     
/*  893 */     Game.gameThread.addCivUpdateTotalIncomePerMonth(this.iCivID);
/*  894 */     Game.gameThread.addCivUpdateTotalIncomePerMonth(this.iCivID2);
/*      */     
/*  896 */     updateRivals(this.iCivID);
/*  897 */     updateRivals(this.iCivID2);
/*      */     
/*  899 */     updateSpecialAlliances(this.iCivID);
/*  900 */     updateSpecialAlliances(this.iCivID2);
/*      */     
/*  902 */     updateVassals(this.iCivID);
/*  903 */     updateVassals(this.iCivID2);
/*      */     
/*  905 */     moveArmiesToOwnTerritory(this.iCivID);
/*  906 */     moveArmiesToOwnTerritory(this.iCivID2);
/*      */     
/*  908 */     (Game.getCiv(this.iCivID)).diplomacy.updateAlliance_ConqueredProvinces(this.iCivID);
/*  909 */     (Game.getCiv(this.iCivID2)).diplomacy.updateAlliance_ConqueredProvinces(this.iCivID2);
/*      */     
/*  911 */     if (civ2.getNumOfProvinces() <= 0 && 
/*  912 */       civ2.getPuppetOfCivID() != this.iCivID2) {
/*  913 */       civ2.setPuppetOfCivID(this.iCivID2);
/*      */     }
/*      */ 
/*      */     
/*  917 */     if (updatePlayersWars) {
/*      */       try {
/*  919 */         InGame_Info.iCivID = this.iCivID;
/*  920 */         InGame_Info.iCivID2 = this.iCivID2;
/*      */         
/*  922 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("PeaceTreaty"), Game_Calendar.getCurrentDate());
/*  923 */         InGame_Info.imgID = Images.infoDiplomacy;
/*      */         
/*  925 */         Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */             {
/*      */               public void update() {
/*  928 */                 Game.menuManager.rebuildInGame_Wars();
/*      */               }
/*      */             });
/*      */         
/*  932 */         if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  933 */           Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */               {
/*      */                 public void update() {
/*  936 */                   ProvinceBorderManager.updateProvinceBorder();
/*      */                 }
/*      */               });
/*      */         }
/*      */         
/*  941 */         if (Game.menuManager.getVisibleInGame_War() && InGame_War.key.equals(this.warKey)) {
/*  942 */           Game.menuManager.setVisibleInGame_War(false);
/*      */         }
/*  944 */       } catch (Exception ex) {
/*  945 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */     
/*  949 */     return true;
/*      */   }
/*      */   
/*      */   public final void moveArmiesToOwnTerritory(int civID) {
/*      */     try {
/*  954 */       Civilization civ = Game.getCiv(civID);
/*      */       
/*  956 */       for (int i = 0; i < civ.getNumOfProvinces(); i++) {
/*  957 */         int provinceID = civ.getProvinceID(i);
/*      */         
/*  959 */         for (int j = Game.getProvince(provinceID).getArmySize() - 1; j >= 0; j--) {
/*  960 */           ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(j);
/*      */           
/*  962 */           if (!MoveUnits.isFriendlyProvince_OrAtWAr(armyDivision.civID, provinceID) && 
/*  963 */             Game.getCiv(armyDivision.civID).getNumOfProvinces() > 0) {
/*  964 */             int bestProvince = Game.getCiv(armyDivision.civID).getProvinceID(0);
/*  965 */             float bestDistance = Game.getDistanceFromProvinceToProvince(provinceID, Game.getCiv(armyDivision.civID).getProvinceID(0));
/*      */             
/*  967 */             for (int b = 1; b < Game.getCiv(armyDivision.civID).getNumOfProvinces(); b++) {
/*  968 */               if (bestDistance > Game.getDistanceFromProvinceToProvince(provinceID, Game.getCiv(armyDivision.civID).getProvinceID(b))) {
/*  969 */                 bestProvince = Game.getCiv(armyDivision.civID).getProvinceID(b);
/*  970 */                 bestDistance = Game.getDistanceFromProvinceToProvince(provinceID, Game.getCiv(armyDivision.civID).getProvinceID(b));
/*      */               } 
/*      */             } 
/*      */             
/*  974 */             armyDivision.inBattle = false;
/*  975 */             armyDivision.inRetreat = false;
/*      */             
/*  977 */             Game.getProvince(provinceID).removeArmy(armyDivision.key);
/*  978 */             Game.getProvince(bestProvince).addArmy(armyDivision);
/*      */           }
/*      */         
/*      */         } 
/*      */       } 
/*  983 */     } catch (Exception ex) {
/*  984 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateVassals(int civID) {
/*      */     try {
/*  990 */       if (Game.getCiv(civID).getNumOfProvinces() <= 0) {
/*  991 */         for (int i = (Game.getCiv(civID)).diplomacy.iVassalsSize - 1; i >= 0; i--) {
/*  992 */           Game.getCiv(((Vassal)(Game.getCiv(civID)).diplomacy.lVassals.get(i)).c).setPuppetOfCivID(((Vassal)(Game.getCiv(civID)).diplomacy.lVassals.get(i)).c);
/*      */         }
/*      */       }
/*  995 */     } catch (Exception ex) {
/*  996 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateSpecialAlliances(int civID) {
/* 1001 */     if (Game.getCiv(civID).getNumOfProvinces() <= 0) {
/* 1002 */       for (int i = 0; i < (Game.getCiv(civID)).inAllianceSize; i++) {
/* 1003 */         if (((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(civID)).inAlliance.get(i)).intValue())).iLeaderCivID == civID) {
/* 1004 */           ((Alliance)Game.alliancesSpecial.get(((Integer)(Game.getCiv(civID)).inAlliance.get(i)).intValue())).elections();
/*      */         }
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static void updateRivals(int civID) {
/* 1011 */     if (Game.getCiv(civID).getNumOfProvinces() <= 0) {
/* 1012 */       for (int i = 1; i < Game.getCivsSize(); i++) {
/* 1013 */         (Game.getCiv(i)).diplomacy.removeRival(civID);
/*      */       }
/*      */     }
/*      */   }
/*      */   
/*      */   public static float getWarReparationsPerMonth(int iCivID) {
/* 1019 */     return Math.max(0.0F, (Game.getCiv(iCivID)).fTotalIncomePerMonth * GameValues.peace.PEACE_WAR_REPARATIONS);
/*      */   }
/*      */   
/*      */   public static float getTotalProvinceValue(int nCivID) {
/* 1023 */     float out = 0.0F;
/*      */     
/* 1025 */     for (int i = 0; i < Game.getCiv(nCivID).getNumOfProvinces(); i++) {
/* 1026 */       out += (Game.getProvince(Game.getCiv(nCivID).getProvinceID(i))).fProvinceValue;
/*      */     }
/*      */     
/* 1029 */     return out;
/*      */   }
/*      */   
/*      */   public static float getTotalProvinceValue_Liberate(int nCivID, int liberateCivID) {
/* 1033 */     float out = 0.0F;
/*      */     
/* 1035 */     for (int i = 0; i < Game.getCiv(nCivID).getNumOfProvinces(); i++) {
/* 1036 */       if (Game.getProvince(Game.getCiv(nCivID).getProvinceID(i)).haveACore(liberateCivID)) {
/* 1037 */         out += (Game.getProvince(Game.getCiv(nCivID).getProvinceID(i))).fProvinceValue;
/*      */       }
/*      */     } 
/*      */     
/* 1041 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static List<Integer> getCivsPossibleToLiberate(int iCivID) {
/* 1047 */     List<Integer> tCivs = new ArrayList<>();
/*      */     
/*      */     try {
/* 1050 */       for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 1051 */         for (int j = 0; j < (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i))).iCoresSize; j++) {
/* 1052 */           if (Game.getCiv(Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getCore(j)).getNumOfProvinces() == 0 && 
/* 1053 */             !tCivs.contains(Integer.valueOf(Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getCore(j)))) {
/* 1054 */             tCivs.add(Integer.valueOf(Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getCore(j)));
/*      */           }
/*      */         }
/*      */       
/*      */       } 
/* 1059 */     } catch (Exception ex) {
/* 1060 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1063 */     return tCivs;
/*      */   }
/*      */   
/*      */   public static int getLiberateCivProvinces(int iCivID, int liberateCivID) {
/* 1067 */     int out = 0;
/*      */     
/* 1069 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 1070 */       if (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).haveACore(liberateCivID)) {
/* 1071 */         out++;
/*      */       }
/*      */     } 
/*      */     
/* 1075 */     return out;
/*      */   }
/*      */   
/*      */   public static long getLiberateCivPopulation(int iCivID, int liberateCivID) {
/* 1079 */     long out = 0L;
/*      */     
/* 1081 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 1082 */       if (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).haveACore(liberateCivID)) {
/* 1083 */         out += Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getPopulationTotal();
/*      */       }
/*      */     } 
/*      */     
/* 1087 */     return out;
/*      */   }
/*      */   
/*      */   public static int getLiberateCivEconomy(int iCivID, int liberateCivID) {
/* 1091 */     int out = 0;
/*      */     
/* 1093 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 1094 */       if (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).haveACore(liberateCivID)) {
/* 1095 */         out = (int)(out + Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getEconomyWithBonuses());
/*      */       }
/*      */     } 
/*      */     
/* 1099 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void moveAllArmiesToOwnTerritory(int civID) {
/* 1105 */     if (Game.getCiv(civID).getNumOfProvinces() > 0 && 
/* 1106 */       SteamMultiManager.isHost())
/* 1107 */       for (int i = (Game.getCiv(civID)).iArmyPositionSize - 1; i >= 0; i--) {
/* 1108 */         if (!MoveUnits.isFriendlyProvince_OrAtWAr(civID, Game.getCiv(civID).getArmyPosition(i))) {
/* 1109 */           int id = Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getArmyKeyID(Game.getCiv(civID).getArmyPositionKey(i), civID);
/*      */           
/* 1111 */           if (id >= 0) {
/* 1112 */             if ((Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getArmy(id)).inMovement) {
/* 1113 */               Game.getCiv(civID).removeMove(Game.getCiv(civID).getArmyPositionKey(i));
/*      */             }
/*      */             
/* 1116 */             int bestID = 0;
/* 1117 */             float bestDistance = Game.getDistanceFromProvinceToProvince(Game.getCiv(civID).getArmyPosition(i), Game.getCiv(civID).getProvinceID(0));
/*      */             
/* 1119 */             for (int j = 1; j < Game.getCiv(civID).getNumOfProvinces(); j++) {
/* 1120 */               if (!Game.getProvince(Game.getCiv(civID).getProvinceID(j)).isOccupied() && !Game.getProvinceData4(Game.getCiv(civID).getProvinceID(j)).isUnderSiege()) {
/* 1121 */                 float tDistance = Game.getDistanceFromProvinceToProvince(Game.getCiv(civID).getArmyPosition(i), Game.getCiv(civID).getProvinceID(j));
/*      */                 
/* 1123 */                 if (bestDistance > tDistance) {
/* 1124 */                   bestDistance = tDistance;
/* 1125 */                   bestID = j;
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */             
/* 1130 */             ArmyDivision extraRegroup = Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getArmy(Game.getCiv(civID).getArmyPositionKey(i));
/*      */             
/* 1132 */             if (extraRegroup != null) {
/* 1133 */               extraRegroup.inBattle = false;
/* 1134 */               extraRegroup.inRetreat = false;
/* 1135 */               extraRegroup.provinceID = Game.getCiv(civID).getProvinceID(bestID);
/*      */               
/* 1137 */               Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).removeArmy(Game.getCiv(civID).getArmyPositionKey(i));
/* 1138 */               Game.getProvince(Game.getCiv(civID).getProvinceID(bestID)).addArmy(extraRegroup);
/*      */               
/* 1140 */               M_Army_Remove.serializeData(civID, Game.getCiv(civID).getArmyPosition(i), Game.getCiv(civID).getArmyPositionKey(i));
/* 1141 */               M_Army_Add.serializeArmy(extraRegroup);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       }  
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\PeaceTreaty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
