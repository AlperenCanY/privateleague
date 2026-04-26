/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.util.Set;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.ThreadLocalUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ALCapabilities
/*     */ {
/*     */   public final long alGetError;
/*     */   public final long alEnable;
/*     */   public final long alDisable;
/*     */   public final long alIsEnabled;
/*     */   public final long alGetBoolean;
/*     */   public final long alGetInteger;
/*     */   public final long alGetFloat;
/*     */   public final long alGetDouble;
/*     */   public final long alGetBooleanv;
/*     */   public final long alGetIntegerv;
/*     */   public final long alGetFloatv;
/*     */   public final long alGetDoublev;
/*     */   public final long alGetString;
/*     */   public final long alDistanceModel;
/*     */   public final long alDopplerFactor;
/*     */   public final long alDopplerVelocity;
/*     */   public final long alListenerf;
/*     */   public final long alListeneri;
/*     */   public final long alListener3f;
/*     */   public final long alListenerfv;
/*     */   public final long alGetListenerf;
/*     */   public final long alGetListeneri;
/*     */   public final long alGetListener3f;
/*     */   public final long alGetListenerfv;
/*     */   public final long alGenSources;
/*     */   public final long alDeleteSources;
/*     */   public final long alIsSource;
/*     */   public final long alSourcef;
/*     */   public final long alSource3f;
/*     */   public final long alSourcefv;
/*     */   public final long alSourcei;
/*     */   public final long alGetSourcef;
/*     */   public final long alGetSource3f;
/*     */   public final long alGetSourcefv;
/*     */   public final long alGetSourcei;
/*     */   public final long alGetSourceiv;
/*     */   public final long alSourceQueueBuffers;
/*     */   public final long alSourceUnqueueBuffers;
/*     */   public final long alSourcePlay;
/*     */   public final long alSourcePause;
/*     */   public final long alSourceStop;
/*     */   public final long alSourceRewind;
/*     */   public final long alSourcePlayv;
/*     */   public final long alSourcePausev;
/*     */   public final long alSourceStopv;
/*     */   public final long alSourceRewindv;
/*     */   public final long alGenBuffers;
/*     */   public final long alDeleteBuffers;
/*     */   public final long alIsBuffer;
/*     */   public final long alGetBufferf;
/*     */   public final long alGetBufferi;
/*     */   public final long alBufferData;
/*     */   public final long alGetEnumValue;
/*     */   public final long alGetProcAddress;
/*     */   public final long alIsExtensionPresent;
/*     */   public final long alListener3i;
/*     */   public final long alGetListeneriv;
/*     */   public final long alSource3i;
/*     */   public final long alListeneriv;
/*     */   public final long alSourceiv;
/*     */   public final long alBufferf;
/*     */   public final long alBuffer3f;
/*     */   public final long alBufferfv;
/*     */   public final long alBufferi;
/*     */   public final long alBuffer3i;
/*     */   public final long alBufferiv;
/*     */   public final long alGetBufferiv;
/*     */   public final long alGetBufferfv;
/*     */   public final long alSpeedOfSound;
/*     */   public final long alGenEffects;
/*     */   public final long alDeleteEffects;
/*     */   public final long alIsEffect;
/*     */   public final long alEffecti;
/*     */   public final long alEffectiv;
/*     */   public final long alEffectf;
/*     */   public final long alEffectfv;
/*     */   public final long alGetEffecti;
/*     */   public final long alGetEffectiv;
/*     */   public final long alGetEffectf;
/*     */   public final long alGetEffectfv;
/*     */   public final long alGenFilters;
/*     */   public final long alDeleteFilters;
/*     */   public final long alIsFilter;
/*     */   public final long alFilteri;
/*     */   public final long alFilteriv;
/*     */   public final long alFilterf;
/*     */   public final long alFilterfv;
/*     */   public final long alGetFilteri;
/*     */   public final long alGetFilteriv;
/*     */   public final long alGetFilterf;
/*     */   public final long alGetFilterfv;
/*     */   public final long alGenAuxiliaryEffectSlots;
/*     */   public final long alDeleteAuxiliaryEffectSlots;
/*     */   public final long alIsAuxiliaryEffectSlot;
/*     */   public final long alAuxiliaryEffectSloti;
/*     */   public final long alAuxiliaryEffectSlotiv;
/*     */   public final long alAuxiliaryEffectSlotf;
/*     */   public final long alAuxiliaryEffectSlotfv;
/*     */   public final long alGetAuxiliaryEffectSloti;
/*     */   public final long alGetAuxiliaryEffectSlotiv;
/*     */   public final long alGetAuxiliaryEffectSlotf;
/*     */   public final long alGetAuxiliaryEffectSlotfv;
/*     */   public final long alBufferDataStatic;
/*     */   public final long alDeferUpdatesSOFT;
/*     */   public final long alProcessUpdatesSOFT;
/*     */   public final long alSourcedSOFT;
/*     */   public final long alSource3dSOFT;
/*     */   public final long alSourcedvSOFT;
/*     */   public final long alGetSourcedSOFT;
/*     */   public final long alGetSource3dSOFT;
/*     */   public final long alGetSourcedvSOFT;
/*     */   public final long alSourcei64SOFT;
/*     */   public final long alSource3i64SOFT;
/*     */   public final long alSourcei64vSOFT;
/*     */   public final long alGetSourcei64SOFT;
/*     */   public final long alGetSource3i64SOFT;
/*     */   public final long alGetSourcei64vSOFT;
/*     */   public final long alGetStringiSOFT;
/*     */   public final boolean OpenAL10;
/*     */   public final boolean OpenAL11;
/*     */   public final boolean AL_EXT_ALAW;
/*     */   public final boolean AL_EXT_BFORMAT;
/*     */   public final boolean AL_EXT_DOUBLE;
/*     */   public final boolean ALC_EXT_EFX;
/*     */   public final boolean AL_EXT_EXPONENT_DISTANCE;
/*     */   public final boolean AL_EXT_FLOAT32;
/*     */   public final boolean AL_EXT_IMA4;
/*     */   public final boolean AL_EXT_LINEAR_DISTANCE;
/*     */   public final boolean AL_EXT_MCFORMATS;
/*     */   public final boolean AL_EXT_MULAW;
/*     */   public final boolean AL_EXT_MULAW_BFORMAT;
/*     */   public final boolean AL_EXT_MULAW_MCFORMATS;
/*     */   public final boolean AL_EXT_OFFSET;
/*     */   public final boolean AL_EXT_source_distance_model;
/*     */   public final boolean AL_EXT_SOURCE_RADIUS;
/*     */   public final boolean AL_EXT_static_buffer;
/*     */   public final boolean AL_EXT_STEREO_ANGLES;
/*     */   public final boolean AL_EXT_vorbis;
/*     */   public final boolean AL_LOKI_IMA_ADPCM;
/*     */   public final boolean AL_LOKI_quadriphonic;
/*     */   public final boolean AL_LOKI_WAVE_format;
/*     */   public final boolean AL_SOFT_block_alignment;
/*     */   public final boolean AL_SOFT_deferred_updates;
/*     */   public final boolean AL_SOFT_direct_channels;
/*     */   public final boolean AL_SOFT_gain_clamp_ex;
/*     */   public final boolean AL_SOFT_loop_points;
/*     */   public final boolean AL_SOFT_MSADPCM;
/*     */   public final boolean AL_SOFT_source_latency;
/*     */   public final boolean AL_SOFT_source_length;
/*     */   public final boolean AL_SOFT_source_resampler;
/*     */   public final boolean AL_SOFT_source_spatialize;
/*     */   final PointerBuffer addresses;
/*     */   
/*     */   ALCapabilities(FunctionProvider provider, Set<String> ext) {
/* 208 */     this.alGetError = provider.getFunctionAddress("alGetError");
/* 209 */     this.alEnable = provider.getFunctionAddress("alEnable");
/* 210 */     this.alDisable = provider.getFunctionAddress("alDisable");
/* 211 */     this.alIsEnabled = provider.getFunctionAddress("alIsEnabled");
/* 212 */     this.alGetBoolean = provider.getFunctionAddress("alGetBoolean");
/* 213 */     this.alGetInteger = provider.getFunctionAddress("alGetInteger");
/* 214 */     this.alGetFloat = provider.getFunctionAddress("alGetFloat");
/* 215 */     this.alGetDouble = provider.getFunctionAddress("alGetDouble");
/* 216 */     this.alGetBooleanv = provider.getFunctionAddress("alGetBooleanv");
/* 217 */     this.alGetIntegerv = provider.getFunctionAddress("alGetIntegerv");
/* 218 */     this.alGetFloatv = provider.getFunctionAddress("alGetFloatv");
/* 219 */     this.alGetDoublev = provider.getFunctionAddress("alGetDoublev");
/* 220 */     this.alGetString = provider.getFunctionAddress("alGetString");
/* 221 */     this.alDistanceModel = provider.getFunctionAddress("alDistanceModel");
/* 222 */     this.alDopplerFactor = provider.getFunctionAddress("alDopplerFactor");
/* 223 */     this.alDopplerVelocity = provider.getFunctionAddress("alDopplerVelocity");
/* 224 */     this.alListenerf = provider.getFunctionAddress("alListenerf");
/* 225 */     this.alListeneri = provider.getFunctionAddress("alListeneri");
/* 226 */     this.alListener3f = provider.getFunctionAddress("alListener3f");
/* 227 */     this.alListenerfv = provider.getFunctionAddress("alListenerfv");
/* 228 */     this.alGetListenerf = provider.getFunctionAddress("alGetListenerf");
/* 229 */     this.alGetListeneri = provider.getFunctionAddress("alGetListeneri");
/* 230 */     this.alGetListener3f = provider.getFunctionAddress("alGetListener3f");
/* 231 */     this.alGetListenerfv = provider.getFunctionAddress("alGetListenerfv");
/* 232 */     this.alGenSources = provider.getFunctionAddress("alGenSources");
/* 233 */     this.alDeleteSources = provider.getFunctionAddress("alDeleteSources");
/* 234 */     this.alIsSource = provider.getFunctionAddress("alIsSource");
/* 235 */     this.alSourcef = provider.getFunctionAddress("alSourcef");
/* 236 */     this.alSource3f = provider.getFunctionAddress("alSource3f");
/* 237 */     this.alSourcefv = provider.getFunctionAddress("alSourcefv");
/* 238 */     this.alSourcei = provider.getFunctionAddress("alSourcei");
/* 239 */     this.alGetSourcef = provider.getFunctionAddress("alGetSourcef");
/* 240 */     this.alGetSource3f = provider.getFunctionAddress("alGetSource3f");
/* 241 */     this.alGetSourcefv = provider.getFunctionAddress("alGetSourcefv");
/* 242 */     this.alGetSourcei = provider.getFunctionAddress("alGetSourcei");
/* 243 */     this.alGetSourceiv = provider.getFunctionAddress("alGetSourceiv");
/* 244 */     this.alSourceQueueBuffers = provider.getFunctionAddress("alSourceQueueBuffers");
/* 245 */     this.alSourceUnqueueBuffers = provider.getFunctionAddress("alSourceUnqueueBuffers");
/* 246 */     this.alSourcePlay = provider.getFunctionAddress("alSourcePlay");
/* 247 */     this.alSourcePause = provider.getFunctionAddress("alSourcePause");
/* 248 */     this.alSourceStop = provider.getFunctionAddress("alSourceStop");
/* 249 */     this.alSourceRewind = provider.getFunctionAddress("alSourceRewind");
/* 250 */     this.alSourcePlayv = provider.getFunctionAddress("alSourcePlayv");
/* 251 */     this.alSourcePausev = provider.getFunctionAddress("alSourcePausev");
/* 252 */     this.alSourceStopv = provider.getFunctionAddress("alSourceStopv");
/* 253 */     this.alSourceRewindv = provider.getFunctionAddress("alSourceRewindv");
/* 254 */     this.alGenBuffers = provider.getFunctionAddress("alGenBuffers");
/* 255 */     this.alDeleteBuffers = provider.getFunctionAddress("alDeleteBuffers");
/* 256 */     this.alIsBuffer = provider.getFunctionAddress("alIsBuffer");
/* 257 */     this.alGetBufferf = provider.getFunctionAddress("alGetBufferf");
/* 258 */     this.alGetBufferi = provider.getFunctionAddress("alGetBufferi");
/* 259 */     this.alBufferData = provider.getFunctionAddress("alBufferData");
/* 260 */     this.alGetEnumValue = provider.getFunctionAddress("alGetEnumValue");
/* 261 */     this.alGetProcAddress = provider.getFunctionAddress("alGetProcAddress");
/* 262 */     this.alIsExtensionPresent = provider.getFunctionAddress("alIsExtensionPresent");
/* 263 */     this.alListener3i = provider.getFunctionAddress("alListener3i");
/* 264 */     this.alGetListeneriv = provider.getFunctionAddress("alGetListeneriv");
/* 265 */     this.alSource3i = provider.getFunctionAddress("alSource3i");
/* 266 */     this.alListeneriv = provider.getFunctionAddress("alListeneriv");
/* 267 */     this.alSourceiv = provider.getFunctionAddress("alSourceiv");
/* 268 */     this.alBufferf = provider.getFunctionAddress("alBufferf");
/* 269 */     this.alBuffer3f = provider.getFunctionAddress("alBuffer3f");
/* 270 */     this.alBufferfv = provider.getFunctionAddress("alBufferfv");
/* 271 */     this.alBufferi = provider.getFunctionAddress("alBufferi");
/* 272 */     this.alBuffer3i = provider.getFunctionAddress("alBuffer3i");
/* 273 */     this.alBufferiv = provider.getFunctionAddress("alBufferiv");
/* 274 */     this.alGetBufferiv = provider.getFunctionAddress("alGetBufferiv");
/* 275 */     this.alGetBufferfv = provider.getFunctionAddress("alGetBufferfv");
/* 276 */     this.alSpeedOfSound = provider.getFunctionAddress("alSpeedOfSound");
/* 277 */     this.alGenEffects = provider.getFunctionAddress("alGenEffects");
/* 278 */     this.alDeleteEffects = provider.getFunctionAddress("alDeleteEffects");
/* 279 */     this.alIsEffect = provider.getFunctionAddress("alIsEffect");
/* 280 */     this.alEffecti = provider.getFunctionAddress("alEffecti");
/* 281 */     this.alEffectiv = provider.getFunctionAddress("alEffectiv");
/* 282 */     this.alEffectf = provider.getFunctionAddress("alEffectf");
/* 283 */     this.alEffectfv = provider.getFunctionAddress("alEffectfv");
/* 284 */     this.alGetEffecti = provider.getFunctionAddress("alGetEffecti");
/* 285 */     this.alGetEffectiv = provider.getFunctionAddress("alGetEffectiv");
/* 286 */     this.alGetEffectf = provider.getFunctionAddress("alGetEffectf");
/* 287 */     this.alGetEffectfv = provider.getFunctionAddress("alGetEffectfv");
/* 288 */     this.alGenFilters = provider.getFunctionAddress("alGenFilters");
/* 289 */     this.alDeleteFilters = provider.getFunctionAddress("alDeleteFilters");
/* 290 */     this.alIsFilter = provider.getFunctionAddress("alIsFilter");
/* 291 */     this.alFilteri = provider.getFunctionAddress("alFilteri");
/* 292 */     this.alFilteriv = provider.getFunctionAddress("alFilteriv");
/* 293 */     this.alFilterf = provider.getFunctionAddress("alFilterf");
/* 294 */     this.alFilterfv = provider.getFunctionAddress("alFilterfv");
/* 295 */     this.alGetFilteri = provider.getFunctionAddress("alGetFilteri");
/* 296 */     this.alGetFilteriv = provider.getFunctionAddress("alGetFilteriv");
/* 297 */     this.alGetFilterf = provider.getFunctionAddress("alGetFilterf");
/* 298 */     this.alGetFilterfv = provider.getFunctionAddress("alGetFilterfv");
/* 299 */     this.alGenAuxiliaryEffectSlots = provider.getFunctionAddress("alGenAuxiliaryEffectSlots");
/* 300 */     this.alDeleteAuxiliaryEffectSlots = provider.getFunctionAddress("alDeleteAuxiliaryEffectSlots");
/* 301 */     this.alIsAuxiliaryEffectSlot = provider.getFunctionAddress("alIsAuxiliaryEffectSlot");
/* 302 */     this.alAuxiliaryEffectSloti = provider.getFunctionAddress("alAuxiliaryEffectSloti");
/* 303 */     this.alAuxiliaryEffectSlotiv = provider.getFunctionAddress("alAuxiliaryEffectSlotiv");
/* 304 */     this.alAuxiliaryEffectSlotf = provider.getFunctionAddress("alAuxiliaryEffectSlotf");
/* 305 */     this.alAuxiliaryEffectSlotfv = provider.getFunctionAddress("alAuxiliaryEffectSlotfv");
/* 306 */     this.alGetAuxiliaryEffectSloti = provider.getFunctionAddress("alGetAuxiliaryEffectSloti");
/* 307 */     this.alGetAuxiliaryEffectSlotiv = provider.getFunctionAddress("alGetAuxiliaryEffectSlotiv");
/* 308 */     this.alGetAuxiliaryEffectSlotf = provider.getFunctionAddress("alGetAuxiliaryEffectSlotf");
/* 309 */     this.alGetAuxiliaryEffectSlotfv = provider.getFunctionAddress("alGetAuxiliaryEffectSlotfv");
/* 310 */     this.alBufferDataStatic = provider.getFunctionAddress("alBufferDataStatic");
/* 311 */     this.alDeferUpdatesSOFT = provider.getFunctionAddress("alDeferUpdatesSOFT");
/* 312 */     this.alProcessUpdatesSOFT = provider.getFunctionAddress("alProcessUpdatesSOFT");
/* 313 */     this.alSourcedSOFT = provider.getFunctionAddress("alSourcedSOFT");
/* 314 */     this.alSource3dSOFT = provider.getFunctionAddress("alSource3dSOFT");
/* 315 */     this.alSourcedvSOFT = provider.getFunctionAddress("alSourcedvSOFT");
/* 316 */     this.alGetSourcedSOFT = provider.getFunctionAddress("alGetSourcedSOFT");
/* 317 */     this.alGetSource3dSOFT = provider.getFunctionAddress("alGetSource3dSOFT");
/* 318 */     this.alGetSourcedvSOFT = provider.getFunctionAddress("alGetSourcedvSOFT");
/* 319 */     this.alSourcei64SOFT = provider.getFunctionAddress("alSourcei64SOFT");
/* 320 */     this.alSource3i64SOFT = provider.getFunctionAddress("alSource3i64SOFT");
/* 321 */     this.alSourcei64vSOFT = provider.getFunctionAddress("alSourcei64vSOFT");
/* 322 */     this.alGetSourcei64SOFT = provider.getFunctionAddress("alGetSourcei64SOFT");
/* 323 */     this.alGetSource3i64SOFT = provider.getFunctionAddress("alGetSource3i64SOFT");
/* 324 */     this.alGetSourcei64vSOFT = provider.getFunctionAddress("alGetSourcei64vSOFT");
/* 325 */     this.alGetStringiSOFT = provider.getFunctionAddress("alGetStringiSOFT");
/*     */     
/* 327 */     this.OpenAL10 = (ext.contains("OpenAL10") && checkExtension("OpenAL10", AL10.isAvailable(this)));
/* 328 */     this.OpenAL11 = (ext.contains("OpenAL11") && checkExtension("OpenAL11", AL11.isAvailable(this)));
/* 329 */     this.AL_EXT_ALAW = ext.contains("AL_EXT_ALAW");
/* 330 */     this.AL_EXT_BFORMAT = ext.contains("AL_EXT_BFORMAT");
/* 331 */     this.AL_EXT_DOUBLE = ext.contains("AL_EXT_DOUBLE");
/* 332 */     this.ALC_EXT_EFX = (ext.contains("ALC_EXT_EFX") && checkExtension("ALC_EXT_EFX", EXTEfx.isAvailable(this)));
/* 333 */     this.AL_EXT_EXPONENT_DISTANCE = ext.contains("AL_EXT_EXPONENT_DISTANCE");
/* 334 */     this.AL_EXT_FLOAT32 = ext.contains("AL_EXT_FLOAT32");
/* 335 */     this.AL_EXT_IMA4 = ext.contains("AL_EXT_IMA4");
/* 336 */     this.AL_EXT_LINEAR_DISTANCE = ext.contains("AL_EXT_LINEAR_DISTANCE");
/* 337 */     this.AL_EXT_MCFORMATS = ext.contains("AL_EXT_MCFORMATS");
/* 338 */     this.AL_EXT_MULAW = ext.contains("AL_EXT_MULAW");
/* 339 */     this.AL_EXT_MULAW_BFORMAT = ext.contains("AL_EXT_MULAW_BFORMAT");
/* 340 */     this.AL_EXT_MULAW_MCFORMATS = ext.contains("AL_EXT_MULAW_MCFORMATS");
/* 341 */     this.AL_EXT_OFFSET = ext.contains("AL_EXT_OFFSET");
/* 342 */     this.AL_EXT_source_distance_model = ext.contains("AL_EXT_source_distance_model");
/* 343 */     this.AL_EXT_SOURCE_RADIUS = ext.contains("AL_EXT_SOURCE_RADIUS");
/* 344 */     this.AL_EXT_static_buffer = (ext.contains("AL_EXT_static_buffer") && checkExtension("AL_EXT_static_buffer", EXTStaticBuffer.isAvailable(this)));
/* 345 */     this.AL_EXT_STEREO_ANGLES = ext.contains("AL_EXT_STEREO_ANGLES");
/* 346 */     this.AL_EXT_vorbis = ext.contains("AL_EXT_vorbis");
/* 347 */     this.AL_LOKI_IMA_ADPCM = ext.contains("AL_LOKI_IMA_ADPCM");
/* 348 */     this.AL_LOKI_quadriphonic = ext.contains("AL_LOKI_quadriphonic");
/* 349 */     this.AL_LOKI_WAVE_format = ext.contains("AL_LOKI_WAVE_format");
/* 350 */     this.AL_SOFT_block_alignment = ext.contains("AL_SOFT_block_alignment");
/* 351 */     this.AL_SOFT_deferred_updates = (ext.contains("AL_SOFT_deferred_updates") && checkExtension("AL_SOFT_deferred_updates", SOFTDeferredUpdates.isAvailable(this)));
/* 352 */     this.AL_SOFT_direct_channels = ext.contains("AL_SOFT_direct_channels");
/* 353 */     this.AL_SOFT_gain_clamp_ex = ext.contains("AL_SOFT_gain_clamp_ex");
/* 354 */     this.AL_SOFT_loop_points = ext.contains("AL_SOFT_loop_points");
/* 355 */     this.AL_SOFT_MSADPCM = ext.contains("AL_SOFT_MSADPCM");
/* 356 */     this.AL_SOFT_source_latency = (ext.contains("AL_SOFT_source_latency") && checkExtension("AL_SOFT_source_latency", SOFTSourceLatency.isAvailable(this)));
/* 357 */     this.AL_SOFT_source_length = ext.contains("AL_SOFT_source_length");
/* 358 */     this.AL_SOFT_source_resampler = (ext.contains("AL_SOFT_source_resampler") && checkExtension("AL_SOFT_source_resampler", SOFTSourceResampler.isAvailable(this)));
/* 359 */     this.AL_SOFT_source_spatialize = ext.contains("AL_SOFT_source_spatialize");
/*     */     
/* 361 */     this.addresses = ThreadLocalUtil.getAddressesFromCapabilities(this);
/*     */   }
/*     */   
/*     */   private static boolean checkExtension(String extension, boolean supported) {
/* 365 */     if (supported) {
/* 366 */       return true;
/*     */     }
/*     */     
/* 369 */     APIUtil.apiLog("[AL] " + extension + " was reported as available but an entry point is missing.");
/* 370 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\ALCapabilities.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */