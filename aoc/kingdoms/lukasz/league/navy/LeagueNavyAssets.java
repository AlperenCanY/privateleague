package aoc.kingdoms.lukasz.league.navy;

import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;

public final class LeagueNavyAssets {
  private static int shipButtonImage = -1;

  private LeagueNavyAssets() {}

  public static int getShipButtonImage() {
    if (shipButtonImage < 0) {
      try {
        if (!FileManager.loadFile("ui/league/gemi.png").exists()) {
          shipButtonImage = Images.manpower;
          return shipButtonImage;
        }
        shipButtonImage = ImageManager.addImage("ui/league/gemi.png");
      } catch (Exception exception) {
        shipButtonImage = Images.manpower;
      } 
    }
    
    return shipButtonImage;
  }
}
