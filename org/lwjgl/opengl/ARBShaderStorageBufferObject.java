/*    */ package org.lwjgl.opengl;
/*    */ 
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
/*    */ public class ARBShaderStorageBufferObject
/*    */ {
/*    */   public static final int GL_SHADER_STORAGE_BUFFER = 37074;
/*    */   public static final int GL_SHADER_STORAGE_BUFFER_BINDING = 37075;
/*    */   public static final int GL_SHADER_STORAGE_BUFFER_START = 37076;
/*    */   public static final int GL_SHADER_STORAGE_BUFFER_SIZE = 37077;
/*    */   public static final int GL_MAX_VERTEX_SHADER_STORAGE_BLOCKS = 37078;
/*    */   public static final int GL_MAX_GEOMETRY_SHADER_STORAGE_BLOCKS = 37079;
/*    */   public static final int GL_MAX_TESS_CONTROL_SHADER_STORAGE_BLOCKS = 37080;
/*    */   public static final int GL_MAX_TESS_EVALUATION_SHADER_STORAGE_BLOCKS = 37081;
/*    */   public static final int GL_MAX_FRAGMENT_SHADER_STORAGE_BLOCKS = 37082;
/*    */   public static final int GL_MAX_COMPUTE_SHADER_STORAGE_BLOCKS = 37083;
/*    */   public static final int GL_MAX_COMBINED_SHADER_STORAGE_BLOCKS = 37084;
/*    */   public static final int GL_MAX_SHADER_STORAGE_BUFFER_BINDINGS = 37085;
/*    */   public static final int GL_MAX_SHADER_STORAGE_BLOCK_SIZE = 37086;
/*    */   public static final int GL_SHADER_STORAGE_BUFFER_OFFSET_ALIGNMENT = 37087;
/*    */   public static final int GL_SHADER_STORAGE_BARRIER_BIT = 8192;
/*    */   public static final int GL_MAX_COMBINED_SHADER_OUTPUT_RESOURCES = 36665;
/*    */   
/*    */   static {
/* 71 */     GL.initialize();
/*    */   }
/*    */   protected ARBShaderStorageBufferObject() {
/* 74 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 78 */     return Checks.checkFunctions(new long[] { caps.glShaderStorageBlockBinding });
/*    */   }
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
/*    */   public static void glShaderStorageBlockBinding(@NativeType("GLuint") int program, @NativeType("GLuint") int storageBlockIndex, @NativeType("GLuint") int storageBlockBinding) {
/* 93 */     GL43C.glShaderStorageBlockBinding(program, storageBlockIndex, storageBlockBinding);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBShaderStorageBufferObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */