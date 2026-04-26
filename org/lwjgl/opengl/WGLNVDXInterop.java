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
/*     */ public class WGLNVDXInterop
/*     */ {
/*     */   public static final int WGL_ACCESS_READ_ONLY_NV = 0;
/*     */   public static final int WGL_ACCESS_READ_WRITE_NV = 1;
/*     */   public static final int WGL_ACCESS_WRITE_DISCARD_NV = 2;
/*     */   
/*     */   protected WGLNVDXInterop() {
/*  33 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(WGLCapabilities caps) {
/*  37 */     return Checks.checkFunctions(new long[] { caps.wglDXSetResourceShareHandleNV, caps.wglDXOpenDeviceNV, caps.wglDXCloseDeviceNV, caps.wglDXRegisterObjectNV, caps.wglDXUnregisterObjectNV, caps.wglDXObjectAccessNV, caps.wglDXLockObjectsNV, caps.wglDXUnlockObjectsNV });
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglDXSetResourceShareHandleNV(@NativeType("void *") long dxObject, @NativeType("HANDLE") long shareHandle) {
/*  51 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDXSetResourceShareHandleNV;
/*  52 */     if (Checks.CHECKS) {
/*  53 */       Checks.check(__functionAddress);
/*  54 */       Checks.check(dxObject);
/*  55 */       Checks.check(shareHandle);
/*     */     } 
/*  57 */     return (JNI.callPPI(dxObject, shareHandle, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("HANDLE")
/*     */   public static long wglDXOpenDeviceNV(@NativeType("void *") long dxDevice) {
/*  69 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDXOpenDeviceNV;
/*  70 */     if (Checks.CHECKS) {
/*  71 */       Checks.check(__functionAddress);
/*  72 */       Checks.check(dxDevice);
/*     */     } 
/*  74 */     return JNI.callPP(dxDevice, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglDXCloseDeviceNV(@NativeType("HANDLE") long device) {
/*  81 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDXCloseDeviceNV;
/*  82 */     if (Checks.CHECKS) {
/*  83 */       Checks.check(__functionAddress);
/*  84 */       Checks.check(device);
/*     */     } 
/*  86 */     return (JNI.callPI(device, __functionAddress) != 0);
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
/*     */   @NativeType("HANDLE")
/*     */   public static long wglDXRegisterObjectNV(@NativeType("HANDLE") long device, @NativeType("void *") long dxResource, @NativeType("GLuint") int name, @NativeType("GLenum") int type, @NativeType("GLenum") int access) {
/* 102 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDXRegisterObjectNV;
/* 103 */     if (Checks.CHECKS) {
/* 104 */       Checks.check(__functionAddress);
/* 105 */       Checks.check(device);
/* 106 */       Checks.check(dxResource);
/*     */     } 
/* 108 */     return JNI.callPPP(device, dxResource, name, type, access, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglDXUnregisterObjectNV(@NativeType("HANDLE") long device, @NativeType("HANDLE") long object) {
/* 115 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDXUnregisterObjectNV;
/* 116 */     if (Checks.CHECKS) {
/* 117 */       Checks.check(__functionAddress);
/* 118 */       Checks.check(device);
/* 119 */       Checks.check(object);
/*     */     } 
/* 121 */     return (JNI.callPPI(device, object, __functionAddress) != 0);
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglDXObjectAccessNV(@NativeType("HANDLE") long object, @NativeType("GLenum") int access) {
/* 134 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDXObjectAccessNV;
/* 135 */     if (Checks.CHECKS) {
/* 136 */       Checks.check(__functionAddress);
/* 137 */       Checks.check(object);
/*     */     } 
/* 139 */     return (JNI.callPI(object, access, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglDXLockObjectsNV(long device, int count, long objects) {
/* 150 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDXLockObjectsNV;
/* 151 */     if (Checks.CHECKS) {
/* 152 */       Checks.check(__functionAddress);
/* 153 */       Checks.check(device);
/*     */     } 
/* 155 */     return JNI.callPPI(device, count, objects, __functionAddress);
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglDXLockObjectsNV(@NativeType("HANDLE") long device, @NativeType("HANDLE *") PointerBuffer objects) {
/* 173 */     return (nwglDXLockObjectsNV(device, objects.remaining(), MemoryUtil.memAddress((CustomBuffer)objects)) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwglDXUnlockObjectsNV(long device, int count, long objects) {
/* 184 */     long __functionAddress = (GL.getCapabilitiesWGL()).wglDXUnlockObjectsNV;
/* 185 */     if (Checks.CHECKS) {
/* 186 */       Checks.check(__functionAddress);
/* 187 */       Checks.check(device);
/*     */     } 
/* 189 */     return JNI.callPPI(device, count, objects, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("BOOL")
/*     */   public static boolean wglDXUnlockObjectsNV(@NativeType("HANDLE") long device, @NativeType("HANDLE *") PointerBuffer objects) {
/* 200 */     return (nwglDXUnlockObjectsNV(device, objects.remaining(), MemoryUtil.memAddress((CustomBuffer)objects)) != 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLNVDXInterop.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */