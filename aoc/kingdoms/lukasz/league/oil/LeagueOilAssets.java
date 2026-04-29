package aoc.kingdoms.lukasz.league.oil;

import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;

public final class LeagueOilAssets {
  private static int oilBarImage = -1;

  private LeagueOilAssets() {}

  public static int getOilBarImage() {
    if (oilBarImage < 0) {
      try {
        oilBarImage = ImageManager.addImage("ui/league/oil_bar.png");
      } catch (Exception exception) {
        oilBarImage = Images.goods;
      } 
    }
    
    return oilBarImage;
  }
}
