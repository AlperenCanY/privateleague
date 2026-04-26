/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.Checks;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GLXSGIXFBConfig
/*     */ {
/*     */   public static final int GLX_DRAWABLE_TYPE_SGIX = 32784;
/*     */   public static final int GLX_RENDER_TYPE_SGIX = 32785;
/*     */   public static final int GLX_X_RENDERABLE_SGIX = 32786;
/*     */   public static final int GLX_FBCONFIG_ID_SGIX = 32787;
/*     */   public static final int GLX_SCREEN_EXT = 32780;
/*     */   public static final int GLX_WINDOW_BIT_SGIX = 1;
/*     */   public static final int GLX_PIXMAP_BIT_SGIX = 2;
/*     */   public static final int GLX_RGBA_BIT_SGIX = 1;
/*     */   public static final int GLX_COLOR_INDEX_BIT_SGIX = 2;
/*     */   public static final int GLX_RGBA_TYPE_SGIX = 32788;
/*     */   public static final int GLX_COLOR_INDEX_TYPE_SGIX = 32789;
/*     */   
/*     */   protected GLXSGIXFBConfig() {
/*  70 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  74 */     return Checks.checkFunctions(new long[] { caps.glXGetFBConfigAttribSGIX, caps.glXChooseFBConfigSGIX, caps.glXCreateGLXPixmapWithConfigSGIX, caps.glXCreateContextWithConfigSGIX, caps.glXGetVisualFromFBConfigSGIX, caps.glXGetFBConfigFromVisualSGIX });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXGetFBConfigAttribSGIX(long display, long config, int attribute, long value) {
/*  84 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetFBConfigAttribSGIX;
/*  85 */     if (Checks.CHECKS) {
/*  86 */       Checks.check(__functionAddress);
/*  87 */       Checks.check(display);
/*  88 */       Checks.check(config);
/*     */     } 
/*  90 */     return JNI.callPPPI(display, config, attribute, value, __functionAddress);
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
/*     */   public static int glXGetFBConfigAttribSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfigSGIX") long config, int attribute, @NativeType("int *") IntBuffer value) {
/* 102 */     if (Checks.CHECKS) {
/* 103 */       Checks.check(value, 1);
/*     */     }
/* 105 */     return nglXGetFBConfigAttribSGIX(display, config, attribute, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXChooseFBConfigSGIX(long display, int screen, long attrib_list, long nelements) {
/* 116 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXChooseFBConfigSGIX;
/* 117 */     if (Checks.CHECKS) {
/* 118 */       Checks.check(__functionAddress);
/* 119 */       Checks.check(display);
/*     */     } 
/* 121 */     return JNI.callPPPP(display, screen, attrib_list, nelements, __functionAddress);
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
/*     */   @NativeType("GLXFBConfigSGIX *")
/*     */   public static PointerBuffer glXChooseFBConfigSGIX(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/* 134 */     if (Checks.CHECKS) {
/* 135 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/* 137 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 138 */     IntBuffer nelements = stack.callocInt(1);
/*     */     try {
/* 140 */       long __result = nglXChooseFBConfigSGIX(display, screen, MemoryUtil.memAddressSafe(attrib_list), MemoryUtil.memAddress(nelements));
/* 141 */       return MemoryUtil.memPointerBufferSafe(__result, nelements.get(0));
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
/*     */   @NativeType("GLXPixmap")
/*     */   public static long glXCreateGLXPixmapWithConfigSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("Pixmap") long pixmap) {
/* 158 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateGLXPixmapWithConfigSGIX;
/* 159 */     if (Checks.CHECKS) {
/* 160 */       Checks.check(__functionAddress);
/* 161 */       Checks.check(display);
/* 162 */       Checks.check(config);
/*     */     } 
/* 164 */     return JNI.callPPNP(display, config, pixmap, __functionAddress);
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
/*     */   public static long glXCreateContextWithConfigSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, int render_type, @NativeType("GLXContext") long share_list, @NativeType("Bool") boolean direct) {
/* 180 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateContextWithConfigSGIX;
/* 181 */     if (Checks.CHECKS) {
/* 182 */       Checks.check(__functionAddress);
/* 183 */       Checks.check(display);
/* 184 */       Checks.check(config);
/* 185 */       Checks.check(share_list);
/*     */     } 
/* 187 */     return JNI.callPPPP(display, config, render_type, share_list, direct ? 1 : 0, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXGetVisualFromFBConfigSGIX(long display, long config) {
/* 194 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetVisualFromFBConfigSGIX;
/* 195 */     if (Checks.CHECKS) {
/* 196 */       Checks.check(__functionAddress);
/* 197 */       Checks.check(display);
/* 198 */       Checks.check(config);
/*     */     } 
/* 200 */     return JNI.callPPP(display, config, __functionAddress);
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
/*     */   public static XVisualInfo glXGetVisualFromFBConfigSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config) {
/* 212 */     long __result = nglXGetVisualFromFBConfigSGIX(display, config);
/* 213 */     return XVisualInfo.createSafe(__result);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXGetFBConfigFromVisualSGIX(long display, long vis) {
/* 220 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetFBConfigFromVisualSGIX;
/* 221 */     if (Checks.CHECKS) {
/* 222 */       Checks.check(__functionAddress);
/* 223 */       Checks.check(display);
/* 224 */       XVisualInfo.validate(vis);
/*     */     } 
/* 226 */     return JNI.callPPP(display, vis, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLXFBConfigSGIX")
/*     */   public static long glXGetFBConfigFromVisualSGIX(@NativeType("Display *") long display, @NativeType("XVisualInfo *") XVisualInfo vis) {
/* 237 */     return nglXGetFBConfigFromVisualSGIX(display, vis.address());
/*     */   }
/*     */ 
/*     */   
/*     */   public static int glXGetFBConfigAttribSGIX(@NativeType("Display *") long display, @NativeType("GLXFBConfigSGIX") long config, int attribute, @NativeType("int *") int[] value) {
/* 242 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetFBConfigAttribSGIX;
/* 243 */     if (Checks.CHECKS) {
/* 244 */       Checks.check(__functionAddress);
/* 245 */       Checks.check(display);
/* 246 */       Checks.check(config);
/* 247 */       Checks.check(value, 1);
/*     */     } 
/* 249 */     return JNI.callPPPI(display, config, attribute, value, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("GLXFBConfigSGIX *")
/*     */   public static PointerBuffer glXChooseFBConfigSGIX(@NativeType("Display *") long display, int screen, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 256 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXChooseFBConfigSGIX;
/* 257 */     if (Checks.CHECKS) {
/* 258 */       Checks.check(__functionAddress);
/* 259 */       Checks.check(display);
/* 260 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 262 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 263 */     IntBuffer nelements = stack.callocInt(1);
/*     */     try {
/* 265 */       long __result = JNI.callPPPP(display, screen, attrib_list, MemoryUtil.memAddress(nelements), __functionAddress);
/* 266 */       return MemoryUtil.memPointerBufferSafe(__result, nelements.get(0));
/*     */     } finally {
/* 268 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXSGIXFBConfig.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */