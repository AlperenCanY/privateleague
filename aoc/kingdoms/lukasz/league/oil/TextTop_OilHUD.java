package aoc.kingdoms.lukasz.league.oil;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.menu_element.textStatic.TextTop_Oil;
import aoc.kingdoms.lukasz.textures.Images;

public class TextTop_OilHUD extends TextTop_Oil {
  public TextTop_OilHUD() {
    super(Images.goods, "", "", 0, CFG.PADDING);
  }

  public int getPosX() {
    return Math.max(CFG.PADDING * 2, CFG.GAME_WIDTH / 2 - getWidth() / 2);
  }

  public boolean getClickable() {
    return false;
  }

  public void buildElementHover() {
    this.menuElementHover = null;
  }
}
