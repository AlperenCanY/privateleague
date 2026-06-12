package com.badlogic.gdx.net;

import com.badlogic.gdx.utils.Disposable;
import java.io.InputStream;
import java.io.OutputStream;

public interface Socket extends Disposable {
  boolean isConnected();
  
  InputStream getInputStream();
  
  OutputStream getOutputStream();
  
  String getRemoteAddress();
}


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\net\Socket.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */