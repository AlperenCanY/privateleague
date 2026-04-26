/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_RelationsDamage {
/*     */   public static void updateRelations_Damage() {
/*     */     try {
/*  17 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_RELATIONS_DAMAGE;
/*     */       
/*  19 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_RELATIONS_DAMAGE) {
/*  20 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*  21 */           updateRelations_Damage(i);
/*     */         }
/*     */       } 
/*  24 */     } catch (Exception ex) {
/*  25 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateRelations_Damage(int civID) {
/*  30 */     if ((Game.getCiv(civID)).diplomacy.iImprovingRelationsSize > 0 && 
/*  31 */       Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_CLEAR_DECREASE_RELATIONS_CHANCE) {
/*  32 */       (Game.getCiv(civID)).diplomacy.clearDamageRelations_AI(civID);
/*     */     }
/*     */ 
/*     */     
/*  36 */     if (Game.aiValuesDiplomacy.AI_DAMAGE_RELATIONS_PRIORITIZE_TRIBAL && Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_DAMAGE_RELATIONS_PRIORITIZE_TRIBAL_CHANCE && 
/*  37 */       !(Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).TRIBAL) {
/*  38 */       boolean added = false;
/*     */       
/*  40 */       for (int i = 0; i < (Game.getCiv(civID)).civNeighbors.civsSize; i++) {
/*  41 */         if ((Game.ideologiesManager.getIdeology(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(civID)).civNeighbors.civs.get(i)).civID).getIdeologyID())).TRIBAL && 
/*  42 */           Game.getCiv(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(civID)).civNeighbors.civs.get(i)).civID).getNumOfProvinces() > 0 && !DiplomacyManager.isAlly(civID, ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(civID)).civNeighbors.civs.get(i)).civID) && 
/*  43 */           Game.getCiv(civID).getResearchedTechnologies() > Game.getCiv(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(civID)).civNeighbors.civs.get(i)).civID).getResearchedTechnologies() && Game.getCiv(civID).getNumOfProvinces() > Game.getCiv(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(civID)).civNeighbors.civs.get(i)).civID).getNumOfProvinces() && 
/*  44 */           (Game.getCiv(civID)).diplomacy.addDamageRelations(civID, ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(civID)).civNeighbors.civs.get(i)).civID)) {
/*  45 */           added = true;
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  52 */       if (added) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  58 */     if ((Game.getCiv(civID)).diplomacy.iDamagingRelationsSize < Game.aiValuesDiplomacy.AI_LIMIT_DECREASING_RELATIONS) {
/*  59 */       float f1; double d; float value; int j, type = Game.oR.nextInt(3);
/*     */       
/*  61 */       switch (type) {
/*     */         case 0:
/*  63 */           f1 = (Game.getCiv(civID)).fTotalIncomePerMonth * Game.aiValuesDiplomacy.AI_DAMAGE_RELATIONS_INCOME_MODIFIER;
/*  64 */           for (i = 1; i < civID; i++) {
/*  65 */             buildScore(civID, i, f1);
/*     */           }
/*     */           
/*  68 */           for (i = civID + 1; i < Game.getCivsSize(); i++) {
/*  69 */             buildScore(civID, i, f1);
/*     */           }
/*     */           break;
/*     */         
/*     */         case 1:
/*  74 */           d = (Game.getCiv(civID)).fManpowerMax * Game.aiValuesDiplomacy.AI_DAMAGE_RELATIONS_MANPOWER_MODIFIER;
/*  75 */           for (j = 1; j < civID; j++) {
/*  76 */             buildScoreManpower(civID, j, d);
/*     */           }
/*     */           
/*  79 */           for (j = civID + 1; j < Game.getCivsSize(); j++) {
/*  80 */             buildScoreManpower(civID, j, d);
/*     */           }
/*     */           break;
/*     */         
/*     */         case 2:
/*  85 */           value = (Game.getCiv(civID)).iRegiments * Game.aiValuesDiplomacy.AI_DAMAGE_RELATIONS_REGIMENTS_MODIFIER;
/*  86 */           for (i = 1; i < civID; i++) {
/*  87 */             buildScoreRegiments(civID, i, value);
/*     */           }
/*     */           
/*  90 */           for (i = civID + 1; i < Game.getCivsSize(); i++) {
/*  91 */             buildScoreRegiments(civID, i, value);
/*     */           }
/*     */           break;
/*     */       } 
/*     */ 
/*     */       
/*  97 */       List<Integer> civs = new ArrayList<>();
/*     */       
/*  99 */       (Game.getCiv(civID)).aiScore = 9.999877E7F;
/*     */       
/* 101 */       for (int i = 0; i < (Game.getCiv(civID)).diplomacy.iVassalsSize; i++) {
/* 102 */         (Game.getCiv(((Vassal)(Game.getCiv(civID)).diplomacy.lVassals.get(i)).c)).aiScore = 9.999997E7F;
/*     */       }
/*     */       int a;
/* 105 */       for (a = Game.aiValuesDiplomacy.AI_DAMAGE_RELATIONS_NUM_TO_CHOOSE_FROM - 1; a >= 0; a--) {
/* 106 */         int bestID = 1;
/*     */         
/* 108 */         for (int k = 2; k < Game.getCivsSize(); k++) {
/* 109 */           if ((Game.getCiv(bestID)).aiScore > (Game.getCiv(k)).aiScore && 
/* 110 */             !(Game.getCiv(civID)).diplomacy.isDamagingRelations(k) && !(Game.getCiv(civID)).diplomacy.isImprovingRelations(k) && (Game.getCiv(civID)).diplomacy.getRelation(k) > GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/* 111 */             bestID = k;
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/* 116 */         if (bestID == civID) {
/*     */           break;
/*     */         }
/* 119 */         if ((Game.getCiv(civID)).diplomacy.isDamagingRelations(bestID) || (Game.getCiv(civID)).diplomacy.isImprovingRelations(bestID) || (Game.getCiv(civID)).diplomacy.getRelation(bestID) < GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/* 120 */           if ((Game.getCiv(bestID)).aiScore == 9.999832E7F) {
/*     */             break;
/*     */           }
/* 123 */           (Game.getCiv(bestID)).aiScore = 9.999832E7F;
/*     */         
/*     */         }
/* 126 */         else if (Game.getCiv(bestID).getNumOfProvinces() > 0 && 
/* 127 */           (Game.getCiv(bestID)).aiScore < 999800.0F) {
/* 128 */           civs.add(Integer.valueOf(bestID));
/* 129 */           (Game.getCiv(bestID)).aiScore = 9.999877E7F;
/*     */         } else {
/*     */           break;
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 140 */       for (a = Math.min(civs.size(), Game.aiValuesDiplomacy.AI_LIMIT_DECREASING_RELATIONS - (Game.getCiv(civID)).diplomacy.iDamagingRelationsSize) - 1; a >= 0; a--) {
/* 141 */         int rand = Game.oR.nextInt(civs.size());
/* 142 */         (Game.getCiv(civID)).diplomacy.addDamageRelations(civID, ((Integer)civs.get(rand)).intValue());
/*     */         
/* 144 */         civs.remove(rand);
/*     */       } 
/*     */       
/* 147 */       civs.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void buildScore(int civID, int civB, float value) {
/* 154 */     if (Game.getCiv(civB).getNumOfProvinces() > 0) {
/* 155 */       if ((Game.getCiv(civB)).fTotalIncomePerMonth < value) {
/* 156 */         (Game.getCiv(civB)).aiScore = Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(civB).getCapitalProvinceID());
/*     */       } else {
/*     */         
/* 159 */         (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */       } 
/*     */     } else {
/*     */       
/* 163 */       (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void buildScoreManpower(int civID, int civB, double value) {
/* 168 */     if (Game.getCiv(civB).getNumOfProvinces() > 0) {
/* 169 */       if ((Game.getCiv(civB)).fManpowerMax < value) {
/* 170 */         (Game.getCiv(civB)).aiScore = Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(civB).getCapitalProvinceID());
/*     */       } else {
/*     */         
/* 173 */         (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */       } 
/*     */     } else {
/*     */       
/* 177 */       (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void buildScoreRegiments(int civID, int civB, float value) {
/* 182 */     if (Game.getCiv(civB).getNumOfProvinces() > 0) {
/* 183 */       if ((Game.getCiv(civB)).iRegiments < value) {
/* 184 */         (Game.getCiv(civB)).aiScore = Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(civB).getCapitalProvinceID());
/*     */       } else {
/*     */         
/* 187 */         (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */       } 
/*     */     } else {
/*     */       
/* 191 */       (Game.getCiv(civB)).aiScore = 999876.0F;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean differentGovernment(int civA, int civB) {
/* 198 */     return (Game.getCiv(civA).getIdeologyID() != Game.getCiv(civB).getIdeologyID());
/*     */   }
/*     */   
/*     */   public static boolean differentReligion(int civA, int civB) {
/* 202 */     return (Game.getCiv(civA).getReligionID() != Game.getCiv(civB).getReligionID());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Diplomacy\AI_RelationsDamage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */