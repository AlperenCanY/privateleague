/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonBuilding_Special
/*     */   extends MenuElement
/*     */ {
/*     */   public int building;
/*     */   public int buildingID;
/*     */   public String sText;
/*     */   public int iTextWidth;
/*     */   public int iTextHeight;
/*     */   public boolean built;
/*  31 */   public static float iconScale = 1.0F;
/*     */   
/*     */   public Color colorBG;
/*     */   public Color colorMain;
/*     */   public Color colorOver;
/*     */   public String sConstructed;
/*     */   
/*     */   public ButtonBuilding_Special(boolean built, int building, int buildingID, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean isResearched, String sConstructed, boolean allBuilt) {
/*     */     int tStatsW;
/*     */     this.iTextWidth = 0;
/*     */     this.iTextHeight = 0;
/*     */     this.built = false;
/*  43 */     this.innerStats = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  48 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  50 */     this.built = built;
/*     */     
/*  52 */     this.building = building;
/*  53 */     this.buildingID = buildingID;
/*     */     
/*  55 */     this.fontID = CFG.FONT_REGULAR;
/*     */     
/*  57 */     this.sConstructed = sConstructed;
/*  58 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sConstructed);
/*  59 */     this.iConstructedWidth = (int)Renderer.glyphLayout.width;
/*  60 */     this.iConstructedHeight = (int)Renderer.glyphLayout.height;
/*     */ 
/*     */     
/*  63 */     this; iconScale = getImageScale(Images.gold);
/*     */     
/*  65 */     this.iconMaxW = (int)(ImageManager.getImage(Images.gold).getWidth() * iconScale) + CFG.PADDING * 4;
/*     */     
/*  67 */     setPosX(iPosX);
/*  68 */     setPosY(iPosY);
/*  69 */     setWidth(nWidth);
/*  70 */     setHeight(getTopH());
/*     */     
/*  72 */     setText(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Name[buildingID]);
/*     */     
/*  74 */     setClickable(isClickable);
/*  75 */     setVisible(true);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID] > 0.0F) {
/*  81 */       tStatsW = (getWidth() - getInnerPosX() + CFG.PADDING * 2 - CFG.PADDING * 2) / 3;
/*     */     } else {
/*  83 */       tStatsW = (getWidth() - getInnerPosX() + CFG.PADDING * 2 - CFG.PADDING) / 2;
/*     */     } 
/*     */     
/*  86 */     this.innerStats.add(new InnerStat("" + Game.getBuildingConstructionCost(Game.player.iCivID, -1, building, buildingID), Images.gold, getInnerPosX() + CFG.PADDING, getTitleHeight() + CFG.PADDING * 2, tStatsW, getTopH() - getTitleHeight() + CFG.PADDING * 3));
/*  87 */     this.innerStats.add(new InnerStat(Game.lang.get("XDays", Game.getBuildingConstructionTime(Game.player.iCivID, -1, building, buildingID)), Images.buildTime, getInnerPosX() + CFG.PADDING * 2 + tStatsW, getTitleHeight() + CFG.PADDING * 2, tStatsW, getTopH() - getTitleHeight() + CFG.PADDING * 3));
/*     */     
/*  89 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID] > 0.0F) {
/*  90 */       this.innerStats.add(new InnerStat("" + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID], 1000), Images.goldNegative, getInnerPosX() + CFG.PADDING * 3 + tStatsW * 2, getTitleHeight() + CFG.PADDING * 2, tStatsW, getTopH() - getTitleHeight() + CFG.PADDING * 3));
/*     */     }
/*     */ 
/*     */     
/*  94 */     if (allBuilt && isResearched) {
/*  95 */       this.colorBG = Colors.COLOR_GRADIENT_BG_GREEN;
/*  96 */       this.colorMain = Colors.COLOR_NOTIFICATION_BG_GREEN;
/*  97 */       this.colorOver = Colors.COLOR_NOTIFICATION_OVER_GREEN;
/*     */     }
/*  99 */     else if (isResearched) {
/* 100 */       this.colorBG = Colors.COLOR_GRADIENT_BG_BLUE;
/* 101 */       this.colorMain = Colors.COLOR_NOTIFICATION_BG;
/* 102 */       this.colorOver = Colors.COLOR_NOTIFICATION_OVER;
/*     */     } else {
/* 104 */       this.colorBG = Colors.COLOR_GRADIENT_BG;
/* 105 */       this.colorMain = Colors.COLOR_NOTIFICATION_BG_RED;
/* 106 */       this.colorOver = Colors.COLOR_NOTIFICATION_OVER_RED;
/*     */     } 
/*     */     
/* 109 */     int tWMax = 0;
/* 110 */     while (this.iTextWidth > nWidth && getText().length() > 5 && ++tWMax < 100)
/* 111 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + ".."); 
/*     */   }
/*     */   public int iConstructedWidth;
/*     */   public int iConstructedHeight;
/*     */   public int iconMaxW;
/*     */   public List<InnerStat> innerStats;
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 119 */     drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 120 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 125 */   public static final Color COLOR_STATS = new Color(0.039215688F, 0.05882353F, 0.09803922F, 0.6F);
/*     */   
/*     */   public int getButtonWidth() {
/* 128 */     return ImageManager.getImage(Images.buildingsFrame).getWidth() + getPaddingIMG() * 2;
/*     */   }
/*     */   
/*     */   public static int getPaddingIMG() {
/* 132 */     return CFG.PADDING + CFG.PADDING / 2;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 136 */     return getButtonWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 140 */     return getWidth() - getButtonWidth();
/*     */   }
/*     */   
/*     */   public int getTitleHeight() {
/* 144 */     return (getTopH() - CFG.PADDING) / 2;
/*     */   }
/*     */   
/*     */   public int getTopH() {
/* 148 */     return ImageManager.getImage(Images.buildingsFrame).getHeight() + getPaddingIMG() * 2;
/*     */   }
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 152 */     if (getIsHovered() || isActive) {
/* 153 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/* 156 */     oSB.setColor(new Color(this.colorMain.r, this.colorMain.g, this.colorMain.b, (getIsHovered() || isActive) ? 0.5F : 0.25F));
/* 157 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 159 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, (getIsHovered() || isActive) ? 1.0F : 0.75F));
/* 160 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getButtonWidth(), getTopH(), 1.0F);
/* 161 */     oSB.setColor(Color.WHITE);
/*     */     
/* 163 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.3F));
/* 164 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 166 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.35F));
/* 167 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/* 169 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.3F));
/* 170 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */ 
/*     */     
/* 173 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 174 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/* 175 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/* 177 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 178 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/* 180 */     oSB.setColor(new Color(this.colorMain.r, this.colorMain.g, this.colorMain.b, 0.25F));
/* 181 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() - 1 + iTranslateX, getPosY() - 1 + iTranslateY, getWidth() + 2, getHeight() + 2, 1.0F);
/*     */ 
/*     */     
/* 184 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 185 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 186 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 188 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.85F));
/* 189 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 190 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */ 
/*     */     
/* 193 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 194 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/* 195 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */     
/* 197 */     oSB.setColor(new Color(this.colorOver.r, this.colorOver.g, this.colorOver.b, 0.9F));
/* 198 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/* 199 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 201 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, (getIsHovered() || isActive) ? 0.5F : 0.3F));
/* 202 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getInnerPosX() + CFG.PADDING + iTranslateX, getPosY() + CFG.PADDING + iTranslateY, getInnerWidth() - CFG.PADDING * 2, getTitleHeight(), 1.0F);
/*     */ 
/*     */     
/* 205 */     for (int i = 0; i < this.innerStats.size(); i++) {
/* 206 */       ((InnerStat)this.innerStats.get(i)).draw(oSB, iTranslateX, iTranslateY, isActive);
/*     */     }
/*     */ 
/*     */     
/* 210 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */     
/* 213 */     if (this.built || getIsHovered() || isActive) {
/* 214 */       ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight());
/*     */     } else {
/* 216 */       Renderer.setBlackWhite(oSB);
/* 217 */       ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight());
/* 218 */       Renderer.setShaderDefault(oSB);
/*     */       
/* 220 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/* 221 */       ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight());
/* 222 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 225 */     oSB.setColor(Color.WHITE);
/*     */     
/* 227 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource >= 0) {
/* 228 */       ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).draw(oSB, getPosX() + getPaddingIMG() + ImageManager.getImage(Images.buildingsFrame).getWidth() - ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).getWidth() - CFG.PADDING + iTranslateX, getPosY() + getPaddingIMG() + ImageManager.getImage(Images.buildingsFrame).getHeight() - ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).getHeight() - CFG.PADDING + iTranslateY);
/*     */     }
/*     */     
/* 231 */     ImageManager.getImage(Images.buildingsFrame).draw(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY);
/*     */     
/* 233 */     if (isActive) {
/* 234 */       Renderer.drawBoxLineFrame(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 235 */     } else if (getIsHovered()) {
/* 236 */       Renderer.drawBoxLineFrame(oSB, getPosX() + getPaddingIMG() + iTranslateX, getPosY() + getPaddingIMG() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public class InnerStat
/*     */   {
/*     */     public int iX;
/*     */     
/*     */     public int iY;
/*     */     public int iW;
/*     */     public int iH;
/*     */     
/*     */     public InnerStat(String text, int img, int iX, int iY, int iW, int iH) {
/* 250 */       this.iX = iX;
/* 251 */       this.iY = iY;
/* 252 */       this.iW = iW;
/* 253 */       this.iH = iH;
/*     */       
/* 255 */       this.img = img;
/* 256 */       this.imgW = (int)(ImageManager.getImage(img).getWidth() * ButtonBuilding_Special.iconScale);
/* 257 */       this.imgH = (int)(ImageManager.getImage(img).getHeight() * ButtonBuilding_Special.iconScale);
/*     */       
/* 259 */       this.text = text;
/* 260 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), text);
/* 261 */       this.iTextW = (int)Renderer.glyphLayout.width;
/*     */     }
/*     */     public int img; public int imgW; public int imgH; public String text; public int iTextW;
/*     */     
/*     */     protected void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 266 */       oSB.setColor(new Color(ButtonBuilding_Special.this.colorBG.r, ButtonBuilding_Special.this.colorBG.g, ButtonBuilding_Special.this.colorBG.b, 0.25F));
/* 267 */       Renderer.drawBox(oSB, Images.statsRectBG, ButtonBuilding_Special.this.getPosX() + this.iX + iTranslateX, ButtonBuilding_Special.this.getPosY() + this.iY + iTranslateY, this.iW, this.iH, 1.0F);
/*     */       
/* 269 */       oSB.setColor(new Color(ButtonBuilding_Special.this.colorBG.r, ButtonBuilding_Special.this.colorBG.g, ButtonBuilding_Special.this.colorBG.b, 0.2F));
/* 270 */       Renderer.drawBox(oSB, Images.statsRectBG, ButtonBuilding_Special.this.getPosX() + this.iX + iTranslateX, ButtonBuilding_Special.this.getPosY() + this.iY + iTranslateY, ButtonBuilding_Special.this.iconMaxW, this.iH, 1.0F);
/*     */       
/* 272 */       ImageManager.getImage(this.img).draw(oSB, ButtonBuilding_Special.this.getPosX() + this.iX + ButtonBuilding_Special.this.iconMaxW / 2 - this.imgW / 2 + iTranslateX, ButtonBuilding_Special.this.getPosY() + this.iY + this.iH / 2 - this.imgH / 2 + iTranslateY, this.imgW, this.imgH);
/*     */       
/* 274 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.text, ButtonBuilding_Special.this.getPosX() + this.iX + ButtonBuilding_Special.this.iconMaxW + (this.iW - ButtonBuilding_Special.this.iconMaxW) / 2 - this.iTextW / 2 + iTranslateX, ButtonBuilding_Special.this.getPosY() + this.iY + this.iH / 2 - ButtonBuilding_Special.this.iTextHeight / 2 + iTranslateY, Colors.getColorButtonHover(isActive, ButtonBuilding_Special.this.getIsHovered()));
/*     */     }
/*     */   }
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 279 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sConstructed, getWidth() - CFG.PADDING * 3 - this.iConstructedWidth + iTranslateX, getPosY() + CFG.PADDING + getTitleHeight() / 2 - this.iConstructedHeight / 2 + iTranslateY, Colors.HOVER_RIGHT3);
/*     */     
/* 281 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + getInnerPosX() + CFG.PADDING * 3 + iTranslateX, getPosY() + CFG.PADDING + getTitleHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 285 */     return Colors.getColorButtonHover2(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 292 */     this.sText = sText;
/*     */     
/* 294 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 295 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 296 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 301 */     return this.sText;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 305 */     return Math.min(1.0F, CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight() * 1.15F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 311 */     this.menuElementHover = ButtonBuilding.getHoverBuilding(this.building, this.buildingID, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 316 */     return this.building;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 321 */     return this.buildingID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBuilding_Special.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */