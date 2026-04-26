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
/*    */ 
/*    */ @FunctionalInterface
/*    */ @NativeType("GLDEBUGPROCARB")
/*    */ public interface GLDebugMessageARBCallbackI
/*    */   extends CallbackI.V
/*    */ {
/* 32 */   public static final String SIGNATURE = Callback.__stdcall("(iiiiipp)v");
/*    */   
/*    */   default String getSignature() {
/* 35 */     return SIGNATURE;
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 39 */     invoke(
/* 40 */         DynCallback.dcbArgInt(args), 
/* 41 */         DynCallback.dcbArgInt(args), 
/* 42 */         DynCallback.dcbArgInt(args), 
/* 43 */         DynCallback.dcbArgInt(args), 
/* 44 */         DynCallback.dcbArgInt(args), 
/* 45 */         DynCallback.dcbArgPointer(args), 
/* 46 */         DynCallback.dcbArgPointer(args));
/*    */   }
/*    */   
/*    */   void invoke(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLchar const *") long paramLong1, @NativeType("void const *") long paramLong2);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLDebugMessageARBCallbackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */