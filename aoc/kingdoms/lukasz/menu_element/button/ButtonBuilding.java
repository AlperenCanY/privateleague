/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Resource;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonBuilding
/*     */   extends MenuElement
/*     */ {
/*     */   public int building;
/*     */   public int buildingID;
/*     */   public String sText;
/*  38 */   public int iTextWidth = 0;
/*     */   
/*     */   public boolean built = false;
/*     */   
/*     */   public String sCost;
/*     */   
/*     */   public int iCostWidth;
/*     */   
/*     */   public int iCostHeight;
/*     */   public String sRecruitmentTime;
/*     */   public int iRecruitmentTimeWidth;
/*     */   public int iRecruitmentTimeHeight;
/*  50 */   public static float iconScale = 1.0F;
/*     */   
/*     */   public static int timeIconWidth;
/*     */   public static int timeIconHeight;
/*     */   public static int goldIconWidth;
/*     */   public static int goldIconHeight;
/*     */   public Color colorBG;
/*     */   public Color colorBGOver;
/*     */   
/*     */   public ButtonBuilding(boolean built, int building, int buildingID, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean isResearched) {
/*  60 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  62 */     this.built = built;
/*     */     
/*  64 */     this.building = building;
/*  65 */     this.buildingID = buildingID;
/*     */     
/*  67 */     this.fontID = CFG.FONT_REGULAR;
/*     */ 
/*     */     
/*  70 */     this; iconScale = getImageScale(Images.gold);
/*     */     
/*  72 */     timeIconWidth = (int)(ImageManager.getImage(Images.buildTime).getWidth() * iconScale);
/*  73 */     timeIconHeight = (int)(ImageManager.getImage(Images.buildTime).getHeight() * iconScale);
/*  74 */     goldIconWidth = (int)(ImageManager.getImage(Images.gold).getWidth() * iconScale);
/*  75 */     goldIconHeight = (int)(ImageManager.getImage(Images.gold).getHeight() * iconScale);
/*     */     
/*  77 */     this.sRecruitmentTime = "" + Game.getBuildingConstructionTime(Game.player.iCivID, -1, building, buildingID);
/*     */     
/*  79 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sRecruitmentTime);
/*  80 */     this.iRecruitmentTimeWidth = (int)Renderer.glyphLayout.width;
/*  81 */     this.iRecruitmentTimeHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  83 */     this.sCost = "" + Game.getBuildingConstructionCost(Game.player.iCivID, -1, building, buildingID);
/*     */     
/*  85 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/*  86 */     this.iCostWidth = (int)Renderer.glyphLayout.width;
/*  87 */     this.iCostHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  89 */     setPosX(iPosX);
/*  90 */     setPosY(iPosY);
/*  91 */     setWidth(nWidth);
/*  92 */     setHeight(ImageManager.getImage(Images.buildingsFrame).getHeight());
/*     */     
/*  94 */     setText(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Name[buildingID]);
/*     */     
/*  96 */     setClickable(isClickable);
/*  97 */     setVisible(true);
/*     */     
/*  99 */     if (isResearched) {
/* 100 */       this.colorBG = Colors.COLOR_GRADIENT_BG_BLUE;
/* 101 */       this.colorBGOver = Colors.COLOR_GRADIENT_OVER_BLUE;
/*     */     } else {
/* 103 */       this.colorBG = Colors.COLOR_GRADIENT_BG;
/* 104 */       this.colorBGOver = Colors.COLOR_GRADIENT_OVER;
/*     */     } 
/*     */     
/* 107 */     int tWMax = 0;
/* 108 */     while (this.iTextWidth > nWidth && getText().length() > 5 && ++tWMax < 100) {
/* 109 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 117 */     drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 118 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 123 */   public static final Color COLOR_STATS = new Color(0.039215688F, 0.05882353F, 0.09803922F, 0.6F);
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 126 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.4F));
/* 127 */     Images.pix.draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/* 128 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.3F));
/* 129 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/*     */     
/* 131 */     oSB.setColor(new Color(COLOR_STATS.r, COLOR_STATS.g, COLOR_STATS.b, 0.6F));
/* 132 */     Images.pix.draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 4);
/* 133 */     oSB.setColor(new Color(this.colorBGOver.r, this.colorBGOver.g, this.colorBGOver.b, 0.6F));
/* 134 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 4);
/*     */     
/* 136 */     oSB.setColor(new Color(COLOR_STATS.r, COLOR_STATS.g, COLOR_STATS.b, 0.4F));
/* 137 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), getHeight());
/* 138 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), 1);
/* 139 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/* 140 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING * 4 - 1 + iTranslateY, getInnerWidth(), 1);
/*     */     
/* 142 */     oSB.setColor(new Color(this.colorBGOver.r, this.colorBGOver.g, this.colorBGOver.b, 0.8F));
/* 143 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 4, false, true);
/*     */     
/* 145 */     oSB.setColor(new Color(this.colorBG.r, this.colorBG.g, this.colorBG.b, 0.5F));
/* 146 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + iTranslateY, getInnerWidth(), 1);
/* 147 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING * 4 - 1 + iTranslateY, getInnerWidth(), 1);
/*     */     
/* 149 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 150 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + CFG.TEXT_HEIGHT + CFG.PADDING * 4 + iTranslateY, getInnerWidth(), CFG.PADDING);
/* 151 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 152 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING + iTranslateY, getInnerWidth(), CFG.PADDING, false, true);
/*     */     
/* 154 */     oSB.setColor(Color.WHITE);
/*     */     
/* 156 */     if (this.built || getIsHovered() || isActive) {
/* 157 */       ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight());
/*     */     } else {
/*     */       
/* 160 */       Renderer.setBlackWhite(oSB);
/* 161 */       ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight());
/* 162 */       Renderer.setShaderDefault(oSB);
/*     */       
/* 164 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/* 165 */       ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight());
/* 166 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 169 */     oSB.setColor(Color.WHITE);
/*     */     
/* 171 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource >= 0) {
/* 172 */       ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).draw(oSB, getPosX() + ImageManager.getImage(Images.buildingsFrame).getWidth() - ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).getWidth() - CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.buildingsFrame).getHeight() - ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).getHeight() - CFG.PADDING + iTranslateY);
/*     */     }
/*     */     
/* 175 */     ImageManager.getImage(Images.buildingsFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 177 */     if (isActive) {
/* 178 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 179 */     } else if (getIsHovered()) {
/* 180 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 185 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + getInnerPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + CFG.PADDING * 2 + iTranslateY, this.built ? Colors.HOVER_POSITIVE : getColor(isActive));
/*     */     
/* 187 */     int centerY = CFG.TEXT_HEIGHT + CFG.PADDING * 4 + (getHeight() - CFG.TEXT_HEIGHT - CFG.PADDING * 4) / 2;
/*     */ 
/*     */     
/* 190 */     ImageManager.getImage(Images.gold).draw(oSB, 
/* 191 */         getPosX() + getInnerPosX() + getInnerWidth() / 2 - (this.iCostWidth + goldIconWidth + this.iRecruitmentTimeWidth + timeIconWidth + CFG.PADDING * 6) / 2 + this.iCostWidth + CFG.PADDING + iTranslateX, 
/* 192 */         getPosY() + centerY - timeIconHeight / 2 + iTranslateY, goldIconWidth, goldIconHeight);
/*     */ 
/*     */     
/* 195 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sCost, getPosX() + getInnerPosX() + getInnerWidth() / 2 - (this.iCostWidth + goldIconWidth + this.iRecruitmentTimeWidth + timeIconWidth + CFG.PADDING * 6) / 2 + iTranslateX, getPosY() + centerY - this.iRecruitmentTimeHeight / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */ 
/*     */     
/* 198 */     ImageManager.getImage(Images.buildTime).draw(oSB, 
/* 199 */         getPosX() + getInnerPosX() + getInnerWidth() / 2 - (this.iCostWidth + goldIconWidth + this.iRecruitmentTimeWidth + timeIconWidth + CFG.PADDING * 6) / 2 + this.iCostWidth + goldIconWidth + CFG.PADDING * 6 + this.iRecruitmentTimeWidth + iTranslateX, 
/* 200 */         getPosY() + centerY - timeIconHeight / 2 + iTranslateY, timeIconWidth, timeIconHeight);
/*     */ 
/*     */     
/* 203 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sRecruitmentTime, getPosX() + getInnerPosX() + getInnerWidth() / 2 - (this.iCostWidth + goldIconWidth + this.iRecruitmentTimeWidth + timeIconWidth + CFG.PADDING * 6) / 2 + this.iCostWidth + CFG.PADDING * 5 + goldIconWidth + iTranslateX, getPosY() + centerY - this.iRecruitmentTimeHeight / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 209 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 216 */     this.sText = sText;
/*     */     
/* 218 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 219 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 224 */     return this.sText;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 228 */     return ImageManager.getImage(Images.buildingsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 232 */     return getWidth() - ImageManager.getImage(Images.buildingsFrame).getWidth();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 236 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 242 */     this.menuElementHover = getHoverBuilding(this.building, this.buildingID, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 247 */     return this.building;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 252 */     return this.buildingID;
/*     */   }
/*     */ 
/*     */   
/*     */   public static MenuElement_Hover getHoverBuilding(int building, int buildingID, boolean addBack) {
/* 257 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 258 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 260 */     if (addBack) {
/* 261 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Back"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 262 */       nElements.add(new MenuElement_HoverElement(nData));
/* 263 */       nData.clear();
/*     */     } 
/*     */     
/* 266 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Name[buildingID], CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */ 
/*     */ 
/*     */     
/* 270 */     nElements.add(new MenuElement_HoverElement(nData));
/* 271 */     nData.clear();
/*     */     
/* 273 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredResource < 0) {
/* 274 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).NameDesc[buildingID]), CFG.FONT_REGULAR_SMALL, Colors.BUTTON_TEXT_BRIGHT));
/* 275 */       nElements.add(new MenuElement_HoverElement(nData));
/* 276 */       nData.clear();
/*     */     } 
/*     */     
/* 279 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 280 */     nElements.add(new MenuElement_HoverElement(nData));
/* 281 */     nData.clear();
/*     */     
/* 283 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID] != 0.0F) {
/* 284 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 285 */       nElements.add(new MenuElement_HoverElement(nData));
/* 286 */       nData.clear();
/*     */     } 
/*     */     
/* 289 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID] != 0.0F) {
/* 290 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID], 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 291 */       nElements.add(new MenuElement_HoverElement(nData));
/* 292 */       nData.clear();
/*     */     } 
/*     */     
/* 295 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID] != 0.0F) {
/* 296 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalTaxEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID], 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 297 */       nElements.add(new MenuElement_HoverElement(nData));
/* 298 */       nData.clear();
/*     */     } 
/*     */     
/* 301 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID] != 0) {
/* 302 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumInfrastructureLevel") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID] > 0) ? "+" : "") + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID], Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 303 */       nElements.add(new MenuElement_HoverElement(nData));
/* 304 */       nData.clear();
/*     */     } 
/*     */     
/* 307 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID] != 0) {
/* 308 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingSlots") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID] > 0) ? "+" : "") + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID], Images.build, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 309 */       nElements.add(new MenuElement_HoverElement(nData));
/* 310 */       nData.clear();
/*     */     } 
/*     */     
/* 313 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID] != 0.0F) {
/* 314 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID], 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 315 */       nElements.add(new MenuElement_HoverElement(nData));
/* 316 */       nData.clear();
/*     */     } 
/*     */     
/* 319 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID] != 0.0F) {
/* 320 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID], 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 321 */       nElements.add(new MenuElement_HoverElement(nData));
/* 322 */       nData.clear();
/*     */     } 
/*     */     
/* 325 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID] != 0.0F) {
/* 326 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID], 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 327 */       nElements.add(new MenuElement_HoverElement(nData));
/* 328 */       nData.clear();
/*     */     } 
/*     */     
/* 331 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID] != 0.0F) {
/* 332 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID], 100) + "", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 333 */       nElements.add(new MenuElement_HoverElement(nData));
/* 334 */       nData.clear();
/*     */     } 
/*     */     
/* 337 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] != 0) {
/* 338 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] > 0) ? "+" : "") + CFG.getPrecision2((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] * 100), 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 339 */       nElements.add(new MenuElement_HoverElement(nData));
/* 340 */       nData.clear();
/*     */     } 
/*     */     
/* 343 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] != 0) {
/* 344 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionTime") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] > 0) ? "+" : "") + CFG.getPrecision2((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] * 100), 100) + "%", Images.buildTime, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 345 */       nElements.add(new MenuElement_HoverElement(nData));
/* 346 */       nData.clear();
/*     */     } 
/*     */     
/* 349 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID] != 0.0F) {
/* 350 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalGrowthRate") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID], 100) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 351 */       nElements.add(new MenuElement_HoverElement(nData));
/* 352 */       nData.clear();
/*     */     } 
/*     */     
/* 355 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] != 0.0F) {
/* 356 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 357 */       nElements.add(new MenuElement_HoverElement(nData));
/* 358 */       nData.clear();
/*     */     } 
/*     */     
/* 361 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] != 0.0F) {
/* 362 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] * 100.0F, 100) + "%", Images.populationUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 363 */       nElements.add(new MenuElement_HoverElement(nData));
/* 364 */       nData.clear();
/*     */     } 
/*     */     
/* 367 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] != 0.0F) {
/* 368 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 369 */       nElements.add(new MenuElement_HoverElement(nData));
/* 370 */       nData.clear();
/*     */     } 
/*     */     
/* 373 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] != 0.0F) {
/* 374 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 375 */       nElements.add(new MenuElement_HoverElement(nData));
/* 376 */       nData.clear();
/*     */     } 
/*     */     
/* 379 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] != 0.0F) {
/* 380 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 381 */       nElements.add(new MenuElement_HoverElement(nData));
/* 382 */       nData.clear();
/*     */     } 
/*     */     
/* 385 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID] != 0.0F) {
/* 386 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 387 */       nElements.add(new MenuElement_HoverElement(nData));
/* 388 */       nData.clear();
/*     */     } 
/*     */     
/* 391 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID] != 0.0F) {
/* 392 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID], 100) + "", Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 393 */       nElements.add(new MenuElement_HoverElement(nData));
/* 394 */       nData.clear();
/*     */     } 
/*     */     
/* 397 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID] != 0) {
/* 398 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID], 1) + "", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 399 */       nElements.add(new MenuElement_HoverElement(nData));
/* 400 */       nData.clear();
/*     */     } 
/*     */     
/* 403 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] != 0.0F) {
/* 404 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalManpower") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] * 100.0F, 1) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 405 */       nElements.add(new MenuElement_HoverElement(nData));
/* 406 */       nData.clear();
/*     */     } 
/*     */     
/* 409 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID] != 0.0F) {
/* 410 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyRecruitmentCostInProvince") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID], 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 411 */       nElements.add(new MenuElement_HoverElement(nData));
/* 412 */       nData.clear();
/*     */     } 
/*     */     
/* 415 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID] != 0) {
/* 416 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseBonus") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID], 100), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 417 */       nElements.add(new MenuElement_HoverElement(nData));
/* 418 */       nData.clear();
/*     */     } 
/*     */     
/* 421 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID] != 0) {
/* 422 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID], 100), Images.fort, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 423 */       nElements.add(new MenuElement_HoverElement(nData));
/* 424 */       nData.clear();
/*     */     } 
/*     */     
/* 427 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID] != 0) {
/* 428 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceDefense") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID], 1), Game_Calendar.IMG_FORT_DEFENSE, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 429 */       nElements.add(new MenuElement_HoverElement(nData));
/* 430 */       nData.clear();
/*     */     } 
/*     */     
/* 433 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] != 0.0F) {
/* 434 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMovementSpeed") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] * 100.0F, 100) + "%", Images.movementSpeed, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 435 */       nElements.add(new MenuElement_HoverElement(nData));
/* 436 */       nData.clear();
/*     */     } 
/*     */     
/* 439 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] != 0.0F) {
/* 440 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CasualtiesFromNuclearAttacks") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] * 100.0F, 100) + "%", Images.nuke, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 441 */       nElements.add(new MenuElement_HoverElement(nData));
/* 442 */       nData.clear();
/*     */     } 
/*     */     
/* 445 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] != 0.0F) {
/* 446 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiseasesDeathRate") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] * 100.0F, 100) + "%", Images.disease, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 447 */       nElements.add(new MenuElement_HoverElement(nData));
/* 448 */       nData.clear();
/*     */     } 
/*     */     
/* 451 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID] != 0.0F) {
/* 452 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaintenanceCost") + ": ", Game.lang.get("XPerMonth", "" + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaintenanceCost[buildingID], 1000)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 453 */       nElements.add(new MenuElement_HoverElement(nData));
/* 454 */       nData.clear();
/*     */     } 
/*     */     
/* 457 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 458 */     nElements.add(new MenuElement_HoverElement(nData));
/* 459 */     nData.clear();
/*     */     
/* 461 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 462 */     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getBuildingConstructionCost(Game.player.iCivID, -1, building, buildingID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 463 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 464 */     nElements.add(new MenuElement_HoverElement(nData));
/* 465 */     nData.clear();
/*     */     
/* 467 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 468 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", Game.getBuildingConstructionTime(Game.player.iCivID, -1, building, buildingID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 469 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.buildTime, CFG.PADDING, 0));
/* 470 */     nElements.add(new MenuElement_HoverElement(nData));
/* 471 */     nData.clear();
/*     */     
/* 473 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredResource >= 0) {
/* 474 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredResource") + ": ", CFG.FONT_REGULAR_SMALL));
/* 475 */       nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceName(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredResource), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 476 */       nData.add(new MenuElement_HoverElement_Type_Resource(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredResource, CFG.PADDING, 0));
/* 477 */       nElements.add(new MenuElement_HoverElement(nData));
/* 478 */       nData.clear();
/*     */     } 
/*     */     
/* 481 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredGovernmentID >= 0) {
/* 482 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Government") + ": ", CFG.FONT_REGULAR_SMALL));
/* 483 */       nData.add(new MenuElement_HoverElement_Type_Text((Game.ideologiesManager.getIdeology(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredGovernmentID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 484 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.government, CFG.PADDING, 0));
/* 485 */       nElements.add(new MenuElement_HoverElement(nData));
/* 486 */       nData.clear();
/*     */     } 
/*     */     
/* 489 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredReligionID >= 0) {
/* 490 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL));
/* 491 */       nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredReligionID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 492 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 493 */       nElements.add(new MenuElement_HoverElement(nData));
/* 494 */       nData.clear();
/*     */     } 
/*     */     
/* 497 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID] != 0) {
/* 498 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 499 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 500 */       nData.clear();
/*     */       
/* 502 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("AfterASuccessfulSiegeAllNeighboringProvincesWithoutDefensiveBuildingsWillBeOccupied"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 503 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 504 */       nData.clear();
/*     */     } 
/*     */ 
/*     */     
/* 508 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */   
/*     */   public static List<MenuElement> getBuildingBonuses(int building, int buildingID, int paddingLeft, int menuWidth) {
/* 512 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/* 514 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/* 515 */     int statH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */     
/* 517 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID] != 0.0F) {
/* 518 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MonthlyIncome") + ": ", (
/* 519 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyIncome[buildingID], 100), Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 524 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID] != 0.0F) {
/* 525 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("TaxEfficiency") + ": ", (
/* 526 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).TaxEfficiency[buildingID], 100) + "%", Images.tax, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 531 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID] != 0.0F) {
/* 532 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("LocalTaxEfficiency") + ": ", (
/* 533 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalTaxEfficiency[buildingID], 100) + "%", Images.tax, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 538 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID] != 0) {
/* 539 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumInfrastructureLevel") + ": ", (
/* 540 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID] > 0) ? "+" : "") + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaxInfrastructure[buildingID], Images.infrastructure, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 545 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID] != 0) {
/* 546 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("BuildingSlots") + ": ", (
/* 547 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID] > 0) ? "+" : "") + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).BuildingSlots[buildingID], Images.build, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 552 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID] != 0.0F) {
/* 553 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncomeProduction") + ": ", (
/* 554 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncomeProduction[buildingID], 100) + "%", Images.goods, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 559 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID] != 0.0F) {
/* 560 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ProductionEfficiency") + ": ", (
/* 561 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProductionEfficiency[buildingID], 100) + "%", Images.goods, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 566 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID] != 0.0F) {
/* 567 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ProvinceMaintenance") + ": ", (
/* 568 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ProvinceMaintenance[buildingID], 100) + "%", Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 573 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID] != 0.0F) {
/* 574 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("Economy") + ": ", (
/* 575 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Economy[buildingID], 100), Game_Calendar.IMG_ECONOMY, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 580 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] != 0) {
/* 581 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ConstructionCost") + ": ", (
/* 582 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] > 0) ? "+" : "") + CFG.getPrecision2((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionCost[buildingID] * 100), 100) + "%", Images.construction, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 587 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] != 0) {
/* 588 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ConstructionTime") + ": ", (
/* 589 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] > 0) ? "+" : "") + CFG.getPrecision2((((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ConstructionTimeBonus[buildingID] * 100), 100) + "%", Images.buildTime, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 594 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID] != 0.0F) {
/* 595 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("LocalGrowthRate") + ": ", (
/* 596 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalGrowthRate[buildingID], 100) + "%", Images.populationGrowth, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 601 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] != 0.0F) {
/* 602 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("InvestInEconomyCost") + ": ", (
/* 603 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).InvestInEconomyCost[buildingID] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 608 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] != 0.0F) {
/* 609 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncreaseGrowthRateCost") + ": ", (
/* 610 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseGrowthRateCost[buildingID] * 100.0F, 100) + "%", Images.populationUp, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 615 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] != 0.0F) {
/* 616 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("DevelopInfrastructureCost") + ": ", (
/* 617 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DevelopInfrastructureCost[buildingID] * 100.0F, 100) + "%", Images.infrastructureUp, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 622 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] != 0.0F) {
/* 623 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncreaseManpowerCost") + ": ", (
/* 624 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseManpowerCost[buildingID] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 629 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] != 0.0F) {
/* 630 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", (
/* 631 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).IncreaseTaxEfficiencyCost[buildingID] * 100.0F, 100) + "%", Images.taxUp, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 636 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID] != 0.0F) {
/* 637 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ResearchPerMonth") + ": ", (
/* 638 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ResearchPoints[buildingID], 100), Game_Calendar.IMG_TECHNOLOGY, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 643 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID] != 0.0F) {
/* 644 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MonthlyLegacy") + ": ", (
/* 645 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MonthlyLegacy[buildingID], 100), Images.legacy, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 650 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID] != 0) {
/* 651 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("MaximumManpower") + ": ", (
/* 652 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).MaximumManpower[buildingID], 1), Game_Calendar.IMG_MANPOWER_UP, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 657 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] != 0.0F) {
/* 658 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("LocalManpower") + ": ", (
/* 659 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).LocalManpower[buildingID] * 100.0F, 1) + "%", Game_Calendar.IMG_MANPOWER_UP, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 664 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID] != 0.0F) {
/* 665 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ArmyRecruitmentCostInProvince") + ": ", (
/* 666 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RecruitArmyCostInProvince[buildingID], 100) + "%", Images.gold, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 671 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID] != 0) {
/* 672 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("DefenseBonus") + ": ", (
/* 673 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DefenseBonus[buildingID], 100), Images.defense, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 678 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID] != 0) {
/* 679 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("DefenseLevel") + ": ", (
/* 680 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortLevel[buildingID], 100), Images.fort, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 685 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID] != 0) {
/* 686 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ProvinceDefense") + ": ", "" + (
/* 687 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).FortDefense[buildingID], 1), Game_Calendar.IMG_FORT_DEFENSE, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 692 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] != 0.0F) {
/* 693 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("ArmyMovementSpeed") + ": ", "" + (
/* 694 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).ArmyMovementSpeed[buildingID] * 100.0F, 100) + "%", Images.movementSpeed, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 699 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] != 0.0F) {
/* 700 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("CasualtiesFromNuclearAttacks") + ": ", "" + (
/* 701 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).CasualtiesNuclearAttacks[buildingID] * 100.0F, 100) + "%", Images.nuke, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 706 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] != 0.0F) {
/* 707 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang.get("DiseasesDeathRate") + ": ", "" + (
/* 708 */             (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).DiseaseDeathRate[buildingID] * 100.0F, 100) + "%", Images.disease, paddingLeft, 0, menuWidth - paddingLeft * 2, statH, maxIconW));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 713 */     return menuElements;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBuilding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */