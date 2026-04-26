/*    */ package aoc.kingdoms.lukasz.events.triggers;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public class EventTrigger_IsAtWar
/*    */   extends EventTrigger_Value
/*    */ {
/*    */   public boolean outCondition(int iCivID, int iProvinceID) {
/* 10 */     return (Game.getCiv(iCivID)).diplomacy.isAtWar();
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText() {
/* 15 */     return Game.lang.get("IaAtWar");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText2() {
/* 20 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public String getText3() {
/* 25 */     return "";
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImage() {
/* 30 */     return Images.war;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\triggers\EventTrigger_IsAtWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */