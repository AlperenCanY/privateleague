/*    */ package org.lwjgl.system.macosx;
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
/*    */ public abstract class CGEventTapCallBack
/*    */   extends Callback
/*    */   implements CGEventTapCallBackI
/*    */ {
/*    */   public static CGEventTapCallBack create(long functionPointer) {
/* 35 */     CGEventTapCallBackI instance = (CGEventTapCallBackI)Callback.get(functionPointer);
/* 36 */     return (instance instanceof CGEventTapCallBack) ? (CGEventTapCallBack)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static CGEventTapCallBack createSafe(long functionPointer) {
/* 44 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static CGEventTapCallBack create(CGEventTapCallBackI instance) {
/* 49 */     return (instance instanceof CGEventTapCallBack) ? (CGEventTapCallBack)instance : new Container(instance
/*    */         
/* 51 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected CGEventTapCallBack() {
/* 55 */     super("(pipp)p");
/*    */   }
/*    */   
/*    */   CGEventTapCallBack(long functionPointer) {
/* 59 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends CGEventTapCallBack {
/*    */     private final CGEventTapCallBackI delegate;
/*    */     
/*    */     Container(long functionPointer, CGEventTapCallBackI delegate) {
/* 67 */       super(functionPointer);
/* 68 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public long invoke(long proxy, int type, long event, long userInfo) {
/* 73 */       return this.delegate.invoke(proxy, type, event, userInfo);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\CGEventTapCallBack.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */