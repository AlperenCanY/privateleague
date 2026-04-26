/*    */ package com.badlogic.gdx.assets.loaders;
/*    */ 
/*    */ import com.badlogic.gdx.assets.AssetDescriptor;
/*    */ import com.badlogic.gdx.assets.AssetLoaderParameters;
/*    */ import com.badlogic.gdx.assets.AssetManager;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*    */ import com.badlogic.gdx.utils.Array;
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
/*    */ public class ShaderProgramLoader
/*    */   extends AsynchronousAssetLoader<ShaderProgram, ShaderProgramLoader.ShaderProgramParameter>
/*    */ {
/* 38 */   private String vertexFileSuffix = ".vert";
/* 39 */   private String fragmentFileSuffix = ".frag";
/*    */   
/*    */   public ShaderProgramLoader(FileHandleResolver resolver) {
/* 42 */     super(resolver);
/*    */   }
/*    */   
/*    */   public ShaderProgramLoader(FileHandleResolver resolver, String vertexFileSuffix, String fragmentFileSuffix) {
/* 46 */     super(resolver);
/* 47 */     this.vertexFileSuffix = vertexFileSuffix;
/* 48 */     this.fragmentFileSuffix = fragmentFileSuffix;
/*    */   }
/*    */ 
/*    */   
/*    */   public Array<AssetDescriptor> getDependencies(String fileName, FileHandle file, ShaderProgramParameter parameter) {
/* 53 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void loadAsync(AssetManager manager, String fileName, FileHandle file, ShaderProgramParameter parameter) {}
/*    */ 
/*    */   
/*    */   public ShaderProgram loadSync(AssetManager manager, String fileName, FileHandle file, ShaderProgramParameter parameter) {
/* 62 */     String vertFileName = null, fragFileName = null;
/* 63 */     if (parameter != null) {
/* 64 */       if (parameter.vertexFile != null) vertFileName = parameter.vertexFile; 
/* 65 */       if (parameter.fragmentFile != null) fragFileName = parameter.fragmentFile; 
/*    */     } 
/* 67 */     if (vertFileName == null && fileName.endsWith(this.fragmentFileSuffix)) {
/* 68 */       vertFileName = fileName.substring(0, fileName.length() - this.fragmentFileSuffix.length()) + this.vertexFileSuffix;
/*    */     }
/* 70 */     if (fragFileName == null && fileName.endsWith(this.vertexFileSuffix)) {
/* 71 */       fragFileName = fileName.substring(0, fileName.length() - this.vertexFileSuffix.length()) + this.fragmentFileSuffix;
/*    */     }
/* 73 */     FileHandle vertexFile = (vertFileName == null) ? file : resolve(vertFileName);
/* 74 */     FileHandle fragmentFile = (fragFileName == null) ? file : resolve(fragFileName);
/* 75 */     String vertexCode = vertexFile.readString();
/* 76 */     String fragmentCode = vertexFile.equals(fragmentFile) ? vertexCode : fragmentFile.readString();
/* 77 */     if (parameter != null) {
/* 78 */       if (parameter.prependVertexCode != null) vertexCode = parameter.prependVertexCode + vertexCode; 
/* 79 */       if (parameter.prependFragmentCode != null) fragmentCode = parameter.prependFragmentCode + fragmentCode;
/*    */     
/*    */     } 
/* 82 */     ShaderProgram shaderProgram = new ShaderProgram(vertexCode, fragmentCode);
/* 83 */     if ((parameter == null || parameter.logOnCompileFailure) && !shaderProgram.isCompiled()) {
/* 84 */       manager.getLogger().error("ShaderProgram " + fileName + " failed to compile:\n" + shaderProgram.getLog());
/*    */     }
/*    */     
/* 87 */     return shaderProgram;
/*    */   }
/*    */   
/*    */   public static class ShaderProgramParameter extends AssetLoaderParameters<ShaderProgram> {
/*    */     public String vertexFile;
/*    */     public String fragmentFile;
/*    */     public boolean logOnCompileFailure = true;
/*    */     public String prependVertexCode;
/*    */     public String prependFragmentCode;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\assets\loaders\ShaderProgramLoader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */