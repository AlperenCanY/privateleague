/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.Event;
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Mission;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Court_Missions
/*     */   extends Menu
/*     */ {
/*     */   public InGame_Court_Missions() {
/*  38 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  40 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  42 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  45 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  46 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  48 */     int buttonX = paddingLeft;
/*  49 */     int buttonYPadding = CFG.PADDING;
/*  50 */     int buttonY = CFG.PADDING;
/*     */     
/*  52 */     int iCivID = Game.player.iCivID;
/*  53 */     int tAddedMissions = 0;
/*     */     
/*  55 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get(GameValues.court.COUNCIL_NAME), Images.council, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  58 */             InGame_Court.iActiveCivID = Game.player.iCivID;
/*  59 */             Game.menuManager.rebuildInGame_Court();
/*  60 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  62 */             InGame_Court.lTime = 0L;
/*     */             
/*  64 */             Game.setRegroupArmyMode(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  69 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  70 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  72 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(GameValues.court.COUNCIL_NAME), Colors.HOVER_GOLD));
/*  73 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/*  74 */             nElements.add(new MenuElement_HoverElement(nData));
/*  75 */             nData.clear();
/*     */             
/*  77 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/*  82 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/*  85 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  87 */     menuElements.add(new ButtonCurrentSituation(Game.lang.get("GoldenAge"), Images.goldenGold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT4, ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 4, true)
/*     */         {
/*     */           public void actionElement() {
/*  90 */             InGame_CourtOptions.disableAllViews();
/*     */             
/*  92 */             Game.menuManager.rebuildInGame_CourtGoldenAges();
/*  93 */             Game.menuManager.setVisibleInGame_Court(true);
/*     */             
/*  95 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 100 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 101 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 103 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("GoldenAge"), Colors.HOVER_GOLD));
/* 104 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goldenGold, CFG.PADDING, 0));
/* 105 */             nElements.add(new MenuElement_HoverElement(nData));
/* 106 */             nData.clear();
/*     */             
/* 108 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 113 */             return SoundsManager.getClickSound_CivOptions();
/*     */           }
/*     */         });
/* 116 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 118 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Missions") + ": " + Game.getCiv(Game.player.iCivID).getCivName(), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 119 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */ 
/*     */     
/* 122 */     menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.lang.get("Missions") + ": " + Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT, Game.player.iCivID)
/*     */         {
/*     */           public void actionElement() {
/* 125 */             Game.menuManager.rebuildInGame_MissionTree(false, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 130 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 131 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 133 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Missions") + ": " + Game.getCiv(Game.player.iCivID).getCivName(), Colors.HOVER_GOLD));
/* 134 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.missions, CFG.PADDING, 0));
/* 135 */             nElements.add(new MenuElement_HoverElement(nData));
/* 136 */             nData.clear();
/*     */             
/* 138 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/* 141 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 143 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Events"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 144 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     int i;
/* 146 */     for (i = 0; i < EventsManager.iEventsSize; i++) {
/* 147 */       if (((Event)EventsManager.events.get(i)).show_in_missions && 
/* 148 */         !(Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.events.get(i)).id)) {
/* 149 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.events.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 0, i, ((Event)EventsManager.events.get(i)).mission_image));
/*     */         
/* 151 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 152 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 157 */     for (i = 0; i < EventsManager.iEventsScenarioSize; i++) {
/* 158 */       if (((Event)EventsManager.eventsScenario.get(i)).show_in_missions && 
/* 159 */         !(Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.eventsScenario.get(i)).id)) {
/* 160 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.eventsScenario.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 3, i, ((Event)EventsManager.eventsScenario.get(i)).mission_image));
/*     */         
/* 162 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 163 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 168 */     if (tAddedMissions == 0) {
/* 169 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 170 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 173 */     tAddedMissions = 0;
/*     */     
/* 175 */     menuElements.add(new Text_Title_v2Center(Game.lang.get("Completed"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 176 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 178 */     for (i = 0; i < EventsManager.iEventsSize; i++) {
/* 179 */       if (((Event)EventsManager.events.get(i)).show_in_missions && 
/* 180 */         (Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.events.get(i)).id)) {
/* 181 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.events.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 0, i, ((Event)EventsManager.events.get(i)).mission_image));
/*     */         
/* 183 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 184 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 189 */     for (i = 0; i < EventsManager.iEventsScenarioSize; i++) {
/* 190 */       if (((Event)EventsManager.eventsScenario.get(i)).show_in_missions && 
/* 191 */         (Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.eventsScenario.get(i)).id)) {
/* 192 */         menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.eventsScenario.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 3, i, ((Event)EventsManager.eventsScenario.get(i)).mission_image));
/*     */         
/* 194 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 195 */         tAddedMissions++;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 200 */     if (tAddedMissions == 0) {
/* 201 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 202 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 205 */     if (GameValues.events.SHOW_EVENTS_IN_MISSION_MENU) {
/* 206 */       tAddedMissions = 0;
/*     */       
/* 208 */       menuElements.add(new Text_Title_v2Center(Game.lang.get("Events"), -1, CFG.FONT_BOLD, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 209 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/* 211 */       for (i = 0; i < EventsManager.iEventsSize; i++) {
/* 212 */         if (!((Event)EventsManager.events.get(i)).show_in_missions && 
/* 213 */           !(Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.events.get(i)).id)) {
/* 214 */           menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.events.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 0, i, ((Event)EventsManager.events.get(i)).mission_image));
/*     */           
/* 216 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 217 */           tAddedMissions++;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 222 */       for (i = 0; i < EventsManager.iEventsScenarioSize; i++) {
/* 223 */         if (!((Event)EventsManager.eventsScenario.get(i)).show_in_missions && 
/* 224 */           !(Game.getCiv(iCivID)).eventsDataVariables.hasVariable(((Event)EventsManager.eventsScenario.get(i)).id)) {
/* 225 */           menuElements.add(new Text_StaticBG_Mission("" + Game.lang.get(((Event)EventsManager.eventsScenario.get(i)).title), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 4, paddingLeft, buttonY, menuWidth - paddingLeft * 2, 3, i, ((Event)EventsManager.eventsScenario.get(i)).mission_image));
/*     */           
/* 227 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/* 228 */           tAddedMissions++;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 233 */       if (tAddedMissions == 0) {
/* 234 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 235 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 239 */     menuY += InGame_CourtOptions.menuH;
/* 240 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 242 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 244 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 246 */     this.drawScrollPositionAlways = false;
/*     */     
/* 248 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("Events"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 253 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 254 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 257 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 258 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 259 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 261 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 266 */     super.setVisible(visible);
/* 267 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 268 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 273 */     super.onHovered();
/* 274 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Missions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */