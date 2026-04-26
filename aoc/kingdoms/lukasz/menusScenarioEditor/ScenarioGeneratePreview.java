/*    */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.View;
/*    */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class ScenarioGeneratePreview
/*    */   extends Menu
/*    */ {
/*    */   public ScenarioGeneratePreview() {
/* 19 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 21 */     menuElements.add(new Empty(0, 0, 1, 1));
/*    */     
/* 23 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 28 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*    */     
/*    */     try {
/* 31 */       Game.mapBG.previewTexture_Generate(oSB);
/* 32 */     } catch (Exception ex) {
/* 33 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/*    */     try {
/* 37 */       Game.mapScenarios.loadScenarios(false);
/* 38 */     } catch (Exception ex) {
/* 39 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */ 
/*    */     
/* 43 */     Game.menuManager.setViewIDWithoutAnimation(View.EDITOR_SCENARIOS_LIST);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioGeneratePreview.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */