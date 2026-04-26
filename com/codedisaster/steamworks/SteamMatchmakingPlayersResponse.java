/*   */ package com.codedisaster.steamworks;
/*   */ 
/*   */ public abstract class SteamMatchmakingPlayersResponse
/*   */   extends SteamInterface {
/*   */   protected SteamMatchmakingPlayersResponse() {
/* 6 */     super(-1L);
/* 7 */     this.callback = createProxy(this);
/*   */   }
/*   */   
/*   */   private static native long createProxy(SteamMatchmakingPlayersResponse paramSteamMatchmakingPlayersResponse);
/*   */   
/*   */   public abstract void playersRefreshComplete();
/*   */   
/*   */   public abstract void playersFailedToRespond();
/*   */   
/*   */   public abstract void addPlayerToList(String paramString, int paramInt, float paramFloat);
/*   */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\codedisaster\steamworks\SteamMatchmakingPlayersResponse.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */