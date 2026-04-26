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
/*     */ public class ScenarioCreateAlliance
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioCreateAlliance() {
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
/*  44 */     menuElements.add(new Text_Static(Game.lang.get("Editor") + ": " + Game.lang.get("CreateAlliance"), CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  47 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  52 */             return ScenarioCreateAlliance.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  57 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  58 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  59 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */         });
/*     */     
/*  63 */     menuElements.add(new ButtonMain(Game.lang.get("Back"), 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  66 */             GameCivs.sSearch = "";
/*  67 */             CFG.brushTool = false;
/*     */             
/*  69 */             Renderer.drawArmyInProvince = true;
/*     */             
/*  71 */             Game.menuManager.setViewID(View.SCENARIO_CREATE_ALLIANCE);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  76 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  77 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  79 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Back"), Colors.HOVER_GOLD));
/*  80 */             nElements.add(new MenuElement_HoverElement(nData));
/*  81 */             nData.clear();
/*     */             
/*  83 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  87 */     menuElements.add(new ButtonMain(Game.lang.get("Save"), 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  90 */             if (ScenarioCreateAllianceList.editAlliance.Name_Alliance.length() == 0) {
/*  91 */               Game.menuManager.addToast_Error(Game.lang.get("AllianceName") + ": ???");
/*     */             }
/*  93 */             else if (ScenarioCreateAllianceList.editAlliance.Name_Leader.length() == 0) {
/*  94 */               Game.menuManager.addToast_Error(Game.lang.get("Leader") + ": ???");
/*     */             }
/*  96 */             else if (ScenarioCreateAllianceList.editAlliance.Name_FirstTier.length() == 0) {
/*  97 */               Game.menuManager.addToast_Error(Game.lang.get("Name") + ": ???");
/*     */             }
/*  99 */             else if (ScenarioCreateAllianceList.editAlliance.Name_Rest.length() == 0) {
/* 100 */               Game.menuManager.addToast_Error(Game.lang.get("Name") + ": ???");
/*     */             }
/* 102 */             else if (ScenarioCreateAllianceList.editAlliance.FlagTag.length() == 0) {
/* 103 */               Game.menuManager.addToast_Error(Game.lang.get("Flag") + ": ???");
/*     */             } else {
/*     */               
/* 106 */               Game.addAllianceSpecial(ScenarioCreateAllianceList.editAlliance);
/*     */               
/* 108 */               GameCivs.sSearch = "";
/* 109 */               CFG.brushTool = false;
/*     */               
/* 111 */               Renderer.drawArmyInProvince = true;
/*     */               
/* 113 */               Game.menuManager.setViewID(View.SCENARIO_CREATE_ALLIANCE);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 119 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 120 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 122 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Save"), Colors.HOVER_GOLD));
/* 123 */             nElements.add(new MenuElement_HoverElement(nData));
/* 124 */             nData.clear();
/*     */             
/* 126 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 130 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 135 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 4 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/*     */     
/* 137 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioCreateAlliance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */