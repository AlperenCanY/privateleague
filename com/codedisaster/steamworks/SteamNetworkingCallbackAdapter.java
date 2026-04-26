/*    */ package com.codedisaster.steamworks;
/*    */ 
/*    */ class SteamNetworkingCallbackAdapter
/*    */   extends SteamCallbackAdapter<SteamNetworkingCallback>
/*    */ {
/*    */   SteamNetworkingCallbackAdapter(SteamNetworkingCallback callback) {
/*  7 */     super(callback);
/*    */   }
/*    */   
/*    */   void onP2PSessionConnectFail(long steamIDRemote, int sessionError) {
/* 11 */     SteamID id = new SteamID(steamIDRemote);
/* 12 */     this.callback.onP2PSessionConnectFail(id, SteamNetworking.P2PSessionError.byOrdinal(sessionError));
/*    */   }
/*    */   
/*    */   void onP2PSessionRequest(long steamIDRemote) {
/* 16 */     SteamID id = new SteamID(steamIDRemote);
/* 17 */     this.callback.onP2PSessionRequest(id);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\codedisaster\steamworks\SteamNetworkingCallbackAdapter.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */