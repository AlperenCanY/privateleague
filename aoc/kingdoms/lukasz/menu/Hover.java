package aoc.kingdoms.lukasz.menu;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public interface Hover {
  void draw(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2);
  
  void drawAlwaysBelow(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2);
  
  void drawAlwaysOver(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2);
  
  void drawAlwaysOver_Mobile(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2);
  
  void drawProvinceInfo(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2);
  
  void draw_Hover(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2);
  
  void draw_HoverWithoutAnimation(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2);
}


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\Hover.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */