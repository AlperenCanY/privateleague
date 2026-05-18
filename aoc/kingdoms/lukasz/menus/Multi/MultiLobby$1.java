package aoc.kingdoms.lukasz.menus.Multi;

import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
import aoc.kingdoms.lukasz.menus.LeagueVDSMenuBridge;

class MultiLobby$1 extends ButtonGame {
  final MultiLobby this$0;

  MultiLobby$1(MultiLobby multiLobby, String text, int fontID, int imageID, int x, int y, int width, boolean clickable) {
    super(text, fontID, imageID, x, y, width, clickable);
    this.this$0 = multiLobby;
  }

  public void actionElement() {
    LeagueVDSMenuBridge.leaveLobbyBack();
  }
}
