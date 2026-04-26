/*    */ package com.badlogic.gdx.backends.lwjgl3.audio.mock;
/*    */ 
/*    */ import com.badlogic.gdx.audio.AudioDevice;
/*    */ import com.badlogic.gdx.audio.AudioRecorder;
/*    */ import com.badlogic.gdx.audio.Music;
/*    */ import com.badlogic.gdx.audio.Sound;
/*    */ import com.badlogic.gdx.backends.lwjgl3.audio.Lwjgl3Audio;
/*    */ import com.badlogic.gdx.files.FileHandle;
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
/*    */ public class MockAudio
/*    */   implements Lwjgl3Audio
/*    */ {
/*    */   public AudioDevice newAudioDevice(int samplingRate, boolean isMono) {
/* 33 */     return new MockAudioDevice();
/*    */   }
/*    */ 
/*    */   
/*    */   public AudioRecorder newAudioRecorder(int samplingRate, boolean isMono) {
/* 38 */     return new MockAudioRecorder();
/*    */   }
/*    */ 
/*    */   
/*    */   public Sound newSound(FileHandle fileHandle) {
/* 43 */     return new MockSound();
/*    */   }
/*    */ 
/*    */   
/*    */   public Music newMusic(FileHandle file) {
/* 48 */     return new MockMusic();
/*    */   }
/*    */   
/*    */   public void update() {}
/*    */   
/*    */   public void dispose() {}
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\audio\mock\MockAudio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */