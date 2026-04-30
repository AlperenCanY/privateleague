package aoc.kingdoms.lukasz.league.resources;

import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;

public final class LeagueResourceMarketAssets {
  private static int marketButtonImage = -1;

  private LeagueResourceMarketAssets() {}

  public static int getMarketButtonImage() {
    if (marketButtonImage < 0) {
      try {
        if (!FileManager.loadFile("ui/league/kaynaklar.png").exists()) {
          marketButtonImage = Images.goods;
          return marketButtonImage;
        }
        marketButtonImage = ImageManager.addImage("ui/league/kaynaklar.png");
      } catch (Exception exception) {
        marketButtonImage = Images.goods;
      } 
    }
    
    return marketButtonImage;
  }
}
