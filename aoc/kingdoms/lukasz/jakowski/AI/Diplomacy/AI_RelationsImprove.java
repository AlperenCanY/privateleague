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
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_RelationsImprove {
/*     */   public static void updateRelations_Improve() {
/*     */     try {
/*  18 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_RELATIONS;
/*     */       
/*  20 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_RELATIONS) {
/*  21 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*  22 */           updateRelations_Improve(i);
/*     */         }
/*     */       } 
/*  25 */     } catch (Exception ex) {
/*  26 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   public static void updateRelations_Improve(int civID) {
/*     */     int j;
/*  31 */     Civilization civ = Game.getCiv(civID);
/*     */     
/*  33 */     if (civ.diplomacy.iImprovingRelationsSize > 0) {
/*  34 */       if (Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_CLEAR_IMPROVE_RELATIONS_CHANCE) {
/*  35 */         civ.diplomacy.clearImproveRelations_AI(civID);
/*     */       }
/*     */       
/*  38 */       if (civ.diplomacy.iImprovingRelationsSize >= Game.aiValuesDiplomacy.AI_LIMIT_IMPROVING_RELATIONS) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/*  43 */     for (int i = 0; i < civ.diplomacy.iVassalsSize; i++) {
/*  44 */       if (civ.diplomacy.getRelation(((Vassal)civ.diplomacy.lVassals.get(i)).c) < Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_WITH_VASSAL_IF_RELATIONS_BELOW) {
/*  45 */         addImproveRelations(civID, ((Vassal)civ.diplomacy.lVassals.get(i)).c);
/*     */       }
/*     */     } 
/*     */     
/*  49 */     List<Integer> civs = new ArrayList<>();
/*     */     
/*  51 */     if (Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_NEIGHBORS_OF_NEIGHBORS) {
/*     */       
/*  53 */       for (int k = 0; k < civ.civNeighbors.civsSize; k++) {
/*  54 */         Civilization civJ = Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(k)).civID);
/*     */         
/*  56 */         for (int m = 0; m < civJ.civNeighbors.civsSize; m++) {
/*  57 */           if (Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civJ.civNeighbors.civs.get(m)).civID).getNumOfProvinces() > 0 && 
/*  58 */             !civs.contains(civJ.civNeighbors.civs.get(m)) && ((CivilizationsNeighbors.CivNeighbor)civJ.civNeighbors.civs.get(m)).civID != civID && canBeAdded(civID, ((CivilizationsNeighbors.CivNeighbor)civJ.civNeighbors.civs.get(m)).civID)) {
/*  59 */             civs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civJ.civNeighbors.civs.get(m)).civID));
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*  65 */       if (!civs.isEmpty()) {
/*  66 */         for (int m = Math.min(civs.size(), Game.aiValuesDiplomacy.AI_LIMIT_IMPROVING_RELATIONS - civ.diplomacy.iImprovingRelationsSize) - 1; m >= 0; m--) {
/*  67 */           int rand = Game.oR.nextInt(civs.size());
/*  68 */           addImproveRelations(civID, ((Integer)civs.get(rand)).intValue());
/*     */           
/*  70 */           civs.remove(rand);
/*     */         } 
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*     */     
/*  78 */     int type = Game.oR.nextInt(3);
/*     */     
/*  80 */     float randDistanceScore = Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_DISTANCE_SCORE + Game.oR.nextInt(Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_DISTANCE_SCORE_RANDOM) / 100.0F;
/*  81 */     float randSecondScore = Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_SECOND_SCORE + Game.oR.nextInt(Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_SECOND_SCORE_RANDOM) / 100.0F;
/*     */     
/*  83 */     switch (type) {
/*     */       case 0:
/*  85 */         for (j = 1; j < civID; j++) {
/*  86 */           buildScore(civID, j, randDistanceScore, randSecondScore);
/*     */         }
/*     */         
/*  89 */         for (j = civID + 1; j < Game.getCivsSize(); j++) {
/*  90 */           buildScore(civID, j, randDistanceScore, randSecondScore);
/*     */         }
/*     */         break;
/*     */       
/*     */       case 1:
/*  95 */         for (j = 1; j < civID; j++) {
/*  96 */           buildScoreManpower(civID, j, randDistanceScore, randSecondScore);
/*     */         }
/*     */         
/*  99 */         for (j = civID + 1; j < Game.getCivsSize(); j++) {
/* 100 */           buildScoreManpower(civID, j, randDistanceScore, randSecondScore);
/*     */         }
/*     */         break;
/*     */       
/*     */       case 2:
/* 105 */         for (j = 1; j < civID; j++) {
/* 106 */           buildScoreNumOfProvinces(civID, j, randDistanceScore, randSecondScore);
/*     */         }
/*     */         
/* 109 */         for (j = civID + 1; j < Game.getCivsSize(); j++) {
/* 110 */           buildScoreNumOfProvinces(civID, j, randDistanceScore, randSecondScore);
/*     */         }
/*     */         break;
/*     */     } 
/*     */ 
/*     */     
/* 116 */     civ.aiScore = 9.999877E7F;
/*     */     int a;
/* 118 */     for (a = (Game.aiValuesDiplomacy.AI_LIMIT_IMPROVING_RELATIONS - civ.diplomacy.iImprovingRelationsSize) * 2 - 1; a >= 0; a--) {
/* 119 */       int bestID = 1;
/*     */       
/* 121 */       for (int k = 2; k < Game.getCivsSize(); k++) {
/* 122 */         if ((Game.getCiv(bestID)).aiScore > (Game.getCiv(k)).aiScore && 
/* 123 */           !civ.diplomacy.isRival(k) && !civ.diplomacy.isDamagingRelations(k) && !civ.diplomacy.isImprovingRelations(k) && civ.diplomacy.getRelation(k) < GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX) {
/* 124 */           bestID = k;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 129 */       if (bestID == civID) {
/*     */         break;
/*     */       }
/* 132 */       if (civ.diplomacy.isRival(bestID) || civ.diplomacy.isDamagingRelations(bestID) || civ.diplomacy.isImprovingRelations(bestID)) {
/* 133 */         if ((Game.getCiv(bestID)).aiScore == 9.999832E7F) {
/*     */           break;
/*     */         }
/* 136 */         (Game.getCiv(bestID)).aiScore = 9.999832E7F;
/*     */       
/*     */       }
/* 139 */       else if (Game.getCiv(bestID).getNumOfProvinces() > 0) {
/* 140 */         civs.add(Integer.valueOf(bestID));
/* 141 */         (Game.getCiv(bestID)).aiScore = 9.999877E7F;
/*     */       } else {
/*     */         break;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 148 */     if (Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_BEST_CIVS_RANDOMLY) {
/* 149 */       for (a = Math.min(civs.size(), Game.aiValuesDiplomacy.AI_LIMIT_IMPROVING_RELATIONS - civ.diplomacy.iImprovingRelationsSize) - 1; a >= 0; a--) {
/* 150 */         type = Game.oR.nextInt(civs.size());
/* 151 */         addImproveRelations(civID, ((Integer)civs.get(type)).intValue());
/*     */         
/* 153 */         civs.remove(type);
/*     */       } 
/*     */     } else {
/*     */       
/* 157 */       for (a = 0; a < Math.min(civs.size(), Game.aiValuesDiplomacy.AI_LIMIT_IMPROVING_RELATIONS - civ.diplomacy.iImprovingRelationsSize); a++) {
/* 158 */         addImproveRelations(civID, ((Integer)civs.get(a)).intValue());
/*     */       }
/*     */     } 
/*     */     
/* 162 */     civs.clear();
/*     */   }
/*     */   
/*     */   public static final void addImproveRelations(int civID, int withCivID) {
/* 166 */     (Game.getCiv(civID)).diplomacy.addImproveRelations(civID, withCivID);
/*     */     
/* 168 */     if (Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_SEND_GIFT_CHANCE) {
/* 169 */       DiplomacyManager.giftGold(civID, withCivID, Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_SEND_GIFT_CLICKS + Game.oR.nextInt(Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_SEND_GIFT_CLICKS_RANDOM));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void buildScore(int civID, int civB, float randDistanceScore, float randSecondScore) {
/* 176 */     if (Game.getCiv(civB).getNumOfProvinces() > 0) {
/* 177 */       (Game.getCiv(civB))
/*     */ 
/*     */         
/* 180 */         .aiScore = randDistanceScore * Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(civB).getCapitalProvinceID()) + (randSecondScore + (differentReligion(civID, civB) ? Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_DISTANCE_SCORE_EXTRA_DIFFERENT_RELIGION : 0.0F)) * (1.0F - Math.min((Game.getCiv(civID)).fTotalIncomePerMonth, (Game.getCiv(civB)).fTotalIncomePerMonth) / Math.max((Game.getCiv(civID)).fTotalIncomePerMonth, (Game.getCiv(civB)).fTotalIncomePerMonth));
/*     */     } else {
/*     */       
/* 183 */       (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void buildScoreNumOfProvinces(int civID, int civB, float randDistanceScore, float randSecondScore) {
/* 188 */     if (Game.getCiv(civB).getNumOfProvinces() > 0) {
/* 189 */       (Game.getCiv(civB))
/*     */ 
/*     */         
/* 192 */         .aiScore = randDistanceScore * Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(civB).getCapitalProvinceID()) + (randSecondScore + (differentReligion(civID, civB) ? Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_DISTANCE_SCORE_EXTRA_DIFFERENT_RELIGION : 0.0F)) * (1.0F - Math.min(Game.getCiv(civID).getNumOfProvinces(), Game.getCiv(civB).getNumOfProvinces()) / Math.max(Game.getCiv(civID).getNumOfProvinces(), Game.getCiv(civB).getNumOfProvinces()));
/*     */     } else {
/*     */       
/* 195 */       (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void buildScoreManpower(int civID, int civB, float randDistanceScore, float randSecondScore) {
/* 200 */     if (Game.getCiv(civB).getNumOfProvinces() > 0) {
/* 201 */       (Game.getCiv(civB))
/*     */ 
/*     */         
/* 204 */         .aiScore = (float)((randDistanceScore * Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(civB).getCapitalProvinceID())) + (randSecondScore + (differentReligion(civID, civB) ? Game.aiValuesDiplomacy.AI_IMPROVE_RELATIONS_DISTANCE_SCORE_EXTRA_DIFFERENT_RELIGION : 0.0F)) * (1.0D - Math.min((Game.getCiv(civID)).fManpowerMax, (Game.getCiv(civB)).fManpowerMax) / (float)Math.max((Game.getCiv(civID)).fManpowerMax, (Game.getCiv(civB)).fManpowerMax)));
/*     */     } else {
/*     */       
/* 207 */       (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean canBeAdded(int civID, int civB) {
/* 214 */     return (!(Game.getCiv(civID)).diplomacy.isRival(civB) && !(Game.getCiv(civID)).diplomacy.isDamagingRelations(civB) && !(Game.getCiv(civID)).diplomacy.isImprovingRelations(civB) && !DiplomacyManager.isAtWar(civID, civB) && (Game.getCiv(civID)).diplomacy.getRelation(civB) < GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX);
/*     */   }
/*     */   
/*     */   public static boolean differentGovernment(int civA, int civB) {
/* 218 */     return (Game.getCiv(civA).getIdeologyID() != Game.getCiv(civB).getIdeologyID());
/*     */   }
/*     */   
/*     */   public static boolean differentReligion(int civA, int civB) {
/* 222 */     return (Game.getCiv(civA).getReligionID() != Game.getCiv(civB).getReligionID());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Diplomacy\AI_RelationsImprove.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */