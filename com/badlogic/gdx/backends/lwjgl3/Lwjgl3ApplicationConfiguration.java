/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import com.badlogic.gdx.Files;
/*     */ import com.badlogic.gdx.Graphics;
/*     */ import com.badlogic.gdx.graphics.glutils.HdpiMode;
/*     */ import java.io.PrintStream;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ import org.lwjgl.glfw.GLFWVidMode;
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
/*     */ public class Lwjgl3ApplicationConfiguration
/*     */   extends Lwjgl3WindowConfiguration
/*     */ {
/*     */   boolean disableAudio = false;
/*  44 */   int maxNetThreads = Integer.MAX_VALUE;
/*     */   
/*  46 */   int audioDeviceSimultaneousSources = 16;
/*  47 */   int audioDeviceBufferSize = 512;
/*  48 */   int audioDeviceBufferCount = 9;
/*     */   
/*     */   boolean useGL30 = false;
/*  51 */   int gles30ContextMajorVersion = 3;
/*  52 */   int gles30ContextMinorVersion = 2;
/*     */   
/*  54 */   int r = 8, g = 8, b = 8, a = 8;
/*  55 */   int depth = 16, stencil = 0;
/*  56 */   int samples = 0;
/*     */   
/*     */   boolean transparentFramebuffer;
/*  59 */   int idleFPS = 60;
/*  60 */   int foregroundFPS = 0;
/*     */   
/*  62 */   String preferencesDirectory = ".prefs/";
/*  63 */   Files.FileType preferencesFileType = Files.FileType.External;
/*     */   
/*  65 */   HdpiMode hdpiMode = HdpiMode.Logical;
/*     */   
/*     */   boolean debug = false;
/*  68 */   PrintStream debugStream = System.err;
/*     */   
/*     */   static Lwjgl3ApplicationConfiguration copy(Lwjgl3ApplicationConfiguration config) {
/*  71 */     Lwjgl3ApplicationConfiguration copy = new Lwjgl3ApplicationConfiguration();
/*  72 */     copy.set(config);
/*  73 */     return copy;
/*     */   }
/*     */   
/*     */   void set(Lwjgl3ApplicationConfiguration config) {
/*  77 */     setWindowConfiguration(config);
/*  78 */     this.disableAudio = config.disableAudio;
/*  79 */     this.audioDeviceSimultaneousSources = config.audioDeviceSimultaneousSources;
/*  80 */     this.audioDeviceBufferSize = config.audioDeviceBufferSize;
/*  81 */     this.audioDeviceBufferCount = config.audioDeviceBufferCount;
/*  82 */     this.useGL30 = config.useGL30;
/*  83 */     this.gles30ContextMajorVersion = config.gles30ContextMajorVersion;
/*  84 */     this.gles30ContextMinorVersion = config.gles30ContextMinorVersion;
/*  85 */     this.r = config.r;
/*  86 */     this.g = config.g;
/*  87 */     this.b = config.b;
/*  88 */     this.a = config.a;
/*  89 */     this.depth = config.depth;
/*  90 */     this.stencil = config.stencil;
/*  91 */     this.samples = config.samples;
/*  92 */     this.transparentFramebuffer = config.transparentFramebuffer;
/*  93 */     this.idleFPS = config.idleFPS;
/*  94 */     this.foregroundFPS = config.foregroundFPS;
/*  95 */     this.preferencesDirectory = config.preferencesDirectory;
/*  96 */     this.preferencesFileType = config.preferencesFileType;
/*  97 */     this.hdpiMode = config.hdpiMode;
/*  98 */     this.debug = config.debug;
/*  99 */     this.debugStream = config.debugStream;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInitialVisible(boolean visibility) {
/* 106 */     this.initialVisible = visibility;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void disableAudio(boolean disableAudio) {
/* 115 */     this.disableAudio = disableAudio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxNetThreads(int maxNetThreads) {
/* 122 */     this.maxNetThreads = maxNetThreads;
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
/*     */   public void setAudioConfig(int simultaniousSources, int bufferSize, int bufferCount) {
/* 137 */     this.audioDeviceSimultaneousSources = simultaniousSources;
/* 138 */     this.audioDeviceBufferSize = bufferSize;
/* 139 */     this.audioDeviceBufferCount = bufferCount;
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
/*     */   public void useOpenGL3(boolean useGL30, int gles3MajorVersion, int gles3MinorVersion) {
/* 162 */     this.useGL30 = useGL30;
/* 163 */     this.gles30ContextMajorVersion = gles3MajorVersion;
/* 164 */     this.gles30ContextMinorVersion = gles3MinorVersion;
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
/*     */   public void setBackBufferConfig(int r, int g, int b, int a, int depth, int stencil, int samples) {
/* 187 */     this.r = r;
/* 188 */     this.g = g;
/* 189 */     this.b = b;
/* 190 */     this.a = a;
/* 191 */     this.depth = depth;
/* 192 */     this.stencil = stencil;
/* 193 */     this.samples = samples;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void setTransparentFramebuffer(boolean transparentFramebuffer) {
/* 203 */     this.transparentFramebuffer = transparentFramebuffer;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIdleFPS(int fps) {
/* 209 */     this.idleFPS = fps;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setForegroundFPS(int fps) {
/* 215 */     this.foregroundFPS = fps;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPreferencesConfig(String preferencesDirectory, Files.FileType preferencesFileType) {
/* 224 */     this.preferencesDirectory = preferencesDirectory;
/* 225 */     this.preferencesFileType = preferencesFileType;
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
/*     */   public void setHdpiMode(HdpiMode mode) {
/* 241 */     this.hdpiMode = mode;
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
/*     */   public void enableGLDebugOutput(boolean enable, PrintStream debugOutputStream) {
/* 256 */     this.debug = enable;
/* 257 */     this.debugStream = debugOutputStream;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Graphics.DisplayMode getDisplayMode() {
/* 264 */     Lwjgl3Application.initializeGlfw();
/* 265 */     GLFWVidMode videoMode = GLFW.glfwGetVideoMode(GLFW.glfwGetPrimaryMonitor());
/* 266 */     return new Lwjgl3Graphics.Lwjgl3DisplayMode(GLFW.glfwGetPrimaryMonitor(), videoMode.width(), videoMode.height(), videoMode.refreshRate(), videoMode
/* 267 */         .redBits() + videoMode.greenBits() + videoMode.blueBits());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Graphics.DisplayMode getDisplayMode(Graphics.Monitor monitor) {
/* 274 */     Lwjgl3Application.initializeGlfw();
/* 275 */     GLFWVidMode videoMode = GLFW.glfwGetVideoMode(((Lwjgl3Graphics.Lwjgl3Monitor)monitor).monitorHandle);
/* 276 */     return new Lwjgl3Graphics.Lwjgl3DisplayMode(((Lwjgl3Graphics.Lwjgl3Monitor)monitor).monitorHandle, videoMode.width(), videoMode.height(), videoMode.refreshRate(), videoMode
/* 277 */         .redBits() + videoMode.greenBits() + videoMode.blueBits());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Graphics.DisplayMode[] getDisplayModes() {
/* 284 */     Lwjgl3Application.initializeGlfw();
/* 285 */     GLFWVidMode.Buffer videoModes = GLFW.glfwGetVideoModes(GLFW.glfwGetPrimaryMonitor());
/* 286 */     Graphics.DisplayMode[] result = new Graphics.DisplayMode[videoModes.limit()];
/* 287 */     for (int i = 0; i < result.length; i++) {
/* 288 */       GLFWVidMode videoMode = (GLFWVidMode)videoModes.get(i);
/* 289 */       result[i] = new Lwjgl3Graphics.Lwjgl3DisplayMode(GLFW.glfwGetPrimaryMonitor(), videoMode.width(), videoMode.height(), videoMode
/* 290 */           .refreshRate(), videoMode.redBits() + videoMode.greenBits() + videoMode.blueBits());
/*     */     } 
/* 292 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Graphics.DisplayMode[] getDisplayModes(Graphics.Monitor monitor) {
/* 299 */     Lwjgl3Application.initializeGlfw();
/* 300 */     GLFWVidMode.Buffer videoModes = GLFW.glfwGetVideoModes(((Lwjgl3Graphics.Lwjgl3Monitor)monitor).monitorHandle);
/* 301 */     Graphics.DisplayMode[] result = new Graphics.DisplayMode[videoModes.limit()];
/* 302 */     for (int i = 0; i < result.length; i++) {
/* 303 */       GLFWVidMode videoMode = (GLFWVidMode)videoModes.get(i);
/* 304 */       result[i] = new Lwjgl3Graphics.Lwjgl3DisplayMode(((Lwjgl3Graphics.Lwjgl3Monitor)monitor).monitorHandle, videoMode.width(), videoMode.height(), videoMode
/* 305 */           .refreshRate(), videoMode.redBits() + videoMode.greenBits() + videoMode.blueBits());
/*     */     } 
/* 307 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Graphics.Monitor getPrimaryMonitor() {
/* 314 */     Lwjgl3Application.initializeGlfw();
/* 315 */     return toLwjgl3Monitor(GLFW.glfwGetPrimaryMonitor());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Graphics.Monitor[] getMonitors() {
/* 322 */     Lwjgl3Application.initializeGlfw();
/* 323 */     PointerBuffer glfwMonitors = GLFW.glfwGetMonitors();
/* 324 */     Graphics.Monitor[] monitors = new Graphics.Monitor[glfwMonitors.limit()];
/* 325 */     for (int i = 0; i < glfwMonitors.limit(); i++) {
/* 326 */       monitors[i] = toLwjgl3Monitor(glfwMonitors.get(i));
/*     */     }
/* 328 */     return monitors;
/*     */   }
/*     */   
/*     */   static Lwjgl3Graphics.Lwjgl3Monitor toLwjgl3Monitor(long glfwMonitor) {
/* 332 */     IntBuffer tmp = BufferUtils.createIntBuffer(1);
/* 333 */     IntBuffer tmp2 = BufferUtils.createIntBuffer(1);
/* 334 */     GLFW.glfwGetMonitorPos(glfwMonitor, tmp, tmp2);
/* 335 */     int virtualX = tmp.get(0);
/* 336 */     int virtualY = tmp2.get(0);
/* 337 */     String name = GLFW.glfwGetMonitorName(glfwMonitor);
/* 338 */     return new Lwjgl3Graphics.Lwjgl3Monitor(glfwMonitor, virtualX, virtualY, name);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3ApplicationConfiguration.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */