/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_Color
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private Color oColor;
/* 13 */   private int offsetLeft = 0;
/* 14 */   private int offsetRight = 0;
/* 15 */   private int iHeight = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement_Type_Color(Color oColor) {
/* 20 */     init(oColor, 0, 0, (int)(CFG.TEXT_HEIGHT * 0.9F));
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Color(Color oColor, int offsetLeft) {
/* 24 */     init(oColor, offsetLeft, CFG.PADDING, (int)(CFG.TEXT_HEIGHT * 0.9F));
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Color(Color oColor, int offsetLeft, int offsetRight) {
/* 28 */     init(oColor, offsetLeft, offsetRight, (int)(CFG.TEXT_HEIGHT * 0.9F));
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Color(Color oColor, int offsetLeft, int offsetRight, int nColorHeight) {
/* 32 */     init(oColor, offsetLeft, offsetRight, nColorHeight);
/*    */   }
/*    */   
/*    */   private final void init(Color oColor, int offsetLeft, int offsetRight, int nHeight) {
/* 36 */     this.oColor = oColor;
/* 37 */     this.offsetLeft = offsetLeft;
/* 38 */     this.offsetRight = offsetRight;
/* 39 */     this.iHeight = nHeight;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 46 */     oSB.setColor(new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/* 47 */     Images.pix.draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING + CFG.PADDING / 2 + (int)((CFG.TEXT_HEIGHT - CFG.TEXT_HEIGHT * 0.9F) / 2.0F), CFG.COLOR_WIDTH, this.iHeight);
/* 48 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 53 */     return this.offsetRight + this.offsetLeft + CFG.COLOR_WIDTH;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 58 */     return CFG.TEXT_HEIGHT + CFG.PADDING;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Color.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */