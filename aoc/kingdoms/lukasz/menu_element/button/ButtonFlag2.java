/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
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
/*     */ public class ButtonFlag2
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonFlag2(int iCivID, int iPosX, int iPosY, boolean isClickable) {
/*  33 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.flagOverDefault).getWidth(), ImageManager.getImage(Images.flagOverDefault).getHeight(), isClickable, true, false, false);
/*     */     
/*  35 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  36 */     this.iCivID = iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  41 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  43 */     if (getFlagCivID() < 0) {
/*  44 */       ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*     */     } else {
/*  46 */       Game.getCiv(getFlagCivID()).getFlag().getTexture().bind(1);
/*     */     } 
/*  48 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  50 */     ImageManager.getImage(Images.flagMaskDefault).draw(oSB, 
/*  51 */         getPosX() + iTranslateX + (ImageManager.getImage(Images.flagOverDefault).getWidth() - ImageManager.getImage(Images.flagMaskDefault).getWidth()) / 2, 
/*  52 */         getPosY() + iTranslateY + (ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.flagMaskDefault).getHeight()) / 2, 
/*  53 */         ImageManager.getImage(Images.flagMaskDefault).getWidth(), ImageManager.getImage(Images.flagMaskDefault).getHeight());
/*     */     
/*  55 */     oSB.flush();
/*  56 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  58 */     ImageManager.getImage(Images.flagOverDefault).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/*  62 */     return this.iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  67 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  68 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  70 */     if (getFlagCivID() < 0) {
/*  71 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, 0, CFG.PADDING));
/*  72 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Rebels"), Colors.HOVER_GOLD));
/*     */     } else {
/*     */       
/*  75 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(getFlagCivID()).getCivName(), "", getFlagCivID(), CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/*     */     } 
/*     */     
/*  78 */     nElements.add(new MenuElement_HoverElement(nData));
/*  79 */     nData.clear();
/*     */     
/*  81 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/*  86 */     return this.iCivID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/*  91 */     super.setIsHovered(isHovered);
/*     */     
/*  93 */     if (isHovered && this.iCivID > 0) {
/*  94 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCivID;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 100 */     if (getCurrent() > 0 && Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0 && getCurrent() == Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getCivID())
/* 101 */       Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID()); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */