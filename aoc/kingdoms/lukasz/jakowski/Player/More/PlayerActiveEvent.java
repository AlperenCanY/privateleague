/*    */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*    */ 
/*    */ 
/*    */ public class PlayerActiveEvent
/*    */ {
/*    */   public int eventType;
/*    */   public int id;
/*    */   public int iTurnID;
/*    */   public int value1;
/*    */   public float value2;
/*    */   
/*    */   public PlayerActiveEvent() {}
/*    */   
/*    */   public PlayerActiveEvent(int eventType, int id, int iTurnID) {
/* 15 */     this.eventType = eventType;
/* 16 */     this.id = id;
/* 17 */     this.iTurnID = iTurnID;
/*    */   }
/*    */   
/*    */   public PlayerActiveEvent(int eventType, int id, int iTurnID, int value1, float value2) {
/* 21 */     this.eventType = eventType;
/* 22 */     this.id = id;
/* 23 */     this.iTurnID = iTurnID;
/* 24 */     this.value1 = value1;
/* 25 */     this.value2 = value2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerActiveEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */