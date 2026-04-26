/*     */ package org.lwjgl.openal;
/*     */ 
/*     */ import java.util.Set;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.FunctionProviderLocal;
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
/*     */ public final class ALCCapabilities
/*     */ {
/*     */   public final long alcOpenDevice;
/*     */   public final long alcCloseDevice;
/*     */   public final long alcCreateContext;
/*     */   public final long alcMakeContextCurrent;
/*     */   public final long alcProcessContext;
/*     */   public final long alcSuspendContext;
/*     */   public final long alcDestroyContext;
/*     */   public final long alcGetCurrentContext;
/*     */   public final long alcGetContextsDevice;
/*     */   public final long alcIsExtensionPresent;
/*     */   public final long alcGetProcAddress;
/*     */   public final long alcGetEnumValue;
/*     */   public final long alcGetError;
/*     */   public final long alcGetString;
/*     */   public final long alcGetIntegerv;
/*     */   public final long alcCaptureOpenDevice;
/*     */   public final long alcCaptureCloseDevice;
/*     */   public final long alcCaptureStart;
/*     */   public final long alcCaptureStop;
/*     */   public final long alcCaptureSamples;
/*     */   public final long alcSetThreadContext;
/*     */   public final long alcGetThreadContext;
/*     */   public final long alcGetInteger64vSOFT;
/*     */   public final long alcGetStringiSOFT;
/*     */   public final long alcResetDeviceSOFT;
/*     */   public final long alcLoopbackOpenDeviceSOFT;
/*     */   public final long alcIsRenderFormatSupportedSOFT;
/*     */   public final long alcRenderSamplesSOFT;
/*     */   public final long alcDevicePauseSOFT;
/*     */   public final long alcDeviceResumeSOFT;
/*     */   public final boolean OpenALC10;
/*     */   public final boolean OpenALC11;
/*     */   public final boolean ALC_ENUMERATE_ALL_EXT;
/*     */   public final boolean ALC_ENUMERATION_EXT;
/*     */   public final boolean ALC_EXT_CAPTURE;
/*     */   public final boolean ALC_EXT_DEDICATED;
/*     */   public final boolean ALC_EXT_DEFAULT_FILTER_ORDER;
/*     */   public final boolean ALC_EXT_disconnect;
/*     */   public final boolean ALC_EXT_EFX;
/*     */   public final boolean ALC_EXT_thread_local_context;
/*     */   public final boolean ALC_LOKI_audio_channel;
/*     */   public final boolean ALC_SOFT_device_clock;
/*     */   public final boolean ALC_SOFT_HRTF;
/*     */   public final boolean ALC_SOFT_loopback;
/*     */   public final boolean ALC_SOFT_output_limiter;
/*     */   public final boolean ALC_SOFT_pause_device;
/*     */   
/*     */   ALCCapabilities(FunctionProviderLocal provider, long device, Set<String> ext) {
/*  86 */     this.alcOpenDevice = provider.getFunctionAddress("alcOpenDevice");
/*  87 */     this.alcCloseDevice = provider.getFunctionAddress("alcCloseDevice");
/*  88 */     this.alcCreateContext = provider.getFunctionAddress("alcCreateContext");
/*  89 */     this.alcMakeContextCurrent = provider.getFunctionAddress("alcMakeContextCurrent");
/*  90 */     this.alcProcessContext = provider.getFunctionAddress("alcProcessContext");
/*  91 */     this.alcSuspendContext = provider.getFunctionAddress("alcSuspendContext");
/*  92 */     this.alcDestroyContext = provider.getFunctionAddress("alcDestroyContext");
/*  93 */     this.alcGetCurrentContext = provider.getFunctionAddress("alcGetCurrentContext");
/*  94 */     this.alcGetContextsDevice = provider.getFunctionAddress("alcGetContextsDevice");
/*  95 */     this.alcIsExtensionPresent = provider.getFunctionAddress("alcIsExtensionPresent");
/*  96 */     this.alcGetProcAddress = provider.getFunctionAddress("alcGetProcAddress");
/*  97 */     this.alcGetEnumValue = provider.getFunctionAddress("alcGetEnumValue");
/*  98 */     this.alcGetError = provider.getFunctionAddress("alcGetError");
/*  99 */     this.alcGetString = provider.getFunctionAddress("alcGetString");
/* 100 */     this.alcGetIntegerv = provider.getFunctionAddress("alcGetIntegerv");
/* 101 */     this.alcCaptureOpenDevice = provider.getFunctionAddress("alcCaptureOpenDevice");
/* 102 */     this.alcCaptureCloseDevice = provider.getFunctionAddress("alcCaptureCloseDevice");
/* 103 */     this.alcCaptureStart = provider.getFunctionAddress("alcCaptureStart");
/* 104 */     this.alcCaptureStop = provider.getFunctionAddress("alcCaptureStop");
/* 105 */     this.alcCaptureSamples = provider.getFunctionAddress("alcCaptureSamples");
/* 106 */     this.alcSetThreadContext = provider.getFunctionAddress(device, "alcSetThreadContext");
/* 107 */     this.alcGetThreadContext = provider.getFunctionAddress(device, "alcGetThreadContext");
/* 108 */     this.alcGetInteger64vSOFT = provider.getFunctionAddress(device, "alcGetInteger64vSOFT");
/* 109 */     this.alcGetStringiSOFT = provider.getFunctionAddress(device, "alcGetStringiSOFT");
/* 110 */     this.alcResetDeviceSOFT = provider.getFunctionAddress(device, "alcResetDeviceSOFT");
/* 111 */     this.alcLoopbackOpenDeviceSOFT = provider.getFunctionAddress(device, "alcLoopbackOpenDeviceSOFT");
/* 112 */     this.alcIsRenderFormatSupportedSOFT = provider.getFunctionAddress(device, "alcIsRenderFormatSupportedSOFT");
/* 113 */     this.alcRenderSamplesSOFT = provider.getFunctionAddress(device, "alcRenderSamplesSOFT");
/* 114 */     this.alcDevicePauseSOFT = provider.getFunctionAddress(device, "alcDevicePauseSOFT");
/* 115 */     this.alcDeviceResumeSOFT = provider.getFunctionAddress(device, "alcDeviceResumeSOFT");
/*     */     
/* 117 */     this.OpenALC10 = (ext.contains("OpenALC10") && checkExtension("OpenALC10", ALC10.isAvailable(this)));
/* 118 */     this.OpenALC11 = (ext.contains("OpenALC11") && checkExtension("OpenALC11", ALC11.isAvailable(this)));
/* 119 */     this.ALC_ENUMERATE_ALL_EXT = ext.contains("ALC_ENUMERATE_ALL_EXT");
/* 120 */     this.ALC_ENUMERATION_EXT = ext.contains("ALC_ENUMERATION_EXT");
/* 121 */     this.ALC_EXT_CAPTURE = (ext.contains("ALC_EXT_CAPTURE") && checkExtension("ALC_EXT_CAPTURE", EXTCapture.isAvailable(this)));
/* 122 */     this.ALC_EXT_DEDICATED = ext.contains("ALC_EXT_DEDICATED");
/* 123 */     this.ALC_EXT_DEFAULT_FILTER_ORDER = ext.contains("ALC_EXT_DEFAULT_FILTER_ORDER");
/* 124 */     this.ALC_EXT_disconnect = ext.contains("ALC_EXT_disconnect");
/* 125 */     this.ALC_EXT_EFX = ext.contains("ALC_EXT_EFX");
/* 126 */     this.ALC_EXT_thread_local_context = (ext.contains("ALC_EXT_thread_local_context") && checkExtension("ALC_EXT_thread_local_context", EXTThreadLocalContext.isAvailable(this)));
/* 127 */     this.ALC_LOKI_audio_channel = ext.contains("ALC_LOKI_audio_channel");
/* 128 */     this.ALC_SOFT_device_clock = (ext.contains("ALC_SOFT_device_clock") && checkExtension("ALC_SOFT_device_clock", SOFTDeviceClock.isAvailable(this)));
/* 129 */     this.ALC_SOFT_HRTF = (ext.contains("ALC_SOFT_HRTF") && checkExtension("ALC_SOFT_HRTF", SOFTHRTF.isAvailable(this)));
/* 130 */     this.ALC_SOFT_loopback = (ext.contains("ALC_SOFT_loopback") && checkExtension("ALC_SOFT_loopback", SOFTLoopback.isAvailable(this)));
/* 131 */     this.ALC_SOFT_output_limiter = ext.contains("ALC_SOFT_output_limiter");
/* 132 */     this.ALC_SOFT_pause_device = (ext.contains("ALC_SOFT_pause_device") && checkExtension("ALC_SOFT_pause_device", SOFTPauseDevice.isAvailable(this)));
/*     */   }
/*     */   
/*     */   private static boolean checkExtension(String extension, boolean supported) {
/* 136 */     if (supported) {
/* 137 */       return true;
/*     */     }
/*     */     
/* 140 */     APIUtil.apiLog("[ALC] " + extension + " was reported as available but an entry point is missing.");
/* 141 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\ALCCapabilities.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */