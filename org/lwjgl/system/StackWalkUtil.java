/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.util.Arrays;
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
/*     */ final class StackWalkUtil
/*     */ {
/*     */   static StackTraceElement[] stackWalkArray(Object[] a) {
/*  21 */     return (StackTraceElement[])a;
/*     */   }
/*     */   
/*     */   static Object stackWalkGetMethod(Class<?> after) {
/*  25 */     StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
/*     */     
/*  27 */     for (int i = 3; i < stackTrace.length; i++) {
/*  28 */       if (!stackTrace[i].getClassName().startsWith(after.getName())) {
/*  29 */         return stackTrace[i];
/*     */       }
/*     */     } 
/*     */     
/*  33 */     throw new IllegalStateException();
/*     */   }
/*     */   
/*     */   private static boolean isSameMethod(StackTraceElement a, StackTraceElement b) {
/*  37 */     return isSameMethod(a, b, b.getMethodName());
/*     */   }
/*     */   
/*     */   private static boolean isSameMethod(StackTraceElement a, StackTraceElement b, String methodName) {
/*  41 */     return (a.getMethodName().equals(methodName) && a
/*  42 */       .getClassName().equals(b.getClassName()) && a
/*  43 */       .getFileName().equals(b.getFileName()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isAutoCloseable(StackTraceElement element, StackTraceElement pushed) {
/*  48 */     if (isSameMethod(element, pushed, "$closeResource")) {
/*  49 */       return true;
/*     */     }
/*     */ 
/*     */     
/*  53 */     if ("closeFinally".equals(element.getMethodName()) && "AutoCloseable.kt".equals(element.getFileName())) {
/*  54 */       return true;
/*     */     }
/*     */     
/*  57 */     return false;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   static Object stackWalkCheckPop(Class<?> after, Object pushedObj) {
/*  62 */     StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
/*     */     
/*  64 */     for (int i = 3; i < stackTrace.length; ) {
/*  65 */       StackTraceElement element = stackTrace[i];
/*  66 */       if (element.getClassName().startsWith(after.getName())) {
/*     */         i++;
/*     */         continue;
/*     */       } 
/*  70 */       StackTraceElement pushed = (StackTraceElement)pushedObj;
/*  71 */       if (isSameMethod(element, pushed)) {
/*  72 */         return null;
/*     */       }
/*     */       
/*  75 */       if (isAutoCloseable(element, pushed) && i + 1 < stackTrace.length) {
/*     */ 
/*     */ 
/*     */         
/*  79 */         element = stackTrace[i + 1];
/*  80 */         if (isSameMethod(pushed, stackTrace[i + 1])) {
/*  81 */           return null;
/*     */         }
/*     */       } 
/*     */       
/*  85 */       return element;
/*     */     } 
/*     */     
/*  88 */     throw new IllegalStateException();
/*     */   }
/*     */   
/*     */   static Object[] stackWalkGetTrace() {
/*  92 */     StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
/*     */     
/*  94 */     int i = 3;
/*  95 */     for (; i < stackTrace.length && 
/*  96 */       stackTrace[i].getClassName().startsWith("org.lwjgl.system.Memory"); i++);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     return Arrays.copyOfRange((Object[])stackTrace, i, stackTrace.length);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\StackWalkUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */