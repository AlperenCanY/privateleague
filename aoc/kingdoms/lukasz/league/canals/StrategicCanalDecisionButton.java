package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;

public abstract class StrategicCanalDecisionButton extends ButtonGame {
  public StrategicCanalDecisionButton(String text, int posX, int posY, int width, boolean clickable) {
    super(text, aoc.kingdoms.lukasz.jakowski.CFG.FONT_REGULAR, -1, posX, posY, width, clickable);
  }

  protected void executeDecision(StrategicCanal canal, CanalDecision decision) {
    if (canal == null || decision == null) {
      Game.menuManager.addToast_Error("Kanal karari su an uygulanamiyor.");
      return;
    }
    if (!StrategicCanalDecisionService.canExecuteDecision(Game.player.iCivID, canal, decision)) {
      Game.menuManager.addToast_Error("Bu karar su an kullanilamaz.");
      return;
    }
    if (StrategicCanalDecisionService.executeDecision(Game.player.iCivID, canal, decision)) {
      StrategicCanalPopup.open(new aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanals());
    }
  }
}
