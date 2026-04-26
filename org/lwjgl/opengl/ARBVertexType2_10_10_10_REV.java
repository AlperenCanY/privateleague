/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.NativeType;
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
/*     */ public class ARBVertexType2_10_10_10_REV
/*     */ {
/*     */   public static final int GL_INT_2_10_10_10_REV = 36255;
/*     */   
/*     */   static {
/*  31 */     GL.initialize();
/*     */   }
/*     */   protected ARBVertexType2_10_10_10_REV() {
/*  34 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps, boolean fc) {
/*  38 */     return ((fc || Checks.checkFunctions(new long[] { caps.glVertexP2ui, caps.glVertexP3ui, caps.glVertexP4ui, caps.glVertexP2uiv, caps.glVertexP3uiv, caps.glVertexP4uiv, caps.glTexCoordP1ui, caps.glTexCoordP2ui, caps.glTexCoordP3ui, caps.glTexCoordP4ui, caps.glTexCoordP1uiv, caps.glTexCoordP2uiv, caps.glTexCoordP3uiv, caps.glTexCoordP4uiv, caps.glMultiTexCoordP1ui, caps.glMultiTexCoordP2ui, caps.glMultiTexCoordP3ui, caps.glMultiTexCoordP4ui, caps.glMultiTexCoordP1uiv, caps.glMultiTexCoordP2uiv, caps.glMultiTexCoordP3uiv, caps.glMultiTexCoordP4uiv, caps.glNormalP3ui, caps.glNormalP3uiv, caps.glColorP3ui, caps.glColorP4ui, caps.glColorP3uiv, caps.glColorP4uiv, caps.glSecondaryColorP3ui, caps.glSecondaryColorP3uiv
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  44 */         })) && Checks.checkFunctions(new long[] { caps.glVertexAttribP1ui, caps.glVertexAttribP2ui, caps.glVertexAttribP3ui, caps.glVertexAttribP4ui, caps.glVertexAttribP1uiv, caps.glVertexAttribP2uiv, caps.glVertexAttribP3uiv, caps.glVertexAttribP4uiv }));
/*     */   }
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
/*     */   public static void glVertexP2ui(@NativeType("GLenum") int type, @NativeType("GLuint") int value) {
/*  59 */     GL33.glVertexP2ui(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexP3ui(@NativeType("GLenum") int type, @NativeType("GLuint") int value) {
/*  71 */     GL33.glVertexP3ui(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexP4ui(@NativeType("GLenum") int type, @NativeType("GLuint") int value) {
/*  83 */     GL33.glVertexP4ui(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglVertexP2uiv(int type, long value) {
/*  90 */     GL33.nglVertexP2uiv(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexP2uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer value) {
/* 100 */     GL33.glVertexP2uiv(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglVertexP3uiv(int type, long value) {
/* 107 */     GL33.nglVertexP3uiv(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer value) {
/* 117 */     GL33.glVertexP3uiv(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglVertexP4uiv(int type, long value) {
/* 124 */     GL33.nglVertexP4uiv(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer value) {
/* 134 */     GL33.glVertexP4uiv(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glTexCoordP1ui(@NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 146 */     GL33.glTexCoordP1ui(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glTexCoordP2ui(@NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 158 */     GL33.glTexCoordP2ui(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glTexCoordP3ui(@NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 170 */     GL33.glTexCoordP3ui(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glTexCoordP4ui(@NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 182 */     GL33.glTexCoordP4ui(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglTexCoordP1uiv(int type, long coords) {
/* 189 */     GL33.nglTexCoordP1uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glTexCoordP1uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 199 */     GL33.glTexCoordP1uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglTexCoordP2uiv(int type, long coords) {
/* 206 */     GL33.nglTexCoordP2uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glTexCoordP2uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 216 */     GL33.glTexCoordP2uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglTexCoordP3uiv(int type, long coords) {
/* 223 */     GL33.nglTexCoordP3uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glTexCoordP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 233 */     GL33.glTexCoordP3uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglTexCoordP4uiv(int type, long coords) {
/* 240 */     GL33.nglTexCoordP4uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glTexCoordP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 250 */     GL33.glTexCoordP4uiv(type, coords);
/*     */   }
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
/*     */   public static void glMultiTexCoordP1ui(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 263 */     GL33.glMultiTexCoordP1ui(texture, type, coords);
/*     */   }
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
/*     */   public static void glMultiTexCoordP2ui(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 276 */     GL33.glMultiTexCoordP2ui(texture, type, coords);
/*     */   }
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
/*     */   public static void glMultiTexCoordP3ui(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 289 */     GL33.glMultiTexCoordP3ui(texture, type, coords);
/*     */   }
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
/*     */   public static void glMultiTexCoordP4ui(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 302 */     GL33.glMultiTexCoordP4ui(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglMultiTexCoordP1uiv(int texture, int type, long coords) {
/* 309 */     GL33.nglMultiTexCoordP1uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoordP1uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 320 */     GL33.glMultiTexCoordP1uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglMultiTexCoordP2uiv(int texture, int type, long coords) {
/* 327 */     GL33.nglMultiTexCoordP2uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoordP2uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 338 */     GL33.glMultiTexCoordP2uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglMultiTexCoordP3uiv(int texture, int type, long coords) {
/* 345 */     GL33.nglMultiTexCoordP3uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoordP3uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 356 */     GL33.glMultiTexCoordP3uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglMultiTexCoordP4uiv(int texture, int type, long coords) {
/* 363 */     GL33.nglMultiTexCoordP4uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoordP4uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 374 */     GL33.glMultiTexCoordP4uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glNormalP3ui(@NativeType("GLenum") int type, @NativeType("GLuint") int coords) {
/* 386 */     GL33.glNormalP3ui(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglNormalP3uiv(int type, long coords) {
/* 393 */     GL33.nglNormalP3uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glNormalP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer coords) {
/* 403 */     GL33.glNormalP3uiv(type, coords);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glColorP3ui(@NativeType("GLenum") int type, @NativeType("GLuint") int color) {
/* 415 */     GL33.glColorP3ui(type, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glColorP4ui(@NativeType("GLenum") int type, @NativeType("GLuint") int color) {
/* 427 */     GL33.glColorP4ui(type, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglColorP3uiv(int type, long color) {
/* 434 */     GL33.nglColorP3uiv(type, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glColorP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer color) {
/* 444 */     GL33.glColorP3uiv(type, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglColorP4uiv(int type, long color) {
/* 451 */     GL33.nglColorP4uiv(type, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glColorP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer color) {
/* 461 */     GL33.glColorP4uiv(type, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSecondaryColorP3ui(@NativeType("GLenum") int type, @NativeType("GLuint") int color) {
/* 473 */     GL33.glSecondaryColorP3ui(type, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglSecondaryColorP3uiv(int type, long color) {
/* 480 */     GL33.nglSecondaryColorP3uiv(type, color);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glSecondaryColorP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") IntBuffer color) {
/* 490 */     GL33.glSecondaryColorP3uiv(type, color);
/*     */   }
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
/*     */   public static void glVertexAttribP1ui(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint") int value) {
/* 504 */     GL33C.glVertexAttribP1ui(index, type, normalized, value);
/*     */   }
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
/*     */   public static void glVertexAttribP2ui(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint") int value) {
/* 518 */     GL33C.glVertexAttribP2ui(index, type, normalized, value);
/*     */   }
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
/*     */   public static void glVertexAttribP3ui(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint") int value) {
/* 532 */     GL33C.glVertexAttribP3ui(index, type, normalized, value);
/*     */   }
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
/*     */   public static void glVertexAttribP4ui(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint") int value) {
/* 546 */     GL33C.glVertexAttribP4ui(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglVertexAttribP1uiv(int index, int type, boolean normalized, long value) {
/* 553 */     GL33C.nglVertexAttribP1uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribP1uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/* 565 */     GL33C.glVertexAttribP1uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglVertexAttribP2uiv(int index, int type, boolean normalized, long value) {
/* 572 */     GL33C.nglVertexAttribP2uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribP2uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/* 584 */     GL33C.glVertexAttribP2uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglVertexAttribP3uiv(int index, int type, boolean normalized, long value) {
/* 591 */     GL33C.nglVertexAttribP3uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribP3uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/* 603 */     GL33C.glVertexAttribP3uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglVertexAttribP4uiv(int index, int type, boolean normalized, long value) {
/* 610 */     GL33C.nglVertexAttribP4uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribP4uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") IntBuffer value) {
/* 622 */     GL33C.glVertexAttribP4uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexP2uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] value) {
/* 627 */     GL33.glVertexP2uiv(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] value) {
/* 632 */     GL33.glVertexP3uiv(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] value) {
/* 637 */     GL33.glVertexP4uiv(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glTexCoordP1uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 642 */     GL33.glTexCoordP1uiv(type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glTexCoordP2uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 647 */     GL33.glTexCoordP2uiv(type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glTexCoordP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 652 */     GL33.glTexCoordP3uiv(type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glTexCoordP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 657 */     GL33.glTexCoordP4uiv(type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoordP1uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 662 */     GL33.glMultiTexCoordP1uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoordP2uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 667 */     GL33.glMultiTexCoordP2uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoordP3uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 672 */     GL33.glMultiTexCoordP3uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoordP4uiv(@NativeType("GLenum") int texture, @NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 677 */     GL33.glMultiTexCoordP4uiv(texture, type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glNormalP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] coords) {
/* 682 */     GL33.glNormalP3uiv(type, coords);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glColorP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] color) {
/* 687 */     GL33.glColorP3uiv(type, color);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glColorP4uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] color) {
/* 692 */     GL33.glColorP4uiv(type, color);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColorP3uiv(@NativeType("GLenum") int type, @NativeType("GLuint const *") int[] color) {
/* 697 */     GL33.glSecondaryColorP3uiv(type, color);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribP1uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 702 */     GL33C.glVertexAttribP1uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribP2uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 707 */     GL33C.glVertexAttribP2uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribP3uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 712 */     GL33C.glVertexAttribP3uiv(index, type, normalized, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribP4uiv(@NativeType("GLuint") int index, @NativeType("GLenum") int type, @NativeType("GLboolean") boolean normalized, @NativeType("GLuint const *") int[] value) {
/* 717 */     GL33C.glVertexAttribP4uiv(index, type, normalized, value);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBVertexType2_10_10_10_REV.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */