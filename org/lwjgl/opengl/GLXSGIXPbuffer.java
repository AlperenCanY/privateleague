/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.CLongBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GLXSGIXPbuffer
/*     */ {
/*     */   public static final int GLX_MAX_PBUFFER_WIDTH_SGIX = 32790;
/*     */   public static final int GLX_MAX_PBUFFER_HEIGHT_SGIX = 32791;
/*     */   public static final int GLX_MAX_PBUFFER_PIXELS_SGIX = 32792;
/*     */   public static final int GLX_OPTIMAL_PBUFFER_WIDTH_SGIX = 32793;
/*     */   public static final int GLX_OPTIMAL_PBUFFER_HEIGHT_SGIX = 32794;
/*     */   public static final int GLX_PBUFFER_BIT_SGIX = 4;
/*     */   public static final int GLX_PRESERVED_CONTENTS_SGIX = 32795;
/*     */   public static final int GLX_LARGEST_PBUFFER_SGIX = 32796;
/*     */   public static final int GLX_WIDTH_SGIX = 32797;
/*     */   public static final int GLX_HEIGHT_SGIX = 32798;
/*     */   public static final int GLX_EVENT_MASK_SGIX = 32799;
/*     */   public static final int GLX_BUFFER_CLOBBER_MASK_SGIX = 134217728;
/*     */   public static final int GLX_DAMAGED_SGIX = 32800;
/*     */   public static final int GLX_SAVED_SGIX = 32801;
/*     */   public static final int GLX_WINDOW_SGIX = 32802;
/*     */   public static final int GLX_PBUFFER_SGIX = 32803;
/*     */   public static final int GLX_FRONT_LEFT_BUFFER_BIT_SGIX = 1;
/*     */   public static final int GLX_FRONT_RIGHT_BUFFER_BIT_SGIX = 2;
/*     */   public static final int GLX_BACK_LEFT_BUFFER_BIT_SGIX = 4;
/*     */   public static final int GLX_BACK_RIGHT_BUFFER_BIT_SGIX = 8;
/*     */   public static final int GLX_AUX_BUFFERS_BIT_SGIX = 16;
/*     */   public static final int GLX_DEPTH_BUFFER_BIT_SGIX = 32;
/*     */   public static final int GLX_STENCIL_BUFFER_BIT_SGIX = 64;
/*     */   public static final int GLX_ACCUM_BUFFER_BIT_SGIX = 128;
/*     */   public static final int GLX_SAMPLE_BUFFERS_BIT_SGIX = 256;
/*     */   
/*     */   protected GLXSGIXPbuffer() {
/*  80 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  84 */     return Checks.checkFunctions(new long[] { caps.glXCreateGLXPbufferSGIX, caps.glXDestroyGLXPbufferSGIX, caps.glXQueryGLXPbufferSGIX, caps.glXSelectEventSGIX, caps.glXGetSelectedEventSGIX });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXCreateGLXPbufferSGIX(long display, long config, int width, int height, long attrib_list) {
/*  93 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateGLXPbufferSGIX;
/*  94 */     if (Checks.CHECKS) {
/*  95 */       Checks.check(__functionAddress);
/*  96 */       Checks.check(display);
/*  97 */       Checks.check(config);
/*     */     } 
/*  99 */     return JNI.callPPPP(display, config, width, height, attrib_list, __functionAddress);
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
/*     */   @NativeType("GLXPbuffer")
/*     */   public static long glXCreateGLXPbufferSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("unsigned int") int width, @NativeType("unsigned int") int height, @Nullable @NativeType("int *") IntBuffer attrib_list) {
/* 113 */     if (Checks.CHECKS) {
/* 114 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/* 116 */     return nglXCreateGLXPbufferSGIX(display, config, width, height, MemoryUtil.memAddressSafe(attrib_list));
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
/*     */   public static void glXDestroyGLXPbufferSGIX(@NativeType("Display *") long display, @NativeType("GLXPbuffer") long pbuf) {
/* 128 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXDestroyGLXPbufferSGIX;
/* 129 */     if (Checks.CHECKS) {
/* 130 */       Checks.check(__functionAddress);
/* 131 */       Checks.check(display);
/* 132 */       Checks.check(pbuf);
/*     */     } 
/* 134 */     JNI.callPPV(display, pbuf, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglXQueryGLXPbufferSGIX(long display, long pbuf, int attribute, long value) {
/* 141 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryGLXPbufferSGIX;
/* 142 */     if (Checks.CHECKS) {
/* 143 */       Checks.check(__functionAddress);
/* 144 */       Checks.check(display);
/* 145 */       Checks.check(pbuf);
/*     */     } 
/* 147 */     JNI.callPPPV(display, pbuf, attribute, value, __functionAddress);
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
/*     */   public static void glXQueryGLXPbufferSGIX(@NativeType("Display *") long display, @NativeType("GLXPbuffer") long pbuf, int attribute, @NativeType("unsigned int *") IntBuffer value) {
/* 159 */     if (Checks.CHECKS) {
/* 160 */       Checks.check(value, 1);
/*     */     }
/* 162 */     nglXQueryGLXPbufferSGIX(display, pbuf, attribute, MemoryUtil.memAddress(value));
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
/*     */   public static void glXSelectEventSGIX(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("unsigned long") long mask) {
/* 175 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXSelectEventSGIX;
/* 176 */     if (Checks.CHECKS) {
/* 177 */       Checks.check(__functionAddress);
/* 178 */       Checks.check(display);
/* 179 */       Checks.check(drawable);
/*     */     } 
/* 181 */     JNI.callPPNV(display, drawable, mask, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglXGetSelectedEventSGIX(long display, long drawable, long mask) {
/* 188 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetSelectedEventSGIX;
/* 189 */     if (Checks.CHECKS) {
/* 190 */       Checks.check(__functionAddress);
/* 191 */       Checks.check(display);
/* 192 */       Checks.check(drawable);
/*     */     } 
/* 194 */     JNI.callPPPV(display, drawable, mask, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glXGetSelectedEventSGIX(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("unsigned long *") CLongBuffer mask) {
/* 205 */     if (Checks.CHECKS) {
/* 206 */       Checks.check((CustomBuffer)mask, 1);
/*     */     }
/* 208 */     nglXGetSelectedEventSGIX(display, drawable, MemoryUtil.memAddress((CustomBuffer)mask));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLXPbuffer")
/*     */   public static long glXCreateGLXPbufferSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("unsigned int") int width, @NativeType("unsigned int") int height, @Nullable @NativeType("int *") int[] attrib_list) {
/* 214 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateGLXPbufferSGIX;
/* 215 */     if (Checks.CHECKS) {
/* 216 */       Checks.check(__functionAddress);
/* 217 */       Checks.check(display);
/* 218 */       Checks.check(config);
/* 219 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 221 */     return JNI.callPPPP(display, config, width, height, attrib_list, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glXQueryGLXPbufferSGIX(@NativeType("Display *") long display, @NativeType("GLXPbuffer") long pbuf, int attribute, @NativeType("unsigned int *") int[] value) {
/* 226 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryGLXPbufferSGIX;
/* 227 */     if (Checks.CHECKS) {
/* 228 */       Checks.check(__functionAddress);
/* 229 */       Checks.check(display);
/* 230 */       Checks.check(pbuf);
/* 231 */       Checks.check(value, 1);
/*     */     } 
/* 233 */     JNI.callPPPV(display, pbuf, attribute, value, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXSGIXPbuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */