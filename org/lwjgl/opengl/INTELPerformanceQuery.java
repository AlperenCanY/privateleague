/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ public class INTELPerformanceQuery
/*     */ {
/*     */   public static final int GL_PERFQUERY_SINGLE_CONTEXT_INTEL = 0;
/*     */   public static final int GL_PERFQUERY_GLOBAL_CONTEXT_INTEL = 1;
/*     */   public static final int GL_PERFQUERY_WAIT_INTEL = 33787;
/*     */   public static final int GL_PERFQUERY_FLUSH_INTEL = 33786;
/*     */   public static final int GL_PERFQUERY_DONOT_FLUSH_INTEL = 33785;
/*     */   public static final int GL_PERFQUERY_COUNTER_EVENT_INTEL = 38128;
/*     */   public static final int GL_PERFQUERY_COUNTER_DURATION_NORM_INTEL = 38129;
/*     */   public static final int GL_PERFQUERY_COUNTER_DURATION_RAW_INTEL = 38130;
/*     */   public static final int GL_PERFQUERY_COUNTER_THROUGHPUT_INTEL = 38131;
/*     */   public static final int GL_PERFQUERY_COUNTER_RAW_INTEL = 38132;
/*     */   public static final int GL_PERFQUERY_COUNTER_TIMESTAMP_INTEL = 38133;
/*     */   public static final int GL_PERFQUERY_COUNTER_DATA_UINT32_INTEL = 38136;
/*     */   public static final int GL_PERFQUERY_COUNTER_DATA_UINT64_INTEL = 38137;
/*     */   public static final int GL_PERFQUERY_COUNTER_DATA_FLOAT_INTEL = 38138;
/*     */   public static final int GL_PERFQUERY_COUNTER_DATA_DOUBLE_INTEL = 38139;
/*     */   public static final int GL_PERFQUERY_COUNTER_DATA_BOOL32_INTEL = 38140;
/*     */   public static final int GL_PERFQUERY_QUERY_NAME_LENGTH_MAX_INTEL = 38141;
/*     */   public static final int GL_PERFQUERY_COUNTER_NAME_LENGTH_MAX_INTEL = 38142;
/*     */   public static final int GL_PERFQUERY_COUNTER_DESC_LENGTH_MAX_INTEL = 38143;
/*     */   public static final int GL_PERFQUERY_GPA_EXTENDED_COUNTERS_INTEL = 38144;
/*     */   
/*     */   static {
/*  85 */     GL.initialize();
/*     */   }
/*     */   protected INTELPerformanceQuery() {
/*  88 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  92 */     return Checks.checkFunctions(new long[] { caps.glBeginPerfQueryINTEL, caps.glCreatePerfQueryINTEL, caps.glDeletePerfQueryINTEL, caps.glEndPerfQueryINTEL, caps.glGetFirstPerfQueryIdINTEL, caps.glGetNextPerfQueryIdINTEL, caps.glGetPerfCounterInfoINTEL, caps.glGetPerfQueryDataINTEL, caps.glGetPerfQueryIdByNameINTEL, caps.glGetPerfQueryInfoINTEL });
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
/*     */   public static void glCreatePerfQueryINTEL(@NativeType("GLuint") int queryId, @NativeType("GLuint *") IntBuffer queryHandle) {
/* 108 */     if (Checks.CHECKS) {
/* 109 */       Checks.check(queryHandle, 1);
/*     */     }
/* 111 */     nglCreatePerfQueryINTEL(queryId, MemoryUtil.memAddress(queryHandle));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glCreatePerfQueryINTEL(@NativeType("GLuint") int queryId) {
/* 116 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 118 */       IntBuffer queryHandle = stack.callocInt(1);
/* 119 */       nglCreatePerfQueryINTEL(queryId, MemoryUtil.memAddress(queryHandle));
/* 120 */       return queryHandle.get(0);
/*     */     } finally {
/* 122 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetFirstPerfQueryIdINTEL(@NativeType("GLuint *") IntBuffer queryId) {
/* 139 */     if (Checks.CHECKS) {
/* 140 */       Checks.check(queryId, 1);
/*     */     }
/* 142 */     nglGetFirstPerfQueryIdINTEL(MemoryUtil.memAddress(queryId));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetFirstPerfQueryIdINTEL() {
/* 147 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 149 */       IntBuffer queryId = stack.callocInt(1);
/* 150 */       nglGetFirstPerfQueryIdINTEL(MemoryUtil.memAddress(queryId));
/* 151 */       return queryId.get(0);
/*     */     } finally {
/* 153 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetNextPerfQueryIdINTEL(@NativeType("GLuint") int queryId, @NativeType("GLuint *") IntBuffer nextQueryId) {
/* 162 */     if (Checks.CHECKS) {
/* 163 */       Checks.check(nextQueryId, 1);
/*     */     }
/* 165 */     nglGetNextPerfQueryIdINTEL(queryId, MemoryUtil.memAddress(nextQueryId));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetNextPerfQueryIdINTEL(@NativeType("GLuint") int queryId) {
/* 170 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 172 */       IntBuffer nextQueryId = stack.callocInt(1);
/* 173 */       nglGetNextPerfQueryIdINTEL(queryId, MemoryUtil.memAddress(nextQueryId));
/* 174 */       return nextQueryId.get(0);
/*     */     } finally {
/* 176 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetPerfCounterInfoINTEL(@NativeType("GLuint") int queryId, @NativeType("GLuint") int counterId, @NativeType("GLchar *") ByteBuffer counterName, @NativeType("GLchar *") ByteBuffer counterDesc, @NativeType("GLuint *") IntBuffer counterOffset, @NativeType("GLuint *") IntBuffer counterDataSize, @NativeType("GLuint *") IntBuffer counterTypeEnum, @NativeType("GLuint *") IntBuffer counterDataTypeEnum, @NativeType("GLuint64 *") LongBuffer rawCounterMaxValue) {
/* 185 */     if (Checks.CHECKS) {
/* 186 */       Checks.check(counterOffset, 1);
/* 187 */       Checks.check(counterDataSize, 1);
/* 188 */       Checks.check(counterTypeEnum, 1);
/* 189 */       Checks.check(counterDataTypeEnum, 1);
/* 190 */       Checks.check(rawCounterMaxValue, 1);
/*     */     } 
/* 192 */     nglGetPerfCounterInfoINTEL(queryId, counterId, counterName.remaining(), MemoryUtil.memAddress(counterName), counterDesc.remaining(), MemoryUtil.memAddress(counterDesc), MemoryUtil.memAddress(counterOffset), MemoryUtil.memAddress(counterDataSize), MemoryUtil.memAddress(counterTypeEnum), MemoryUtil.memAddress(counterDataTypeEnum), MemoryUtil.memAddress(rawCounterMaxValue));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetPerfQueryDataINTEL(@NativeType("GLuint") int queryHandle, @NativeType("GLuint") int flags, @NativeType("void *") ByteBuffer data, @NativeType("GLuint *") IntBuffer bytesWritten) {
/* 200 */     if (Checks.CHECKS) {
/* 201 */       Checks.check(bytesWritten, 1);
/*     */     }
/* 203 */     nglGetPerfQueryDataINTEL(queryHandle, flags, data.remaining(), MemoryUtil.memAddress(data), MemoryUtil.memAddress(bytesWritten));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetPerfQueryIdByNameINTEL(@NativeType("GLchar *") ByteBuffer queryName, @NativeType("GLuint *") IntBuffer queryId) {
/* 211 */     if (Checks.CHECKS) {
/* 212 */       Checks.checkNT1(queryName);
/* 213 */       Checks.check(queryId, 1);
/*     */     } 
/* 215 */     nglGetPerfQueryIdByNameINTEL(MemoryUtil.memAddress(queryName), MemoryUtil.memAddress(queryId));
/*     */   }
/*     */   
/*     */   public static void glGetPerfQueryIdByNameINTEL(@NativeType("GLchar *") CharSequence queryName, @NativeType("GLuint *") IntBuffer queryId) {
/* 219 */     if (Checks.CHECKS) {
/* 220 */       Checks.check(queryId, 1);
/*     */     }
/* 222 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 224 */       stack.nASCII(queryName, true);
/* 225 */       long queryNameEncoded = stack.getPointerAddress();
/* 226 */       nglGetPerfQueryIdByNameINTEL(queryNameEncoded, MemoryUtil.memAddress(queryId));
/*     */     } finally {
/* 228 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetPerfQueryIdByNameINTEL(@NativeType("GLchar *") CharSequence queryName) {
/* 234 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 236 */       stack.nASCII(queryName, true);
/* 237 */       long queryNameEncoded = stack.getPointerAddress();
/* 238 */       IntBuffer queryId = stack.callocInt(1);
/* 239 */       nglGetPerfQueryIdByNameINTEL(queryNameEncoded, MemoryUtil.memAddress(queryId));
/* 240 */       return queryId.get(0);
/*     */     } finally {
/* 242 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetPerfQueryInfoINTEL(@NativeType("GLuint") int queryId, @NativeType("GLchar *") ByteBuffer queryName, @NativeType("GLuint *") IntBuffer dataSize, @NativeType("GLuint *") IntBuffer noCounters, @NativeType("GLuint *") IntBuffer noInstances, @NativeType("GLuint *") IntBuffer capsMask) {
/* 251 */     if (Checks.CHECKS) {
/* 252 */       Checks.check(dataSize, 1);
/* 253 */       Checks.check(noCounters, 1);
/* 254 */       Checks.check(noInstances, 1);
/* 255 */       Checks.check(capsMask, 1);
/*     */     } 
/* 257 */     nglGetPerfQueryInfoINTEL(queryId, queryName.remaining(), MemoryUtil.memAddress(queryName), MemoryUtil.memAddress(dataSize), MemoryUtil.memAddress(noCounters), MemoryUtil.memAddress(noInstances), MemoryUtil.memAddress(capsMask));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glCreatePerfQueryINTEL(@NativeType("GLuint") int queryId, @NativeType("GLuint *") int[] queryHandle) {
/* 262 */     long __functionAddress = (GL.getICD()).glCreatePerfQueryINTEL;
/* 263 */     if (Checks.CHECKS) {
/* 264 */       Checks.check(__functionAddress);
/* 265 */       Checks.check(queryHandle, 1);
/*     */     } 
/* 267 */     JNI.callPV(queryId, queryHandle, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetFirstPerfQueryIdINTEL(@NativeType("GLuint *") int[] queryId) {
/* 272 */     long __functionAddress = (GL.getICD()).glGetFirstPerfQueryIdINTEL;
/* 273 */     if (Checks.CHECKS) {
/* 274 */       Checks.check(__functionAddress);
/* 275 */       Checks.check(queryId, 1);
/*     */     } 
/* 277 */     JNI.callPV(queryId, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetNextPerfQueryIdINTEL(@NativeType("GLuint") int queryId, @NativeType("GLuint *") int[] nextQueryId) {
/* 282 */     long __functionAddress = (GL.getICD()).glGetNextPerfQueryIdINTEL;
/* 283 */     if (Checks.CHECKS) {
/* 284 */       Checks.check(__functionAddress);
/* 285 */       Checks.check(nextQueryId, 1);
/*     */     } 
/* 287 */     JNI.callPV(queryId, nextQueryId, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfCounterInfoINTEL(@NativeType("GLuint") int queryId, @NativeType("GLuint") int counterId, @NativeType("GLchar *") ByteBuffer counterName, @NativeType("GLchar *") ByteBuffer counterDesc, @NativeType("GLuint *") int[] counterOffset, @NativeType("GLuint *") int[] counterDataSize, @NativeType("GLuint *") int[] counterTypeEnum, @NativeType("GLuint *") int[] counterDataTypeEnum, @NativeType("GLuint64 *") long[] rawCounterMaxValue) {
/* 292 */     long __functionAddress = (GL.getICD()).glGetPerfCounterInfoINTEL;
/* 293 */     if (Checks.CHECKS) {
/* 294 */       Checks.check(__functionAddress);
/* 295 */       Checks.check(counterOffset, 1);
/* 296 */       Checks.check(counterDataSize, 1);
/* 297 */       Checks.check(counterTypeEnum, 1);
/* 298 */       Checks.check(counterDataTypeEnum, 1);
/* 299 */       Checks.check(rawCounterMaxValue, 1);
/*     */     } 
/* 301 */     JNI.callPPPPPPPV(queryId, counterId, counterName.remaining(), MemoryUtil.memAddress(counterName), counterDesc.remaining(), MemoryUtil.memAddress(counterDesc), counterOffset, counterDataSize, counterTypeEnum, counterDataTypeEnum, rawCounterMaxValue, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfQueryDataINTEL(@NativeType("GLuint") int queryHandle, @NativeType("GLuint") int flags, @NativeType("void *") ByteBuffer data, @NativeType("GLuint *") int[] bytesWritten) {
/* 306 */     long __functionAddress = (GL.getICD()).glGetPerfQueryDataINTEL;
/* 307 */     if (Checks.CHECKS) {
/* 308 */       Checks.check(__functionAddress);
/* 309 */       Checks.check(bytesWritten, 1);
/*     */     } 
/* 311 */     JNI.callPPV(queryHandle, flags, data.remaining(), MemoryUtil.memAddress(data), bytesWritten, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfQueryIdByNameINTEL(@NativeType("GLchar *") ByteBuffer queryName, @NativeType("GLuint *") int[] queryId) {
/* 316 */     long __functionAddress = (GL.getICD()).glGetPerfQueryIdByNameINTEL;
/* 317 */     if (Checks.CHECKS) {
/* 318 */       Checks.check(__functionAddress);
/* 319 */       Checks.checkNT1(queryName);
/* 320 */       Checks.check(queryId, 1);
/*     */     } 
/* 322 */     JNI.callPPV(MemoryUtil.memAddress(queryName), queryId, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfQueryIdByNameINTEL(@NativeType("GLchar *") CharSequence queryName, @NativeType("GLuint *") int[] queryId) {
/* 327 */     long __functionAddress = (GL.getICD()).glGetPerfQueryIdByNameINTEL;
/* 328 */     if (Checks.CHECKS) {
/* 329 */       Checks.check(__functionAddress);
/* 330 */       Checks.check(queryId, 1);
/*     */     } 
/* 332 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 334 */       stack.nASCII(queryName, true);
/* 335 */       long queryNameEncoded = stack.getPointerAddress();
/* 336 */       JNI.callPPV(queryNameEncoded, queryId, __functionAddress);
/*     */     } finally {
/* 338 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfQueryInfoINTEL(@NativeType("GLuint") int queryId, @NativeType("GLchar *") ByteBuffer queryName, @NativeType("GLuint *") int[] dataSize, @NativeType("GLuint *") int[] noCounters, @NativeType("GLuint *") int[] noInstances, @NativeType("GLuint *") int[] capsMask) {
/* 344 */     long __functionAddress = (GL.getICD()).glGetPerfQueryInfoINTEL;
/* 345 */     if (Checks.CHECKS) {
/* 346 */       Checks.check(__functionAddress);
/* 347 */       Checks.check(dataSize, 1);
/* 348 */       Checks.check(noCounters, 1);
/* 349 */       Checks.check(noInstances, 1);
/* 350 */       Checks.check(capsMask, 1);
/*     */     } 
/* 352 */     JNI.callPPPPPV(queryId, queryName.remaining(), MemoryUtil.memAddress(queryName), dataSize, noCounters, noInstances, capsMask, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glBeginPerfQueryINTEL(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglCreatePerfQueryINTEL(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glDeletePerfQueryINTEL(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glEndPerfQueryINTEL(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglGetFirstPerfQueryIdINTEL(long paramLong);
/*     */   
/*     */   public static native void nglGetNextPerfQueryIdINTEL(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGetPerfCounterInfoINTEL(int paramInt1, int paramInt2, int paramInt3, long paramLong1, int paramInt4, long paramLong2, long paramLong3, long paramLong4, long paramLong5, long paramLong6, long paramLong7);
/*     */   
/*     */   public static native void nglGetPerfQueryDataINTEL(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nglGetPerfQueryIdByNameINTEL(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nglGetPerfQueryInfoINTEL(int paramInt1, int paramInt2, long paramLong1, long paramLong2, long paramLong3, long paramLong4, long paramLong5);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\INTELPerformanceQuery.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */