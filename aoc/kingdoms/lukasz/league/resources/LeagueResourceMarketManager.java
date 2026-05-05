/*     */ package aoc.kingdoms.lukasz.league.resources;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ public final class LeagueResourceMarketManager
/*     */ {
/*     */   public static final String HIDDEN_PREFIX = "[AOH3_RESOURCE_MARKET];";
/*  17 */   private static final Map<Integer, Offer> offers = new LinkedHashMap<>();
/*  18 */   private static final List<Contract> contracts = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public static final class Offer
/*     */   {
/*     */     public final int sellerCivID;
/*     */     public int quantity;
/*     */     public int oilPerMonth;
/*     */     public int goldPerMonth;
/*     */     
/*     */     public Offer(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  29 */       this.sellerCivID = param1Int1;
/*  30 */       this.quantity = Math.max(1, param1Int2);
/*  31 */       this.oilPerMonth = Math.max(1, param1Int3);
/*  32 */       this.goldPerMonth = Math.max(1, param1Int4);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Contract {
/*     */     public final int sellerCivID;
/*     */     public final int buyerCivID;
/*     */     public final int oilPerMonth;
/*     */     public final int goldPerMonth;
/*     */     
/*     */     public Contract(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
/*  43 */       this.sellerCivID = param1Int1;
/*  44 */       this.buyerCivID = param1Int2;
/*  45 */       this.oilPerMonth = Math.max(1, param1Int3);
/*  46 */       this.goldPerMonth = Math.max(1, param1Int4);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void clearData() {
/*  51 */     offers.clear();
/*  52 */     contracts.clear();
/*     */   }
/*     */   
/*     */   public static Offer getOffer(int paramInt) {
/*  56 */     return offers.get(Integer.valueOf(paramInt));
/*     */   }
/*     */   
/*     */   public static List<Offer> getOffers() {
/*  60 */     return new ArrayList<>(offers.values());
/*     */   }
/*     */   
/*     */   public static List<Contract> getContracts() {
/*  64 */     return new ArrayList<>(contracts);
/*     */   }
/*     */   
/*     */   public static List<Contract> getContractsForBuyer(int paramInt) {
/*  68 */     ArrayList<Contract> arrayList = new ArrayList();
/*  69 */     for (byte b = 0; b < contracts.size(); b++) {
/*  70 */       Contract contract = contracts.get(b);
/*  71 */       if (contract.buyerCivID == paramInt) {
/*  72 */         arrayList.add(contract);
/*     */       }
/*     */     } 
/*  75 */     return arrayList;
/*     */   }
/*     */   
/*     */   public static List<Contract> getContractsForSeller(int paramInt) {
/*  79 */     ArrayList<Contract> arrayList = new ArrayList();
/*  80 */     for (byte b = 0; b < contracts.size(); b++) {
/*  81 */       Contract contract = contracts.get(b);
/*  82 */       if (contract.sellerCivID == paramInt) {
/*  83 */         arrayList.add(contract);
/*     */       }
/*     */     } 
/*  86 */     return arrayList;
/*     */   }
/*     */   
/*     */   public static Contract getContract(int paramInt1, int paramInt2) {
/*  90 */     for (byte b = 0; b < contracts.size(); b++) {
/*  91 */       Contract contract = contracts.get(b);
/*  92 */       if (contract.buyerCivID == paramInt1 && contract.sellerCivID == paramInt2) {
/*  93 */         return contract;
/*     */       }
/*     */     } 
/*  96 */     return null;
/*     */   }
/*     */   
/*     */   public static int getMonthlyOilDelta(int paramInt) {
/* 100 */     int i = 0;
/* 101 */     for (byte b = 0; b < contracts.size(); b++) {
/* 102 */       Contract contract = contracts.get(b);
/* 103 */       if (contract.sellerCivID == paramInt) {
/* 104 */         i -= contract.oilPerMonth;
/*     */       }
/* 106 */       if (contract.buyerCivID == paramInt) {
/* 107 */         i += contract.oilPerMonth;
/*     */       }
/*     */     } 
/* 110 */     return i;
/*     */   }
/*     */   
/*     */   public static int getReservedOilFromOffers(int paramInt) {
/* 114 */     Offer offer = getOffer(paramInt);
/* 115 */     if (offer == null) {
/* 116 */       return 0;
/*     */     }
/* 118 */     return offer.quantity * offer.oilPerMonth;
/*     */   }
/*     */   
/*     */   public static int getCommittedOilFromContracts(int paramInt) {
/* 122 */     int i = 0;
/* 123 */     for (byte b = 0; b < contracts.size(); b++) {
/* 124 */       Contract contract = contracts.get(b);
/* 125 */       if (contract.sellerCivID == paramInt) {
/* 126 */         i += contract.oilPerMonth;
/*     */       }
/*     */     } 
/* 129 */     return i;
/*     */   }
/*     */   
/*     */   public static float getNetMonthlyIncome(int paramInt) {
/*     */     try {
/* 134 */       Civilization civilization = Game.getCiv(paramInt);
/* 135 */       return (civilization == null) ? 0.0F : civilization.getBalance();
/* 136 */     } catch (Exception exception) {
/* 137 */       CFG.exceptionStack(exception);
/* 138 */       return 0.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean canPublishOffer(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 143 */     if (paramInt1 < 0 || paramInt1 >= Game.getCivsSize()) {
/* 144 */       return false;
/*     */     }
/* 146 */     if (paramInt2 <= 0 || paramInt3 <= 0 || paramInt4 <= 0) {
/* 147 */       return false;
/*     */     }
/*     */     
/* 150 */     int i = Math.max(0, LeagueOilManager.getMonthlyOilFromBuildings(paramInt1));
/* 151 */     int j = getCommittedOilFromContracts(paramInt1);
/* 152 */     return (i >= j + paramInt2 * paramInt3);
/*     */   }
/*     */   
/*     */   public static boolean canBuyOffer(int paramInt1, int paramInt2) {
/* 156 */     Offer offer = getOffer(paramInt2);
/* 157 */     if (offer == null || offer.quantity <= 0) {
/* 158 */       return false;
/*     */     }
/* 160 */     if (paramInt1 == paramInt2 || getContract(paramInt1, paramInt2) != null) {
/* 161 */       return false;
/*     */     }
/*     */     
/* 164 */     float f = getNetMonthlyIncome(paramInt1) - offer.goldPerMonth;
/* 165 */     return (f >= 0.0F);
/*     */   }
/*     */   
/*     */   public static boolean publishOfferLocal(int paramInt1, int paramInt2, int paramInt3) {
/* 169 */     return publishOfferLocal(paramInt1, 1, paramInt2, paramInt3);
/*     */   }
/*     */   
/*     */   public static boolean publishOfferLocal(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 173 */     if (paramInt2 <= 0 || paramInt3 <= 0 || paramInt4 <= 0) {
/* 174 */       withdrawOfferLocal(paramInt1);
/* 175 */       return true;
/*     */     } 
/* 177 */     if (!canPublishOffer(paramInt1, paramInt2, paramInt3, paramInt4)) {
/* 178 */       return false;
/*     */     }
/*     */     
/* 181 */     applyOffer(paramInt1, paramInt2, paramInt3, paramInt4);
/* 182 */     sendHiddenCommand("OFFER;" + paramInt1 + ";" + paramInt2 + ";" + paramInt3 + ";" + paramInt4);
/* 183 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean withdrawOfferLocal(int paramInt) {
/* 187 */     offers.remove(Integer.valueOf(paramInt));
/* 188 */     sendHiddenCommand("CLEAR;" + paramInt);
/* 189 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean buyOfferLocal(int paramInt1, int paramInt2) {
/* 193 */     if (!canBuyOffer(paramInt1, paramInt2)) {
/* 194 */       return false;
/*     */     }
/*     */     
/* 197 */     if (!acceptOffer(paramInt2, paramInt1)) {
/* 198 */       return false;
/*     */     }
/*     */     
/* 201 */     sendHiddenCommand("BUY;" + paramInt1 + ";" + paramInt2);
/* 202 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean stopPurchaseLocal(int paramInt1, int paramInt2) {
/* 206 */     if (!removeContract(paramInt2, paramInt1)) {
/* 207 */       return false;
/*     */     }
/*     */     
/* 210 */     sendHiddenCommand("STOP;" + paramInt1 + ";" + paramInt2);
/* 211 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean handleHiddenCommand(String paramString) {
/*     */     try {
/* 216 */       if (paramString == null || !paramString.startsWith("[AOH3_RESOURCE_MARKET];")) {
/* 217 */         return false;
/*     */       }
/*     */       
/* 220 */       String str1 = paramString.substring("[AOH3_RESOURCE_MARKET];".length());
/* 221 */       String[] arrayOfString = str1.split(";");
/* 222 */       if (arrayOfString.length < 2) {
/* 223 */         return true;
/*     */       }
/*     */       
/* 226 */       String str2 = arrayOfString[0].trim();
/* 227 */       if ("OFFER".equals(str2) && arrayOfString.length >= 5) {
/* 228 */         int i = Integer.parseInt(arrayOfString[1].trim());
/* 229 */         if (i != Game.player.iCivID) {
/* 230 */           applyOffer(i, 
/*     */               
/* 232 */               Integer.parseInt(arrayOfString[2].trim()), 
/* 233 */               Integer.parseInt(arrayOfString[3].trim()), 
/* 234 */               Integer.parseInt(arrayOfString[4].trim()));
/*     */         }
/* 236 */         return true;
/*     */       } 
/* 238 */       if ("CLEAR".equals(str2) && arrayOfString.length >= 2) {
/* 239 */         int i = Integer.parseInt(arrayOfString[1].trim());
/* 240 */         if (i != Game.player.iCivID) {
/* 241 */           offers.remove(Integer.valueOf(i));
/*     */         }
/* 243 */         return true;
/*     */       } 
/* 245 */       if ("BUY".equals(str2) && arrayOfString.length >= 3) {
/* 246 */         int i = Integer.parseInt(arrayOfString[1].trim());
/* 247 */         int j = Integer.parseInt(arrayOfString[2].trim());
/* 248 */         if (i != Game.player.iCivID) {
/* 249 */           acceptOffer(j, i);
/*     */         }
/* 251 */         return true;
/*     */       } 
/* 253 */       if ("STOP".equals(str2) && arrayOfString.length >= 3) {
/* 254 */         int i = Integer.parseInt(arrayOfString[1].trim());
/* 255 */         int j = Integer.parseInt(arrayOfString[2].trim());
/* 256 */         if (i != Game.player.iCivID) {
/* 257 */           removeContract(j, i);
/*     */         }
/* 259 */         return true;
/*     */       } 
/* 261 */     } catch (Exception exception) {
/* 262 */       CFG.exceptionStack(exception);
/* 263 */       return true;
/*     */     } 
/*     */     
/* 266 */     return false;
/*     */   }
/*     */   
/*     */   private static void applyOffer(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 270 */     offers.put(Integer.valueOf(paramInt1), new Offer(paramInt1, paramInt2, paramInt3, paramInt4));
/*     */   }
/*     */   
/*     */   private static boolean acceptOffer(int paramInt1, int paramInt2) {
/* 274 */     Offer offer = getOffer(paramInt1);
/* 275 */     if (offer == null || offer.quantity <= 0 || getContract(paramInt2, paramInt1) != null) {
/* 276 */       return false;
/*     */     }
/*     */     
/* 279 */     if (!canPublishOffer(paramInt1, offer.quantity, offer.oilPerMonth, offer.goldPerMonth)) {
/* 280 */       offers.remove(Integer.valueOf(paramInt1));
/* 281 */       return false;
/*     */     } 
/*     */     
/* 284 */     adjustMonthlyIncome(paramInt1, offer.goldPerMonth);
/* 285 */     adjustMonthlyIncome(paramInt2, -offer.goldPerMonth);
/* 286 */     contracts.add(new Contract(paramInt1, paramInt2, offer.oilPerMonth, offer.goldPerMonth));
/*     */     
/* 288 */     offer.quantity--;
/* 289 */     if (offer.quantity <= 0) {
/* 290 */       offers.remove(Integer.valueOf(paramInt1));
/*     */     }
/* 292 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean removeContract(int paramInt1, int paramInt2) {
/* 296 */     Iterator<Contract> iterator = contracts.iterator();
/* 297 */     while (iterator.hasNext()) {
/* 298 */       Contract contract = iterator.next();
/* 299 */       if (contract.sellerCivID == paramInt1 && contract.buyerCivID == paramInt2) {
/* 300 */         adjustMonthlyIncome(paramInt1, -contract.goldPerMonth);
/* 301 */         adjustMonthlyIncome(paramInt2, contract.goldPerMonth);
/* 302 */         iterator.remove();
/* 303 */         return true;
/*     */       } 
/*     */     } 
/* 306 */     return false;
/*     */   }
/*     */   
/*     */   private static void adjustMonthlyIncome(int paramInt1, int paramInt2) {
/*     */     try {
/* 311 */       Civilization civilization = Game.getCiv(paramInt1);
/* 312 */       if (civilization != null) {
/* 313 */         civilization.civBonuses.MonthlyIncome += paramInt2;
/*     */       }
/* 315 */     } catch (Exception exception) {
/* 316 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendHiddenCommand(String paramString) {
/*     */     try {
/* 322 */       if (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null) {
/* 323 */         SteamMultiManager.sendLobbyMessage_InGame(SteamMultiManager.lobbyData.lobbyID, "[AOH3_RESOURCE_MARKET];" + paramString);
/*     */       }
/*     */     }
/* 326 */     catch (Exception exception) {
/* 327 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\resources\LeagueResourceMarketManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */