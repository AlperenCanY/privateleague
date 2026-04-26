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
/*     */ public class ButtonFlag_Animation
/*     */   extends Button
/*     */ {
/*  20 */   public static int EXTRA_RANDOM = 0;
/*     */   
/*  22 */   private int flagImgID = 0;
/*     */   
/*     */   public boolean inAnimation;
/*  25 */   private long currentTime = 0L;
/*  26 */   private int ANIMATION_TIME = 125;
/*     */ 
/*     */   
/*     */   public int iCivID;
/*     */ 
/*     */   
/*     */   public ButtonFlag_Animation(int iPosX, int iPosY, boolean isClickable) {
/*  33 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), isClickable, true, false, false);
/*     */     
/*  35 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  36 */     this.inAnimation = true;
/*     */   }
/*     */   
/*     */   public ButtonFlag_Animation(int iCivID, int iPosX, int iPosY, boolean isClickable) {
/*  40 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), isClickable, true, false, false);
/*     */     
/*  42 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  43 */     this.iCivID = iCivID;
/*  44 */     this.inAnimation = true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  49 */     if (this.inAnimation) {
/*  50 */       if (this.currentTime == 0L) {
/*  51 */         this.currentTime = CFG.currentTimeMillis;
/*     */       }
/*     */       
/*  54 */       Renderer.clipView_Start(oSB, iTranslateX, CFG.GAME_HEIGHT - getPosY() + iTranslateY, CFG.GAME_WIDTH, -((int)(ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getHeight() * (0.2F + 0.8F * (float)(CFG.currentTimeMillis - this.currentTime) / this.ANIMATION_TIME))));
/*     */       
/*  56 */       drawFlag(oSB, iTranslateX, iTranslateY, isActive);
/*     */       
/*  58 */       Renderer.clipView_End(oSB);
/*     */       
/*  60 */       if (CFG.currentTimeMillis - this.currentTime > this.ANIMATION_TIME) {
/*  61 */         this.inAnimation = false;
/*  62 */         this.currentTime = 0L;
/*     */       } 
/*     */     } else {
/*     */       
/*  66 */       drawFlag(oSB, iTranslateX, iTranslateY, isActive);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/*  71 */     if (Game.iActiveProvince >= 0) {
/*  72 */       return Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*     */     
/*  75 */     return getCurrent();
/*     */   }
/*     */   
/*     */   protected void drawFlag(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  79 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_BELOW) {
/*  80 */       ImageManager.getImage(Images.flagBelow).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(Images.flagBelow).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     }
/*     */     
/*  83 */     if ((Game.getCiv(getFlagCivID())).isFlagNearest) {
/*  84 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  86 */       Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*  87 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  89 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/*     */     } else {
/*     */       
/*  92 */       Renderer.setShaderWater3(oSB);
/*     */       
/*  94 */       Renderer.shaderWater3.setUniformf("u_maskScale", 1.0F);
/*  95 */       Renderer.shaderWater3.setUniformf("u_maskScaleY", 1.0F);
/*     */ 
/*     */       
/*  98 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getTexture().bind(1);
/*  99 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 101 */       Game.getCiv(getFlagCivID()).getFlag().draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/*     */     } 
/*     */     
/* 104 */     oSB.flush();
/* 105 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 107 */     if (GameValues.inGame.ENABLE_VASSAL_LORD_FLAG && 
/* 108 */       Game.getCiv(getFlagCivID()).getPuppetOfCivID() != getFlagCivID()) {
/* 109 */       if ((Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID())).isFlagNearest) {
/* 110 */         oSB.setShader(Renderer.shaderAlpha);
/*     */         
/* 112 */         Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID()).getFlag().getTexture().bind(1);
/* 113 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 115 */         ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getHeight());
/*     */       } else {
/*     */         
/* 118 */         Renderer.setShaderWater3(oSB);
/*     */         
/* 120 */         Renderer.shaderWater3.setUniformf("u_maskScale", 1.0F);
/* 121 */         Renderer.shaderWater3.setUniformf("u_maskScaleY", 1.0F);
/*     */ 
/*     */         
/* 124 */         ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getTexture().bind(1);
/* 125 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 127 */         Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID()).getFlag().draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getHeight());
/*     */       } 
/*     */       
/* 130 */       oSB.flush();
/* 131 */       oSB.setShader(Renderer.shaderDefault);
/*     */     } 
/*     */ 
/*     */     
/* 135 */     ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 137 */     if (getIsHovered() || isActive) {
/* 138 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/* 139 */       ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     } 
/* 141 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 145 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 149 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 154 */     this
/* 155 */       .flagImgID = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] + ((((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] > 0) ? ((EXTRA_RANDOM + getFlagCivID()) % (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0])) : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 160 */     super.setIsHovered(isHovered);
/*     */     
/* 162 */     if (isHovered) {
/* 163 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = getFlagCivID();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*     */     try {
/* 170 */       if (getFlagCivID() > 0 && Game.getCiv(getFlagCivID()).getCapitalProvinceID() >= 0 && getFlagCivID() == Game.getProvince(Game.getCiv(getFlagCivID()).getCapitalProvinceID()).getCivID()) {
/* 171 */         Game.mapCoords.centerToProvinceID(Game.getCiv(getFlagCivID()).getCapitalProvinceID());
/*     */       }
/* 173 */     } catch (Exception ex) {
/* 174 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag_Animation.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */