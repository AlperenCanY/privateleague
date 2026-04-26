/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonFlag_Diplomacy
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   public boolean drawArrow = false;
/*     */   public boolean drawArrows = false;
/*     */   public boolean arrowFlipX = true;
/*     */   
/*     */   public ButtonFlag_Diplomacy(int iCivID, int iPosX, int iPosY, boolean isClickable) {
/*  40 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), ImageManager.getImage(Images.flagDiplomacyOver).getHeight(), isClickable, true, false, false);
/*     */     
/*  42 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  43 */     this.iCivID = iCivID;
/*     */   }
/*     */   
/*     */   public ButtonFlag_Diplomacy(int iCivID, int iPosX, int iPosY, boolean isClickable, boolean drawArrows) {
/*  47 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), ImageManager.getImage(Images.flagDiplomacyOver).getHeight(), isClickable, true, false, false);
/*     */     
/*  49 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  50 */     this.iCivID = iCivID;
/*     */     
/*  52 */     this.drawArrow = drawArrows;
/*  53 */     this.drawArrows = drawArrows;
/*     */   }
/*     */   
/*     */   public ButtonFlag_Diplomacy(int iCivID, int iPosX, int iPosY, boolean isClickable, boolean drawArrow, boolean arrowFlipX) {
/*  57 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), ImageManager.getImage(Images.flagDiplomacyOver).getHeight(), isClickable, true, false, false);
/*     */     
/*  59 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  60 */     this.iCivID = iCivID;
/*     */     
/*  62 */     this.drawArrow = drawArrow;
/*  63 */     this.arrowFlipX = !arrowFlipX;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  68 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  70 */     if (getFlagCivID() >= 0) {
/*  71 */       Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*     */     }
/*  73 */     else if (getFlagCivID() < 0) {
/*  74 */       ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*     */     } else {
/*     */       
/*  77 */       ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*     */     } 
/*  79 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  81 */     ImageManager.getImage(Images.flagDiplomacyMask).draw(oSB, 
/*  82 */         getPosX() + iTranslateX + (ImageManager.getImage(Images.flagDiplomacyOver).getWidth() - ImageManager.getImage(Images.flagDiplomacyMask).getWidth()) / 2, 
/*  83 */         getPosY() + iTranslateY + (ImageManager.getImage(Images.flagDiplomacyOver).getHeight() - ImageManager.getImage(Images.flagDiplomacyMask).getHeight()) / 2, 
/*  84 */         ImageManager.getImage(Images.flagDiplomacyMask).getWidth(), ImageManager.getImage(Images.flagDiplomacyMask).getHeight());
/*     */     
/*  86 */     oSB.flush();
/*  87 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  89 */     ImageManager.getImage(Images.flagDiplomacyOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  91 */     if (this.drawArrow) {
/*  92 */       if (this.drawArrows) {
/*  93 */         ImageManager.getImage(Images.flagDiplomacyArrow).draw(oSB, 
/*  94 */             getPosX() + ImageManager.getImage(Images.flagDiplomacyOver).getWidth() - ImageManager.getImage(Images.flagDiplomacyArrow).getWidth() - CFG.PADDING / 2 + iTranslateX, 
/*  95 */             getPosY() + CFG.PADDING / 2 + iTranslateY);
/*     */         
/*  97 */         ImageManager.getImage(Images.flagDiplomacyArrow).draw(oSB, 
/*  98 */             getPosX() + ImageManager.getImage(Images.flagDiplomacyOver).getWidth() - ImageManager.getImage(Images.flagDiplomacyArrow).getWidth() - CFG.PADDING / 2 + iTranslateX, 
/*  99 */             getPosY() + CFG.PADDING + ImageManager.getImage(Images.flagDiplomacyArrow).getHeight() + iTranslateY, true, false);
/*     */       } else {
/*     */         
/* 102 */         ImageManager.getImage(Images.flagDiplomacyArrow).draw(oSB, 
/* 103 */             getPosX() + ImageManager.getImage(Images.flagDiplomacyOver).getWidth() - ImageManager.getImage(Images.flagDiplomacyArrow).getWidth() - CFG.PADDING / 2 + iTranslateX, 
/* 104 */             getPosY() + CFG.PADDING / 2 + iTranslateY, this.arrowFlipX, false);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFlagCivID() {
/* 111 */     return this.iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 116 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 117 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 119 */     if (getFlagCivID() < 0) {
/* 120 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, 0, CFG.PADDING));
/* 121 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rebels"), Colors.HOVER_LEFT));
/*     */     } else {
/*     */       
/* 124 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/*     */     } 
/*     */     
/* 127 */     nElements.add(new MenuElement_HoverElement(nData));
/* 128 */     nData.clear();
/*     */     
/* 130 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 135 */     return this.iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 140 */     if (this.iCivID >= 0 && this.iCivID != InGame_Civ.iActiveCivID) {
/* 141 */       InGame_Civ.iRebuildToCivID = this.iCivID;
/* 142 */       Game.menuManager.rebuildInGame_Civ();
/* 143 */       InGame_Civ.lTime = 0L;
/*     */       
/* 145 */       if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/* 146 */         InGame_Civ.iActiveCivID != 0 && InGame_CivBonuses.iCivID != InGame_Civ.iActiveCivID) {
/* 147 */         InGame_CivBonuses.iCivID = InGame_Civ.iActiveCivID;
/*     */         
/* 149 */         Game.menuManager.rebuildInGame_CivBonuses();
/* 150 */         Game.menuManager.setVisibleInGame_CivBonuses(true);
/*     */         
/* 152 */         InGame_CivBonuses.lTime = 0L;
/*     */       }
/*     */     
/*     */     }
/* 156 */     else if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(this.iCivID).getCapitalProvinceID()).getCivID() == this.iCivID) {
/* 157 */       Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */       
/* 159 */       Game.setActiveProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/* 160 */       ProvinceBorderManager.action.setProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 166 */     if (Game.getCiv(getCurrent()).getCapitalProvinceID() > 0 && getCurrent() == Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID()) {
/* 167 */       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 173 */     super.setIsHovered(isHovered);
/*     */     
/* 175 */     if (isHovered) {
/* 176 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCivID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 181 */     return ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 185 */     return ImageManager.getImage(Images.flagDiplomacyOver).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag_Diplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */