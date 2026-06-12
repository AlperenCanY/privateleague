/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Technology;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Advantages.AI_Advantages;
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Laws.AI_Laws;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_UnlockedTechnology
/*    */ {
/*    */   public static final void unlockedTechnology(int civID, int techID) {
/* 18 */     AI_Advantages.takeAdvantages(civID);
/*    */     
/* 20 */     if (Game.getCiv(civID).getNumOfProvinces() > 0) {
/* 21 */       AI_Laws.adoptNewLaws(civID);
/*    */       
/* 23 */       ArmyManager.upgradeAllArmies(civID);
/*    */       
/* 25 */       AI_SelectTechnology.selectTechnology(civID);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\AI\Technology\AI_UnlockedTechnology.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */