/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.util.Set;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.NativeType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ARBSparseBuffer
/*    */ {
/*    */   public static final int GL_SPARSE_STORAGE_BIT_ARB = 1024;
/*    */   public static final int GL_SPARSE_BUFFER_PAGE_SIZE_ARB = 33528;
/*    */   
/*    */   static {
/* 29 */     GL.initialize();
/*    */   }
/*    */   protected ARBSparseBuffer() {
/* 32 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/* 36 */     return Checks.checkFunctions(new long[] { caps.glBufferPageCommitmentARB });
/*    */   }
/*    */   
/*    */   public static native void glBufferPageCommitmentARB(@NativeType("GLenum") int paramInt, @NativeType("GLintptr") long paramLong1, @NativeType("GLsizeiptr") long paramLong2, @NativeType("GLboolean") boolean paramBoolean);
/*    */   
/*    */   public static native void glNamedBufferPageCommitmentEXT(@NativeType("GLuint") int paramInt, @NativeType("GLintptr") long paramLong1, @NativeType("GLsizeiptr") long paramLong2, @NativeType("GLboolean") boolean paramBoolean);
/*    */   
/*    */   public static native void glNamedBufferPageCommitmentARB(@NativeType("GLuint") int paramInt, @NativeType("GLintptr") long paramLong1, @NativeType("GLsizeiptr") long paramLong2, @NativeType("GLboolean") boolean paramBoolean);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBSparseBuffer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */