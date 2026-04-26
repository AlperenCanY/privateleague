/*     */ package com.badlogic.gdx.backends.lwjgl3.audio;
/*     */ 
/*     */ import com.badlogic.gdx.audio.AudioDevice;
/*     */ import com.badlogic.gdx.audio.AudioRecorder;
/*     */ import com.badlogic.gdx.audio.Music;
/*     */ import com.badlogic.gdx.audio.Sound;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.IntArray;
/*     */ import com.badlogic.gdx.utils.IntMap;
/*     */ import com.badlogic.gdx.utils.LongMap;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.openal.AL;
/*     */ import org.lwjgl.openal.AL10;
/*     */ import org.lwjgl.openal.ALC;
/*     */ import org.lwjgl.openal.ALC10;
/*     */ import org.lwjgl.openal.ALCCapabilities;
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
/*     */ public class OpenALLwjgl3Audio
/*     */   implements Lwjgl3Audio
/*     */ {
/*     */   private final int deviceBufferSize;
/*     */   private final int deviceBufferCount;
/*     */   private IntArray idleSources;
/*     */   private IntArray allSources;
/*     */   private LongMap<Integer> soundIdToSource;
/*     */   private IntMap<Long> sourceToSoundId;
/*  68 */   private long nextSoundId = 0L;
/*  69 */   private ObjectMap<String, Class<? extends OpenALSound>> extensionToSoundClass = new ObjectMap();
/*  70 */   private ObjectMap<String, Class<? extends OpenALMusic>> extensionToMusicClass = new ObjectMap();
/*     */   private OpenALSound[] recentSounds;
/*  72 */   private int mostRecetSound = -1;
/*     */   
/*  74 */   Array<OpenALMusic> music = new Array(false, 1, OpenALMusic.class);
/*     */   long device;
/*     */   long context;
/*     */   boolean noDevice = false;
/*     */   
/*     */   public OpenALLwjgl3Audio() {
/*  80 */     this(16, 9, 512);
/*     */   }
/*     */   
/*     */   public OpenALLwjgl3Audio(int simultaneousSources, int deviceBufferCount, int deviceBufferSize) {
/*  84 */     this.deviceBufferSize = deviceBufferSize;
/*  85 */     this.deviceBufferCount = deviceBufferCount;
/*     */     
/*  87 */     registerSound("ogg", (Class)Ogg.Sound.class);
/*  88 */     registerMusic("ogg", (Class)Ogg.Music.class);
/*  89 */     registerSound("wav", (Class)Wav.Sound.class);
/*  90 */     registerMusic("wav", (Class)Wav.Music.class);
/*  91 */     registerSound("mp3", (Class)Mp3.Sound.class);
/*  92 */     registerMusic("mp3", (Class)Mp3.Music.class);
/*     */     
/*  94 */     this.device = ALC10.alcOpenDevice((ByteBuffer)null);
/*  95 */     if (this.device == 0L) {
/*  96 */       this.noDevice = true;
/*     */       return;
/*     */     } 
/*  99 */     ALCCapabilities deviceCapabilities = ALC.createCapabilities(this.device);
/* 100 */     this.context = ALC10.alcCreateContext(this.device, (IntBuffer)null);
/* 101 */     if (this.context == 0L) {
/* 102 */       ALC10.alcCloseDevice(this.device);
/* 103 */       this.noDevice = true;
/*     */       return;
/*     */     } 
/* 106 */     if (!ALC10.alcMakeContextCurrent(this.context)) {
/* 107 */       this.noDevice = true;
/*     */       return;
/*     */     } 
/* 110 */     AL.createCapabilities(deviceCapabilities);
/*     */     
/* 112 */     this.allSources = new IntArray(false, simultaneousSources);
/* 113 */     for (int i = 0; i < simultaneousSources; i++) {
/* 114 */       int sourceID = AL10.alGenSources();
/* 115 */       if (AL10.alGetError() != 0)
/* 116 */         break;  this.allSources.add(sourceID);
/*     */     } 
/* 118 */     this.idleSources = new IntArray(this.allSources);
/* 119 */     this.soundIdToSource = new LongMap();
/* 120 */     this.sourceToSoundId = new IntMap();
/*     */ 
/*     */     
/* 123 */     FloatBuffer orientation = BufferUtils.createFloatBuffer(6).put(new float[] { 0.0F, 0.0F, -1.0F, 0.0F, 1.0F, 0.0F });
/* 124 */     orientation.flip();
/* 125 */     AL10.alListenerfv(4111, orientation);
/* 126 */     FloatBuffer velocity = BufferUtils.createFloatBuffer(3).put(new float[] { 0.0F, 0.0F, 0.0F });
/* 127 */     velocity.flip();
/* 128 */     AL10.alListenerfv(4102, velocity);
/* 129 */     FloatBuffer position = BufferUtils.createFloatBuffer(3).put(new float[] { 0.0F, 0.0F, 0.0F });
/* 130 */     position.flip();
/* 131 */     AL10.alListenerfv(4100, position);
/*     */     
/* 133 */     this.recentSounds = new OpenALSound[simultaneousSources];
/*     */   }
/*     */   
/*     */   public void registerSound(String extension, Class<? extends OpenALSound> soundClass) {
/* 137 */     if (extension == null) throw new IllegalArgumentException("extension cannot be null."); 
/* 138 */     if (soundClass == null) throw new IllegalArgumentException("soundClass cannot be null."); 
/* 139 */     this.extensionToSoundClass.put(extension, soundClass);
/*     */   }
/*     */   
/*     */   public void registerMusic(String extension, Class<? extends OpenALMusic> musicClass) {
/* 143 */     if (extension == null) throw new IllegalArgumentException("extension cannot be null."); 
/* 144 */     if (musicClass == null) throw new IllegalArgumentException("musicClass cannot be null."); 
/* 145 */     this.extensionToMusicClass.put(extension, musicClass);
/*     */   }
/*     */   
/*     */   public OpenALSound newSound(FileHandle file) {
/* 149 */     if (file == null) throw new IllegalArgumentException("file cannot be null."); 
/* 150 */     Class<? extends OpenALSound> soundClass = (Class<? extends OpenALSound>)this.extensionToSoundClass.get(file.extension().toLowerCase());
/* 151 */     if (soundClass == null) throw new GdxRuntimeException("Unknown file extension for sound: " + file); 
/*     */     try {
/* 153 */       return soundClass.getConstructor(new Class[] { OpenALLwjgl3Audio.class, FileHandle.class }).newInstance(new Object[] { this, file });
/* 154 */     } catch (Exception ex) {
/* 155 */       throw new GdxRuntimeException("Error creating sound " + soundClass.getName() + " for file: " + file, ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public OpenALMusic newMusic(FileHandle file) {
/* 160 */     if (file == null) throw new IllegalArgumentException("file cannot be null."); 
/* 161 */     Class<? extends OpenALMusic> musicClass = (Class<? extends OpenALMusic>)this.extensionToMusicClass.get(file.extension().toLowerCase());
/* 162 */     if (musicClass == null) throw new GdxRuntimeException("Unknown file extension for music: " + file); 
/*     */     try {
/* 164 */       return musicClass.getConstructor(new Class[] { OpenALLwjgl3Audio.class, FileHandle.class }).newInstance(new Object[] { this, file });
/* 165 */     } catch (Exception ex) {
/* 166 */       throw new GdxRuntimeException("Error creating music " + musicClass.getName() + " for file: " + file, ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   int obtainSource(boolean isMusic) {
/* 171 */     if (this.noDevice) return 0; 
/* 172 */     for (int i = 0, n = this.idleSources.size; i < n; i++) {
/* 173 */       int sourceId = this.idleSources.get(i);
/* 174 */       int state = AL10.alGetSourcei(sourceId, 4112);
/* 175 */       if (state != 4114 && state != 4115) {
/* 176 */         if (isMusic) {
/* 177 */           this.idleSources.removeIndex(i);
/*     */         } else {
/* 179 */           Long oldSoundId = (Long)this.sourceToSoundId.remove(sourceId);
/* 180 */           if (oldSoundId != null) this.soundIdToSource.remove(oldSoundId.longValue());
/*     */           
/* 182 */           long soundId = this.nextSoundId++;
/* 183 */           this.sourceToSoundId.put(sourceId, Long.valueOf(soundId));
/* 184 */           this.soundIdToSource.put(soundId, Integer.valueOf(sourceId));
/*     */         } 
/* 186 */         AL10.alSourceStop(sourceId);
/* 187 */         AL10.alSourcei(sourceId, 4105, 0);
/* 188 */         AL10.alSourcef(sourceId, 4106, 1.0F);
/* 189 */         AL10.alSourcef(sourceId, 4099, 1.0F);
/* 190 */         AL10.alSource3f(sourceId, 4100, 0.0F, 0.0F, 1.0F);
/* 191 */         return sourceId;
/*     */       } 
/*     */     } 
/* 194 */     return -1;
/*     */   }
/*     */   
/*     */   void freeSource(int sourceID) {
/* 198 */     if (this.noDevice)
/* 199 */       return;  AL10.alSourceStop(sourceID);
/* 200 */     AL10.alSourcei(sourceID, 4105, 0);
/* 201 */     Long soundId = (Long)this.sourceToSoundId.remove(sourceID);
/* 202 */     if (soundId != null) this.soundIdToSource.remove(soundId.longValue()); 
/* 203 */     this.idleSources.add(sourceID);
/*     */   }
/*     */   
/*     */   void freeBuffer(int bufferID) {
/* 207 */     if (this.noDevice)
/* 208 */       return;  for (int i = 0, n = this.idleSources.size; i < n; i++) {
/* 209 */       int sourceID = this.idleSources.get(i);
/* 210 */       if (AL10.alGetSourcei(sourceID, 4105) == bufferID) {
/* 211 */         Long soundId = (Long)this.sourceToSoundId.remove(sourceID);
/* 212 */         if (soundId != null) this.soundIdToSource.remove(soundId.longValue()); 
/* 213 */         AL10.alSourceStop(sourceID);
/* 214 */         AL10.alSourcei(sourceID, 4105, 0);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   void stopSourcesWithBuffer(int bufferID) {
/* 220 */     if (this.noDevice)
/* 221 */       return;  for (int i = 0, n = this.idleSources.size; i < n; i++) {
/* 222 */       int sourceID = this.idleSources.get(i);
/* 223 */       if (AL10.alGetSourcei(sourceID, 4105) == bufferID) {
/* 224 */         Long soundId = (Long)this.sourceToSoundId.remove(sourceID);
/* 225 */         if (soundId != null) this.soundIdToSource.remove(soundId.longValue()); 
/* 226 */         AL10.alSourceStop(sourceID);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   void pauseSourcesWithBuffer(int bufferID) {
/* 232 */     if (this.noDevice)
/* 233 */       return;  for (int i = 0, n = this.idleSources.size; i < n; i++) {
/* 234 */       int sourceID = this.idleSources.get(i);
/* 235 */       if (AL10.alGetSourcei(sourceID, 4105) == bufferID) AL10.alSourcePause(sourceID); 
/*     */     } 
/*     */   }
/*     */   
/*     */   void resumeSourcesWithBuffer(int bufferID) {
/* 240 */     if (this.noDevice)
/* 241 */       return;  for (int i = 0, n = this.idleSources.size; i < n; i++) {
/* 242 */       int sourceID = this.idleSources.get(i);
/* 243 */       if (AL10.alGetSourcei(sourceID, 4105) == bufferID && 
/* 244 */         AL10.alGetSourcei(sourceID, 4112) == 4115) AL10.alSourcePlay(sourceID);
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/* 251 */     if (this.noDevice)
/* 252 */       return;  for (int i = 0; i < this.music.size; i++)
/* 253 */       ((OpenALMusic[])this.music.items)[i].update(); 
/*     */   }
/*     */   
/*     */   public long getSoundId(int sourceId) {
/* 257 */     Long soundId = (Long)this.sourceToSoundId.get(sourceId);
/* 258 */     return (soundId != null) ? soundId.longValue() : -1L;
/*     */   }
/*     */   
/*     */   public int getSourceId(long soundId) {
/* 262 */     Integer sourceId = (Integer)this.soundIdToSource.get(soundId);
/* 263 */     return (sourceId != null) ? sourceId.intValue() : -1;
/*     */   }
/*     */   
/*     */   public void stopSound(long soundId) {
/* 267 */     Integer sourceId = (Integer)this.soundIdToSource.get(soundId);
/* 268 */     if (sourceId != null) AL10.alSourceStop(sourceId.intValue()); 
/*     */   }
/*     */   
/*     */   public void pauseSound(long soundId) {
/* 272 */     Integer sourceId = (Integer)this.soundIdToSource.get(soundId);
/* 273 */     if (sourceId != null) AL10.alSourcePause(sourceId.intValue()); 
/*     */   }
/*     */   
/*     */   public void resumeSound(long soundId) {
/* 277 */     int sourceId = ((Integer)this.soundIdToSource.get(soundId, Integer.valueOf(-1))).intValue();
/* 278 */     if (sourceId != -1 && AL10.alGetSourcei(sourceId, 4112) == 4115) AL10.alSourcePlay(sourceId); 
/*     */   }
/*     */   
/*     */   public void setSoundGain(long soundId, float volume) {
/* 282 */     Integer sourceId = (Integer)this.soundIdToSource.get(soundId);
/* 283 */     if (sourceId != null) AL10.alSourcef(sourceId.intValue(), 4106, volume); 
/*     */   }
/*     */   
/*     */   public void setSoundLooping(long soundId, boolean looping) {
/* 287 */     Integer sourceId = (Integer)this.soundIdToSource.get(soundId);
/* 288 */     if (sourceId != null) AL10.alSourcei(sourceId.intValue(), 4103, looping ? 1 : 0); 
/*     */   }
/*     */   
/*     */   public void setSoundPitch(long soundId, float pitch) {
/* 292 */     Integer sourceId = (Integer)this.soundIdToSource.get(soundId);
/* 293 */     if (sourceId != null) AL10.alSourcef(sourceId.intValue(), 4099, pitch); 
/*     */   }
/*     */   
/*     */   public void setSoundPan(long soundId, float pan, float volume) {
/* 297 */     int sourceId = ((Integer)this.soundIdToSource.get(soundId, Integer.valueOf(-1))).intValue();
/* 298 */     if (sourceId != -1) {
/* 299 */       AL10.alSource3f(sourceId, 4100, MathUtils.cos((pan - 1.0F) * 1.5707964F), 0.0F, 
/* 300 */           MathUtils.sin((pan + 1.0F) * 1.5707964F));
/* 301 */       AL10.alSourcef(sourceId, 4106, volume);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void dispose() {
/* 306 */     if (this.noDevice)
/* 307 */       return;  for (int i = 0, n = this.allSources.size; i < n; i++) {
/* 308 */       int sourceID = this.allSources.get(i);
/* 309 */       int state = AL10.alGetSourcei(sourceID, 4112);
/* 310 */       if (state != 4116) AL10.alSourceStop(sourceID); 
/* 311 */       AL10.alDeleteSources(sourceID);
/*     */     } 
/*     */     
/* 314 */     this.sourceToSoundId.clear();
/* 315 */     this.soundIdToSource.clear();
/*     */     
/* 317 */     ALC10.alcDestroyContext(this.context);
/* 318 */     ALC10.alcCloseDevice(this.device);
/*     */   }
/*     */   
/*     */   public AudioDevice newAudioDevice(int sampleRate, final boolean isMono) {
/* 322 */     if (this.noDevice) return new AudioDevice()
/*     */         {
/*     */           public void writeSamples(float[] samples, int offset, int numSamples) {}
/*     */ 
/*     */ 
/*     */           
/*     */           public void writeSamples(short[] samples, int offset, int numSamples) {}
/*     */ 
/*     */ 
/*     */           
/*     */           public void setVolume(float volume) {}
/*     */ 
/*     */ 
/*     */           
/*     */           public boolean isMono() {
/* 337 */             return isMono;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getLatency() {
/* 342 */             return 0;
/*     */           }
/*     */ 
/*     */           
/*     */           public void dispose() {}
/*     */         };
/*     */     
/* 349 */     return new OpenALAudioDevice(this, sampleRate, isMono, this.deviceBufferSize, this.deviceBufferCount);
/*     */   }
/*     */   
/*     */   public AudioRecorder newAudioRecorder(int samplingRate, boolean isMono) {
/* 353 */     if (this.noDevice) return new AudioRecorder()
/*     */         {
/*     */           public void read(short[] samples, int offset, int numSamples) {}
/*     */ 
/*     */ 
/*     */           
/*     */           public void dispose() {}
/*     */         };
/*     */     
/* 362 */     return new JavaSoundAudioRecorder(samplingRate, isMono);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void retain(OpenALSound sound, boolean stop) {
/* 369 */     this.mostRecetSound++;
/* 370 */     this.mostRecetSound %= this.recentSounds.length;
/*     */     
/* 372 */     if (stop)
/*     */     {
/* 374 */       if (this.recentSounds[this.mostRecetSound] != null) this.recentSounds[this.mostRecetSound].stop();
/*     */     
/*     */     }
/* 377 */     this.recentSounds[this.mostRecetSound] = sound;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forget(OpenALSound sound) {
/* 382 */     for (int i = 0; i < this.recentSounds.length; i++) {
/* 383 */       if (this.recentSounds[i] == sound) this.recentSounds[i] = null; 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\audio\OpenALLwjgl3Audio.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */