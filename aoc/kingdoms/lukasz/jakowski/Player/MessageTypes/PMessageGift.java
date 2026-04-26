/*    */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menusInGame.DiplomacyMessage.InGame_MessageGift;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PMessageGift
/*    */   extends PMessage
/*    */ {
/*    */   public PMessageGift(int iFromCivID, int iExpiresTurnID, int iGold) {
/* 25 */     super(iFromCivID, iExpiresTurnID, iGold);
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionClick() {
/* 30 */     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 28 && InGame_MessageGift.key.equals(this.key)) {
/* 31 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*    */     } else {
/* 33 */       Game.menuManager.rebuildInGame_MessageGift(this.key);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void onAccept() {
/* 39 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(this.fromCivID).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onRefuse() {
/* 44 */     (Game.getCiv(Game.player.iCivID)).fGold -= this.iValue1;
/* 45 */     (Game.getCiv(this.fromCivID)).fGold += this.iValue1;
/*    */     
/* 47 */     int iClicks = (int)(Math.ceil((this.iValue1 / GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK)) * GameValues.diplomacy.DIPLOMACY_GIFT_REFUSE_MULTIPLE);
/*    */     
/* 49 */     (Game.getCiv(this.fromCivID)).diplomacy.setRelation(this.fromCivID, Game.player.iCivID, (Game.getCiv(this.fromCivID)).diplomacy.getRelation(Game.player.iCivID) - iClicks * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK);
/* 50 */     (Game.getCiv(Game.player.iCivID)).diplomacy.setRelation(Game.player.iCivID, this.fromCivID, (Game.getCiv(Game.player.iCivID)).diplomacy.getRelation(this.fromCivID) - iClicks * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK);
/*    */     
/* 52 */     ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(this.fromCivID).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuElement_Hover buildElementHover() {
/* 57 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 58 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 60 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AGiftFromCivA", Game.getCiv(this.fromCivID).getCivName()), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 61 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gift, CFG.PADDING, 0));
/* 62 */     nElements.add(new MenuElement_HoverElement(nData));
/* 63 */     nData.clear();
/*    */     
/* 65 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 66 */     nElements.add(new MenuElement_HoverElement(nData));
/* 67 */     nData.clear();
/*    */     
/* 69 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 70 */     nElements.add(new MenuElement_HoverElement(nData));
/* 71 */     nData.clear();
/*    */     
/* 73 */     return new MenuElement_Hover(nElements);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImageID() {
/* 78 */     return Images.gift;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageGift.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */