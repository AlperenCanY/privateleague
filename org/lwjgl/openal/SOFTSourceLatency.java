/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.LongBuffer;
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
/*     */ public class SOFTSourceLatency
/*     */ {
/*     */   public static final int AL_SAMPLE_OFFSET_LATENCY_SOFT = 4608;
/*     */   public static final int AL_SEC_OFFSET_LATENCY_SOFT = 4609;
/*     */   
/*     */   protected SOFTSourceLatency() {
/*  67 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(ALCapabilities caps) {
/*  71 */     return Checks.checkFunctions(new long[] { caps.alSourcedSOFT, caps.alSource3dSOFT, caps.alSourcedvSOFT, caps.alGetSourcedSOFT, caps.alGetSource3dSOFT, caps.alGetSourcedvSOFT, caps.alSourcei64SOFT, caps.alSource3i64SOFT, caps.alSourcei64vSOFT, caps.alGetSourcei64SOFT, caps.alGetSource3i64SOFT, caps.alGetSourcei64vSOFT });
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
/*     */   @NativeType("ALvoid")
/*     */   public static void alSourcedSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble") double value) {
/*  88 */     long __functionAddress = (AL.getICD()).alSourcedSOFT;
/*  89 */     if (Checks.CHECKS) {
/*  90 */       Checks.check(__functionAddress);
/*     */     }
/*  92 */     JNI.invokeV(source, param, value, __functionAddress);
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
/*     */   @NativeType("ALvoid")
/*     */   public static void alSource3dSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble") double value1, @NativeType("ALdouble") double value2, @NativeType("ALdouble") double value3) {
/* 108 */     long __functionAddress = (AL.getICD()).alSource3dSOFT;
/* 109 */     if (Checks.CHECKS) {
/* 110 */       Checks.check(__functionAddress);
/*     */     }
/* 112 */     JNI.invokeV(source, param, value1, value2, value3, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalSourcedvSOFT(int source, int param, long value) {
/* 119 */     long __functionAddress = (AL.getICD()).alSourcedvSOFT;
/* 120 */     if (Checks.CHECKS) {
/* 121 */       Checks.check(__functionAddress);
/*     */     }
/* 123 */     JNI.invokePV(source, param, value, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alSourcedvSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble const *") DoubleBuffer value) {
/* 135 */     if (Checks.CHECKS) {
/* 136 */       Checks.check(value, 1);
/*     */     }
/* 138 */     nalSourcedvSOFT(source, param, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetSourcedSOFT(int source, int param, long value) {
/* 145 */     long __functionAddress = (AL.getICD()).alGetSourcedSOFT;
/* 146 */     if (Checks.CHECKS) {
/* 147 */       Checks.check(__functionAddress);
/*     */     }
/* 149 */     JNI.invokePV(source, param, value, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSourcedSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer value) {
/* 161 */     if (Checks.CHECKS) {
/* 162 */       Checks.check(value, 1);
/*     */     }
/* 164 */     nalGetSourcedSOFT(source, param, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static double alGetSourcedSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param) {
/* 175 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 177 */       DoubleBuffer value = stack.callocDouble(1);
/* 178 */       nalGetSourcedSOFT(source, param, MemoryUtil.memAddress(value));
/* 179 */       return value.get(0);
/*     */     } finally {
/* 181 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetSource3dSOFT(int source, int param, long value1, long value2, long value3) {
/* 189 */     long __functionAddress = (AL.getICD()).alGetSource3dSOFT;
/* 190 */     if (Checks.CHECKS) {
/* 191 */       Checks.check(__functionAddress);
/*     */     }
/* 193 */     JNI.invokePPPV(source, param, value1, value2, value3, __functionAddress);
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
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSource3dSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer value1, @NativeType("ALdouble *") DoubleBuffer value2, @NativeType("ALdouble *") DoubleBuffer value3) {
/* 207 */     if (Checks.CHECKS) {
/* 208 */       Checks.check(value1, 1);
/* 209 */       Checks.check(value2, 1);
/* 210 */       Checks.check(value3, 1);
/*     */     } 
/* 212 */     nalGetSource3dSOFT(source, param, MemoryUtil.memAddress(value1), MemoryUtil.memAddress(value2), MemoryUtil.memAddress(value3));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetSourcedvSOFT(int source, int param, long values) {
/* 219 */     long __functionAddress = (AL.getICD()).alGetSourcedvSOFT;
/* 220 */     if (Checks.CHECKS) {
/* 221 */       Checks.check(__functionAddress);
/*     */     }
/* 223 */     JNI.invokePV(source, param, values, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSourcedvSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer values) {
/* 235 */     if (Checks.CHECKS) {
/* 236 */       Checks.check(values, 1);
/*     */     }
/* 238 */     nalGetSourcedvSOFT(source, param, MemoryUtil.memAddress(values));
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
/*     */   @NativeType("ALvoid")
/*     */   public static void alSourcei64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT") long value) {
/* 252 */     long __functionAddress = (AL.getICD()).alSourcei64SOFT;
/* 253 */     if (Checks.CHECKS) {
/* 254 */       Checks.check(__functionAddress);
/*     */     }
/* 256 */     JNI.invokeJV(source, param, value, __functionAddress);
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
/*     */   @NativeType("ALvoid")
/*     */   public static void alSource3i64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT") long value1, @NativeType("ALint64SOFT") long value2, @NativeType("ALint64SOFT") long value3) {
/* 272 */     long __functionAddress = (AL.getICD()).alSource3i64SOFT;
/* 273 */     if (Checks.CHECKS) {
/* 274 */       Checks.check(__functionAddress);
/*     */     }
/* 276 */     JNI.invokeJJJV(source, param, value1, value2, value3, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalSourcei64vSOFT(int source, int param, long values) {
/* 283 */     long __functionAddress = (AL.getICD()).alSourcei64vSOFT;
/* 284 */     if (Checks.CHECKS) {
/* 285 */       Checks.check(__functionAddress);
/*     */     }
/* 287 */     JNI.invokePV(source, param, values, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alSourcei64vSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT const *") LongBuffer values) {
/* 299 */     if (Checks.CHECKS) {
/* 300 */       Checks.check(values, 1);
/*     */     }
/* 302 */     nalSourcei64vSOFT(source, param, MemoryUtil.memAddress(values));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetSourcei64SOFT(int source, int param, long value) {
/* 309 */     long __functionAddress = (AL.getICD()).alGetSourcei64SOFT;
/* 310 */     if (Checks.CHECKS) {
/* 311 */       Checks.check(__functionAddress);
/*     */     }
/* 313 */     JNI.invokePV(source, param, value, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSourcei64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer value) {
/* 325 */     if (Checks.CHECKS) {
/* 326 */       Checks.check(value, 1);
/*     */     }
/* 328 */     nalGetSourcei64SOFT(source, param, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static long alGetSourcei64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param) {
/* 339 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 341 */       LongBuffer value = stack.callocLong(1);
/* 342 */       nalGetSourcei64SOFT(source, param, MemoryUtil.memAddress(value));
/* 343 */       return value.get(0);
/*     */     } finally {
/* 345 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetSource3i64SOFT(int source, int param, long value1, long value2, long value3) {
/* 353 */     long __functionAddress = (AL.getICD()).alGetSource3i64SOFT;
/* 354 */     if (Checks.CHECKS) {
/* 355 */       Checks.check(__functionAddress);
/*     */     }
/* 357 */     JNI.invokePPPV(source, param, value1, value2, value3, __functionAddress);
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
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSource3i64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer value1, @NativeType("ALint64SOFT *") LongBuffer value2, @NativeType("ALint64SOFT *") LongBuffer value3) {
/* 371 */     if (Checks.CHECKS) {
/* 372 */       Checks.check(value1, 1);
/* 373 */       Checks.check(value2, 1);
/* 374 */       Checks.check(value3, 1);
/*     */     } 
/* 376 */     nalGetSource3i64SOFT(source, param, MemoryUtil.memAddress(value1), MemoryUtil.memAddress(value2), MemoryUtil.memAddress(value3));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetSourcei64vSOFT(int source, int param, long values) {
/* 383 */     long __functionAddress = (AL.getICD()).alGetSourcei64vSOFT;
/* 384 */     if (Checks.CHECKS) {
/* 385 */       Checks.check(__functionAddress);
/*     */     }
/* 387 */     JNI.invokePV(source, param, values, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSourcei64vSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer values) {
/* 399 */     if (Checks.CHECKS) {
/* 400 */       Checks.check(values, 1);
/*     */     }
/* 402 */     nalGetSourcei64vSOFT(source, param, MemoryUtil.memAddress(values));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alSourcedvSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble const *") double[] value) {
/* 408 */     long __functionAddress = (AL.getICD()).alSourcedvSOFT;
/* 409 */     if (Checks.CHECKS) {
/* 410 */       Checks.check(__functionAddress);
/* 411 */       Checks.check(value, 1);
/*     */     } 
/* 413 */     JNI.invokePV(source, param, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSourcedSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") double[] value) {
/* 419 */     long __functionAddress = (AL.getICD()).alGetSourcedSOFT;
/* 420 */     if (Checks.CHECKS) {
/* 421 */       Checks.check(__functionAddress);
/* 422 */       Checks.check(value, 1);
/*     */     } 
/* 424 */     JNI.invokePV(source, param, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSource3dSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") double[] value1, @NativeType("ALdouble *") double[] value2, @NativeType("ALdouble *") double[] value3) {
/* 430 */     long __functionAddress = (AL.getICD()).alGetSource3dSOFT;
/* 431 */     if (Checks.CHECKS) {
/* 432 */       Checks.check(__functionAddress);
/* 433 */       Checks.check(value1, 1);
/* 434 */       Checks.check(value2, 1);
/* 435 */       Checks.check(value3, 1);
/*     */     } 
/* 437 */     JNI.invokePPPV(source, param, value1, value2, value3, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSourcedvSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") double[] values) {
/* 443 */     long __functionAddress = (AL.getICD()).alGetSourcedvSOFT;
/* 444 */     if (Checks.CHECKS) {
/* 445 */       Checks.check(__functionAddress);
/* 446 */       Checks.check(values, 1);
/*     */     } 
/* 448 */     JNI.invokePV(source, param, values, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alSourcei64vSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT const *") long[] values) {
/* 454 */     long __functionAddress = (AL.getICD()).alSourcei64vSOFT;
/* 455 */     if (Checks.CHECKS) {
/* 456 */       Checks.check(__functionAddress);
/* 457 */       Checks.check(values, 1);
/*     */     } 
/* 459 */     JNI.invokePV(source, param, values, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSourcei64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") long[] value) {
/* 465 */     long __functionAddress = (AL.getICD()).alGetSourcei64SOFT;
/* 466 */     if (Checks.CHECKS) {
/* 467 */       Checks.check(__functionAddress);
/* 468 */       Checks.check(value, 1);
/*     */     } 
/* 470 */     JNI.invokePV(source, param, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSource3i64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") long[] value1, @NativeType("ALint64SOFT *") long[] value2, @NativeType("ALint64SOFT *") long[] value3) {
/* 476 */     long __functionAddress = (AL.getICD()).alGetSource3i64SOFT;
/* 477 */     if (Checks.CHECKS) {
/* 478 */       Checks.check(__functionAddress);
/* 479 */       Checks.check(value1, 1);
/* 480 */       Checks.check(value2, 1);
/* 481 */       Checks.check(value3, 1);
/*     */     } 
/* 483 */     JNI.invokePPPV(source, param, value1, value2, value3, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetSourcei64vSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") long[] values) {
/* 489 */     long __functionAddress = (AL.getICD()).alGetSourcei64vSOFT;
/* 490 */     if (Checks.CHECKS) {
/* 491 */       Checks.check(__functionAddress);
/* 492 */       Checks.check(values, 1);
/*     */     } 
/* 494 */     JNI.invokePV(source, param, values, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\SOFTSourceLatency.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */