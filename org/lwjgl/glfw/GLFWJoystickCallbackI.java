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
/*    */ @NativeType("GLFWjoystickfun")
/*    */ public interface GLFWJoystickCallbackI
/*    */   extends CallbackI.V
/*    */ {
/*    */   public static final String SIGNATURE = "(ii)v";
/*    */   
/*    */   default String getSignature() {
/* 32 */     return "(ii)v";
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 36 */     invoke(
/* 37 */         DynCallback.dcbArgInt(args), 
/* 38 */         DynCallback.dcbArgInt(args));
/*    */   }
/*    */   
/*    */   void invoke(int paramInt1, int paramInt2);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\glfw\GLFWJoystickCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */