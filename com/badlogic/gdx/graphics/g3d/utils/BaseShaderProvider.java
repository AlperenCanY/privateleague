/*    */ package com.badlogic.gdx.graphics.g3d.utils;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g3d.Renderable;
/*    */ import com.badlogic.gdx.graphics.g3d.Shader;
/*    */ import com.badlogic.gdx.utils.Array;
/*    */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*    */ public abstract class BaseShaderProvider
/*    */   implements ShaderProvider
/*    */ {
/* 25 */   protected Array<Shader> shaders = new Array();
/*    */ 
/*    */   
/*    */   public Shader getShader(Renderable renderable) {
/* 29 */     Shader suggestedShader = renderable.shader;
/* 30 */     if (suggestedShader != null && suggestedShader.canRender(renderable)) return suggestedShader; 
/* 31 */     for (Array.ArrayIterator<Shader> arrayIterator = this.shaders.iterator(); arrayIterator.hasNext(); ) { Shader shader1 = arrayIterator.next();
/* 32 */       if (shader1.canRender(renderable)) return shader1;  }
/*    */     
/* 34 */     Shader shader = createShader(renderable);
/* 35 */     if (!shader.canRender(renderable)) throw new GdxRuntimeException("unable to provide a shader for this renderable"); 
/* 36 */     shader.init();
/* 37 */     this.shaders.add(shader);
/* 38 */     return shader;
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract Shader createShader(Renderable paramRenderable);
/*    */   
/*    */   public void dispose() {
/* 45 */     for (Array.ArrayIterator<Shader> arrayIterator = this.shaders.iterator(); arrayIterator.hasNext(); ) { Shader shader = arrayIterator.next();
/* 46 */       shader.dispose(); }
/*    */     
/* 48 */     this.shaders.clear();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\BaseShaderProvider.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */