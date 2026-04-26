/*     */ package aoc.kingdoms.lukasz.menusInGame.Court.World;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.Diplomacy;
/*     */ import aoc.kingdoms.lukasz.map.map.Map_Data;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_AllianceSpecial;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_TitleSpecial_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.AllianceSpecial.InGame_AllianceSpecial;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class InGame_Court_WorldAlliances
/*     */   extends Menu {
/*     */   public InGame_Court_WorldAlliances() {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*  49 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*  51 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  54 */     int menuX = CFG.PADDING * 2 + InGame_CourtOptions2.getMenuWidth();
/*  55 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  57 */     int buttonYPadding = CFG.PADDING * 2;
/*  58 */     int buttonX = paddingLeft;
/*  59 */     int buttonY = CFG.PADDING;
/*     */     
/*  61 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  64 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  65 */             Game.menuManager.rebuildInGame_Court();
/*  66 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  68 */             InGame_Court.lTime = 0L;
/*     */             
/*  70 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  75 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  76 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  78 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  79 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  80 */             nElements.add(new MenuElement_HoverElement(nData));
/*  81 */             nData.clear();
/*     */             
/*  83 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  88 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/*  91 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  93 */     int maxWidth = ImageManager.getImage(Images.alliance).getWidth() + CFG.PADDING * 4;
/*     */     
/*  95 */     int tempTitlePaddingY = CFG.PADDING;
/*  96 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  97 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */     
/*  99 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Alliances"), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*     */     
/* 101 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 103 */     int tElements = menuElements.size();
/*     */     
/* 105 */     int allianceTitle = ButtonFlag_AllianceSpecial.getButtonHeight() - ButtonFlag_Diplomacy.getButtonHeight() - CFG.PADDING;
/*     */     int i;
/* 107 */     for (i = 0; i < Game.alliancesSpecialSize; i++) {
/* 108 */       buttonY += CFG.PADDING * 2;
/*     */       
/* 110 */       menuElements.add(new ButtonFlag_AllianceSpecial(i, paddingLeft2, buttonY)
/*     */           {
/*     */             public void actionElement() {
/* 113 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 35 && InGame_AllianceSpecial.allianceID == getCurrent()) {
/* 114 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/* 116 */                 Game.menuManager.hideCourtCiv();
/* 117 */                 Game.menuManager.rebuildInGame_AllianceSpecial(getCurrent());
/*     */               } 
/*     */             }
/*     */           });
/*     */       
/* 122 */       menuElements.add(new Text_StaticBG_TitleSpecial_ID(Game.lang.get(((Alliance)Game.alliancesSpecial.get(i)).Name_Alliance), CFG.FONT_REGULAR, -1, paddingLeft2 + ButtonFlag_AllianceSpecial.getButtonWidth() + CFG.PADDING * 2, buttonY, menuWidth - paddingLeft2 * 2 + ButtonFlag_AllianceSpecial.getButtonWidth() + CFG.PADDING * 2, allianceTitle, i)
/*     */           {
/*     */             public void actionElement() {
/* 125 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 35 && InGame_AllianceSpecial.allianceID == getCurrent()) {
/* 126 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/* 128 */                 Game.menuManager.hideCourtCiv();
/* 129 */                 Game.menuManager.rebuildInGame_AllianceSpecial(getCurrent());
/*     */               } 
/*     */             }
/*     */           });
/*     */       
/* 134 */       menuElements.add(new ButtonFlag_Diplomacy(((Alliance)Game.alliancesSpecial.get(i)).iLeaderCivID, paddingLeft2 + CFG.PADDING + ButtonFlag_AllianceSpecial.getButtonWidth() + CFG.PADDING, buttonY + allianceTitle + CFG.PADDING, true));
/*     */       
/* 136 */       menuElements.add(new Text_Static_ID(((Alliance)Game.alliancesSpecial.get(i)).iLeaderCivID, Game.getCiv(((Alliance)Game.alliancesSpecial.get(i)).iLeaderCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft2 + 
/* 137 */             ButtonFlag_AllianceSpecial.getButtonWidth() + CFG.PADDING * 2 + ButtonFlag_Diplomacy.getButtonWidth(), buttonY + allianceTitle + CFG.PADDING, menuWidth - paddingLeft2 * 2 + 
/*     */             
/* 139 */             ButtonFlag_AllianceSpecial.getButtonWidth() + CFG.PADDING * 2 + ButtonFlag_Diplomacy.getButtonWidth(), 
/* 140 */             ButtonFlag_Diplomacy.getButtonHeight()));
/*     */       
/* 142 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - CFG.PADDING * 2, menuWidth - paddingLeft * 2, ButtonFlag_AllianceSpecial.getButtonHeight() + CFG.PADDING * 4));
/*     */       
/* 144 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() - CFG.PADDING;
/*     */     } 
/*     */     
/* 147 */     for (i = 1; i < Game.getCivsSize(); i++) {
/* 148 */       if ((Game.getCiv(i)).diplomacy.alliance.size() > 0) {
/* 149 */         for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Iterable<Map.Entry<Integer, Diplomacy.DiplomacyData>>)(Game.getCiv(i)).diplomacy.alliance.entrySet()) {
/* 150 */           if (((Integer)entry.getKey()).intValue() > i) {
/* 151 */             menuElements.add(new ButtonFlag_Diplomacy(i, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/* 152 */             menuElements.add(new ButtonFlag_Diplomacy(((Diplomacy.DiplomacyData)entry.getValue()).iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */             
/* 154 */             menuElements.add(new Text_Static_ID(((Diplomacy.DiplomacyData)entry.getValue()).iCivID, Game.getCiv(((Diplomacy.DiplomacyData)entry.getValue()).iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/* 155 */             menuElements.add(new Text_Static_ID(i, Game.getCiv(i).getCivName(), CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */             
/* 157 */             menuElements.add(new TextIcon_Diplomacy(Images.alliance, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */                 {
/*     */                   public Color getColorBar() {
/* 160 */                     return Colors.COLOR_GRADIENT_OVER_BLUE;
/*     */                   }
/*     */                 });
/* 163 */             buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 169 */     if (tElements == menuElements.size()) {
/* 170 */       menuElements.add(new Text_StaticBG(Game.lang.get("None") + ".", CFG.FONT_REGULAR_SMALL, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, ImageManager.getImage(Images.generalFrameBattle).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 171 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 174 */     menuY += InGame_CourtOptions.menuH;
/* 175 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 177 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 179 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 181 */     this.drawScrollPositionAlways = false;
/*     */     
/* 183 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get(((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.Name));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 188 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 189 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 192 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 193 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 194 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 196 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 201 */     super.setVisible(visible);
/* 202 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 203 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 208 */     super.onHovered();
/* 209 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\World\InGame_Court_WorldAlliances.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */