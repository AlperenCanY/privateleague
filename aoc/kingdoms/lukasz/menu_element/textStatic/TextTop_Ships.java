package aoc.kingdoms.lukasz.menu_element.textStatic;

import aoc.kingdoms.lukasz.jakowski.Game;

public class TextTop_Ships extends TextTop {
  public TextTop_Ships(int imageID, String sText, String sText2, int iPosX, int iPosY) {
    super(imageID, sText, sText2, iPosX, iPosY);
    setText("");
    setText2("");
    setWidthOfButton();
  }

  public String getTextToDraw() {
    return "";
  }

  public boolean getIsActiveButton() {
    return Game.menuManager.getVisibleInGame_RecruitArmy();
  }
}
