/*     */ package com.badlogic.gdx.backends.lwjgl3.audio;
/*     */ 
/*     */ import com.badlogic.gdx.audio.AudioDevice;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.BufferUtils;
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
/*     */ 
/*     */ public class OpenALAudioDevice
/*     */   implements AudioDevice
/*     */ {
/*     */   private static final int bytesPerSample = 2;
/*     */   private final OpenALLwjgl3Audio audio;
/*     */   private final int channels;
/*     */   private IntBuffer buffers;
/*     */   private int format;
/*     */   private int sampleRate;
/*  39 */   private int sourceID = -1;
/*     */   
/*     */   private boolean isPlaying;
/*  42 */   private float volume = 1.0F;
/*     */   
/*     */   private float renderedSeconds;
/*     */   
/*     */   private float secondsPerBuffer;
/*     */   private byte[] bytes;
/*     */   
/*     */   public OpenALAudioDevice(OpenALLwjgl3Audio audio, int sampleRate, boolean isMono, int bufferSize, int bufferCount) {
/*  50 */     this.audio = audio;
/*  51 */     this.channels = isMono ? 1 : 2;
/*  52 */     this.bufferSize = bufferSize;
/*  53 */     this.bufferCount = bufferCount;
/*  54 */     this.format = (this.channels > 1) ? 4355 : 4353;
/*  55 */     this.sampleRate = sampleRate;
/*  56 */     this.secondsPerBuffer = bufferSize / 2.0F / this.channels / sampleRate;
/*  57 */     this.tempBuffer = BufferUtils.createByteBuffer(bufferSize);
/*     */   }
/*     */   private final int bufferSize; private final int bufferCount; private final ByteBuffer tempBuffer;
/*     */   public void writeSamples(short[] samples, int offset, int numSamples) {
/*  61 */     if (this.bytes == null || this.bytes.length < numSamples * 2) this.bytes = new byte[numSamples * 2]; 
/*  62 */     int end = Math.min(offset + numSamples, samples.length);
/*  63 */     for (int i = offset, ii = 0; i < end; i++) {
/*  64 */       short sample = samples[i];
/*  65 */       this.bytes[ii++] = (byte)(sample & 0xFF);
/*  66 */       this.bytes[ii++] = (byte)(sample >> 8 & 0xFF);
/*     */     } 
/*  68 */     writeSamples(this.bytes, 0, numSamples * 2);
/*     */   }
/*     */   
/*     */   public void writeSamples(float[] samples, int offset, int numSamples) {
/*  72 */     if (this.bytes == null || this.bytes.length < numSamples * 2) this.bytes = new byte[numSamples * 2]; 
/*  73 */     int end = Math.min(offset + numSamples, samples.length);
/*  74 */     for (int i = offset, ii = 0; i < end; i++) {
/*  75 */       float floatSample = samples[i];
/*  76 */       floatSample = MathUtils.clamp(floatSample, -1.0F, 1.0F);
/*  77 */       int intSample = (int)(floatSample * 32767.0F);
/*  78 */       this.bytes[ii++] = (byte)(intSample & 0xFF);
/*  79 */       this.bytes[ii++] = (byte)(intSample >> 8 & 0xFF);
/*     */     } 
/*  81 */     writeSamples(this.bytes, 0, numSamples * 2);
/*     */   }
/*     */   
/*     */   public void writeSamples(byte[] data, int offset, int length) {
/*  85 */     if (length < 0) throw new IllegalArgumentException("length cannot be < 0.");
/*     */     
/*  87 */     if (this.sourceID == -1) {
/*  88 */       this.sourceID = this.audio.obtainSource(true);
/*  89 */       if (this.sourceID == -1)
/*  90 */         return;  if (this.buffers == null) {
/*  91 */         this.buffers = BufferUtils.createIntBuffer(this.bufferCount);
/*  92 */         AL10.alGenBuffers(this.buffers);
/*  93 */         if (AL10.alGetError() != 0) throw new GdxRuntimeException("Unabe to allocate audio buffers."); 
/*     */       } 
/*  95 */       AL10.alSourcei(this.sourceID, 4103, 0);
/*  96 */       AL10.alSourcef(this.sourceID, 4106, this.volume);
/*     */       
/*  98 */       int queuedBuffers = 0; int i;
/*  99 */       for (i = 0; i < this.bufferCount; i++) {
/* 100 */         int bufferID = this.buffers.get(i);
/* 101 */         int written = Math.min(this.bufferSize, length);
/* 102 */         this.tempBuffer.clear();
/* 103 */         this.tempBuffer.put(data, offset, written).flip();
/* 104 */         AL10.alBufferData(bufferID, this.format, this.tempBuffer, this.sampleRate);
/* 105 */         AL10.alSourceQueueBuffers(this.sourceID, bufferID);
/* 106 */         length -= written;
/* 107 */         offset += written;
/* 108 */         queuedBuffers++;
/*     */       } 
/*     */       
/* 111 */       this.tempBuffer.clear().flip();
/* 112 */       for (i = queuedBuffers; i < this.bufferCount; i++) {
/* 113 */         int bufferID = this.buffers.get(i);
/* 114 */         AL10.alBufferData(bufferID, this.format, this.tempBuffer, this.sampleRate);
/* 115 */         AL10.alSourceQueueBuffers(this.sourceID, bufferID);
/*     */       } 
/* 117 */       AL10.alSourcePlay(this.sourceID);
/* 118 */       this.isPlaying = true;
/*     */     } 
/*     */     
/* 121 */     while (length > 0) {
/* 122 */       int written = fillBuffer(data, offset, length);
/* 123 */       length -= written;
/* 124 */       offset += written;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int fillBuffer(byte[] data, int offset, int length) {
/* 130 */     int written = Math.min(this.bufferSize, length);
/*     */ 
/*     */     
/*     */     while (true) {
/* 134 */       int buffers = AL10.alGetSourcei(this.sourceID, 4118);
/* 135 */       if (buffers-- > 0) {
/* 136 */         int bufferID = AL10.alSourceUnqueueBuffers(this.sourceID);
/* 137 */         if (bufferID != 40963) {
/* 138 */           this.renderedSeconds += this.secondsPerBuffer;
/*     */           
/* 140 */           this.tempBuffer.clear();
/* 141 */           this.tempBuffer.put(data, offset, written).flip();
/* 142 */           AL10.alBufferData(bufferID, this.format, this.tempBuffer, this.sampleRate);
/*     */           
/* 144 */           AL10.alSourceQueueBuffers(this.sourceID, bufferID);
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       try {
/* 149 */         Thread.sleep((long)(1000.0F * this.secondsPerBuffer));
/* 150 */       } catch (InterruptedException interruptedException) {}
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 155 */     if (!this.isPlaying || AL10.alGetSourcei(this.sourceID, 4112) != 4114) {
/* 156 */       AL10.alSourcePlay(this.sourceID);
/* 157 */       this.isPlaying = true;
/*     */     } 
/*     */     
/* 160 */     return written;
/*     */   }
/*     */   
/*     */   public void stop() {
/* 164 */     if (this.sourceID == -1)
/* 165 */       return;  this.audio.freeSource(this.sourceID);
/* 166 */     this.sourceID = -1;
/* 167 */     this.renderedSeconds = 0.0F;
/* 168 */     this.isPlaying = false;
/*     */   }
/*     */   
/*     */   public boolean isPlaying() {
/* 172 */     if (this.sourceID == -1) return false; 
/* 173 */     return this.isPlaying;
/*     */   }
/*     */   
/*     */   public void setVolume(float volume) {
/* 177 */     this.volume = volume;
/* 178 */     if (this.sourceID != -1) AL10.alSourcef(this.sourceID, 4106, volume); 
/*     */   }
/*     */   
/*     */   public float getPosition() {
/* 182 */     if (this.sourceID == -1) return 0.0F; 
/* 183 */     return this.renderedSeconds + AL10.alGetSourcef(this.sourceID, 4132);
/*     */   }
/*     */   
/*     */   public void setPosition(float position) {
/* 187 */     this.renderedSeconds = position;
/*     */   }
/*     */   
/*     */   public int getChannels() {
/* 191 */     return (this.format == 4355) ? 2 : 1;
/*     */   }
/*     */   
/*     */   public int getRate() {
/* 195 */     return this.sampleRate;
/*     */   }
/*     */   
/*     */   public void dispose() {
/* 199 */     if (this.buffers == null)
/* 200 */       return;  if (this.sourceID != -1) {
/* 201 */       this.audio.freeSource(this.sourceID);
/* 202 */       this.sourceID = -1;
/*     */     } 
/* 204 */     AL10.alDeleteBuffers(this.buffers);
/* 205 */     this.buffers = null;
/*     */   }
/*     */   
/*     */   public boolean isMono() {
/* 209 */     return (this.channels == 1);
/*     */   }
/*     */   
/*     */   public int getLatency() {
/* 213 */     return (int)(this.secondsPerBuffer * this.bufferCount * 1000.0F);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\audio\OpenALAudioDevice.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */