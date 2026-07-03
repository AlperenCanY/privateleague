/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Laws;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Government.AI_Capital;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.map.LawsManager;
/*    */ 
/*    */ public class AI_Laws
/*    */ {
/*    */   public static final void adoptNewLaws(int civID) {
/* 11 */     AI_Capital.checkCapital(civID);
/*    */     
/* 13 */     if ((Game.getCiv(civID)).fLegacy < GameValues.laws.LAW_ADAPT_REFORM_COST_LEGACY_POINTS) {
/*    */       return;
/*    */     }
/*    */     
/* 17 */     if ((Game.getCiv(civID)).fGold < GameValues.laws.LAW_ADAPT_REFORM_COST_GOLD) {
/*    */       return;
/*    */     }
/*    */     
/* 21 */     for (int i = 0; i < LawsManager.iLawsSize; i++) {
/* 22 */       if (((Integer)(Game.getCiv(civID)).laws.get(i)).intValue() + 1 < ((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID.length && 
/* 23 */         !adoptNewLaw(civID, i)) {
/* 24 */         if ((Game.getCiv(civID)).fLegacy < GameValues.laws.LAW_ADAPT_REFORM_COST_LEGACY_POINTS) {
/*    */           return;
/*    */         }
/*    */         
/* 28 */         if ((Game.getCiv(civID)).fGold < GameValues.laws.LAW_ADAPT_REFORM_COST_GOLD) {
/*    */           return;
/*    */         }
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean adoptNewLaw(int civID, int lawID) {
/* 37 */     for (int j = ((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredTechID.length - 1; j > ((Integer)(Game.getCiv(civID)).laws.get(lawID)).intValue(); ) {
/* 38 */       if (!Game.getCiv(civID).getTechResearched(((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredTechID[j]) || (
/* 39 */         ((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredGovernmentID != null && 
/* 40 */         ((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredGovernmentID[j] >= 0 && ((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredGovernmentID[j] != Game.getCiv(civID).getIdeologyID())) {
/*    */         j--;
/*    */         
/*    */         continue;
/*    */       } 
/* 45 */       return LawsManager.adoptReform(civID, lawID, j);
/*    */     } 
/*    */ 
/*    */     
/* 49 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\AI\Laws\AI_Laws.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */