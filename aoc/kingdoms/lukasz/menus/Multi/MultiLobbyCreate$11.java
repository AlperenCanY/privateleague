package aoc.kingdoms.lukasz.menus.Multi;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient;
import aoc.kingdoms.lukasz.menu.View;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.textures.Images;

class MultiLobbyCreate$11 extends ButtonGame {
  MultiLobbyCreate$11(MultiLobbyCreate multiLobbyCreate, String text, int fontID, int imageID, int x, int y, int width, boolean clickable) {
    super(text, fontID, imageID, x, y, width, clickable);
  }

  public void actionElement() {
    if (MultiLobbyCreate.sName.length() <= 0) {
      Game.menuManager.addToast_Error(Game.lang.get("Name"), Images.x);
      return;
    }

    if (MultiLobbyCreate.visibilityType) {
      MultiLobbyCreate.password = "";
    }

    SteamMultiManager.createLobby();
    if (!VDSClient.isEnabled()) {
      Game.menuManager.setViewID(View.MULTIPLAYER_LOBBY);
    }
  }
}
