/*    */ package aoc.kingdoms.lukasz.league.vassal;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*    */ import java.util.List;
/*    */ 
/*    */ public class LeagueVassalSaleButtons {
/*    */   public static void inject(List<MenuElement> paramList, int paramInt1, int paramInt2) {
/*    */     try {
/* 11 */       int i = Game.player.iCivID;
/* 12 */       int j = InGame_Civ.iActiveCivID;
/* 13 */       if (paramList == null || i <= 0 || j <= 0 || i == j) {
/*    */         return;
/*    */       }
/* 16 */       if (Game.getCiv(j).getPuppetOfCivID() == i) {
/* 17 */         paramList.add(new LeagueVassalAnnexButton(i, j, paramInt1, paramInt2));
/*    */       }
/* 19 */       if ((Game.getCiv(i)).diplomacy.iVassalsSize > 0) {
/* 20 */         paramList.add(new LeagueVassalSelectButton(i, paramInt1, paramInt2));
/* 21 */         paramList.add(new LeagueVassalSellButton(i, j, paramInt1, paramInt2));
/*    */       } 
/* 23 */     } catch (Exception exception) {
/* 24 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\vassal\LeagueVassalSaleButtons.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */