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
/*     */ public class ARBVertexArrayObject
/*     */ {
/*     */   public static final int GL_VERTEX_ARRAY_BINDING = 34229;
/*     */   
/*     */   static {
/*  31 */     GL.initialize();
/*     */   }
/*     */   protected ARBVertexArrayObject() {
/*  34 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  38 */     return Checks.checkFunctions(new long[] { caps.glBindVertexArray, caps.glDeleteVertexArrays, caps.glGenVertexArrays, caps.glIsVertexArray });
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
/*     */   public static void glBindVertexArray(@NativeType("GLuint") int array) {
/*  51 */     GL30C.glBindVertexArray(array);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglDeleteVertexArrays(int n, long arrays) {
/*  62 */     GL30C.nglDeleteVertexArrays(n, arrays);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteVertexArrays(@NativeType("GLuint const *") IntBuffer arrays) {
/*  71 */     GL30C.glDeleteVertexArrays(arrays);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteVertexArrays(@NativeType("GLuint const *") int array) {
/*  76 */     GL30C.glDeleteVertexArrays(array);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void nglGenVertexArrays(int n, long arrays) {
/*  87 */     GL30C.nglGenVertexArrays(n, arrays);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGenVertexArrays(@NativeType("GLuint *") IntBuffer arrays) {
/*  96 */     GL30C.glGenVertexArrays(arrays);
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenVertexArrays() {
/* 102 */     return GL30C.glGenVertexArrays();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static boolean glIsVertexArray(@NativeType("GLuint") int array) {
/* 114 */     return GL30C.glIsVertexArray(array);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteVertexArrays(@NativeType("GLuint const *") int[] arrays) {
/* 119 */     GL30C.glDeleteVertexArrays(arrays);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenVertexArrays(@NativeType("GLuint *") int[] arrays) {
/* 124 */     GL30C.glGenVertexArrays(arrays);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBVertexArrayObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */