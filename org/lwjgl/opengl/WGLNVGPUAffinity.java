/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import org.lwjgl.PointerBuffer;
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
/*     */ public class WGLNVGPUAffinity
/*     */ {
/*     */   public static final int ERROR_INCOMPATIBLE_AFFINITY_MASKS_NV = 8400;
/*     */   public static final int ERROR_MISSING_AFFINITY_MASK_NV = 8401;
/*     */   
/*     */   protected WGLNVGPUAffinity() {
/*  37 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(WGLCapabilities caps) {
/*  41 */     return Checks.checkFunctions(new long[] { caps.wglEnumGpusNV, caps.wglEnumGpuDevicesNV, caps.wglCreateAffinityDCNV, caps.wglEnumGpusFromAffinityDCNV, caps.wglDeleteDCNV });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglEnumGpusNV(int gpuIndex, long gpu) {
/*  50 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglEnumGpusNV;
/*  51 */     if (Checks.CHECKS) {
/*  52 */       Checks.check(__functionAddress);
/*     */     }
/*  54 */     return JNI.callPI(gpuIndex, gpu, __functionAddress);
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglEnumGpusNV(@NativeType("UINT") int gpuIndex, @NativeType("HGPUNV *") PointerBuffer gpu) {
/*  69 */     if (Checks.CHECKS) {
/*  70 */       Checks.check((CustomBuffer)gpu, 1);
/*     */     }
/*  72 */     return (nwglEnumGpusNV(gpuIndex, MemoryUtil.memAddress((CustomBuffer)gpu)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglEnumGpuDevicesNV(long gpu, int deviceIndex, long gpuDevice) {
/*  79 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglEnumGpuDevicesNV;
/*  80 */     if (Checks.CHECKS) {
/*  81 */       Checks.check(__functionAddress);
/*  82 */       Checks.check(gpu);
/*     */     } 
/*  84 */     return JNI.callPPI(gpu, deviceIndex, gpuDevice, __functionAddress);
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
/*     */   public static boolean wglEnumGpuDevicesNV(@NativeType("HGPUNV") long gpu, @NativeType("UINT") int deviceIndex, @NativeType("PGPU_DEVICE") GPU_DEVICE gpuDevice) {
/*  96 */     return (nwglEnumGpuDevicesNV(gpu, deviceIndex, gpuDevice.address()) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nwglCreateAffinityDCNV(long gpuList) {
/* 103 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglCreateAffinityDCNV;
/* 104 */     if (Checks.CHECKS) {
/* 105 */       Checks.check(__functionAddress);
/*     */     }
/* 107 */     return JNI.callPP(gpuList, __functionAddress);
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
/*     */   @NativeType("HDC")
/*     */   public static long wglCreateAffinityDCNV(@NativeType("HGPUNV const *") PointerBuffer gpuList) {
/* 122 */     if (Checks.CHECKS) {
/* 123 */       Checks.checkNT(gpuList);
/*     */     }
/* 125 */     return nwglCreateAffinityDCNV(MemoryUtil.memAddress((CustomBuffer)gpuList));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglEnumGpusFromAffinityDCNV(long affinityDC, int gpuIndex, long gpu) {
/* 132 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglEnumGpusFromAffinityDCNV;
/* 133 */     if (Checks.CHECKS) {
/* 134 */       Checks.check(__functionAddress);
/* 135 */       Checks.check(affinityDC);
/*     */     } 
/* 137 */     return JNI.callPPI(affinityDC, gpuIndex, gpu, __functionAddress);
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglEnumGpusFromAffinityDCNV(@NativeType("HDC") long affinityDC, @NativeType("UINT") int gpuIndex, @NativeType("HGPUNV *") PointerBuffer gpu) {
/* 153 */     if (Checks.CHECKS) {
/* 154 */       Checks.check((CustomBuffer)gpu, 1);
/*     */     }
/* 156 */     return (nwglEnumGpusFromAffinityDCNV(affinityDC, gpuIndex, MemoryUtil.memAddress((CustomBuffer)gpu)) != 0);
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
/*     */   public static boolean wglDeleteDCNV(@NativeType("HDC") long hdc) {
/* 168 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDeleteDCNV;
/* 169 */     if (Checks.CHECKS) {
/* 170 */       Checks.check(__functionAddress);
/* 171 */       Checks.check(hdc);
/*     */     } 
/* 173 */     return (JNI.callPI(hdc, __functionAddress) != 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLNVGPUAffinity.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */