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
/*     */ public class ButtonFlag
/*     */   extends Button
/*     */ {
/*  20 */   public static int EXTRA_RANDOM = 0;
/*     */   
/*  22 */   private int flagImgID = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int iCivID;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ButtonFlag(int iPosX, int iPosY, boolean isClickable) {
/*  33 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), isClickable, true, false, false);
/*     */     
/*  35 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*     */   }
/*     */ 
/*     */   
/*     */   public ButtonFlag(int iCivID, int iPosX, int iPosY, boolean isClickable) {
/*  40 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), isClickable, true, false, false);
/*     */     
/*  42 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  43 */     this.iCivID = iCivID;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  68 */     drawFlag(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/*  72 */     if (Game.iActiveProvince >= 0) {
/*  73 */       return Game.getProvince(Game.iActiveProvince).getCivID();
/*     */     }
/*     */     
/*  76 */     return getCurrent();
/*     */   }
/*     */   
/*     */   protected void drawFlag(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  80 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_BELOW) {
/*  81 */       ImageManager.getImage(Images.flagBelow).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(Images.flagBelow).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     }
/*     */     
/*  84 */     if ((Game.getCiv(getFlagCivID())).isFlagNearest) {
/*  85 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  87 */       Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*  88 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  90 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/*     */     } else {
/*     */       
/*  93 */       Renderer.setShaderWater3(oSB);
/*     */       
/*  95 */       Renderer.shaderWater3.setUniformf("u_maskScale", 1.0F);
/*  96 */       Renderer.shaderWater3.setUniformf("u_maskScaleY", 1.0F);
/*     */ 
/*     */       
/*  99 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getTexture().bind(1);
/* 100 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/* 102 */       Game.getCiv(getFlagCivID()).getFlag().draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/*     */     } 
/*     */     
/* 105 */     oSB.flush();
/* 106 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 108 */     if (GameValues.inGame.ENABLE_VASSAL_LORD_FLAG && 
/* 109 */       Game.getCiv(getFlagCivID()).getPuppetOfCivID() != getFlagCivID()) {
/* 110 */       if ((Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID())).isFlagNearest) {
/* 111 */         oSB.setShader(Renderer.shaderAlpha);
/*     */         
/* 113 */         Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID()).getFlag().getTexture().bind(1);
/* 114 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 116 */         ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getHeight());
/*     */       } else {
/*     */         
/* 119 */         Renderer.setShaderWater3(oSB);
/*     */         
/* 121 */         Renderer.shaderWater3.setUniformf("u_maskScale", 1.0F);
/* 122 */         Renderer.shaderWater3.setUniformf("u_maskScaleY", 1.0F);
/*     */ 
/*     */         
/* 125 */         ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getTexture().bind(1);
/* 126 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 128 */         Game.getCiv(Game.getCiv(getFlagCivID()).getPuppetOfCivID()).getFlag().draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMaskLord.get(this.flagImgID)).intValue()).getHeight());
/*     */       } 
/*     */       
/* 131 */       oSB.flush();
/* 132 */       oSB.setShader(Renderer.shaderDefault);
/*     */     } 
/*     */ 
/*     */     
/* 136 */     ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 138 */     if (getIsHovered() || isActive) {
/* 139 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/* 140 */       ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     } 
/* 142 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 146 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 150 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 155 */     this
/* 156 */       .flagImgID = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] + ((((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] > 0) ? ((EXTRA_RANDOM + getFlagCivID()) % (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0])) : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 161 */     super.setIsHovered(isHovered);
/*     */     
/* 163 */     if (isHovered) {
/* 164 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = getFlagCivID();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*     */     try {
/* 171 */       if (getFlagCivID() > 0 && Game.getCiv(getFlagCivID()).getCapitalProvinceID() >= 0 && getFlagCivID() == Game.getProvince(Game.getCiv(getFlagCivID()).getCapitalProvinceID()).getCivID()) {
/* 172 */         Game.mapCoords.centerToProvinceID(Game.getCiv(getFlagCivID()).getCapitalProvinceID());
/*     */       }
/* 174 */     } catch (Exception ex) {
/* 175 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */