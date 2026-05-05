/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanals;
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
/*    */   implements Runnable
/*    */ {
/*    */   public void run() {
/* 57 */     StrategicCanal strategicCanal = StrategicCanalManager.getVisibleCanalByProvince(targetProvinceId, playerCivId);
/* 58 */     if (strategicCanal == null || !targetCanalId.equals(strategicCanal.id)) {
/*    */       return;
/*    */     }
/* 61 */     StrategicCanalPopup.lastProvinceId = targetProvinceId;
/* 62 */     StrategicCanalPopup.lastCanalId = targetCanalId;
/* 63 */     InGame_StrategicCanals.preferredCanalId = targetCanalId;
/* 64 */     StrategicCanalPopup.open((Menu)new InGame_StrategicCanals());
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalPopup$1.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */