/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_SiegeStart;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SiegeManager
/*     */ {
/*  25 */   public static List<Integer> lProvinces = Collections.synchronizedList(new ArrayList<>());
/*  26 */   public static int iProvincesSize = 0;
/*     */   
/*     */   public static void buildProvinceUnderSiege_Load() {
/*  29 */     lProvinces.clear();
/*  30 */     iProvincesSize = 0;
/*     */     
/*  32 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  33 */       if (!Game.getProvince(i).getSeaProvince() && 
/*  34 */         Game.getProvinceData4(i).isUnderSiege()) {
/*  35 */         lProvinces.add(Integer.valueOf(i));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  40 */     iProvincesSize = lProvinces.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void addProvinceSiege(int nProvinceID) {
/*  46 */     for (int i = 0; i < iProvincesSize; i++) {
/*  47 */       if (((Integer)lProvinces.get(i)).intValue() == nProvinceID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/*  52 */     lProvinces.add(Integer.valueOf(nProvinceID));
/*  53 */     iProvincesSize = lProvinces.size();
/*     */   }
/*     */   
/*     */   public static final void removeProvinceSiege(int nProvinceID) {
/*  57 */     for (int i = 0; i < iProvincesSize; i++) {
/*  58 */       if (((Integer)lProvinces.get(i)).intValue() == nProvinceID) {
/*  59 */         lProvinces.remove(i);
/*  60 */         iProvincesSize = lProvinces.size();
/*     */         
/*  62 */         Game.getProvinceData4(nProvinceID).setIsUnderSiege_Just(false);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final boolean isProvinceUnderSiege(int nProvinceID) {
/*  69 */     for (int i = 0; i < iProvincesSize; i++) {
/*  70 */       if (((Integer)lProvinces.get(i)).intValue() == nProvinceID) {
/*  71 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  75 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void checkForSiege(int nProvinceID) {
/*     */     try {
/*  82 */       if (Game.getProvince(nProvinceID).getSeaProvince()) {
/*     */         return;
/*     */       }
/*     */       
/*  86 */       int numOfRegiments = 0;
/*     */       
/*  88 */       if (Game.getProvince(nProvinceID).isOccupied()) {
/*  89 */         if (!Game.getProvinceData4(nProvinceID).isUnderSiege()) {
/*  90 */           for (int j = 0; j < Game.getProvince(nProvinceID).getArmySize(); j++) {
/*  91 */             if (!(Game.getProvince(nProvinceID).getArmy(j)).inBattle && !(Game.getProvince(nProvinceID).getArmy(j)).inRetreat && !(Game.getProvince(nProvinceID).getArmy(j)).inMovement && 
/*  92 */               (Game.getProvince(nProvinceID).getArmy(j)).fMorale >= GameValues.siege.SIEGE_MIN_MORALE)
/*     */             {
/*  94 */               if (DiplomacyManager.isAtWar(Game.getProvinceData(nProvinceID).getOccupiedByCivID(), (Game.getProvince(nProvinceID).getArmy(j)).civID)) {
/*  95 */                 numOfRegiments += (Game.getProvince(nProvinceID).getArmy(j)).iArmyRegimentSize;
/*     */                 
/*  97 */                 if (numOfRegiments >= GameValues.siege.SIEGE_REGIMENTS_MIN) {
/*  98 */                   Game.getProvinceData4(nProvinceID).setIsUnderSiege(nProvinceID, true);
/*  99 */                   Game.getProvinceData4(nProvinceID).setSiegeProgress(0.0F);
/*     */                   
/* 101 */                   addProvinceSiege(nProvinceID);
/*     */                   
/* 103 */                   AI_SiegeStart.siegeStarted_Attacker(nProvinceID);
/* 104 */                   AI_SiegeStart.siegeStarted_Defend(nProvinceID);
/*     */ 
/*     */                   
/*     */                   return;
/*     */                 } 
/* 109 */               } else if (Game.getProvince(nProvinceID).getCivID() == (Game.getProvince(nProvinceID).getArmy(j)).civID) {
/* 110 */                 Game.getProvince(nProvinceID).retakeOccupiedProvince_Peace();
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } else {
/*     */           
/* 116 */           addProvinceSiege(nProvinceID);
/*     */         }
/*     */       
/*     */       }
/* 120 */       else if (!Game.getProvinceData4(nProvinceID).isUnderSiege()) {
/* 121 */         for (int j = 0; j < Game.getProvince(nProvinceID).getArmySize(); j++) {
/* 122 */           if (!(Game.getProvince(nProvinceID).getArmy(j)).inBattle && !(Game.getProvince(nProvinceID).getArmy(j)).inMovement && !(Game.getProvince(nProvinceID).getArmy(j)).inRetreat && 
/* 123 */             (Game.getProvince(nProvinceID).getArmy(j)).fMorale >= GameValues.siege.SIEGE_MIN_MORALE && 
/* 124 */             DiplomacyManager.isAtWar(Game.getProvince(nProvinceID).getCivID(), (Game.getProvince(nProvinceID).getArmy(j)).civID)) {
/*     */             
/* 126 */             numOfRegiments += (Game.getProvince(nProvinceID).getArmy(j)).iArmyRegimentSize;
/*     */             
/* 128 */             if (numOfRegiments >= GameValues.siege.SIEGE_REGIMENTS_MIN) {
/* 129 */               Game.getProvinceData4(nProvinceID).setIsUnderSiege(nProvinceID, true);
/* 130 */               Game.getProvinceData4(nProvinceID).setSiegeProgress(0.0F);
/*     */               
/* 132 */               addProvinceSiege(nProvinceID);
/*     */               
/* 134 */               AI_SiegeStart.siegeStarted_Attacker(nProvinceID);
/* 135 */               AI_SiegeStart.siegeStarted_Defend(nProvinceID);
/*     */               
/* 137 */               if (Game.getProvince(nProvinceID).getCivID() == Game.player.iCivID) {
/* 138 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.SIEGE, Game.getProvince(nProvinceID).getProvinceName() + ": " + Game.lang.get("UnderSiege"), Images.siege, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, nProvinceID)
/*     */                     {
/*     */                       public void onAction() {
/* 141 */                         Game.mapCoords.centerToProvinceID(this.id);
/*     */                       }
/*     */                     });
/*     */               }
/*     */ 
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } else {
/* 152 */         addProvinceSiege(nProvinceID);
/*     */       }
/*     */     
/* 155 */     } catch (Exception ex) {
/* 156 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getSiegeDaysLeft(int iProvinceID) {
/* 163 */     return (int)(Math.ceil((Game.getProvince(iProvinceID).getFortDefense() - Game.getProvinceData4(iProvinceID).getSiegeProgress())) / getDailySiegeProgress(iProvinceID));
/*     */   }
/*     */   
/*     */   public static final float getDailySiegeProgress(int iProvinceID) {
/* 167 */     float fSiegeProgress = 0.0F;
/*     */     
/* 169 */     if (Game.getProvince(iProvinceID).isOccupied()) {
/* 170 */       for (int j = 0; j < Game.getProvince(iProvinceID).getArmySize(); j++) {
/* 171 */         if (!(Game.getProvince(iProvinceID).getArmy(j)).inBattle && !(Game.getProvince(iProvinceID).getArmy(j)).inMovement && DiplomacyManager.isAtWar(Game.getProvinceData(iProvinceID).getOccupiedByCivID(), (Game.getProvince(iProvinceID).getArmy(j)).civID)) {
/* 172 */           fSiegeProgress += Game.getProvince(iProvinceID).getArmy(j).getSiegeProgressPerDay() * Math.min((Game.getProvince(iProvinceID).getArmy(j)).fMorale, 1.0F);
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 177 */       for (int j = 0; j < Game.getProvince(iProvinceID).getArmySize(); j++) {
/* 178 */         if (!(Game.getProvince(iProvinceID).getArmy(j)).inBattle && !(Game.getProvince(iProvinceID).getArmy(j)).inMovement && DiplomacyManager.isAtWar(Game.getProvince(iProvinceID).getCivID(), (Game.getProvince(iProvinceID).getArmy(j)).civID)) {
/* 179 */           fSiegeProgress += Game.getProvince(iProvinceID).getArmy(j).getSiegeProgressPerDay() * Math.min((Game.getProvince(iProvinceID).getArmy(j)).fMorale, 1.0F);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 184 */     return Math.min(GameValues.siege.SIEGE_MAX_PROGRESS, fSiegeProgress);
/*     */   }
/*     */   
/*     */   public static boolean isStillUnderSiege(int nProvinceID) {
/*     */     try {
/* 189 */       if (Game.getProvince(nProvinceID).isOccupied()) {
/* 190 */         for (int j = 0; j < Game.getProvince(nProvinceID).getArmySize(); j++) {
/* 191 */           if (DiplomacyManager.isAtWar(Game.getProvinceData(nProvinceID).getOccupiedByCivID(), (Game.getProvince(nProvinceID).getArmy(j)).civID)) {
/* 192 */             return true;
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 197 */         for (int j = 0; j < Game.getProvince(nProvinceID).getArmySize(); j++) {
/* 198 */           if (DiplomacyManager.isAtWar(Game.getProvince(nProvinceID).getCivID(), (Game.getProvince(nProvinceID).getArmy(j)).civID)) {
/* 199 */             return true;
/*     */           }
/*     */         } 
/*     */       } 
/* 203 */     } catch (Exception ex) {
/* 204 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 207 */     return false;
/*     */   }
/*     */   
/*     */   public static final void updateSieges() {
/*     */     try {
/* 212 */       for (int i = 0; i < iProvincesSize; i++) {
/* 213 */         int provinceID = ((Integer)lProvinces.get(i)).intValue();
/*     */         
/* 215 */         if (Game.getProvinceData4(provinceID).isUnderSiege() && isStillUnderSiege(provinceID)) {
/* 216 */           Game.getProvinceData4(provinceID).setSiegeProgress(Math.min(Game.getProvinceData4(provinceID).getSiegeProgress() + getDailySiegeProgress(provinceID), Game.getProvince(provinceID).getFortDefense()));
/*     */           
/* 218 */           if (Game.getProvinceData4(provinceID).getSiegeProgress() >= Game.getProvince(provinceID).getFortDefense()) {
/* 219 */             updateSiege_End(provinceID);
/*     */           }
/*     */         } else {
/*     */           
/* 223 */           lProvinces.remove(i);
/* 224 */           iProvincesSize = lProvinces.size();
/*     */           
/* 226 */           Game.getProvinceData4(provinceID).setIsUnderSiege_Just(false);
/*     */         } 
/*     */       } 
/* 229 */     } catch (Exception ex) {
/* 230 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateSiege_End(int provinceID) {
/* 235 */     if (SteamMultiManager.isHost()) {
/* 236 */       if (Game.getProvince(provinceID).isOccupied()) {
/* 237 */         Game.getProvince(provinceID).retakeOccupiedProvince();
/*     */       } else {
/*     */         
/* 240 */         Game.getProvince(provinceID).occupyProvince();
/*     */       } 
/*     */       
/* 243 */       Game.getProvinceData4(provinceID).setIsUnderSiege_Just(false);
/* 244 */       removeProvinceSiege(provinceID);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void draw(SpriteBatch oSB) {
/* 251 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE) {
/* 252 */       drawSieges(oSB, ProvinceDrawArmy.DRAW_ARMY_ALPHA);
/*     */     
/*     */     }
/* 255 */     else if (Game.mapTouchManager.selectMode) {
/* 256 */       drawSieges(oSB, 1.0F);
/*     */     }
/* 258 */     else if (ProvinceDrawArmy.drawHideAnimation && Game.mapScale.getCurrentScale() >= ProvinceDrawArmy.DRAW_ARMY_MIN_SCALE_ANIMATION) {
/* 259 */       drawSieges(oSB, ProvinceDrawArmy.DRAW_ARMY_ALPHA);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void drawSieges(SpriteBatch oSB, float fAlpha) {
/*     */     try {
/* 266 */       if (Game.FOG_OF_WAR) {
/* 267 */         for (int i = iProvincesSize - 1; i >= 0; i--) {
/* 268 */           if (Game.getProvince(((Integer)lProvinces.get(i)).intValue()).getDrawProvince() && Game.getProvince(((Integer)lProvinces.get(i)).intValue()).getFogDrawArmy()) {
/* 269 */             drawSiege(oSB, fAlpha, ((Integer)lProvinces.get(i)).intValue());
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         
/* 274 */         for (int i = iProvincesSize - 1; i >= 0; i--) {
/* 275 */           if (Game.getProvince(((Integer)lProvinces.get(i)).intValue()).getDrawProvince()) {
/* 276 */             drawSiege(oSB, fAlpha, ((Integer)lProvinces.get(i)).intValue());
/*     */           }
/*     */         } 
/*     */       } 
/* 280 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 285 */   public static Color progressBarBG = new Color(0.23529412F, 0.15686275F, 0.15686275F, 1.0F);
/* 286 */   public static Color progressBar = new Color(0.15686275F, 0.5882353F, 0.84313726F, 1.0F);
/*     */   
/*     */   private static final void drawSiege(SpriteBatch oSB, float fAlpha, int iProvinceID) {
/*     */     try {
/* 290 */       int iPosX = getArmyPosX(iProvinceID);
/* 291 */       int iPosY = getArmyPosY(iProvinceID);
/*     */       
/* 293 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */       
/* 295 */       int tCenterX = (ImageManager.getImage(Images.progressBarFrame).getWidth() - ImageManager.getImage(Images.progressBarFrameMask).getWidth()) / 2;
/* 296 */       int tCenterY = (ImageManager.getImage(Images.progressBarFrame).getHeight() - ImageManager.getImage(Images.progressBarFrameMask).getHeight()) / 2;
/*     */       
/* 298 */       ImageManager.getImage(Game_Calendar.IMG_FORT_DEFENSE).draw(oSB, iPosX - 
/* 299 */           ImageManager.getImage(Game_Calendar.IMG_FORT_DEFENSE).getWidth() / 2, iPosY - 
/* 300 */           ImageManager.getImage(Game_Calendar.IMG_FORT_DEFENSE).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2);
/*     */       
/* 302 */       iPosX -= ImageManager.getImage(Images.progressBarFrame).getWidth() / 2;
/* 303 */       iPosY -= ImageManager.getImage(Images.progressBarFrame).getHeight();
/*     */       
/* 305 */       oSB.setColor(new Color(progressBarBG.r, progressBarBG.g, progressBarBG.b, fAlpha));
/* 306 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, iPosX + tCenterX, iPosY + tCenterY);
/*     */ 
/*     */ 
/*     */       
/* 310 */       if (Game.hoveredSiegeID == iProvinceID) {
/* 311 */         oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, fAlpha));
/*     */       } else {
/* 313 */         oSB.setColor(new Color(progressBar.r, progressBar.g, progressBar.b, fAlpha));
/*     */       } 
/* 315 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, iPosX + tCenterX, iPosY + tCenterY, 
/*     */ 
/*     */           
/* 318 */           (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * Game.getProvince(iProvinceID).getSiegeProgress()), 
/* 319 */           ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*     */       
/* 321 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */       
/* 323 */       ImageManager.getImage(Images.progressBarFrame).draw(oSB, iPosX, iPosY);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 328 */       oSB.setColor(Color.WHITE);
/*     */     }
/* 330 */     catch (Exception ex) {
/* 331 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void drawProvinceArmyFlag(SpriteBatch oSB, int nPosX, int nPosY, int nCivID, int ImageID, boolean flipX) {
/* 336 */     ImageManager.getImage(ImageID).draw2(oSB, nPosX, nPosY, ImageManager.getImage(Images.armyFlag).getWidth() + 3 + 2, ImageManager.getImage(ImageID).getHeight(), flipX, false);
/*     */     
/* 338 */     Game.getCiv(nCivID).getFlag().draw(oSB, nPosX + 3, nPosY + 2, ImageManager.getImage(Images.armyFlag).getWidth(), ImageManager.getImage(Images.armyFlag).getHeight());
/*     */     
/* 340 */     ImageManager.getImage(Images.armyFlag).draw(oSB, nPosX + 3, nPosY + 2);
/*     */   }
/*     */   
/*     */   public static final int getArmyPosX(int nProvinceID) {
/* 344 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftX + Game.getProvince(nProvinceID).getTranslateProvincePosX()) * Game.mapScale.getCurrentScale());
/*     */   }
/*     */   
/*     */   public static final int getArmyPosY(int nProvinceID) {
/* 348 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftY + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale() - 4.0F - ImageManager.getImage(Images.progressBarFrame).getHeight());
/*     */   }
/*     */   
/*     */   public static final int getWidth() {
/* 352 */     return ImageManager.getImage(Images.progressBarFrameMask).getWidth();
/*     */   }
/*     */   
/*     */   public static final int getHeight() {
/* 356 */     return ImageManager.getImage(Game_Calendar.IMG_FORT_DEFENSE).getHeight() + ImageManager.getImage(Images.progressBarFrame).getHeight() / 2;
/*     */   }
/*     */   
/*     */   public static void clearData() {
/*     */     try {
/* 361 */       for (int i = lProvinces.size() - 1; i >= 0; i--) {
/* 362 */         Game.getProvinceData4(((Integer)lProvinces.get(i)).intValue()).setIsUnderSiege_Just(false);
/*     */       }
/* 364 */     } catch (Exception ex) {
/* 365 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 368 */     lProvinces.clear();
/* 369 */     iProvincesSize = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\SiegeManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */