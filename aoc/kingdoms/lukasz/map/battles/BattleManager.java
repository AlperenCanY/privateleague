/*     */ package aoc.kingdoms.lukasz.map.battles;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_BattleStart;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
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
/*     */ public class BattleManager
/*     */ {
/*     */   public static final int BUTTON_PADDING = 1;
/*     */   public static int[] FILL_ORDER;
/*     */   public List<Battle> lBattle;
/*     */   public int iBattleSize;
/*     */   
/*     */   public BattleManager() {
/*  40 */     this.lBattle = Collections.synchronizedList(new ArrayList<>());
/*  41 */     this.iBattleSize = 0; FILL_ORDER = new int[GameValues.battle.BATTLE_MAX_BATTLE_WIDTH];
/*     */     int i, j;
/*     */     for (i = 0, j = 0; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i += 2)
/*     */       FILL_ORDER[i] = GameValues.battle.BATTLE_MAX_BATTLE_WIDTH / 2 + j++; 
/*     */     for (i = 1, j = 1; i < GameValues.battle.BATTLE_MAX_BATTLE_WIDTH; i += 2)
/*     */       FILL_ORDER[i] = GameValues.battle.BATTLE_MAX_BATTLE_WIDTH / 2 - j++;  } public final void addBattle(Battle nBattle) { try {
/*  47 */       this.lBattle.add(nBattle);
/*  48 */       this.iBattleSize = this.lBattle.size();
/*     */       
/*  50 */       if (SteamMultiManager.isHost()) {
/*  51 */         int rand = Game.oR.nextInt(Math.max(1, Game.aiValuesArmies.BATTLE_START_MIN_REGIMENTS_RANDOM));
/*  52 */         int numOfUnits = Math.min((Game.battleManager.getBattle(this.iBattleSize - 1)).defendingArmy.numOfUnits, (Game.battleManager.getBattle(this.iBattleSize - 1)).attackingArmy.numOfUnits);
/*     */         
/*  54 */         if (numOfUnits <= ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * (rand + Game.aiValuesArmies.BATTLE_START_MIN_REGIMENTS)) {
/*  55 */           AI_BattleStart.battleStarted_1(this.iBattleSize - 1, nBattle.provinceID);
/*     */         }
/*  57 */         else if (numOfUnits <= ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * (rand + Game.aiValuesArmies.BATTLE_START_MIN_REGIMENTS_2)) {
/*  58 */           AI_BattleStart.battleStarted_2(this.iBattleSize - 1, nBattle.provinceID);
/*     */         
/*     */         }
/*  61 */         else if (Game.oR.nextInt(100) < Game.aiValuesArmies.BATTLE_START_MOVE_ARMIES_RANDOM_CHANCE) {
/*  62 */           AI_BattleStart.battleStarted(this.iBattleSize - 1, nBattle.provinceID, 2 + Game.oR.nextInt(5));
/*     */         }
/*  64 */         else if (numOfUnits <= ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * (rand + Game.aiValuesArmies.BATTLE_START_MIN_REGIMENTS_3)) {
/*  65 */           AI_BattleStart.battleStarted(this.iBattleSize - 1, nBattle.provinceID, 3);
/*     */         }
/*  67 */         else if (numOfUnits <= ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * (rand + Game.aiValuesArmies.BATTLE_START_MIN_REGIMENTS_4)) {
/*  68 */           AI_BattleStart.battleStarted(this.iBattleSize - 1, nBattle.provinceID, 4);
/*     */         }
/*  70 */         else if (numOfUnits <= ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * (rand + Game.aiValuesArmies.BATTLE_START_MIN_REGIMENTS_5)) {
/*  71 */           AI_BattleStart.battleStarted(this.iBattleSize - 1, nBattle.provinceID, 5);
/*     */         } else {
/*     */           
/*  74 */           AI_BattleStart.battleStarted(this.iBattleSize - 1, nBattle.provinceID, 6);
/*     */         }
/*     */       
/*     */       } 
/*  78 */     } catch (Exception ex) {
/*  79 */       CFG.exceptionStack(ex);
/*     */     }  }
/*     */ 
/*     */   
/*     */   public final void removeBattle(int id) {
/*     */     try {
/*  85 */       ((Battle)this.lBattle.get(id)).defendingArmy.updateAllArmiesNotInBattle(((Battle)this.lBattle.get(id)).provinceID);
/*  86 */     } catch (Exception ex) {
/*  87 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/*  91 */       ((Battle)this.lBattle.get(id)).attackingArmy.updateAllArmiesNotInBattle(((Battle)this.lBattle.get(id)).provinceID);
/*  92 */     } catch (Exception ex) {
/*  93 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/*  97 */       ((Battle)this.lBattle.get(id)).defendingArmy.removeCivsInBattle(((Battle)this.lBattle.get(id)).key);
/*  98 */     } catch (Exception ex) {
/*  99 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 103 */       ((Battle)this.lBattle.get(id)).attackingArmy.removeCivsInBattle(((Battle)this.lBattle.get(id)).key);
/* 104 */     } catch (Exception ex) {
/* 105 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 109 */       this.lBattle.remove(id);
/* 110 */       this.iBattleSize = this.lBattle.size();
/* 111 */     } catch (Exception ex) {
/* 112 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void joinBattle(int iProvinceID, ArmyDivision nArmyDivision, int iAgainstCivID) {
/*     */     try {
/* 118 */       for (int i = 0; i < this.iBattleSize; i++) {
/* 119 */         if (((Battle)this.lBattle.get(i)).provinceID == iProvinceID) {
/* 120 */           if (((Battle)this.lBattle.get(i)).defendingArmy.isInBattleCiv(iAgainstCivID)) {
/* 121 */             ((Battle)this.lBattle.get(i)).attackingArmy.joinBattle(nArmyDivision, ((Battle)this.lBattle.get(i)).iMaxBattleWidth, ((Battle)this.lBattle.get(i)).key);
/*     */           }
/* 123 */           else if (((Battle)this.lBattle.get(i)).attackingArmy.isInBattleCiv(iAgainstCivID)) {
/* 124 */             ((Battle)this.lBattle.get(i)).defendingArmy.joinBattle(nArmyDivision, ((Battle)this.lBattle.get(i)).iMaxBattleWidth, ((Battle)this.lBattle.get(i)).key);
/*     */           }
/* 126 */           else if (((Battle)this.lBattle.get(i)).defendingArmy.isInBattleCiv(nArmyDivision.civID)) {
/* 127 */             ((Battle)this.lBattle.get(i)).defendingArmy.joinBattle(nArmyDivision, ((Battle)this.lBattle.get(i)).iMaxBattleWidth, ((Battle)this.lBattle.get(i)).key);
/*     */           }
/* 129 */           else if (((Battle)this.lBattle.get(i)).attackingArmy.isInBattleCiv(nArmyDivision.civID)) {
/* 130 */             ((Battle)this.lBattle.get(i)).attackingArmy.joinBattle(nArmyDivision, ((Battle)this.lBattle.get(i)).iMaxBattleWidth, ((Battle)this.lBattle.get(i)).key);
/*     */           } 
/*     */         }
/*     */       } 
/* 134 */     } catch (Exception ex) {
/* 135 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBattleID(String key) {
/* 142 */     for (int i = 0; i < this.iBattleSize; i++) {
/* 143 */       if (((Battle)this.lBattle.get(i)).key.equals(key)) {
/* 144 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 148 */     return -1;
/*     */   }
/*     */   
/*     */   public int getBattleID(int nProvinceID, String key) {
/* 152 */     for (int i = 0; i < this.iBattleSize; i++) {
/* 153 */       if (((Battle)this.lBattle.get(i)).provinceID == nProvinceID && ((Battle)this.lBattle.get(i)).key.equals(key)) {
/* 154 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 158 */     return -1;
/*     */   }
/*     */   public int getBattleID(int nProvinceID, int civID_Attacker, int civID_Defender) {
/*     */     int i;
/* 162 */     for (i = 0; i < this.iBattleSize; i++) {
/* 163 */       if (((Battle)this.lBattle.get(i)).provinceID == nProvinceID && 
/* 164 */         ((Battle)this.lBattle.get(i)).attackingArmy.lCivs.contains(Integer.valueOf(civID_Attacker)) && ((Battle)this.lBattle.get(i)).defendingArmy.lCivs.contains(Integer.valueOf(civID_Defender))) {
/* 165 */         return i;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 170 */     for (i = 0; i < this.iBattleSize; i++) {
/* 171 */       if (((Battle)this.lBattle.get(i)).provinceID == nProvinceID) {
/* 172 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 176 */     return -1;
/*     */   }
/*     */   
/*     */   public Battle getBattle(int i) {
/* 180 */     return this.lBattle.get(i);
/*     */   }
/*     */   
/*     */   public Battle getBattle(String key) {
/* 184 */     for (int i = 0; i < this.iBattleSize; i++) {
/* 185 */       if (((Battle)this.lBattle.get(i)).key.equals(key)) {
/* 186 */         return this.lBattle.get(i);
/*     */       }
/*     */     } 
/*     */     
/* 190 */     return null;
/*     */   }
/*     */   
/*     */   public int getBattleSize() {
/* 194 */     return this.iBattleSize;
/*     */   }
/*     */   
/* 197 */   public static int BATTLE_IMG_ID = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB) {
/* 202 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE) {
/* 203 */       drawBattles(oSB, ProvinceDrawArmy.DRAW_ARMY_ALPHA);
/*     */     
/*     */     }
/* 206 */     else if (Game.mapTouchManager.selectMode) {
/* 207 */       drawBattles(oSB, 1.0F);
/*     */     }
/* 209 */     else if (ProvinceDrawArmy.drawHideAnimation && Game.mapScale.getCurrentScale() >= ProvinceDrawArmy.DRAW_ARMY_MIN_SCALE_ANIMATION) {
/* 210 */       drawBattles(oSB, ProvinceDrawArmy.DRAW_ARMY_ALPHA);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final void drawBattles(SpriteBatch oSB, float fAlpha) {
/* 216 */     updateBattleIcon();
/*     */     
/*     */     try {
/* 219 */       for (int i = 0; i < this.iBattleSize; i++) {
/* 220 */         (Game.getProvince((getBattle(i)).provinceID)).iBattlesInProvince = 0;
/*     */       }
/* 222 */     } catch (Exception ex) {
/* 223 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*     */     try {
/* 227 */       if (Game.FOG_OF_WAR) {
/* 228 */         for (int i = 0; i < this.iBattleSize; i++) {
/* 229 */           if (Game.getProvince((getBattle(i)).provinceID).getFogDrawArmy()) {
/* 230 */             getBattle(i).drawBattle_Just(oSB, fAlpha);
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 235 */         for (int i = 0; i < this.iBattleSize; i++) {
/* 236 */           getBattle(i).drawBattle_Just(oSB, fAlpha);
/*     */         }
/*     */       } 
/* 239 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 244 */   private static long ANIMATION_TIME = 0L;
/*     */   private static final long ANIMATION_TIMER = 110L;
/* 246 */   private static int imgStepID = 0;
/*     */   private static boolean reversedAnimation = false;
/*     */   
/*     */   private final void updateBattleIcon() {
/* 250 */     if (CFG.currentTimeMillis - 110L > ANIMATION_TIME) {
/* 251 */       ANIMATION_TIME = CFG.currentTimeMillis;
/*     */       
/* 253 */       if (reversedAnimation) {
/* 254 */         imgStepID--;
/*     */         
/* 256 */         if (imgStepID <= 0) {
/* 257 */           imgStepID = 0;
/* 258 */           reversedAnimation = false;
/*     */         } 
/*     */       } else {
/*     */         
/* 262 */         imgStepID++;
/*     */         
/* 264 */         if (imgStepID >= 7) {
/* 265 */           imgStepID = 7;
/* 266 */           reversedAnimation = true;
/*     */         } 
/*     */       } 
/*     */       
/* 270 */       switch (imgStepID % 8) {
/*     */         case 0:
/* 272 */           BATTLE_IMG_ID = Images.battleIcon5;
/*     */           return;
/*     */         case 1:
/* 275 */           BATTLE_IMG_ID = Images.battleIcon4;
/*     */           return;
/*     */         case 2:
/* 278 */           BATTLE_IMG_ID = Images.battleIcon3;
/*     */           return;
/*     */         case 3:
/* 281 */           BATTLE_IMG_ID = Images.battleIcon2;
/*     */           return;
/*     */         case 4:
/* 284 */           BATTLE_IMG_ID = Images.battleIcon1;
/*     */           return;
/*     */       } 
/* 287 */       BATTLE_IMG_ID = Images.battleIcon0;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getBattleWidth(int iCivID) {
/* 296 */     return Math.min(GameValues.battle.BATTLE_MAX_BATTLE_WIDTH, GameValues.battle.BATTLE_MIN_BATTLE_WIDTH + (Game.getCiv(iCivID)).civBonuses.BattleWidth);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void getJakowskiLine() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBattleInProvince(int iProvinceID) {
/*     */     try {
/* 307 */       for (int i = this.iBattleSize - 1; i >= 0; i--) {
/* 308 */         if ((getBattle(i)).provinceID == iProvinceID) {
/* 309 */           return true;
/*     */         }
/*     */       } 
/* 312 */     } catch (Exception ex) {
/* 313 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 316 */     return false;
/*     */   }
/*     */   
/*     */   public boolean isArmyInBattle(int iProvinceID, String key) {
/*     */     try {
/* 321 */       for (int i = this.iBattleSize - 1; i >= 0; i--) {
/* 322 */         if ((getBattle(i)).provinceID == iProvinceID && getBattle(i).isInBattle(key)) {
/* 323 */           return true;
/*     */         }
/*     */       } 
/* 326 */     } catch (Exception ex) {
/* 327 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 330 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getArmyBattleKey(int iProvinceID, String armyKey) {
/*     */     try {
/* 337 */       for (int i = this.iBattleSize - 1; i >= 0; i--) {
/* 338 */         if ((getBattle(i)).provinceID == iProvinceID && getBattle(i).isInBattle(armyKey)) {
/* 339 */           return (getBattle(i)).key;
/*     */         }
/*     */       } 
/* 342 */     } catch (Exception ex) {
/* 343 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 346 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopAllBattles_PeaceTreaty(String warKey) {
/*     */     try {
/* 353 */       for (int i = this.iBattleSize - 1; i >= 0; i--) {
/*     */         try {
/* 355 */           if (WarManager.getWarKey(((Integer)((Battle)this.lBattle.get(i)).attackingArmy.lCivs.get(0)).intValue(), ((Integer)((Battle)this.lBattle.get(i)).defendingArmy.lCivs.get(0)).intValue()).equals(warKey)) {
/* 356 */             ((Battle)this.lBattle.get(i)).updateBattle_Summary(false);
/*     */             
/* 358 */             this.lBattle.remove(i);
/* 359 */             this.iBattleSize = this.lBattle.size();
/*     */           } 
/* 361 */         } catch (Exception exception) {}
/*     */       }
/*     */     
/*     */     }
/* 365 */     catch (Exception ex) {
/* 366 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void clearData() {
/* 373 */     this.lBattle.clear();
/* 374 */     this.iBattleSize = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\battles\BattleManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */