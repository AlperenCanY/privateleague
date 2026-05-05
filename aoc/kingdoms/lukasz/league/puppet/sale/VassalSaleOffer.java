package aoc.kingdoms.lukasz.league.puppet.sale;

import aoc.kingdoms.lukasz.jakowski.Game;

public class VassalSaleOffer {
  public final String offerKey;
  public final int sellerCivID;
  public final int buyerCivID;
  public final int[] vassalCivIDs;
  public final float askedPrice;
  public final float suggestedPrice;
  public final float vassalValue;
  public final float economyValue;
  public final float populationValue;
  public final float resourceValue;
  public final float strategicValue;
  public final float acceptanceScore;
  public final int acceptancePercent;
  public final int createdTurnID;

  public VassalSaleOffer(String offerKey, int sellerCivID, int buyerCivID, int[] vassalCivIDs, float askedPrice, float suggestedPrice, float vassalValue, float economyValue, float populationValue, float resourceValue, float strategicValue, float acceptanceScore, int acceptancePercent, int createdTurnID) {
    this.offerKey = offerKey;
    this.sellerCivID = sellerCivID;
    this.buyerCivID = buyerCivID;
    this.vassalCivIDs = (vassalCivIDs == null) ? new int[0] : vassalCivIDs;
    this.askedPrice = askedPrice;
    this.suggestedPrice = suggestedPrice;
    this.vassalValue = vassalValue;
    this.economyValue = economyValue;
    this.populationValue = populationValue;
    this.resourceValue = resourceValue;
    this.strategicValue = strategicValue;
    this.acceptanceScore = acceptanceScore;
    this.acceptancePercent = acceptancePercent;
    this.createdTurnID = createdTurnID;
  }

  public int getVassalCount() {
    return this.vassalCivIDs.length;
  }

  public int getFirstVassalCivID() {
    return (this.vassalCivIDs.length > 0) ? this.vassalCivIDs[0] : -1;
  }

  public String getVassalNamesText() {
    if (this.vassalCivIDs.length <= 0) {
      return "-";
    }
    StringBuilder out = new StringBuilder();
    for (int i = 0; i < this.vassalCivIDs.length; i++) {
      if (i > 0) {
        out.append(", ");
      }
      out.append(Game.getCiv(this.vassalCivIDs[i]).getCivName());
    }
    return out.toString();
  }

  public boolean isHighChance() {
    return this.acceptanceScore >= 70.0F;
  }

  public boolean isMediumChance() {
    return this.acceptanceScore >= 40.0F && this.acceptanceScore < 70.0F;
  }

  public boolean isLowChance() {
    return this.acceptanceScore < 40.0F;
  }
}
