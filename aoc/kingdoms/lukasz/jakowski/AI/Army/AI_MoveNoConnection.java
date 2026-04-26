/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.province.Province;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ 
/*    */ 
/*    */ public class AI_MoveNoConnection
/*    */ {
/* 13 */   public Map<AI_MoveNoConnectionData, Integer> noConnectionMap = new HashMap<>();
/*    */ 
/*    */   
/*    */   public final void addProvince(int fromProvince, int toProvince) {
/* 17 */     this.noConnectionMap.put(new AI_MoveNoConnectionData(fromProvince, toProvince), Integer.valueOf(Game_Calendar.TURN_ID + Game.aiValuesArmies.AT_WAR_NO_CONNECTION_DAYS));
/*    */   }
/*    */   
/*    */   public void update() {
/* 21 */     Iterator<Map.Entry<AI_MoveNoConnectionData, Integer>> iterator = this.noConnectionMap.entrySet().iterator();
/*    */     
/* 23 */     while (iterator.hasNext()) {
/* 24 */       if (((Integer)((Map.Entry)iterator.next()).getValue()).intValue() < Game_Calendar.TURN_ID) {
/* 25 */         iterator.remove();
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean contains(int fromProvince, int toProvince) {
/* 31 */     AI_MoveNoConnectionData keyCheck = new AI_MoveNoConnectionData(fromProvince, toProvince);
/*    */     
/* 33 */     if (this.noConnectionMap.containsKey(keyCheck)) {
/* 34 */       int turnID = ((Integer)this.noConnectionMap.get(keyCheck)).intValue();
/*    */       
/* 36 */       if (turnID < Game_Calendar.TURN_ID) {
/* 37 */         this.noConnectionMap.remove(keyCheck);
/* 38 */         return false;
/*    */       } 
/* 40 */       return true;
/*    */     } 
/*    */     
/* 43 */     if (Game.getProvince(fromProvince).getCivID() != Game.getProvince(toProvince).getCivID()) {
/* 44 */       Iterator<Map.Entry<AI_MoveNoConnectionData, Integer>> iterator = this.noConnectionMap.entrySet().iterator();
/*    */       
/* 46 */       while (iterator.hasNext()) {
/* 47 */         Map.Entry<AI_MoveNoConnectionData, Integer> entry = iterator.next();
/* 48 */         AI_MoveNoConnectionData key = entry.getKey();
/*    */         
/* 50 */         if (((Integer)entry.getValue()).intValue() < Game_Calendar.TURN_ID) {
/* 51 */           iterator.remove();
/*    */           continue;
/*    */         } 
/* 54 */         if (isTheSameRegion(Game.getProvince(key.fromProvince), fromProvince) && isTheSameRegion(Game.getProvince(key.toProvince), toProvince)) {
/* 55 */           return true;
/*    */         }
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 61 */     return false;
/*    */   }
/*    */   
/*    */   public boolean isTheSameRegion(Province provinceA, int provinceB) {
/* 65 */     return (provinceA.getCivRegionID() == Game.getProvince(provinceB).getCivRegionID() && provinceA.getCivRegionID() >= 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_MoveNoConnection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */