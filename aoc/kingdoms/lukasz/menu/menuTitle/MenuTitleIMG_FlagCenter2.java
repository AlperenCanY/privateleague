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
/*    */ public class MenuTitleIMG_FlagCenter2
/*    */   extends MenuTitleIMG
/*    */ {
/*    */   public int flagWidth;
/*    */   public int flagHeight;
/*    */   
/*    */   public MenuTitleIMG_FlagCenter2(String sText, boolean moveable, boolean resizable, int imageID) {
/* 20 */     super(sText, moveable, resizable, imageID);
/*    */     
/* 22 */     this.fontID = CFG.FONT_BOLD;
/*    */     
/* 24 */     this.flagHeight = getHeight() - Images.boxTitleBORDERWIDTH;
/* 25 */     float tScale = this.flagHeight / CFG.CIV_FLAG_HEIGHT;
/* 26 */     this.flagWidth = (int)(CFG.CIV_FLAG_WIDTH * tScale);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 31 */     super.draw(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/*    */     try {
/* 34 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 36 */       Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/* 37 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 39 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 40 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + Images.boxTitleBORDERWIDTH, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 41 */       oSB.setColor(Color.WHITE);
/*    */       
/* 43 */       oSB.flush();
/* 44 */       oSB.setShader(Renderer.shaderDefault);
/*    */ 
/*    */       
/* 47 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 49 */       ImageManager.getImage(Images.titleFlagOver).getTexture().bind(1);
/* 50 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 52 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/* 53 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 54 */       oSB.setColor(Color.WHITE);
/*    */       
/* 56 */       oSB.flush();
/* 57 */       oSB.setShader(Renderer.shaderDefault);
/* 58 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 69 */     Renderer.drawText(oSB, this.fontID, getText(), nPosX + nWidth / 2 - getTextWidth() / 2, 1 + nPosY - getHeight() / 2 + -getTextHeight() / 2, getColorText(titleStatus));
/*    */   }
/*    */   
/*    */   public int getFlagCivID() {
/* 73 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_FlagCenter2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */