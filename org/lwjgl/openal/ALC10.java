/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ALC10
/*     */ {
/*     */   public static final int ALC_INVALID = -1;
/*     */   public static final int ALC_FALSE = 0;
/*     */   public static final int ALC_TRUE = 1;
/*     */   public static final int ALC_FREQUENCY = 4103;
/*     */   public static final int ALC_REFRESH = 4104;
/*     */   public static final int ALC_SYNC = 4105;
/*     */   public static final int ALC_NO_ERROR = 0;
/*     */   public static final int ALC_INVALID_DEVICE = 40961;
/*     */   public static final int ALC_INVALID_CONTEXT = 40962;
/*     */   public static final int ALC_INVALID_ENUM = 40963;
/*     */   public static final int ALC_INVALID_VALUE = 40964;
/*     */   public static final int ALC_OUT_OF_MEMORY = 40965;
/*     */   public static final int ALC_DEFAULT_DEVICE_SPECIFIER = 4100;
/*     */   public static final int ALC_DEVICE_SPECIFIER = 4101;
/*     */   public static final int ALC_EXTENSIONS = 4102;
/*     */   public static final int ALC_MAJOR_VERSION = 4096;
/*     */   public static final int ALC_MINOR_VERSION = 4097;
/*     */   public static final int ALC_ATTRIBUTES_SIZE = 4098;
/*     */   public static final int ALC_ALL_ATTRIBUTES = 4099;
/*     */   
/*     */   protected ALC10() {
/*  57 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(ALCCapabilities caps) {
/*  61 */     return Checks.checkFunctions(new long[] { caps.alcOpenDevice, caps.alcCloseDevice, caps.alcCreateContext, caps.alcMakeContextCurrent, caps.alcProcessContext, caps.alcSuspendContext, caps.alcDestroyContext, caps.alcGetCurrentContext, caps.alcGetContextsDevice, caps.alcIsExtensionPresent, caps.alcGetProcAddress, caps.alcGetEnumValue, caps.alcGetError, caps.alcGetString, caps.alcGetIntegerv });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nalcOpenDevice(long deviceSpecifier) {
/*  72 */     long __functionAddress = (ALC.getICD()).alcOpenDevice;
/*  73 */     return JNI.invokePP(deviceSpecifier, __functionAddress);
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
/*     */   @NativeType("ALCdevice *")
/*     */   public static long alcOpenDevice(@Nullable @NativeType("ALCchar const *") ByteBuffer deviceSpecifier) {
/*  86 */     if (Checks.CHECKS) {
/*  87 */       Checks.checkNT1Safe(deviceSpecifier);
/*     */     }
/*  89 */     return nalcOpenDevice(MemoryUtil.memAddressSafe(deviceSpecifier));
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
/*     */   @NativeType("ALCdevice *")
/*     */   public static long alcOpenDevice(@Nullable @NativeType("ALCchar const *") CharSequence deviceSpecifier) {
/* 102 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 104 */       stack.nUTF8Safe(deviceSpecifier, true);
/* 105 */       long deviceSpecifierEncoded = (deviceSpecifier == null) ? 0L : stack.getPointerAddress();
/* 106 */       return nalcOpenDevice(deviceSpecifierEncoded);
/*     */     } finally {
/* 108 */       stack.setPointer(stackPointer);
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
/*     */   @NativeType("ALCboolean")
/*     */   public static boolean alcCloseDevice(@NativeType("ALCdevice const *") long deviceHandle) {
/* 124 */     long __functionAddress = (ALC.getICD()).alcCloseDevice;
/* 125 */     if (Checks.CHECKS) {
/* 126 */       Checks.check(deviceHandle);
/*     */     }
/* 128 */     return JNI.invokePZ(deviceHandle, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nalcCreateContext(long deviceHandle, long attrList) {
/* 135 */     long __functionAddress = (ALC.getICD()).alcCreateContext;
/* 136 */     if (Checks.CHECKS) {
/* 137 */       Checks.check(deviceHandle);
/*     */     }
/* 139 */     return JNI.invokePPP(deviceHandle, attrList, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALCcontext *")
/*     */   public static long alcCreateContext(@NativeType("ALCdevice const *") long deviceHandle, @Nullable @NativeType("ALCint const *") IntBuffer attrList) {
/* 150 */     if (Checks.CHECKS) {
/* 151 */       Checks.checkNTSafe(attrList);
/*     */     }
/* 153 */     return nalcCreateContext(deviceHandle, MemoryUtil.memAddressSafe(attrList));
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
/*     */   public static boolean alcMakeContextCurrent(@NativeType("ALCcontext *") long context) {
/* 171 */     long __functionAddress = (ALC.getICD()).alcMakeContextCurrent;
/* 172 */     return JNI.invokePZ(context, __functionAddress);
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
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcProcessContext(@NativeType("ALCcontext *") long context) {
/* 189 */     long __functionAddress = (ALC.getICD()).alcProcessContext;
/* 190 */     if (Checks.CHECKS) {
/* 191 */       Checks.check(context);
/*     */     }
/* 193 */     JNI.invokePV(context, __functionAddress);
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
/*     */   public static void alcSuspendContext(@NativeType("ALCcontext *") long context) {
/* 208 */     long __functionAddress = (ALC.getICD()).alcSuspendContext;
/* 209 */     if (Checks.CHECKS) {
/* 210 */       Checks.check(context);
/*     */     }
/* 212 */     JNI.invokePV(context, __functionAddress);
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
/*     */   public static void alcDestroyContext(@NativeType("ALCcontext *") long context) {
/* 228 */     long __functionAddress = (ALC.getICD()).alcDestroyContext;
/* 229 */     if (Checks.CHECKS) {
/* 230 */       Checks.check(context);
/*     */     }
/* 232 */     JNI.invokePV(context, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALCcontext *")
/*     */   public static long alcGetCurrentContext() {
/* 240 */     long __functionAddress = (ALC.getICD()).alcGetCurrentContext;
/* 241 */     return JNI.invokeP(__functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALCdevice *")
/*     */   public static long alcGetContextsDevice(@NativeType("ALCcontext *") long context) {
/* 253 */     long __functionAddress = (ALC.getICD()).alcGetContextsDevice;
/* 254 */     if (Checks.CHECKS) {
/* 255 */       Checks.check(context);
/*     */     }
/* 257 */     return JNI.invokePP(context, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean nalcIsExtensionPresent(long deviceHandle, long extName) {
/* 264 */     long __functionAddress = (ALC.getICD()).alcIsExtensionPresent;
/* 265 */     return JNI.invokePPZ(deviceHandle, extName, __functionAddress);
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
/*     */   @NativeType("ALCboolean")
/*     */   public static boolean alcIsExtensionPresent(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") ByteBuffer extName) {
/* 279 */     if (Checks.CHECKS) {
/* 280 */       Checks.checkNT1(extName);
/*     */     }
/* 282 */     return nalcIsExtensionPresent(deviceHandle, MemoryUtil.memAddress(extName));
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
/*     */   @NativeType("ALCboolean")
/*     */   public static boolean alcIsExtensionPresent(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") CharSequence extName) {
/* 296 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 298 */       stack.nASCII(extName, true);
/* 299 */       long extNameEncoded = stack.getPointerAddress();
/* 300 */       return nalcIsExtensionPresent(deviceHandle, extNameEncoded);
/*     */     } finally {
/* 302 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nalcGetProcAddress(long deviceHandle, long funcName) {
/* 310 */     long __functionAddress = (ALC.getICD()).alcGetProcAddress;
/* 311 */     return JNI.invokePPP(deviceHandle, funcName, __functionAddress);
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
/*     */   @NativeType("void *")
/*     */   public static long alcGetProcAddress(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALchar const *") ByteBuffer funcName) {
/* 328 */     if (Checks.CHECKS) {
/* 329 */       Checks.checkNT1(funcName);
/*     */     }
/* 331 */     return nalcGetProcAddress(deviceHandle, MemoryUtil.memAddress(funcName));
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
/*     */   @NativeType("void *")
/*     */   public static long alcGetProcAddress(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALchar const *") CharSequence funcName) {
/* 348 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 350 */       stack.nASCII(funcName, true);
/* 351 */       long funcNameEncoded = stack.getPointerAddress();
/* 352 */       return nalcGetProcAddress(deviceHandle, funcNameEncoded);
/*     */     } finally {
/* 354 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nalcGetEnumValue(long deviceHandle, long enumName) {
/* 362 */     long __functionAddress = (ALC.getICD()).alcGetEnumValue;
/* 363 */     return JNI.invokePPI(deviceHandle, enumName, __functionAddress);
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
/*     */   @NativeType("ALCenum")
/*     */   public static int alcGetEnumValue(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") ByteBuffer enumName) {
/* 377 */     if (Checks.CHECKS) {
/* 378 */       Checks.checkNT1(enumName);
/*     */     }
/* 380 */     return nalcGetEnumValue(deviceHandle, MemoryUtil.memAddress(enumName));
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
/*     */   @NativeType("ALCenum")
/*     */   public static int alcGetEnumValue(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") CharSequence enumName) {
/* 394 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 396 */       stack.nASCII(enumName, true);
/* 397 */       long enumNameEncoded = stack.getPointerAddress();
/* 398 */       return nalcGetEnumValue(deviceHandle, enumNameEncoded);
/*     */     } finally {
/* 400 */       stack.setPointer(stackPointer);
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
/*     */   @NativeType("ALCenum")
/*     */   public static int alcGetError(@NativeType("ALCdevice *") long deviceHandle) {
/* 418 */     long __functionAddress = (ALC.getICD()).alcGetError;
/* 419 */     return JNI.invokePI(deviceHandle, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nalcGetString(long deviceHandle, int token) {
/* 426 */     long __functionAddress = (ALC.getICD()).alcGetString;
/* 427 */     return JNI.invokePP(deviceHandle, token, __functionAddress);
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
/*     */   @Nullable
/*     */   @NativeType("ALCchar const *")
/*     */   public static String alcGetString(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int token) {
/* 441 */     long __result = nalcGetString(deviceHandle, token);
/* 442 */     return MemoryUtil.memUTF8Safe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalcGetIntegerv(long deviceHandle, int token, int size, long dest) {
/* 453 */     long __functionAddress = (ALC.getICD()).alcGetIntegerv;
/* 454 */     JNI.invokePPV(deviceHandle, token, size, dest, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcGetIntegerv(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int token, @NativeType("ALCint *") IntBuffer dest) {
/* 466 */     nalcGetIntegerv(deviceHandle, token, dest.remaining(), MemoryUtil.memAddress(dest));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static int alcGetInteger(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int token) {
/* 477 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 479 */       IntBuffer dest = stack.callocInt(1);
/* 480 */       nalcGetIntegerv(deviceHandle, token, 1, MemoryUtil.memAddress(dest));
/* 481 */       return dest.get(0);
/*     */     } finally {
/* 483 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCcontext *")
/*     */   public static long alcCreateContext(@NativeType("ALCdevice const *") long deviceHandle, @Nullable @NativeType("ALCint const *") int[] attrList) {
/* 490 */     long __functionAddress = (ALC.getICD()).alcCreateContext;
/* 491 */     if (Checks.CHECKS) {
/* 492 */       Checks.check(deviceHandle);
/* 493 */       Checks.checkNTSafe(attrList);
/*     */     } 
/* 495 */     return JNI.invokePPP(deviceHandle, attrList, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALCvoid")
/*     */   public static void alcGetIntegerv(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int token, @NativeType("ALCint *") int[] dest) {
/* 501 */     long __functionAddress = (ALC.getICD()).alcGetIntegerv;
/* 502 */     JNI.invokePPV(deviceHandle, token, dest.length, dest, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\ALC10.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */