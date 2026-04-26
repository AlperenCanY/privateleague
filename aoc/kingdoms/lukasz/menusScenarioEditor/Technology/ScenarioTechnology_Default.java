/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Technology;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioTechnology_Default
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioTechnology_Default() {
/*  31 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  33 */     menuElements.add(new Minimap(0, 0)
/*     */         {
/*     */           public int getPosX() {
/*  36 */             return CFG.GAME_WIDTH - getWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  41 */             return CFG.GAME_HEIGHT - getHeight();
/*     */           }
/*     */         });
/*     */     
/*  45 */     menuElements.add(new Text_Static(Game.lang.get("DefaultTechnology"), CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  48 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  53 */             return ScenarioTechnology_Default.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  58 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  59 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  60 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */         });
/*     */     
/*  64 */     menuElements.add(new ButtonMain(Game.lang.get("Save"), 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  67 */             GameCivs.sSearch = "";
/*  68 */             CFG.brushTool = false;
/*     */             
/*  70 */             Renderer.drawArmyInProvince = true;
/*     */             
/*  72 */             Game.menuManager.setViewID(View.SCENARIO_SETTINGS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  77 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  78 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  80 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ScenarioSettings"), Colors.HOVER_GOLD));
/*  81 */             nElements.add(new MenuElement_HoverElement(nData));
/*  82 */             nData.clear();
/*     */             
/*  84 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  88 */     menuElements.add(new ButtonMain(Game.lang.get("Civilizations") + ": " + Game.lang.get("UnlockedTechnologies"), 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH * 5, true)
/*     */         {
/*     */           public void actionElement() {
/*  91 */             GameCivs.sSearch = "";
/*  92 */             CFG.brushTool = false;
/*     */             
/*  94 */             Renderer.drawArmyInProvince = false;
/*  95 */             ProvinceDrawDetails.updateDrawProvinceDetails_Technology();
/*     */             
/*  97 */             Game.menuManager.setViewID(View.SCENARIO_TECHNOLOGIES_CIVS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 102 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 103 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 105 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Civilizations") + ": " + Game.lang.get("UnlockedTechnologies"), Colors.HOVER_GOLD));
/* 106 */             nElements.add(new MenuElement_HoverElement(nData));
/* 107 */             nData.clear();
/*     */             
/* 109 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 113 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 118 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 7 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/*     */     
/* 120 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Technology\ScenarioTechnology_Default.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */