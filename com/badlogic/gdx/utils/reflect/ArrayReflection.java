/*    */ package com.badlogic.gdx.utils.reflect;
/*    */ 
/*    */ import java.lang.reflect.Array;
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
/*    */ public final class ArrayReflection
/*    */ {
/*    */   public static Object newInstance(Class<?> c, int size) {
/* 25 */     return Array.newInstance(c, size);
/*    */   }
/*    */ 
/*    */   
/*    */   public static int getLength(Object array) {
/* 30 */     return Array.getLength(array);
/*    */   }
/*    */ 
/*    */   
/*    */   public static Object get(Object array, int index) {
/* 35 */     return Array.get(array, index);
/*    */   }
/*    */ 
/*    */   
/*    */   public static void set(Object array, int index, Object value) {
/* 40 */     Array.set(array, index, value);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\reflect\ArrayReflection.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */