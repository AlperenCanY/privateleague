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
/*    */ @NativeType("GLFWkeyfun")
/*    */ public interface GLFWKeyCallbackI
/*    */   extends CallbackI.V
/*    */ {
/*    */   public static final String SIGNATURE = "(piiii)v";
/*    */   
/*    */   default String getSignature() {
/* 33 */     return "(piiii)v";
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 37 */     invoke(
/* 38 */         DynCallback.dcbArgPointer(args), 
/* 39 */         DynCallback.dcbArgInt(args), 
/* 40 */         DynCallback.dcbArgInt(args), 
/* 41 */         DynCallback.dcbArgInt(args), 
/* 42 */         DynCallback.dcbArgInt(args));
/*    */   }
/*    */   
/*    */   void invoke(@NativeType("GLFWwindow *") long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWKeyCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */