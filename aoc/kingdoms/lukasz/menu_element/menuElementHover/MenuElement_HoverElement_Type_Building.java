/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_Building
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   public int building;
/*    */   public int buildingID;
/*    */   
/*    */   public MenuElement_HoverElement_Type_Building(int building, int buildingID) {
/* 18 */     this.building = building;
/* 19 */     this.buildingID = buildingID;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 26 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/* 27 */     ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, nPosX, nPosY);
/* 28 */     ImageManager.getImage(Images.buildingsFrame).draw(oSB, nPosX, nPosY);
/*    */     
/* 30 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 35 */     return ImageManager.getImage(Images.buildingsFrame).getWidth();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 40 */     return ImageManager.getImage(Images.buildingsFrame).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Building.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */