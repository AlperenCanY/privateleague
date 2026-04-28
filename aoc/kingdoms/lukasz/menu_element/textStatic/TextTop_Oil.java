package aoc.kingdoms.lukasz.menu_element.textStatic;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;

public class TextTop_Oil extends TextTop {
  private int lastValuePerMonth = Integer.MIN_VALUE;

  public TextTop_Oil(int imageID, String sText, String sText2, int iPosX, int iPosY) {
    super(imageID, sText, sText2, iPosX, iPosY);
  }

  public String getTextToDraw() {
    int activeCivID = Game.player.iCivID;
    int litres = LeagueOilManager.getOil(activeCivID);
    if (this.lastValue != litres) {
      setText(CFG.getNumberWithSpaces("" + litres) + "L");
      this.lastValue = litres;
    } 
    
    int litresPerMonth = LeagueOilManager.getMonthlyOilFromBuildings(activeCivID);
    if (this.lastValuePerMonth != litresPerMonth) {
      setText2(((litresPerMonth > 0) ? "+" : "") + litresPerMonth + "L");
      this.lastValuePerMonth = litresPerMonth;
    } 
    
    return super.getTextToDraw();
  }
}
