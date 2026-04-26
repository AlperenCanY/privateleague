/*    */ package com.badlogic.gdx.graphics.g3d;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g3d.model.MeshPart;
/*    */ import com.badlogic.gdx.math.Matrix4;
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
/*    */ public class Renderable
/*    */ {
/* 65 */   public final Matrix4 worldTransform = new Matrix4();
/*    */   
/* 67 */   public final MeshPart meshPart = new MeshPart();
/*    */ 
/*    */ 
/*    */   
/*    */   public Material material;
/*    */ 
/*    */   
/*    */   public Environment environment;
/*    */ 
/*    */   
/*    */   public Matrix4[] bones;
/*    */ 
/*    */   
/*    */   public Shader shader;
/*    */ 
/*    */   
/*    */   public Object userData;
/*    */ 
/*    */ 
/*    */   
/*    */   public Renderable set(Renderable renderable) {
/* 88 */     this.worldTransform.set(renderable.worldTransform);
/* 89 */     this.material = renderable.material;
/* 90 */     this.meshPart.set(renderable.meshPart);
/* 91 */     this.bones = renderable.bones;
/* 92 */     this.environment = renderable.environment;
/* 93 */     this.shader = renderable.shader;
/* 94 */     this.userData = renderable.userData;
/* 95 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\Renderable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */