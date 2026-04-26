/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivilizationAdvantages;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Button_Advantage2
/*     */   extends Button
/*     */ {
/*     */   public int advantageID;
/*     */   public int iLevel;
/*  34 */   protected static long lTimeAnimation = 0L;
/*  35 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public int imageID;
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public String sTextHover;
/*     */   public boolean haveAdvantage = false;
/*     */   public boolean canUnlock = false;
/*     */   
/*     */   public Button_Advantage2(int iPosX, int iPosY, int advantageID, int iLevel, String sTextHover, String sText, int imageID) {
/*  47 */     this.advantageID = advantageID;
/*  48 */     this.iLevel = iLevel;
/*     */     
/*  50 */     this.sTextHover = sTextHover;
/*     */     
/*  52 */     this.imageID = imageID;
/*  53 */     float iconScale = getImageScale(imageID) * 1.0F;
/*  54 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  55 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  57 */     init(sText, CFG.FONT_BOLD_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.advantagesOver).getWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  59 */     if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).haveAdvantage(advantageID, iLevel)) {
/*  60 */       this.haveAdvantage = true;
/*     */     }
/*  62 */     else if (Game.getCiv(InGame_CivilizationAdvantages.iActiveCivID).canUnlockAdvantage(advantageID, iLevel)) {
/*  63 */       this.canUnlock = true;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  69 */     if (getIsHovered() || isActive) {
/*  70 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.advantagesOver).getWidth(), ImageManager.getImage(Images.advantagesOver).getHeight());
/*     */     }
/*     */     
/*     */     try {
/*  74 */       if (this.haveAdvantage) {
/*  75 */         ((Image)AdvantagesManager.advantagesImages.get(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).ImageID[this.iLevel])).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */       } else {
/*     */         
/*  78 */         oSB.setShader(Renderer.shaderBlackWhite);
/*     */         try {
/*  80 */           ((Image)AdvantagesManager.advantagesImages.get(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).ImageID[this.iLevel])).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  81 */         } catch (Exception ex) {
/*  82 */           CFG.exceptionStack(ex);
/*     */         } 
/*  84 */         oSB.setShader(Renderer.shaderDefault);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  89 */       if (getIsHovered() || isActive) {
/*  90 */         ((Image)AdvantagesManager.advantagesImages.get(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).ImageID[this.iLevel])).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */       }
/*  92 */       else if (this.canUnlock) {
/*  93 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F));
/*  94 */         ((Image)AdvantagesManager.advantagesImages.get(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).ImageID[this.iLevel])).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  95 */         oSB.setColor(Color.WHITE);
/*     */       } 
/*  97 */     } catch (Exception ex) {
/*  98 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 101 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.8F));
/* 102 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getBonusH() + iTranslateY, getWidth(), getBonusH());
/*     */     
/* 104 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 105 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getBonusH() + iTranslateY, getWidth(), getBonusH());
/* 106 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getBonusH() + iTranslateY, getWidth(), getBonusH(), false, true);
/*     */     
/* 108 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.1F));
/* 109 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getBonusH() + iTranslateY, getWidth(), 1);
/* 110 */     oSB.setColor(Color.WHITE);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/* 143 */       if (animationState == 0) {
/* 144 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 146 */         oSB.setColor(ButtonGame.getColorLine());
/* 147 */         Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING, false, true);
/* 148 */         Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.advantagesOver).getHeight() - 2 - CFG.PADDING + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING);
/*     */         
/* 150 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 151 */           animationState++;
/* 152 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 156 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 158 */         oSB.setColor(ButtonGame.getColorLine());
/* 159 */         Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING, false, true);
/* 160 */         Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + ImageManager.getImage(Images.advantagesOver).getHeight() - 2 - CFG.PADDING + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING);
/*     */         
/* 162 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 163 */           animationState = 0;
/* 164 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 168 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 171 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + getWidth() / 2 - (this.iTextWidth + this.iconWidth + CFG.PADDING) / 2 + iTranslateX, getPosY() + getHeight() - getBonusH() / 2 - this.iTextHeight / 2 + iTranslateY, this.haveAdvantage ? getColor(isActive) : getColor2(isActive));
/* 172 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - (this.iTextWidth + this.iconWidth + CFG.PADDING) / 2 + this.iTextWidth + CFG.PADDING + iTranslateX, getPosY() + getHeight() - getBonusH() / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/*     */     
/* 174 */     ImageManager.getImage(Images.advantagesOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static int getButtonWidth() {
/* 181 */     return ImageManager.getImage(Images.advantagesOver).getHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 185 */     return ImageManager.getImage(Images.advantagesOver).getHeight();
/*     */   }
/*     */   
/*     */   public int getBonusH() {
/* 189 */     return CFG.PADDING * 2 + CFG.TEXT_HEIGHT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 194 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 195 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 197 */     if (InGame_CivilizationAdvantages.iActiveCivID == Game.player.iCivID) {
/* 198 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UnlockAdvantage"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 199 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/* 200 */       nElements.add(new MenuElement_HoverElement(nData));
/* 201 */       nData.clear();
/*     */     } 
/*     */     
/* 204 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(this.sTextHover + ": ", getText(), this.imageID, CFG.FONT_REGULAR_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 205 */     nElements.add(new MenuElement_HoverElement(nData));
/* 206 */     nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     if (InGame_CivilizationAdvantages.iActiveCivID == Game.player.iCivID) {
/* 215 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 216 */       nElements.add(new MenuElement_HoverElement(nData));
/* 217 */       nData.clear();
/*     */ 
/*     */       
/* 220 */       if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).RequiredTechID >= 0) {
/* 221 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UnlockedTechnologiesRequired") + ": ", CFG.FONT_REGULAR_SMALL));
/* 222 */         nData.add(new MenuElement_HoverElement_Type_Text(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).RequiredTechID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 223 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 224 */         nElements.add(new MenuElement_HoverElement(nData));
/* 225 */         nData.clear();
/*     */       } 
/*     */       
/* 228 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 229 */       nData.add(new MenuElement_HoverElement_Type_Text("1", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 230 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 231 */       nElements.add(new MenuElement_HoverElement(nData));
/* 232 */       nData.clear();
/*     */     } 
/*     */     
/* 235 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 240 */     super.setIsHovered(isHovered);
/*     */     
/* 242 */     lTimeAnimation = CFG.currentTimeMillis;
/* 243 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 248 */     return this.sTextHover;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 253 */     return this.advantageID;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 258 */     return this.iLevel;
/*     */   }
/*     */   
/*     */   public final float getImageScale(int iImageID) {
/* 262 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 266 */     if (isActive) {
/* 267 */       return Colors.COLOR_TEXT_MODIFIER_POSITIVE_ACTIVE;
/*     */     }
/* 269 */     if (getIsHovered()) {
/* 270 */       return Colors.COLOR_TEXT_MODIFIER_POSITIVE_HOVER;
/*     */     }
/*     */     
/* 273 */     return Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */   }
/*     */   
/*     */   protected Color getColor2(boolean isActive) {
/* 277 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 282 */     return -1;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Advantage2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */