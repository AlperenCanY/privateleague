/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_DescScenarios
/*    */   extends Text_Desc
/*    */ {
/*    */   public Text_DescScenarios(String sText, int iPosX, int iPosY, int iWidth) {
/* 12 */     super(sText, iPosX, iPosY, iWidth);
/*    */     
/* 14 */     this.typeOfElement = MenuElement_Type.TRANSPARENT_BACKGROUND;
/*    */   }
/*    */   
/*    */   public Text_DescScenarios(String sText, int iPosX, int iPosY, int iWidth, int fontID) {
/* 18 */     super(sText, iPosX, iPosY, iWidth, fontID);
/*    */     
/* 20 */     this.typeOfElement = MenuElement_Type.TRANSPARENT_BACKGROUND;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 25 */     for (int i = 0; i < this.iLineSize; i++) {
/* 26 */       Renderer.drawTextWithShadow(oSB, this.fontID, this.sLines.get(i), getPosX() + getPadding() + iTranslateX, getPosY() + getPaddingY() + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, getColor(isActive));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void setText(String sText) {
/* 32 */     updateTextPosition();
/*    */     
/* 34 */     this.sLines.clear();
/* 35 */     this.iLineSize = 0;
/* 36 */     this.iTextWidth = 0;
/*    */     
/* 38 */     String[] words = sText.split(" ");
/*    */     
/* 40 */     int textPosX = 0;
/* 41 */     int maxW = getWidth() - getPadding() * 2;
/*    */     
/* 43 */     String currentLine = "";
/*    */     
/* 45 */     for (int i = 0, iSize = words.length; i < iSize; i++) {
/* 46 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), words[i] + " ");
/* 47 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/*    */       
/* 49 */       textPosX += this.iTextWidth;
/*    */       
/* 51 */       if (textPosX < maxW) {
/* 52 */         currentLine = currentLine + words[i] + " ";
/*    */       } else {
/*    */         
/* 55 */         this.sLines.add(currentLine);
/*    */         
/* 57 */         currentLine = words[i] + " ";
/* 58 */         textPosX = this.iTextWidth;
/*    */       } 
/*    */     } 
/*    */     
/* 62 */     if (currentLine.length() > 0) {
/* 63 */       this.sLines.add(currentLine);
/*    */     }
/*    */     
/* 66 */     if (this.sLines.size() > 0 && ((String)this.sLines.get(0)).length() > 0) {
/* 67 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(0));
/* 68 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*    */     } 
/*    */     
/* 71 */     this.iLineSize = this.sLines.size();
/*    */     
/* 73 */     setHeight(this.iTextHeight * this.sLines.size() + (this.sLines.size() - 1) * CFG.PADDING * 2 + getPaddingY() * 2);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_DescScenarios.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */