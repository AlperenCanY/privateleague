/*    */ package aoc.kingdoms.lukasz.league.vassal;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SellVassal;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class LeagueVassalSale {
/* 10 */   private static int selectedIndex = 0;
/*    */   
/*    */   public static int getSelectedVassalCivID(int paramInt) {
/*    */     try {
/* 14 */       int i = (Game.getCiv(paramInt)).diplomacy.iVassalsSize;
/* 15 */       if (i <= 0) {
/* 16 */         return -1;
/*    */       }
/* 18 */       if (selectedIndex < 0) {
/* 19 */         selectedIndex = 0;
/*    */       }
/* 21 */       selectedIndex %= i;
/* 22 */       return ((Vassal)(Game.getCiv(paramInt)).diplomacy.lVassals.get(selectedIndex)).c;
/* 23 */     } catch (Exception exception) {
/* 24 */       CFG.exceptionStack(exception);
/* 25 */       return -1;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static String getSelectedVassalName(int paramInt) {
/* 30 */     int i = getSelectedVassalCivID(paramInt);
/* 31 */     return (i > 0) ? Game.getCiv(i).getCivName() : "-";
/*    */   }
/*    */   
/*    */   public static void nextVassal(int paramInt) {
/*    */     try {
/* 36 */       int i = (Game.getCiv(paramInt)).diplomacy.iVassalsSize;
/* 37 */       if (i > 0) {
/* 38 */         selectedIndex = (selectedIndex + 1) % i;
/*    */       }
/* 40 */     } catch (Exception exception) {
/* 41 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static boolean requestSellSelectedVassal(int paramInt1, int paramInt2) {
/* 46 */     int i = getSelectedVassalCivID(paramInt1);
/* 47 */     if (i <= 0) {
/* 48 */       Game.menuManager.addToast_Error("Vasal yok", Images.vassal);
/* 49 */       return false;
/*    */     } 
/* 51 */     return M_SellVassal.applySellVassal(paramInt1, paramInt2, i, false);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\vassal\LeagueVassalSale.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */