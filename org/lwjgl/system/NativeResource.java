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
/*    */ public interface NativeResource
/*    */   extends AutoCloseable
/*    */ {
/*    */   void free();
/*    */   
/*    */   default void close() {
/* 20 */     free();
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\system\NativeResource.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */