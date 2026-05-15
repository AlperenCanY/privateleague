package com.badlogic.gdx.graphics;

public interface CubemapData {
  boolean isPrepared();
  
  void prepare();
  
  void consumeCubemapData();
  
  int getWidth();
  
  int getHeight();
  
  boolean isManaged();
}


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\com\badlogic\gdx\graphics\CubemapData.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */