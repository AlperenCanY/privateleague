/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBuilding;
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
/*     */ public class ScenarioBuildings_List
/*     */   extends Menu
/*     */ {
/*  27 */   public int iProvinceID = 0;
/*     */   
/*     */   public ScenarioBuildings_List() {
/*  30 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  32 */     int paddingLeft = CFG.PADDING * 2;
/*  33 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  35 */     int menuX = CFG.PADDING * 4;
/*  36 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  38 */     int buttonYPadding = CFG.PADDING * 2;
/*  39 */     int buttonY = buttonYPadding;
/*     */     
/*  41 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  43 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  45 */     if (Game.iActiveProvince >= 0) {
/*  46 */       this.iProvinceID = Game.iActiveProvince;
/*     */     } else {
/*     */       
/*  49 */       this.iProvinceID = -1;
/*     */     } 
/*     */     
/*  52 */     if (this.iProvinceID >= 0) {
/*     */       try {
/*  54 */         for (int i = 0; i < BuildingsManager.buildingsSize; i++) {
/*  55 */           for (int j = 0; j < ((Integer)BuildingsManager.buildingSize.get(i)).intValue(); j++) {
/*  56 */             if (!((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).UniqueCapitalBuilding && (
/*  57 */               Game.getProvince(this.iProvinceID).buildingBuilt(i, j) || ((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredTechID[j] < 0 || Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).getTechResearched(((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredTechID[j]))) {
/*  58 */               menuElements.add(new ButtonBuilding(Game.getProvince(this.iProvinceID).buildingBuilt(i, j), i, j, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true, true)
/*     */                   {
/*     */                     public void actionElement() {
/*  61 */                       if (EditorSelectProvinces.selectedProvinces.size() > 0) {
/*  62 */                         for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/*  63 */                           int provID = ((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue();
/*     */                           
/*  65 */                           if (provID >= 0) {
/*  66 */                             if (ScenarioDiplomacy.goBackTo == View.IN_GAME) {
/*  67 */                               if (Game.getProvince(provID).buildingBuilt(getValue1(), getValue2())) {
/*  68 */                                 Game.getProvince(provID).destroyBuilding(getValue1(), getValue2());
/*     */                               } else {
/*     */                                 
/*  71 */                                 Game.getProvince(provID).addNewBuilding_LoadScenario(new ProvinceConstructedBuilding(getValue1(), getValue2()));
/*     */                               }
/*     */                             
/*     */                             }
/*  75 */                             else if (Game.getProvince(provID).buildingBuilt(getValue1(), getValue2())) {
/*  76 */                               Game.getProvince(provID).destroyBuilding_ScenarioEditor(getValue1(), getValue2());
/*     */                             } else {
/*     */                               
/*  79 */                               Game.getProvince(provID).addNewBuilding(new ProvinceConstructedBuilding(getValue1(), getValue2()));
/*     */                             } 
/*     */ 
/*     */                             
/*  83 */                             this.built = Game.getProvince(provID).buildingBuilt(getValue1(), getValue2());
/*     */                           }
/*     */                         
/*     */                         }
/*     */                       
/*  88 */                       } else if (ScenarioBuildings_List.this.iProvinceID >= 0) {
/*  89 */                         if (ScenarioDiplomacy.goBackTo == View.IN_GAME) {
/*  90 */                           if (Game.getProvince(ScenarioBuildings_List.this.iProvinceID).buildingBuilt(getValue1(), getValue2())) {
/*  91 */                             Game.getProvince(ScenarioBuildings_List.this.iProvinceID).destroyBuilding(getValue1(), getValue2());
/*     */                           } else {
/*     */                             
/*  94 */                             Game.getProvince(ScenarioBuildings_List.this.iProvinceID).addNewBuilding_LoadScenario(new ProvinceConstructedBuilding(getValue1(), getValue2()));
/*     */                           }
/*     */                         
/*     */                         }
/*  98 */                         else if (Game.getProvince(ScenarioBuildings_List.this.iProvinceID).buildingBuilt(getValue1(), getValue2())) {
/*  99 */                           Game.getProvince(ScenarioBuildings_List.this.iProvinceID).destroyBuilding_ScenarioEditor(getValue1(), getValue2());
/*     */                         } else {
/*     */                           
/* 102 */                           Game.getProvince(ScenarioBuildings_List.this.iProvinceID).addNewBuilding(new ProvinceConstructedBuilding(getValue1(), getValue2()));
/*     */                         } 
/*     */ 
/*     */                         
/* 106 */                         this.built = Game.getProvince(ScenarioBuildings_List.this.iProvinceID).buildingBuilt(getValue1(), getValue2());
/*     */                       } 
/*     */                     }
/*     */                   });
/*     */               
/* 111 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */             }
/*     */           
/*     */           } 
/*     */         } 
/* 116 */       } catch (Exception ex) {
/* 117 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 122 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, (this.iProvinceID >= 0));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 128 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 129 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 134 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 135 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 136 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 137 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 144 */     super.updateLanguage();
/* 145 */     getTitle().setText((Game.iActiveProvince >= 0) ? Game.getProvince(Game.iActiveProvince).getProvinceName() : Game.lang.get("None"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioBuildings_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */