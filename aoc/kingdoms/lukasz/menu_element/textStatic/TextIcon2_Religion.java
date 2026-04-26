/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ReligionTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class TextIcon2_Religion
/*     */   extends Button
/*     */ {
/*  31 */   protected static long lTimeAnimation = 0L;
/*  32 */   protected static int animationState = 0;
/*     */   
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public int religionID;
/*  37 */   private int imgWidth = 0;
/*  38 */   private int imgHeight = 0;
/*     */   
/*     */   public int iProvinceID;
/*     */   
/*     */   public TextIcon2_Religion(String sText, int religionID, int nPosX, int nPosY, int nWidth, int nHeight, int iProvinceID) {
/*  43 */     init(sText, CFG.FONT_REGULAR_SMALL, 0, nPosX, nPosY, nWidth, nHeight, true, true, false, false);
/*  44 */     this.religionID = religionID;
/*  45 */     this.iProvinceID = iProvinceID;
/*     */     
/*  47 */     this.imgWidth = (int)(((Image)Game.religionManager.religionImages.get(religionID)).getWidth() * getImageScale());
/*  48 */     this.imgHeight = (int)(((Image)Game.religionManager.religionImages.get(religionID)).getHeight() * getImageScale());
/*     */     
/*  50 */     int tWMax = 0;
/*  51 */     while (this.iTextWidth > getWidth() - CFG.PADDING && getText().length() > 5 && ++tWMax < 100) {
/*  52 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Color getColor_gradientXY() {
/*  65 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.7F);
/*     */   }
/*     */   
/*     */   public static Color getColor_gradientFull() {
/*  69 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.45F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  74 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/*  75 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  77 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.3F));
/*  78 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*  79 */     oSB.setColor(Color.WHITE);
/*     */     
/*  81 */     if ((Game.getProvince(this.iProvinceID)).religionConversion != null) {
/*  82 */       oSB.setColor(new Color(ProvinceDraw.progressBar.r, ProvinceDraw.progressBar.g, ProvinceDraw.progressBar.b, 0.5F));
/*  83 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH(), 1.0F);
/*     */     } 
/*  85 */     oSB.setColor(Color.WHITE);
/*     */     
/*  87 */     oSB.setColor(getColor_gradientXY());
/*  88 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), getTextH());
/*     */     
/*  90 */     oSB.setColor(getColor_gradientFull());
/*  91 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, getWidth(), 1);
/*  92 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  93 */     oSB.setColor(Color.WHITE);
/*     */     
/*  95 */     if (getIsHovered() || isActive) {
/*  96 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/*  97 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*  98 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*     */     try {
/* 102 */       if ((Game.getProvince(this.iProvinceID)).religionConversion != null) {
/* 103 */         oSB.setColor(new Color(ProvinceDraw.progressBar));
/* 104 */         Renderer.drawBoxProgress(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + getHeight() - getTextH() + iTranslateY, (int)(getWidth() * (1.0F - (Game.getProvince(this.iProvinceID)).religionConversion.daysLeft / (Game.getProvince(this.iProvinceID)).religionConversion.investTime)), getTextH(), getWidth());
/* 105 */         oSB.setColor(Color.WHITE);
/*     */       } 
/* 107 */     } catch (Exception ex) {
/* 108 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 111 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/* 112 */       if (animationState == 0) {
/* 113 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 115 */         oSB.setColor(ButtonGame.getColorLine());
/* 116 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 117 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 119 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 120 */           animationState++;
/* 121 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/* 125 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/* 127 */         oSB.setColor(ButtonGame.getColorLine());
/* 128 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/* 129 */         Images.line_32_off1.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), 1);
/*     */         
/* 131 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/* 132 */           animationState = 0;
/* 133 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/* 137 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 140 */     ((Image)Game.religionManager.religionImages.get(this.religionID)).draw(oSB, getPosX() + getWidth() / 2 - this.imgWidth / 2 + iTranslateX, getPosY() + (getHeight() - getTextH()) / 2 - this.imgHeight / 2 + iTranslateY, this.imgWidth, this.imgHeight);
/*     */     
/* 142 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - getTextHeight() + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   public int getTextH() {
/* 146 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 151 */     if (Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).getReligionID() != Game.getProvince(this.iProvinceID).getReligion()) {
/* 152 */       if (isActive)
/* 153 */         return Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE; 
/* 154 */       if (getIsHovered()) {
/* 155 */         return Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*     */       }
/*     */       
/* 158 */       return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*     */     } 
/*     */     
/* 161 */     return Colors.getColorButtonHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 166 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 167 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 169 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Religion") + ": ", CFG.FONT_BOLD));
/* 170 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 171 */     nData.add(new MenuElement_HoverElement_Type_ReligionTitle(this.religionID, CFG.PADDING, 0));
/* 172 */     nElements.add(new MenuElement_HoverElement(nData));
/* 173 */     nData.clear();
/*     */     
/* 175 */     if (Game.getProvince(this.iProvinceID).getReligion() != Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).getReligionID()) {
/* 176 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 177 */       nElements.add(new MenuElement_HoverElement(nData));
/* 178 */       nData.clear();
/*     */       
/* 180 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 181 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 182 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 183 */       nElements.add(new MenuElement_HoverElement(nData));
/* 184 */       nData.clear();
/*     */     } 
/*     */     
/* 187 */     this.menuElementHover = new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 190 */           return InGame_ProvinceInfo.HOVER_POSX;
/*     */         }
/*     */ 
/*     */         
/*     */         public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 195 */           nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 196 */           super.draw(oSB, nPosX, nPosY);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   private final float getImageScale() {
/* 202 */     return ImageManager.getImage(Images.gold).getHeight() / ((Image)Game.religionManager.religionImages.get(this.religionID)).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 207 */     super.setIsHovered(isHovered);
/*     */     
/* 209 */     lTimeAnimation = CFG.currentTimeMillis;
/* 210 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 215 */     if (this.religionID != Game.getProvince(this.iProvinceID).getReligion()) {
/* 216 */       setText("" + (Game.religionManager.getReligion(Game.getProvince(this.iProvinceID).getReligion())).Name);
/* 217 */       this.religionID = Game.getProvince(this.iProvinceID).getReligion();
/*     */       
/* 219 */       this.imgWidth = (int)(((Image)Game.religionManager.religionImages.get(this.religionID)).getWidth() * getImageScale());
/* 220 */       this.imgHeight = (int)(((Image)Game.religionManager.religionImages.get(this.religionID)).getHeight() * getImageScale());
/*     */     } 
/*     */     
/* 223 */     return super.getTextToDraw();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\TextIcon2_Religion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */