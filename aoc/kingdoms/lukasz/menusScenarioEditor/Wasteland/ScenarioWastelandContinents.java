/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Minimap;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ScenarioWastelandContinents
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioWastelandContinents() {
/*  32 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  34 */     menuElements.add(new Minimap(0, 0)
/*     */         {
/*     */           public int getPosX() {
/*  37 */             return CFG.GAME_WIDTH - getWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  42 */             return CFG.GAME_HEIGHT - getHeight();
/*     */           }
/*     */         });
/*     */     
/*  46 */     menuElements.add(new Text_Static(Game.lang.get("SelectRegions"), CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  49 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  54 */             return ScenarioWastelandContinents.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  59 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  60 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  61 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  66 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  67 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  69 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/*  70 */             nElements.add(new MenuElement_HoverElement(nData));
/*  71 */             nData.clear();
/*     */             
/*  73 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  74 */             nElements.add(new MenuElement_HoverElement(nData));
/*  75 */             nData.clear();
/*     */             
/*  77 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SelectRegions"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  78 */             nElements.add(new MenuElement_HoverElement(nData));
/*  79 */             nData.clear();
/*     */             
/*  81 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SetWhichRegionsOfTheWorldAreWasteland"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  82 */             nElements.add(new MenuElement_HoverElement(nData));
/*  83 */             nData.clear();
/*     */             
/*  85 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  89 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  92 */             setText("Back");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  97 */             Dialog.setDialogType(Dialog.DialogType.EXIT_SCENARIO_EDITOR);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 102 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 103 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 105 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ExitScenarioEditor"), Colors.HOVER_GOLD));
/* 106 */             nElements.add(new MenuElement_HoverElement(nData));
/* 107 */             nData.clear();
/*     */             
/* 109 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 113 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 116 */             oSB.setColor(Colors.getColorTopStats(isActive, getIsHovered()));
/* 117 */             ImageManager.getImage(Images.information).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.information).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.information).getHeight() / 2 + iTranslateY);
/* 118 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 123 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 124 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 126 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/* 127 */             nElements.add(new MenuElement_HoverElement(nData));
/* 128 */             nData.clear();
/*     */             
/* 130 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 131 */             nElements.add(new MenuElement_HoverElement(nData));
/* 132 */             nData.clear();
/*     */             
/* 134 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SelectRegions"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 135 */             nElements.add(new MenuElement_HoverElement(nData));
/* 136 */             nData.clear();
/*     */             
/* 138 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SetWhichRegionsOfTheWorldAreWasteland"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 139 */             nElements.add(new MenuElement_HoverElement(nData));
/* 140 */             nData.clear();
/*     */             
/* 142 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 146 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 149 */             setText("Next");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 154 */             Game.menuManager.setViewID(View.SCENARIO_WASTELAND);
/*     */             
/* 156 */             if (Game.mapScale.definedScale == Game.mapScale.definedScalesLength - 1) {
/* 157 */               Game.iActiveProvince = -1;
/* 158 */               ScenarioWasteland.lUndo.clear();
/*     */               
/* 160 */               Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
/* 161 */               Game.mapScale.setCurrentScale(1.0F);
/* 162 */               Game.mapCoords.centerToProvinceID(0);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 168 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 169 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 171 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("CustomizeWasteland"), Colors.HOVER_GOLD));
/* 172 */             nElements.add(new MenuElement_HoverElement(nData));
/* 173 */             nData.clear();
/*     */             
/* 175 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 179 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 184 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/* 185 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, true);
/*     */     
/* 187 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Wasteland\ScenarioWastelandContinents.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */