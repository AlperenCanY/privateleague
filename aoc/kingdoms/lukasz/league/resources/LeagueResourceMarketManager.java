/*     */ package aoc.kingdoms.lukasz.league.resources;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import com.codedisaster.steamworks.SteamID;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.concurrent.ThreadFactory;
/*     */ 
/*     */ public final class LeagueResourceMarketManager
/*     */ {
/*     */   public static final String HIDDEN_PREFIX = "[AOH3_RESOURCE_MARKET];";
/*  17 */   private static final Map<Integer, Offer> offers = new LinkedHashMap<>();
/*  18 */   private static final List<Contract> contracts = new ArrayList<>();
/*     */   private static final ExecutorService MARKET_SEND_EXECUTOR = Executors.newSingleThreadExecutor(new ThreadFactory() {
/*     */     public Thread newThread(Runnable runnable) {
/*     */       Thread thread = new Thread(runnable, "League-ResourceMarket-Sender");
/*     */       thread.setDaemon(true);
/*     */       return thread;
/*     */     }
/*     */   });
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
/*     */   private static int getMarketOilCapacity(int paramInt) {
/* 133 */     int i = Math.max(0, LeagueOilManager.getMonthlyOilFromBuildings(paramInt));
/*     */     try {
/* 135 */       for (byte b = 0; b < Game.getCivsSize(); b++) {
/* 136 */         if (b != paramInt) {
/*     */ 
/*     */           
/* 139 */           if (LeagueOilManager.isOilSiphonActive(b, paramInt)) {
/* 140 */             return 0;
/*     */           }
/* 142 */           if (LeagueOilManager.isOilSiphonActive(paramInt, b))
/* 143 */             i += Math.max(0, LeagueOilManager.getMonthlyOilFromBuildings(b)); 
/*     */         } 
/*     */       } 
/* 146 */     } catch (Exception exception) {
/* 147 */       CFG.exceptionStack(exception);
/*     */     } 
/* 149 */     return i;
/*     */   }
/*     */   
/*     */   public static float getNetMonthlyIncome(int paramInt) {
/*     */     try {
/* 154 */       Civilization civilization = Game.getCiv(paramInt);
/* 155 */       return (civilization == null) ? 0.0F : civilization.getBalance();
/* 156 */     } catch (Exception exception) {
/* 157 */       CFG.exceptionStack(exception);
/* 158 */       return 0.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean canPublishOffer(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/*     */     try {
/* 163 */     if (paramInt1 < 0 || paramInt1 >= Game.getCivsSize()) {
/* 164 */       return false;
/*     */     }
/* 166 */     if (paramInt2 <= 0 || paramInt3 <= 0 || paramInt4 <= 0) {
/* 167 */       return false;
/*     */     }
/*     */     
/* 170 */     int i = getMarketOilCapacity(paramInt1);
/* 171 */     int j = getCommittedOilFromContracts(paramInt1);
/* 172 */     return (i >= j + paramInt2 * paramInt3);
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean canBuyOffer(int paramInt1, int paramInt2) {
/* 176 */     Offer offer = getOffer(paramInt2);
/* 177 */     if (offer == null || offer.quantity <= 0) {
/* 178 */       return false;
/*     */     }
/* 180 */     if (paramInt1 == paramInt2 || getContract(paramInt1, paramInt2) != null) {
/* 181 */       return false;
/*     */     }
/*     */     
/* 184 */     float f = getNetMonthlyIncome(paramInt1) - offer.goldPerMonth;
/* 185 */     return (f >= 0.0F);
/*     */   }
/*     */   
/*     */   public static boolean publishOfferLocal(int paramInt1, int paramInt2, int paramInt3) {
/* 189 */     return publishOfferLocal(paramInt1, 1, paramInt2, paramInt3);
/*     */   }
/*     */   
/*     */   public static boolean publishOfferLocal(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/*     */     try {
/* 193 */     if (paramInt2 <= 0 || paramInt3 <= 0 || paramInt4 <= 0) {
/* 198 */       return false;
/*     */     }
/* 197 */     if (!canPublishOffer(paramInt1, paramInt2, paramInt3, paramInt4)) {
/*     */       return false;
/*     */     }
/*     */     
/* 201 */     applyOffer(paramInt1, paramInt2, paramInt3, paramInt4);
/* 202 */     sendHiddenCommand("OFFER;" + paramInt1 + ";" + paramInt2 + ";" + paramInt3 + ";" + paramInt4);
/* 203 */     return true;
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean withdrawOfferLocal(int paramInt) {
/*     */     try {
/* 207 */     offers.remove(Integer.valueOf(paramInt));
/*     */     removeContractsForSeller(paramInt);
/* 208 */     sendHiddenCommand("CLEAR;" + paramInt);
/* 209 */     return true;
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   public static boolean buyOfferLocal(int paramInt1, int paramInt2) {
/* 213 */     if (!canBuyOffer(paramInt1, paramInt2)) {
/* 214 */       return false;
/*     */     }
/*     */     
/* 217 */     if (!acceptOffer(paramInt2, paramInt1)) {
/* 218 */       return false;
/*     */     }
/*     */     
/* 221 */     sendHiddenCommand("BUY;" + paramInt1 + ";" + paramInt2);
/* 222 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean stopPurchaseLocal(int paramInt1, int paramInt2) {
/* 226 */     if (!removeContract(paramInt2, paramInt1)) {
/* 227 */       return false;
/*     */     }
/*     */     
/* 230 */     sendHiddenCommand("STOP;" + paramInt1 + ";" + paramInt2);
/* 231 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean handleHiddenCommand(String paramString) {
/*     */     try {
/* 236 */       if (paramString == null) {
/* 237 */         return false;
/*     */       }
/* 239 */       if (!paramString.startsWith("[AOH3_RESOURCE_MARKET];")) {
/* 240 */         int i = paramString.indexOf("[AOH3_RESOURCE_MARKET];");
/* 241 */         if (i <= 0 || paramString.charAt(i - 1) != ';') {
/* 242 */           return false;
/*     */         }
/* 244 */         paramString = paramString.substring(i);
/*     */       } 
/*     */       
/* 247 */       String str1 = paramString.substring("[AOH3_RESOURCE_MARKET];".length());
/* 248 */       String[] arrayOfString = str1.split(";");
/* 249 */       if (arrayOfString.length < 2) {
/* 250 */         return true;
/*     */       }
/*     */       
/* 253 */       String str2 = arrayOfString[0].trim();
/* 254 */       if ("OFFER".equals(str2) && arrayOfString.length >= 5) {
/* 255 */         int i = Integer.parseInt(arrayOfString[1].trim());
/* 256 */         if (i != Game.player.iCivID) {
/* 257 */           applyOffer(i, 
/*     */               
/* 259 */               Integer.parseInt(arrayOfString[2].trim()), 
/* 260 */               Integer.parseInt(arrayOfString[3].trim()), 
/* 261 */               Integer.parseInt(arrayOfString[4].trim()));
/*     */         }
/* 263 */         return true;
/*     */       } 
/* 265 */       if ("CLEAR".equals(str2) && arrayOfString.length >= 2) {
/* 266 */         int i = Integer.parseInt(arrayOfString[1].trim());
/* 267 */         if (i != Game.player.iCivID) {
/* 268 */           offers.remove(Integer.valueOf(i));
/*     */           removeContractsForSeller(i);
/*     */         }
/* 270 */         return true;
/*     */       } 
/* 272 */       if ("BUY".equals(str2) && arrayOfString.length >= 3) {
/* 273 */         int i = Integer.parseInt(arrayOfString[1].trim());
/* 274 */         int j = Integer.parseInt(arrayOfString[2].trim());
/* 275 */         if (i != Game.player.iCivID) {
/* 276 */           acceptOffer(j, i);
/*     */         }
/* 278 */         return true;
/*     */       } 
/* 280 */       if ("STOP".equals(str2) && arrayOfString.length >= 3) {
/* 281 */         int i = Integer.parseInt(arrayOfString[1].trim());
/* 282 */         int j = Integer.parseInt(arrayOfString[2].trim());
/* 283 */         if (i != Game.player.iCivID) {
/* 284 */           removeContract(j, i);
/*     */         }
/* 286 */         return true;
/*     */       } 
/* 288 */     } catch (Exception exception) {
/* 289 */       CFG.exceptionStack(exception);
/* 290 */       return true;
/*     */     } 
/*     */     
/* 293 */     return false;
/*     */   }
/*     */   
/*     */   private static void applyOffer(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 297 */     offers.put(Integer.valueOf(paramInt1), new Offer(paramInt1, paramInt2, paramInt3, paramInt4));
/*     */   }
/*     */   
/*     */   private static boolean acceptOffer(int paramInt1, int paramInt2) {
/* 301 */     Offer offer = getOffer(paramInt1);
/* 302 */     if (offer == null || offer.quantity <= 0 || getContract(paramInt2, paramInt1) != null) {
/* 303 */       return false;
/*     */     }
/*     */     
/* 306 */     if (!canPublishOffer(paramInt1, offer.quantity, offer.oilPerMonth, offer.goldPerMonth)) {
/* 307 */       offers.remove(Integer.valueOf(paramInt1));
/* 308 */       return false;
/*     */     } 
/*     */     
/* 311 */     adjustMonthlyIncome(paramInt1, offer.goldPerMonth);
/* 312 */     adjustMonthlyIncome(paramInt2, -offer.goldPerMonth);
/* 313 */     contracts.add(new Contract(paramInt1, paramInt2, offer.oilPerMonth, offer.goldPerMonth));
/*     */     
/* 315 */     offer.quantity--;
/* 316 */     if (offer.quantity <= 0) {
/* 317 */       offers.remove(Integer.valueOf(paramInt1));
/*     */     }
/* 319 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean removeContract(int paramInt1, int paramInt2) {
/* 323 */     Iterator<Contract> iterator = contracts.iterator();
/* 324 */     while (iterator.hasNext()) {
/* 325 */       Contract contract = iterator.next();
/* 326 */       if (contract.sellerCivID == paramInt1 && contract.buyerCivID == paramInt2) {
/* 327 */         adjustMonthlyIncome(paramInt1, -contract.goldPerMonth);
/* 328 */         adjustMonthlyIncome(paramInt2, contract.goldPerMonth);
/* 329 */         iterator.remove();
/* 330 */         return true;
/*     */       } 
/*     */     } 
/* 333 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean removeContractsForSeller(int paramInt) {
/*     */     boolean removed = false;
/*     */     Iterator<Contract> iterator = contracts.iterator();
/*     */     while (iterator.hasNext()) {
/*     */       Contract contract = iterator.next();
/*     */       if (contract.sellerCivID == paramInt) {
/*     */         adjustMonthlyIncome(contract.sellerCivID, -contract.goldPerMonth);
/*     */         adjustMonthlyIncome(contract.buyerCivID, contract.goldPerMonth);
/*     */         iterator.remove();
/*     */         removed = true;
/*     */       }
/*     */     }
/*     */     return removed;
/*     */   }
/*     */   
/*     */   private static void adjustMonthlyIncome(int paramInt1, int paramInt2) {
/*     */     try {
/* 338 */       Civilization civilization = Game.getCiv(paramInt1);
/* 339 */       if (civilization != null && civilization.civBonuses != null) {
/* 340 */         civilization.civBonuses.MonthlyIncome += paramInt2;
/*     */       }
/* 342 */     } catch (Exception exception) {
/* 343 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void sendHiddenCommand(String paramString) {
/*     */     try {
/*     */       if (paramString == null || paramString.length() == 0 || SteamMultiManager.lobbyData == null || SteamMultiManager.lobbyData.lobbyID == null) {
/*     */         return;
/*     */       }
/*     */       final SteamID lobbyID = SteamMultiManager.lobbyData.lobbyID;
/*     */       final String message = "[AOH3_RESOURCE_MARKET];" + paramString;
/*     */       MARKET_SEND_EXECUTOR.execute(new Runnable() {
/*     */         public void run() {
/*     */           try {
/*     */             SteamMultiManager.sendLobbyMessage3(lobbyID, message);
/*     */           } catch (Exception exception) {
/*     */             CFG.exceptionStack(exception);
/*     */           }
/*     */         }
/*     */       });
/*     */     } catch (Exception exception) {
/*     */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\league\resources\LeagueResourceMarketManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */
