/*    */ package aoc.kingdoms.lukasz.map;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.province.Province;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class HappinessLeaderDeath
/*    */ {
/*    */   public static void apply(int paramInt) {
/*    */     try {
/* 14 */       List<Integer> list = Game.getCiv(paramInt).getProvinces();
/* 15 */       for (byte b = 0; b < list.size(); b++) {
/* 16 */         Province province = Game.getProvince(((Integer)list.get(b)).intValue());
/* 17 */         province.setRevulutionaryRisk(province.getRevulutionaryRisk() + 30.0F);
/*    */       }
/*    */     
/* 20 */     } catch (Exception exception) {
/* 21 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\HappinessLeaderDeath.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */