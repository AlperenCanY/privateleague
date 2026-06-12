/*     */ package aoc.kingdoms.lukasz.jakowski.Player;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Missions.MissionTree;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerActiveEvent;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerData;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerFogOfWar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats2;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerStats3;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.map.FormableCivManager;
/*     */ import aoc.kingdoms.lukasz.map.PeaceTreaty;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleReport;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationAdvisorsPool;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationGeneralsPool;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Event;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Player
/*     */ {
/*  31 */   public int iCivID = 0;
/*     */   
/*  33 */   public PlayerData playerData = new PlayerData();
/*     */   
/*  35 */   public PlayerStats playerStats = new PlayerStats();
/*  36 */   public PlayerStats2 playerStats2 = new PlayerStats2();
/*  37 */   public PlayerStats3 playerStats3 = new PlayerStats3();
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean allowAIMove = false;
/*     */ 
/*     */ 
/*     */   
/*  45 */   public PlayerCurrentSituation currSituation = new PlayerCurrentSituation();
/*     */   
/*  47 */   public List<PMessage> messages = new ArrayList<>();
/*  48 */   public int iMessagesSize = 0;
/*     */   
/*  50 */   public List<Notification> lNotifications = new ArrayList<>();
/*  51 */   public int iNotificationsSize = 0;
/*     */   
/*  53 */   public List<FormableCivManager.FormableCiv> formableCivs = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*  57 */   public PlayerFogOfWar fog = new PlayerFogOfWar();
/*     */ 
/*     */ 
/*     */   
/*  61 */   public CivilizationGeneralsPool civilizationGeneralsPool = new CivilizationGeneralsPool();
/*     */   
/*  63 */   public CivilizationAdvisorsPool civAdvisorsPool_Administration = new CivilizationAdvisorsPool(0);
/*  64 */   public CivilizationAdvisorsPool civAdvisorsPool_Economy = new CivilizationAdvisorsPool(1);
/*  65 */   public CivilizationAdvisorsPool civAdvisorsPool_Technology = new CivilizationAdvisorsPool(2);
/*  66 */   public CivilizationAdvisorsPool civAdvisorsPool_Military = new CivilizationAdvisorsPool(3);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  71 */   public PeaceTreaty peaceTreaty = null;
/*     */ 
/*     */ 
/*     */   
/*  75 */   public int iActiveEventsSize = 0;
/*  76 */   public int iPinnedArmiesSize = 0;
/*  77 */   public int iPinnedProvincesSize = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addActiveEvent(int paramInt1, int paramInt2, int paramInt3) {
/*     */     try {
/*  83 */       for (int i = this.iActiveEventsSize - 1; i >= 0; i--) {
/*  84 */         if (((PlayerActiveEvent)this.playerData.activeEvents.get(i)).eventType == paramInt1 && ((PlayerActiveEvent)this.playerData.activeEvents.get(i)).id == paramInt2) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*  89 */       this.playerData.activeEvents.add(new PlayerActiveEvent(paramInt1, paramInt2, Game_Calendar.TURN_ID + paramInt3));
/*  90 */       this.iActiveEventsSize = this.playerData.activeEvents.size();
/*  91 */     } catch (Exception exception) {
/*  92 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeActiveEvent(int paramInt1, int paramInt2) {
/*     */     try {
/*  98 */       for (int i = this.iActiveEventsSize - 1; i >= 0; i--) {
/*  99 */         if (((PlayerActiveEvent)this.playerData.activeEvents.get(i)).eventType == paramInt1 && ((PlayerActiveEvent)this.playerData.activeEvents.get(i)).id == paramInt2) {
/* 100 */           this.playerData.activeEvents.remove(i);
/* 101 */           this.iActiveEventsSize = this.playerData.activeEvents.size();
/*     */           return;
/*     */         } 
/*     */       } 
/* 105 */     } catch (Exception exception) {
/* 106 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addMessage(PMessage paramPMessage) {
/*     */     try {
/* 114 */       if (paramPMessage.fromCivID < 0 || Game.getCiv(paramPMessage.fromCivID).getNumOfProvinces() <= 0) {
/*     */         return;
/*     */       }
/*     */       
/* 118 */       this.messages.add(paramPMessage);
/* 119 */       this.iMessagesSize = this.messages.size();
/*     */       
/* 121 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 124 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/* 127 */     } catch (Exception exception) {
/* 128 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeMessage(String paramString) {
/*     */     try {
/* 134 */       for (int i = this.iMessagesSize - 1; i >= 0; i--) {
/* 135 */         if (((PMessage)this.messages.get(i)).key.equals(paramString)) {
/* 136 */           this.messages.remove(i);
/* 137 */           this.iMessagesSize = this.messages.size();
/*     */           
/* 139 */           Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */               {
/*     */                 public void update() {
/* 142 */                   Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */                 }
/*     */               });
/*     */           return;
/*     */         } 
/*     */       } 
/* 148 */     } catch (Exception exception) {
/* 149 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public PMessage getMessage(String paramString) {
/*     */     try {
/* 155 */       for (int i = this.iMessagesSize - 1; i >= 0; i--) {
/* 156 */         if (((PMessage)this.messages.get(i)).key.equals(paramString)) {
/* 157 */           return this.messages.get(i);
/*     */         }
/*     */       } 
/* 160 */     } catch (Exception exception) {
/* 161 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 164 */     return null;
/*     */   }
/*     */   
/*     */   public MenuElement_Hover getMessage_Hover(String paramString) {
/*     */     try {
/* 169 */       for (int i = this.iMessagesSize - 1; i >= 0; i--) {
/* 170 */         if (((PMessage)this.messages.get(i)).key.equals(paramString)) {
/* 171 */           return ((PMessage)this.messages.get(i)).buildElementHover();
/*     */         }
/*     */       } 
/* 174 */     } catch (Exception exception) {
/* 175 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 178 */     return null;
/*     */   }
/*     */   
/*     */   public final void updateMessages() {
/*     */     try {
/* 183 */       for (int i = this.iMessagesSize - 1; i >= 0; i--) {
/* 184 */         if (((PMessage)this.messages.get(i)).expiresTurnID <= Game_Calendar.TURN_ID) {
/* 185 */           ((PMessage)this.messages.get(i)).onRefuse();
/*     */           
/* 187 */           this.messages.remove(i);
/* 188 */           this.iMessagesSize = this.messages.size();
/*     */           
/* 190 */           Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */               {
/*     */                 public void update() {
/* 193 */                   Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */                 }
/*     */               });
/*     */         } 
/*     */       } 
/* 198 */     } catch (Exception exception) {
/* 199 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void clearMessages() {
/* 204 */     this.messages.clear();
/* 205 */     this.iMessagesSize = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addNotification(Notification paramNotification) {
/* 211 */     if (paramNotification.notificationType == Notification.Notification_Type.NEIGHBOR_OR_RIVAL_AT_WAR) {
/* 212 */       for (byte b = 0; b < this.iNotificationsSize; b++) {
/* 213 */         if (((Notification)this.lNotifications.get(b)).id == paramNotification.id) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 219 */     this.lNotifications.add(paramNotification);
/* 220 */     this.iNotificationsSize = this.lNotifications.size();
/*     */     
/* 222 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNotifications")
/*     */         {
/*     */           public void update() {
/* 225 */             Game.menuManager.rebuildInGame_Notifications();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void addNotification_Reinforce(Notification paramNotification) {
/* 231 */     for (byte b = 0; b < this.iNotificationsSize; b++) {
/* 232 */       if (((Notification)this.lNotifications.get(b)).notificationType == Notification.Notification_Type.REINFORCE_ARMY_COST) {
/* 233 */         ((Notification)this.lNotifications.get(b)).id += paramNotification.id;
/* 234 */         float f = ((Notification)this.lNotifications.get(b)).id / 100.0F;
/* 235 */         ((Notification)this.lNotifications.get(b)).sText = Game.lang.get("ReinforceCost") + ": " + CFG.getPrecision2(f, (f > 99.9F) ? 1 : ((f < 0.1F) ? 100 : 10));
/*     */         
/* 237 */         Game.addSimpleTask(new Game.SimpleTask("rebuildNotifications")
/*     */             {
/*     */               public void update() {
/* 240 */                 Game.menuManager.rebuildInGame_Notifications();
/*     */               }
/*     */             });
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 247 */     this.lNotifications.add(paramNotification);
/* 248 */     this.iNotificationsSize = this.lNotifications.size();
/*     */     
/* 250 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNotifications")
/*     */         {
/*     */           public void update() {
/* 253 */             Game.menuManager.rebuildInGame_Notifications();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void addNotification_Unrest(Notification paramNotification) {
/* 259 */     byte b1 = 0;
/*     */     
/* 261 */     for (byte b2 = 0; b2 < this.iNotificationsSize; b2++) {
/* 262 */       if (((Notification)this.lNotifications.get(b2)).notificationType == Notification.Notification_Type.HIGH_UNREST) {
/* 263 */         b1++;
/*     */       }
/*     */     } 
/*     */     
/* 267 */     if (b1 >= GameValues.rebels.NOTIFICATIONS_UNREST_LIMIT) {
/*     */       return;
/*     */     }
/*     */     
/* 271 */     this.lNotifications.add(paramNotification);
/* 272 */     this.iNotificationsSize = this.lNotifications.size();
/*     */     
/* 274 */     Game.addSimpleTask(new Game.SimpleTask("rebuildNotifications")
/*     */         {
/*     */           public void update() {
/* 277 */             Game.menuManager.rebuildInGame_Notifications();
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void removeNotification(int paramInt) {
/*     */     try {
/* 284 */       switch (((Notification)this.lNotifications.get(paramInt)).notificationType) {
/*     */         case BATTLE_REPORT:
/* 286 */           removeReport(((Notification)this.lNotifications.get(paramInt)).key);
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 295 */       this.lNotifications.remove(paramInt);
/* 296 */       this.iNotificationsSize = this.lNotifications.size();
/*     */       
/* 298 */       Game.addSimpleTask(new Game.SimpleTask("rebuildNotifications")
/*     */           {
/*     */             public void update() {
/* 301 */               Game.menuManager.rebuildInGame_Notifications();
/*     */             }
/*     */           });
/* 304 */     } catch (Exception exception) {
/* 305 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateNotifications() {
/*     */     try {
/* 311 */       for (int i = this.iNotificationsSize - 1; i >= 0; i--) {
/* 312 */         if (Game_Calendar.TURN_ID - ((Notification)this.lNotifications.get(i)).iTurnID > GameValues.notifications.REMOVE_NOTIFICATION_DAYS) {
/* 313 */           removeNotification(i);
/*     */         }
/*     */       } 
/* 316 */     } catch (Exception exception) {
/* 317 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void clearNotifications() {
/* 322 */     this.lNotifications.clear();
/* 323 */     this.iNotificationsSize = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 328 */   public List<BattleReport> lBattleReports = new ArrayList<>();
/* 329 */   public int iBattleReportsSize = 0;
/*     */   
/*     */   public final void addBattleReport(BattleReport paramBattleReport) {
/* 332 */     this.lBattleReports.add(paramBattleReport);
/* 333 */     this.iBattleReportsSize = this.lBattleReports.size();
/*     */   }
/*     */   
/*     */   public final void removeReport(String paramString) {
/* 337 */     for (byte b = 0; b < this.iBattleReportsSize; b++) {
/* 338 */       if (((BattleReport)this.lBattleReports.get(b)).key.equals(paramString)) {
/* 339 */         this.lBattleReports.remove(b);
/* 340 */         this.iBattleReportsSize = this.lBattleReports.size();
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void clearBattleReport() {
/* 347 */     this.lBattleReports.clear();
/* 348 */     this.iBattleReportsSize = 0;
/*     */   }
/*     */   
/*     */   public final int getBattleReportID(String paramString) {
/* 352 */     for (int i = this.iBattleReportsSize - 1; i >= 0; i--) {
/* 353 */       if (((BattleReport)this.lBattleReports.get(i)).key.equals(paramString)) {
/* 354 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 358 */     return -1;
/*     */   }
/*     */   
/*     */   public final void initPeaceTreaty_Player(String paramString) {
/* 362 */     for (byte b = 0; b < Game.getProvincesSize(); b++) {
/* 363 */       (Game.getProvince(b)).peaceTreatyIsToTake = false;
/* 364 */       (Game.getProvince(b)).peaceTreatyIsTaken = false;
/* 365 */       (Game.getProvince(b)).aiPeaceCivID = Game.getProvince(b).getCivID();
/*     */     } 
/*     */     
/* 368 */     this.peaceTreaty = new PeaceTreaty(this.iCivID, paramString, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateEvents() {
/* 374 */     for (int i = this.iActiveEventsSize - 1; i >= 0; i--) {
/* 375 */       if (((PlayerActiveEvent)this.playerData.activeEvents.get(i)).iTurnID + GameValues.events.EVENT_TIME_TO_RESPOND - Game_Calendar.TURN_ID <= 0) {
/* 376 */         int j = ((PlayerActiveEvent)this.playerData.activeEvents.get(i)).eventType;
/* 377 */         int k = ((PlayerActiveEvent)this.playerData.activeEvents.get(i)).id;
/*     */         
/* 379 */         Game.player.playerData.activeEvents.remove(i);
/* 380 */         this.iActiveEventsSize = this.playerData.activeEvents.size();
/*     */         
/* 382 */         if (j == 999) {
/* 383 */           MissionTree.takeMissionDecision(Game.player.iCivID, k, 0);
/*     */         }
/* 385 */         else if (j == 1000) {
/* 386 */           MissionTree.takeMissionDecision_Civ(Game.player.iCivID, k, 0);
/*     */         } else {
/*     */           
/* 389 */           EventsManager.takeEventDecision(Game.player.iCivID, j, k, 0);
/*     */         } 
/*     */         
/* 392 */         Game.menuManager.setVisibleInGame_Event(false);
/*     */         
/* 394 */         Game.addSimpleTask(new Game.SimpleTask("RebuildInGameRight", k) {
/*     */               public void update() {
/* 396 */                 Game.menuManager.rebuildInGame_Right();
/*     */                 
/* 398 */                 if (Game.menuManager.getVisibleInGame_Event() && InGame_Event.eventID == this.id) {
/* 399 */                   Game.menuManager.setVisibleInGame_Event(false);
/*     */                 }
/*     */               }
/*     */             });
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void clearEvents() {
/* 409 */     this.playerData.activeEvents.clear();
/* 410 */     this.iActiveEventsSize = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void actionPinArmy(String paramString) {
/* 416 */     if (!addPinArmy(paramString)) {
/* 417 */       removePinArmy(paramString);
/*     */     }
/*     */   }
/*     */   
/*     */   public final boolean addPinArmy(String paramString) {
/*     */     try {
/* 423 */       for (int i = this.iPinnedArmiesSize - 1; i >= 0; i--) {
/* 424 */         if (((String)this.playerData.pinnedArmies.get(i)).equals(paramString)) {
/* 425 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 429 */       this.playerData.pinnedArmies.add(paramString);
/* 430 */       this.iPinnedArmiesSize = this.playerData.pinnedArmies.size();
/* 431 */       return true;
/* 432 */     } catch (Exception exception) {
/* 433 */       CFG.exceptionStack(exception);
/*     */ 
/*     */       
/* 436 */       return true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removePinArmy(String paramString) {
/*     */     try {
/* 442 */       for (int i = this.iPinnedArmiesSize - 1; i >= 0; i--) {
/* 443 */         if (((String)this.playerData.pinnedArmies.get(i)).equals(paramString)) {
/* 444 */           this.playerData.pinnedArmies.remove(i);
/* 445 */           this.iPinnedArmiesSize = this.playerData.pinnedArmies.size();
/*     */           return;
/*     */         } 
/*     */       } 
/* 449 */     } catch (Exception exception) {
/* 450 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void clearPinnedArmy() {
/* 455 */     this.playerData.pinnedArmies.clear();
/* 456 */     this.iPinnedArmiesSize = 0;
/*     */   }
/*     */   
/*     */   public boolean isPinned(String paramString) {
/*     */     try {
/* 461 */       for (int i = this.iPinnedArmiesSize - 1; i >= 0; i--) {
/* 462 */         if (((String)this.playerData.pinnedArmies.get(i)).equals(paramString)) {
/* 463 */           return true;
/*     */         }
/*     */       } 
/* 466 */     } catch (Exception exception) {
/* 467 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 470 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadFormableCivs() {
/* 476 */     clearFormableCivs();
/*     */     
/* 478 */     for (byte b = 0; b < (Game.getCiv(this.iCivID)).sTagsCanForm.size(); b++) {
/* 479 */       FormableCivManager.FormableCiv formableCiv = FormableCivManager.getFormableCivilization((Game.getCiv(this.iCivID)).sTagsCanForm.get(b));
/*     */       
/* 481 */       if (formableCiv == null) {
/* 482 */         (Game.getCiv(this.iCivID)).sTagsCanForm.remove(b);
/*     */       } else {
/*     */         
/* 485 */         this.formableCivs.add(formableCiv);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clearFormableCivs() {
/* 491 */     this.formableCivs.clear();
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Player\Player.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */