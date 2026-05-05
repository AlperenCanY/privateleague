/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ 
/*    */ public class StrategicCanal {
/*  8 */   public String id = "";
/*  9 */   public String name = "";
/* 10 */   public String displayName = "";
/* 11 */   public String description = "";
/* 12 */   public String type = "canal";
/* 13 */   public List<Integer> requiredProvinceIds = new ArrayList<>();
/* 14 */   public List<Integer> optionalProvinceIds = new ArrayList<>();
/* 15 */   public int controllerCountryId = -1;
/* 16 */   public int lastControllerCountryId = -1;
/* 17 */   public float monthlyGoldBonus = 0.0F;
/* 18 */   public float monthlyPrestigeBonus = 0.0F;
/* 19 */   public float diplomacyPowerBonus = 0.0F;
/* 20 */   public float navalCapacityBonus = 0.0F;
/* 21 */   public float oilTransportBonus = 0.0F;
/*    */   public boolean canBeClosed = true;
/*    */   public boolean canChargeTransitFee = true;
/* 24 */   public List<String> allowedDecisions = new ArrayList<>();
/* 25 */   public List<Integer> blockedCountries = new ArrayList<>();
/* 26 */   public CanalStatus status = CanalStatus.Open;
/* 27 */   public HashMap<String, Integer> decisionCooldowns = new HashMap<>();
/* 28 */   public HashMap<String, Float> activeModifiers = new HashMap<>();
/* 29 */   public int damagedUntilTurn = -1;
/* 30 */   public int repairProgress = 0;
/* 31 */   public float transitFeeMultiplier = 1.0F;
/*    */   public boolean militarized = false;
/*    */   
/*    */   public StrategicCanal() {}
/*    */   
/*    */   public StrategicCanal(StrategicCanalConfig paramStrategicCanalConfig) {
/* 37 */     this.id = paramStrategicCanalConfig.id;
/* 38 */     this.name = paramStrategicCanalConfig.name;
/* 39 */     this.displayName = paramStrategicCanalConfig.displayName;
/* 40 */     this.description = paramStrategicCanalConfig.description;
/* 41 */     this.type = paramStrategicCanalConfig.type;
/* 42 */     this.requiredProvinceIds = new ArrayList<>(paramStrategicCanalConfig.requiredProvinceIds);
/* 43 */     this.optionalProvinceIds = new ArrayList<>(paramStrategicCanalConfig.optionalProvinceIds);
/* 44 */     this.controllerCountryId = -1;
/* 45 */     this.lastControllerCountryId = -1;
/* 46 */     this.monthlyGoldBonus = paramStrategicCanalConfig.monthlyGoldBonus;
/* 47 */     this.monthlyPrestigeBonus = paramStrategicCanalConfig.monthlyPrestigeBonus;
/* 48 */     this.diplomacyPowerBonus = paramStrategicCanalConfig.diplomacyPowerBonus;
/* 49 */     this.navalCapacityBonus = paramStrategicCanalConfig.navalCapacityBonus;
/* 50 */     this.oilTransportBonus = paramStrategicCanalConfig.oilTransportBonus;
/* 51 */     this.canBeClosed = paramStrategicCanalConfig.canBeClosed;
/* 52 */     this.canChargeTransitFee = paramStrategicCanalConfig.canChargeTransitFee;
/* 53 */     this.allowedDecisions = new ArrayList<>(paramStrategicCanalConfig.allowedDecisions);
/* 54 */     this.blockedCountries = new ArrayList<>(paramStrategicCanalConfig.blockedCountries);
/* 55 */     this.status = CanalStatus.fromId(paramStrategicCanalConfig.status);
/*    */   }
/*    */   
/*    */   public boolean allowsDecision(CanalDecision paramCanalDecision) {
/* 59 */     return (paramCanalDecision != null && this.allowedDecisions.contains(paramCanalDecision.id));
/*    */   }
/*    */   
/*    */   public boolean isControlled() {
/* 63 */     return (this.controllerCountryId > 0 && this.status != CanalStatus.Contested);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanal.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */