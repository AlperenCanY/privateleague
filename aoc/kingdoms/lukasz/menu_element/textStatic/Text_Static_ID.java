/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class Text_Static_ID
/*    */   extends Text_Static
/*    */ {
/*    */   public int iCivID;
/*    */   
/*    */   public Text_Static_ID(int iCivID, String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/* 24 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight);
/*    */     
/* 26 */     this.iCivID = iCivID;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 31 */     return this.iCivID;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/*    */     try {
/* 38 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 39 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */       
/* 41 */       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, Game.lang.get("Provinces") + ": " + CFG.getNumberWithSpaces("" + Game.getCiv(this.iCivID).getNumOfProvinces())));
/* 42 */       nElements.add(new MenuElement_HoverElement(nData));
/* 43 */       nData.clear();
/*    */       
/* 45 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(this.iCivID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 46 */       nElements.add(new MenuElement_HoverElement(nData));
/* 47 */       nData.clear();
/*    */       
/* 49 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getCiv(this.iCivID).getEconomyTotal(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 50 */       nElements.add(new MenuElement_HoverElement(nData));
/* 51 */       nData.clear();
/*    */       
/* 53 */       this.menuElementHover = new MenuElement_Hover(nElements);
/* 54 */     } catch (Exception ex) {
/* 55 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionElement() {
/*    */     try {
/* 62 */       if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(this.iCivID).getCapitalProvinceID()).getCivID() == this.iCivID) {
/* 63 */         Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*    */         
/* 65 */         Game.setActiveProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/* 66 */         ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*    */       } 
/* 68 */     } catch (Exception ex) {
/* 69 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Static_ID.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */