/*    */ package com.badlogic.gdx.graphics.g3d.particles.renderers;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.ParticleController;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent;
/*    */ import com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ParticleControllerControllerRenderer
/*    */   extends ParticleControllerRenderer
/*    */ {
/*    */   ParallelArray.ObjectChannel<ParticleController> controllerChannel;
/*    */   
/*    */   public void init() {
/* 34 */     this.controllerChannel = (ParallelArray.ObjectChannel<ParticleController>)this.controller.particles.getChannel(ParticleChannels.ParticleController);
/* 35 */     if (this.controllerChannel == null) {
/* 36 */       throw new GdxRuntimeException("ParticleController channel not found, specify an influencer which will allocate it please.");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void update() {
/* 42 */     for (int i = 0, c = this.controller.particles.size; i < c; i++) {
/* 43 */       ((ParticleController[])this.controllerChannel.data)[i].draw();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleControllerComponent copy() {
/* 49 */     return new ParticleControllerControllerRenderer();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isCompatible(ParticleBatch batch) {
/* 54 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\renderers\ParticleControllerControllerRenderer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */