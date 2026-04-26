/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.APIUtil;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.CustomBuffer;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ import org.lwjgl.system.MemoryUtil;
/*      */ import org.lwjgl.system.NativeType;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class CGL
/*      */ {
/*      */   public static final int kCGLPFAAllRenderers = 1;
/*      */   public static final int kCGLPFATripleBuffer = 3;
/*      */   public static final int kCGLPFADoubleBuffer = 5;
/*      */   public static final int kCGLPFAStereo = 6;
/*      */   public static final int kCGLPFAColorSize = 8;
/*      */   public static final int kCGLPFAAlphaSize = 11;
/*      */   public static final int kCGLPFADepthSize = 12;
/*      */   public static final int kCGLPFAStencilSize = 13;
/*      */   public static final int kCGLPFAMinimumPolicy = 51;
/*      */   public static final int kCGLPFAMaximumPolicy = 52;
/*      */   public static final int kCGLPFASampleBuffers = 55;
/*      */   public static final int kCGLPFASamples = 56;
/*      */   public static final int kCGLPFAColorFloat = 58;
/*      */   public static final int kCGLPFAMultisample = 59;
/*      */   public static final int kCGLPFASupersample = 60;
/*      */   public static final int kCGLPFASampleAlpha = 61;
/*      */   public static final int kCGLPFARendererID = 70;
/*      */   public static final int kCGLPFASingleRenderer = 71;
/*      */   public static final int kCGLPFANoRecovery = 72;
/*      */   public static final int kCGLPFAAccelerated = 73;
/*      */   public static final int kCGLPFAClosestPolicy = 74;
/*      */   public static final int kCGLPFABackingStore = 76;
/*      */   public static final int kCGLPFABackingVolatile = 77;
/*      */   public static final int kCGLPFADisplayMask = 84;
/*      */   public static final int kCGLPFAAllowOfflineRenderers = 96;
/*      */   public static final int kCGLPFAAcceleratedCompute = 97;
/*      */   public static final int kCGLPFAOpenGLProfile = 99;
/*      */   public static final int kCGLPFASupportsAutomaticGraphicsSwitching = 101;
/*      */   public static final int kCGLPFAVirtualScreenCount = 128;
/*      */   public static final int kCGLPFAAuxBuffers = 7;
/*      */   public static final int kCGLPFAAccumSize = 14;
/*      */   public static final int kCGLPFAOffScreen = 53;
/*      */   public static final int kCGLPFAAuxDepthStencil = 57;
/*      */   public static final int kCGLPFAWindow = 80;
/*      */   public static final int kCGLPFACompliant = 83;
/*      */   public static final int kCGLPFAPBuffer = 90;
/*      */   public static final int kCGLPFARemotePBuffer = 91;
/*      */   public static final int kCGLPFARobust = 75;
/*      */   public static final int kCGLPFAMPSafe = 78;
/*      */   public static final int kCGLPFAMultiScreen = 81;
/*      */   public static final int kCGLPFAFullScreen = 54;
/*      */   public static final int kCGLRPOffScreen = 53;
/*      */   public static final int kCGLRPRendererID = 70;
/*      */   public static final int kCGLRPAccelerated = 73;
/*      */   public static final int kCGLRPBackingStore = 76;
/*      */   public static final int kCGLRPWindow = 80;
/*      */   public static final int kCGLRPCompliant = 83;
/*      */   public static final int kCGLRPDisplayMask = 84;
/*      */   public static final int kCGLRPBufferModes = 100;
/*      */   public static final int kCGLRPColorModes = 103;
/*      */   public static final int kCGLRPAccumModes = 104;
/*      */   public static final int kCGLRPDepthModes = 105;
/*      */   public static final int kCGLRPStencilModes = 106;
/*      */   public static final int kCGLRPMaxAuxBuffers = 107;
/*      */   public static final int kCGLRPMaxSampleBuffers = 108;
/*      */   public static final int kCGLRPMaxSamples = 109;
/*      */   public static final int kCGLRPSampleModes = 110;
/*      */   public static final int kCGLRPSampleAlpha = 111;
/*      */   public static final int kCGLRPVideoMemory = 120;
/*      */   public static final int kCGLRPTextureMemory = 121;
/*      */   public static final int kCGLRPGPUVertProcCapable = 122;
/*      */   public static final int kCGLRPGPUFragProcCapable = 123;
/*      */   public static final int kCGLRPRendererCount = 128;
/*      */   public static final int kCGLRPOnline = 129;
/*      */   public static final int kCGLRPAcceleratedCompute = 130;
/*      */   public static final int kCGLRPVideoMemoryMegabytes = 131;
/*      */   public static final int kCGLRPTextureMemoryMegabytes = 132;
/*      */   public static final int kCGLRPRobust = 75;
/*      */   public static final int kCGLRPMPSafe = 78;
/*      */   public static final int kCGLRPMultiScreen = 81;
/*      */   public static final int kCGLRPFullScreen = 54;
/*      */   public static final int kCGLCESwapRectangle = 201;
/*      */   public static final int kCGLCESwapLimit = 203;
/*      */   public static final int kCGLCERasterization = 221;
/*      */   public static final int kCGLCEStateValidation = 301;
/*      */   public static final int kCGLCESurfaceBackingSize = 305;
/*      */   public static final int kCGLCEDisplayListOptimization = 307;
/*      */   public static final int kCGLCEMPEngine = 313;
/*      */   public static final int kCGLCPSwapRectangle = 200;
/*      */   public static final int kCGLCPSwapInterval = 222;
/*      */   public static final int kCGLCPDispatchTableSize = 224;
/*      */   public static final int kCGLCPClientStorage = 226;
/*      */   public static final int kCGLCPSurfaceTexture = 228;
/*      */   public static final int kCGLCPSurfaceOrder = 235;
/*      */   public static final int kCGLCPSurfaceOpacity = 236;
/*      */   public static final int kCGLCPSurfaceBackingSize = 304;
/*      */   public static final int kCGLCPSurfaceSurfaceVolatile = 306;
/*      */   public static final int kCGLCPReclaimResources = 308;
/*      */   public static final int kCGLCPCurrentRendererID = 309;
/*      */   public static final int kCGLCPGPUVertexProcessing = 310;
/*      */   public static final int kCGLCPGPUFragmentProcessing = 311;
/*      */   public static final int kCGLCPHasDrawable = 314;
/*      */   public static final int kCGLCPMPSwapsInFlight = 315;
/*      */   public static final int kCGLGOFormatCacheSize = 501;
/*      */   public static final int kCGLGOClearFormatCache = 502;
/*      */   public static final int kCGLGORetainRenderers = 503;
/*      */   public static final int kCGLGOResetLibrary = 504;
/*      */   public static final int kCGLGOUseErrorHandler = 505;
/*      */   public static final int kCGLGOUseBuildCache = 506;
/*      */   public static final int kCGLOGLPVersion_Legacy = 4096;
/*      */   public static final int kCGLOGLPVersion_3_2_Core = 12800;
/*      */   public static final int kCGLNoError = 0;
/*      */   public static final int kCGLBadAttribute = 10000;
/*      */   public static final int kCGLBadProperty = 10001;
/*      */   public static final int kCGLBadPixelFormat = 10002;
/*      */   public static final int kCGLBadRendererInfo = 10003;
/*      */   public static final int kCGLBadContext = 10004;
/*      */   public static final int kCGLBadDrawable = 10005;
/*      */   public static final int kCGLBadDisplay = 10006;
/*      */   public static final int kCGLBadState = 10007;
/*      */   public static final int kCGLBadValue = 10008;
/*      */   public static final int kCGLBadMatch = 10009;
/*      */   public static final int kCGLBadEnumeration = 10010;
/*      */   public static final int kCGLBadOffScreen = 10011;
/*      */   public static final int kCGLBadFullScreen = 10012;
/*      */   public static final int kCGLBadWindow = 10013;
/*      */   public static final int kCGLBadAddress = 10014;
/*      */   public static final int kCGLBadCodeModule = 10015;
/*      */   public static final int kCGLBadAlloc = 10016;
/*      */   public static final int kCGLBadConnection = 10017;
/*      */   public static final int kCGLMonoscopicBit = 1;
/*      */   public static final int kCGLStereoscopicBit = 2;
/*      */   public static final int kCGLSingleBufferBit = 4;
/*      */   public static final int kCGLDoubleBufferBit = 8;
/*      */   public static final int kCGLTripleBufferBit = 16;
/*      */   public static final int kCGL0Bit = 1;
/*      */   public static final int kCGL1Bit = 2;
/*      */   public static final int kCGL2Bit = 4;
/*      */   public static final int kCGL3Bit = 8;
/*      */   public static final int kCGL4Bit = 16;
/*      */   public static final int kCGL5Bit = 32;
/*      */   public static final int kCGL6Bit = 64;
/*      */   public static final int kCGL8Bit = 128;
/*      */   public static final int kCGL10Bit = 256;
/*      */   public static final int kCGL12Bit = 512;
/*      */   public static final int kCGL16Bit = 1024;
/*      */   public static final int kCGL24Bit = 2048;
/*      */   public static final int kCGL32Bit = 4096;
/*      */   public static final int kCGL48Bit = 8192;
/*      */   public static final int kCGL64Bit = 16384;
/*      */   public static final int kCGL96Bit = 32768;
/*      */   public static final int kCGL128Bit = 65536;
/*      */   public static final int kCGLRGB444Bit = 64;
/*      */   public static final int kCGLARGB4444Bit = 128;
/*      */   public static final int kCGLRGB444A8Bit = 256;
/*      */   public static final int kCGLRGB555Bit = 512;
/*      */   public static final int kCGLARGB1555Bit = 1024;
/*      */   public static final int kCGLRGB555A8Bit = 2048;
/*      */   public static final int kCGLRGB565Bit = 4096;
/*      */   public static final int kCGLRGB565A8Bit = 8192;
/*      */   public static final int kCGLRGB888Bit = 16384;
/*      */   public static final int kCGLARGB8888Bit = 32768;
/*      */   public static final int kCGLRGB888A8Bit = 65536;
/*      */   public static final int kCGLRGB101010Bit = 131072;
/*      */   public static final int kCGLARGB2101010Bit = 262144;
/*      */   public static final int kCGLRGB101010_A8Bit = 524288;
/*      */   public static final int kCGLRGB121212Bit = 1048576;
/*      */   public static final int kCGLARGB12121212Bit = 2097152;
/*      */   public static final int kCGLRGB161616Bit = 4194304;
/*      */   public static final int kCGLRGBA16161616Bit = 8388608;
/*      */   public static final int kCGLRGBFloat64Bit = 16777216;
/*      */   public static final int kCGLRGBAFloat64Bit = 33554432;
/*      */   public static final int kCGLRGBFloat128Bit = 67108864;
/*      */   public static final int kCGLRGBAFloat128Bit = 134217728;
/*      */   public static final int kCGLRGBFloat256Bit = 268435456;
/*      */   public static final int kCGLRGBAFloat256Bit = 536870912;
/*      */   public static final int kCGLSupersampleBit = 1;
/*      */   public static final int kCGLMultisampleBit = 2;
/*      */   
/*      */   protected CGL() {
/*  227 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final class Functions
/*      */   {
/*  237 */     public static final long GetCurrentContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetCurrentContext");
/*  238 */     public static final long SetCurrentContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLSetCurrentContext");
/*  239 */     public static final long GetShareGroup = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetShareGroup");
/*  240 */     public static final long ChoosePixelFormat = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLChoosePixelFormat");
/*  241 */     public static final long DestroyPixelFormat = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLDestroyPixelFormat");
/*  242 */     public static final long DescribePixelFormat = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLDescribePixelFormat");
/*  243 */     public static final long ReleasePixelFormat = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLReleasePixelFormat");
/*  244 */     public static final long RetainPixelFormat = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLRetainPixelFormat");
/*  245 */     public static final long GetPixelFormatRetainCount = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetPixelFormatRetainCount");
/*  246 */     public static final long QueryRendererInfo = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLQueryRendererInfo");
/*  247 */     public static final long DestroyRendererInfo = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLDestroyRendererInfo");
/*  248 */     public static final long DescribeRenderer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLDescribeRenderer");
/*  249 */     public static final long CreateContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLCreateContext");
/*  250 */     public static final long DestroyContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLDestroyContext");
/*  251 */     public static final long CopyContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLCopyContext");
/*  252 */     public static final long RetainContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLRetainContext");
/*  253 */     public static final long ReleaseContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLReleaseContext");
/*  254 */     public static final long GetContextRetainCount = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetContextRetainCount");
/*  255 */     public static final long GetPixelFormat = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetPixelFormat");
/*  256 */     public static final long CreatePBuffer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLCreatePBuffer");
/*  257 */     public static final long DestroyPBuffer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLDestroyPBuffer");
/*  258 */     public static final long DescribePBuffer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLDescribePBuffer");
/*  259 */     public static final long TexImagePBuffer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLTexImagePBuffer");
/*  260 */     public static final long RetainPBuffer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLRetainPBuffer");
/*  261 */     public static final long ReleasePBuffer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLReleasePBuffer");
/*  262 */     public static final long GetPBufferRetainCount = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetPBufferRetainCount");
/*  263 */     public static final long SetOffScreen = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLSetOffScreen");
/*  264 */     public static final long GetOffScreen = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetOffScreen");
/*  265 */     public static final long SetFullScreen = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLSetFullScreen");
/*  266 */     public static final long SetFullScreenOnDisplay = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLSetFullScreenOnDisplay");
/*  267 */     public static final long SetPBuffer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLSetPBuffer");
/*  268 */     public static final long GetPBuffer = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetPBuffer");
/*  269 */     public static final long ClearDrawable = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLClearDrawable");
/*  270 */     public static final long FlushDrawable = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLFlushDrawable");
/*  271 */     public static final long Enable = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLEnable");
/*  272 */     public static final long Disable = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLDisable");
/*  273 */     public static final long IsEnabled = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLIsEnabled");
/*  274 */     public static final long SetParameter = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLSetParameter");
/*  275 */     public static final long GetParameter = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetParameter");
/*  276 */     public static final long SetVirtualScreen = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLSetVirtualScreen");
/*  277 */     public static final long GetVirtualScreen = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetVirtualScreen");
/*  278 */     public static final long UpdateContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLUpdateContext");
/*  279 */     public static final long SetGlobalOption = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLSetGlobalOption");
/*  280 */     public static final long GetGlobalOption = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetGlobalOption");
/*  281 */     public static final long LockContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLLockContext");
/*  282 */     public static final long UnlockContext = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLUnlockContext");
/*  283 */     public static final long GetVersion = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLGetVersion");
/*  284 */     public static final long ErrorString = APIUtil.apiGetFunctionAddress(GL.getFunctionProvider(), "CGLErrorString");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLContextObj")
/*      */   public static long CGLGetCurrentContext() {
/*  293 */     long __functionAddress = Functions.GetCurrentContext;
/*  294 */     return JNI.callP(__functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetCurrentContext(@NativeType("CGLContextObj") long context) {
/*  313 */     long __functionAddress = Functions.SetCurrentContext;
/*  314 */     return JNI.callPI(context, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLShareGroupObj")
/*      */   public static long CGLGetShareGroup(@NativeType("CGLContextObj") long ctx) {
/*  326 */     long __functionAddress = Functions.GetShareGroup;
/*  327 */     if (Checks.CHECKS) {
/*  328 */       Checks.check(ctx);
/*      */     }
/*  330 */     return JNI.callPP(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLChoosePixelFormat(long attribs, long pix, long npix) {
/*  337 */     long __functionAddress = Functions.ChoosePixelFormat;
/*  338 */     return JNI.callPPPI(attribs, pix, npix, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLChoosePixelFormat(@NativeType("CGLPixelFormatAttribute const *") IntBuffer attribs, @NativeType("CGLPixelFormatObj *") PointerBuffer pix, @NativeType("GLint *") IntBuffer npix) {
/*  354 */     if (Checks.CHECKS) {
/*  355 */       Checks.checkNT(attribs);
/*  356 */       Checks.check((CustomBuffer)pix, 1);
/*  357 */       Checks.check(npix, 1);
/*      */     } 
/*  359 */     return nCGLChoosePixelFormat(MemoryUtil.memAddress(attribs), MemoryUtil.memAddress((CustomBuffer)pix), MemoryUtil.memAddress(npix));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDestroyPixelFormat(@NativeType("CGLPixelFormatObj") long pix) {
/*  371 */     long __functionAddress = Functions.DestroyPixelFormat;
/*  372 */     if (Checks.CHECKS) {
/*  373 */       Checks.check(pix);
/*      */     }
/*  375 */     return JNI.callPI(pix, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLDescribePixelFormat(long pix, int pix_num, int attrib, long value) {
/*  382 */     long __functionAddress = Functions.DescribePixelFormat;
/*  383 */     if (Checks.CHECKS) {
/*  384 */       Checks.check(pix);
/*      */     }
/*  386 */     return JNI.callPPI(pix, pix_num, attrib, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDescribePixelFormat(@NativeType("CGLPixelFormatObj") long pix, @NativeType("GLint") int pix_num, @NativeType("CGLPixelFormatAttribute") int attrib, @NativeType("GLint *") IntBuffer value) {
/*  399 */     if (Checks.CHECKS) {
/*  400 */       Checks.check(value, 1);
/*      */     }
/*  402 */     return nCGLDescribePixelFormat(pix, pix_num, attrib, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void CGLReleasePixelFormat(@NativeType("CGLPixelFormatObj") long pix) {
/*  418 */     long __functionAddress = Functions.ReleasePixelFormat;
/*  419 */     if (Checks.CHECKS) {
/*  420 */       Checks.check(pix);
/*      */     }
/*  422 */     JNI.callPV(pix, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLPixelFormatObj")
/*      */   public static long CGLRetainPixelFormat(@NativeType("CGLPixelFormatObj") long pix) {
/*  437 */     long __functionAddress = Functions.RetainPixelFormat;
/*  438 */     if (Checks.CHECKS) {
/*  439 */       Checks.check(pix);
/*      */     }
/*  441 */     return JNI.callPP(pix, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLuint")
/*      */   public static int CGLGetPixelFormatRetainCount(@NativeType("CGLPixelFormatObj") long pix) {
/*  453 */     long __functionAddress = Functions.GetPixelFormatRetainCount;
/*  454 */     if (Checks.CHECKS) {
/*  455 */       Checks.check(pix);
/*      */     }
/*  457 */     return JNI.callPI(pix, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLQueryRendererInfo(int display_mask, long rend, long nrend) {
/*  464 */     long __functionAddress = Functions.QueryRendererInfo;
/*  465 */     return JNI.callPPI(display_mask, rend, nrend, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLQueryRendererInfo(@NativeType("GLuint") int display_mask, @NativeType("CGLRendererInfoObj *") PointerBuffer rend, @NativeType("GLint *") IntBuffer nrend) {
/*  482 */     if (Checks.CHECKS) {
/*  483 */       Checks.check((CustomBuffer)rend, 1);
/*  484 */       Checks.check(nrend, 1);
/*      */     } 
/*  486 */     return nCGLQueryRendererInfo(display_mask, MemoryUtil.memAddress((CustomBuffer)rend), MemoryUtil.memAddress(nrend));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDestroyRendererInfo(@NativeType("CGLRendererInfoObj") long rend) {
/*  498 */     long __functionAddress = Functions.DestroyRendererInfo;
/*  499 */     if (Checks.CHECKS) {
/*  500 */       Checks.check(rend);
/*      */     }
/*  502 */     return JNI.callPI(rend, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLDescribeRenderer(long rend, int rend_num, int prop, long value) {
/*  509 */     long __functionAddress = Functions.DescribeRenderer;
/*  510 */     if (Checks.CHECKS) {
/*  511 */       Checks.check(rend);
/*      */     }
/*  513 */     return JNI.callPPI(rend, rend_num, prop, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDescribeRenderer(@NativeType("CGLRendererInfoObj") long rend, @NativeType("GLint") int rend_num, @NativeType("CGLRendererProperty") int prop, @NativeType("GLint *") IntBuffer value) {
/*  530 */     if (Checks.CHECKS) {
/*  531 */       Checks.check(value, 1);
/*      */     }
/*  533 */     return nCGLDescribeRenderer(rend, rend_num, prop, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLCreateContext(long pix, long share, long ctx) {
/*  540 */     long __functionAddress = Functions.CreateContext;
/*  541 */     if (Checks.CHECKS) {
/*  542 */       Checks.check(pix);
/*      */     }
/*  544 */     return JNI.callPPPI(pix, share, ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLCreateContext(@NativeType("CGLPixelFormatObj") long pix, @NativeType("CGLContextObj") long share, @NativeType("CGLContextObj *") PointerBuffer ctx) {
/*  559 */     if (Checks.CHECKS) {
/*  560 */       Checks.check((CustomBuffer)ctx, 1);
/*      */     }
/*  562 */     return nCGLCreateContext(pix, share, MemoryUtil.memAddress((CustomBuffer)ctx));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDestroyContext(@NativeType("CGLContextObj") long ctx) {
/*  578 */     long __functionAddress = Functions.DestroyContext;
/*  579 */     if (Checks.CHECKS) {
/*  580 */       Checks.check(ctx);
/*      */     }
/*  582 */     return JNI.callPI(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLCopyContext(@NativeType("CGLContextObj") long src, @NativeType("CGLContextObj") long dst, @NativeType("GLbitfield") int mask) {
/*  598 */     long __functionAddress = Functions.CopyContext;
/*  599 */     if (Checks.CHECKS) {
/*  600 */       Checks.check(src);
/*  601 */       Checks.check(dst);
/*      */     } 
/*  603 */     return JNI.callPPI(src, dst, mask, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLContextObj")
/*      */   public static long CGLRetainContext(@NativeType("CGLContextObj") long ctx) {
/*  620 */     long __functionAddress = Functions.RetainContext;
/*  621 */     if (Checks.CHECKS) {
/*  622 */       Checks.check(ctx);
/*      */     }
/*  624 */     return JNI.callPP(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void CGLReleaseContext(@NativeType("CGLContextObj") long ctx) {
/*  642 */     long __functionAddress = Functions.ReleaseContext;
/*  643 */     if (Checks.CHECKS) {
/*  644 */       Checks.check(ctx);
/*      */     }
/*  646 */     JNI.callPV(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLuint")
/*      */   public static int CGLGetContextRetainCount(@NativeType("CGLContextObj") long ctx) {
/*  658 */     long __functionAddress = Functions.GetContextRetainCount;
/*  659 */     if (Checks.CHECKS) {
/*  660 */       Checks.check(ctx);
/*      */     }
/*  662 */     return JNI.callPI(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLPixelFormatObj")
/*      */   public static long CGLGetPixelFormat(@NativeType("CGLContextObj") long ctx) {
/*  677 */     long __functionAddress = Functions.GetPixelFormat;
/*  678 */     if (Checks.CHECKS) {
/*  679 */       Checks.check(ctx);
/*      */     }
/*  681 */     return JNI.callPP(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLCreatePBuffer(int width, int height, int target, int internalFormat, int max_level, long pbuffer) {
/*  688 */     long __functionAddress = Functions.CreatePBuffer;
/*  689 */     return JNI.callPI(width, height, target, internalFormat, max_level, pbuffer, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLCreatePBuffer(@NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int target, @NativeType("GLenum") int internalFormat, @NativeType("GLint") int max_level, @NativeType("CGLPBufferObj *") PointerBuffer pbuffer) {
/*  722 */     if (Checks.CHECKS) {
/*  723 */       Checks.check((CustomBuffer)pbuffer, 1);
/*      */     }
/*  725 */     return nCGLCreatePBuffer(width, height, target, internalFormat, max_level, MemoryUtil.memAddress((CustomBuffer)pbuffer));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDestroyPBuffer(@NativeType("CGLPBufferObj") long pbuffer) {
/*  741 */     long __functionAddress = Functions.DestroyPBuffer;
/*  742 */     if (Checks.CHECKS) {
/*  743 */       Checks.check(pbuffer);
/*      */     }
/*  745 */     return JNI.callPI(pbuffer, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLDescribePBuffer(long obj, long width, long height, long target, long internalFormat, long mipmap) {
/*  752 */     long __functionAddress = Functions.DescribePBuffer;
/*  753 */     if (Checks.CHECKS) {
/*  754 */       Checks.check(obj);
/*      */     }
/*  756 */     return JNI.callPPPPPPI(obj, width, height, target, internalFormat, mipmap, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDescribePBuffer(@NativeType("CGLPBufferObj") long obj, @NativeType("GLsizei *") IntBuffer width, @NativeType("GLsizei *") IntBuffer height, @NativeType("GLenum *") IntBuffer target, @NativeType("GLenum *") IntBuffer internalFormat, @NativeType("GLint *") IntBuffer mipmap) {
/*  777 */     if (Checks.CHECKS) {
/*  778 */       Checks.check(width, 1);
/*  779 */       Checks.check(height, 1);
/*  780 */       Checks.check(target, 1);
/*  781 */       Checks.check(internalFormat, 1);
/*  782 */       Checks.check(mipmap, 1);
/*      */     } 
/*  784 */     return nCGLDescribePBuffer(obj, MemoryUtil.memAddress(width), MemoryUtil.memAddress(height), MemoryUtil.memAddress(target), MemoryUtil.memAddress(internalFormat), MemoryUtil.memAddress(mipmap));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLTexImagePBuffer(@NativeType("CGLContextObj") long ctx, @NativeType("CGLPBufferObj") long pbuffer, @NativeType("GLenum") int source) {
/*  822 */     long __functionAddress = Functions.TexImagePBuffer;
/*  823 */     if (Checks.CHECKS) {
/*  824 */       Checks.check(ctx);
/*  825 */       Checks.check(pbuffer);
/*      */     } 
/*  827 */     return JNI.callPPI(ctx, pbuffer, source, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLPBufferObj")
/*      */   public static long CGLRetainPBuffer(@NativeType("CGLPBufferObj") long pbuffer) {
/*  844 */     long __functionAddress = Functions.RetainPBuffer;
/*  845 */     if (Checks.CHECKS) {
/*  846 */       Checks.check(pbuffer);
/*      */     }
/*  848 */     return JNI.callPP(pbuffer, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void CGLReleasePBuffer(@NativeType("CGLPBufferObj") long pbuffer) {
/*  863 */     long __functionAddress = Functions.ReleasePBuffer;
/*  864 */     if (Checks.CHECKS) {
/*  865 */       Checks.check(pbuffer);
/*      */     }
/*  867 */     JNI.callPV(pbuffer, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLuint")
/*      */   public static int CGLGetPBufferRetainCount(@NativeType("CGLPBufferObj") long pbuffer) {
/*  881 */     long __functionAddress = Functions.GetPBufferRetainCount;
/*  882 */     if (Checks.CHECKS) {
/*  883 */       Checks.check(pbuffer);
/*      */     }
/*  885 */     return JNI.callPI(pbuffer, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLSetOffScreen(long ctx, int width, int height, int rowbytes, long baseaddr) {
/*  892 */     long __functionAddress = Functions.SetOffScreen;
/*  893 */     if (Checks.CHECKS) {
/*  894 */       Checks.check(ctx);
/*      */     }
/*  896 */     return JNI.callPPI(ctx, width, height, rowbytes, baseaddr, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetOffScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int rowbytes, @NativeType("void *") ByteBuffer baseaddr) {
/*  923 */     if (Checks.CHECKS) {
/*  924 */       Checks.check(baseaddr, rowbytes * height);
/*      */     }
/*  926 */     return nCGLSetOffScreen(ctx, width, height, rowbytes, MemoryUtil.memAddress(baseaddr));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLGetOffScreen(long ctx, long width, long height, long rowbytes, long baseaddr) {
/*  933 */     long __functionAddress = Functions.GetOffScreen;
/*  934 */     if (Checks.CHECKS) {
/*  935 */       Checks.check(ctx);
/*      */     }
/*  937 */     return JNI.callPPPPPI(ctx, width, height, rowbytes, baseaddr, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetOffScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLsizei *") IntBuffer width, @NativeType("GLsizei *") IntBuffer height, @NativeType("GLint *") IntBuffer rowbytes, @NativeType("void **") PointerBuffer baseaddr) {
/*  957 */     if (Checks.CHECKS) {
/*  958 */       Checks.check(width, 1);
/*  959 */       Checks.check(height, 1);
/*  960 */       Checks.check(rowbytes, 1);
/*  961 */       Checks.check((CustomBuffer)baseaddr, 1);
/*      */     } 
/*  963 */     return nCGLGetOffScreen(ctx, MemoryUtil.memAddress(width), MemoryUtil.memAddress(height), MemoryUtil.memAddress(rowbytes), MemoryUtil.memAddress((CustomBuffer)baseaddr));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetFullScreen(@NativeType("CGLContextObj") long ctx) {
/*  986 */     long __functionAddress = Functions.SetFullScreen;
/*  987 */     if (Checks.CHECKS) {
/*  988 */       Checks.check(ctx);
/*      */     }
/*  990 */     return JNI.callPI(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetFullScreenOnDisplay(@NativeType("CGLContextObj") long ctx, @NativeType("GLuint") int display_mask) {
/* 1020 */     long __functionAddress = Functions.SetFullScreenOnDisplay;
/* 1021 */     if (Checks.CHECKS) {
/* 1022 */       Checks.check(ctx);
/*      */     }
/* 1024 */     return JNI.callPI(ctx, display_mask, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetPBuffer(@NativeType("CGLContextObj") long ctx, @NativeType("CGLPBufferObj") long pbuffer, @NativeType("GLenum") int face, @NativeType("GLint") int level, @NativeType("GLint") int screen) {
/* 1064 */     long __functionAddress = Functions.SetPBuffer;
/* 1065 */     if (Checks.CHECKS) {
/* 1066 */       Checks.check(ctx);
/* 1067 */       Checks.check(pbuffer);
/*      */     } 
/* 1069 */     return JNI.callPPI(ctx, pbuffer, face, level, screen, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLGetPBuffer(long ctx, long pbuffer, long face, long level, long screen) {
/* 1076 */     long __functionAddress = Functions.GetPBuffer;
/* 1077 */     if (Checks.CHECKS) {
/* 1078 */       Checks.check(ctx);
/*      */     }
/* 1080 */     return JNI.callPPPPPI(ctx, pbuffer, face, level, screen, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetPBuffer(@NativeType("CGLContextObj") long ctx, @NativeType("CGLPBufferObj *") PointerBuffer pbuffer, @NativeType("GLenum *") IntBuffer face, @NativeType("GLint *") IntBuffer level, @NativeType("GLint *") IntBuffer screen) {
/* 1097 */     if (Checks.CHECKS) {
/* 1098 */       Checks.check((CustomBuffer)pbuffer, 1);
/* 1099 */       Checks.check(face, 1);
/* 1100 */       Checks.check(level, 1);
/* 1101 */       Checks.check(screen, 1);
/*      */     } 
/* 1103 */     return nCGLGetPBuffer(ctx, MemoryUtil.memAddress((CustomBuffer)pbuffer), MemoryUtil.memAddress(face), MemoryUtil.memAddress(level), MemoryUtil.memAddress(screen));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLClearDrawable(@NativeType("CGLContextObj") long ctx) {
/* 1115 */     long __functionAddress = Functions.ClearDrawable;
/* 1116 */     if (Checks.CHECKS) {
/* 1117 */       Checks.check(ctx);
/*      */     }
/* 1119 */     return JNI.callPI(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLFlushDrawable(@NativeType("CGLContextObj") long ctx) {
/* 1140 */     long __functionAddress = Functions.FlushDrawable;
/* 1141 */     if (Checks.CHECKS) {
/* 1142 */       Checks.check(ctx);
/*      */     }
/* 1144 */     return JNI.callPI(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLEnable(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextEnable") int pname) {
/* 1157 */     long __functionAddress = Functions.Enable;
/* 1158 */     if (Checks.CHECKS) {
/* 1159 */       Checks.check(ctx);
/*      */     }
/* 1161 */     return JNI.callPI(ctx, pname, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDisable(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextEnable") int pname) {
/* 1174 */     long __functionAddress = Functions.Disable;
/* 1175 */     if (Checks.CHECKS) {
/* 1176 */       Checks.check(ctx);
/*      */     }
/* 1178 */     return JNI.callPI(ctx, pname, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLIsEnabled(long ctx, int pname, long enable) {
/* 1185 */     long __functionAddress = Functions.IsEnabled;
/* 1186 */     if (Checks.CHECKS) {
/* 1187 */       Checks.check(ctx);
/*      */     }
/* 1189 */     return JNI.callPPI(ctx, pname, enable, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLIsEnabled(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextEnable") int pname, @NativeType("GLint *") IntBuffer enable) {
/* 1201 */     if (Checks.CHECKS) {
/* 1202 */       Checks.check(enable, 1);
/*      */     }
/* 1204 */     return nCGLIsEnabled(ctx, pname, MemoryUtil.memAddress(enable));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLSetParameter(long ctx, int pname, long params) {
/* 1211 */     long __functionAddress = Functions.SetParameter;
/* 1212 */     if (Checks.CHECKS) {
/* 1213 */       Checks.check(ctx);
/*      */     }
/* 1215 */     return JNI.callPPI(ctx, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetParameter(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextParameter") int pname, @NativeType("GLint const *") IntBuffer params) {
/* 1227 */     if (Checks.CHECKS) {
/* 1228 */       Checks.check(params, 1);
/*      */     }
/* 1230 */     return nCGLSetParameter(ctx, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetParameter(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextParameter") int pname, @NativeType("GLint const *") int param) {
/* 1241 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1243 */       IntBuffer params = stack.ints(param);
/* 1244 */       return nCGLSetParameter(ctx, pname, MemoryUtil.memAddress(params));
/*      */     } finally {
/* 1246 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLGetParameter(long ctx, int pname, long params) {
/* 1254 */     long __functionAddress = Functions.GetParameter;
/* 1255 */     if (Checks.CHECKS) {
/* 1256 */       Checks.check(ctx);
/*      */     }
/* 1258 */     return JNI.callPPI(ctx, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetParameter(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextParameter") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1270 */     if (Checks.CHECKS) {
/* 1271 */       Checks.check(params, 1);
/*      */     }
/* 1273 */     return nCGLGetParameter(ctx, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetVirtualScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLint") int screen) {
/* 1293 */     long __functionAddress = Functions.SetVirtualScreen;
/* 1294 */     if (Checks.CHECKS) {
/* 1295 */       Checks.check(ctx);
/*      */     }
/* 1297 */     return JNI.callPI(ctx, screen, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLGetVirtualScreen(long ctx, long screen) {
/* 1304 */     long __functionAddress = Functions.GetVirtualScreen;
/* 1305 */     if (Checks.CHECKS) {
/* 1306 */       Checks.check(ctx);
/*      */     }
/* 1308 */     return JNI.callPPI(ctx, screen, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetVirtualScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLint *") IntBuffer screen) {
/* 1323 */     if (Checks.CHECKS) {
/* 1324 */       Checks.check(screen, 1);
/*      */     }
/* 1326 */     return nCGLGetVirtualScreen(ctx, MemoryUtil.memAddress(screen));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLUpdateContext(@NativeType("CGLContextObj") long ctx) {
/* 1338 */     long __functionAddress = Functions.UpdateContext;
/* 1339 */     if (Checks.CHECKS) {
/* 1340 */       Checks.check(ctx);
/*      */     }
/* 1342 */     return JNI.callPI(ctx, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLSetGlobalOption(int pname, long params) {
/* 1349 */     long __functionAddress = Functions.SetGlobalOption;
/* 1350 */     return JNI.callPI(pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetGlobalOption(@NativeType("CGLGlobalOption") int pname, @NativeType("GLint const *") IntBuffer params) {
/* 1361 */     if (Checks.CHECKS) {
/* 1362 */       Checks.check(params, 1);
/*      */     }
/* 1364 */     return nCGLSetGlobalOption(pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetGlobalOption(@NativeType("CGLGlobalOption") int pname, @NativeType("GLint const *") int param) {
/* 1374 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1376 */       IntBuffer params = stack.ints(param);
/* 1377 */       return nCGLSetGlobalOption(pname, MemoryUtil.memAddress(params));
/*      */     } finally {
/* 1379 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nCGLGetGlobalOption(int pname, long params) {
/* 1387 */     long __functionAddress = Functions.GetGlobalOption;
/* 1388 */     return JNI.callPI(pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetGlobalOption(@NativeType("CGLGlobalOption") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1399 */     if (Checks.CHECKS) {
/* 1400 */       Checks.check(params, 1);
/*      */     }
/* 1402 */     return nCGLGetGlobalOption(pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLLockContext(@NativeType("CGLContextObj") long context) {
/* 1423 */     long __functionAddress = Functions.LockContext;
/* 1424 */     if (Checks.CHECKS) {
/* 1425 */       Checks.check(context);
/*      */     }
/* 1427 */     return JNI.callPI(context, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLUnlockContext(@NativeType("CGLContextObj") long context) {
/* 1439 */     long __functionAddress = Functions.UnlockContext;
/* 1440 */     if (Checks.CHECKS) {
/* 1441 */       Checks.check(context);
/*      */     }
/* 1443 */     return JNI.callPI(context, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nCGLGetVersion(long majorvers, long minorvers) {
/* 1450 */     long __functionAddress = Functions.GetVersion;
/* 1451 */     JNI.callPPV(majorvers, minorvers, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void CGLGetVersion(@NativeType("GLint *") IntBuffer majorvers, @NativeType("GLint *") IntBuffer minorvers) {
/* 1461 */     if (Checks.CHECKS) {
/* 1462 */       Checks.check(majorvers, 1);
/* 1463 */       Checks.check(minorvers, 1);
/*      */     } 
/* 1465 */     nCGLGetVersion(MemoryUtil.memAddress(majorvers), MemoryUtil.memAddress(minorvers));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long nCGLErrorString(int error) {
/* 1472 */     long __functionAddress = Functions.ErrorString;
/* 1473 */     return JNI.callP(error, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("char const *")
/*      */   public static String CGLErrorString(@NativeType("CGLError") int error) {
/* 1484 */     long __result = nCGLErrorString(error);
/* 1485 */     return MemoryUtil.memASCIISafe(__result);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLChoosePixelFormat(@NativeType("CGLPixelFormatAttribute const *") int[] attribs, @NativeType("CGLPixelFormatObj *") PointerBuffer pix, @NativeType("GLint *") int[] npix) {
/* 1491 */     long __functionAddress = Functions.ChoosePixelFormat;
/* 1492 */     if (Checks.CHECKS) {
/* 1493 */       Checks.checkNT(attribs);
/* 1494 */       Checks.check((CustomBuffer)pix, 1);
/* 1495 */       Checks.check(npix, 1);
/*      */     } 
/* 1497 */     return JNI.callPPPI(attribs, MemoryUtil.memAddress((CustomBuffer)pix), npix, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDescribePixelFormat(@NativeType("CGLPixelFormatObj") long pix, @NativeType("GLint") int pix_num, @NativeType("CGLPixelFormatAttribute") int attrib, @NativeType("GLint *") int[] value) {
/* 1503 */     long __functionAddress = Functions.DescribePixelFormat;
/* 1504 */     if (Checks.CHECKS) {
/* 1505 */       Checks.check(pix);
/* 1506 */       Checks.check(value, 1);
/*      */     } 
/* 1508 */     return JNI.callPPI(pix, pix_num, attrib, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLQueryRendererInfo(@NativeType("GLuint") int display_mask, @NativeType("CGLRendererInfoObj *") PointerBuffer rend, @NativeType("GLint *") int[] nrend) {
/* 1514 */     long __functionAddress = Functions.QueryRendererInfo;
/* 1515 */     if (Checks.CHECKS) {
/* 1516 */       Checks.check((CustomBuffer)rend, 1);
/* 1517 */       Checks.check(nrend, 1);
/*      */     } 
/* 1519 */     return JNI.callPPI(display_mask, MemoryUtil.memAddress((CustomBuffer)rend), nrend, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDescribeRenderer(@NativeType("CGLRendererInfoObj") long rend, @NativeType("GLint") int rend_num, @NativeType("CGLRendererProperty") int prop, @NativeType("GLint *") int[] value) {
/* 1525 */     long __functionAddress = Functions.DescribeRenderer;
/* 1526 */     if (Checks.CHECKS) {
/* 1527 */       Checks.check(rend);
/* 1528 */       Checks.check(value, 1);
/*      */     } 
/* 1530 */     return JNI.callPPI(rend, rend_num, prop, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLDescribePBuffer(@NativeType("CGLPBufferObj") long obj, @NativeType("GLsizei *") int[] width, @NativeType("GLsizei *") int[] height, @NativeType("GLenum *") int[] target, @NativeType("GLenum *") int[] internalFormat, @NativeType("GLint *") int[] mipmap) {
/* 1536 */     long __functionAddress = Functions.DescribePBuffer;
/* 1537 */     if (Checks.CHECKS) {
/* 1538 */       Checks.check(obj);
/* 1539 */       Checks.check(width, 1);
/* 1540 */       Checks.check(height, 1);
/* 1541 */       Checks.check(target, 1);
/* 1542 */       Checks.check(internalFormat, 1);
/* 1543 */       Checks.check(mipmap, 1);
/*      */     } 
/* 1545 */     return JNI.callPPPPPPI(obj, width, height, target, internalFormat, mipmap, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetOffScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLsizei *") int[] width, @NativeType("GLsizei *") int[] height, @NativeType("GLint *") int[] rowbytes, @NativeType("void **") PointerBuffer baseaddr) {
/* 1551 */     long __functionAddress = Functions.GetOffScreen;
/* 1552 */     if (Checks.CHECKS) {
/* 1553 */       Checks.check(ctx);
/* 1554 */       Checks.check(width, 1);
/* 1555 */       Checks.check(height, 1);
/* 1556 */       Checks.check(rowbytes, 1);
/* 1557 */       Checks.check((CustomBuffer)baseaddr, 1);
/*      */     } 
/* 1559 */     return JNI.callPPPPPI(ctx, width, height, rowbytes, MemoryUtil.memAddress((CustomBuffer)baseaddr), __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetPBuffer(@NativeType("CGLContextObj") long ctx, @NativeType("CGLPBufferObj *") PointerBuffer pbuffer, @NativeType("GLenum *") int[] face, @NativeType("GLint *") int[] level, @NativeType("GLint *") int[] screen) {
/* 1565 */     long __functionAddress = Functions.GetPBuffer;
/* 1566 */     if (Checks.CHECKS) {
/* 1567 */       Checks.check(ctx);
/* 1568 */       Checks.check((CustomBuffer)pbuffer, 1);
/* 1569 */       Checks.check(face, 1);
/* 1570 */       Checks.check(level, 1);
/* 1571 */       Checks.check(screen, 1);
/*      */     } 
/* 1573 */     return JNI.callPPPPPI(ctx, MemoryUtil.memAddress((CustomBuffer)pbuffer), face, level, screen, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLIsEnabled(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextEnable") int pname, @NativeType("GLint *") int[] enable) {
/* 1579 */     long __functionAddress = Functions.IsEnabled;
/* 1580 */     if (Checks.CHECKS) {
/* 1581 */       Checks.check(ctx);
/* 1582 */       Checks.check(enable, 1);
/*      */     } 
/* 1584 */     return JNI.callPPI(ctx, pname, enable, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetParameter(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextParameter") int pname, @NativeType("GLint const *") int[] params) {
/* 1590 */     long __functionAddress = Functions.SetParameter;
/* 1591 */     if (Checks.CHECKS) {
/* 1592 */       Checks.check(ctx);
/* 1593 */       Checks.check(params, 1);
/*      */     } 
/* 1595 */     return JNI.callPPI(ctx, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetParameter(@NativeType("CGLContextObj") long ctx, @NativeType("CGLContextParameter") int pname, @NativeType("GLint *") int[] params) {
/* 1601 */     long __functionAddress = Functions.GetParameter;
/* 1602 */     if (Checks.CHECKS) {
/* 1603 */       Checks.check(ctx);
/* 1604 */       Checks.check(params, 1);
/*      */     } 
/* 1606 */     return JNI.callPPI(ctx, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetVirtualScreen(@NativeType("CGLContextObj") long ctx, @NativeType("GLint *") int[] screen) {
/* 1612 */     long __functionAddress = Functions.GetVirtualScreen;
/* 1613 */     if (Checks.CHECKS) {
/* 1614 */       Checks.check(ctx);
/* 1615 */       Checks.check(screen, 1);
/*      */     } 
/* 1617 */     return JNI.callPPI(ctx, screen, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLSetGlobalOption(@NativeType("CGLGlobalOption") int pname, @NativeType("GLint const *") int[] params) {
/* 1623 */     long __functionAddress = Functions.SetGlobalOption;
/* 1624 */     if (Checks.CHECKS) {
/* 1625 */       Checks.check(params, 1);
/*      */     }
/* 1627 */     return JNI.callPI(pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("CGLError")
/*      */   public static int CGLGetGlobalOption(@NativeType("CGLGlobalOption") int pname, @NativeType("GLint *") int[] params) {
/* 1633 */     long __functionAddress = Functions.GetGlobalOption;
/* 1634 */     if (Checks.CHECKS) {
/* 1635 */       Checks.check(params, 1);
/*      */     }
/* 1637 */     return JNI.callPI(pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void CGLGetVersion(@NativeType("GLint *") int[] majorvers, @NativeType("GLint *") int[] minorvers) {
/* 1642 */     long __functionAddress = Functions.GetVersion;
/* 1643 */     if (Checks.CHECKS) {
/* 1644 */       Checks.check(majorvers, 1);
/* 1645 */       Checks.check(minorvers, 1);
/*      */     } 
/* 1647 */     JNI.callPPV(majorvers, minorvers, __functionAddress);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\CGL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */