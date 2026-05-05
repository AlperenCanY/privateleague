/*     */ package aoc.kingdoms.lukasz.league.puppet;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AnnexedByCivilization;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public final class LeagueVassalManager {
/*  15 */   private static int saleCandidateIndex = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isPlayersPuppet(int paramInt) {
/*     */     try {
/*  21 */       return (paramInt > 0 && paramInt != Game.player.iCivID && Game.getCiv(paramInt).getPuppetOfCivID() == Game.player.iCivID);
/*  22 */     } catch (Exception exception) {
/*  23 */       CFG.exceptionStack(exception);
/*  24 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getActivePuppetCivID() {
/*  29 */     return InGame_Civ.iActiveCivID;
/*     */   }
/*     */   
/*     */   public static void resetSaleSelection() {
/*  33 */     saleCandidateIndex = 0;
/*     */   }
/*     */   
/*     */   public static List<Integer> getSaleCandidates(int paramInt) {
/*  37 */     ArrayList<Integer> arrayList = new ArrayList();
/*     */     try {
/*  39 */       for (byte b = 1; b < Game.getCivsSize(); b++) {
/*  40 */         if (isValidSaleCandidate(Game.player.iCivID, paramInt, b)) {
/*  41 */           arrayList.add(Integer.valueOf(b));
/*     */         }
/*     */       } 
/*  44 */     } catch (Exception exception) {
/*  45 */       CFG.exceptionStack(exception);
/*     */     } 
/*  47 */     if (saleCandidateIndex >= arrayList.size()) {
/*  48 */       saleCandidateIndex = 0;
/*     */     }
/*  50 */     return arrayList;
/*     */   }
/*     */   
/*     */   public static void selectNextBuyer(int paramInt) {
/*  54 */     List<Integer> list = getSaleCandidates(paramInt);
/*  55 */     if (!list.isEmpty()) {
/*  56 */       saleCandidateIndex = (saleCandidateIndex + 1) % list.size();
/*     */     }
/*     */   }
/*     */   
/*     */   public static void selectPreviousBuyer(int paramInt) {
/*  61 */     List<Integer> list = getSaleCandidates(paramInt);
/*  62 */     if (!list.isEmpty()) {
/*  63 */       saleCandidateIndex--;
/*  64 */       if (saleCandidateIndex < 0) {
/*  65 */         saleCandidateIndex = list.size() - 1;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getSelectedBuyerCivID(int paramInt) {
/*  71 */     List<Integer> list = getSaleCandidates(paramInt);
/*  72 */     if (list.isEmpty()) {
/*  73 */       return -1;
/*     */     }
/*  75 */     if (saleCandidateIndex < 0 || saleCandidateIndex >= list.size()) {
/*  76 */       saleCandidateIndex = 0;
/*     */     }
/*  78 */     return ((Integer)list.get(saleCandidateIndex)).intValue();
/*     */   }
/*     */   
/*     */   public static String getSelectedBuyerName(int paramInt) {
/*  82 */     int i = getSelectedBuyerCivID(paramInt);
/*  83 */     return (i > 0) ? Game.getCiv(i).getCivName() : "Uygun Alici Yok";
/*     */   }
/*     */   
/*     */   public static float getSellPrice(int paramInt) {
/*  87 */     float f = 0.0F;
/*  88 */     Civilization civilization = Game.getCiv(paramInt);
/*  89 */     for (int i = civilization.getNumOfProvinces() - 1; i >= 0; i--) {
/*  90 */       f += (Game.getProvince(civilization.getProvinceID(i))).fProvinceValue;
/*     */     }
/*  92 */     return Math.max(25.0F, f * GameValues.diplomacy.SELL_PROVINCE_GOLD_PER_PROVINCE_VALUE * 1.35F);
/*     */   }
/*     */   
/*     */   public static boolean canBuyerAfford(int paramInt1, int paramInt2) {
/*  96 */     return (paramInt2 > 0 && (Game.getCiv(paramInt2)).fGold >= getSellPrice(paramInt1));
/*     */   }
/*     */   
/*     */   public static boolean annexVassalLocal(int paramInt1, int paramInt2) {
/*     */     try {
/* 101 */       if (!isValidLordPuppetPair(paramInt1, paramInt2)) {
/* 102 */         return false;
/*     */       }
/*     */       
/* 105 */       reassignSubVassals(paramInt2, paramInt1);
/* 106 */       Game.getCiv(paramInt2).setPuppetOfCivID(paramInt2);
/* 107 */       (new EventOutcome_AnnexedByCivilization(Game.getCiv(paramInt1).getCivTag())).updateCiv(paramInt2, 0);
/* 108 */       postVassalStatusUpdate(paramInt1, paramInt2);
/* 109 */       if (paramInt1 == Game.player.iCivID) {
/* 110 */         Game.menuManager.addToastPositive("Vasal Ilhak Edildi", Game.getCiv(paramInt2).getCivName(), Images.vassal);
/*     */       }
/* 112 */       return true;
/* 113 */     } catch (Exception exception) {
/* 114 */       CFG.exceptionStack(exception);
/* 115 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean sellVassalLocal(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
/*     */     try {
/* 121 */       if (!isValidLordPuppetPair(paramInt1, paramInt2) || !isValidSaleCandidate(paramInt1, paramInt2, paramInt3)) {
/* 122 */         return false;
/*     */       }
/* 124 */       if ((Game.getCiv(paramInt3)).fGold < paramFloat) {
/* 125 */         return false;
/*     */       }
/*     */       
/* 128 */       (Game.getCiv(paramInt3)).fGold -= paramFloat;
/* 129 */       (Game.getCiv(paramInt1)).fGold += paramFloat;
/* 130 */       Game.getCiv(paramInt2).setPuppetOfCivID(paramInt3);
/*     */       
/* 132 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(paramInt1);
/* 133 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(paramInt3);
/* 134 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(paramInt2);
/* 135 */       postVassalStatusUpdate(paramInt1, paramInt2);
/* 136 */       postVassalStatusUpdate(paramInt3, paramInt2);
/*     */       
/* 138 */       if (paramInt1 == Game.player.iCivID) {
/* 139 */         Game.menuManager.addToastPositive("Vasal Satildi", Game.getCiv(paramInt2).getCivName() + " -> " + Game.getCiv(paramInt2).getCivName(), Images.gold);
/*     */       }
/* 141 */       return true;
/* 142 */     } catch (Exception exception) {
/* 143 */       CFG.exceptionStack(exception);
/* 144 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isValidLordPuppetPair(int paramInt1, int paramInt2) {
/* 149 */     return (paramInt1 > 0 && paramInt2 > 0 && paramInt1 != paramInt2 && Game.getCiv(paramInt2).getPuppetOfCivID() == paramInt1);
/*     */   }
/*     */   
/*     */   private static boolean isValidSaleCandidate(int paramInt1, int paramInt2, int paramInt3) {
/* 153 */     if (paramInt3 <= 0 || paramInt3 == paramInt1 || paramInt3 == paramInt2) {
/* 154 */       return false;
/*     */     }
/* 156 */     if (Game.getCiv(paramInt3).getNumOfProvinces() <= 0 || Game.getCiv(paramInt3).getPuppetOfCivID() != paramInt3) {
/* 157 */       return false;
/*     */     }
/* 159 */     if (DiplomacyManager.isAtWar(paramInt1, paramInt3) || DiplomacyManager.isAtWar(paramInt2, paramInt3)) {
/* 160 */       return false;
/*     */     }
/* 162 */     return true;
/*     */   }
/*     */   
/*     */   private static void reassignSubVassals(int paramInt1, int paramInt2) {
/* 166 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 167 */       if (b != paramInt2 && b != paramInt1 && Game.getCiv(b).getPuppetOfCivID() == paramInt1) {
/* 168 */         Game.getCiv(b).setPuppetOfCivID(paramInt2);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void postVassalStatusUpdate(int paramInt1, int paramInt2) {
/*     */     try {
/* 175 */       Game.getCiv(paramInt1).updateArmyImgID();
/* 176 */       Game.getCiv(paramInt2).updateArmyImgID();
/* 177 */       Game.player.fog.updateFogOfWar_Civ(paramInt1);
/* 178 */       Game.player.fog.updateFogOfWar_Civ(paramInt2);
/* 179 */     } catch (Exception exception) {
/* 180 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\LeagueVassalManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */