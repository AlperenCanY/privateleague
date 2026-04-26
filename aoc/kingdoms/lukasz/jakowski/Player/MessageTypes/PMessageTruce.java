/*     */ package aoc.kingdoms.lukasz.jakowski.Player.MessageTypes;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.PeaceTreaty;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PMessageTruce
/*     */   extends PMessage
/*     */ {
/*     */   public PeaceTreaty peaceTreaty;
/*     */   
/*     */   public PMessageTruce(int iFromCivID, int iExpiresTurnID, PeaceTreaty peaceTreaty) {
/*  29 */     super(iFromCivID, iExpiresTurnID, 0);
/*     */     
/*  31 */     this.peaceTreaty = peaceTreaty;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionClick() {
/*  36 */     InGame_Info.iCivID = this.fromCivID;
/*  37 */     InGame_Info.iCivID2 = Game.player.iCivID;
/*     */     
/*  39 */     Game.menuManager.rebuildInGame_Info(Game.lang.get("PeaceTreaty"), Game.getCiv(this.fromCivID).getCivName());
/*  40 */     InGame_Info.imgID = Images.infoDiplomacy;
/*     */     
/*  42 */     ProvinceDraw.addProvinceDot(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_GOLD);
/*     */     
/*  44 */     Game.player.removeMessage(this.key);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onAccept() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void onRefuse() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public MenuElement_Hover buildElementHover() {
/*  59 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  60 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  62 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("PeaceTreaty") + ": " + Game.getCiv(this.fromCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  63 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.truce, CFG.PADDING, 0));
/*  64 */     nElements.add(new MenuElement_HoverElement(nData));
/*  65 */     nData.clear();
/*     */     
/*  67 */     if (this.peaceTreaty.demandVassalization) {
/*  68 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DemandVassalization"), "", Images.vassal, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  69 */       nElements.add(new MenuElement_HoverElement(nData));
/*  70 */       nData.clear();
/*     */     } 
/*     */     
/*  73 */     if (this.peaceTreaty.lProvinces.size() > 0) {
/*  74 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", "" + CFG.getNumberWithSpaces("" + this.peaceTreaty.lProvinces.size()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  75 */       nElements.add(new MenuElement_HoverElement(nData));
/*  76 */       nData.clear();
/*     */     } 
/*     */     
/*  79 */     if (this.peaceTreaty.demandReligionConversion) {
/*  80 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DemandReligionConversion"), "", Images.religion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  81 */       nElements.add(new MenuElement_HoverElement(nData));
/*  82 */       nData.clear();
/*     */     } 
/*     */     
/*  85 */     if (this.peaceTreaty.demandGovernmentChange) {
/*  86 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GovernmentChanger"), "", Images.government, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  87 */       nElements.add(new MenuElement_HoverElement(nData));
/*  88 */       nData.clear();
/*     */     } 
/*     */     
/*  91 */     if (this.peaceTreaty.demandWarReparations) {
/*  92 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WarReparations"), "", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  93 */       nElements.add(new MenuElement_HoverElement(nData));
/*  94 */       nData.clear();
/*     */     } 
/*     */     
/*  97 */     if (this.peaceTreaty.demandMilitaryAccess) {
/*  98 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DemandMilitaryAccess"), "", Images.militaryAccess, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  99 */       nElements.add(new MenuElement_HoverElement(nData));
/* 100 */       nData.clear();
/*     */     } 
/*     */     
/* 103 */     if (this.peaceTreaty.demandHumiliate) {
/* 104 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Humiliate"), "", Images.insult, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 105 */       nElements.add(new MenuElement_HoverElement(nData));
/* 106 */       nData.clear();
/*     */     } 
/*     */     
/* 109 */     if (this.peaceTreaty.demandGold > 0) {
/* 110 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", "" + CFG.getPrecision2(this.peaceTreaty.getGold_PerDemand(), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 111 */       nElements.add(new MenuElement_HoverElement(nData));
/* 112 */       nData.clear();
/*     */     } 
/*     */     
/* 115 */     if (this.peaceTreaty.lSubjectTransfer.size() > 0) {
/* 116 */       for (int i = 0; i < this.peaceTreaty.lSubjectTransfer.size(); i++) {
/* 117 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DemandSubjectTransfer") + ": ", "" + Game.getCiv(((Integer)this.peaceTreaty.lSubjectTransfer.get(i)).intValue()).getCivName(), Images.vassal, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 118 */         nElements.add(new MenuElement_HoverElement(nData));
/* 119 */         nData.clear();
/*     */       } 
/*     */     }
/*     */     
/* 123 */     if (this.peaceTreaty.lLiberateCiv.size() > 0) {
/* 124 */       for (int i = 0; i < this.peaceTreaty.lLiberateCiv.size(); i++) {
/* 125 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LiberateCivilization") + ": ", "" + Game.getCiv(((Integer)this.peaceTreaty.lLiberateCiv.get(i)).intValue()).getCivName(), Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 126 */         nElements.add(new MenuElement_HoverElement(nData));
/* 127 */         nData.clear();
/*     */       } 
/*     */     }
/*     */     
/* 131 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 132 */     nElements.add(new MenuElement_HoverElement(nData));
/* 133 */     nData.clear();
/*     */     
/* 135 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Message"), "", Images.message, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 136 */     nElements.add(new MenuElement_HoverElement(nData));
/* 137 */     nData.clear();
/*     */     
/* 139 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Expires") + ": ", "" + Game_Calendar.getDate_ByTurnID(this.expiresTurnID), Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 140 */     nElements.add(new MenuElement_HoverElement(nData));
/* 141 */     nData.clear();
/*     */     
/* 143 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getImageID() {
/* 148 */     return Images.truceExpired;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\MessageTypes\PMessageTruce.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */