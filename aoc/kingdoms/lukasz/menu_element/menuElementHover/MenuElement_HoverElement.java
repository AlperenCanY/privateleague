/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement
/*    */ {
/*    */   private List<MenuElement_HoverElement_Type> lElements;
/* 11 */   private int iMaxHeight = 0;
/*    */ 
/*    */   
/*    */   public boolean drawElement = true;
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement(List<MenuElement_HoverElement_Type> nElements) {
/* 18 */     this.lElements = new ArrayList<>();
/*    */     
/* 20 */     for (int i = 0; i < nElements.size(); i++) {
/* 21 */       this.lElements.add(nElements.get(i));
/* 22 */       this.iMaxHeight = Math.max(this.iMaxHeight, ((MenuElement_HoverElement_Type)nElements.get(i)).getHeight());
/*    */     } 
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement(List<MenuElement_HoverElement_Type> nElements, boolean drawElement) {
/* 27 */     this.drawElement = drawElement;
/*    */     
/* 29 */     this.lElements = new ArrayList<>();
/*    */     
/* 31 */     for (int i = 0; i < nElements.size(); i++) {
/* 32 */       this.lElements.add(nElements.get(i));
/* 33 */       this.iMaxHeight = Math.max(this.iMaxHeight, ((MenuElement_HoverElement_Type)nElements.get(i)).getHeight());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 40 */     for (int i = 0, tX = 0; i < this.lElements.size(); i++) {
/* 41 */       ((MenuElement_HoverElement_Type)this.lElements.get(i)).draw(oSB, nPosX + tX, nPosY, nAlpha, iMaxWidth);
/* 42 */       tX += ((MenuElement_HoverElement_Type)this.lElements.get(i)).getWidth();
/*    */     } 
/*    */   }
/*    */   
/*    */   public final int getWidth() {
/* 47 */     int out = 0;
/*    */     
/* 49 */     for (int i = 0; i < this.lElements.size(); i++) {
/* 50 */       out += ((MenuElement_HoverElement_Type)this.lElements.get(i)).getWidth();
/*    */     }
/*    */     
/* 53 */     return out;
/*    */   }
/*    */   
/*    */   public int getHeight() {
/* 57 */     return this.iMaxHeight;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */