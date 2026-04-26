/*     */ package aoc.kingdoms.lukasz.map.allianceHRE;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class HREManager
/*     */ {
/*     */   public static final int TYPE_OF_ALLIANCE_HRE = 0;
/*  32 */   public static int numOfReforms = 15;
/*     */   
/*  34 */   public static List<Image> reformsIMG = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getManpower_Emperor(int allianceID) {
/*  39 */     int out = ((Alliance)Game.alliancesSpecial.get(allianceID)).getNumOfCivilizations_FirstTier() + ((Alliance)Game.alliancesSpecial.get(allianceID)).getNumOfCivilizations_SecondTier();
/*     */     
/*  41 */     return (int)(out * GameValues.hre.HRE_EMPEROR_MANPOWER);
/*     */   }
/*     */   
/*     */   public static float getIncome_Emperor(int allianceID) {
/*  45 */     int out = ((Alliance)Game.alliancesSpecial.get(allianceID)).getNumOfCivilizations_FirstTier() + ((Alliance)Game.alliancesSpecial.get(allianceID)).getNumOfCivilizations_SecondTier();
/*     */     
/*  47 */     return out * GameValues.hre.HRE_EMPEROR_INCOME;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void uniteHRE(int allianceID) {
/*  53 */     if (((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID > 0) {
/*     */       try {
/*  55 */         if (((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID == Game.player.iCivID) {
/*  56 */           SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.UNITE_HRE);
/*     */         }
/*     */         
/*  59 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).setCivTag(((Alliance)Game.alliancesSpecial.get(allianceID)).FlagTag);
/*     */         
/*  61 */         Game.addSimpleTask(new Game.SimpleTask("loadFlagCiv" + ((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID, ((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)
/*     */             {
/*     */               public void update() {
/*  64 */                 Game.getCiv(this.id).disposeFlag();
/*  65 */                 Game.getCiv(this.id).loadFlag();
/*     */               }
/*     */             });
/*     */         
/*  69 */         int toCivID = ((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID;
/*     */         
/*     */         int i;
/*  72 */         for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.size() - 1; i >= 0; i--) {
/*     */           try {
/*  74 */             if (((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue() != toCivID) {
/*  75 */               Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).removeAllArmies();
/*     */             }
/*  77 */           } catch (Exception ex) {
/*  78 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */         
/*  82 */         for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.size() - 1; i >= 0; i--) {
/*     */           try {
/*  84 */             if (((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue() != toCivID) {
/*  85 */               Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).removeAllArmies();
/*     */             }
/*  87 */           } catch (Exception ex) {
/*  88 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/*  93 */         for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.size() - 1; i >= 0; i--) {
/*     */           try {
/*  95 */             if (((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue() != toCivID) {
/*  96 */               for (int j = Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getNumOfProvinces() - 1; j >= 0; j--) {
/*  97 */                 Game.getProvince(Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getProvinceID(j)).addCore_Just(toCivID);
/*  98 */                 Game.getProvince(Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getProvinceID(j)).setCivID(toCivID);
/*     */               } 
/*     */             }
/* 101 */           } catch (Exception ex) {
/* 102 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */         
/* 106 */         for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.size() - 1; i >= 0; i--) {
/*     */           try {
/* 108 */             if (((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue() != toCivID) {
/* 109 */               for (int j = Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getNumOfProvinces() - 1; j >= 0; j--) {
/* 110 */                 Game.getProvince(Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getProvinceID(j)).addCore_Just(toCivID);
/* 111 */                 Game.getProvince(Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getProvinceID(j)).setCivID(toCivID);
/*     */               } 
/*     */             }
/* 114 */           } catch (Exception ex) {
/* 115 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */         
/* 119 */         for (i = 0; i < Game.getCiv(toCivID).getNumOfProvinces(); i++) {
/* 120 */           Game.getProvince(Game.getCiv(toCivID).getProvinceID(i)).updateHaveACore();
/*     */           
/* 122 */           if ((Game.getProvince(Game.getCiv(toCivID).getProvinceID(i))).isCapital) {
/* 123 */             Game.getProvince(Game.getCiv(toCivID).getProvinceID(i)).setIsCapital((Game.getCiv(toCivID).getProvinceID(i) == Game.getCiv(toCivID).getCapitalProvinceID()));
/*     */           }
/*     */         } 
/*     */         
/* 127 */         for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.size() - 1; i >= 0; i--) {
/* 128 */           Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).removeInAllianceSpecial(allianceID);
/*     */         }
/*     */         
/* 131 */         for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.size() - 1; i >= 0; i--) {
/* 132 */           Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).removeInAllianceSpecial(allianceID);
/*     */         }
/*     */         
/* 135 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).removeInAllianceSpecial(allianceID);
/*     */         
/* 137 */         ((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID = 0;
/* 138 */         ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.clear();
/* 139 */         ((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.clear();
/*     */         
/* 141 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(toCivID);
/* 142 */         Game.gameThread.addCivUpdateResearchPerMonth(toCivID);
/* 143 */         Game.gameThread.addCivUpdateLegacyPerMonth(toCivID);
/* 144 */         Game.gameThread.addCivUpdateArmyMaintenance(toCivID);
/* 145 */         Game.gameThreadTurns.addCivUpdateMaxManpower(toCivID);
/* 146 */       } catch (Exception exr) {
/* 147 */         CFG.exceptionStack(exr);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean passReform_Diplomacy(int allianceID, int reformID) {
/* 155 */     return (GameValues.hre.HRE_REFORM_COST_DIPLOMACY[reformID] > (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).fDiplomacy);
/*     */   }
/*     */   
/*     */   public static final boolean passReform_Legacy(int allianceID, int reformID) {
/* 159 */     return (GameValues.hre.HRE_REFORM_COST_LEGACY[reformID] > (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).fLegacy);
/*     */   }
/*     */   
/*     */   public static final boolean passReform_Gold(int allianceID, int reformID) {
/* 163 */     return (GameValues.hre.HRE_REFORM_COST_GOLD[reformID] > (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).fGold);
/*     */   }
/*     */   
/*     */   public static final boolean passReform_ReformsPassed(int allianceID, int reformID) {
/* 167 */     return (((Alliance)Game.alliancesSpecial.get(allianceID)).iReformsPassed != reformID);
/*     */   }
/*     */   
/*     */   public static final boolean passReform_RequiredTech(int allianceID, int reformID) {
/* 171 */     return (GameValues.hre.HRE_REFORM_COST_REQUIRED_TECH[reformID] >= 0 && !Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).getTechResearched(GameValues.hre.HRE_REFORM_COST_REQUIRED_TECH[reformID]));
/*     */   }
/*     */   
/*     */   public static final boolean passReform(int allianceID, int reformID) {
/* 175 */     if (passReform_Diplomacy(allianceID, reformID)) {
/* 176 */       return false;
/*     */     }
/*     */     
/* 179 */     if (passReform_Gold(allianceID, reformID)) {
/* 180 */       return false;
/*     */     }
/*     */     
/* 183 */     if (passReform_Legacy(allianceID, reformID)) {
/* 184 */       return false;
/*     */     }
/*     */     
/* 187 */     if (passReform_ReformsPassed(allianceID, reformID)) {
/* 188 */       return false;
/*     */     }
/*     */     
/* 191 */     if (passReform_RequiredTech(allianceID, reformID)) {
/* 192 */       return false;
/*     */     }
/*     */     
/*     */     try {
/* 196 */       if (GameValues.hre.HRE_REFORM_COST_LEGACY[reformID] > 0.0F) {
/* 197 */         (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).fLegacy -= GameValues.hre.HRE_REFORM_COST_LEGACY[reformID];
/*     */       }
/*     */       
/* 200 */       if (GameValues.hre.HRE_REFORM_COST_DIPLOMACY[reformID] > 0.0F) {
/* 201 */         (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).fDiplomacy -= GameValues.hre.HRE_REFORM_COST_DIPLOMACY[reformID];
/*     */       }
/*     */       
/* 204 */       if (GameValues.hre.HRE_REFORM_COST_GOLD[reformID] > 0.0F) {
/* 205 */         (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).fGold -= GameValues.hre.HRE_REFORM_COST_GOLD[reformID];
/*     */       }
/* 207 */     } catch (Exception ex) {
/* 208 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 212 */       if (reformID == 0) {
/* 213 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 215 */         nCivBonus.IncomeEconomy = GameValues.hre.HRE_BONUS_R0;
/* 216 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R0_DAYS;
/*     */         
/* 218 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 220 */       else if (reformID == 1) {
/* 221 */         List<Integer> tProvinces = new ArrayList<>();
/*     */         int i;
/* 223 */         for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.size() - 1; i >= 0; i--) {
/* 224 */           if (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getCapitalProvinceID()).getCivID() == ((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()) {
/* 225 */             tProvinces.add(Integer.valueOf(Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()).getCapitalProvinceID()));
/*     */           }
/*     */         } 
/*     */         
/* 229 */         for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.size() - 1; i >= 0; i--) {
/* 230 */           if (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getCapitalProvinceID()).getCivID() == ((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()) {
/* 231 */             tProvinces.add(Integer.valueOf(Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i)).intValue()).getCapitalProvinceID()));
/*     */           }
/*     */         } 
/*     */         
/* 235 */         if (tProvinces.size() > 0) {
/* 236 */           for (i = 0; i < GameValues.hre.HRE_BONUS_R1; i++) {
/* 237 */             Game.getProvince(((Integer)tProvinces.get(Game.oR.nextInt(tProvinces.size()))).intValue()).addDevelopInfrastructure_Free();
/*     */           }
/*     */         }
/*     */       }
/* 241 */       else if (reformID == 2) {
/* 242 */         List<Integer> tCivs = getCivs(allianceID);
/*     */         
/* 244 */         for (int i = 0; i < GameValues.hre.HRE_BONUS_R2_CIVS && tCivs.size() > 0; i++) {
/* 245 */           int withID = Game.oR.nextInt(tCivs.size());
/*     */           
/* 247 */           (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).diplomacy.setRelation(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID, ((Integer)tCivs.get(withID)).intValue(), (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).diplomacy.getRelation(((Integer)tCivs.get(withID)).intValue()) + GameValues.hre.HRE_BONUS_R2_OPINION);
/* 248 */           (Game.getCiv(((Integer)tCivs.get(withID)).intValue())).diplomacy.setRelation(((Integer)tCivs.get(withID)).intValue(), ((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID, (Game.getCiv(((Integer)tCivs.get(withID)).intValue())).diplomacy.getRelation(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID) + GameValues.hre.HRE_BONUS_R2_OPINION);
/*     */           
/* 250 */           tCivs.remove(withID);
/*     */         }
/*     */       
/* 253 */       } else if (reformID == 3) {
/* 254 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 256 */         nCivBonus.MaxManpower_Percentage = GameValues.hre.HRE_BONUS_R3;
/* 257 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R3_DAYS;
/*     */         
/* 259 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 261 */       else if (reformID == 4) {
/* 262 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 264 */         nCivBonus.IncomeEconomy = GameValues.hre.HRE_BONUS_R4;
/* 265 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R4_DAYS;
/*     */         
/* 267 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 269 */       else if (reformID == 5) {
/* 270 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 272 */         nCivBonus.ProductionEfficiency = GameValues.hre.HRE_BONUS_R5;
/* 273 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R5_DAYS;
/*     */         
/* 275 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 277 */       else if (reformID == 7) {
/* 278 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 280 */         nCivBonus.ImproveRelationsModifier = GameValues.hre.HRE_BONUS_R7;
/* 281 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R7_DAYS;
/*     */         
/* 283 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 285 */       else if (reformID == 8) {
/* 286 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 288 */         nCivBonus.MonthlyIncome = GameValues.hre.HRE_BONUS_R8;
/* 289 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R8_DAYS;
/*     */         
/* 291 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 293 */       else if (reformID == 9) {
/* 294 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 296 */         nCivBonus.MonthlyLegacy = GameValues.hre.HRE_BONUS_R9;
/* 297 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R9_DAYS;
/*     */         
/* 299 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 301 */       else if (reformID == 10) {
/* 302 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 304 */         nCivBonus.GeneralAttack = (int)GameValues.hre.HRE_BONUS_R10;
/* 305 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R10_DAYS;
/*     */         
/* 307 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 309 */       else if (reformID == 11) {
/* 310 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 312 */         nCivBonus.MonthlyIncome = GameValues.hre.HRE_BONUS_R11;
/* 313 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R11_DAYS;
/*     */         
/* 315 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 317 */       else if (reformID == 12) {
/* 318 */         CivilizationBonuses nCivBonus = new CivilizationBonuses();
/*     */         
/* 320 */         nCivBonus.ProvinceMaintenance = GameValues.hre.HRE_BONUS_R12;
/* 321 */         nCivBonus.TempTurnID = Game_Calendar.TURN_ID + GameValues.hre.HRE_BONUS_R12_DAYS;
/*     */         
/* 323 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID).addCivilizationBonus_Temporary(nCivBonus);
/*     */       }
/* 325 */       else if (reformID == 13) {
/*     */         
/* 327 */         for (int i = 0; i < ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.size(); i++) {
/* 328 */           int nRelation = -(GameValues.hre.HRE_BONUS_R13_OPINION_MIN + Game.oR.nextInt(GameValues.hre.HRE_BONUS_R13_OPINION_RANDOM));
/*     */           
/* 330 */           (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).diplomacy.setRelation(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID, ((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue(), (Game.getCiv(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID)).diplomacy.getRelation(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue()) + nRelation);
/* 331 */           (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue())).diplomacy.setRelation(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue(), ((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID, (Game.getCiv(((Integer)((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i)).intValue())).diplomacy.getRelation(((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID) + nRelation);
/*     */         }
/*     */       
/* 334 */       } else if (reformID == 14) {
/* 335 */         uniteHRE(allianceID);
/*     */         
/* 337 */         Game.menuManager.setVisibleInGame_PopUp(false);
/*     */       } 
/* 339 */     } catch (Exception ex) {
/* 340 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 343 */     ((Alliance)Game.alliancesSpecial.get(allianceID)).iReformsPassed++;
/*     */     
/* 345 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static MenuElement_Hover getHoverReform(int allianceID, int reformID) {
/* 351 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 352 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */     
/* 355 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Reform" + reformID), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 356 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.hre, CFG.PADDING, 0));
/* 357 */     nElements.add(new MenuElement_HoverElement(nData));
/* 358 */     nData.clear();
/*     */ 
/*     */     
/* 361 */     if (GameValues.hre.HRE_REFORM_COST_REQUIRED_TECH[reformID] >= 0) {
/* 362 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RequiredTechnology") + ": ", ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(GameValues.hre.HRE_REFORM_COST_REQUIRED_TECH[reformID])).Name, Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*     */       
/* 364 */       nElements.add(new MenuElement_HoverElement(nData));
/* 365 */       nData.clear();
/*     */     } 
/*     */     
/* 368 */     if (GameValues.hre.HRE_REFORM_COST_GOLD[reformID] > 0.0F) {
/* 369 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", CFG.getPrecision2(GameValues.hre.HRE_REFORM_COST_GOLD[reformID], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 370 */       nElements.add(new MenuElement_HoverElement(nData));
/* 371 */       nData.clear();
/*     */     } 
/*     */     
/* 374 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiplomacyPoints") + ": ", CFG.getPrecision2(GameValues.hre.HRE_REFORM_COST_DIPLOMACY[reformID], 10), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 375 */     nElements.add(new MenuElement_HoverElement(nData));
/* 376 */     nData.clear();
/*     */     
/* 378 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LegacyPoints") + ": ", CFG.getPrecision2(GameValues.hre.HRE_REFORM_COST_LEGACY[reformID], 10), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 379 */     nElements.add(new MenuElement_HoverElement(nData));
/* 380 */     nData.clear();
/*     */ 
/*     */     
/* 383 */     if (reformID == 0) {
/* 384 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 385 */       nElements.add(new MenuElement_HoverElement(nData));
/* 386 */       nData.clear();
/*     */       
/* 388 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncomeEconomy") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R0 * 100.0F, 10) + "%", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 389 */       nElements.add(new MenuElement_HoverElement(nData));
/* 390 */       nData.clear();
/*     */       
/* 392 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R0_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 393 */       nElements.add(new MenuElement_HoverElement(nData));
/* 394 */       nData.clear();
/*     */     }
/* 396 */     else if (reformID == 1) {
/* 397 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 398 */       nElements.add(new MenuElement_HoverElement(nData));
/* 399 */       nData.clear();
/*     */       
/* 401 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructure") + ": ", Game.lang.get("Provinces") + ": " + GameValues.hre.HRE_BONUS_R1, Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 402 */       nElements.add(new MenuElement_HoverElement(nData));
/* 403 */       nData.clear();
/*     */     }
/* 405 */     else if (reformID == 2) {
/* 406 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 407 */       nElements.add(new MenuElement_HoverElement(nData));
/* 408 */       nData.clear();
/*     */       
/* 410 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": " + CFG.getPrecision2(GameValues.hre.HRE_BONUS_R2_OPINION, 10) + ": ", Game.lang.get("Civilizations") + ": " + GameValues.hre.HRE_BONUS_R2_CIVS, Images.relations, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 411 */       nElements.add(new MenuElement_HoverElement(nData));
/* 412 */       nData.clear();
/*     */     }
/* 414 */     else if (reformID == 3) {
/* 415 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 416 */       nElements.add(new MenuElement_HoverElement(nData));
/* 417 */       nData.clear();
/*     */       
/* 419 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R3 * 100.0F, 10) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 420 */       nElements.add(new MenuElement_HoverElement(nData));
/* 421 */       nData.clear();
/*     */       
/* 423 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R3_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 424 */       nElements.add(new MenuElement_HoverElement(nData));
/* 425 */       nData.clear();
/*     */     }
/* 427 */     else if (reformID == 4) {
/* 428 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 429 */       nElements.add(new MenuElement_HoverElement(nData));
/* 430 */       nData.clear();
/*     */       
/* 432 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncomeEconomy") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R4 * 100.0F, 10) + "%", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 433 */       nElements.add(new MenuElement_HoverElement(nData));
/* 434 */       nData.clear();
/*     */       
/* 436 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R4_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 437 */       nElements.add(new MenuElement_HoverElement(nData));
/* 438 */       nData.clear();
/*     */     }
/* 440 */     else if (reformID == 5) {
/* 441 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 442 */       nElements.add(new MenuElement_HoverElement(nData));
/* 443 */       nData.clear();
/*     */       
/* 445 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R5, 10) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 446 */       nElements.add(new MenuElement_HoverElement(nData));
/* 447 */       nData.clear();
/*     */       
/* 449 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R5_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 450 */       nElements.add(new MenuElement_HoverElement(nData));
/* 451 */       nData.clear();
/*     */     }
/* 453 */     else if (reformID == 7) {
/* 454 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 455 */       nElements.add(new MenuElement_HoverElement(nData));
/* 456 */       nData.clear();
/*     */       
/* 458 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ImproveRelationsModifier") + ": ", "+" + CFG.getPrecision2(GameValues.hre.HRE_BONUS_R7, 10) + "%", Images.relations, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 459 */       nElements.add(new MenuElement_HoverElement(nData));
/* 460 */       nData.clear();
/*     */       
/* 462 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R7_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 463 */       nElements.add(new MenuElement_HoverElement(nData));
/* 464 */       nData.clear();
/*     */     }
/* 466 */     else if (reformID == 8) {
/* 467 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 468 */       nElements.add(new MenuElement_HoverElement(nData));
/* 469 */       nData.clear();
/*     */       
/* 471 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R8, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 472 */       nElements.add(new MenuElement_HoverElement(nData));
/* 473 */       nData.clear();
/*     */       
/* 475 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R8_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 476 */       nElements.add(new MenuElement_HoverElement(nData));
/* 477 */       nData.clear();
/*     */     }
/* 479 */     else if (reformID == 9) {
/* 480 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 481 */       nElements.add(new MenuElement_HoverElement(nData));
/* 482 */       nData.clear();
/*     */       
/* 484 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R9, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 485 */       nElements.add(new MenuElement_HoverElement(nData));
/* 486 */       nData.clear();
/*     */       
/* 488 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R9_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 489 */       nElements.add(new MenuElement_HoverElement(nData));
/* 490 */       nData.clear();
/*     */     }
/* 492 */     else if (reformID == 10) {
/* 493 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 494 */       nElements.add(new MenuElement_HoverElement(nData));
/* 495 */       nData.clear();
/*     */       
/* 497 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GeneralsAttack") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R10, 1), Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 498 */       nElements.add(new MenuElement_HoverElement(nData));
/* 499 */       nData.clear();
/*     */       
/* 501 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R10_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 502 */       nElements.add(new MenuElement_HoverElement(nData));
/* 503 */       nData.clear();
/*     */     }
/* 505 */     else if (reformID == 11) {
/* 506 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 507 */       nElements.add(new MenuElement_HoverElement(nData));
/* 508 */       nData.clear();
/*     */       
/* 510 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R11, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 511 */       nElements.add(new MenuElement_HoverElement(nData));
/* 512 */       nData.clear();
/*     */       
/* 514 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R11_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 515 */       nElements.add(new MenuElement_HoverElement(nData));
/* 516 */       nData.clear();
/*     */     }
/* 518 */     else if (reformID == 12) {
/* 519 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 520 */       nElements.add(new MenuElement_HoverElement(nData));
/* 521 */       nData.clear();
/*     */       
/* 523 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", CFG.getPrecision2(GameValues.hre.HRE_BONUS_R12, 100) + "%", Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 524 */       nElements.add(new MenuElement_HoverElement(nData));
/* 525 */       nData.clear();
/*     */       
/* 527 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", Game.lang.get("XDays", GameValues.hre.HRE_BONUS_R12_DAYS), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 528 */       nElements.add(new MenuElement_HoverElement(nData));
/* 529 */       nData.clear();
/*     */     }
/* 531 */     else if (reformID != 13) {
/*     */ 
/*     */       
/* 534 */       if (reformID == 14) {
/* 535 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 536 */         nElements.add(new MenuElement_HoverElement(nData));
/* 537 */         nData.clear();
/*     */         
/* 539 */         nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("Reform14.d"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 540 */         nElements.add(new MenuElement_HoverElement(nData));
/* 541 */         nData.clear();
/*     */       } 
/*     */     } 
/* 544 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static List<Integer> getCivs(int allianceID) {
/* 548 */     List<Integer> out = new ArrayList<>();
/*     */     int i;
/* 550 */     for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.size() - 1; i >= 0; i--) {
/* 551 */       out.add(((Alliance)Game.alliancesSpecial.get(allianceID)).firstTier.get(i));
/*     */     }
/*     */     
/* 554 */     for (i = ((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.size() - 1; i >= 0; i--) {
/* 555 */       out.add(((Alliance)Game.alliancesSpecial.get(allianceID)).secondTier.get(i));
/*     */     }
/*     */     
/* 558 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadReformsImages() {
/* 564 */     for (int i = 0; i < numOfReforms; i++)
/* 565 */       reformsIMG.add(new Image(ImageManager.loadTexture_RGB888("ui/" + CFG.getRescouresPath() + "hre/" + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge)); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\allianceHRE\HREManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */