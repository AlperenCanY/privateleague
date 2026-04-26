/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_JoinWar;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Intervene extends Menu {
/*     */   public static final int ANIMATION_TIME = 60;
/*  48 */   public static long lTime = 0L;
/*     */   
/*  50 */   public static int iCivID = 0;
/*  51 */   public static int iCivID2 = 0;
/*     */   
/*  53 */   public static String warKey = "";
/*     */   
/*     */   public InGame_Intervene(int nCivID, int nCivID2) {
/*  56 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  58 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  59 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  61 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  63 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  65 */     int buttonYPadding = CFG.PADDING * 2;
/*  66 */     int buttonY = CFG.PADDING;
/*  67 */     int buttonX = paddingLeft;
/*     */     
/*  69 */     iCivID = nCivID;
/*  70 */     iCivID2 = nCivID2;
/*     */     
/*  72 */     int maxWidth = ImageManager.getImage(Images.interveneBig).getWidth() + CFG.PADDING * 4;
/*     */     
/*  74 */     int tempTitlePaddingY = CFG.PADDING;
/*  75 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  76 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */ 
/*     */     
/*  79 */     menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  80 */     menuElements.add(new ButtonFlag_Diplomacy(iCivID2, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/*  82 */     menuElements.add(new Text_Static_ID(iCivID2, Game.getCiv(iCivID2).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/*  85 */             return Colors.getColorNegative(isActive, getIsHovered());
/*     */           }
/*     */         });
/*  88 */     menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH)
/*     */         {
/*     */         
/*     */         });
/*     */ 
/*     */ 
/*     */     
/*  95 */     menuElements.add(new TextIcon_Diplomacy(Images.interveneBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public Color getColorBar() {
/*  98 */             return DiplomacyManager.COLOR_WAR;
/*     */           }
/*     */         });
/* 101 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 103 */     int buttonW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/* 104 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/* 106 */     menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, buttonW, buttonH, Game.player.iCivID)
/*     */         {
/*     */           public void actionElement() {
/* 109 */             if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID() == getCurrent()) {
/* 110 */               Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */               
/* 112 */               Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 113 */               ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 119 */             this.menuElementHover = CivilizationRanking.getHover_CivilizationRanking(getCurrent(), false, false);
/*     */           }
/*     */         });
/* 122 */     menuElements.add(new Text_StaticBG("---", CFG.FONT_REGULAR, -1, paddingLeft + buttonW + CFG.PADDING, buttonY, buttonW, buttonH));
/* 123 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 127 */     paddingLeft += CFG.PADDING;
/*     */     
/* 129 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 132 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 135 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("JoinAWar"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.war)
/*     */         {
/*     */           public void actionElement() {
/* 138 */             InGame_Intervene.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 143 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 144 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 146 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("JoinAWar"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 147 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 148 */             nElements.add(new MenuElement_HoverElement(nData));
/* 149 */             nData.clear();
/*     */             
/* 151 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.lang.get("JoinAWarAgainst") + ": ", Game.getCiv(InGame_Intervene.iCivID2).getCivName(), InGame_Intervene.iCivID2, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 152 */             nElements.add(new MenuElement_HoverElement(nData));
/* 153 */             nData.clear();
/*     */             
/* 155 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 156 */             nElements.add(new MenuElement_HoverElement(nData));
/* 157 */             nData.clear();
/*     */             
/* 159 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Opinion") + ": ", "+" + CFG.getPrecision2(GameValues.diplomacy.INTERVENE_IN_WAR_IMPROVE_RELATIONS_VALUE, 10), Images.relationsUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 160 */             nElements.add(new MenuElement_HoverElement(nData));
/* 161 */             nData.clear();
/*     */             
/* 163 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 168 */             return SoundsManager.DIPLOMACY_CLICK;
/*     */           }
/*     */         });
/* 171 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 173 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 175 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 177 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("InterveneInWar"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 180 */             return InGame_Intervene.lTime;
/*     */           }
/* 182 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 187 */     DiplomacyManager.updateInAnimation();
/* 188 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 189 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 192 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 193 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 194 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 200 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 205 */     super.setVisible(visible);
/* 206 */     lTime = CFG.currentTimeMillis;
/* 207 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static final void confirm() {
/*     */     try {
/* 212 */       boolean asAggressor = false;
/*     */       
/* 214 */       if (((War)WarManager.lWars.get(warKey)).isAggressor(iCivID)) {
/* 215 */         ((War)WarManager.lWars.get(warKey)).addAggressor(Game.player.iCivID);
/* 216 */         rebuildWar();
/*     */         
/* 218 */         asAggressor = true;
/*     */         
/* 220 */         DiplomacyManager.addMilitaryAccess(Game.player.iCivID, ((WarCivilization)((War)WarManager.lWars.get(warKey)).lAggressors.get(0)).iCivID);
/*     */       }
/* 222 */       else if (((War)WarManager.lWars.get(warKey)).isDefender(iCivID)) {
/* 223 */         ((War)WarManager.lWars.get(warKey)).addDefender(Game.player.iCivID);
/* 224 */         rebuildWar();
/*     */         
/* 226 */         asAggressor = false;
/*     */         
/* 228 */         DiplomacyManager.addMilitaryAccess(Game.player.iCivID, ((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(0)).iCivID);
/*     */       } 
/*     */       
/* 231 */       if (SteamMultiManager.isHost()) {
/* 232 */         M_JoinWar.serializeCommand(((WarCivilization)((War)WarManager.lWars.get(warKey)).lAggressors.get(0)).iCivID, ((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(0)).iCivID, asAggressor, Game.player.iCivID);
/*     */       } else {
/*     */         
/* 235 */         M_JoinWar.serializeRequest(((WarCivilization)((War)WarManager.lWars.get(warKey)).lAggressors.get(0)).iCivID, ((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(0)).iCivID, asAggressor, Game.player.iCivID);
/*     */         
/*     */         return;
/*     */       } 
/* 239 */       (Game.getCiv(iCivID)).diplomacy.setRelation(iCivID, Game.player.iCivID, GameValues.diplomacy.INTERVENE_IN_WAR_IMPROVE_RELATIONS_VALUE);
/* 240 */       (Game.getCiv(Game.player.iCivID)).diplomacy.setRelation(Game.player.iCivID, iCivID, GameValues.diplomacy.INTERVENE_IN_WAR_IMPROVE_RELATIONS_VALUE);
/* 241 */     } catch (Exception ex) {
/* 242 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 245 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */   
/*     */   public static void rebuildWar() {
/* 249 */     InGame_Info.iCivID = Game.player.iCivID;
/* 250 */     InGame_Info.iCivID2 = iCivID2;
/*     */     
/* 252 */     Game.menuManager.rebuildInGame_Info(Game.lang.get("InterveneInWar"), Game.getCiv(Game.player.iCivID).getCivName() + " - " + Game.getCiv(iCivID2).getCivName());
/* 253 */     InGame_Info.imgID = Images.infoWar;
/*     */     
/* 255 */     if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/* 256 */       Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*     */           {
/*     */             public void update() {
/* 259 */               ProvinceBorderManager.updateProvinceBorder();
/*     */             }
/*     */           });
/*     */     }
/*     */     
/* 264 */     Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*     */         {
/*     */           public void update() {
/* 267 */             Game.menuManager.rebuildInGame_Wars();
/*     */           }
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_Intervene.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */