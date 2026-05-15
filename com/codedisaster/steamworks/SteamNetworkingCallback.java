package com.codedisaster.steamworks;

public interface SteamNetworkingCallback {
  void onP2PSessionConnectFail(SteamID paramSteamID, SteamNetworking.P2PSessionError paramP2PSessionError);
  
  void onP2PSessionRequest(SteamID paramSteamID);
}


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\com\codedisaster\steamworks\SteamNetworkingCallback.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */