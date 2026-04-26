/*    */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PMessageWar
/*    */   extends PMessage
/*    */ {
/*    */   public PMessageWar(int iFromCivID, int iExpiresTurnID) {
/* 29 */     super(iFromCivID, iExpiresTurnID, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionClick() {
/* 34 */     InGame_Info.iCivID = this.fromCivID;
/* 35 */     InGame_Info.iCivID2 = Game.player.iCivID;
/*    */     
/* 37 */     Game.menuManager.rebuildInGame_Info(Game.lang.get("WeAreAtWar"), Game.getCiv(this.fromCivID).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/* 38 */     InGame_Info.imgID = Images.infoWar;
/*    */     
/* 40 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(this.fromCivID).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), DiplomacyManager.COLOR_WAR);
/*    */     
/* 42 */     Game.player.removeMessage(this.key);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void onAccept() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void onRefuse() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_Hover buildElementHover() {
/* 57 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 58 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 60 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("WeAreAtWar"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 61 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 62 */     nElements.add(new MenuElement_HoverElement(nData));
/* 63 */     nData.clear();
/*    */     
/* 65 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag("", Game.getCiv(this.fromCivID).getCivName(), this.fromCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 66 */     nElements.add(new MenuElement_HoverElement(nData));
/* 67 */     nData.clear();
/*    */     
/* 69 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 70 */     nElements.add(new MenuElement_HoverElement(nData));
/* 71 */     nData.clear();
/*    */     
/* 73 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(DiplomacyManager.getWarMessage(this.fromCivID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 74 */     nElements.add(new MenuElement_HoverElement(nData));
/* 75 */     nData.clear();
/*    */     
/* 77 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 78 */     nElements.add(new MenuElement_HoverElement(nData));
/* 79 */     nData.clear();
/*    */     
/* 81 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 82 */     nElements.add(new MenuElement_HoverElement(nData));
/* 83 */     nData.clear();
/*    */     
/* 85 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 86 */     nElements.add(new MenuElement_HoverElement(nData));
/* 87 */     nData.clear();
/*    */     
/* 89 */     return new MenuElement_Hover(nElements);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImageID() {
/* 94 */     return Images.war;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */