/*     */ package org.lwjgl.system.linux;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.Library;
/*     */ import org.lwjgl.system.MemoryStack;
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
/*     */ public class DynamicLinkLoader
/*     */ {
/*     */   public static final int RTLD_LAZY = 1;
/*     */   public static final int RTLD_NOW = 2;
/*     */   public static final int RTLD_BINDING_MASK = 3;
/*     */   public static final int RTLD_NOLOAD = 4;
/*     */   public static final int RTLD_DEEPBIND = 8;
/*     */   public static final int RTLD_GLOBAL = 256;
/*     */   public static final int RTLD_LOCAL = 0;
/*     */   public static final int RTLD_NODELETE = 4096;
/*     */   
/*     */   static {
/*  44 */     Library.initialize();
/*     */   }
/*     */   protected DynamicLinkLoader() {
/*  47 */     throw new UnsupportedOperationException();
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
/*     */   @NativeType("void *")
/*     */   public static long dlopen(@Nullable @NativeType("char const *") ByteBuffer filename, int mode) {
/*  64 */     if (Checks.CHECKS) {
/*  65 */       Checks.checkNT1Safe(filename);
/*     */     }
/*  67 */     return ndlopen(MemoryUtil.memAddressSafe(filename), mode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long dlopen(@Nullable @NativeType("char const *") CharSequence filename, int mode) {
/*  79 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  81 */       stack.nASCIISafe(filename, true);
/*  82 */       long filenameEncoded = (filename == null) ? 0L : stack.getPointerAddress();
/*  83 */       return ndlopen(filenameEncoded, mode);
/*     */     } finally {
/*  85 */       stack.setPointer(stackPointer);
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
/*     */   @Nullable
/*     */   @NativeType("char *")
/*     */   public static String dlerror() {
/* 101 */     long __result = ndlerror();
/* 102 */     return MemoryUtil.memASCIISafe(__result);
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
/*     */   @NativeType("void *")
/*     */   public static long dlsym(@NativeType("void *") long handle, @NativeType("char const *") ByteBuffer name) {
/* 120 */     if (Checks.CHECKS) {
/* 121 */       Checks.check(handle);
/* 122 */       Checks.checkNT1(name);
/*     */     } 
/* 124 */     return ndlsym(handle, MemoryUtil.memAddress(name));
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
/*     */   @NativeType("void *")
/*     */   public static long dlsym(@NativeType("void *") long handle, @NativeType("char const *") CharSequence name) {
/* 137 */     if (Checks.CHECKS) {
/* 138 */       Checks.check(handle);
/*     */     }
/* 140 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 142 */       stack.nASCII(name, true);
/* 143 */       long nameEncoded = stack.getPointerAddress();
/* 144 */       return ndlsym(handle, nameEncoded);
/*     */     } finally {
/* 146 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */   
/*     */   public static int dlclose(@NativeType("void *") long handle) {
/* 162 */     if (Checks.CHECKS) {
/* 163 */       Checks.check(handle);
/*     */     }
/* 165 */     return ndlclose(handle);
/*     */   }
/*     */   
/*     */   public static native long ndlopen(long paramLong, int paramInt);
/*     */   
/*     */   public static native long ndlerror();
/*     */   
/*     */   public static native long ndlsym(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native int ndlclose(long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\DynamicLinkLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */