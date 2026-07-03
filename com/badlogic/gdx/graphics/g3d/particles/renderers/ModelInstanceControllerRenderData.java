package com.badlogic.gdx.graphics.g3d.particles.renderers;

import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;

public class ModelInstanceControllerRenderData extends ParticleControllerRenderData {
  public ParallelArray.ObjectChannel<ModelInstance> modelInstanceChannel;
  
  public ParallelArray.FloatChannel colorChannel;
  
  public ParallelArray.FloatChannel scaleChannel;
  
  public ParallelArray.FloatChannel rotationChannel;
}


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\graphics\g3d\particles\renderers\ModelInstanceControllerRenderData.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */