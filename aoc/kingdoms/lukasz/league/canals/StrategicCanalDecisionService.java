package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import java.util.ArrayList;
import java.util.List;

public final class StrategicCanalDecisionService {
  public static final float MILITARIZE_COST = 350.0F;
  public static final float REPAIR_COST = 500.0F;

  private StrategicCanalDecisionService() {}

  public static boolean CanExecuteDecision(int countryId, StrategicCanal canal, String decisionId) {
    return canExecuteDecision(countryId, canal, CanalDecision.fromId(decisionId));
  }

  public static boolean canExecuteDecision(int countryId, StrategicCanal canal, CanalDecision decision) {
    try {
      if (decision == null || canal == null || countryId <= 0 || canal.controllerCountryId != countryId) {
        return false;
      }
      if (!canal.allowsDecision(decision)) {
        return false;
      }
      if (usesCooldown(decision) && getCooldownRemaining(canal, decision) > 0) {
        return false;
      }
      switch (decision) {
        case IncreaseTransitFee:
          return (canal.status == CanalStatus.Open || canal.status == CanalStatus.ClosedToEnemies);
        case CloseToEnemies:
          return (canal.canBeClosed && canal.status == CanalStatus.Open);
        case OpenCanal:
          return (canal.status == CanalStatus.ClosedToEnemies || canal.status == CanalStatus.FullyClosed);
        case MilitarizeCanalZone:
          return (Game.getCiv(countryId).fGold >= MILITARIZE_COST);
        case RepairCanal:
          return (canal.status == CanalStatus.Damaged && Game.getCiv(countryId).fGold >= REPAIR_COST);
      }
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
    }
    return false;
  }

  public static boolean ExecuteDecision(int countryId, StrategicCanal canal, String decisionId) {
    return executeDecision(countryId, canal, CanalDecision.fromId(decisionId));
  }

  public static boolean executeDecision(int countryId, StrategicCanal canal, CanalDecision decision) {
    try {
      if (!canExecuteDecision(countryId, canal, decision)) {
        return false;
      }
      switch (decision) {
        case IncreaseTransitFee:
          canal.transitFeeMultiplier = Math.min(canal.transitFeeMultiplier + 0.25F, 10.0F);
          canal.decisionCooldowns.remove(decision.id);
          adjustAllRelations(countryId, -3.0F);
          Game.menuManager.addToastGold("Kanal gelirleri artti.", aoc.kingdoms.lukasz.textures.Images.gold);
          break;
        case CloseToEnemies:
          canal.status = CanalStatus.ClosedToEnemies;
          canal.blockedCountries.clear();
          canal.blockedCountries.addAll(getEnemyCountries(countryId));
          canal.decisionCooldowns.remove(decision.id);
          adjustListedRelations(countryId, canal.blockedCountries, -8.0F);
          Game.menuManager.addToast_Error("Kanal dusman devletlere kapatildi.");
          break;
        case OpenCanal:
          canal.status = CanalStatus.Open;
          canal.blockedCountries.clear();
          canal.transitFeeMultiplier = Math.max(1.0F, canal.transitFeeMultiplier);
          canal.decisionCooldowns.remove(decision.id);
          Game.menuManager.addToastPositive("Kanal", "yeniden acildi.", aoc.kingdoms.lukasz.textures.Images.diplomacy);
          break;
        case MilitarizeCanalZone:
          Game.getCiv(countryId).addGold(-MILITARIZE_COST);
          canal.militarized = true;
          applyCooldown(canal, decision, 36);
          adjustAllRelations(countryId, -2.0F);
          Game.menuManager.addToastPositive("Kanal bolgesi", "askerilestirildi.", aoc.kingdoms.lukasz.textures.Images.vassal);
          break;
        case RepairCanal:
          Game.getCiv(countryId).addGold(-REPAIR_COST);
          canal.repairProgress = 3;
          canal.damagedUntilTurn = Game_Calendar.TURN_ID + 90;
          applyCooldown(canal, decision, 6);
          Game.menuManager.addToastGold("Kanal tamir calismalari basladi.", aoc.kingdoms.lukasz.textures.Images.gold);
          break;
      }
      StrategicCanalManager.recalculateCanal(canal.id, true);
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  public static void applyCooldown(StrategicCanal canal, CanalDecision decision, int months) {
    if (canal != null && decision != null) {
      canal.decisionCooldowns.put(decision.id, Integer.valueOf(Math.max(0, months)));
    }
  }

  public static int getCooldownRemaining(StrategicCanal canal, CanalDecision decision) {
    if (canal == null || decision == null) {
      return 0;
    }
    Integer value = (Integer)canal.decisionCooldowns.get(decision.id);
    return (value == null) ? 0 : Math.max(0, value.intValue());
  }

  private static boolean usesCooldown(CanalDecision decision) {
    return (decision == CanalDecision.MilitarizeCanalZone || decision == CanalDecision.RepairCanal);
  }

  public static void monthlyCooldownTick(StrategicCanal canal) {
    if (canal == null || canal.decisionCooldowns.isEmpty()) {
      return;
    }
    List<String> keys = new ArrayList<String>(canal.decisionCooldowns.keySet());
    for (int i = 0; i < keys.size(); i++) {
      String key = (String)keys.get(i);
      Integer value = (Integer)canal.decisionCooldowns.get(key);
      if (value == null) {
        continue;
      }
      int next = value.intValue() - 1;
      if (next <= 0) {
        canal.decisionCooldowns.remove(key);
      } else {
        canal.decisionCooldowns.put(key, Integer.valueOf(next));
      }
    }
  }

  private static boolean hasEnemyCountries(int countryId) {
    return !getEnemyCountries(countryId).isEmpty();
  }

  public static boolean isCountryBlocked(StrategicCanal canal, int targetCountryId) {
    return (canal != null && targetCountryId > 0 && canal.blockedCountries != null && canal.blockedCountries.contains(Integer.valueOf(targetCountryId)));
  }

  public static boolean setCountryBlocked(int countryId, StrategicCanal canal, int targetCountryId, boolean blocked) {
    try {
      if (canal == null || countryId <= 0 || targetCountryId <= 0 || canal.controllerCountryId != countryId) {
        return false;
      }
      if (targetCountryId == countryId || targetCountryId >= Game.getCivsSize() || Game.getCiv(targetCountryId).getNumOfProvinces() <= 0) {
        return false;
      }
      boolean changed = false;
      if (blocked) {
        if (!canal.blockedCountries.contains(Integer.valueOf(targetCountryId))) {
          canal.blockedCountries.add(Integer.valueOf(targetCountryId));
          changed = true;
        }
      } else if (canal.blockedCountries.remove(Integer.valueOf(targetCountryId))) {
        changed = true;
      } 
      if (!changed) {
        return false;
      }
      if (canal.blockedCountries.isEmpty()) {
        if (canal.status == CanalStatus.ClosedToEnemies) {
          canal.status = CanalStatus.Open;
        }
      } else if (canal.status == CanalStatus.Open) {
        canal.status = CanalStatus.ClosedToEnemies;
      } 
      StrategicCanalManager.recalculateCanal(canal.id, true);
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  public static boolean toggleBlockedCountry(int countryId, StrategicCanal canal, int targetCountryId) {
    return setCountryBlocked(countryId, canal, targetCountryId, !isCountryBlocked(canal, targetCountryId));
  }

  public static boolean clearBlockedCountries(int countryId, StrategicCanal canal) {
    try {
      if (canal == null || countryId <= 0 || canal.controllerCountryId != countryId) {
        return false;
      }
      if (canal.blockedCountries.isEmpty() && canal.status != CanalStatus.ClosedToEnemies) {
        return false;
      }
      canal.blockedCountries.clear();
      if (canal.status == CanalStatus.ClosedToEnemies) {
        canal.status = CanalStatus.Open;
      }
      StrategicCanalManager.recalculateCanal(canal.id, true);
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  public static boolean blockEnemyCountries(int countryId, StrategicCanal canal) {
    try {
      if (canal == null || countryId <= 0 || canal.controllerCountryId != countryId) {
        return false;
      }
      canal.blockedCountries.clear();
      canal.blockedCountries.addAll(getEnemyCountries(countryId));
      canal.status = canal.blockedCountries.isEmpty() ? CanalStatus.Open : CanalStatus.ClosedToEnemies;
      StrategicCanalManager.recalculateCanal(canal.id, true);
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  public static boolean adjustTransitFee(int countryId, StrategicCanal canal, float delta) {
    try {
      if (canal == null || countryId <= 0 || canal.controllerCountryId != countryId || !canal.canChargeTransitFee) {
        return false;
      }
      float next = Math.max(1.0F, Math.min(10.0F, canal.transitFeeMultiplier + delta));
      if (Math.abs(next - canal.transitFeeMultiplier) < 0.001F) {
        return false;
      }
      canal.transitFeeMultiplier = next;
      StrategicCanalManager.recalculateCanal(canal.id, true);
      return true;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  private static List<Integer> getEnemyCountries(int countryId) {
    List<Integer> out = new ArrayList<Integer>();
    for (int i = 1; i < Game.getCivsSize(); i++) {
      if (i != countryId && Game.getCiv(i).getNumOfProvinces() > 0 && DiplomacyManager.isAtWar(countryId, i)) {
        out.add(Integer.valueOf(i));
      }
    }
    return out;
  }

  private static void adjustAllRelations(int countryId, float delta) {
    for (int i = 1; i < Game.getCivsSize(); i++) {
      if (i != countryId && Game.getCiv(i).getNumOfProvinces() > 0) {
        Game.getCiv(countryId).diplomacy.updateRelation(countryId, i, delta);
        Game.getCiv(i).diplomacy.updateRelation(i, countryId, delta);
      }
    }
  }

  private static void adjustListedRelations(int countryId, List<Integer> others, float delta) {
    for (int i = 0; i < others.size(); i++) {
      int otherId = ((Integer)others.get(i)).intValue();
      if (otherId > 0 && otherId < Game.getCivsSize()) {
        Game.getCiv(countryId).diplomacy.updateRelation(countryId, otherId, delta);
        Game.getCiv(otherId).diplomacy.updateRelation(otherId, countryId, delta);
      }
    }
  }
}
