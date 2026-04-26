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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*     */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDiplomacy;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScenarioReligion
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioReligion() {
/*  36 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  38 */     menuElements.add(new Minimap(0, 0)
/*     */         {
/*     */           public int getPosX() {
/*  41 */             return CFG.GAME_WIDTH - getWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  46 */             return CFG.GAME_HEIGHT - getHeight();
/*     */           }
/*     */         });
/*     */     
/*  50 */     menuElements.add(new Text_Static(Game.lang.get("Provinces") + ": " + Game.lang.get("Religion"), CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  53 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  58 */             return ScenarioReligion.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  63 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  64 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  65 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */         });
/*     */     
/*  69 */     menuElements.add(new ButtonMain(Game.lang.get("Save"), 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  72 */             GameCivs.sSearch = "";
/*     */             
/*  74 */             CFG.brushTool = false;
/*     */             
/*  76 */             Renderer.drawArmyInProvince = true;
/*  77 */             EditorSelectProvinces.selectedProvinces.clear();
/*     */             
/*  79 */             Game.menuManager.setViewID(ScenarioDiplomacy.goBackTo);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  84 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  85 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  87 */             if (ScenarioDiplomacy.goBackTo == View.IN_GAME) {
/*  88 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Back"), Colors.HOVER_GOLD));
/*     */               
/*  90 */               nElements.add(new MenuElement_HoverElement(nData));
/*  91 */               nData.clear();
/*     */             } else {
/*     */               
/*  94 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ScenarioSettings"), Colors.HOVER_GOLD));
/*  95 */               nElements.add(new MenuElement_HoverElement(nData));
/*  96 */               nData.clear();
/*     */             } 
/*     */             
/*  99 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */     
/* 103 */     menuElements.add(new ButtonMain(Game.lang.get("Brush"), 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true, true)
/*     */         {
/*     */           public void actionElement() {
/* 106 */             CFG.brushTool = !CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 111 */             return CFG.brushTool;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 116 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 117 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 119 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Brush"), Colors.HOVER_GOLD));
/* 120 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.brush, CFG.PADDING, 0));
/* 121 */             nElements.add(new MenuElement_HoverElement(nData));
/* 122 */             nData.clear();
/*     */             
/* 124 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 125 */             nElements.add(new MenuElement_HoverElement(nData));
/* 126 */             nData.clear();
/*     */             
/* 128 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("SHIFT", "", Images.council, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/* 129 */             nElements.add(new MenuElement_HoverElement(nData));
/* 130 */             nData.clear();
/*     */             
/* 132 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 136 */     menuElements.add(new ButtonMain(Game.lang.get("Select"), 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 3 - CFG.PADDING * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true, true)
/*     */         {
/*     */           public void actionElement() {
/* 139 */             CFG.selectMode = !CFG.selectMode;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getCheckboxState() {
/* 144 */             return CFG.selectMode;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 149 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 150 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 152 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SelectProvinces"), Colors.HOVER_GOLD));
/* 153 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(CFG.selectMode ? Images.v : Images.x, CFG.PADDING, 0));
/* 154 */             nElements.add(new MenuElement_HoverElement(nData));
/* 155 */             nData.clear();
/*     */             
/* 157 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */     
/* 161 */     menuElements.add(new ButtonMain(Game.lang.get("DeselectAll"), 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.BUTTON_WIDTH / 2 - CFG.PADDING * 3, CFG.PADDING, CFG.BUTTON_WIDTH + CFG.BUTTON_WIDTH / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 164 */             EditorSelectProvinces.selectedProvinces.clear();
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 169 */             return (EditorSelectProvinces.selectedProvinces.size() > 0);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 174 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 175 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 177 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DeselectAll"), Colors.HOVER_GOLD));
/* 178 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 179 */             nElements.add(new MenuElement_HoverElement(nData));
/* 180 */             nData.clear();
/*     */             
/* 182 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 188 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 193 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/* 194 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 4 - CFG.BUTTON_WIDTH / 2 - CFG.PADDING * 4 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.BUTTON_WIDTH / 2 + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, true);
/*     */     
/* 196 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */