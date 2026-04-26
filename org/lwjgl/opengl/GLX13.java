/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.CLongBuffer;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryStack;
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
/*     */ public class GLX13
/*     */   extends GLX12
/*     */ {
/*     */   public static final int GLX_WINDOW_BIT = 1;
/*     */   public static final int GLX_PIXMAP_BIT = 2;
/*     */   public static final int GLX_PBUFFER_BIT = 4;
/*     */   public static final int GLX_RGBA_BIT = 1;
/*     */   public static final int GLX_COLOR_INDEX_BIT = 2;
/*     */   public static final int GLX_PBUFFER_CLOBBER_MASK = 134217728;
/*     */   public static final int GLX_FRONT_LEFT_BUFFER_BIT = 1;
/*     */   public static final int GLX_FRONT_RIGHT_BUFFER_BIT = 2;
/*     */   public static final int GLX_BACK_LEFT_BUFFER_BIT = 4;
/*     */   public static final int GLX_BACK_RIGHT_BUFFER_BIT = 8;
/*     */   public static final int GLX_AUX_BUFFERS_BIT = 16;
/*     */   public static final int GLX_DEPTH_BUFFER_BIT = 32;
/*     */   public static final int GLX_STENCIL_BUFFER_BIT = 64;
/*     */   public static final int GLX_ACCUM_BUFFER_BIT = 128;
/*     */   public static final int GLX_CONFIG_CAVEAT = 32;
/*     */   public static final int GLX_X_VISUAL_TYPE = 34;
/*     */   public static final int GLX_TRANSPARENT_TYPE = 35;
/*     */   public static final int GLX_TRANSPARENT_INDEX_VALUE = 36;
/*     */   public static final int GLX_TRANSPARENT_RED_VALUE = 37;
/*     */   public static final int GLX_TRANSPARENT_GREEN_VALUE = 38;
/*     */   public static final int GLX_TRANSPARENT_BLUE_VALUE = 39;
/*     */   public static final int GLX_TRANSPARENT_ALPHA_VALUE = 40;
/*     */   public static final int GLX_DONT_CARE = -1;
/*     */   public static final int GLX_NONE = 32768;
/*     */   public static final int GLX_SLOW_CONFIG = 32769;
/*     */   public static final int GLX_TRUE_COLOR = 32770;
/*     */   public static final int GLX_DIRECT_COLOR = 32771;
/*     */   public static final int GLX_PSEUDO_COLOR = 32772;
/*     */   public static final int GLX_STATIC_COLOR = 32773;
/*     */   public static final int GLX_GRAY_SCALE = 32774;
/*     */   public static final int GLX_STATIC_GRAY = 32775;
/*     */   public static final int GLX_TRANSPARENT_RGB = 32776;
/*     */   public static final int GLX_TRANSPARENT_INDEX = 32777;
/*     */   public static final int GLX_VISUAL_ID = 32779;
/*     */   public static final int GLX_SCREEN = 32780;
/*     */   public static final int GLX_NON_CONFORMANT_CONFIG = 32781;
/*     */   public static final int GLX_DRAWABLE_TYPE = 32784;
/*     */   public static final int GLX_RENDER_TYPE = 32785;
/*     */   public static final int GLX_X_RENDERABLE = 32786;
/*     */   public static final int GLX_FBCONFIG_ID = 32787;
/*     */   public static final int GLX_RGBA_TYPE = 32788;
/*     */   public static final int GLX_COLOR_INDEX_TYPE = 32789;
/*     */   public static final int GLX_MAX_PBUFFER_WIDTH = 32790;
/*     */   public static final int GLX_MAX_PBUFFER_HEIGHT = 32791;
/*     */   public static final int GLX_MAX_PBUFFER_PIXELS = 32792;
/*     */   public static final int GLX_PRESERVED_CONTENTS = 32795;
/*     */   public static final int GLX_LARGEST_PBUFFER = 32796;
/*     */   public static final int GLX_WIDTH = 32797;
/*     */   public static final int GLX_HEIGHT = 32798;
/*     */   public static final int GLX_EVENT_MASK = 32799;
/*     */   public static final int GLX_DAMAGED = 32800;
/*     */   public static final int GLX_SAVED = 32801;
/*     */   public static final int GLX_WINDOW = 32802;
/*     */   public static final int GLX_PBUFFER = 32803;
/*     */   public static final int GLX_PBUFFER_HEIGHT = 32832;
/*     */   public static final int GLX_PBUFFER_WIDTH = 32833;
/*     */   
/*     */   protected GLX13() {
/*  86 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  90 */     return Checks.checkFunctions(new long[] { caps.glXGetFBConfigs, caps.glXChooseFBConfig, caps.glXGetFBConfigAttrib, caps.glXGetVisualFromFBConfig, caps.glXCreateWindow, caps.glXCreatePixmap, caps.glXDestroyPixmap, caps.glXCreatePbuffer, caps.glXDestroyPbuffer, caps.glXQueryDrawable, caps.glXCreateNewContext, caps.glXMakeContextCurrent, caps.glXGetCurrentReadDrawable, caps.glXQueryContext, caps.glXSelectEvent, caps.glXGetSelectedEvent });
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
/*     */   public static long nglXGetFBConfigs(long display, int screen, long nelements) {
/* 105 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetFBConfigs;
/* 106 */     if (Checks.CHECKS) {
/* 107 */       Checks.check(__functionAddress);
/* 108 */       Checks.check(display);
/*     */     } 
/* 110 */     return JNI.callPPP(display, screen, nelements, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("GLXFBConfig *")
/*     */   public static PointerBuffer glXGetFBConfigs(@NativeType("Display *") long display, int screen) {
/* 122 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 123 */     IntBuffer nelements = stack.callocInt(1);
/*     */     try {
/* 125 */       long __result = nglXGetFBConfigs(display, screen, MemoryUtil.memAddress(nelements));
/* 126 */       return MemoryUtil.memPointerBufferSafe(__result, nelements.get(0));
/*     */     } finally {
/* 128 */       stack.setPointer(stackPointer);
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
/*     */   public static long nglXChooseFBConfig(long display, int screen, long attrib_list, long nelements) {
/* 140 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXChooseFBConfig;
/* 141 */     if (Checks.CHECKS) {
/* 142 */       Checks.check(__functionAddress);
/* 143 */       Checks.check(display);
/*     */     } 
/* 145 */     return JNI.callPPPP(display, screen, attrib_list, nelements, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("GLXFBConfig *")
/*     */   public static PointerBuffer glXChooseFBConfig(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/* 158 */     if (Checks.CHECKS) {
/* 159 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/* 161 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 162 */     IntBuffer nelements = stack.callocInt(1);
/*     */     try {
/* 164 */       long __result = nglXChooseFBConfig(display, screen, MemoryUtil.memAddressSafe(attrib_list), MemoryUtil.memAddress(nelements));
/* 165 */       return MemoryUtil.memPointerBufferSafe(__result, nelements.get(0));
/*     */     } finally {
/* 167 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXGetFBConfigAttrib(long display, long config, int attribute, long value) {
/* 175 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetFBConfigAttrib;
/* 176 */     if (Checks.CHECKS) {
/* 177 */       Checks.check(__functionAddress);
/* 178 */       Checks.check(display);
/* 179 */       Checks.check(config);
/*     */     } 
/* 181 */     return JNI.callPPPI(display, config, attribute, value, __functionAddress);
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
/*     */   public static int glXGetFBConfigAttrib(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, int attribute, @NativeType("int *") IntBuffer value) {
/* 193 */     if (Checks.CHECKS) {
/* 194 */       Checks.check(value, 1);
/*     */     }
/* 196 */     return nglXGetFBConfigAttrib(display, config, attribute, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXGetVisualFromFBConfig(long display, long config) {
/* 203 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetVisualFromFBConfig;
/* 204 */     if (Checks.CHECKS) {
/* 205 */       Checks.check(__functionAddress);
/* 206 */       Checks.check(display);
/* 207 */       Checks.check(config);
/*     */     } 
/* 209 */     return JNI.callPPP(display, config, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("XVisualInfo *")
/*     */   public static XVisualInfo glXGetVisualFromFBConfig(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config) {
/* 221 */     long __result = nglXGetVisualFromFBConfig(display, config);
/* 222 */     return XVisualInfo.createSafe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXCreateWindow(long display, long config, long win, long attrib_list) {
/* 229 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateWindow;
/* 230 */     if (Checks.CHECKS) {
/* 231 */       Checks.check(__functionAddress);
/* 232 */       Checks.check(display);
/* 233 */       Checks.check(config);
/*     */     } 
/* 235 */     return JNI.callPPNPP(display, config, win, attrib_list, __functionAddress);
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
/*     */   @NativeType("GLXWindow")
/*     */   public static long glXCreateWindow(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("Window") long win, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/* 248 */     if (Checks.CHECKS) {
/* 249 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/* 251 */     return nglXCreateWindow(display, config, win, MemoryUtil.memAddressSafe(attrib_list));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXCreatePixmap(long display, long config, long pixmap, long attrib_list) {
/* 258 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreatePixmap;
/* 259 */     if (Checks.CHECKS) {
/* 260 */       Checks.check(__functionAddress);
/* 261 */       Checks.check(display);
/* 262 */       Checks.check(config);
/*     */     } 
/* 264 */     return JNI.callPPNPP(display, config, pixmap, attrib_list, __functionAddress);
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
/*     */   @NativeType("GLXPixmap")
/*     */   public static long glXCreatePixmap(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("Pixmap") long pixmap, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/* 277 */     if (Checks.CHECKS) {
/* 278 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/* 280 */     return nglXCreatePixmap(display, config, pixmap, MemoryUtil.memAddressSafe(attrib_list));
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
/*     */   public static void glXDestroyPixmap(@NativeType("Display *") long display, @NativeType("GLXPixmap") long pixmap) {
/* 292 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXDestroyPixmap;
/* 293 */     if (Checks.CHECKS) {
/* 294 */       Checks.check(__functionAddress);
/* 295 */       Checks.check(display);
/* 296 */       Checks.check(pixmap);
/*     */     } 
/* 298 */     JNI.callPPV(display, pixmap, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXCreatePbuffer(long display, long config, long attrib_list) {
/* 305 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreatePbuffer;
/* 306 */     if (Checks.CHECKS) {
/* 307 */       Checks.check(__functionAddress);
/* 308 */       Checks.check(display);
/* 309 */       Checks.check(config);
/*     */     } 
/* 311 */     return JNI.callPPPP(display, config, attrib_list, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXPbuffer")
/*     */   public static long glXCreatePbuffer(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/* 323 */     if (Checks.CHECKS) {
/* 324 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/* 326 */     return nglXCreatePbuffer(display, config, MemoryUtil.memAddressSafe(attrib_list));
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
/*     */   public static void glXDestroyPbuffer(@NativeType("Display *") long display, @NativeType("GLXPbuffer") long pbuf) {
/* 338 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXDestroyPbuffer;
/* 339 */     if (Checks.CHECKS) {
/* 340 */       Checks.check(__functionAddress);
/* 341 */       Checks.check(display);
/* 342 */       Checks.check(pbuf);
/*     */     } 
/* 344 */     JNI.callPPV(display, pbuf, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglXQueryDrawable(long display, long draw, int attribute, long value) {
/* 351 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryDrawable;
/* 352 */     if (Checks.CHECKS) {
/* 353 */       Checks.check(__functionAddress);
/* 354 */       Checks.check(display);
/* 355 */       Checks.check(draw);
/*     */     } 
/* 357 */     JNI.callPPPV(display, draw, attribute, value, __functionAddress);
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
/*     */   public static void glXQueryDrawable(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, int attribute, @NativeType("unsigned int *") IntBuffer value) {
/* 369 */     if (Checks.CHECKS) {
/* 370 */       Checks.check(value, 1);
/*     */     }
/* 372 */     nglXQueryDrawable(display, draw, attribute, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glXQueryDrawable(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, int attribute) {
/* 384 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 386 */       IntBuffer value = stack.callocInt(1);
/* 387 */       nglXQueryDrawable(display, draw, attribute, MemoryUtil.memAddress(value));
/* 388 */       return value.get(0);
/*     */     } finally {
/* 390 */       stack.setPointer(stackPointer);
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
/*     */   @NativeType("GLXContext")
/*     */   public static long glXCreateNewContext(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, int render_type, @NativeType("GLXContext") long share_list, @NativeType("Bool") boolean direct) {
/* 407 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateNewContext;
/* 408 */     if (Checks.CHECKS) {
/* 409 */       Checks.check(__functionAddress);
/* 410 */       Checks.check(display);
/* 411 */       Checks.check(config);
/*     */     } 
/* 413 */     return JNI.callPPPP(display, config, render_type, share_list, direct ? 1 : 0, __functionAddress);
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
/*     */   @NativeType("Bool")
/*     */   public static boolean glXMakeContextCurrent(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("GLXDrawable") long read, @NativeType("GLXContext") long ctx) {
/* 428 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXMakeContextCurrent;
/* 429 */     if (Checks.CHECKS) {
/* 430 */       Checks.check(__functionAddress);
/* 431 */       Checks.check(display);
/*     */     } 
/* 433 */     return (JNI.callPPPPI(display, draw, read, ctx, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXDrawable")
/*     */   public static long glXGetCurrentReadDrawable() {
/* 441 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetCurrentReadDrawable;
/* 442 */     if (Checks.CHECKS) {
/* 443 */       Checks.check(__functionAddress);
/*     */     }
/* 445 */     return JNI.callP(__functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXQueryContext(long display, long ctx, int attribute, long value) {
/* 452 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryContext;
/* 453 */     if (Checks.CHECKS) {
/* 454 */       Checks.check(__functionAddress);
/* 455 */       Checks.check(display);
/* 456 */       Checks.check(ctx);
/*     */     } 
/* 458 */     return JNI.callPPPI(display, ctx, attribute, value, __functionAddress);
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
/*     */   public static int glXQueryContext(@NativeType("Display *") long display, @NativeType("GLXContext") long ctx, int attribute, @NativeType("int *") IntBuffer value) {
/* 470 */     if (Checks.CHECKS) {
/* 471 */       Checks.check(value, 1);
/*     */     }
/* 473 */     return nglXQueryContext(display, ctx, attribute, MemoryUtil.memAddress(value));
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
/*     */   public static void glXSelectEvent(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("unsigned long") long event_mask) {
/* 486 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXSelectEvent;
/* 487 */     if (Checks.CHECKS) {
/* 488 */       Checks.check(__functionAddress);
/* 489 */       Checks.check(display);
/* 490 */       Checks.check(draw);
/*     */     } 
/* 492 */     JNI.callPPNV(display, draw, event_mask, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglXGetSelectedEvent(long display, long draw, long event_mask) {
/* 499 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetSelectedEvent;
/* 500 */     if (Checks.CHECKS) {
/* 501 */       Checks.check(__functionAddress);
/* 502 */       Checks.check(display);
/* 503 */       Checks.check(draw);
/*     */     } 
/* 505 */     JNI.callPPPV(display, draw, event_mask, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glXGetSelectedEvent(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, @NativeType("unsigned long *") CLongBuffer event_mask) {
/* 516 */     if (Checks.CHECKS) {
/* 517 */       Checks.check((CustomBuffer)event_mask, 1);
/*     */     }
/* 519 */     nglXGetSelectedEvent(display, draw, MemoryUtil.memAddress((CustomBuffer)event_mask));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("GLXFBConfig *")
/*     */   public static PointerBuffer glXChooseFBConfig(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 526 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXChooseFBConfig;
/* 527 */     if (Checks.CHECKS) {
/* 528 */       Checks.check(__functionAddress);
/* 529 */       Checks.check(display);
/* 530 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 532 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 533 */     IntBuffer nelements = stack.callocInt(1);
/*     */     try {
/* 535 */       long __result = JNI.callPPPP(display, screen, attrib_list, MemoryUtil.memAddress(nelements), __functionAddress);
/* 536 */       return MemoryUtil.memPointerBufferSafe(__result, nelements.get(0));
/*     */     } finally {
/* 538 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static int glXGetFBConfigAttrib(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, int attribute, @NativeType("int *") int[] value) {
/* 544 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetFBConfigAttrib;
/* 545 */     if (Checks.CHECKS) {
/* 546 */       Checks.check(__functionAddress);
/* 547 */       Checks.check(display);
/* 548 */       Checks.check(config);
/* 549 */       Checks.check(value, 1);
/*     */     } 
/* 551 */     return JNI.callPPPI(display, config, attribute, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLXWindow")
/*     */   public static long glXCreateWindow(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("Window") long win, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 557 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateWindow;
/* 558 */     if (Checks.CHECKS) {
/* 559 */       Checks.check(__functionAddress);
/* 560 */       Checks.check(display);
/* 561 */       Checks.check(config);
/* 562 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 564 */     return JNI.callPPNPP(display, config, win, attrib_list, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLXPixmap")
/*     */   public static long glXCreatePixmap(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("Pixmap") long pixmap, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 570 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreatePixmap;
/* 571 */     if (Checks.CHECKS) {
/* 572 */       Checks.check(__functionAddress);
/* 573 */       Checks.check(display);
/* 574 */       Checks.check(config);
/* 575 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 577 */     return JNI.callPPNPP(display, config, pixmap, attrib_list, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLXPbuffer")
/*     */   public static long glXCreatePbuffer(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 583 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreatePbuffer;
/* 584 */     if (Checks.CHECKS) {
/* 585 */       Checks.check(__functionAddress);
/* 586 */       Checks.check(display);
/* 587 */       Checks.check(config);
/* 588 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 590 */     return JNI.callPPPP(display, config, attrib_list, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glXQueryDrawable(@NativeType("Display *") long display, @NativeType("GLXDrawable") long draw, int attribute, @NativeType("unsigned int *") int[] value) {
/* 595 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryDrawable;
/* 596 */     if (Checks.CHECKS) {
/* 597 */       Checks.check(__functionAddress);
/* 598 */       Checks.check(display);
/* 599 */       Checks.check(draw);
/* 600 */       Checks.check(value, 1);
/*     */     } 
/* 602 */     JNI.callPPPV(display, draw, attribute, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static int glXQueryContext(@NativeType("Display *") long display, @NativeType("GLXContext") long ctx, int attribute, @NativeType("int *") int[] value) {
/* 607 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryContext;
/* 608 */     if (Checks.CHECKS) {
/* 609 */       Checks.check(__functionAddress);
/* 610 */       Checks.check(display);
/* 611 */       Checks.check(ctx);
/* 612 */       Checks.check(value, 1);
/*     */     } 
/* 614 */     return JNI.callPPPI(display, ctx, attribute, value, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLX13.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */