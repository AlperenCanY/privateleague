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
/*    */ @NativeType("GLFWwindowrefreshfun")
/*    */ public interface GLFWWindowRefreshCallbackI
/*    */   extends CallbackI.V
/*    */ {
/*    */   public static final String SIGNATURE = "(p)v";
/*    */   
/*    */   default String getSignature() {
/* 31 */     return "(p)v";
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 35 */     invoke(
/* 36 */         DynCallback.dcbArgPointer(args));
/*    */   }
/*    */   
/*    */   void invoke(@NativeType("GLFWwindow *") long paramLong);
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\org\lwjgl\glfw\GLFWWindowRefreshCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */