/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_IsLargestProducer
/*    */   extends EventTrigger_Value {
/*    */   public int resourceID;
/*    */   
/*    */   public EventTrigger_IsLargestProducer(int resourceID) {
/* 13 */     this.resourceID = resourceID;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 19 */       return (((Integer)ResourcesManager.worldResources_LargestProducer.get(this.resourceID)).intValue() == iCivID);
/* 20 */     } catch (Exception ex) {
/* 21 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 24 */       return false;
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getText() {
/* 29 */     return ResourcesManager.getResourceName(this.resourceID) + ": " + Game.lang.get("LargestProducer");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 34 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 39 */     return " [" + Game.lang.get("Currently") + ": " + Game.getCiv(((Integer)ResourcesManager.worldResources_LargestProducer.get(this.resourceID)).intValue()).getCivName() + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 44 */     return Images.goods;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_IsLargestProducer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */