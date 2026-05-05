/*     */ package aoc.kingdoms.lukasz.league.puppet.sale;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.outcome.EventOutcome_AnnexedByCivilization;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageVassalSaleOffer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell_PlayerOffer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Sell_PlayerResponse;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public final class VassalSaleService {
/*     */   public static final int RELATION_GAIN_ON_SALE = 6;
/*     */   public static final int MESSAGE_EXPIRE_TURNS = 8;
/*     */   
/*     */   public static boolean hasSellableVassals(int paramInt) {
/*  26 */     return !getActiveVassals(paramInt).isEmpty();
/*     */   }
/*     */   
/*     */   public static List<Integer> getActiveVassals(int paramInt) {
/*  30 */     ArrayList<Integer> arrayList = new ArrayList();
/*     */     try {
/*  32 */       for (byte b = 0; b < (Game.getCiv(paramInt)).diplomacy.iVassalsSize; b++) {
/*  33 */         int i = ((Vassal)(Game.getCiv(paramInt)).diplomacy.lVassals.get(b)).c;
/*  34 */         if (isValidLordPuppetPair(paramInt, i) && Game.getCiv(i).getNumOfProvinces() > 0) {
/*  35 */           arrayList.add(Integer.valueOf(i));
/*     */         }
/*     */       } 
/*  38 */     } catch (Exception exception) {
/*  39 */       CFG.exceptionStack(exception);
/*     */     } 
/*  41 */     return arrayList;
/*     */   }
/*     */   
/*     */   public static int getDefaultVassal(int paramInt) {
/*  45 */     List<Integer> list = getActiveVassals(paramInt);
/*  46 */     return list.isEmpty() ? -1 : ((Integer)list.get(0)).intValue();
/*     */   }
/*     */   
/*     */   public static boolean canOpenSaleMenu(int paramInt) {
/*  50 */     return (hasSellableVassals(Game.player.iCivID) && isValidBuyer(Game.player.iCivID, paramInt));
/*     */   }
/*     */   
/*     */   public static boolean isValidBuyer(int paramInt1, int paramInt2) {
/*  54 */     if (paramInt2 <= 0 || paramInt2 == paramInt1) {
/*  55 */       return false;
/*     */     }
/*  57 */     if (Game.getCiv(paramInt2).getNumOfProvinces() <= 0) {
/*  58 */       return false;
/*     */     }
/*  60 */     if (Game.getCiv(paramInt2).getPuppetOfCivID() != paramInt2) {
/*  61 */       return false;
/*     */     }
/*  63 */     if (DiplomacyManager.isAtWar(paramInt1, paramInt2)) {
/*  64 */       return false;
/*     */     }
/*  66 */     if (CooldownManager.isBuyerOnCooldown(paramInt1, paramInt2)) {
/*  67 */       return false;
/*     */     }
/*  69 */     return true;
/*     */   }
/*     */   
/*     */   public static String getBuyerStatusText(int paramInt1, int paramInt2) {
/*  73 */     if (!hasSellableVassals(paramInt1)) {
/*  74 */       return "Aktif vasalin yok";
/*     */     }
/*  76 */     if (paramInt2 <= 0 || paramInt2 == paramInt1) {
/*  77 */       return "Gecersiz alici";
/*     */     }
/*  79 */     if (Game.getCiv(paramInt2).getNumOfProvinces() <= 0) {
/*  80 */       return "Alici devlet dagilmis";
/*     */     }
/*  82 */     if (Game.getCiv(paramInt2).getPuppetOfCivID() != paramInt2) {
/*  83 */       return "Alici bagimsiz degil";
/*     */     }
/*  85 */     if (DiplomacyManager.isAtWar(paramInt1, paramInt2)) {
/*  86 */       return "Savas halindesiniz";
/*     */     }
/*  88 */     if (CooldownManager.isBuyerOnCooldown(paramInt1, paramInt2)) {
/*  89 */       return "Cooldown: " + CooldownManager.getBuyerCooldownLeft(paramInt1, paramInt2) + " tur";
/*     */     }
/*  91 */     return "Teklif gonderilebilir";
/*     */   }
/*     */   
/*     */   public static VassalSaleOffer createOffer(int paramInt1, int paramInt2, List<Integer> paramList, float paramFloat) {
/*  95 */     if (paramList == null || paramList.isEmpty()) {
/*  96 */       return null;
/*     */     }
/*  98 */     if (!isValidBuyer(paramInt1, paramInt2)) {
/*  99 */       return null;
/*     */     }
/*     */     
/* 102 */     float f1 = 0.0F;
/* 103 */     float f2 = 0.0F;
/* 104 */     float f3 = 0.0F;
/* 105 */     float f4 = 0.0F;
/* 106 */     float f5 = 0.0F;
/* 107 */     int[] arrayOfInt = new int[paramList.size()];
/*     */     
/* 109 */     for (byte b = 0; b < paramList.size(); b++) {
/* 110 */       int j = ((Integer)paramList.get(b)).intValue();
/* 111 */       if (!isValidLordPuppetPair(paramInt1, j) || CooldownManager.isVassalOnCooldown(j)) {
/* 112 */         return null;
/*     */       }
/* 114 */       arrayOfInt[b] = j;
/* 115 */       f1 += VassalValueCalculator.getEconomyValue(j);
/* 116 */       f2 += VassalValueCalculator.getPopulationValue(j);
/* 117 */       f3 += VassalValueCalculator.getResourceValue(j);
/* 118 */       f4 += VassalValueCalculator.getStrategicValue(j, paramInt2);
/* 119 */       f5 += VassalValueCalculator.getTotalValue(j, paramInt2);
/*     */     } 
/*     */     
/* 122 */     float f6 = VassalValueCalculator.getSuggestedPrice(paramList, paramInt2);
/* 123 */     float f7 = Math.max(1.0F, (paramFloat <= 0.0F) ? f6 : paramFloat);
/* 124 */     float f8 = VassalSaleAI.calculateAcceptanceScore(paramInt1, paramInt2, paramList, f7);
/* 125 */     int i = VassalSaleAI.getAcceptancePercent(f8);
/* 126 */     return new VassalSaleOffer(CFG.extraRandomTag(), paramInt1, paramInt2, arrayOfInt, f7, f6, f5, f1, f2, f3, f4, f8, i, Math.max(Game_Calendar.TURN_ID, Game_Calendar.TURN_ID_HOST));
/*     */   }
/*     */   
/*     */   public static boolean submitCurrentOffer() {
/* 130 */     VassalSaleOffer vassalSaleOffer = DiplomacyOfferManager.buildCurrentOffer();
/* 131 */     if (vassalSaleOffer == null) {
/* 132 */       Game.menuManager.addToast_Error("Vasal satis teklifi hazirlanamadi.");
/* 133 */       return false;
/*     */     } 
/* 135 */     return submitOffer(vassalSaleOffer);
/*     */   }
/*     */   
/*     */   public static boolean submitOffer(VassalSaleOffer paramVassalSaleOffer) {
/* 139 */     if (paramVassalSaleOffer == null) {
/* 140 */       return false;
/*     */     }
/* 142 */     if (!validateOfferVassals(paramVassalSaleOffer)) {
/* 143 */       Game.menuManager.addToast_Error("Secilen vasallardan biri artik uygun degil.");
/* 144 */       return false;
/*     */     } 
/* 146 */     if (!isValidBuyer(paramVassalSaleOffer.sellerCivID, paramVassalSaleOffer.buyerCivID)) {
/* 147 */       Game.menuManager.addToast_Error("Bu aliciya simdi teklif gonderemezsin.");
/* 148 */       return false;
/*     */     } 
/*     */     
/* 151 */     if (M_Players.isPlayer(paramVassalSaleOffer.buyerCivID)) {
/* 152 */       DiplomacyOfferManager.registerPendingOffer(paramVassalSaleOffer);
/* 153 */       if (SteamMultiManager.isHost()) {
/* 154 */         sendOfferToPlayer(paramVassalSaleOffer);
/*     */       } else {
/* 156 */         M_Vassal_Sell.requestPlayerOffer(paramVassalSaleOffer);
/*     */       } 
/* 158 */       Game.menuManager.addToastPositive("Vasal Satisi", "Teklif gonderildi", Images.message);
/* 159 */       VassalSalePopup.close();
/* 160 */       return true;
/*     */     } 
/*     */     
/* 163 */     if ((Game.getCiv(paramVassalSaleOffer.buyerCivID)).fGold < paramVassalSaleOffer.askedPrice) {
/* 164 */       startCooldownForOffer(paramVassalSaleOffer);
/* 165 */       Game.menuManager.addToast_Error("Alicinin yeterli altini yok.");
/* 166 */       return false;
/*     */     } 
/*     */     
/* 169 */     if (!VassalSaleAI.shouldAccept(paramVassalSaleOffer.sellerCivID, paramVassalSaleOffer.buyerCivID, paramVassalSaleOffer.vassalCivIDs, paramVassalSaleOffer.askedPrice)) {
/* 170 */       startCooldownForOffer(paramVassalSaleOffer);
/* 171 */       Game.menuManager.addToast_Error("Teklif reddedildi.");
/* 172 */       VassalSalePopup.close();
/* 173 */       return false;
/*     */     } 
/*     */     
/* 176 */     boolean bool = M_Vassal_Sell.applySell(paramVassalSaleOffer.sellerCivID, paramVassalSaleOffer.vassalCivIDs, paramVassalSaleOffer.buyerCivID, paramVassalSaleOffer.askedPrice, false);
/* 177 */     if (bool) {
/* 178 */       VassalSalePopup.close();
/*     */     }
/* 180 */     return bool;
/*     */   }
/*     */   
/*     */   public static void sendOfferToPlayer(VassalSaleOffer paramVassalSaleOffer) {
/* 184 */     DiplomacyOfferManager.registerPendingOffer(paramVassalSaleOffer);
/* 185 */     if (paramVassalSaleOffer.buyerCivID == Game.player.iCivID) {
/* 186 */       Game.player.addMessage((PMessage)new PMessageVassalSaleOffer(paramVassalSaleOffer));
/* 187 */       Game.menuManager.addToastPositive("Vasal Satisi", Game.getCiv(paramVassalSaleOffer.sellerCivID).getCivName() + " teklif gonderdi", Images.message);
/*     */     } else {
/* 189 */       M_Vassal_Sell_PlayerOffer.sendToBuyer(paramVassalSaleOffer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean respondToOffer(String paramString, boolean paramBoolean) {
/* 194 */     VassalSaleOffer vassalSaleOffer = DiplomacyOfferManager.getPendingOffer(paramString);
/* 195 */     if (vassalSaleOffer == null) {
/* 196 */       return false;
/*     */     }
/* 198 */     if (!SteamMultiManager.isHost()) {
/* 199 */       M_Vassal_Sell_PlayerResponse.requestResponse(paramString, paramBoolean);
/* 200 */       DiplomacyOfferManager.removePendingOffer(paramString);
/* 201 */       return true;
/*     */     } 
/* 203 */     return resolvePendingOfferHost(paramString, paramBoolean);
/*     */   }
/*     */   
/*     */   public static boolean resolvePendingOfferHost(String paramString, boolean paramBoolean) {
/* 207 */     VassalSaleOffer vassalSaleOffer = DiplomacyOfferManager.getPendingOffer(paramString);
/* 208 */     if (vassalSaleOffer == null) {
/* 209 */       return false;
/*     */     }
/* 211 */     if (paramBoolean) {
/* 212 */       M_Vassal_Sell.serializeCommand(vassalSaleOffer.sellerCivID, vassalSaleOffer.vassalCivIDs, vassalSaleOffer.buyerCivID, vassalSaleOffer.askedPrice);
/* 213 */       boolean bool = executeSale(vassalSaleOffer.sellerCivID, vassalSaleOffer.vassalCivIDs, vassalSaleOffer.buyerCivID, vassalSaleOffer.askedPrice);
/* 214 */       if (bool) {
/* 215 */         DiplomacyOfferManager.removePendingOffer(paramString);
/*     */       }
/* 217 */       return bool;
/*     */     } 
/* 219 */     startCooldownForOffer(vassalSaleOffer);
/* 220 */     DiplomacyOfferManager.removePendingOffer(paramString);
/* 221 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean executeSale(int paramInt1, int[] paramArrayOfint, int paramInt2, float paramFloat) {
/*     */     try {
/* 226 */       if (paramArrayOfint == null || paramArrayOfint.length == 0 || !isValidBuyer(paramInt1, paramInt2))
/* 227 */         return false; 
/*     */       byte b;
/* 229 */       for (b = 0; b < paramArrayOfint.length; b++) {
/* 230 */         if (!isValidLordPuppetPair(paramInt1, paramArrayOfint[b])) {
/* 231 */           return false;
/*     */         }
/*     */       } 
/* 234 */       if ((Game.getCiv(paramInt2)).fGold < paramFloat) {
/* 235 */         return false;
/*     */       }
/*     */       
/* 238 */       (Game.getCiv(paramInt2)).fGold -= paramFloat;
/* 239 */       (Game.getCiv(paramInt1)).fGold += paramFloat;
/* 240 */       for (b = 0; b < paramArrayOfint.length; b++) {
/* 241 */         int i = paramArrayOfint[b];
/* 242 */         clearOldOverlordHooks(i);
/* 243 */         Game.getCiv(i).setPuppetOfCivID(paramInt2);
/* 244 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(i);
/* 245 */         postVassalStatusUpdate(paramInt1, i);
/* 246 */         postVassalStatusUpdate(paramInt2, i);
/* 247 */         CooldownManager.startCooldown(paramInt1, paramInt2, i);
/*     */       } 
/*     */       
/* 250 */       improveRelations(paramInt1, paramInt2, 6.0F);
/* 251 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(paramInt1);
/* 252 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(paramInt2);
/*     */       
/* 254 */       if (paramInt1 == Game.player.iCivID) {
/* 255 */         Game.menuManager.addToastPositive("Vasal Satildi", getOfferVassalSummary(paramArrayOfint) + " -> " + getOfferVassalSummary(paramArrayOfint), Images.gold);
/* 256 */       } else if (paramInt2 == Game.player.iCivID) {
/* 257 */         Game.menuManager.addToastPositive("Vasal Satin Alindi", getOfferVassalSummary(paramArrayOfint), Images.vassal);
/*     */       } 
/* 259 */       return true;
/* 260 */     } catch (Exception exception) {
/* 261 */       CFG.exceptionStack(exception);
/* 262 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean annexVassalLocal(int paramInt1, int paramInt2) {
/*     */     try {
/* 268 */       if (!isValidLordPuppetPair(paramInt1, paramInt2)) {
/* 269 */         return false;
/*     */       }
/* 271 */       reassignSubVassals(paramInt2, paramInt1);
/* 272 */       clearOldOverlordHooks(paramInt2);
/* 273 */       Game.getCiv(paramInt2).setPuppetOfCivID(paramInt2);
/* 274 */       (new EventOutcome_AnnexedByCivilization(Game.getCiv(paramInt1).getCivTag())).updateCiv(paramInt2, 0);
/* 275 */       postVassalStatusUpdate(paramInt1, paramInt2);
/* 276 */       if (paramInt1 == Game.player.iCivID) {
/* 277 */         Game.menuManager.addToastPositive("Vasal Ilhak Edildi", Game.getCiv(paramInt2).getCivName(), Images.vassal);
/*     */       }
/* 279 */       return true;
/* 280 */     } catch (Exception exception) {
/* 281 */       CFG.exceptionStack(exception);
/* 282 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean validateOfferVassals(VassalSaleOffer paramVassalSaleOffer) {
/* 287 */     if (paramVassalSaleOffer.vassalCivIDs == null || paramVassalSaleOffer.vassalCivIDs.length == 0) {
/* 288 */       return false;
/*     */     }
/* 290 */     for (byte b = 0; b < paramVassalSaleOffer.vassalCivIDs.length; b++) {
/* 291 */       int i = paramVassalSaleOffer.vassalCivIDs[b];
/* 292 */       if (!isValidLordPuppetPair(paramVassalSaleOffer.sellerCivID, i) || CooldownManager.isVassalOnCooldown(i)) {
/* 293 */         return false;
/*     */       }
/*     */     } 
/* 296 */     return true;
/*     */   }
/*     */   
/*     */   private static void startCooldownForOffer(VassalSaleOffer paramVassalSaleOffer) {
/* 300 */     for (byte b = 0; b < paramVassalSaleOffer.vassalCivIDs.length; b++) {
/* 301 */       CooldownManager.startCooldown(paramVassalSaleOffer.sellerCivID, paramVassalSaleOffer.buyerCivID, paramVassalSaleOffer.vassalCivIDs[b]);
/*     */     }
/*     */   }
/*     */   
/*     */   public static String getOfferVassalSummary(int[] paramArrayOfint) {
/* 306 */     if (paramArrayOfint == null || paramArrayOfint.length == 0) {
/* 307 */       return "-";
/*     */     }
/* 309 */     if (paramArrayOfint.length == 1) {
/* 310 */       return Game.getCiv(paramArrayOfint[0]).getCivName();
/*     */     }
/* 312 */     return "" + paramArrayOfint.length + " vasal";
/*     */   }
/*     */   
/*     */   private static boolean isValidLordPuppetPair(int paramInt1, int paramInt2) {
/* 316 */     return (paramInt1 > 0 && paramInt2 > 0 && paramInt1 != paramInt2 && Game.getCiv(paramInt2).getPuppetOfCivID() == paramInt1);
/*     */   }
/*     */   
/*     */   private static void improveRelations(int paramInt1, int paramInt2, float paramFloat) {
/* 320 */     (Game.getCiv(paramInt1)).diplomacy.updateRelation(paramInt1, paramInt2, paramFloat);
/* 321 */     (Game.getCiv(paramInt2)).diplomacy.updateRelation(paramInt2, paramInt1, paramFloat);
/*     */   }
/*     */   
/*     */   private static void clearOldOverlordHooks(int paramInt) {
/* 325 */     int i = Game.getCiv(paramInt).getPuppetOfCivID();
/* 326 */     if (i > 0 && i != paramInt) {
/* 327 */       (Game.getCiv(i)).diplomacy.setVassal_TransferOil(paramInt, false, i, true);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void reassignSubVassals(int paramInt1, int paramInt2) {
/* 332 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 333 */       if (b != paramInt2 && b != paramInt1 && Game.getCiv(b).getPuppetOfCivID() == paramInt1) {
/* 334 */         Game.getCiv(b).setPuppetOfCivID(paramInt2);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void postVassalStatusUpdate(int paramInt1, int paramInt2) {
/*     */     try {
/* 341 */       Game.getCiv(paramInt1).updateArmyImgID();
/* 342 */       Game.getCiv(paramInt2).updateArmyImgID();
/* 343 */       Game.player.fog.updateFogOfWar_Civ(paramInt1);
/* 344 */       Game.player.fog.updateFogOfWar_Civ(paramInt2);
/* 345 */       if (InGame_Civ.iActiveCivID == paramInt2 || InGame_Civ.iActiveCivID == paramInt1) {
/* 346 */         Game.menuManager.rebuildInGame_Civ();
/*     */       }
/* 348 */     } catch (Exception exception) {
/* 349 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\sale\VassalSaleService.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */