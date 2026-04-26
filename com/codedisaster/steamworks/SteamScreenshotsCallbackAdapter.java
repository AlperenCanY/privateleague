/*    */ package com.codedisaster.steamworks;
/*    */ 
/*    */ public class SteamScreenshotsCallbackAdapter
/*    */   extends SteamCallbackAdapter<SteamScreenshotsCallback>
/*    */ {
/*    */   SteamScreenshotsCallbackAdapter(SteamScreenshotsCallback callback) {
/*  7 */     super(callback);
/*    */   }
/*    */   
/*    */   void onScreenshotReady(int local, int result) {
/* 11 */     this.callback.onScreenshotReady(new SteamScreenshotHandle(local), SteamResult.byValue(result));
/*    */   }
/*    */   
/*    */   void onScreenshotRequested() {
/* 15 */     this.callback.onScreenshotRequested();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\codedisaster\steamworks\SteamScreenshotsCallbackAdapter.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */