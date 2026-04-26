/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ShortBuffer;
/*     */ import java.util.Set;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NVHalfFloat
/*     */ {
/*     */   public static final int GL_HALF_FLOAT_NV = 5131;
/*     */   
/*     */   static {
/*  37 */     GL.initialize();
/*     */   }
/*     */   protected NVHalfFloat() {
/*  40 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/*  44 */     return Checks.checkFunctions(new long[] { caps.glVertex2hNV, caps.glVertex2hvNV, caps.glVertex3hNV, caps.glVertex3hvNV, caps.glVertex4hNV, caps.glVertex4hvNV, caps.glNormal3hNV, caps.glNormal3hvNV, caps.glColor3hNV, caps.glColor3hvNV, caps.glColor4hNV, caps.glColor4hvNV, caps.glTexCoord1hNV, caps.glTexCoord1hvNV, caps.glTexCoord2hNV, caps.glTexCoord2hvNV, caps.glTexCoord3hNV, caps.glTexCoord3hvNV, caps.glTexCoord4hNV, caps.glTexCoord4hvNV, caps.glMultiTexCoord1hNV, caps.glMultiTexCoord1hvNV, caps.glMultiTexCoord2hNV, caps.glMultiTexCoord2hvNV, caps.glMultiTexCoord3hNV, caps.glMultiTexCoord3hvNV, caps.glMultiTexCoord4hNV, caps.glMultiTexCoord4hvNV, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  49 */           ext.contains("GL_EXT_fog_coord") ? caps.glFogCoordhNV : -1L, 
/*  50 */           ext.contains("GL_EXT_fog_coord") ? caps.glFogCoordhvNV : -1L, ext.contains("GL_EXT_secondary_color") ? caps.glSecondaryColor3hNV : -1L, 
/*  51 */           ext.contains("GL_EXT_secondary_color") ? caps.glSecondaryColor3hvNV : -1L, ext.contains("GL_EXT_vertex_weighting") ? caps.glVertexWeighthNV : -1L, 
/*  52 */           ext.contains("GL_EXT_vertex_weighting") ? caps.glVertexWeighthvNV : -1L, ext.contains("GL_NV_vertex_program") ? caps.glVertexAttrib1hNV : -1L, 
/*  53 */           ext.contains("GL_NV_vertex_program") ? caps.glVertexAttrib1hvNV : -1L, ext.contains("GL_NV_vertex_program") ? caps.glVertexAttrib2hNV : -1L, 
/*  54 */           ext.contains("GL_NV_vertex_program") ? caps.glVertexAttrib2hvNV : -1L, ext.contains("GL_NV_vertex_program") ? caps.glVertexAttrib3hNV : -1L, 
/*  55 */           ext.contains("GL_NV_vertex_program") ? caps.glVertexAttrib3hvNV : -1L, ext.contains("GL_NV_vertex_program") ? caps.glVertexAttrib4hNV : -1L, 
/*  56 */           ext.contains("GL_NV_vertex_program") ? caps.glVertexAttrib4hvNV : -1L, ext.contains("GL_NV_vertex_program") ? caps.glVertexAttribs1hvNV : -1L, 
/*  57 */           ext.contains("GL_NV_vertex_program") ? caps.glVertexAttribs2hvNV : -1L, ext.contains("GL_NV_vertex_program") ? caps.glVertexAttribs3hvNV : -1L, 
/*  58 */           ext.contains("GL_NV_vertex_program") ? caps.glVertexAttribs4hvNV : -1L });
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
/*     */   public static void glVertex2hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/*  71 */     if (Checks.CHECKS) {
/*  72 */       Checks.check(v, 2);
/*     */     }
/*  74 */     nglVertex2hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glVertex3hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/*  86 */     if (Checks.CHECKS) {
/*  87 */       Checks.check(v, 3);
/*     */     }
/*  89 */     nglVertex3hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glVertex4hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 101 */     if (Checks.CHECKS) {
/* 102 */       Checks.check(v, 4);
/*     */     }
/* 104 */     nglVertex4hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glNormal3hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 116 */     if (Checks.CHECKS) {
/* 117 */       Checks.check(v, 3);
/*     */     }
/* 119 */     nglNormal3hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glColor3hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 131 */     if (Checks.CHECKS) {
/* 132 */       Checks.check(v, 3);
/*     */     }
/* 134 */     nglColor3hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glColor4hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 146 */     if (Checks.CHECKS) {
/* 147 */       Checks.check(v, 4);
/*     */     }
/* 149 */     nglColor4hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glTexCoord1hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 161 */     if (Checks.CHECKS) {
/* 162 */       Checks.check(v, 1);
/*     */     }
/* 164 */     nglTexCoord1hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glTexCoord2hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 176 */     if (Checks.CHECKS) {
/* 177 */       Checks.check(v, 2);
/*     */     }
/* 179 */     nglTexCoord2hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glTexCoord3hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 191 */     if (Checks.CHECKS) {
/* 192 */       Checks.check(v, 3);
/*     */     }
/* 194 */     nglTexCoord3hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glTexCoord4hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 206 */     if (Checks.CHECKS) {
/* 207 */       Checks.check(v, 4);
/*     */     }
/* 209 */     nglTexCoord4hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord1hvNV(@NativeType("GLenum") int target, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 221 */     if (Checks.CHECKS) {
/* 222 */       Checks.check(v, 1);
/*     */     }
/* 224 */     nglMultiTexCoord1hvNV(target, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord2hvNV(@NativeType("GLenum") int target, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 236 */     if (Checks.CHECKS) {
/* 237 */       Checks.check(v, 2);
/*     */     }
/* 239 */     nglMultiTexCoord2hvNV(target, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord3hvNV(@NativeType("GLenum") int target, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 251 */     if (Checks.CHECKS) {
/* 252 */       Checks.check(v, 3);
/*     */     }
/* 254 */     nglMultiTexCoord3hvNV(target, MemoryUtil.memAddress(v));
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
/*     */   public static void glMultiTexCoord4hvNV(@NativeType("GLenum") int target, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 266 */     if (Checks.CHECKS) {
/* 267 */       Checks.check(v, 4);
/*     */     }
/* 269 */     nglMultiTexCoord4hvNV(target, MemoryUtil.memAddress(v));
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
/*     */   public static void glFogCoordhvNV(@NativeType("GLhalfNV const *") ShortBuffer fog) {
/* 281 */     if (Checks.CHECKS) {
/* 282 */       Checks.check(fog, 1);
/*     */     }
/* 284 */     nglFogCoordhvNV(MemoryUtil.memAddress(fog));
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
/*     */   public static void glSecondaryColor3hvNV(@NativeType("GLhalfNV const *") ShortBuffer v) {
/* 296 */     if (Checks.CHECKS) {
/* 297 */       Checks.check(v, 3);
/*     */     }
/* 299 */     nglSecondaryColor3hvNV(MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexWeighthvNV(@NativeType("GLhalfNV const *") ShortBuffer weight) {
/* 311 */     if (Checks.CHECKS) {
/* 312 */       Checks.check(weight, 1);
/*     */     }
/* 314 */     nglVertexWeighthvNV(MemoryUtil.memAddress(weight));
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
/*     */   public static void glVertexAttrib1hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 326 */     if (Checks.CHECKS) {
/* 327 */       Checks.check(v, 1);
/*     */     }
/* 329 */     nglVertexAttrib1hvNV(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttrib2hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 341 */     if (Checks.CHECKS) {
/* 342 */       Checks.check(v, 2);
/*     */     }
/* 344 */     nglVertexAttrib2hvNV(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttrib3hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 356 */     if (Checks.CHECKS) {
/* 357 */       Checks.check(v, 3);
/*     */     }
/* 359 */     nglVertexAttrib3hvNV(index, MemoryUtil.memAddress(v));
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
/*     */   public static void glVertexAttrib4hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 371 */     if (Checks.CHECKS) {
/* 372 */       Checks.check(v, 4);
/*     */     }
/* 374 */     nglVertexAttrib4hvNV(index, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribs1hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 382 */     nglVertexAttribs1hvNV(index, v.remaining(), MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribs2hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 390 */     nglVertexAttribs2hvNV(index, v.remaining() >> 1, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribs3hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 398 */     nglVertexAttribs3hvNV(index, v.remaining() / 3, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glVertexAttribs4hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") ShortBuffer v) {
/* 406 */     nglVertexAttribs4hvNV(index, v.remaining() >> 2, MemoryUtil.memAddress(v));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertex2hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 411 */     long __functionAddress = (GL.getICD()).glVertex2hvNV;
/* 412 */     if (Checks.CHECKS) {
/* 413 */       Checks.check(__functionAddress);
/* 414 */       Checks.check(v, 2);
/*     */     } 
/* 416 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertex3hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 421 */     long __functionAddress = (GL.getICD()).glVertex3hvNV;
/* 422 */     if (Checks.CHECKS) {
/* 423 */       Checks.check(__functionAddress);
/* 424 */       Checks.check(v, 3);
/*     */     } 
/* 426 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertex4hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 431 */     long __functionAddress = (GL.getICD()).glVertex4hvNV;
/* 432 */     if (Checks.CHECKS) {
/* 433 */       Checks.check(__functionAddress);
/* 434 */       Checks.check(v, 4);
/*     */     } 
/* 436 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glNormal3hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 441 */     long __functionAddress = (GL.getICD()).glNormal3hvNV;
/* 442 */     if (Checks.CHECKS) {
/* 443 */       Checks.check(__functionAddress);
/* 444 */       Checks.check(v, 3);
/*     */     } 
/* 446 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glColor3hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 451 */     long __functionAddress = (GL.getICD()).glColor3hvNV;
/* 452 */     if (Checks.CHECKS) {
/* 453 */       Checks.check(__functionAddress);
/* 454 */       Checks.check(v, 3);
/*     */     } 
/* 456 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glColor4hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 461 */     long __functionAddress = (GL.getICD()).glColor4hvNV;
/* 462 */     if (Checks.CHECKS) {
/* 463 */       Checks.check(__functionAddress);
/* 464 */       Checks.check(v, 4);
/*     */     } 
/* 466 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glTexCoord1hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 471 */     long __functionAddress = (GL.getICD()).glTexCoord1hvNV;
/* 472 */     if (Checks.CHECKS) {
/* 473 */       Checks.check(__functionAddress);
/* 474 */       Checks.check(v, 1);
/*     */     } 
/* 476 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glTexCoord2hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 481 */     long __functionAddress = (GL.getICD()).glTexCoord2hvNV;
/* 482 */     if (Checks.CHECKS) {
/* 483 */       Checks.check(__functionAddress);
/* 484 */       Checks.check(v, 2);
/*     */     } 
/* 486 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glTexCoord3hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 491 */     long __functionAddress = (GL.getICD()).glTexCoord3hvNV;
/* 492 */     if (Checks.CHECKS) {
/* 493 */       Checks.check(__functionAddress);
/* 494 */       Checks.check(v, 3);
/*     */     } 
/* 496 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glTexCoord4hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 501 */     long __functionAddress = (GL.getICD()).glTexCoord4hvNV;
/* 502 */     if (Checks.CHECKS) {
/* 503 */       Checks.check(__functionAddress);
/* 504 */       Checks.check(v, 4);
/*     */     } 
/* 506 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord1hvNV(@NativeType("GLenum") int target, @NativeType("GLhalfNV const *") short[] v) {
/* 511 */     long __functionAddress = (GL.getICD()).glMultiTexCoord1hvNV;
/* 512 */     if (Checks.CHECKS) {
/* 513 */       Checks.check(__functionAddress);
/* 514 */       Checks.check(v, 1);
/*     */     } 
/* 516 */     JNI.callPV(target, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord2hvNV(@NativeType("GLenum") int target, @NativeType("GLhalfNV const *") short[] v) {
/* 521 */     long __functionAddress = (GL.getICD()).glMultiTexCoord2hvNV;
/* 522 */     if (Checks.CHECKS) {
/* 523 */       Checks.check(__functionAddress);
/* 524 */       Checks.check(v, 2);
/*     */     } 
/* 526 */     JNI.callPV(target, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord3hvNV(@NativeType("GLenum") int target, @NativeType("GLhalfNV const *") short[] v) {
/* 531 */     long __functionAddress = (GL.getICD()).glMultiTexCoord3hvNV;
/* 532 */     if (Checks.CHECKS) {
/* 533 */       Checks.check(__functionAddress);
/* 534 */       Checks.check(v, 3);
/*     */     } 
/* 536 */     JNI.callPV(target, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glMultiTexCoord4hvNV(@NativeType("GLenum") int target, @NativeType("GLhalfNV const *") short[] v) {
/* 541 */     long __functionAddress = (GL.getICD()).glMultiTexCoord4hvNV;
/* 542 */     if (Checks.CHECKS) {
/* 543 */       Checks.check(__functionAddress);
/* 544 */       Checks.check(v, 4);
/*     */     } 
/* 546 */     JNI.callPV(target, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glFogCoordhvNV(@NativeType("GLhalfNV const *") short[] fog) {
/* 551 */     long __functionAddress = (GL.getICD()).glFogCoordhvNV;
/* 552 */     if (Checks.CHECKS) {
/* 553 */       Checks.check(__functionAddress);
/* 554 */       Checks.check(fog, 1);
/*     */     } 
/* 556 */     JNI.callPV(fog, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glSecondaryColor3hvNV(@NativeType("GLhalfNV const *") short[] v) {
/* 561 */     long __functionAddress = (GL.getICD()).glSecondaryColor3hvNV;
/* 562 */     if (Checks.CHECKS) {
/* 563 */       Checks.check(__functionAddress);
/* 564 */       Checks.check(v, 3);
/*     */     } 
/* 566 */     JNI.callPV(v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexWeighthvNV(@NativeType("GLhalfNV const *") short[] weight) {
/* 571 */     long __functionAddress = (GL.getICD()).glVertexWeighthvNV;
/* 572 */     if (Checks.CHECKS) {
/* 573 */       Checks.check(__functionAddress);
/* 574 */       Checks.check(weight, 1);
/*     */     } 
/* 576 */     JNI.callPV(weight, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttrib1hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") short[] v) {
/* 581 */     long __functionAddress = (GL.getICD()).glVertexAttrib1hvNV;
/* 582 */     if (Checks.CHECKS) {
/* 583 */       Checks.check(__functionAddress);
/* 584 */       Checks.check(v, 1);
/*     */     } 
/* 586 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttrib2hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") short[] v) {
/* 591 */     long __functionAddress = (GL.getICD()).glVertexAttrib2hvNV;
/* 592 */     if (Checks.CHECKS) {
/* 593 */       Checks.check(__functionAddress);
/* 594 */       Checks.check(v, 2);
/*     */     } 
/* 596 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttrib3hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") short[] v) {
/* 601 */     long __functionAddress = (GL.getICD()).glVertexAttrib3hvNV;
/* 602 */     if (Checks.CHECKS) {
/* 603 */       Checks.check(__functionAddress);
/* 604 */       Checks.check(v, 3);
/*     */     } 
/* 606 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttrib4hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") short[] v) {
/* 611 */     long __functionAddress = (GL.getICD()).glVertexAttrib4hvNV;
/* 612 */     if (Checks.CHECKS) {
/* 613 */       Checks.check(__functionAddress);
/* 614 */       Checks.check(v, 4);
/*     */     } 
/* 616 */     JNI.callPV(index, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribs1hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") short[] v) {
/* 621 */     long __functionAddress = (GL.getICD()).glVertexAttribs1hvNV;
/* 622 */     if (Checks.CHECKS) {
/* 623 */       Checks.check(__functionAddress);
/*     */     }
/* 625 */     JNI.callPV(index, v.length, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribs2hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") short[] v) {
/* 630 */     long __functionAddress = (GL.getICD()).glVertexAttribs2hvNV;
/* 631 */     if (Checks.CHECKS) {
/* 632 */       Checks.check(__functionAddress);
/*     */     }
/* 634 */     JNI.callPV(index, v.length >> 1, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribs3hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") short[] v) {
/* 639 */     long __functionAddress = (GL.getICD()).glVertexAttribs3hvNV;
/* 640 */     if (Checks.CHECKS) {
/* 641 */       Checks.check(__functionAddress);
/*     */     }
/* 643 */     JNI.callPV(index, v.length / 3, v, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glVertexAttribs4hvNV(@NativeType("GLuint") int index, @NativeType("GLhalfNV const *") short[] v) {
/* 648 */     long __functionAddress = (GL.getICD()).glVertexAttribs4hvNV;
/* 649 */     if (Checks.CHECKS) {
/* 650 */       Checks.check(__functionAddress);
/*     */     }
/* 652 */     JNI.callPV(index, v.length >> 2, v, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glVertex2hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2);
/*     */   
/*     */   public static native void nglVertex2hvNV(long paramLong);
/*     */   
/*     */   public static native void glVertex3hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3);
/*     */   
/*     */   public static native void nglVertex3hvNV(long paramLong);
/*     */   
/*     */   public static native void glVertex4hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3, @NativeType("GLhalfNV") short paramShort4);
/*     */   
/*     */   public static native void nglVertex4hvNV(long paramLong);
/*     */   
/*     */   public static native void glNormal3hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3);
/*     */   
/*     */   public static native void nglNormal3hvNV(long paramLong);
/*     */   
/*     */   public static native void glColor3hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3);
/*     */   
/*     */   public static native void nglColor3hvNV(long paramLong);
/*     */   
/*     */   public static native void glColor4hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3, @NativeType("GLhalfNV") short paramShort4);
/*     */   
/*     */   public static native void nglColor4hvNV(long paramLong);
/*     */   
/*     */   public static native void glTexCoord1hNV(@NativeType("GLhalfNV") short paramShort);
/*     */   
/*     */   public static native void nglTexCoord1hvNV(long paramLong);
/*     */   
/*     */   public static native void glTexCoord2hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2);
/*     */   
/*     */   public static native void nglTexCoord2hvNV(long paramLong);
/*     */   
/*     */   public static native void glTexCoord3hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3);
/*     */   
/*     */   public static native void nglTexCoord3hvNV(long paramLong);
/*     */   
/*     */   public static native void glTexCoord4hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3, @NativeType("GLhalfNV") short paramShort4);
/*     */   
/*     */   public static native void nglTexCoord4hvNV(long paramLong);
/*     */   
/*     */   public static native void glMultiTexCoord1hNV(@NativeType("GLenum") int paramInt, @NativeType("GLhalfNV") short paramShort);
/*     */   
/*     */   public static native void nglMultiTexCoord1hvNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glMultiTexCoord2hNV(@NativeType("GLenum") int paramInt, @NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2);
/*     */   
/*     */   public static native void nglMultiTexCoord2hvNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glMultiTexCoord3hNV(@NativeType("GLenum") int paramInt, @NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3);
/*     */   
/*     */   public static native void nglMultiTexCoord3hvNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glMultiTexCoord4hNV(@NativeType("GLenum") int paramInt, @NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3, @NativeType("GLhalfNV") short paramShort4);
/*     */   
/*     */   public static native void nglMultiTexCoord4hvNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glFogCoordhNV(@NativeType("GLhalfNV") short paramShort);
/*     */   
/*     */   public static native void nglFogCoordhvNV(long paramLong);
/*     */   
/*     */   public static native void glSecondaryColor3hNV(@NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3);
/*     */   
/*     */   public static native void nglSecondaryColor3hvNV(long paramLong);
/*     */   
/*     */   public static native void glVertexWeighthNV(@NativeType("GLhalfNV") short paramShort);
/*     */   
/*     */   public static native void nglVertexWeighthvNV(long paramLong);
/*     */   
/*     */   public static native void glVertexAttrib1hNV(@NativeType("GLuint") int paramInt, @NativeType("GLhalfNV") short paramShort);
/*     */   
/*     */   public static native void nglVertexAttrib1hvNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glVertexAttrib2hNV(@NativeType("GLuint") int paramInt, @NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2);
/*     */   
/*     */   public static native void nglVertexAttrib2hvNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glVertexAttrib3hNV(@NativeType("GLuint") int paramInt, @NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3);
/*     */   
/*     */   public static native void nglVertexAttrib3hvNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void glVertexAttrib4hNV(@NativeType("GLuint") int paramInt, @NativeType("GLhalfNV") short paramShort1, @NativeType("GLhalfNV") short paramShort2, @NativeType("GLhalfNV") short paramShort3, @NativeType("GLhalfNV") short paramShort4);
/*     */   
/*     */   public static native void nglVertexAttrib4hvNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribs1hvNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribs2hvNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribs3hvNV(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglVertexAttribs4hvNV(int paramInt1, int paramInt2, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVHalfFloat.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */