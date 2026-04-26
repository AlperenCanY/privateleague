/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class RivalsManager
/*     */ {
/*     */   public static float getLegacy(int civID, int rivalID) {
/*  14 */     return GameValues.rivals.RIVAL_LEGACY_MIN;
/*     */   }
/*     */   
/*     */   public static int getManpower(int civID, int rivalID) {
/*  18 */     return (int)(GameValues.rivals.RIVAL_MANPOWER_MIN * Math.max(0.05F, 1.0F - Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(rivalID).getCapitalProvinceID())));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final List<Integer> buildRivals(int civID, int rivalsLimit) {
/*  24 */     List<Integer> rivals = new ArrayList<>();
/*  25 */     List<Float> distance = new ArrayList<>();
/*     */     
/*     */     int i;
/*     */     
/*  29 */     for (i = 1; i < civID; i++) {
/*  30 */       if (!(Game.getCiv(civID)).diplomacy.isRival(i)) {
/*  31 */         float tDistance = buildRivals_IsInDistance_Perc(civID, i);
/*     */         
/*  33 */         if (tDistance >= 0.0F) {
/*  34 */           rivals.add(Integer.valueOf(i));
/*  35 */           distance.add(Float.valueOf(tDistance));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  40 */     for (i = civID + 1; i < Game.getCivsSize(); i++) {
/*  41 */       if (!(Game.getCiv(civID)).diplomacy.isRival(i)) {
/*  42 */         float tDistance = buildRivals_IsInDistance_Perc(civID, i);
/*     */         
/*  44 */         if (tDistance >= 0.0F) {
/*  45 */           rivals.add(Integer.valueOf(i));
/*  46 */           distance.add(Float.valueOf(tDistance));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  51 */     if (rivals.size() <= rivalsLimit) {
/*  52 */       return rivals;
/*     */     }
/*     */     
/*  55 */     List<Integer> out = new ArrayList<>();
/*     */     
/*  57 */     for (int j = 0, iSize = distance.size(); j < iSize; j++) {
/*  58 */       float tDistance = Math.abs((Game.getCiv(civID)).iCivRankScore - (Game.getCiv(((Integer)rivals.get(j)).intValue())).iCivRankScore);
/*     */       
/*  60 */       distance.set(j, 
/*  61 */           Float.valueOf(tDistance * GameValues.rivals.RIVALS_SCORE_MIN + tDistance * GameValues.rivals.RIVALS_SCORE_DISTANCE * ((Float)distance
/*  62 */             .get(j)).floatValue() / ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).RIVALS_DISTANCE));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  69 */     while (out.size() <= rivalsLimit) {
/*  70 */       int bestID = 0;
/*     */       
/*  72 */       for (int k = 1, m = rivals.size(); k < m; k++) {
/*  73 */         if (((Float)distance.get(k)).floatValue() < ((Float)distance.get(bestID)).floatValue()) {
/*  74 */           bestID = k;
/*     */         }
/*     */       } 
/*     */       
/*  78 */       out.add(rivals.get(bestID));
/*  79 */       rivals.remove(bestID);
/*  80 */       distance.remove(bestID);
/*     */     } 
/*     */     
/*  83 */     return out;
/*     */   }
/*     */   
/*     */   public static boolean buildRivals_IsInDistance(int civID, int rivalID) {
/*  87 */     if (Game.getCiv(rivalID).getNumOfProvinces() <= 0) {
/*  88 */       return false;
/*     */     }
/*     */     
/*  91 */     if (Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(rivalID).getCapitalProvinceID()) > ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).RIVALS_DISTANCE) {
/*  92 */       return false;
/*     */     }
/*     */     
/*  95 */     return true;
/*     */   }
/*     */   
/*     */   public static float buildRivals_IsInDistance_Perc(int civID, int rivalID) {
/*  99 */     if (Game.getCiv(rivalID).getNumOfProvinces() <= 0) {
/* 100 */       return -1.0F;
/*     */     }
/*     */     
/* 103 */     float distancePerc = Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(rivalID).getCapitalProvinceID());
/*     */     
/* 105 */     if (distancePerc > ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).RIVALS_DISTANCE) {
/* 106 */       return -1.0F;
/*     */     }
/*     */     
/* 109 */     return distancePerc;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static List<Integer> getRivaledBy(int civID) {
/* 115 */     List<Integer> out = new ArrayList<>();
/*     */     int i;
/* 117 */     for (i = 1; i < civID; i++) {
/* 118 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && 
/* 119 */         (Game.getCiv(i)).diplomacy.isRival(civID)) {
/* 120 */         out.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 125 */     for (i = civID + 1; i < Game.getCivsSize(); i++) {
/* 126 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && 
/* 127 */         (Game.getCiv(i)).diplomacy.isRival(civID)) {
/* 128 */         out.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 133 */     return out;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\RivalsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */