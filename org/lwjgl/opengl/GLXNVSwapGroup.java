/*     */ package org.lwjgl.opengl;
/*     */ 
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
/*     */ public class GLXNVSwapGroup
/*     */ {
/*     */   protected GLXNVSwapGroup() {
/*  30 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  34 */     return Checks.checkFunctions(new long[] { caps.glXJoinSwapGroupNV, caps.glXBindSwapBarrierNV, caps.glXQuerySwapGroupNV, caps.glXQueryMaxSwapGroupsNV, caps.glXQueryFrameCountNV, caps.glXResetFrameCountNV });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXJoinSwapGroupNV(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("GLuint") int group) {
/*  45 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXJoinSwapGroupNV;
/*  46 */     if (Checks.CHECKS) {
/*  47 */       Checks.check(__functionAddress);
/*  48 */       Checks.check(display);
/*  49 */       Checks.check(drawable);
/*     */     } 
/*  51 */     return (JNI.callPPI(display, drawable, group, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXBindSwapBarrierNV(@NativeType("Display *") long display, @NativeType("GLuint") int group, @NativeType("GLuint") int barrier) {
/*  59 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXBindSwapBarrierNV;
/*  60 */     if (Checks.CHECKS) {
/*  61 */       Checks.check(__functionAddress);
/*  62 */       Checks.check(display);
/*     */     } 
/*  64 */     return (JNI.callPI(display, group, barrier, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXQuerySwapGroupNV(long display, long drawable, long group, long barrier) {
/*  71 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQuerySwapGroupNV;
/*  72 */     if (Checks.CHECKS) {
/*  73 */       Checks.check(__functionAddress);
/*  74 */       Checks.check(display);
/*  75 */       Checks.check(drawable);
/*     */     } 
/*  77 */     return JNI.callPPPPI(display, drawable, group, barrier, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXQuerySwapGroupNV(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("GLuint *") IntBuffer group, @NativeType("GLuint *") IntBuffer barrier) {
/*  83 */     if (Checks.CHECKS) {
/*  84 */       Checks.check(group, 1);
/*  85 */       Checks.check(barrier, 1);
/*     */     } 
/*  87 */     return (nglXQuerySwapGroupNV(display, drawable, MemoryUtil.memAddress(group), MemoryUtil.memAddress(barrier)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXQueryMaxSwapGroupsNV(long display, int screen, long maxGroups, long maxBarriers) {
/*  94 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryMaxSwapGroupsNV;
/*  95 */     if (Checks.CHECKS) {
/*  96 */       Checks.check(__functionAddress);
/*  97 */       Checks.check(display);
/*     */     } 
/*  99 */     return JNI.callPPPI(display, screen, maxGroups, maxBarriers, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXQueryMaxSwapGroupsNV(@NativeType("Display *") long display, int screen, @NativeType("GLuint *") IntBuffer maxGroups, @NativeType("GLuint *") IntBuffer maxBarriers) {
/* 105 */     if (Checks.CHECKS) {
/* 106 */       Checks.check(maxGroups, 1);
/* 107 */       Checks.check(maxBarriers, 1);
/*     */     } 
/* 109 */     return (nglXQueryMaxSwapGroupsNV(display, screen, MemoryUtil.memAddress(maxGroups), MemoryUtil.memAddress(maxBarriers)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglXQueryFrameCountNV(long display, int screen, long count) {
/* 116 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryFrameCountNV;
/* 117 */     if (Checks.CHECKS) {
/* 118 */       Checks.check(__functionAddress);
/* 119 */       Checks.check(display);
/*     */     } 
/* 121 */     return JNI.callPPI(display, screen, count, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXQueryFrameCountNV(@NativeType("Display *") long display, int screen, @NativeType("GLuint *") IntBuffer count) {
/* 127 */     if (Checks.CHECKS) {
/* 128 */       Checks.check(count, 1);
/*     */     }
/* 130 */     return (nglXQueryFrameCountNV(display, screen, MemoryUtil.memAddress(count)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXResetFrameCountNV(@NativeType("Display *") long display, int screen) {
/* 138 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXResetFrameCountNV;
/* 139 */     if (Checks.CHECKS) {
/* 140 */       Checks.check(__functionAddress);
/* 141 */       Checks.check(display);
/*     */     } 
/* 143 */     return (JNI.callPI(display, screen, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXQuerySwapGroupNV(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("GLuint *") int[] group, @NativeType("GLuint *") int[] barrier) {
/* 149 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQuerySwapGroupNV;
/* 150 */     if (Checks.CHECKS) {
/* 151 */       Checks.check(__functionAddress);
/* 152 */       Checks.check(display);
/* 153 */       Checks.check(drawable);
/* 154 */       Checks.check(group, 1);
/* 155 */       Checks.check(barrier, 1);
/*     */     } 
/* 157 */     return (JNI.callPPPPI(display, drawable, group, barrier, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXQueryMaxSwapGroupsNV(@NativeType("Display *") long display, int screen, @NativeType("GLuint *") int[] maxGroups, @NativeType("GLuint *") int[] maxBarriers) {
/* 163 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryMaxSwapGroupsNV;
/* 164 */     if (Checks.CHECKS) {
/* 165 */       Checks.check(__functionAddress);
/* 166 */       Checks.check(display);
/* 167 */       Checks.check(maxGroups, 1);
/* 168 */       Checks.check(maxBarriers, 1);
/*     */     } 
/* 170 */     return (JNI.callPPPI(display, screen, maxGroups, maxBarriers, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("Bool")
/*     */   public static boolean glXQueryFrameCountNV(@NativeType("Display *") long display, int screen, @NativeType("GLuint *") int[] count) {
/* 176 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXQueryFrameCountNV;
/* 177 */     if (Checks.CHECKS) {
/* 178 */       Checks.check(__functionAddress);
/* 179 */       Checks.check(display);
/* 180 */       Checks.check(count, 1);
/*     */     } 
/* 182 */     return (JNI.callPPI(display, screen, count, __functionAddress) != 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXNVSwapGroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */