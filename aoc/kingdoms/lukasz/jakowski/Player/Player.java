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
/*     */   public final void addActiveEvent(int eventType, int id, int turnsActive) {
/*     */     try {
/*  83 */       for (int i = this.iActiveEventsSize - 1; i >= 0; i--) {
/*  84 */         if (((PlayerActiveEvent)this.playerData.activeEvents.get(i)).eventType == eventType && ((PlayerActiveEvent)this.playerData.activeEvents.get(i)).id == id) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*  89 */       this.playerData.activeEvents.add(new PlayerActiveEvent(eventType, id, Game_Calendar.TURN_ID + turnsActive));
/*  90 */       this.iActiveEventsSize = this.playerData.activeEvents.size();
/*  91 */     } catch (Exception ex) {
/*  92 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeActiveEvent(int eventType, int id) {
/*     */     try {
/*  98 */       for (int i = this.iActiveEventsSize - 1; i >= 0; i--) {
/*  99 */         if (((PlayerActiveEvent)this.playerData.activeEvents.get(i)).eventType == eventType && ((PlayerActiveEvent)this.playerData.activeEvents.get(i)).id == id) {
/* 100 */           this.playerData.activeEvents.remove(i);
/* 101 */           this.iActiveEventsSize = this.playerData.activeEvents.size();
/*     */           return;
/*     */         } 
/*     */       } 
/* 105 */     } catch (Exception ex) {
/* 106 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addMessage(PMessage nMessage) {
/*     */     try {
/* 114 */       if (nMessage.fromCivID < 0 || Game.getCiv(nMessage.fromCivID).getNumOfProvinces() <= 0) {
/*     */         return;
/*     */       }
/*     */       
/* 118 */       this.messages.add(nMessage);
/* 119 */       this.iMessagesSize = this.messages.size();
/*     */       
/* 121 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 124 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/* 127 */     } catch (Exception ex) {
/* 128 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeMessage(String key) {
/*     */     try {
/* 134 */       for (int i = this.iMessagesSize - 1; i >= 0; i--) {
/* 135 */         if (((PMessage)this.messages.get(i)).key.equals(key)) {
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
/* 148 */     } catch (Exception ex) {
/* 149 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public PMessage getMessage(String key) {
/*     */     try {
/* 155 */       for (int i = this.iMessagesSize - 1; i >= 0; i--) {
/* 156 */         if (((PMessage)this.messages.get(i)).key.equals(key)) {
/* 157 */           return this.messages.get(i);
/*     */         }
/*     */       } 
/* 160 */     } catch (Exception ex) {
/* 161 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 164 */     return null;
/*     */   }
/*     */   
/*     */   public MenuElement_Hover getMessage_Hover(String key) {
/*     */     try {
/* 169 */       for (int i = this.iMessagesSize - 1; i >= 0; i--) {
/* 170 */         if (((PMessage)this.messages.get(i)).key.equals(key)) {
/* 171 */           return ((PMessage)this.messages.get(i)).buildElementHover();
/*     */         }
/*     */       } 
/* 174 */     } catch (Exception ex) {
/* 175 */       CFG.exceptionStack(ex);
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
/* 198 */     } catch (Exception ex) {
/* 199 */       CFG.exceptionStack(ex);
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
/*     */   public void addNotification(Notification notification) {
/* 211 */     if (notification.notificationType == Notification.Notification_Type.NEIGHBOR_OR_RIVAL_AT_WAR) {
/* 212 */       for (int i = 0; i < this.iNotificationsSize; i++) {
/* 213 */         if (((Notification)this.lNotifications.get(i)).id == notification.id) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 219 */     this.lNotifications.add(notification);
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
/*     */   public void addNotification_Reinforce(Notification notification) {
/* 231 */     for (int i = 0; i < this.iNotificationsSize; i++) {
/* 232 */       if (((Notification)this.lNotifications.get(i)).notificationType == Notification.Notification_Type.REINFORCE_ARMY_COST) {
/* 233 */         ((Notification)this.lNotifications.get(i)).id += notification.id;
/* 234 */         float reinforceCost = ((Notification)this.lNotifications.get(i)).id / 100.0F;
/* 235 */         ((Notification)this.lNotifications.get(i)).sText = Game.lang.get("ReinforceCost") + ": " + CFG.getPrecision2(reinforceCost, (reinforceCost > 99.9F) ? 1 : ((reinforceCost < 0.1F) ? 100 : 10));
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
/* 247 */     this.lNotifications.add(notification);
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
/*     */   public void addNotification_Unrest(Notification notification) {
/* 259 */     int num = 0;
/*     */     
/* 261 */     for (int i = 0; i < this.iNotificationsSize; i++) {
/* 262 */       if (((Notification)this.lNotifications.get(i)).notificationType == Notification.Notification_Type.HIGH_UNREST) {
/* 263 */         num++;
/*     */       }
/*     */     } 
/*     */     
/* 267 */     if (num >= GameValues.rebels.NOTIFICATIONS_UNREST_LIMIT) {
/*     */       return;
/*     */     }
/*     */     
/* 271 */     this.lNotifications.add(notification);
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
/*     */   public void removeNotification(int i) {
/*     */     try {
/* 284 */       switch (((Notification)this.lNotifications.get(i)).notificationType) {
/*     */         case BATTLE_REPORT:
/* 286 */           removeReport(((Notification)this.lNotifications.get(i)).key);
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 295 */       this.lNotifications.remove(i);
/* 296 */       this.iNotificationsSize = this.lNotifications.size();
/*     */       
/* 298 */       Game.addSimpleTask(new Game.SimpleTask("rebuildNotifications")
/*     */           {
/*     */             public void update() {
/* 301 */               Game.menuManager.rebuildInGame_Notifications();
/*     */             }
/*     */           });
/* 304 */     } catch (Exception ex) {
/* 305 */       CFG.exceptionStack(ex);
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
/* 316 */     } catch (Exception ex) {
/* 317 */       CFG.exceptionStack(ex);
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
/*     */   public final void addBattleReport(BattleReport battleReport) {
/* 332 */     this.lBattleReports.add(battleReport);
/* 333 */     this.iBattleReportsSize = this.lBattleReports.size();
/*     */   }
/*     */   
/*     */   public final void removeReport(String key) {
/* 337 */     for (int i = 0; i < this.iBattleReportsSize; i++) {
/* 338 */       if (((BattleReport)this.lBattleReports.get(i)).key.equals(key)) {
/* 339 */         this.lBattleReports.remove(i);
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
/*     */   public final int getBattleReportID(String key) {
/* 352 */     for (int i = this.iBattleReportsSize - 1; i >= 0; i--) {
/* 353 */       if (((BattleReport)this.lBattleReports.get(i)).key.equals(key)) {
/* 354 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 358 */     return -1;
/*     */   }
/*     */   
/*     */   public final void initPeaceTreaty_Player(String nWarKey) {
/* 362 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 363 */       (Game.getProvince(i)).peaceTreatyIsToTake = false;
/* 364 */       (Game.getProvince(i)).peaceTreatyIsTaken = false;
/* 365 */       (Game.getProvince(i)).aiPeaceCivID = Game.getProvince(i).getCivID();
/*     */     } 
/*     */     
/* 367 */     this.peaceTreaty = new PeaceTreaty(this.iCivID, nWarKey, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateEvents() {
/* 373 */     for (int i = this.iActiveEventsSize - 1; i >= 0; i--) {
/* 374 */       if (((PlayerActiveEvent)this.playerData.activeEvents.get(i)).iTurnID + GameValues.events.EVENT_TIME_TO_RESPOND - Game_Calendar.TURN_ID <= 0) {
/* 375 */         int tEventType = ((PlayerActiveEvent)this.playerData.activeEvents.get(i)).eventType;
/* 376 */         int tID = ((PlayerActiveEvent)this.playerData.activeEvents.get(i)).id;
/*     */         
/* 378 */         Game.player.playerData.activeEvents.remove(i);
/* 379 */         this.iActiveEventsSize = this.playerData.activeEvents.size();
/*     */         
/* 381 */         if (tEventType == 999) {
/* 382 */           MissionTree.takeMissionDecision(Game.player.iCivID, tID, 0);
/*     */         }
/* 384 */         else if (tEventType == 1000) {
/* 385 */           MissionTree.takeMissionDecision_Civ(Game.player.iCivID, tID, 0);
/*     */         } else {
/*     */           
/* 388 */           EventsManager.takeEventDecision(Game.player.iCivID, tEventType, tID, 0);
/*     */         } 
/*     */         
/* 391 */         Game.menuManager.setVisibleInGame_Event(false);
/*     */         
/* 393 */         Game.addSimpleTask(new Game.SimpleTask("RebuildInGameRight", tID)
/*     */             {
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
/*     */   public final void clearEvents() {
/* 408 */     this.playerData.activeEvents.clear();
/* 409 */     this.iActiveEventsSize = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void actionPinArmy(String key) {
/* 415 */     if (!addPinArmy(key)) {
/* 416 */       removePinArmy(key);
/*     */     }
/*     */   }
/*     */   
/*     */   public final boolean addPinArmy(String key) {
/*     */     try {
/* 422 */       for (int i = this.iPinnedArmiesSize - 1; i >= 0; i--) {
/* 423 */         if (((String)this.playerData.pinnedArmies.get(i)).equals(key)) {
/* 424 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 428 */       this.playerData.pinnedArmies.add(key);
/* 429 */       this.iPinnedArmiesSize = this.playerData.pinnedArmies.size();
/* 430 */       return true;
/* 431 */     } catch (Exception ex) {
/* 432 */       CFG.exceptionStack(ex);
/*     */ 
/*     */       
/* 435 */       return true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removePinArmy(String key) {
/*     */     try {
/* 441 */       for (int i = this.iPinnedArmiesSize - 1; i >= 0; i--) {
/* 442 */         if (((String)this.playerData.pinnedArmies.get(i)).equals(key)) {
/* 443 */           this.playerData.pinnedArmies.remove(i);
/* 444 */           this.iPinnedArmiesSize = this.playerData.pinnedArmies.size();
/*     */           return;
/*     */         } 
/*     */       } 
/* 448 */     } catch (Exception ex) {
/* 449 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void clearPinnedArmy() {
/* 454 */     this.playerData.pinnedArmies.clear();
/* 455 */     this.iPinnedArmiesSize = 0;
/*     */   }
/*     */   
/*     */   public boolean isPinned(String key) {
/*     */     try {
/* 460 */       for (int i = this.iPinnedArmiesSize - 1; i >= 0; i--) {
/* 461 */         if (((String)this.playerData.pinnedArmies.get(i)).equals(key)) {
/* 462 */           return true;
/*     */         }
/*     */       } 
/* 465 */     } catch (Exception ex) {
/* 466 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 469 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadFormableCivs() {
/* 475 */     clearFormableCivs();
/*     */     
/* 477 */     for (int i = 0; i < (Game.getCiv(this.iCivID)).sTagsCanForm.size(); i++) {
/* 478 */       FormableCivManager.FormableCiv formableCiv = FormableCivManager.getFormableCivilization((Game.getCiv(this.iCivID)).sTagsCanForm.get(i));
/*     */       
/* 480 */       if (formableCiv == null) {
/* 481 */         (Game.getCiv(this.iCivID)).sTagsCanForm.remove(i);
/*     */       } else {
/*     */         
/* 484 */         this.formableCivs.add(formableCiv);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clearFormableCivs() {
/* 490 */     this.formableCivs.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\Player.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
