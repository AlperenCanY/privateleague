/*    */ package com.badlogic.gdx.graphics.g3d.utils;
/*    */ 
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import com.badlogic.gdx.graphics.g3d.Renderable;
/*    */ import com.badlogic.gdx.graphics.g3d.Shader;
/*    */ import com.badlogic.gdx.graphics.g3d.shaders.DefaultShader;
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
/*    */ public class DefaultShaderProvider
/*    */   extends BaseShaderProvider
/*    */ {
/*    */   public final DefaultShader.Config config;
/*    */   
/*    */   public DefaultShaderProvider(DefaultShader.Config config) {
/* 28 */     this.config = (config == null) ? new DefaultShader.Config() : config;
/*    */   }
/*    */   
/*    */   public DefaultShaderProvider(String vertexShader, String fragmentShader) {
/* 32 */     this(new DefaultShader.Config(vertexShader, fragmentShader));
/*    */   }
/*    */   
/*    */   public DefaultShaderProvider(FileHandle vertexShader, FileHandle fragmentShader) {
/* 36 */     this(vertexShader.readString(), fragmentShader.readString());
/*    */   }
/*    */   
/*    */   public DefaultShaderProvider() {
/* 40 */     this(null);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Shader createShader(Renderable renderable) {
/* 45 */     return (Shader)new DefaultShader(renderable, this.config);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\DefaultShaderProvider.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */