package aoc.kingdoms.lukasz.league.canals;

import java.util.ArrayList;
import java.util.List;

public class StrategicCanalConfig {
  public String id = "";
  public String name = "";
  public String displayName = "";
  public String description = "";
  public String type = "canal";
  public List<Integer> requiredProvinceIds = new ArrayList<Integer>();
  public List<Integer> optionalProvinceIds = new ArrayList<Integer>();
  public int controllerCountryId = -1;
  public float monthlyGoldBonus = 0.0F;
  public float monthlyPrestigeBonus = 0.0F;
  public float diplomacyPowerBonus = 0.0F;
  public float navalCapacityBonus = 0.0F;
  public float oilTransportBonus = 0.0F;
  public boolean canBeClosed = true;
  public boolean canChargeTransitFee = true;
  public List<String> allowedDecisions = new ArrayList<String>();
  public List<Integer> blockedCountries = new ArrayList<Integer>();
  public String status = CanalStatus.Open.id;
}
