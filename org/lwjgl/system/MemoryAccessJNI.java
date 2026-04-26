/*     */ package org.lwjgl.system;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class MemoryAccessJNI
/*     */ {
/*     */   static {
/*  13 */     Library.initialize();
/*     */   }
/*     */   private MemoryAccessJNI() {
/*  16 */     throw new UnsupportedOperationException();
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
/*  30 */   static final long malloc = malloc();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  38 */   static final long calloc = calloc();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  46 */   static final long realloc = realloc();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  54 */   static final long free = free();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  62 */   static final long aligned_alloc = aligned_alloc();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  70 */   static final long aligned_free = aligned_free();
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
/*     */   @NativeType("int8_t")
/*     */   static byte getByte(@NativeType("void *") long ptr) {
/*  84 */     if (Checks.CHECKS) {
/*  85 */       Checks.check(ptr);
/*     */     }
/*  87 */     return ngetByte(ptr);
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
/*     */   @NativeType("int16_t")
/*     */   static short getShort(@NativeType("void *") long ptr) {
/* 102 */     if (Checks.CHECKS) {
/* 103 */       Checks.check(ptr);
/*     */     }
/* 105 */     return ngetShort(ptr);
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
/*     */   @NativeType("int32_t")
/*     */   static int getInt(@NativeType("void *") long ptr) {
/* 120 */     if (Checks.CHECKS) {
/* 121 */       Checks.check(ptr);
/*     */     }
/* 123 */     return ngetInt(ptr);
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
/*     */   @NativeType("int64_t")
/*     */   static long getLong(@NativeType("void *") long ptr) {
/* 138 */     if (Checks.CHECKS) {
/* 139 */       Checks.check(ptr);
/*     */     }
/* 141 */     return ngetLong(ptr);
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
/*     */   static float getFloat(@NativeType("void *") long ptr) {
/* 155 */     if (Checks.CHECKS) {
/* 156 */       Checks.check(ptr);
/*     */     }
/* 158 */     return ngetFloat(ptr);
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
/*     */   static double getDouble(@NativeType("void *") long ptr) {
/* 172 */     if (Checks.CHECKS) {
/* 173 */       Checks.check(ptr);
/*     */     }
/* 175 */     return ngetDouble(ptr);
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
/*     */   @NativeType("intptr_t")
/*     */   static long getAddress(@NativeType("void *") long ptr) {
/* 190 */     if (Checks.CHECKS) {
/* 191 */       Checks.check(ptr);
/*     */     }
/* 193 */     return ngetAddress(ptr);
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
/*     */   static void putByte(@NativeType("void *") long ptr, @NativeType("int8_t") byte value) {
/* 208 */     if (Checks.CHECKS) {
/* 209 */       Checks.check(ptr);
/*     */     }
/* 211 */     nputByte(ptr, value);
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
/*     */   static void putShort(@NativeType("void *") long ptr, @NativeType("int16_t") short value) {
/* 226 */     if (Checks.CHECKS) {
/* 227 */       Checks.check(ptr);
/*     */     }
/* 229 */     nputShort(ptr, value);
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
/*     */   static void putInt(@NativeType("void *") long ptr, @NativeType("int32_t") int value) {
/* 244 */     if (Checks.CHECKS) {
/* 245 */       Checks.check(ptr);
/*     */     }
/* 247 */     nputInt(ptr, value);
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
/*     */   static void putLong(@NativeType("void *") long ptr, @NativeType("int64_t") long value) {
/* 262 */     if (Checks.CHECKS) {
/* 263 */       Checks.check(ptr);
/*     */     }
/* 265 */     nputLong(ptr, value);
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
/*     */   static void putFloat(@NativeType("void *") long ptr, float value) {
/* 280 */     if (Checks.CHECKS) {
/* 281 */       Checks.check(ptr);
/*     */     }
/* 283 */     nputFloat(ptr, value);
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
/*     */   static void putDouble(@NativeType("void *") long ptr, double value) {
/* 298 */     if (Checks.CHECKS) {
/* 299 */       Checks.check(ptr);
/*     */     }
/* 301 */     nputDouble(ptr, value);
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
/*     */   static void putAddress(@NativeType("void *") long ptr, @NativeType("intptr_t") long value) {
/* 316 */     if (Checks.CHECKS) {
/* 317 */       Checks.check(ptr);
/*     */     }
/* 319 */     nputAddress(ptr, value);
/*     */   }
/*     */   
/*     */   static native int getPointerSize();
/*     */   
/*     */   @NativeType("void * (*) (size_t)")
/*     */   private static native long malloc();
/*     */   
/*     */   @NativeType("void * (*) (size_t, size_t)")
/*     */   private static native long calloc();
/*     */   
/*     */   @NativeType("void * (*) (void *, size_t)")
/*     */   private static native long realloc();
/*     */   
/*     */   @NativeType("void (*) (void *)")
/*     */   private static native long free();
/*     */   
/*     */   @NativeType("void * (*) (size_t, size_t)")
/*     */   private static native long aligned_alloc();
/*     */   
/*     */   @NativeType("void (*) (void *)")
/*     */   private static native long aligned_free();
/*     */   
/*     */   static native byte ngetByte(long paramLong);
/*     */   
/*     */   static native short ngetShort(long paramLong);
/*     */   
/*     */   static native int ngetInt(long paramLong);
/*     */   
/*     */   static native long ngetLong(long paramLong);
/*     */   
/*     */   static native float ngetFloat(long paramLong);
/*     */   
/*     */   static native double ngetDouble(long paramLong);
/*     */   
/*     */   static native long ngetAddress(long paramLong);
/*     */   
/*     */   static native void nputByte(long paramLong, byte paramByte);
/*     */   
/*     */   static native void nputShort(long paramLong, short paramShort);
/*     */   
/*     */   static native void nputInt(long paramLong, int paramInt);
/*     */   
/*     */   static native void nputLong(long paramLong1, long paramLong2);
/*     */   
/*     */   static native void nputFloat(long paramLong, float paramFloat);
/*     */   
/*     */   static native void nputDouble(long paramLong, double paramDouble);
/*     */   
/*     */   static native void nputAddress(long paramLong1, long paramLong2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\MemoryAccessJNI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */