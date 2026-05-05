/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.province.Province;
/*    */ 
/*    */ 
/*    */ public final class StrategicCanalControllerService
/*    */ {
/*    */   public static int resolveController(StrategicCanal paramStrategicCanal) {
/*    */     try {
/* 12 */       if (paramStrategicCanal == null || paramStrategicCanal.requiredProvinceIds == null || paramStrategicCanal.requiredProvinceIds.isEmpty()) {
/* 13 */         return -1;
/*    */       }
/* 15 */       int i = -1;
/* 16 */       boolean bool = false;
/* 17 */       for (byte b = 0; b < paramStrategicCanal.requiredProvinceIds.size(); b++) {
/* 18 */         int j = ((Integer)paramStrategicCanal.requiredProvinceIds.get(b)).intValue();
/* 19 */         if (j < 0 || j >= Game.getProvincesSize()) {
/* 20 */           return -1;
/*    */         }
/* 22 */         Province province = Game.getProvince(j);
/* 23 */         if (province == null) {
/* 24 */           return -1;
/*    */         }
/* 26 */         if (province.getCivID() > 0) {
/*    */ 
/*    */           
/* 29 */           bool = true;
/* 30 */           if (i < 0) {
/* 31 */             i = province.getCivID();
/* 32 */           } else if (i != province.getCivID()) {
/* 33 */             return -1;
/*    */           } 
/*    */         } 
/* 36 */       }  return bool ? i : -1;
/* 37 */     } catch (Exception exception) {
/* 38 */       CFG.exceptionStack(exception);
/* 39 */       return -1;
/*    */     } 
/*    */   }
/*    */   
/*    */   public static boolean isContested(StrategicCanal paramStrategicCanal) {
/* 44 */     return (resolveController(paramStrategicCanal) < 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalControllerService.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */