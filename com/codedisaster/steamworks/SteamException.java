/*    */ package com.codedisaster.steamworks;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SteamException
/*    */   extends Exception
/*    */ {
/*    */   public SteamException() {}
/*    */   
/*    */   public SteamException(String message) {
/* 11 */     super(message);
/*    */   }
/*    */   
/*    */   public SteamException(String message, Throwable throwable) {
/* 15 */     super(message, throwable);
/*    */   }
/*    */   
/*    */   public SteamException(Throwable throwable) {
/* 19 */     super(throwable);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\codedisaster\steamworks\SteamException.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */