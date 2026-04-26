/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.util.Set;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EXTVertexAttrib64bit
/*     */ {
/*     */   public static final int GL_DOUBLE_VEC2_EXT = 36860;
/*     */   public static final int GL_DOUBLE_VEC3_EXT = 36861;
/*     */   public static final int GL_DOUBLE_VEC4_EXT = 36862;
/*     */   public static final int GL_DOUBLE_MAT2_EXT = 36678;
/*     */   public static final int GL_DOUBLE_MAT3_EXT = 36679;
/*     */   public static final int GL_DOUBLE_MAT4_EXT = 36680;
/*     */   public static final int GL_DOUBLE_MAT2x3_EXT = 36681;
/*     */   public static final int GL_DOUBLE_MAT2x4_EXT = 36682;
/*     */   public static final int GL_DOUBLE_MAT3x2_EXT = 36683;
/*     */   public static final int GL_DOUBLE_MAT3x4_EXT = 36684;
/*     */   public static final int GL_DOUBLE_MAT4x2_EXT = 36685;
/*     */   public static final int GL_DOUBLE_MAT4x3_EXT = 36686;
/*     */   
/*     */   static {
/*  61 */     GL.initialize();
/*     */   }
/*     */   protected EXTVertexAttrib64bit() {
/*  64 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  68 */     return Checks.checkFunctions(new long[] { caps.glVertexAttribL1dEXT, caps.glVertexAttribL2dEXT, caps.glVertexAttribL3dEXT, caps.glVertexAttribL4dEXT, caps.glVertexAttribL1dvEXT, caps.glVertexAttribL2dvEXT, caps.glVertexAttribL3dvEXT, caps.glVertexAttribL4dvEXT, caps.glVertexAttribLPointerEXT, caps.glGetVertexAttribLdvEXT,
/*     */ 
/*     */           
/*  71 */           ext.contains("GL_EXT_direct_state_access") ? caps.glVertexArrayVertexAttribLOffsetEXT : -1L });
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
/*     */   public static void glVertexAttribL1dvEXT(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/*  96 */     if (Checks.CHECKS) {
/*  97 */       Checks.check(v, 1);
/*     */     }
/*  99 */     nglVertexAttribL1dvEXT(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL2dvEXT(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 107 */     if (Checks.CHECKS) {
/* 108 */       Checks.check(v, 2);
/*     */     }
/* 110 */     nglVertexAttribL2dvEXT(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL3dvEXT(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 118 */     if (Checks.CHECKS) {
/* 119 */       Checks.check(v, 3);
/*     */     }
/* 121 */     nglVertexAttribL3dvEXT(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL4dvEXT(@NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 129 */     if (Checks.CHECKS) {
/* 130 */       Checks.check(v, 4);
/*     */     }
/* 132 */     nglVertexAttribL4dvEXT(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribLPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/* 140 */     nglVertexAttribLPointerEXT(index, size, type, stride, MemoryUtil.memAddress(pointer));
/*     */   }
/*     */   
/*     */   public static void glVertexAttribLPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/* 144 */     nglVertexAttribLPointerEXT(index, size, type, stride, pointer);
/*     */   }
/*     */   
/*     */   public static void glVertexAttribLPointerEXT(@NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLsizei") int stride, @NativeType("void const *") DoubleBuffer pointer) {
/* 148 */     nglVertexAttribLPointerEXT(index, size, 5130, stride, MemoryUtil.memAddress(pointer));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetVertexAttribLdvEXT(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer params) {
/* 156 */     if (Checks.CHECKS) {
/* 157 */       Checks.check(params, 4);
/*     */     }
/* 159 */     nglGetVertexAttribLdvEXT(index, pname, MemoryUtil.memAddress(params));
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
/*     */   public static void glVertexArrayVertexAttribLOffsetEXT(@NativeType("GLuint") int vaobj, @NativeType("GLuint") int buffer, @NativeType("GLuint") int index, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("GLintptr") long offset) {
/* 177 */     ARBVertexAttrib64Bit.glVertexArrayVertexAttribLOffsetEXT(vaobj, buffer, index, size, type, stride, offset);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL1dvEXT(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 182 */     long __functionAddress = (GL.getICD()).glVertexAttribL1dvEXT;
/* 183 */     if (Checks.CHECKS) {
/* 184 */       Checks.check(__functionAddress);
/* 185 */       Checks.check(v, 1);
/*     */     } 
/* 187 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL2dvEXT(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 192 */     long __functionAddress = (GL.getICD()).glVertexAttribL2dvEXT;
/* 193 */     if (Checks.CHECKS) {
/* 194 */       Checks.check(__functionAddress);
/* 195 */       Checks.check(v, 2);
/*     */     } 
/* 197 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL3dvEXT(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 202 */     long __functionAddress = (GL.getICD()).glVertexAttribL3dvEXT;
/* 203 */     if (Checks.CHECKS) {
/* 204 */       Checks.check(__functionAddress);
/* 205 */       Checks.check(v, 3);
/*     */     } 
/* 207 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribL4dvEXT(@NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] v) {
/* 212 */     long __functionAddress = (GL.getICD()).glVertexAttribL4dvEXT;
/* 213 */     if (Checks.CHECKS) {
/* 214 */       Checks.check(__functionAddress);
/* 215 */       Checks.check(v, 4);
/*     */     } 
/* 217 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetVertexAttribLdvEXT(@NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] params) {
/* 222 */     long __functionAddress = (GL.getICD()).glGetVertexAttribLdvEXT;
/* 223 */     if (Checks.CHECKS) {
/* 224 */       Checks.check(__functionAddress);
/* 225 */       Checks.check(params, 4);
/*     */     } 
/* 227 */     JNI.callPV(index, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glVertexAttribL1dEXT(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble);
/*     */   
/*     */   public static native void glVertexAttribL2dEXT(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*     */   
/*     */   public static native void glVertexAttribL3dEXT(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*     */   
/*     */   public static native void glVertexAttribL4dEXT(@NativeType("GLuint") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*     */   
/*     */   public static native void nglVertexAttribL1dvEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL2dvEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL3dvEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribL4dvEXT(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribLPointerEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*     */   
/*     */   public static native void nglGetVertexAttribLdvEXT(int paramInt1, int paramInt2, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTVertexAttrib64bit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */