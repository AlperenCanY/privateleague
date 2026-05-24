package aoc.kingdoms.lukasz.league;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menus.Dialog;
import aoc.kingdoms.lukasz.textures.Image;
import aoc.kingdoms.lukasz.textures.ImageManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;

public final class LeagueGifLeaders {
  private static final String SETTINGS_FILE = "league_gif_leaders.cfg";
  private static final String NORMAL_BASE = "game/rulers/";
  private static final String GIF_BASE = "game/gifLeaders/";
  private static boolean loaded = false;
  private static boolean enabled = false;
  private static boolean pendingEnabled = true;

  private LeagueGifLeaders() {}

  public static boolean isEnabled() {
    load();
    return enabled;
  }

  public static void requestToggleDialog() {
    pendingEnabled = !isEnabled();
    Dialog.setDialogType(Dialog.DialogType.LEAGUE_GIF_LEADERS);
  }

  public static String getDialogTitle() {
    return pendingEnabled ? "Lider giflerini açmak istiyor musun?" : "Lider giflerini kapatmak istiyor musun?";
  }

  public static void confirmPendingToggle() {
    setEnabled(pendingEnabled);
  }

  public static FileHandle findRulerDataFile(int civID, String civTag) {
    String realTag = null;
    try {
      realTag = Game.getCiv(civID).realTag;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }

    if (isEnabled()) {
      FileHandle gifFile = findRulerDataFileInBase(GIF_BASE, civTag, realTag);
      if (gifFile != null) {
        return gifFile;
      }
    }

    return findRulerDataFileInBase(NORMAL_BASE, civTag, realTag);
  }

  public static String resolveRulerImagePath(String imageID) {
    if (imageID == null || imageID.length() == 0) {
      return null;
    }

    if (isEnabled()) {
      String gifPath = resolveRulerImagePathInBase(GIF_BASE, imageID);
      if (gifPath != null) {
        return gifPath;
      }
    }

    return resolveRulerImagePathInBase(NORMAL_BASE, imageID);
  }

  public static Image loadRulerPortrait(String imageID) {
    if (imageID == null || imageID.length() == 0) {
      return null;
    }

    if (isEnabled()) {
      FileHandle gifFile = findRulerImageFileInBase(GIF_BASE, imageID, ".gif");
      if (gifFile != null) {
        Image gifImage = LeagueGifImage.load(gifFile);
        if (gifImage != null) {
          return gifImage;
        }
      }

      String gifPngPath = resolveRulerImagePathInBase(GIF_BASE, imageID);
      if (gifPngPath != null) {
        return new Image(ImageManager.loadTexture_RGB888(gifPngPath), TextureFilter.Linear, TextureWrap.ClampToEdge);
      }
    }

    String normalPath = resolveRulerImagePathInBase(NORMAL_BASE, imageID);
    if (normalPath != null) {
      return new Image(ImageManager.loadTexture_RGB888(normalPath), TextureFilter.Linear, TextureWrap.ClampToEdge);
    }

    return null;
  }

  private static FileHandle findRulerDataFileInBase(String base, String civTag, String realTag) {
    FileHandle file = loadExisting(base + civTag + ".json");
    if (file != null) {
      return file;
    }

    file = loadExisting(base + realTag + ".json");
    if (file != null) {
      return file;
    }

    FileHandle link = loadExisting(base + "link/" + realTag + ".txt");
    if (link != null) {
      try {
        String linkedTag = link.readString().trim();
        return loadExisting(base + linkedTag + ".json");
      } catch (Exception ex) {
        CFG.exceptionStack(ex);
      }
    }

    return null;
  }

  private static String resolveRulerImagePathInBase(String base, String imageID) {
    String normalizedImageID = stripKnownImageExtension(imageID);
    String path = base + "rulersImages/" + CFG.getRescouresPath_Short() + normalizedImageID + ".png";
    if (FileManager.loadFile(path).exists()) {
      return path;
    }

    path = base + "rulersImages/" + CFG.getRescouresPath_Short_H() + normalizedImageID + ".png";
    if (FileManager.loadFile(path).exists()) {
      return path;
    }

    return null;
  }

  private static FileHandle findRulerImageFileInBase(String base, String imageID, String extension) {
    String normalizedImageID = stripKnownImageExtension(imageID);
    FileHandle file = loadExisting(base + "rulersImages/" + CFG.getRescouresPath_Short() + normalizedImageID + extension);
    if (file != null) {
      return file;
    }

    return loadExisting(base + "rulersImages/" + CFG.getRescouresPath_Short_H() + normalizedImageID + extension);
  }

  private static String stripKnownImageExtension(String imageID) {
    String lower = imageID.toLowerCase();
    if (lower.endsWith(".png") || lower.endsWith(".gif")) {
      return imageID.substring(0, imageID.length() - 4);
    }
    return imageID;
  }

  private static FileHandle loadExisting(String path) {
    if (path == null || path.indexOf("null") >= 0) {
      return null;
    }

    FileHandle file = FileManager.loadFile(path);
    return file.exists() ? file : null;
  }

  private static void setEnabled(boolean value) {
    enabled = value;
    loaded = true;
    save();
  }

  private static void load() {
    if (loaded) {
      return;
    }

    loaded = true;
    try {
      FileHandle file = Gdx.files.local(SETTINGS_FILE);
      enabled = file.exists() && "true".equalsIgnoreCase(file.readString().trim());
    } catch (Exception ex) {
      enabled = false;
    }
  }

  private static void save() {
    try {
      Gdx.files.local(SETTINGS_FILE).writeString(enabled ? "true" : "false", false);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
