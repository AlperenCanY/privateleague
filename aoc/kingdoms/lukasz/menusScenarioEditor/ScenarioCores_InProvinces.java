/*    */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menusMapEditor.EditorSelectProvinces;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ScenarioCores_InProvinces
/*    */   extends Menu
/*    */ {
/*    */   public ScenarioCores_InProvinces() {
/* 29 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 31 */     int paddingLeft = CFG.PADDING * 2;
/* 32 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*    */     
/* 34 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/* 35 */     int menuX = CFG.PADDING * 4;
/* 36 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 5;
/*    */     
/* 38 */     int buttonYPadding = CFG.PADDING * 2;
/* 39 */     int buttonY = buttonYPadding;
/*    */     
/* 41 */     List<Integer> tCores = new ArrayList<>();
/*    */     int i;
/* 43 */     for (i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/* 44 */       for (int j = 0; j < (Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue())).iCoresSize; j++) {
/* 45 */         if (!tCores.contains(Integer.valueOf(Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).getCore(j)))) {
/* 46 */           tCores.add(Integer.valueOf(Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).getCore(j)));
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 51 */     for (i = 0; i < tCores.size(); i++) {
/* 52 */       menuElements.add(new ButtonMain(Game.getCiv(((Integer)tCores.get(i)).intValue()).getCivName(), 1, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true) {
/* 53 */             int id = 0;
/*    */ 
/*    */             
/*    */             public void buildElementHover() {
/* 57 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 58 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*    */               
/* 60 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Remove") + ": " + Game.lang.get("Core"), Colors.HOVER_GOLD));
/* 61 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.x, CFG.PADDING, 0));
/* 62 */               nElements.add(new MenuElement_HoverElement(nData));
/* 63 */               nData.clear();
/*    */               
/* 65 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*    */             }
/*    */ 
/*    */             
/*    */             public void setCurrent(int nCurrent) {
/* 70 */               this.id = nCurrent;
/*    */             }
/*    */ 
/*    */             
/*    */             public void actionElement() {
/* 75 */               for (int i = 0; i < EditorSelectProvinces.selectedProvinces.size(); i++) {
/* 76 */                 Game.getProvince(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue()).removeCore_ScenarioEditor(this.id);
/* 77 */                 ProvinceDrawDetails.updateDrawProvinceDetails_ScenarioCores(((Integer)EditorSelectProvinces.selectedProvinces.get(i)).intValue());
/*    */               } 
/*    */               
/* 80 */               Game.menuManager.addToastPositive(Game.lang.get("Removed"), "", Images.v);
/*    */               
/* 82 */               Game.menuManager.rebuildScenarioCoresList_InProvince();
/*    */             }
/*    */           });
/* 85 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)tCores.get(i)).intValue());
/* 86 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*    */     } 
/*    */     
/* 89 */     initMenu(new MenuTitle(Game.lang.get("Cores"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, (menuElements.size() > 0), false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 94 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 95 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 96 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioCores_InProvinces.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */