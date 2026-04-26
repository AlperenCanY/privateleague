/*    */ package com.badlogic.gdx.utils;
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
/*    */ public class GdxRuntimeException
/*    */   extends RuntimeException
/*    */ {
/*    */   private static final long serialVersionUID = 6735854402467673117L;
/*    */   
/*    */   public GdxRuntimeException(String message) {
/* 26 */     super(message);
/*    */   }
/*    */   
/*    */   public GdxRuntimeException(Throwable t) {
/* 30 */     super(t);
/*    */   }
/*    */   
/*    */   public GdxRuntimeException(String message, Throwable t) {
/* 34 */     super(message, t);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\GdxRuntimeException.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */