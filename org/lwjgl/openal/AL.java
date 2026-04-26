/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.HashSet;
/*     */ import java.util.Set;
/*     */ import java.util.StringTokenizer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.ThreadLocalUtil;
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
/*     */ public final class AL
/*     */ {
/*     */   @Nullable
/*     */   private static FunctionProvider functionProvider;
/*     */   @Nullable
/*     */   private static ALCapabilities processCaps;
/*  52 */   private static final ThreadLocal<ALCapabilities> capabilitiesTLS = new ThreadLocal<>();
/*     */   
/*  54 */   private static ICD icd = new ICDStatic();
/*     */ 
/*     */ 
/*     */   
/*     */   static void init() {
/*  59 */     functionProvider = new FunctionProvider()
/*     */       {
/*     */ 
/*     */         
/*  63 */         private final long alGetProcAddress = ALC.getFunctionProvider().getFunctionAddress("alGetProcAddress");
/*     */ 
/*     */         
/*     */         public long getFunctionAddress(ByteBuffer functionName) {
/*  67 */           long address = JNI.invokePP(MemoryUtil.memAddress(functionName), this.alGetProcAddress);
/*  68 */           if (address == 0L && Checks.DEBUG_FUNCTIONS) {
/*  69 */             APIUtil.apiLog("Failed to locate address for AL function " + MemoryUtil.memASCII(functionName));
/*     */           }
/*  71 */           return address;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static void destroy() {
/*  77 */     if (functionProvider == null) {
/*     */       return;
/*     */     }
/*     */     
/*  81 */     setCurrentProcess(null);
/*     */     
/*  83 */     functionProvider = null;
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
/*     */   public static void setCurrentProcess(@Nullable ALCapabilities caps) {
/*  95 */     processCaps = caps;
/*  96 */     capabilitiesTLS.set(null);
/*  97 */     icd.set(caps);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setCurrentThread(@Nullable ALCapabilities caps) {
/* 108 */     capabilitiesTLS.set(caps);
/* 109 */     icd.set(caps);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ALCapabilities getCapabilities() {
/* 118 */     ALCapabilities caps = capabilitiesTLS.get();
/* 119 */     if (caps == null) {
/* 120 */       caps = processCaps;
/*     */     }
/*     */     
/* 123 */     return checkCapabilities(caps);
/*     */   }
/*     */   
/*     */   private static ALCapabilities checkCapabilities(@Nullable ALCapabilities caps) {
/* 127 */     if (caps == null) {
/* 128 */       throw new IllegalStateException("No ALCapabilities instance set for the current thread or process. Possible solutions:\n\ta) Call AL.createCapabilities() after making a context current.\n\tb) Call AL.setCurrentProcess() or AL.setCurrentThread() if an ALCapabilities instance already exists.");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 134 */     return caps;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ALCapabilities createCapabilities(ALCCapabilities alcCaps) {
/* 145 */     FunctionProvider functionProvider = ALC.<FunctionProvider>check(AL.functionProvider);
/*     */     
/* 147 */     ALCapabilities caps = null;
/*     */     
/*     */     try {
/* 150 */       long GetString = functionProvider.getFunctionAddress("alGetString");
/* 151 */       long GetError = functionProvider.getFunctionAddress("alGetError");
/* 152 */       long IsExtensionPresent = functionProvider.getFunctionAddress("alIsExtensionPresent");
/* 153 */       if (GetString == 0L || GetError == 0L || IsExtensionPresent == 0L) {
/* 154 */         throw new IllegalStateException("Core OpenAL functions could not be found. Make sure that the OpenAL library has been loaded correctly.");
/*     */       }
/*     */       
/* 157 */       String versionString = MemoryUtil.memASCIISafe(JNI.invokeP(45058, GetString));
/* 158 */       if (versionString == null || JNI.invokeI(GetError) != 0) {
/* 159 */         throw new IllegalStateException("There is no OpenAL context current in the current thread or process.");
/*     */       }
/*     */       
/* 162 */       APIUtil.APIVersion apiVersion = APIUtil.apiParseVersion(versionString);
/*     */       
/* 164 */       int majorVersion = apiVersion.major;
/* 165 */       int minorVersion = apiVersion.minor;
/*     */       
/* 167 */       int[][] AL_VERSIONS = { { 0, 1 } };
/*     */ 
/*     */ 
/*     */       
/* 171 */       Set<String> supportedExtensions = new HashSet<>(32);
/*     */       
/* 173 */       for (int major = 1; major <= AL_VERSIONS.length; major++) {
/* 174 */         int[] minors = AL_VERSIONS[major - 1];
/* 175 */         for (int minor : minors) {
/* 176 */           if (major < majorVersion || (major == majorVersion && minor <= minorVersion)) {
/* 177 */             supportedExtensions.add("OpenAL" + major + minor);
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 183 */       String extensionsString = MemoryUtil.memASCIISafe(JNI.invokeP(45060, GetString));
/* 184 */       if (extensionsString != null) {
/* 185 */         MemoryStack stack = MemoryStack.stackGet();
/*     */         
/* 187 */         StringTokenizer tokenizer = new StringTokenizer(extensionsString);
/* 188 */         while (tokenizer.hasMoreTokens()) {
/* 189 */           String extName = tokenizer.nextToken();
/* 190 */           try (MemoryStack frame = stack.push()) {
/* 191 */             if (JNI.invokePZ(MemoryUtil.memAddress(frame.ASCII(extName, true)), IsExtensionPresent)) {
/* 192 */               supportedExtensions.add(extName);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 198 */       if (alcCaps.ALC_EXT_EFX) {
/* 199 */         supportedExtensions.add("ALC_EXT_EFX");
/*     */       }
/*     */       
/* 202 */       return caps = new ALCapabilities(functionProvider, supportedExtensions);
/*     */     } finally {
/* 204 */       if (alcCaps.ALC_EXT_thread_local_context && EXTThreadLocalContext.alcGetThreadContext() != 0L) {
/* 205 */         setCurrentThread(caps);
/*     */       } else {
/* 207 */         setCurrentProcess(caps);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   static ALCapabilities getICD() {
/* 213 */     return ALC.<ALCapabilities>check(icd.get());
/*     */   }
/*     */ 
/*     */   
/*     */   private static interface ICD
/*     */   {
/*     */     default void set(@Nullable ALCapabilities caps) {}
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     ALCapabilities get();
/*     */   }
/*     */ 
/*     */   
/*     */   private static class ICDStatic
/*     */     implements ICD
/*     */   {
/*     */     @Nullable
/*     */     private static ALCapabilities tempCaps;
/*     */     
/*     */     private ICDStatic() {}
/*     */     
/*     */     public void set(@Nullable ALCapabilities caps) {
/* 236 */       if (tempCaps == null) {
/* 237 */         tempCaps = caps;
/* 238 */       } else if (caps != null && caps != tempCaps && ThreadLocalUtil.areCapabilitiesDifferent(tempCaps.addresses, caps.addresses)) {
/* 239 */         APIUtil.apiLog("[WARNING] Incompatible context detected. Falling back to thread/process lookup for AL contexts.");
/* 240 */         AL.icd = AL::getCapabilities;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public ALCapabilities get() {
/* 247 */       return WriteOnce.caps;
/*     */     }
/*     */     
/*     */     private static final class WriteOnce
/*     */     {
/*     */       @Nullable
/* 253 */       static final ALCapabilities caps = AL.ICDStatic.tempCaps;
/*     */       
/*     */       static {
/* 256 */         if (caps == null)
/* 257 */           throw new IllegalStateException("No ALCapabilities instance has been set"); 
/*     */       }
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\AL.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */