package com.badlogic.gdx.graphics.g3d.environment;

import com.badlogic.gdx.graphics.g3d.utils.TextureDescriptor;
import com.badlogic.gdx.math.Matrix4;

public interface ShadowMap {
  Matrix4 getProjViewTrans();
  
  TextureDescriptor getDepthMap();
}


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\graphics\g3d\environment\ShadowMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */