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
/*     */ import aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland.ScenarioWasteland;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioAssign
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioAssign() {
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
/*  58 */             return ScenarioAssign.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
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
/*  96 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 101 */             GameCivs.sSearch = "";
/* 102 */             Game.mapBG.requestToDisposeMinimap = true;
/* 103 */             CFG.brushTool = false;
/* 104 */             ScenarioWasteland.lUndo.clear();
/*     */             
/* 106 */             Game.menuManager.setViewID(View.SCENARIO_CIVILIZATIONS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 111 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 112 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 114 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ManageCivilizations"), Colors.HOVER_GOLD));
/* 115 */             nElements.add(new MenuElement_HoverElement(nData));
/* 116 */             nData.clear();
/*     */             
/* 118 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 122 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 125 */             oSB.setColor(Colors.getColorTopStats(isActive, getIsHovered()));
/* 126 */             ImageManager.getImage(Images.information).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.information).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.information).getHeight() / 2 + iTranslateY);
/* 127 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 132 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 133 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 135 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/* 136 */             nElements.add(new MenuElement_HoverElement(nData));
/* 137 */             nData.clear();
/*     */             
/* 139 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 140 */             nElements.add(new MenuElement_HoverElement(nData));
/* 141 */             nData.clear();
/*     */             
/* 143 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AssignProvinces"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 144 */             nElements.add(new MenuElement_HoverElement(nData));
/* 145 */             nData.clear();
/*     */             
/* 147 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ClickAProvinceOnTheMapToAssignProvinceToCivilization"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 148 */             nElements.add(new MenuElement_HoverElement(nData));
/* 149 */             nData.clear();
/*     */             
/* 151 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 155 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 158 */             setText(Game.lang.get("Next"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 163 */             Game.mapBG.requestToDisposeMinimap = true;
/* 164 */             CFG.brushTool = false;
/* 165 */             ScenarioWasteland.lUndo.clear();
/*     */             
/* 167 */             Game.menuManager.setViewID(View.SCENARIO_SETTINGS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 172 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 173 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 175 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ScenarioSettings"), Colors.HOVER_GOLD));
/* 176 */             nElements.add(new MenuElement_HoverElement(nData));
/* 177 */             nData.clear();
/*     */             
/* 179 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 183 */     menuElements.add(new ButtonTopFlag(CFG.PADDING * 5 + CFG.BUTTON_WIDTH * 3 + Images.boxTitleBORDERWIDTH, CFG.PADDING * 2, true)
/*     */         {
/*     */           protected void drawBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 189 */             return CFG.iCreateScenario_AssignProvinces_Civ;
/*     */           }
/*     */         });
/*     */     
/* 193 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 198 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/* 199 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, true);
/*     */     
/* 201 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */   
/*     */   public static void actionUpdateData(boolean addUndo) {
/*     */     try {
/* 206 */       if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince() && Game.getProvince(Game.iActiveProvince).getWasteland() < 0 && 
/* 207 */         Game.getProvince(Game.iActiveProvince).getCivID() != CFG.iCreateScenario_AssignProvinces_Civ) {
/* 208 */         if ((Game.getProvince(Game.iActiveProvince)).isCapital) {
/* 209 */           if (CFG.brushTool) {
/* 210 */             if (!CFG.actionBrush) {
/* 211 */               Dialog.setDialogType(Dialog.DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
/*     */             }
/*     */           } else {
/*     */             
/* 215 */             Dialog.setDialogType(Dialog.DialogType.CREATE_SCENARIO_ASSIGN_CIVILIZATION);
/*     */           } 
/*     */         } else {
/*     */           
/* 219 */           if (addUndo) {
/* 220 */             addUndo(Game.iActiveProvince);
/*     */           }
/*     */           
/* 223 */           if (Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 224 */             int tCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/* 225 */             Game.getProvince(Game.iActiveProvince).setCivID_RemoveOldAddNewToCiv(CFG.iCreateScenario_AssignProvinces_Civ);
/*     */             
/* 227 */             Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("buildCivilizationsRegion" + tCivID, tCivID)
/*     */                 {
/*     */                   public void update() {
/* 230 */                     CivilizationRegionsManager.buildCivilizationsRegion(this.id);
/*     */                     
/* 232 */                     Game.updateProvincesInView = true;
/* 233 */                     CivilizationRegionsManager.updateRegionsInView = true;
/*     */                   }
/*     */                 });
/*     */           } else {
/*     */             
/* 238 */             Game.getProvince(Game.iActiveProvince).setCivID_RemoveOldAddNewToCiv(CFG.iCreateScenario_AssignProvinces_Civ);
/*     */           } 
/*     */           
/* 241 */           Game.updateProvinceBorder(Game.iActiveProvince);
/*     */           
/* 243 */           if (CFG.iCreateScenario_AssignProvinces_Civ > 0) {
/* 244 */             Game.gameThreadUpdate.addSimpleTask(new Game.SimpleTask("buildCivilizationsRegion" + CFG.iCreateScenario_AssignProvinces_Civ, CFG.iCreateScenario_AssignProvinces_Civ)
/*     */                 {
/*     */                   public void update() {
/* 247 */                     CivilizationRegionsManager.buildCivilizationsRegion(this.id);
/*     */                     
/* 249 */                     Game.updateProvincesInView = true;
/* 250 */                     CivilizationRegionsManager.updateRegionsInView = true;
/*     */                   }
/*     */                 });
/*     */           }
/*     */         }
/*     */       
/*     */       }
/* 257 */     } catch (IndexOutOfBoundsException ex) {
/* 258 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void addUndo(int nProvinceID) {
/* 263 */     if (nProvinceID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 267 */     if (Game.getProvince(nProvinceID).getCivID() != CFG.iCreateScenario_AssignProvinces_Civ) {
/* 268 */       if (ScenarioWasteland.lUndo.size() > 50) {
/* 269 */         ScenarioWasteland.lUndo.remove(0);
/*     */       }
/*     */       
/* 272 */       ScenarioWasteland.lUndo.add(new ScenarioWasteland.Undo(nProvinceID, Game.getProvince(nProvinceID).getCivID()));
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void popUndo() {
/* 277 */     if (ScenarioWasteland.lUndo.size() > 0) {
/* 278 */       int tempCivID = CFG.iCreateScenario_AssignProvinces_Civ;
/*     */       
/* 280 */       Game.iActiveProvince = ((ScenarioWasteland.Undo)ScenarioWasteland.lUndo.get(ScenarioWasteland.lUndo.size() - 1)).iProvinceID;
/* 281 */       CFG.iCreateScenario_AssignProvinces_Civ = ((ScenarioWasteland.Undo)ScenarioWasteland.lUndo.get(ScenarioWasteland.lUndo.size() - 1)).iState;
/* 282 */       actionUpdateData(false);
/* 283 */       CFG.iCreateScenario_AssignProvinces_Civ = tempCivID;
/*     */       
/* 285 */       if (!Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 286 */         Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*     */       }
/*     */       
/* 289 */       ScenarioWasteland.lUndo.remove(ScenarioWasteland.lUndo.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioAssign.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */