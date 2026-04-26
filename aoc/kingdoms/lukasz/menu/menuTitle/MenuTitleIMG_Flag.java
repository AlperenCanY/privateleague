/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitleIMG_Flag
/*    */   extends MenuTitleIMG
/*    */ {
/*    */   public String sText2;
/*    */   public int flagWidth;
/*    */   public int flagHeight;
/*    */   
/*    */   public MenuTitleIMG_Flag(String sText, String sText2, boolean moveable, boolean resizable, int imageID) {
/* 21 */     super(sText2, moveable, resizable, imageID);
/*    */     
/* 23 */     this.fontID = CFG.FONT_BOLD;
/*    */     
/* 25 */     this.sText2 = sText;
/*    */     
/* 27 */     this.flagHeight = getHeight() - Images.boxTitleBORDERWIDTH;
/* 28 */     float tScale = this.flagHeight / CFG.CIV_FLAG_HEIGHT;
/* 29 */     this.flagWidth = (int)(CFG.CIV_FLAG_WIDTH * tScale);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 34 */     super.draw(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/*    */     try {
/* 37 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 39 */       if (getFlagCivID() < 0) {
/* 40 */         ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*    */       } else {
/* 42 */         Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*    */       } 
/* 44 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 46 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 47 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 48 */       oSB.setColor(Color.WHITE);
/*    */       
/* 50 */       oSB.flush();
/* 51 */       oSB.setShader(Renderer.shaderDefault);
/*    */ 
/*    */       
/* 54 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 56 */       ImageManager.getImage(Images.titleFlagOver).getTexture().bind(1);
/* 57 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 59 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/* 60 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 61 */       oSB.setColor(Color.WHITE);
/*    */       
/* 63 */       oSB.flush();
/* 64 */       oSB.setShader(Renderer.shaderDefault);
/* 65 */     } catch (Exception exception) {}
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 77 */     Renderer.drawText(oSB, this.fontID, getText2(), nPosX + this.flagWidth + CFG.PADDING, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), getColorText(titleStatus));
/* 78 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, getText(), nPosX + this.flagWidth + CFG.PADDING, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*    */   }
/*    */   
/*    */   public int getFlagCivID() {
/* 82 */     return 0;
/*    */   }
/*    */   
/*    */   public String getText2() {
/* 86 */     return this.sText2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_Flag.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */