/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitleIMG_FlagCenter
/*    */   extends MenuTitleIMG
/*    */ {
/*    */   public String sText2;
/*    */   public int flagWidth;
/*    */   public int flagHeight;
/* 20 */   public int iText2Width = 0;
/*    */   
/*    */   public MenuTitleIMG_FlagCenter(String sText, String sText2, boolean moveable, boolean resizable, int imageID) {
/* 23 */     super(sText, moveable, resizable, imageID);
/*    */     
/* 25 */     this.fontID = CFG.FONT_BOLD;
/*    */     
/* 27 */     this.sText2 = sText2;
/*    */     
/* 29 */     this.flagHeight = getHeight() - Images.boxTitleBORDERWIDTH;
/* 30 */     float tScale = this.flagHeight / CFG.CIV_FLAG_HEIGHT;
/* 31 */     this.flagWidth = (int)(CFG.CIV_FLAG_WIDTH * tScale);
/*    */     
/* 33 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 34 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sText2);
/* 35 */     this.iText2Width = (int)glyphLayout.width;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 40 */     super.draw(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/*    */     try {
/* 43 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 45 */       Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/* 46 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 48 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 49 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + Images.boxTitleBORDERWIDTH, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 50 */       oSB.setColor(Color.WHITE);
/*    */       
/* 52 */       oSB.flush();
/* 53 */       oSB.setShader(Renderer.shaderDefault);
/*    */ 
/*    */       
/* 56 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 58 */       ImageManager.getImage(Images.titleFlagOver).getTexture().bind(1);
/* 59 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 61 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/* 62 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 63 */       oSB.setColor(Color.WHITE);
/*    */       
/* 65 */       oSB.flush();
/* 66 */       oSB.setShader(Renderer.shaderDefault);
/* 67 */     } catch (Exception exception) {}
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
/* 78 */     Renderer.drawText(oSB, this.fontID, getText(), nPosX + nWidth / 2 - getTextWidth() / 2, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), getColorText(titleStatus));
/* 79 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText2, nPosX + nWidth / 2 - this.iText2Width / 2, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*    */   }
/*    */   
/*    */   public int getFlagCivID() {
/* 83 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_FlagCenter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */