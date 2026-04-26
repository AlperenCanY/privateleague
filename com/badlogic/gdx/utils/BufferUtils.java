/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.Matrix3;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import java.nio.Buffer;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.CharBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class BufferUtils
/*     */ {
/*  40 */   static Array<ByteBuffer> unsafeBuffers = new Array<>();
/*  41 */   static int allocatedUnsafe = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void copy(float[] src, Buffer dst, int numFloats, int offset) {
/*  54 */     if (dst instanceof ByteBuffer)
/*  55 */     { dst.limit(numFloats << 2); }
/*  56 */     else if (dst instanceof FloatBuffer) { dst.limit(numFloats); }
/*     */     
/*  58 */     copyJni(src, dst, numFloats, offset);
/*  59 */     dst.position(0);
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
/*     */   public static void copy(byte[] src, int srcOffset, Buffer dst, int numElements) {
/*  72 */     dst.limit(dst.position() + bytesToElements(dst, numElements));
/*  73 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements);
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
/*     */   public static void copy(short[] src, int srcOffset, Buffer dst, int numElements) {
/*  86 */     dst.limit(dst.position() + bytesToElements(dst, numElements << 1));
/*  87 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 1);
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
/*     */   public static void copy(char[] src, int srcOffset, int numElements, Buffer dst) {
/*  99 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 1);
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
/*     */   public static void copy(int[] src, int srcOffset, int numElements, Buffer dst) {
/* 111 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 2);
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
/*     */   public static void copy(long[] src, int srcOffset, int numElements, Buffer dst) {
/* 123 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 3);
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
/*     */   public static void copy(float[] src, int srcOffset, int numElements, Buffer dst) {
/* 135 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 2);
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
/*     */   public static void copy(double[] src, int srcOffset, int numElements, Buffer dst) {
/* 147 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 3);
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
/*     */   public static void copy(char[] src, int srcOffset, Buffer dst, int numElements) {
/* 160 */     dst.limit(dst.position() + bytesToElements(dst, numElements << 1));
/* 161 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 1);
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
/*     */   public static void copy(int[] src, int srcOffset, Buffer dst, int numElements) {
/* 174 */     dst.limit(dst.position() + bytesToElements(dst, numElements << 2));
/* 175 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 2);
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
/*     */   public static void copy(long[] src, int srcOffset, Buffer dst, int numElements) {
/* 188 */     dst.limit(dst.position() + bytesToElements(dst, numElements << 3));
/* 189 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 3);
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
/*     */   public static void copy(float[] src, int srcOffset, Buffer dst, int numElements) {
/* 202 */     dst.limit(dst.position() + bytesToElements(dst, numElements << 2));
/* 203 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 2);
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
/*     */   public static void copy(double[] src, int srcOffset, Buffer dst, int numElements) {
/* 216 */     dst.limit(dst.position() + bytesToElements(dst, numElements << 3));
/* 217 */     copyJni(src, srcOffset, dst, positionInBytes(dst), numElements << 3);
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
/*     */   public static void copy(Buffer src, Buffer dst, int numElements) {
/* 230 */     int numBytes = elementsToBytes(src, numElements);
/* 231 */     dst.limit(dst.position() + bytesToElements(dst, numBytes));
/* 232 */     copyJni(src, positionInBytes(src), dst, positionInBytes(dst), numBytes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void transform(Buffer data, int dimensions, int strideInBytes, int count, Matrix4 matrix) {
/* 243 */     transform(data, dimensions, strideInBytes, count, matrix, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void transform(float[] data, int dimensions, int strideInBytes, int count, Matrix4 matrix) {
/* 254 */     transform(data, dimensions, strideInBytes, count, matrix, 0);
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
/*     */   public static void transform(Buffer data, int dimensions, int strideInBytes, int count, Matrix4 matrix, int offset) {
/* 266 */     switch (dimensions) {
/*     */       case 4:
/* 268 */         transformV4M4Jni(data, strideInBytes, count, matrix.val, positionInBytes(data) + offset);
/*     */         return;
/*     */       case 3:
/* 271 */         transformV3M4Jni(data, strideInBytes, count, matrix.val, positionInBytes(data) + offset);
/*     */         return;
/*     */       case 2:
/* 274 */         transformV2M4Jni(data, strideInBytes, count, matrix.val, positionInBytes(data) + offset);
/*     */         return;
/*     */     } 
/* 277 */     throw new IllegalArgumentException();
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
/*     */   public static void transform(float[] data, int dimensions, int strideInBytes, int count, Matrix4 matrix, int offset) {
/* 290 */     switch (dimensions) {
/*     */       case 4:
/* 292 */         transformV4M4Jni(data, strideInBytes, count, matrix.val, offset);
/*     */         return;
/*     */       case 3:
/* 295 */         transformV3M4Jni(data, strideInBytes, count, matrix.val, offset);
/*     */         return;
/*     */       case 2:
/* 298 */         transformV2M4Jni(data, strideInBytes, count, matrix.val, offset);
/*     */         return;
/*     */     } 
/* 301 */     throw new IllegalArgumentException();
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
/*     */   public static void transform(Buffer data, int dimensions, int strideInBytes, int count, Matrix3 matrix) {
/* 313 */     transform(data, dimensions, strideInBytes, count, matrix, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void transform(float[] data, int dimensions, int strideInBytes, int count, Matrix3 matrix) {
/* 324 */     transform(data, dimensions, strideInBytes, count, matrix, 0);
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
/*     */   public static void transform(Buffer data, int dimensions, int strideInBytes, int count, Matrix3 matrix, int offset) {
/* 336 */     switch (dimensions) {
/*     */       case 3:
/* 338 */         transformV3M3Jni(data, strideInBytes, count, matrix.val, positionInBytes(data) + offset);
/*     */         return;
/*     */       case 2:
/* 341 */         transformV2M3Jni(data, strideInBytes, count, matrix.val, positionInBytes(data) + offset);
/*     */         return;
/*     */     } 
/* 344 */     throw new IllegalArgumentException();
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
/*     */   public static void transform(float[] data, int dimensions, int strideInBytes, int count, Matrix3 matrix, int offset) {
/* 357 */     switch (dimensions) {
/*     */       case 3:
/* 359 */         transformV3M3Jni(data, strideInBytes, count, matrix.val, offset);
/*     */         return;
/*     */       case 2:
/* 362 */         transformV2M3Jni(data, strideInBytes, count, matrix.val, offset);
/*     */         return;
/*     */     } 
/* 365 */     throw new IllegalArgumentException();
/*     */   }
/*     */ 
/*     */   
/*     */   public static long findFloats(Buffer vertex, int strideInBytes, Buffer vertices, int numVertices) {
/* 370 */     return find(vertex, positionInBytes(vertex), strideInBytes, vertices, positionInBytes(vertices), numVertices);
/*     */   }
/*     */   
/*     */   public static long findFloats(float[] vertex, int strideInBytes, Buffer vertices, int numVertices) {
/* 374 */     return find(vertex, 0, strideInBytes, vertices, positionInBytes(vertices), numVertices);
/*     */   }
/*     */   
/*     */   public static long findFloats(Buffer vertex, int strideInBytes, float[] vertices, int numVertices) {
/* 378 */     return find(vertex, positionInBytes(vertex), strideInBytes, vertices, 0, numVertices);
/*     */   }
/*     */   
/*     */   public static long findFloats(float[] vertex, int strideInBytes, float[] vertices, int numVertices) {
/* 382 */     return find(vertex, 0, strideInBytes, vertices, 0, numVertices);
/*     */   }
/*     */   
/*     */   public static long findFloats(Buffer vertex, int strideInBytes, Buffer vertices, int numVertices, float epsilon) {
/* 386 */     return find(vertex, positionInBytes(vertex), strideInBytes, vertices, positionInBytes(vertices), numVertices, epsilon);
/*     */   }
/*     */   
/*     */   public static long findFloats(float[] vertex, int strideInBytes, Buffer vertices, int numVertices, float epsilon) {
/* 390 */     return find(vertex, 0, strideInBytes, vertices, positionInBytes(vertices), numVertices, epsilon);
/*     */   }
/*     */   
/*     */   public static long findFloats(Buffer vertex, int strideInBytes, float[] vertices, int numVertices, float epsilon) {
/* 394 */     return find(vertex, positionInBytes(vertex), strideInBytes, vertices, 0, numVertices, epsilon);
/*     */   }
/*     */   
/*     */   public static long findFloats(float[] vertex, int strideInBytes, float[] vertices, int numVertices, float epsilon) {
/* 398 */     return find(vertex, 0, strideInBytes, vertices, 0, numVertices, epsilon);
/*     */   }
/*     */   
/*     */   private static int positionInBytes(Buffer dst) {
/* 402 */     if (dst instanceof ByteBuffer)
/* 403 */       return dst.position(); 
/* 404 */     if (dst instanceof ShortBuffer)
/* 405 */       return dst.position() << 1; 
/* 406 */     if (dst instanceof CharBuffer)
/* 407 */       return dst.position() << 1; 
/* 408 */     if (dst instanceof IntBuffer)
/* 409 */       return dst.position() << 2; 
/* 410 */     if (dst instanceof LongBuffer)
/* 411 */       return dst.position() << 3; 
/* 412 */     if (dst instanceof FloatBuffer)
/* 413 */       return dst.position() << 2; 
/* 414 */     if (dst instanceof DoubleBuffer) {
/* 415 */       return dst.position() << 3;
/*     */     }
/* 417 */     throw new GdxRuntimeException("Can't copy to a " + dst.getClass().getName() + " instance");
/*     */   }
/*     */   
/*     */   private static int bytesToElements(Buffer dst, int bytes) {
/* 421 */     if (dst instanceof ByteBuffer)
/* 422 */       return bytes; 
/* 423 */     if (dst instanceof ShortBuffer)
/* 424 */       return bytes >>> 1; 
/* 425 */     if (dst instanceof CharBuffer)
/* 426 */       return bytes >>> 1; 
/* 427 */     if (dst instanceof IntBuffer)
/* 428 */       return bytes >>> 2; 
/* 429 */     if (dst instanceof LongBuffer)
/* 430 */       return bytes >>> 3; 
/* 431 */     if (dst instanceof FloatBuffer)
/* 432 */       return bytes >>> 2; 
/* 433 */     if (dst instanceof DoubleBuffer) {
/* 434 */       return bytes >>> 3;
/*     */     }
/* 436 */     throw new GdxRuntimeException("Can't copy to a " + dst.getClass().getName() + " instance");
/*     */   }
/*     */   
/*     */   private static int elementsToBytes(Buffer dst, int elements) {
/* 440 */     if (dst instanceof ByteBuffer)
/* 441 */       return elements; 
/* 442 */     if (dst instanceof ShortBuffer)
/* 443 */       return elements << 1; 
/* 444 */     if (dst instanceof CharBuffer)
/* 445 */       return elements << 1; 
/* 446 */     if (dst instanceof IntBuffer)
/* 447 */       return elements << 2; 
/* 448 */     if (dst instanceof LongBuffer)
/* 449 */       return elements << 3; 
/* 450 */     if (dst instanceof FloatBuffer)
/* 451 */       return elements << 2; 
/* 452 */     if (dst instanceof DoubleBuffer) {
/* 453 */       return elements << 3;
/*     */     }
/* 455 */     throw new GdxRuntimeException("Can't copy to a " + dst.getClass().getName() + " instance");
/*     */   }
/*     */   
/*     */   public static FloatBuffer newFloatBuffer(int numFloats) {
/* 459 */     ByteBuffer buffer = ByteBuffer.allocateDirect(numFloats * 4);
/* 460 */     buffer.order(ByteOrder.nativeOrder());
/* 461 */     return buffer.asFloatBuffer();
/*     */   }
/*     */   
/*     */   public static DoubleBuffer newDoubleBuffer(int numDoubles) {
/* 465 */     ByteBuffer buffer = ByteBuffer.allocateDirect(numDoubles * 8);
/* 466 */     buffer.order(ByteOrder.nativeOrder());
/* 467 */     return buffer.asDoubleBuffer();
/*     */   }
/*     */   
/*     */   public static ByteBuffer newByteBuffer(int numBytes) {
/* 471 */     ByteBuffer buffer = ByteBuffer.allocateDirect(numBytes);
/* 472 */     buffer.order(ByteOrder.nativeOrder());
/* 473 */     return buffer;
/*     */   }
/*     */   
/*     */   public static ShortBuffer newShortBuffer(int numShorts) {
/* 477 */     ByteBuffer buffer = ByteBuffer.allocateDirect(numShorts * 2);
/* 478 */     buffer.order(ByteOrder.nativeOrder());
/* 479 */     return buffer.asShortBuffer();
/*     */   }
/*     */   
/*     */   public static CharBuffer newCharBuffer(int numChars) {
/* 483 */     ByteBuffer buffer = ByteBuffer.allocateDirect(numChars * 2);
/* 484 */     buffer.order(ByteOrder.nativeOrder());
/* 485 */     return buffer.asCharBuffer();
/*     */   }
/*     */   
/*     */   public static IntBuffer newIntBuffer(int numInts) {
/* 489 */     ByteBuffer buffer = ByteBuffer.allocateDirect(numInts * 4);
/* 490 */     buffer.order(ByteOrder.nativeOrder());
/* 491 */     return buffer.asIntBuffer();
/*     */   }
/*     */   
/*     */   public static LongBuffer newLongBuffer(int numLongs) {
/* 495 */     ByteBuffer buffer = ByteBuffer.allocateDirect(numLongs * 8);
/* 496 */     buffer.order(ByteOrder.nativeOrder());
/* 497 */     return buffer.asLongBuffer();
/*     */   }
/*     */   
/*     */   public static void disposeUnsafeByteBuffer(ByteBuffer buffer) {
/* 501 */     int size = buffer.capacity();
/* 502 */     synchronized (unsafeBuffers) {
/* 503 */       if (!unsafeBuffers.removeValue(buffer, true))
/* 504 */         throw new IllegalArgumentException("buffer not allocated with newUnsafeByteBuffer or already disposed"); 
/*     */     } 
/* 506 */     allocatedUnsafe -= size;
/* 507 */     freeMemory(buffer);
/*     */   }
/*     */   
/*     */   public static boolean isUnsafeByteBuffer(ByteBuffer buffer) {
/* 511 */     synchronized (unsafeBuffers) {
/* 512 */       return unsafeBuffers.contains(buffer, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ByteBuffer newUnsafeByteBuffer(int numBytes) {
/* 519 */     ByteBuffer buffer = newDisposableByteBuffer(numBytes);
/* 520 */     buffer.order(ByteOrder.nativeOrder());
/* 521 */     allocatedUnsafe += numBytes;
/* 522 */     synchronized (unsafeBuffers) {
/* 523 */       unsafeBuffers.add(buffer);
/*     */     } 
/* 525 */     return buffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long getUnsafeBufferAddress(Buffer buffer) {
/* 532 */     return getBufferAddress(buffer) + buffer.position();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ByteBuffer newUnsafeByteBuffer(ByteBuffer buffer) {
/* 540 */     allocatedUnsafe += buffer.capacity();
/* 541 */     synchronized (unsafeBuffers) {
/* 542 */       unsafeBuffers.add(buffer);
/*     */     } 
/* 544 */     return buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getAllocatedBytesUnsafe() {
/* 549 */     return allocatedUnsafe;
/*     */   }
/*     */   
/*     */   private static native void freeMemory(ByteBuffer paramByteBuffer);
/*     */   
/*     */   private static native ByteBuffer newDisposableByteBuffer(int paramInt);
/*     */   
/*     */   private static native long getBufferAddress(Buffer paramBuffer);
/*     */   
/*     */   public static native void clear(ByteBuffer paramByteBuffer, int paramInt);
/*     */   
/*     */   private static native void copyJni(float[] paramArrayOffloat, Buffer paramBuffer, int paramInt1, int paramInt2);
/*     */   
/*     */   private static native void copyJni(byte[] paramArrayOfbyte, int paramInt1, Buffer paramBuffer, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void copyJni(char[] paramArrayOfchar, int paramInt1, Buffer paramBuffer, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void copyJni(short[] paramArrayOfshort, int paramInt1, Buffer paramBuffer, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void copyJni(int[] paramArrayOfint, int paramInt1, Buffer paramBuffer, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void copyJni(long[] paramArrayOflong, int paramInt1, Buffer paramBuffer, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void copyJni(float[] paramArrayOffloat, int paramInt1, Buffer paramBuffer, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void copyJni(double[] paramArrayOfdouble, int paramInt1, Buffer paramBuffer, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void copyJni(Buffer paramBuffer1, int paramInt1, Buffer paramBuffer2, int paramInt2, int paramInt3);
/*     */   
/*     */   private static native void transformV4M4Jni(Buffer paramBuffer, int paramInt1, int paramInt2, float[] paramArrayOffloat, int paramInt3);
/*     */   
/*     */   private static native void transformV4M4Jni(float[] paramArrayOffloat1, int paramInt1, int paramInt2, float[] paramArrayOffloat2, int paramInt3);
/*     */   
/*     */   private static native void transformV3M4Jni(Buffer paramBuffer, int paramInt1, int paramInt2, float[] paramArrayOffloat, int paramInt3);
/*     */   
/*     */   private static native void transformV3M4Jni(float[] paramArrayOffloat1, int paramInt1, int paramInt2, float[] paramArrayOffloat2, int paramInt3);
/*     */   
/*     */   private static native void transformV2M4Jni(Buffer paramBuffer, int paramInt1, int paramInt2, float[] paramArrayOffloat, int paramInt3);
/*     */   
/*     */   private static native void transformV2M4Jni(float[] paramArrayOffloat1, int paramInt1, int paramInt2, float[] paramArrayOffloat2, int paramInt3);
/*     */   
/*     */   private static native void transformV3M3Jni(Buffer paramBuffer, int paramInt1, int paramInt2, float[] paramArrayOffloat, int paramInt3);
/*     */   
/*     */   private static native void transformV3M3Jni(float[] paramArrayOffloat1, int paramInt1, int paramInt2, float[] paramArrayOffloat2, int paramInt3);
/*     */   
/*     */   private static native void transformV2M3Jni(Buffer paramBuffer, int paramInt1, int paramInt2, float[] paramArrayOffloat, int paramInt3);
/*     */   
/*     */   private static native void transformV2M3Jni(float[] paramArrayOffloat1, int paramInt1, int paramInt2, float[] paramArrayOffloat2, int paramInt3);
/*     */   
/*     */   private static native long find(Buffer paramBuffer1, int paramInt1, int paramInt2, Buffer paramBuffer2, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native long find(float[] paramArrayOffloat, int paramInt1, int paramInt2, Buffer paramBuffer, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native long find(Buffer paramBuffer, int paramInt1, int paramInt2, float[] paramArrayOffloat, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native long find(float[] paramArrayOffloat1, int paramInt1, int paramInt2, float[] paramArrayOffloat2, int paramInt3, int paramInt4);
/*     */   
/*     */   private static native long find(Buffer paramBuffer1, int paramInt1, int paramInt2, Buffer paramBuffer2, int paramInt3, int paramInt4, float paramFloat);
/*     */   
/*     */   private static native long find(float[] paramArrayOffloat, int paramInt1, int paramInt2, Buffer paramBuffer, int paramInt3, int paramInt4, float paramFloat);
/*     */   
/*     */   private static native long find(Buffer paramBuffer, int paramInt1, int paramInt2, float[] paramArrayOffloat, int paramInt3, int paramInt4, float paramFloat);
/*     */   
/*     */   private static native long find(float[] paramArrayOffloat1, int paramInt1, int paramInt2, float[] paramArrayOffloat2, int paramInt3, int paramInt4, float paramFloat);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\BufferUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */