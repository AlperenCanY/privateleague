/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu_element.button.Button_Preview;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_ScenarioPreview
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   public Button_Preview buttonPreview;
/*    */   
/*    */   public MenuElement_HoverElement_Type_ScenarioPreview(int scenarioID) {
/* 15 */     this.buttonPreview = new Button_Preview(0, 0, scenarioID);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 22 */     this.buttonPreview.draw(oSB, nPosX, nPosY, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 27 */     return this.buttonPreview.getWidth();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 32 */     return this.buttonPreview.getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight2() {
/* 37 */     return this.buttonPreview.getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_ScenarioPreview.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */