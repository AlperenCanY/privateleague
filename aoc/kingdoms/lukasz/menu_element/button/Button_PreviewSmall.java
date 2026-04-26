/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ScenarioPreview;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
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
/*     */ public class Button_PreviewSmall
/*     */   extends Button
/*     */ {
/*     */   public String sText2;
/*     */   public int iTextBonusW;
/*     */   public int maxIconWidth;
/*     */   public int scenarioID;
/*     */   public static int previewH;
/*     */   public static int previewW;
/*     */   
/*     */   public Button_PreviewSmall(String sText, String sText2, int iPosX, int iPosY, int nWidth, int nHeight, int scenarioID) {
/*  44 */     previewH = CFG.TEXT_HEIGHT * 2 + CFG.PADDING * 3;
/*  45 */     previewW = (int)(Game.mapBG.scenarioOver.getWidth() * previewH / Game.mapBG.scenarioOver.getHeight());
/*  46 */     this.maxIconWidth = previewW + CFG.PADDING * 2;
/*     */     
/*  48 */     init(sText, CFG.FONT_BOLD, 0, iPosX, iPosY, nWidth, Math.max(previewH + CFG.PADDING * 5, nHeight), true, true, false, false);
/*     */     
/*  50 */     this.scenarioID = scenarioID;
/*     */     
/*  52 */     this.sText2 = sText2;
/*  53 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sText2);
/*  54 */     this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*     */     
/*  56 */     int tWMax = 0;
/*  57 */     while (this.iTextWidth > getWidth() - this.maxIconWidth - CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/*  58 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  64 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, getBoxAlpha(getClickable(), getIsHovered(), isActive)));
/*  65 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  66 */     oSB.setColor(Color.WHITE);
/*     */     
/*  68 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, (getIsHovered() || isActive) ? 0.65F : 0.35F));
/*  69 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth, getHeight(), 1.0F);
/*  70 */     oSB.setColor(Color.WHITE);
/*     */     
/*  72 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  73 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  74 */     oSB.setColor(Color.WHITE);
/*     */     
/*  76 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  77 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth, getHeight());
/*     */     
/*  79 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  80 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth, getHeight());
/*     */     
/*  82 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  83 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, this.maxIconWidth, 1);
/*  84 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, this.maxIconWidth, 1);
/*     */     
/*  86 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  87 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, this.maxIconWidth, 1);
/*  88 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, this.maxIconWidth, 1);
/*     */     
/*  90 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final float getBoxAlpha(boolean clickable, boolean isHovered, boolean isActive) {
/*  94 */     return clickable ? (isActive ? 0.85F : (isHovered ? 0.7F : 0.55F)) : 0.4F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  99 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/* 102 */       ((Image)Game.mapScenarios.lScenarios_Preview.get(this.scenarioID)).getTexture().bind(1);
/* 103 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 105 */       Game.mapBG.scenarioMask.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - previewH / 2 + iTranslateY, previewW, previewH, false, false);
/* 106 */     } catch (Exception ex) {
/* 107 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 110 */     oSB.flush();
/* 111 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 113 */     Game.mapBG.scenarioOver.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - previewH / 2 + iTranslateY, previewW, previewH);
/*     */ 
/*     */     
/* 116 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.maxIconWidth + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 - CFG.PADDING - this.iTextHeight + iTranslateY, getColor(isActive));
/* 117 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText2, getPosX() + this.maxIconWidth + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 + CFG.PADDING + iTranslateY, getColorBonus());
/*     */   }
/*     */   
/*     */   public Color getColorBonus() {
/* 121 */     return Colors.HOVER_RIGHT3;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 126 */     if (this.scenarioID == Game.scenarioID) {
/* 127 */       return Colors.HOVER_GOLD;
/*     */     }
/*     */     
/* 130 */     return super.getColor(isActive);
/*     */   }
/*     */   
/*     */   public final float getImageScale(int iImageID) {
/* 134 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 139 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 140 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 142 */     nData.add(new MenuElement_HoverElement_Type_ScenarioPreview(this.scenarioID));
/* 143 */     nElements.add(new MenuElement_HoverElement(nData));
/* 144 */     nData.clear();
/*     */     
/* 146 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + ((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Day + " " + Game_Calendar.getMonthName(((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Month) + " " + Game.gameAges.getYear(((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Year), Images.time, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 147 */     nElements.add(new MenuElement_HoverElement(nData));
/* 148 */     nData.clear();
/*     */     
/* 150 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game.gameAges.getAgeOfYear(((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Year))).Name, Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 151 */     nElements.add(new MenuElement_HoverElement(nData));
/* 152 */     nData.clear();
/*     */     
/* 154 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 155 */     nElements.add(new MenuElement_HoverElement(nData));
/* 156 */     nData.clear();
/*     */     
/* 158 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Civilizations") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 159 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + ((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Civs), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 160 */     nElements.add(new MenuElement_HoverElement(nData));
/* 161 */     nData.clear();
/*     */     
/* 163 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Author") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 164 */     nData.add(new MenuElement_HoverElement_Type_Text(((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Author, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 165 */     nElements.add(new MenuElement_HoverElement(nData));
/* 166 */     nData.clear();
/*     */     
/* 168 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 173 */     if (Game.scenarioID != this.scenarioID || Game_Calendar.TURN_ID != 1 || Game.reloadScenario || MainMenu.canContinue) {
/* 174 */       Game.scenarioID = this.scenarioID;
/* 175 */       Game.reloadScenario = false;
/*     */       
/* 177 */       Menu_LoadScenario.editorMode = false;
/* 178 */       Menu_LoadScenario.goToMenu = View.CLOUDS_MENU;
/* 179 */       Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */     } else {
/*     */       
/* 182 */       Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
/* 183 */       Game.mapScale.setCurrentScale(1.0F);
/* 184 */       NewGame.setRandomCiv();
/* 185 */       Game.menuManager.setViewIDWithoutAnimation(View.CLOUDS_MENU);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nCurrent) {
/* 191 */     this.scenarioID = nCurrent;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 196 */     return this.scenarioID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_PreviewSmall.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */