/*    */ package com.badlogic.gdx.backends.lwjgl3;
/*    */ 
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.utils.Clipboard;
/*    */ import org.lwjgl.glfw.GLFW;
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
/*    */ public class Lwjgl3Clipboard
/*    */   implements Clipboard
/*    */ {
/*    */   public boolean hasContents() {
/* 29 */     String contents = getContents();
/* 30 */     return (contents != null && !contents.isEmpty());
/*    */   }
/*    */ 
/*    */   
/*    */   public String getContents() {
/* 35 */     return GLFW.glfwGetClipboardString(((Lwjgl3Graphics)Gdx.graphics).getWindow().getWindowHandle());
/*    */   }
/*    */ 
/*    */   
/*    */   public void setContents(String content) {
/* 40 */     GLFW.glfwSetClipboardString(((Lwjgl3Graphics)Gdx.graphics).getWindow().getWindowHandle(), content);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3Clipboard.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */