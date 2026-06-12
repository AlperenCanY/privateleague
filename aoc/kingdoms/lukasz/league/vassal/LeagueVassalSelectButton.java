/*    */ package aoc.kingdoms.lukasz.league.vassal;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class LeagueVassalSelectButton extends ButtonDiplomacy {
/*    */   private final int sellerCivID;
/*    */   
/*    */   public LeagueVassalSelectButton(int paramInt1, int paramInt2, int paramInt3) {
/* 12 */     super("Satilacak Vasal: " + LeagueVassalSale.getSelectedVassalName(paramInt1), Images.vassal, 0, 0, paramInt2, paramInt3);
/* 13 */     this.sellerCivID = paramInt1;
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 17 */     LeagueVassalSale.nextVassal(this.sellerCivID);
/* 18 */     Game.menuManager.rebuildInGame_Civ_SavePos();
/*    */   }
/*    */   
/*    */   public int getSFX() {
/* 22 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\vassal\LeagueVassalSelectButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */