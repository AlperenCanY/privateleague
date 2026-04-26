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
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*    */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageInsult;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PMessageInsult
/*    */   extends PMessage
/*    */ {
/*    */   public PMessageInsult(int iFromCivID, int iExpiresTurnID) {
/* 30 */     super(iFromCivID, iExpiresTurnID, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionClick() {
/* 35 */     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 34 && InGame_MessageInsult.key.equals(this.key)) {
/* 36 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*    */     } else {
/* 38 */       Game.menuManager.rebuildInGame_MessageInsult(this.key);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void onAccept() {
/* 44 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(this.fromCivID).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_INSULT);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onRefuse() {
/* 49 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(this.fromCivID).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_INSULT);
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuElement_Hover buildElementHover() {
/* 54 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 55 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 57 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AnInsultFrom") + ": " + Game.getCiv(this.fromCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 58 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.insult, CFG.PADDING, 0));
/* 59 */     nElements.add(new MenuElement_HoverElement(nData));
/* 60 */     nData.clear();
/*    */     
/* 62 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(this.fromCivID).getCivName(), this.fromCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 63 */     nElements.add(new MenuElement_HoverElement(nData));
/* 64 */     nData.clear();
/*    */     
/* 66 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 67 */     nElements.add(new MenuElement_HoverElement(nData));
/* 68 */     nData.clear();
/*    */     
/* 70 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(DiplomacyManager.getInsult(this.fromCivID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 71 */     nElements.add(new MenuElement_HoverElement(nData));
/* 72 */     nData.clear();
/*    */     
/* 74 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 75 */     nElements.add(new MenuElement_HoverElement(nData));
/* 76 */     nData.clear();
/*    */     
/* 78 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 79 */     nElements.add(new MenuElement_HoverElement(nData));
/* 80 */     nData.clear();
/*    */     
/* 82 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 83 */     nElements.add(new MenuElement_HoverElement(nData));
/* 84 */     nData.clear();
/*    */     
/* 86 */     return new MenuElement_Hover(nElements);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImageID() {
/* 91 */     return Images.insult;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageInsult.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */