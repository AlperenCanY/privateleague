package aoc.kingdoms.lukasz.league.oil;

import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;

public final class LeagueOilAssets {
  private static int oilBarImage = -1;

  private LeagueOilAssets() {}

  public static int getOilBarImage() {
    if (oilBarImage < 0) {
      try {
        if (!FileManager.loadFile("ui/league/oil_bar.png").exists()) {
          oilBarImage = Images.goods;
          return oilBarImage;
        }
        oilBarImage = ImageManager.addImage("ui/league/oil_bar.png");
      } catch (Exception exception) {
        oilBarImage = Images.goods;
      } 
    }
    
    return oilBarImage;
  }
}
