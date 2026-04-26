/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ScenarioPreview;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonMainScenario
/*     */   extends ButtonMain
/*     */ {
/*     */   private int iScenarioID;
/*     */   private String sDate;
/*     */   private String sDesc;
/*     */   
/*     */   public ButtonMainScenario(int iScenarioID, String sText, String sDate, String sDesc, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/*  36 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
/*     */     
/*  38 */     this.iScenarioID = iScenarioID;
/*  39 */     this.sDate = sDate;
/*  40 */     this.sDesc = sDesc;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  47 */     ((BitmapFont)Renderer.fontMain.get(this.fontID)).getData().setScale(0.9F);
/*  48 */     Renderer.drawText(oSB, this.fontID, getText(), getPosX() + getTextPos() + iTranslateX, getPosY() + getHeight() / 2 - (int)(CFG.TEXT_HEIGHT * 0.9F / 2.0F) + iTranslateY, getColor(isActive));
/*     */     
/*  50 */     ((BitmapFont)Renderer.fontMain.get(this.fontID)).getData().setScale(0.7F);
/*  51 */     Renderer.drawText(oSB, this.fontID, this.sDate, getPosX() + getTextPos() + (int)(getTextWidth() * 0.9F) + CFG.PADDING * 4 + iTranslateX, getPosY() + getHeight() / 2 - (int)((CFG.TEXT_HEIGHT + CFG.PADDING) + CFG.TEXT_HEIGHT * 0.7F) / 2 + (int)(CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.7F) + iTranslateY, new Color(0.67F, 0.67F, 0.67F, 1.0F));
/*     */     
/*  53 */     Renderer.drawText(oSB, this.fontID, this.sDesc, getPosX() + getTextPos() + (int)(getTextWidth() * 0.9F) + CFG.PADDING * 4 + iTranslateX, getPosY() + getHeight() / 2 - (int)((CFG.TEXT_HEIGHT + CFG.PADDING) + CFG.TEXT_HEIGHT * 0.7F) / 2 + CFG.PADDING + CFG.PADDING / 2 + CFG.TEXT_HEIGHT + iTranslateY, new Color(0.48F, 0.48F, 0.48F, 1.0F));
/*     */     
/*  55 */     ((BitmapFont)Renderer.fontMain.get(this.fontID)).getData().setScale(1.0F);
/*     */     
/*  57 */     oSB.setColor(new Color(0.15686275F, 0.15686275F, 0.27450982F, 0.275F));
/*  58 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getTextPos() + (int)(getTextWidth() * 0.9F) + CFG.PADDING * 2, getHeight());
/*  59 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getTextPos() + (int)(getTextWidth() * 0.9F) + CFG.PADDING * 2 - 1 + iTranslateX, getPosY() + iTranslateY, 1, getHeight());
/*  60 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/*  65 */     return this.iScenarioID;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*  70 */     if (isActive) {
/*  71 */       return Colors.BUTTON_TEXT_ACTIVE2;
/*     */     }
/*  73 */     if (getIsHovered()) {
/*  74 */       return Colors.BUTTON_TEXT_HOVERED2;
/*     */     }
/*     */     
/*  77 */     return getClickable() ? Colors.BUTTON_TEXT2 : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  82 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  83 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  89 */     nData.add(new MenuElement_HoverElement_Type_ScenarioPreview(getCurrent()));
/*  90 */     nElements.add(new MenuElement_HoverElement(nData));
/*  91 */     nData.clear();
/*     */     
/*  93 */     nData.add(new MenuElement_HoverElement_Type_Text(((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Day + " " + Game_Calendar.getMonthName(((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Month) + " " + ((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Year, CFG.FONT_REGULAR_SMALL, Colors.HOVER_TITLE_2));
/*  94 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/*  95 */     nElements.add(new MenuElement_HoverElement(nData));
/*  96 */     nData.clear();
/*     */     
/*  98 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game_Ages.Data_Ages)Game.gameAges.lAges.get(((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Age)).Name, CFG.FONT_REGULAR_SMALL));
/*  99 */     nElements.add(new MenuElement_HoverElement(nData));
/* 100 */     nData.clear();
/*     */     
/* 102 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 103 */     nElements.add(new MenuElement_HoverElement(nData));
/* 104 */     nData.clear();
/*     */     
/* 106 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Civilizations") + ": ", CFG.FONT_REGULAR_SMALL));
/* 107 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Civs, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 108 */     nElements.add(new MenuElement_HoverElement(nData));
/* 109 */     nData.clear();
/*     */     
/* 111 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Author") + ": ", CFG.FONT_REGULAR_SMALL));
/* 112 */     nData.add(new MenuElement_HoverElement_Type_Text("" + ((MapScenarios.Details)Game.mapScenarios.details.get(getCurrent())).Author, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 113 */     nElements.add(new MenuElement_HoverElement(nData));
/* 114 */     nData.clear();
/*     */     
/* 116 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Tag") + ": ", CFG.FONT_REGULAR_SMALL));
/* 117 */     nData.add(new MenuElement_HoverElement_Type_Text("" + (String)Game.mapScenarios.lScenarios_TagsList.get(getCurrent()), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 118 */     nElements.add(new MenuElement_HoverElement(nData));
/* 119 */     nData.clear();
/*     */ 
/*     */     
/* 122 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonMainScenario.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */