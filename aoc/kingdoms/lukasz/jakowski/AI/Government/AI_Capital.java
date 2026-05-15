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


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\AI\Government\AI_Capital.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */