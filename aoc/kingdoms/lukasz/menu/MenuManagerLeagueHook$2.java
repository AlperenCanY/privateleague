/*    */ package aoc.kingdoms.lukasz.menu;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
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
/*    */ class null
/*    */   extends ButtonStatsRectIMG_Active_Click
/*    */ {
/*    */   null(String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, boolean paramBoolean) {
/* 64 */     super(paramString, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5, paramInt6, paramInt7, paramBoolean);
/*    */   } public String getTextToDraw() {
/* 66 */     setText("Vasalin Petrolunu Cek: " + (LeagueOilManager.isOilSiphonActive(lordCivID, vassalCivID) ? "ON" : "OFF"));
/* 67 */     return super.getTextToDraw();
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 71 */     LeagueOilManager.requestToggleOilSiphon(lordCivID, vassalCivID);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu\MenuManagerLeagueHook$2.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */