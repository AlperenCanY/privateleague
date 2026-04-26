/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class ButtonTopFlag
/*     */   extends Button
/*     */ {
/*  20 */   private int flagImgID = 0;
/*     */ 
/*     */   
/*     */   public boolean inAnimation = false;
/*     */   
/*  25 */   private long currentTime = 0L;
/*  26 */   private int ANIMATION_TIME = 750;
/*     */ 
/*     */ 
/*     */   
/*     */   public ButtonTopFlag(int iPosX, int iPosY, boolean isClickable) {
/*  31 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.flagBG).getWidth(), ImageManager.getImage(Images.flagBG).getHeight(), isClickable, true, false, false);
/*     */     
/*  33 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*     */     
/*  35 */     updateLanguage();
/*     */   }
/*     */   
/*     */   protected void drawBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  39 */     ImageManager.getImage(Images.flagBG).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  44 */     drawBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */     
/*  46 */     if (this.inAnimation) {
/*  47 */       if (this.currentTime == 0L) {
/*  48 */         this.currentTime = CFG.currentTimeMillis;
/*     */       }
/*     */       
/*  51 */       Renderer.clipView_Start(oSB, iTranslateX, CFG.GAME_HEIGHT - getPosY() + GameValues.inGame.INGAME_FLAG_PADDING_Y[CFG.UIScale] + iTranslateY, CFG.GAME_WIDTH, -((int)(ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getHeight() * (float)(CFG.currentTimeMillis - this.currentTime) / this.ANIMATION_TIME)));
/*     */       
/*  53 */       drawFlag(oSB, iTranslateX, iTranslateY, isActive);
/*     */       
/*  55 */       Renderer.clipView_End(oSB);
/*     */       
/*  57 */       if (CFG.currentTimeMillis - this.currentTime > this.ANIMATION_TIME) {
/*  58 */         this.inAnimation = false;
/*  59 */         this.currentTime = 0L;
/*     */       } 
/*     */     } else {
/*     */       
/*  63 */       drawFlag(oSB, iTranslateX, iTranslateY, isActive);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/*  68 */     return Game.player.iCivID;
/*     */   }
/*     */   
/*     */   protected void drawFlag(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  72 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_BELOW) {
/*  73 */       ImageManager.getImage(Images.flagBelow).draw(oSB, getPosX() + GameValues.inGame.INGAME_FLAG_PADDING_X[CFG.UIScale] + (ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(Images.flagBelow).getWidth()) / 2 + iTranslateX, getPosY() + GameValues.inGame.INGAME_FLAG_PADDING_Y[CFG.UIScale] + iTranslateY);
/*     */     }
/*     */     
/*  76 */     if ((Game.getCiv(getFlagCivID())).isFlagNearest) {
/*  77 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  79 */       Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*  80 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  82 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + GameValues.inGame.INGAME_FLAG_PADDING_X[CFG.UIScale] + iTranslateX, getPosY() + GameValues.inGame.INGAME_FLAG_PADDING_Y[CFG.UIScale] + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/*     */     } else {
/*     */       
/*  85 */       Renderer.setShaderWater3(oSB);
/*     */       
/*  87 */       Renderer.shaderWater3.setUniformf("u_maskScale", 1.0F);
/*  88 */       Renderer.shaderWater3.setUniformf("u_maskScaleY", 1.0F);
/*     */ 
/*     */       
/*  91 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getTexture().bind(1);
/*  92 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  94 */       Game.getCiv(getFlagCivID()).getFlag().draw(oSB, getPosX() + GameValues.inGame.INGAME_FLAG_PADDING_X[CFG.UIScale] + iTranslateX, getPosY() + GameValues.inGame.INGAME_FLAG_PADDING_Y[CFG.UIScale] + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/*     */     } 
/*     */     
/*  97 */     oSB.flush();
/*  98 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 100 */     if (GameValues.inGame.ENABLE_VASSAL_LORD_FLAG && 
/* 101 */       Game.getCiv(getFlagCivID()).getPuppetOfCivID() != getFlagCivID()) {
/* 102 */       if ((Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID())).isFlagNearest) {
/* 103 */         oSB.setShader(Renderer.shaderAlpha);
/*     */         
/* 105 */         Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID()).getFlag().getTexture().bind(1);
/* 106 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 108 */         ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + GameValues.inGame.INGAME_FLAG_PADDING_X[CFG.UIScale] + iTranslateX, getPosY() + GameValues.inGame.INGAME_FLAG_PADDING_Y[CFG.UIScale] + iTranslateY, ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getHeight());
/*     */       } else {
/*     */         
/* 111 */         Renderer.setShaderWater3(oSB);
/*     */         
/* 113 */         Renderer.shaderWater3.setUniformf("u_maskScale", 1.0F);
/* 114 */         Renderer.shaderWater3.setUniformf("u_maskScaleY", 1.0F);
/*     */ 
/*     */         
/* 117 */         ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getTexture().bind(1);
/* 118 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 120 */         Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID()).getFlag().draw(oSB, getPosX() + GameValues.inGame.INGAME_FLAG_PADDING_X[CFG.UIScale] + iTranslateX, getPosY() + GameValues.inGame.INGAME_FLAG_PADDING_Y[CFG.UIScale] + iTranslateY, ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getHeight());
/*     */       } 
/*     */       
/* 123 */       oSB.flush();
/* 124 */       oSB.setShader(Renderer.shaderDefault);
/*     */     } 
/*     */ 
/*     */     
/* 128 */     ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + GameValues.inGame.INGAME_FLAG_PADDING_X[CFG.UIScale] + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + GameValues.inGame.INGAME_FLAG_PADDING_Y[CFG.UIScale] + iTranslateY);
/*     */ 
/*     */     
/* 131 */     if (getIsHovered() || isActive) {
/* 132 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/* 133 */       ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + GameValues.inGame.INGAME_FLAG_PADDING_X[CFG.UIScale] + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + GameValues.inGame.INGAME_FLAG_PADDING_Y[CFG.UIScale] + iTranslateY);
/*     */     } 
/* 135 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 152 */     this
/* 153 */       .flagImgID = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] + ((((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] > 0) ? ((ButtonFlag.EXTRA_RANDOM + getFlagCivID()) % (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0])) : 0);
/*     */     
/* 155 */     this.inAnimation = true;
/* 156 */     this.currentTime = 0L;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 161 */     super.setIsHovered(isHovered);
/*     */     
/* 163 */     if (isHovered) {
/* 164 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = Game.player.iCivID;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 170 */     if (Game.getCiv(getFlagCivID()).getCapitalProvinceID() > 0 && getFlagCivID() == Game.getProvince(Game.getCiv(getFlagCivID()).getCapitalProvinceID()).getCivID())
/* 171 */       Game.mapCoords.centerToProvinceID(Game.getCiv(getFlagCivID()).getCapitalProvinceID()); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonTopFlag.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */