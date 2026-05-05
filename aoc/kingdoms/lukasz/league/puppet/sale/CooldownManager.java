/*    */ package aoc.kingdoms.lukasz.league.puppet.sale;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import java.util.Map;
/*    */ import java.util.concurrent.ConcurrentHashMap;
/*    */ 
/*    */ public final class CooldownManager {
/*    */   public static final int BUYER_COOLDOWN_TURNS = 8;
/*    */   public static final int VASSAL_COOLDOWN_TURNS = 6;
/* 10 */   private static final Map<String, Integer> buyerCooldowns = new ConcurrentHashMap<>();
/* 11 */   private static final Map<Integer, Integer> vassalCooldowns = new ConcurrentHashMap<>();
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean isBuyerOnCooldown(int paramInt1, int paramInt2) {
/* 16 */     Integer integer = buyerCooldowns.get(buildBuyerKey(paramInt1, paramInt2));
/* 17 */     return (integer != null && integer.intValue() > getCurrentTurnID());
/*    */   }
/*    */   
/*    */   public static boolean isVassalOnCooldown(int paramInt) {
/* 21 */     Integer integer = vassalCooldowns.get(Integer.valueOf(paramInt));
/* 22 */     return (integer != null && integer.intValue() > getCurrentTurnID());
/*    */   }
/*    */   
/*    */   public static int getBuyerCooldownLeft(int paramInt1, int paramInt2) {
/* 26 */     Integer integer = buyerCooldowns.get(buildBuyerKey(paramInt1, paramInt2));
/* 27 */     return (integer == null) ? 0 : Math.max(0, integer.intValue() - getCurrentTurnID());
/*    */   }
/*    */   
/*    */   public static int getVassalCooldownLeft(int paramInt) {
/* 31 */     Integer integer = vassalCooldowns.get(Integer.valueOf(paramInt));
/* 32 */     return (integer == null) ? 0 : Math.max(0, integer.intValue() - getCurrentTurnID());
/*    */   }
/*    */   
/*    */   public static void startCooldown(int paramInt1, int paramInt2, int paramInt3) {
/* 36 */     buyerCooldowns.put(buildBuyerKey(paramInt1, paramInt2), Integer.valueOf(getCurrentTurnID() + 8));
/* 37 */     vassalCooldowns.put(Integer.valueOf(paramInt3), Integer.valueOf(getCurrentTurnID() + 6));
/*    */   }
/*    */   
/*    */   public static void clearExpired() {
/* 41 */     int i = getCurrentTurnID();
/* 42 */     for (Map.Entry<String, Integer> entry : buyerCooldowns.entrySet()) {
/* 43 */       if (((Integer)entry.getValue()).intValue() <= i) {
/* 44 */         buyerCooldowns.remove(entry.getKey());
/*    */       }
/*    */     } 
/* 47 */     for (Map.Entry<Integer, Integer> entry : vassalCooldowns.entrySet()) {
/* 48 */       if (((Integer)entry.getValue()).intValue() <= i) {
/* 49 */         vassalCooldowns.remove(entry.getKey());
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   private static String buildBuyerKey(int paramInt1, int paramInt2) {
/* 55 */     return "" + paramInt1 + "_" + paramInt1;
/*    */   }
/*    */   
/*    */   private static int getCurrentTurnID() {
/* 59 */     return Math.max(Game_Calendar.TURN_ID, Game_Calendar.TURN_ID_HOST);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\sale\CooldownManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */