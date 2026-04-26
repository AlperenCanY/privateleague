package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Matrix4;

public interface ImmediateModeRenderer {
  void begin(Matrix4 paramMatrix4, int paramInt);
  
  void flush();
  
  void color(Color paramColor);
  
  void color(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
  
  void color(float paramFloat);
  
  void texCoord(float paramFloat1, float paramFloat2);
  
  void normal(float paramFloat1, float paramFloat2, float paramFloat3);
  
  void vertex(float paramFloat1, float paramFloat2, float paramFloat3);
  
  void end();
  
  int getNumVertices();
  
  int getMaxVertices();
  
  void dispose();
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\ImmediateModeRenderer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */