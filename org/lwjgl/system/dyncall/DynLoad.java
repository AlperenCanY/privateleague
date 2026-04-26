/*     */ package org.lwjgl.system.dyncall;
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
/*     */ public class DynLoad
/*     */ {
/*     */   static {
/*  25 */     Library.initialize();
/*     */   }
/*     */   protected DynLoad() {
/*  28 */     throw new UnsupportedOperationException();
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
/*     */   @NativeType("DLLib *")
/*     */   public static long dlLoadLibrary(@NativeType("char const *") ByteBuffer libpath) {
/*  43 */     if (Checks.CHECKS) {
/*  44 */       Checks.checkNT1(libpath);
/*     */     }
/*  46 */     return ndlLoadLibrary(MemoryUtil.memAddress(libpath));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("DLLib *")
/*     */   public static long dlLoadLibrary(@NativeType("char const *") CharSequence libpath) {
/*  56 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/*  58 */       stack.nASCII(libpath, true);
/*  59 */       long libpathEncoded = stack.getPointerAddress();
/*  60 */       return ndlLoadLibrary(libpathEncoded);
/*     */     } finally {
/*  62 */       stack.setPointer(stackPointer);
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
/*     */   public static void dlFreeLibrary(@NativeType("DLLib *") long pLib) {
/*  77 */     if (Checks.CHECKS) {
/*  78 */       Checks.check(pLib);
/*     */     }
/*  80 */     ndlFreeLibrary(pLib);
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
/*     */   public static long dlFindSymbol(@NativeType("DLLib *") long pLib, @NativeType("char const *") ByteBuffer pSymbolName) {
/*  97 */     if (Checks.CHECKS) {
/*  98 */       Checks.check(pLib);
/*  99 */       Checks.checkNT1(pSymbolName);
/*     */     } 
/* 101 */     return ndlFindSymbol(pLib, MemoryUtil.memAddress(pSymbolName));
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
/*     */   public static long dlFindSymbol(@NativeType("DLLib *") long pLib, @NativeType("char const *") CharSequence pSymbolName) {
/* 113 */     if (Checks.CHECKS) {
/* 114 */       Checks.check(pLib);
/*     */     }
/* 116 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 118 */       stack.nASCII(pSymbolName, true);
/* 119 */       long pSymbolNameEncoded = stack.getPointerAddress();
/* 120 */       return ndlFindSymbol(pLib, pSymbolNameEncoded);
/*     */     } finally {
/* 122 */       stack.setPointer(stackPointer);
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
/*     */   public static int dlGetLibraryPath(@NativeType("DLLib *") long pLib, @NativeType("char *") ByteBuffer sOut) {
/* 147 */     if (Checks.CHECKS) {
/* 148 */       Checks.check(pLib);
/*     */     }
/* 150 */     return ndlGetLibraryPath(pLib, MemoryUtil.memAddress(sOut), sOut.remaining());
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
/*     */   @NativeType("int")
/*     */   public static String dlGetLibraryPath(@NativeType("DLLib *") long pLib, int bufSize) {
/* 166 */     if (Checks.CHECKS) {
/* 167 */       Checks.check(pLib);
/*     */     }
/* 169 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 171 */       ByteBuffer sOut = stack.malloc(bufSize);
/* 172 */       int __result = ndlGetLibraryPath(pLib, MemoryUtil.memAddress(sOut), bufSize);
/* 173 */       return MemoryUtil.memASCII(sOut, __result - 1);
/*     */     } finally {
/* 175 */       stack.setPointer(stackPointer);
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
/*     */   @NativeType("DLSyms *")
/*     */   public static long dlSymsInit(@NativeType("char const *") ByteBuffer libPath) {
/* 191 */     if (Checks.CHECKS) {
/* 192 */       Checks.checkNT1(libPath);
/*     */     }
/* 194 */     return ndlSymsInit(MemoryUtil.memAddress(libPath));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("DLSyms *")
/*     */   public static long dlSymsInit(@NativeType("char const *") CharSequence libPath) {
/* 204 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 206 */       stack.nASCII(libPath, true);
/* 207 */       long libPathEncoded = stack.getPointerAddress();
/* 208 */       return ndlSymsInit(libPathEncoded);
/*     */     } finally {
/* 210 */       stack.setPointer(stackPointer);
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
/*     */   public static void dlSymsCleanup(@NativeType("DLSyms *") long pSyms) {
/* 225 */     if (Checks.CHECKS) {
/* 226 */       Checks.check(pSyms);
/*     */     }
/* 228 */     ndlSymsCleanup(pSyms);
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
/*     */   public static int dlSymsCount(@NativeType("DLSyms *") long pSyms) {
/* 242 */     if (Checks.CHECKS) {
/* 243 */       Checks.check(pSyms);
/*     */     }
/* 245 */     return ndlSymsCount(pSyms);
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
/*     */   @NativeType("char const *")
/*     */   public static String dlSymsName(@NativeType("DLSyms *") long pSyms, int index) {
/* 261 */     if (Checks.CHECKS) {
/* 262 */       Checks.check(pSyms);
/*     */     }
/* 264 */     long __result = ndlSymsName(pSyms, index);
/* 265 */     return MemoryUtil.memASCIISafe(__result);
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
/*     */   @Nullable
/*     */   @NativeType("char const *")
/*     */   public static String dlSymsNameFromValue(@NativeType("DLSyms *") long pSyms, @NativeType("void *") long value) {
/* 282 */     if (Checks.CHECKS) {
/* 283 */       Checks.check(pSyms);
/* 284 */       Checks.check(value);
/*     */     } 
/* 286 */     long __result = ndlSymsNameFromValue(pSyms, value);
/* 287 */     return MemoryUtil.memASCIISafe(__result);
/*     */   }
/*     */   
/*     */   public static native long ndlLoadLibrary(long paramLong);
/*     */   
/*     */   public static native void ndlFreeLibrary(long paramLong);
/*     */   
/*     */   public static native long ndlFindSymbol(long paramLong1, long paramLong2);
/*     */   
/*     */   public static native int ndlGetLibraryPath(long paramLong1, long paramLong2, int paramInt);
/*     */   
/*     */   public static native long ndlSymsInit(long paramLong);
/*     */   
/*     */   public static native void ndlSymsCleanup(long paramLong);
/*     */   
/*     */   public static native int ndlSymsCount(long paramLong);
/*     */   
/*     */   public static native long ndlSymsName(long paramLong, int paramInt);
/*     */   
/*     */   public static native long ndlSymsNameFromValue(long paramLong1, long paramLong2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\dyncall\DynLoad.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */