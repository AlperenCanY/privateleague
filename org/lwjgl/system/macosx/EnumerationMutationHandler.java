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
/*    */ public abstract class EnumerationMutationHandler
/*    */   extends Callback
/*    */   implements EnumerationMutationHandlerI
/*    */ {
/*    */   public static EnumerationMutationHandler create(long functionPointer) {
/* 32 */     EnumerationMutationHandlerI instance = (EnumerationMutationHandlerI)Callback.get(functionPointer);
/* 33 */     return (instance instanceof EnumerationMutationHandler) ? (EnumerationMutationHandler)instance : new Container(functionPointer, instance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static EnumerationMutationHandler createSafe(long functionPointer) {
/* 41 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*    */   }
/*    */ 
/*    */   
/*    */   public static EnumerationMutationHandler create(EnumerationMutationHandlerI instance) {
/* 46 */     return (instance instanceof EnumerationMutationHandler) ? (EnumerationMutationHandler)instance : new Container(instance
/*    */         
/* 48 */         .address(), instance);
/*    */   }
/*    */   
/*    */   protected EnumerationMutationHandler() {
/* 52 */     super("(p)v");
/*    */   }
/*    */   
/*    */   EnumerationMutationHandler(long functionPointer) {
/* 56 */     super(functionPointer);
/*    */   }
/*    */   
/*    */   private static final class Container
/*    */     extends EnumerationMutationHandler {
/*    */     private final EnumerationMutationHandlerI delegate;
/*    */     
/*    */     Container(long functionPointer, EnumerationMutationHandlerI delegate) {
/* 64 */       super(functionPointer);
/* 65 */       this.delegate = delegate;
/*    */     }
/*    */ 
/*    */     
/*    */     public void invoke(long id) {
/* 70 */       this.delegate.invoke(id);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\EnumerationMutationHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */