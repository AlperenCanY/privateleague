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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SOFTDeferredUpdates
/*    */ {
/*    */   public static final int AL_DEFERRED_UPDATES_SOFT = 49154;
/*    */   
/*    */   protected SOFTDeferredUpdates() {
/* 27 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(ALCapabilities caps) {
/* 31 */     return Checks.checkFunctions(new long[] { caps.alDeferUpdatesSOFT, caps.alProcessUpdatesSOFT });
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
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("ALvoid")
/*    */   public static void alDeferUpdatesSOFT() {
/* 49 */     long __functionAddress = (AL.getICD()).alDeferUpdatesSOFT;
/* 50 */     if (Checks.CHECKS) {
/* 51 */       Checks.check(__functionAddress);
/*    */     }
/* 53 */     JNI.invokeV(__functionAddress);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("ALvoid")
/*    */   public static void alProcessUpdatesSOFT() {
/* 65 */     long __functionAddress = (AL.getICD()).alProcessUpdatesSOFT;
/* 66 */     if (Checks.CHECKS) {
/* 67 */       Checks.check(__functionAddress);
/*    */     }
/* 69 */     JNI.invokeV(__functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\SOFTDeferredUpdates.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */