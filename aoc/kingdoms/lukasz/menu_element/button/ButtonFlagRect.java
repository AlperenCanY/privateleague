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
/*     */ 
/*     */ public class ButtonFlagRect
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonFlagRect(int iCivID, int iPosX, int iPosY, boolean isClickable) {
/*  36 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight(), isClickable, true, false, false);
/*     */     
/*  38 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  39 */     this.iCivID = iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  44 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  46 */     if (getFlagCivID() >= 0) {
/*  47 */       Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*     */     } else {
/*  49 */       ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*     */     } 
/*  51 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  53 */     ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/*  54 */         getPosX() + iTranslateX, 
/*  55 */         getPosY() + iTranslateY, 
/*  56 */         getWidth(), getHeight());
/*     */     
/*  58 */     oSB.flush();
/*  59 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  61 */     ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/*  65 */     return this.iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  70 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  71 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  73 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/*  74 */     nElements.add(new MenuElement_HoverElement(nData));
/*  75 */     nData.clear();
/*     */     
/*  77 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/*  82 */     return this.iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/*  87 */     if (this.iCivID >= 0 && this.iCivID != InGame_Civ.iActiveCivID) {
/*  88 */       InGame_Civ.iRebuildToCivID = this.iCivID;
/*  89 */       Game.menuManager.rebuildInGame_Civ();
/*  90 */       InGame_Civ.lTime = 0L;
/*     */       
/*  92 */       if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  93 */         InGame_Civ.iActiveCivID != 0 && InGame_CivBonuses.iCivID != InGame_Civ.iActiveCivID) {
/*  94 */         InGame_CivBonuses.iCivID = InGame_Civ.iActiveCivID;
/*     */         
/*  96 */         Game.menuManager.rebuildInGame_CivBonuses();
/*  97 */         Game.menuManager.setVisibleInGame_CivBonuses(true);
/*     */         
/*  99 */         InGame_CivBonuses.lTime = 0L;
/*     */       }
/*     */     
/*     */     }
/* 103 */     else if (Game.getCiv(this.iCivID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(this.iCivID).getCapitalProvinceID()).getCivID() == this.iCivID) {
/* 104 */       Game.mapCoords.centerToProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */       
/* 106 */       Game.setActiveProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/* 107 */       ProvinceBorderManager.action.setProvinceID(Game.getCiv(this.iCivID).getCapitalProvinceID());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 113 */     super.setIsHovered(isHovered);
/*     */     
/* 115 */     if (isHovered) {
/* 116 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCivID;
/*     */     }
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 121 */     return ImageManager.getImage(Images.flagRect2).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 125 */     return ImageManager.getImage(Images.flagRect2).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 130 */     if (getCurrent() > 0 && Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && getCurrent() == Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID())
/* 131 */       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID()); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlagRect.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */