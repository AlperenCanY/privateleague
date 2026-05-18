package aoc.kingdoms.lukasz.menus.Multi;

import aoc.kingdoms.lukasz.jakowski.Steam.Multi.VDSClient;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;

class MultiGames$2 extends ButtonGame {
  final MultiGames this$0;

  MultiGames$2(MultiGames multiGames, String text, int fontId, int x, int y, int width, int height, boolean clickable) {
    super(text, fontId, x, y, width, height, clickable);
    this.this$0 = multiGames;
  }

  public void actionElement() {
    VDSClient.requestLobbyList();
  }
}
