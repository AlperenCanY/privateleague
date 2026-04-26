/*    */ package com.badlogic.gdx;
/*    */ 
/*    */ import com.badlogic.gdx.utils.IntSet;
/*    */ 
/*    */ public abstract class AbstractInput implements Input {
/*    */   protected final boolean[] pressedKeys;
/*    */   protected final boolean[] justPressedKeys;
/*  8 */   private final IntSet keysToCatch = new IntSet();
/*    */   protected int pressedKeyCount;
/*    */   protected boolean keyJustPressed;
/*    */   
/*    */   public AbstractInput() {
/* 13 */     this.pressedKeys = new boolean[256];
/* 14 */     this.justPressedKeys = new boolean[256];
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isKeyPressed(int key) {
/* 19 */     if (key == -1) {
/* 20 */       return (this.pressedKeyCount > 0);
/*    */     }
/* 22 */     if (key < 0 || key > 255) {
/* 23 */       return false;
/*    */     }
/* 25 */     return this.pressedKeys[key];
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isKeyJustPressed(int key) {
/* 30 */     if (key == -1) {
/* 31 */       return this.keyJustPressed;
/*    */     }
/* 33 */     if (key < 0 || key > 255) {
/* 34 */       return false;
/*    */     }
/* 36 */     return this.justPressedKeys[key];
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isCatchBackKey() {
/* 41 */     return this.keysToCatch.contains(4);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCatchBackKey(boolean catchBack) {
/* 46 */     setCatchKey(4, catchBack);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isCatchMenuKey() {
/* 51 */     return this.keysToCatch.contains(82);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCatchMenuKey(boolean catchMenu) {
/* 56 */     setCatchKey(82, catchMenu);
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCatchKey(int keycode, boolean catchKey) {
/* 61 */     if (!catchKey) {
/* 62 */       this.keysToCatch.remove(keycode);
/*    */     } else {
/* 64 */       this.keysToCatch.add(keycode);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isCatchKey(int keycode) {
/* 70 */     return this.keysToCatch.contains(keycode);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\AbstractInput.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */