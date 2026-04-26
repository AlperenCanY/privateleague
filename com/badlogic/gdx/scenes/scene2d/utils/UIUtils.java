/*    */ package com.badlogic.gdx.scenes.scene2d.utils;
/*    */ 
/*    */ import com.badlogic.gdx.Gdx;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class UIUtils
/*    */ {
/* 14 */   public static boolean isAndroid = System.getProperty("java.runtime.name").contains("Android");
/* 15 */   public static boolean isMac = (!isAndroid && System.getProperty("os.name").contains("Mac"));
/* 16 */   public static boolean isWindows = (!isAndroid && System.getProperty("os.name").contains("Windows"));
/* 17 */   public static boolean isLinux = (!isAndroid && System.getProperty("os.name").contains("Linux"));
/* 18 */   public static boolean isIos = (!isAndroid && !isWindows && !isLinux && !isMac);
/*    */   
/*    */   public static boolean left() {
/* 21 */     return Gdx.input.isButtonPressed(0);
/*    */   }
/*    */   
/*    */   public static boolean left(int button) {
/* 25 */     return (button == 0);
/*    */   }
/*    */   
/*    */   public static boolean right() {
/* 29 */     return Gdx.input.isButtonPressed(1);
/*    */   }
/*    */   
/*    */   public static boolean right(int button) {
/* 33 */     return (button == 1);
/*    */   }
/*    */   
/*    */   public static boolean middle() {
/* 37 */     return Gdx.input.isButtonPressed(2);
/*    */   }
/*    */   
/*    */   public static boolean middle(int button) {
/* 41 */     return (button == 2);
/*    */   }
/*    */   
/*    */   public static boolean shift() {
/* 45 */     return (Gdx.input.isKeyPressed(59) || Gdx.input.isKeyPressed(60));
/*    */   }
/*    */   
/*    */   public static boolean shift(int keycode) {
/* 49 */     return (keycode == 59 || keycode == 60);
/*    */   }
/*    */   
/*    */   public static boolean ctrl() {
/* 53 */     if (isMac) {
/* 54 */       return Gdx.input.isKeyPressed(63);
/*    */     }
/* 56 */     return (Gdx.input.isKeyPressed(129) || Gdx.input.isKeyPressed(130));
/*    */   }
/*    */   
/*    */   public static boolean ctrl(int keycode) {
/* 60 */     if (isMac) {
/* 61 */       return (keycode == 63);
/*    */     }
/* 63 */     return (keycode == 129 || keycode == 130);
/*    */   }
/*    */   
/*    */   public static boolean alt() {
/* 67 */     return (Gdx.input.isKeyPressed(57) || Gdx.input.isKeyPressed(58));
/*    */   }
/*    */   
/*    */   public static boolean alt(int keycode) {
/* 71 */     return (keycode == 57 || keycode == 58);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\UIUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */