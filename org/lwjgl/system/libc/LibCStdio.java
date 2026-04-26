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
/*     */ public class LibCStdio
/*     */ {
/*     */   static {
/*  21 */     Library.initialize();
/*     */   }
/*     */   protected LibCStdio() {
/*  24 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  33 */   public static final long sscanf = sscanf();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int vsscanf(@NativeType("char const *") ByteBuffer buffer, @NativeType("char const *") ByteBuffer format, @NativeType("va_list") long vlist) {
/*  51 */     if (Checks.CHECKS) {
/*  52 */       Checks.checkNT1(buffer);
/*  53 */       Checks.checkNT1(format);
/*  54 */       Checks.check(vlist);
/*     */     } 
/*  56 */     return nvsscanf(MemoryUtil.memAddress(buffer), MemoryUtil.memAddress(format), vlist);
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
/*     */   public static int vsscanf(@NativeType("char const *") CharSequence buffer, @NativeType("char const *") CharSequence format, @NativeType("va_list") long vlist) {
/*  70 */     if (Checks.CHECKS) {
/*  71 */       Checks.check(vlist);
/*     */     }
/*  73 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  75 */       stack.nASCII(buffer, true);
/*  76 */       long bufferEncoded = stack.getPointerAddress();
/*  77 */       stack.nASCII(format, true);
/*  78 */       long formatEncoded = stack.getPointerAddress();
/*  79 */       return nvsscanf(bufferEncoded, formatEncoded, vlist);
/*     */     } finally {
/*  81 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  91 */   public static final long sprintf = sprintf();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  99 */   public static final long snprintf = snprintf();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int vsnprintf(@Nullable @NativeType("char *") ByteBuffer buffer, @NativeType("char const *") ByteBuffer format, @NativeType("va_list") long vlist) {
/* 123 */     if (Checks.CHECKS) {
/* 124 */       Checks.checkNT1(format);
/* 125 */       Checks.check(vlist);
/*     */     } 
/* 127 */     return nvsnprintf(MemoryUtil.memAddressSafe(buffer), Checks.remainingSafe(buffer), MemoryUtil.memAddress(format), vlist);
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
/*     */   public static int vsnprintf(@Nullable @NativeType("char *") ByteBuffer buffer, @NativeType("char const *") CharSequence format, @NativeType("va_list") long vlist) {
/* 143 */     if (Checks.CHECKS) {
/* 144 */       Checks.check(vlist);
/*     */     }
/* 146 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 148 */       stack.nASCII(format, true);
/* 149 */       long formatEncoded = stack.getPointerAddress();
/* 150 */       return nvsnprintf(MemoryUtil.memAddressSafe(buffer), Checks.remainingSafe(buffer), formatEncoded, vlist);
/*     */     } finally {
/* 152 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   @NativeType("void *")
/*     */   private static native long sscanf();
/*     */   
/*     */   public static native int nvsscanf(long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   @NativeType("void *")
/*     */   private static native long sprintf();
/*     */   
/*     */   @NativeType("void *")
/*     */   private static native long snprintf();
/*     */   
/*     */   public static native int nvsnprintf(long paramLong1, long paramLong2, long paramLong3, long paramLong4);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\libc\LibCStdio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */