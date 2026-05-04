package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import java.util.List;

public final class StrategicCanalEventService {
  private StrategicCanalEventService() {}

  public static void TryTriggerCanalEvents() {
    try {
      List<StrategicCanal> canals = StrategicCanalManager.getCanals();
      for (int i = 0; i < canals.size(); i++) {
        StrategicCanal canal = (StrategicCanal)canals.get(i);
        if (canal == null || canal.controllerCountryId <= 0 || canal.status == CanalStatus.Damaged) {
          continue;
        }
        if (isControllerAtWar(canal.controllerCountryId) && Game.oR.nextInt(100) < 2) {
          canal.status = CanalStatus.Damaged;
          canal.damagedUntilTurn = -1;
          canal.repairProgress = 0;
          if (Game.player.iCivID == canal.controllerCountryId) {
            Game.menuManager.addToast_Error("Kanal sabotaj sonucu hasar aldi.");
          }
        } else if (canal.status == CanalStatus.Open && !isControllerAtWar(canal.controllerCountryId) && Game.oR.nextInt(100) < 3) {
          canal.transitFeeMultiplier = Math.max(canal.transitFeeMultiplier, 1.1F);
          if (Game.player.iCivID == canal.controllerCountryId) {
            Game.menuManager.addToastGold("Kanal gelirleri artti.", aoc.kingdoms.lukasz.textures.Images.gold);
          }
        }
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }

  private static boolean isControllerAtWar(int civId) {
    for (int i = 1; i < Game.getCivsSize(); i++) {
      if (i != civId && DiplomacyManager.isAtWar(civId, i)) {
        return true;
      }
    }
    return false;
  }
}
