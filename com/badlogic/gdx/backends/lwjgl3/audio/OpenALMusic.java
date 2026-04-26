/*     */ package com.badlogic.gdx.backends.lwjgl3.audio;
/*     */ 
/*     */ import com.badlogic.gdx.audio.Music;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.FloatArray;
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
/*     */ 
/*     */ 
/*     */ public abstract class OpenALMusic
/*     */   implements Music
/*     */ {
/*     */   private static final int bufferSize = 40960;
/*     */   private static final int bufferCount = 3;
/*     */   private static final int bytesPerSample = 2;
/*  40 */   private static final byte[] tempBytes = new byte[40960];
/*  41 */   private static final ByteBuffer tempBuffer = BufferUtils.createByteBuffer(40960);
/*     */   
/*  43 */   private FloatArray renderedSecondsQueue = new FloatArray(3);
/*     */   
/*     */   private final OpenALLwjgl3Audio audio;
/*     */   private IntBuffer buffers;
/*  47 */   private int sourceID = -1;
/*     */   private int format;
/*     */   private int sampleRate;
/*  50 */   private float volume = 1.0F; private boolean isLooping; private boolean isPlaying;
/*  51 */   private float pan = 0.0F;
/*     */   
/*     */   private float renderedSeconds;
/*     */   private float maxSecondsPerBuffer;
/*     */   protected final FileHandle file;
/*     */   private Music.OnCompletionListener onCompletionListener;
/*     */   
/*     */   public OpenALMusic(OpenALLwjgl3Audio audio, FileHandle file) {
/*  59 */     this.audio = audio;
/*  60 */     this.file = file;
/*  61 */     this.onCompletionListener = null;
/*     */   }
/*     */   
/*     */   protected void setup(int channels, int sampleRate) {
/*  65 */     this.format = (channels > 1) ? 4355 : 4353;
/*  66 */     this.sampleRate = sampleRate;
/*  67 */     this.maxSecondsPerBuffer = 40960.0F / (2 * channels * sampleRate);
/*     */   }
/*     */   
/*     */   public void play() {
/*  71 */     if (this.audio.noDevice)
/*  72 */       return;  if (this.sourceID == -1) {
/*  73 */       this.sourceID = this.audio.obtainSource(true);
/*  74 */       if (this.sourceID == -1)
/*     */         return; 
/*  76 */       this.audio.music.add(this);
/*     */       
/*  78 */       if (this.buffers == null) {
/*  79 */         this.buffers = BufferUtils.createIntBuffer(3);
/*  80 */         AL10.alGenBuffers(this.buffers);
/*  81 */         int errorCode = AL10.alGetError();
/*  82 */         if (errorCode != 0) {
/*  83 */           throw new GdxRuntimeException("Unable to allocate audio buffers. AL Error: " + errorCode);
/*     */         }
/*     */       } 
/*  86 */       AL10.alSourcei(this.sourceID, 4147, 1);
/*  87 */       AL10.alSourcei(this.sourceID, 4103, 0);
/*  88 */       setPan(this.pan, this.volume);
/*     */       
/*  90 */       boolean filled = false;
/*  91 */       for (int i = 0; i < 3; i++) {
/*  92 */         int bufferID = this.buffers.get(i);
/*  93 */         if (!fill(bufferID))
/*  94 */           break;  filled = true;
/*  95 */         AL10.alSourceQueueBuffers(this.sourceID, bufferID);
/*     */       } 
/*  97 */       if (!filled && this.onCompletionListener != null) this.onCompletionListener.onCompletion(this);
/*     */       
/*  99 */       if (AL10.alGetError() != 0) {
/* 100 */         stop();
/*     */         return;
/*     */       } 
/*     */     } 
/* 104 */     if (!this.isPlaying) {
/* 105 */       AL10.alSourcePlay(this.sourceID);
/* 106 */       this.isPlaying = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void stop() {
/* 111 */     if (this.audio.noDevice)
/* 112 */       return;  if (this.sourceID == -1)
/* 113 */       return;  this.audio.music.removeValue(this, true);
/* 114 */     reset();
/* 115 */     this.audio.freeSource(this.sourceID);
/* 116 */     this.sourceID = -1;
/* 117 */     this.renderedSeconds = 0.0F;
/* 118 */     this.renderedSecondsQueue.clear();
/* 119 */     this.isPlaying = false;
/*     */   }
/*     */   
/*     */   public void pause() {
/* 123 */     if (this.audio.noDevice)
/* 124 */       return;  if (this.sourceID != -1) AL10.alSourcePause(this.sourceID); 
/* 125 */     this.isPlaying = false;
/*     */   }
/*     */   
/*     */   public boolean isPlaying() {
/* 129 */     if (this.audio.noDevice) return false; 
/* 130 */     if (this.sourceID == -1) return false; 
/* 131 */     return this.isPlaying;
/*     */   }
/*     */   
/*     */   public void setLooping(boolean isLooping) {
/* 135 */     this.isLooping = isLooping;
/*     */   }
/*     */   
/*     */   public boolean isLooping() {
/* 139 */     return this.isLooping;
/*     */   }
/*     */   
/*     */   public void setVolume(float volume) {
/* 143 */     this.volume = volume;
/* 144 */     if (this.audio.noDevice)
/* 145 */       return;  if (this.sourceID != -1) AL10.alSourcef(this.sourceID, 4106, volume); 
/*     */   }
/*     */   
/*     */   public float getVolume() {
/* 149 */     return this.volume;
/*     */   }
/*     */   
/*     */   public void setPan(float pan, float volume) {
/* 153 */     this.volume = volume;
/* 154 */     this.pan = pan;
/* 155 */     if (this.audio.noDevice)
/* 156 */       return;  if (this.sourceID == -1)
/* 157 */       return;  AL10.alSource3f(this.sourceID, 4100, MathUtils.cos((pan - 1.0F) * 1.5707964F), 0.0F, 
/* 158 */         MathUtils.sin((pan + 1.0F) * 1.5707964F));
/* 159 */     AL10.alSourcef(this.sourceID, 4106, volume);
/*     */   }
/*     */   
/*     */   public void setPosition(float position) {
/* 163 */     if (this.audio.noDevice)
/* 164 */       return;  if (this.sourceID == -1)
/* 165 */       return;  boolean wasPlaying = this.isPlaying;
/* 166 */     this.isPlaying = false;
/* 167 */     AL10.alSourceStop(this.sourceID);
/* 168 */     AL10.alSourceUnqueueBuffers(this.sourceID, this.buffers);
/* 169 */     while (this.renderedSecondsQueue.size > 0) {
/* 170 */       this.renderedSeconds = this.renderedSecondsQueue.pop();
/*     */     }
/* 172 */     if (position <= this.renderedSeconds) {
/* 173 */       reset();
/* 174 */       this.renderedSeconds = 0.0F;
/*     */     } 
/* 176 */     while (this.renderedSeconds < position - this.maxSecondsPerBuffer && 
/* 177 */       read(tempBytes) > 0) {
/* 178 */       this.renderedSeconds += this.maxSecondsPerBuffer;
/*     */     }
/* 180 */     this.renderedSecondsQueue.add(this.renderedSeconds);
/* 181 */     boolean filled = false;
/* 182 */     for (int i = 0; i < 3; i++) {
/* 183 */       int bufferID = this.buffers.get(i);
/* 184 */       if (!fill(bufferID))
/* 185 */         break;  filled = true;
/* 186 */       AL10.alSourceQueueBuffers(this.sourceID, bufferID);
/*     */     } 
/* 188 */     this.renderedSecondsQueue.pop();
/* 189 */     if (!filled) {
/* 190 */       stop();
/* 191 */       if (this.onCompletionListener != null) this.onCompletionListener.onCompletion(this); 
/*     */     } 
/* 193 */     AL10.alSourcef(this.sourceID, 4132, position - this.renderedSeconds);
/* 194 */     if (wasPlaying) {
/* 195 */       AL10.alSourcePlay(this.sourceID);
/* 196 */       this.isPlaying = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getPosition() {
/* 201 */     if (this.audio.noDevice) return 0.0F; 
/* 202 */     if (this.sourceID == -1) return 0.0F; 
/* 203 */     return this.renderedSeconds + AL10.alGetSourcef(this.sourceID, 4132);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public abstract int read(byte[] paramArrayOfbyte);
/*     */ 
/*     */   
/*     */   public abstract void reset();
/*     */ 
/*     */   
/*     */   protected void loop() {
/* 215 */     reset();
/*     */   }
/*     */   
/*     */   public int getChannels() {
/* 219 */     return (this.format == 4355) ? 2 : 1;
/*     */   }
/*     */   
/*     */   public int getRate() {
/* 223 */     return this.sampleRate;
/*     */   }
/*     */   
/*     */   public void update() {
/* 227 */     if (this.audio.noDevice)
/* 228 */       return;  if (this.sourceID == -1)
/*     */       return; 
/* 230 */     boolean end = false;
/* 231 */     int buffers = AL10.alGetSourcei(this.sourceID, 4118);
/* 232 */     while (buffers-- > 0) {
/* 233 */       int bufferID = AL10.alSourceUnqueueBuffers(this.sourceID);
/* 234 */       if (bufferID == 40963)
/* 235 */         break;  if (this.renderedSecondsQueue.size > 0) this.renderedSeconds = this.renderedSecondsQueue.pop(); 
/* 236 */       if (end)
/* 237 */         continue;  if (fill(bufferID)) {
/* 238 */         AL10.alSourceQueueBuffers(this.sourceID, bufferID); continue;
/*     */       } 
/* 240 */       end = true;
/*     */     } 
/* 242 */     if (end && AL10.alGetSourcei(this.sourceID, 4117) == 0) {
/* 243 */       stop();
/* 244 */       if (this.onCompletionListener != null) this.onCompletionListener.onCompletion(this);
/*     */     
/*     */     } 
/*     */     
/* 248 */     if (this.isPlaying && AL10.alGetSourcei(this.sourceID, 4112) != 4114) AL10.alSourcePlay(this.sourceID); 
/*     */   }
/*     */   
/*     */   private boolean fill(int bufferID) {
/* 252 */     tempBuffer.clear();
/* 253 */     int length = read(tempBytes);
/* 254 */     if (length <= 0)
/* 255 */       if (this.isLooping) {
/* 256 */         loop();
/* 257 */         length = read(tempBytes);
/* 258 */         if (length <= 0) return false; 
/* 259 */         if (this.renderedSecondsQueue.size > 0) {
/* 260 */           this.renderedSecondsQueue.set(0, 0.0F);
/*     */         }
/*     */       } else {
/* 263 */         return false;
/*     */       }  
/* 265 */     float previousLoadedSeconds = (this.renderedSecondsQueue.size > 0) ? this.renderedSecondsQueue.first() : 0.0F;
/* 266 */     float currentBufferSeconds = this.maxSecondsPerBuffer * length / 40960.0F;
/* 267 */     this.renderedSecondsQueue.insert(0, previousLoadedSeconds + currentBufferSeconds);
/*     */     
/* 269 */     tempBuffer.put(tempBytes, 0, length).flip();
/* 270 */     AL10.alBufferData(bufferID, this.format, tempBuffer, this.sampleRate);
/* 271 */     return true;
/*     */   }
/*     */   
/*     */   public void dispose() {
/* 275 */     stop();
/* 276 */     if (this.audio.noDevice)
/* 277 */       return;  if (this.buffers == null)
/* 278 */       return;  AL10.alDeleteBuffers(this.buffers);
/* 279 */     this.buffers = null;
/* 280 */     this.onCompletionListener = null;
/*     */   }
/*     */   
/*     */   public void setOnCompletionListener(Music.OnCompletionListener listener) {
/* 284 */     this.onCompletionListener = listener;
/*     */   }
/*     */   
/*     */   public int getSourceId() {
/* 288 */     return this.sourceID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\audio\OpenALMusic.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */