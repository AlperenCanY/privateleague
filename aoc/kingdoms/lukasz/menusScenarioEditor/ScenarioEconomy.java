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
/*     */ public class ScenarioEconomy
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioEconomy() {
/*  30 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  32 */     menuElements.add(new Minimap(0, 0)
/*     */         {
/*     */           public int getPosX() {
/*  35 */             return CFG.GAME_WIDTH - getWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  40 */             return CFG.GAME_HEIGHT - getHeight();
/*     */           }
/*     */         });
/*     */     
/*  44 */     String sExtra = "";
/*     */     
/*  46 */     if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.ECONOMY) {
/*  47 */       sExtra = Game.lang.get("Economy") + ": " + ScenarioSettings.sProvinceDefault_Economy;
/*     */     }
/*  49 */     else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.TAX_EFFICIENCY) {
/*  50 */       sExtra = Game.lang.get("TaxEfficiency") + ": " + ScenarioSettings.sProvinceDefault_TaxEfficiency;
/*     */     }
/*  52 */     else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.MANPOWER) {
/*  53 */       sExtra = Game.lang.get("Manpower") + ": " + ScenarioSettings.sProvinceDefault_Manpower;
/*     */     }
/*  55 */     else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.GOLD) {
/*  56 */       sExtra = Game.lang.get("Gold");
/*     */     }
/*  58 */     else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.LEGACY) {
/*  59 */       sExtra = Game.lang.get("Legacy");
/*     */     }
/*  61 */     else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.AI_AGGRESSIVENESS) {
/*  62 */       sExtra = Game.lang.get("AIAggressiveness");
/*     */     }
/*  64 */     else if (ScenarioEconomy_List.listMode == ScenarioEconomy_List.ListMode.NUKES) {
/*  65 */       sExtra = Game.lang.get("AtomicBombs");
/*     */     } 
/*     */     
/*  68 */     menuElements.add(new Text_Static(Game.lang.get("Civilizations") + ": " + sExtra, CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  71 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  76 */             return ScenarioEconomy.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  81 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  82 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  83 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */         });
/*     */     
/*  87 */     menuElements.add(new ButtonMain(Game.lang.get("Save"), 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  90 */             GameCivs.sSearch = "";
/*  91 */             CFG.brushTool = false;
/*     */             
/*  93 */             Renderer.drawArmyInProvince = true;
/*     */             
/*  95 */             Game.menuManager.setViewID(View.SCENARIO_SETTINGS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 100 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 101 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 103 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ScenarioSettings"), Colors.HOVER_GOLD));
/* 104 */             nElements.add(new MenuElement_HoverElement(nData));
/* 105 */             nData.clear();
/*     */             
/* 107 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 111 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 116 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/*     */     
/* 118 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioEconomy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */