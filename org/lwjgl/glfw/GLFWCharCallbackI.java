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
/*    */ @NativeType("GLFWcharfun")
/*    */ public interface GLFWCharCallbackI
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
/*    */   void invoke(@NativeType("GLFWwindow *") long paramLong, @NativeType("unsigned int") int paramInt);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWCharCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */