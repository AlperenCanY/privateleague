package aoc.kingdoms.lukasz.league.puppet.sale;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
import java.util.List;

public final class VassalSaleAI {
  private VassalSaleAI() {}

  public static float calculateAcceptanceScore(int sellerCivID, int buyerCivID, int vassalCivID, float askedPrice) {
    try {
      float vassalValue = VassalValueCalculator.getTotalValue(vassalCivID, buyerCivID);
      float score = vassalValue;
      score += getStrategicProximityBonus(buyerCivID, vassalCivID);
      score += getRelationBonus(sellerCivID, buyerCivID);
      score += getAdjacencyBonus(buyerCivID, vassalCivID);
      score += getResourceBonus(vassalCivID);
      score -= getPricePenalty(vassalCivID, buyerCivID, askedPrice);
      score -= getDistancePenalty(buyerCivID, vassalCivID);
      score -= getRevoltRiskPenalty(vassalCivID);
      score -= getLowFundsPenalty(buyerCivID, askedPrice);
      if (DiplomacyManager.isAtWar(sellerCivID, buyerCivID) || sellerAtWar(sellerCivID)) {
        score -= 18.0F;
      }
      return score;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return -100.0F;
    }
  }

  public static int getAcceptancePercent(float score) {
    if (score >= 90.0F) {
      return 92;
    }
    if (score >= 70.0F) {
      return 76;
    }
    if (score >= 55.0F) {
      return 58;
    }
    if (score >= 40.0F) {
      return 42;
    }
    if (score >= 20.0F) {
      return 24;
    }
    return 8;
  }

  public static boolean shouldAccept(int sellerCivID, int buyerCivID, int vassalCivID, float askedPrice) {
    if (Game.getCiv(buyerCivID).fGold < askedPrice) {
      return false;
    }
    return calculateAcceptanceScore(sellerCivID, buyerCivID, vassalCivID, askedPrice) >= 40.0F;
  }

  public static float calculateAcceptanceScore(int sellerCivID, int buyerCivID, List<Integer> vassalCivIDs, float askedPrice) {
    float score = 0.0F;
    for (int i = 0; i < vassalCivIDs.size(); i++) {
      score += calculateAcceptanceScore(sellerCivID, buyerCivID, ((Integer)vassalCivIDs.get(i)).intValue(), 0.0F);
    }
    score -= getPackagePricePenalty(vassalCivIDs, buyerCivID, askedPrice);
    score -= getLowFundsPenalty(buyerCivID, askedPrice);
    return score;
  }

  public static boolean shouldAccept(int sellerCivID, int buyerCivID, int[] vassalCivIDs, float askedPrice) {
    if (Game.getCiv(buyerCivID).fGold < askedPrice) {
      return false;
    }
    return calculateAcceptanceScore(sellerCivID, buyerCivID, toList(vassalCivIDs), askedPrice) >= 40.0F;
  }

  private static float getStrategicProximityBonus(int buyerCivID, int vassalCivID) {
    return Math.min(24.0F, VassalValueCalculator.getStrategicValue(vassalCivID, buyerCivID) * 0.45F);
  }

  private static float getRelationBonus(int sellerCivID, int buyerCivID) {
    return Math.max(-10.0F, Math.min(22.0F, Game.getCiv(buyerCivID).diplomacy.getRelation(sellerCivID) / 5.0F));
  }

  private static float getAdjacencyBonus(int buyerCivID, int vassalCivID) {
    float out = 0.0F;
    for (int i = 0; i < Game.getCiv(vassalCivID).getNumOfProvinces(); i++) {
      if (VassalValueCalculator.isAdjacentToBuyer(Game.getCiv(vassalCivID).getProvinceID(i), buyerCivID)) {
        out += 8.0F;
      }
    }
    return Math.min(24.0F, out);
  }

  private static float getResourceBonus(int vassalCivID) {
    return VassalValueCalculator.getResourceValue(vassalCivID) + LeagueOilManager.getMonthlyOilTotal(vassalCivID) * 4.0F;
  }

  private static float getPricePenalty(int vassalCivID, int buyerCivID, float askedPrice) {
    float suggestedPrice = VassalValueCalculator.getSuggestedPrice(vassalCivID, buyerCivID);
    if (suggestedPrice <= 0.0F) {
      return 0.0F;
    }
    float ratio = askedPrice / suggestedPrice;
    if (ratio <= 0.7F) {
      return -12.0F;
    }
    if (ratio <= 1.0F) {
      return (ratio - 0.7F) * 20.0F;
    }
    return 6.0F + (ratio - 1.0F) * 55.0F;
  }

  private static float getPackagePricePenalty(List<Integer> vassalCivIDs, int buyerCivID, float askedPrice) {
    float suggestedPrice = VassalValueCalculator.getSuggestedPrice(vassalCivIDs, buyerCivID);
    if (suggestedPrice <= 0.0F) {
      return 0.0F;
    }
    float ratio = askedPrice / suggestedPrice;
    if (ratio <= 0.7F) {
      return -12.0F;
    }
    if (ratio <= 1.0F) {
      return (ratio - 0.7F) * 20.0F;
    }
    return 6.0F + (ratio - 1.0F) * 55.0F;
  }

  private static float getDistancePenalty(int buyerCivID, int vassalCivID) {
    try {
      if (Game.getCiv(buyerCivID).getCapitalProvinceID() < 0 || Game.getCiv(vassalCivID).getCapitalProvinceID() < 0) {
        return 0.0F;
      }
      return Game.getDistance_PercOfMax(Game.getCiv(buyerCivID).getCapitalProvinceID(), Game.getCiv(vassalCivID).getCapitalProvinceID()) * 28.0F;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return 0.0F;
    }
  }

  private static float getRevoltRiskPenalty(int vassalCivID) {
    float total = 0.0F;
    int provinces = 0;
    for (int i = 0; i < Game.getCiv(vassalCivID).getNumOfProvinces(); i++) {
      total += Game.getProvince(Game.getCiv(vassalCivID).getProvinceID(i)).getRevulutionaryRisk();
      provinces++;
    }
    if (provinces <= 0) {
      return 0.0F;
    }
    return total / (float)provinces / 4.0F;
  }

  private static float getLowFundsPenalty(int buyerCivID, float askedPrice) {
    float buyerGold = Game.getCiv(buyerCivID).fGold;
    if (buyerGold < askedPrice) {
      return 1000.0F;
    }
    float leftAfterBuy = buyerGold - askedPrice;
    if (leftAfterBuy < askedPrice * 0.2F) {
      return 18.0F;
    }
    if (leftAfterBuy < askedPrice * 0.5F) {
      return 8.0F;
    }
    return 0.0F;
  }

  private static boolean sellerAtWar(int sellerCivID) {
    try {
      return Game.getCiv(sellerCivID).diplomacy.iAtWarSize > 0;
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    }
  }

  private static List<Integer> toList(int[] vassalCivIDs) {
    java.util.ArrayList<Integer> out = new java.util.ArrayList<Integer>();
    for (int i = 0; i < vassalCivIDs.length; i++) {
      out.add(Integer.valueOf(vassalCivIDs[i]));
    }
    return out;
  }
}
