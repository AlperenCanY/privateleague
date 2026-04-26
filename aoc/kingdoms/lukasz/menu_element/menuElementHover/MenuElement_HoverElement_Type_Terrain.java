/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.List;
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_Terrain implements MenuElement_HoverElement_Type {
/*    */   private int iTerrainID;
/*    */   private int iTerrainID2;
/* 13 */   private int offsetLeft = 0;
/* 14 */   private int offsetRight = 0;
/*    */   
/* 16 */   private int iWidth = 0;
/* 17 */   private int iHeight = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement_Type_Terrain(int iTerrainID, int provinceID, int offsetLeft, int offsetRight) {
/* 22 */     this.iTerrainID = iTerrainID;
/* 23 */     this.iTerrainID2 = Math.max(0, provinceID) % ((List)Game.terrainManager.terrainImages.get(iTerrainID)).size();
/* 24 */     this.offsetLeft = offsetLeft;
/* 25 */     this.offsetRight = offsetRight;
/*    */     
/* 27 */     this.iWidth = (int)(((Image)((List<Image>)Game.terrainManager.terrainImages.get(iTerrainID)).get(this.iTerrainID2)).getWidth() * CFG.CIV_FLAG_HEIGHT * getImageScale() / ((Image)((List<Image>)Game.terrainManager.terrainImages.get(iTerrainID)).get(this.iTerrainID2)).getHeight());
/* 28 */     this.iHeight = (int)(((Image)((List<Image>)Game.terrainManager.terrainImages.get(iTerrainID)).get(this.iTerrainID2)).getHeight() * CFG.CIV_FLAG_HEIGHT * getImageScale() / ((Image)((List<Image>)Game.terrainManager.terrainImages.get(iTerrainID)).get(this.iTerrainID2)).getHeight());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 35 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/* 36 */     ((Image)((List<Image>)Game.terrainManager.terrainImages.get(this.iTerrainID)).get(this.iTerrainID2)).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING + CFG.PADDING / 2 + CFG.TEXT_HEIGHT / 2 - this.iHeight / 2, this.iWidth, this.iHeight);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 42 */     return this.offsetRight + this.offsetLeft + this.iWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 47 */     return CFG.TEXT_HEIGHT + CFG.PADDING;
/*    */   }
/*    */   
/*    */   private final float getImageScale() {
/* 51 */     return CFG.TEXT_HEIGHT / CFG.CIV_FLAG_HEIGHT;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Terrain.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */