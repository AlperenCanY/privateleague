/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menus.MainMenu_Stats;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ButtonFlag_Stats
/*    */   extends Button
/*    */ {
/* 25 */   private int flagImgID = 0;
/*    */   
/* 27 */   private int statsFlagID = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public ButtonFlag_Stats(int statsFlagID, int iPosX, int iPosY) {
/* 32 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*    */     
/* 34 */     this.statsFlagID = statsFlagID;
/* 35 */     updateLanguage();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 40 */     drawFlag(oSB, iTranslateX, iTranslateY, isActive);
/*    */   }
/*    */   
/*    */   public int getFlagCivID() {
/* 44 */     return this.statsFlagID;
/*    */   }
/*    */   
/*    */   protected void drawFlag(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 48 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_BELOW) {
/* 49 */       ImageManager.getImage(Images.flagBelow).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(Images.flagBelow).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*    */     }
/*    */     
/* 52 */     oSB.setShader(Renderer.shaderAlpha);
/*    */     
/*    */     try {
/* 55 */       ((Image)MainMenu_Stats.lFlags.get(getFlagCivID())).getTexture().bind(1);
/* 56 */       Gdx.gl.glActiveTexture(33984);
/*    */       
/* 58 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/* 59 */     } catch (Exception exception) {}
/*    */ 
/*    */ 
/*    */     
/* 63 */     oSB.flush();
/* 64 */     oSB.setShader(Renderer.shaderDefault);
/*    */     
/* 66 */     ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*    */     
/* 68 */     if (getIsHovered() || isActive) {
/* 69 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/* 70 */       ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*    */     } 
/* 72 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public static int getButtonWidth() {
/* 76 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getWidth();
/*    */   }
/*    */   
/*    */   public static int getButtonHeight() {
/* 80 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateLanguage() {
/* 85 */     this
/* 86 */       .flagImgID = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] + ((((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] > 0) ? ((ButtonFlag.EXTRA_RANDOM + getFlagCivID()) % (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0])) : 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildElementHover() {
/* 91 */     this.menuElementHover = MainMenu_Stats.getHover(getFlagCivID());
/*    */   }
/*    */ 
/*    */   
/*    */   public int getCurrent() {
/* 96 */     return this.statsFlagID;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag_Stats.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */