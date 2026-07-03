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
/*    */ public final class Contract
/*    */ {
/*    */   public final int sellerCivID;
/*    */   public final int buyerCivID;
/*    */   public final int oilPerMonth;
/*    */   public final int goldPerMonth;
/*    */   
/*    */   public Contract(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 43 */     this.sellerCivID = paramInt1;
/* 44 */     this.buyerCivID = paramInt2;
/* 45 */     this.oilPerMonth = Math.max(1, paramInt3);
/* 46 */     this.goldPerMonth = Math.max(1, paramInt4);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\resources\LeagueResourceMarketManager$Contract.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */