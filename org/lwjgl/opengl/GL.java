/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import java.util.StringTokenizer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.Configuration;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.Library;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeResource;
/*     */ import org.lwjgl.system.Platform;
/*     */ import org.lwjgl.system.SharedLibrary;
/*     */ import org.lwjgl.system.ThreadLocalUtil;
/*     */ import org.lwjgl.system.linux.X11;
/*     */ import org.lwjgl.system.macosx.MacOSXLibrary;
/*     */ import org.lwjgl.system.windows.GDI32;
/*     */ import org.lwjgl.system.windows.PIXELFORMATDESCRIPTOR;
/*     */ import org.lwjgl.system.windows.User32;
/*     */ import org.lwjgl.system.windows.WNDCLASSEX;
/*     */ import org.lwjgl.system.windows.WindowsLibrary;
/*     */ import org.lwjgl.system.windows.WindowsUtil;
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
/*     */ public final class GL
/*     */ {
/*     */   @Nullable
/*     */   private static final APIUtil.APIVersion MAX_VERSION;
/*     */   @Nullable
/*     */   private static FunctionProvider functionProvider;
/*  65 */   private static final ThreadLocal<GLCapabilities> capabilitiesTLS = new ThreadLocal<>();
/*     */   
/*  67 */   private static ICD icd = new ICDStatic();
/*     */   
/*     */   @Nullable
/*     */   private static WGLCapabilities capabilitiesWGL;
/*     */   
/*     */   @Nullable
/*     */   private static GLXCapabilities capabilitiesGLXClient;
/*     */   @Nullable
/*     */   private static GLXCapabilities capabilitiesGLX;
/*     */   
/*     */   static {
/*  78 */     Library.loadSystem(System::load, System::loadLibrary, GL.class, "org.lwjgl.opengl", Platform.mapLibraryNameBundled("lwjgl_opengl"));
/*     */     
/*  80 */     MAX_VERSION = APIUtil.apiParseVersion(Configuration.OPENGL_MAXVERSION);
/*     */     
/*  82 */     if (!((Boolean)Configuration.OPENGL_EXPLICIT_INIT.get(Boolean.valueOf(false))).booleanValue()) {
/*  83 */       create();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void initialize() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public static void create() {
/*     */     SharedLibrary sharedLibrary;
/*     */     String override;
/*  97 */     switch (Platform.get()) {
/*     */       case LINUX:
/*  99 */         sharedLibrary = Library.loadNative(GL.class, "org.lwjgl.opengl", Configuration.OPENGL_LIBRARY_NAME, new String[] { "libGL.so.1", "libGL.so" });
/*     */         break;
/*     */       case MACOSX:
/* 102 */         override = (String)Configuration.OPENGL_LIBRARY_NAME.get();
/*     */ 
/*     */         
/* 105 */         sharedLibrary = (override != null) ? Library.loadNative(GL.class, "org.lwjgl.opengl", override) : (SharedLibrary)MacOSXLibrary.getWithIdentifier("com.apple.opengl");
/*     */         break;
/*     */       case WINDOWS:
/* 108 */         sharedLibrary = Library.loadNative(GL.class, "org.lwjgl.opengl", Configuration.OPENGL_LIBRARY_NAME, new String[] { "opengl32" });
/*     */         break;
/*     */       default:
/* 111 */         throw new IllegalStateException();
/*     */     } 
/* 113 */     create(sharedLibrary);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void create(String libName) {
/* 122 */     create(Library.loadNative(GL.class, "org.lwjgl.opengl", libName));
/*     */   }
/*     */   
/*     */   private static abstract class SharedLibraryGL
/*     */     extends SharedLibrary.Delegate {
/*     */     SharedLibraryGL(SharedLibrary library) {
/* 128 */       super(library);
/*     */     }
/*     */     
/*     */     abstract long getExtensionAddress(long param1Long);
/*     */     
/*     */     public long getFunctionAddress(ByteBuffer functionName) {
/* 134 */       long address = getExtensionAddress(MemoryUtil.memAddress(functionName));
/* 135 */       if (address == 0L) {
/* 136 */         address = this.library.getFunctionAddress(functionName);
/* 137 */         if (address == 0L && Checks.DEBUG_FUNCTIONS) {
/* 138 */           APIUtil.apiLog("Failed to locate address for GL function " + MemoryUtil.memASCII(functionName));
/*     */         }
/*     */       } 
/*     */       
/* 142 */       return address;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static void create(SharedLibrary OPENGL) {
/*     */     try {
/*     */       SharedLibraryGL sharedLibraryGL3, sharedLibraryGL2, sharedLibraryGL1;
/* 150 */       switch (Platform.get()) {
/*     */         case WINDOWS:
/* 152 */           sharedLibraryGL3 = new SharedLibraryGL(OPENGL) {
/* 153 */               private final long wglGetProcAddress = this.library.getFunctionAddress("wglGetProcAddress");
/*     */ 
/*     */               
/*     */               long getExtensionAddress(long name) {
/* 157 */                 return JNI.callPP(name, this.wglGetProcAddress);
/*     */               }
/*     */             };
/*     */           break;
/*     */         case LINUX:
/* 162 */           sharedLibraryGL2 = new SharedLibraryGL(OPENGL)
/*     */             {
/*     */               private final long glXGetProcAddress;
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
/*     */               long getExtensionAddress(long name) {
/* 176 */                 return (this.glXGetProcAddress == 0L) ? 0L : JNI.callPP(name, this.glXGetProcAddress);
/*     */               }
/*     */             };
/*     */           break;
/*     */         case MACOSX:
/* 181 */           sharedLibraryGL1 = new SharedLibraryGL(OPENGL)
/*     */             {
/*     */               long getExtensionAddress(long name) {
/* 184 */                 return 0L;
/*     */               }
/*     */             };
/*     */           break;
/*     */         default:
/* 189 */           throw new IllegalStateException();
/*     */       } 
/* 191 */       create((FunctionProvider)sharedLibraryGL1);
/* 192 */     } catch (RuntimeException e) {
/* 193 */       OPENGL.free();
/* 194 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void create(FunctionProvider functionProvider) {
/* 204 */     if (GL.functionProvider != null) {
/* 205 */       throw new IllegalStateException("OpenGL library has already been loaded.");
/*     */     }
/*     */     
/* 208 */     GL.functionProvider = functionProvider;
/* 209 */     ThreadLocalUtil.setFunctionMissingAddresses(GLCapabilities.class, 3);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void destroy() {
/* 214 */     if (functionProvider == null) {
/*     */       return;
/*     */     }
/*     */     
/* 218 */     ThreadLocalUtil.setFunctionMissingAddresses(null, 3);
/*     */     
/* 220 */     capabilitiesWGL = null;
/* 221 */     capabilitiesGLX = null;
/*     */     
/* 223 */     if (functionProvider instanceof NativeResource) {
/* 224 */       ((NativeResource)functionProvider).free();
/*     */     }
/* 226 */     functionProvider = null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static FunctionProvider getFunctionProvider() {
/* 232 */     return functionProvider;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setCapabilities(@Nullable GLCapabilities caps) {
/* 242 */     capabilitiesTLS.set(caps);
/* 243 */     ThreadLocalUtil.setEnv((caps == null) ? 0L : MemoryUtil.memAddress((CustomBuffer)caps.addresses), 3);
/* 244 */     icd.set(caps);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLCapabilities getCapabilities() {
/* 253 */     return checkCapabilities(capabilitiesTLS.get());
/*     */   }
/*     */   
/*     */   private static GLCapabilities checkCapabilities(@Nullable GLCapabilities caps) {
/* 257 */     if (Checks.CHECKS && caps == null) {
/* 258 */       throw new IllegalStateException("No GLCapabilities instance set for the current thread. Possible solutions:\n\ta) Call GL.createCapabilities() after making a context current in the current thread.\n\tb) Call GL.setCapabilities() if a GLCapabilities instance already exists for the current context.");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 265 */     return caps;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WGLCapabilities getCapabilitiesWGL() {
/* 274 */     if (capabilitiesWGL == null) {
/* 275 */       capabilitiesWGL = createCapabilitiesWGLDummy();
/*     */     }
/*     */     
/* 278 */     return capabilitiesWGL;
/*     */   }
/*     */ 
/*     */   
/*     */   static GLXCapabilities getCapabilitiesGLXClient() {
/* 283 */     if (capabilitiesGLXClient == null) {
/* 284 */       capabilitiesGLXClient = initCapabilitiesGLX(true);
/*     */     }
/*     */     
/* 287 */     return capabilitiesGLXClient;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLXCapabilities getCapabilitiesGLX() {
/* 296 */     if (capabilitiesGLX == null) {
/* 297 */       capabilitiesGLX = initCapabilitiesGLX(false);
/*     */     }
/*     */     
/* 300 */     return capabilitiesGLX;
/*     */   }
/*     */   
/*     */   private static GLXCapabilities initCapabilitiesGLX(boolean client) {
/* 304 */     long display = X11.nXOpenDisplay(0L);
/*     */     try {
/* 306 */       return createCapabilitiesGLX(display, client ? -1 : X11.XDefaultScreen(display));
/*     */     } finally {
/* 308 */       X11.XCloseDisplay(display);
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
/*     */   public static GLCapabilities createCapabilities() {
/* 322 */     return createCapabilities(false);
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
/*     */   public static GLCapabilities createCapabilities(boolean forwardCompatible) {
/* 339 */     FunctionProvider functionProvider = GL.functionProvider;
/* 340 */     if (functionProvider == null) {
/* 341 */       throw new IllegalStateException("OpenGL library has not been loaded.");
/*     */     }
/*     */     
/* 344 */     GLCapabilities caps = null;
/*     */     
/*     */     try {
/*     */       int majorVersion, minorVersion;
/*     */       
/* 349 */       long GetError = functionProvider.getFunctionAddress("glGetError");
/* 350 */       long GetString = functionProvider.getFunctionAddress("glGetString");
/* 351 */       long GetIntegerv = functionProvider.getFunctionAddress("glGetIntegerv");
/*     */       
/* 353 */       if (GetError == 0L || GetString == 0L || GetIntegerv == 0L) {
/* 354 */         throw new IllegalStateException("Core OpenGL functions could not be found. Make sure that the OpenGL library has been loaded correctly.");
/*     */       }
/*     */       
/* 357 */       int errorCode = JNI.callI(GetError);
/* 358 */       if (errorCode != 0) {
/* 359 */         APIUtil.apiLog(String.format("An OpenGL context was in an error state before the creation of its capabilities instance. Error: 0x%X", new Object[] { Integer.valueOf(errorCode) }));
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 365 */       try (MemoryStack stack = MemoryStack.stackPush()) {
/* 366 */         IntBuffer version = stack.ints(0);
/*     */ 
/*     */         
/* 369 */         JNI.callPV(33307, MemoryUtil.memAddress(version), GetIntegerv);
/* 370 */         if (JNI.callI(GetError) == 0 && 3 <= (majorVersion = version.get(0))) {
/*     */           
/* 372 */           JNI.callPV(33308, MemoryUtil.memAddress(version), GetIntegerv);
/* 373 */           minorVersion = version.get(0);
/*     */         } else {
/*     */           
/* 376 */           String versionString = MemoryUtil.memUTF8Safe(JNI.callP(7938, GetString));
/* 377 */           if (versionString == null || JNI.callI(GetError) != 0) {
/* 378 */             throw new IllegalStateException("There is no OpenGL context current in the current thread.");
/*     */           }
/*     */           
/* 381 */           APIUtil.APIVersion apiVersion = APIUtil.apiParseVersion(versionString);
/*     */           
/* 383 */           majorVersion = apiVersion.major;
/* 384 */           minorVersion = apiVersion.minor;
/*     */         } 
/*     */       } 
/*     */       
/* 388 */       if (majorVersion < 1 || (majorVersion == 1 && minorVersion < 1)) {
/* 389 */         throw new IllegalStateException("OpenGL 1.1 is required.");
/*     */       }
/*     */       
/* 392 */       int[] GL_VERSIONS = { 5, 1, 3, 6 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 399 */       Set<String> supportedExtensions = new HashSet<>(512);
/*     */       
/* 401 */       int maxMajor = Math.min(majorVersion, GL_VERSIONS.length);
/* 402 */       if (MAX_VERSION != null) {
/* 403 */         maxMajor = Math.min(MAX_VERSION.major, maxMajor);
/*     */       }
/* 405 */       for (int M = 1; M <= maxMajor; M++) {
/* 406 */         int maxMinor = GL_VERSIONS[M - 1];
/* 407 */         if (M == majorVersion) {
/* 408 */           maxMinor = Math.min(minorVersion, maxMinor);
/*     */         }
/* 410 */         if (MAX_VERSION != null && M == MAX_VERSION.major) {
/* 411 */           maxMinor = Math.min(MAX_VERSION.minor, maxMinor);
/*     */         }
/*     */         
/* 414 */         for (int m = (M == 1) ? 1 : 0; m <= maxMinor; m++) {
/* 415 */           supportedExtensions.add(String.format("OpenGL%d%d", new Object[] { Integer.valueOf(M), Integer.valueOf(m) }));
/*     */         } 
/*     */       } 
/*     */       
/* 419 */       if (majorVersion < 3) {
/*     */         
/* 421 */         String extensionsString = MemoryUtil.memASCIISafe(JNI.callP(7939, GetString));
/* 422 */         if (extensionsString != null) {
/* 423 */           StringTokenizer tokenizer = new StringTokenizer(extensionsString);
/* 424 */           while (tokenizer.hasMoreTokens()) {
/* 425 */             supportedExtensions.add(tokenizer.nextToken());
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 430 */         try (MemoryStack stack = MemoryStack.stackPush()) {
/* 431 */           IntBuffer pi = memoryStack.ints(0);
/*     */           
/* 433 */           JNI.callPV(33309, MemoryUtil.memAddress(pi), GetIntegerv);
/* 434 */           int extensionCount = pi.get(0);
/*     */           
/* 436 */           long GetStringi = APIUtil.apiGetFunctionAddress(functionProvider, "glGetStringi");
/* 437 */           for (int i = 0; i < extensionCount; i++) {
/* 438 */             supportedExtensions.add(MemoryUtil.memASCII(JNI.callP(7939, i, GetStringi)));
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 447 */           JNI.callPV(33310, MemoryUtil.memAddress(pi), GetIntegerv);
/* 448 */           if ((pi.get(0) & 0x1) != 0) {
/* 449 */             forwardCompatible = true;
/*     */           
/*     */           }
/* 452 */           else if (3 < majorVersion || 1 <= minorVersion) {
/* 453 */             if (3 < majorVersion || 2 <= minorVersion) {
/* 454 */               JNI.callPV(37158, MemoryUtil.memAddress(pi), GetIntegerv);
/* 455 */               if ((pi.get(0) & 0x1) != 0) {
/* 456 */                 forwardCompatible = true;
/*     */               }
/*     */             } else {
/* 459 */               forwardCompatible = !supportedExtensions.contains("GL_ARB_compatibility");
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 466 */       return caps = new GLCapabilities(functionProvider, supportedExtensions, forwardCompatible);
/*     */     } finally {
/* 468 */       setCapabilities(caps);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static WGLCapabilities createCapabilitiesWGLDummy() {
/* 474 */     long hdc = WGL.wglGetCurrentDC();
/* 475 */     if (hdc != 0L) {
/* 476 */       return createCapabilitiesWGL(hdc);
/*     */     }
/*     */     
/* 479 */     short classAtom = 0;
/* 480 */     long hwnd = 0L;
/* 481 */     long hglrc = 0L;
/* 482 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 487 */       WNDCLASSEX wc = WNDCLASSEX.callocStack(stack).cbSize(WNDCLASSEX.SIZEOF).style(3).hInstance(WindowsLibrary.HINSTANCE).lpszClassName(stack.UTF16("WGL"));
/*     */       
/* 489 */       MemoryUtil.memPutAddress(wc
/* 490 */           .address() + WNDCLASSEX.LPFNWNDPROC, User32.Functions.DefWindowProc);
/*     */ 
/*     */ 
/*     */       
/* 494 */       classAtom = User32.RegisterClassEx(wc);
/* 495 */       if (classAtom == 0) {
/* 496 */         throw new IllegalStateException("Failed to register WGL window class");
/*     */       }
/*     */       
/* 499 */       hwnd = Checks.check(User32.nCreateWindowEx(0, (classAtom & 0xFFFF), 0L, 114229248, 0, 0, 1, 1, 0L, 0L, 0L, 0L));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 506 */       hdc = Checks.check(User32.GetDC(hwnd));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 511 */       PIXELFORMATDESCRIPTOR pfd = PIXELFORMATDESCRIPTOR.callocStack(stack).nSize((short)PIXELFORMATDESCRIPTOR.SIZEOF).nVersion((short)1).dwFlags(32);
/*     */       
/* 513 */       int pixelFormat = GDI32.ChoosePixelFormat(hdc, pfd);
/* 514 */       if (pixelFormat == 0) {
/* 515 */         WindowsUtil.windowsThrowException("Failed to choose an OpenGL-compatible pixel format");
/*     */       }
/*     */       
/* 518 */       if (GDI32.DescribePixelFormat(hdc, pixelFormat, pfd) == 0) {
/* 519 */         WindowsUtil.windowsThrowException("Failed to obtain pixel format information");
/*     */       }
/*     */       
/* 522 */       if (!GDI32.SetPixelFormat(hdc, pixelFormat, pfd)) {
/* 523 */         WindowsUtil.windowsThrowException("Failed to set the pixel format");
/*     */       }
/*     */       
/* 526 */       hglrc = Checks.check(WGL.wglCreateContext(hdc));
/* 527 */       WGL.wglMakeCurrent(hdc, hglrc);
/*     */       
/* 529 */       return createCapabilitiesWGL(hdc);
/*     */     } finally {
/* 531 */       if (hglrc != 0L) {
/* 532 */         WGL.wglMakeCurrent(0L, 0L);
/* 533 */         WGL.wglDeleteContext(hglrc);
/*     */       } 
/*     */       
/* 536 */       if (hwnd != 0L) {
/* 537 */         User32.DestroyWindow(hwnd);
/*     */       }
/*     */       
/* 540 */       if (classAtom != 0) {
/* 541 */         User32.nUnregisterClass((classAtom & 0xFFFF), WindowsLibrary.HINSTANCE);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WGLCapabilities createCapabilitiesWGL() {
/* 552 */     long hdc = WGL.wglGetCurrentDC();
/* 553 */     if (hdc == 0L) {
/* 554 */       throw new IllegalStateException("Failed to retrieve the device context of the current OpenGL context");
/*     */     }
/*     */     
/* 557 */     return createCapabilitiesWGL(hdc);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static WGLCapabilities createCapabilitiesWGL(long hdc) {
/* 566 */     FunctionProvider functionProvider = GL.functionProvider;
/* 567 */     if (functionProvider == null) {
/* 568 */       throw new IllegalStateException("OpenGL library has not been loaded.");
/*     */     }
/*     */     
/* 571 */     String extensionsString = null;
/*     */     
/* 573 */     long wglGetExtensionsString = functionProvider.getFunctionAddress("wglGetExtensionsStringARB");
/* 574 */     if (wglGetExtensionsString != 0L) {
/* 575 */       extensionsString = MemoryUtil.memASCII(JNI.callPP(hdc, wglGetExtensionsString));
/*     */     } else {
/* 577 */       wglGetExtensionsString = functionProvider.getFunctionAddress("wglGetExtensionsStringEXT");
/* 578 */       if (wglGetExtensionsString != 0L) {
/* 579 */         extensionsString = MemoryUtil.memASCII(JNI.callP(wglGetExtensionsString));
/*     */       }
/*     */     } 
/*     */     
/* 583 */     Set<String> supportedExtensions = new HashSet<>(32);
/*     */     
/* 585 */     if (extensionsString != null) {
/* 586 */       StringTokenizer tokenizer = new StringTokenizer(extensionsString);
/* 587 */       while (tokenizer.hasMoreTokens()) {
/* 588 */         supportedExtensions.add(tokenizer.nextToken());
/*     */       }
/*     */     } 
/*     */     
/* 592 */     return new WGLCapabilities(functionProvider, supportedExtensions);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLXCapabilities createCapabilitiesGLX(long display) {
/* 603 */     return createCapabilitiesGLX(display, X11.XDefaultScreen(display));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLXCapabilities createCapabilitiesGLX(long display, int screen) {
/*     */     int majorVersion, minorVersion;
/* 615 */     FunctionProvider functionProvider = GL.functionProvider;
/* 616 */     if (functionProvider == null) {
/* 617 */       throw new IllegalStateException("OpenGL library has not been loaded.");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 623 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/* 624 */       IntBuffer piMajor = stack.ints(0);
/* 625 */       IntBuffer piMinor = stack.ints(0);
/*     */       
/* 627 */       if (!GLX11.glXQueryVersion(display, piMajor, piMinor)) {
/* 628 */         throw new IllegalStateException("Failed to query GLX version");
/*     */       }
/*     */       
/* 631 */       majorVersion = piMajor.get(0);
/* 632 */       minorVersion = piMinor.get(0);
/* 633 */       if (majorVersion != 1) {
/* 634 */         throw new IllegalStateException("Invalid GLX major version: " + majorVersion);
/*     */       }
/*     */     } 
/*     */     
/* 638 */     Set<String> supportedExtensions = new HashSet<>(32);
/*     */     
/* 640 */     int[][] GLX_VERSIONS = { { 1, 2, 3, 4 } };
/*     */ 
/*     */ 
/*     */     
/* 644 */     for (int major = 1; major <= GLX_VERSIONS.length; major++) {
/* 645 */       int[] minors = GLX_VERSIONS[major - 1];
/* 646 */       for (int minor : minors) {
/* 647 */         if (major < majorVersion || (major == majorVersion && minor <= minorVersion)) {
/* 648 */           supportedExtensions.add("GLX" + major + minor);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 653 */     if (1 <= minorVersion) {
/*     */       String extensionsString;
/*     */       
/* 656 */       if (screen == -1) {
/* 657 */         long glXGetClientString = functionProvider.getFunctionAddress("glXGetClientString");
/* 658 */         extensionsString = MemoryUtil.memASCIISafe(JNI.callPP(display, 3, glXGetClientString));
/*     */       } else {
/* 660 */         long glXQueryExtensionsString = functionProvider.getFunctionAddress("glXQueryExtensionsString");
/* 661 */         extensionsString = MemoryUtil.memASCIISafe(JNI.callPP(display, screen, glXQueryExtensionsString));
/*     */       } 
/*     */       
/* 664 */       if (extensionsString != null) {
/* 665 */         StringTokenizer tokenizer = new StringTokenizer(extensionsString);
/* 666 */         while (tokenizer.hasMoreTokens()) {
/* 667 */           supportedExtensions.add(tokenizer.nextToken());
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 672 */     return new GLXCapabilities(functionProvider, supportedExtensions);
/*     */   }
/*     */ 
/*     */   
/*     */   static GLCapabilities getICD() {
/* 677 */     return checkCapabilities(icd.get());
/*     */   }
/*     */ 
/*     */   
/*     */   private static interface ICD
/*     */   {
/*     */     default void set(@Nullable GLCapabilities caps) {}
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     GLCapabilities get();
/*     */   }
/*     */   
/*     */   private static class ICDStatic
/*     */     implements ICD
/*     */   {
/*     */     @Nullable
/*     */     private static GLCapabilities tempCaps;
/*     */     
/*     */     private ICDStatic() {}
/*     */     
/*     */     public void set(@Nullable GLCapabilities caps) {
/* 699 */       if (tempCaps == null) {
/* 700 */         tempCaps = caps;
/* 701 */       } else if (caps != null && caps != tempCaps && ThreadLocalUtil.areCapabilitiesDifferent(tempCaps.addresses, caps.addresses)) {
/* 702 */         APIUtil.apiLog("[WARNING] Incompatible context detected. Falling back to thread-local lookup for GL contexts.");
/* 703 */         GL.icd = GL::getCapabilities;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public GLCapabilities get() {
/* 709 */       return WriteOnce.caps;
/*     */     }
/*     */     
/*     */     private static final class WriteOnce
/*     */     {
/*     */       @Nullable
/* 715 */       static final GLCapabilities caps = GL.ICDStatic.tempCaps;
/*     */       
/*     */       static {
/* 718 */         if (caps == null)
/* 719 */           throw new IllegalStateException("No GLCapabilities instance has been set"); 
/*     */       }
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */