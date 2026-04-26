/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_BuildingsGroup;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceBonuses;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ButtonBuilding2
/*     */   extends MenuElement
/*     */ {
/*     */   public int building;
/*     */   public int buildingID;
/*     */   public String sText;
/*  41 */   public int iTextWidth = 0;
/*  42 */   public int iTextHeight = 0;
/*     */   
/*     */   public boolean built = false;
/*  45 */   public float underConstruction = -1.0F;
/*     */   
/*     */   public String sCost;
/*     */   
/*     */   public int iCostWidth;
/*     */   
/*     */   public int iCostHeight;
/*     */   public String sRecruitmentTime;
/*     */   public int iRecruitmentTimeWidth;
/*     */   public int iRecruitmentTimeHeight;
/*  55 */   public static float iconScale = 1.0F;
/*     */   
/*     */   public static int timeIconWidth;
/*     */   public static int timeIconHeight;
/*  59 */   public String sProgress = ""; public static int goldIconWidth; public static int goldIconHeight;
/*  60 */   public int iProgressWidth = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public ButtonBuilding2(int nProvinceID, boolean built, int building, int buildingID, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/*  65 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  67 */     this.built = built;
/*     */     
/*  69 */     this.building = building;
/*  70 */     this.buildingID = buildingID;
/*     */     
/*  72 */     this.fontID = CFG.FONT_REGULAR;
/*     */     
/*  74 */     this; iconScale = getImageScale(Images.gold) * 1.1F;
/*     */     
/*  76 */     timeIconWidth = (int)(ImageManager.getImage(Images.buildTime).getWidth() * iconScale);
/*  77 */     timeIconHeight = (int)(ImageManager.getImage(Images.buildTime).getHeight() * iconScale);
/*  78 */     goldIconWidth = (int)(ImageManager.getImage(Images.gold).getWidth() * iconScale);
/*  79 */     goldIconHeight = (int)(ImageManager.getImage(Images.gold).getHeight() * iconScale);
/*     */     
/*  81 */     this.sRecruitmentTime = "" + Game.getBuildingConstructionTime(Game.player.iCivID, -1, building, buildingID);
/*     */     
/*  83 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  84 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sRecruitmentTime);
/*  85 */     this.iRecruitmentTimeWidth = (int)glyphLayout.width;
/*  86 */     this.iRecruitmentTimeHeight = (int)glyphLayout.height;
/*     */     
/*  88 */     this.sCost = "" + Game.getBuildingConstructionCost(Game.player.iCivID, nProvinceID, building, buildingID);
/*     */     
/*  90 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sCost);
/*  91 */     this.iCostWidth = (int)glyphLayout.width;
/*  92 */     this.iCostHeight = (int)glyphLayout.height;
/*     */     
/*  94 */     setText(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Name[buildingID]);
/*     */     
/*  96 */     setPosX(iPosX);
/*  97 */     setPosY(iPosY);
/*  98 */     setWidth(nWidth);
/*  99 */     setHeight(ImageManager.getImage(Images.buildingsFrame).getHeight() + getTitleHeight());
/*     */     
/* 101 */     setClickable(isClickable);
/* 102 */     setVisible(true);
/*     */     
/* 104 */     int tWMax = 0;
/* 105 */     while (this.iTextWidth > nWidth - CFG.PADDING * 2 && getText().length() > 5 && ++tWMax < 100) {
/* 106 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 114 */     drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 115 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 122 */     if (this.built) {
/* 123 */       this.underConstruction = -1.0F;
/*     */     } else {
/*     */       
/* 126 */       this.underConstruction = Game.getProvince(InGame_BuildingsGroup.iProvinceID).underConstruction(this.building, this.buildingID);
/*     */       
/* 128 */       if (this.underConstruction < 0.0F) {
/* 129 */         this.built = Game.getProvince(InGame_BuildingsGroup.iProvinceID).buildingBuilt(this.building, this.buildingID);
/*     */         
/* 131 */         if (this.built) {
/* 132 */           Game.addSimpleTask(new Game.SimpleTask("rebuildBuildings")
/*     */               {
/*     */                 public void update() {
/* 135 */                   if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
/* 136 */                     Game.menuManager.rebuildInGame_ProvinceBonuses();
/* 137 */                     Game.menuManager.setVisibleInGame_ProvinceBonuses(true, false);
/* 138 */                     InGame_ProvinceBonuses.lTime = 0L;
/*     */                   } 
/*     */                   
/* 141 */                   if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 142 */                     Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                   }
/*     */ 
/*     */                   
/* 146 */                   if (Game.menuManager.getVisibleInGame_Buildings()) {
/* 147 */                     Game.menuManager.rebuildInGame_Buildings(false);
/*     */                   }
/*     */                 }
/*     */               });
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 155 */     if (getIsHovered() || isActive) {
/* 156 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     }
/*     */     
/* 159 */     if (this.built) {
/* 160 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_GREEN.r, Colors.COLOR_GRADIENT_BG_GREEN.g, Colors.COLOR_GRADIENT_BG_GREEN.b, 0.4F));
/* 161 */       Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 162 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_GREEN.r, Colors.COLOR_GRADIENT_OVER_GREEN.g, Colors.COLOR_GRADIENT_OVER_GREEN.b, 0.75F));
/* 163 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), getImageHeight());
/*     */       
/* 165 */       oSB.setColor(new Color(Colors.BUTTON_BUILDING_COLORS_STATS.r, Colors.BUTTON_BUILDING_COLORS_STATS.g, Colors.BUTTON_BUILDING_COLORS_STATS.b, 0.4F));
/* 166 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), getImageHeight());
/* 167 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), 1);
/* 168 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + getImageHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/* 169 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/*     */ 
/*     */       
/* 172 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_GREEN.r, Colors.COLOR_GRADIENT_BG_GREEN.g, Colors.COLOR_GRADIENT_BG_GREEN.b, 0.8F));
/* 173 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */       
/* 175 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 176 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), CFG.PADDING);
/* 177 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 178 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + getImageHeight() - CFG.PADDING + iTranslateY, getInnerWidth(), CFG.PADDING, false, true);
/*     */ 
/*     */       
/* 181 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_GREEN.r, Colors.COLOR_GRADIENT_BG_GREEN.g, Colors.COLOR_GRADIENT_BG_GREEN.b, 0.9F));
/* 182 */       Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 183 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_GREEN.r, Colors.COLOR_GRADIENT_OVER_GREEN.g, Colors.COLOR_GRADIENT_OVER_GREEN.b, 0.5F));
/* 184 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 185 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_GREEN.r, Colors.COLOR_GRADIENT_OVER_GREEN.g, Colors.COLOR_GRADIENT_OVER_GREEN.b, 0.75F));
/* 186 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/*     */       
/* 188 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 189 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */       
/* 191 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_GREEN.r, Colors.COLOR_GRADIENT_OVER_GREEN.g, Colors.COLOR_GRADIENT_OVER_GREEN.b, 1.0F));
/* 192 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 193 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() - 2 + iTranslateY, getWidth(), 1);
/*     */     } else {
/*     */       
/* 196 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.4F));
/* 197 */       Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/* 198 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 199 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), getImageHeight());
/*     */       
/* 201 */       oSB.setColor(new Color(Colors.BUTTON_BUILDING_COLORS_STATS.r, Colors.BUTTON_BUILDING_COLORS_STATS.g, Colors.BUTTON_BUILDING_COLORS_STATS.b, 0.4F));
/* 202 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), getImageHeight());
/* 203 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), 1);
/* 204 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + getImageHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/* 205 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() - 1 + iTranslateY, getInnerWidth(), 1);
/*     */ 
/*     */       
/* 208 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.8F));
/* 209 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*     */       
/* 211 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 212 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, getInnerWidth(), CFG.PADDING);
/* 213 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 214 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getInnerPosX() + iTranslateX, getPosY() + getTitleHeight() + getImageHeight() - CFG.PADDING + iTranslateY, getInnerWidth(), CFG.PADDING, false, true);
/*     */       
/* 216 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/* 217 */       Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/* 218 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/* 219 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
/*     */       
/* 221 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.75F));
/* 222 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getTitleHeight());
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
/* 236 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 237 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */       
/* 239 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/* 240 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 241 */       ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() - 2 + iTranslateY, getWidth(), 1);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 246 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 247 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/* 248 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() - 1 + iTranslateY, getWidth(), 1);
/*     */     
/* 250 */     oSB.setColor(Color.WHITE);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 255 */       ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ImageID[this.buildingID])).draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight());
/* 256 */     } catch (Exception exception) {}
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
/* 271 */     oSB.setColor(Color.WHITE);
/*     */     
/* 273 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource >= 0) {
/* 274 */       ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).draw(oSB, getPosX() + ImageManager.getImage(Images.buildingsFrame).getWidth() - ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).getWidth() - CFG.PADDING + iTranslateX, getPosY() + ImageManager.getImage(Images.buildingsFrame).getHeight() - ((Image)ResourcesManager.resourceImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource)).getHeight() + getTitleHeight() - CFG.PADDING + iTranslateY);
/*     */     }
/*     */     
/* 277 */     ImageManager.getImage(Images.buildingsFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY);
/*     */     
/* 279 */     if (isActive) {
/* 280 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight(), Colors.COLOR_BOX_ACTIVE);
/* 281 */     } else if (getIsHovered()) {
/* 282 */       Renderer.drawBoxLineFrame(oSB, getPosX() + iTranslateX, getPosY() + getTitleHeight() + iTranslateY, ImageManager.getImage(Images.buildingsFrame).getWidth(), ImageManager.getImage(Images.buildingsFrame).getHeight(), Colors.COLOR_BOX_HOVER);
/*     */     } 
/*     */ 
/*     */     
/* 286 */     if (this.underConstruction >= 0.0F) {
/* 287 */       oSB.setColor(new Color(ProvinceDraw.progressBarBG));
/* 288 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + ImageManager.getImage(Images.buildingsFrame).getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING / 2 + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY);
/*     */       
/* 290 */       oSB.setColor(new Color(ProvinceDraw.progressBar));
/* 291 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + ImageManager.getImage(Images.buildingsFrame).getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING / 2 + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY, (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * (1.0F - this.underConstruction)), ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*     */       
/* 293 */       oSB.setColor(Color.WHITE);
/* 294 */       ImageManager.getImage(Images.progressBarFrame).draw(oSB, getPosX() + ImageManager.getImage(Images.buildingsFrame).getWidth() / 2 - ImageManager.getImage(Images.progressBarFrame).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING / 2 + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() + iTranslateY);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 299 */     Renderer.drawTextWithShadow(oSB, this.fontID, getText(), getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getTitleHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */     
/* 301 */     if (!this.built) {
/* 302 */       if (this.underConstruction >= 0.0F) {
/* 303 */         this.sProgress = "" + (int)Math.floor(((1.0F - this.underConstruction) * 100.0F)) + "%";
/*     */         
/* 305 */         GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 306 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sProgress);
/* 307 */         this.iProgressWidth = (int)glyphLayout.width;
/*     */         
/* 309 */         Renderer.drawText(oSB, CFG.FONT_REGULAR, this.sProgress, 
/* 310 */             getPosX() + getInnerPosX() + getInnerWidth() / 2 - this.iProgressWidth / 2 + iTranslateX, 
/* 311 */             getPosY() + getTitleHeight() + getImageHeight() / 2 - CFG.TEXT_HEIGHT / 2 + iTranslateY, Colors.HOVER_RIGHT);
/*     */       }
/*     */       else {
/*     */         
/* 315 */         ImageManager.getImage(Images.gold).draw(oSB, 
/* 316 */             getPosX() + getInnerPosX() + getInnerWidth() / 2 - (this.iCostWidth + CFG.PADDING + goldIconWidth) / 2 + iTranslateX, 
/* 317 */             getPosY() + getTitleHeight() + getImageHeight() / 4 - goldIconHeight / 2 + iTranslateY, goldIconWidth, goldIconHeight);
/*     */ 
/*     */         
/* 320 */         Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sCost, 
/* 321 */             getPosX() + getInnerPosX() + getInnerWidth() / 2 - (this.iCostWidth + CFG.PADDING + goldIconWidth) / 2 + goldIconWidth + CFG.PADDING + iTranslateX, 
/* 322 */             getPosY() + getTitleHeight() + getImageHeight() / 4 - CFG.TEXT_HEIGHT_SMALL / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */ 
/*     */         
/* 325 */         ImageManager.getImage(Images.buildTime).draw(oSB, 
/* 326 */             getPosX() + getInnerPosX() + getInnerWidth() / 2 - (this.iRecruitmentTimeWidth + CFG.PADDING + timeIconWidth) / 2 + iTranslateX, 
/* 327 */             getPosY() + getTitleHeight() + getImageHeight() / 2 + getImageHeight() / 4 - timeIconHeight / 2 + iTranslateY, timeIconWidth, timeIconHeight);
/*     */ 
/*     */         
/* 330 */         Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sRecruitmentTime, 
/* 331 */             getPosX() + getInnerPosX() + getInnerWidth() / 2 - (this.iRecruitmentTimeWidth + CFG.PADDING + timeIconWidth) / 2 + CFG.PADDING + timeIconWidth + iTranslateX, 
/* 332 */             getPosY() + getTitleHeight() + getImageHeight() / 2 + getImageHeight() / 4 - CFG.TEXT_HEIGHT_SMALL / 2 + iTranslateY, Colors.HOVER_RIGHT2);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 337 */       ImageManager.getImage(Images.x).draw(oSB, 
/* 338 */           getPosX() + getInnerPosX() + getInnerWidth() / 2 - ImageManager.getImage(Images.x).getWidth() / 2 + iTranslateX, 
/* 339 */           getPosY() + getTitleHeight() + getImageHeight() / 2 - ImageManager.getImage(Images.x).getHeight() / 2 + iTranslateY);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 344 */     return Colors.getColorTopStatsHover(isActive, getIsHovered());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 351 */     this.sText = sText;
/*     */     
/* 353 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/* 354 */     glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/* 355 */     this.iTextWidth = (int)glyphLayout.width;
/* 356 */     this.iTextHeight = (int)glyphLayout.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 361 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getText() {
/* 366 */     return this.sText;
/*     */   }
/*     */   
/*     */   public int getInnerPosX() {
/* 370 */     return ImageManager.getImage(Images.buildingsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getInnerWidth() {
/* 374 */     return getWidth() - ImageManager.getImage(Images.buildingsFrame).getWidth();
/*     */   }
/*     */   
/*     */   public int getTitleHeight() {
/* 378 */     return this.iTextHeight + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   public int getImageHeight() {
/* 382 */     return ImageManager.getImage(Images.buildingsFrame).getHeight();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 386 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue1() {
/* 391 */     return this.building;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue2() {
/* 396 */     return this.buildingID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 401 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 402 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 404 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).Name[this.buildingID], CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */ 
/*     */ 
/*     */     
/* 408 */     nElements.add(new MenuElement_HoverElement(nData));
/* 409 */     nData.clear();
/*     */     
/* 411 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource < 0) {
/* 412 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).NameDesc[this.buildingID]), CFG.FONT_REGULAR_SMALL, Colors.BUTTON_TEXT_BRIGHT));
/*     */     }
/* 414 */     nElements.add(new MenuElement_HoverElement(nData));
/* 415 */     nData.clear();
/*     */     
/* 417 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource >= 0) {
/* 418 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredResource") + ": ", CFG.FONT_REGULAR_SMALL));
/* 419 */       nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceName(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 420 */       nData.add(new MenuElement_HoverElement_Type_Resource(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredResource, CFG.PADDING, 0));
/* 421 */       nElements.add(new MenuElement_HoverElement(nData));
/* 422 */       nData.clear();
/*     */     } 
/*     */     
/* 425 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredGovernmentID >= 0) {
/* 426 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Government") + ": ", CFG.FONT_REGULAR_SMALL));
/* 427 */       nData.add(new MenuElement_HoverElement_Type_Text((Game.ideologiesManager.getIdeology(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredGovernmentID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 428 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.government, CFG.PADDING, 0));
/* 429 */       nElements.add(new MenuElement_HoverElement(nData));
/* 430 */       nData.clear();
/*     */     } 
/*     */     
/* 433 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredReligionID >= 0) {
/* 434 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": ", CFG.FONT_REGULAR_SMALL));
/* 435 */       nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RequiredReligionID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 436 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 437 */       nElements.add(new MenuElement_HoverElement(nData));
/* 438 */       nData.clear();
/*     */     } 
/*     */     
/* 441 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 442 */     nElements.add(new MenuElement_HoverElement(nData));
/* 443 */     nData.clear();
/*     */     
/* 445 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MonthlyIncome != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MonthlyIncome[this.buildingID] != 0.0F) {
/* 446 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MonthlyIncome[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MonthlyIncome[this.buildingID], 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 447 */       nElements.add(new MenuElement_HoverElement(nData));
/* 448 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 457 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).TaxEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).TaxEfficiency[this.buildingID] != 0.0F) {
/* 458 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).TaxEfficiency[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).TaxEfficiency[this.buildingID], 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 459 */       nElements.add(new MenuElement_HoverElement(nData));
/* 460 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 469 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalTaxEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalTaxEfficiency[this.buildingID] != 0.0F) {
/* 470 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalTaxEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalTaxEfficiency[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalTaxEfficiency[this.buildingID], 100) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 471 */       nElements.add(new MenuElement_HoverElement(nData));
/* 472 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 481 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaxInfrastructure != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaxInfrastructure[this.buildingID] != 0) {
/* 482 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumInfrastructureLevel") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaxInfrastructure[this.buildingID] > 0) ? "+" : "") + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaxInfrastructure[this.buildingID], Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 483 */       nElements.add(new MenuElement_HoverElement(nData));
/* 484 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 493 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).BuildingSlots != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).BuildingSlots[this.buildingID] != 0) {
/* 494 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("BuildingSlots") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).BuildingSlots[this.buildingID] > 0) ? "+" : "") + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).BuildingSlots[this.buildingID], Images.build, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 495 */       nElements.add(new MenuElement_HoverElement(nData));
/* 496 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 505 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncomeProduction != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncomeProduction[this.buildingID] != 0.0F) {
/* 506 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncomeProduction") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncomeProduction[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncomeProduction[this.buildingID], 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 507 */       nElements.add(new MenuElement_HoverElement(nData));
/* 508 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 517 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ProductionEfficiency != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ProductionEfficiency[this.buildingID] != 0.0F) {
/* 518 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ProductionEfficiency[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ProductionEfficiency[this.buildingID], 100) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 519 */       nElements.add(new MenuElement_HoverElement(nData));
/* 520 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 529 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ProvinceMaintenance != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ProvinceMaintenance[this.buildingID] != 0.0F) {
/* 530 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ProvinceMaintenance[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ProvinceMaintenance[this.buildingID], 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 531 */       nElements.add(new MenuElement_HoverElement(nData));
/* 532 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 541 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).Economy != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).Economy[this.buildingID] != 0.0F) {
/* 542 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).Economy[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).Economy[this.buildingID], 100) + "", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 543 */       nElements.add(new MenuElement_HoverElement(nData));
/* 544 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 553 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ConstructionCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ConstructionCost[this.buildingID] != 0) {
/* 554 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ConstructionCost[this.buildingID] > 0) ? "+" : "") + CFG.getPrecision2((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ConstructionCost[this.buildingID] * 100), 100) + "%", Images.construction, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 555 */       nElements.add(new MenuElement_HoverElement(nData));
/* 556 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 565 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ConstructionTimeBonus != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ConstructionTimeBonus[this.buildingID] != 0) {
/* 566 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructionTime") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ConstructionTimeBonus[this.buildingID] > 0) ? "+" : "") + CFG.getPrecision2((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ConstructionTimeBonus[this.buildingID] * 100), 100) + "%", Images.buildTime, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 567 */       nElements.add(new MenuElement_HoverElement(nData));
/* 568 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 577 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalGrowthRate != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalGrowthRate[this.buildingID] != 0.0F) {
/* 578 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalGrowthRate") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalGrowthRate[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalGrowthRate[this.buildingID], 100) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 579 */       nElements.add(new MenuElement_HoverElement(nData));
/* 580 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 589 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).InvestInEconomyCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).InvestInEconomyCost[this.buildingID] != 0.0F) {
/* 590 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).InvestInEconomyCost[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).InvestInEconomyCost[this.buildingID] * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 591 */       nElements.add(new MenuElement_HoverElement(nData));
/* 592 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 601 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseGrowthRateCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseGrowthRateCost[this.buildingID] != 0.0F) {
/* 602 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseGrowthRateCost[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseGrowthRateCost[this.buildingID] * 100.0F, 100) + "%", Images.populationUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 603 */       nElements.add(new MenuElement_HoverElement(nData));
/* 604 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 613 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DevelopInfrastructureCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DevelopInfrastructureCost[this.buildingID] != 0.0F) {
/* 614 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DevelopInfrastructureCost[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DevelopInfrastructureCost[this.buildingID] * 100.0F, 100) + "%", Images.infrastructureUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 615 */       nElements.add(new MenuElement_HoverElement(nData));
/* 616 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 625 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseManpowerCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseManpowerCost[this.buildingID] != 0.0F) {
/* 626 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseManpowerCost[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseManpowerCost[this.buildingID] * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 627 */       nElements.add(new MenuElement_HoverElement(nData));
/* 628 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 637 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseTaxEfficiencyCost != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseTaxEfficiencyCost[this.buildingID] != 0.0F) {
/* 638 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseTaxEfficiencyCost[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).IncreaseTaxEfficiencyCost[this.buildingID] * 100.0F, 100) + "%", Images.taxUp, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 639 */       nElements.add(new MenuElement_HoverElement(nData));
/* 640 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 649 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ResearchPoints != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ResearchPoints[this.buildingID] != 0.0F) {
/* 650 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ResearchPerMonth") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ResearchPoints[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ResearchPoints[this.buildingID], 100), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 651 */       nElements.add(new MenuElement_HoverElement(nData));
/* 652 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 661 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MonthlyLegacy != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MonthlyLegacy[this.buildingID] != 0.0F) {
/* 662 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MonthlyLegacy[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MonthlyLegacy[this.buildingID], 100) + "", Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 663 */       nElements.add(new MenuElement_HoverElement(nData));
/* 664 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 673 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaximumManpower != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaximumManpower[this.buildingID] != 0) {
/* 674 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaximumManpower[this.buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaximumManpower[this.buildingID], 1) + "", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 675 */       nElements.add(new MenuElement_HoverElement(nData));
/* 676 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 685 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalManpower != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalManpower[this.buildingID] != 0.0F) {
/* 686 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalManpower") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalManpower[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).LocalManpower[this.buildingID] * 100.0F, 1) + "%", Game_Calendar.IMG_MANPOWER_UP, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 687 */       nElements.add(new MenuElement_HoverElement(nData));
/* 688 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 697 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RecruitArmyCostInProvince != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RecruitArmyCostInProvince[this.buildingID] != 0.0F) {
/* 698 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyRecruitmentCostInProvince") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RecruitArmyCostInProvince[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).RecruitArmyCostInProvince[this.buildingID], 100) + "%", Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 699 */       nElements.add(new MenuElement_HoverElement(nData));
/* 700 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 709 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DefenseBonus != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DefenseBonus[this.buildingID] != 0) {
/* 710 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseBonus") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DefenseBonus[this.buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DefenseBonus[this.buildingID], 100), Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 711 */       nElements.add(new MenuElement_HoverElement(nData));
/* 712 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 721 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortLevel != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortLevel[this.buildingID] != 0) {
/* 722 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortLevel[this.buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortLevel[this.buildingID], 100), Images.fort, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 723 */       nElements.add(new MenuElement_HoverElement(nData));
/* 724 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 733 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortDefense != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortDefense[this.buildingID] != 0) {
/* 734 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceDefense") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortDefense[this.buildingID] > 0) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortDefense[this.buildingID], 1), Game_Calendar.IMG_FORT_DEFENSE, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 735 */       nElements.add(new MenuElement_HoverElement(nData));
/* 736 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 745 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ArmyMovementSpeed != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ArmyMovementSpeed[this.buildingID] != 0.0F) {
/* 746 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ArmyMovementSpeed") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ArmyMovementSpeed[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).ArmyMovementSpeed[this.buildingID] * 100.0F, 100) + "%", Images.movementSpeed, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 747 */       nElements.add(new MenuElement_HoverElement(nData));
/* 748 */       nData.clear();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 757 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).CasualtiesNuclearAttacks != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).CasualtiesNuclearAttacks[this.buildingID] != 0.0F) {
/* 758 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CasualtiesFromNuclearAttacks") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).CasualtiesNuclearAttacks[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).CasualtiesNuclearAttacks[this.buildingID] * 100.0F, 100) + "%", Images.nuke, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 759 */       nElements.add(new MenuElement_HoverElement(nData));
/* 760 */       nData.clear();
/*     */     } 
/*     */     
/* 763 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DiseaseDeathRate != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DiseaseDeathRate[this.buildingID] != 0.0F) {
/* 764 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DiseasesDeathRate") + ": ", "" + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DiseaseDeathRate[this.buildingID] > 0.0F) ? "+" : "") + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).DiseaseDeathRate[this.buildingID] * 100.0F, 100) + "%", Images.disease, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 765 */       nElements.add(new MenuElement_HoverElement(nData));
/* 766 */       nData.clear();
/*     */     } 
/*     */     
/* 769 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaintenanceCost[this.buildingID] != 0.0F) {
/* 770 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MaintenanceCost") + ": ", Game.lang.get("XPerMonth", "" + CFG.getPrecision2(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).MaintenanceCost[this.buildingID], 1000)), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 771 */       nElements.add(new MenuElement_HoverElement(nData));
/* 772 */       nData.clear();
/*     */     } 
/*     */     
/* 775 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 776 */     nElements.add(new MenuElement_HoverElement(nData));
/* 777 */     nData.clear();
/*     */     
/* 779 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 780 */     nData.add(new MenuElement_HoverElement_Type_Text(this.sCost, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 781 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 782 */     nElements.add(new MenuElement_HoverElement(nData));
/* 783 */     nData.clear();
/*     */     
/* 785 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 786 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", Game.getBuildingConstructionTime(Game.player.iCivID, -1, this.building, this.buildingID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 787 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.buildTime, CFG.PADDING, 0));
/* 788 */     nElements.add(new MenuElement_HoverElement(nData));
/* 789 */     nData.clear();
/*     */     
/* 791 */     if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortLevel != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building)).FortLevel[this.buildingID] != 0) {
/* 792 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 793 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 794 */       nData.clear();
/*     */       
/* 796 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("AfterASuccessfulSiegeAllNeighboringProvincesWithoutDefensiveBuildingsWillBeOccupied"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 797 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 798 */       nData.clear();
/*     */     } 
/*     */     
/* 801 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 806 */     return getClickable() ? Game.soundsManager.getBuild() : super.getSFX();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBuilding2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */