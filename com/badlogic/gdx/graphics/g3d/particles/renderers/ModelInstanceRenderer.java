/*    */ package com.badlogic.gdx.graphics.g3d.particles.renderers;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g3d.Material;
/*    */ import com.badlogic.gdx.graphics.g3d.ModelInstance;
/*    */ import com.badlogic.gdx.graphics.g3d.attributes.BlendingAttribute;
/*    */ import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.batches.ModelInstanceParticleBatch;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch;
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
/*    */ public class ModelInstanceRenderer
/*    */   extends ParticleControllerRenderer<ModelInstanceControllerRenderData, ModelInstanceParticleBatch>
/*    */ {
/*    */   private boolean hasColor;
/*    */   private boolean hasScale;
/*    */   private boolean hasRotation;
/*    */   
/*    */   public ModelInstanceRenderer() {
/* 35 */     super(new ModelInstanceControllerRenderData());
/*    */   }
/*    */   
/*    */   public ModelInstanceRenderer(ModelInstanceParticleBatch batch) {
/* 39 */     this();
/* 40 */     setBatch((ParticleBatch<?>)batch);
/*    */   }
/*    */ 
/*    */   
/*    */   public void allocateChannels() {
/* 45 */     this.renderData.positionChannel = (ParallelArray.FloatChannel)this.controller.particles.addChannel(ParticleChannels.Position);
/*    */   }
/*    */ 
/*    */   
/*    */   public void init() {
/* 50 */     this.renderData.modelInstanceChannel = (ParallelArray.ObjectChannel<ModelInstance>)this.controller.particles.getChannel(ParticleChannels.ModelInstance);
/* 51 */     this.renderData.colorChannel = (ParallelArray.FloatChannel)this.controller.particles.getChannel(ParticleChannels.Color);
/* 52 */     this.renderData.scaleChannel = (ParallelArray.FloatChannel)this.controller.particles.getChannel(ParticleChannels.Scale);
/* 53 */     this.renderData.rotationChannel = (ParallelArray.FloatChannel)this.controller.particles.getChannel(ParticleChannels.Rotation3D);
/* 54 */     this.hasColor = (this.renderData.colorChannel != null);
/* 55 */     this.hasScale = (this.renderData.scaleChannel != null);
/* 56 */     this.hasRotation = (this.renderData.rotationChannel != null);
/*    */   }
/*    */ 
/*    */   
/*    */   public void update() {
/* 61 */     for (int i = 0, positionOffset = 0, c = this.controller.particles.size; i < c; i++, positionOffset += this.renderData.positionChannel.strideSize) {
/* 62 */       ModelInstance instance = ((ModelInstance[])this.renderData.modelInstanceChannel.data)[i];
/* 63 */       float scale = this.hasScale ? this.renderData.scaleChannel.data[i] : 1.0F;
/* 64 */       float qx = 0.0F, qy = 0.0F, qz = 0.0F, qw = 1.0F;
/* 65 */       if (this.hasRotation) {
/* 66 */         int rotationOffset = i * this.renderData.rotationChannel.strideSize;
/* 67 */         qx = this.renderData.rotationChannel.data[rotationOffset + 0];
/* 68 */         qy = this.renderData.rotationChannel.data[rotationOffset + 1];
/* 69 */         qz = this.renderData.rotationChannel.data[rotationOffset + 2];
/* 70 */         qw = this.renderData.rotationChannel.data[rotationOffset + 3];
/*    */       } 
/*    */       
/* 73 */       instance.transform.set(this.renderData.positionChannel.data[positionOffset + 0], this.renderData.positionChannel.data[positionOffset + 1], this.renderData.positionChannel.data[positionOffset + 2], qx, qy, qz, qw, scale, scale, scale);
/*    */ 
/*    */       
/* 76 */       if (this.hasColor) {
/* 77 */         int colorOffset = i * this.renderData.colorChannel.strideSize;
/* 78 */         ColorAttribute colorAttribute = (ColorAttribute)((Material)instance.materials.get(0)).get(ColorAttribute.Diffuse);
/* 79 */         BlendingAttribute blendingAttribute = (BlendingAttribute)((Material)instance.materials.get(0)).get(BlendingAttribute.Type);
/* 80 */         colorAttribute.color.r = this.renderData.colorChannel.data[colorOffset + 0];
/* 81 */         colorAttribute.color.g = this.renderData.colorChannel.data[colorOffset + 1];
/* 82 */         colorAttribute.color.b = this.renderData.colorChannel.data[colorOffset + 2];
/* 83 */         if (blendingAttribute != null)
/* 84 */           blendingAttribute.opacity = this.renderData.colorChannel.data[colorOffset + 3]; 
/*    */       } 
/*    */     } 
/* 87 */     super.update();
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleControllerComponent copy() {
/* 92 */     return new ModelInstanceRenderer(this.batch);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isCompatible(ParticleBatch<?> batch) {
/* 97 */     return batch instanceof ModelInstanceParticleBatch;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\renderers\ModelInstanceRenderer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */