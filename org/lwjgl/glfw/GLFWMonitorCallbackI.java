/*    */ package org.lwjgl.glfw;
/*    */ 
/*    */ import org.lwjgl.system.CallbackI;
/*    */ import org.lwjgl.system.NativeType;
/*    */ import org.lwjgl.system.dyncall.DynCallback;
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
/*    */ @FunctionalInterface
/*    */ @NativeType("GLFWmonitorfun")
/*    */ public interface GLFWMonitorCallbackI
/*    */   extends CallbackI.V
/*    */ {
/*    */   public static final String SIGNATURE = "(pi)v";
/*    */   
/*    */   default String getSignature() {
/* 32 */     return "(pi)v";
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 36 */     invoke(
/* 37 */         DynCallback.dcbArgPointer(args), 
/* 38 */         DynCallback.dcbArgInt(args));
/*    */   }
/*    */   
/*    */   void invoke(@NativeType("GLFWmonitor *") long paramLong, int paramInt);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWMonitorCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */