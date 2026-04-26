/*    */ package aoc.kingdoms.lukasz.jakowski.AI;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_Budget
/*    */ {
/* 15 */   public List<AI_BudgetDefault> tx = new ArrayList<>();
/*    */   
/* 17 */   public List<AI_BudgetDefault> a = new ArrayList<>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final void updateBudget() {
/*    */     try {
/* 28 */       if (Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_BUDGET_DEFAULT == 0) {
/* 29 */         int i; for (i = this.tx.size() - 1; i >= 0; i--) {
/* 30 */           if (Game_Calendar.TURN_ID > ((AI_BudgetDefault)this.tx.get(i)).t) {
/* 31 */             Game.getCiv(((AI_BudgetDefault)this.tx.get(i)).c).updateTaxationLevel(1);
/* 32 */             this.tx.remove(i);
/*    */           } 
/*    */         } 
/*    */         
/* 36 */         for (i = this.a.size() - 1; i >= 0; i--) {
/* 37 */           if (Game_Calendar.TURN_ID > ((AI_BudgetDefault)this.a.get(i)).t) {
/* 38 */             if (!(Game.getCiv(((AI_BudgetDefault)this.a.get(i)).c)).diplomacy.isAtWar()) {
/* 39 */               Game.getCiv(((AI_BudgetDefault)this.a.get(i)).c).updateMilitaryLevel(Math.max(1, Game.getCiv(((AI_BudgetDefault)this.a.get(i)).c).getMilitaryLevel()));
/*    */             }
/*    */             
/* 42 */             this.a.remove(i);
/*    */           } 
/*    */         } 
/*    */       } 
/* 46 */     } catch (Exception ex) {
/* 47 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/*    */     try {
/* 51 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_BUDGET;
/*    */       
/* 53 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_BUDGET) {
/* 54 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/* 55 */           updateBudget(i);
/*    */         }
/*    */       } 
/* 58 */     } catch (Exception ex) {
/* 59 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void updateBudget(int civID) {
/* 64 */     if (Game.oR.nextInt(100) < Game.aiValuesArmies.CHANGE_BATTLE_TACTICS_CHANCE) {
/* 65 */       Game.getCiv(civID).setBattleTacticsID(Game.oR.nextInt(GameValues.battleTactics.BATTLE_TACTICS.length));
/*    */     }
/*    */     
/* 68 */     if (Game.getProvince(Game.getCiv(civID).getCapitalProvinceID()).getRevulutionaryRisk() > Game.aiValues.BUDGET_DECREASE_TAXATION_IF_UNREST_IN_CAPITAL_OVER) {
/* 69 */       Game.getCiv(civID).updateTaxationLevel(0);
/* 70 */       this.tx.add(new AI_BudgetDefault(civID, Game_Calendar.TURN_ID + Game.aiValues.BUDGET_DECREASE_TAXATION_TURNS_MIN + Game.oR.nextInt(Game.aiValues.BUDGET_DECREASE_TAXATION_TURNS_RANDOM)));
/*    */     
/*    */     }
/* 73 */     else if (Game.oR.nextInt(100) < Game.aiValues.BUDGET_INCREASE_TAXATION_CHANCE && (Game.getCiv(civID)).civStability_LostFrom100 <= Game.aiValues.BUDGET_INCREASE_TAXATION_IF_STABILITY_BELOW && 
/* 74 */       Game.getProvince(Game.getCiv(civID).getCapitalProvinceID()).getRevulutionaryRisk() < Game.aiValues.BUDGET_INCREASE_TAXATION_IF_UNREST_IN_CAPITAL_BELOW) {
/* 75 */       Game.getCiv(civID).updateTaxationLevel(2);
/* 76 */       this.tx.add(new AI_BudgetDefault(civID, Game_Calendar.TURN_ID + Game.aiValues.BUDGET_INCREASE_TAXATION_TURNS_MIN + Game.oR.nextInt(Game.aiValues.BUDGET_INCREASE_TAXATION_TURNS_RANDOM)));
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 81 */     if (!(Game.getCiv(civID)).diplomacy.isAtWar() && (Game.getCiv(civID)).aiCivDiplomacy.w.isEmpty() && Game.oR.nextInt(100) < Game.aiValues.BUDGET_DECREASE_MILITARY_CHANCE) {
/* 82 */       Game.getCiv(civID).updateMilitaryLevel(0);
/* 83 */       this.a.add(new AI_BudgetDefault(civID, Game_Calendar.TURN_ID + Game.aiValues.BUDGET_DECREASE_MILITARY_TURNS_MIN + Game.oR.nextInt(Game.aiValues.BUDGET_DECREASE_MILITARY_TURNS_RANDOM)));
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void updateMilitaryLevel_War(int civID, int civB, int regimentsA, int regimentsB) {
/* 90 */     if (M_Players.isPlayer(civID)) {
/*    */       return;
/*    */     }
/*    */     
/* 94 */     if (Game.getCiv(civB).getArmyRegimentSize() / Game.getCiv(civID).getArmyRegimentSize() > GameValues.war.AI_MAX_MILITARY_LEVEL_IF_REGIMENTS_RATIO_OVER || regimentsB / regimentsA > GameValues.war.AI_MAX_MILITARY_LEVEL_IF_REGIMENTS_RATIO_OVER)
/*    */     {
/*    */       
/* 97 */       Game.getCiv(civID).updateMilitaryLevel(GameValues.war.AI_AT_WAR_MAX_MILITARY_LEVEL);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_Budget.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */