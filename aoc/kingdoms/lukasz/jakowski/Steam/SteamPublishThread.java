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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\SteamPublishThread.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */