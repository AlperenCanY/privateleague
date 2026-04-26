/*     */ package aoc.kingdoms.lukasz.menusInGame.Right;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Missions.Mission;
/*     */ import aoc.kingdoms.lukasz.jakowski.Missions.MissionTree;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.More.PlayerActiveEvent;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelationsRemove;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelationsRemove;
/*     */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyEspionageMission;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy_RelationsAction;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_OutlinerBattle;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_OutlinerEspionageMission;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_OutlinerRelations;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_PinnedArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Mission_Right;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_Event;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Right extends Menu {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*     */   public static boolean outlinerInView = true;
/*     */   
/*     */   public static boolean stateVisible = false;
/*     */   
/*  43 */   public static int posY = 0;
/*     */   
/*     */   public InGame_Right() {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     int paddingLeft = 1;
/*  49 */     int paddingRight = CFG.PADDING;
/*  50 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  52 */     int menuWidth = Game.mapBG.iMinimapWidth + Images.boxTitleBORDERWIDTH;
/*     */     
/*  54 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  55 */     int menuY = ImageManager.getImage(Images.topStats).getHeight();
/*     */     
/*  57 */     int buttonYPadding = CFG.PADDING;
/*  58 */     int buttonY = CFG.PADDING;
/*  59 */     int buttonX = paddingLeft;
/*     */     
/*  61 */     int buttonH = Math.max(CFG.BUTTON_HEIGHT / 2, Math.max(ImageManager.getImage(Images.flag_rect).getHeight(), CFG.TEXT_HEIGHT) + CFG.PADDING * 2);
/*     */     
/*     */     try {
/*  64 */       for (int j = 0; j < Game.player.iActiveEventsSize; j++) {
/*  65 */         if (((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).eventType == 999) {
/*  66 */           menuElements.add(new Text_StaticBG_Mission_Right(((Mission)MissionTree.lMissions.get(((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id)).Name, CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft - paddingRight, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).eventType, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id, ((Mission)MissionTree.lMissions.get(((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id)).event.mission_image, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).iTurnID + GameValues.events.EVENT_TIME_TO_RESPOND)
/*     */               {
/*     */                 public void actionElement() {
/*  69 */                   if (Game.menuManager.getVisibleInGame_Event() && InGame_Event.eventID == getCurrent()) {
/*  70 */                     Game.menuManager.setVisibleInGame_Event(false);
/*     */                     
/*     */                     return;
/*     */                   } 
/*  74 */                   Game.menuManager.rebuildInGame_Event(((Mission)MissionTree.lMissions.get(getCurrent())).event, getValue1(), getCurrent());
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public int getSFX() {
/*  79 */                   return (Game.menuManager.getVisibleInGame_Event() && InGame_Event.eventID == getCurrent()) ? super.getSFX() : SoundsManager.EVENT;
/*     */                 }
/*     */               });
/*     */         }
/*  83 */         else if (((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).eventType == 1000) {
/*  84 */           menuElements.add(new Text_StaticBG_Mission_Right(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id)).Name, CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft - paddingRight, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).eventType, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id, ((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id)).event.mission_image, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).iTurnID + GameValues.events.EVENT_TIME_TO_RESPOND)
/*     */               {
/*     */                 public void actionElement() {
/*  87 */                   if (Game.menuManager.getVisibleInGame_Event() && InGame_Event.eventID == getCurrent()) {
/*  88 */                     Game.menuManager.setVisibleInGame_Event(false);
/*     */                     
/*     */                     return;
/*     */                   } 
/*  92 */                   Game.menuManager.rebuildInGame_Event(((Mission)(Game.getCiv(Game.player.iCivID)).lMissions.get(getCurrent())).event, getValue1(), getCurrent());
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public int getSFX() {
/*  97 */                   return (Game.menuManager.getVisibleInGame_Event() && InGame_Event.eventID == getCurrent()) ? super.getSFX() : SoundsManager.EVENT;
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 102 */           menuElements.add(new Text_StaticBG_Mission_Right("" + Game.lang.get((EventsManager.getActiveEvent(((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).eventType)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft - paddingRight, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).eventType, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id, (EventsManager.getActiveEvent(((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).id, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).eventType)).mission_image, ((PlayerActiveEvent)Game.player.playerData.activeEvents.get(j)).iTurnID + GameValues.events.EVENT_TIME_TO_RESPOND)
/*     */               {
/*     */                 public void actionElement() {
/* 105 */                   if (Game.menuManager.getVisibleInGame_Event() && InGame_Event.eventID == getCurrent()) {
/* 106 */                     Game.menuManager.setVisibleInGame_Event(false);
/*     */                     
/*     */                     return;
/*     */                   } 
/* 110 */                   Game.menuManager.rebuildInGame_Event(EventsManager.getActiveEvent(getCurrent(), getValue1()), getValue1(), getCurrent());
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public int getSFX() {
/* 115 */                   return (Game.menuManager.getVisibleInGame_Event() && InGame_Event.eventID == getCurrent()) ? super.getSFX() : SoundsManager.EVENT;
/*     */                 }
/*     */               });
/*     */         } 
/*     */ 
/*     */         
/* 121 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/* 123 */     } catch (Exception ex) {
/* 124 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 127 */     if (outlinerInView) {
/*     */       try {
/* 129 */         for (int k = 0; k < Game.player.playerData.espionage.iEspionageMissionsSize; k++) {
/* 130 */           if (((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions.get(k)).iReportTurnID > Game_Calendar.TURN_ID) {
/* 131 */             menuElements.add(new Button_OutlinerEspionageMission(Game.lang
/* 132 */                   .get("Progress"), "%", paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, Images.spy, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/*     */ 
/*     */                   
/* 135 */                   .get(k)).iCivID, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/* 136 */                   .get(k)).iReportTurnID - DiplomacyManager.sendSpyTime(Game.player.iCivID, ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions.get(k)).iCivID), ((DiplomacyEspionageMission)Game.player.playerData.espionage.espionageMissions
/* 137 */                   .get(k)).iReportTurnID, true)
/*     */                 {
/*     */                   public void actionElement()
/*     */                   {
/* 141 */                     InGame.action1();
/*     */                   }
/*     */                 });
/*     */             
/* 145 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */         } 
/* 148 */       } catch (Exception ex) {
/* 149 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/*     */       int j;
/* 153 */       for (j = 0; j < (Game.getCiv(Game.player.iCivID)).diplomacy.iImprovingRelationsSize; j++) {
/* 154 */         menuElements.add(new Button_OutlinerRelations(DiplomacyManager.getOpinion_String(
/* 155 */                 (int)(Game.getCiv(((Diplomacy_RelationsAction)(Game.getCiv(Game.player.iCivID)).diplomacy.improvingRelations.get(j)).iCivID)).diplomacy.getRelation(Game.player.iCivID)), "" + 
/* 156 */               (int)(Game.getCiv(((Diplomacy_RelationsAction)(Game.getCiv(Game.player.iCivID)).diplomacy.improvingRelations.get(j)).iCivID)).diplomacy.getRelation(Game.player.iCivID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, Images.relationsUp, 
/* 157 */               ((Diplomacy_RelationsAction)(Game.getCiv(Game.player.iCivID)).diplomacy.improvingRelations.get(j)).iCivID, true)
/*     */             {
/*     */               public void actionElement()
/*     */               {
/* 161 */                 if (Game.menuManager.getVisibleInGame_Civ() && InGame_Civ.iActiveCivID == getCurrent()) {
/* 162 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 } else {
/*     */                   
/* 165 */                   boolean resetTime = Game.menuManager.getVisibleInGame_Civ();
/*     */                   
/* 167 */                   InGame_Civ.iRebuildToCivID = getCurrent();
/* 168 */                   Game.menuManager.rebuildInGame_Civ();
/*     */                   
/* 170 */                   if (resetTime) {
/* 171 */                     InGame_Civ.lTime = 0L;
/*     */                   }
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElementPPM() {
/* 178 */                 (Game.getCiv(Game.player.iCivID)).diplomacy.removeImproveRelations(getCurrent());
/* 179 */                 Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", "" + Game.getCiv(getCurrent()).getCivName(), Images.relationsDown);
/*     */                 
/* 181 */                 M_ImproveRelationsRemove.serializeCommand(Game.player.iCivID, getCurrent());
/*     */                 
/* 183 */                 Game.menuManager.rebuildInGame_Right();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 188 */                 this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations_RightMenu(this.iCurrent, Game.player.iCivID, this.improvingMode, !this.improvingMode);
/*     */               }
/*     */             });
/*     */         
/* 192 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 195 */       for (j = 0; j < (Game.getCiv(Game.player.iCivID)).diplomacy.iDamagingRelationsSize; j++) {
/* 196 */         menuElements.add(new Button_OutlinerRelations(DiplomacyManager.getOpinion_String(
/* 197 */                 (int)(Game.getCiv(((Diplomacy_RelationsAction)(Game.getCiv(Game.player.iCivID)).diplomacy.damagingRelations.get(j)).iCivID)).diplomacy.getRelation(Game.player.iCivID)), "" + 
/* 198 */               (int)(Game.getCiv(((Diplomacy_RelationsAction)(Game.getCiv(Game.player.iCivID)).diplomacy.damagingRelations.get(j)).iCivID)).diplomacy.getRelation(Game.player.iCivID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, Images.relationsDown, 
/* 199 */               ((Diplomacy_RelationsAction)(Game.getCiv(Game.player.iCivID)).diplomacy.damagingRelations.get(j)).iCivID, false)
/*     */             {
/*     */               public void actionElement()
/*     */               {
/* 203 */                 if (Game.menuManager.getVisibleInGame_Civ() && InGame_Civ.iActiveCivID == getCurrent()) {
/* 204 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                 } else {
/*     */                   
/* 207 */                   boolean resetTime = Game.menuManager.getVisibleInGame_Civ();
/*     */                   
/* 209 */                   InGame_Civ.iRebuildToCivID = getCurrent();
/* 210 */                   Game.menuManager.rebuildInGame_Civ();
/*     */                   
/* 212 */                   if (resetTime) {
/* 213 */                     InGame_Civ.lTime = 0L;
/*     */                   }
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElementPPM() {
/* 220 */                 (Game.getCiv(Game.player.iCivID)).diplomacy.removeDamageRelations(getCurrent());
/* 221 */                 Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", "" + Game.getCiv(getCurrent()).getCivName(), Images.relationsDown);
/*     */                 
/* 223 */                 M_DamageRelationsRemove.serializeCommand(Game.player.iCivID, getCurrent());
/*     */                 
/* 225 */                 Game.menuManager.rebuildInGame_Right();
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 230 */                 this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations_RightMenu(this.iCurrent, Game.player.iCivID, this.improvingMode, !this.improvingMode);
/*     */               }
/*     */             });
/*     */         
/* 234 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 238 */     if (Game.player.iCivID > 0) {
/* 239 */       for (int j = 0, k = (Game.getCiv(Game.player.iCivID)).inBattles.size(); j < k; j++) {
/* 240 */         Battle battle = Game.battleManager.getBattle((Game.getCiv(Game.player.iCivID)).inBattles.get(j));
/*     */         
/* 242 */         if (battle != null) {
/* 243 */           menuElements.add(new Button_OutlinerBattle((Game.getCiv(Game.player.iCivID)).inBattles.get(j), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH));
/* 244 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 249 */     buttonX = menuWidth - paddingLeft - paddingRight - ImageManager.getImage(Images.pinnedGeneralFrame).getWidth();
/*     */     
/*     */     try {
/* 252 */       int paddingGenerals = (int)((menuWidth - paddingLeft - paddingRight - ImageManager.getImage(Images.pinnedGeneralFrame).getWidth() * 4) / 3.0F);
/*     */       
/* 254 */       for (int j = 0; j < Game.player.iPinnedArmiesSize; j++) {
/* 255 */         menuElements.add(new Button_PinnedArmy(Game.player.playerData.pinnedArmies.get(j), buttonX, buttonY));
/*     */         
/* 257 */         if (buttonX - ImageManager.getImage(Images.pinnedGeneralFrame).getWidth() + paddingGenerals < 0) {
/* 258 */           buttonX = menuWidth - paddingLeft - paddingRight - ImageManager.getImage(Images.pinnedGeneralFrame).getWidth();
/* 259 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } else {
/*     */           
/* 262 */           buttonX -= ImageManager.getImage(Images.pinnedGeneralFrame).getWidth() + paddingGenerals;
/*     */         } 
/*     */       } 
/* 265 */     } catch (Exception ex) {
/* 266 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 269 */     buttonY = 0;
/*     */     
/* 271 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 272 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight()) {
/* 273 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight();
/*     */       }
/*     */     } 
/*     */     
/* 277 */     buttonY += CFG.PADDING;
/*     */     
/* 279 */     posY = menuY + buttonY;
/*     */     
/* 281 */     int menuHeight = Math.min(buttonY, Math.max(CFG.BUTTON_HEIGHT, CFG.GAME_HEIGHT - menuY - CFG.GAME_HEIGHT - Game.menuManager.getInGame_MapModesPosY() + CFG.PADDING * 3 - (buttonH + CFG.PADDING) * GameValues.notifications.NUMBER_OF_NOTIFICATIONS));
/*     */ 
/*     */ 
/*     */     
/* 285 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, true, false);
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
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 303 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 308 */     super.setVisible(visible);
/* 309 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 311 */     stateVisible = visible;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 316 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 321 */     return super.getPosY() + InGame_RightQueue.extraY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 326 */     return super.getMenuPosY() + InGame_RightQueue.extraY;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Right\InGame_Right.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */