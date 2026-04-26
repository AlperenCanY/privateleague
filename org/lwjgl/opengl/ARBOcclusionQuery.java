/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ARBOcclusionQuery
/*     */ {
/*     */   public static final int GL_SAMPLES_PASSED_ARB = 35092;
/*     */   public static final int GL_QUERY_COUNTER_BITS_ARB = 34916;
/*     */   public static final int GL_CURRENT_QUERY_ARB = 34917;
/*     */   public static final int GL_QUERY_RESULT_ARB = 34918;
/*     */   public static final int GL_QUERY_RESULT_AVAILABLE_ARB = 34919;
/*     */   
/*     */   static {
/*  74 */     GL.initialize();
/*     */   }
/*     */   protected ARBOcclusionQuery() {
/*  77 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  81 */     return Checks.checkFunctions(new long[] { caps.glGenQueriesARB, caps.glDeleteQueriesARB, caps.glIsQueryARB, caps.glBeginQueryARB, caps.glEndQueryARB, caps.glGetQueryivARB, caps.glGetQueryObjectivARB, caps.glGetQueryObjectuivARB });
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenQueriesARB(@NativeType("GLuint *") IntBuffer ids) {
/* 102 */     nglGenQueriesARB(ids.remaining(), MemoryUtil.memAddress(ids));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenQueriesARB() {
/* 108 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 110 */       IntBuffer ids = stack.callocInt(1);
/* 111 */       nglGenQueriesARB(1, MemoryUtil.memAddress(ids));
/* 112 */       return ids.get(0);
/*     */     } finally {
/* 114 */       stack.setPointer(stackPointer);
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
/*     */   
/*     */   public static void glDeleteQueriesARB(@NativeType("GLuint const *") IntBuffer ids) {
/* 133 */     nglDeleteQueriesARB(ids.remaining(), MemoryUtil.memAddress(ids));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteQueriesARB(@NativeType("GLuint const *") int id) {
/* 138 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 140 */       IntBuffer ids = stack.ints(id);
/* 141 */       nglDeleteQueriesARB(1, MemoryUtil.memAddress(ids));
/*     */     } finally {
/* 143 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetQueryivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 189 */     if (Checks.CHECKS) {
/* 190 */       Checks.check(params, 1);
/*     */     }
/* 192 */     nglGetQueryivARB(target, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetQueryiARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 203 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 205 */       IntBuffer params = stack.callocInt(1);
/* 206 */       nglGetQueryivARB(target, pname, MemoryUtil.memAddress(params));
/* 207 */       return params.get(0);
/*     */     } finally {
/* 209 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetQueryObjectivARB(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 226 */     if (Checks.CHECKS) {
/* 227 */       Checks.check(params, 1);
/*     */     }
/* 229 */     nglGetQueryObjectivARB(id, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetQueryObjectiARB(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/* 240 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 242 */       IntBuffer params = stack.callocInt(1);
/* 243 */       nglGetQueryObjectivARB(id, pname, MemoryUtil.memAddress(params));
/* 244 */       return params.get(0);
/*     */     } finally {
/* 246 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetQueryObjectuivARB(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/* 263 */     if (Checks.CHECKS) {
/* 264 */       Checks.check(params, 1);
/*     */     }
/* 266 */     nglGetQueryObjectuivARB(id, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetQueryObjectuiARB(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/* 277 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 279 */       IntBuffer params = stack.callocInt(1);
/* 280 */       nglGetQueryObjectuivARB(id, pname, MemoryUtil.memAddress(params));
/* 281 */       return params.get(0);
/*     */     } finally {
/* 283 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenQueriesARB(@NativeType("GLuint *") int[] ids) {
/* 289 */     long __functionAddress = (GL.getICD()).glGenQueriesARB;
/* 290 */     if (Checks.CHECKS) {
/* 291 */       Checks.check(__functionAddress);
/*     */     }
/* 293 */     JNI.callPV(ids.length, ids, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteQueriesARB(@NativeType("GLuint const *") int[] ids) {
/* 298 */     long __functionAddress = (GL.getICD()).glDeleteQueriesARB;
/* 299 */     if (Checks.CHECKS) {
/* 300 */       Checks.check(__functionAddress);
/*     */     }
/* 302 */     JNI.callPV(ids.length, ids, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetQueryivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 307 */     long __functionAddress = (GL.getICD()).glGetQueryivARB;
/* 308 */     if (Checks.CHECKS) {
/* 309 */       Checks.check(__functionAddress);
/* 310 */       Checks.check(params, 1);
/*     */     } 
/* 312 */     JNI.callPV(target, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjectivARB(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 317 */     long __functionAddress = (GL.getICD()).glGetQueryObjectivARB;
/* 318 */     if (Checks.CHECKS) {
/* 319 */       Checks.check(__functionAddress);
/* 320 */       Checks.check(params, 1);
/*     */     } 
/* 322 */     JNI.callPV(id, pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetQueryObjectuivARB(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/* 327 */     long __functionAddress = (GL.getICD()).glGetQueryObjectuivARB;
/* 328 */     if (Checks.CHECKS) {
/* 329 */       Checks.check(__functionAddress);
/* 330 */       Checks.check(params, 1);
/*     */     } 
/* 332 */     JNI.callPV(id, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglGenQueriesARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglDeleteQueriesARB(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsQueryARB(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glBeginQueryARB(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void glEndQueryARB(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   public static native void nglGetQueryivARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetQueryObjectivARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetQueryObjectuivARB(int paramInt1, int paramInt2, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBOcclusionQuery.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */