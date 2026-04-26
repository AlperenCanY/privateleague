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
/*    */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageAlliance;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PMessageAlliance
/*    */   extends PMessage
/*    */ {
/*    */   public PMessageAlliance(int iFromCivID, int iExpiresTurnID) {
/* 29 */     super(iFromCivID, iExpiresTurnID, 0);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void actionClick() {
/* 35 */     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 29 && InGame_MessageAlliance.key.equals(this.key)) {
/* 36 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*    */     } else {
/* 38 */       Game.menuManager.rebuildInGame_MessageAlliance(this.key);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void onAccept() {
/* 44 */     DiplomacyManager.acceptAllianceOffer(this.fromCivID, Game.player.iCivID);
/*    */     
/* 46 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(this.fromCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_ALLIANCE);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onRefuse() {
/* 51 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(this.fromCivID).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuElement_Hover buildElementHover() {
/* 56 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 57 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 59 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("FormAlliance"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 60 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 61 */     nElements.add(new MenuElement_HoverElement(nData));
/* 62 */     nData.clear();
/*    */     
/* 64 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(this.fromCivID).getCivName(), this.fromCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 65 */     nElements.add(new MenuElement_HoverElement(nData));
/* 66 */     nData.clear();
/*    */     
/* 68 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 69 */     nElements.add(new MenuElement_HoverElement(nData));
/* 70 */     nData.clear();
/*    */     
/* 72 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 73 */     nElements.add(new MenuElement_HoverElement(nData));
/* 74 */     nData.clear();
/*    */     
/* 76 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 77 */     nElements.add(new MenuElement_HoverElement(nData));
/* 78 */     nData.clear();
/*    */     
/* 80 */     return new MenuElement_Hover(nElements);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImageID() {
/* 85 */     return Images.alliance;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageAlliance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */