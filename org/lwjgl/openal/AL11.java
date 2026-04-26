/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ public class AL11
/*     */   extends AL10
/*     */ {
/*     */   public static final int AL_SEC_OFFSET = 4132;
/*     */   public static final int AL_SAMPLE_OFFSET = 4133;
/*     */   public static final int AL_BYTE_OFFSET = 4134;
/*     */   public static final int AL_STATIC = 4136;
/*     */   public static final int AL_STREAMING = 4137;
/*     */   public static final int AL_UNDETERMINED = 4144;
/*     */   public static final int AL_ILLEGAL_COMMAND = 40964;
/*     */   public static final int AL_SPEED_OF_SOUND = 49155;
/*     */   public static final int AL_LINEAR_DISTANCE = 53251;
/*     */   public static final int AL_LINEAR_DISTANCE_CLAMPED = 53252;
/*     */   public static final int AL_EXPONENT_DISTANCE = 53253;
/*     */   public static final int AL_EXPONENT_DISTANCE_CLAMPED = 53254;
/*     */   
/*     */   protected AL11() {
/*  35 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(ALCapabilities caps) {
/*  39 */     return Checks.checkFunctions(new long[] { caps.alListener3i, caps.alGetListeneriv, caps.alSource3i, caps.alListeneriv, caps.alSourceiv, caps.alBufferf, caps.alBuffer3f, caps.alBufferfv, caps.alBufferi, caps.alBuffer3i, caps.alBufferiv, caps.alGetBufferiv, caps.alGetBufferfv, caps.alSpeedOfSound });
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
/*     */   @NativeType("ALvoid")
/*     */   public static void alListener3i(@NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
/*  57 */     long __functionAddress = (AL.getICD()).alListener3i;
/*  58 */     if (Checks.CHECKS) {
/*  59 */       Checks.check(__functionAddress);
/*     */     }
/*  61 */     JNI.invokeV(paramName, value1, value2, value3, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetListeneriv(int param, long values) {
/*  68 */     long __functionAddress = (AL.getICD()).alGetListeneriv;
/*  69 */     if (Checks.CHECKS) {
/*  70 */       Checks.check(__functionAddress);
/*     */     }
/*  72 */     JNI.invokePV(param, values, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetListeneriv(@NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
/*  83 */     if (Checks.CHECKS) {
/*  84 */       Checks.check(values, 1);
/*     */     }
/*  86 */     nalGetListeneriv(param, MemoryUtil.memAddress(values));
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
/*     */   public static void alSource3i(@NativeType("ALuint") int source, @NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
/* 102 */     long __functionAddress = (AL.getICD()).alSource3i;
/* 103 */     if (Checks.CHECKS) {
/* 104 */       Checks.check(__functionAddress);
/*     */     }
/* 106 */     JNI.invokeV(source, paramName, value1, value2, value3, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalListeneriv(int listener, long value) {
/* 113 */     long __functionAddress = (AL.getICD()).alListeneriv;
/* 114 */     if (Checks.CHECKS) {
/* 115 */       Checks.check(__functionAddress);
/*     */     }
/* 117 */     JNI.invokePV(listener, value, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alListeneriv(@NativeType("ALenum") int listener, @NativeType("ALint const *") IntBuffer value) {
/* 128 */     if (Checks.CHECKS) {
/* 129 */       Checks.check(value, 1);
/*     */     }
/* 131 */     nalListeneriv(listener, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalSourceiv(int source, int paramName, long value) {
/* 138 */     long __functionAddress = (AL.getICD()).alSourceiv;
/* 139 */     if (Checks.CHECKS) {
/* 140 */       Checks.check(__functionAddress);
/*     */     }
/* 142 */     JNI.invokePV(source, paramName, value, __functionAddress);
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
/*     */   public static void alSourceiv(@NativeType("ALuint") int source, @NativeType("ALenum") int paramName, @NativeType("ALint const *") IntBuffer value) {
/* 154 */     if (Checks.CHECKS) {
/* 155 */       Checks.check(value, 1);
/*     */     }
/* 157 */     nalSourceiv(source, paramName, MemoryUtil.memAddress(value));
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
/*     */   public static void alBufferf(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat") float value) {
/* 171 */     long __functionAddress = (AL.getICD()).alBufferf;
/* 172 */     if (Checks.CHECKS) {
/* 173 */       Checks.check(__functionAddress);
/*     */     }
/* 175 */     JNI.invokeV(buffer, paramName, value, __functionAddress);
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
/*     */   public static void alBuffer3f(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat") float value1, @NativeType("ALfloat") float value2, @NativeType("ALfloat") float value3) {
/* 191 */     long __functionAddress = (AL.getICD()).alBuffer3f;
/* 192 */     if (Checks.CHECKS) {
/* 193 */       Checks.check(__functionAddress);
/*     */     }
/* 195 */     JNI.invokeV(buffer, paramName, value1, value2, value3, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalBufferfv(int buffer, int paramName, long value) {
/* 202 */     long __functionAddress = (AL.getICD()).alBufferfv;
/* 203 */     if (Checks.CHECKS) {
/* 204 */       Checks.check(__functionAddress);
/*     */     }
/* 206 */     JNI.invokePV(buffer, paramName, value, __functionAddress);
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
/*     */   public static void alBufferfv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat const *") FloatBuffer value) {
/* 218 */     if (Checks.CHECKS) {
/* 219 */       Checks.check(value, 1);
/*     */     }
/* 221 */     nalBufferfv(buffer, paramName, MemoryUtil.memAddress(value));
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
/*     */   public static void alBufferi(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint") int value) {
/* 235 */     long __functionAddress = (AL.getICD()).alBufferi;
/* 236 */     if (Checks.CHECKS) {
/* 237 */       Checks.check(__functionAddress);
/*     */     }
/* 239 */     JNI.invokeV(buffer, paramName, value, __functionAddress);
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
/*     */   public static void alBuffer3i(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
/* 255 */     long __functionAddress = (AL.getICD()).alBuffer3i;
/* 256 */     if (Checks.CHECKS) {
/* 257 */       Checks.check(__functionAddress);
/*     */     }
/* 259 */     JNI.invokeV(buffer, paramName, value1, value2, value3, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalBufferiv(int buffer, int paramName, long value) {
/* 266 */     long __functionAddress = (AL.getICD()).alBufferiv;
/* 267 */     if (Checks.CHECKS) {
/* 268 */       Checks.check(__functionAddress);
/*     */     }
/* 270 */     JNI.invokePV(buffer, paramName, value, __functionAddress);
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
/*     */   public static void alBufferiv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint const *") IntBuffer value) {
/* 282 */     if (Checks.CHECKS) {
/* 283 */       Checks.check(value, 1);
/*     */     }
/* 285 */     nalBufferiv(buffer, paramName, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetBufferiv(int buffer, int param, long values) {
/* 292 */     long __functionAddress = (AL.getICD()).alGetBufferiv;
/* 293 */     if (Checks.CHECKS) {
/* 294 */       Checks.check(__functionAddress);
/*     */     }
/* 296 */     JNI.invokePV(buffer, param, values, __functionAddress);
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
/*     */   public static void alGetBufferiv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
/* 308 */     if (Checks.CHECKS) {
/* 309 */       Checks.check(values, 1);
/*     */     }
/* 311 */     nalGetBufferiv(buffer, param, MemoryUtil.memAddress(values));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nalGetBufferfv(int buffer, int param, long values) {
/* 318 */     long __functionAddress = (AL.getICD()).alGetBufferfv;
/* 319 */     if (Checks.CHECKS) {
/* 320 */       Checks.check(__functionAddress);
/*     */     }
/* 322 */     JNI.invokePV(buffer, param, values, __functionAddress);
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
/*     */   public static void alGetBufferfv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
/* 334 */     if (Checks.CHECKS) {
/* 335 */       Checks.check(values, 1);
/*     */     }
/* 337 */     nalGetBufferfv(buffer, param, MemoryUtil.memAddress(values));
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
/*     */   public static void alSpeedOfSound(@NativeType("ALfloat") float value) {
/* 349 */     long __functionAddress = (AL.getICD()).alSpeedOfSound;
/* 350 */     if (Checks.CHECKS) {
/* 351 */       Checks.check(__functionAddress);
/*     */     }
/* 353 */     JNI.invokeV(value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetListeneriv(@NativeType("ALenum") int param, @NativeType("ALint *") int[] values) {
/* 359 */     long __functionAddress = (AL.getICD()).alGetListeneriv;
/* 360 */     if (Checks.CHECKS) {
/* 361 */       Checks.check(__functionAddress);
/* 362 */       Checks.check(values, 1);
/*     */     } 
/* 364 */     JNI.invokePV(param, values, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alListeneriv(@NativeType("ALenum") int listener, @NativeType("ALint const *") int[] value) {
/* 370 */     long __functionAddress = (AL.getICD()).alListeneriv;
/* 371 */     if (Checks.CHECKS) {
/* 372 */       Checks.check(__functionAddress);
/* 373 */       Checks.check(value, 1);
/*     */     } 
/* 375 */     JNI.invokePV(listener, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alSourceiv(@NativeType("ALuint") int source, @NativeType("ALenum") int paramName, @NativeType("ALint const *") int[] value) {
/* 381 */     long __functionAddress = (AL.getICD()).alSourceiv;
/* 382 */     if (Checks.CHECKS) {
/* 383 */       Checks.check(__functionAddress);
/* 384 */       Checks.check(value, 1);
/*     */     } 
/* 386 */     JNI.invokePV(source, paramName, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alBufferfv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat const *") float[] value) {
/* 392 */     long __functionAddress = (AL.getICD()).alBufferfv;
/* 393 */     if (Checks.CHECKS) {
/* 394 */       Checks.check(__functionAddress);
/* 395 */       Checks.check(value, 1);
/*     */     } 
/* 397 */     JNI.invokePV(buffer, paramName, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alBufferiv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint const *") int[] value) {
/* 403 */     long __functionAddress = (AL.getICD()).alBufferiv;
/* 404 */     if (Checks.CHECKS) {
/* 405 */       Checks.check(__functionAddress);
/* 406 */       Checks.check(value, 1);
/*     */     } 
/* 408 */     JNI.invokePV(buffer, paramName, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetBufferiv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALint *") int[] values) {
/* 414 */     long __functionAddress = (AL.getICD()).alGetBufferiv;
/* 415 */     if (Checks.CHECKS) {
/* 416 */       Checks.check(__functionAddress);
/* 417 */       Checks.check(values, 1);
/*     */     } 
/* 419 */     JNI.invokePV(buffer, param, values, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("ALvoid")
/*     */   public static void alGetBufferfv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] values) {
/* 425 */     long __functionAddress = (AL.getICD()).alGetBufferfv;
/* 426 */     if (Checks.CHECKS) {
/* 427 */       Checks.check(__functionAddress);
/* 428 */       Checks.check(values, 1);
/*     */     } 
/* 430 */     JNI.invokePV(buffer, param, values, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\AL11.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */