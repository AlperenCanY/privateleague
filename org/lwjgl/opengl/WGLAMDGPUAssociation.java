/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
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
/*     */ public class WGLAMDGPUAssociation
/*     */ {
/*     */   public static final int WGL_GPU_VENDOR_AMD = 7936;
/*     */   public static final int WGL_GPU_RENDERER_STRING_AMD = 7937;
/*     */   public static final int WGL_GPU_OPENGL_VERSION_STRING_AMD = 7938;
/*     */   public static final int WGL_GPU_FASTEST_TARGET_GPUS_AMD = 8610;
/*     */   public static final int WGL_GPU_RAM_AMD = 8611;
/*     */   public static final int WGL_GPU_CLOCK_AMD = 8612;
/*     */   public static final int WGL_GPU_NUM_PIPES_AMD = 8613;
/*     */   public static final int WGL_GPU_NUM_SIMD_AMD = 8614;
/*     */   public static final int WGL_GPU_NUM_RB_AMD = 8615;
/*     */   public static final int WGL_GPU_NUM_SPI_AMD = 8616;
/*     */   
/*     */   protected WGLAMDGPUAssociation() {
/*  46 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(WGLCapabilities caps) {
/*  50 */     return Checks.checkFunctions(new long[] { caps.wglGetGPUIDsAMD, caps.wglGetGPUInfoAMD, caps.wglGetContextGPUIDAMD, caps.wglCreateAssociatedContextAMD, caps.wglCreateAssociatedContextAttribsAMD, caps.wglDeleteAssociatedContextAMD, caps.wglMakeAssociatedContextCurrentAMD, caps.wglGetCurrentAssociatedContextAMD });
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
/*     */   public static int nwglGetGPUIDsAMD(int maxCount, long ids) {
/*  65 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetGPUIDsAMD;
/*  66 */     if (Checks.CHECKS) {
/*  67 */       Checks.check(__functionAddress);
/*     */     }
/*  69 */     return JNI.callPI(maxCount, ids, __functionAddress);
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
/*     */   @NativeType("UINT")
/*     */   public static int wglGetGPUIDsAMD(@Nullable @NativeType("UINT *") IntBuffer ids) {
/*  83 */     return nwglGetGPUIDsAMD(Checks.remainingSafe(ids), MemoryUtil.memAddressSafe(ids));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglGetGPUInfoAMD(int id, int property, int dataType, int size, long data) {
/*  94 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetGPUInfoAMD;
/*  95 */     if (Checks.CHECKS) {
/*  96 */       Checks.check(__functionAddress);
/*     */     }
/*  98 */     return JNI.callPI(id, property, dataType, size, data, __functionAddress);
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
/*     */   public static int wglGetGPUInfoAMD(@NativeType("UINT") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") ByteBuffer data) {
/* 116 */     return nwglGetGPUInfoAMD(id, property, dataType, data.remaining() >> GLChecks.typeToByteShift(dataType), MemoryUtil.memAddress(data));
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
/*     */   public static int wglGetGPUInfoAMD(@NativeType("UINT") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") IntBuffer data) {
/* 134 */     return nwglGetGPUInfoAMD(id, property, dataType, (int)(data.remaining() << 2L >> GLChecks.typeToByteShift(dataType)), MemoryUtil.memAddress(data));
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
/*     */   public static int wglGetGPUInfoAMD(@NativeType("UINT") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") FloatBuffer data) {
/* 152 */     return nwglGetGPUInfoAMD(id, property, dataType, (int)(data.remaining() << 2L >> GLChecks.typeToByteShift(dataType)), MemoryUtil.memAddress(data));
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
/*     */   @NativeType("UINT")
/*     */   public static int wglGetContextGPUIDAMD(@NativeType("HGLRC") long hglrc) {
/* 168 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetContextGPUIDAMD;
/* 169 */     if (Checks.CHECKS) {
/* 170 */       Checks.check(__functionAddress);
/* 171 */       Checks.check(hglrc);
/*     */     } 
/* 173 */     return JNI.callPI(hglrc, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("HGLRC")
/*     */   public static long wglCreateAssociatedContextAMD(@NativeType("UINT") int id) {
/* 185 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreateAssociatedContextAMD;
/* 186 */     if (Checks.CHECKS) {
/* 187 */       Checks.check(__functionAddress);
/*     */     }
/* 189 */     return JNI.callP(id, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nwglCreateAssociatedContextAttribsAMD(int id, long shareContext, long attribList) {
/* 196 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreateAssociatedContextAttribsAMD;
/* 197 */     if (Checks.CHECKS) {
/* 198 */       Checks.check(__functionAddress);
/*     */     }
/* 200 */     return JNI.callPPP(id, shareContext, attribList, __functionAddress);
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
/*     */   @NativeType("HGLRC")
/*     */   public static long wglCreateAssociatedContextAttribsAMD(@NativeType("UINT") int id, @NativeType("HGLRC") long shareContext, @Nullable @NativeType("int const *") IntBuffer attribList) {
/* 214 */     if (Checks.CHECKS) {
/* 215 */       Checks.checkNTSafe(attribList);
/*     */     }
/* 217 */     return nwglCreateAssociatedContextAttribsAMD(id, shareContext, MemoryUtil.memAddressSafe(attribList));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglDeleteAssociatedContextAMD(@NativeType("HGLRC") long hglrc) {
/* 229 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDeleteAssociatedContextAMD;
/* 230 */     if (Checks.CHECKS) {
/* 231 */       Checks.check(__functionAddress);
/* 232 */       Checks.check(hglrc);
/*     */     } 
/* 234 */     return (JNI.callPI(hglrc, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglMakeAssociatedContextCurrentAMD(@NativeType("HGLRC") long hglrc) {
/* 246 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglMakeAssociatedContextCurrentAMD;
/* 247 */     if (Checks.CHECKS) {
/* 248 */       Checks.check(__functionAddress);
/* 249 */       Checks.check(hglrc);
/*     */     } 
/* 251 */     return (JNI.callPI(hglrc, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("HGLRC")
/*     */   public static long wglGetCurrentAssociatedContextAMD() {
/* 259 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetCurrentAssociatedContextAMD;
/* 260 */     if (Checks.CHECKS) {
/* 261 */       Checks.check(__functionAddress);
/*     */     }
/* 263 */     return JNI.callP(__functionAddress);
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
/*     */   @NativeType("VOID")
/*     */   public static void wglBlitContextFramebufferAMD(@NativeType("HGLRC") long dstCtx, @NativeType("GLint") int srcX0, @NativeType("GLint") int srcY0, @NativeType("GLint") int srcX1, @NativeType("GLint") int srcY1, @NativeType("GLint") int dstX0, @NativeType("GLint") int dstY0, @NativeType("GLint") int dstX1, @NativeType("GLint") int dstY1, @NativeType("GLbitfield") int mask, @NativeType("GLenum") int filter) {
/* 285 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglBlitContextFramebufferAMD;
/* 286 */     if (Checks.CHECKS) {
/* 287 */       Checks.check(__functionAddress);
/* 288 */       Checks.check(dstCtx);
/*     */     } 
/* 290 */     JNI.callPV(dstCtx, srcX0, srcY0, srcX1, srcY1, dstX0, dstY0, dstX1, dstY1, mask, filter, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("UINT")
/*     */   public static int wglGetGPUIDsAMD(@Nullable @NativeType("UINT *") int[] ids) {
/* 296 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetGPUIDsAMD;
/* 297 */     if (Checks.CHECKS) {
/* 298 */       Checks.check(__functionAddress);
/*     */     }
/* 300 */     return JNI.callPI(Checks.lengthSafe(ids), ids, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int wglGetGPUInfoAMD(@NativeType("UINT") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") int[] data) {
/* 305 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetGPUInfoAMD;
/* 306 */     if (Checks.CHECKS) {
/* 307 */       Checks.check(__functionAddress);
/*     */     }
/* 309 */     return JNI.callPI(id, property, dataType, data.length, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int wglGetGPUInfoAMD(@NativeType("UINT") int id, int property, @NativeType("GLenum") int dataType, @NativeType("void *") float[] data) {
/* 314 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglGetGPUInfoAMD;
/* 315 */     if (Checks.CHECKS) {
/* 316 */       Checks.check(__functionAddress);
/*     */     }
/* 318 */     return JNI.callPI(id, property, dataType, data.length, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("HGLRC")
/*     */   public static long wglCreateAssociatedContextAttribsAMD(@NativeType("UINT") int id, @NativeType("HGLRC") long shareContext, @Nullable @NativeType("int const *") int[] attribList) {
/* 324 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreateAssociatedContextAttribsAMD;
/* 325 */     if (Checks.CHECKS) {
/* 326 */       Checks.check(__functionAddress);
/* 327 */       Checks.checkNTSafe(attribList);
/*     */     } 
/* 329 */     return JNI.callPPP(id, shareContext, attribList, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLAMDGPUAssociation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */