/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class MessageButton
/*     */   extends Button
/*     */ {
/*     */   public static final int ANIMATION_TIME = 350;
/*  21 */   public long lTime = 0L;
/*     */   
/*     */   public static int messageMaskY;
/*     */   
/*     */   private int iCivID;
/*     */   
/*     */   public String key;
/*     */   
/*     */   public int imageID;
/*     */   
/*     */   public int expiresTurnID;
/*     */   public int imgW;
/*     */   public int imgH;
/*     */   
/*     */   public MessageButton(String key, int iCivID, int imageID, int expiresTurnID, long time, int iPosX, int iPosY, boolean isClickable) {
/*  36 */     this.iCivID = iCivID;
/*  37 */     this.key = key;
/*  38 */     this.imageID = imageID;
/*  39 */     this.expiresTurnID = expiresTurnID;
/*     */     
/*  41 */     this.imgW = (int)(ImageManager.getImage(imageID).getWidth() * 0.75F);
/*  42 */     this.imgH = (int)(ImageManager.getImage(imageID).getHeight() * 0.75F);
/*     */     
/*  44 */     this.lTime = time;
/*     */     
/*  46 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.messageBG).getWidth() + getExtraWidth(), ImageManager.getImage(Images.messageBG).getHeight(), isClickable, true, false, false);
/*     */     
/*  48 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  58 */     if (this.lTime + 350L >= CFG.currentTimeMillis) {
/*  59 */       iTranslateY = iTranslateY - getHeight() + (int)(getHeight() * (float)(CFG.currentTimeMillis - this.lTime) / 350.0F);
/*     */     }
/*     */     
/*  62 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 1.0F));
/*  63 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + ImageManager.getImage(Images.messageBG).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth() - ImageManager.getImage(Images.messageBG).getWidth() / 2, getHeight());
/*  64 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/*  65 */     ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + ImageManager.getImage(Images.messageBG).getWidth() / 2 + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getWidth() - ImageManager.getImage(Images.messageBG).getWidth() / 2, getHeight() - CFG.PADDING * 2);
/*     */     
/*  67 */     if (getIsHovered()) {
/*  68 */       ImageManager.getImage(Images.gradientXYVertical).draw(oSB, getPosX() + ImageManager.getImage(Images.messageBG).getWidth() / 2 + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getWidth() - ImageManager.getImage(Images.messageBG).getWidth() / 2, getHeight() - CFG.PADDING * 2);
/*     */     }
/*     */     
/*  71 */     oSB.setColor(Color.WHITE);
/*  72 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + ImageManager.getImage(Images.messageBG).getWidth() + getExtraWidth() / 2 - this.imgW / 2 + iTranslateX, getPosY() + getHeight() / 2 - this.imgH / 2 + iTranslateY, this.imgW, this.imgH);
/*     */     
/*  74 */     ImageManager.getImage(Images.messageBG).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  76 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  78 */     Game.getCiv(this.iCivID).getFlag().getTexture().bind(1);
/*  79 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  81 */     ImageManager.getImage(Images.messageMask).draw(oSB, getPosX() + ImageManager.getImage(Images.messageBG).getWidth() / 2 - ImageManager.getImage(Images.messageMask).getWidth() / 2 + iTranslateX, 
/*  82 */         getPosY() + messageMaskY + 
/*     */         
/*  84 */         ImageManager.getImage(Images.messageBG).getHeight() / 2 - ImageManager.getImage(Images.messageMask).getHeight() / 2 + iTranslateY);
/*     */     
/*  86 */     oSB.flush();
/*  87 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  89 */     oSB.setColor(Color.WHITE);
/*  90 */     ImageManager.getImage(Images.messageOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  92 */     if (getIsHovered()) {
/*  93 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.5F));
/*  94 */       ImageManager.getImage(Images.messageOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     } 
/*  96 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public int getExtraWidth() {
/* 100 */     return this.imgW + CFG.PADDING;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 105 */     super.setIsHovered(isHovered);
/*     */     
/* 107 */     if (isHovered) {
/* 108 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCivID;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 114 */     this.menuElementHover = Game.player.getMessage_Hover(this.key);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 119 */     PMessage pMessage = Game.player.getMessage(this.key);
/*     */     
/* 121 */     if (pMessage != null) {
/* 122 */       pMessage.actionClick();
/*     */     } else {
/*     */       
/* 125 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 128 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 136 */     PMessage pMessage = Game.player.getMessage(this.key);
/*     */     
/* 138 */     if (pMessage != null) {
/* 139 */       pMessage.actionClick();
/*     */     } else {
/*     */       
/* 142 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_MessagesSavePos")
/*     */           {
/*     */             public void update() {
/* 145 */               Game.menuManager.rebuildInGame_MessagesSavePos();
/*     */             }
/*     */           });
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\MessageButton.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */