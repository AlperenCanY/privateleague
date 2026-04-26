/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Minimap;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTopFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScenarioAssign_InGame
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioAssign_InGame() {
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
/*  50 */     menuElements.add(new Text_Static(Game.lang.get("AssignProvinces"), CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  53 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  58 */             return ScenarioAssign_InGame.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  63 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  64 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  65 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  70 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  71 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  73 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/*  74 */             nElements.add(new MenuElement_HoverElement(nData));
/*  75 */             nData.clear();
/*     */             
/*  77 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  78 */             nElements.add(new MenuElement_HoverElement(nData));
/*  79 */             nData.clear();
/*     */             
/*  81 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AssignProvinces"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  82 */             nElements.add(new MenuElement_HoverElement(nData));
/*  83 */             nData.clear();
/*     */             
/*  85 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ClickAProvinceOnTheMapToAssignProvinceToCivilization"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  86 */             nElements.add(new MenuElement_HoverElement(nData));
/*  87 */             nData.clear();
/*     */             
/*  89 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  93 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  96 */             setText("Back");
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 101 */             GameCivs.sSearch = "";
/* 102 */             Game.mapBG.requestToDisposeMinimap = true;
/* 103 */             CFG.brushTool = false;
/*     */             
/* 105 */             Game.menuManager.setViewID(View.IN_GAME);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 110 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 111 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 113 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ManageCivilizations"), Colors.HOVER_GOLD));
/* 114 */             nElements.add(new MenuElement_HoverElement(nData));
/* 115 */             nData.clear();
/*     */             
/* 117 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 121 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 124 */             oSB.setColor(Colors.getColorTopStats(isActive, getIsHovered()));
/* 125 */             ImageManager.getImage(Images.information).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.information).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.information).getHeight() / 2 + iTranslateY);
/* 126 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 131 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 132 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 134 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/* 135 */             nElements.add(new MenuElement_HoverElement(nData));
/* 136 */             nData.clear();
/*     */             
/* 138 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 139 */             nElements.add(new MenuElement_HoverElement(nData));
/* 140 */             nData.clear();
/*     */             
/* 142 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AssignProvinces"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 143 */             nElements.add(new MenuElement_HoverElement(nData));
/* 144 */             nData.clear();
/*     */             
/* 146 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ClickAProvinceOnTheMapToAssignProvinceToCivilization"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 147 */             nElements.add(new MenuElement_HoverElement(nData));
/* 148 */             nData.clear();
/*     */             
/* 150 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 154 */     menuElements.add(new ButtonTopFlag(CFG.PADDING * 5 + CFG.BUTTON_WIDTH * 3 + Images.boxTitleBORDERWIDTH, CFG.PADDING * 2, true)
/*     */         {
/*     */           protected void drawBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 160 */             return CFG.iCreateScenario_AssignProvinces_Civ;
/*     */           }
/*     */         });
/*     */     
/* 164 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 169 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/*     */ 
/*     */     
/* 172 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public static void actionUpdateData() {
/*     */     try {
/* 177 */       CFG.iCreateScenario_AssignProvinces_Civ = Math.max(0, CFG.iCreateScenario_AssignProvinces_Civ);
/*     */       
/* 179 */       if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince() && 
/* 180 */         Game.getProvince(Game.iActiveProvince).getCivID() != CFG.iCreateScenario_AssignProvinces_Civ) {
/* 181 */         if ((Game.getProvince(Game.iActiveProvince)).isCapital) {
/* 182 */           if (CFG.brushTool) {
/* 183 */             if (!CFG.actionBrush) {
/* 184 */               Dialog.setDialogType(Dialog.DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
/*     */             }
/*     */           } else {
/*     */             
/* 188 */             Dialog.setDialogType(Dialog.DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
/*     */           } 
/*     */         } else {
/*     */           
/* 192 */           if (Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 193 */             int tCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/* 194 */             Game.getProvince(Game.iActiveProvince).setCivID(CFG.iCreateScenario_AssignProvinces_Civ);
/*     */             
/* 196 */             Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("buildCivilizationsRegion" + tCivID, tCivID)
/*     */                 {
/*     */                   public void update() {
/* 199 */                     CivilizationRegionsManager.buildCivilizationsRegion(this.id);
/*     */                     
/* 201 */                     Game.updateProvincesInView = true;
/* 202 */                     CivilizationRegionsManager.updateRegionsInView = true;
/*     */                   }
/*     */                 });
/*     */           } else {
/*     */             
/* 207 */             Game.getProvince(Game.iActiveProvince).setCivID(CFG.iCreateScenario_AssignProvinces_Civ);
/*     */           } 
/*     */           
/* 210 */           Game.updateProvinceBorder(Game.iActiveProvince);
/*     */           
/* 212 */           if (CFG.iCreateScenario_AssignProvinces_Civ > 0) {
/* 213 */             Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("buildCivilizationsRegion" + CFG.iCreateScenario_AssignProvinces_Civ, CFG.iCreateScenario_AssignProvinces_Civ)
/*     */                 {
/*     */                   public void update() {
/* 216 */                     CivilizationRegionsManager.buildCivilizationsRegion(this.id);
/*     */                     
/* 218 */                     Game.updateProvincesInView = true;
/* 219 */                     CivilizationRegionsManager.updateRegionsInView = true;
/*     */                   }
/*     */                 });
/*     */           }
/*     */         }
/*     */       
/*     */       }
/* 226 */     } catch (IndexOutOfBoundsException ex) {
/* 227 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioAssign_InGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */