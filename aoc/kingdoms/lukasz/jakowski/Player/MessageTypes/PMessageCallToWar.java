/*     */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_JoinWar;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageCallToWar;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PMessageCallToWar
/*     */   extends PMessage
/*     */ {
/*     */   public PMessageCallToWar(int iFromCivID, String warKey, int iExpiresTurnID) {
/*  36 */     super(iFromCivID, iExpiresTurnID, 0);
/*  37 */     this.key = warKey;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionClick() {
/*  42 */     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 46 && InGame_MessageCallToWar.key.equals(this.key)) {
/*  43 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     } else {
/*  45 */       Game.menuManager.rebuildInGame_MessageCallToWar(this);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onAccept() {
/*  51 */     (Game.getCiv(Game.player.iCivID)).fLegacy += GameValues.diplomacy.CALL_TO_ARMS_REFUSE_LEGACY;
/*     */     
/*  53 */     (Game.getCiv(Game.player.iCivID)).diplomacy.removeAlliance(this.fromCivID);
/*  54 */     (Game.getCiv(Game.player.iCivID)).diplomacy.removeDefensivePact(this.fromCivID);
/*     */     
/*  56 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(this.fromCivID).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onRefuse() {
/*  61 */     War war = (War)WarManager.lWars.get(this.key);
/*     */     
/*  63 */     if (war != null) {
/*  64 */       boolean asAggressor = false;
/*     */       
/*  66 */       if (war.isAggressor(this.fromCivID)) {
/*  67 */         war.addAggressor(Game.player.iCivID);
/*  68 */         asAggressor = true;
/*     */       }
/*  70 */       else if (war.isDefender(this.fromCivID)) {
/*  71 */         war.addDefender(Game.player.iCivID);
/*  72 */         asAggressor = false;
/*     */       } 
/*     */       
/*  75 */       if (SteamMultiManager.isHost()) {
/*  76 */         M_JoinWar.serializeCommand(((WarCivilization)war.lAggressors.get(0)).iCivID, ((WarCivilization)war.lDefenders.get(0)).iCivID, asAggressor, Game.player.iCivID);
/*     */       } else {
/*     */         
/*  79 */         M_JoinWar.serializeRequest(((WarCivilization)war.lAggressors.get(0)).iCivID, ((WarCivilization)war.lDefenders.get(0)).iCivID, asAggressor, Game.player.iCivID);
/*     */         return;
/*     */       } 
/*     */       try {
/*     */         int i;
/*  84 */         for (i = 0; i < war.lDefenders.size(); i++) {
/*  85 */           Game.getCiv(((WarCivilization)war.lDefenders.get(i)).iCivID).updateArmyImgID();
/*     */         }
/*     */         
/*  88 */         for (i = 0; i < war.lAggressors.size(); i++) {
/*  89 */           Game.getCiv(((WarCivilization)war.lAggressors.get(i)).iCivID).updateArmyImgID();
/*     */         }
/*  91 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*  95 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  96 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*     */             {
/*     */               public void update() {
/*  99 */                 ProvinceBorderManager.updateProvinceBorder();
/*     */               }
/*     */             });
/*     */       }
/*     */       
/* 104 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*     */           {
/*     */             public void update() {
/* 107 */               Game.menuManager.rebuildInGame_Wars();
/*     */             }
/*     */           });
/*     */     } 
/*     */     
/* 112 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(this.fromCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_ALLIANCE);
/*     */   }
/*     */ 
/*     */   
/*     */   public MenuElement_Hover buildElementHover() {
/* 117 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 118 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 120 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CallToArms"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 121 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 122 */     nElements.add(new MenuElement_HoverElement(nData));
/* 123 */     nData.clear();
/*     */     
/* 125 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(this.fromCivID).getCivName(), this.fromCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 126 */     nElements.add(new MenuElement_HoverElement(nData));
/* 127 */     nData.clear();
/*     */     
/* 129 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 130 */     nElements.add(new MenuElement_HoverElement(nData));
/* 131 */     nData.clear();
/*     */     
/* 133 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 134 */     nElements.add(new MenuElement_HoverElement(nData));
/* 135 */     nData.clear();
/*     */     
/* 137 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 138 */     nElements.add(new MenuElement_HoverElement(nData));
/* 139 */     nData.clear();
/*     */     
/* 141 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getImageID() {
/* 146 */     return Images.alliance;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageCallToWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */