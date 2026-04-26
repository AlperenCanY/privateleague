/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_LargestProducer_ProductionOver
/*    */   extends EventTrigger_Value {
/*    */   public int resourceID;
/*    */   public int value;
/*    */   
/*    */   public EventTrigger_LargestProducer_ProductionOver(int resourceID, int value) {
/* 14 */     this.resourceID = resourceID;
/* 15 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 21 */       return (((Integer)ResourcesManager.worldResources_LargestProducer_Amount.get(this.resourceID)).intValue() > this.value * 100);
/* 22 */     } catch (Exception exception) {
/*    */ 
/*    */ 
/*    */       
/* 26 */       return false;
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getText() {
/* 31 */     return ResourcesManager.getResourceName(this.resourceID) + ": " + Game.lang.get("LargestProducer") + ", " + Game.lang.get("Production") + " > ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 36 */     return "" + CFG.getPrecision2(this.value, 100);
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 41 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(((Integer)ResourcesManager.worldResources_LargestProducer_Amount.get(this.resourceID)).intValue(), 100) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 46 */     return Images.goods;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_LargestProducer_ProductionOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */