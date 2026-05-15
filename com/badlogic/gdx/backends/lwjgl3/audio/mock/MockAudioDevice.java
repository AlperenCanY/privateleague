/*    */ package com.badlogic.gdx.backends.lwjgl3.audio.mock;
/*    */ 
/*    */ import com.badlogic.gdx.audio.AudioDevice;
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
/*    */ 
/*    */ public class MockAudioDevice
/*    */   implements AudioDevice
/*    */ {
/*    */   public boolean isMono() {
/* 28 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void writeSamples(short[] samples, int offset, int numSamples) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void writeSamples(float[] samples, int offset, int numSamples) {}
/*    */ 
/*    */ 
/*    */   
/*    */   public int getLatency() {
/* 43 */     return 0;
/*    */   }
/*    */   
/*    */   public void dispose() {}
/*    */   
/*    */   public void setVolume(float volume) {}
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\com\badlogic\gdx\backends\lwjgl3\audio\mock\MockAudioDevice.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */