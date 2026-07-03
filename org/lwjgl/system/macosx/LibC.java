/*    */ package org.lwjgl.system.macosx;
/*    */ 
/*    */ import org.lwjgl.system.APIUtil;
/*    */ import org.lwjgl.system.FunctionProvider;
/*    */ import org.lwjgl.system.JNI;
/*    */ import org.lwjgl.system.NativeType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LibC
/*    */ {
/*    */   protected LibC() {
/* 17 */     throw new UnsupportedOperationException();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final class Functions
/*    */   {
/* 27 */     public static final long getpid = APIUtil.apiGetFunctionAddress((FunctionProvider)LibSystem.getLibrary(), "getpid");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("pid_t")
/*    */   public static long getpid() {
/* 36 */     long __functionAddress = Functions.getpid;
/* 37 */     return JNI.invokeP(__functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\system\macosx\LibC.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */