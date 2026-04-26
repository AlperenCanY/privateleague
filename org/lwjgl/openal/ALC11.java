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
/*     */ public class ALC11
/*     */   extends ALC10
/*     */ {
/*     */   public static final int ALC_MONO_SOURCES = 4112;
/*     */   public static final int ALC_STEREO_SOURCES = 4113;
/*     */   public static final int ALC_DEFAULT_ALL_DEVICES_SPECIFIER = 4114;
/*     */   public static final int ALC_ALL_DEVICES_SPECIFIER = 4115;
/*     */   public static final int ALC_CAPTURE_DEVICE_SPECIFIER = 784;
/*     */   public static final int ALC_CAPTURE_DEFAULT_DEVICE_SPECIFIER = 785;
/*     */   public static final int ALC_CAPTURE_SAMPLES = 786;
/*     */   
/*     */   protected ALC11() {
/*  38 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(ALCCapabilities caps) {
/*  42 */     return Checks.checkFunctions(new long[] { caps.alcCaptureOpenDevice, caps.alcCaptureCloseDevice, caps.alcCaptureStart, caps.alcCaptureStop, caps.alcCaptureSamples });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nalcCaptureOpenDevice(long deviceName, int frequency, int format, int samples) {
/*  51 */     long __functionAddress = (ALC.getICD()).alcCaptureOpenDevice;
/*  52 */     if (Checks.CHECKS) {
/*  53 */       Checks.check(__functionAddress);
/*     */     }
/*  55 */     return JNI.invokePP(deviceName, frequency, format, samples, __functionAddress);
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
/*     */   @NativeType("ALCdevice *")
/*     */   public static long alcCaptureOpenDevice(@Nullable @NativeType("ALCchar const *") ByteBuffer deviceName, @NativeType("ALCuint") int frequency, @NativeType("ALCenum") int format, @NativeType("ALCsizei") int samples) {
/*  71 */     if (Checks.CHECKS) {
/*  72 */       Checks.checkNT1Safe(deviceName);
/*     */     }
/*  74 */     return nalcCaptureOpenDevice(MemoryUtil.memAddressSafe(deviceName), frequency, format, samples);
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
/*     */   @NativeType("ALCdevice *")
/*     */   public static long alcCaptureOpenDevice(@Nullable @NativeType("ALCchar const *") CharSequence deviceName, @NativeType("ALCuint") int frequency, @NativeType("ALCenum") int format, @NativeType("ALCsizei") int samples) {
/*  90 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  92 */       stack.nUTF8Safe(deviceName, true);
/*  93 */       long deviceNameEncoded = (deviceName == null) ? 0L : stack.getPointerAddress();
/*  94 */       return nalcCaptureOpenDevice(deviceNameEncoded, frequency, format, samples);
/*     */     } finally {
/*  96 */       stack.setPointer(stackPointer);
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
/*     */   @NativeType("ALCboolean")
/*     */   public static boolean alcCaptureCloseDevice(@NativeType("ALCdevice *") long device) {
/* 109 */     long __functionAddress = (ALC.getICD()).alcCaptureCloseDevice;
/* 110 */     if (Checks.CHECKS) {
/* 111 */       Checks.check(__functionAddress);
/* 112 */       Checks.check(device);
/*     */     } 
/* 114 */     return JNI.invokePZ(device, __functionAddress);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureStart(@NativeType("ALCdevice *") long device) {
/* 130 */     long __functionAddress = (ALC.getICD()).alcCaptureStart;
/* 131 */     if (Checks.CHECKS) {
/* 132 */       Checks.check(__functionAddress);
/* 133 */       Checks.check(device);
/*     */     } 
/* 135 */     JNI.invokePV(device, __functionAddress);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureStop(@NativeType("ALCdevice *") long device) {
/* 150 */     long __functionAddress = (ALC.getICD()).alcCaptureStop;
/* 151 */     if (Checks.CHECKS) {
/* 152 */       Checks.check(__functionAddress);
/* 153 */       Checks.check(device);
/*     */     } 
/* 155 */     JNI.invokePV(device, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalcCaptureSamples(long device, long buffer, int samples) {
/* 162 */     long __functionAddress = (ALC.getICD()).alcCaptureSamples;
/* 163 */     if (Checks.CHECKS) {
/* 164 */       Checks.check(__functionAddress);
/* 165 */       Checks.check(device);
/*     */     } 
/* 167 */     JNI.invokePPV(device, buffer, samples, __functionAddress);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") ByteBuffer buffer, @NativeType("ALCsizei") int samples) {
/* 181 */     nalcCaptureSamples(device, MemoryUtil.memAddress(buffer), samples);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") ShortBuffer buffer, @NativeType("ALCsizei") int samples) {
/* 195 */     nalcCaptureSamples(device, MemoryUtil.memAddress(buffer), samples);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") IntBuffer buffer, @NativeType("ALCsizei") int samples) {
/* 209 */     nalcCaptureSamples(device, MemoryUtil.memAddress(buffer), samples);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") FloatBuffer buffer, @NativeType("ALCsizei") int samples) {
/* 223 */     nalcCaptureSamples(device, MemoryUtil.memAddress(buffer), samples);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") short[] buffer, @NativeType("ALCsizei") int samples) {
/* 229 */     long __functionAddress = (ALC.getICD()).alcCaptureSamples;
/* 230 */     if (Checks.CHECKS) {
/* 231 */       Checks.check(__functionAddress);
/* 232 */       Checks.check(device);
/*     */     } 
/* 234 */     JNI.invokePPV(device, buffer, samples, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") int[] buffer, @NativeType("ALCsizei") int samples) {
/* 240 */     long __functionAddress = (ALC.getICD()).alcCaptureSamples;
/* 241 */     if (Checks.CHECKS) {
/* 242 */       Checks.check(__functionAddress);
/* 243 */       Checks.check(device);
/*     */     } 
/* 245 */     JNI.invokePPV(device, buffer, samples, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcCaptureSamples(@NativeType("ALCdevice *") long device, @NativeType("ALCvoid *") float[] buffer, @NativeType("ALCsizei") int samples) {
/* 251 */     long __functionAddress = (ALC.getICD()).alcCaptureSamples;
/* 252 */     if (Checks.CHECKS) {
/* 253 */       Checks.check(__functionAddress);
/* 254 */       Checks.check(device);
/*     */     } 
/* 256 */     JNI.invokePPV(device, buffer, samples, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\ALC11.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */