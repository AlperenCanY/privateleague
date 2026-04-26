/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.util.function.Function;
/*     */ import javax.annotation.Nullable;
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
/*     */ public class Configuration<T>
/*     */ {
/*  28 */   public static final Configuration<String> LIBRARY_PATH = new Configuration("org.lwjgl.librarypath", (StateInit)StateInit.STRING);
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
/*  46 */   public static final Configuration<Object> BUNDLED_LIBRARY_NAME_MAPPER = new Configuration("org.lwjgl.system.bundledLibrary.nameMapper", (StateInit)StateInit.STRING);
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
/*  65 */   public static final Configuration<Object> BUNDLED_LIBRARY_PATH_MAPPER = new Configuration("org.lwjgl.system.bundledLibrary.pathMapper", (StateInit)StateInit.STRING);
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
/*  76 */   public static final Configuration<String> SHARED_LIBRARY_EXTRACT_DIRECTORY = new Configuration("org.lwjgl.system.SharedLibraryExtractDirectory", (StateInit)StateInit.STRING);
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
/* 103 */   public static final Configuration<String> SHARED_LIBRARY_EXTRACT_PATH = new Configuration("org.lwjgl.system.SharedLibraryExtractPath", (StateInit)StateInit.STRING);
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
/* 115 */   public static final Configuration<Boolean> EMULATE_SYSTEM_LOADLIBRARY = new Configuration("org.lwjgl.system.EmulateSystemLoadLibrary", (StateInit)StateInit.BOOLEAN);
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
/* 127 */   public static final Configuration<String> LIBRARY_NAME = new Configuration("org.lwjgl.libname", (StateInit)StateInit.STRING);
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
/* 150 */   public static final Configuration<Object> MEMORY_ALLOCATOR = new Configuration("org.lwjgl.system.allocator", (StateInit)StateInit.STRING);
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
/* 162 */   public static final Configuration<Integer> STACK_SIZE = new Configuration("org.lwjgl.system.stackSize", (StateInit)StateInit.INT);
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
/* 176 */   public static final Configuration<Integer> ARRAY_TLC_SIZE = new Configuration("org.lwjgl.system.arrayTLCSize", (StateInit)StateInit.INT);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 186 */   public static final Configuration<Boolean> DISABLE_CHECKS = new Configuration("org.lwjgl.util.NoChecks", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 196 */   public static final Configuration<Boolean> DISABLE_FUNCTION_CHECKS = new Configuration("org.lwjgl.util.NoFunctionChecks", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 206 */   public static final Configuration<Boolean> DEBUG = new Configuration("org.lwjgl.util.Debug", (StateInit)StateInit.BOOLEAN);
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
/* 217 */   public static final Configuration<Boolean> DEBUG_LOADER = new Configuration("org.lwjgl.util.DebugLoader", (StateInit)StateInit.BOOLEAN);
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
/* 231 */   public static final Configuration<Object> DEBUG_STREAM = new Configuration("org.lwjgl.util.DebugStream", (StateInit)StateInit.STRING);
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
/* 245 */   public static final Configuration<Boolean> DEBUG_MEMORY_ALLOCATOR = new Configuration("org.lwjgl.util.DebugAllocator", (StateInit)StateInit.BOOLEAN);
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
/* 256 */   public static final Configuration<Boolean> DEBUG_MEMORY_ALLOCATOR_INTERNAL = new Configuration("org.lwjgl.util.DebugAllocator.internal", (StateInit)StateInit.BOOLEAN);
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
/* 269 */   public static final Configuration<Boolean> DEBUG_STACK = new Configuration("org.lwjgl.util.DebugStack", (StateInit)StateInit.BOOLEAN);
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
/* 282 */   public static final Configuration<Boolean> DEBUG_FUNCTIONS = new Configuration("org.lwjgl.util.DebugFunctions", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 287 */   public static final Configuration<String> ASSIMP_LIBRARY_NAME = new Configuration("org.lwjgl.assimp.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 292 */   public static final Configuration<String> BGFX_LIBRARY_NAME = new Configuration("org.lwjgl.bgfx.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 297 */   public static final Configuration<String> CUDA_LIBRARY_NAME = new Configuration("org.lwjgl.cuda.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 307 */   public static final Configuration<String> CUDA_TOOLKIT_VERSION = new Configuration("org.lwjgl.cuda.toolkit.version", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 317 */   public static final Configuration<String> CUDA_TOOLKIT_PATH = new Configuration("org.lwjgl.cuda.toolkit.path", (StateInit)StateInit.STRING);
/*     */ 
/*     */   
/* 320 */   public static final Configuration<String> CUDA_NVRTC_LIBRARY_NAME = new Configuration("org.lwjgl.cuda.nvrtc.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */   
/* 323 */   public static final Configuration<String> CUDA_NVRTC_BUILTINS_LIBRARY_NAME = new Configuration("org.lwjgl.cuda.nvrtc-builtins.libname", (StateInit)StateInit.STRING);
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
/* 335 */   public static final Configuration<Boolean> CUDA_API_PER_THREAD_DEFAULT_STREAM = new Configuration("org.lwjgl.cuda.ptds", (StateInit)StateInit.BOOLEAN);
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
/* 346 */   public static final Configuration<Boolean> EGL_EXPLICIT_INIT = new Configuration("org.lwjgl.egl.explicitInit", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */   
/* 349 */   public static final Configuration<String> EGL_LIBRARY_NAME = new Configuration("org.lwjgl.egl.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 354 */   public static final Configuration<String> GLFW_LIBRARY_NAME = new Configuration("org.lwjgl.glfw.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 364 */   public static final Configuration<Boolean> GLFW_CHECK_THREAD0 = new Configuration("org.lwjgl.glfw.checkThread0", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 369 */   public static final Configuration<String> JAWT_LIBRARY_NAME = new Configuration("org.lwjgl.system.jawt.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 374 */   public static final Configuration<String> JEMALLOC_LIBRARY_NAME = new Configuration("org.lwjgl.system.jemalloc.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 379 */   public static final Configuration<String> LLVM_LIBRARY_NAME = new Configuration("org.lwjgl.llvm.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */   
/* 382 */   public static final Configuration<String> LLVM_CLANG_LIBRARY_NAME = new Configuration("org.lwjgl.llvm.clang.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */   
/* 385 */   public static final Configuration<String> LLVM_LTO_LIBRARY_NAME = new Configuration("org.lwjgl.llvm.lto.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 390 */   public static final Configuration<String> ODBC_LIBRARY_NAME = new Configuration("org.lwjgl.odbc.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 395 */   public static final Configuration<Boolean> OPENAL_EXPLICIT_INIT = new Configuration("org.lwjgl.openal.explicitInit", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */   
/* 398 */   public static final Configuration<String> OPENAL_LIBRARY_NAME = new Configuration("org.lwjgl.openal.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 403 */   public static final Configuration<Boolean> OPENCL_EXPLICIT_INIT = new Configuration("org.lwjgl.opencl.explicitInit", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */   
/* 406 */   public static final Configuration<String> OPENCL_LIBRARY_NAME = new Configuration("org.lwjgl.opencl.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 411 */   public static final Configuration<Boolean> OPENGL_EXPLICIT_INIT = new Configuration("org.lwjgl.opengl.explicitInit", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */   
/* 414 */   public static final Configuration<String> OPENGL_LIBRARY_NAME = new Configuration("org.lwjgl.opengl.libname", (StateInit)StateInit.STRING);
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
/* 427 */   public static final Configuration<Object> OPENGL_MAXVERSION = new Configuration("org.lwjgl.opengl.maxVersion", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 432 */   public static final Configuration<Boolean> OPENGLES_EXPLICIT_INIT = new Configuration("org.lwjgl.opengles.explicitInit", (StateInit)StateInit.BOOLEAN);
/*     */ 
/*     */   
/* 435 */   public static final Configuration<String> OPENGLES_LIBRARY_NAME = new Configuration("org.lwjgl.opengles.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */   
/* 438 */   public static final Configuration<Object> OPENGLES_MAXVERSION = new Configuration("org.lwjgl.opengles.maxVersion", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 443 */   public static final Configuration<String> OPENVR_LIBRARY_NAME = new Configuration("org.lwjgl.openvr.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 448 */   public static final Configuration<String> OPUS_LIBRARY_NAME = new Configuration("org.lwjgl.opus.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 453 */   public static final Configuration<String> SHADERC_LIBRARY_NAME = new Configuration("org.lwjgl.shaderc.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */   
/* 456 */   public static final Configuration<String> SHADERC_SPVC_LIBRARY_NAME = new Configuration("org.lwjgl.shaderc.spvc.libname", (StateInit)StateInit.STRING);
/*     */ 
/*     */   
/*     */   private final String property;
/*     */   
/* 461 */   public static final Configuration<Boolean> VULKAN_EXPLICIT_INIT = new Configuration("org.lwjgl.vulkan.explicitInit", (StateInit)StateInit.BOOLEAN);
/*     */   @Nullable
/*     */   private T state;
/* 464 */   public static final Configuration<String> VULKAN_LIBRARY_NAME = new Configuration("org.lwjgl.vulkan.libname", (StateInit)StateInit.STRING);
/*     */   
/*     */   private static interface StateInit<T> extends Function<String, T> { static {
/* 467 */       BOOLEAN = (property -> {
/*     */           String value = System.getProperty(property);
/*     */           return (value == null) ? null : Boolean.valueOf(Boolean.parseBoolean(value));
/*     */         });
/*     */     }
/* 472 */     public static final StateInit<Integer> INT = Integer::getInteger;
/*     */     public static final StateInit<Boolean> BOOLEAN;
/* 474 */     public static final StateInit<String> STRING = System::getProperty; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Configuration(String property, StateInit<? extends T> init) {
/* 483 */     this.property = property;
/* 484 */     this.state = init.apply(property);
/*     */   }
/*     */   
/*     */   public String getProperty() {
/* 488 */     return this.property;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(@Nullable T value) {
/* 497 */     this.state = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public T get() {
/* 507 */     return this.state;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T get(T defaultValue) {
/* 518 */     T state = this.state;
/* 519 */     if (state == null) {
/* 520 */       state = defaultValue;
/*     */     }
/*     */     
/* 523 */     return state;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\Configuration.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */