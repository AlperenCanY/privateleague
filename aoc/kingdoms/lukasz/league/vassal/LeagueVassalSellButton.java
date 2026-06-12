/*    */ package aoc.kingdoms.lukasz.league.vassal;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class LeagueVassalSellButton extends ButtonDiplomacy {
/*    */   private final int sellerCivID;
/*    */   private final int buyerCivID;
/*    */   
/*    */   public LeagueVassalSellButton(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 13 */     super("Vasali Sat -> " + Game.getCiv(paramInt2).getCivName(), Images.vassal, 0, 0, paramInt3, paramInt4);
/* 14 */     this.sellerCivID = paramInt1;
/* 15 */     this.buyerCivID = paramInt2;
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 19 */     if (LeagueVassalSale.requestSellSelectedVassal(this.sellerCivID, this.buyerCivID)) {
/* 20 */       Game.menuManager.rebuildInGame_Civ_SavePos();
/*    */     }
/*    */   }
/*    */   
/*    */   public int getSFX() {
/* 25 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\vassal\LeagueVassalSellButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */