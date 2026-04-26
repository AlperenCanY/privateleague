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
/*     */ public class WGLNVSwapGroup
/*     */ {
/*     */   protected WGLNVSwapGroup() {
/*  30 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(WGLCapabilities caps) {
/*  34 */     return Checks.checkFunctions(new long[] { caps.wglJoinSwapGroupNV, caps.wglBindSwapBarrierNV, caps.wglQuerySwapGroupNV, caps.wglQueryMaxSwapGroupsNV, caps.wglQueryFrameCountNV, caps.wglResetFrameCountNV });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglJoinSwapGroupNV(@NativeType("HDC") long hDC, @NativeType("GLuint") int group) {
/*  44 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglJoinSwapGroupNV;
/*  45 */     if (Checks.CHECKS) {
/*  46 */       Checks.check(__functionAddress);
/*  47 */       Checks.check(hDC);
/*     */     } 
/*  49 */     return (JNI.callPI(hDC, group, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglBindSwapBarrierNV(@NativeType("GLuint") int group, @NativeType("GLuint") int barrier) {
/*  56 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglBindSwapBarrierNV;
/*  57 */     if (Checks.CHECKS) {
/*  58 */       Checks.check(__functionAddress);
/*     */     }
/*  60 */     return (JNI.callI(group, barrier, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglQuerySwapGroupNV(long hDC, long group, long barrier) {
/*  66 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglQuerySwapGroupNV;
/*  67 */     if (Checks.CHECKS) {
/*  68 */       Checks.check(__functionAddress);
/*  69 */       Checks.check(hDC);
/*     */     } 
/*  71 */     return JNI.callPPPI(hDC, group, barrier, __functionAddress);
/*     */   }
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglQuerySwapGroupNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") IntBuffer group, @NativeType("GLuint *") IntBuffer barrier) {
/*  76 */     if (Checks.CHECKS) {
/*  77 */       Checks.check(group, 1);
/*  78 */       Checks.check(barrier, 1);
/*     */     } 
/*  80 */     return (nwglQuerySwapGroupNV(hDC, MemoryUtil.memAddress(group), MemoryUtil.memAddress(barrier)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglQueryMaxSwapGroupsNV(long hDC, long maxGroups, long maxBarriers) {
/*  86 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglQueryMaxSwapGroupsNV;
/*  87 */     if (Checks.CHECKS) {
/*  88 */       Checks.check(__functionAddress);
/*  89 */       Checks.check(hDC);
/*     */     } 
/*  91 */     return JNI.callPPPI(hDC, maxGroups, maxBarriers, __functionAddress);
/*     */   }
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglQueryMaxSwapGroupsNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") IntBuffer maxGroups, @NativeType("GLuint *") IntBuffer maxBarriers) {
/*  96 */     if (Checks.CHECKS) {
/*  97 */       Checks.check(maxGroups, 1);
/*  98 */       Checks.check(maxBarriers, 1);
/*     */     } 
/* 100 */     return (nwglQueryMaxSwapGroupsNV(hDC, MemoryUtil.memAddress(maxGroups), MemoryUtil.memAddress(maxBarriers)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglQueryFrameCountNV(long hDC, long count) {
/* 106 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglQueryFrameCountNV;
/* 107 */     if (Checks.CHECKS) {
/* 108 */       Checks.check(__functionAddress);
/* 109 */       Checks.check(hDC);
/*     */     } 
/* 111 */     return JNI.callPPI(hDC, count, __functionAddress);
/*     */   }
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglQueryFrameCountNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") IntBuffer count) {
/* 116 */     if (Checks.CHECKS) {
/* 117 */       Checks.check(count, 1);
/*     */     }
/* 119 */     return (nwglQueryFrameCountNV(hDC, MemoryUtil.memAddress(count)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglResetFrameCountNV(@NativeType("HDC") long hDC) {
/* 126 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglResetFrameCountNV;
/* 127 */     if (Checks.CHECKS) {
/* 128 */       Checks.check(__functionAddress);
/* 129 */       Checks.check(hDC);
/*     */     } 
/* 131 */     return (JNI.callPI(hDC, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglQuerySwapGroupNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") int[] group, @NativeType("GLuint *") int[] barrier) {
/* 137 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglQuerySwapGroupNV;
/* 138 */     if (Checks.CHECKS) {
/* 139 */       Checks.check(__functionAddress);
/* 140 */       Checks.check(hDC);
/* 141 */       Checks.check(group, 1);
/* 142 */       Checks.check(barrier, 1);
/*     */     } 
/* 144 */     return (JNI.callPPPI(hDC, group, barrier, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglQueryMaxSwapGroupsNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") int[] maxGroups, @NativeType("GLuint *") int[] maxBarriers) {
/* 150 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglQueryMaxSwapGroupsNV;
/* 151 */     if (Checks.CHECKS) {
/* 152 */       Checks.check(__functionAddress);
/* 153 */       Checks.check(hDC);
/* 154 */       Checks.check(maxGroups, 1);
/* 155 */       Checks.check(maxBarriers, 1);
/*     */     } 
/* 157 */     return (JNI.callPPPI(hDC, maxGroups, maxBarriers, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglQueryFrameCountNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") int[] count) {
/* 163 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglQueryFrameCountNV;
/* 164 */     if (Checks.CHECKS) {
/* 165 */       Checks.check(__functionAddress);
/* 166 */       Checks.check(hDC);
/* 167 */       Checks.check(count, 1);
/*     */     } 
/* 169 */     return (JNI.callPPI(hDC, count, __functionAddress) != 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLNVSwapGroup.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */