/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GLXAMDGPUAssociation
/*     */ {
/*     */   public static final int GLX_GPU_VENDOR_AMD = 7936;
/*     */   public static final int GLX_GPU_RENDERER_STRING_AMD = 7937;
/*     */   public static final int GLX_GPU_OPENGL_VERSION_STRING_AMD = 7938;
/*     */   public static final int GLX_GPU_FASTEST_TARGET_GPUS_AMD = 8610;
/*     */   public static final int GLX_GPU_RAM_AMD = 8611;
/*     */   public static final int GLX_GPU_CLOCK_AMD = 8612;
/*     */   public static final int GLX_GPU_NUM_PIPES_AMD = 8613;
/*     */   public static final int GLX_GPU_NUM_SIMD_AMD = 8614;
/*     */   public static final int GLX_GPU_NUM_RB_AMD = 8615;
/*     */   public static final int GLX_GPU_NUM_SPI_AMD = 8616;
/*     */   
/*     */   protected GLXAMDGPUAssociation() {
/*  44 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  48 */     return Checks.checkFunctions(new long[] { caps.glXBlitContextFramebufferAMD, caps.glXCreateAssociatedContextAMD, caps.glXCreateAssociatedContextAttribsAMD, caps.glXDeleteAssociatedContextAMD, caps.glXGetContextGPUIDAMD, caps.glXGetCurrentAssociatedContextAMD, caps.glXGetGPUIDsAMD, caps.glXGetGPUInfoAMD, caps.glXMakeAssociatedContextCurrentAMD });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glXBlitContextFramebufferAMD(@NativeType("GLXContext") long dstCtx, @NativeType("GLint") int srcX0, @NativeType("GLint") int srcY0, @NativeType("GLint") int srcX1, @NativeType("GLint") int srcY1, @NativeType("GLint") int dstX0, @NativeType("GLint") int dstY0, @NativeType("GLint") int dstX1, @NativeType("GLint") int dstY1, @NativeType("GLbitfield") int mask, @NativeType("GLenum") int filter) {
/*  58 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXBlitContextFramebufferAMD;
/*  59 */     if (Checks.CHECKS) {
/*  60 */       Checks.check(__functionAddress);
/*  61 */       Checks.check(dstCtx);
/*     */     } 
/*  63 */     JNI.callPV(dstCtx, srcX0, srcY0, srcX1, srcY1, dstX0, dstY0, dstX1, dstY1, mask, filter, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXContext")
/*     */   public static long glXCreateAssociatedContextAMD(@NativeType("unsigned int") int id, @NativeType("GLXContext") long share_list) {
/*  71 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateAssociatedContextAMD;
/*  72 */     if (Checks.CHECKS) {
/*  73 */       Checks.check(__functionAddress);
/*  74 */       Checks.check(share_list);
/*     */     } 
/*  76 */     return JNI.callPP(id, share_list, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXCreateAssociatedContextAttribsAMD(int id, long share_context, long attribList) {
/*  83 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateAssociatedContextAttribsAMD;
/*  84 */     if (Checks.CHECKS) {
/*  85 */       Checks.check(__functionAddress);
/*  86 */       Checks.check(share_context);
/*     */     } 
/*  88 */     return JNI.callPPP(id, share_context, attribList, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLXContext")
/*     */   public static long glXCreateAssociatedContextAttribsAMD(@NativeType("unsigned int") int id, @NativeType("GLXContext") long share_context, @NativeType("int const *") IntBuffer attribList) {
/*  94 */     if (Checks.CHECKS) {
/*  95 */       Checks.checkNT(attribList);
/*     */     }
/*  97 */     return nglXCreateAssociatedContextAttribsAMD(id, share_context, MemoryUtil.memAddress(attribList));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXDeleteAssociatedContextAMD(@NativeType("GLXContext") long ctx) {
/* 109 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXDeleteAssociatedContextAMD;
/* 110 */     if (Checks.CHECKS) {
/* 111 */       Checks.check(__functionAddress);
/* 112 */       Checks.check(ctx);
/*     */     } 
/* 114 */     return (JNI.callPI(ctx, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("unsigned int")
/*     */   public static int glXGetContextGPUIDAMD(@NativeType("GLXContext") long ctx) {
/* 126 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetContextGPUIDAMD;
/* 127 */     if (Checks.CHECKS) {
/* 128 */       Checks.check(__functionAddress);
/* 129 */       Checks.check(ctx);
/*     */     } 
/* 131 */     return JNI.callPI(ctx, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXContext")
/*     */   public static long glXGetCurrentAssociatedContextAMD() {
/* 139 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetCurrentAssociatedContextAMD;
/* 140 */     if (Checks.CHECKS) {
/* 141 */       Checks.check(__functionAddress);
/*     */     }
/* 143 */     return JNI.callP(__functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("unsigned int")
/*     */   public static int glXGetGPUIDsAMD(@NativeType("unsigned int") int maxCount, @NativeType("unsigned int") int ids) {
/* 151 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetGPUIDsAMD;
/* 152 */     if (Checks.CHECKS) {
/* 153 */       Checks.check(__functionAddress);
/*     */     }
/* 155 */     return JNI.callI(maxCount, ids, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXGetGPUInfoAMD(int id, int property, int dataType, int size, long data) {
/* 162 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetGPUInfoAMD;
/* 163 */     if (Checks.CHECKS) {
/* 164 */       Checks.check(__functionAddress);
/*     */     }
/* 166 */     return JNI.callPI(id, property, dataType, size, data, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int glXGetGPUInfoAMD(@NativeType("unsigned int") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") ByteBuffer data) {
/* 175 */     return nglXGetGPUInfoAMD(id, property, dataType, data.remaining(), MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXMakeAssociatedContextCurrentAMD(@NativeType("GLXContext") long ctx) {
/* 187 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXMakeAssociatedContextCurrentAMD;
/* 188 */     if (Checks.CHECKS) {
/* 189 */       Checks.check(__functionAddress);
/* 190 */       Checks.check(ctx);
/*     */     } 
/* 192 */     return (JNI.callPI(ctx, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLXContext")
/*     */   public static long glXCreateAssociatedContextAttribsAMD(@NativeType("unsigned int") int id, @NativeType("GLXContext") long share_context, @NativeType("int const *") int[] attribList) {
/* 198 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateAssociatedContextAttribsAMD;
/* 199 */     if (Checks.CHECKS) {
/* 200 */       Checks.check(__functionAddress);
/* 201 */       Checks.check(share_context);
/* 202 */       Checks.checkNT(attribList);
/*     */     } 
/* 204 */     return JNI.callPPP(id, share_context, attribList, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXAMDGPUAssociation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */