/*     */ package org.lwjgl.system.windows;
/*     */ 
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.Library;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Pointer;
/*     */ import org.lwjgl.system.SharedLibrary;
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
/*     */ public class GDI32
/*     */ {
/*     */   public static final int DISPLAY_DEVICE_ATTACHED_TO_DESKTOP = 1;
/*     */   public static final int DISPLAY_DEVICE_MULTI_DRIVER = 2;
/*     */   public static final int DISPLAY_DEVICE_PRIMARY_DEVICE = 4;
/*     */   public static final int DISPLAY_DEVICE_MIRRORING_DRIVER = 8;
/*     */   public static final int DISPLAY_DEVICE_VGA_COMPATIBLE = 16;
/*     */   public static final int DISPLAY_DEVICE_REMOVABLE = 32;
/*     */   public static final int DISPLAY_DEVICE_MODESPRUNED = 134217728;
/*     */   public static final int DISPLAY_DEVICE_REMOTE = 67108864;
/*     */   public static final int DISPLAY_DEVICE_DISCONNECT = 33554432;
/*     */   public static final int DISPLAY_DEVICE_TS_COMPATIBLE = 2097152;
/*     */   public static final int DISPLAY_DEVICE_UNSAFE_MODES_ON = 524288;
/*     */   public static final int DISPLAY_DEVICE_ACTIVE = 1;
/*     */   public static final int DISPLAY_DEVICE_ATTACHED = 2;
/*     */   public static final int DM_SPECVERSION = 1025;
/*     */   public static final int DM_ORIENTATION = 1;
/*     */   public static final int DM_PAPERSIZE = 2;
/*     */   public static final int DM_PAPERLENGTH = 4;
/*     */   public static final int DM_PAPERWIDTH = 8;
/*     */   public static final int DM_SCALE = 16;
/*     */   public static final int DM_POSITION = 32;
/*     */   public static final int DM_NUP = 64;
/*     */   public static final int DM_DISPLAYORIENTATION = 128;
/*     */   public static final int DM_COPIES = 256;
/*     */   public static final int DM_DEFAULTSOURCE = 512;
/*     */   public static final int DM_PRINTQUALITY = 1024;
/*     */   public static final int DM_COLOR = 2048;
/*     */   public static final int DM_DUPLEX = 4096;
/*     */   public static final int DM_YRESOLUTION = 8192;
/*     */   public static final int DM_TTOPTION = 16384;
/*     */   public static final int DM_COLLATE = 32768;
/*     */   public static final int DM_FORMNAME = 65536;
/*     */   public static final int DM_LOGPIXELS = 131072;
/*     */   public static final int DM_BITSPERPEL = 262144;
/*     */   public static final int DM_PELSWIDTH = 524288;
/*     */   public static final int DM_PELSHEIGHT = 1048576;
/*     */   public static final int DM_DISPLAYFLAGS = 2097152;
/*     */   public static final int DM_DISPLAYFREQUENCY = 4194304;
/*     */   public static final int DM_ICMMETHOD = 8388608;
/*     */   public static final int DM_ICMINTENT = 16777216;
/*     */   public static final int DM_MEDIATYPE = 33554432;
/*     */   public static final int DM_DITHERTYPE = 67108864;
/*     */   public static final int DM_PANNINGWIDTH = 134217728;
/*     */   public static final int DM_PANNINGHEIGHT = 268435456;
/*     */   public static final int DM_DISPLAYFIXEDOUTPUT = 536870912;
/*     */   public static final int DMDO_DEFAULT = 0;
/*     */   public static final int DMDO_90 = 1;
/*     */   public static final int DMDO_180 = 2;
/*     */   public static final int DMDO_270 = 3;
/*     */   public static final int DMDFO_DEFAULT = 0;
/*     */   public static final int DMDFO_STRETCH = 1;
/*     */   public static final int DMDFO_CENTER = 2;
/*     */   public static final int DM_INTERLACED = 2;
/*     */   public static final int DMDISPLAYFLAGS_TEXTMODE = 4;
/*     */   public static final int PFD_DOUBLEBUFFER = 1;
/*     */   public static final int PFD_STEREO = 2;
/*     */   public static final int PFD_DRAW_TO_WINDOW = 4;
/*     */   public static final int PFD_DRAW_TO_BITMAP = 8;
/*     */   public static final int PFD_SUPPORT_GDI = 16;
/*     */   public static final int PFD_SUPPORT_OPENGL = 32;
/*     */   public static final int PFD_GENERIC_FORMAT = 64;
/*     */   public static final int PFD_NEED_PALETTE = 128;
/*     */   public static final int PFD_NEED_SYSTEM_PALETTE = 256;
/*     */   public static final int PFD_SWAP_EXCHANGE = 512;
/*     */   public static final int PFD_SWAP_COPY = 1024;
/*     */   public static final int PFD_SWAP_LAYER_BUFFERS = 2048;
/*     */   public static final int PFD_GENERIC_ACCELERATED = 4096;
/*     */   public static final int PFD_SUPPORT_DIRECTDRAW = 8192;
/*     */   public static final int PFD_DIRECT3D_ACCELERATED = 16384;
/*     */   public static final int PFD_SUPPORT_COMPOSITION = 32768;
/*     */   public static final int PFD_DEPTH_DONTCARE = 536870912;
/*     */   public static final int PFD_DOUBLEBUFFER_DONTCARE = 1073741824;
/*     */   public static final int PFD_STEREO_DONTCARE = -2147483648;
/*     */   public static final byte PFD_TYPE_RGBA = 0;
/*     */   public static final byte PFD_TYPE_COLORINDEX = 1;
/*     */   public static final byte PFD_MAIN_PLANE = 0;
/*     */   public static final byte PFD_OVERLAY_PLANE = 1;
/*     */   public static final byte PFD_UNDERLAY_PLANE = -1;
/*     */   
/*     */   protected GDI32() {
/* 126 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/* 129 */   private static final SharedLibrary GDI32 = Library.loadNative(GDI32.class, "org.lwjgl", "gdi32");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Functions
/*     */   {
/* 138 */     public static final long ChoosePixelFormat = APIUtil.apiGetFunctionAddress((FunctionProvider)GDI32.GDI32, "ChoosePixelFormat");
/* 139 */     public static final long DescribePixelFormat = APIUtil.apiGetFunctionAddress((FunctionProvider)GDI32.GDI32, "DescribePixelFormat");
/* 140 */     public static final long GetPixelFormat = APIUtil.apiGetFunctionAddress((FunctionProvider)GDI32.GDI32, "GetPixelFormat");
/* 141 */     public static final long SetPixelFormat = APIUtil.apiGetFunctionAddress((FunctionProvider)GDI32.GDI32, "SetPixelFormat");
/* 142 */     public static final long SwapBuffers = APIUtil.apiGetFunctionAddress((FunctionProvider)GDI32.GDI32, "SwapBuffers");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static SharedLibrary getLibrary() {
/* 148 */     return GDI32;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nChoosePixelFormat(long hdc, long pixelFormatDescriptor) {
/* 158 */     long __functionAddress = Functions.ChoosePixelFormat;
/* 159 */     if (Checks.CHECKS) {
/* 160 */       Checks.check(hdc);
/*     */     }
/* 162 */     return nChoosePixelFormat(hdc, pixelFormatDescriptor, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ChoosePixelFormat(@NativeType("HDC") long hdc, @NativeType("PIXELFORMATDESCRIPTOR const *") PIXELFORMATDESCRIPTOR pixelFormatDescriptor) {
/* 172 */     return nChoosePixelFormat(hdc, pixelFormatDescriptor.address());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nDescribePixelFormat(long hdc, int pixelFormat, int bytes, long pixelFormatDescriptor) {
/* 182 */     long __functionAddress = Functions.DescribePixelFormat;
/* 183 */     if (Checks.CHECKS) {
/* 184 */       Checks.check(hdc);
/*     */     }
/* 186 */     return nDescribePixelFormat(hdc, pixelFormat, bytes, pixelFormatDescriptor, __functionAddress);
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
/*     */   public static int DescribePixelFormat(@NativeType("HDC") long hdc, int pixelFormat, @NativeType("UINT") int bytes, @Nullable @NativeType("LPPIXELFORMATDESCRIPTOR") PIXELFORMATDESCRIPTOR pixelFormatDescriptor) {
/* 203 */     return nDescribePixelFormat(hdc, pixelFormat, bytes, MemoryUtil.memAddressSafe((Pointer)pixelFormatDescriptor));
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
/*     */   public static int DescribePixelFormat(@NativeType("HDC") long hdc, int pixelFormat, @Nullable @NativeType("LPPIXELFORMATDESCRIPTOR") PIXELFORMATDESCRIPTOR pixelFormatDescriptor) {
/* 218 */     return nDescribePixelFormat(hdc, pixelFormat, PIXELFORMATDESCRIPTOR.SIZEOF, MemoryUtil.memAddressSafe((Pointer)pixelFormatDescriptor));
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
/*     */   public static int GetPixelFormat(@NativeType("HDC") long hdc) {
/* 232 */     long __functionAddress = Functions.GetPixelFormat;
/* 233 */     if (Checks.CHECKS) {
/* 234 */       Checks.check(hdc);
/*     */     }
/* 236 */     return nGetPixelFormat(hdc, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nSetPixelFormat(long hdc, int pixelFormat, long pixelFormatDescriptor) {
/* 246 */     long __functionAddress = Functions.SetPixelFormat;
/* 247 */     if (Checks.CHECKS) {
/* 248 */       Checks.check(hdc);
/*     */     }
/* 250 */     return nSetPixelFormat(hdc, pixelFormat, pixelFormatDescriptor, __functionAddress);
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
/*     */   public static boolean SetPixelFormat(@NativeType("HDC") long hdc, int pixelFormat, @Nullable @NativeType("PIXELFORMATDESCRIPTOR const *") PIXELFORMATDESCRIPTOR pixelFormatDescriptor) {
/* 263 */     return (nSetPixelFormat(hdc, pixelFormat, MemoryUtil.memAddressSafe((Pointer)pixelFormatDescriptor)) != 0);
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
/*     */   public static boolean SwapBuffers(@NativeType("HDC") long dc) {
/* 279 */     long __functionAddress = Functions.SwapBuffers;
/* 280 */     if (Checks.CHECKS) {
/* 281 */       Checks.check(dc);
/*     */     }
/* 283 */     return (nSwapBuffers(dc, __functionAddress) != 0);
/*     */   }
/*     */   
/*     */   public static native int nChoosePixelFormat(long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native int nDescribePixelFormat(long paramLong1, int paramInt1, int paramInt2, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native int nGetPixelFormat(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native int nSetPixelFormat(long paramLong1, int paramInt, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native int nSwapBuffers(long paramLong1, long paramLong2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\GDI32.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */