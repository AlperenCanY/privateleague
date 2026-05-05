/*    */ package aoc.kingdoms.lukasz.league.puppet;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_VassalAnnexConfirm;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class LeagueVassalAnnexButton
/*    */   extends ButtonDiplomacy {
/*    */   public LeagueVassalAnnexButton(String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 21 */     super(paramString, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5);
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 25 */     if (!LeagueVassalManager.isPlayersPuppet(InGame_Civ.iActiveCivID)) {
/* 26 */       Game.menuManager.addToast_Error("Bu ulke senin puppetin degil.");
/*    */       return;
/*    */     } 
/* 29 */     LeagueVassalActionMenu.open((Menu)new InGame_Civ_VassalAnnexConfirm(), "Vasal ilhaki acilamadi.");
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 33 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 34 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*    */     
/* 36 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG("Vasal Ilhaki", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 37 */     arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.imageID, CFG.PADDING, 0));
/* 38 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 39 */     arrayList1.clear();
/*    */     
/* 41 */     arrayList1.add(new MenuElement_HoverElement_Type_Text("Puppet devleti tek onayla dogrudan kendi ulkene katarsin.", CFG.FONT_REGULAR_SMALL));
/* 42 */     arrayList.add(new MenuElement_HoverElement(arrayList1, false));
/* 43 */     arrayList1.clear();
/*    */     
/* 45 */     this.menuElementHover = new MenuElement_Hover(arrayList);
/*    */   }
/*    */   
/*    */   public int getSFX() {
/* 49 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\LeagueVassalAnnexButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */