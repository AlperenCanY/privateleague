/*    */ package aoc.kingdoms.lukasz.jakowski.Steam;
/*    */ 
/*    */ 
/*    */ public class SteamPublishThread
/*    */   extends Thread
/*    */ {
/*    */   public static String key;
/*    */   
/*    */   public void run() {
/* 10 */     SteamManager.createItem(key);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\SteamPublishThread.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */