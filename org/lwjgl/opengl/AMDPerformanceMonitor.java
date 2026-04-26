/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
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
/*     */ public class AMDPerformanceMonitor
/*     */ {
/*     */   public static final int GL_COUNTER_TYPE_AMD = 35776;
/*     */   public static final int GL_COUNTER_RANGE_AMD = 35777;
/*     */   public static final int GL_UNSIGNED_INT64_AMD = 35778;
/*     */   public static final int GL_PERCENTAGE_AMD = 35779;
/*     */   public static final int GL_PERFMON_RESULT_AVAILABLE_AMD = 35780;
/*     */   public static final int GL_PERFMON_RESULT_SIZE_AMD = 35781;
/*     */   public static final int GL_PERFMON_RESULT_AMD = 35782;
/*     */   
/*     */   static {
/*  45 */     GL.initialize();
/*     */   }
/*     */   protected AMDPerformanceMonitor() {
/*  48 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  52 */     return Checks.checkFunctions(new long[] { caps.glGetPerfMonitorGroupsAMD, caps.glGetPerfMonitorCountersAMD, caps.glGetPerfMonitorGroupStringAMD, caps.glGetPerfMonitorCounterStringAMD, caps.glGetPerfMonitorCounterInfoAMD, caps.glGenPerfMonitorsAMD, caps.glDeletePerfMonitorsAMD, caps.glSelectPerfMonitorCountersAMD, caps.glBeginPerfMonitorAMD, caps.glEndPerfMonitorAMD, caps.glGetPerfMonitorCounterDataAMD });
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
/*     */   public static void glGetPerfMonitorGroupsAMD(@Nullable @NativeType("GLint *") IntBuffer numGroups, @Nullable @NativeType("GLuint *") IntBuffer groups) {
/*  64 */     if (Checks.CHECKS) {
/*  65 */       Checks.checkSafe(numGroups, 1);
/*     */     }
/*  67 */     nglGetPerfMonitorGroupsAMD(MemoryUtil.memAddressSafe(numGroups), Checks.remainingSafe(groups), MemoryUtil.memAddressSafe(groups));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorCountersAMD(@NativeType("GLuint") int group, @NativeType("GLint *") IntBuffer numCounters, @NativeType("GLint *") IntBuffer maxActiveCounters, @NativeType("GLuint *") IntBuffer counters) {
/*  75 */     if (Checks.CHECKS) {
/*  76 */       Checks.check(numCounters, 1);
/*  77 */       Checks.check(maxActiveCounters, 1);
/*     */     } 
/*  79 */     nglGetPerfMonitorCountersAMD(group, MemoryUtil.memAddress(numCounters), MemoryUtil.memAddress(maxActiveCounters), counters.remaining(), MemoryUtil.memAddress(counters));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorGroupStringAMD(@NativeType("GLuint") int group, @NativeType("GLsizei *") IntBuffer length, @NativeType("GLchar *") ByteBuffer groupString) {
/*  87 */     if (Checks.CHECKS) {
/*  88 */       Checks.check(length, 1);
/*     */     }
/*  90 */     nglGetPerfMonitorGroupStringAMD(group, groupString.remaining(), MemoryUtil.memAddress(length), MemoryUtil.memAddress(groupString));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorCounterStringAMD(@NativeType("GLuint") int group, @NativeType("GLuint") int counter, @Nullable @NativeType("GLsizei *") IntBuffer length, @Nullable @NativeType("GLchar *") ByteBuffer counterString) {
/*  98 */     if (Checks.CHECKS) {
/*  99 */       Checks.checkSafe(length, 1);
/*     */     }
/* 101 */     nglGetPerfMonitorCounterStringAMD(group, counter, Checks.remainingSafe(counterString), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddressSafe(counterString));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorCounterInfoAMD(@NativeType("GLuint") int group, @NativeType("GLuint") int counter, @NativeType("GLenum") int pname, @NativeType("void *") ByteBuffer data) {
/* 109 */     if (Checks.CHECKS) {
/* 110 */       Checks.check(data, 4);
/*     */     }
/* 112 */     nglGetPerfMonitorCounterInfoAMD(group, counter, pname, MemoryUtil.memAddress(data));
/*     */   }
/*     */   
/*     */   public static void glGetPerfMonitorCounterInfoAMD(@NativeType("GLuint") int group, @NativeType("GLuint") int counter, @NativeType("GLenum") int pname, @NativeType("void *") IntBuffer data) {
/* 116 */     if (Checks.CHECKS) {
/* 117 */       Checks.check(data, 1);
/*     */     }
/* 119 */     nglGetPerfMonitorCounterInfoAMD(group, counter, pname, MemoryUtil.memAddress(data));
/*     */   }
/*     */   
/*     */   public static void glGetPerfMonitorCounterInfoAMD(@NativeType("GLuint") int group, @NativeType("GLuint") int counter, @NativeType("GLenum") int pname, @NativeType("void *") FloatBuffer data) {
/* 123 */     if (Checks.CHECKS) {
/* 124 */       Checks.check(data, 1);
/*     */     }
/* 126 */     nglGetPerfMonitorCounterInfoAMD(group, counter, pname, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenPerfMonitorsAMD(@NativeType("GLuint *") IntBuffer monitors) {
/* 134 */     nglGenPerfMonitorsAMD(monitors.remaining(), MemoryUtil.memAddress(monitors));
/*     */   }
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenPerfMonitorsAMD() {
/* 139 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 141 */       IntBuffer monitors = stack.callocInt(1);
/* 142 */       nglGenPerfMonitorsAMD(1, MemoryUtil.memAddress(monitors));
/* 143 */       return monitors.get(0);
/*     */     } finally {
/* 145 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeletePerfMonitorsAMD(@NativeType("GLuint *") IntBuffer monitors) {
/* 154 */     nglDeletePerfMonitorsAMD(monitors.remaining(), MemoryUtil.memAddress(monitors));
/*     */   }
/*     */   
/*     */   public static void glDeletePerfMonitorsAMD(@NativeType("GLuint *") int monitor) {
/* 158 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 160 */       IntBuffer monitors = stack.ints(monitor);
/* 161 */       nglDeletePerfMonitorsAMD(1, MemoryUtil.memAddress(monitors));
/*     */     } finally {
/* 163 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSelectPerfMonitorCountersAMD(@NativeType("GLuint") int monitor, @NativeType("GLboolean") boolean enable, @NativeType("GLuint") int group, @NativeType("GLuint *") IntBuffer counterList) {
/* 172 */     nglSelectPerfMonitorCountersAMD(monitor, enable, group, counterList.remaining(), MemoryUtil.memAddress(counterList));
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
/*     */   public static void glGetPerfMonitorCounterDataAMD(@NativeType("GLuint") int monitor, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer data, @Nullable @NativeType("GLint *") IntBuffer bytesWritten) {
/* 188 */     if (Checks.CHECKS) {
/* 189 */       Checks.checkSafe(bytesWritten, 1);
/*     */     }
/* 191 */     nglGetPerfMonitorCounterDataAMD(monitor, pname, data.remaining(), MemoryUtil.memAddress(data), MemoryUtil.memAddressSafe(bytesWritten));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorGroupsAMD(@Nullable @NativeType("GLint *") int[] numGroups, @Nullable @NativeType("GLuint *") int[] groups) {
/* 196 */     long __functionAddress = (GL.getICD()).glGetPerfMonitorGroupsAMD;
/* 197 */     if (Checks.CHECKS) {
/* 198 */       Checks.check(__functionAddress);
/* 199 */       Checks.checkSafe(numGroups, 1);
/*     */     } 
/* 201 */     JNI.callPPV(numGroups, Checks.lengthSafe(groups), groups, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorCountersAMD(@NativeType("GLuint") int group, @NativeType("GLint *") int[] numCounters, @NativeType("GLint *") int[] maxActiveCounters, @NativeType("GLuint *") int[] counters) {
/* 206 */     long __functionAddress = (GL.getICD()).glGetPerfMonitorCountersAMD;
/* 207 */     if (Checks.CHECKS) {
/* 208 */       Checks.check(__functionAddress);
/* 209 */       Checks.check(numCounters, 1);
/* 210 */       Checks.check(maxActiveCounters, 1);
/*     */     } 
/* 212 */     JNI.callPPPV(group, numCounters, maxActiveCounters, counters.length, counters, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorGroupStringAMD(@NativeType("GLuint") int group, @NativeType("GLsizei *") int[] length, @NativeType("GLchar *") ByteBuffer groupString) {
/* 217 */     long __functionAddress = (GL.getICD()).glGetPerfMonitorGroupStringAMD;
/* 218 */     if (Checks.CHECKS) {
/* 219 */       Checks.check(__functionAddress);
/* 220 */       Checks.check(length, 1);
/*     */     } 
/* 222 */     JNI.callPPV(group, groupString.remaining(), length, MemoryUtil.memAddress(groupString), __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorCounterStringAMD(@NativeType("GLuint") int group, @NativeType("GLuint") int counter, @Nullable @NativeType("GLsizei *") int[] length, @Nullable @NativeType("GLchar *") ByteBuffer counterString) {
/* 227 */     long __functionAddress = (GL.getICD()).glGetPerfMonitorCounterStringAMD;
/* 228 */     if (Checks.CHECKS) {
/* 229 */       Checks.check(__functionAddress);
/* 230 */       Checks.checkSafe(length, 1);
/*     */     } 
/* 232 */     JNI.callPPV(group, counter, Checks.remainingSafe(counterString), length, MemoryUtil.memAddressSafe(counterString), __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorCounterInfoAMD(@NativeType("GLuint") int group, @NativeType("GLuint") int counter, @NativeType("GLenum") int pname, @NativeType("void *") int[] data) {
/* 237 */     long __functionAddress = (GL.getICD()).glGetPerfMonitorCounterInfoAMD;
/* 238 */     if (Checks.CHECKS) {
/* 239 */       Checks.check(__functionAddress);
/* 240 */       Checks.check(data, 1);
/*     */     } 
/* 242 */     JNI.callPV(group, counter, pname, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorCounterInfoAMD(@NativeType("GLuint") int group, @NativeType("GLuint") int counter, @NativeType("GLenum") int pname, @NativeType("void *") float[] data) {
/* 247 */     long __functionAddress = (GL.getICD()).glGetPerfMonitorCounterInfoAMD;
/* 248 */     if (Checks.CHECKS) {
/* 249 */       Checks.check(__functionAddress);
/* 250 */       Checks.check(data, 1);
/*     */     } 
/* 252 */     JNI.callPV(group, counter, pname, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenPerfMonitorsAMD(@NativeType("GLuint *") int[] monitors) {
/* 257 */     long __functionAddress = (GL.getICD()).glGenPerfMonitorsAMD;
/* 258 */     if (Checks.CHECKS) {
/* 259 */       Checks.check(__functionAddress);
/*     */     }
/* 261 */     JNI.callPV(monitors.length, monitors, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeletePerfMonitorsAMD(@NativeType("GLuint *") int[] monitors) {
/* 266 */     long __functionAddress = (GL.getICD()).glDeletePerfMonitorsAMD;
/* 267 */     if (Checks.CHECKS) {
/* 268 */       Checks.check(__functionAddress);
/*     */     }
/* 270 */     JNI.callPV(monitors.length, monitors, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSelectPerfMonitorCountersAMD(@NativeType("GLuint") int monitor, @NativeType("GLboolean") boolean enable, @NativeType("GLuint") int group, @NativeType("GLuint *") int[] counterList) {
/* 275 */     long __functionAddress = (GL.getICD()).glSelectPerfMonitorCountersAMD;
/* 276 */     if (Checks.CHECKS) {
/* 277 */       Checks.check(__functionAddress);
/*     */     }
/* 279 */     JNI.callPV(monitor, enable, group, counterList.length, counterList, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetPerfMonitorCounterDataAMD(@NativeType("GLuint") int monitor, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] data, @Nullable @NativeType("GLint *") int[] bytesWritten) {
/* 284 */     long __functionAddress = (GL.getICD()).glGetPerfMonitorCounterDataAMD;
/* 285 */     if (Checks.CHECKS) {
/* 286 */       Checks.check(__functionAddress);
/* 287 */       Checks.checkSafe(bytesWritten, 1);
/*     */     } 
/* 289 */     JNI.callPPV(monitor, pname, data.length, data, bytesWritten, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglGetPerfMonitorGroupsAMD(long paramLong1, int paramInt, long paramLong2);
/*     */   
/*     */   public static native void nglGetPerfMonitorCountersAMD(int paramInt1, long paramLong1, long paramLong2, int paramInt2, long paramLong3);
/*     */   
/*     */   public static native void nglGetPerfMonitorGroupStringAMD(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nglGetPerfMonitorCounterStringAMD(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2);
/*     */   
/*     */   public static native void nglGetPerfMonitorCounterInfoAMD(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void nglGenPerfMonitorsAMD(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglDeletePerfMonitorsAMD(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglSelectPerfMonitorCountersAMD(int paramInt1, boolean paramBoolean, int paramInt2, int paramInt3, long paramLong);
/*     */   
/*     */   public static native void glBeginPerfMonitorAMD(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glEndPerfMonitorAMD(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglGetPerfMonitorCounterDataAMD(int paramInt1, int paramInt2, int paramInt3, long paramLong1, long paramLong2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\AMDPerformanceMonitor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */