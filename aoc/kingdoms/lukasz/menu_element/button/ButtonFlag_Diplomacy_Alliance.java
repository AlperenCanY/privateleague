/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menusInGame.AllianceSpecial.InGame_AllianceSpecial;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonFlag_Diplomacy_Alliance
/*     */   extends Button
/*     */ {
/*     */   public int allianceID;
/*     */   
/*     */   public ButtonFlag_Diplomacy_Alliance(int allianceID, int iPosX, int iPosY, boolean isClickable) {
/*  31 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), ImageManager.getImage(Images.flagDiplomacyOver).getHeight(), isClickable, true, false, false);
/*     */     
/*  33 */     this.allianceID = allianceID;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  38 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  40 */     if (getFlagCivID() >= 0) {
/*  41 */       ((Image)Game.alliancesSpecial_Flag.get(this.allianceID)).getTexture().bind(1);
/*     */     } else {
/*  43 */       ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*     */     } 
/*  45 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  47 */     ImageManager.getImage(Images.flagDiplomacyMask).draw(oSB, 
/*  48 */         getPosX() + iTranslateX + (ImageManager.getImage(Images.flagDiplomacyOver).getWidth() - ImageManager.getImage(Images.flagDiplomacyMask).getWidth()) / 2, 
/*  49 */         getPosY() + iTranslateY + (ImageManager.getImage(Images.flagDiplomacyOver).getHeight() - ImageManager.getImage(Images.flagDiplomacyMask).getHeight()) / 2, 
/*  50 */         ImageManager.getImage(Images.flagDiplomacyMask).getWidth(), ImageManager.getImage(Images.flagDiplomacyMask).getHeight());
/*     */     
/*  52 */     oSB.flush();
/*  53 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  55 */     ImageManager.getImage(Images.flagDiplomacyOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/*  59 */     return this.allianceID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  64 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  65 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  67 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial(this.allianceID, Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.allianceID)).iLeaderCivID).getCivName()));
/*  68 */     nElements.add(new MenuElement_HoverElement(nData));
/*  69 */     nData.clear();
/*     */     
/*  71 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Civilizations") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  72 */     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getAllianceSpecialNumOfCivs(this.allianceID), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  73 */     nElements.add(new MenuElement_HoverElement(nData));
/*  74 */     nData.clear();
/*     */     
/*  76 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/*  81 */     return this.allianceID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/*  86 */     if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 35 && InGame_AllianceSpecial.allianceID == getCurrent()) {
/*  87 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     } else {
/*  89 */       Game.menuManager.hideCourtCiv();
/*  90 */       Game.menuManager.rebuildInGame_AllianceSpecial(getCurrent());
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/*  95 */     return ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  99 */     return ImageManager.getImage(Images.flagDiplomacyOver).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*     */     try {
/* 105 */       if (this.allianceID >= 0 && ((Alliance)Game.alliancesSpecial.get(this.allianceID)).iLeaderCivID >= 0 && 
/* 106 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.allianceID)).iLeaderCivID).getCapitalProvinceID() >= 0 && ((Alliance)Game.alliancesSpecial.get(this.allianceID)).iLeaderCivID == Game.getProvince(Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.allianceID)).iLeaderCivID).getCapitalProvinceID()).getCivID()) {
/* 107 */         Game.mapCoords.centerToProvinceID(Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.allianceID)).iLeaderCivID).getCapitalProvinceID());
/*     */       }
/*     */     }
/* 110 */     catch (Exception exception) {}
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag_Diplomacy_Alliance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */