/*    */ package aoc.kingdoms.lukasz.league.vassal;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_AnnexVassal;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class LeagueVassalAnnexButton extends ButtonDiplomacy {
/*    */   private final int lordCivID;
/*    */   private final int vassalCivID;
/*    */   
/*    */   public LeagueVassalAnnexButton(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 14 */     super("Annex Vasal", Images.vassalBig, 0, 0, paramInt3, paramInt4);
/* 15 */     this.lordCivID = paramInt1;
/* 16 */     this.vassalCivID = paramInt2;
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 20 */     if (M_AnnexVassal.applyAnnexVassal(this.lordCivID, this.vassalCivID, false)) {
/* 21 */       Game.menuManager.rebuildInGame_Civ_SavePos();
/*    */     }
/*    */   }
/*    */   
/*    */   public int getSFX() {
/* 26 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\vassal\LeagueVassalAnnexButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */