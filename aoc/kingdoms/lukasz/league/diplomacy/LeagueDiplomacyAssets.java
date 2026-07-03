package aoc.kingdoms.lukasz.league.diplomacy;

import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;

public class LeagueDiplomacyAssets {
  private static int embargoImage = -1;
  private static int coalitionImage = -1;

  public static int getEmbargoImage() {
    if (embargoImage < 0) {
      try {
        embargoImage = ImageManager.addImage("ui/league/ambargo.png");
      } catch (Exception exception) {
        embargoImage = Images.diplomacy;
      }
    }
    return embargoImage;
  }

  public static int getCoalitionImage() {
    if (coalitionImage < 0) {
      try {
        coalitionImage = ImageManager.addImage("ui/league/koalisyon.png");
      } catch (Exception exception) {
        coalitionImage = Images.war;
      }
    }
    return coalitionImage;
  }
}
