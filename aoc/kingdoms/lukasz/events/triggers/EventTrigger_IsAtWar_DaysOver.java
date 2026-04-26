/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.war.War;
/*    */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_IsAtWar_DaysOver extends EventTrigger_Value {
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_IsAtWar_DaysOver(int value) {
/* 14 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 20 */       for (int i = 0; i < (Game.getCiv(iCivID)).diplomacy.iWarsSize; i++) {
/* 21 */         if (Game_Calendar.TURN_ID - this.value > ((War)WarManager.lWars.get((Game.getCiv(iCivID)).diplomacy.lWars.get(i))).iWarTurnID) {
/* 22 */           return true;
/*    */         }
/*    */       } 
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 29 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 34 */     return Game.lang.get("IaAtWar") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 39 */     return Game.lang.get("DaysX", this.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 44 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 49 */     return Images.war;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_IsAtWar_DaysOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */