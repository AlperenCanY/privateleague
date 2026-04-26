/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioCores
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioCores() {
/*  35 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  37 */     menuElements.add(new Minimap(0, 0)
/*     */         {
/*     */           public int getPosX() {
/*  40 */             return CFG.GAME_WIDTH - getWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  45 */             return CFG.GAME_HEIGHT - getHeight();
/*     */           }
/*     */         });
/*     */     
/*  49 */     menuElements.add(new Text_Static(Game.lang.get("AddCore"), CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  52 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  57 */             return ScenarioCores.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  62 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  63 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  64 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */         });
/*     */     
/*  68 */     menuElements.add(new ButtonMain(Game.lang.get("Save"), 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  71 */             GameCivs.sSearch = "";
/*  72 */             CFG.brushTool = false;
/*     */             
/*  74 */             Renderer.drawArmyInProvince = true;
/*  75 */             EditorSelectProvinces.selectedProvinces.clear();
/*     */             
/*  77 */             Game.menuManager.setViewID(View.SCENARIO_SETTINGS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  82 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  83 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  85 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ScenarioSettings"), Colors.HOVER_GOLD));
/*  86 */             nElements.add(new MenuElement_HoverElement(nData));
/*  87 */             nData.clear();
/*     */             
/*  89 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  93 */     menuElements.add(new ButtonMain(Game.lang.get("Brush"), 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, true)
/*     */         {
/*     */           public void actionElement() {
/*  96 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 101 */             return CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 106 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 107 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 109 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Brush"), Colors.HOVER_GOLD));
/* 110 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.brush, CFG.PADDING, 0));
/* 111 */             nElements.add(new MenuElement_HoverElement(nData));
/* 112 */             nData.clear();
/*     */             
/* 114 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 115 */             nElements.add(new MenuElement_HoverElement(nData));
/* 116 */             nData.clear();
/*     */             
/* 118 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("SHIFT", "", Images.council, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 119 */             nElements.add(new MenuElement_HoverElement(nData));
/* 120 */             nData.clear();
/*     */             
/* 122 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 126 */     menuElements.add(new ButtonMain(Game.lang.get("Select"), 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true, true)
/*     */         {
/*     */           public void actionElement() {
/* 129 */             CFG.selectMode = !CFG.selectMode;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 134 */             return CFG.selectMode;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 139 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 140 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 142 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SelectProvinces"), Colors.HOVER_GOLD));
/* 143 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(CFG.selectMode ? Images.v : Images.x, CFG.PADDING, 0));
/* 144 */             nElements.add(new MenuElement_HoverElement(nData));
/* 145 */             nData.clear();
/*     */             
/* 147 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */     
/* 151 */     menuElements.add(new ButtonMain(Game.lang.get("DeselectAll"), 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.BUTTON_WIDTH / 2 - CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 154 */             EditorSelectProvinces.selectedProvinces.clear();
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 159 */             return (EditorSelectProvinces.selectedProvinces.size() > 0);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 164 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 165 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 167 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DeselectAll"), Colors.HOVER_GOLD));
/* 168 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 169 */             nElements.add(new MenuElement_HoverElement(nData));
/* 170 */             nData.clear();
/*     */             
/* 172 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 178 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 183 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/* 184 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.BUTTON_WIDTH / 2 - CFG.PADDING * 4 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.BUTTON_WIDTH / 2 + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, true);
/*     */     
/* 186 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioCores.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */