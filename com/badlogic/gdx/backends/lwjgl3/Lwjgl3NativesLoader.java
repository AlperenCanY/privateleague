/*    */ package com.badlogic.gdx.backends.lwjgl3;
/*    */ 
/*    */ import com.badlogic.gdx.utils.GdxNativesLoader;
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
/*    */ public final class Lwjgl3NativesLoader
/*    */ {
/*    */   static {
/* 24 */     System.setProperty("org.lwjgl.input.Mouse.allowNegativeMouseCoords", "true");
/*    */   }
/*    */   
/*    */   public static void load() {
/* 28 */     GdxNativesLoader.load();
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3NativesLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */