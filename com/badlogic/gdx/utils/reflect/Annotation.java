/*    */ package com.badlogic.gdx.utils.reflect;
/*    */ 
/*    */ import java.lang.annotation.Annotation;
/*    */ 
/*    */ public final class Annotation
/*    */ {
/*    */   private Annotation annotation;
/*    */   
/*    */   Annotation(Annotation annotation) {
/* 10 */     this.annotation = annotation;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T extends Annotation> T getAnnotation(Class<T> annotationType) {
/* 15 */     if (this.annotation.annotationType().equals(annotationType)) {
/* 16 */       return (T)this.annotation;
/*    */     }
/* 18 */     return null;
/*    */   }
/*    */   
/*    */   public Class<? extends Annotation> getAnnotationType() {
/* 22 */     return this.annotation.annotationType();
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gd\\utils\reflect\Annotation.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */