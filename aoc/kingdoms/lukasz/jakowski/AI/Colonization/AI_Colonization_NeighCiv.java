/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Colonization;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.province.Province;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class AI_Colonization_NeighCiv
/*    */ {
/*    */   public static void updateColonize() {
/*    */     try {
/* 16 */       if (!AI_Colonization.provincesAll.isEmpty() && Game_Calendar.TURN_ID >= GameValues.colonization.AI_COLONIZE_NEIGH_CIV_MIN_TURN_ID) {
/* 17 */         for (int i = Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_COLONIZE_NEIGH_CIV; i < AI_Colonization.provincesAll.size(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_COLONIZE_NEIGH_CIV) {
/* 18 */           if (Game.getProvince(((Integer)AI_Colonization.provincesAll.get(i)).intValue()).getCivID() > 0 || Game.getProvince(((Integer)AI_Colonization.provincesAll.get(i)).intValue()).getSeaProvince() || Game.getProvince(((Integer)AI_Colonization.provincesAll.get(i)).intValue()).getWasteland() >= 0) {
/* 19 */             AI_Colonization.provincesAll.remove(i);
/*    */           }
/*    */           else {
/*    */             
/* 23 */             List<Integer> possibleCivs = new ArrayList<>();
/*    */             
/* 25 */             Province province = Game.getProvince(((Integer)AI_Colonization.provincesAll.get(i)).intValue());
/*    */             int j;
/* 27 */             for (j = 0; j < province.getNeighboringProvincesSize(); j++) {
/* 28 */               if (Game.getProvince(province.getNeighboringProvinces(j)).getCivID() > 0 && (Game.getCiv(Game.getProvince(province.getNeighboringProvinces(j)).getCivID())).canColonize && 
/* 29 */                 !possibleCivs.contains(Integer.valueOf(Game.getProvince(province.getNeighboringProvinces(j)).getCivID()))) {
/* 30 */                 possibleCivs.add(Integer.valueOf(Game.getProvince(province.getNeighboringProvinces(j)).getCivID()));
/*    */               }
/*    */             } 
/*    */ 
/*    */             
/* 35 */             if (possibleCivs.isEmpty())
/*    */             {
/* 37 */               for (j = 0; j < province.getNeighboringSeaProvincesSize(); j++) {
/* 38 */                 Province seaProvince = Game.getProvince(province.getNeighboringSeaProvinces(j));
/*    */                 
/* 40 */                 for (int k = 0; k < seaProvince.getNeighboringProvincesSize(); k++) {
/* 41 */                   if (Game.getProvince(seaProvince.getNeighboringProvinces(k)).getCivID() > 0 && (Game.getCiv(Game.getProvince(seaProvince.getNeighboringProvinces(k)).getCivID())).canColonize && 
/* 42 */                     !possibleCivs.contains(Integer.valueOf(Game.getProvince(seaProvince.getNeighboringProvinces(k)).getCivID()))) {
/* 43 */                     possibleCivs.add(Integer.valueOf(Game.getProvince(seaProvince.getNeighboringProvinces(k)).getCivID()));
/*    */                   }
/*    */                 } 
/*    */               } 
/*    */             }
/*    */ 
/*    */ 
/*    */             
/* 51 */             while (!possibleCivs.isEmpty()) {
/* 52 */               int id = Game.oR.nextInt(possibleCivs.size());
/*    */               
/* 54 */               if (AI_Colonization.aiColonize(((Integer)possibleCivs.get(id)).intValue(), ((Integer)AI_Colonization.provincesAll.get(i)).intValue())) {
/*    */                 break;
/*    */               }
/*    */               
/* 58 */               possibleCivs.remove(id);
/*    */             } 
/*    */             
/* 61 */             possibleCivs.clear();
/*    */           } 
/*    */         } 
/*    */       }
/* 65 */     } catch (Exception ex) {
/* 66 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Colonization\AI_Colonization_NeighCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */