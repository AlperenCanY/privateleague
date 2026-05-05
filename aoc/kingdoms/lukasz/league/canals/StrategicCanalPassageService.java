/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class StrategicCanalPassageService
/*    */ {
/*    */   public static boolean canPass(int paramInt1, int paramInt2, int paramInt3) {
/*    */     try {
/* 12 */       if (paramInt1 <= 0 || paramInt2 < 0 || paramInt3 < 0) {
/* 13 */         return true;
/*    */       }
/* 15 */       StrategicCanalManager.ensureLoaded();
/* 16 */       StrategicCanal strategicCanal = resolveCanalForSegment(paramInt2, paramInt3);
/* 17 */       if (strategicCanal == null) {
/* 18 */         return true;
/*    */       }
/* 20 */       return !isBlockedForCountry(strategicCanal, paramInt1);
/* 21 */     } catch (Exception exception) {
/* 22 */       CFG.exceptionStack(exception);
/* 23 */       return true;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static boolean isBlockedForCountry(StrategicCanal paramStrategicCanal, int paramInt) {
/* 28 */     if (paramStrategicCanal == null || paramInt <= 0) {
/* 29 */       return false;
/*    */     }
/* 31 */     if (paramStrategicCanal.controllerCountryId <= 0 || paramInt == paramStrategicCanal.controllerCountryId) {
/* 32 */       return false;
/*    */     }
/* 34 */     if (paramStrategicCanal.status == CanalStatus.FullyClosed) {
/* 35 */       return true;
/*    */     }
/* 37 */     if (paramStrategicCanal.blockedCountries != null && paramStrategicCanal.blockedCountries.contains(Integer.valueOf(paramInt))) {
/* 38 */       return true;
/*    */     }
/* 40 */     return (paramStrategicCanal.status == CanalStatus.ClosedToEnemies && DiplomacyManager.isAtWar(paramInt, paramStrategicCanal.controllerCountryId));
/*    */   }
/*    */   
/*    */   private static StrategicCanal resolveCanalForSegment(int paramInt1, int paramInt2) {
/* 44 */     StrategicCanal strategicCanal = StrategicCanalManager.getCanalByProvince(paramInt1);
/* 45 */     if (strategicCanal != null) {
/* 46 */       return strategicCanal;
/*    */     }
/* 48 */     return StrategicCanalManager.getCanalByProvince(paramInt2);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalPassageService.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */