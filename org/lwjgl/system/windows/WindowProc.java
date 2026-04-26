/*    */ package org.lwjgl.system.windows;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import org.lwjgl.system.Callback;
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
/*    */ 
/*    */ public abstract class WindowProc
/*    */   extends Callback
/*    */   implements WindowProcI
/*    */ {
/*    */   public static WindowProc create(long functionPointer) {
/* 35 */     WindowProcI instance = (WindowProcI)Callback.get(functionPointer);
/* 36 */     return (instance instanceof WindowProc) ? (WindowProc)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static WindowProc createSafe(long functionPointer) {
/* 44 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static WindowProc create(WindowProcI instance) {
/* 49 */     return (instance instanceof WindowProc) ? (WindowProc)instance : new Container(instance
/*    */         
/* 51 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected WindowProc() {
/* 55 */     super(SIGNATURE);
/*    */   }
/*    */   
/*    */   WindowProc(long functionPointer) {
/* 59 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends WindowProc {
/*    */     private final WindowProcI delegate;
/*    */     
/*    */     Container(long functionPointer, WindowProcI delegate) {
/* 67 */       super(functionPointer);
/* 68 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public long invoke(long hwnd, int uMsg, long wParam, long lParam) {
/* 73 */       return this.delegate.invoke(hwnd, uMsg, wParam, lParam);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\WindowProc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */