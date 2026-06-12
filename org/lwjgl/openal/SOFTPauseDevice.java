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
/*    */ public class SOFTPauseDevice
/*    */ {
/*    */   protected SOFTPauseDevice() {
/* 23 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(ALCCapabilities caps) {
/* 27 */     return Checks.checkFunctions(new long[] { caps.alcDevicePauseSOFT, caps.alcDeviceResumeSOFT });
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
/*    */   @NativeType("ALCvoid")
/*    */   public static void alcDevicePauseSOFT(@NativeType("ALCdevice *") long device) {
/* 44 */     long __functionAddress = (ALC.getICD()).alcDevicePauseSOFT;
/* 45 */     if (Checks.CHECKS) {
/* 46 */       Checks.check(__functionAddress);
/* 47 */       Checks.check(device);
/*    */     } 
/* 49 */     JNI.invokePV(device, __functionAddress);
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
/*    */   @NativeType("ALCvoid")
/*    */   public static void alcDeviceResumeSOFT(@NativeType("ALCdevice *") long device) {
/* 67 */     long __functionAddress = (ALC.getICD()).alcDeviceResumeSOFT;
/* 68 */     if (Checks.CHECKS) {
/* 69 */       Checks.check(__functionAddress);
/* 70 */       Checks.check(device);
/*    */     } 
/* 72 */     JNI.invokePV(device, __functionAddress);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\openal\SOFTPauseDevice.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */