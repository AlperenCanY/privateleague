/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EventTrigger
/*    */ {
/* 11 */   public List<EventTrigger_Value> triggersAnd = new ArrayList<>();
/* 12 */   public List<EventTrigger_Value> triggersAndNot = new ArrayList<>();
/* 13 */   public List<EventTrigger_Value> triggersOr = new ArrayList<>();
/* 14 */   public List<EventTrigger_Value> triggersOrNot = new ArrayList<>();
/*    */   
/*    */   public void addTrigger(EventTrigger_Value trigger, int typeID) {
/* 17 */     switch (typeID) {
/*    */       case 0:
/* 19 */         this.triggersAnd.add(trigger);
/*    */         break;
/*    */       
/*    */       case 1:
/* 23 */         this.triggersAndNot.add(trigger);
/*    */         break;
/*    */       
/*    */       case 2:
/* 27 */         this.triggersOr.add(trigger);
/*    */         break;
/*    */       
/*    */       case 3:
/* 31 */         this.triggersOrNot.add(trigger);
/*    */         break;
/*    */     } 
/*    */   }
/*    */   
/*    */   public final boolean runTriggers(int iCivID, int iProvinceID) {
/*    */     int i;
/* 38 */     for (i = this.triggersOr.size() - 1; i >= 0; i--) {
/* 39 */       if (((EventTrigger_Value)this.triggersOr.get(i)).outCondition(iCivID, iProvinceID)) {
/* 40 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 44 */     for (i = this.triggersOrNot.size() - 1; i >= 0; i--) {
/* 45 */       if (!((EventTrigger_Value)this.triggersOrNot.get(i)).outCondition(iCivID, iProvinceID)) {
/* 46 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 50 */     for (i = this.triggersAnd.size() - 1; i >= 0; i--) {
/* 51 */       if (!((EventTrigger_Value)this.triggersAnd.get(i)).outCondition(iCivID, iProvinceID)) {
/* 52 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 56 */     for (i = this.triggersAndNot.size() - 1; i >= 0; i--) {
/* 57 */       if (((EventTrigger_Value)this.triggersAndNot.get(i)).outCondition(iCivID, iProvinceID)) {
/* 58 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 62 */     return (this.triggersAnd.size() > 0 || this.triggersAndNot.size() > 0);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */