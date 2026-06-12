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
/*    */ 
/*    */ @FunctionalInterface
/*    */ @NativeType("GLFWcursorposfun")
/*    */ public interface GLFWCursorPosCallbackI
/*    */   extends CallbackI.V
/*    */ {
/*    */   public static final String SIGNATURE = "(pdd)v";
/*    */   
/*    */   default String getSignature() {
/* 33 */     return "(pdd)v";
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 37 */     invoke(
/* 38 */         DynCallback.dcbArgPointer(args), 
/* 39 */         DynCallback.dcbArgDouble(args), 
/* 40 */         DynCallback.dcbArgDouble(args));
/*    */   }
/*    */   
/*    */   void invoke(@NativeType("GLFWwindow *") long paramLong, double paramDouble1, double paramDouble2);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\glfw\GLFWCursorPosCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */