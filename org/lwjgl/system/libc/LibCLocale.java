/*     */ package org.lwjgl.system.libc;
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
/*     */ public class LibCLocale
/*     */ {
/*     */   static {
/*  21 */     Library.initialize();
/*     */   }
/*     */   protected LibCLocale() {
/*  24 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  32 */   public static final int LC_ALL = LC_ALL();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  39 */   public static final int LC_COLLATE = LC_COLLATE();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  46 */   public static final int LC_CTYPE = LC_CTYPE();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  53 */   public static final int LC_MONETARY = LC_MONETARY();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  60 */   public static final int LC_NUMERIC = LC_NUMERIC();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  67 */   public static final int LC_TIME = LC_TIME();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   public static String setlocale(int category, @NativeType("char const *") ByteBuffer locale) {
/*  92 */     if (Checks.CHECKS) {
/*  93 */       Checks.checkNT1(locale);
/*     */     }
/*  95 */     long __result = nsetlocale(category, MemoryUtil.memAddress(locale));
/*  96 */     return MemoryUtil.memASCIISafe(__result);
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
/*     */   @Nullable
/*     */   @NativeType("char *")
/*     */   public static String setlocale(int category, @NativeType("char const *") CharSequence locale) {
/* 117 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 119 */       stack.nASCII(locale, true);
/* 120 */       long localeEncoded = stack.getPointerAddress();
/* 121 */       long __result = nsetlocale(category, localeEncoded);
/* 122 */       return MemoryUtil.memASCIISafe(__result);
/*     */     } finally {
/* 124 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static native int LC_ALL();
/*     */   
/*     */   private static native int LC_COLLATE();
/*     */   
/*     */   private static native int LC_CTYPE();
/*     */   
/*     */   private static native int LC_MONETARY();
/*     */   
/*     */   private static native int LC_NUMERIC();
/*     */   
/*     */   private static native int LC_TIME();
/*     */   
/*     */   public static native long nsetlocale(int paramInt, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\libc\LibCLocale.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */