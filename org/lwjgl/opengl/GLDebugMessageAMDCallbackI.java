/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import org.lwjgl.system.Callback;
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
/*    */ @NativeType("GLDEBUGPROCAMD")
/*    */ public interface GLDebugMessageAMDCallbackI
/*    */   extends CallbackI.V
/*    */ {
/* 31 */   public static final String SIGNATURE = Callback.__stdcall("(iiiipp)v");
/*    */   
/*    */   default String getSignature() {
/* 34 */     return SIGNATURE;
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 38 */     invoke(
/* 39 */         DynCallback.dcbArgInt(args), 
/* 40 */         DynCallback.dcbArgInt(args), 
/* 41 */         DynCallback.dcbArgInt(args), 
/* 42 */         DynCallback.dcbArgInt(args), 
/* 43 */         DynCallback.dcbArgPointer(args), 
/* 44 */         DynCallback.dcbArgPointer(args));
/*    */   }
/*    */   
/*    */   void invoke(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLchar const *") long paramLong1, @NativeType("void *") long paramLong2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLDebugMessageAMDCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */