package aoc.kingdoms.lukasz.menus.Multi;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.textures.Images;

class MultiPassword$3 extends ButtonGame {
  final MultiPassword this$0;

  MultiPassword$3(MultiPassword multiPassword, String text, int fontId, int x, int y, int width, int height, boolean clickable) {
    super(text, fontId, x, y, width, height, clickable);
    this.this$0 = multiPassword;
  }

  public void actionElement() {
    try {
      SteamMultiManager.Lobby_MultiData lobby = (SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(MultiPassword.lobbyID);
      MultiGames$5.joinLobby(lobby, MultiPassword.password);
    } catch (Exception exception) {
      Game.menuManager.addToast_Error(Game.lang.get("Error"), Images.x);
    }
  }
}
