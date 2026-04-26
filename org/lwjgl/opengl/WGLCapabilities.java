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
/*     */ 
/*     */ public final class WGLCapabilities
/*     */ {
/*     */   public final long wglGetGPUIDsAMD;
/*     */   public final long wglGetGPUInfoAMD;
/*     */   public final long wglGetContextGPUIDAMD;
/*     */   public final long wglCreateAssociatedContextAMD;
/*     */   public final long wglCreateAssociatedContextAttribsAMD;
/*     */   public final long wglDeleteAssociatedContextAMD;
/*     */   public final long wglMakeAssociatedContextCurrentAMD;
/*     */   public final long wglGetCurrentAssociatedContextAMD;
/*     */   public final long wglBlitContextFramebufferAMD;
/*     */   public final long wglCreateBufferRegionARB;
/*     */   public final long wglDeleteBufferRegionARB;
/*     */   public final long wglSaveBufferRegionARB;
/*     */   public final long wglRestoreBufferRegionARB;
/*     */   public final long wglCreateContextAttribsARB;
/*     */   public final long wglGetExtensionsStringARB;
/*     */   public final long wglMakeContextCurrentARB;
/*     */   public final long wglGetCurrentReadDCARB;
/*     */   public final long wglCreatePbufferARB;
/*     */   public final long wglGetPbufferDCARB;
/*     */   public final long wglReleasePbufferDCARB;
/*     */   public final long wglDestroyPbufferARB;
/*     */   public final long wglQueryPbufferARB;
/*     */   public final long wglGetPixelFormatAttribivARB;
/*     */   public final long wglGetPixelFormatAttribfvARB;
/*     */   public final long wglChoosePixelFormatARB;
/*     */   public final long wglBindTexImageARB;
/*     */   public final long wglReleaseTexImageARB;
/*     */   public final long wglSetPbufferAttribARB;
/*     */   public final long wglGetExtensionsStringEXT;
/*     */   public final long wglSwapIntervalEXT;
/*     */   public final long wglGetSwapIntervalEXT;
/*     */   public final long wglCopyImageSubDataNV;
/*     */   public final long wglDelayBeforeSwapNV;
/*     */   public final long wglDXSetResourceShareHandleNV;
/*     */   public final long wglDXOpenDeviceNV;
/*     */   public final long wglDXCloseDeviceNV;
/*     */   public final long wglDXRegisterObjectNV;
/*     */   public final long wglDXUnregisterObjectNV;
/*     */   public final long wglDXObjectAccessNV;
/*     */   public final long wglDXLockObjectsNV;
/*     */   public final long wglDXUnlockObjectsNV;
/*     */   public final long wglEnumGpusNV;
/*     */   public final long wglEnumGpuDevicesNV;
/*     */   public final long wglCreateAffinityDCNV;
/*     */   public final long wglEnumGpusFromAffinityDCNV;
/*     */   public final long wglDeleteDCNV;
/*     */   public final long wglJoinSwapGroupNV;
/*     */   public final long wglBindSwapBarrierNV;
/*     */   public final long wglQuerySwapGroupNV;
/*     */   public final long wglQueryMaxSwapGroupsNV;
/*     */   public final long wglQueryFrameCountNV;
/*     */   public final long wglResetFrameCountNV;
/*     */   public final long wglAllocateMemoryNV;
/*     */   public final long wglFreeMemoryNV;
/*     */   public final boolean WGL_AMD_gpu_association;
/*     */   public final boolean WGL_ARB_buffer_region;
/*     */   public final boolean WGL_ARB_context_flush_control;
/*     */   public final boolean WGL_ARB_create_context;
/*     */   public final boolean WGL_ARB_create_context_no_error;
/*     */   public final boolean WGL_ARB_create_context_profile;
/*     */   public final boolean WGL_ARB_create_context_robustness;
/*     */   public final boolean WGL_ARB_extensions_string;
/*     */   public final boolean WGL_ARB_framebuffer_sRGB;
/*     */   public final boolean WGL_ARB_make_current_read;
/*     */   public final boolean WGL_ARB_multisample;
/*     */   public final boolean WGL_ARB_pbuffer;
/*     */   public final boolean WGL_ARB_pixel_format;
/*     */   public final boolean WGL_ARB_pixel_format_float;
/*     */   public final boolean WGL_ARB_render_texture;
/*     */   public final boolean WGL_ARB_robustness_application_isolation;
/*     */   public final boolean WGL_ARB_robustness_share_group_isolation;
/*     */   public final boolean WGL_ATI_pixel_format_float;
/*     */   public final boolean WGL_ATI_render_texture_rectangle;
/*     */   public final boolean WGL_EXT_colorspace;
/*     */   public final boolean WGL_EXT_create_context_es2_profile;
/*     */   public final boolean WGL_EXT_create_context_es_profile;
/*     */   public final boolean WGL_EXT_depth_float;
/*     */   public final boolean WGL_EXT_extensions_string;
/*     */   public final boolean WGL_EXT_framebuffer_sRGB;
/*     */   public final boolean WGL_EXT_pixel_format_packed_float;
/*     */   public final boolean WGL_EXT_swap_control;
/*     */   public final boolean WGL_EXT_swap_control_tear;
/*     */   public final boolean WGL_NV_copy_image;
/*     */   public final boolean WGL_NV_delay_before_swap;
/*     */   public final boolean WGL_NV_DX_interop;
/*     */   public final boolean WGL_NV_DX_interop2;
/*     */   public final boolean WGL_NV_float_buffer;
/*     */   public final boolean WGL_NV_gpu_affinity;
/*     */   public final boolean WGL_NV_multigpu_context;
/*     */   public final boolean WGL_NV_multisample_coverage;
/*     */   public final boolean WGL_NV_render_depth_texture;
/*     */   public final boolean WGL_NV_render_texture_rectangle;
/*     */   public final boolean WGL_NV_swap_group;
/*     */   public final boolean WGL_NV_vertex_array_range;
/*     */   
/*     */   WGLCapabilities(FunctionProvider provider, Set<String> ext) {
/* 183 */     this.wglGetGPUIDsAMD = provider.getFunctionAddress("wglGetGPUIDsAMD");
/* 184 */     this.wglGetGPUInfoAMD = provider.getFunctionAddress("wglGetGPUInfoAMD");
/* 185 */     this.wglGetContextGPUIDAMD = provider.getFunctionAddress("wglGetContextGPUIDAMD");
/* 186 */     this.wglCreateAssociatedContextAMD = provider.getFunctionAddress("wglCreateAssociatedContextAMD");
/* 187 */     this.wglCreateAssociatedContextAttribsAMD = provider.getFunctionAddress("wglCreateAssociatedContextAttribsAMD");
/* 188 */     this.wglDeleteAssociatedContextAMD = provider.getFunctionAddress("wglDeleteAssociatedContextAMD");
/* 189 */     this.wglMakeAssociatedContextCurrentAMD = provider.getFunctionAddress("wglMakeAssociatedContextCurrentAMD");
/* 190 */     this.wglGetCurrentAssociatedContextAMD = provider.getFunctionAddress("wglGetCurrentAssociatedContextAMD");
/* 191 */     this.wglBlitContextFramebufferAMD = provider.getFunctionAddress("wglBlitContextFramebufferAMD");
/* 192 */     this.wglCreateBufferRegionARB = provider.getFunctionAddress("wglCreateBufferRegionARB");
/* 193 */     this.wglDeleteBufferRegionARB = provider.getFunctionAddress("wglDeleteBufferRegionARB");
/* 194 */     this.wglSaveBufferRegionARB = provider.getFunctionAddress("wglSaveBufferRegionARB");
/* 195 */     this.wglRestoreBufferRegionARB = provider.getFunctionAddress("wglRestoreBufferRegionARB");
/* 196 */     this.wglCreateContextAttribsARB = provider.getFunctionAddress("wglCreateContextAttribsARB");
/* 197 */     this.wglGetExtensionsStringARB = provider.getFunctionAddress("wglGetExtensionsStringARB");
/* 198 */     this.wglMakeContextCurrentARB = provider.getFunctionAddress("wglMakeContextCurrentARB");
/* 199 */     this.wglGetCurrentReadDCARB = provider.getFunctionAddress("wglGetCurrentReadDCARB");
/* 200 */     this.wglCreatePbufferARB = provider.getFunctionAddress("wglCreatePbufferARB");
/* 201 */     this.wglGetPbufferDCARB = provider.getFunctionAddress("wglGetPbufferDCARB");
/* 202 */     this.wglReleasePbufferDCARB = provider.getFunctionAddress("wglReleasePbufferDCARB");
/* 203 */     this.wglDestroyPbufferARB = provider.getFunctionAddress("wglDestroyPbufferARB");
/* 204 */     this.wglQueryPbufferARB = provider.getFunctionAddress("wglQueryPbufferARB");
/* 205 */     this.wglGetPixelFormatAttribivARB = provider.getFunctionAddress("wglGetPixelFormatAttribivARB");
/* 206 */     this.wglGetPixelFormatAttribfvARB = provider.getFunctionAddress("wglGetPixelFormatAttribfvARB");
/* 207 */     this.wglChoosePixelFormatARB = provider.getFunctionAddress("wglChoosePixelFormatARB");
/* 208 */     this.wglBindTexImageARB = provider.getFunctionAddress("wglBindTexImageARB");
/* 209 */     this.wglReleaseTexImageARB = provider.getFunctionAddress("wglReleaseTexImageARB");
/* 210 */     this.wglSetPbufferAttribARB = provider.getFunctionAddress("wglSetPbufferAttribARB");
/* 211 */     this.wglGetExtensionsStringEXT = provider.getFunctionAddress("wglGetExtensionsStringEXT");
/* 212 */     this.wglSwapIntervalEXT = provider.getFunctionAddress("wglSwapIntervalEXT");
/* 213 */     this.wglGetSwapIntervalEXT = provider.getFunctionAddress("wglGetSwapIntervalEXT");
/* 214 */     this.wglCopyImageSubDataNV = provider.getFunctionAddress("wglCopyImageSubDataNV");
/* 215 */     this.wglDelayBeforeSwapNV = provider.getFunctionAddress("wglDelayBeforeSwapNV");
/* 216 */     this.wglDXSetResourceShareHandleNV = provider.getFunctionAddress("wglDXSetResourceShareHandleNV");
/* 217 */     this.wglDXOpenDeviceNV = provider.getFunctionAddress("wglDXOpenDeviceNV");
/* 218 */     this.wglDXCloseDeviceNV = provider.getFunctionAddress("wglDXCloseDeviceNV");
/* 219 */     this.wglDXRegisterObjectNV = provider.getFunctionAddress("wglDXRegisterObjectNV");
/* 220 */     this.wglDXUnregisterObjectNV = provider.getFunctionAddress("wglDXUnregisterObjectNV");
/* 221 */     this.wglDXObjectAccessNV = provider.getFunctionAddress("wglDXObjectAccessNV");
/* 222 */     this.wglDXLockObjectsNV = provider.getFunctionAddress("wglDXLockObjectsNV");
/* 223 */     this.wglDXUnlockObjectsNV = provider.getFunctionAddress("wglDXUnlockObjectsNV");
/* 224 */     this.wglEnumGpusNV = provider.getFunctionAddress("wglEnumGpusNV");
/* 225 */     this.wglEnumGpuDevicesNV = provider.getFunctionAddress("wglEnumGpuDevicesNV");
/* 226 */     this.wglCreateAffinityDCNV = provider.getFunctionAddress("wglCreateAffinityDCNV");
/* 227 */     this.wglEnumGpusFromAffinityDCNV = provider.getFunctionAddress("wglEnumGpusFromAffinityDCNV");
/* 228 */     this.wglDeleteDCNV = provider.getFunctionAddress("wglDeleteDCNV");
/* 229 */     this.wglJoinSwapGroupNV = provider.getFunctionAddress("wglJoinSwapGroupNV");
/* 230 */     this.wglBindSwapBarrierNV = provider.getFunctionAddress("wglBindSwapBarrierNV");
/* 231 */     this.wglQuerySwapGroupNV = provider.getFunctionAddress("wglQuerySwapGroupNV");
/* 232 */     this.wglQueryMaxSwapGroupsNV = provider.getFunctionAddress("wglQueryMaxSwapGroupsNV");
/* 233 */     this.wglQueryFrameCountNV = provider.getFunctionAddress("wglQueryFrameCountNV");
/* 234 */     this.wglResetFrameCountNV = provider.getFunctionAddress("wglResetFrameCountNV");
/* 235 */     this.wglAllocateMemoryNV = provider.getFunctionAddress("wglAllocateMemoryNV");
/* 236 */     this.wglFreeMemoryNV = provider.getFunctionAddress("wglFreeMemoryNV");
/*     */     
/* 238 */     this.WGL_AMD_gpu_association = (ext.contains("WGL_AMD_gpu_association") && checkExtension("WGL_AMD_gpu_association", WGLAMDGPUAssociation.isAvailable(this)));
/* 239 */     this.WGL_ARB_buffer_region = (ext.contains("WGL_ARB_buffer_region") && checkExtension("WGL_ARB_buffer_region", WGLARBBufferRegion.isAvailable(this)));
/* 240 */     this.WGL_ARB_context_flush_control = ext.contains("WGL_ARB_context_flush_control");
/* 241 */     this.WGL_ARB_create_context = (ext.contains("WGL_ARB_create_context") && checkExtension("WGL_ARB_create_context", WGLARBCreateContext.isAvailable(this)));
/* 242 */     this.WGL_ARB_create_context_no_error = ext.contains("WGL_ARB_create_context_no_error");
/* 243 */     this.WGL_ARB_create_context_profile = ext.contains("WGL_ARB_create_context_profile");
/* 244 */     this.WGL_ARB_create_context_robustness = ext.contains("WGL_ARB_create_context_robustness");
/* 245 */     this.WGL_ARB_extensions_string = (ext.contains("WGL_ARB_extensions_string") && checkExtension("WGL_ARB_extensions_string", WGLARBExtensionsString.isAvailable(this)));
/* 246 */     this.WGL_ARB_framebuffer_sRGB = ext.contains("WGL_ARB_framebuffer_sRGB");
/* 247 */     this.WGL_ARB_make_current_read = (ext.contains("WGL_ARB_make_current_read") && checkExtension("WGL_ARB_make_current_read", WGLARBMakeCurrentRead.isAvailable(this)));
/* 248 */     this.WGL_ARB_multisample = ext.contains("WGL_ARB_multisample");
/* 249 */     this.WGL_ARB_pbuffer = (ext.contains("WGL_ARB_pbuffer") && checkExtension("WGL_ARB_pbuffer", WGLARBPbuffer.isAvailable(this)));
/* 250 */     this.WGL_ARB_pixel_format = (ext.contains("WGL_ARB_pixel_format") && checkExtension("WGL_ARB_pixel_format", WGLARBPixelFormat.isAvailable(this)));
/* 251 */     this.WGL_ARB_pixel_format_float = ext.contains("WGL_ARB_pixel_format_float");
/* 252 */     this.WGL_ARB_render_texture = (ext.contains("WGL_ARB_render_texture") && checkExtension("WGL_ARB_render_texture", WGLARBRenderTexture.isAvailable(this)));
/* 253 */     this.WGL_ARB_robustness_application_isolation = ext.contains("WGL_ARB_robustness_application_isolation");
/* 254 */     this.WGL_ARB_robustness_share_group_isolation = ext.contains("WGL_ARB_robustness_share_group_isolation");
/* 255 */     this.WGL_ATI_pixel_format_float = ext.contains("WGL_ATI_pixel_format_float");
/* 256 */     this.WGL_ATI_render_texture_rectangle = ext.contains("WGL_ATI_render_texture_rectangle");
/* 257 */     this.WGL_EXT_colorspace = ext.contains("WGL_EXT_colorspace");
/* 258 */     this.WGL_EXT_create_context_es2_profile = ext.contains("WGL_EXT_create_context_es2_profile");
/* 259 */     this.WGL_EXT_create_context_es_profile = ext.contains("WGL_EXT_create_context_es_profile");
/* 260 */     this.WGL_EXT_depth_float = ext.contains("WGL_EXT_depth_float");
/* 261 */     this.WGL_EXT_extensions_string = (ext.contains("WGL_EXT_extensions_string") && checkExtension("WGL_EXT_extensions_string", WGLEXTExtensionsString.isAvailable(this)));
/* 262 */     this.WGL_EXT_framebuffer_sRGB = ext.contains("WGL_EXT_framebuffer_sRGB");
/* 263 */     this.WGL_EXT_pixel_format_packed_float = ext.contains("WGL_EXT_pixel_format_packed_float");
/* 264 */     this.WGL_EXT_swap_control = (ext.contains("WGL_EXT_swap_control") && checkExtension("WGL_EXT_swap_control", WGLEXTSwapControl.isAvailable(this)));
/* 265 */     this.WGL_EXT_swap_control_tear = ext.contains("WGL_EXT_swap_control_tear");
/* 266 */     this.WGL_NV_copy_image = (ext.contains("WGL_NV_copy_image") && checkExtension("WGL_NV_copy_image", WGLNVCopyImage.isAvailable(this)));
/* 267 */     this.WGL_NV_delay_before_swap = (ext.contains("WGL_NV_delay_before_swap") && checkExtension("WGL_NV_delay_before_swap", WGLNVDelayBeforeSwap.isAvailable(this)));
/* 268 */     this.WGL_NV_DX_interop = (ext.contains("WGL_NV_DX_interop") && checkExtension("WGL_NV_DX_interop", WGLNVDXInterop.isAvailable(this)));
/* 269 */     this.WGL_NV_DX_interop2 = ext.contains("WGL_NV_DX_interop2");
/* 270 */     this.WGL_NV_float_buffer = ext.contains("WGL_NV_float_buffer");
/* 271 */     this.WGL_NV_gpu_affinity = (ext.contains("WGL_NV_gpu_affinity") && checkExtension("WGL_NV_gpu_affinity", WGLNVGPUAffinity.isAvailable(this)));
/* 272 */     this.WGL_NV_multigpu_context = ext.contains("WGL_NV_multigpu_context");
/* 273 */     this.WGL_NV_multisample_coverage = ext.contains("WGL_NV_multisample_coverage");
/* 274 */     this.WGL_NV_render_depth_texture = ext.contains("WGL_NV_render_depth_texture");
/* 275 */     this.WGL_NV_render_texture_rectangle = ext.contains("WGL_NV_render_texture_rectangle");
/* 276 */     this.WGL_NV_swap_group = (ext.contains("WGL_NV_swap_group") && checkExtension("WGL_NV_swap_group", WGLNVSwapGroup.isAvailable(this)));
/* 277 */     this.WGL_NV_vertex_array_range = (ext.contains("WGL_NV_vertex_array_range") && checkExtension("WGL_NV_vertex_array_range", WGLNVVertexArrayRange.isAvailable(this)));
/*     */   }
/*     */   
/*     */   private static boolean checkExtension(String extension, boolean supported) {
/* 281 */     if (supported) {
/* 282 */       return true;
/*     */     }
/*     */     
/* 285 */     APIUtil.apiLog("[WGL] " + extension + " was reported as available but an entry point is missing.");
/* 286 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\WGLCapabilities.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */