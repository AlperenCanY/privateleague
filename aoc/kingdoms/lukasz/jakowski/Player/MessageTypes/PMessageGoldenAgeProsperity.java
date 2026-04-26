/*    */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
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
/*    */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PMessageGoldenAgeProsperity
/*    */   extends PMessage
/*    */ {
/*    */   public PMessageGoldenAgeProsperity(int iFromCivID, int iExpiresTurnID) {
/* 25 */     super(iFromCivID, iExpiresTurnID, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionClick() {
/* 30 */     onRefuse();
/*    */     
/* 32 */     Game.player.removeMessage(this.key);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onAccept() {
/* 37 */     onRefuse();
/*    */   }
/*    */ 
/*    */   
/*    */   public void onRefuse() {
/* 42 */     InGame_Info.iCivID = Game.player.iCivID;
/* 43 */     InGame_Info.iCivID2 = Game.player.iCivID;
/*    */     
/* 45 */     Game.menuManager.rebuildInGame_Info(Game.lang.get("OurCivilizationIsInAGoldenAgeOf"), Game.lang.get("GAProsperity"));
/* 46 */     InGame_Info.imgID = Images.infoCrown;
/*    */     
/* 48 */     ProvinceDraw.addProvinceDot(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_GOLD);
/*    */   }
/*    */ 
/*    */   
/*    */   public MenuElement_Hover buildElementHover() {
/* 53 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 54 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */     
/* 56 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OurCivilizationIsInAGoldenAgeOf") + ": " + Game.lang.get("GAProsperity"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 57 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goldenGold, CFG.PADDING, 0));
/* 58 */     nElements.add(new MenuElement_HoverElement(nData));
/* 59 */     nData.clear();
/*    */     
/* 61 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_MONTHLY_INCOME[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity() - 1, GameValues.iGoldenAge_ProsperitySize - 1)], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 62 */     nElements.add(new MenuElement_HoverElement(nData));
/* 63 */     nData.clear();
/*    */     
/* 65 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", "+" + CFG.getPrecision2(GameValues.goldenAge.GA_PROSPERITY_INCOME_PRODUCTION[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity() - 1, GameValues.iGoldenAge_ProsperitySize - 1)], 10) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 66 */     nElements.add(new MenuElement_HoverElement(nData));
/* 67 */     nData.clear();
/*    */     
/* 69 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Duration") + ": ", "" + Game.lang.get("XDays", GameValues.goldenAge.GA_PROSPERITY_DURATION_DAYS[Math.min((Game.getCiv(Game.player.iCivID)).goldenAge.getGoldenAgeProsperity() - 1, GameValues.iGoldenAge_ProsperitySize - 1)]), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 70 */     nElements.add(new MenuElement_HoverElement(nData));
/* 71 */     nData.clear();
/*    */     
/* 73 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 74 */     nElements.add(new MenuElement_HoverElement(nData));
/* 75 */     nData.clear();
/*    */     
/* 77 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 78 */     nElements.add(new MenuElement_HoverElement(nData));
/* 79 */     nData.clear();
/*    */     
/* 81 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 82 */     nElements.add(new MenuElement_HoverElement(nData));
/* 83 */     nData.clear();
/*    */     
/* 85 */     return new MenuElement_Hover(nElements);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getImageID() {
/* 90 */     return Images.goldenGold;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageGoldenAgeProsperity.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */