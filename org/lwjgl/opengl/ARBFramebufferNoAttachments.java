/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.Set;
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
/*     */ public class ARBFramebufferNoAttachments
/*     */ {
/*     */   public static final int GL_FRAMEBUFFER_DEFAULT_WIDTH = 37648;
/*     */   public static final int GL_FRAMEBUFFER_DEFAULT_HEIGHT = 37649;
/*     */   public static final int GL_FRAMEBUFFER_DEFAULT_LAYERS = 37650;
/*     */   public static final int GL_FRAMEBUFFER_DEFAULT_SAMPLES = 37651;
/*     */   public static final int GL_FRAMEBUFFER_DEFAULT_FIXED_SAMPLE_LOCATIONS = 37652;
/*     */   public static final int GL_MAX_FRAMEBUFFER_WIDTH = 37653;
/*     */   public static final int GL_MAX_FRAMEBUFFER_HEIGHT = 37654;
/*     */   public static final int GL_MAX_FRAMEBUFFER_LAYERS = 37655;
/*     */   public static final int GL_MAX_FRAMEBUFFER_SAMPLES = 37656;
/*     */   
/*     */   static {
/*  66 */     GL.initialize();
/*     */   }
/*     */   protected ARBFramebufferNoAttachments() {
/*  69 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  73 */     return Checks.checkFunctions(new long[] { caps.glFramebufferParameteri, caps.glGetFramebufferParameteriv, 
/*     */           
/*  75 */           ext.contains("GL_EXT_direct_state_access") ? caps.glNamedFramebufferParameteriEXT : -1L, 
/*  76 */           ext.contains("GL_EXT_direct_state_access") ? caps.glGetNamedFramebufferParameterivEXT : -1L });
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
/*     */   public static void glFramebufferParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint") int param) {
/*  90 */     GL43C.glFramebufferParameteri(target, pname, param);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGetFramebufferParameteriv(int target, int pname, long params) {
/*  97 */     GL43C.nglGetFramebufferParameteriv(target, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetFramebufferParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 108 */     GL43C.glGetFramebufferParameteriv(target, pname, params);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetFramebufferParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 119 */     return GL43C.glGetFramebufferParameteri(target, pname);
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
/*     */   public static void glGetNamedFramebufferParameterivEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 146 */     if (Checks.CHECKS) {
/* 147 */       Checks.check(params, 1);
/*     */     }
/* 149 */     nglGetNamedFramebufferParameterivEXT(framebuffer, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetNamedFramebufferParameteriEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int pname) {
/* 160 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 162 */       IntBuffer params = stack.callocInt(1);
/* 163 */       nglGetNamedFramebufferParameterivEXT(framebuffer, pname, MemoryUtil.memAddress(params));
/* 164 */       return params.get(0);
/*     */     } finally {
/* 166 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetFramebufferParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 172 */     GL43C.glGetFramebufferParameteriv(target, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetNamedFramebufferParameterivEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 177 */     long __functionAddress = (GL.getICD()).glGetNamedFramebufferParameterivEXT;
/* 178 */     if (Checks.CHECKS) {
/* 179 */       Checks.check(__functionAddress);
/* 180 */       Checks.check(params, 1);
/*     */     } 
/* 182 */     JNI.callPV(framebuffer, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glNamedFramebufferParameteriEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3);
/*     */   
/*     */   public static native void nglGetNamedFramebufferParameterivEXT(int paramInt1, int paramInt2, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBFramebufferNoAttachments.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */