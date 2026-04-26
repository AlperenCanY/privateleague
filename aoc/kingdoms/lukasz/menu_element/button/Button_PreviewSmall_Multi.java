/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ScenarioPreview;
/*     */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadScenario;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_PreviewSmall_Multi
/*     */   extends Button
/*     */ {
/*     */   public String sText2;
/*     */   public int iTextBonusW;
/*     */   public String sText3;
/*     */   public int iTextBonusW3;
/*     */   public int iTextBonusH3;
/*     */   public int maxIconWidth;
/*     */   public int scenarioID;
/*     */   public static int previewH;
/*     */   public static int previewW;
/*     */   public int lobbyID;
/*     */   public boolean gameStarted = false;
/*     */   
/*     */   public Button_PreviewSmall_Multi(String sText, String sText2, int iPosX, int iPosY, int nWidth, int nHeight, int scenarioID, String text3, int lobbyID, boolean gameStarted) {
/*  53 */     previewH = CFG.TEXT_HEIGHT * 2 + CFG.PADDING * 3;
/*  54 */     previewW = (int)(Game.mapBG.scenarioOver.getWidth() * previewH / Game.mapBG.scenarioOver.getHeight());
/*  55 */     this.maxIconWidth = previewW + CFG.PADDING * 2;
/*     */     
/*  57 */     init(sText, CFG.FONT_REGULAR, 0, iPosX, iPosY, nWidth, Math.max(previewH + CFG.PADDING * 5, nHeight), true, true, false, false);
/*     */     
/*  59 */     this.scenarioID = scenarioID;
/*  60 */     this.lobbyID = lobbyID;
/*     */     
/*  62 */     this.sText2 = sText2;
/*  63 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sText2);
/*  64 */     this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*     */     
/*  66 */     this.sText3 = text3;
/*  67 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), this.sText3);
/*  68 */     this.iTextBonusW3 = (int)Renderer.glyphLayout.width;
/*  69 */     this.iTextBonusH3 = (int)Renderer.glyphLayout.height;
/*     */     
/*  71 */     this.gameStarted = gameStarted;
/*     */     
/*  73 */     int tWMax = 0;
/*  74 */     while (this.iTextWidth > getWidth() - this.maxIconWidth - CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/*  75 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  81 */     if (this.gameStarted) {
/*  82 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG_RED.r, Colors.COLOR_NOTIFICATION_BG_RED.g, Colors.COLOR_NOTIFICATION_BG_RED.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/*  83 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */       
/*  85 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_RED.r, Colors.COLOR_NOTIFICATION_OVER_RED.g, Colors.COLOR_NOTIFICATION_OVER_RED.b, 0.3F));
/*  86 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */       
/*  88 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_RED.r, Colors.COLOR_NOTIFICATION_OVER_RED.g, Colors.COLOR_NOTIFICATION_OVER_RED.b, 0.35F));
/*  89 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */       
/*  91 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_RED.r, Colors.COLOR_NOTIFICATION_OVER_RED.g, Colors.COLOR_NOTIFICATION_OVER_RED.b, 0.3F));
/*  92 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */       
/*  95 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  96 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  97 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */       
/*  99 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 100 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */       
/* 102 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG_RED.r, Colors.COLOR_NOTIFICATION_BG_RED.g, Colors.COLOR_NOTIFICATION_BG_RED.b, 0.25F));
/* 103 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */       
/* 106 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 107 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 108 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */       
/* 110 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_RED.r, Colors.COLOR_NOTIFICATION_OVER_RED.g, Colors.COLOR_NOTIFICATION_OVER_RED.b, 0.85F));
/* 111 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 112 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */       
/* 115 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 116 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 117 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */       
/* 119 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER_RED.r, Colors.COLOR_NOTIFICATION_OVER_RED.g, Colors.COLOR_NOTIFICATION_OVER_RED.b, 0.9F));
/* 120 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 121 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     } else {
/*     */       
/* 124 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/* 125 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */       
/* 127 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/* 128 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */       
/* 130 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.35F));
/* 131 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */       
/* 133 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/* 134 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */       
/* 137 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 138 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 139 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */       
/* 141 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 142 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */       
/* 144 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/* 145 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */       
/* 148 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 149 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 150 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */       
/* 152 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F));
/* 153 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 154 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */       
/* 157 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 158 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 159 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */       
/* 161 */       oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F));
/* 162 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 163 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 171 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/* 175 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.55F)) : 0.4F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 180 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/* 183 */       ((Image)Game.mapScenarios.lScenarios_Preview.get(this.scenarioID)).getTexture().bind(1);
/* 184 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 186 */       Game.mapBG.scenarioMask.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - previewH / 2 + iTranslateY, previewW, previewH, false, false);
/* 187 */     } catch (Exception ex) {
/* 188 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 191 */     oSB.flush();
/* 192 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 194 */     Game.mapBG.scenarioOver.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - previewH / 2 + iTranslateY, previewW, previewH);
/*     */ 
/*     */     
/* 197 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.maxIconWidth + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - CFG.PADDING - this.iTextHeight + iTranslateY, getColor(isActive));
/* 198 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText2, getPosX() + this.maxIconWidth + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 + CFG.PADDING + iTranslateY, getColorBonus());
/*     */     
/* 200 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.5F : 0.35F));
/* 201 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + previewW / 2 - CFG.PADDING - this.iTextBonusW3 / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextBonusH3 / 2 - CFG.PADDING + iTranslateY, CFG.PADDING * 2 + this.iTextBonusW3, this.iTextBonusH3 + CFG.PADDING * 2, 1.0F);
/*     */     
/* 203 */     oSB.setColor(Color.WHITE);
/*     */     
/* 205 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.sText3, getPosX() + CFG.PADDING + previewW / 2 - this.iTextBonusW3 / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextBonusH3 / 2 + iTranslateY, Colors.HOVER_GOLD);
/*     */   }
/*     */   
/*     */   public Color getColorBonus() {
/* 209 */     return Colors.HOVER_RIGHT3;
/*     */   }
/*     */   
/*     */   public final float getImageScale(int iImageID) {
/* 213 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 218 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 219 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 221 */     nData.add(new MenuElement_HoverElement_Type_ScenarioPreview(this.scenarioID));
/* 222 */     nElements.add(new MenuElement_HoverElement(nData));
/* 223 */     nData.clear();
/*     */     
/*     */     try {
/* 226 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LobbyName") + ": ", "" + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(this.lobbyID)).lobbyName, Images.settings, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 227 */       nElements.add(new MenuElement_HoverElement(nData));
/* 228 */       nData.clear();
/*     */       
/* 230 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LobbyID") + ": ", "" + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(this.lobbyID)).lobbyID, Images.settings, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 231 */       nElements.add(new MenuElement_HoverElement(nData));
/* 232 */       nData.clear();
/*     */       
/* 234 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 235 */       nElements.add(new MenuElement_HoverElement(nData));
/* 236 */       nData.clear();
/*     */       
/* 238 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MapType") + ": ", "" + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(this.lobbyID)).lobbyMapID, Images.world, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 239 */       nElements.add(new MenuElement_HoverElement(nData));
/* 240 */       nData.clear();
/*     */       
/* 242 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Scenario") + ": ", "" + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(this.lobbyID)).lobbyScenarioID, Images.world, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 243 */       nElements.add(new MenuElement_HoverElement(nData));
/* 244 */       nData.clear();
/*     */       
/* 246 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 247 */       nElements.add(new MenuElement_HoverElement(nData));
/* 248 */       nData.clear();
/*     */       
/* 250 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Players") + ": ", "" + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(this.lobbyID)).lobbyPlayers + " / " + ((SteamMultiManager.Lobby_MultiData)SteamMultiManager.lobbiesList.get(this.lobbyID)).lobbyPlayersMax, Images.council, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 251 */       nElements.add(new MenuElement_HoverElement(nData));
/* 252 */       nData.clear();
/*     */     }
/* 254 */     catch (Exception ex) {
/* 255 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 258 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 263 */     if (Game.scenarioID != this.scenarioID || Game_Calendar.TURN_ID != 1 || Game.reloadScenario || MainMenu.canContinue) {
/* 264 */       Game.scenarioID = this.scenarioID;
/* 265 */       Game.reloadScenario = false;
/*     */       
/* 267 */       Menu_LoadScenario.editorMode = false;
/* 268 */       Menu_LoadScenario.goToMenu = View.CLOUDS_MENU;
/* 269 */       Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */     } else {
/*     */       
/* 272 */       Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
/* 273 */       Game.mapScale.setCurrentScale(1.0F);
/* 274 */       NewGame.setRandomCiv();
/* 275 */       Game.menuManager.setViewIDWithoutAnimation(View.CLOUDS_MENU);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nCurrent) {
/* 281 */     this.lobbyID = nCurrent;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 286 */     return this.lobbyID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_PreviewSmall_Multi.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */