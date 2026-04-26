/*    */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Text_StaticGoods_ProgressBar
/*    */   extends Text_StaticGoods
/*    */ {
/* 13 */   public float fPerc = 0.0F;
/*    */   
/* 15 */   public static Color progressBarBG = new Color(0.09803922F, 0.09803922F, 0.15686275F, 1.0F);
/* 16 */   public Color progressBar = new Color(0.29411766F, 0.49019608F, 0.64705884F, 1.0F);
/*    */   
/*    */   public Text_StaticGoods_ProgressBar(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, float fPerc, int iCurrent) {
/* 19 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight, iCurrent);
/*    */     
/* 21 */     this.fPerc = fPerc;
/* 22 */     this.iCurrent = iCurrent;
/*    */     
/* 24 */     if (fPerc < 0.25F) {
/* 25 */       this.progressBar = new Color(0.8039216F, 0.19607843F, 0.003921569F, 1.0F);
/*    */     }
/* 27 */     else if (fPerc < 0.55F) {
/* 28 */       this.progressBar = new Color(1.0F, 0.52156866F, 0.20784314F, 1.0F);
/*    */     }
/* 30 */     else if (fPerc < 0.75F) {
/* 31 */       this.progressBar = new Color(1.0F, 0.78431374F, 0.003921569F, 1.0F);
/*    */     }
/* 33 */     else if (fPerc < 0.98F) {
/* 34 */       this.progressBar = new Color(0.09803922F, 0.78431374F, 0.039215688F, 1.0F);
/*    */     } else {
/*    */       
/* 37 */       this.progressBar = new Color(0.09019608F, 0.5882353F, 0.023529412F, 1.0F);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Text_StaticGoods_ProgressBar(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, float fPerc, int iCurrent, boolean worldShare) {
/* 42 */     super(sText, fontID, iTextPositionX, iPosX, iPosY, iWidth, iHeight, iCurrent);
/*    */     
/* 44 */     this.fPerc = fPerc;
/* 45 */     this.iCurrent = iCurrent;
/*    */     
/* 47 */     if (fPerc < 0.05F) {
/* 48 */       this.progressBar = new Color(0.8039216F, 0.19607843F, 0.003921569F, 1.0F);
/*    */     }
/* 50 */     else if (fPerc < 0.125F) {
/* 51 */       this.progressBar = new Color(1.0F, 0.52156866F, 0.20784314F, 1.0F);
/*    */     }
/* 53 */     else if (fPerc < 0.2F) {
/* 54 */       this.progressBar = new Color(1.0F, 0.78431374F, 0.003921569F, 1.0F);
/*    */     }
/* 56 */     else if (fPerc < 0.3F) {
/* 57 */       this.progressBar = new Color(0.09803922F, 0.78431374F, 0.039215688F, 1.0F);
/*    */     } else {
/*    */       
/* 60 */       this.progressBar = new Color(0.09019608F, 0.5882353F, 0.023529412F, 1.0F);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void drawBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 67 */     super.drawBG(oSB, iTranslateX, iTranslateY, isActive);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 72 */     oSB.setColor(progressBarBG);
/* 73 */     ImageManager.getImage(Images.progressBar).draw(oSB, 
/* 74 */         getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBar).getWidth() / 2 + iTranslateX, 
/* 75 */         getPosY() + getHeight() / 2 - (this.iTextHeight + CFG.PADDING + ImageManager.getImage(Images.progressBarOver).getHeight()) / 2 + this.iTextHeight + CFG.PADDING + (ImageManager.getImage(Images.progressBarOver).getHeight() - ImageManager.getImage(Images.progressBar).getHeight()) / 2 + iTranslateY);
/*    */     
/* 77 */     oSB.setColor(this.progressBar);
/* 78 */     ImageManager.getImage(Images.progressBar).draw2(oSB, 
/* 79 */         getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBar).getWidth() / 2 + iTranslateX, 
/* 80 */         getPosY() + getHeight() / 2 - (this.iTextHeight + CFG.PADDING + ImageManager.getImage(Images.progressBarOver).getHeight()) / 2 + this.iTextHeight + CFG.PADDING + (ImageManager.getImage(Images.progressBarOver).getHeight() - ImageManager.getImage(Images.progressBar).getHeight()) / 2 + iTranslateY, 
/* 81 */         (int)(ImageManager.getImage(Images.progressBar).getWidth() * this.fPerc), 
/* 82 */         ImageManager.getImage(Images.progressBar).getHeight());
/*    */ 
/*    */     
/* 85 */     oSB.setColor(Color.WHITE);
/*    */     
/* 87 */     ImageManager.getImage(Images.progressBarOver).draw(oSB, 
/* 88 */         getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarOver).getWidth() / 2 + iTranslateX, 
/* 89 */         getPosY() + getHeight() / 2 - (this.iTextHeight + CFG.PADDING + ImageManager.getImage(Images.progressBarOver).getHeight()) / 2 + this.iTextHeight + CFG.PADDING + iTranslateY);
/*    */     
/* 91 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - (this.iTextHeight + CFG.PADDING + ImageManager.getImage(Images.progressBarOver).getHeight()) / 2 + iTranslateY, getIsHovered() ? getColor(isActive) : this.progressBar);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_StaticGoods_ProgressBar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */