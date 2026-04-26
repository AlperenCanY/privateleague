/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ButtonFlag_Formable
/*     */   extends Button
/*     */ {
/*  26 */   private int flagImgID = 0;
/*     */ 
/*     */   
/*     */   public int flagID;
/*     */ 
/*     */   
/*     */   public ButtonFlag_Formable(int flagID, int iPosX, int iPosY) {
/*  33 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  35 */     this.flagID = flagID;
/*  36 */     updateLanguage();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  41 */     drawFlag(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/*  45 */     return this.flagID;
/*     */   }
/*     */   
/*     */   protected void drawFlag(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  49 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_BELOW) {
/*  50 */       ImageManager.getImage(Images.flagBelow).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(Images.flagBelow).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     }
/*     */     
/*  53 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/*  56 */       ((Image)InGame_Court_Government.lFlags.get(this.flagID)).getTexture().bind(1);
/*  57 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  59 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/*  60 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  64 */     oSB.flush();
/*  65 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  67 */     ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  69 */     if (getIsHovered() || isActive) {
/*  70 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/*  71 */       ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     } 
/*  73 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/*  77 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  81 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/*  86 */     this
/*  87 */       .flagImgID = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] + ((((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] > 0) ? ((ButtonFlag.EXTRA_RANDOM + getFlagCivID()) % (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0])) : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  92 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  93 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  95 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.getCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(this.flagID)), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  96 */     nElements.add(new MenuElement_HoverElement(nData));
/*  97 */     nData.clear();
/*     */     
/*  99 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 104 */     return this.flagID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag_Formable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */