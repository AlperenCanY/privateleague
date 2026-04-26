/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.util.Set;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.FunctionProvider;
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
/*     */ public final class GLXCapabilities
/*     */ {
/*     */   public final long glXQueryExtensionsString;
/*     */   public final long glXGetClientString;
/*     */   public final long glXQueryServerString;
/*     */   public final long glXGetCurrentDisplay;
/*     */   public final long glXGetFBConfigs;
/*     */   public final long glXChooseFBConfig;
/*     */   public final long glXGetFBConfigAttrib;
/*     */   public final long glXGetVisualFromFBConfig;
/*     */   public final long glXCreateWindow;
/*     */   public final long glXCreatePixmap;
/*     */   public final long glXDestroyPixmap;
/*     */   public final long glXCreatePbuffer;
/*     */   public final long glXDestroyPbuffer;
/*     */   public final long glXQueryDrawable;
/*     */   public final long glXCreateNewContext;
/*     */   public final long glXMakeContextCurrent;
/*     */   public final long glXGetCurrentReadDrawable;
/*     */   public final long glXQueryContext;
/*     */   public final long glXSelectEvent;
/*     */   public final long glXGetSelectedEvent;
/*     */   public final long glXGetProcAddress;
/*     */   public final long glXBlitContextFramebufferAMD;
/*     */   public final long glXCreateAssociatedContextAMD;
/*     */   public final long glXCreateAssociatedContextAttribsAMD;
/*     */   public final long glXDeleteAssociatedContextAMD;
/*     */   public final long glXGetContextGPUIDAMD;
/*     */   public final long glXGetCurrentAssociatedContextAMD;
/*     */   public final long glXGetGPUIDsAMD;
/*     */   public final long glXGetGPUInfoAMD;
/*     */   public final long glXMakeAssociatedContextCurrentAMD;
/*     */   public final long glXCreateContextAttribsARB;
/*     */   public final long glXGetProcAddressARB;
/*     */   public final long glXGetCurrentDisplayEXT;
/*     */   public final long glXQueryContextInfoEXT;
/*     */   public final long glXGetContextIDEXT;
/*     */   public final long glXImportContextEXT;
/*     */   public final long glXFreeContextEXT;
/*     */   public final long glXSwapIntervalEXT;
/*     */   public final long glXBindTexImageEXT;
/*     */   public final long glXReleaseTexImageEXT;
/*     */   public final long glXCopyBufferSubDataNV;
/*     */   public final long glXNamedCopyBufferSubDataNV;
/*     */   public final long glXCopyImageSubDataNV;
/*     */   public final long glXDelayBeforeSwapNV;
/*     */   public final long glXJoinSwapGroupNV;
/*     */   public final long glXBindSwapBarrierNV;
/*     */   public final long glXQuerySwapGroupNV;
/*     */   public final long glXQueryMaxSwapGroupsNV;
/*     */   public final long glXQueryFrameCountNV;
/*     */   public final long glXResetFrameCountNV;
/*     */   public final long glXMakeCurrentReadSGI;
/*     */   public final long glXGetCurrentReadDrawableSGI;
/*     */   public final long glXSwapIntervalSGI;
/*     */   public final long glXGetVideoSyncSGI;
/*     */   public final long glXWaitVideoSyncSGI;
/*     */   public final long glXGetFBConfigAttribSGIX;
/*     */   public final long glXChooseFBConfigSGIX;
/*     */   public final long glXCreateGLXPixmapWithConfigSGIX;
/*     */   public final long glXCreateContextWithConfigSGIX;
/*     */   public final long glXGetVisualFromFBConfigSGIX;
/*     */   public final long glXGetFBConfigFromVisualSGIX;
/*     */   public final long glXCreateGLXPbufferSGIX;
/*     */   public final long glXDestroyGLXPbufferSGIX;
/*     */   public final long glXQueryGLXPbufferSGIX;
/*     */   public final long glXSelectEventSGIX;
/*     */   public final long glXGetSelectedEventSGIX;
/*     */   public final long glXBindSwapBarrierSGIX;
/*     */   public final long glXQueryMaxSwapBarriersSGIX;
/*     */   public final long glXJoinSwapGroupSGIX;
/*     */   public final boolean GLX11;
/*     */   public final boolean GLX12;
/*     */   public final boolean GLX13;
/*     */   public final boolean GLX14;
/*     */   public final boolean GLX_AMD_gpu_association;
/*     */   public final boolean GLX_ARB_context_flush_control;
/*     */   public final boolean GLX_ARB_create_context;
/*     */   public final boolean GLX_ARB_create_context_no_error;
/*     */   public final boolean GLX_ARB_create_context_profile;
/*     */   public final boolean GLX_ARB_create_context_robustness;
/*     */   public final boolean GLX_ARB_fbconfig_float;
/*     */   public final boolean GLX_ARB_framebuffer_sRGB;
/*     */   public final boolean GLX_ARB_get_proc_address;
/*     */   public final boolean GLX_ARB_multisample;
/*     */   public final boolean GLX_ARB_robustness_application_isolation;
/*     */   public final boolean GLX_ARB_robustness_share_group_isolation;
/*     */   public final boolean GLX_ARB_vertex_buffer_object;
/*     */   public final boolean GLX_EXT_buffer_age;
/*     */   public final boolean GLX_EXT_context_priority;
/*     */   public final boolean GLX_EXT_create_context_es2_profile;
/*     */   public final boolean GLX_EXT_create_context_es_profile;
/*     */   public final boolean GLX_EXT_fbconfig_packed_float;
/*     */   public final boolean GLX_EXT_framebuffer_sRGB;
/*     */   public final boolean GLX_EXT_import_context;
/*     */   public final boolean GLX_EXT_no_config_context;
/*     */   public final boolean GLX_EXT_stereo_tree;
/*     */   public final boolean GLX_EXT_swap_control;
/*     */   public final boolean GLX_EXT_swap_control_tear;
/*     */   public final boolean GLX_EXT_texture_from_pixmap;
/*     */   public final boolean GLX_EXT_visual_info;
/*     */   public final boolean GLX_EXT_visual_rating;
/*     */   public final boolean GLX_INTEL_swap_event;
/*     */   public final boolean GLX_NV_copy_buffer;
/*     */   public final boolean GLX_NV_copy_image;
/*     */   public final boolean GLX_NV_delay_before_swap;
/*     */   public final boolean GLX_NV_float_buffer;
/*     */   public final boolean GLX_NV_multisample_coverage;
/*     */   public final boolean GLX_NV_robustness_video_memory_purge;
/*     */   public final boolean GLX_NV_swap_group;
/*     */   public final boolean GLX_SGI_make_current_read;
/*     */   public final boolean GLX_SGI_swap_control;
/*     */   public final boolean GLX_SGI_video_sync;
/*     */   public final boolean GLX_SGIX_fbconfig;
/*     */   public final boolean GLX_SGIX_pbuffer;
/*     */   public final boolean GLX_SGIX_swap_barrier;
/*     */   public final boolean GLX_SGIX_swap_group;
/*     */   
/*     */   GLXCapabilities(FunctionProvider provider, Set<String> ext) {
/* 203 */     this.glXQueryExtensionsString = provider.getFunctionAddress("glXQueryExtensionsString");
/* 204 */     this.glXGetClientString = provider.getFunctionAddress("glXGetClientString");
/* 205 */     this.glXQueryServerString = provider.getFunctionAddress("glXQueryServerString");
/* 206 */     this.glXGetCurrentDisplay = provider.getFunctionAddress("glXGetCurrentDisplay");
/* 207 */     this.glXGetFBConfigs = provider.getFunctionAddress("glXGetFBConfigs");
/* 208 */     this.glXChooseFBConfig = provider.getFunctionAddress("glXChooseFBConfig");
/* 209 */     this.glXGetFBConfigAttrib = provider.getFunctionAddress("glXGetFBConfigAttrib");
/* 210 */     this.glXGetVisualFromFBConfig = provider.getFunctionAddress("glXGetVisualFromFBConfig");
/* 211 */     this.glXCreateWindow = provider.getFunctionAddress("glXCreateWindow");
/* 212 */     this.glXCreatePixmap = provider.getFunctionAddress("glXCreatePixmap");
/* 213 */     this.glXDestroyPixmap = provider.getFunctionAddress("glXDestroyPixmap");
/* 214 */     this.glXCreatePbuffer = provider.getFunctionAddress("glXCreatePbuffer");
/* 215 */     this.glXDestroyPbuffer = provider.getFunctionAddress("glXDestroyPbuffer");
/* 216 */     this.glXQueryDrawable = provider.getFunctionAddress("glXQueryDrawable");
/* 217 */     this.glXCreateNewContext = provider.getFunctionAddress("glXCreateNewContext");
/* 218 */     this.glXMakeContextCurrent = provider.getFunctionAddress("glXMakeContextCurrent");
/* 219 */     this.glXGetCurrentReadDrawable = provider.getFunctionAddress("glXGetCurrentReadDrawable");
/* 220 */     this.glXQueryContext = provider.getFunctionAddress("glXQueryContext");
/* 221 */     this.glXSelectEvent = provider.getFunctionAddress("glXSelectEvent");
/* 222 */     this.glXGetSelectedEvent = provider.getFunctionAddress("glXGetSelectedEvent");
/* 223 */     this.glXGetProcAddress = provider.getFunctionAddress("glXGetProcAddress");
/* 224 */     this.glXBlitContextFramebufferAMD = provider.getFunctionAddress("glXBlitContextFramebufferAMD");
/* 225 */     this.glXCreateAssociatedContextAMD = provider.getFunctionAddress("glXCreateAssociatedContextAMD");
/* 226 */     this.glXCreateAssociatedContextAttribsAMD = provider.getFunctionAddress("glXCreateAssociatedContextAttribsAMD");
/* 227 */     this.glXDeleteAssociatedContextAMD = provider.getFunctionAddress("glXDeleteAssociatedContextAMD");
/* 228 */     this.glXGetContextGPUIDAMD = provider.getFunctionAddress("glXGetContextGPUIDAMD");
/* 229 */     this.glXGetCurrentAssociatedContextAMD = provider.getFunctionAddress("glXGetCurrentAssociatedContextAMD");
/* 230 */     this.glXGetGPUIDsAMD = provider.getFunctionAddress("glXGetGPUIDsAMD");
/* 231 */     this.glXGetGPUInfoAMD = provider.getFunctionAddress("glXGetGPUInfoAMD");
/* 232 */     this.glXMakeAssociatedContextCurrentAMD = provider.getFunctionAddress("glXMakeAssociatedContextCurrentAMD");
/* 233 */     this.glXCreateContextAttribsARB = provider.getFunctionAddress("glXCreateContextAttribsARB");
/* 234 */     this.glXGetProcAddressARB = provider.getFunctionAddress("glXGetProcAddressARB");
/* 235 */     this.glXGetCurrentDisplayEXT = provider.getFunctionAddress("glXGetCurrentDisplayEXT");
/* 236 */     this.glXQueryContextInfoEXT = provider.getFunctionAddress("glXQueryContextInfoEXT");
/* 237 */     this.glXGetContextIDEXT = provider.getFunctionAddress("glXGetContextIDEXT");
/* 238 */     this.glXImportContextEXT = provider.getFunctionAddress("glXImportContextEXT");
/* 239 */     this.glXFreeContextEXT = provider.getFunctionAddress("glXFreeContextEXT");
/* 240 */     this.glXSwapIntervalEXT = provider.getFunctionAddress("glXSwapIntervalEXT");
/* 241 */     this.glXBindTexImageEXT = provider.getFunctionAddress("glXBindTexImageEXT");
/* 242 */     this.glXReleaseTexImageEXT = provider.getFunctionAddress("glXReleaseTexImageEXT");
/* 243 */     this.glXCopyBufferSubDataNV = provider.getFunctionAddress("glXCopyBufferSubDataNV");
/* 244 */     this.glXNamedCopyBufferSubDataNV = provider.getFunctionAddress("glXNamedCopyBufferSubDataNV");
/* 245 */     this.glXCopyImageSubDataNV = provider.getFunctionAddress("glXCopyImageSubDataNV");
/* 246 */     this.glXDelayBeforeSwapNV = provider.getFunctionAddress("glXDelayBeforeSwapNV");
/* 247 */     this.glXJoinSwapGroupNV = provider.getFunctionAddress("glXJoinSwapGroupNV");
/* 248 */     this.glXBindSwapBarrierNV = provider.getFunctionAddress("glXBindSwapBarrierNV");
/* 249 */     this.glXQuerySwapGroupNV = provider.getFunctionAddress("glXQuerySwapGroupNV");
/* 250 */     this.glXQueryMaxSwapGroupsNV = provider.getFunctionAddress("glXQueryMaxSwapGroupsNV");
/* 251 */     this.glXQueryFrameCountNV = provider.getFunctionAddress("glXQueryFrameCountNV");
/* 252 */     this.glXResetFrameCountNV = provider.getFunctionAddress("glXResetFrameCountNV");
/* 253 */     this.glXMakeCurrentReadSGI = provider.getFunctionAddress("glXMakeCurrentReadSGI");
/* 254 */     this.glXGetCurrentReadDrawableSGI = provider.getFunctionAddress("glXGetCurrentReadDrawableSGI");
/* 255 */     this.glXSwapIntervalSGI = provider.getFunctionAddress("glXSwapIntervalSGI");
/* 256 */     this.glXGetVideoSyncSGI = provider.getFunctionAddress("glXGetVideoSyncSGI");
/* 257 */     this.glXWaitVideoSyncSGI = provider.getFunctionAddress("glXWaitVideoSyncSGI");
/* 258 */     this.glXGetFBConfigAttribSGIX = provider.getFunctionAddress("glXGetFBConfigAttribSGIX");
/* 259 */     this.glXChooseFBConfigSGIX = provider.getFunctionAddress("glXChooseFBConfigSGIX");
/* 260 */     this.glXCreateGLXPixmapWithConfigSGIX = provider.getFunctionAddress("glXCreateGLXPixmapWithConfigSGIX");
/* 261 */     this.glXCreateContextWithConfigSGIX = provider.getFunctionAddress("glXCreateContextWithConfigSGIX");
/* 262 */     this.glXGetVisualFromFBConfigSGIX = provider.getFunctionAddress("glXGetVisualFromFBConfigSGIX");
/* 263 */     this.glXGetFBConfigFromVisualSGIX = provider.getFunctionAddress("glXGetFBConfigFromVisualSGIX");
/* 264 */     this.glXCreateGLXPbufferSGIX = provider.getFunctionAddress("glXCreateGLXPbufferSGIX");
/* 265 */     this.glXDestroyGLXPbufferSGIX = provider.getFunctionAddress("glXDestroyGLXPbufferSGIX");
/* 266 */     this.glXQueryGLXPbufferSGIX = provider.getFunctionAddress("glXQueryGLXPbufferSGIX");
/* 267 */     this.glXSelectEventSGIX = provider.getFunctionAddress("glXSelectEventSGIX");
/* 268 */     this.glXGetSelectedEventSGIX = provider.getFunctionAddress("glXGetSelectedEventSGIX");
/* 269 */     this.glXBindSwapBarrierSGIX = provider.getFunctionAddress("glXBindSwapBarrierSGIX");
/* 270 */     this.glXQueryMaxSwapBarriersSGIX = provider.getFunctionAddress("glXQueryMaxSwapBarriersSGIX");
/* 271 */     this.glXJoinSwapGroupSGIX = provider.getFunctionAddress("glXJoinSwapGroupSGIX");
/*     */     
/* 273 */     this.GLX11 = (ext.contains("GLX11") && checkExtension("GLX11", GLX11.isAvailable(this)));
/* 274 */     this.GLX12 = (ext.contains("GLX12") && checkExtension("GLX12", GLX12.isAvailable(this)));
/* 275 */     this.GLX13 = (ext.contains("GLX13") && checkExtension("GLX13", GLX13.isAvailable(this)));
/* 276 */     this.GLX14 = (ext.contains("GLX14") && checkExtension("GLX14", GLX14.isAvailable(this)));
/* 277 */     this.GLX_AMD_gpu_association = (ext.contains("GLX_AMD_gpu_association") && checkExtension("GLX_AMD_gpu_association", GLXAMDGPUAssociation.isAvailable(this)));
/* 278 */     this.GLX_ARB_context_flush_control = ext.contains("GLX_ARB_context_flush_control");
/* 279 */     this.GLX_ARB_create_context = (ext.contains("GLX_ARB_create_context") && checkExtension("GLX_ARB_create_context", GLXARBCreateContext.isAvailable(this)));
/* 280 */     this.GLX_ARB_create_context_no_error = ext.contains("GLX_ARB_create_context_no_error");
/* 281 */     this.GLX_ARB_create_context_profile = ext.contains("GLX_ARB_create_context_profile");
/* 282 */     this.GLX_ARB_create_context_robustness = ext.contains("GLX_ARB_create_context_robustness");
/* 283 */     this.GLX_ARB_fbconfig_float = ext.contains("GLX_ARB_fbconfig_float");
/* 284 */     this.GLX_ARB_framebuffer_sRGB = ext.contains("GLX_ARB_framebuffer_sRGB");
/* 285 */     this.GLX_ARB_get_proc_address = (ext.contains("GLX_ARB_get_proc_address") && checkExtension("GLX_ARB_get_proc_address", GLXARBGetProcAddress.isAvailable(this)));
/* 286 */     this.GLX_ARB_multisample = ext.contains("GLX_ARB_multisample");
/* 287 */     this.GLX_ARB_robustness_application_isolation = ext.contains("GLX_ARB_robustness_application_isolation");
/* 288 */     this.GLX_ARB_robustness_share_group_isolation = ext.contains("GLX_ARB_robustness_share_group_isolation");
/* 289 */     this.GLX_ARB_vertex_buffer_object = ext.contains("GLX_ARB_vertex_buffer_object");
/* 290 */     this.GLX_EXT_buffer_age = ext.contains("GLX_EXT_buffer_age");
/* 291 */     this.GLX_EXT_context_priority = ext.contains("GLX_EXT_context_priority");
/* 292 */     this.GLX_EXT_create_context_es2_profile = ext.contains("GLX_EXT_create_context_es2_profile");
/* 293 */     this.GLX_EXT_create_context_es_profile = ext.contains("GLX_EXT_create_context_es_profile");
/* 294 */     this.GLX_EXT_fbconfig_packed_float = ext.contains("GLX_EXT_fbconfig_packed_float");
/* 295 */     this.GLX_EXT_framebuffer_sRGB = ext.contains("GLX_EXT_framebuffer_sRGB");
/* 296 */     this.GLX_EXT_import_context = (ext.contains("GLX_EXT_import_context") && checkExtension("GLX_EXT_import_context", GLXEXTImportContext.isAvailable(this)));
/* 297 */     this.GLX_EXT_no_config_context = ext.contains("GLX_EXT_no_config_context");
/* 298 */     this.GLX_EXT_stereo_tree = ext.contains("GLX_EXT_stereo_tree");
/* 299 */     this.GLX_EXT_swap_control = (ext.contains("GLX_EXT_swap_control") && checkExtension("GLX_EXT_swap_control", GLXEXTSwapControl.isAvailable(this)));
/* 300 */     this.GLX_EXT_swap_control_tear = ext.contains("GLX_EXT_swap_control_tear");
/* 301 */     this.GLX_EXT_texture_from_pixmap = (ext.contains("GLX_EXT_texture_from_pixmap") && checkExtension("GLX_EXT_texture_from_pixmap", GLXEXTTextureFromPixmap.isAvailable(this)));
/* 302 */     this.GLX_EXT_visual_info = ext.contains("GLX_EXT_visual_info");
/* 303 */     this.GLX_EXT_visual_rating = ext.contains("GLX_EXT_visual_rating");
/* 304 */     this.GLX_INTEL_swap_event = ext.contains("GLX_INTEL_swap_event");
/* 305 */     this.GLX_NV_copy_buffer = (ext.contains("GLX_NV_copy_buffer") && checkExtension("GLX_NV_copy_buffer", GLXNVCopyBuffer.isAvailable(this)));
/* 306 */     this.GLX_NV_copy_image = (ext.contains("GLX_NV_copy_image") && checkExtension("GLX_NV_copy_image", GLXNVCopyImage.isAvailable(this)));
/* 307 */     this.GLX_NV_delay_before_swap = (ext.contains("GLX_NV_delay_before_swap") && checkExtension("GLX_NV_delay_before_swap", GLXNVDelayBeforeSwap.isAvailable(this)));
/* 308 */     this.GLX_NV_float_buffer = ext.contains("GLX_NV_float_buffer");
/* 309 */     this.GLX_NV_multisample_coverage = ext.contains("GLX_NV_multisample_coverage");
/* 310 */     this.GLX_NV_robustness_video_memory_purge = ext.contains("GLX_NV_robustness_video_memory_purge");
/* 311 */     this.GLX_NV_swap_group = (ext.contains("GLX_NV_swap_group") && checkExtension("GLX_NV_swap_group", GLXNVSwapGroup.isAvailable(this)));
/* 312 */     this.GLX_SGI_make_current_read = (ext.contains("GLX_SGI_make_current_read") && checkExtension("GLX_SGI_make_current_read", GLXSGIMakeCurrentRead.isAvailable(this)));
/* 313 */     this.GLX_SGI_swap_control = (ext.contains("GLX_SGI_swap_control") && checkExtension("GLX_SGI_swap_control", GLXSGISwapControl.isAvailable(this)));
/* 314 */     this.GLX_SGI_video_sync = (ext.contains("GLX_SGI_video_sync") && checkExtension("GLX_SGI_video_sync", GLXSGIVideoSync.isAvailable(this)));
/* 315 */     this.GLX_SGIX_fbconfig = (ext.contains("GLX_SGIX_fbconfig") && checkExtension("GLX_SGIX_fbconfig", GLXSGIXFBConfig.isAvailable(this)));
/* 316 */     this.GLX_SGIX_pbuffer = (ext.contains("GLX_SGIX_pbuffer") && checkExtension("GLX_SGIX_pbuffer", GLXSGIXPbuffer.isAvailable(this)));
/* 317 */     this.GLX_SGIX_swap_barrier = (ext.contains("GLX_SGIX_swap_barrier") && checkExtension("GLX_SGIX_swap_barrier", GLXSGIXSwapBarrier.isAvailable(this)));
/* 318 */     this.GLX_SGIX_swap_group = (ext.contains("GLX_SGIX_swap_group") && checkExtension("GLX_SGIX_swap_group", GLXSGIXSwapGroup.isAvailable(this)));
/*     */   }
/*     */   
/*     */   private static boolean checkExtension(String extension, boolean supported) {
/* 322 */     if (supported) {
/* 323 */       return true;
/*     */     }
/*     */     
/* 326 */     APIUtil.apiLog("[GLX] " + extension + " was reported as available but an entry point is missing.");
/* 327 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXCapabilities.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */