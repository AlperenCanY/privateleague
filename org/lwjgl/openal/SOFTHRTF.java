/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SOFTHRTF
/*     */ {
/*     */   public static final int ALC_HRTF_SOFT = 6546;
/*     */   public static final int ALC_HRTF_ID_SOFT = 6550;
/*     */   public static final int ALC_DONT_CARE_SOFT = 2;
/*     */   public static final int ALC_HRTF_STATUS_SOFT = 6547;
/*     */   public static final int ALC_NUM_HRTF_SPECIFIERS_SOFT = 6548;
/*     */   public static final int ALC_HRTF_SPECIFIER_SOFT = 6549;
/*     */   public static final int ALC_HRTF_DISABLED_SOFT = 0;
/*     */   public static final int ALC_HRTF_ENABLED_SOFT = 1;
/*     */   public static final int ALC_HRTF_DENIED_SOFT = 2;
/*     */   public static final int ALC_HRTF_REQUIRED_SOFT = 3;
/*     */   public static final int ALC_HRTF_HEADPHONES_DETECTED_SOFT = 4;
/*     */   public static final int ALC_HRTF_UNSUPPORTED_FORMAT_SOFT = 5;
/*     */   
/*     */   protected SOFTHRTF() {
/*  60 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(ALCCapabilities caps) {
/*  64 */     return Checks.checkFunctions(new long[] { caps.alcGetStringiSOFT, caps.alcResetDeviceSOFT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nalcGetStringiSOFT(long device, int paramName, int index) {
/*  73 */     long __functionAddress = (ALC.getICD()).alcGetStringiSOFT;
/*  74 */     if (Checks.CHECKS) {
/*  75 */       Checks.check(__functionAddress);
/*  76 */       Checks.check(device);
/*     */     } 
/*  78 */     return JNI.invokePP(device, paramName, index, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("ALCchar const *")
/*     */   public static String alcGetStringiSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCenum") int paramName, @NativeType("ALCsizei") int index) {
/*  94 */     long __result = nalcGetStringiSOFT(device, paramName, index);
/*  95 */     return MemoryUtil.memUTF8Safe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean nalcResetDeviceSOFT(long device, long attrList) {
/* 102 */     long __functionAddress = (ALC.getICD()).alcResetDeviceSOFT;
/* 103 */     if (Checks.CHECKS) {
/* 104 */       Checks.check(__functionAddress);
/* 105 */       Checks.check(device);
/*     */     } 
/* 107 */     return JNI.invokePPZ(device, attrList, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALCboolean")
/*     */   public static boolean alcResetDeviceSOFT(@NativeType("ALCdevice *") long device, @Nullable @NativeType("ALCint const *") IntBuffer attrList) {
/* 123 */     if (Checks.CHECKS) {
/* 124 */       Checks.checkNTSafe(attrList);
/*     */     }
/* 126 */     return nalcResetDeviceSOFT(device, MemoryUtil.memAddressSafe(attrList));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCboolean")
/*     */   public static boolean alcResetDeviceSOFT(@NativeType("ALCdevice *") long device, @Nullable @NativeType("ALCint const *") int[] attrList) {
/* 132 */     long __functionAddress = (ALC.getICD()).alcResetDeviceSOFT;
/* 133 */     if (Checks.CHECKS) {
/* 134 */       Checks.check(__functionAddress);
/* 135 */       Checks.check(device);
/* 136 */       Checks.checkNTSafe(attrList);
/*     */     } 
/* 138 */     return JNI.invokePPZ(device, attrList, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\SOFTHRTF.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */