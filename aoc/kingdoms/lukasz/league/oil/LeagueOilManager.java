/*     */ package aoc.kingdoms.lukasz.league.oil;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
/*     */ 
/*     */ public final class LeagueOilManager {
/*     */   public static final int OIL_RIG_MONTHLY_LITRES = 2;
/*     */   public static final int OIL_REFINERY_MONTHLY_LITRES = 3;
/*     */   
/*     */   public static final class OilBuildingData {
/*     */     public final int building;
/*     */     public final int buildingID;
/*     */     public final int imageID;
/*     */     public final String name;
/*     */     
/*     */     public OilBuildingData(int param1Int1, int param1Int2, int param1Int3, String param1String) {
/*  22 */       this.building = param1Int1;
/*  23 */       this.buildingID = param1Int2;
/*  24 */       this.imageID = param1Int3;
/*  25 */       this.name = param1String;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getOil(int paramInt) {
/*     */     try {
/*  33 */       if (paramInt < 0 || paramInt >= Game.getCivsSize()) {
/*  34 */         return 0;
/*     */       }
/*     */       
/*  37 */       return Math.max(0, (Game.getCiv(paramInt)).civData4.o);
/*  38 */     } catch (Exception exception) {
/*  39 */       CFG.exceptionStack(exception);
/*  40 */       return 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void setOil(int paramInt1, int paramInt2) {
/*     */     try {
/*  46 */       if (paramInt1 < 0 || paramInt1 >= Game.getCivsSize()) {
/*     */         return;
/*     */       }
/*     */       
/*  50 */       (Game.getCiv(paramInt1)).civData4.o = Math.max(0, paramInt2);
/*  51 */     } catch (Exception exception) {
/*  52 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addOil(int paramInt1, int paramInt2) {
/*  57 */     if (paramInt2 == 0) {
/*     */       return;
/*     */     }
/*     */     
/*  61 */     setOil(paramInt1, getOil(paramInt1) + paramInt2);
/*     */   }
/*     */   
/*     */   public static int getMonthlyOilFromBuildings(int paramInt) {
/*     */     try {
/*  66 */       if (paramInt < 0 || paramInt >= Game.getCivsSize()) {
/*  67 */         return 0;
/*     */       }
/*     */       
/*  70 */       Civilization civilization = Game.getCiv(paramInt);
/*  71 */       if (civilization == null || civilization.getNumOfProvinces() <= 0) {
/*  72 */         return 0;
/*     */       }
/*     */       
/*  75 */       int i = 0;
/*  76 */       for (byte b = 0; b < civilization.getNumOfProvinces(); b++) {
/*  77 */         Province province = Game.getProvince(civilization.getProvinceID(b));
/*  78 */         if (province != null && province.iBuildingsSize > 0)
/*     */         {
/*     */ 
/*     */           
/*  82 */           for (byte b1 = 0; b1 < province.iBuildingsSize; b1++) {
/*  83 */             ProvinceConstructedBuilding provinceConstructedBuilding = province.buildings.get(b1);
/*  84 */             if (provinceConstructedBuilding != null)
/*     */             {
/*     */ 
/*     */               
/*  88 */               i += getBuildingOilOutput(provinceConstructedBuilding); } 
/*     */           } 
/*     */         }
/*     */       } 
/*  92 */       return i;
/*  93 */     } catch (Exception exception) {
/*  94 */       CFG.exceptionStack(exception);
/*  95 */       return 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getMonthlyOilTotal(int paramInt) {
/* 100 */     return getMonthlyOilFromBuildings(paramInt) + LeagueResourceMarketManager.getMonthlyOilDelta(paramInt);
/*     */   }
/*     */   
/*     */   public static void applyMonthlyProduction() {
/*     */     try {
/* 105 */       for (byte b = 0; b < Game.getCivsSize(); b++) {
/* 106 */         if (Game.getCiv(b).getNumOfProvinces() > 0) {
/*     */ 
/*     */ 
/*     */           
/* 110 */           int i = getMonthlyOilTotal(b);
/* 111 */           if (i != 0)
/* 112 */             addOil(resolveOilOwnerCivID(b), i); 
/*     */         } 
/*     */       } 
/* 115 */     } catch (Exception exception) {
/* 116 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int resolveOilOwnerCivID(int paramInt) {
/*     */     try {
/* 122 */       if (paramInt < 0 || paramInt >= Game.getCivsSize()) {
/* 123 */         return paramInt;
/*     */       }
/*     */       
/* 126 */       Civilization civilization = Game.getCiv(paramInt);
/* 127 */       if (civilization == null) {
/* 128 */         return paramInt;
/*     */       }
/*     */       
/* 131 */       int i = civilization.getPuppetOfCivID();
/* 132 */       if (i < 0 || i >= Game.getCivsSize() || i == paramInt) {
/* 133 */         return paramInt;
/*     */       }
/*     */       
/* 136 */       if ((Game.getCiv(i)).diplomacy.getVassal_TransferOil(paramInt)) {
/* 137 */         return i;
/*     */       }
/* 139 */     } catch (Exception exception) {
/* 140 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 143 */     return paramInt;
/*     */   }
/*     */   
/*     */   public static OilBuildingData findOilRigBuilding() {
/* 147 */     return findOilBuilding(false);
/*     */   }
/*     */   
/*     */   public static OilBuildingData findOilRefineryBuilding() {
/* 151 */     return findOilBuilding(true);
/*     */   }
/*     */   
/*     */   public static boolean isOilRigBuilding(BuildingsManager.Buildings paramBuildings, int paramInt) {
/* 155 */     return isOilRig(paramBuildings, paramInt, getNormalizedBuildingName(paramBuildings, paramInt));
/*     */   }
/*     */   
/*     */   public static boolean isOilRefineryBuilding(BuildingsManager.Buildings paramBuildings, int paramInt) {
/* 159 */     return isOilRefinery(paramBuildings, paramInt, getNormalizedBuildingName(paramBuildings, paramInt));
/*     */   }
/*     */   
/*     */   private static int getBuildingOilOutput(ProvinceConstructedBuilding paramProvinceConstructedBuilding) {
/*     */     try {
/* 164 */       BuildingsManager.Buildings buildings = BuildingsManager.buildings.get(paramProvinceConstructedBuilding.getBuilding());
/* 165 */       if (buildings == null || buildings.Name == null || buildings.Name.length == 0) {
/* 166 */         return 0;
/*     */       }
/*     */       
/* 169 */       int i = paramProvinceConstructedBuilding.getBuildingID();
/* 170 */       if (i < 0 || i >= buildings.Name.length) {
/* 171 */         return 0;
/*     */       }
/*     */       
/* 174 */       String str = normalize(buildings.Name[i]);
/* 175 */       if (isOilRig(buildings, i, str)) {
/* 176 */         return 2;
/*     */       }
/* 178 */       if (isOilRefinery(buildings, i, str)) {
/* 179 */         return 3;
/*     */       }
/*     */       
/* 182 */       return 0;
/* 183 */     } catch (Exception exception) {
/* 184 */       CFG.exceptionStack(exception);
/* 185 */       return 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isOilRig(BuildingsManager.Buildings paramBuildings, int paramInt, String paramString) {
/* 190 */     if (paramBuildings.RequiredResource == 26 && paramBuildings.ImageID != null && paramInt >= 0 && paramInt < paramBuildings.ImageID.length && paramBuildings.ImageID[paramInt] == 45) {
/* 191 */       return true;
/*     */     }
/* 193 */     return ("oilrig".equals(paramString) || "oil rig".equals(paramString) || paramString.contains("sondaj"));
/*     */   }
/*     */   
/*     */   private static boolean isOilRefinery(BuildingsManager.Buildings paramBuildings, int paramInt, String paramString) {
/* 197 */     if (paramBuildings.RequiredResource == 26 && paramBuildings.ImageID != null && paramInt >= 0 && paramInt < paramBuildings.ImageID.length && paramBuildings.ImageID[paramInt] == 163) {
/* 198 */       return true;
/*     */     }
/* 200 */     return ("oilrefinery".equals(paramString) || "oil refinery".equals(paramString) || paramString.contains("refinery"));
/*     */   }
/*     */   
/*     */   private static OilBuildingData findOilBuilding(boolean paramBoolean) {
/*     */     try {
/* 205 */       for (byte b = 0; b < BuildingsManager.buildings.size(); b++) {
/* 206 */         BuildingsManager.Buildings buildings = BuildingsManager.buildings.get(b);
/* 207 */         if (buildings != null && buildings.Name != null && buildings.Name.length != 0)
/*     */         {
/*     */ 
/*     */           
/* 211 */           for (byte b1 = 0; b1 < buildings.Name.length; ) {
/* 212 */             String str = normalize(buildings.Name[b1]);
/* 213 */             boolean bool = paramBoolean ? isOilRefinery(buildings, b1, str) : isOilRig(buildings, b1, str);
/* 214 */             if (!bool) {
/*     */               b1++;
/*     */               continue;
/*     */             } 
/* 218 */             boolean bool1 = (buildings.ImageID != null && b1 >= 0 && b1 < buildings.ImageID.length) ? buildings.ImageID[b1] : true;
/* 219 */             return new OilBuildingData(b, b1, bool1, buildings.Name[b1]);
/*     */           }  } 
/*     */       } 
/* 222 */     } catch (Exception exception) {
/* 223 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 226 */     return null;
/*     */   }
/*     */   
/*     */   private static String getNormalizedBuildingName(BuildingsManager.Buildings paramBuildings, int paramInt) {
/*     */     try {
/* 231 */       if (paramBuildings == null || paramBuildings.Name == null || paramInt < 0 || paramInt >= paramBuildings.Name.length) {
/* 232 */         return "";
/*     */       }
/*     */       
/* 235 */       return normalize(paramBuildings.Name[paramInt]);
/* 236 */     } catch (Exception exception) {
/* 237 */       CFG.exceptionStack(exception);
/* 238 */       return "";
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String normalize(String paramString) {
/* 243 */     if (paramString == null) {
/* 244 */       return "";
/*     */     }
/*     */     
/* 247 */     String str = paramString.toLowerCase();
/* 248 */     str = str.replace('ı', 'i');
/* 249 */     str = str.replace('ğ', 'g');
/* 250 */     str = str.replace('ş', 's');
/* 251 */     str = str.replace('ç', 'c');
/* 252 */     str = str.replace('ö', 'o');
/* 253 */     str = str.replace('ü', 'u');
/* 254 */     return str.trim();
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\oil\LeagueOilManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */