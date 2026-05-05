/*    */ package aoc.kingdoms.lukasz.league.canals;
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
/*    */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanals;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class LeagueStrategicCanalsButton
/*    */   extends ButtonDiplomacy {
/*    */   public LeagueStrategicCanalsButton(String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 20 */     super(paramString, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5);
/* 21 */     setClickable(StrategicCanalManager.hasControlledCanal(Game.player.iCivID));
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 25 */     if (!StrategicCanalManager.hasControlledCanal(Game.player.iCivID)) {
/* 26 */       Game.menuManager.addToast_Error("Kontrol ettigin stratejik kanal yok.");
/*    */       return;
/*    */     } 
/* 29 */     StrategicCanalPopup.open((Menu)new InGame_StrategicCanals());
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 33 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 34 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/* 35 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG("Stratejik Kanallar", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 36 */     arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.imageID, CFG.PADDING, 0));
/* 37 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 38 */     arrayList1.clear();
/* 39 */     arrayList1.add(new MenuElement_HoverElement_Type_Text("Suveys ve Panama gibi kanallar uzerindeki kontrolunu, gelirlerini ve kararlarini buradan yonetirsin.", CFG.FONT_REGULAR_SMALL));
/* 40 */     arrayList.add(new MenuElement_HoverElement(arrayList1, false));
/* 41 */     arrayList1.clear();
/* 42 */     this.menuElementHover = new MenuElement_Hover(arrayList);
/*    */   }
/*    */   
/*    */   public int getSFX() {
/* 46 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\LeagueStrategicCanalsButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */