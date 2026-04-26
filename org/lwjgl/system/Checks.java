/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.nio.Buffer;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Checks
/*     */ {
/*  36 */   public static final boolean CHECKS = !((Boolean)Configuration.DISABLE_CHECKS.get(Boolean.valueOf(false))).booleanValue();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  47 */   public static final boolean DEBUG = ((Boolean)Configuration.DEBUG.get(Boolean.valueOf(false))).booleanValue();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  56 */   public static final boolean DEBUG_FUNCTIONS = ((Boolean)Configuration.DEBUG_FUNCTIONS.get(Boolean.valueOf(false))).booleanValue();
/*     */   
/*     */   static {
/*  59 */     if (DEBUG_FUNCTIONS && !DEBUG) {
/*  60 */       APIUtil.DEBUG_STREAM.println("[LWJGL] The DEBUG_FUNCTIONS option requires DEBUG to produce output.");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int lengthSafe(@Nullable short[] array) {
/*  67 */     return (array == null) ? 0 : array.length;
/*  68 */   } public static int lengthSafe(@Nullable int[] array) { return (array == null) ? 0 : array.length; }
/*  69 */   public static int lengthSafe(@Nullable long[] array) { return (array == null) ? 0 : array.length; }
/*  70 */   public static int lengthSafe(@Nullable float[] array) { return (array == null) ? 0 : array.length; }
/*  71 */   public static int lengthSafe(@Nullable double[] array) { return (array == null) ? 0 : array.length; }
/*  72 */   public static int remainingSafe(@Nullable Buffer buffer) { return (buffer == null) ? 0 : buffer.remaining(); } public static int remainingSafe(@Nullable CustomBuffer<?> buffer) {
/*  73 */     return (buffer == null) ? 0 : buffer.remaining();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean checkFunctions(long... functions) {
/*  83 */     for (long pointer : functions) {
/*  84 */       if (pointer == 0L) {
/*  85 */         return false;
/*     */       }
/*     */     } 
/*  88 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long check(long pointer) {
/*  99 */     if (pointer == 0L) {
/* 100 */       throw new NullPointerException();
/*     */     }
/*     */     
/* 103 */     return pointer;
/*     */   }
/*     */   
/*     */   private static void assertNT(boolean found) {
/* 107 */     if (!found) {
/* 108 */       throw new IllegalArgumentException("Missing termination");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(int[] buf) {
/* 114 */     checkBuffer(buf.length, 1);
/* 115 */     assertNT((buf[buf.length - 1] == 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(int[] buf, int terminator) {
/* 120 */     checkBuffer(buf.length, 1);
/* 121 */     assertNT((buf[buf.length - 1] == terminator));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(long[] buf) {
/* 126 */     checkBuffer(buf.length, 1);
/* 127 */     assertNT((buf[buf.length - 1] == 0L));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(float[] buf) {
/* 132 */     checkBuffer(buf.length, 1);
/* 133 */     assertNT((buf[buf.length - 1] == 0.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT1(ByteBuffer buf) {
/* 138 */     checkBuffer(buf.remaining(), 1);
/* 139 */     assertNT((buf.get(buf.limit() - 1) == 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT2(ByteBuffer buf) {
/* 144 */     checkBuffer(buf.remaining(), 2);
/* 145 */     assertNT((buf.get(buf.limit() - 2) == 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(IntBuffer buf) {
/* 150 */     checkBuffer(buf.remaining(), 1);
/* 151 */     assertNT((buf.get(buf.limit() - 1) == 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(IntBuffer buf, int terminator) {
/* 156 */     checkBuffer(buf.remaining(), 1);
/* 157 */     assertNT((buf.get(buf.limit() - 1) == terminator));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(LongBuffer buf) {
/* 162 */     checkBuffer(buf.remaining(), 1);
/* 163 */     assertNT((buf.get(buf.limit() - 1) == 0L));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(FloatBuffer buf) {
/* 168 */     checkBuffer(buf.remaining(), 1);
/* 169 */     assertNT((buf.get(buf.limit() - 1) == 0.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(PointerBuffer buf) {
/* 174 */     checkBuffer(buf.remaining(), 1);
/* 175 */     assertNT((buf.get(buf.limit() - 1) == 0L));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void checkNT(PointerBuffer buf, long terminator) {
/* 180 */     checkBuffer(buf.remaining(), 1);
/* 181 */     assertNT((buf.get(buf.limit() - 1) == terminator));
/*     */   }
/*     */   
/*     */   public static void checkNTSafe(@Nullable int[] buf) {
/* 185 */     if (buf != null) {
/* 186 */       checkBuffer(buf.length, 1);
/* 187 */       assertNT((buf[buf.length - 1] == 0));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable int[] buf, int terminator) {
/* 191 */     if (buf != null) {
/* 192 */       checkBuffer(buf.length, 1);
/* 193 */       assertNT((buf[buf.length - 1] == terminator));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable long[] buf) {
/* 197 */     if (buf != null) {
/* 198 */       checkBuffer(buf.length, 1);
/* 199 */       assertNT((buf[buf.length - 1] == 0L));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable float[] buf) {
/* 203 */     if (buf != null) {
/* 204 */       checkBuffer(buf.length, 1);
/* 205 */       assertNT((buf[buf.length - 1] == 0.0F));
/*     */     } 
/*     */   }
/*     */   public static void checkNT1Safe(@Nullable ByteBuffer buf) {
/* 209 */     if (buf != null) {
/* 210 */       checkBuffer(buf.remaining(), 1);
/* 211 */       assertNT((buf.get(buf.limit() - 1) == 0));
/*     */     } 
/*     */   }
/*     */   public static void checkNT2Safe(@Nullable ByteBuffer buf) {
/* 215 */     if (buf != null) {
/* 216 */       checkBuffer(buf.remaining(), 2);
/* 217 */       assertNT((buf.get(buf.limit() - 2) == 0));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable IntBuffer buf) {
/* 221 */     if (buf != null) {
/* 222 */       checkBuffer(buf.remaining(), 1);
/* 223 */       assertNT((buf.get(buf.limit() - 1) == 0));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable IntBuffer buf, int terminator) {
/* 227 */     if (buf != null) {
/* 228 */       checkBuffer(buf.remaining(), 1);
/* 229 */       assertNT((buf.get(buf.limit() - 1) == terminator));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable LongBuffer buf) {
/* 233 */     if (buf != null) {
/* 234 */       checkBuffer(buf.remaining(), 1);
/* 235 */       assertNT((buf.get(buf.limit() - 1) == 0L));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable FloatBuffer buf) {
/* 239 */     if (buf != null) {
/* 240 */       checkBuffer(buf.remaining(), 1);
/* 241 */       assertNT((buf.get(buf.limit() - 1) == 0.0F));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable PointerBuffer buf) {
/* 245 */     if (buf != null) {
/* 246 */       checkBuffer(buf.remaining(), 1);
/* 247 */       assertNT((buf.get(buf.limit() - 1) == 0L));
/*     */     } 
/*     */   }
/*     */   public static void checkNTSafe(@Nullable PointerBuffer buf, long terminator) {
/* 251 */     if (buf != null) {
/* 252 */       checkBuffer(buf.remaining(), 1);
/* 253 */       assertNT((buf.get(buf.limit() - 1) == terminator));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void checkBuffer(int bufferSize, int minimumSize) {
/* 258 */     if (bufferSize < minimumSize) {
/* 259 */       throwIAE(bufferSize, minimumSize);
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
/*     */   public static void check(byte[] buf, int size) {
/* 272 */     checkBuffer(buf.length, size);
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
/*     */   public static void check(short[] buf, int size) {
/* 284 */     checkBuffer(buf.length, size);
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
/*     */   public static void check(int[] buf, int size) {
/* 296 */     checkBuffer(buf.length, size);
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
/*     */   public static void check(long[] buf, int size) {
/* 308 */     checkBuffer(buf.length, size);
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
/*     */   public static void check(float[] buf, int size) {
/* 320 */     checkBuffer(buf.length, size);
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
/*     */   public static void check(double[] buf, int size) {
/* 332 */     checkBuffer(buf.length, size);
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
/*     */   public static void check(CharSequence text, int size) {
/* 344 */     checkBuffer(text.length(), size);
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
/*     */   public static void check(Buffer buf, int size) {
/* 356 */     checkBuffer(buf.remaining(), size);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void check(Buffer buf, long size) {
/* 361 */     checkBuffer(buf.remaining(), (int)size);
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
/*     */   public static void check(CustomBuffer<?> buf, int size) {
/* 373 */     checkBuffer(buf.remaining(), size);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void check(CustomBuffer<?> buf, long size) {
/* 378 */     checkBuffer(buf.remaining(), (int)size);
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable short[] buf, int size) {
/* 382 */     if (buf != null)
/* 383 */       checkBuffer(buf.length, size); 
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable int[] buf, int size) {
/* 387 */     if (buf != null)
/* 388 */       checkBuffer(buf.length, size); 
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable long[] buf, int size) {
/* 392 */     if (buf != null)
/* 393 */       checkBuffer(buf.length, size); 
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable float[] buf, int size) {
/* 397 */     if (buf != null)
/* 398 */       checkBuffer(buf.length, size); 
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable double[] buf, int size) {
/* 402 */     if (buf != null)
/* 403 */       checkBuffer(buf.length, size); 
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable Buffer buf, int size) {
/* 407 */     if (buf != null)
/* 408 */       checkBuffer(buf.remaining(), size); 
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable Buffer buf, long size) {
/* 412 */     if (buf != null)
/* 413 */       checkBuffer(buf.remaining(), (int)size); 
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable CustomBuffer<?> buf, int size) {
/* 417 */     if (buf != null)
/* 418 */       checkBuffer(buf.remaining(), size); 
/*     */   }
/*     */   
/*     */   public static void checkSafe(@Nullable CustomBuffer<?> buf, long size) {
/* 422 */     if (buf != null) {
/* 423 */       checkBuffer(buf.remaining(), (int)size);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void check(Object[] array, int size) {
/* 428 */     checkBuffer(array.length, size);
/*     */   }
/*     */   
/*     */   private static void checkBufferGT(int bufferSize, int maximumSize) {
/* 432 */     if (maximumSize < bufferSize) {
/* 433 */       throwIAEGT(bufferSize, maximumSize);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void checkGT(Buffer buf, int size) {
/* 438 */     checkBufferGT(buf.remaining(), size);
/*     */   }
/*     */   
/*     */   public static void checkGT(CustomBuffer<?> buf, int size) {
/* 442 */     checkBufferGT(buf.remaining(), size);
/*     */   }
/*     */   
/*     */   public static long check(int index, int length) {
/* 446 */     if (CHECKS) {
/* 447 */       CheckIntrinsics.checkIndex(index, length);
/*     */     }
/*     */ 
/*     */     
/* 451 */     return Integer.toUnsignedLong(index);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void throwIAE(int bufferSize, int minimumSize) {
/* 457 */     throw new IllegalArgumentException("Number of remaining elements is " + bufferSize + ", must be at least " + minimumSize);
/*     */   }
/*     */   
/*     */   private static void throwIAEGT(int bufferSize, int maximumSize) {
/* 461 */     throw new IllegalArgumentException("Number of remaining buffer elements is " + bufferSize + ", must be at most " + maximumSize);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\Checks.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */