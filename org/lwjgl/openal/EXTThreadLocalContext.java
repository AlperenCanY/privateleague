/*    */ package org.lwjgl.openal;
/*    */ 
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.JNI;
/*    */ import org.lwjgl.system.NativeType;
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
/*    */ public class EXTThreadLocalContext
/*    */ {
/*    */   protected EXTThreadLocalContext() {
/* 22 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(ALCCapabilities caps) {
/* 26 */     return Checks.checkFunctions(new long[] { caps.alcSetThreadContext, caps.alcGetThreadContext });
/*    */   }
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
/*    */   @NativeType("ALCboolean")
/*    */   public static boolean alcSetThreadContext(@NativeType("ALCcontext *") long context) {
/* 41 */     long __functionAddress = (ALC.getICD()).alcSetThreadContext;
/* 42 */     if (Checks.CHECKS) {
/* 43 */       Checks.check(__functionAddress);
/*    */     }
/* 45 */     return JNI.invokePZ(context, __functionAddress);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("ALCcontext *")
/*    */   public static long alcGetThreadContext() {
/* 53 */     long __functionAddress = (ALC.getICD()).alcGetThreadContext;
/* 54 */     if (Checks.CHECKS) {
/* 55 */       Checks.check(__functionAddress);
/*    */     }
/* 57 */     return JNI.invokeP(__functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\EXTThreadLocalContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */