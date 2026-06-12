/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketAssets;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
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
/* 20 */     super(paramInt1, paramString1, paramString2, paramInt2, paramInt3);
/* 21 */     setText("");
/* 22 */     setText2("");
/* 23 */     setWidthOfButton();
/*    */   }
/*    */   
/*    */   public String getTextToDraw() {
/* 27 */     return "";
/*    */   }
/*    */   
/*    */   public int getPosX() {
/* 31 */     return Game.menuManager.getMenuElement(0, 1).getPosX() + Game.menuManager
/* 32 */       .getMenuElement(0, 1).getWidth() + InGame.topStatsPadding;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getSFX() {
/* 37 */     return SoundsManager.SOUND_CLICK_TOP;
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 41 */     Game.menuManager.rebuildInGame_GoodsMarketResource();
/*    */   }
/*    */   
/*    */   public void actionElementPPM() {
/* 45 */     actionElement();
/*    */   }
/*    */   
/*    */   public boolean getIsActiveButton() {
/* 49 */     return Game.menuManager.getVisibleInGame_GoodsMarket();
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 53 */     return LeagueResourceMarketAssets.getMarketButtonImage();
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 57 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 58 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*    */     
/* 60 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG("Kaynak Pazari", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 61 */     arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(
/*    */           
/* 63 */           LeagueResourceMarketAssets.getMarketButtonImage(), CFG.PADDING, 0));
/* 64 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 65 */     arrayList1.clear();
/*    */     
/* 67 */     arrayList1.add(new MenuElement_HoverElement_Type_Text_Desc("Aylik petrol ve gelir teklifleri olustur, diger oyuncularin tekliflerini satin al.", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 72 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 73 */     arrayList1.clear();
/*    */     
/* 75 */     this.menuElementHover = new MenuElement_Hover(arrayList);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextTop_ResourceMarket.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */