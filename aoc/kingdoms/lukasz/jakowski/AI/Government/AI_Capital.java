/*   */ package aoc.kingdoms.lukasz.jakowski.AI.Government;
/*   */ 
/*   */ import aoc.kingdoms.lukasz.jakowski.Game;
/*   */ 
/*   */ public class AI_Capital
/*   */ {
/*   */   public static void checkCapital(int civID) {
/* 8 */     if (Game.getCiv(civID).getCapitalProvinceID() < 0 || Game.getProvince(Game.getCiv(civID).getCapitalProvinceID()).getCivID() != civID)
/* 9 */       Game.getCiv(civID).moveCapital_ToLargestProvince(); 
/*   */   }
/*   */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Government\AI_Capital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */