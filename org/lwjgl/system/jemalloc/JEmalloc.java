/*     */ package org.lwjgl.system.jemalloc;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.Configuration;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.Library;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Platform;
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
/*     */ public class JEmalloc
/*     */ {
/*     */   public static final int JEMALLOC_VERSION_MAJOR = 5;
/*     */   public static final int JEMALLOC_VERSION_MINOR = 2;
/*     */   public static final int JEMALLOC_VERSION_BUGFIX = 0;
/*     */   public static final int JEMALLOC_VERSION_NREV = 0;
/*     */   public static final String JEMALLOC_VERSION_GID = "b0b3e49a54ec29e32636f4577d9d5a896d67fd20";
/*     */   public static final String JEMALLOC_VERSION = "5.2.0-0-gb0b3e49a54ec29e32636f4577d9d5a896d67fd20";
/*     */   public static final int MALLOCX_ZERO = 64;
/*  63 */   public static final int MALLOCX_TCACHE_NONE = MALLOCX_TCACHE(-1);
/*     */ 
/*     */   
/*     */   public static final int MALLCTL_ARENAS_ALL = 4096;
/*     */   
/*     */   public static final int MALLCTL_ARENAS_DESTROYED = 4097;
/*     */ 
/*     */   
/*     */   protected JEmalloc() {
/*  72 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*  75 */   private static final SharedLibrary JEMALLOC = Library.loadNative(JEmalloc.class, "org.lwjgl.jemalloc", (String)Configuration.JEMALLOC_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("jemalloc")), true);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Functions
/*     */   {
/*  84 */     public static final long malloc_message = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_malloc_message");
/*  85 */     public static final long malloc = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_malloc");
/*  86 */     public static final long calloc = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_calloc");
/*  87 */     public static final long posix_memalign = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_posix_memalign");
/*  88 */     public static final long aligned_alloc = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_aligned_alloc");
/*  89 */     public static final long realloc = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_realloc");
/*  90 */     public static final long free = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_free");
/*  91 */     public static final long mallocx = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_mallocx");
/*  92 */     public static final long rallocx = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_rallocx");
/*  93 */     public static final long xallocx = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_xallocx");
/*  94 */     public static final long sallocx = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_sallocx");
/*  95 */     public static final long dallocx = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_dallocx");
/*  96 */     public static final long sdallocx = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_sdallocx");
/*  97 */     public static final long nallocx = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_nallocx");
/*  98 */     public static final long mallctl = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_mallctl");
/*  99 */     public static final long mallctlnametomib = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_mallctlnametomib");
/* 100 */     public static final long mallctlbymib = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_mallctlbymib");
/* 101 */     public static final long malloc_stats_print = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_malloc_stats_print");
/* 102 */     public static final long malloc_usable_size = APIUtil.apiGetFunctionAddress((FunctionProvider)JEmalloc.JEMALLOC, "je_malloc_usable_size");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static SharedLibrary getLibrary() {
/* 108 */     return JEMALLOC;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/* 114 */     if (Platform.get() == Platform.WINDOWS) {
/* 115 */       nje_free(nje_malloc(8L));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void (*) (void *, char const *) *")
/*     */   public static PointerBuffer je_malloc_message() {
/* 124 */     long __result = Functions.malloc_message;
/* 125 */     return MemoryUtil.memPointerBuffer(__result, 1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_malloc(long size) {
/* 132 */     long __functionAddress = Functions.malloc;
/* 133 */     return JNI.invokePP(size, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer je_malloc(@NativeType("size_t") long size) {
/* 145 */     long __result = nje_malloc(size);
/* 146 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_calloc(long num, long size) {
/* 153 */     long __functionAddress = Functions.calloc;
/* 154 */     return JNI.invokePPP(num, size, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer je_calloc(@NativeType("size_t") long num, @NativeType("size_t") long size) {
/* 167 */     long __result = nje_calloc(num, size);
/* 168 */     return MemoryUtil.memByteBufferSafe(__result, (int)num * (int)size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nje_posix_memalign(long memptr, long alignment, long size) {
/* 175 */     long __functionAddress = Functions.posix_memalign;
/* 176 */     return JNI.invokePPPI(memptr, alignment, size, __functionAddress);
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
/*     */   public static int je_posix_memalign(@NativeType("void **") PointerBuffer memptr, @NativeType("size_t") long alignment, @NativeType("size_t") long size) {
/* 188 */     if (Checks.CHECKS) {
/* 189 */       Checks.check((CustomBuffer)memptr, 1);
/*     */     }
/* 191 */     return nje_posix_memalign(MemoryUtil.memAddress((CustomBuffer)memptr), alignment, size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_aligned_alloc(long alignment, long size) {
/* 198 */     long __functionAddress = Functions.aligned_alloc;
/* 199 */     return JNI.invokePPP(alignment, size, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer je_aligned_alloc(@NativeType("size_t") long alignment, @NativeType("size_t") long size) {
/* 212 */     long __result = nje_aligned_alloc(alignment, size);
/* 213 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_realloc(long ptr, long size) {
/* 220 */     long __functionAddress = Functions.realloc;
/* 221 */     return JNI.invokePPP(ptr, size, __functionAddress);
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer je_realloc(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size) {
/* 237 */     long __result = nje_realloc(MemoryUtil.memAddressSafe(ptr), size);
/* 238 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nje_free(long ptr) {
/* 245 */     long __functionAddress = Functions.free;
/* 246 */     JNI.invokePV(ptr, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_free(@Nullable @NativeType("void *") ByteBuffer ptr) {
/* 255 */     nje_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_free(@Nullable @NativeType("void *") ShortBuffer ptr) {
/* 264 */     nje_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_free(@Nullable @NativeType("void *") IntBuffer ptr) {
/* 273 */     nje_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_free(@Nullable @NativeType("void *") LongBuffer ptr) {
/* 282 */     nje_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_free(@Nullable @NativeType("void *") FloatBuffer ptr) {
/* 291 */     nje_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_free(@Nullable @NativeType("void *") DoubleBuffer ptr) {
/* 300 */     nje_free(MemoryUtil.memAddressSafe(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_free(@Nullable @NativeType("void *") PointerBuffer ptr) {
/* 309 */     nje_free(MemoryUtil.memAddressSafe((Pointer)ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_mallocx(long size, int flags) {
/* 316 */     long __functionAddress = Functions.mallocx;
/* 317 */     return JNI.invokePP(size, flags, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer je_mallocx(@NativeType("size_t") long size, int flags) {
/* 330 */     long __result = nje_mallocx(size, flags);
/* 331 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_rallocx(long ptr, long size, int flags) {
/* 338 */     long __functionAddress = Functions.rallocx;
/* 339 */     return JNI.invokePPP(ptr, size, flags, __functionAddress);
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer je_rallocx(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size, int flags) {
/* 354 */     long __result = nje_rallocx(MemoryUtil.memAddressSafe(ptr), size, flags);
/* 355 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_xallocx(long ptr, long size, long extra, int flags) {
/* 362 */     long __functionAddress = Functions.xallocx;
/* 363 */     return JNI.invokePPPP(ptr, size, extra, flags, __functionAddress);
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
/*     */   @NativeType("size_t")
/*     */   public static long je_xallocx(@Nullable @NativeType("void *") ByteBuffer ptr, @NativeType("size_t") long size, @NativeType("size_t") long extra, int flags) {
/* 378 */     return nje_xallocx(MemoryUtil.memAddressSafe(ptr), size, extra, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_sallocx(long ptr, int flags) {
/* 385 */     long __functionAddress = Functions.sallocx;
/* 386 */     return JNI.invokePP(ptr, flags, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("size_t")
/*     */   public static long je_sallocx(@NativeType("void const *") ByteBuffer ptr, int flags) {
/* 397 */     return nje_sallocx(MemoryUtil.memAddress(ptr), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nje_dallocx(long ptr, int flags) {
/* 404 */     long __functionAddress = Functions.dallocx;
/* 405 */     JNI.invokePV(ptr, flags, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_dallocx(@NativeType("void *") ByteBuffer ptr, int flags) {
/* 415 */     nje_dallocx(MemoryUtil.memAddress(ptr), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_dallocx(@NativeType("void *") ShortBuffer ptr, int flags) {
/* 425 */     nje_dallocx(MemoryUtil.memAddress(ptr), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_dallocx(@NativeType("void *") IntBuffer ptr, int flags) {
/* 435 */     nje_dallocx(MemoryUtil.memAddress(ptr), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_dallocx(@NativeType("void *") LongBuffer ptr, int flags) {
/* 445 */     nje_dallocx(MemoryUtil.memAddress(ptr), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_dallocx(@NativeType("void *") FloatBuffer ptr, int flags) {
/* 455 */     nje_dallocx(MemoryUtil.memAddress(ptr), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_dallocx(@NativeType("void *") DoubleBuffer ptr, int flags) {
/* 465 */     nje_dallocx(MemoryUtil.memAddress(ptr), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_dallocx(@NativeType("void *") PointerBuffer ptr, int flags) {
/* 475 */     nje_dallocx(MemoryUtil.memAddress((CustomBuffer)ptr), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nje_sdallocx(long ptr, long size, int flags) {
/* 486 */     long __functionAddress = Functions.sdallocx;
/* 487 */     JNI.invokePPV(ptr, size, flags, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_sdallocx(@NativeType("void *") ByteBuffer ptr, int flags) {
/* 497 */     nje_sdallocx(MemoryUtil.memAddress(ptr), ptr.remaining(), flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_sdallocx(@NativeType("void *") ShortBuffer ptr, int flags) {
/* 507 */     nje_sdallocx(MemoryUtil.memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 1L, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_sdallocx(@NativeType("void *") IntBuffer ptr, int flags) {
/* 517 */     nje_sdallocx(MemoryUtil.memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 2L, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_sdallocx(@NativeType("void *") LongBuffer ptr, int flags) {
/* 527 */     nje_sdallocx(MemoryUtil.memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 3L, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_sdallocx(@NativeType("void *") FloatBuffer ptr, int flags) {
/* 537 */     nje_sdallocx(MemoryUtil.memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 2L, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_sdallocx(@NativeType("void *") DoubleBuffer ptr, int flags) {
/* 547 */     nje_sdallocx(MemoryUtil.memAddress(ptr), Integer.toUnsignedLong(ptr.remaining()) << 3L, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void je_sdallocx(@NativeType("void *") PointerBuffer ptr, int flags) {
/* 557 */     nje_sdallocx(MemoryUtil.memAddress((CustomBuffer)ptr), Integer.toUnsignedLong(ptr.remaining()) << Pointer.POINTER_SHIFT, flags);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_nallocx(long size, int flags) {
/* 564 */     long __functionAddress = Functions.nallocx;
/* 565 */     return JNI.invokePP(size, flags, __functionAddress);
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer je_nallocx(@NativeType("size_t") long size, int flags) {
/* 579 */     long __result = nje_nallocx(size, flags);
/* 580 */     return MemoryUtil.memByteBufferSafe(__result, (int)size);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nje_mallctl(long name, long oldp, long oldlenp, long newp, long newlen) {
/* 591 */     long __functionAddress = Functions.mallctl;
/* 592 */     return JNI.invokePPPPPI(name, oldp, oldlenp, newp, newlen, __functionAddress);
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
/*     */   public static int je_mallctl(@NativeType("char const *") ByteBuffer name, @Nullable @NativeType("void *") ByteBuffer oldp, @Nullable @NativeType("size_t *") PointerBuffer oldlenp, @Nullable @NativeType("void *") ByteBuffer newp) {
/* 609 */     if (Checks.CHECKS) {
/* 610 */       Checks.checkNT1(name);
/* 611 */       Checks.checkSafe((CustomBuffer)oldlenp, 1);
/*     */     } 
/* 613 */     return nje_mallctl(MemoryUtil.memAddress(name), MemoryUtil.memAddressSafe(oldp), MemoryUtil.memAddressSafe((Pointer)oldlenp), MemoryUtil.memAddressSafe(newp), Checks.remainingSafe(newp));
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
/*     */   public static int je_mallctl(@NativeType("char const *") CharSequence name, @Nullable @NativeType("void *") ByteBuffer oldp, @Nullable @NativeType("size_t *") PointerBuffer oldlenp, @Nullable @NativeType("void *") ByteBuffer newp) {
/* 630 */     if (Checks.CHECKS) {
/* 631 */       Checks.checkSafe((CustomBuffer)oldlenp, 1);
/*     */     }
/* 633 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 635 */       stack.nASCII(name, true);
/* 636 */       long nameEncoded = stack.getPointerAddress();
/* 637 */       return nje_mallctl(nameEncoded, MemoryUtil.memAddressSafe(oldp), MemoryUtil.memAddressSafe((Pointer)oldlenp), MemoryUtil.memAddressSafe(newp), Checks.remainingSafe(newp));
/*     */     } finally {
/* 639 */       stack.setPointer(stackPointer);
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
/*     */   public static int nje_mallctlnametomib(long name, long mibp, long miblenp) {
/* 651 */     long __functionAddress = Functions.mallctlnametomib;
/* 652 */     return JNI.invokePPPI(name, mibp, miblenp, __functionAddress);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int je_mallctlnametomib(@NativeType("char const *") ByteBuffer name, @NativeType("size_t *") PointerBuffer mibp, @NativeType("size_t *") PointerBuffer miblenp) {
/* 687 */     if (Checks.CHECKS) {
/* 688 */       Checks.checkNT1(name);
/* 689 */       Checks.check((CustomBuffer)miblenp, 1);
/* 690 */       Checks.check((CustomBuffer)mibp, miblenp.get(miblenp.position()));
/*     */     } 
/* 692 */     return nje_mallctlnametomib(MemoryUtil.memAddress(name), MemoryUtil.memAddress((CustomBuffer)mibp), MemoryUtil.memAddress((CustomBuffer)miblenp));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int je_mallctlnametomib(@NativeType("char const *") CharSequence name, @NativeType("size_t *") PointerBuffer mibp, @NativeType("size_t *") PointerBuffer miblenp) {
/* 727 */     if (Checks.CHECKS) {
/* 728 */       Checks.check((CustomBuffer)miblenp, 1);
/* 729 */       Checks.check((CustomBuffer)mibp, miblenp.get(miblenp.position()));
/*     */     } 
/* 731 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 733 */       stack.nASCII(name, true);
/* 734 */       long nameEncoded = stack.getPointerAddress();
/* 735 */       return nje_mallctlnametomib(nameEncoded, MemoryUtil.memAddress((CustomBuffer)mibp), MemoryUtil.memAddress((CustomBuffer)miblenp));
/*     */     } finally {
/* 737 */       stack.setPointer(stackPointer);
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
/*     */   public static int nje_mallctlbymib(long mib, long miblen, long oldp, long oldlenp, long newp, long newlen) {
/* 750 */     long __functionAddress = Functions.mallctlbymib;
/* 751 */     return JNI.invokePPPPPPI(mib, miblen, oldp, oldlenp, newp, newlen, __functionAddress);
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
/*     */   public static int je_mallctlbymib(@NativeType("size_t const *") PointerBuffer mib, @Nullable @NativeType("void *") ByteBuffer oldp, @Nullable @NativeType("size_t *") PointerBuffer oldlenp, @Nullable @NativeType("void *") ByteBuffer newp) {
/* 763 */     if (Checks.CHECKS) {
/* 764 */       Checks.checkSafe((CustomBuffer)oldlenp, 1);
/*     */     }
/* 766 */     return nje_mallctlbymib(MemoryUtil.memAddress((CustomBuffer)mib), mib.remaining(), MemoryUtil.memAddressSafe(oldp), MemoryUtil.memAddressSafe((Pointer)oldlenp), MemoryUtil.memAddressSafe(newp), Checks.remainingSafe(newp));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nje_malloc_stats_print(long write_cb, long cbopaque, long opts) {
/* 773 */     long __functionAddress = Functions.malloc_stats_print;
/* 774 */     JNI.invokePPPV(write_cb, cbopaque, opts, __functionAddress);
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
/*     */   public static void je_malloc_stats_print(@Nullable @NativeType("void (*) (void *, char const *)") MallocMessageCallbackI write_cb, @NativeType("void *") long cbopaque, @Nullable @NativeType("char const *") ByteBuffer opts) {
/* 791 */     if (Checks.CHECKS) {
/* 792 */       Checks.checkNT1Safe(opts);
/*     */     }
/* 794 */     nje_malloc_stats_print(MemoryUtil.memAddressSafe((Pointer)write_cb), cbopaque, MemoryUtil.memAddressSafe(opts));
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
/*     */   public static void je_malloc_stats_print(@Nullable @NativeType("void (*) (void *, char const *)") MallocMessageCallbackI write_cb, @NativeType("void *") long cbopaque, @Nullable @NativeType("char const *") CharSequence opts) {
/* 811 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 813 */       stack.nASCIISafe(opts, true);
/* 814 */       long optsEncoded = (opts == null) ? 0L : stack.getPointerAddress();
/* 815 */       nje_malloc_stats_print(MemoryUtil.memAddressSafe((Pointer)write_cb), cbopaque, optsEncoded);
/*     */     } finally {
/* 817 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nje_malloc_usable_size(long ptr) {
/* 825 */     long __functionAddress = Functions.malloc_usable_size;
/* 826 */     return JNI.invokePP(ptr, __functionAddress);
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
/*     */   @NativeType("size_t")
/*     */   public static long je_malloc_usable_size(@NativeType("void const *") ByteBuffer ptr) {
/* 839 */     return nje_malloc_usable_size(MemoryUtil.memAddress(ptr));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int MALLOCX_LG_ALIGN(int la) {
/* 849 */     return la;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int MALLOCX_ALIGN(int a) {
/* 859 */     return Integer.numberOfTrailingZeros(a);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int MALLOCX_TCACHE(int tc) {
/* 869 */     return tc + 2 << 8;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int MALLOCX_ARENA(int a) {
/* 879 */     return a + 1 << 20;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\JEmalloc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */