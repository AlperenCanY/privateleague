/*    */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PMessage
/*    */ {
/*    */   public String key;
/*    */   public int fromCivID;
/*    */   public int expiresTurnID;
/*    */   public int iValue1;
/*    */   public long time;
/*    */   
/*    */   public PMessage(int iFromCivID, int iExpiresTurnID, int iValue1) {
/* 20 */     this.key = CFG.extraRandomTag();
/*    */     
/* 22 */     this.fromCivID = iFromCivID;
/* 23 */     this.expiresTurnID = iExpiresTurnID;
/* 24 */     this.iValue1 = iValue1;
/*    */     
/* 26 */     this.time = CFG.currentTimeMillis;
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionClick() {}
/*    */   
/*    */   public void onAccept() {}
/*    */   
/*    */   public void onRefuse() {}
/*    */   
/*    */   public MenuElement_Hover buildElementHover() {
/* 37 */     return null;
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 41 */     return Images.diplomacy;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */