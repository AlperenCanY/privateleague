/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class StrategicCanalConfig {
/*  7 */   public String id = "";
/*  8 */   public String name = "";
/*  9 */   public String displayName = "";
/* 10 */   public String description = "";
/* 11 */   public String type = "canal";
/* 12 */   public List<Integer> requiredProvinceIds = new ArrayList<>();
/* 13 */   public List<Integer> optionalProvinceIds = new ArrayList<>();
/* 14 */   public int controllerCountryId = -1;
/* 15 */   public float monthlyGoldBonus = 0.0F;
/* 16 */   public float monthlyPrestigeBonus = 0.0F;
/* 17 */   public float diplomacyPowerBonus = 0.0F;
/* 18 */   public float navalCapacityBonus = 0.0F;
/* 19 */   public float oilTransportBonus = 0.0F;
/*    */   public boolean canBeClosed = true;
/*    */   public boolean canChargeTransitFee = true;
/* 22 */   public List<String> allowedDecisions = new ArrayList<>();
/* 23 */   public List<Integer> blockedCountries = new ArrayList<>();
/* 24 */   public String status = CanalStatus.Open.id;
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalConfig.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */