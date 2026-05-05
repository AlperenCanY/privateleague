/*    */ package aoc.kingdoms.lukasz.league.puppet;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ 
/*    */ public class LeaguePuppetControlsButton
/*    */   extends ButtonDiplomacy
/*    */ {
/*    */   public LeaguePuppetControlsButton(String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 22 */     super(paramString, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5);
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 26 */     LeaguePuppetControlsMenu.open();
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 30 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 31 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*    */     
/* 33 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG("Puppet Kontrolleri", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 34 */     arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.imageID, CFG.PADDING, 0));
/* 35 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 36 */     arrayList1.clear();
/*    */     
/* 38 */     arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(
/* 39 */           Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), "", InGame_Civ.iActiveCivID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 46 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 47 */     arrayList1.clear();
/*    */     
/* 49 */     arrayList1.add(new MenuElement_HoverElement_Type_Text("Bu panelden puppet ulkenin petrolunu kendi ulkene aktarabilirsin.", CFG.FONT_REGULAR_SMALL));
/*    */ 
/*    */     
/* 52 */     arrayList.add(new MenuElement_HoverElement(arrayList1, false));
/* 53 */     arrayList1.clear();
/*    */     
/* 55 */     this.menuElementHover = new MenuElement_Hover(arrayList);
/*    */   }
/*    */   
/*    */   public int getSFX() {
/* 59 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\LeaguePuppetControlsButton.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */