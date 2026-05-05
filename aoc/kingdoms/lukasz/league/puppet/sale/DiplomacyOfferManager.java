/*     */ package aoc.kingdoms.lukasz.league.puppet.sale;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_VassalSaleOffer;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageVassalSaleOffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ 
/*     */ public final class DiplomacyOfferManager {
/*  16 */   public static int activeBuyerCivID = -1; public static final float DEFAULT_ENTERED_PRICE = 1000.0F;
/*  17 */   public static int lastOpenedBuyerCivID = -1;
/*  18 */   public static float enteredPrice = 0.0F;
/*     */   public static boolean enteredPriceCustomized = false;
/*  20 */   private static final Set<Integer> selectedVassalCivIDs = new LinkedHashSet<>();
/*  21 */   private static final Map<String, VassalSaleOffer> pendingOffers = new ConcurrentHashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static void openBuyerOffer(int paramInt) {
/*  26 */     boolean bool = (activeBuyerCivID != paramInt) ? true : false;
/*  27 */     activeBuyerCivID = paramInt;
/*  28 */     lastOpenedBuyerCivID = paramInt;
/*  29 */     reconcileSelection();
/*  30 */     if (selectedVassalCivIDs.isEmpty()) {
/*  31 */       int i = VassalSaleService.getDefaultVassal(Game.player.iCivID);
/*  32 */       if (i > 0) {
/*  33 */         selectedVassalCivIDs.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*  36 */     if (bool || enteredPrice <= 0.0F) {
/*  37 */       resetEnteredPriceToDefault();
/*     */     }
/*  39 */     VassalSalePopup.open((Menu)new InGame_VassalSaleOffer(paramInt), 901, "Vasal satis penceresi acilamadi.");
/*     */   }
/*     */   
/*     */   public static void reopenCurrentOffer() {
/*  43 */     if (activeBuyerCivID > 0) {
/*  44 */       openBuyerOffer(activeBuyerCivID);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void openMessage(String paramString) {
/*  49 */     VassalSalePopup.open((Menu)new InGame_MessageVassalSaleOffer(paramString), 902, "Vasal satis teklifi acilamadi.");
/*     */   }
/*     */   
/*     */   public static void toggleVassal(int paramInt) {
/*  53 */     if (selectedVassalCivIDs.contains(Integer.valueOf(paramInt))) {
/*  54 */       selectedVassalCivIDs.remove(Integer.valueOf(paramInt));
/*     */     } else {
/*  56 */       selectedVassalCivIDs.add(Integer.valueOf(paramInt));
/*     */     } 
/*  58 */     if (selectedVassalCivIDs.isEmpty()) {
/*  59 */       enteredPrice = 0.0F;
/*  60 */       enteredPriceCustomized = false;
/*  61 */     } else if (!enteredPriceCustomized || enteredPrice <= 0.0F) {
/*  62 */       resetEnteredPriceToDefault();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isSelected(int paramInt) {
/*  67 */     return selectedVassalCivIDs.contains(Integer.valueOf(paramInt));
/*     */   }
/*     */   
/*     */   public static List<Integer> getSelectedVassals() {
/*  71 */     return new ArrayList<>(selectedVassalCivIDs);
/*     */   }
/*     */   
/*     */   public static void setEnteredPrice(float paramFloat) {
/*  75 */     enteredPrice = Math.max(0.0F, paramFloat);
/*  76 */     enteredPriceCustomized = true;
/*     */   }
/*     */   
/*     */   public static void setEnteredPriceSilently(float paramFloat) {
/*  80 */     enteredPrice = Math.max(0.0F, paramFloat);
/*  81 */     enteredPriceCustomized = false;
/*     */   }
/*     */   
/*     */   public static void resetEnteredPriceToDefault() {
/*  85 */     setEnteredPriceSilently(1000.0F);
/*     */   }
/*     */   
/*     */   public static void changeEnteredPrice(float paramFloat) {
/*  89 */     setEnteredPrice(enteredPrice + paramFloat);
/*     */   }
/*     */   
/*     */   public static void syncSuggestedPrice() {
/*  93 */     List<Integer> list = getSelectedVassals();
/*  94 */     if (!list.isEmpty() && activeBuyerCivID > 0) {
/*  95 */       enteredPrice = Math.max(1.0F, VassalValueCalculator.getSuggestedPrice(list, activeBuyerCivID));
/*  96 */       enteredPriceCustomized = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static VassalSaleOffer buildCurrentOffer() {
/* 101 */     List<Integer> list = getSelectedVassals();
/* 102 */     if (list.isEmpty() || activeBuyerCivID <= 0) {
/* 103 */       return null;
/*     */     }
/* 105 */     return VassalSaleService.createOffer(Game.player.iCivID, activeBuyerCivID, list, enteredPrice);
/*     */   }
/*     */   
/*     */   public static void registerPendingOffer(VassalSaleOffer paramVassalSaleOffer) {
/* 109 */     if (paramVassalSaleOffer != null) {
/* 110 */       pendingOffers.put(paramVassalSaleOffer.offerKey, paramVassalSaleOffer);
/*     */     }
/*     */   }
/*     */   
/*     */   public static VassalSaleOffer getPendingOffer(String paramString) {
/* 115 */     return pendingOffers.get(paramString);
/*     */   }
/*     */   
/*     */   public static VassalSaleOffer removePendingOffer(String paramString) {
/* 119 */     return pendingOffers.remove(paramString);
/*     */   }
/*     */   
/*     */   public static void clearSelectionIfMatches(int paramInt) {
/* 123 */     selectedVassalCivIDs.remove(Integer.valueOf(paramInt));
/* 124 */     if (selectedVassalCivIDs.isEmpty()) {
/* 125 */       int i = VassalSaleService.getDefaultVassal(Game.player.iCivID);
/* 126 */       if (i > 0) {
/* 127 */         selectedVassalCivIDs.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void reconcileSelection() {
/* 133 */     List<Integer> list = VassalSaleService.getActiveVassals(Game.player.iCivID);
/* 134 */     selectedVassalCivIDs.retainAll(list);
/*     */   }
/*     */   
/*     */   public static float parsePrice(String paramString) {
/*     */     try {
/* 139 */       if (paramString == null || paramString.trim().length() == 0) {
/* 140 */         return 0.0F;
/*     */       }
/* 142 */       return Float.parseFloat(paramString.trim());
/* 143 */     } catch (Exception exception) {
/* 144 */       CFG.exceptionStack(exception);
/* 145 */       return 0.0F;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\sale\DiplomacyOfferManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */