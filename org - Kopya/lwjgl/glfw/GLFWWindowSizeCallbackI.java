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
/*    */ @FunctionalInterface
/*    */ @NativeType("GLFWwindowsizefun")
/*    */ public interface GLFWWindowSizeCallbackI
/*    */   extends CallbackI.V
/*    */ {
/*    */   public static final String SIGNATURE = "(pii)v";
/*    */   
/*    */   default String getSignature() {
/* 31 */     return "(pii)v";
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 35 */     invoke(
/* 36 */         DynCallback.dcbArgPointer(args), 
/* 37 */         DynCallback.dcbArgInt(args), 
/* 38 */         DynCallback.dcbArgInt(args));
/*    */   }
/*    */   
/*    */   void invoke(@NativeType("GLFWwindow *") long paramLong, int paramInt1, int paramInt2);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\glfw\GLFWWindowSizeCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */