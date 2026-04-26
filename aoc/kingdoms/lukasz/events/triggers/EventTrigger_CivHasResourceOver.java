/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_CivHasResourceOver
/*    */   extends EventTrigger_Value {
/*    */   public int value;
/*    */   public float value_over;
/*    */   
/*    */   public EventTrigger_CivHasResourceOver(int value, float value_over) {
/* 14 */     this.value = value;
/* 15 */     this.value_over = value_over;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/*    */     try {
/* 21 */       return (Game.getCiv(iCivID).getGoodsProduced(this.value) > this.value_over * 100.0F);
/* 22 */     } catch (Exception ex) {
/* 23 */       CFG.exceptionStack(ex);
/*    */ 
/*    */       
/* 26 */       return false;
/*    */     } 
/*    */   }
/*    */   
/*    */   public String getText() {
/* 31 */     return Game.lang.get("HasTheResource") + ": ";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 36 */     if (this.value >= 0 && this.value < ResourcesManager.iResourcesSize) {
/* 37 */       return ResourcesManager.getResourceName(this.value) + ", " + Game.lang.get("Production") + " > " + CFG.getPrecision2(this.value_over, 100);
/*    */     }
/*    */     
/* 40 */     return Game.lang.get("None");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 45 */     float tCurrent = 0.0F;
/* 46 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 47 */       if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getResourceID() == this.value) {
/* 48 */         tCurrent += ResourcesManager.getProducedGoods(Game.getCiv(Game.player.iCivID).getProvinceID(i));
/*    */       }
/*    */     } 
/*    */     
/* 52 */     return " [" + Game.lang.get("Currently") + ": " + CFG.getPrecision2(tCurrent, 100) + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 57 */     return Images.goods;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_CivHasResourceOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */