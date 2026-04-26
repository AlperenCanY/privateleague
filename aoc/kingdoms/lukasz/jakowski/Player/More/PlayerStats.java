/*    */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PlayerStats
/*    */ {
/* 11 */   public long startingPopulation = 0L;
/* 12 */   public float startingEconomy = 0.0F;
/* 13 */   public int startingProvinces = 0;
/*    */   
/* 15 */   public int numOfWars = 0;
/*    */   
/* 17 */   public int recruitedRegiments = 0;
/*    */   
/* 19 */   public int recruitedGenerals = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public final void initStartingData() {
/* 24 */     this.startingPopulation = Game.getCiv(Game.player.iCivID).getPopulationTotal();
/* 25 */     this.startingEconomy = Game.getCiv(Game.player.iCivID).getEconomyTotal();
/* 26 */     this.startingProvinces = Game.getCiv(Game.player.iCivID).getNumOfProvinces();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerStats.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */