/*     */ package org.lwjgl.opengl;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GLXEXTTextureFromPixmap
/*     */ {
/*     */   public static final int GLX_BIND_TO_TEXTURE_RGB_EXT = 8400;
/*     */   public static final int GLX_BIND_TO_TEXTURE_RGBA_EXT = 8401;
/*     */   public static final int GLX_BIND_TO_MIPMAP_TEXTURE_EXT = 8402;
/*     */   public static final int GLX_BIND_TO_TEXTURE_TARGETS_EXT = 8403;
/*     */   public static final int GLX_Y_INVERTED_EXT = 8404;
/*     */   public static final int GLX_TEXTURE_FORMAT_EXT = 8405;
/*     */   public static final int GLX_TEXTURE_TARGET_EXT = 8406;
/*     */   public static final int GLX_MIPMAP_TEXTURE_EXT = 8407;
/*     */   public static final int GLX_TEXTURE_FORMAT_NONE_EXT = 8408;
/*     */   public static final int GLX_TEXTURE_FORMAT_RGB_EXT = 8409;
/*     */   public static final int GLX_TEXTURE_FORMAT_RGBA_EXT = 8410;
/*     */   public static final int GLX_TEXTURE_1D_BIT_EXT = 1;
/*     */   public static final int GLX_TEXTURE_2D_BIT_EXT = 2;
/*     */   public static final int GLX_TEXTURE_RECTANGLE_BIT_EXT = 4;
/*     */   public static final int GLX_TEXTURE_1D_EXT = 8411;
/*     */   public static final int GLX_TEXTURE_2D_EXT = 8412;
/*     */   public static final int GLX_TEXTURE_RECTANGLE_EXT = 8413;
/*     */   public static final int GLX_FRONT_LEFT_EXT = 8414;
/*     */   public static final int GLX_FRONT_RIGHT_EXT = 8415;
/*     */   public static final int GLX_BACK_LEFT_EXT = 8416;
/*     */   public static final int GLX_BACK_RIGHT_EXT = 8417;
/*     */   public static final int GLX_FRONT_EXT = 8414;
/*     */   public static final int GLX_BACK_EXT = 8416;
/*     */   public static final int GLX_AUX0_EXT = 8418;
/*     */   public static final int GLX_AUX1_EXT = 8419;
/*     */   public static final int GLX_AUX2_EXT = 8420;
/*     */   public static final int GLX_AUX3_EXT = 8421;
/*     */   public static final int GLX_AUX4_EXT = 8422;
/*     */   public static final int GLX_AUX5_EXT = 8423;
/*     */   public static final int GLX_AUX6_EXT = 8424;
/*     */   public static final int GLX_AUX7_EXT = 8425;
/*     */   public static final int GLX_AUX8_EXT = 8426;
/*     */   public static final int GLX_AUX9_EXT = 8427;
/*     */   
/*     */   protected GLXEXTTextureFromPixmap() {
/*  85 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  89 */     return Checks.checkFunctions(new long[] { caps.glXBindTexImageEXT, caps.glXReleaseTexImageEXT });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglXBindTexImageEXT(long display, long drawable, int buffer, long attrib_list) {
/*  98 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXBindTexImageEXT;
/*  99 */     if (Checks.CHECKS) {
/* 100 */       Checks.check(__functionAddress);
/* 101 */       Checks.check(display);
/* 102 */       Checks.check(drawable);
/*     */     } 
/* 104 */     JNI.callPPPV(display, drawable, buffer, attrib_list, __functionAddress);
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
/*     */   public static void glXBindTexImageEXT(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, int buffer, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/* 117 */     if (Checks.CHECKS) {
/* 118 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/* 120 */     nglXBindTexImageEXT(display, drawable, buffer, MemoryUtil.memAddressSafe(attrib_list));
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
/*     */   public static void glXReleaseTexImageEXT(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, int buffer) {
/* 133 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXReleaseTexImageEXT;
/* 134 */     if (Checks.CHECKS) {
/* 135 */       Checks.check(__functionAddress);
/* 136 */       Checks.check(display);
/* 137 */       Checks.check(drawable);
/*     */     } 
/* 139 */     JNI.callPPV(display, drawable, buffer, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glXBindTexImageEXT(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, int buffer, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 144 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXBindTexImageEXT;
/* 145 */     if (Checks.CHECKS) {
/* 146 */       Checks.check(__functionAddress);
/* 147 */       Checks.check(display);
/* 148 */       Checks.check(drawable);
/* 149 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 151 */     JNI.callPPPV(display, drawable, buffer, attrib_list, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXEXTTextureFromPixmap.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */