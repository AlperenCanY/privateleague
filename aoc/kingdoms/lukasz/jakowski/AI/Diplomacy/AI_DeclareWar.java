/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AI_DeclareWar
/*     */ {
/*     */   public static final void declareWar() {
/*     */     try {
/*  16 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_DECLARE_WAR;
/*     */       
/*  18 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_DECLARE_WAR) {
/*  19 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/*  20 */           declareWar(i);
/*     */         }
/*     */       } 
/*  23 */     } catch (Exception ex) {
/*  24 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void declareWar(int civID) {
/*  29 */     if ((Game.getCiv(civID)).fGold < Game.aiValuesDiplomacy.AI_DECLARE_WAR_ONLY_IF_GOLD_OVER) {
/*  30 */       (Game.getCiv(civID)).aiCivDiplomacy.clearPrepareForWar();
/*     */       
/*     */       return;
/*     */     } 
/*  34 */     if ((Game.getCiv(civID)).diplomacy.isAtWar() && !Game.aiValuesDiplomacy.AI_CAN_DECLARE_WAR_IF_AT_WAR) {
/*     */       return;
/*     */     }
/*     */     
/*  38 */     if (!(Game.getCiv(civID)).aiCivDiplomacy.w.isEmpty()) {
/*  39 */       for (int i = (Game.getCiv(civID)).aiCivDiplomacy.w.size() - 1; i >= 0; i--) {
/*  40 */         if (Game.getCiv(((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).c).getNumOfProvinces() <= 0 || AI_PrepareForWar.isCivAlly(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).c)) {
/*  41 */           (Game.getCiv(civID)).aiCivDiplomacy.w.remove(i);
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  46 */     if ((Game.getCiv(civID)).civStability_LostFrom100 > Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_ONLY_IF_CIV_STABILITY_IS_BELOW_100) {
/*     */       return;
/*     */     }
/*     */     
/*  50 */     if (Game.getCiv(civID).getAggressiveExpansion() > Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_ONLY_IF_AE_IS_BELOW) {
/*     */       return;
/*     */     }
/*     */     
/*  54 */     if ((Game.getCiv(civID)).fManpower / (Game.getCiv(civID)).fManpowerMax < Game.aiValuesDiplomacy.AI_DECLARE_WAR_ONLY_IF_MANPOWER_PERC_OVER) {
/*     */       return;
/*     */     }
/*     */     
/*  58 */     if (!(Game.getCiv(civID)).aiCivDiplomacy.w.isEmpty()) {
/*  59 */       for (int i = 0; i < Math.min(Game.aiValuesDiplomacy.AI_DECLARE_WARS_LIMIT_PER_UPDATE, (Game.getCiv(civID)).aiCivDiplomacy.w.size()) && 
/*  60 */         !(Game.getCiv(civID)).aiCivDiplomacy.w.isEmpty(); i++) {
/*     */ 
/*     */ 
/*     */         
/*  64 */         if (Game.getCiv(((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).c).getNumOfProvinces() == 0) {
/*  65 */           (Game.getCiv(civID)).aiCivDiplomacy.w.remove(i);
/*     */           
/*  67 */           AI_PrepareForWar.prepareForWar(civID, Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_RANDOM_MAX / 2);
/*     */         
/*     */         }
/*  70 */         else if (Game_Calendar.TURN_ID >= ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).t) {
/*  71 */           if ((Game.getCiv(civID)).diplomacy.getRelation(((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).c) <= GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/*  72 */             if (!declareWar(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).c)) {
/*  73 */               (Game.getCiv(civID)).aiCivDiplomacy.w.remove(i--);
/*     */ 
/*     */               
/*  76 */               AI_PrepareForWar.prepareForWar(civID, Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_RANDOM_MAX / 2);
/*     */             } else {
/*     */               
/*  79 */               (Game.getCiv(civID)).aiCivDiplomacy.w.remove(i--);
/*     */             } 
/*     */           } else {
/*     */             
/*  83 */             (Game.getCiv(civID)).diplomacy.addDamageRelations(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).c);
/*     */             
/*  85 */             if (Game.oR.nextInt(100) < Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_SEND_INSULT_CHANCE) {
/*  86 */               DiplomacyManager.sendInsult(civID, ((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).c);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final boolean checkRegiments_ForWar(int civID, int onCivID) {
/*  98 */     List<Integer> alliesCiv = DiplomacyManager.declareWar_AlliesAttacker(civID, onCivID);
/*  99 */     List<Integer> alliesDefenders = DiplomacyManager.declareWar_AlliesDefender(onCivID, civID);
/*     */     
/* 101 */     int regimentsA = 0;
/* 102 */     int regimentsB = 0;
/*     */     
/*     */     try {
/* 105 */       for (int i = alliesCiv.size() - 1; i >= 0; i--) {
/* 106 */         regimentsA += Game.getCiv(((Integer)alliesCiv.get(i)).intValue()).getArmyRegimentSize();
/*     */       }
/* 108 */     } catch (Exception ex) {
/* 109 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 113 */       for (int i = alliesDefenders.size() - 1; i >= 0; i--) {
/* 114 */         regimentsB += Game.getCiv(((Integer)alliesDefenders.get(i)).intValue()).getArmyRegimentSize();
/*     */       }
/* 116 */     } catch (Exception ex) {
/* 117 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 120 */     regimentsA = (int)(regimentsA * Game.aiValuesDiplomacy.AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER);
/* 121 */     regimentsB = (int)(regimentsB * Game.aiValuesDiplomacy.AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER_DEFENDERS);
/*     */     
/* 123 */     regimentsA += Game.getCiv(civID).getArmyRegimentSize();
/* 124 */     regimentsB += (int)(Math.max((Game.getCiv(onCivID)).iRegimentsLimit * Game.aiValuesDiplomacy.AI_DECLARE_WAR_DEFENDER_REGIMENTS_LIMIT_MODIFIER, Game.getCiv(onCivID).getArmyRegimentSize()) * Game.aiValuesDiplomacy.AI_DECLARE_WAR_DEFENDER_REGIMENTS_MODIFIER);
/*     */     
/* 126 */     alliesCiv.clear();
/* 127 */     alliesDefenders.clear();
/*     */     
/* 129 */     return (regimentsA >= regimentsB);
/*     */   }
/*     */   
/*     */   public static final boolean declareWar(int civID, int onCivID) {
/* 133 */     List<Integer> alliesCiv = DiplomacyManager.declareWar_AlliesAttacker(civID, onCivID);
/* 134 */     List<Integer> alliesDefenders = DiplomacyManager.declareWar_AlliesDefender(onCivID, civID);
/*     */     
/* 136 */     int regimentsA = 0;
/* 137 */     int regimentsB = 0;
/*     */     
/*     */     try {
/* 140 */       for (int i = alliesCiv.size() - 1; i >= 0; i--) {
/* 141 */         if (((Integer)alliesCiv.get(i)).intValue() != civID && ((Integer)alliesCiv.get(i)).intValue() != onCivID) {
/* 142 */           regimentsA += Game.getCiv(((Integer)alliesCiv.get(i)).intValue()).getArmyRegimentSize();
/*     */         }
/*     */       } 
/* 145 */     } catch (Exception ex) {
/* 146 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 150 */       for (int i = alliesDefenders.size() - 1; i >= 0; i--) {
/* 151 */         if (((Integer)alliesDefenders.get(i)).intValue() != civID && ((Integer)alliesDefenders.get(i)).intValue() != onCivID) {
/* 152 */           regimentsB += Game.getCiv(((Integer)alliesDefenders.get(i)).intValue()).getArmyRegimentSize();
/*     */         }
/*     */       } 
/* 155 */     } catch (Exception ex) {
/* 156 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 159 */     regimentsA = (int)(regimentsA * Game.aiValuesDiplomacy.AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER);
/* 160 */     regimentsB = (int)(regimentsB * Game.aiValuesDiplomacy.AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER_DEFENDERS);
/*     */     
/* 162 */     regimentsA += Game.getCiv(civID).getArmyRegimentSize();
/* 163 */     regimentsB += (int)(Game.getCiv(onCivID).getArmyRegimentSize() * Game.aiValuesDiplomacy.AI_DECLARE_WAR_DEFENDER_REGIMENTS_MODIFIER);
/*     */     
/* 165 */     if (regimentsA >= regimentsB) {
/* 166 */       return DiplomacyManager.declareWar(civID, onCivID, false, alliesCiv);
/*     */     }
/*     */     
/* 169 */     alliesCiv.clear();
/* 170 */     alliesDefenders.clear();
/*     */     
/* 172 */     return false;
/*     */   }
/*     */   
/*     */   public static final boolean declareWar_CheckRegiments(int civID, int onCivID) {
/*     */     try {
/* 177 */       List<Integer> alliesCiv = DiplomacyManager.declareWar_AlliesAttacker(civID, onCivID);
/* 178 */       List<Integer> alliesDefenders = DiplomacyManager.declareWar_AlliesDefender(onCivID, civID);
/*     */       
/* 180 */       int regimentsA = 0;
/* 181 */       int regimentsB = 0;
/*     */       
/*     */       try {
/* 184 */         for (int i = alliesCiv.size() - 1; i >= 0; i--) {
/* 185 */           regimentsA += Game.getCiv(((Integer)alliesCiv.get(i)).intValue()).getArmyRegimentSize();
/*     */         }
/* 187 */       } catch (Exception ex) {
/* 188 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/*     */       try {
/* 192 */         for (int i = alliesDefenders.size() - 1; i >= 0; i--) {
/* 193 */           regimentsB += Game.getCiv(((Integer)alliesDefenders.get(i)).intValue()).getArmyRegimentSize();
/*     */         }
/* 195 */       } catch (Exception ex) {
/* 196 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 199 */       regimentsA = (int)(regimentsA * Game.aiValuesDiplomacy.AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER);
/* 200 */       regimentsB = (int)(regimentsB * Game.aiValuesDiplomacy.AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER_DEFENDERS);
/*     */       
/* 202 */       regimentsA += Game.getCiv(civID).getArmyRegimentSize();
/* 203 */       regimentsB += (int)(Game.getCiv(onCivID).getArmyRegimentSize() * Game.aiValuesDiplomacy.AI_DECLARE_WAR_DEFENDER_REGIMENTS_MODIFIER);
/*     */       
/* 205 */       if (regimentsA >= regimentsB) {
/* 206 */         return DiplomacyManager.declareWar(civID, onCivID, false, alliesCiv);
/*     */       }
/*     */       
/* 209 */       alliesCiv.clear();
/* 210 */       alliesDefenders.clear();
/* 211 */     } catch (Exception ex) {
/* 212 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 215 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final int declareWar_CheckRegiments_Attacker(int civID, int onCivID) {
/*     */     try {
/* 222 */       List<Integer> alliesCiv = DiplomacyManager.declareWar_AlliesAttacker(civID, onCivID);
/*     */       
/* 224 */       int regimentsA = 0;
/*     */       
/*     */       try {
/* 227 */         for (int i = alliesCiv.size() - 1; i >= 0; i--) {
/* 228 */           regimentsA += Game.getCiv(((Integer)alliesCiv.get(i)).intValue()).getArmyRegimentSize();
/*     */         }
/* 230 */       } catch (Exception ex) {
/* 231 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 234 */       regimentsA = (int)(regimentsA * Game.aiValuesDiplomacy.AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER);
/*     */       
/* 236 */       regimentsA += Game.getCiv(civID).getArmyRegimentSize();
/*     */       
/* 238 */       return regimentsA;
/* 239 */     } catch (Exception ex) {
/* 240 */       CFG.exceptionStack(ex);
/*     */ 
/*     */       
/* 243 */       return 0;
/*     */     } 
/*     */   }
/*     */   public static final int declareWar_CheckRegiments_Defender(int civID, int onCivID) {
/*     */     try {
/* 248 */       List<Integer> alliesDefenders = DiplomacyManager.declareWar_AlliesDefender(onCivID, civID);
/*     */       
/* 250 */       int regimentsB = 0;
/*     */       
/*     */       try {
/* 253 */         for (int i = alliesDefenders.size() - 1; i >= 0; i--) {
/* 254 */           regimentsB += Game.getCiv(((Integer)alliesDefenders.get(i)).intValue()).getArmyRegimentSize();
/*     */         }
/* 256 */       } catch (Exception ex) {
/* 257 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 260 */       regimentsB = (int)(regimentsB * Game.aiValuesDiplomacy.AI_DECLARE_WAR_ALLIES_REGIMENTS_MODIFIER_DEFENDERS);
/* 261 */       regimentsB += (int)(Game.getCiv(onCivID).getArmyRegimentSize() * Game.aiValuesDiplomacy.AI_DECLARE_WAR_DEFENDER_REGIMENTS_MODIFIER);
/*     */       
/* 263 */       return regimentsB;
/* 264 */     } catch (Exception ex) {
/* 265 */       CFG.exceptionStack(ex);
/*     */ 
/*     */       
/* 268 */       return 0;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Diplomacy\AI_DeclareWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */