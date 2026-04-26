/*     */ package aoc.kingdoms.lukasz.jakowski.Player.Notification;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceTouchExtraAction;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class Notification
/*     */ {
/*     */   public int imageID;
/*     */   public String sText;
/*     */   public int iTurnID;
/*     */   public Notification_Type notificationType;
/*     */   public Notification_BG notificationBG;
/*     */   public String key;
/*     */   public int id;
/*     */   public long lTime;
/*     */   
/*     */   public enum Notification_Type {
/*  37 */     DEFAULT,
/*     */     
/*  39 */     SIEGE,
/*  40 */     BATTLE_REPORT,
/*     */     
/*  42 */     LEADER_DIED,
/*  43 */     ADVISOR_DIED,
/*  44 */     GENERAL_DIED,
/*     */     
/*  46 */     REVOLT,
/*  47 */     DISEASE,
/*     */     
/*  49 */     ARMY_DESTROYED,
/*     */     
/*  51 */     RELATIONS_COMPLETED,
/*  52 */     RELATIONS,
/*  53 */     RELATIONS_IMPROVING,
/*  54 */     RELATIONS_DAMAGING,
/*     */     
/*  56 */     ALLIANCE_EXPIRED,
/*     */     
/*  58 */     NEIGHBOR_OR_RIVAL_AT_WAR,
/*     */     
/*  60 */     PRICE_CHANGE,
/*  61 */     PRICE_CHANGE_GROUP,
/*     */     
/*  63 */     HIGH_UNREST,
/*     */     
/*  65 */     REINFORCE_ARMY_COST,
/*     */     
/*  67 */     LARGEST_PRODUCER,
/*  68 */     NO_LONGER_LARGEST_PRODUCER,
/*     */     
/*  70 */     SETTLEMENT_ESTABLISHED,
/*     */     
/*  72 */     MULTI_CHAT;
/*     */   }
/*     */   
/*     */   public enum Notification_BG {
/*  76 */     NEUTRAL_BG,
/*  77 */     RED,
/*  78 */     GREEN;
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
/*     */   public Notification(Notification_Type notificationType, String sText, int imageID, int iTurnID, Notification_BG notificationBG) {
/* 100 */     init(sText, imageID, iTurnID, notificationBG);
/*     */     
/* 102 */     this.notificationType = notificationType;
/*     */   }
/*     */   
/*     */   public Notification(Notification_Type notificationType, String sText, int imageID, int iTurnID, Notification_BG notificationBG, String key) {
/* 106 */     init(sText, imageID, iTurnID, notificationBG);
/*     */     
/* 108 */     this.notificationType = notificationType;
/* 109 */     this.key = key;
/*     */   }
/*     */   
/*     */   public Notification(Notification_Type notificationType, String sText, int imageID, int iTurnID, Notification_BG notificationBG, String key, int id) {
/* 113 */     init(sText, imageID, iTurnID, notificationBG);
/*     */     
/* 115 */     this.notificationType = notificationType;
/* 116 */     this.key = key;
/* 117 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Notification(Notification_Type notificationType, String sText, int imageID, int iTurnID, Notification_BG notificationBG, int id) {
/* 121 */     init(sText, imageID, iTurnID, notificationBG);
/*     */     
/* 123 */     this.notificationType = notificationType;
/* 124 */     this.id = id;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void init(String sText, int imageID, int iTurnID, Notification_BG notificationBG) {
/* 130 */     this.sText = sText;
/* 131 */     this.imageID = imageID;
/* 132 */     this.iTurnID = iTurnID;
/*     */     
/* 134 */     this.notificationBG = notificationBG;
/*     */     
/* 136 */     this.lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onAction() {
/* 142 */     switch (this.notificationType) {
/*     */       case BATTLE_REPORT:
/* 144 */         Game.menuManager.rebuildInGame_BattleReport(this.key);
/*     */         break;
/*     */       case DISEASE:
/*     */       case HIGH_UNREST:
/* 148 */         Game.mapCoords.centerToProvinceID(this.id);
/*     */         
/* 150 */         if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT)
/* 151 */         { Game.setActiveProvinceID(this.id);
/*     */           
/* 153 */           ProvinceTouchExtraAction.actionSetActiveProvinceID(); }  break;
/*     */       case RELATIONS_COMPLETED: case RELATIONS: case NEIGHBOR_OR_RIVAL_AT_WAR:
/*     */       case RELATIONS_IMPROVING:
/*     */       case RELATIONS_DAMAGING:
/*     */       case ALLIANCE_EXPIRED:
/* 158 */         if (this.id >= 0) {
/* 159 */           InGame_Civ.iRebuildToCivID = this.id;
/* 160 */           Game.menuManager.rebuildInGame_Civ();
/* 161 */           InGame_Civ.lTime = 0L;
/*     */           
/* 163 */           if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/* 164 */             InGame_Civ.iActiveCivID != 0 && InGame_CivBonuses.iCivID != InGame_Civ.iActiveCivID) {
/* 165 */             InGame_CivBonuses.iCivID = InGame_Civ.iActiveCivID;
/*     */             
/* 167 */             Game.menuManager.rebuildInGame_CivBonuses();
/* 168 */             Game.menuManager.setVisibleInGame_CivBonuses(true);
/*     */             
/* 170 */             InGame_CivBonuses.lTime = 0L;
/*     */           } 
/*     */         } 
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MenuElement_Hover buildMenuElementHover() {
/* 182 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 183 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 185 */     if (this.notificationType == Notification_Type.RELATIONS_IMPROVING) {
/* 186 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD, Colors.HOVER_LEFT));
/* 187 */       nElements.add(new MenuElement_HoverElement(nData));
/* 188 */       nData.clear();
/*     */       
/* 190 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ImprovingRelations"), "", Images.relationsUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_POSITIVE, Colors.HOVER_LEFT));
/* 191 */       nElements.add(new MenuElement_HoverElement(nData));
/* 192 */       nData.clear();
/*     */     }
/* 194 */     else if (this.notificationType == Notification_Type.RELATIONS_DAMAGING) {
/* 195 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_BOLD_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD, Colors.HOVER_LEFT));
/* 196 */       nElements.add(new MenuElement_HoverElement(nData));
/* 197 */       nData.clear();
/*     */       
/* 199 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DamagingRelations"), "", Images.relationsDown, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_NEGATIVE, Colors.HOVER_LEFT));
/* 200 */       nElements.add(new MenuElement_HoverElement(nData));
/* 201 */       nData.clear();
/*     */     } else {
/* 203 */       if (this.notificationType == Notification_Type.HIGH_UNREST) {
/* 204 */         return InGame_ProvinceInfo.getHoverUnrest(this.id, false, false);
/*     */       }
/* 206 */       if (this.notificationType == Notification_Type.PRICE_CHANGE) {
/* 207 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(this.sText, "", this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 208 */         nElements.add(new MenuElement_HoverElement(nData));
/* 209 */         nData.clear();
/*     */         
/* 211 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Price") + ": ", "" + CFG.getPrecision2(ResourcesManager.getPrice(this.imageID), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 212 */         nElements.add(new MenuElement_HoverElement(nData));
/* 213 */         nData.clear();
/*     */       }
/* 215 */       else if (this.notificationType == Notification_Type.NO_LONGER_LARGEST_PRODUCER || this.notificationType == Notification_Type.LARGEST_PRODUCER) {
/* 216 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(this.sText, "", this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 217 */         nElements.add(new MenuElement_HoverElement(nData));
/* 218 */         nData.clear();
/*     */       } else {
/*     */         
/* 221 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(this.sText, "", this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 222 */         nElements.add(new MenuElement_HoverElement(nData));
/* 223 */         nData.clear();
/*     */       } 
/*     */     } 
/* 226 */     if (this.notificationType == Notification_Type.RELATIONS_COMPLETED) {
/* 227 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(this.id).getCivName(), "", this.id, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 228 */       nElements.add(new MenuElement_HoverElement(nData));
/* 229 */       nData.clear();
/*     */     } 
/*     */     
/* 232 */     if (this.notificationType == Notification_Type.ARMY_DESTROYED) {
/* 233 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("DestructionOrSurvival0", GameValues.battle.BATTLE_ARMY_DESTROYED_ROUND_ID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 234 */       nElements.add(new MenuElement_HoverElement(nData));
/* 235 */       nData.clear();
/*     */     } 
/*     */     
/* 238 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 239 */     nElements.add(new MenuElement_HoverElement(nData));
/* 240 */     nData.clear();
/*     */     
/* 242 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game_Calendar.getDate_ByTurnID(this.iTurnID), "", Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT, Colors.HOVER_RIGHT));
/* 243 */     nElements.add(new MenuElement_HoverElement(nData));
/* 244 */     nData.clear();
/*     */     
/* 246 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\Notification\Notification.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */