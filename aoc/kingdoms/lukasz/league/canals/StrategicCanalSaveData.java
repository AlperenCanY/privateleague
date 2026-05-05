/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ 
/*    */ public class StrategicCanalSaveData {
/*  8 */   public String canalId = "";
/*  9 */   public int controllerCountryId = -1;
/* 10 */   public int lastControllerCountryId = -1;
/* 11 */   public String status = CanalStatus.Open.id;
/* 12 */   public List<Integer> blockedCountries = new ArrayList<>();
/* 13 */   public HashMap<String, Float> activeModifiers = new HashMap<>();
/* 14 */   public HashMap<String, Integer> decisionCooldowns = new HashMap<>();
/* 15 */   public int damagedUntilTurn = -1;
/* 16 */   public int repairProgress = 0;
/* 17 */   public float transitFeeMultiplier = 1.0F;
/*    */   public boolean militarized = false;
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalSaveData.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */