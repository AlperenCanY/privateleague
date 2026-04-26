/*    */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageDemandsMilitaryAccess;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PMessageDemandMilitaryAccess
/*    */   extends PMessage
/*    */ {
/*    */   public PMessageDemandMilitaryAccess(int iFromCivID, int iExpiresTurnID) {
/* 29 */     super(iFromCivID, iExpiresTurnID, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionClick() {
/* 34 */     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 32 && InGame_MessageDemandsMilitaryAccess.key.equals(this.key)) {
/* 35 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*    */     } else {
/* 37 */       Game.menuManager.rebuildInGame_MessageDemandsMilitaryAccess(this.key);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void onAccept() {
/* 43 */     DiplomacyManager.acceptDemandMilitaryAccess(this.fromCivID, Game.player.iCivID);
/*    */     
/* 45 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(this.fromCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_MILITARY_ACCESS);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onRefuse() {
/* 50 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(this.fromCivID).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuElement_Hover buildElementHover() {
/* 55 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 56 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 58 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CivAWantsToHaveMilitaryAccessToOurTerritory", Game.getCiv(this.fromCivID).getCivName()), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 59 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.militaryAccess, CFG.PADDING, 0));
/* 60 */     nElements.add(new MenuElement_HoverElement(nData));
/* 61 */     nData.clear();
/*    */     
/* 63 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(this.fromCivID).getCivName(), this.fromCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 64 */     nElements.add(new MenuElement_HoverElement(nData));
/* 65 */     nData.clear();
/*    */     
/* 67 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 68 */     nElements.add(new MenuElement_HoverElement(nData));
/* 69 */     nData.clear();
/*    */     
/* 71 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 72 */     nElements.add(new MenuElement_HoverElement(nData));
/* 73 */     nData.clear();
/*    */     
/* 75 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 76 */     nElements.add(new MenuElement_HoverElement(nData));
/* 77 */     nData.clear();
/*    */     
/* 79 */     return new MenuElement_Hover(nElements);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImageID() {
/* 84 */     return Images.militaryAccess;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageDemandMilitaryAccess.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */