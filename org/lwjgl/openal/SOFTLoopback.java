/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryStack;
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
/*     */ public class SOFTLoopback
/*     */ {
/*     */   public static final int ALC_BYTE_SOFT = 5120;
/*     */   public static final int ALC_UNSIGNED_BYTE_SOFT = 5121;
/*     */   public static final int ALC_SHORT_SOFT = 5122;
/*     */   public static final int ALC_UNSIGNED_SHORT_SOFT = 5123;
/*     */   public static final int ALC_INT_SOFT = 5124;
/*     */   public static final int ALC_UNSIGNED_INT_SOFT = 5125;
/*     */   public static final int ALC_FLOAT_SOFT = 5126;
/*     */   public static final int ALC_MONO_SOFT = 5376;
/*     */   public static final int ALC_STEREO_SOFT = 5377;
/*     */   public static final int ALC_QUAD_SOFT = 5379;
/*     */   public static final int ALC_5POINT1_SOFT = 5380;
/*     */   public static final int ALC_6POINT1_SOFT = 5381;
/*     */   public static final int ALC_7POINT1_SOFT = 5382;
/*     */   public static final int ALC_FORMAT_CHANNELS_SOFT = 6544;
/*     */   public static final int ALC_FORMAT_TYPE_SOFT = 6545;
/*     */   
/*     */   protected SOFTLoopback() {
/*  52 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(ALCCapabilities caps) {
/*  56 */     return Checks.checkFunctions(new long[] { caps.alcLoopbackOpenDeviceSOFT, caps.alcIsRenderFormatSupportedSOFT, caps.alcRenderSamplesSOFT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nalcLoopbackOpenDeviceSOFT(long deviceName) {
/*  65 */     long __functionAddress = (ALC.getICD()).alcLoopbackOpenDeviceSOFT;
/*  66 */     if (Checks.CHECKS) {
/*  67 */       Checks.check(__functionAddress);
/*     */     }
/*  69 */     return JNI.invokePP(deviceName, __functionAddress);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALCdevice *")
/*     */   public static long alcLoopbackOpenDeviceSOFT(@Nullable @NativeType("ALCchar const *") ByteBuffer deviceName) {
/*  90 */     if (Checks.CHECKS) {
/*  91 */       Checks.checkNT1Safe(deviceName);
/*     */     }
/*  93 */     return nalcLoopbackOpenDeviceSOFT(MemoryUtil.memAddressSafe(deviceName));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALCdevice *")
/*     */   public static long alcLoopbackOpenDeviceSOFT(@Nullable @NativeType("ALCchar const *") CharSequence deviceName) {
/* 114 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 116 */       stack.nUTF8Safe(deviceName, true);
/* 117 */       long deviceNameEncoded = (deviceName == null) ? 0L : stack.getPointerAddress();
/* 118 */       return nalcLoopbackOpenDeviceSOFT(deviceNameEncoded);
/*     */     } finally {
/* 120 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */ 
/*     */   
/*     */   @NativeType("ALCboolean")
/*     */   public static boolean alcIsRenderFormatSupportedSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCsizei") int frequency, @NativeType("ALCenum") int channels, @NativeType("ALCenum") int type) {
/* 139 */     long __functionAddress = (ALC.getICD()).alcIsRenderFormatSupportedSOFT;
/* 140 */     if (Checks.CHECKS) {
/* 141 */       Checks.check(__functionAddress);
/* 142 */       Checks.check(device);
/*     */     } 
/* 144 */     return JNI.invokePZ(device, frequency, channels, type, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalcRenderSamplesSOFT(long device, long buffer, int samples) {
/* 151 */     long __functionAddress = (ALC.getICD()).alcRenderSamplesSOFT;
/* 152 */     if (Checks.CHECKS) {
/* 153 */       Checks.check(__functionAddress);
/* 154 */       Checks.check(device);
/*     */     } 
/* 156 */     JNI.invokePPV(device, buffer, samples, __functionAddress);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") ByteBuffer buffer, @NativeType("ALCsizei") int samples) {
/* 169 */     nalcRenderSamplesSOFT(device, MemoryUtil.memAddress(buffer), samples);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") ShortBuffer buffer, @NativeType("ALCsizei") int samples) {
/* 182 */     nalcRenderSamplesSOFT(device, MemoryUtil.memAddress(buffer), samples);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") IntBuffer buffer, @NativeType("ALCsizei") int samples) {
/* 195 */     nalcRenderSamplesSOFT(device, MemoryUtil.memAddress(buffer), samples);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") FloatBuffer buffer, @NativeType("ALCsizei") int samples) {
/* 208 */     nalcRenderSamplesSOFT(device, MemoryUtil.memAddress(buffer), samples);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") short[] buffer, @NativeType("ALCsizei") int samples) {
/* 214 */     long __functionAddress = (ALC.getICD()).alcRenderSamplesSOFT;
/* 215 */     if (Checks.CHECKS) {
/* 216 */       Checks.check(__functionAddress);
/* 217 */       Checks.check(device);
/*     */     } 
/* 219 */     JNI.invokePPV(device, buffer, samples, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") int[] buffer, @NativeType("ALCsizei") int samples) {
/* 225 */     long __functionAddress = (ALC.getICD()).alcRenderSamplesSOFT;
/* 226 */     if (Checks.CHECKS) {
/* 227 */       Checks.check(__functionAddress);
/* 228 */       Checks.check(device);
/*     */     } 
/* 230 */     JNI.invokePPV(device, buffer, samples, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcRenderSamplesSOFT(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") float[] buffer, @NativeType("ALCsizei") int samples) {
/* 236 */     long __functionAddress = (ALC.getICD()).alcRenderSamplesSOFT;
/* 237 */     if (Checks.CHECKS) {
/* 238 */       Checks.check(__functionAddress);
/* 239 */       Checks.check(device);
/*     */     } 
/* 241 */     JNI.invokePPV(device, buffer, samples, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\SOFTLoopback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */