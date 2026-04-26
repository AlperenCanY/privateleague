/*    */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PMessage_ChooseRivals
/*    */   extends PMessage
/*    */ {
/*    */   public PMessage_ChooseRivals(int iFromCivID, int iExpiresTurnID) {
/* 24 */     super(iFromCivID, iExpiresTurnID, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionClick() {
/* 29 */     InGame_Civ.actionRivals();
/*    */     
/* 31 */     ProvinceDraw.addProvinceDot(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_GOLD);
/*    */     
/* 33 */     Game.player.removeMessage(this.key);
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
/* 48 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 49 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 51 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ChooseYourRivals"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 52 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rivals, CFG.PADDING, 0));
/* 53 */     nElements.add(new MenuElement_HoverElement(nData));
/* 54 */     nData.clear();
/*    */     
/* 56 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 57 */     nElements.add(new MenuElement_HoverElement(nData));
/* 58 */     nData.clear();
/*    */     
/* 60 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 61 */     nElements.add(new MenuElement_HoverElement(nData));
/* 62 */     nData.clear();
/*    */     
/* 64 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 65 */     nElements.add(new MenuElement_HoverElement(nData));
/* 66 */     nData.clear();
/*    */     
/* 68 */     return new MenuElement_Hover(nElements);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImageID() {
/* 73 */     return Images.rivals;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessage_ChooseRivals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */