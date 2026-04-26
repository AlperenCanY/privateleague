/*     */ package org.lwjgl.system.dyncall;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.Library;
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
/*     */ public class DynCallback
/*     */ {
/*     */   public static final char DCB_SIGCHAR_CC_PREFIX = '_';
/*     */   public static final char DCB_SIGCHAR_CC_ELLIPSIS = 'e';
/*     */   public static final char DCB_SIGCHAR_CC_STDCALL = 's';
/*     */   public static final char DCB_SIGCHAR_CC_FASTCALL_GNU = 'f';
/*     */   public static final char DCB_SIGCHAR_CC_FASTCALL_MS = 'F';
/*     */   public static final char DCB_SIGCHAR_CC_THISCALL_MS = '+';
/*     */   
/*     */   static {
/*  33 */     Library.initialize();
/*     */   }
/*     */   protected DynCallback() {
/*  36 */     throw new UnsupportedOperationException();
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
/*     */   @NativeType("DCCallback *")
/*     */   public static long dcbNewCallback(@NativeType("char const *") ByteBuffer signature, @NativeType("DCCallbackHandler *") long funcptr, @NativeType("void *") long userdata) {
/*  55 */     if (Checks.CHECKS) {
/*  56 */       Checks.checkNT1(signature);
/*  57 */       Checks.check(funcptr);
/*  58 */       Checks.check(userdata);
/*     */     } 
/*  60 */     return ndcbNewCallback(MemoryUtil.memAddress(signature), funcptr, userdata);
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
/*     */   @NativeType("DCCallback *")
/*     */   public static long dcbNewCallback(@NativeType("char const *") CharSequence signature, @NativeType("DCCallbackHandler *") long funcptr, @NativeType("void *") long userdata) {
/*  74 */     if (Checks.CHECKS) {
/*  75 */       Checks.check(funcptr);
/*  76 */       Checks.check(userdata);
/*     */     } 
/*  78 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  80 */       stack.nASCII(signature, true);
/*  81 */       long signatureEncoded = stack.getPointerAddress();
/*  82 */       return ndcbNewCallback(signatureEncoded, funcptr, userdata);
/*     */     } finally {
/*  84 */       stack.setPointer(stackPointer);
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
/*     */   public static void dcbInitCallback(@NativeType("DCCallback *") long pcb, @NativeType("char const *") ByteBuffer signature, @NativeType("DCCallbackHandler *") long handler, @NativeType("void *") long userdata) {
/* 102 */     if (Checks.CHECKS) {
/* 103 */       Checks.check(pcb);
/* 104 */       Checks.checkNT1(signature);
/* 105 */       Checks.check(handler);
/* 106 */       Checks.check(userdata);
/*     */     } 
/* 108 */     ndcbInitCallback(pcb, MemoryUtil.memAddress(signature), handler, userdata);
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
/*     */   public static void dcbInitCallback(@NativeType("DCCallback *") long pcb, @NativeType("char const *") CharSequence signature, @NativeType("DCCallbackHandler *") long handler, @NativeType("void *") long userdata) {
/* 120 */     if (Checks.CHECKS) {
/* 121 */       Checks.check(pcb);
/* 122 */       Checks.check(handler);
/* 123 */       Checks.check(userdata);
/*     */     } 
/* 125 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 127 */       stack.nASCII(signature, true);
/* 128 */       long signatureEncoded = stack.getPointerAddress();
/* 129 */       ndcbInitCallback(pcb, signatureEncoded, handler, userdata);
/*     */     } finally {
/* 131 */       stack.setPointer(stackPointer);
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
/*     */   public static void dcbFreeCallback(@NativeType("DCCallback *") long pcb) {
/* 146 */     if (Checks.CHECKS) {
/* 147 */       Checks.check(pcb);
/*     */     }
/* 149 */     ndcbFreeCallback(pcb);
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
/*     */   @NativeType("void *")
/*     */   public static long dcbGetUserData(@NativeType("DCCallback *") long pcb) {
/* 164 */     if (Checks.CHECKS) {
/* 165 */       Checks.check(pcb);
/*     */     }
/* 167 */     return ndcbGetUserData(pcb);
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
/*     */   @NativeType("DCbool")
/*     */   public static boolean dcbArgBool(@NativeType("DCArgs *") long args) {
/* 182 */     if (Checks.CHECKS) {
/* 183 */       Checks.check(args);
/*     */     }
/* 185 */     return (ndcbArgBool(args) != 0);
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
/*     */   @NativeType("DCchar")
/*     */   public static byte dcbArgChar(@NativeType("DCArgs *") long args) {
/* 200 */     if (Checks.CHECKS) {
/* 201 */       Checks.check(args);
/*     */     }
/* 203 */     return ndcbArgChar(args);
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
/*     */   @NativeType("DCshort")
/*     */   public static short dcbArgShort(@NativeType("DCArgs *") long args) {
/* 218 */     if (Checks.CHECKS) {
/* 219 */       Checks.check(args);
/*     */     }
/* 221 */     return ndcbArgShort(args);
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
/*     */   @NativeType("DCint")
/*     */   public static int dcbArgInt(@NativeType("DCArgs *") long args) {
/* 236 */     if (Checks.CHECKS) {
/* 237 */       Checks.check(args);
/*     */     }
/* 239 */     return ndcbArgInt(args);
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
/*     */   @NativeType("DClong")
/*     */   public static long dcbArgLong(@NativeType("DCArgs *") long args) {
/* 254 */     if (Checks.CHECKS) {
/* 255 */       Checks.check(args);
/*     */     }
/* 257 */     return ndcbArgLong(args);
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
/*     */   @NativeType("DClonglong")
/*     */   public static long dcbArgLongLong(@NativeType("DCArgs *") long args) {
/* 272 */     if (Checks.CHECKS) {
/* 273 */       Checks.check(args);
/*     */     }
/* 275 */     return ndcbArgLongLong(args);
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
/*     */   @NativeType("DCchar")
/*     */   public static byte dcbArgUChar(@NativeType("DCArgs *") long args) {
/* 290 */     if (Checks.CHECKS) {
/* 291 */       Checks.check(args);
/*     */     }
/* 293 */     return ndcbArgUChar(args);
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
/*     */   @NativeType("DCshort")
/*     */   public static short dcbArgUShort(@NativeType("DCArgs *") long args) {
/* 308 */     if (Checks.CHECKS) {
/* 309 */       Checks.check(args);
/*     */     }
/* 311 */     return ndcbArgUShort(args);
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
/*     */   @NativeType("DCint")
/*     */   public static int dcbArgUInt(@NativeType("DCArgs *") long args) {
/* 326 */     if (Checks.CHECKS) {
/* 327 */       Checks.check(args);
/*     */     }
/* 329 */     return ndcbArgUInt(args);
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
/*     */   @NativeType("DClong")
/*     */   public static long dcbArgULong(@NativeType("DCArgs *") long args) {
/* 344 */     if (Checks.CHECKS) {
/* 345 */       Checks.check(args);
/*     */     }
/* 347 */     return ndcbArgULong(args);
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
/*     */   @NativeType("DClonglong")
/*     */   public static long dcbArgULongLong(@NativeType("DCArgs *") long args) {
/* 362 */     if (Checks.CHECKS) {
/* 363 */       Checks.check(args);
/*     */     }
/* 365 */     return ndcbArgULongLong(args);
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
/*     */   @NativeType("DCfloat")
/*     */   public static float dcbArgFloat(@NativeType("DCArgs *") long args) {
/* 380 */     if (Checks.CHECKS) {
/* 381 */       Checks.check(args);
/*     */     }
/* 383 */     return ndcbArgFloat(args);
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
/*     */   @NativeType("DCdouble")
/*     */   public static double dcbArgDouble(@NativeType("DCArgs *") long args) {
/* 398 */     if (Checks.CHECKS) {
/* 399 */       Checks.check(args);
/*     */     }
/* 401 */     return ndcbArgDouble(args);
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
/*     */   @NativeType("DCpointer")
/*     */   public static long dcbArgPointer(@NativeType("DCArgs *") long args) {
/* 416 */     if (Checks.CHECKS) {
/* 417 */       Checks.check(args);
/*     */     }
/* 419 */     return ndcbArgPointer(args);
/*     */   }
/*     */   
/*     */   public static native long ndcbNewCallback(long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native void ndcbInitCallback(long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*     */   
/*     */   public static native void ndcbFreeCallback(long paramLong);
/*     */   
/*     */   public static native long ndcbGetUserData(long paramLong);
/*     */   
/*     */   public static native int ndcbArgBool(long paramLong);
/*     */   
/*     */   public static native byte ndcbArgChar(long paramLong);
/*     */   
/*     */   public static native short ndcbArgShort(long paramLong);
/*     */   
/*     */   public static native int ndcbArgInt(long paramLong);
/*     */   
/*     */   public static native long ndcbArgLong(long paramLong);
/*     */   
/*     */   public static native long ndcbArgLongLong(long paramLong);
/*     */   
/*     */   public static native byte ndcbArgUChar(long paramLong);
/*     */   
/*     */   public static native short ndcbArgUShort(long paramLong);
/*     */   
/*     */   public static native int ndcbArgUInt(long paramLong);
/*     */   
/*     */   public static native long ndcbArgULong(long paramLong);
/*     */   
/*     */   public static native long ndcbArgULongLong(long paramLong);
/*     */   
/*     */   public static native float ndcbArgFloat(long paramLong);
/*     */   
/*     */   public static native double ndcbArgDouble(long paramLong);
/*     */   
/*     */   public static native long ndcbArgPointer(long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\dyncall\DynCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */