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
/*     */ public class AI_Pacts
/*     */ {
/*     */   public static final void update() {
/*     */     try {
/*  18 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_DIPLOMACY_PACTS;
/*     */       
/*  20 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_DIPLOMACY_PACTS) {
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
/*  35 */     if ((Game.getCiv(civID)).diplomacy.isAtWar()) {
/*     */       return;
/*     */     }
/*     */     
/*  39 */     if ((Game.getCiv(civID)).diplomacy.defensivePact.size() + (Game.getCiv(civID)).diplomacy.nonAggressionPact.size() >= Game.aiValuesDiplomacy.AI_SIGN_PACT_DEFENSIVE_NON_AGGRESSION_LIMIT) {
/*     */       return;
/*     */     }
/*     */     
/*  43 */     if ((Game.getCiv(civID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/*  48 */     if ((Game.getCiv(civID)).civNeighbors.civsSize > 0) {
/*  49 */       Civilization civ = Game.getCiv(civID);
/*     */       
/*  51 */       List<Integer> possibleCivs = new ArrayList<>();
/*     */       
/*  53 */       for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
/*  54 */         if (canSignPact(civID, ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)) {
/*  55 */           possibleCivs.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID));
/*     */         }
/*     */       } 
/*     */       
/*  59 */       if (!possibleCivs.isEmpty()) {
/*  60 */         int bestID = 0;
/*     */         
/*  62 */         for (int j = possibleCivs.size() - 1; j > 0; j--) {
/*  63 */           if (civ.diplomacy.getRelation(((Integer)possibleCivs.get(bestID)).intValue()) < civ.diplomacy.getRelation(((Integer)possibleCivs.get(j)).intValue())) {
/*  64 */             bestID = j;
/*     */           }
/*     */         } 
/*     */         
/*  68 */         if (Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_SIGN_PACT_DEFENSIVE_CHANCE) {
/*  69 */           if (DiplomacyManager.getDefensivePact_Score(civID, ((Integer)possibleCivs.get(bestID)).intValue()) >= 0) {
/*  70 */             DiplomacyManager.offerDefensivePact(civID, ((Integer)possibleCivs.get(bestID)).intValue());
/*     */           
/*     */           }
/*     */         }
/*  74 */         else if (DiplomacyManager.getNonAggression_Score(civID, ((Integer)possibleCivs.get(bestID)).intValue()) >= 0) {
/*  75 */           DiplomacyManager.offerNonAggressionPact(civID, ((Integer)possibleCivs.get(bestID)).intValue());
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canSignPact(int civID, int withCivID) {
/*  83 */     if ((Game.getCiv(civID)).diplomacy.getRelation(withCivID) < Game.aiValuesDiplomacy.AI_SIGN_PACT_MIN_RELATIONS) {
/*  84 */       return false;
/*     */     }
/*     */ 
/*     */     
/*  88 */     if (DiplomacyManager.isAlly_AllianceCheck(civID, withCivID)) {
/*  89 */       return false;
/*     */     }
/*     */ 
/*     */     
/*  93 */     if ((Game.getCiv(civID)).diplomacy.isRival(withCivID) || (Game.getCiv(withCivID)).diplomacy.isRival(civID)) {
/*  94 */       return false;
/*     */     }
/*     */ 
/*     */     
/*  98 */     if ((Game.getCiv(civID)).diplomacy.isDamagingRelations(withCivID)) {
/*  99 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 103 */     if ((Game.getCiv(civID)).diplomacy.haveDefensivePact(withCivID) || (Game.getCiv(civID)).diplomacy.haveNonAggressionPact(withCivID)) {
/* 104 */       return false;
/*     */     }
/*     */     
/* 107 */     if ((Game.getCiv(civID)).aiCivDiplomacy.isPreparingForWarWithCivID(withCivID) || (Game.getCiv(withCivID)).aiCivDiplomacy.isPreparingForWarWithCivID(civID)) {
/* 108 */       return false;
/*     */     }
/*     */     
/* 111 */     if ((Game.getCiv(civID)).aiCivDiplomacy.isPreparingForAllianceWithCivID(withCivID) || (Game.getCiv(withCivID)).aiCivDiplomacy.isPreparingForAllianceWithCivID(civID)) {
/* 112 */       return false;
/*     */     }
/*     */     
/* 115 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Diplomacy\AI_Pacts.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */