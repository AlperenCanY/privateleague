/*    */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class PlayerStats3
/*    */ {
/* 11 */   public List<Integer> prestige = new ArrayList<>();
/* 12 */   public List<Integer> population = new ArrayList<>();
/*    */ 
/*    */ 
/*    */   
/*    */   public final void updateData() {
/* 17 */     addPrestige();
/*    */     
/* 19 */     addPopulation();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void addPopulation() {
/* 25 */     this.population.add(Integer.valueOf((int)Math.ceil(Game.getCiv(Game.player.iCivID).getPopulationTotal())));
/*    */   }
/*    */   
/*    */   public void addPrestige() {
/* 29 */     this.prestige.add(Integer.valueOf((int)Math.ceil(CivilizationRanking.getCivilizationRanking_INFO(Game.player.iCivID))));
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerStats3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */