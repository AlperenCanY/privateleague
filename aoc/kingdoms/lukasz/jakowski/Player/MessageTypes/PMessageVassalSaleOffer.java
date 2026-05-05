/*    */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.league.puppet.sale.DiplomacyOfferManager;
/*    */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleOffer;
/*    */ import aoc.kingdoms.lukasz.league.puppet.sale.VassalSaleService;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class PMessageVassalSaleOffer
/*    */   extends PMessage
/*    */ {
/*    */   public final int buyerCivID;
/*    */   public final int[] vassalCivIDs;
/*    */   public final float askedPrice;
/*    */   public final float suggestedPrice;
/*    */   public final float acceptanceScore;
/*    */   public final int acceptancePercent;
/*    */   
/*    */   public PMessageVassalSaleOffer(VassalSaleOffer paramVassalSaleOffer) {
/* 29 */     super(paramVassalSaleOffer.sellerCivID, paramVassalSaleOffer.createdTurnID + 8, (int)paramVassalSaleOffer.askedPrice);
/* 30 */     this.key = paramVassalSaleOffer.offerKey;
/* 31 */     this.buyerCivID = paramVassalSaleOffer.buyerCivID;
/* 32 */     this.vassalCivIDs = paramVassalSaleOffer.vassalCivIDs;
/* 33 */     this.askedPrice = paramVassalSaleOffer.askedPrice;
/* 34 */     this.suggestedPrice = paramVassalSaleOffer.suggestedPrice;
/* 35 */     this.acceptanceScore = paramVassalSaleOffer.acceptanceScore;
/* 36 */     this.acceptancePercent = paramVassalSaleOffer.acceptancePercent;
/*    */   }
/*    */   
/*    */   public void actionClick() {
/* 40 */     DiplomacyOfferManager.openMessage(this.key);
/*    */   }
/*    */   
/*    */   public MenuElement_Hover buildElementHover() {
/* 44 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 45 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*    */     
/* 47 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG("Vasal Satisi", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 48 */     arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/* 49 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 50 */     arrayList1.clear();
/*    */     
/* 52 */     arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus("Satici", Game.getCiv(this.fromCivID).getCivName(), Images.diplomacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 53 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 54 */     arrayList1.clear();
/*    */     
/* 56 */     arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus("Vasal Paketi", VassalSaleService.getOfferVassalSummary(this.vassalCivIDs), Images.vassal, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 57 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 58 */     arrayList1.clear();
/*    */     
/* 60 */     arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus("Fiyat", CFG.getPrecision2(this.askedPrice, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 61 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 62 */     arrayList1.clear();
/*    */     
/* 64 */     arrayList1.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires"), Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 65 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 66 */     arrayList1.clear();
/*    */     
/* 68 */     return new MenuElement_Hover(arrayList);
/*    */   }
/*    */   
/*    */   public int getImageID() {
/* 72 */     return Images.vassal;
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageVassalSaleOffer.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */