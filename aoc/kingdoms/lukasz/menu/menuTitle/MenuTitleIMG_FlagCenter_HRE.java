/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitleIMG_FlagCenter_HRE
/*    */   extends MenuTitleIMG
/*    */ {
/* 18 */   public int allianceID = 0;
/*    */   public String sText2;
/*    */   public int flagWidth;
/*    */   public int flagHeight;
/* 22 */   public int iText2Width = 0;
/*    */   
/*    */   public MenuTitleIMG_FlagCenter_HRE(int allianceID, String sText, String sText2, boolean moveable, boolean resizable, int imageID) {
/* 25 */     super(sText, moveable, resizable, imageID);
/*    */     
/* 27 */     this.allianceID = allianceID;
/*    */     
/* 29 */     this.fontID = CFG.FONT_BOLD;
/*    */     
/* 31 */     this.sText2 = sText2;
/*    */     
/* 33 */     this.flagHeight = getHeight() - Images.boxTitleBORDERWIDTH;
/* 34 */     float tScale = this.flagHeight / CFG.CIV_FLAG_HEIGHT;
/* 35 */     this.flagWidth = (int)(CFG.CIV_FLAG_WIDTH * tScale);
/*    */     
/* 37 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 38 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sText2);
/* 39 */     this.iText2Width = (int)glyphLayout.width;
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 44 */     super.draw(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/*    */     try {
/* 47 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 49 */       ((Image)Game.alliancesSpecial_Flag.get(this.allianceID)).getTexture().bind(1);
/* 50 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 52 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 53 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + Images.boxTitleBORDERWIDTH, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 54 */       oSB.setColor(Color.WHITE);
/*    */       
/* 56 */       oSB.flush();
/* 57 */       oSB.setShader(Renderer.shaderDefault);
/*    */ 
/*    */       
/* 60 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 62 */       ImageManager.getImage(Images.titleFlagOver).getTexture().bind(1);
/* 63 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 65 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F));
/* 66 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 67 */       oSB.setColor(Color.WHITE);
/*    */       
/* 69 */       oSB.flush();
/* 70 */       oSB.setShader(Renderer.shaderDefault);
/* 71 */     } catch (Exception exception) {}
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
/* 82 */     Renderer.drawText(oSB, this.fontID, getText(), nPosX + nWidth / 2 - getTextWidth() / 2, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), getColorText(titleStatus));
/* 83 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText2, nPosX + nWidth / 2 - this.iText2Width / 2, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*    */   }
/*    */   
/*    */   public int getFlagCivID() {
/* 87 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_FlagCenter_HRE.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */