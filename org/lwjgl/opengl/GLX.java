/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.linux.XVisualInfo;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GLX
/*     */ {
/*     */   public static final int GLXBadContext = 0;
/*     */   public static final int GLXBadContextState = 1;
/*     */   public static final int GLXBadDrawable = 2;
/*     */   public static final int GLXBadPixmap = 3;
/*     */   public static final int GLXBadContextTag = 4;
/*     */   public static final int GLXBadCurrentWindow = 5;
/*     */   public static final int GLXBadRenderRequest = 6;
/*     */   public static final int GLXBadLargeRequest = 7;
/*     */   public static final int GLXUnsupportedPrivateRequest = 8;
/*     */   public static final int GLXBadFBConfig = 9;
/*     */   public static final int GLXBadPbuffer = 10;
/*     */   public static final int GLXBadCurrentDrawable = 11;
/*     */   public static final int GLXBadWindow = 12;
/*     */   public static final int GLX_USE_GL = 1;
/*     */   public static final int GLX_BUFFER_SIZE = 2;
/*     */   public static final int GLX_LEVEL = 3;
/*     */   public static final int GLX_RGBA = 4;
/*     */   public static final int GLX_DOUBLEBUFFER = 5;
/*     */   public static final int GLX_STEREO = 6;
/*     */   public static final int GLX_AUX_BUFFERS = 7;
/*     */   public static final int GLX_RED_SIZE = 8;
/*     */   public static final int GLX_GREEN_SIZE = 9;
/*     */   public static final int GLX_BLUE_SIZE = 10;
/*     */   public static final int GLX_ALPHA_SIZE = 11;
/*     */   public static final int GLX_DEPTH_SIZE = 12;
/*     */   public static final int GLX_STENCIL_SIZE = 13;
/*     */   public static final int GLX_ACCUM_RED_SIZE = 14;
/*     */   public static final int GLX_ACCUM_GREEN_SIZE = 15;
/*     */   public static final int GLX_ACCUM_BLUE_SIZE = 16;
/*     */   public static final int GLX_ACCUM_ALPHA_SIZE = 17;
/*     */   public static final int GLX_BAD_SCREEN = 1;
/*     */   public static final int GLX_BAD_ATTRIBUTE = 2;
/*     */   public static final int GLX_NO_EXTENSION = 3;
/*     */   public static final int GLX_BAD_VISUAL = 4;
/*     */   public static final int GLX_BAD_CONTEXT = 5;
/*     */   public static final int GLX_BAD_VALUE = 6;
/*     */   public static final int GLX_BAD_ENUM = 7;
/*     */   
/*     */   protected GLX() {
/*  71 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Functions
/*     */   {
/*  81 */     public static final long QueryExtension = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXQueryExtension");
/*  82 */     public static final long QueryVersion = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXQueryVersion");
/*  83 */     public static final long GetConfig = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXGetConfig");
/*  84 */     public static final long ChooseVisual = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXChooseVisual");
/*  85 */     public static final long CreateContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXCreateContext");
/*  86 */     public static final long MakeCurrent = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXMakeCurrent");
/*  87 */     public static final long CopyContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXCopyContext");
/*  88 */     public static final long IsDirect = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXIsDirect");
/*  89 */     public static final long DestroyContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXDestroyContext");
/*  90 */     public static final long GetCurrentContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXGetCurrentContext");
/*  91 */     public static final long GetCurrentDrawable = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXGetCurrentDrawable");
/*  92 */     public static final long WaitGL = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXWaitGL");
/*  93 */     public static final long WaitX = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXWaitX");
/*  94 */     public static final long SwapBuffers = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXSwapBuffers");
/*  95 */     public static final long UseXFont = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXUseXFont");
/*  96 */     public static final long CreateGLXPixmap = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXCreateGLXPixmap");
/*  97 */     public static final long DestroyGLXPixmap = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "glXDestroyGLXPixmap");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXQueryExtension(long display, long error_base, long event_base) {
/* 105 */     long __functionAddress = Functions.QueryExtension;
/* 106 */     if (Checks.CHECKS) {
/* 107 */       Checks.check(display);
/*     */     }
/* 109 */     return JNI.callPPPI(display, error_base, event_base, __functionAddress);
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
/*     */   public static boolean glXQueryExtension(@NativeType("Display *") long display, @NativeType("int *") IntBuffer error_base, @NativeType("int *") IntBuffer event_base) {
/* 121 */     if (Checks.CHECKS) {
/* 122 */       Checks.check(error_base, 1);
/* 123 */       Checks.check(event_base, 1);
/*     */     } 
/* 125 */     return (nglXQueryExtension(display, MemoryUtil.memAddress(error_base), MemoryUtil.memAddress(event_base)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXQueryVersion(long display, long major, long minor) {
/* 132 */     long __functionAddress = Functions.QueryVersion;
/* 133 */     if (Checks.CHECKS) {
/* 134 */       Checks.check(display);
/*     */     }
/* 136 */     return JNI.callPPPI(display, major, minor, __functionAddress);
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
/*     */   public static boolean glXQueryVersion(@NativeType("Display *") long display, @NativeType("int *") IntBuffer major, @NativeType("int *") IntBuffer minor) {
/* 148 */     if (Checks.CHECKS) {
/* 149 */       Checks.check(major, 1);
/* 150 */       Checks.check(minor, 1);
/*     */     } 
/* 152 */     return (nglXQueryVersion(display, MemoryUtil.memAddress(major), MemoryUtil.memAddress(minor)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXGetConfig(long display, long visual, int attribute, long value) {
/* 159 */     long __functionAddress = Functions.GetConfig;
/* 160 */     if (Checks.CHECKS) {
/* 161 */       Checks.check(display);
/* 162 */       XVisualInfo.validate(visual);
/*     */     } 
/* 164 */     return JNI.callPPPI(display, visual, attribute, value, __functionAddress);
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
/*     */   public static int glXGetConfig(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo visual, int attribute, @NativeType("int *") IntBuffer value) {
/* 176 */     if (Checks.CHECKS) {
/* 177 */       Checks.check(value, 1);
/*     */     }
/* 179 */     return nglXGetConfig(display, visual.address(), attribute, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXChooseVisual(long display, int screen, long attrib_list) {
/* 186 */     long __functionAddress = Functions.ChooseVisual;
/* 187 */     if (Checks.CHECKS) {
/* 188 */       Checks.check(display);
/*     */     }
/* 190 */     return JNI.callPPP(display, screen, attrib_list, __functionAddress);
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
/*     */   @Nullable
/*     */   @NativeType("XVisualInfo *")
/*     */   public static XVisualInfo glXChooseVisual(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int *") IntBuffer attrib_list) {
/* 206 */     if (Checks.CHECKS) {
/* 207 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/* 209 */     long __result = nglXChooseVisual(display, screen, MemoryUtil.memAddressSafe(attrib_list));
/* 210 */     return XVisualInfo.createSafe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXCreateContext(long display, long visual, long share_list, int direct) {
/* 217 */     long __functionAddress = Functions.CreateContext;
/* 218 */     if (Checks.CHECKS) {
/* 219 */       Checks.check(display);
/* 220 */       XVisualInfo.validate(visual);
/*     */     } 
/* 222 */     return JNI.callPPPP(display, visual, share_list, direct, __functionAddress);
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
/*     */   @NativeType("GLXContext")
/*     */   public static long glXCreateContext(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo visual, @NativeType("GLXContext") long share_list, @NativeType("Bool") boolean direct) {
/* 235 */     return nglXCreateContext(display, visual.address(), share_list, direct ? 1 : 0);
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
/*     */   @NativeType("Bool")
/*     */   public static boolean glXMakeCurrent(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("GLXContext") long ctx) {
/* 249 */     long __functionAddress = Functions.MakeCurrent;
/* 250 */     if (Checks.CHECKS) {
/* 251 */       Checks.check(display);
/*     */     }
/* 253 */     return (JNI.callPPPI(display, draw, ctx, __functionAddress) != 0);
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
/*     */   public static void glXCopyContext(@NativeType("Display *") long display, @NativeType("GLXContext") long source, @NativeType("GLXContext") long dest, @NativeType("unsigned long") long mask) {
/* 267 */     long __functionAddress = Functions.CopyContext;
/* 268 */     if (Checks.CHECKS) {
/* 269 */       Checks.check(display);
/* 270 */       Checks.check(source);
/* 271 */       Checks.check(dest);
/*     */     } 
/* 273 */     JNI.callPPPNV(display, source, dest, mask, __functionAddress);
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
/*     */   @NativeType("Bool")
/*     */   public static boolean glXIsDirect(@NativeType("Display *") long display, @NativeType("GLXContext") long ctx) {
/* 286 */     long __functionAddress = Functions.IsDirect;
/* 287 */     if (Checks.CHECKS) {
/* 288 */       Checks.check(display);
/* 289 */       Checks.check(ctx);
/*     */     } 
/* 291 */     return (JNI.callPPI(display, ctx, __functionAddress) != 0);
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
/*     */   public static void glXDestroyContext(@NativeType("Display *") long display, @NativeType("GLXContext") long ctx) {
/* 306 */     long __functionAddress = Functions.DestroyContext;
/* 307 */     if (Checks.CHECKS) {
/* 308 */       Checks.check(display);
/* 309 */       Checks.check(ctx);
/*     */     } 
/* 311 */     JNI.callPPV(display, ctx, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXContext")
/*     */   public static long glXGetCurrentContext() {
/* 319 */     long __functionAddress = Functions.GetCurrentContext;
/* 320 */     return JNI.callP(__functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXDrawable")
/*     */   public static long glXGetCurrentDrawable() {
/* 328 */     long __functionAddress = Functions.GetCurrentDrawable;
/* 329 */     return JNI.callP(__functionAddress);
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
/*     */   public static void glXWaitGL() {
/* 342 */     long __functionAddress = Functions.WaitGL;
/* 343 */     JNI.callV(__functionAddress);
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
/*     */   public static void glXWaitX() {
/* 355 */     long __functionAddress = Functions.WaitX;
/* 356 */     JNI.callV(__functionAddress);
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
/*     */   public static void glXSwapBuffers(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw) {
/* 371 */     long __functionAddress = Functions.SwapBuffers;
/* 372 */     if (Checks.CHECKS) {
/* 373 */       Checks.check(display);
/* 374 */       Checks.check(draw);
/*     */     } 
/* 376 */     JNI.callPPV(display, draw, __functionAddress);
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
/*     */   public static void glXUseXFont(@NativeType("Font") long font, int first, int count, int list_base) {
/* 390 */     long __functionAddress = Functions.UseXFont;
/* 391 */     JNI.callNV(font, first, count, list_base, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXCreateGLXPixmap(long display, long visual, long pixmap) {
/* 398 */     long __functionAddress = Functions.CreateGLXPixmap;
/* 399 */     if (Checks.CHECKS) {
/* 400 */       Checks.check(display);
/* 401 */       XVisualInfo.validate(visual);
/*     */     } 
/* 403 */     return JNI.callPPNP(display, visual, pixmap, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXPixmap")
/*     */   public static long glXCreateGLXPixmap(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo visual, @NativeType("Pixmap") long pixmap) {
/* 415 */     return nglXCreateGLXPixmap(display, visual.address(), pixmap);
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
/*     */   public static void glXDestroyGLXPixmap(@NativeType("Display *") long display, @NativeType("GLXPixmap") long pixmap) {
/* 427 */     long __functionAddress = Functions.DestroyGLXPixmap;
/* 428 */     if (Checks.CHECKS) {
/* 429 */       Checks.check(display);
/* 430 */       Checks.check(pixmap);
/*     */     } 
/* 432 */     JNI.callPPV(display, pixmap, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXQueryExtension(@NativeType("Display *") long display, @NativeType("int *") int[] error_base, @NativeType("int *") int[] event_base) {
/* 438 */     long __functionAddress = Functions.QueryExtension;
/* 439 */     if (Checks.CHECKS) {
/* 440 */       Checks.check(display);
/* 441 */       Checks.check(error_base, 1);
/* 442 */       Checks.check(event_base, 1);
/*     */     } 
/* 444 */     return (JNI.callPPPI(display, error_base, event_base, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXQueryVersion(@NativeType("Display *") long display, @NativeType("int *") int[] major, @NativeType("int *") int[] minor) {
/* 450 */     long __functionAddress = Functions.QueryVersion;
/* 451 */     if (Checks.CHECKS) {
/* 452 */       Checks.check(display);
/* 453 */       Checks.check(major, 1);
/* 454 */       Checks.check(minor, 1);
/*     */     } 
/* 456 */     return (JNI.callPPPI(display, major, minor, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int glXGetConfig(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo visual, int attribute, @NativeType("int *") int[] value) {
/* 461 */     long __functionAddress = Functions.GetConfig;
/* 462 */     if (Checks.CHECKS) {
/* 463 */       Checks.check(display);
/* 464 */       Checks.check(value, 1);
/* 465 */       XVisualInfo.validate(visual.address());
/*     */     } 
/* 467 */     return JNI.callPPPI(display, visual.address(), attribute, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("XVisualInfo *")
/*     */   public static XVisualInfo glXChooseVisual(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int *") int[] attrib_list) {
/* 474 */     long __functionAddress = Functions.ChooseVisual;
/* 475 */     if (Checks.CHECKS) {
/* 476 */       Checks.check(display);
/* 477 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 479 */     long __result = JNI.callPPP(display, screen, attrib_list, __functionAddress);
/* 480 */     return XVisualInfo.createSafe(__result);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLX.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */