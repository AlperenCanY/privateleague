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
/*    */ public class GdxNativesLoader
/*    */ {
/*    */   public static boolean disableNativesLoading = false;
/*    */   private static boolean nativesLoaded;
/*    */   
/*    */   public static synchronized void load() {
/* 26 */     if (nativesLoaded)
/* 27 */       return;  nativesLoaded = true;
/*    */     
/* 29 */     if (disableNativesLoading)
/*    */       return; 
/* 31 */     (new SharedLibraryLoader()).load("gdx");
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gd\\utils\GdxNativesLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */