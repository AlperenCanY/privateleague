/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryUtil;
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
/*     */ public class ARBMultitexture
/*     */ {
/*     */   public static final int GL_TEXTURE0_ARB = 33984;
/*     */   public static final int GL_TEXTURE1_ARB = 33985;
/*     */   public static final int GL_TEXTURE2_ARB = 33986;
/*     */   public static final int GL_TEXTURE3_ARB = 33987;
/*     */   public static final int GL_TEXTURE4_ARB = 33988;
/*     */   public static final int GL_TEXTURE5_ARB = 33989;
/*     */   public static final int GL_TEXTURE6_ARB = 33990;
/*     */   public static final int GL_TEXTURE7_ARB = 33991;
/*     */   public static final int GL_TEXTURE8_ARB = 33992;
/*     */   public static final int GL_TEXTURE9_ARB = 33993;
/*     */   public static final int GL_TEXTURE10_ARB = 33994;
/*     */   public static final int GL_TEXTURE11_ARB = 33995;
/*     */   public static final int GL_TEXTURE12_ARB = 33996;
/*     */   public static final int GL_TEXTURE13_ARB = 33997;
/*     */   public static final int GL_TEXTURE14_ARB = 33998;
/*     */   public static final int GL_TEXTURE15_ARB = 33999;
/*     */   public static final int GL_TEXTURE16_ARB = 34000;
/*     */   public static final int GL_TEXTURE17_ARB = 34001;
/*     */   public static final int GL_TEXTURE18_ARB = 34002;
/*     */   public static final int GL_TEXTURE19_ARB = 34003;
/*     */   public static final int GL_TEXTURE20_ARB = 34004;
/*     */   public static final int GL_TEXTURE21_ARB = 34005;
/*     */   public static final int GL_TEXTURE22_ARB = 34006;
/*     */   public static final int GL_TEXTURE23_ARB = 34007;
/*     */   public static final int GL_TEXTURE24_ARB = 34008;
/*     */   public static final int GL_TEXTURE25_ARB = 34009;
/*     */   public static final int GL_TEXTURE26_ARB = 34010;
/*     */   public static final int GL_TEXTURE27_ARB = 34011;
/*     */   public static final int GL_TEXTURE28_ARB = 34012;
/*     */   public static final int GL_TEXTURE29_ARB = 34013;
/*     */   public static final int GL_TEXTURE30_ARB = 34014;
/*     */   public static final int GL_TEXTURE31_ARB = 34015;
/*     */   public static final int GL_ACTIVE_TEXTURE_ARB = 34016;
/*     */   public static final int GL_CLIENT_ACTIVE_TEXTURE_ARB = 34017;
/*     */   public static final int GL_MAX_TEXTURE_UNITS_ARB = 34018;
/*     */   
/*     */   static {
/*  66 */     GL.initialize();
/*     */   }
/*     */   protected ARBMultitexture() {
/*  69 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  73 */     return Checks.checkFunctions(new long[] { caps.glActiveTextureARB, caps.glClientActiveTextureARB, caps.glMultiTexCoord1fARB, caps.glMultiTexCoord1sARB, caps.glMultiTexCoord1iARB, caps.glMultiTexCoord1dARB, caps.glMultiTexCoord1fvARB, caps.glMultiTexCoord1svARB, caps.glMultiTexCoord1ivARB, caps.glMultiTexCoord1dvARB, caps.glMultiTexCoord2fARB, caps.glMultiTexCoord2sARB, caps.glMultiTexCoord2iARB, caps.glMultiTexCoord2dARB, caps.glMultiTexCoord2fvARB, caps.glMultiTexCoord2svARB, caps.glMultiTexCoord2ivARB, caps.glMultiTexCoord2dvARB, caps.glMultiTexCoord3fARB, caps.glMultiTexCoord3sARB, caps.glMultiTexCoord3iARB, caps.glMultiTexCoord3dARB, caps.glMultiTexCoord3fvARB, caps.glMultiTexCoord3svARB, caps.glMultiTexCoord3ivARB, caps.glMultiTexCoord3dvARB, caps.glMultiTexCoord4fARB, caps.glMultiTexCoord4sARB, caps.glMultiTexCoord4iARB, caps.glMultiTexCoord4dARB, caps.glMultiTexCoord4fvARB, caps.glMultiTexCoord4svARB, caps.glMultiTexCoord4ivARB, caps.glMultiTexCoord4dvARB });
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord1fvARB(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") FloatBuffer v) {
/* 156 */     if (Checks.CHECKS) {
/* 157 */       Checks.check(v, 1);
/*     */     }
/* 159 */     nglMultiTexCoord1fvARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord1svARB(@NativeType("GLenum") int texture, @NativeType("GLshort const *") ShortBuffer v) {
/* 174 */     if (Checks.CHECKS) {
/* 175 */       Checks.check(v, 1);
/*     */     }
/* 177 */     nglMultiTexCoord1svARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord1ivARB(@NativeType("GLenum") int texture, @NativeType("GLint const *") IntBuffer v) {
/* 192 */     if (Checks.CHECKS) {
/* 193 */       Checks.check(v, 1);
/*     */     }
/* 195 */     nglMultiTexCoord1ivARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord1dvARB(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 210 */     if (Checks.CHECKS) {
/* 211 */       Checks.check(v, 1);
/*     */     }
/* 213 */     nglMultiTexCoord1dvARB(texture, MemoryUtil.memAddress(v));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord2fvARB(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") FloatBuffer v) {
/* 272 */     if (Checks.CHECKS) {
/* 273 */       Checks.check(v, 2);
/*     */     }
/* 275 */     nglMultiTexCoord2fvARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord2svARB(@NativeType("GLenum") int texture, @NativeType("GLshort const *") ShortBuffer v) {
/* 290 */     if (Checks.CHECKS) {
/* 291 */       Checks.check(v, 2);
/*     */     }
/* 293 */     nglMultiTexCoord2svARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord2ivARB(@NativeType("GLenum") int texture, @NativeType("GLint const *") IntBuffer v) {
/* 308 */     if (Checks.CHECKS) {
/* 309 */       Checks.check(v, 2);
/*     */     }
/* 311 */     nglMultiTexCoord2ivARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord2dvARB(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 326 */     if (Checks.CHECKS) {
/* 327 */       Checks.check(v, 2);
/*     */     }
/* 329 */     nglMultiTexCoord2dvARB(texture, MemoryUtil.memAddress(v));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord3fvARB(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") FloatBuffer v) {
/* 392 */     if (Checks.CHECKS) {
/* 393 */       Checks.check(v, 3);
/*     */     }
/* 395 */     nglMultiTexCoord3fvARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord3svARB(@NativeType("GLenum") int texture, @NativeType("GLshort const *") ShortBuffer v) {
/* 410 */     if (Checks.CHECKS) {
/* 411 */       Checks.check(v, 3);
/*     */     }
/* 413 */     nglMultiTexCoord3svARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord3ivARB(@NativeType("GLenum") int texture, @NativeType("GLint const *") IntBuffer v) {
/* 428 */     if (Checks.CHECKS) {
/* 429 */       Checks.check(v, 3);
/*     */     }
/* 431 */     nglMultiTexCoord3ivARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord3dvARB(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 446 */     if (Checks.CHECKS) {
/* 447 */       Checks.check(v, 3);
/*     */     }
/* 449 */     nglMultiTexCoord3dvARB(texture, MemoryUtil.memAddress(v));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord4fvARB(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") FloatBuffer v) {
/* 516 */     if (Checks.CHECKS) {
/* 517 */       Checks.check(v, 4);
/*     */     }
/* 519 */     nglMultiTexCoord4fvARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord4svARB(@NativeType("GLenum") int texture, @NativeType("GLshort const *") ShortBuffer v) {
/* 534 */     if (Checks.CHECKS) {
/* 535 */       Checks.check(v, 4);
/*     */     }
/* 537 */     nglMultiTexCoord4svARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord4ivARB(@NativeType("GLenum") int texture, @NativeType("GLint const *") IntBuffer v) {
/* 552 */     if (Checks.CHECKS) {
/* 553 */       Checks.check(v, 4);
/*     */     }
/* 555 */     nglMultiTexCoord4ivARB(texture, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord4dvARB(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") DoubleBuffer v) {
/* 570 */     if (Checks.CHECKS) {
/* 571 */       Checks.check(v, 4);
/*     */     }
/* 573 */     nglMultiTexCoord4dvARB(texture, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord1fvARB(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") float[] v) {
/* 578 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1fvARB;
/* 579 */     if (Checks.CHECKS) {
/* 580 */       Checks.check(__functionAddress);
/* 581 */       Checks.check(v, 1);
/*     */     } 
/* 583 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord1svARB(@NativeType("GLenum") int texture, @NativeType("GLshort const *") short[] v) {
/* 588 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1svARB;
/* 589 */     if (Checks.CHECKS) {
/* 590 */       Checks.check(__functionAddress);
/* 591 */       Checks.check(v, 1);
/*     */     } 
/* 593 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord1ivARB(@NativeType("GLenum") int texture, @NativeType("GLint const *") int[] v) {
/* 598 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1ivARB;
/* 599 */     if (Checks.CHECKS) {
/* 600 */       Checks.check(__functionAddress);
/* 601 */       Checks.check(v, 1);
/*     */     } 
/* 603 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord1dvARB(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") double[] v) {
/* 608 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1dvARB;
/* 609 */     if (Checks.CHECKS) {
/* 610 */       Checks.check(__functionAddress);
/* 611 */       Checks.check(v, 1);
/*     */     } 
/* 613 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord2fvARB(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") float[] v) {
/* 618 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2fvARB;
/* 619 */     if (Checks.CHECKS) {
/* 620 */       Checks.check(__functionAddress);
/* 621 */       Checks.check(v, 2);
/*     */     } 
/* 623 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord2svARB(@NativeType("GLenum") int texture, @NativeType("GLshort const *") short[] v) {
/* 628 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2svARB;
/* 629 */     if (Checks.CHECKS) {
/* 630 */       Checks.check(__functionAddress);
/* 631 */       Checks.check(v, 2);
/*     */     } 
/* 633 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord2ivARB(@NativeType("GLenum") int texture, @NativeType("GLint const *") int[] v) {
/* 638 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2ivARB;
/* 639 */     if (Checks.CHECKS) {
/* 640 */       Checks.check(__functionAddress);
/* 641 */       Checks.check(v, 2);
/*     */     } 
/* 643 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord2dvARB(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") double[] v) {
/* 648 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2dvARB;
/* 649 */     if (Checks.CHECKS) {
/* 650 */       Checks.check(__functionAddress);
/* 651 */       Checks.check(v, 2);
/*     */     } 
/* 653 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord3fvARB(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") float[] v) {
/* 658 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3fvARB;
/* 659 */     if (Checks.CHECKS) {
/* 660 */       Checks.check(__functionAddress);
/* 661 */       Checks.check(v, 3);
/*     */     } 
/* 663 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord3svARB(@NativeType("GLenum") int texture, @NativeType("GLshort const *") short[] v) {
/* 668 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3svARB;
/* 669 */     if (Checks.CHECKS) {
/* 670 */       Checks.check(__functionAddress);
/* 671 */       Checks.check(v, 3);
/*     */     } 
/* 673 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord3ivARB(@NativeType("GLenum") int texture, @NativeType("GLint const *") int[] v) {
/* 678 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3ivARB;
/* 679 */     if (Checks.CHECKS) {
/* 680 */       Checks.check(__functionAddress);
/* 681 */       Checks.check(v, 3);
/*     */     } 
/* 683 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord3dvARB(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") double[] v) {
/* 688 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3dvARB;
/* 689 */     if (Checks.CHECKS) {
/* 690 */       Checks.check(__functionAddress);
/* 691 */       Checks.check(v, 3);
/*     */     } 
/* 693 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord4fvARB(@NativeType("GLenum") int texture, @NativeType("GLfloat const *") float[] v) {
/* 698 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4fvARB;
/* 699 */     if (Checks.CHECKS) {
/* 700 */       Checks.check(__functionAddress);
/* 701 */       Checks.check(v, 4);
/*     */     } 
/* 703 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord4svARB(@NativeType("GLenum") int texture, @NativeType("GLshort const *") short[] v) {
/* 708 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4svARB;
/* 709 */     if (Checks.CHECKS) {
/* 710 */       Checks.check(__functionAddress);
/* 711 */       Checks.check(v, 4);
/*     */     } 
/* 713 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord4ivARB(@NativeType("GLenum") int texture, @NativeType("GLint const *") int[] v) {
/* 718 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4ivARB;
/* 719 */     if (Checks.CHECKS) {
/* 720 */       Checks.check(__functionAddress);
/* 721 */       Checks.check(v, 4);
/*     */     } 
/* 723 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord4dvARB(@NativeType("GLenum") int texture, @NativeType("GLdouble const *") double[] v) {
/* 728 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4dvARB;
/* 729 */     if (Checks.CHECKS) {
/* 730 */       Checks.check(__functionAddress);
/* 731 */       Checks.check(v, 4);
/*     */     } 
/* 733 */     JNI.callPV(texture, v, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glActiveTextureARB(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   public static native void glClientActiveTextureARB(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   public static native void glMultiTexCoord1fARB(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat);
/*     */   
/*     */   public static native void glMultiTexCoord1sARB(@NativeType("GLenum") int paramInt, @NativeType("GLshort") short paramShort);
/*     */   
/*     */   public static native void glMultiTexCoord1iARB(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2);
/*     */   
/*     */   public static native void glMultiTexCoord1dARB(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble);
/*     */   
/*     */   public static native void nglMultiTexCoord1fvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord1svARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord1ivARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord1dvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glMultiTexCoord2fARB(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2);
/*     */   
/*     */   public static native void glMultiTexCoord2sARB(@NativeType("GLenum") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2);
/*     */   
/*     */   public static native void glMultiTexCoord2iARB(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3);
/*     */   
/*     */   public static native void glMultiTexCoord2dARB(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2);
/*     */   
/*     */   public static native void nglMultiTexCoord2fvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord2svARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord2ivARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord2dvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glMultiTexCoord3fARB(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3);
/*     */   
/*     */   public static native void glMultiTexCoord3sARB(@NativeType("GLenum") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3);
/*     */   
/*     */   public static native void glMultiTexCoord3iARB(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4);
/*     */   
/*     */   public static native void glMultiTexCoord3dARB(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3);
/*     */   
/*     */   public static native void nglMultiTexCoord3fvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord3svARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord3ivARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord3dvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glMultiTexCoord4fARB(@NativeType("GLenum") int paramInt, @NativeType("GLfloat") float paramFloat1, @NativeType("GLfloat") float paramFloat2, @NativeType("GLfloat") float paramFloat3, @NativeType("GLfloat") float paramFloat4);
/*     */   
/*     */   public static native void glMultiTexCoord4sARB(@NativeType("GLenum") int paramInt, @NativeType("GLshort") short paramShort1, @NativeType("GLshort") short paramShort2, @NativeType("GLshort") short paramShort3, @NativeType("GLshort") short paramShort4);
/*     */   
/*     */   public static native void glMultiTexCoord4iARB(@NativeType("GLenum") int paramInt1, @NativeType("GLint") int paramInt2, @NativeType("GLint") int paramInt3, @NativeType("GLint") int paramInt4, @NativeType("GLint") int paramInt5);
/*     */   
/*     */   public static native void glMultiTexCoord4dARB(@NativeType("GLenum") int paramInt, @NativeType("GLdouble") double paramDouble1, @NativeType("GLdouble") double paramDouble2, @NativeType("GLdouble") double paramDouble3, @NativeType("GLdouble") double paramDouble4);
/*     */   
/*     */   public static native void nglMultiTexCoord4fvARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord4svARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord4ivARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglMultiTexCoord4dvARB(int paramInt, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBMultitexture.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */