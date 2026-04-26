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
/*    */ 
/*    */ public class SerializationException
/*    */   extends RuntimeException
/*    */ {
/*    */   private StringBuilder trace;
/*    */   
/*    */   public SerializationException() {}
/*    */   
/*    */   public SerializationException(String message, Throwable cause) {
/* 29 */     super(message, cause);
/*    */   }
/*    */   
/*    */   public SerializationException(String message) {
/* 33 */     super(message);
/*    */   }
/*    */   
/*    */   public SerializationException(Throwable cause) {
/* 37 */     super("", cause);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean causedBy(Class type) {
/* 42 */     return causedBy(this, type);
/*    */   }
/*    */   
/*    */   private boolean causedBy(Throwable ex, Class type) {
/* 46 */     Throwable cause = ex.getCause();
/* 47 */     if (cause == null || cause == ex) return false; 
/* 48 */     if (type.isAssignableFrom(cause.getClass())) return true; 
/* 49 */     return causedBy(cause, type);
/*    */   }
/*    */   
/*    */   public String getMessage() {
/* 53 */     if (this.trace == null) return super.getMessage(); 
/* 54 */     StringBuilder sb = new StringBuilder(512);
/* 55 */     sb.append(super.getMessage());
/* 56 */     if (sb.length() > 0) sb.append('\n'); 
/* 57 */     sb.append("Serialization trace:");
/* 58 */     sb.append(this.trace);
/* 59 */     return sb.toString();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void addTrace(String info) {
/* 65 */     if (info == null) throw new IllegalArgumentException("info cannot be null."); 
/* 66 */     if (this.trace == null) this.trace = new StringBuilder(512); 
/* 67 */     this.trace.append('\n');
/* 68 */     this.trace.append(info);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\SerializationException.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */