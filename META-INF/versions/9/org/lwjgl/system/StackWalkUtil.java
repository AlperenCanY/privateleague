/*    */ package META-INF.versions.9.org.lwjgl.system;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import java.util.Iterator;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Supplier;
/*    */ import java.util.stream.Stream;
/*    */ import org.lwjgl.system.APIUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ final class StackWalkUtil
/*    */ {
/*    */   static {
/* 15 */     APIUtil.apiLog("Java 9 stack walker enabled");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static StackTraceElement[] stackWalkArray(Object[] a) {
/* 22 */     return (StackTraceElement[])Arrays.<StackWalker.StackFrame>stream((StackWalker.StackFrame[])a)
/* 23 */       .map(StackWalker.StackFrame::toStackTraceElement)
/* 24 */       .toArray(x$0 -> new StackTraceElement[x$0]);
/*    */   }
/*    */   
/*    */   static Object stackWalkGetMethod(Class<?> after) {
/* 28 */     return ((Optional)StackWalker.getInstance()
/* 29 */       .<Optional>walk(s -> s.skip(2L).filter(()).findFirst()))
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 34 */       .orElseThrow(IllegalStateException::new);
/*    */   }
/*    */   
/*    */   private static boolean isSameMethod(StackWalker.StackFrame a, StackWalker.StackFrame b) {
/* 38 */     return isSameMethod(a, b, b.getMethodName());
/*    */   }
/*    */   
/*    */   private static boolean isSameMethod(StackWalker.StackFrame a, StackWalker.StackFrame b, String methodName) {
/* 42 */     return (a.getMethodName().equals(methodName) && a
/* 43 */       .getClassName().equals(b.getClassName()) && a
/* 44 */       .getFileName().equals(b.getFileName()));
/*    */   }
/*    */ 
/*    */   
/*    */   private static boolean isAutoCloseable(StackWalker.StackFrame element, StackWalker.StackFrame pushed) {
/* 49 */     if (isSameMethod(element, pushed, "$closeResource")) {
/* 50 */       return true;
/*    */     }
/*    */ 
/*    */     
/* 54 */     if ("closeFinally".equals(element.getMethodName()) && "AutoCloseable.kt".equals(element.getFileName())) {
/* 55 */       return true;
/*    */     }
/*    */     
/* 58 */     return false;
/*    */   }
/*    */   
/*    */   static Object stackWalkCheckPop(Class<?> after, Object pushedObj) {
/* 62 */     return StackWalker.getInstance().walk(s -> {
/*    */           Iterator<StackWalker.StackFrame> iter = s.skip(2L).dropWhile(()).iterator();
/*    */           if (iter.hasNext()) {
/*    */             StackWalker.StackFrame element = iter.next();
/*    */             StackWalker.StackFrame pushed = (StackWalker.StackFrame)pushedObj;
/*    */             if (isSameMethod(element, pushed)) {
/*    */               return null;
/*    */             }
/*    */             if (isAutoCloseable(element, pushed) && iter.hasNext()) {
/*    */               element = iter.next();
/*    */               if (isSameMethod(pushed, element)) {
/*    */                 return null;
/*    */               }
/*    */             } 
/*    */             return element;
/*    */           } 
/*    */           throw new IllegalStateException();
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static Object[] stackWalkGetTrace() {
/* 94 */     return StackWalker.getInstance()
/* 95 */       .<Object[]>walk(s -> (StackWalker.StackFrame[])s.skip(2L).dropWhile(()).toArray(()));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\META-INF\versions\9\org\lwjgl\system\StackWalkUtil.class
 * Java compiler version: 9 (53.0)
 * JD-Core Version:       1.1.3
 */