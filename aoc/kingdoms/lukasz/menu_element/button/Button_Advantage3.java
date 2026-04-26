/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_Advantage3
/*     */   extends Button
/*     */ {
/*     */   public int advantageID;
/*     */   public int iLevel;
/*  31 */   protected static long lTimeAnimation = 0L;
/*  32 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public String sTextHover;
/*     */   
/*     */   public Button_Advantage3(int iPosX, int iPosY, int advantageID, int iLevel, String sTextHover, String sText, int imageID) {
/*  41 */     this.advantageID = advantageID;
/*  42 */     this.iLevel = iLevel;
/*     */     
/*  44 */     this.sTextHover = sTextHover;
/*     */     
/*  46 */     this.imageID = imageID;
/*  47 */     float iconScale = getImageScale(imageID) * 1.0F;
/*  48 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  49 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  51 */     init(sText, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.advantagesSmallOver).getWidth(), getButtonHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  56 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/*  59 */       ((Image)AdvantagesManager.advantagesImages.get(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).ImageID[this.iLevel])).getTexture().bind(1);
/*  60 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  62 */       ImageManager.getImage(Images.advantagesSmallMask).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.advantagesSmallMask).getWidth(), ImageManager.getImage(Images.advantagesSmallMask).getHeight());
/*  63 */     } catch (Exception ex) {
/*  64 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  67 */     oSB.flush();
/*  68 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  70 */     if (getIsHovered())
/*     */     {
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
/*  83 */       if (animationState >= 0) {
/*  84 */         if (animationState == 0) {
/*  85 */           float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */           
/*  87 */           oSB.setColor(ButtonGame.getColorLine());
/*  88 */           Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING, false, true);
/*  89 */           Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.advantagesSmallOver).getHeight() - 2 - CFG.PADDING + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING);
/*     */           
/*  91 */           if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  92 */             animationState++;
/*  93 */             lTimeAnimation = CFG.currentTimeMillis;
/*     */           } 
/*     */         } else {
/*     */           
/*  97 */           float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */           
/*  99 */           oSB.setColor(ButtonGame.getColorLine());
/* 100 */           Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING, false, true);
/* 101 */           Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + ImageManager.getImage(Images.advantagesSmallOver).getHeight() - 2 - CFG.PADDING + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING);
/*     */           
/* 103 */           if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 104 */             animationState = 0;
/* 105 */             lTimeAnimation = CFG.currentTimeMillis;
/*     */           } 
/*     */         } 
/*     */         
/* 109 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     ImageManager.getImage(Images.advantagesSmallOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static int getButtonWidth() {
/* 123 */     return ImageManager.getImage(Images.advantagesSmallOver).getHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 127 */     return ImageManager.getImage(Images.advantagesSmallOver).getHeight();
/*     */   }
/*     */   
/*     */   public int getBonusH() {
/* 131 */     return CFG.PADDING * 2 + CFG.TEXT_HEIGHT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 136 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 137 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 139 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(this.sTextHover + ": ", "" + getText(), this.imageID, CFG.FONT_REGULAR, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 140 */     nElements.add(new MenuElement_HoverElement(nData));
/* 141 */     nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 150 */     nElements.add(new MenuElement_HoverElement(nData));
/* 151 */     nData.clear();
/*     */     
/* 153 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationAdvantage"), CFG.FONT_BOLD_SMALL));
/* 154 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 155 */     nElements.add(new MenuElement_HoverElement(nData));
/* 156 */     nData.clear();
/*     */     
/* 158 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 163 */     super.setIsHovered(isHovered);
/*     */     
/* 165 */     lTimeAnimation = CFG.currentTimeMillis;
/* 166 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 171 */     return this.sTextHover;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 176 */     return this.advantageID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 181 */     return this.iLevel;
/*     */   }
/*     */   
/*     */   public final float getImageScale(int iImageID) {
/* 185 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 189 */     if (isActive) {
/* 190 */       return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */     }
/* 192 */     if (getIsHovered()) {
/* 193 */       return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */     }
/*     */     
/* 196 */     return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */   }
/*     */   
/*     */   protected Color getColor2(boolean isActive) {
/* 200 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Advantage3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */