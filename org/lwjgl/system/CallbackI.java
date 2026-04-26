/*    */ package org.lwjgl.system;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface CallbackI
/*    */   extends Pointer
/*    */ {
/*    */   String getSignature();
/*    */   
/*    */   default long address() {
/* 34 */     return Callback.create(getSignature(), this);
/*    */   }
/*    */   
/*    */   public static interface P extends CallbackI {
/*    */     long callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface D extends CallbackI {
/*    */     double callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface F extends CallbackI {
/*    */     float callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface N extends CallbackI {
/*    */     long callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface J extends CallbackI {
/*    */     long callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface I extends CallbackI {
/*    */     int callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface S extends CallbackI {
/*    */     short callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface B extends CallbackI {
/*    */     byte callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface Z extends CallbackI {
/*    */     boolean callback(long param1Long);
/*    */   }
/*    */   
/*    */   public static interface V extends CallbackI {
/*    */     void callback(long param1Long);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\CallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */