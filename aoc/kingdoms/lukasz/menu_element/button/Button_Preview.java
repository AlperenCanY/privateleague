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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menus.LoadSave.Menu_LoadScenario;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Button_Preview
/*     */   extends Button
/*     */ {
/*     */   public int scenarioID;
/*     */   public String sYear;
/*     */   
/*     */   public Button_Preview(int iPosX, int iPosY, int scenarioID) {
/*  38 */     this.scenarioID = scenarioID;
/*     */     
/*  40 */     if (((MapScenarios.Details)Game.mapScenarios.details.get(scenarioID)).Name.indexOf("" + ((MapScenarios.Details)Game.mapScenarios.details.get(scenarioID)).Year) >= 0) {
/*  41 */       this.sYear = "";
/*     */     } else {
/*  43 */       this.sYear = Game.gameAges.getYear(((MapScenarios.Details)Game.mapScenarios.details.get(scenarioID)).Year);
/*     */     } 
/*     */     
/*  46 */     init(Game.lang.get(((MapScenarios.Details)Game.mapScenarios.details.get(scenarioID)).Name), CFG.FONT_REGULAR, -1, iPosX, iPosY, Game.mapBG.scenarioOver.getWidth(), getButtonHeight(), true, true, false, false);
/*     */   }
/*     */   
/*     */   public int getPaddingHover() {
/*  50 */     return CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  55 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  57 */     if (getIsHovered()) {
/*     */       try {
/*  59 */         ((Image)Game.mapScenarios.lScenarios_Preview.get(this.scenarioID)).getTexture().bind(1);
/*  60 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/*  62 */         Game.mapBG.scenarioMask.draw(oSB, getPosX() - getPaddingHover() + iTranslateX, getPosY() - getPaddingHover() + iTranslateY, Game.mapBG.scenarioMask.getWidth() + getPaddingHover() * 2, Game.mapBG.scenarioMask.getHeight() + getPaddingHover() * 2, false, false);
/*  63 */       } catch (Exception ex) {
/*  64 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/*  67 */       oSB.flush();
/*  68 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  70 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.35F));
/*  71 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getPaddingHover() * 2 + getHeight() - CFG.PADDING * 6 - CFG.TEXT_HEIGHT + iTranslateY, getWidth(), CFG.PADDING * 6 + CFG.TEXT_HEIGHT);
/*  72 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() - getPaddingHover() + iTranslateY, getWidth(), CFG.PADDING * 6 + CFG.TEXT_HEIGHT, false, true);
/*  73 */       oSB.setColor(Color.WHITE);
/*     */       
/*  75 */       oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.25F));
/*  76 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 6 - CFG.TEXT_HEIGHT - 2 + iTranslateY, getWidth(), CFG.PADDING * 6 + CFG.TEXT_HEIGHT + getPaddingHover());
/*  77 */       oSB.setColor(Color.WHITE);
/*     */       
/*  79 */       Game.mapBG.scenarioOver.draw(oSB, getPosX() - getPaddingHover() + iTranslateX, getPosY() - getPaddingHover() + iTranslateY, Game.mapBG.scenarioOver.getWidth() + getPaddingHover() * 2, Game.mapBG.scenarioOver.getHeight() + getPaddingHover() * 2);
/*     */       
/*  81 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sYear, getPosX() + iTranslateX, getPosY() + iTranslateY, Colors.HOVER_RIGHT);
/*  82 */       Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() + getPaddingHover() - CFG.PADDING * 2 - this.iTextHeight + iTranslateY, getColor(isActive));
/*     */     } else {
/*     */       
/*     */       try {
/*  86 */         ((Image)Game.mapScenarios.lScenarios_Preview.get(this.scenarioID)).getTexture().bind(1);
/*  87 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/*  89 */         Game.mapBG.scenarioMask.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, Game.mapBG.scenarioMask.getWidth(), Game.mapBG.scenarioMask.getHeight(), false, false);
/*  90 */       } catch (Exception ex) {
/*  91 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/*  94 */       oSB.flush();
/*  95 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  97 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.9F));
/*  98 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 6 - CFG.TEXT_HEIGHT + iTranslateY, getWidth(), CFG.PADDING * 6 + CFG.TEXT_HEIGHT);
/*  99 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 6 + CFG.TEXT_HEIGHT, false, true);
/* 100 */       oSB.setColor(Color.WHITE);
/*     */       
/* 102 */       Game.mapBG.scenarioOver.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */       
/* 104 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sYear, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + CFG.PADDING * 2 + iTranslateY, Colors.HOVER_RIGHT);
/* 105 */       Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 - this.iTextHeight + iTranslateY, getColor(isActive));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 116 */     if (this.scenarioID == Game.scenarioID) {
/* 117 */       return Colors.HOVER_GOLD;
/*     */     }
/*     */     
/* 120 */     return Colors.getColorTopStats3(getIsHovered(), isActive);
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 124 */     return Game.mapBG.scenarioMask.getHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 128 */     return Game.mapBG.scenarioMask.getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 133 */     if (Game.scenarioID != this.scenarioID || Game_Calendar.TURN_ID != 1 || Game.reloadScenario || MainMenu.canContinue) {
/* 134 */       Game.scenarioID = this.scenarioID;
/* 135 */       Game.reloadScenario = false;
/*     */       
/* 137 */       Menu_LoadScenario.editorMode = false;
/* 138 */       Menu_LoadScenario.goToMenu = View.CLOUDS_MENU;
/* 139 */       Game.menuManager.setViewIDWithoutAnimation(View.LOAD_SCENARIO);
/*     */     } else {
/*     */       
/* 142 */       Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
/* 143 */       Game.mapScale.setCurrentScale(1.0F);
/* 144 */       NewGame.setRandomCiv();
/* 145 */       Game.menuManager.setViewIDWithoutAnimation(View.CLOUDS_MENU);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 151 */     return this.scenarioID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 156 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 157 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 159 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 160 */     nElements.add(new MenuElement_HoverElement(nData));
/* 161 */     nData.clear();
/*     */     
/* 163 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + ((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Day + " " + Game_Calendar.getMonthName(((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Month) + " " + Game.gameAges.getYear(((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Year), Images.time, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 164 */     nElements.add(new MenuElement_HoverElement(nData));
/* 165 */     nData.clear();
/*     */     
/* 167 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("", "" + ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game.gameAges.getAgeOfYear(((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Year))).Name, Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 168 */     nElements.add(new MenuElement_HoverElement(nData));
/* 169 */     nData.clear();
/*     */     
/* 171 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 172 */     nElements.add(new MenuElement_HoverElement(nData));
/* 173 */     nData.clear();
/*     */     
/* 175 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Civilizations") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 176 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + ((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Civs), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 177 */     nElements.add(new MenuElement_HoverElement(nData));
/* 178 */     nData.clear();
/*     */     
/* 180 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Author") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 181 */     nData.add(new MenuElement_HoverElement_Type_Text(((MapScenarios.Details)Game.mapScenarios.details.get(this.scenarioID)).Author, CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 182 */     nElements.add(new MenuElement_HoverElement(nData));
/* 183 */     nData.clear();
/*     */     
/* 185 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Preview.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */