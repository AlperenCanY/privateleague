/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketAssets;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*    */ import aoc.kingdoms.lukasz.menusInGame.InGame;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class TextTop_ResourceMarket
/*    */   extends TextTop
/*    */ {
/*    */   public TextTop_ResourceMarket(int paramInt1, String paramString1, String paramString2, int paramInt2, int paramInt3) {
/* 21 */     super(paramInt1, paramString1, paramString2, paramInt2, paramInt3);
/* 22 */     setText("");
/* 23 */     setText2("");
/* 24 */     setWidthOfButton();
/*    */   }
/*    */   
/*    */   public String getTextToDraw() {
/* 28 */     return "";
/*    */   }
/*    */   
/*    */   public int getPosX() {
/*    */     try {
/* 33 */       MenuElement menuElement = Game.menuManager.getMenuElement(0, 1);
/* 34 */       if (menuElement != null) {
/* 35 */         return menuElement.getPosX() + menuElement.getWidth() + InGame.topStatsPadding;
/*    */       }
/* 37 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 40 */     return super.getPosX();
/*    */   }
/*    */   
/*    */   public int getSFX() {
/* 44 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 48 */     Game.menuManager.rebuildInGame_GoodsMarketResource();
/*    */   }
/*    */   
/*    */   public void actionElementPPM() {
/* 52 */     actionElement();
/*    */   }
/*    */   
/*    */   public boolean getIsActiveButton() {
/* 56 */     return Game.menuManager.getVisibleInGame_GoodsMarket();
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 60 */     return LeagueResourceMarketAssets.getMarketButtonImage();
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 64 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 65 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*    */     
/* 67 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG("Kaynak Pazari", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 68 */     arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(
/*    */           
/* 70 */           LeagueResourceMarketAssets.getMarketButtonImage(), CFG.PADDING, 0));
/* 71 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 72 */     arrayList1.clear();
/*    */     
/* 74 */     arrayList1.add(new MenuElement_HoverElement_Type_Text_Desc("Aylik petrol ve gelir teklifleri olustur, diger oyuncularin tekliflerini satin al.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 79 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 80 */     arrayList1.clear();
/*    */     
/* 82 */     this.menuElementHover = new MenuElement_Hover(arrayList);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_ResourceMarket.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */