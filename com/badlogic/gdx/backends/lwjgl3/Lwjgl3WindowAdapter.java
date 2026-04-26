/*    */ package com.badlogic.gdx.backends.lwjgl3;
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
/*    */ public class Lwjgl3WindowAdapter
/*    */   implements Lwjgl3WindowListener
/*    */ {
/*    */   public void created(Lwjgl3Window window) {}
/*    */   
/*    */   public void iconified(boolean isIconified) {}
/*    */   
/*    */   public void maximized(boolean isMaximized) {}
/*    */   
/*    */   public void focusLost() {}
/*    */   
/*    */   public void focusGained() {}
/*    */   
/*    */   public boolean closeRequested() {
/* 32 */     return true;
/*    */   }
/*    */   
/*    */   public void filesDropped(String[] files) {}
/*    */   
/*    */   public void refreshRequested() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3WindowAdapter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */