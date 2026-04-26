/*     */ package com.badlogic.gdx.backends.lwjgl3.audio;
/*     */ 
/*     */ import com.badlogic.gdx.audio.Sound;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import org.lwjgl.openal.AL10;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OpenALSound
/*     */   implements Sound
/*     */ {
/*  29 */   private int bufferID = -1;
/*     */   
/*     */   private final OpenALLwjgl3Audio audio;
/*     */   private float duration;
/*     */   
/*     */   public OpenALSound(OpenALLwjgl3Audio audio) {
/*  35 */     this.audio = audio;
/*     */   }
/*     */   private int sampleRate; private int channels;
/*     */   void setup(byte[] pcm, int channels, int sampleRate) {
/*  39 */     this.channels = channels;
/*  40 */     this.sampleRate = sampleRate;
/*  41 */     int bytes = pcm.length - pcm.length % ((channels > 1) ? 4 : 2);
/*  42 */     int samples = bytes / 2 * channels;
/*  43 */     this.duration = samples / sampleRate;
/*     */     
/*  45 */     ByteBuffer buffer = ByteBuffer.allocateDirect(bytes);
/*  46 */     buffer.order(ByteOrder.nativeOrder());
/*  47 */     buffer.put(pcm, 0, bytes);
/*  48 */     buffer.flip();
/*     */     
/*  50 */     if (this.bufferID == -1) {
/*  51 */       this.bufferID = AL10.alGenBuffers();
/*  52 */       AL10.alBufferData(this.bufferID, (channels > 1) ? 4355 : 4353, buffer.asShortBuffer(), sampleRate);
/*     */     } 
/*     */   }
/*     */   
/*     */   public long play() {
/*  57 */     return play(1.0F);
/*     */   }
/*     */   
/*     */   public long play(float volume) {
/*  61 */     if (this.audio.noDevice) return 0L; 
/*  62 */     int sourceID = this.audio.obtainSource(false);
/*  63 */     if (sourceID == -1)
/*     */     
/*  65 */     { this.audio.retain(this, true);
/*  66 */       sourceID = this.audio.obtainSource(false); }
/*  67 */     else { this.audio.retain(this, false); }
/*     */     
/*  69 */     if (sourceID == -1) return -1L; 
/*  70 */     long soundId = this.audio.getSoundId(sourceID);
/*  71 */     AL10.alSourcei(sourceID, 4105, this.bufferID);
/*  72 */     AL10.alSourcei(sourceID, 4103, 0);
/*  73 */     AL10.alSourcef(sourceID, 4106, volume);
/*  74 */     AL10.alSourcePlay(sourceID);
/*  75 */     return soundId;
/*     */   }
/*     */   
/*     */   public long loop() {
/*  79 */     return loop(1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public long loop(float volume) {
/*  84 */     if (this.audio.noDevice) return 0L; 
/*  85 */     int sourceID = this.audio.obtainSource(false);
/*  86 */     if (sourceID == -1) return -1L; 
/*  87 */     long soundId = this.audio.getSoundId(sourceID);
/*  88 */     AL10.alSourcei(sourceID, 4105, this.bufferID);
/*  89 */     AL10.alSourcei(sourceID, 4103, 1);
/*  90 */     AL10.alSourcef(sourceID, 4106, volume);
/*  91 */     AL10.alSourcePlay(sourceID);
/*  92 */     return soundId;
/*     */   }
/*     */   
/*     */   public void stop() {
/*  96 */     if (this.audio.noDevice)
/*  97 */       return;  this.audio.stopSourcesWithBuffer(this.bufferID);
/*     */   }
/*     */   
/*     */   public void dispose() {
/* 101 */     if (this.audio.noDevice)
/* 102 */       return;  if (this.bufferID == -1)
/* 103 */       return;  this.audio.freeBuffer(this.bufferID);
/* 104 */     AL10.alDeleteBuffers(this.bufferID);
/* 105 */     this.bufferID = -1;
/* 106 */     this.audio.forget(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop(long soundId) {
/* 111 */     if (this.audio.noDevice)
/* 112 */       return;  this.audio.stopSound(soundId);
/*     */   }
/*     */ 
/*     */   
/*     */   public void pause() {
/* 117 */     if (this.audio.noDevice)
/* 118 */       return;  this.audio.pauseSourcesWithBuffer(this.bufferID);
/*     */   }
/*     */ 
/*     */   
/*     */   public void pause(long soundId) {
/* 123 */     if (this.audio.noDevice)
/* 124 */       return;  this.audio.pauseSound(soundId);
/*     */   }
/*     */ 
/*     */   
/*     */   public void resume() {
/* 129 */     if (this.audio.noDevice)
/* 130 */       return;  this.audio.resumeSourcesWithBuffer(this.bufferID);
/*     */   }
/*     */ 
/*     */   
/*     */   public void resume(long soundId) {
/* 135 */     if (this.audio.noDevice)
/* 136 */       return;  this.audio.resumeSound(soundId);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPitch(long soundId, float pitch) {
/* 141 */     if (this.audio.noDevice)
/* 142 */       return;  this.audio.setSoundPitch(soundId, pitch);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVolume(long soundId, float volume) {
/* 147 */     if (this.audio.noDevice)
/* 148 */       return;  this.audio.setSoundGain(soundId, volume);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLooping(long soundId, boolean looping) {
/* 153 */     if (this.audio.noDevice)
/* 154 */       return;  this.audio.setSoundLooping(soundId, looping);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPan(long soundId, float pan, float volume) {
/* 159 */     if (this.audio.noDevice)
/* 160 */       return;  this.audio.setSoundPan(soundId, pan, volume);
/*     */   }
/*     */ 
/*     */   
/*     */   public long play(float volume, float pitch, float pan) {
/* 165 */     long id = play();
/* 166 */     setPitch(id, pitch);
/* 167 */     setPan(id, pan, volume);
/* 168 */     return id;
/*     */   }
/*     */ 
/*     */   
/*     */   public long loop(float volume, float pitch, float pan) {
/* 173 */     long id = loop();
/* 174 */     setPitch(id, pitch);
/* 175 */     setPan(id, pan, volume);
/* 176 */     return id;
/*     */   }
/*     */ 
/*     */   
/*     */   public float duration() {
/* 181 */     return this.duration;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRate() {
/* 186 */     return this.sampleRate;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getChannels() {
/* 191 */     return this.channels;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\audio\OpenALSound.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */