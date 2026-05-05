/*    */ package aoc.kingdoms.lukasz.league.puppet;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
/*    */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class LeagueVassalSellButton
/*    */   extends ButtonDiplomacy
/*    */ {
/*    */   public LeagueVassalSellButton(String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 22 */     super(paramString, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5);
/* 23 */     setClickable(VassalSaleService.hasSellableVassals(Game.player.iCivID));
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 27 */     if (!VassalSaleService.hasSellableVassals(Game.player.iCivID)) {
/* 28 */       Game.menuManager.addToast_Error("Satilabilir aktif vasalin yok.");
/*    */       return;
/*    */     } 
/* 31 */     if (!VassalSaleService.isValidBuyer(Game.player.iCivID, InGame_Civ.iActiveCivID)) {
/* 32 */       Game.menuManager.addToast_Error("Bu ulke su an alici olamaz.");
/*    */       return;
/*    */     } 
/* 35 */     DiplomacyOfferManager.openBuyerOffer(InGame_Civ.iActiveCivID);
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 39 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 40 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*    */     
/* 42 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG("Vasal Satma", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 43 */     arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.imageID, CFG.PADDING, 0));
/* 44 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 45 */     arrayList1.clear();
/*    */     
/* 47 */     arrayList1.add(new MenuElement_HoverElement_Type_Text("Secili ulkeye, sahip oldugun aktif vasallardan birini para karsiliginda teklif edersin.", CFG.FONT_REGULAR_SMALL));
/* 48 */     arrayList.add(new MenuElement_HoverElement(arrayList1, false));
/* 49 */     arrayList1.clear();
/*    */     
/* 51 */     this.menuElementHover = new MenuElement_Hover(arrayList);
/*    */   }
/*    */   
/*    */   public int getSFX() {
/* 55 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\LeagueVassalSellButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */