package aoc.kingdoms.lukasz.league.puppet.sale;

import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class CooldownManager {
  public static final int BUYER_COOLDOWN_TURNS = 8;
  public static final int VASSAL_COOLDOWN_TURNS = 6;
  private static final Map<String, Integer> buyerCooldowns = new ConcurrentHashMap<String, Integer>();
  private static final Map<Integer, Integer> vassalCooldowns = new ConcurrentHashMap<Integer, Integer>();

  private CooldownManager() {}

  public static boolean isBuyerOnCooldown(int sellerCivID, int buyerCivID) {
    Integer value = buyerCooldowns.get(buildBuyerKey(sellerCivID, buyerCivID));
    return value != null && value.intValue() > getCurrentTurnID();
  }

  public static boolean isVassalOnCooldown(int vassalCivID) {
    Integer value = vassalCooldowns.get(Integer.valueOf(vassalCivID));
    return value != null && value.intValue() > getCurrentTurnID();
  }

  public static int getBuyerCooldownLeft(int sellerCivID, int buyerCivID) {
    Integer value = buyerCooldowns.get(buildBuyerKey(sellerCivID, buyerCivID));
    return value == null ? 0 : Math.max(0, value.intValue() - getCurrentTurnID());
  }

  public static int getVassalCooldownLeft(int vassalCivID) {
    Integer value = vassalCooldowns.get(Integer.valueOf(vassalCivID));
    return value == null ? 0 : Math.max(0, value.intValue() - getCurrentTurnID());
  }

  public static void startCooldown(int sellerCivID, int buyerCivID, int vassalCivID) {
    buyerCooldowns.put(buildBuyerKey(sellerCivID, buyerCivID), Integer.valueOf(getCurrentTurnID() + BUYER_COOLDOWN_TURNS));
    vassalCooldowns.put(Integer.valueOf(vassalCivID), Integer.valueOf(getCurrentTurnID() + VASSAL_COOLDOWN_TURNS));
  }

  public static void clearExpired() {
    int currentTurn = getCurrentTurnID();
    for (Map.Entry<String, Integer> entry : buyerCooldowns.entrySet()) {
      if (((Integer)entry.getValue()).intValue() <= currentTurn) {
        buyerCooldowns.remove(entry.getKey());
      }
    }
    for (Map.Entry<Integer, Integer> entry : vassalCooldowns.entrySet()) {
      if (((Integer)entry.getValue()).intValue() <= currentTurn) {
        vassalCooldowns.remove(entry.getKey());
      }
    }
  }

  private static String buildBuyerKey(int sellerCivID, int buyerCivID) {
    return sellerCivID + "_" + buyerCivID;
  }

  private static int getCurrentTurnID() {
    return Math.max(Game_Calendar.TURN_ID, Game_Calendar.TURN_ID_HOST);
  }
}
