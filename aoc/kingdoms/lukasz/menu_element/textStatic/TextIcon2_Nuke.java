package aoc.kingdoms.lukasz.menu_element.textStatic;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextIcon2_Nuke extends TextIcon2 {
  public TextIcon2_Nuke(String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight) {
    super(sText, imageID, nPosX, nPosY, nWidth, nHeight);
    setClickable(false);
    setVisible(false);
    setWidth(0);
    setHeight(0);
  }

  public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}

  public boolean canBeHovered() {
    return false;
  }
}
