/*     */ package aoc.kingdoms.lukasz.map.civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.graph.Graph;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Graph;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class CivilizationRanking
/*     */ {
/*  32 */   public static float bestArmyAttackDefense = 0.0F;
/*  33 */   public static int rankingMaxCivs = 0;
/*     */   
/*  35 */   public static int numGold = 1;
/*  36 */   public static int numSilver = 1;
/*  37 */   public static int numBronze = 1;
/*     */   
/*     */   public static final void buildCivilizationRanking() {
/*  40 */     bestArmyAttackDefense = 0.0F;
/*  41 */     rankingMaxCivs = 0;
/*     */     
/*  43 */     for (int i = 1, bestArmyCiv = 0; i < Game.getCivsSize(); i++) {
/*  44 */       bestArmyCiv = Game.getCiv(i).getUnitsBest_AttackDefense();
/*     */       
/*  46 */       if (bestArmyAttackDefense < bestArmyCiv) {
/*  47 */         bestArmyAttackDefense = bestArmyCiv;
/*     */       }
/*     */     } 
/*     */     
/*  51 */     List<Integer> tCivs = new ArrayList<>();
/*     */     int j;
/*  53 */     for (j = 1; j < Game.getCivsSize(); j++) {
/*  54 */       (Game.getCiv(j)).iCivRankScoreArmy = 0.0F;
/*     */ 
/*     */       
/*  57 */       if (Game.getCiv(j).getNumOfProvinces() > 0) {
/*  58 */         tCivs.add(Integer.valueOf(j));
/*  59 */         updateCivilizationRanking(j);
/*  60 */         rankingMaxCivs++;
/*     */       } else {
/*     */         
/*  63 */         (Game.getCiv(j)).iCivRankPosition = Game.getCivsSize();
/*     */       } 
/*     */     } 
/*     */     
/*  67 */     updateCivilizationRanking_Army();
/*     */ 
/*     */     
/*  70 */     for (j = 1; j < Game.getCivsSize(); j++) {
/*  71 */       (Game.getCiv(j)).iCivRankScore += (Game.getCiv(j)).iCivRankScoreArmy;
/*     */     }
/*     */     
/*     */     int iSize;
/*  75 */     for (j = 0, iSize = ResourcesManager.worldResources_LargestProducer.size(); j < iSize; j++) {
/*  76 */       (Game.getCiv(((Integer)ResourcesManager.worldResources_LargestProducer.get(j)).intValue())).iCivRankScore += GameValues.civRank.CIV_SCORE_PER_LARGEST_PRODUCER;
/*     */     }
/*     */ 
/*     */     
/*  80 */     for (j = 1; j < Game.getCivsSize(); j++) {
/*  81 */       if (Game.getCiv(j).getNumOfProvinces() > 0 && Game.getCiv(j).getCivID() != Game.getCiv(j).getPuppetOfCivID() && 
/*  82 */         Game.getCiv(j).getPuppetOfCivID() == Game.getCiv(Game.getCiv(j).getPuppetOfCivID()).getPuppetOfCivID()) {
/*  83 */         (Game.getCiv(Game.getCiv(j).getPuppetOfCivID())).iCivRankScore += (Game.getCiv(j)).iCivRankScore * GameValues.civRank.CIV_SCORE_VASSALS;
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  89 */     int tID = 1;
/*  90 */     while (tCivs.size() > 0) {
/*  91 */       int tBestID = 0;
/*     */       
/*  93 */       for (int k = 1, m = tCivs.size(); k < m; k++) {
/*  94 */         if ((Game.getCiv(((Integer)tCivs.get(tBestID)).intValue())).iCivRankScore < (Game.getCiv(((Integer)tCivs.get(k)).intValue())).iCivRankScore) {
/*  95 */           tBestID = k;
/*     */         }
/*     */       } 
/*     */       
/*  99 */       (Game.getCiv(((Integer)tCivs.get(tBestID)).intValue())).iCivRankPosition = tID++;
/*     */       
/* 101 */       tCivs.remove(tBestID);
/*     */     } 
/*     */     
/* 104 */     numGold = (int)Math.min(7.0D, Math.max(2.0D, Math.ceil((rankingMaxCivs * 0.07F))));
/* 105 */     numSilver = numGold + (int)Math.min(8.0D, Math.max(2.0D, Math.ceil((rankingMaxCivs * 0.07F))));
/* 106 */     numBronze = numSilver + Math.max(2, (int)(rankingMaxCivs * 0.55F));
/*     */   }
/*     */   
/*     */   public static final void updateCivilizationRanking(int iCivID) {
/* 110 */     (Game.getCiv(iCivID)).iCivRankScore = getCivilizationRanking(iCivID);
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking(int iCivID) {
/* 114 */     return getCivilizationRanking_Rank(iCivID) + 
/* 115 */       getCivilizationRanking_Economy(iCivID) + 
/* 116 */       getCivilizationRanking_TaxEfficiency(iCivID) + 
/* 117 */       getCivilizationRanking_Technology(iCivID) + 
/* 118 */       getCivilizationRanking_Legacy(iCivID) + 
/* 119 */       getCivilizationRanking_LevelsUpgrades(iCivID) + 
/* 120 */       getCivilizationRanking_Buildings(iCivID) + 
/* 121 */       (Game.getCiv(iCivID)).iCivRankScoreArmy;
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_INFO(int iCivID) {
/* 125 */     return getCivilizationRanking_Rank(iCivID) + 
/* 126 */       getCivilizationRanking_Economy(iCivID) + 
/* 127 */       getCivilizationRanking_TaxEfficiency(iCivID) + 
/* 128 */       getCivilizationRanking_Technology(iCivID) + 
/* 129 */       (Game.getCiv(iCivID)).iCivRankScoreArmy + 
/* 130 */       getCivilizationRanking_LargestProducer(iCivID) + 
/* 131 */       getCivilizationRanking_Legacy(iCivID) + 
/* 132 */       getCivilizationRanking_LevelsUpgrades(iCivID) + 
/* 133 */       getCivilizationRanking_Buildings(iCivID) + 
/* 134 */       getCivilizationRanking_Vassals(iCivID);
/*     */   }
/*     */   
/*     */   public static final void updateCivilizationRanking_Army() {
/* 138 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 139 */       for (int j = Game.getProvince(i).getArmySize() - 1; j >= 0; j--) {
/* 140 */         (Game.getCiv((Game.getProvince(i).getArmy(j)).civID)).iCivRankScoreArmy += Game.getProvince(i).getArmy(j).getCivilizationRanking_ArmyScore();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_Rank(int iCivID) {
/* 146 */     return GameValues.civRank.CIV_SCORE_RANK[(Game.getCiv(iCivID)).iCivRankID];
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_TaxEfficiency(int iCivID) {
/* 150 */     return Game.getCiv(iCivID).getTaxEfficiencyTotal_CivRank() * GameValues.civRank.CIV_SCORE_PER_TAX_EFFICIENCY;
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_Economy(int iCivID) {
/* 154 */     return Game.getCiv(iCivID).getEconomyTotal_CivRank() * GameValues.civRank.CIV_SCORE_PER_ECONOMY;
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_Technology(int iCivID) {
/* 158 */     return Game.getCiv(iCivID).getResearchedTechnologies() * GameValues.civRank.CIV_SCORE_PER_TECHNOLOGY;
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_Legacy(int iCivID) {
/* 162 */     return Game.getCiv(iCivID).getLegaciesUnlocked() * GameValues.civRank.CIV_SCORE_PER_LEGACY;
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_LevelsUpgrades(int iCivID) {
/* 166 */     return (Game.getCiv(iCivID).getCapitalLevel() + Game.getCiv(iCivID).getMilitaryAcademyLevel() + Game.getCiv(iCivID).getMilitaryAcademyForGeneralsLevel() + Game.getCiv(iCivID).getSupremeCourtLevel() + Game.getCiv(iCivID).getNuclearReactorLevel()) * GameValues.civRank.CIV_SCORE_PER_LEVELS_UPGRADES;
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_Buildings(int iCivID) {
/* 170 */     return Game.getCiv(iCivID).getConstructedBuildings() * GameValues.civRank.CIV_SCORE_PER_BUILDING;
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_LargestProducer(int iCivID) {
/* 174 */     float out = 0.0F;
/*     */     
/* 176 */     for (int i = 0, iSize = ResourcesManager.worldResources_LargestProducer.size(); i < iSize; i++) {
/* 177 */       if (((Integer)ResourcesManager.worldResources_LargestProducer.get(i)).intValue() == iCivID) {
/* 178 */         out += GameValues.civRank.CIV_SCORE_PER_LARGEST_PRODUCER;
/*     */       }
/*     */     } 
/*     */     
/* 182 */     return out;
/*     */   }
/*     */   
/*     */   public static final float getCivilizationRanking_Vassals(int iCivID) {
/* 186 */     float out = 0.0F;
/*     */     
/* 188 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 189 */       if (Game.getCiv(i).getNumOfProvinces() > 0 && iCivID == Game.getCiv(i).getPuppetOfCivID() && Game.getCiv(i).getCivID() != Game.getCiv(i).getPuppetOfCivID() && 
/* 190 */         Game.getCiv(i).getPuppetOfCivID() == Game.getCiv(Game.getCiv(i).getPuppetOfCivID()).getPuppetOfCivID()) {
/* 191 */         out += (Game.getCiv(i)).iCivRankScore * GameValues.civRank.CIV_SCORE_VASSALS;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 196 */     return out;
/*     */   }
/*     */   
/*     */   public static final int getCivilizationRanking_IMG_STAR_CIVID(int iCivID) {
/* 200 */     if ((Game.getCiv(iCivID)).iCivRankPosition <= numGold) {
/* 201 */       return Images.rankGold;
/*     */     }
/* 203 */     if ((Game.getCiv(iCivID)).iCivRankPosition <= numSilver) {
/* 204 */       return Images.rankSilver;
/*     */     }
/* 206 */     if ((Game.getCiv(iCivID)).iCivRankPosition <= numBronze) {
/* 207 */       return Images.rankBronze;
/*     */     }
/*     */     
/* 210 */     return Images.rankBlack;
/*     */   }
/*     */   
/*     */   public static final float getDiplomacyPoints_RankStar(int iCivID) {
/* 214 */     if ((Game.getCiv(iCivID)).iCivRankPosition <= numGold) {
/* 215 */       return GameValues.diplomacy.DIPLOMACY_POINTS_RANK_GOLD;
/*     */     }
/* 217 */     if ((Game.getCiv(iCivID)).iCivRankPosition <= numSilver) {
/* 218 */       return GameValues.diplomacy.DIPLOMACY_POINTS_RANK_SILVER;
/*     */     }
/* 220 */     if ((Game.getCiv(iCivID)).iCivRankPosition <= numBronze) {
/* 221 */       return GameValues.diplomacy.DIPLOMACY_POINTS_RANK_BRONZE;
/*     */     }
/*     */     
/* 224 */     return GameValues.diplomacy.DIPLOMACY_POINTS_RANK_BLACK;
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHover_CivilizationRanking_Short(int iCivID, boolean showTitleBG, boolean drawGraph) {
/* 228 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 229 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 231 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationRank") + ": ", "" + (Game.getCiv(iCivID)).iCivRankPosition, getCivilizationRanking_IMG_STAR_CIVID(iCivID), CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 232 */     nElements.add(new MenuElement_HoverElement(nData));
/* 233 */     nData.clear();
/*     */     
/* 235 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Prestige") + ": ", "" + CFG.getPrecision2(getCivilizationRanking_INFO(iCivID), 10), getCivilizationRanking_IMG_STAR_CIVID(iCivID), CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 236 */     nElements.add(new MenuElement_HoverElement(nData));
/* 237 */     nData.clear();
/*     */     
/* 239 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHover_CivilizationRanking(int iCivID, boolean showTitleBG, boolean drawGraph) {
/* 243 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 244 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 246 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(iCivID, Game.lang.get("CivilizationRank") + ": " + (((Game.getCiv(iCivID)).iCivRankPosition > 0) ? (String)Integer.valueOf((Game.getCiv(iCivID)).iCivRankPosition) : "---")));
/* 247 */     nElements.add(new MenuElement_HoverElement(nData));
/* 248 */     nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 261 */     float totalPrestige = getCivilizationRanking_INFO(iCivID);
/*     */     
/* 263 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Prestige") + ": ", "" + CFG.getPrecision2(totalPrestige, 10), getCivilizationRanking_IMG_STAR_CIVID(iCivID), CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 264 */     nElements.add(new MenuElement_HoverElement(nData));
/* 265 */     nData.clear();
/*     */     
/* 267 */     if (drawGraph) {
/*     */       try {
/* 269 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 270 */         nElements.add(new MenuElement_HoverElement(nData));
/* 271 */         nData.clear();
/*     */         
/* 273 */         nData.add(new MenuElement_HoverElement_Type_Graph(Game.lang.get("Prestige"), Graph.GraphType.PLAYER_PRESTIGE, false));
/* 274 */         nElements.add(new MenuElement_HoverElement(nData));
/* 275 */         nData.clear();
/*     */       }
/* 277 */       catch (Exception ex) {
/* 278 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 282 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 283 */     nElements.add(new MenuElement_HoverElement(nData, !drawGraph));
/* 284 */     nData.clear();
/*     */     
/* 286 */     List<SortedElements> sortedElements = new ArrayList<>();
/*     */     
/* 288 */     totalPrestige = Math.max(0.1F, totalPrestige);
/*     */     
/* 290 */     float value = getCivilizationRanking_Rank(iCivID);
/* 291 */     nData.add(new MenuElement_HoverElement_Type_Text(getCivilizationRank_Name((Game.getCiv(iCivID)).iCivRankID) + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 292 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 293 */     nData.add(new MenuElement_HoverElement_Type_Image(getCivilizationRank_IMG((Game.getCiv(iCivID)).iCivRankID), CFG.PADDING, CFG.PADDING));
/* 294 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 295 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 296 */     nData.clear();
/*     */     
/* 298 */     value = getCivilizationRanking_TaxEfficiency(iCivID);
/* 299 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 300 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 301 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.tax, CFG.PADDING, CFG.PADDING));
/* 302 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 303 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 304 */     nData.clear();
/*     */     
/* 306 */     value = getCivilizationRanking_Economy(iCivID);
/* 307 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 308 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 309 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, CFG.PADDING));
/* 310 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 311 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 312 */     nData.clear();
/*     */     
/* 314 */     value = getCivilizationRanking_LargestProducer(iCivID);
/* 315 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LargestProducer") + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 316 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 317 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, CFG.PADDING));
/* 318 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 319 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 320 */     nData.clear();
/*     */     
/* 322 */     value = getCivilizationRanking_Technology(iCivID);
/* 323 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Technology") + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 324 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 325 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, CFG.PADDING));
/* 326 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 327 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 328 */     nData.clear();
/*     */     
/* 330 */     value = getCivilizationRanking_Legacy(iCivID);
/* 331 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationLegacy") + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 332 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 333 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, CFG.PADDING));
/* 334 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 335 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 336 */     nData.clear();
/*     */     
/* 338 */     value = getCivilizationRanking_LevelsUpgrades(iCivID);
/* 339 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CapitalCity") + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 340 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 341 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, CFG.PADDING));
/* 342 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 343 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 344 */     nData.clear();
/*     */     
/* 346 */     value = getCivilizationRanking_Buildings(iCivID);
/* 347 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Buildings") + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 348 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 349 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.buildings, CFG.PADDING, CFG.PADDING));
/* 350 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 351 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 352 */     nData.clear();
/*     */     
/* 354 */     value = (Game.getCiv(iCivID)).iCivRankScoreArmy;
/* 355 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Army") + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 356 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 357 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, CFG.PADDING));
/* 358 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 359 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 360 */     nData.clear();
/*     */     
/* 362 */     value = getCivilizationRanking_Vassals(iCivID);
/* 363 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(Game_Ages.getVassals()) + ": ", CFG.FONT_REGULAR, Colors.HOVER_LEFT));
/* 364 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(value, 10), CFG.FONT_BOLD, (value <= 0.0F) ? Colors.HOVER_NEUTRAL : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 365 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, CFG.PADDING));
/* 366 */     nData.add(new MenuElement_HoverElement_Type_Text(" [" + CFG.getPrecision2(value / totalPrestige * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 367 */     sortedElements.add(new SortedElements(new MenuElement_HoverElement(nData, !drawGraph), value));
/* 368 */     nData.clear();
/*     */     
/* 370 */     while (!sortedElements.isEmpty()) {
/* 371 */       int bestID = 0;
/*     */       
/* 373 */       for (int i = sortedElements.size() - 1; i > 0; i--) {
/* 374 */         if (((SortedElements)sortedElements.get(bestID)).value < ((SortedElements)sortedElements.get(i)).value) {
/* 375 */           bestID = i;
/*     */         }
/*     */       } 
/*     */       
/* 379 */       if (((SortedElements)sortedElements.get(bestID)).value > 0.0F) {
/* 380 */         nElements.add(((SortedElements)sortedElements.get(bestID)).hoverElement);
/*     */       }
/* 382 */       sortedElements.remove(bestID);
/*     */     } 
/*     */ 
/*     */     
/* 386 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 387 */     nElements.add(new MenuElement_HoverElement(nData, !drawGraph));
/* 388 */     nData.clear();
/*     */     
/* 390 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 391 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(getDiplomacyPoints_RankStar(iCivID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE));
/* 392 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.diplomacy, CFG.PADDING, 0));
/* 393 */     nElements.add(new MenuElement_HoverElement(nData, !drawGraph));
/* 394 */     nData.clear();
/*     */     
/* 396 */     if (showTitleBG && drawGraph && 
/* 397 */       CFG.isDesktop()) {
/* 398 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 399 */       nElements.add(new MenuElement_HoverElement(nData));
/* 400 */       nData.clear();
/*     */       
/* 402 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Shortcut") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 403 */       nData.add(new MenuElement_HoverElement_Type_Text("R", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 404 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rank, CFG.PADDING, 0));
/* 405 */       nElements.add(new MenuElement_HoverElement(nData));
/* 406 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 410 */     if (showTitleBG) {
/* 411 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 412 */       nElements.add(new MenuElement_HoverElement(nData));
/* 413 */       nData.clear();
/*     */       
/* 415 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Ranking"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 416 */       nElements.add(new MenuElement_HoverElement(nData));
/* 417 */       nData.clear();
/*     */       
/* 419 */       return new MenuElement_Hover(nElements, true);
/*     */     } 
/*     */     
/* 422 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static class SortedElements {
/*     */     public MenuElement_HoverElement hoverElement;
/*     */     public float value;
/*     */     
/*     */     public SortedElements(MenuElement_HoverElement hoverElement, float value) {
/* 430 */       this.hoverElement = hoverElement;
/* 431 */       this.value = value;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getCivilizationRank(int iNumOfProvinces) {
/* 438 */     if (iNumOfProvinces < GameValues.civRank.CIV_RANK_PROVINCES[0]) {
/* 439 */       return 0;
/*     */     }
/*     */     
/* 442 */     if (iNumOfProvinces < GameValues.civRank.CIV_RANK_PROVINCES[1]) {
/* 443 */       return 1;
/*     */     }
/*     */     
/* 446 */     if (iNumOfProvinces < GameValues.civRank.CIV_RANK_PROVINCES[2]) {
/* 447 */       return 2;
/*     */     }
/*     */     
/* 450 */     if (iNumOfProvinces < GameValues.civRank.CIV_RANK_PROVINCES[3]) {
/* 451 */       return 3;
/*     */     }
/*     */     
/* 454 */     if (iNumOfProvinces < GameValues.civRank.CIV_RANK_PROVINCES[4]) {
/* 455 */       return 4;
/*     */     }
/*     */     
/* 458 */     return 5;
/*     */   }
/*     */   
/*     */   public static String getCivilizationRank_Name(int iRank) {
/*     */     try {
/* 463 */       return Game.lang.get(GameValues.civRank.CIV_RANK_NAME[iRank]);
/* 464 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 468 */       switch (iRank) {
/*     */         case 1:
/* 470 */           return Game.lang.get("LocalPower");
/*     */         case 2:
/* 472 */           return Game.lang.get("RegionalPower");
/*     */         case 3:
/* 474 */           return Game.lang.get("MajorPower");
/*     */         case 4:
/* 476 */           return Game.lang.get("GreatPower");
/*     */         case 5:
/* 478 */           return Game.lang.get("Empire");
/*     */       } 
/*     */       
/* 481 */       return Game.lang.get("CityState");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getCivilizationRank_IMG(int iRank) {
/* 516 */     switch (iRank) {
/*     */       case 0:
/* 518 */         return Images.civRank_0;
/*     */       case 1:
/* 520 */         return Images.civRank_1;
/*     */       case 2:
/* 522 */         return Images.civRank_2;
/*     */       case 3:
/* 524 */         return Images.civRank_3;
/*     */       case 4:
/* 526 */         return Images.civRank_4;
/*     */       case 5:
/* 528 */         return Images.civRank_5;
/*     */     } 
/*     */     
/* 531 */     return Images.civRank_5;
/*     */   }
/*     */ 
/*     */   
/*     */   public static MenuElement_Hover buildElementHover(int iCivID, int iRank) {
/* 536 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 537 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 539 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("CivilizationRank") + ": ", CFG.FONT_BOLD));
/* 540 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getCivilizationRank_Name(iRank), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 541 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle(getCivilizationRank_IMG(iRank), CFG.PADDING, 0));
/* 542 */     nElements.add(new MenuElement_HoverElement(nData));
/* 543 */     nData.clear();
/*     */     
/* 545 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 546 */     nElements.add(new MenuElement_HoverElement(nData));
/* 547 */     nData.clear();
/*     */     
/* 549 */     String sProvinces = "";
/*     */     
/* 551 */     if (iRank == 0) {
/* 552 */       sProvinces = "1 - " + GameValues.civRank.CIV_RANK_PROVINCES[iRank];
/*     */     } else {
/*     */       
/*     */       try {
/* 556 */         sProvinces = "" + (GameValues.civRank.CIV_RANK_PROVINCES[iRank - 1] + 1) + " - " + GameValues.civRank.CIV_RANK_PROVINCES[iRank];
/* 557 */       } catch (Exception ex) {
/* 558 */         sProvinces = "" + (GameValues.civRank.CIV_RANK_PROVINCES[iRank - 1] + 1) + "+";
/*     */       } 
/*     */     } 
/*     */     
/* 562 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Required"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 563 */     nElements.add(new MenuElement_HoverElement(nData));
/* 564 */     nData.clear();
/*     */     
/* 566 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", sProvinces, Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 567 */     nElements.add(new MenuElement_HoverElement(nData));
/* 568 */     nData.clear();
/*     */     
/* 570 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 571 */     nElements.add(new MenuElement_HoverElement(nData));
/* 572 */     nData.clear();
/*     */     
/* 574 */     if (Game.getCiv(iCivID).getPuppetOfCivID() == iCivID) {
/* 575 */       if (GameValues.civRank.CIV_BASE_INCOME[iRank] != 0.0F) {
/* 576 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", "+" + CFG.getPrecision2(GameValues.civRank.CIV_BASE_INCOME[iRank], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 577 */         nElements.add(new MenuElement_HoverElement(nData));
/* 578 */         nData.clear();
/*     */       }
/*     */     
/*     */     }
/* 582 */     else if (GameValues.civRank.CIV_BASE_INCOME[iRank] != 0.0F) {
/* 583 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get(Game_Ages.getVassal()) + ", " + Game.lang.get("Income") + ": ", "+" + CFG.getPrecision2(GameValues.civRank.CIV_BASE_INCOME_VASSAL[iRank], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 584 */       nElements.add(new MenuElement_HoverElement(nData));
/* 585 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 589 */     if (GameValues.civRank.CIV_RANK_ARMY_MAINTENANCE[iRank] != 0.0F) {
/* 590 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMaintenance") + ": ", "" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_ARMY_MAINTENANCE[iRank] * 100.0F, 100) + "%", Images.armyMaintenance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 591 */       nElements.add(new MenuElement_HoverElement(nData));
/* 592 */       nData.clear();
/*     */     } 
/*     */     
/* 595 */     if (GameValues.civRank.CIV_RANK_MANPOWER_MAX[iRank] != 0) {
/* 596 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "+" + GameValues.civRank.CIV_RANK_MANPOWER_MAX[iRank], Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 597 */       nElements.add(new MenuElement_HoverElement(nData));
/* 598 */       nData.clear();
/*     */     } 
/*     */     
/* 601 */     if (GameValues.civRank.CIV_RANK_INVEST_ECONOMY_COST[iRank] != 0.0F) {
/* 602 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", "" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_INVEST_ECONOMY_COST[iRank] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 603 */       nElements.add(new MenuElement_HoverElement(nData));
/* 604 */       nData.clear();
/*     */     } 
/*     */     
/* 607 */     if (GameValues.civRank.CIV_RANK_BUILDING_CONSTRUCTION_COST[iRank] != 0.0F) {
/* 608 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", "" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_BUILDING_CONSTRUCTION_COST[iRank] * 100.0F, 100) + "%", Images.build, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 609 */       nElements.add(new MenuElement_HoverElement(nData));
/* 610 */       nData.clear();
/*     */     } 
/*     */     
/* 613 */     if (GameValues.civRank.CIV_RANK_PROVINCE_MAINTENANCE[iRank] != 0.0F) {
/* 614 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", ((GameValues.civRank.CIV_RANK_PROVINCE_MAINTENANCE[iRank] > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.civRank.CIV_RANK_PROVINCE_MAINTENANCE[iRank] * 100.0F, 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 615 */       nElements.add(new MenuElement_HoverElement(nData));
/* 616 */       nData.clear();
/*     */     } 
/*     */     
/* 619 */     if (GameValues.civRank.CIV_RANK_ADVISOR_COST[iRank] != 0.0F) {
/* 620 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorCost") + ": ", "" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_ADVISOR_COST[iRank] * 100.0F, 100) + "%", Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 621 */       nElements.add(new MenuElement_HoverElement(nData));
/* 622 */       nData.clear();
/*     */     } 
/*     */     
/* 625 */     if (GameValues.civRank.CIV_RANK_GENERAL_COST[iRank] != 0.0F) {
/* 626 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralCost") + ": ", "" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_GENERAL_COST[iRank] * 100.0F, 100) + "%", Images.general, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 627 */       nElements.add(new MenuElement_HoverElement(nData));
/* 628 */       nData.clear();
/*     */     } 
/*     */     
/* 631 */     if (GameValues.civRank.CIV_RANK_MONTHLY_LEGACY[iRank] != 0.0F) {
/* 632 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "+" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_MONTHLY_LEGACY[iRank], 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 633 */       nElements.add(new MenuElement_HoverElement(nData));
/* 634 */       nData.clear();
/*     */     } 
/*     */     
/* 637 */     if (GameValues.civRank.CIV_RANK_MONTHLY_RESEARCH[iRank] != 0.0F) {
/* 638 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", "+" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_MONTHLY_RESEARCH[iRank], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 639 */       nElements.add(new MenuElement_HoverElement(nData));
/* 640 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 645 */     if (GameValues.civRank.CIV_RANK_LOAN_INTEREST[iRank] != 0.0F) {
/* 646 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Interest") + ": ", "" + CFG.getPrecision2(GameValues.civRank.CIV_RANK_LOAN_INTEREST[iRank], 100) + "%", Images.loan, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 647 */       nElements.add(new MenuElement_HoverElement(nData));
/* 648 */       nData.clear();
/*     */     } 
/*     */     
/* 651 */     if (GameValues.civRank.CIV_RANK_WAR_SCORE_COST[iRank] != 0.0F) {
/* 652 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WarScoreCost") + ": ", ((GameValues.civRank.CIV_RANK_WAR_SCORE_COST[iRank] > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.civRank.CIV_RANK_WAR_SCORE_COST[iRank] * 100.0F, 100) + "%", Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 653 */       nElements.add(new MenuElement_HoverElement(nData));
/* 654 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 658 */     if (Game.menuManager.getInGame()) {
/* 659 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 660 */       nElements.add(new MenuElement_HoverElement(nData));
/* 661 */       nData.clear();
/*     */       
/* 663 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivilizationRank"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 664 */       nElements.add(new MenuElement_HoverElement(nData));
/* 665 */       nData.clear();
/*     */       
/* 667 */       return new MenuElement_Hover(nElements, true);
/*     */     } 
/*     */     
/* 670 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\CivilizationRanking.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */