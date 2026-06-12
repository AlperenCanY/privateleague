/*    */ package aoc.kingdoms.lukasz.league.resources;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Offer
/*    */ {
/*    */   public final int sellerCivID;
/*    */   public int quantity;
/*    */   public int oilPerMonth;
/*    */   public int goldPerMonth;
/*    */   
/*    */   public Offer(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 29 */     this.sellerCivID = paramInt1;
/* 30 */     this.quantity = Math.max(1, paramInt2);
/* 31 */     this.oilPerMonth = Math.max(1, paramInt3);
/* 32 */     this.goldPerMonth = Math.max(1, paramInt4);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\resources\LeagueResourceMarketManager$Offer.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */