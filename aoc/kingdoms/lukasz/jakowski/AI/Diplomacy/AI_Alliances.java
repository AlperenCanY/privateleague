/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_Alliances
/*     */ {
/*     */   public static final void update() {
/*     */     try {
/*  18 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_DIPLOMACY_ALLIANCES;
/*     */       
/*  20 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_DIPLOMACY_ALLIANCES) {
/*  21 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*  22 */           update(i);
/*     */         }
/*     */       } 
/*  25 */     } catch (Exception ex) {
/*  26 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void update(int civID) {
/*  31 */     if (Game.getCiv(civID).getPuppetOfCivID() != civID) {
/*     */       return;
/*     */     }
/*     */     
/*  35 */     Civilization civ = Game.getCiv(civID);
/*     */     
/*  37 */     if (civ.diplomacy.alliance.isEmpty()) {
/*  38 */       findAlly(civID);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void findAlly(int civID) {
/*     */     try {
/*  44 */       (Game.getCiv(civID)).diplomacy.updateAlliance_ConqueredProvinces(civID);
/*     */       
/*  46 */       if ((Game.getCiv(civID)).diplomacy.alliance.size() + (Game.getCiv(civID)).aiCivDiplomacy.p.size() >= DiplomacyManager.getMaxNumberOfAlliances(civID)) {
/*  47 */         (Game.getCiv(civID)).aiCivDiplomacy.clearPrepareForAlliance();
/*     */       }
/*     */       
/*  50 */       if (!(Game.getCiv(civID)).aiCivDiplomacy.p.isEmpty()) {
/*  51 */         for (int i = (Game.getCiv(civID)).aiCivDiplomacy.p.size() - 1; i >= 0; i--) {
/*  52 */           if (!canBeAlly(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.p.get(i)).c)) {
/*  53 */             (Game.getCiv(civID)).aiCivDiplomacy.p.remove(i);
/*     */           }
/*  55 */           else if (((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.p.get(i)).t < Game_Calendar.TURN_ID) {
/*  56 */             (Game.getCiv(civID)).aiCivDiplomacy.p.remove(i);
/*     */           }
/*  58 */           else if (DiplomacyManager.isAlly_AllianceCheck(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.p.get(i)).c)) {
/*  59 */             (Game.getCiv(civID)).aiCivDiplomacy.p.remove(i);
/*     */           }
/*  61 */           else if (!canBeAlly(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.p.get(i)).c)) {
/*  62 */             (Game.getCiv(civID)).aiCivDiplomacy.p.remove(i);
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/*  67 */       if (!(Game.getCiv(civID)).aiCivDiplomacy.p.isEmpty()) {
/*  68 */         if ((Game.getCiv(civID)).fDiplomacy >= GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST) {
/*  69 */           for (int j = (Game.getCiv(civID)).aiCivDiplomacy.p.size() - 1; j >= 0; j--) {
/*  70 */             sendAllianceProposal(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.p.get(j)).c);
/*     */           }
/*     */         }
/*     */         
/*  74 */         for (int i = (Game.getCiv(civID)).aiCivDiplomacy.p.size() - 1; i >= 0; i--) {
/*  75 */           (Game.getCiv(civID)).diplomacy.addImproveRelations(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.p.get(i)).c);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/*  80 */       if ((Game.getCiv(civID)).diplomacy.alliance.size() + (Game.getCiv(civID)).aiCivDiplomacy.p.size() < DiplomacyManager.getMaxNumberOfAlliances(civID)) {
/*  81 */         Civilization civ = Game.getCiv(civID);
/*     */         
/*  83 */         List<Integer> possibleCivs = new ArrayList<>();
/*     */         
/*  85 */         boolean addThirdLine = (Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_ALLIANCE_NEIGH_OF_NEIGH_OF_NEIGH_CHANCE);
/*     */         
/*  87 */         for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
/*  88 */           int neighID = ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID;
/*     */           
/*  90 */           if (!possibleCivs.contains(Integer.valueOf(neighID)) && canBeAlly(civID, neighID) && neighID != civID) {
/*  91 */             possibleCivs.add(Integer.valueOf(neighID));
/*     */           }
/*     */           
/*  94 */           for (int j = 0; j < (Game.getCiv(neighID)).civNeighbors.civsSize; j++) {
/*  95 */             if (!possibleCivs.contains(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighID)).civNeighbors.civs.get(j)).civID)) && canBeAlly(civID, ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighID)).civNeighbors.civs.get(j)).civID) && ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighID)).civNeighbors.civs.get(j)).civID != civID) {
/*  96 */               possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighID)).civNeighbors.civs.get(j)).civID));
/*     */             }
/*     */             
/*  99 */             if (addThirdLine) {
/* 100 */               int neigh2 = ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neighID)).civNeighbors.civs.get(j)).civID;
/*     */               
/* 102 */               for (int k = 0; k < (Game.getCiv(neigh2)).civNeighbors.civsSize; k++) {
/* 103 */                 if (!possibleCivs.contains(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neigh2)).civNeighbors.civs.get(k)).civID)) && canBeAlly(civID, ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neigh2)).civNeighbors.civs.get(k)).civID) && ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neigh2)).civNeighbors.civs.get(k)).civID != civID) {
/* 104 */                   possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(neigh2)).civNeighbors.civs.get(k)).civID));
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 113 */         if (!possibleCivs.isEmpty()) {
/* 114 */           int allyID = findBestAlly(civID, possibleCivs);
/*     */           
/* 116 */           (Game.getCiv(civID)).diplomacy.addImproveRelations(civID, ((Integer)possibleCivs.get(allyID)).intValue());
/*     */           
/* 118 */           (Game.getCiv(civID)).aiCivDiplomacy.addPrepareForAlliance(((Integer)possibleCivs.get(allyID)).intValue());
/*     */           
/* 120 */           sendAllianceProposal(civID, ((Integer)possibleCivs.get(allyID)).intValue());
/*     */         } 
/*     */       } 
/* 123 */     } catch (Exception ex) {
/* 124 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean canBeAlly(int civID, int allyID) {
/* 129 */     if (Game.getCiv(allyID).getPuppetOfCivID() != allyID) {
/* 130 */       return false;
/*     */     }
/*     */     
/* 133 */     return (!(Game.getCiv(civID)).diplomacy.isRival(allyID) && 
/* 134 */       !(Game.getCiv(allyID)).diplomacy.isRival(civID) && 
/*     */       
/* 136 */       !(Game.getCiv(civID)).aiCivDiplomacy.isPreparingForWarWithCivID(allyID) && 
/* 137 */       !(Game.getCiv(allyID)).aiCivDiplomacy.isPreparingForWarWithCivID(civID) && 
/*     */       
/* 139 */       (Game.getCiv(allyID)).diplomacy.alliance.size() < DiplomacyManager.getMaxNumberOfAlliances(allyID) && 
/* 140 */       !(Game.getCiv(allyID)).diplomacy.haveAlliance(civID) && 
/*     */       
/* 142 */       Game.getCiv(allyID).getNumOfProvinces() > 0 && 
/*     */       
/* 144 */       !DiplomacyManager.isAtWar(civID, allyID) && (!Game.ENABLE_CALL_VASSALS || (
/*     */       
/* 146 */       Game.getCiv(civID).getPuppetOfCivID() != allyID && Game.getCiv(allyID).getPuppetOfCivID() != civID)));
/*     */   }
/*     */ 
/*     */   
/*     */   public static int findBestAlly(int civID, List<Integer> possibleCivs) {
/* 151 */     int bestID = 0;
/*     */     
/* 153 */     float bestScore = findAllyScore(civID, ((Integer)possibleCivs.get(bestID)).intValue());
/* 154 */     float checkCivScore = 0.0F;
/*     */     
/* 156 */     for (int i = possibleCivs.size() - 1; i > 0; i--) {
/* 157 */       checkCivScore = findAllyScore(civID, ((Integer)possibleCivs.get(i)).intValue());
/*     */       
/* 159 */       if (checkCivScore > bestScore) {
/* 160 */         bestID = i;
/* 161 */         bestScore = checkCivScore;
/*     */       } 
/*     */     } 
/*     */     
/* 165 */     return bestID;
/*     */   }
/*     */   
/*     */   public static float findAllyScore(int civID, int allyCivID) {
/* 169 */     float out = 100.0F;
/*     */     
/* 171 */     if (Game.getCiv(civID).getCapitalProvinceID() >= 0 && Game.getCiv(allyCivID).getCapitalProvinceID() >= 0) {
/* 172 */       out += (1.0F - Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(allyCivID).getCapitalProvinceID())) * Game.aiValuesDiplomacy.AI_ALLY_SCORE_DISTANCE;
/*     */     }
/*     */     
/* 175 */     if (Game.getCiv(civID).getReligionID() == Game.getCiv(allyCivID).getReligionID()) {
/* 176 */       out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_RELIGION_THE_SAME;
/*     */     }
/* 178 */     else if ((Game.religionManager.getReligion(Game.getCiv(civID).getReligionID())).ReligionGroupID == (Game.religionManager.getReligion(Game.getCiv(allyCivID).getReligionID())).ReligionGroupID) {
/* 179 */       out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_RELIGION_THE_SAME_GROUP;
/*     */     } else {
/*     */       
/* 182 */       out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_RELIGION_DIFFERENT_GROUP;
/*     */     } 
/*     */     
/* 185 */     out += (Game.getCiv(civID)).diplomacy.getRelation(allyCivID) / 100.0F * Game.aiValuesDiplomacy.AI_ALLY_SCORE_RELATIONS;
/*     */     
/* 187 */     if (Game.getCiv(civID).getIdeologyID() == Game.getCiv(allyCivID).getIdeologyID()) {
/* 188 */       out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_GOVERNMENT_THE_SAME;
/*     */     }
/* 190 */     else if ((Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).GOV_GROUP_ID == (Game.ideologiesManager.getIdeology(Game.getCiv(allyCivID).getIdeologyID())).GOV_GROUP_ID) {
/* 191 */       out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_GOVERNMENT_THE_SAME_GROUP;
/*     */     } else {
/*     */       
/* 194 */       out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_GOVERNMENT_DIFFERENT_GROUP;
/*     */     } 
/*     */     
/* 197 */     if (Game.aiValuesDiplomacy.AI_ALLY_SCORE_RANK_SCORE > 0.0F) {
/* 198 */       if ((Game.getCiv(civID)).iCivRankScore > (Game.getCiv(allyCivID)).iCivRankScore) {
/* 199 */         out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_RANK_SCORE * (Game.getCiv(allyCivID)).iCivRankScore / (Game.getCiv(civID)).iCivRankScore;
/*     */       } else {
/*     */         
/* 202 */         out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_RANK_SCORE * (Game.getCiv(civID)).iCivRankScore / (Game.getCiv(allyCivID)).iCivRankScore;
/*     */       } 
/*     */     }
/*     */     
/* 206 */     if (Game.aiValuesDiplomacy.AI_ALLY_SCORE_HAVE_THE_SAME_RIVAL > 0.0F && 
/* 207 */       (Game.getCiv(civID)).diplomacy.haveTheSameRival(civID, allyCivID)) {
/* 208 */       out += Game.aiValuesDiplomacy.AI_ALLY_SCORE_HAVE_THE_SAME_RIVAL;
/*     */     }
/*     */ 
/*     */     
/* 212 */     return out;
/*     */   }
/*     */   
/*     */   public static boolean sendAllianceProposal(int civID, int allyCivID) {
/* 216 */     if ((Game.getCiv(civID)).fDiplomacy >= GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST && 
/* 217 */       DiplomacyManager.getAlliance_Score(civID, allyCivID) >= 0) {
/* 218 */       DiplomacyManager.offerAlliance(civID, allyCivID);
/* 219 */       return true;
/*     */     } 
/*     */ 
/*     */     
/* 223 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Diplomacy\AI_Alliances.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */