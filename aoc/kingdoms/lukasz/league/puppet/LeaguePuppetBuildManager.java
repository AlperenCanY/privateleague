/*     */ package aoc.kingdoms.lukasz.league.puppet;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_PuppetBuildBuilding;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilAssets;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructionBuilding;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class LeaguePuppetBuildManager
/*     */ {
/*     */   public static final String ERROR_NOT_A_PUPPET = "Bu ulke senin puppetin degil";
/*     */   public static final String ERROR_NO_BUILDING_FOUND = "Petrol binasi tanimi bulunamadi";
/*     */   public static final String ERROR_NO_VALID_PROVINCE = "Uygun petrol ili bulunamadi";
/*     */   public static final String ERROR_NOT_ENOUGH_GOLD = "Yeterli altinin yok";
/*     */   public static final String ERROR_PROVINCE_OCCUPIED = "Hedef il isgal altinda";
/*     */   public static final String ERROR_NO_BUILDING_SLOT = "Hedef ilde bina yeri yok";
/*     */   public static final String ERROR_WRONG_RESOURCE = "Bu il petrol kaynagina sahip degil";
/*     */   public static final String ERROR_SEA_ACCESS = "Bu bina deniz erisimi istiyor";
/*     */   public static final String ERROR_ALREADY_BUILT = "Bu bina zaten kurulu";
/*     */   public static final String ERROR_ALREADY_QUEUED = "Bu bina zaten sirada";
/*     */   public static final String ERROR_WRONG_GOVERNMENT = "Bu bina hukumet kosulu istiyor";
/*     */   public static final String ERROR_WRONG_RELIGION = "Bu bina din kosulu istiyor";
/*     */   
/*     */   public static final class BuildOption
/*     */   {
/*     */     public final int lordCivID;
/*     */     public final int puppetCivID;
/*     */     public final int provinceID;
/*     */     public final int building;
/*     */     public final int buildingID;
/*     */     
/*     */     private BuildOption(int param1Int1, int param1Int2, int param1Int3, int param1Int4, int param1Int5, int param1Int6, int param1Int7, int param1Int8, String param1String1, String param1String2) {
/*  41 */       this.lordCivID = param1Int1;
/*  42 */       this.puppetCivID = param1Int2;
/*  43 */       this.provinceID = param1Int3;
/*  44 */       this.building = param1Int4;
/*  45 */       this.buildingID = param1Int5;
/*  46 */       this.cost = param1Int6;
/*  47 */       this.time = param1Int7;
/*  48 */       this.imageID = param1Int8;
/*  49 */       this.buildingName = param1String1;
/*  50 */       this.error = param1String2;
/*     */     }
/*     */     public final int cost; public final int time; public final int imageID; public final String buildingName; public final String error;
/*     */     public boolean isValid() {
/*  54 */       return (this.error == null);
/*     */     }
/*     */     
/*     */     public String getProvinceName() {
/*     */       try {
/*  59 */         return Game.getProvince(this.provinceID).getProvinceName();
/*  60 */       } catch (Exception exception) {
/*  61 */         CFG.exceptionStack(exception);
/*  62 */         return "Bilinmeyen Il";
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static BuildOption getOilRigOptionForActivePuppet() {
/*  70 */     return getBuildOption(Game.player.iCivID, getActivePuppetCivID(), false);
/*     */   }
/*     */   
/*     */   public static BuildOption getOilRefineryOptionForActivePuppet() {
/*  74 */     return getBuildOption(Game.player.iCivID, getActivePuppetCivID(), true);
/*     */   }
/*     */   
/*     */   public static boolean buildOilRigForActivePuppet() {
/*  78 */     return buildFromOption(getOilRigOptionForActivePuppet());
/*     */   }
/*     */   
/*     */   public static boolean buildOilRefineryForActivePuppet() {
/*  82 */     return buildFromOption(getOilRefineryOptionForActivePuppet());
/*     */   }
/*     */   
/*     */   public static boolean queuePuppetBuilding(int paramInt1, int paramInt2, int paramInt3, int paramInt4, boolean paramBoolean) {
/*     */     try {
/*  87 */       Province province = Game.getProvince(paramInt1);
/*  88 */       if (province == null || province.getCivID() <= 0) {
/*  89 */         return false;
/*     */       }
/*     */       
/*  92 */       int i = province.getCivID();
/*  93 */       if (paramBoolean) {
/*  94 */         if (validateProvinceRules(province, paramInt2, paramInt3) != null) {
/*  95 */           return false;
/*     */         }
/*     */       } else {
/*  98 */         String str = validatePuppetBuild(paramInt4, i, province, paramInt2, paramInt3);
/*  99 */         if (str != null) {
/* 100 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 104 */       if (!paramBoolean) {
/* 105 */         if (SteamMultiManager.isHost()) {
/* 106 */           M_PuppetBuildBuilding.provinceBuild.add(new M_PuppetBuildBuilding.BuildBuildingData(paramInt1, paramInt2, paramInt3));
/*     */         } else {
/* 108 */           M_PuppetBuildBuilding.requestCommand(paramInt1, paramInt2, paramInt3, paramInt4);
/* 109 */           return true;
/*     */         } 
/*     */       }
/*     */       
/* 113 */       int j = Game.getBuildingConstructionTime(i, paramInt1, paramInt2, paramInt3);
/* 114 */       if (!paramBoolean) {
/* 115 */         (Game.getCiv(paramInt4)).fGold -= Game.getBuildingConstructionCost(i, paramInt1, paramInt2, paramInt3);
/*     */       }
/*     */       
/* 118 */       province.buildingsConstruction.add(new ProvinceConstructionBuilding(paramInt2, paramInt3, j, j));
/* 119 */       province.iBuildingsConstructionSize = province.buildingsConstruction.size();
/* 120 */       Game.gameThreadTurns.addProvinceBuildingsUnderConstruction(paramInt1);
/* 121 */       if (paramInt4 == Game.player.iCivID || i == Game.player.iCivID) {
/* 122 */         Game.menuManager.addRebuildInGame_RightQueue();
/*     */       }
/* 124 */       return true;
/* 125 */     } catch (Exception exception) {
/* 126 */       CFG.exceptionStack(exception);
/* 127 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean buildFromOption(BuildOption paramBuildOption) {
/* 132 */     if (paramBuildOption == null || !paramBuildOption.isValid()) {
/* 133 */       Game.menuManager.addToastNegative("Puppet Binasi: ", getError(paramBuildOption), LeagueOilAssets.getOilBarImage());
/* 134 */       return false;
/*     */     } 
/*     */     
/* 137 */     boolean bool = queuePuppetBuilding(paramBuildOption.provinceID, paramBuildOption.building, paramBuildOption.buildingID, paramBuildOption.lordCivID, false);
/* 138 */     if (bool) {
/* 139 */       Game.menuManager.addToastPositive(paramBuildOption.buildingName + ": ", paramBuildOption.getProvinceName(), (paramBuildOption.imageID >= 0) ? paramBuildOption.imageID : LeagueOilAssets.getOilBarImage());
/*     */     } else {
/* 141 */       Game.menuManager.addToastNegative(paramBuildOption.buildingName + ": ", paramBuildOption.getProvinceName(), (paramBuildOption.imageID >= 0) ? paramBuildOption.imageID : LeagueOilAssets.getOilBarImage());
/*     */     } 
/* 143 */     return bool;
/*     */   }
/*     */   
/*     */   private static BuildOption getBuildOption(int paramInt1, int paramInt2, boolean paramBoolean) {
/*     */     try {
/* 148 */       if (!isPlayersPuppet(paramInt1, paramInt2)) {
/* 149 */         return invalidOption("Bu ulke senin puppetin degil");
/*     */       }
/*     */       
/* 152 */       LeagueOilManager.OilBuildingData oilBuildingData = paramBoolean ? LeagueOilManager.findOilRefineryBuilding() : LeagueOilManager.findOilRigBuilding();
/* 153 */       if (oilBuildingData == null) {
/* 154 */         return invalidOption("Petrol binasi tanimi bulunamadi");
/*     */       }
/*     */       
/* 157 */       Province province = findTargetProvince(paramInt2, oilBuildingData.building, oilBuildingData.buildingID);
/* 158 */       if (province == null) {
/* 159 */         return invalidOption("Uygun petrol ili bulunamadi");
/*     */       }
/*     */       
/* 162 */       String str = validatePuppetBuild(paramInt1, paramInt2, province, oilBuildingData.building, oilBuildingData.buildingID);
/* 163 */       if (str != null) {
/* 164 */         return invalidOption(str);
/*     */       }
/*     */       
/* 167 */       int i = Game.getBuildingConstructionCost(paramInt2, province.getProvinceID(), oilBuildingData.building, oilBuildingData.buildingID);
/* 168 */       int j = Game.getBuildingConstructionTime(paramInt2, province.getProvinceID(), oilBuildingData.building, oilBuildingData.buildingID);
/* 169 */       return new BuildOption(paramInt1, paramInt2, province.getProvinceID(), oilBuildingData.building, oilBuildingData.buildingID, i, j, oilBuildingData.imageID, oilBuildingData.name, null);
/* 170 */     } catch (Exception exception) {
/* 171 */       CFG.exceptionStack(exception);
/* 172 */       return invalidOption("Uygun petrol ili bulunamadi");
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Province findTargetProvince(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/* 178 */       if (Game.iActiveProvince >= 0) {
/* 179 */         Province province = Game.getProvince(Game.iActiveProvince);
/* 180 */         if (province != null && province.getCivID() == paramInt1 && canBuildInProvince(province, paramInt2, paramInt3)) {
/* 181 */           return province;
/*     */         }
/*     */       } 
/*     */       
/* 185 */       Civilization civilization = Game.getCiv(paramInt1);
/* 186 */       for (byte b = 0; b < civilization.getNumOfProvinces(); b++) {
/* 187 */         Province province = Game.getProvince(civilization.getProvinceID(b));
/* 188 */         if (province != null && canBuildInProvince(province, paramInt2, paramInt3)) {
/* 189 */           return province;
/*     */         }
/*     */       } 
/* 192 */     } catch (Exception exception) {
/* 193 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 196 */     return null;
/*     */   }
/*     */   
/*     */   private static boolean canBuildInProvince(Province paramProvince, int paramInt1, int paramInt2) {
/* 200 */     return (validateProvinceRules(paramProvince, paramInt1, paramInt2) == null);
/*     */   }
/*     */   
/*     */   private static String validatePuppetBuild(int paramInt1, int paramInt2, Province paramProvince, int paramInt3, int paramInt4) {
/* 204 */     if (!isPlayersPuppet(paramInt1, paramInt2)) {
/* 205 */       return "Bu ulke senin puppetin degil";
/*     */     }
/*     */     
/* 208 */     String str = validateProvinceRules(paramProvince, paramInt3, paramInt4);
/* 209 */     if (str != null) {
/* 210 */       return str;
/*     */     }
/*     */     
/* 213 */     int i = Game.getBuildingConstructionCost(paramInt2, paramProvince.getProvinceID(), paramInt3, paramInt4);
/* 214 */     if ((Game.getCiv(paramInt1)).fGold < i) {
/* 215 */       return "Yeterli altinin yok";
/*     */     }
/*     */     
/* 218 */     return null;
/*     */   }
/*     */   
/*     */   private static String validateProvinceRules(Province paramProvince, int paramInt1, int paramInt2) {
/*     */     try {
/* 223 */       if (paramProvince == null) {
/* 224 */         return "Uygun petrol ili bulunamadi";
/*     */       }
/*     */       
/* 227 */       if (paramProvince.isOccupied()) {
/* 228 */         return "Hedef il isgal altinda";
/*     */       }
/* 230 */       if (paramProvince.getUsedBuildingsSlots() >= paramProvince.iBuildingsLimit) {
/* 231 */         return "Hedef ilde bina yeri yok";
/*     */       }
/*     */       
/* 234 */       BuildingsManager.Buildings buildings = BuildingsManager.buildings.get(paramInt1);
/* 235 */       if (buildings == null) {
/* 236 */         return "Petrol binasi tanimi bulunamadi";
/*     */       }
/* 238 */       if (buildings.RequiredResource >= 0 && buildings.RequiredResource != paramProvince.getResourceID()) {
/* 239 */         return "Bu il petrol kaynagina sahip degil";
/*     */       }
/* 241 */       if (buildings.RequiredGovernmentID >= 0 && buildings.RequiredGovernmentID != Game.getCiv(paramProvince.getCivID()).getIdeologyID()) {
/* 242 */         return "Bu bina hukumet kosulu istiyor";
/*     */       }
/* 244 */       if (buildings.RequiredReligionID >= 0 && buildings.RequiredReligionID != Game.getCiv(paramProvince.getCivID()).getReligionID()) {
/* 245 */         return "Bu bina din kosulu istiyor";
/*     */       }
/* 247 */       if (buildings.SeaAccessRequired && paramProvince.getLevelOfPort() < 0) {
/* 248 */         return "Bu bina deniz erisimi istiyor";
/*     */       }
/* 250 */       if (paramProvince.buildingBuilt(paramInt1, paramInt2)) {
/* 251 */         return "Bu bina zaten kurulu";
/*     */       }
/* 253 */       if (paramProvince.isUnderConstruction(paramInt1, paramInt2)) {
/* 254 */         return "Bu bina zaten sirada";
/*     */       }
/* 256 */     } catch (Exception exception) {
/* 257 */       CFG.exceptionStack(exception);
/* 258 */       return "Uygun petrol ili bulunamadi";
/*     */     } 
/*     */     
/* 261 */     return null;
/*     */   }
/*     */   
/*     */   private static boolean isPlayersPuppet(int paramInt1, int paramInt2) {
/*     */     try {
/* 266 */       return (paramInt1 > 0 && paramInt2 > 0 && paramInt1 != paramInt2 && Game.getCiv(paramInt2).getPuppetOfCivID() == paramInt1);
/* 267 */     } catch (Exception exception) {
/* 268 */       CFG.exceptionStack(exception);
/* 269 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int getActivePuppetCivID() {
/*     */     try {
/* 275 */       return (InGame_Civ.iActiveCivID > 0) ? InGame_Civ.iActiveCivID : Game.player.iCivID;
/* 276 */     } catch (Exception exception) {
/* 277 */       CFG.exceptionStack(exception);
/* 278 */       return -1;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static BuildOption invalidOption(String paramString) {
/* 283 */     return new BuildOption(-1, -1, -1, -1, -1, 0, 0, LeagueOilAssets.getOilBarImage(), "Petrol Binasi", paramString);
/*     */   }
/*     */   
/*     */   private static String getError(BuildOption paramBuildOption) {
/* 287 */     return (paramBuildOption != null && paramBuildOption.error != null) ? paramBuildOption.error : "Uygun petrol ili bulunamadi";
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\LeaguePuppetBuildManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */