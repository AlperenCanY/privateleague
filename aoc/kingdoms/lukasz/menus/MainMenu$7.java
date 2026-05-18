package aoc.kingdoms.lukasz.menus;

import aoc.kingdoms.lukasz.menu_element.button.ButtonGame2Sparks;

class MainMenu$7 extends ButtonGame2Sparks {
  MainMenu$7(MainMenu mainMenu, String text, int fontID, int imageID, int x, int y, int width, boolean clickable) {
    super(text, fontID, imageID, x, y, width, clickable);
  }

  public void actionElement() {
    LeagueVDSMenuBridge.actionMultiplayer();
  }
}
