/*     */ package org.lwjgl.system.windows;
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
/*     */ public class WinBase
/*     */ {
/*     */   public static final int FALSE = 0;
/*     */   public static final int TRUE = 1;
/*     */   
/*     */   static {
/*  26 */     Library.initialize();
/*     */   }
/*     */   protected WinBase() {
/*  29 */     throw new UnsupportedOperationException();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("HMODULE")
/*     */   public static long GetModuleHandle(@Nullable @NativeType("LPCTSTR") ByteBuffer moduleName) {
/*  73 */     if (Checks.CHECKS) {
/*  74 */       Checks.checkNT2Safe(moduleName);
/*     */     }
/*  76 */     return nGetModuleHandle(MemoryUtil.memAddressSafe(moduleName));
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
/*     */   @NativeType("HMODULE")
/*     */   public static long GetModuleHandle(@Nullable @NativeType("LPCTSTR") CharSequence moduleName) {
/*  91 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  93 */       stack.nUTF16Safe(moduleName, true);
/*  94 */       long moduleNameEncoded = (moduleName == null) ? 0L : stack.getPointerAddress();
/*  95 */       return nGetModuleHandle(moduleNameEncoded);
/*     */     } finally {
/*  97 */       stack.setPointer(stackPointer);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("HMODULE")
/*     */   public static long LoadLibrary(@NativeType("LPCTSTR") ByteBuffer name) {
/* 125 */     if (Checks.CHECKS) {
/* 126 */       Checks.checkNT2(name);
/*     */     }
/* 128 */     return nLoadLibrary(MemoryUtil.memAddress(name));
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
/*     */   @NativeType("HMODULE")
/*     */   public static long LoadLibrary(@NativeType("LPCTSTR") CharSequence name) {
/* 150 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 152 */       stack.nUTF16(name, true);
/* 153 */       long nameEncoded = stack.getPointerAddress();
/* 154 */       return nLoadLibrary(nameEncoded);
/*     */     } finally {
/* 156 */       stack.setPointer(stackPointer);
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
/*     */   
/*     */   @NativeType("FARPROC")
/*     */   public static long GetProcAddress(@NativeType("HMODULE") long handle, @NativeType("LPCSTR") ByteBuffer name) {
/* 174 */     if (Checks.CHECKS) {
/* 175 */       Checks.check(handle);
/* 176 */       Checks.checkNT1(name);
/*     */     } 
/* 178 */     return nGetProcAddress(handle, MemoryUtil.memAddress(name));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("FARPROC")
/*     */   public static long GetProcAddress(@NativeType("HMODULE") long handle, @NativeType("LPCSTR") CharSequence name) {
/* 190 */     if (Checks.CHECKS) {
/* 191 */       Checks.check(handle);
/*     */     }
/* 193 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 195 */       stack.nASCII(name, true);
/* 196 */       long nameEncoded = stack.getPointerAddress();
/* 197 */       return nGetProcAddress(handle, nameEncoded);
/*     */     } finally {
/* 199 */       stack.setPointer(stackPointer);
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
/*     */   @NativeType("BOOL")
/*     */   public static boolean FreeLibrary(@NativeType("HMODULE") long handle) {
/* 216 */     if (Checks.CHECKS) {
/* 217 */       Checks.check(handle);
/*     */     }
/* 219 */     return (nFreeLibrary(handle) != 0);
/*     */   }
/*     */   
/*     */   @NativeType("DWORD")
/*     */   public static native int GetLastError();
/*     */   
/*     */   @NativeType("DWORD")
/*     */   public static native int getLastError();
/*     */   
/*     */   public static native long nGetModuleHandle(long paramLong);
/*     */   
/*     */   public static native long nLoadLibrary(long paramLong);
/*     */   
/*     */   public static native long nGetProcAddress(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native int nFreeLibrary(long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\WinBase.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */