/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.Collections;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import java.util.StringTokenizer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.Configuration;
/*     */ import org.lwjgl.system.FunctionProviderLocal;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.Library;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeResource;
/*     */ import org.lwjgl.system.Platform;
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
/*     */ public final class ALC
/*     */ {
/*     */   @Nullable
/*     */   private static FunctionProviderLocal functionProvider;
/*     */   @Nullable
/*     */   private static ALCCapabilities icd;
/*     */   
/*     */   static {
/*  47 */     if (!((Boolean)Configuration.OPENAL_EXPLICIT_INIT.get(Boolean.valueOf(false))).booleanValue()) {
/*  48 */       create();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void create() {
/*     */     String libName;
/*  57 */     switch (Platform.get()) {
/*     */       case LINUX:
/*     */       case MACOSX:
/*  60 */         libName = "openal";
/*     */         break;
/*     */       case WINDOWS:
/*  63 */         libName = "OpenAL";
/*     */         break;
/*     */       default:
/*  66 */         throw new IllegalStateException();
/*     */     } 
/*     */     
/*  69 */     create((String)Configuration.OPENAL_LIBRARY_NAME.get(Platform.mapLibraryNameBundled(libName)));
/*     */   }
/*     */   
/*     */   private static class SharedLibraryAL
/*     */     extends SharedLibrary.Delegate implements FunctionProviderLocal {
/*  74 */     private final long alcGetProcAddress = getFunctionAddress("alcGetProcAddress");
/*     */     
/*     */     protected SharedLibraryAL(SharedLibrary library) {
/*  77 */       super(library);
/*  78 */       if (this.alcGetProcAddress == 0L) {
/*  79 */         throw new RuntimeException("A core ALC function is missing. Make sure that the OpenAL library has been loaded correctly.");
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public long getFunctionAddress(ByteBuffer functionName) {
/*  85 */       long address = this.library.getFunctionAddress(functionName);
/*  86 */       if (address == 0L && Checks.DEBUG_FUNCTIONS) {
/*  87 */         APIUtil.apiLog("Failed to locate address for ALC core function " + MemoryUtil.memASCII(functionName));
/*     */       }
/*  89 */       return address;
/*     */     }
/*     */ 
/*     */     
/*     */     public long getFunctionAddress(long handle, ByteBuffer functionName) {
/*  94 */       long address = JNI.invokePPP(handle, MemoryUtil.memAddress(functionName), this.alcGetProcAddress);
/*  95 */       if (address == 0L && Checks.DEBUG_FUNCTIONS) {
/*  96 */         APIUtil.apiLog("Failed to locate address for ALC extension function " + MemoryUtil.memASCII(functionName));
/*     */       }
/*  98 */       return address;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void create(String libName) {
/* 109 */     SharedLibrary OPENAL = Library.loadNative(ALC.class, "org.lwjgl.openal", libName, true);
/*     */     try {
/* 111 */       create(new SharedLibraryAL(OPENAL));
/* 112 */     } catch (RuntimeException e) {
/* 113 */       OPENAL.free();
/* 114 */       throw e;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void create(FunctionProviderLocal functionProvider) {
/* 124 */     if (ALC.functionProvider != null) {
/* 125 */       throw new IllegalStateException("ALC has already been created.");
/*     */     }
/*     */     
/* 128 */     ALC.functionProvider = functionProvider;
/*     */     
/* 130 */     icd = new ALCCapabilities(functionProvider, 0L, Collections.emptySet());
/*     */     
/* 132 */     AL.init();
/*     */   }
/*     */ 
/*     */   
/*     */   public static void destroy() {
/* 137 */     if (functionProvider == null) {
/*     */       return;
/*     */     }
/*     */     
/* 141 */     AL.destroy();
/*     */     
/* 143 */     icd = null;
/*     */     
/* 145 */     if (functionProvider instanceof NativeResource) {
/* 146 */       ((NativeResource)functionProvider).free();
/*     */     }
/* 148 */     functionProvider = null;
/*     */   }
/*     */   
/*     */   static <T> T check(@Nullable T t) {
/* 152 */     if (t == null) {
/* 153 */       throw new IllegalStateException("OpenAL library has not been loaded.");
/*     */     }
/* 155 */     return t;
/*     */   }
/*     */ 
/*     */   
/*     */   public static FunctionProviderLocal getFunctionProvider() {
/* 160 */     return check(functionProvider);
/*     */   }
/*     */ 
/*     */   
/*     */   static ALCCapabilities getICD() {
/* 165 */     return check(icd);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ALCCapabilities createCapabilities(long device) {
/*     */     int majorVersion, minorVersion;
/* 174 */     FunctionProviderLocal functionProvider = getFunctionProvider();
/*     */ 
/*     */ 
/*     */     
/* 178 */     long GetIntegerv = functionProvider.getFunctionAddress("alcGetIntegerv");
/* 179 */     long GetString = functionProvider.getFunctionAddress("alcGetString");
/* 180 */     long IsExtensionPresent = functionProvider.getFunctionAddress("alcIsExtensionPresent");
/*     */     
/* 182 */     if (GetIntegerv == 0L || GetString == 0L || IsExtensionPresent == 0L) {
/* 183 */       throw new IllegalStateException("Core ALC functions could not be found. Make sure that OpenAL has been loaded.");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 189 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/* 190 */       IntBuffer version = stack.mallocInt(1);
/*     */       
/* 192 */       JNI.invokePPV(device, 4096, 1, MemoryUtil.memAddress(version), GetIntegerv);
/* 193 */       majorVersion = version.get(0);
/*     */       
/* 195 */       JNI.invokePPV(device, 4097, 1, MemoryUtil.memAddress(version), GetIntegerv);
/* 196 */       minorVersion = version.get(0);
/*     */     } 
/*     */     
/* 199 */     int[][] ALC_VERSIONS = { { 0, 1 } };
/*     */ 
/*     */ 
/*     */     
/* 203 */     Set<String> supportedExtensions = new HashSet<>(16);
/*     */     
/* 205 */     for (int major = 1; major <= ALC_VERSIONS.length; major++) {
/* 206 */       int[] minors = ALC_VERSIONS[major - 1];
/* 207 */       for (int minor : minors) {
/* 208 */         if (major < majorVersion || (major == majorVersion && minor <= minorVersion)) {
/* 209 */           supportedExtensions.add("OpenALC" + major + minor);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 215 */     String extensionsString = MemoryUtil.memASCIISafe(JNI.invokePP(device, 4102, GetString));
/* 216 */     if (extensionsString != null) {
/* 217 */       StringTokenizer tokenizer = new StringTokenizer(extensionsString);
/* 218 */       while (tokenizer.hasMoreTokens()) {
/* 219 */         String extName = tokenizer.nextToken();
/* 220 */         try (MemoryStack stack = MemoryStack.stackPush()) {
/* 221 */           if (JNI.invokePPZ(device, MemoryUtil.memAddress(memoryStack.ASCII(extName, true)), IsExtensionPresent)) {
/* 222 */             supportedExtensions.add(extName);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 228 */     return new ALCCapabilities(functionProvider, device, supportedExtensions);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\ALC.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */