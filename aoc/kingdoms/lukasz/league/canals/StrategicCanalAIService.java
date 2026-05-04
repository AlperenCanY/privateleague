package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;

public final class StrategicCanalAIService {
  private StrategicCanalAIService() {}

  public static void EvaluateCanalDecisions(int countryId, StrategicCanal canal) {
    try {
      if (countryId <= 0 || canal == null || Game.player.iCivID == countryId || canal.controllerCountryId != countryId) {
        return;
      }
      boolean atWar = false;
      for (int i = 1; i < Game.getCivsSize(); i++) {
        if (i != countryId && DiplomacyManager.isAtWar(countryId, i)) {
          atWar = true;
          break;
        }
      }
      if (canal.status == CanalStatus.Damaged && StrategicCanalDecisionService.canExecuteDecision(countryId, canal, CanalDecision.RepairCanal) && Game.oR.nextInt(100) < 35) {
        StrategicCanalDecisionService.executeDecision(countryId, canal, CanalDecision.RepairCanal);
        return;
      }
      if (atWar && canal.status == CanalStatus.Open && StrategicCanalDecisionService.canExecuteDecision(countryId, canal, CanalDecision.CloseToEnemies) && Game.oR.nextInt(100) < 18) {
        StrategicCanalDecisionService.executeDecision(countryId, canal, CanalDecision.CloseToEnemies);
        return;
      }
      if (!atWar && canal.status == CanalStatus.ClosedToEnemies && StrategicCanalDecisionService.canExecuteDecision(countryId, canal, CanalDecision.OpenCanal) && Game.oR.nextInt(100) < 25) {
        StrategicCanalDecisionService.executeDecision(countryId, canal, CanalDecision.OpenCanal);
        return;
      }
      if (!atWar && Game.getCiv(countryId).fGold < 500.0F && StrategicCanalDecisionService.canExecuteDecision(countryId, canal, CanalDecision.IncreaseTransitFee) && Game.oR.nextInt(100) < 15) {
        StrategicCanalDecisionService.executeDecision(countryId, canal, CanalDecision.IncreaseTransitFee);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
  }
}
