/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.List;
/*    */ 
/*    */ public class MenuTitleIMG_Terrain
/*    */   extends MenuTitleIMG {
/*    */   public String sText2;
/* 21 */   public int iText2Width = 0;
/*    */   
/*    */   public int iText2Height;
/*    */   
/*    */   public int flagWidth;
/*    */   
/*    */   public MenuTitleIMG_Terrain(String sText, String sText2, boolean moveable, boolean resizable, int imageID, int terrainID, int provinceID) {
/* 28 */     super(sText, moveable, resizable, imageID);
/*    */     
/* 30 */     this.terrainID = terrainID;
/* 31 */     this.terrainID2 = provinceID % ((List)Game.terrainManager.terrainImages.get(terrainID)).size();
/* 32 */     this.fontID = CFG.FONT_BOLD;
/*    */     
/* 34 */     this.sText2 = sText2;
/*    */     
/* 36 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 37 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sText2);
/* 38 */     this.iText2Width = (int)glyphLayout.width;
/* 39 */     this.iText2Height = (int)glyphLayout.height;
/*    */     
/* 41 */     this.flagHeight = getHeight() - Images.boxTitleBORDERWIDTH;
/* 42 */     float tScale = this.flagHeight / ((Image)((List<Image>)Game.terrainManager.terrainImages.get(terrainID)).get(this.terrainID2)).getHeight();
/* 43 */     this.flagWidth = (int)(((Image)((List<Image>)Game.terrainManager.terrainImages.get(terrainID)).get(this.terrainID2)).getWidth() * tScale);
/*    */   }
/*    */   public int flagHeight; public int terrainID; public int terrainID2;
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 48 */     ImageManager.getImage(this.imageID).draw(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*    */     
/* 50 */     drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/*    */     try {
/* 53 */       oSB.setShader(Renderer.shaderAlpha);
/*    */       
/* 55 */       ((Image)((List<Image>)Game.terrainManager.terrainImages.get(this.terrainID)).get(this.terrainID2)).getTexture().bind(1);
/* 56 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 58 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/* 59 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 60 */       Images.gradientXY.draw(oSB, nPosX, nPosY - getHeight() + Images.boxTitleBORDERWIDTH, this.flagWidth, this.flagHeight);
/* 61 */       oSB.setColor(Color.WHITE);
/*    */       
/* 63 */       oSB.flush();
/* 64 */       oSB.setShader(Renderer.shaderDefault);
/* 65 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
/*    */ 
/*    */ 
/*    */     
/* 69 */     drawText(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */   }
/*    */ 
/*    */   
/*    */   public void drawText(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 74 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/* 75 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX + CFG.PADDING, 1 + nPosY - this.iText2Height - CFG.PADDING * 3, this.iText2Width + CFG.PADDING * 2, this.iText2Height + CFG.PADDING * 2, 1.0F);
/* 76 */     oSB.setColor(Color.WHITE);
/* 77 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText2, nPosX + CFG.PADDING * 2, 1 + nPosY - this.iText2Height - CFG.PADDING * 2, MenuTitle.colorHovered);
/*    */     
/* 79 */     Renderer.drawText(oSB, this.fontID, getText(), nPosX + nWidth / 2 - getTextWidth() / 2, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), getColorText(titleStatus));
/* 80 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, InGame_Battle.sDay, nPosX + nWidth / 2 - InGame_Battle.iDayWidth / 2, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_Terrain.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */