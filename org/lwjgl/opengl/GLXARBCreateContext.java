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
/*     */ public class GLXARBCreateContext
/*     */ {
/*     */   public static final int GLX_CONTEXT_MAJOR_VERSION_ARB = 8337;
/*     */   public static final int GLX_CONTEXT_MINOR_VERSION_ARB = 8338;
/*     */   public static final int GLX_CONTEXT_FLAGS_ARB = 8340;
/*     */   public static final int GLX_CONTEXT_DEBUG_BIT_ARB = 1;
/*     */   public static final int GLX_CONTEXT_FORWARD_COMPATIBLE_BIT_ARB = 2;
/*     */   
/*     */   protected GLXARBCreateContext() {
/*  42 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  46 */     return Checks.checkFunctions(new long[] { caps.glXCreateContextAttribsARB });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXCreateContextAttribsARB(long display, long config, long share_context, int direct, long attrib_list) {
/*  55 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateContextAttribsARB;
/*  56 */     if (Checks.CHECKS) {
/*  57 */       Checks.check(__functionAddress);
/*  58 */       Checks.check(display);
/*  59 */       Checks.check(config);
/*     */     } 
/*  61 */     return JNI.callPPPPP(display, config, share_context, direct, attrib_list, __functionAddress);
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
/*     */   @NativeType("GLXContext")
/*     */   public static long glXCreateContextAttribsARB(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("GLXContext") long share_context, @NativeType("Bool") boolean direct, @Nullable @NativeType("int const *") IntBuffer attrib_list) {
/*  94 */     if (Checks.CHECKS) {
/*  95 */       Checks.checkNTSafe(attrib_list);
/*     */     }
/*  97 */     return nglXCreateContextAttribsARB(display, config, share_context, direct ? 1 : 0, MemoryUtil.memAddressSafe(attrib_list));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("GLXContext")
/*     */   public static long glXCreateContextAttribsARB(@NativeType("Display *") long display, @NativeType("GLXFBConfig") long config, @NativeType("GLXContext") long share_context, @NativeType("Bool") boolean direct, @Nullable @NativeType("int const *") int[] attrib_list) {
/* 103 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXCreateContextAttribsARB;
/* 104 */     if (Checks.CHECKS) {
/* 105 */       Checks.check(__functionAddress);
/* 106 */       Checks.check(display);
/* 107 */       Checks.check(config);
/* 108 */       Checks.checkNTSafe(attrib_list);
/*     */     } 
/* 110 */     return JNI.callPPPPP(display, config, share_context, direct ? 1 : 0, attrib_list, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXARBCreateContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */