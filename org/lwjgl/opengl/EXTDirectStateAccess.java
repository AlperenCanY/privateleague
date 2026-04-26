/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import java.util.Set;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.APIUtil;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.CustomBuffer;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ import org.lwjgl.system.MemoryUtil;
/*      */ import org.lwjgl.system.NativeType;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class EXTDirectStateAccess
/*      */ {
/*      */   public static final int GL_PROGRAM_MATRIX_EXT = 36397;
/*      */   public static final int GL_TRANSPOSE_PROGRAM_MATRIX_EXT = 36398;
/*      */   public static final int GL_PROGRAM_MATRIX_STACK_DEPTH_EXT = 36399;
/*      */   
/*      */   static {
/*  178 */     GL.initialize();
/*      */   }
/*      */   protected EXTDirectStateAccess() {
/*  181 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  185 */     return Checks.checkFunctions(new long[] { caps.glClientAttribDefaultEXT, caps.glPushClientAttribDefaultEXT, caps.glMatrixLoadfEXT, caps.glMatrixLoaddEXT, caps.glMatrixMultfEXT, caps.glMatrixMultdEXT, caps.glMatrixLoadIdentityEXT, caps.glMatrixRotatefEXT, caps.glMatrixRotatedEXT, caps.glMatrixScalefEXT, caps.glMatrixScaledEXT, caps.glMatrixTranslatefEXT, caps.glMatrixTranslatedEXT, caps.glMatrixOrthoEXT, caps.glMatrixFrustumEXT, caps.glMatrixPushEXT, caps.glMatrixPopEXT, caps.glTextureParameteriEXT, caps.glTextureParameterivEXT, caps.glTextureParameterfEXT, caps.glTextureParameterfvEXT, caps.glTextureImage1DEXT, caps.glTextureImage2DEXT, caps.glTextureSubImage1DEXT, caps.glTextureSubImage2DEXT, caps.glCopyTextureImage1DEXT, caps.glCopyTextureImage2DEXT, caps.glCopyTextureSubImage1DEXT, caps.glCopyTextureSubImage2DEXT, caps.glGetTextureImageEXT, caps.glGetTextureParameterfvEXT, caps.glGetTextureParameterivEXT, caps.glGetTextureLevelParameterfvEXT, caps.glGetTextureLevelParameterivEXT, 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  193 */           ext.contains("OpenGL12") ? caps.glTextureImage3DEXT : -1L, 
/*  194 */           ext.contains("OpenGL12") ? caps.glTextureSubImage3DEXT : -1L, ext.contains("OpenGL12") ? caps.glCopyTextureSubImage3DEXT : -1L, 
/*  195 */           ext.contains("OpenGL13") ? caps.glBindMultiTextureEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexCoordPointerEXT : -1L, 
/*  196 */           ext.contains("OpenGL13") ? caps.glMultiTexEnvfEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexEnvfvEXT : -1L, 
/*  197 */           ext.contains("OpenGL13") ? caps.glMultiTexEnviEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexEnvivEXT : -1L, 
/*  198 */           ext.contains("OpenGL13") ? caps.glMultiTexGendEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexGendvEXT : -1L, 
/*  199 */           ext.contains("OpenGL13") ? caps.glMultiTexGenfEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexGenfvEXT : -1L, 
/*  200 */           ext.contains("OpenGL13") ? caps.glMultiTexGeniEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexGenivEXT : -1L, 
/*  201 */           ext.contains("OpenGL13") ? caps.glGetMultiTexEnvfvEXT : -1L, ext.contains("OpenGL13") ? caps.glGetMultiTexEnvivEXT : -1L, 
/*  202 */           ext.contains("OpenGL13") ? caps.glGetMultiTexGendvEXT : -1L, ext.contains("OpenGL13") ? caps.glGetMultiTexGenfvEXT : -1L, 
/*  203 */           ext.contains("OpenGL13") ? caps.glGetMultiTexGenivEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexParameteriEXT : -1L, 
/*  204 */           ext.contains("OpenGL13") ? caps.glMultiTexParameterivEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexParameterfEXT : -1L, 
/*  205 */           ext.contains("OpenGL13") ? caps.glMultiTexParameterfvEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexImage1DEXT : -1L, 
/*  206 */           ext.contains("OpenGL13") ? caps.glMultiTexImage2DEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexSubImage1DEXT : -1L, 
/*  207 */           ext.contains("OpenGL13") ? caps.glMultiTexSubImage2DEXT : -1L, ext.contains("OpenGL13") ? caps.glCopyMultiTexImage1DEXT : -1L, 
/*  208 */           ext.contains("OpenGL13") ? caps.glCopyMultiTexImage2DEXT : -1L, ext.contains("OpenGL13") ? caps.glCopyMultiTexSubImage1DEXT : -1L, 
/*  209 */           ext.contains("OpenGL13") ? caps.glCopyMultiTexSubImage2DEXT : -1L, ext.contains("OpenGL13") ? caps.glGetMultiTexImageEXT : -1L, 
/*  210 */           ext.contains("OpenGL13") ? caps.glGetMultiTexParameterfvEXT : -1L, ext.contains("OpenGL13") ? caps.glGetMultiTexParameterivEXT : -1L, 
/*  211 */           ext.contains("OpenGL13") ? caps.glGetMultiTexLevelParameterfvEXT : -1L, ext.contains("OpenGL13") ? caps.glGetMultiTexLevelParameterivEXT : -1L, 
/*  212 */           ext.contains("OpenGL13") ? caps.glMultiTexImage3DEXT : -1L, ext.contains("OpenGL13") ? caps.glMultiTexSubImage3DEXT : -1L, 
/*  213 */           ext.contains("OpenGL13") ? caps.glCopyMultiTexSubImage3DEXT : -1L, ext.contains("OpenGL13") ? caps.glEnableClientStateIndexedEXT : -1L, 
/*  214 */           ext.contains("OpenGL13") ? caps.glDisableClientStateIndexedEXT : -1L, ext.contains("OpenGL13") ? caps.glGetFloatIndexedvEXT : -1L, 
/*  215 */           ext.contains("OpenGL13") ? caps.glGetDoubleIndexedvEXT : -1L, ext.contains("OpenGL13") ? caps.glGetPointerIndexedvEXT : -1L, 
/*  216 */           ext.contains("OpenGL13") ? caps.glEnableIndexedEXT : -1L, ext.contains("OpenGL13") ? caps.glDisableIndexedEXT : -1L, 
/*  217 */           ext.contains("OpenGL13") ? caps.glIsEnabledIndexedEXT : -1L, ext.contains("OpenGL13") ? caps.glGetIntegerIndexedvEXT : -1L, 
/*  218 */           ext.contains("OpenGL13") ? caps.glGetBooleanIndexedvEXT : -1L, ext.contains("GL_ARB_vertex_program") ? caps.glNamedProgramStringEXT : -1L, 
/*  219 */           ext.contains("GL_ARB_vertex_program") ? caps.glNamedProgramLocalParameter4dEXT : -1L, 
/*  220 */           ext.contains("GL_ARB_vertex_program") ? caps.glNamedProgramLocalParameter4dvEXT : -1L, 
/*  221 */           ext.contains("GL_ARB_vertex_program") ? caps.glNamedProgramLocalParameter4fEXT : -1L, 
/*  222 */           ext.contains("GL_ARB_vertex_program") ? caps.glNamedProgramLocalParameter4fvEXT : -1L, 
/*  223 */           ext.contains("GL_ARB_vertex_program") ? caps.glGetNamedProgramLocalParameterdvEXT : -1L, 
/*  224 */           ext.contains("GL_ARB_vertex_program") ? caps.glGetNamedProgramLocalParameterfvEXT : -1L, 
/*  225 */           ext.contains("GL_ARB_vertex_program") ? caps.glGetNamedProgramivEXT : -1L, 
/*  226 */           ext.contains("GL_ARB_vertex_program") ? caps.glGetNamedProgramStringEXT : -1L, ext.contains("OpenGL13") ? caps.glCompressedTextureImage3DEXT : -1L, 
/*  227 */           ext.contains("OpenGL13") ? caps.glCompressedTextureImage2DEXT : -1L, ext.contains("OpenGL13") ? caps.glCompressedTextureImage1DEXT : -1L, 
/*  228 */           ext.contains("OpenGL13") ? caps.glCompressedTextureSubImage3DEXT : -1L, ext.contains("OpenGL13") ? caps.glCompressedTextureSubImage2DEXT : -1L, 
/*  229 */           ext.contains("OpenGL13") ? caps.glCompressedTextureSubImage1DEXT : -1L, ext.contains("OpenGL13") ? caps.glGetCompressedTextureImageEXT : -1L, 
/*  230 */           ext.contains("OpenGL13") ? caps.glCompressedMultiTexImage3DEXT : -1L, ext.contains("OpenGL13") ? caps.glCompressedMultiTexImage2DEXT : -1L, 
/*  231 */           ext.contains("OpenGL13") ? caps.glCompressedMultiTexImage1DEXT : -1L, ext.contains("OpenGL13") ? caps.glCompressedMultiTexSubImage3DEXT : -1L, 
/*  232 */           ext.contains("OpenGL13") ? caps.glCompressedMultiTexSubImage2DEXT : -1L, ext.contains("OpenGL13") ? caps.glCompressedMultiTexSubImage1DEXT : -1L, 
/*  233 */           ext.contains("OpenGL13") ? caps.glGetCompressedMultiTexImageEXT : -1L, ext.contains("OpenGL13") ? caps.glMatrixLoadTransposefEXT : -1L, 
/*  234 */           ext.contains("OpenGL13") ? caps.glMatrixLoadTransposedEXT : -1L, ext.contains("OpenGL13") ? caps.glMatrixMultTransposefEXT : -1L, 
/*  235 */           ext.contains("OpenGL13") ? caps.glMatrixMultTransposedEXT : -1L, ext.contains("OpenGL15") ? caps.glNamedBufferDataEXT : -1L, 
/*  236 */           ext.contains("OpenGL15") ? caps.glNamedBufferSubDataEXT : -1L, ext.contains("OpenGL15") ? caps.glMapNamedBufferEXT : -1L, 
/*  237 */           ext.contains("OpenGL15") ? caps.glUnmapNamedBufferEXT : -1L, ext.contains("OpenGL15") ? caps.glGetNamedBufferParameterivEXT : -1L, 
/*  238 */           ext.contains("OpenGL15") ? caps.glGetNamedBufferSubDataEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniform1fEXT : -1L, 
/*  239 */           ext.contains("OpenGL20") ? caps.glProgramUniform2fEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniform3fEXT : -1L, 
/*  240 */           ext.contains("OpenGL20") ? caps.glProgramUniform4fEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniform1iEXT : -1L, 
/*  241 */           ext.contains("OpenGL20") ? caps.glProgramUniform2iEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniform3iEXT : -1L, 
/*  242 */           ext.contains("OpenGL20") ? caps.glProgramUniform4iEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniform1fvEXT : -1L, 
/*  243 */           ext.contains("OpenGL20") ? caps.glProgramUniform2fvEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniform3fvEXT : -1L, 
/*  244 */           ext.contains("OpenGL20") ? caps.glProgramUniform4fvEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniform1ivEXT : -1L, 
/*  245 */           ext.contains("OpenGL20") ? caps.glProgramUniform2ivEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniform3ivEXT : -1L, 
/*  246 */           ext.contains("OpenGL20") ? caps.glProgramUniform4ivEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniformMatrix2fvEXT : -1L, 
/*  247 */           ext.contains("OpenGL20") ? caps.glProgramUniformMatrix3fvEXT : -1L, ext.contains("OpenGL20") ? caps.glProgramUniformMatrix4fvEXT : -1L, 
/*  248 */           ext.contains("OpenGL21") ? caps.glProgramUniformMatrix2x3fvEXT : -1L, ext.contains("OpenGL21") ? caps.glProgramUniformMatrix3x2fvEXT : -1L, 
/*  249 */           ext.contains("OpenGL21") ? caps.glProgramUniformMatrix2x4fvEXT : -1L, ext.contains("OpenGL21") ? caps.glProgramUniformMatrix4x2fvEXT : -1L, 
/*  250 */           ext.contains("OpenGL21") ? caps.glProgramUniformMatrix3x4fvEXT : -1L, ext.contains("OpenGL21") ? caps.glProgramUniformMatrix4x3fvEXT : -1L, 
/*  251 */           ext.contains("GL_EXT_texture_buffer_object") ? caps.glTextureBufferEXT : -1L, 
/*  252 */           ext.contains("GL_EXT_texture_buffer_object") ? caps.glMultiTexBufferEXT : -1L, 
/*  253 */           ext.contains("GL_EXT_texture_integer") ? caps.glTextureParameterIivEXT : -1L, 
/*  254 */           ext.contains("GL_EXT_texture_integer") ? caps.glTextureParameterIuivEXT : -1L, 
/*  255 */           ext.contains("GL_EXT_texture_integer") ? caps.glGetTextureParameterIivEXT : -1L, 
/*  256 */           ext.contains("GL_EXT_texture_integer") ? caps.glGetTextureParameterIuivEXT : -1L, 
/*  257 */           ext.contains("GL_EXT_texture_integer") ? caps.glMultiTexParameterIivEXT : -1L, 
/*  258 */           ext.contains("GL_EXT_texture_integer") ? caps.glMultiTexParameterIuivEXT : -1L, 
/*  259 */           ext.contains("GL_EXT_texture_integer") ? caps.glGetMultiTexParameterIivEXT : -1L, 
/*  260 */           ext.contains("GL_EXT_texture_integer") ? caps.glGetMultiTexParameterIuivEXT : -1L, 
/*  261 */           ext.contains("GL_EXT_gpu_shader4") ? caps.glProgramUniform1uiEXT : -1L, ext.contains("GL_EXT_gpu_shader4") ? caps.glProgramUniform2uiEXT : -1L, 
/*  262 */           ext.contains("GL_EXT_gpu_shader4") ? caps.glProgramUniform3uiEXT : -1L, ext.contains("GL_EXT_gpu_shader4") ? caps.glProgramUniform4uiEXT : -1L, 
/*  263 */           ext.contains("GL_EXT_gpu_shader4") ? caps.glProgramUniform1uivEXT : -1L, ext.contains("GL_EXT_gpu_shader4") ? caps.glProgramUniform2uivEXT : -1L, 
/*  264 */           ext.contains("GL_EXT_gpu_shader4") ? caps.glProgramUniform3uivEXT : -1L, ext.contains("GL_EXT_gpu_shader4") ? caps.glProgramUniform4uivEXT : -1L, 
/*  265 */           ext.contains("GL_EXT_gpu_program_parameters") ? caps.glNamedProgramLocalParameters4fvEXT : -1L, 
/*  266 */           ext.contains("GL_NV_gpu_program4") ? caps.glNamedProgramLocalParameterI4iEXT : -1L, 
/*  267 */           ext.contains("GL_NV_gpu_program4") ? caps.glNamedProgramLocalParameterI4ivEXT : -1L, 
/*  268 */           ext.contains("GL_NV_gpu_program4") ? caps.glNamedProgramLocalParametersI4ivEXT : -1L, 
/*  269 */           ext.contains("GL_NV_gpu_program4") ? caps.glNamedProgramLocalParameterI4uiEXT : -1L, 
/*  270 */           ext.contains("GL_NV_gpu_program4") ? caps.glNamedProgramLocalParameterI4uivEXT : -1L, 
/*  271 */           ext.contains("GL_NV_gpu_program4") ? caps.glNamedProgramLocalParametersI4uivEXT : -1L, 
/*  272 */           ext.contains("GL_NV_gpu_program4") ? caps.glGetNamedProgramLocalParameterIivEXT : -1L, 
/*  273 */           ext.contains("GL_NV_gpu_program4") ? caps.glGetNamedProgramLocalParameterIuivEXT : -1L, 
/*  274 */           ext.contains("OpenGL30") ? caps.glNamedRenderbufferStorageEXT : -1L, ext.contains("OpenGL30") ? caps.glGetNamedRenderbufferParameterivEXT : -1L, 
/*  275 */           ext.contains("OpenGL30") ? caps.glNamedRenderbufferStorageMultisampleEXT : -1L, 
/*  276 */           ext.contains("GL_NV_framebuffer_multisample_coverage") ? caps.glNamedRenderbufferStorageMultisampleCoverageEXT : -1L, 
/*  277 */           ext.contains("OpenGL30") ? caps.glCheckNamedFramebufferStatusEXT : -1L, ext.contains("OpenGL30") ? caps.glNamedFramebufferTexture1DEXT : -1L, 
/*  278 */           ext.contains("OpenGL30") ? caps.glNamedFramebufferTexture2DEXT : -1L, ext.contains("OpenGL30") ? caps.glNamedFramebufferTexture3DEXT : -1L, 
/*  279 */           ext.contains("OpenGL30") ? caps.glNamedFramebufferRenderbufferEXT : -1L, 
/*  280 */           ext.contains("OpenGL30") ? caps.glGetNamedFramebufferAttachmentParameterivEXT : -1L, 
/*  281 */           ext.contains("OpenGL30") ? caps.glGenerateTextureMipmapEXT : -1L, ext.contains("OpenGL30") ? caps.glGenerateMultiTexMipmapEXT : -1L, 
/*  282 */           ext.contains("OpenGL30") ? caps.glFramebufferDrawBufferEXT : -1L, ext.contains("OpenGL30") ? caps.glFramebufferDrawBuffersEXT : -1L, 
/*  283 */           ext.contains("OpenGL30") ? caps.glFramebufferReadBufferEXT : -1L, ext.contains("OpenGL30") ? caps.glGetFramebufferParameterivEXT : -1L, 
/*  284 */           ext.contains("OpenGL30") ? caps.glNamedCopyBufferSubDataEXT : -1L, (ext
/*  285 */           .contains("GL_EXT_geometry_shader4") || ext.contains("GL_NV_gpu_program4")) ? caps.glNamedFramebufferTextureEXT : -1L, (ext
/*  286 */           .contains("GL_EXT_geometry_shader4") || ext.contains("GL_NV_gpu_program4")) ? caps.glNamedFramebufferTextureLayerEXT : -1L, (ext
/*  287 */           .contains("GL_EXT_geometry_shader4") || ext.contains("GL_NV_gpu_program4")) ? caps.glNamedFramebufferTextureFaceEXT : -1L, 
/*  288 */           ext.contains("GL_NV_explicit_multisample") ? caps.glTextureRenderbufferEXT : -1L, 
/*  289 */           ext.contains("GL_NV_explicit_multisample") ? caps.glMultiTexRenderbufferEXT : -1L, 
/*  290 */           ext.contains("OpenGL30") ? caps.glVertexArrayVertexOffsetEXT : -1L, ext.contains("OpenGL30") ? caps.glVertexArrayColorOffsetEXT : -1L, 
/*  291 */           ext.contains("OpenGL30") ? caps.glVertexArrayEdgeFlagOffsetEXT : -1L, ext.contains("OpenGL30") ? caps.glVertexArrayIndexOffsetEXT : -1L, 
/*  292 */           ext.contains("OpenGL30") ? caps.glVertexArrayNormalOffsetEXT : -1L, ext.contains("OpenGL30") ? caps.glVertexArrayTexCoordOffsetEXT : -1L, 
/*  293 */           ext.contains("OpenGL30") ? caps.glVertexArrayMultiTexCoordOffsetEXT : -1L, ext.contains("OpenGL30") ? caps.glVertexArrayFogCoordOffsetEXT : -1L, 
/*  294 */           ext.contains("OpenGL30") ? caps.glVertexArraySecondaryColorOffsetEXT : -1L, 
/*  295 */           ext.contains("OpenGL30") ? caps.glVertexArrayVertexAttribOffsetEXT : -1L, ext.contains("OpenGL30") ? caps.glVertexArrayVertexAttribIOffsetEXT : -1L, 
/*  296 */           ext.contains("OpenGL30") ? caps.glEnableVertexArrayEXT : -1L, ext.contains("OpenGL30") ? caps.glDisableVertexArrayEXT : -1L, 
/*  297 */           ext.contains("OpenGL30") ? caps.glEnableVertexArrayAttribEXT : -1L, ext.contains("OpenGL30") ? caps.glDisableVertexArrayAttribEXT : -1L, 
/*  298 */           ext.contains("OpenGL30") ? caps.glGetVertexArrayIntegervEXT : -1L, ext.contains("OpenGL30") ? caps.glGetVertexArrayPointervEXT : -1L, 
/*  299 */           ext.contains("OpenGL30") ? caps.glGetVertexArrayIntegeri_vEXT : -1L, ext.contains("OpenGL30") ? caps.glGetVertexArrayPointeri_vEXT : -1L, 
/*  300 */           ext.contains("OpenGL30") ? caps.glMapNamedBufferRangeEXT : -1L, ext.contains("OpenGL30") ? caps.glFlushMappedNamedBufferRangeEXT : -1L });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixLoadfEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/*  317 */     if (Checks.CHECKS) {
/*  318 */       Checks.check(m, 16);
/*      */     }
/*  320 */     nglMatrixLoadfEXT(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixLoaddEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLdouble const *") DoubleBuffer m) {
/*  328 */     if (Checks.CHECKS) {
/*  329 */       Checks.check(m, 16);
/*      */     }
/*  331 */     nglMatrixLoaddEXT(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixMultfEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/*  339 */     if (Checks.CHECKS) {
/*  340 */       Checks.check(m, 16);
/*      */     }
/*  342 */     nglMatrixMultfEXT(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixMultdEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLdouble const *") DoubleBuffer m) {
/*  350 */     if (Checks.CHECKS) {
/*  351 */       Checks.check(m, 16);
/*      */     }
/*  353 */     nglMatrixMultdEXT(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureParameterivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer param) {
/*  409 */     if (Checks.CHECKS) {
/*  410 */       Checks.check(param, 4);
/*      */     }
/*  412 */     nglTextureParameterivEXT(texture, target, pname, MemoryUtil.memAddress(param));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureParameterfvEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer param) {
/*  424 */     if (Checks.CHECKS) {
/*  425 */       Checks.check(param, 4);
/*      */     }
/*  427 */     nglTextureParameterfvEXT(texture, target, pname, MemoryUtil.memAddress(param));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
/*  435 */     nglTextureImage1DEXT(texture, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") long pixels) {
/*  439 */     nglTextureImage1DEXT(texture, target, level, internalformat, width, border, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
/*  443 */     nglTextureImage1DEXT(texture, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
/*  447 */     nglTextureImage1DEXT(texture, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
/*  451 */     nglTextureImage1DEXT(texture, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") DoubleBuffer pixels) {
/*  455 */     nglTextureImage1DEXT(texture, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
/*  463 */     nglTextureImage2DEXT(texture, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") long pixels) {
/*  467 */     nglTextureImage2DEXT(texture, target, level, internalformat, width, height, border, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
/*  471 */     nglTextureImage2DEXT(texture, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
/*  475 */     nglTextureImage2DEXT(texture, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
/*  479 */     nglTextureImage2DEXT(texture, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") DoubleBuffer pixels) {
/*  483 */     nglTextureImage2DEXT(texture, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/*  491 */     nglTextureSubImage1DEXT(texture, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/*  495 */     nglTextureSubImage1DEXT(texture, target, level, xoffset, width, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/*  499 */     nglTextureSubImage1DEXT(texture, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/*  503 */     nglTextureSubImage1DEXT(texture, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/*  507 */     nglTextureSubImage1DEXT(texture, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") DoubleBuffer pixels) {
/*  511 */     nglTextureSubImage1DEXT(texture, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/*  519 */     nglTextureSubImage2DEXT(texture, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/*  523 */     nglTextureSubImage2DEXT(texture, target, level, xoffset, yoffset, width, height, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/*  527 */     nglTextureSubImage2DEXT(texture, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/*  531 */     nglTextureSubImage2DEXT(texture, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/*  535 */     nglTextureSubImage2DEXT(texture, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") DoubleBuffer pixels) {
/*  539 */     nglTextureSubImage2DEXT(texture, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer pixels) {
/*  563 */     nglGetTextureImageEXT(texture, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") long pixels) {
/*  567 */     nglGetTextureImageEXT(texture, target, level, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer pixels) {
/*  571 */     nglGetTextureImageEXT(texture, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer pixels) {
/*  575 */     nglGetTextureImageEXT(texture, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer pixels) {
/*  579 */     nglGetTextureImageEXT(texture, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") DoubleBuffer pixels) {
/*  583 */     nglGetTextureImageEXT(texture, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetTextureParameterfvEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  591 */     if (Checks.CHECKS) {
/*  592 */       Checks.check(params, 1);
/*      */     }
/*  594 */     nglGetTextureParameterfvEXT(texture, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetTextureParameterfEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  599 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  601 */       FloatBuffer params = stack.callocFloat(1);
/*  602 */       nglGetTextureParameterfvEXT(texture, target, pname, MemoryUtil.memAddress(params));
/*  603 */       return params.get(0);
/*      */     } finally {
/*  605 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetTextureParameterivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  614 */     if (Checks.CHECKS) {
/*  615 */       Checks.check(params, 1);
/*      */     }
/*  617 */     nglGetTextureParameterivEXT(texture, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetTextureParameteriEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  622 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  624 */       IntBuffer params = stack.callocInt(1);
/*  625 */       nglGetTextureParameterivEXT(texture, target, pname, MemoryUtil.memAddress(params));
/*  626 */       return params.get(0);
/*      */     } finally {
/*  628 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetTextureLevelParameterfvEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  637 */     if (Checks.CHECKS) {
/*  638 */       Checks.check(params, 1);
/*      */     }
/*  640 */     nglGetTextureLevelParameterfvEXT(texture, target, level, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetTextureLevelParameterfEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname) {
/*  645 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  647 */       FloatBuffer params = stack.callocFloat(1);
/*  648 */       nglGetTextureLevelParameterfvEXT(texture, target, level, pname, MemoryUtil.memAddress(params));
/*  649 */       return params.get(0);
/*      */     } finally {
/*  651 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetTextureLevelParameterivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  660 */     if (Checks.CHECKS) {
/*  661 */       Checks.check(params, 1);
/*      */     }
/*  663 */     nglGetTextureLevelParameterivEXT(texture, target, level, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetTextureLevelParameteriEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname) {
/*  668 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  670 */       IntBuffer params = stack.callocInt(1);
/*  671 */       nglGetTextureLevelParameterivEXT(texture, target, level, pname, MemoryUtil.memAddress(params));
/*  672 */       return params.get(0);
/*      */     } finally {
/*  674 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
/*  683 */     nglTextureImage3DEXT(texture, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") long pixels) {
/*  687 */     nglTextureImage3DEXT(texture, target, level, internalformat, width, height, depth, border, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
/*  691 */     nglTextureImage3DEXT(texture, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
/*  695 */     nglTextureImage3DEXT(texture, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
/*  699 */     nglTextureImage3DEXT(texture, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") DoubleBuffer pixels) {
/*  703 */     nglTextureImage3DEXT(texture, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/*  711 */     nglTextureSubImage3DEXT(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/*  715 */     nglTextureSubImage3DEXT(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/*  719 */     nglTextureSubImage3DEXT(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/*  723 */     nglTextureSubImage3DEXT(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/*  727 */     nglTextureSubImage3DEXT(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") DoubleBuffer pixels) {
/*  731 */     nglTextureSubImage3DEXT(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoordPointerEXT(@NativeType("GLenum") int texunit, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ByteBuffer pointer) {
/*  747 */     nglMultiTexCoordPointerEXT(texunit, size, type, stride, MemoryUtil.memAddress(pointer));
/*      */   }
/*      */   
/*      */   public static void glMultiTexCoordPointerEXT(@NativeType("GLenum") int texunit, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") long pointer) {
/*  751 */     nglMultiTexCoordPointerEXT(texunit, size, type, stride, pointer);
/*      */   }
/*      */   
/*      */   public static void glMultiTexCoordPointerEXT(@NativeType("GLenum") int texunit, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") ShortBuffer pointer) {
/*  755 */     nglMultiTexCoordPointerEXT(texunit, size, type, stride, MemoryUtil.memAddress(pointer));
/*      */   }
/*      */   
/*      */   public static void glMultiTexCoordPointerEXT(@NativeType("GLenum") int texunit, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") IntBuffer pointer) {
/*  759 */     nglMultiTexCoordPointerEXT(texunit, size, type, stride, MemoryUtil.memAddress(pointer));
/*      */   }
/*      */   
/*      */   public static void glMultiTexCoordPointerEXT(@NativeType("GLenum") int texunit, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") FloatBuffer pointer) {
/*  763 */     nglMultiTexCoordPointerEXT(texunit, size, type, stride, MemoryUtil.memAddress(pointer));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexEnvfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  775 */     if (Checks.CHECKS) {
/*  776 */       Checks.check(params, 4);
/*      */     }
/*  778 */     nglMultiTexEnvfvEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexEnvivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  790 */     if (Checks.CHECKS) {
/*  791 */       Checks.check(params, 4);
/*      */     }
/*  793 */     nglMultiTexEnvivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexGendvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble const *") DoubleBuffer params) {
/*  805 */     if (Checks.CHECKS) {
/*  806 */       Checks.check(params, 4);
/*      */     }
/*  808 */     nglMultiTexGendvEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexGenfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer params) {
/*  820 */     if (Checks.CHECKS) {
/*  821 */       Checks.check(params, 4);
/*      */     }
/*  823 */     nglMultiTexGenfvEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexGenivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/*  835 */     if (Checks.CHECKS) {
/*  836 */       Checks.check(params, 4);
/*      */     }
/*  838 */     nglMultiTexGenivEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexEnvfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  846 */     if (Checks.CHECKS) {
/*  847 */       Checks.check(params, 1);
/*      */     }
/*  849 */     nglGetMultiTexEnvfvEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetMultiTexEnvfEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  854 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  856 */       FloatBuffer params = stack.callocFloat(1);
/*  857 */       nglGetMultiTexEnvfvEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*  858 */       return params.get(0);
/*      */     } finally {
/*  860 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexEnvivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  869 */     if (Checks.CHECKS) {
/*  870 */       Checks.check(params, 1);
/*      */     }
/*  872 */     nglGetMultiTexEnvivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetMultiTexEnviEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  877 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  879 */       IntBuffer params = stack.callocInt(1);
/*  880 */       nglGetMultiTexEnvivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*  881 */       return params.get(0);
/*      */     } finally {
/*  883 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexGendvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble *") DoubleBuffer params) {
/*  892 */     if (Checks.CHECKS) {
/*  893 */       Checks.check(params, 1);
/*      */     }
/*  895 */     nglGetMultiTexGendvEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static double glGetMultiTexGendEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
/*  900 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  902 */       DoubleBuffer params = stack.callocDouble(1);
/*  903 */       nglGetMultiTexGendvEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*  904 */       return params.get(0);
/*      */     } finally {
/*  906 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexGenfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/*  915 */     if (Checks.CHECKS) {
/*  916 */       Checks.check(params, 1);
/*      */     }
/*  918 */     nglGetMultiTexGenfvEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetMultiTexGenfEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
/*  923 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  925 */       FloatBuffer params = stack.callocFloat(1);
/*  926 */       nglGetMultiTexGenfvEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*  927 */       return params.get(0);
/*      */     } finally {
/*  929 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexGenivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  938 */     if (Checks.CHECKS) {
/*  939 */       Checks.check(params, 1);
/*      */     }
/*  941 */     nglGetMultiTexGenivEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetMultiTexGeniEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname) {
/*  946 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  948 */       IntBuffer params = stack.callocInt(1);
/*  949 */       nglGetMultiTexGenivEXT(texunit, coord, pname, MemoryUtil.memAddress(params));
/*  950 */       return params.get(0);
/*      */     } finally {
/*  952 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexParameterivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer param) {
/*  965 */     if (Checks.CHECKS) {
/*  966 */       Checks.check(param, 4);
/*      */     }
/*  968 */     nglMultiTexParameterivEXT(texunit, target, pname, MemoryUtil.memAddress(param));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexParameterfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") FloatBuffer param) {
/*  980 */     if (Checks.CHECKS) {
/*  981 */       Checks.check(param, 4);
/*      */     }
/*  983 */     nglMultiTexParameterfvEXT(texunit, target, pname, MemoryUtil.memAddress(param));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
/*  991 */     nglMultiTexImage1DEXT(texunit, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") long pixels) {
/*  995 */     nglMultiTexImage1DEXT(texunit, target, level, internalformat, width, border, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
/*  999 */     nglMultiTexImage1DEXT(texunit, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
/* 1003 */     nglMultiTexImage1DEXT(texunit, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
/* 1007 */     nglMultiTexImage1DEXT(texunit, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") DoubleBuffer pixels) {
/* 1011 */     nglMultiTexImage1DEXT(texunit, target, level, internalformat, width, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
/* 1019 */     nglMultiTexImage2DEXT(texunit, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") long pixels) {
/* 1023 */     nglMultiTexImage2DEXT(texunit, target, level, internalformat, width, height, border, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
/* 1027 */     nglMultiTexImage2DEXT(texunit, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
/* 1031 */     nglMultiTexImage2DEXT(texunit, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
/* 1035 */     nglMultiTexImage2DEXT(texunit, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") DoubleBuffer pixels) {
/* 1039 */     nglMultiTexImage2DEXT(texunit, target, level, internalformat, width, height, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/* 1047 */     nglMultiTexSubImage1DEXT(texunit, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/* 1051 */     nglMultiTexSubImage1DEXT(texunit, target, level, xoffset, width, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/* 1055 */     nglMultiTexSubImage1DEXT(texunit, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/* 1059 */     nglMultiTexSubImage1DEXT(texunit, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/* 1063 */     nglMultiTexSubImage1DEXT(texunit, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") DoubleBuffer pixels) {
/* 1067 */     nglMultiTexSubImage1DEXT(texunit, target, level, xoffset, width, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/* 1075 */     nglMultiTexSubImage2DEXT(texunit, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/* 1079 */     nglMultiTexSubImage2DEXT(texunit, target, level, xoffset, yoffset, width, height, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/* 1083 */     nglMultiTexSubImage2DEXT(texunit, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/* 1087 */     nglMultiTexSubImage2DEXT(texunit, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/* 1091 */     nglMultiTexSubImage2DEXT(texunit, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") DoubleBuffer pixels) {
/* 1095 */     nglMultiTexSubImage2DEXT(texunit, target, level, xoffset, yoffset, width, height, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer pixels) {
/* 1119 */     nglGetMultiTexImageEXT(texunit, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") long pixels) {
/* 1123 */     nglGetMultiTexImageEXT(texunit, target, level, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer pixels) {
/* 1127 */     nglGetMultiTexImageEXT(texunit, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer pixels) {
/* 1131 */     nglGetMultiTexImageEXT(texunit, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer pixels) {
/* 1135 */     nglGetMultiTexImageEXT(texunit, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") DoubleBuffer pixels) {
/* 1139 */     nglGetMultiTexImageEXT(texunit, target, level, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexParameterfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/* 1147 */     if (Checks.CHECKS) {
/* 1148 */       Checks.check(params, 1);
/*      */     }
/* 1150 */     nglGetMultiTexParameterfvEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetMultiTexParameterfEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 1155 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1157 */       FloatBuffer params = stack.callocFloat(1);
/* 1158 */       nglGetMultiTexParameterfvEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/* 1159 */       return params.get(0);
/*      */     } finally {
/* 1161 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexParameterivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1170 */     if (Checks.CHECKS) {
/* 1171 */       Checks.check(params, 1);
/*      */     }
/* 1173 */     nglGetMultiTexParameterivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetMultiTexParameteriEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 1178 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1180 */       IntBuffer params = stack.callocInt(1);
/* 1181 */       nglGetMultiTexParameterivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/* 1182 */       return params.get(0);
/*      */     } finally {
/* 1184 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexLevelParameterfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
/* 1193 */     if (Checks.CHECKS) {
/* 1194 */       Checks.check(params, 1);
/*      */     }
/* 1196 */     nglGetMultiTexLevelParameterfvEXT(texunit, target, level, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetMultiTexLevelParameterfEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname) {
/* 1201 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1203 */       FloatBuffer params = stack.callocFloat(1);
/* 1204 */       nglGetMultiTexLevelParameterfvEXT(texunit, target, level, pname, MemoryUtil.memAddress(params));
/* 1205 */       return params.get(0);
/*      */     } finally {
/* 1207 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexLevelParameterivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1216 */     if (Checks.CHECKS) {
/* 1217 */       Checks.check(params, 1);
/*      */     }
/* 1219 */     nglGetMultiTexLevelParameterivEXT(texunit, target, level, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetMultiTexLevelParameteriEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname) {
/* 1224 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1226 */       IntBuffer params = stack.callocInt(1);
/* 1227 */       nglGetMultiTexLevelParameterivEXT(texunit, target, level, pname, MemoryUtil.memAddress(params));
/* 1228 */       return params.get(0);
/*      */     } finally {
/* 1230 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ByteBuffer pixels) {
/* 1239 */     nglMultiTexImage3DEXT(texunit, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") long pixels) {
/* 1243 */     nglMultiTexImage3DEXT(texunit, target, level, internalformat, width, height, depth, border, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") ShortBuffer pixels) {
/* 1247 */     nglMultiTexImage3DEXT(texunit, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") IntBuffer pixels) {
/* 1251 */     nglMultiTexImage3DEXT(texunit, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") FloatBuffer pixels) {
/* 1255 */     nglMultiTexImage3DEXT(texunit, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") DoubleBuffer pixels) {
/* 1259 */     nglMultiTexImage3DEXT(texunit, target, level, internalformat, width, height, depth, border, format, type, MemoryUtil.memAddressSafe(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ByteBuffer pixels) {
/* 1267 */     nglMultiTexSubImage3DEXT(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") long pixels) {
/* 1271 */     nglMultiTexSubImage3DEXT(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels);
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") ShortBuffer pixels) {
/* 1275 */     nglMultiTexSubImage3DEXT(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") IntBuffer pixels) {
/* 1279 */     nglMultiTexSubImage3DEXT(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") FloatBuffer pixels) {
/* 1283 */     nglMultiTexSubImage3DEXT(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") DoubleBuffer pixels) {
/* 1287 */     nglMultiTexSubImage3DEXT(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, MemoryUtil.memAddress(pixels));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetFloatIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") FloatBuffer params) {
/* 1315 */     if (Checks.CHECKS) {
/* 1316 */       Checks.check(params, 1);
/*      */     }
/* 1318 */     nglGetFloatIndexedvEXT(target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetFloatIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 1323 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1325 */       FloatBuffer params = stack.callocFloat(1);
/* 1326 */       nglGetFloatIndexedvEXT(target, index, MemoryUtil.memAddress(params));
/* 1327 */       return params.get(0);
/*      */     } finally {
/* 1329 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetDoubleIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") DoubleBuffer params) {
/* 1338 */     if (Checks.CHECKS) {
/* 1339 */       Checks.check(params, 1);
/*      */     }
/* 1341 */     nglGetDoubleIndexedvEXT(target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static double glGetDoubleIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 1346 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1348 */       DoubleBuffer params = stack.callocDouble(1);
/* 1349 */       nglGetDoubleIndexedvEXT(target, index, MemoryUtil.memAddress(params));
/* 1350 */       return params.get(0);
/*      */     } finally {
/* 1352 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPointerIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("void **") PointerBuffer params) {
/* 1361 */     if (Checks.CHECKS) {
/* 1362 */       Checks.check((CustomBuffer)params, 1);
/*      */     }
/* 1364 */     nglGetPointerIndexedvEXT(target, index, MemoryUtil.memAddress((CustomBuffer)params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static long glGetPointerIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 1369 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1371 */       PointerBuffer params = stack.callocPointer(1);
/* 1372 */       nglGetPointerIndexedvEXT(target, index, MemoryUtil.memAddress((CustomBuffer)params));
/* 1373 */       return params.get(0);
/*      */     } finally {
/* 1375 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetFloati_vEXT(@NativeType("GLenum") int pname, @NativeType("GLuint") int index, @NativeType("GLfloat *") FloatBuffer params) {
/* 1384 */     if (Checks.CHECKS) {
/* 1385 */       Checks.check(params, 1);
/*      */     }
/* 1387 */     nglGetFloati_vEXT(pname, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static float glGetFloatiEXT(@NativeType("GLenum") int pname, @NativeType("GLuint") int index) {
/* 1392 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1394 */       FloatBuffer params = stack.callocFloat(1);
/* 1395 */       nglGetFloati_vEXT(pname, index, MemoryUtil.memAddress(params));
/* 1396 */       return params.get(0);
/*      */     } finally {
/* 1398 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetDoublei_vEXT(@NativeType("GLenum") int pname, @NativeType("GLuint") int index, @NativeType("GLdouble *") DoubleBuffer params) {
/* 1407 */     if (Checks.CHECKS) {
/* 1408 */       Checks.check(params, 1);
/*      */     }
/* 1410 */     nglGetDoublei_vEXT(pname, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static double glGetDoubleiEXT(@NativeType("GLenum") int pname, @NativeType("GLuint") int index) {
/* 1415 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1417 */       DoubleBuffer params = stack.callocDouble(1);
/* 1418 */       nglGetDoublei_vEXT(pname, index, MemoryUtil.memAddress(params));
/* 1419 */       return params.get(0);
/*      */     } finally {
/* 1421 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetPointeri_vEXT(@NativeType("GLenum") int pname, @NativeType("GLuint") int index, @NativeType("void **") PointerBuffer params) {
/* 1430 */     if (Checks.CHECKS) {
/* 1431 */       Checks.check((CustomBuffer)params, 1);
/*      */     }
/* 1433 */     nglGetPointeri_vEXT(pname, index, MemoryUtil.memAddress((CustomBuffer)params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static long glGetPointeriEXT(@NativeType("GLenum") int pname, @NativeType("GLuint") int index) {
/* 1438 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1440 */       PointerBuffer params = stack.callocPointer(1);
/* 1441 */       nglGetPointeri_vEXT(pname, index, MemoryUtil.memAddress((CustomBuffer)params));
/* 1442 */       return params.get(0);
/*      */     } finally {
/* 1444 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glEnableIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 1451 */     EXTDrawBuffers2.glEnableIndexedEXT(target, index);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDisableIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 1457 */     EXTDrawBuffers2.glDisableIndexedEXT(target, index);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static boolean glIsEnabledIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 1464 */     return EXTDrawBuffers2.glIsEnabledIndexedEXT(target, index);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetIntegerIndexedvEXT(int target, int index, long data) {
/* 1470 */     EXTDrawBuffers2.nglGetIntegerIndexedvEXT(target, index, data);
/*      */   }
/*      */   
/*      */   public static void glGetIntegerIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer data) {
/* 1474 */     EXTDrawBuffers2.glGetIntegerIndexedvEXT(target, index, data);
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetIntegerIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 1479 */     return EXTDrawBuffers2.glGetIntegerIndexedEXT(target, index);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nglGetBooleanIndexedvEXT(int target, int index, long data) {
/* 1485 */     EXTDrawBuffers2.nglGetBooleanIndexedvEXT(target, index, data);
/*      */   }
/*      */   
/*      */   public static void glGetBooleanIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLboolean *") ByteBuffer data) {
/* 1489 */     EXTDrawBuffers2.glGetBooleanIndexedvEXT(target, index, data);
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static boolean glGetBooleanIndexedEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index) {
/* 1494 */     return EXTDrawBuffers2.glGetBooleanIndexedEXT(target, index);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedProgramStringEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer string) {
/* 1502 */     nglNamedProgramStringEXT(program, target, format, string.remaining(), MemoryUtil.memAddress(string));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameter4dvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble const *") DoubleBuffer params) {
/* 1514 */     if (Checks.CHECKS) {
/* 1515 */       Checks.check(params, 4);
/*      */     }
/* 1517 */     nglNamedProgramLocalParameter4dvEXT(program, target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameter4fvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer params) {
/* 1529 */     if (Checks.CHECKS) {
/* 1530 */       Checks.check(params, 4);
/*      */     }
/* 1532 */     nglNamedProgramLocalParameter4fvEXT(program, target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramLocalParameterdvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") DoubleBuffer params) {
/* 1540 */     if (Checks.CHECKS) {
/* 1541 */       Checks.check(params, 4);
/*      */     }
/* 1543 */     nglGetNamedProgramLocalParameterdvEXT(program, target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramLocalParameterfvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") FloatBuffer params) {
/* 1551 */     if (Checks.CHECKS) {
/* 1552 */       Checks.check(params, 4);
/*      */     }
/* 1554 */     nglGetNamedProgramLocalParameterfvEXT(program, target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1562 */     if (Checks.CHECKS) {
/* 1563 */       Checks.check(params, 1);
/*      */     }
/* 1565 */     nglGetNamedProgramivEXT(program, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetNamedProgramiEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 1570 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1572 */       IntBuffer params = stack.callocInt(1);
/* 1573 */       nglGetNamedProgramivEXT(program, target, pname, MemoryUtil.memAddress(params));
/* 1574 */       return params.get(0);
/*      */     } finally {
/* 1576 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramStringEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("void *") ByteBuffer string) {
/* 1585 */     if (Checks.CHECKS && 
/* 1586 */       Checks.DEBUG) {
/* 1587 */       Checks.check(string, glGetNamedProgramiEXT(program, target, 34343));
/*      */     }
/*      */     
/* 1590 */     nglGetNamedProgramStringEXT(program, target, pname, MemoryUtil.memAddress(string));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/* 1598 */     nglCompressedTextureImage3DEXT(texture, target, level, internalformat, width, height, depth, border, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/* 1602 */     nglCompressedTextureImage3DEXT(texture, target, level, internalformat, width, height, depth, border, Checks.remainingSafe(data), MemoryUtil.memAddressSafe(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/* 1610 */     nglCompressedTextureImage2DEXT(texture, target, level, internalformat, width, height, border, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/* 1614 */     nglCompressedTextureImage2DEXT(texture, target, level, internalformat, width, height, border, Checks.remainingSafe(data), MemoryUtil.memAddressSafe(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/* 1622 */     nglCompressedTextureImage1DEXT(texture, target, level, internalformat, width, border, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/* 1626 */     nglCompressedTextureImage1DEXT(texture, target, level, internalformat, width, border, Checks.remainingSafe(data), MemoryUtil.memAddressSafe(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/* 1634 */     nglCompressedTextureSubImage3DEXT(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/* 1638 */     nglCompressedTextureSubImage3DEXT(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/* 1646 */     nglCompressedTextureSubImage2DEXT(texture, target, level, xoffset, yoffset, width, height, format, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/* 1650 */     nglCompressedTextureSubImage2DEXT(texture, target, level, xoffset, yoffset, width, height, format, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/* 1658 */     nglCompressedTextureSubImage1DEXT(texture, target, level, xoffset, width, format, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/* 1662 */     nglCompressedTextureSubImage1DEXT(texture, target, level, xoffset, width, format, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetCompressedTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("void *") ByteBuffer img) {
/* 1670 */     if (Checks.CHECKS && 
/* 1671 */       Checks.DEBUG) {
/* 1672 */       Checks.check(img, glGetTextureLevelParameteriEXT(texture, target, level, 34464));
/*      */     }
/*      */     
/* 1675 */     nglGetCompressedTextureImageEXT(texture, target, level, MemoryUtil.memAddress(img));
/*      */   }
/*      */   
/*      */   public static void glGetCompressedTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("void *") long img) {
/* 1679 */     nglGetCompressedTextureImageEXT(texture, target, level, img);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/* 1687 */     nglCompressedMultiTexImage3DEXT(texunit, target, level, internalformat, width, height, depth, border, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/* 1691 */     nglCompressedMultiTexImage3DEXT(texunit, target, level, internalformat, width, height, depth, border, Checks.remainingSafe(data), MemoryUtil.memAddressSafe(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/* 1699 */     nglCompressedMultiTexImage2DEXT(texunit, target, level, internalformat, width, height, border, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/* 1703 */     nglCompressedMultiTexImage2DEXT(texunit, target, level, internalformat, width, height, border, Checks.remainingSafe(data), MemoryUtil.memAddressSafe(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLsizei") int imageSize, @Nullable @NativeType("void const *") long data) {
/* 1711 */     nglCompressedMultiTexImage1DEXT(texunit, target, level, internalformat, width, border, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @Nullable @NativeType("void const *") ByteBuffer data) {
/* 1715 */     nglCompressedMultiTexImage1DEXT(texunit, target, level, internalformat, width, border, Checks.remainingSafe(data), MemoryUtil.memAddressSafe(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/* 1723 */     nglCompressedMultiTexSubImage3DEXT(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/* 1727 */     nglCompressedMultiTexSubImage3DEXT(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/* 1735 */     nglCompressedMultiTexSubImage2DEXT(texunit, target, level, xoffset, yoffset, width, height, format, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/* 1739 */     nglCompressedMultiTexSubImage2DEXT(texunit, target, level, xoffset, yoffset, width, height, format, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glCompressedMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLsizei") int imageSize, @NativeType("void const *") long data) {
/* 1747 */     nglCompressedMultiTexSubImage1DEXT(texunit, target, level, xoffset, width, format, imageSize, data);
/*      */   }
/*      */   
/*      */   public static void glCompressedMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("void const *") ByteBuffer data) {
/* 1751 */     nglCompressedMultiTexSubImage1DEXT(texunit, target, level, xoffset, width, format, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetCompressedMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("void *") ByteBuffer img) {
/* 1759 */     if (Checks.CHECKS && 
/* 1760 */       Checks.DEBUG) {
/* 1761 */       Checks.check(img, glGetMultiTexLevelParameteriEXT(texunit, target, level, 34464));
/*      */     }
/*      */     
/* 1764 */     nglGetCompressedMultiTexImageEXT(texunit, target, level, MemoryUtil.memAddress(img));
/*      */   }
/*      */   
/*      */   public static void glGetCompressedMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("void *") long img) {
/* 1768 */     nglGetCompressedMultiTexImageEXT(texunit, target, level, img);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixLoadTransposefEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/* 1776 */     if (Checks.CHECKS) {
/* 1777 */       Checks.check(m, 16);
/*      */     }
/* 1779 */     nglMatrixLoadTransposefEXT(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixLoadTransposedEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLdouble const *") DoubleBuffer m) {
/* 1787 */     if (Checks.CHECKS) {
/* 1788 */       Checks.check(m, 16);
/*      */     }
/* 1790 */     nglMatrixLoadTransposedEXT(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixMultTransposefEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") FloatBuffer m) {
/* 1798 */     if (Checks.CHECKS) {
/* 1799 */       Checks.check(m, 16);
/*      */     }
/* 1801 */     nglMatrixMultTransposefEXT(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixMultTransposedEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLdouble const *") DoubleBuffer m) {
/* 1809 */     if (Checks.CHECKS) {
/* 1810 */       Checks.check(m, 16);
/*      */     }
/* 1812 */     nglMatrixMultTransposedEXT(matrixMode, MemoryUtil.memAddress(m));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLsizeiptr") long size, @NativeType("GLenum") int usage) {
/* 1820 */     nglNamedBufferDataEXT(buffer, size, 0L, usage);
/*      */   }
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") ByteBuffer data, @NativeType("GLenum") int usage) {
/* 1824 */     nglNamedBufferDataEXT(buffer, data.remaining(), MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") ShortBuffer data, @NativeType("GLenum") int usage) {
/* 1828 */     nglNamedBufferDataEXT(buffer, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") IntBuffer data, @NativeType("GLenum") int usage) {
/* 1832 */     nglNamedBufferDataEXT(buffer, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") FloatBuffer data, @NativeType("GLenum") int usage) {
/* 1836 */     nglNamedBufferDataEXT(buffer, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") DoubleBuffer data, @NativeType("GLenum") int usage) {
/* 1840 */     nglNamedBufferDataEXT(buffer, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") ByteBuffer data) {
/* 1848 */     nglNamedBufferSubDataEXT(buffer, offset, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") ShortBuffer data) {
/* 1852 */     nglNamedBufferSubDataEXT(buffer, offset, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data));
/*      */   }
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") IntBuffer data) {
/* 1856 */     nglNamedBufferSubDataEXT(buffer, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*      */   }
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") FloatBuffer data) {
/* 1860 */     nglNamedBufferSubDataEXT(buffer, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*      */   }
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") DoubleBuffer data) {
/* 1864 */     nglNamedBufferSubDataEXT(buffer, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("void *")
/*      */   public static ByteBuffer glMapNamedBufferEXT(@NativeType("GLuint") int buffer, @NativeType("GLenum") int access) {
/* 1874 */     long __result = nglMapNamedBufferEXT(buffer, access);
/* 1875 */     return MemoryUtil.memByteBufferSafe(__result, glGetNamedBufferParameteriEXT(buffer, 34660));
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   @NativeType("void *")
/*      */   public static ByteBuffer glMapNamedBufferEXT(@NativeType("GLuint") int buffer, @NativeType("GLenum") int access, @Nullable ByteBuffer old_buffer) {
/* 1881 */     long __result = nglMapNamedBufferEXT(buffer, access);
/* 1882 */     int length = glGetNamedBufferParameteriEXT(buffer, 34660);
/* 1883 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, length);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   @NativeType("void *")
/*      */   public static ByteBuffer glMapNamedBufferEXT(@NativeType("GLuint") int buffer, @NativeType("GLenum") int access, long length, @Nullable ByteBuffer old_buffer) {
/* 1889 */     long __result = nglMapNamedBufferEXT(buffer, access);
/* 1890 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, (int)length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedBufferParameterivEXT(@NativeType("GLuint") int buffer, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 1903 */     if (Checks.CHECKS) {
/* 1904 */       Checks.check(params, 1);
/*      */     }
/* 1906 */     nglGetNamedBufferParameterivEXT(buffer, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetNamedBufferParameteriEXT(@NativeType("GLuint") int buffer, @NativeType("GLenum") int pname) {
/* 1911 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1913 */       IntBuffer params = stack.callocInt(1);
/* 1914 */       nglGetNamedBufferParameterivEXT(buffer, pname, MemoryUtil.memAddress(params));
/* 1915 */       return params.get(0);
/*      */     } finally {
/* 1917 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") ByteBuffer data) {
/* 1926 */     nglGetNamedBufferSubDataEXT(buffer, offset, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") ShortBuffer data) {
/* 1930 */     nglGetNamedBufferSubDataEXT(buffer, offset, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data));
/*      */   }
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") IntBuffer data) {
/* 1934 */     nglGetNamedBufferSubDataEXT(buffer, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*      */   }
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") FloatBuffer data) {
/* 1938 */     nglGetNamedBufferSubDataEXT(buffer, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*      */   }
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") DoubleBuffer data) {
/* 1942 */     nglGetNamedBufferSubDataEXT(buffer, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform1fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/* 1982 */     nglProgramUniform1fvEXT(program, location, value.remaining(), MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform2fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/* 1990 */     nglProgramUniform2fvEXT(program, location, value.remaining() >> 1, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform3fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/* 1998 */     nglProgramUniform3fvEXT(program, location, value.remaining() / 3, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform4fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2006 */     nglProgramUniform4fvEXT(program, location, value.remaining() >> 2, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform1ivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/* 2014 */     nglProgramUniform1ivEXT(program, location, value.remaining(), MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform2ivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/* 2022 */     nglProgramUniform2ivEXT(program, location, value.remaining() >> 1, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform3ivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/* 2030 */     nglProgramUniform3ivEXT(program, location, value.remaining() / 3, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform4ivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
/* 2038 */     nglProgramUniform4ivEXT(program, location, value.remaining() >> 2, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix2fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2046 */     nglProgramUniformMatrix2fvEXT(program, location, value.remaining() >> 2, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix3fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2054 */     nglProgramUniformMatrix3fvEXT(program, location, value.remaining() / 9, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix4fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2062 */     nglProgramUniformMatrix4fvEXT(program, location, value.remaining() >> 4, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix2x3fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2070 */     nglProgramUniformMatrix2x3fvEXT(program, location, value.remaining() / 6, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix3x2fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2078 */     nglProgramUniformMatrix3x2fvEXT(program, location, value.remaining() / 6, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix2x4fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2086 */     nglProgramUniformMatrix2x4fvEXT(program, location, value.remaining() >> 3, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix4x2fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2094 */     nglProgramUniformMatrix4x2fvEXT(program, location, value.remaining() >> 3, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix3x4fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2102 */     nglProgramUniformMatrix3x4fvEXT(program, location, value.remaining() / 12, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix4x3fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
/* 2110 */     nglProgramUniformMatrix4x3fvEXT(program, location, value.remaining() / 12, transpose, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureParameterIivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/* 2126 */     if (Checks.CHECKS) {
/* 2127 */       Checks.check(params, 4);
/*      */     }
/* 2129 */     nglTextureParameterIivEXT(texture, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glTextureParameterIuivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint const *") IntBuffer params) {
/* 2137 */     if (Checks.CHECKS) {
/* 2138 */       Checks.check(params, 4);
/*      */     }
/* 2140 */     nglTextureParameterIuivEXT(texture, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetTextureParameterIivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 2148 */     if (Checks.CHECKS) {
/* 2149 */       Checks.check(params, 1);
/*      */     }
/* 2151 */     nglGetTextureParameterIivEXT(texture, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetTextureParameterIiEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 2156 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2158 */       IntBuffer params = stack.callocInt(1);
/* 2159 */       nglGetTextureParameterIivEXT(texture, target, pname, MemoryUtil.memAddress(params));
/* 2160 */       return params.get(0);
/*      */     } finally {
/* 2162 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetTextureParameterIuivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/* 2171 */     if (Checks.CHECKS) {
/* 2172 */       Checks.check(params, 1);
/*      */     }
/* 2174 */     nglGetTextureParameterIuivEXT(texture, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetTextureParameterIuiEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 2179 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2181 */       IntBuffer params = stack.callocInt(1);
/* 2182 */       nglGetTextureParameterIuivEXT(texture, target, pname, MemoryUtil.memAddress(params));
/* 2183 */       return params.get(0);
/*      */     } finally {
/* 2185 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexParameterIivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") IntBuffer params) {
/* 2194 */     if (Checks.CHECKS) {
/* 2195 */       Checks.check(params, 4);
/*      */     }
/* 2197 */     nglMultiTexParameterIivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMultiTexParameterIuivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint const *") IntBuffer params) {
/* 2205 */     if (Checks.CHECKS) {
/* 2206 */       Checks.check(params, 4);
/*      */     }
/* 2208 */     nglMultiTexParameterIuivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexParameterIivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 2216 */     if (Checks.CHECKS) {
/* 2217 */       Checks.check(params, 1);
/*      */     }
/* 2219 */     nglGetMultiTexParameterIivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetMultiTexParameterIiEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 2224 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2226 */       IntBuffer params = stack.callocInt(1);
/* 2227 */       nglGetMultiTexParameterIivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/* 2228 */       return params.get(0);
/*      */     } finally {
/* 2230 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexParameterIuivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/* 2239 */     if (Checks.CHECKS) {
/* 2240 */       Checks.check(params, 1);
/*      */     }
/* 2242 */     nglGetMultiTexParameterIuivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetMultiTexParameterIuiEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 2247 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2249 */       IntBuffer params = stack.callocInt(1);
/* 2250 */       nglGetMultiTexParameterIuivEXT(texunit, target, pname, MemoryUtil.memAddress(params));
/* 2251 */       return params.get(0);
/*      */     } finally {
/* 2253 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform1uivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value) {
/* 2278 */     nglProgramUniform1uivEXT(program, location, value.remaining(), MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform2uivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value) {
/* 2286 */     nglProgramUniform2uivEXT(program, location, value.remaining() >> 1, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform3uivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value) {
/* 2294 */     nglProgramUniform3uivEXT(program, location, value.remaining() / 3, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glProgramUniform4uivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint const *") IntBuffer value) {
/* 2302 */     nglProgramUniform4uivEXT(program, location, value.remaining() >> 2, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameters4fvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat const *") FloatBuffer params) {
/* 2310 */     nglNamedProgramLocalParameters4fvEXT(program, target, index, params.remaining() >> 2, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameterI4ivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer params) {
/* 2322 */     if (Checks.CHECKS) {
/* 2323 */       Checks.check(params, 4);
/*      */     }
/* 2325 */     nglNamedProgramLocalParameterI4ivEXT(program, target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParametersI4ivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint const *") IntBuffer params) {
/* 2333 */     nglNamedProgramLocalParametersI4ivEXT(program, target, index, params.remaining() >> 2, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameterI4uivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer params) {
/* 2345 */     if (Checks.CHECKS) {
/* 2346 */       Checks.check(params, 4);
/*      */     }
/* 2348 */     nglNamedProgramLocalParameterI4uivEXT(program, target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParametersI4uivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLuint const *") IntBuffer params) {
/* 2356 */     nglNamedProgramLocalParametersI4uivEXT(program, target, index, params.remaining() >> 2, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramLocalParameterIivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer params) {
/* 2364 */     if (Checks.CHECKS) {
/* 2365 */       Checks.check(params, 4);
/*      */     }
/* 2367 */     nglGetNamedProgramLocalParameterIivEXT(program, target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramLocalParameterIuivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLuint *") IntBuffer params) {
/* 2375 */     if (Checks.CHECKS) {
/* 2376 */       Checks.check(params, 4);
/*      */     }
/* 2378 */     nglGetNamedProgramLocalParameterIuivEXT(program, target, index, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedRenderbufferParameterivEXT(@NativeType("GLuint") int renderbuffer, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 2390 */     if (Checks.CHECKS) {
/* 2391 */       Checks.check(params, 1);
/*      */     }
/* 2393 */     nglGetNamedRenderbufferParameterivEXT(renderbuffer, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetNamedRenderbufferParameteriEXT(@NativeType("GLuint") int renderbuffer, @NativeType("GLenum") int pname) {
/* 2398 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2400 */       IntBuffer params = stack.callocInt(1);
/* 2401 */       nglGetNamedRenderbufferParameterivEXT(renderbuffer, pname, MemoryUtil.memAddress(params));
/* 2402 */       return params.get(0);
/*      */     } finally {
/* 2404 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetNamedFramebufferAttachmentParameterivEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 2442 */     if (Checks.CHECKS) {
/* 2443 */       Checks.check(params, 1);
/*      */     }
/* 2445 */     nglGetNamedFramebufferAttachmentParameterivEXT(framebuffer, attachment, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetNamedFramebufferAttachmentParameteriEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname) {
/* 2450 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2452 */       IntBuffer params = stack.callocInt(1);
/* 2453 */       nglGetNamedFramebufferAttachmentParameterivEXT(framebuffer, attachment, pname, MemoryUtil.memAddress(params));
/* 2454 */       return params.get(0);
/*      */     } finally {
/* 2456 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glFramebufferDrawBuffersEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum const *") IntBuffer bufs) {
/* 2477 */     nglFramebufferDrawBuffersEXT(framebuffer, bufs.remaining(), MemoryUtil.memAddress(bufs));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetFramebufferParameterivEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer param) {
/* 2489 */     if (Checks.CHECKS) {
/* 2490 */       Checks.check(param, 1);
/*      */     }
/* 2492 */     nglGetFramebufferParameterivEXT(framebuffer, pname, MemoryUtil.memAddress(param));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetFramebufferParameteriEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int pname) {
/* 2497 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2499 */       IntBuffer param = stack.callocInt(1);
/* 2500 */       nglGetFramebufferParameterivEXT(framebuffer, pname, MemoryUtil.memAddress(param));
/* 2501 */       return param.get(0);
/*      */     } finally {
/* 2503 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexArrayIntegervEXT(@NativeType("GLuint") int vaobj, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer param) {
/* 2596 */     if (Checks.CHECKS) {
/* 2597 */       Checks.check(param, 1);
/*      */     }
/* 2599 */     nglGetVertexArrayIntegervEXT(vaobj, pname, MemoryUtil.memAddress(param));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetVertexArrayIntegerEXT(@NativeType("GLuint") int vaobj, @NativeType("GLenum") int pname) {
/* 2604 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2606 */       IntBuffer param = stack.callocInt(1);
/* 2607 */       nglGetVertexArrayIntegervEXT(vaobj, pname, MemoryUtil.memAddress(param));
/* 2608 */       return param.get(0);
/*      */     } finally {
/* 2610 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexArrayPointervEXT(@NativeType("GLuint") int vaobj, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer param) {
/* 2619 */     if (Checks.CHECKS) {
/* 2620 */       Checks.check((CustomBuffer)param, 1);
/*      */     }
/* 2622 */     nglGetVertexArrayPointervEXT(vaobj, pname, MemoryUtil.memAddress((CustomBuffer)param));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static long glGetVertexArrayPointerEXT(@NativeType("GLuint") int vaobj, @NativeType("GLenum") int pname) {
/* 2627 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2629 */       PointerBuffer param = stack.callocPointer(1);
/* 2630 */       nglGetVertexArrayPointervEXT(vaobj, pname, MemoryUtil.memAddress((CustomBuffer)param));
/* 2631 */       return param.get(0);
/*      */     } finally {
/* 2633 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexArrayIntegeri_vEXT(@NativeType("GLuint") int vaobj, @NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer param) {
/* 2642 */     if (Checks.CHECKS) {
/* 2643 */       Checks.check(param, 1);
/*      */     }
/* 2645 */     nglGetVertexArrayIntegeri_vEXT(vaobj, index, pname, MemoryUtil.memAddress(param));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetVertexArrayIntegeriEXT(@NativeType("GLuint") int vaobj, @NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 2650 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2652 */       IntBuffer param = stack.callocInt(1);
/* 2653 */       nglGetVertexArrayIntegeri_vEXT(vaobj, index, pname, MemoryUtil.memAddress(param));
/* 2654 */       return param.get(0);
/*      */     } finally {
/* 2656 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetVertexArrayPointeri_vEXT(@NativeType("GLuint") int vaobj, @NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer param) {
/* 2665 */     if (Checks.CHECKS) {
/* 2666 */       Checks.check((CustomBuffer)param, 1);
/*      */     }
/* 2668 */     nglGetVertexArrayPointeri_vEXT(vaobj, index, pname, MemoryUtil.memAddress((CustomBuffer)param));
/*      */   }
/*      */   
/*      */   @NativeType("void")
/*      */   public static long glGetVertexArrayPointeriEXT(@NativeType("GLuint") int vaobj, @NativeType("GLuint") int index, @NativeType("GLenum") int pname) {
/* 2673 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 2675 */       PointerBuffer param = stack.callocPointer(1);
/* 2676 */       nglGetVertexArrayPointeri_vEXT(vaobj, index, pname, MemoryUtil.memAddress((CustomBuffer)param));
/* 2677 */       return param.get(0);
/*      */     } finally {
/* 2679 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("void *")
/*      */   public static ByteBuffer glMapNamedBufferRangeEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long length, @NativeType("GLbitfield") int access) {
/* 2690 */     long __result = nglMapNamedBufferRangeEXT(buffer, offset, length, access);
/* 2691 */     return MemoryUtil.memByteBufferSafe(__result, (int)length);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   @NativeType("void *")
/*      */   public static ByteBuffer glMapNamedBufferRangeEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("GLsizeiptr") long length, @NativeType("GLbitfield") int access, @Nullable ByteBuffer old_buffer) {
/* 2697 */     long __result = nglMapNamedBufferRangeEXT(buffer, offset, length, access);
/* 2698 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, (int)length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glMatrixLoadfEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 2707 */     long __functionAddress = (GL.getICD()).glMatrixLoadfEXT;
/* 2708 */     if (Checks.CHECKS) {
/* 2709 */       Checks.check(__functionAddress);
/* 2710 */       Checks.check(m, 16);
/*      */     } 
/* 2712 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixLoaddEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLdouble const *") double[] m) {
/* 2717 */     long __functionAddress = (GL.getICD()).glMatrixLoaddEXT;
/* 2718 */     if (Checks.CHECKS) {
/* 2719 */       Checks.check(__functionAddress);
/* 2720 */       Checks.check(m, 16);
/*      */     } 
/* 2722 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixMultfEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 2727 */     long __functionAddress = (GL.getICD()).glMatrixMultfEXT;
/* 2728 */     if (Checks.CHECKS) {
/* 2729 */       Checks.check(__functionAddress);
/* 2730 */       Checks.check(m, 16);
/*      */     } 
/* 2732 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixMultdEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLdouble const *") double[] m) {
/* 2737 */     long __functionAddress = (GL.getICD()).glMatrixMultdEXT;
/* 2738 */     if (Checks.CHECKS) {
/* 2739 */       Checks.check(__functionAddress);
/* 2740 */       Checks.check(m, 16);
/*      */     } 
/* 2742 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureParameterivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] param) {
/* 2747 */     long __functionAddress = (GL.getICD()).glTextureParameterivEXT;
/* 2748 */     if (Checks.CHECKS) {
/* 2749 */       Checks.check(__functionAddress);
/* 2750 */       Checks.check(param, 4);
/*      */     } 
/* 2752 */     JNI.callPV(texture, target, pname, param, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureParameterfvEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] param) {
/* 2757 */     long __functionAddress = (GL.getICD()).glTextureParameterfvEXT;
/* 2758 */     if (Checks.CHECKS) {
/* 2759 */       Checks.check(__functionAddress);
/* 2760 */       Checks.check(param, 4);
/*      */     } 
/* 2762 */     JNI.callPV(texture, target, pname, param, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
/* 2767 */     long __functionAddress = (GL.getICD()).glTextureImage1DEXT;
/* 2768 */     if (Checks.CHECKS) {
/* 2769 */       Checks.check(__functionAddress);
/*      */     }
/* 2771 */     JNI.callPV(texture, target, level, internalformat, width, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
/* 2776 */     long __functionAddress = (GL.getICD()).glTextureImage1DEXT;
/* 2777 */     if (Checks.CHECKS) {
/* 2778 */       Checks.check(__functionAddress);
/*      */     }
/* 2780 */     JNI.callPV(texture, target, level, internalformat, width, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
/* 2785 */     long __functionAddress = (GL.getICD()).glTextureImage1DEXT;
/* 2786 */     if (Checks.CHECKS) {
/* 2787 */       Checks.check(__functionAddress);
/*      */     }
/* 2789 */     JNI.callPV(texture, target, level, internalformat, width, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") double[] pixels) {
/* 2794 */     long __functionAddress = (GL.getICD()).glTextureImage1DEXT;
/* 2795 */     if (Checks.CHECKS) {
/* 2796 */       Checks.check(__functionAddress);
/*      */     }
/* 2798 */     JNI.callPV(texture, target, level, internalformat, width, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
/* 2803 */     long __functionAddress = (GL.getICD()).glTextureImage2DEXT;
/* 2804 */     if (Checks.CHECKS) {
/* 2805 */       Checks.check(__functionAddress);
/*      */     }
/* 2807 */     JNI.callPV(texture, target, level, internalformat, width, height, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
/* 2812 */     long __functionAddress = (GL.getICD()).glTextureImage2DEXT;
/* 2813 */     if (Checks.CHECKS) {
/* 2814 */       Checks.check(__functionAddress);
/*      */     }
/* 2816 */     JNI.callPV(texture, target, level, internalformat, width, height, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
/* 2821 */     long __functionAddress = (GL.getICD()).glTextureImage2DEXT;
/* 2822 */     if (Checks.CHECKS) {
/* 2823 */       Checks.check(__functionAddress);
/*      */     }
/* 2825 */     JNI.callPV(texture, target, level, internalformat, width, height, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") double[] pixels) {
/* 2830 */     long __functionAddress = (GL.getICD()).glTextureImage2DEXT;
/* 2831 */     if (Checks.CHECKS) {
/* 2832 */       Checks.check(__functionAddress);
/*      */     }
/* 2834 */     JNI.callPV(texture, target, level, internalformat, width, height, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/* 2839 */     long __functionAddress = (GL.getICD()).glTextureSubImage1DEXT;
/* 2840 */     if (Checks.CHECKS) {
/* 2841 */       Checks.check(__functionAddress);
/*      */     }
/* 2843 */     JNI.callPV(texture, target, level, xoffset, width, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/* 2848 */     long __functionAddress = (GL.getICD()).glTextureSubImage1DEXT;
/* 2849 */     if (Checks.CHECKS) {
/* 2850 */       Checks.check(__functionAddress);
/*      */     }
/* 2852 */     JNI.callPV(texture, target, level, xoffset, width, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/* 2857 */     long __functionAddress = (GL.getICD()).glTextureSubImage1DEXT;
/* 2858 */     if (Checks.CHECKS) {
/* 2859 */       Checks.check(__functionAddress);
/*      */     }
/* 2861 */     JNI.callPV(texture, target, level, xoffset, width, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage1DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") double[] pixels) {
/* 2866 */     long __functionAddress = (GL.getICD()).glTextureSubImage1DEXT;
/* 2867 */     if (Checks.CHECKS) {
/* 2868 */       Checks.check(__functionAddress);
/*      */     }
/* 2870 */     JNI.callPV(texture, target, level, xoffset, width, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/* 2875 */     long __functionAddress = (GL.getICD()).glTextureSubImage2DEXT;
/* 2876 */     if (Checks.CHECKS) {
/* 2877 */       Checks.check(__functionAddress);
/*      */     }
/* 2879 */     JNI.callPV(texture, target, level, xoffset, yoffset, width, height, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/* 2884 */     long __functionAddress = (GL.getICD()).glTextureSubImage2DEXT;
/* 2885 */     if (Checks.CHECKS) {
/* 2886 */       Checks.check(__functionAddress);
/*      */     }
/* 2888 */     JNI.callPV(texture, target, level, xoffset, yoffset, width, height, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/* 2893 */     long __functionAddress = (GL.getICD()).glTextureSubImage2DEXT;
/* 2894 */     if (Checks.CHECKS) {
/* 2895 */       Checks.check(__functionAddress);
/*      */     }
/* 2897 */     JNI.callPV(texture, target, level, xoffset, yoffset, width, height, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage2DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") double[] pixels) {
/* 2902 */     long __functionAddress = (GL.getICD()).glTextureSubImage2DEXT;
/* 2903 */     if (Checks.CHECKS) {
/* 2904 */       Checks.check(__functionAddress);
/*      */     }
/* 2906 */     JNI.callPV(texture, target, level, xoffset, yoffset, width, height, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") short[] pixels) {
/* 2911 */     long __functionAddress = (GL.getICD()).glGetTextureImageEXT;
/* 2912 */     if (Checks.CHECKS) {
/* 2913 */       Checks.check(__functionAddress);
/*      */     }
/* 2915 */     JNI.callPV(texture, target, level, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") int[] pixels) {
/* 2920 */     long __functionAddress = (GL.getICD()).glGetTextureImageEXT;
/* 2921 */     if (Checks.CHECKS) {
/* 2922 */       Checks.check(__functionAddress);
/*      */     }
/* 2924 */     JNI.callPV(texture, target, level, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") float[] pixels) {
/* 2929 */     long __functionAddress = (GL.getICD()).glGetTextureImageEXT;
/* 2930 */     if (Checks.CHECKS) {
/* 2931 */       Checks.check(__functionAddress);
/*      */     }
/* 2933 */     JNI.callPV(texture, target, level, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureImageEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") double[] pixels) {
/* 2938 */     long __functionAddress = (GL.getICD()).glGetTextureImageEXT;
/* 2939 */     if (Checks.CHECKS) {
/* 2940 */       Checks.check(__functionAddress);
/*      */     }
/* 2942 */     JNI.callPV(texture, target, level, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureParameterfvEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 2947 */     long __functionAddress = (GL.getICD()).glGetTextureParameterfvEXT;
/* 2948 */     if (Checks.CHECKS) {
/* 2949 */       Checks.check(__functionAddress);
/* 2950 */       Checks.check(params, 1);
/*      */     } 
/* 2952 */     JNI.callPV(texture, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureParameterivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 2957 */     long __functionAddress = (GL.getICD()).glGetTextureParameterivEXT;
/* 2958 */     if (Checks.CHECKS) {
/* 2959 */       Checks.check(__functionAddress);
/* 2960 */       Checks.check(params, 1);
/*      */     } 
/* 2962 */     JNI.callPV(texture, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureLevelParameterfvEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 2967 */     long __functionAddress = (GL.getICD()).glGetTextureLevelParameterfvEXT;
/* 2968 */     if (Checks.CHECKS) {
/* 2969 */       Checks.check(__functionAddress);
/* 2970 */       Checks.check(params, 1);
/*      */     } 
/* 2972 */     JNI.callPV(texture, target, level, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureLevelParameterivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 2977 */     long __functionAddress = (GL.getICD()).glGetTextureLevelParameterivEXT;
/* 2978 */     if (Checks.CHECKS) {
/* 2979 */       Checks.check(__functionAddress);
/* 2980 */       Checks.check(params, 1);
/*      */     } 
/* 2982 */     JNI.callPV(texture, target, level, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
/* 2987 */     long __functionAddress = (GL.getICD()).glTextureImage3DEXT;
/* 2988 */     if (Checks.CHECKS) {
/* 2989 */       Checks.check(__functionAddress);
/*      */     }
/* 2991 */     JNI.callPV(texture, target, level, internalformat, width, height, depth, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
/* 2996 */     long __functionAddress = (GL.getICD()).glTextureImage3DEXT;
/* 2997 */     if (Checks.CHECKS) {
/* 2998 */       Checks.check(__functionAddress);
/*      */     }
/* 3000 */     JNI.callPV(texture, target, level, internalformat, width, height, depth, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
/* 3005 */     long __functionAddress = (GL.getICD()).glTextureImage3DEXT;
/* 3006 */     if (Checks.CHECKS) {
/* 3007 */       Checks.check(__functionAddress);
/*      */     }
/* 3009 */     JNI.callPV(texture, target, level, internalformat, width, height, depth, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") double[] pixels) {
/* 3014 */     long __functionAddress = (GL.getICD()).glTextureImage3DEXT;
/* 3015 */     if (Checks.CHECKS) {
/* 3016 */       Checks.check(__functionAddress);
/*      */     }
/* 3018 */     JNI.callPV(texture, target, level, internalformat, width, height, depth, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/* 3023 */     long __functionAddress = (GL.getICD()).glTextureSubImage3DEXT;
/* 3024 */     if (Checks.CHECKS) {
/* 3025 */       Checks.check(__functionAddress);
/*      */     }
/* 3027 */     JNI.callPV(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/* 3032 */     long __functionAddress = (GL.getICD()).glTextureSubImage3DEXT;
/* 3033 */     if (Checks.CHECKS) {
/* 3034 */       Checks.check(__functionAddress);
/*      */     }
/* 3036 */     JNI.callPV(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/* 3041 */     long __functionAddress = (GL.getICD()).glTextureSubImage3DEXT;
/* 3042 */     if (Checks.CHECKS) {
/* 3043 */       Checks.check(__functionAddress);
/*      */     }
/* 3045 */     JNI.callPV(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureSubImage3DEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") double[] pixels) {
/* 3050 */     long __functionAddress = (GL.getICD()).glTextureSubImage3DEXT;
/* 3051 */     if (Checks.CHECKS) {
/* 3052 */       Checks.check(__functionAddress);
/*      */     }
/* 3054 */     JNI.callPV(texture, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoordPointerEXT(@NativeType("GLenum") int texunit, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") short[] pointer) {
/* 3059 */     long __functionAddress = (GL.getICD()).glMultiTexCoordPointerEXT;
/* 3060 */     if (Checks.CHECKS) {
/* 3061 */       Checks.check(__functionAddress);
/*      */     }
/* 3063 */     JNI.callPV(texunit, size, type, stride, pointer, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoordPointerEXT(@NativeType("GLenum") int texunit, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") int[] pointer) {
/* 3068 */     long __functionAddress = (GL.getICD()).glMultiTexCoordPointerEXT;
/* 3069 */     if (Checks.CHECKS) {
/* 3070 */       Checks.check(__functionAddress);
/*      */     }
/* 3072 */     JNI.callPV(texunit, size, type, stride, pointer, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexCoordPointerEXT(@NativeType("GLenum") int texunit, @NativeType("GLint") int size, @NativeType("GLenum") int type, @NativeType("GLsizei") int stride, @NativeType("void const *") float[] pointer) {
/* 3077 */     long __functionAddress = (GL.getICD()).glMultiTexCoordPointerEXT;
/* 3078 */     if (Checks.CHECKS) {
/* 3079 */       Checks.check(__functionAddress);
/*      */     }
/* 3081 */     JNI.callPV(texunit, size, type, stride, pointer, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexEnvfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/* 3086 */     long __functionAddress = (GL.getICD()).glMultiTexEnvfvEXT;
/* 3087 */     if (Checks.CHECKS) {
/* 3088 */       Checks.check(__functionAddress);
/* 3089 */       Checks.check(params, 4);
/*      */     } 
/* 3091 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexEnvivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 3096 */     long __functionAddress = (GL.getICD()).glMultiTexEnvivEXT;
/* 3097 */     if (Checks.CHECKS) {
/* 3098 */       Checks.check(__functionAddress);
/* 3099 */       Checks.check(params, 4);
/*      */     } 
/* 3101 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexGendvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble const *") double[] params) {
/* 3106 */     long __functionAddress = (GL.getICD()).glMultiTexGendvEXT;
/* 3107 */     if (Checks.CHECKS) {
/* 3108 */       Checks.check(__functionAddress);
/* 3109 */       Checks.check(params, 4);
/*      */     } 
/* 3111 */     JNI.callPV(texunit, coord, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexGenfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] params) {
/* 3116 */     long __functionAddress = (GL.getICD()).glMultiTexGenfvEXT;
/* 3117 */     if (Checks.CHECKS) {
/* 3118 */       Checks.check(__functionAddress);
/* 3119 */       Checks.check(params, 4);
/*      */     } 
/* 3121 */     JNI.callPV(texunit, coord, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexGenivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 3126 */     long __functionAddress = (GL.getICD()).glMultiTexGenivEXT;
/* 3127 */     if (Checks.CHECKS) {
/* 3128 */       Checks.check(__functionAddress);
/* 3129 */       Checks.check(params, 4);
/*      */     } 
/* 3131 */     JNI.callPV(texunit, coord, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexEnvfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 3136 */     long __functionAddress = (GL.getICD()).glGetMultiTexEnvfvEXT;
/* 3137 */     if (Checks.CHECKS) {
/* 3138 */       Checks.check(__functionAddress);
/* 3139 */       Checks.check(params, 1);
/*      */     } 
/* 3141 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexEnvivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 3146 */     long __functionAddress = (GL.getICD()).glGetMultiTexEnvivEXT;
/* 3147 */     if (Checks.CHECKS) {
/* 3148 */       Checks.check(__functionAddress);
/* 3149 */       Checks.check(params, 1);
/*      */     } 
/* 3151 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexGendvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLdouble *") double[] params) {
/* 3156 */     long __functionAddress = (GL.getICD()).glGetMultiTexGendvEXT;
/* 3157 */     if (Checks.CHECKS) {
/* 3158 */       Checks.check(__functionAddress);
/* 3159 */       Checks.check(params, 1);
/*      */     } 
/* 3161 */     JNI.callPV(texunit, coord, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexGenfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 3166 */     long __functionAddress = (GL.getICD()).glGetMultiTexGenfvEXT;
/* 3167 */     if (Checks.CHECKS) {
/* 3168 */       Checks.check(__functionAddress);
/* 3169 */       Checks.check(params, 1);
/*      */     } 
/* 3171 */     JNI.callPV(texunit, coord, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexGenivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int coord, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 3176 */     long __functionAddress = (GL.getICD()).glGetMultiTexGenivEXT;
/* 3177 */     if (Checks.CHECKS) {
/* 3178 */       Checks.check(__functionAddress);
/* 3179 */       Checks.check(params, 1);
/*      */     } 
/* 3181 */     JNI.callPV(texunit, coord, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexParameterivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] param) {
/* 3186 */     long __functionAddress = (GL.getICD()).glMultiTexParameterivEXT;
/* 3187 */     if (Checks.CHECKS) {
/* 3188 */       Checks.check(__functionAddress);
/* 3189 */       Checks.check(param, 4);
/*      */     } 
/* 3191 */     JNI.callPV(texunit, target, pname, param, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexParameterfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat const *") float[] param) {
/* 3196 */     long __functionAddress = (GL.getICD()).glMultiTexParameterfvEXT;
/* 3197 */     if (Checks.CHECKS) {
/* 3198 */       Checks.check(__functionAddress);
/* 3199 */       Checks.check(param, 4);
/*      */     } 
/* 3201 */     JNI.callPV(texunit, target, pname, param, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
/* 3206 */     long __functionAddress = (GL.getICD()).glMultiTexImage1DEXT;
/* 3207 */     if (Checks.CHECKS) {
/* 3208 */       Checks.check(__functionAddress);
/*      */     }
/* 3210 */     JNI.callPV(texunit, target, level, internalformat, width, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
/* 3215 */     long __functionAddress = (GL.getICD()).glMultiTexImage1DEXT;
/* 3216 */     if (Checks.CHECKS) {
/* 3217 */       Checks.check(__functionAddress);
/*      */     }
/* 3219 */     JNI.callPV(texunit, target, level, internalformat, width, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
/* 3224 */     long __functionAddress = (GL.getICD()).glMultiTexImage1DEXT;
/* 3225 */     if (Checks.CHECKS) {
/* 3226 */       Checks.check(__functionAddress);
/*      */     }
/* 3228 */     JNI.callPV(texunit, target, level, internalformat, width, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") double[] pixels) {
/* 3233 */     long __functionAddress = (GL.getICD()).glMultiTexImage1DEXT;
/* 3234 */     if (Checks.CHECKS) {
/* 3235 */       Checks.check(__functionAddress);
/*      */     }
/* 3237 */     JNI.callPV(texunit, target, level, internalformat, width, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
/* 3242 */     long __functionAddress = (GL.getICD()).glMultiTexImage2DEXT;
/* 3243 */     if (Checks.CHECKS) {
/* 3244 */       Checks.check(__functionAddress);
/*      */     }
/* 3246 */     JNI.callPV(texunit, target, level, internalformat, width, height, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
/* 3251 */     long __functionAddress = (GL.getICD()).glMultiTexImage2DEXT;
/* 3252 */     if (Checks.CHECKS) {
/* 3253 */       Checks.check(__functionAddress);
/*      */     }
/* 3255 */     JNI.callPV(texunit, target, level, internalformat, width, height, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
/* 3260 */     long __functionAddress = (GL.getICD()).glMultiTexImage2DEXT;
/* 3261 */     if (Checks.CHECKS) {
/* 3262 */       Checks.check(__functionAddress);
/*      */     }
/* 3264 */     JNI.callPV(texunit, target, level, internalformat, width, height, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") double[] pixels) {
/* 3269 */     long __functionAddress = (GL.getICD()).glMultiTexImage2DEXT;
/* 3270 */     if (Checks.CHECKS) {
/* 3271 */       Checks.check(__functionAddress);
/*      */     }
/* 3273 */     JNI.callPV(texunit, target, level, internalformat, width, height, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/* 3278 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage1DEXT;
/* 3279 */     if (Checks.CHECKS) {
/* 3280 */       Checks.check(__functionAddress);
/*      */     }
/* 3282 */     JNI.callPV(texunit, target, level, xoffset, width, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/* 3287 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage1DEXT;
/* 3288 */     if (Checks.CHECKS) {
/* 3289 */       Checks.check(__functionAddress);
/*      */     }
/* 3291 */     JNI.callPV(texunit, target, level, xoffset, width, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/* 3296 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage1DEXT;
/* 3297 */     if (Checks.CHECKS) {
/* 3298 */       Checks.check(__functionAddress);
/*      */     }
/* 3300 */     JNI.callPV(texunit, target, level, xoffset, width, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage1DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLsizei") int width, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") double[] pixels) {
/* 3305 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage1DEXT;
/* 3306 */     if (Checks.CHECKS) {
/* 3307 */       Checks.check(__functionAddress);
/*      */     }
/* 3309 */     JNI.callPV(texunit, target, level, xoffset, width, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/* 3314 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage2DEXT;
/* 3315 */     if (Checks.CHECKS) {
/* 3316 */       Checks.check(__functionAddress);
/*      */     }
/* 3318 */     JNI.callPV(texunit, target, level, xoffset, yoffset, width, height, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/* 3323 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage2DEXT;
/* 3324 */     if (Checks.CHECKS) {
/* 3325 */       Checks.check(__functionAddress);
/*      */     }
/* 3327 */     JNI.callPV(texunit, target, level, xoffset, yoffset, width, height, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/* 3332 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage2DEXT;
/* 3333 */     if (Checks.CHECKS) {
/* 3334 */       Checks.check(__functionAddress);
/*      */     }
/* 3336 */     JNI.callPV(texunit, target, level, xoffset, yoffset, width, height, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage2DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") double[] pixels) {
/* 3341 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage2DEXT;
/* 3342 */     if (Checks.CHECKS) {
/* 3343 */       Checks.check(__functionAddress);
/*      */     }
/* 3345 */     JNI.callPV(texunit, target, level, xoffset, yoffset, width, height, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") short[] pixels) {
/* 3350 */     long __functionAddress = (GL.getICD()).glGetMultiTexImageEXT;
/* 3351 */     if (Checks.CHECKS) {
/* 3352 */       Checks.check(__functionAddress);
/*      */     }
/* 3354 */     JNI.callPV(texunit, target, level, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") int[] pixels) {
/* 3359 */     long __functionAddress = (GL.getICD()).glGetMultiTexImageEXT;
/* 3360 */     if (Checks.CHECKS) {
/* 3361 */       Checks.check(__functionAddress);
/*      */     }
/* 3363 */     JNI.callPV(texunit, target, level, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") float[] pixels) {
/* 3368 */     long __functionAddress = (GL.getICD()).glGetMultiTexImageEXT;
/* 3369 */     if (Checks.CHECKS) {
/* 3370 */       Checks.check(__functionAddress);
/*      */     }
/* 3372 */     JNI.callPV(texunit, target, level, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexImageEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") double[] pixels) {
/* 3377 */     long __functionAddress = (GL.getICD()).glGetMultiTexImageEXT;
/* 3378 */     if (Checks.CHECKS) {
/* 3379 */       Checks.check(__functionAddress);
/*      */     }
/* 3381 */     JNI.callPV(texunit, target, level, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexParameterfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 3386 */     long __functionAddress = (GL.getICD()).glGetMultiTexParameterfvEXT;
/* 3387 */     if (Checks.CHECKS) {
/* 3388 */       Checks.check(__functionAddress);
/* 3389 */       Checks.check(params, 1);
/*      */     } 
/* 3391 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexParameterivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 3396 */     long __functionAddress = (GL.getICD()).glGetMultiTexParameterivEXT;
/* 3397 */     if (Checks.CHECKS) {
/* 3398 */       Checks.check(__functionAddress);
/* 3399 */       Checks.check(params, 1);
/*      */     } 
/* 3401 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexLevelParameterfvEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
/* 3406 */     long __functionAddress = (GL.getICD()).glGetMultiTexLevelParameterfvEXT;
/* 3407 */     if (Checks.CHECKS) {
/* 3408 */       Checks.check(__functionAddress);
/* 3409 */       Checks.check(params, 1);
/*      */     } 
/* 3411 */     JNI.callPV(texunit, target, level, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexLevelParameterivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 3416 */     long __functionAddress = (GL.getICD()).glGetMultiTexLevelParameterivEXT;
/* 3417 */     if (Checks.CHECKS) {
/* 3418 */       Checks.check(__functionAddress);
/* 3419 */       Checks.check(params, 1);
/*      */     } 
/* 3421 */     JNI.callPV(texunit, target, level, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") short[] pixels) {
/* 3426 */     long __functionAddress = (GL.getICD()).glMultiTexImage3DEXT;
/* 3427 */     if (Checks.CHECKS) {
/* 3428 */       Checks.check(__functionAddress);
/*      */     }
/* 3430 */     JNI.callPV(texunit, target, level, internalformat, width, height, depth, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") int[] pixels) {
/* 3435 */     long __functionAddress = (GL.getICD()).glMultiTexImage3DEXT;
/* 3436 */     if (Checks.CHECKS) {
/* 3437 */       Checks.check(__functionAddress);
/*      */     }
/* 3439 */     JNI.callPV(texunit, target, level, internalformat, width, height, depth, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") float[] pixels) {
/* 3444 */     long __functionAddress = (GL.getICD()).glMultiTexImage3DEXT;
/* 3445 */     if (Checks.CHECKS) {
/* 3446 */       Checks.check(__functionAddress);
/*      */     }
/* 3448 */     JNI.callPV(texunit, target, level, internalformat, width, height, depth, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int internalformat, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLint") int border, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @Nullable @NativeType("void const *") double[] pixels) {
/* 3453 */     long __functionAddress = (GL.getICD()).glMultiTexImage3DEXT;
/* 3454 */     if (Checks.CHECKS) {
/* 3455 */       Checks.check(__functionAddress);
/*      */     }
/* 3457 */     JNI.callPV(texunit, target, level, internalformat, width, height, depth, border, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") short[] pixels) {
/* 3462 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage3DEXT;
/* 3463 */     if (Checks.CHECKS) {
/* 3464 */       Checks.check(__functionAddress);
/*      */     }
/* 3466 */     JNI.callPV(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") int[] pixels) {
/* 3471 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage3DEXT;
/* 3472 */     if (Checks.CHECKS) {
/* 3473 */       Checks.check(__functionAddress);
/*      */     }
/* 3475 */     JNI.callPV(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") float[] pixels) {
/* 3480 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage3DEXT;
/* 3481 */     if (Checks.CHECKS) {
/* 3482 */       Checks.check(__functionAddress);
/*      */     }
/* 3484 */     JNI.callPV(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexSubImage3DEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLint") int xoffset, @NativeType("GLint") int yoffset, @NativeType("GLint") int zoffset, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void const *") double[] pixels) {
/* 3489 */     long __functionAddress = (GL.getICD()).glMultiTexSubImage3DEXT;
/* 3490 */     if (Checks.CHECKS) {
/* 3491 */       Checks.check(__functionAddress);
/*      */     }
/* 3493 */     JNI.callPV(texunit, target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetFloatIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") float[] params) {
/* 3498 */     long __functionAddress = (GL.getICD()).glGetFloatIndexedvEXT;
/* 3499 */     if (Checks.CHECKS) {
/* 3500 */       Checks.check(__functionAddress);
/* 3501 */       Checks.check(params, 1);
/*      */     } 
/* 3503 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetDoubleIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") double[] params) {
/* 3508 */     long __functionAddress = (GL.getICD()).glGetDoubleIndexedvEXT;
/* 3509 */     if (Checks.CHECKS) {
/* 3510 */       Checks.check(__functionAddress);
/* 3511 */       Checks.check(params, 1);
/*      */     } 
/* 3513 */     JNI.callPV(target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetFloati_vEXT(@NativeType("GLenum") int pname, @NativeType("GLuint") int index, @NativeType("GLfloat *") float[] params) {
/* 3518 */     long __functionAddress = (GL.getICD()).glGetFloati_vEXT;
/* 3519 */     if (Checks.CHECKS) {
/* 3520 */       Checks.check(__functionAddress);
/* 3521 */       Checks.check(params, 1);
/*      */     } 
/* 3523 */     JNI.callPV(pname, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetDoublei_vEXT(@NativeType("GLenum") int pname, @NativeType("GLuint") int index, @NativeType("GLdouble *") double[] params) {
/* 3528 */     long __functionAddress = (GL.getICD()).glGetDoublei_vEXT;
/* 3529 */     if (Checks.CHECKS) {
/* 3530 */       Checks.check(__functionAddress);
/* 3531 */       Checks.check(params, 1);
/*      */     } 
/* 3533 */     JNI.callPV(pname, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetIntegerIndexedvEXT(@NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") int[] data) {
/* 3538 */     EXTDrawBuffers2.glGetIntegerIndexedvEXT(target, index, data);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameter4dvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble const *") double[] params) {
/* 3543 */     long __functionAddress = (GL.getICD()).glNamedProgramLocalParameter4dvEXT;
/* 3544 */     if (Checks.CHECKS) {
/* 3545 */       Checks.check(__functionAddress);
/* 3546 */       Checks.check(params, 4);
/*      */     } 
/* 3548 */     JNI.callPV(program, target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameter4fvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] params) {
/* 3553 */     long __functionAddress = (GL.getICD()).glNamedProgramLocalParameter4fvEXT;
/* 3554 */     if (Checks.CHECKS) {
/* 3555 */       Checks.check(__functionAddress);
/* 3556 */       Checks.check(params, 4);
/*      */     } 
/* 3558 */     JNI.callPV(program, target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramLocalParameterdvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLdouble *") double[] params) {
/* 3563 */     long __functionAddress = (GL.getICD()).glGetNamedProgramLocalParameterdvEXT;
/* 3564 */     if (Checks.CHECKS) {
/* 3565 */       Checks.check(__functionAddress);
/* 3566 */       Checks.check(params, 4);
/*      */     } 
/* 3568 */     JNI.callPV(program, target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramLocalParameterfvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat *") float[] params) {
/* 3573 */     long __functionAddress = (GL.getICD()).glGetNamedProgramLocalParameterfvEXT;
/* 3574 */     if (Checks.CHECKS) {
/* 3575 */       Checks.check(__functionAddress);
/* 3576 */       Checks.check(params, 4);
/*      */     } 
/* 3578 */     JNI.callPV(program, target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 3583 */     long __functionAddress = (GL.getICD()).glGetNamedProgramivEXT;
/* 3584 */     if (Checks.CHECKS) {
/* 3585 */       Checks.check(__functionAddress);
/* 3586 */       Checks.check(params, 1);
/*      */     } 
/* 3588 */     JNI.callPV(program, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixLoadTransposefEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 3593 */     long __functionAddress = (GL.getICD()).glMatrixLoadTransposefEXT;
/* 3594 */     if (Checks.CHECKS) {
/* 3595 */       Checks.check(__functionAddress);
/* 3596 */       Checks.check(m, 16);
/*      */     } 
/* 3598 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixLoadTransposedEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLdouble const *") double[] m) {
/* 3603 */     long __functionAddress = (GL.getICD()).glMatrixLoadTransposedEXT;
/* 3604 */     if (Checks.CHECKS) {
/* 3605 */       Checks.check(__functionAddress);
/* 3606 */       Checks.check(m, 16);
/*      */     } 
/* 3608 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixMultTransposefEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLfloat const *") float[] m) {
/* 3613 */     long __functionAddress = (GL.getICD()).glMatrixMultTransposefEXT;
/* 3614 */     if (Checks.CHECKS) {
/* 3615 */       Checks.check(__functionAddress);
/* 3616 */       Checks.check(m, 16);
/*      */     } 
/* 3618 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMatrixMultTransposedEXT(@NativeType("GLenum") int matrixMode, @NativeType("GLdouble const *") double[] m) {
/* 3623 */     long __functionAddress = (GL.getICD()).glMatrixMultTransposedEXT;
/* 3624 */     if (Checks.CHECKS) {
/* 3625 */       Checks.check(__functionAddress);
/* 3626 */       Checks.check(m, 16);
/*      */     } 
/* 3628 */     JNI.callPV(matrixMode, m, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") short[] data, @NativeType("GLenum") int usage) {
/* 3633 */     long __functionAddress = (GL.getICD()).glNamedBufferDataEXT;
/* 3634 */     if (Checks.CHECKS) {
/* 3635 */       Checks.check(__functionAddress);
/*      */     }
/* 3637 */     JNI.callPPV(buffer, Integer.toUnsignedLong(data.length) << 1L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") int[] data, @NativeType("GLenum") int usage) {
/* 3642 */     long __functionAddress = (GL.getICD()).glNamedBufferDataEXT;
/* 3643 */     if (Checks.CHECKS) {
/* 3644 */       Checks.check(__functionAddress);
/*      */     }
/* 3646 */     JNI.callPPV(buffer, Integer.toUnsignedLong(data.length) << 2L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") float[] data, @NativeType("GLenum") int usage) {
/* 3651 */     long __functionAddress = (GL.getICD()).glNamedBufferDataEXT;
/* 3652 */     if (Checks.CHECKS) {
/* 3653 */       Checks.check(__functionAddress);
/*      */     }
/* 3655 */     JNI.callPPV(buffer, Integer.toUnsignedLong(data.length) << 2L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedBufferDataEXT(@NativeType("GLuint") int buffer, @NativeType("void const *") double[] data, @NativeType("GLenum") int usage) {
/* 3660 */     long __functionAddress = (GL.getICD()).glNamedBufferDataEXT;
/* 3661 */     if (Checks.CHECKS) {
/* 3662 */       Checks.check(__functionAddress);
/*      */     }
/* 3664 */     JNI.callPPV(buffer, Integer.toUnsignedLong(data.length) << 3L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") short[] data) {
/* 3669 */     long __functionAddress = (GL.getICD()).glNamedBufferSubDataEXT;
/* 3670 */     if (Checks.CHECKS) {
/* 3671 */       Checks.check(__functionAddress);
/*      */     }
/* 3673 */     JNI.callPPPV(buffer, offset, Integer.toUnsignedLong(data.length) << 1L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") int[] data) {
/* 3678 */     long __functionAddress = (GL.getICD()).glNamedBufferSubDataEXT;
/* 3679 */     if (Checks.CHECKS) {
/* 3680 */       Checks.check(__functionAddress);
/*      */     }
/* 3682 */     JNI.callPPPV(buffer, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") float[] data) {
/* 3687 */     long __functionAddress = (GL.getICD()).glNamedBufferSubDataEXT;
/* 3688 */     if (Checks.CHECKS) {
/* 3689 */       Checks.check(__functionAddress);
/*      */     }
/* 3691 */     JNI.callPPPV(buffer, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void const *") double[] data) {
/* 3696 */     long __functionAddress = (GL.getICD()).glNamedBufferSubDataEXT;
/* 3697 */     if (Checks.CHECKS) {
/* 3698 */       Checks.check(__functionAddress);
/*      */     }
/* 3700 */     JNI.callPPPV(buffer, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedBufferParameterivEXT(@NativeType("GLuint") int buffer, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 3705 */     long __functionAddress = (GL.getICD()).glGetNamedBufferParameterivEXT;
/* 3706 */     if (Checks.CHECKS) {
/* 3707 */       Checks.check(__functionAddress);
/* 3708 */       Checks.check(params, 1);
/*      */     } 
/* 3710 */     JNI.callPV(buffer, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") short[] data) {
/* 3715 */     long __functionAddress = (GL.getICD()).glGetNamedBufferSubDataEXT;
/* 3716 */     if (Checks.CHECKS) {
/* 3717 */       Checks.check(__functionAddress);
/*      */     }
/* 3719 */     JNI.callPPPV(buffer, offset, Integer.toUnsignedLong(data.length) << 1L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") int[] data) {
/* 3724 */     long __functionAddress = (GL.getICD()).glGetNamedBufferSubDataEXT;
/* 3725 */     if (Checks.CHECKS) {
/* 3726 */       Checks.check(__functionAddress);
/*      */     }
/* 3728 */     JNI.callPPPV(buffer, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") float[] data) {
/* 3733 */     long __functionAddress = (GL.getICD()).glGetNamedBufferSubDataEXT;
/* 3734 */     if (Checks.CHECKS) {
/* 3735 */       Checks.check(__functionAddress);
/*      */     }
/* 3737 */     JNI.callPPPV(buffer, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedBufferSubDataEXT(@NativeType("GLuint") int buffer, @NativeType("GLintptr") long offset, @NativeType("void *") double[] data) {
/* 3742 */     long __functionAddress = (GL.getICD()).glGetNamedBufferSubDataEXT;
/* 3743 */     if (Checks.CHECKS) {
/* 3744 */       Checks.check(__functionAddress);
/*      */     }
/* 3746 */     JNI.callPPPV(buffer, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform1fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 3751 */     long __functionAddress = (GL.getICD()).glProgramUniform1fvEXT;
/* 3752 */     if (Checks.CHECKS) {
/* 3753 */       Checks.check(__functionAddress);
/*      */     }
/* 3755 */     JNI.callPV(program, location, value.length, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform2fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 3760 */     long __functionAddress = (GL.getICD()).glProgramUniform2fvEXT;
/* 3761 */     if (Checks.CHECKS) {
/* 3762 */       Checks.check(__functionAddress);
/*      */     }
/* 3764 */     JNI.callPV(program, location, value.length >> 1, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform3fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 3769 */     long __functionAddress = (GL.getICD()).glProgramUniform3fvEXT;
/* 3770 */     if (Checks.CHECKS) {
/* 3771 */       Checks.check(__functionAddress);
/*      */     }
/* 3773 */     JNI.callPV(program, location, value.length / 3, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform4fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat const *") float[] value) {
/* 3778 */     long __functionAddress = (GL.getICD()).glProgramUniform4fvEXT;
/* 3779 */     if (Checks.CHECKS) {
/* 3780 */       Checks.check(__functionAddress);
/*      */     }
/* 3782 */     JNI.callPV(program, location, value.length >> 2, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform1ivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 3787 */     long __functionAddress = (GL.getICD()).glProgramUniform1ivEXT;
/* 3788 */     if (Checks.CHECKS) {
/* 3789 */       Checks.check(__functionAddress);
/*      */     }
/* 3791 */     JNI.callPV(program, location, value.length, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform2ivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 3796 */     long __functionAddress = (GL.getICD()).glProgramUniform2ivEXT;
/* 3797 */     if (Checks.CHECKS) {
/* 3798 */       Checks.check(__functionAddress);
/*      */     }
/* 3800 */     JNI.callPV(program, location, value.length >> 1, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform3ivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 3805 */     long __functionAddress = (GL.getICD()).glProgramUniform3ivEXT;
/* 3806 */     if (Checks.CHECKS) {
/* 3807 */       Checks.check(__functionAddress);
/*      */     }
/* 3809 */     JNI.callPV(program, location, value.length / 3, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform4ivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint const *") int[] value) {
/* 3814 */     long __functionAddress = (GL.getICD()).glProgramUniform4ivEXT;
/* 3815 */     if (Checks.CHECKS) {
/* 3816 */       Checks.check(__functionAddress);
/*      */     }
/* 3818 */     JNI.callPV(program, location, value.length >> 2, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix2fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3823 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix2fvEXT;
/* 3824 */     if (Checks.CHECKS) {
/* 3825 */       Checks.check(__functionAddress);
/*      */     }
/* 3827 */     JNI.callPV(program, location, value.length >> 2, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix3fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3832 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix3fvEXT;
/* 3833 */     if (Checks.CHECKS) {
/* 3834 */       Checks.check(__functionAddress);
/*      */     }
/* 3836 */     JNI.callPV(program, location, value.length / 9, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix4fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3841 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix4fvEXT;
/* 3842 */     if (Checks.CHECKS) {
/* 3843 */       Checks.check(__functionAddress);
/*      */     }
/* 3845 */     JNI.callPV(program, location, value.length >> 4, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix2x3fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3850 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix2x3fvEXT;
/* 3851 */     if (Checks.CHECKS) {
/* 3852 */       Checks.check(__functionAddress);
/*      */     }
/* 3854 */     JNI.callPV(program, location, value.length / 6, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix3x2fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3859 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix3x2fvEXT;
/* 3860 */     if (Checks.CHECKS) {
/* 3861 */       Checks.check(__functionAddress);
/*      */     }
/* 3863 */     JNI.callPV(program, location, value.length / 6, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix2x4fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3868 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix2x4fvEXT;
/* 3869 */     if (Checks.CHECKS) {
/* 3870 */       Checks.check(__functionAddress);
/*      */     }
/* 3872 */     JNI.callPV(program, location, value.length >> 3, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix4x2fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3877 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix4x2fvEXT;
/* 3878 */     if (Checks.CHECKS) {
/* 3879 */       Checks.check(__functionAddress);
/*      */     }
/* 3881 */     JNI.callPV(program, location, value.length >> 3, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix3x4fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3886 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix3x4fvEXT;
/* 3887 */     if (Checks.CHECKS) {
/* 3888 */       Checks.check(__functionAddress);
/*      */     }
/* 3890 */     JNI.callPV(program, location, value.length / 12, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniformMatrix4x3fvEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] value) {
/* 3895 */     long __functionAddress = (GL.getICD()).glProgramUniformMatrix4x3fvEXT;
/* 3896 */     if (Checks.CHECKS) {
/* 3897 */       Checks.check(__functionAddress);
/*      */     }
/* 3899 */     JNI.callPV(program, location, value.length / 12, transpose, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureParameterIivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 3904 */     long __functionAddress = (GL.getICD()).glTextureParameterIivEXT;
/* 3905 */     if (Checks.CHECKS) {
/* 3906 */       Checks.check(__functionAddress);
/* 3907 */       Checks.check(params, 4);
/*      */     } 
/* 3909 */     JNI.callPV(texture, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glTextureParameterIuivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint const *") int[] params) {
/* 3914 */     long __functionAddress = (GL.getICD()).glTextureParameterIuivEXT;
/* 3915 */     if (Checks.CHECKS) {
/* 3916 */       Checks.check(__functionAddress);
/* 3917 */       Checks.check(params, 4);
/*      */     } 
/* 3919 */     JNI.callPV(texture, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureParameterIivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 3924 */     long __functionAddress = (GL.getICD()).glGetTextureParameterIivEXT;
/* 3925 */     if (Checks.CHECKS) {
/* 3926 */       Checks.check(__functionAddress);
/* 3927 */       Checks.check(params, 1);
/*      */     } 
/* 3929 */     JNI.callPV(texture, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetTextureParameterIuivEXT(@NativeType("GLuint") int texture, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/* 3934 */     long __functionAddress = (GL.getICD()).glGetTextureParameterIuivEXT;
/* 3935 */     if (Checks.CHECKS) {
/* 3936 */       Checks.check(__functionAddress);
/* 3937 */       Checks.check(params, 1);
/*      */     } 
/* 3939 */     JNI.callPV(texture, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexParameterIivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint const *") int[] params) {
/* 3944 */     long __functionAddress = (GL.getICD()).glMultiTexParameterIivEXT;
/* 3945 */     if (Checks.CHECKS) {
/* 3946 */       Checks.check(__functionAddress);
/* 3947 */       Checks.check(params, 4);
/*      */     } 
/* 3949 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glMultiTexParameterIuivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint const *") int[] params) {
/* 3954 */     long __functionAddress = (GL.getICD()).glMultiTexParameterIuivEXT;
/* 3955 */     if (Checks.CHECKS) {
/* 3956 */       Checks.check(__functionAddress);
/* 3957 */       Checks.check(params, 4);
/*      */     } 
/* 3959 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexParameterIivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 3964 */     long __functionAddress = (GL.getICD()).glGetMultiTexParameterIivEXT;
/* 3965 */     if (Checks.CHECKS) {
/* 3966 */       Checks.check(__functionAddress);
/* 3967 */       Checks.check(params, 1);
/*      */     } 
/* 3969 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetMultiTexParameterIuivEXT(@NativeType("GLenum") int texunit, @NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/* 3974 */     long __functionAddress = (GL.getICD()).glGetMultiTexParameterIuivEXT;
/* 3975 */     if (Checks.CHECKS) {
/* 3976 */       Checks.check(__functionAddress);
/* 3977 */       Checks.check(params, 1);
/*      */     } 
/* 3979 */     JNI.callPV(texunit, target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform1uivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint const *") int[] value) {
/* 3984 */     long __functionAddress = (GL.getICD()).glProgramUniform1uivEXT;
/* 3985 */     if (Checks.CHECKS) {
/* 3986 */       Checks.check(__functionAddress);
/*      */     }
/* 3988 */     JNI.callPV(program, location, value.length, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform2uivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint const *") int[] value) {
/* 3993 */     long __functionAddress = (GL.getICD()).glProgramUniform2uivEXT;
/* 3994 */     if (Checks.CHECKS) {
/* 3995 */       Checks.check(__functionAddress);
/*      */     }
/* 3997 */     JNI.callPV(program, location, value.length >> 1, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform3uivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint const *") int[] value) {
/* 4002 */     long __functionAddress = (GL.getICD()).glProgramUniform3uivEXT;
/* 4003 */     if (Checks.CHECKS) {
/* 4004 */       Checks.check(__functionAddress);
/*      */     }
/* 4006 */     JNI.callPV(program, location, value.length / 3, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glProgramUniform4uivEXT(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint const *") int[] value) {
/* 4011 */     long __functionAddress = (GL.getICD()).glProgramUniform4uivEXT;
/* 4012 */     if (Checks.CHECKS) {
/* 4013 */       Checks.check(__functionAddress);
/*      */     }
/* 4015 */     JNI.callPV(program, location, value.length >> 2, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameters4fvEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLfloat const *") float[] params) {
/* 4020 */     long __functionAddress = (GL.getICD()).glNamedProgramLocalParameters4fvEXT;
/* 4021 */     if (Checks.CHECKS) {
/* 4022 */       Checks.check(__functionAddress);
/*      */     }
/* 4024 */     JNI.callPV(program, target, index, params.length >> 2, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameterI4ivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint const *") int[] params) {
/* 4029 */     long __functionAddress = (GL.getICD()).glNamedProgramLocalParameterI4ivEXT;
/* 4030 */     if (Checks.CHECKS) {
/* 4031 */       Checks.check(__functionAddress);
/* 4032 */       Checks.check(params, 4);
/*      */     } 
/* 4034 */     JNI.callPV(program, target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParametersI4ivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint const *") int[] params) {
/* 4039 */     long __functionAddress = (GL.getICD()).glNamedProgramLocalParametersI4ivEXT;
/* 4040 */     if (Checks.CHECKS) {
/* 4041 */       Checks.check(__functionAddress);
/*      */     }
/* 4043 */     JNI.callPV(program, target, index, params.length >> 2, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParameterI4uivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLuint const *") int[] params) {
/* 4048 */     long __functionAddress = (GL.getICD()).glNamedProgramLocalParameterI4uivEXT;
/* 4049 */     if (Checks.CHECKS) {
/* 4050 */       Checks.check(__functionAddress);
/* 4051 */       Checks.check(params, 4);
/*      */     } 
/* 4053 */     JNI.callPV(program, target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glNamedProgramLocalParametersI4uivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLuint const *") int[] params) {
/* 4058 */     long __functionAddress = (GL.getICD()).glNamedProgramLocalParametersI4uivEXT;
/* 4059 */     if (Checks.CHECKS) {
/* 4060 */       Checks.check(__functionAddress);
/*      */     }
/* 4062 */     JNI.callPV(program, target, index, params.length >> 2, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramLocalParameterIivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLint *") int[] params) {
/* 4067 */     long __functionAddress = (GL.getICD()).glGetNamedProgramLocalParameterIivEXT;
/* 4068 */     if (Checks.CHECKS) {
/* 4069 */       Checks.check(__functionAddress);
/* 4070 */       Checks.check(params, 4);
/*      */     } 
/* 4072 */     JNI.callPV(program, target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedProgramLocalParameterIuivEXT(@NativeType("GLuint") int program, @NativeType("GLenum") int target, @NativeType("GLuint") int index, @NativeType("GLuint *") int[] params) {
/* 4077 */     long __functionAddress = (GL.getICD()).glGetNamedProgramLocalParameterIuivEXT;
/* 4078 */     if (Checks.CHECKS) {
/* 4079 */       Checks.check(__functionAddress);
/* 4080 */       Checks.check(params, 4);
/*      */     } 
/* 4082 */     JNI.callPV(program, target, index, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedRenderbufferParameterivEXT(@NativeType("GLuint") int renderbuffer, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 4087 */     long __functionAddress = (GL.getICD()).glGetNamedRenderbufferParameterivEXT;
/* 4088 */     if (Checks.CHECKS) {
/* 4089 */       Checks.check(__functionAddress);
/* 4090 */       Checks.check(params, 1);
/*      */     } 
/* 4092 */     JNI.callPV(renderbuffer, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetNamedFramebufferAttachmentParameterivEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int attachment, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 4097 */     long __functionAddress = (GL.getICD()).glGetNamedFramebufferAttachmentParameterivEXT;
/* 4098 */     if (Checks.CHECKS) {
/* 4099 */       Checks.check(__functionAddress);
/* 4100 */       Checks.check(params, 1);
/*      */     } 
/* 4102 */     JNI.callPV(framebuffer, attachment, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glFramebufferDrawBuffersEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum const *") int[] bufs) {
/* 4107 */     long __functionAddress = (GL.getICD()).glFramebufferDrawBuffersEXT;
/* 4108 */     if (Checks.CHECKS) {
/* 4109 */       Checks.check(__functionAddress);
/*      */     }
/* 4111 */     JNI.callPV(framebuffer, bufs.length, bufs, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetFramebufferParameterivEXT(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] param) {
/* 4116 */     long __functionAddress = (GL.getICD()).glGetFramebufferParameterivEXT;
/* 4117 */     if (Checks.CHECKS) {
/* 4118 */       Checks.check(__functionAddress);
/* 4119 */       Checks.check(param, 1);
/*      */     } 
/* 4121 */     JNI.callPV(framebuffer, pname, param, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetVertexArrayIntegervEXT(@NativeType("GLuint") int vaobj, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] param) {
/* 4126 */     long __functionAddress = (GL.getICD()).glGetVertexArrayIntegervEXT;
/* 4127 */     if (Checks.CHECKS) {
/* 4128 */       Checks.check(__functionAddress);
/* 4129 */       Checks.check(param, 1);
/*      */     } 
/* 4131 */     JNI.callPV(vaobj, pname, param, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void glGetVertexArrayIntegeri_vEXT(@NativeType("GLuint") int vaobj, @NativeType("GLuint") int index, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] param) {
/* 4136 */     long __functionAddress = (GL.getICD()).glGetVertexArrayIntegeri_vEXT;
/* 4137 */     if (Checks.CHECKS) {
/* 4138 */       Checks.check(__functionAddress);
/* 4139 */       Checks.check(param, 1);
/*      */     } 
/* 4141 */     JNI.callPV(vaobj, index, pname, param, __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void glClientAttribDefaultEXT(@NativeType("GLbitfield") int paramInt);
/*      */   
/*      */   public static native void glPushClientAttribDefaultEXT(@NativeType("GLbitfield") int paramInt);
/*      */   
/*      */   public static native void nglMatrixLoadfEXT(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixLoaddEXT(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixMultfEXT(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixMultdEXT(int paramInt, long paramLong);
/*      */   
/*      */   public static native void glMatrixLoadIdentityEXT(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void glMatrixRotatefEXT(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void glMatrixRotatedEXT(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*      */   
/*      */   public static native void glMatrixScalefEXT(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glMatrixScaledEXT(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*      */   
/*      */   public static native void glMatrixTranslatefEXT(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glMatrixTranslatedEXT(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*      */   
/*      */   public static native void glMatrixOrthoEXT(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4, @NativeType("GLdouble") double paramDouble5, @NativeType("GLdouble") double paramDouble6);
/*      */   
/*      */   public static native void glMatrixFrustumEXT(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4, @NativeType("GLdouble") double paramDouble5, @NativeType("GLdouble") double paramDouble6);
/*      */   
/*      */   public static native void glMatrixPushEXT(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void glMatrixPopEXT(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void glTextureParameteriEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void nglTextureParameterivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glTextureParameterfEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void nglTextureParameterfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglTextureImage1DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, long paramLong);
/*      */   
/*      */   public static native void nglTextureImage2DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, long paramLong);
/*      */   
/*      */   public static native void nglTextureSubImage1DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong);
/*      */   
/*      */   public static native void nglTextureSubImage2DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, long paramLong);
/*      */   
/*      */   public static native void glCopyTextureImage1DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLsizei") int paramInt7, @NativeType("GLint") int paramInt8);
/*      */   
/*      */   public static native void glCopyTextureImage2DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLsizei") int paramInt7, @NativeType("GLsizei") int paramInt8, @NativeType("GLint") int paramInt9);
/*      */   
/*      */   public static native void glCopyTextureSubImage1DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLsizei") int paramInt7);
/*      */   
/*      */   public static native void glCopyTextureSubImage2DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLint") int paramInt7, @NativeType("GLsizei") int paramInt8, @NativeType("GLsizei") int paramInt9);
/*      */   
/*      */   public static native void nglGetTextureImageEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, long paramLong);
/*      */   
/*      */   public static native void nglGetTextureParameterfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetTextureParameterivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetTextureLevelParameterfvEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetTextureLevelParameterivEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglTextureImage3DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, int paramInt10, long paramLong);
/*      */   
/*      */   public static native void nglTextureSubImage3DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, int paramInt10, int paramInt11, long paramLong);
/*      */   
/*      */   public static native void glCopyTextureSubImage3DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLint") int paramInt7, @NativeType("GLint") int paramInt8, @NativeType("GLsizei") int paramInt9, @NativeType("GLsizei") int paramInt10);
/*      */   
/*      */   public static native void glBindMultiTextureEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void nglMultiTexCoordPointerEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void glMultiTexEnvfEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void nglMultiTexEnvfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glMultiTexEnviEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void nglMultiTexEnvivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glMultiTexGendEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLdouble") double paramDouble);
/*      */   
/*      */   public static native void nglMultiTexGendvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glMultiTexGenfEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void nglMultiTexGenfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glMultiTexGeniEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void nglMultiTexGenivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexEnvfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexEnvivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexGendvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexGenfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexGenivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glMultiTexParameteriEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void nglMultiTexParameterivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glMultiTexParameterfEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void nglMultiTexParameterfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexImage1DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexImage2DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexSubImage1DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexSubImage2DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, long paramLong);
/*      */   
/*      */   public static native void glCopyMultiTexImage1DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLsizei") int paramInt7, @NativeType("GLint") int paramInt8);
/*      */   
/*      */   public static native void glCopyMultiTexImage2DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLsizei") int paramInt7, @NativeType("GLsizei") int paramInt8, @NativeType("GLint") int paramInt9);
/*      */   
/*      */   public static native void glCopyMultiTexSubImage1DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLsizei") int paramInt7);
/*      */   
/*      */   public static native void glCopyMultiTexSubImage2DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLint") int paramInt7, @NativeType("GLsizei") int paramInt8, @NativeType("GLsizei") int paramInt9);
/*      */   
/*      */   public static native void nglGetMultiTexImageEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexParameterfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexParameterivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexLevelParameterfvEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexLevelParameterivEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexImage3DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, int paramInt10, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexSubImage3DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, int paramInt10, int paramInt11, long paramLong);
/*      */   
/*      */   public static native void glCopyMultiTexSubImage3DEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLint") int paramInt7, @NativeType("GLint") int paramInt8, @NativeType("GLsizei") int paramInt9, @NativeType("GLsizei") int paramInt10);
/*      */   
/*      */   public static native void glEnableClientStateIndexedEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glDisableClientStateIndexedEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glEnableClientStateiEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glDisableClientStateiEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglGetFloatIndexedvEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetDoubleIndexedvEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetPointerIndexedvEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetFloati_vEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetDoublei_vEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetPointeri_vEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglNamedProgramStringEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void glNamedProgramLocalParameter4dEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*      */   
/*      */   public static native void nglNamedProgramLocalParameter4dvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glNamedProgramLocalParameter4fEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void nglNamedProgramLocalParameter4fvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetNamedProgramLocalParameterdvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetNamedProgramLocalParameterfvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetNamedProgramivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetNamedProgramStringEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglCompressedTextureImage3DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, long paramLong);
/*      */   
/*      */   public static native void nglCompressedTextureImage2DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, long paramLong);
/*      */   
/*      */   public static native void nglCompressedTextureImage1DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong);
/*      */   
/*      */   public static native void nglCompressedTextureSubImage3DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, int paramInt10, int paramInt11, long paramLong);
/*      */   
/*      */   public static native void nglCompressedTextureSubImage2DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, long paramLong);
/*      */   
/*      */   public static native void nglCompressedTextureSubImage1DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong);
/*      */   
/*      */   public static native void nglGetCompressedTextureImageEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglCompressedMultiTexImage3DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, long paramLong);
/*      */   
/*      */   public static native void nglCompressedMultiTexImage2DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, long paramLong);
/*      */   
/*      */   public static native void nglCompressedMultiTexImage1DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong);
/*      */   
/*      */   public static native void nglCompressedMultiTexSubImage3DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, int paramInt10, int paramInt11, long paramLong);
/*      */   
/*      */   public static native void nglCompressedMultiTexSubImage2DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, int paramInt9, long paramLong);
/*      */   
/*      */   public static native void nglCompressedMultiTexSubImage1DEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, long paramLong);
/*      */   
/*      */   public static native void nglGetCompressedMultiTexImageEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglMatrixLoadTransposefEXT(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixLoadTransposedEXT(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixMultTransposefEXT(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglMatrixMultTransposedEXT(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglNamedBufferDataEXT(int paramInt1, long paramLong1, long paramLong2, int paramInt2);
/*      */   
/*      */   public static native void nglNamedBufferSubDataEXT(int paramInt, long paramLong1, long paramLong2, long paramLong3);
/*      */   
/*      */   public static native long nglMapNamedBufferEXT(int paramInt1, int paramInt2);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glUnmapNamedBufferEXT(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void nglGetNamedBufferParameterivEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetNamedBufferSubDataEXT(int paramInt, long paramLong1, long paramLong2, long paramLong3);
/*      */   
/*      */   public static native void glProgramUniform1fEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLfloat") float paramFloat);
/*      */   
/*      */   public static native void glProgramUniform2fEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*      */   
/*      */   public static native void glProgramUniform3fEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*      */   
/*      */   public static native void glProgramUniform4fEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*      */   
/*      */   public static native void glProgramUniform1iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*      */   
/*      */   public static native void glProgramUniform2iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void glProgramUniform3iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*      */   
/*      */   public static native void glProgramUniform4iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6);
/*      */   
/*      */   public static native void nglProgramUniform1fvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform2fvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform3fvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform4fvEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform1ivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform2ivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform3ivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform4ivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix2fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix3fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix4fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix2x3fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix3x2fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix2x4fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix4x2fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix3x4fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniformMatrix4x3fvEXT(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean, long paramLong);
/*      */   
/*      */   public static native void glTextureBufferEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4);
/*      */   
/*      */   public static native void glMultiTexBufferEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4);
/*      */   
/*      */   public static native void nglTextureParameterIivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglTextureParameterIuivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetTextureParameterIivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetTextureParameterIuivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexParameterIivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglMultiTexParameterIuivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexParameterIivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetMultiTexParameterIuivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glProgramUniform1uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glProgramUniform2uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLuint") int paramInt4);
/*      */   
/*      */   public static native void glProgramUniform3uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLuint") int paramInt5);
/*      */   
/*      */   public static native void glProgramUniform4uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLuint") int paramInt5, @NativeType("GLuint") int paramInt6);
/*      */   
/*      */   public static native void nglProgramUniform1uivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform2uivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform3uivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglProgramUniform4uivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglNamedProgramLocalParameters4fvEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void glNamedProgramLocalParameterI4iEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6, @NativeType("GLint") int paramInt7);
/*      */   
/*      */   public static native void nglNamedProgramLocalParameterI4ivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglNamedProgramLocalParametersI4ivEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void glNamedProgramLocalParameterI4uiEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLuint") int paramInt5, @NativeType("GLuint") int paramInt6, @NativeType("GLuint") int paramInt7);
/*      */   
/*      */   public static native void nglNamedProgramLocalParameterI4uivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglNamedProgramLocalParametersI4uivEXT(int paramInt1, int paramInt2, int paramInt3, int paramInt4, long paramLong);
/*      */   
/*      */   public static native void nglGetNamedProgramLocalParameterIivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetNamedProgramLocalParameterIuivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glNamedRenderbufferStorageEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLsizei") int paramInt3, @NativeType("GLsizei") int paramInt4);
/*      */   
/*      */   public static native void nglGetNamedRenderbufferParameterivEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glNamedRenderbufferStorageMultisampleEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLsizei") int paramInt5);
/*      */   
/*      */   public static native void glNamedRenderbufferStorageMultisampleCoverageEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLsizei") int paramInt2, @NativeType("GLsizei") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLsizei") int paramInt6);
/*      */   
/*      */   @NativeType("GLenum")
/*      */   public static native int glCheckNamedFramebufferStatusEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void glNamedFramebufferTexture1DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLint") int paramInt5);
/*      */   
/*      */   public static native void glNamedFramebufferTexture2DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLint") int paramInt5);
/*      */   
/*      */   public static native void glNamedFramebufferTexture3DEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4, @NativeType("GLint") int paramInt5, @NativeType("GLint") int paramInt6);
/*      */   
/*      */   public static native void glNamedFramebufferRenderbufferEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLuint") int paramInt4);
/*      */   
/*      */   public static native void nglGetNamedFramebufferAttachmentParameterivEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void glGenerateTextureMipmapEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void glGenerateMultiTexMipmapEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void glFramebufferDrawBufferEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void nglFramebufferDrawBuffersEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glFramebufferReadBufferEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void nglGetFramebufferParameterivEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void glNamedCopyBufferSubDataEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLintptr") long paramLong1, @NativeType("GLintptr") long paramLong2, @NativeType("GLsizeiptr") long paramLong3);
/*      */   
/*      */   public static native void glNamedFramebufferTextureEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLint") int paramInt4);
/*      */   
/*      */   public static native void glNamedFramebufferTextureLayerEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*      */   
/*      */   public static native void glNamedFramebufferTextureFaceEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLenum") int paramInt5);
/*      */   
/*      */   public static native void glTextureRenderbufferEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glMultiTexRenderbufferEXT(@NativeType("GLenum") int paramInt1, @NativeType("GLenum") int paramInt2, @NativeType("GLuint") int paramInt3);
/*      */   
/*      */   public static native void glVertexArrayVertexOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayColorOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayEdgeFlagOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLsizei") int paramInt3, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayIndexOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayNormalOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayTexCoordOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayMultiTexCoordOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLenum") int paramInt5, @NativeType("GLsizei") int paramInt6, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayFogCoordOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLenum") int paramInt3, @NativeType("GLsizei") int paramInt4, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArraySecondaryColorOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLenum") int paramInt4, @NativeType("GLsizei") int paramInt5, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayVertexAttribOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLenum") int paramInt5, @NativeType("GLboolean") boolean paramBoolean, @NativeType("GLsizei") int paramInt6, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glVertexArrayVertexAttribIOffsetEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLenum") int paramInt5, @NativeType("GLsizei") int paramInt6, @NativeType("GLintptr") long paramLong);
/*      */   
/*      */   public static native void glEnableVertexArrayEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void glDisableVertexArrayEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*      */   
/*      */   public static native void glEnableVertexArrayAttribEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glDisableVertexArrayAttribEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglGetVertexArrayIntegervEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexArrayPointervEXT(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexArrayIntegeri_vEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native void nglGetVertexArrayPointeri_vEXT(int paramInt1, int paramInt2, int paramInt3, long paramLong);
/*      */   
/*      */   public static native long nglMapNamedBufferRangeEXT(int paramInt1, long paramLong1, long paramLong2, int paramInt2);
/*      */   
/*      */   public static native void glFlushMappedNamedBufferRangeEXT(@NativeType("GLuint") int paramInt, @NativeType("GLintptr") long paramLong1, @NativeType("GLsizeiptr") long paramLong2);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTDirectStateAccess.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */