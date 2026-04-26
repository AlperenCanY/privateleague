/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonAdvisorGeneral
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   public int imageID;
/*     */   public Image advisorImage;
/*  40 */   public int iHireModeID = -1;
/*     */   
/*     */   public ButtonAdvisorGeneral(int iPosX, int iPosY, String sName, int imageID, int iCivID, int iHireModeID, String sIMG) {
/*  43 */     init(sName, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.generalFrame).getWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  45 */     this.iCivID = iCivID;
/*  46 */     this.imageID = imageID;
/*     */     
/*  48 */     this.iHireModeID = iHireModeID;
/*     */     
/*     */     try {
/*  51 */       if (sIMG != null) {
/*  52 */         if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short() + sIMG + ".png").exists()) {
/*  53 */           this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short() + sIMG + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         }
/*  55 */         else if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short_H() + sIMG + ".png").exists()) {
/*  56 */           this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short_H() + sIMG + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } 
/*     */       }
/*     */       
/*  60 */       if (this.advisorImage == null) {
/*  61 */         if (FileManager.loadFile("game/generals/" + GeneralManager.getGeneralsImgPath(iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + imageID + ".png").exists()) {
/*  62 */           this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + imageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } else {
/*  64 */           this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } 
/*     */       }
/*  67 */     } catch (Exception ex) {
/*  68 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  74 */     if (getIsHovered() || isActive) {
/*  75 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*     */     }
/*     */     
/*     */     try {
/*  79 */       this.advisorImage.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*  80 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  84 */     ImageManager.getImage(Images.generalFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */   
/*     */   public static int getButtonHeight() {
/*  93 */     return ImageManager.getImage(Images.generalFrame).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/*  98 */     if (this.advisorImage != null) {
/*  99 */       this.advisorImage.dispose();
/* 100 */       this.advisorImage = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 106 */     return this.iHireModeID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 111 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 112 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 114 */     if (this.iHireModeID >= 0) {
/* 115 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("HireAdvisor") + ": ", CFG.FONT_BOLD));
/* 116 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 117 */       nElements.add(new MenuElement_HoverElement(nData));
/* 118 */       nData.clear();
/*     */       
/* 120 */       nData.add(new MenuElement_HoverElement_Type_Text(AdvisorManager.getAdvisorGroupName(3), CFG.FONT_REGULAR_SMALL));
/* 121 */       nElements.add(new MenuElement_HoverElement(nData));
/* 122 */       nData.clear();
/*     */       
/* 124 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 125 */       nData.add(new MenuElement_HoverElement_Type_Text("" + AdvisorManager.getRecruitGoldCost(Game.player.iCivID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 126 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 127 */       nElements.add(new MenuElement_HoverElement(nData));
/* 128 */       nData.clear();
/*     */       
/* 130 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 131 */       nData.add(new MenuElement_HoverElement_Type_Text("" + AdvisorManager.getRecruitCostLegacy(Game.player.iCivID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 132 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 133 */       nElements.add(new MenuElement_HoverElement(nData));
/* 134 */       nData.clear();
/*     */       
/* 136 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     } else {
/*     */       
/* 139 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 140 */       nElements.add(new MenuElement_HoverElement(nData));
/* 141 */       nData.clear();
/*     */       
/* 143 */       nData.add(new MenuElement_HoverElement_Type_Text(AdvisorManager.getAdvisorGroupName(3), CFG.FONT_REGULAR_SMALL));
/* 144 */       nElements.add(new MenuElement_HoverElement(nData));
/* 145 */       nData.clear();
/*     */       
/* 147 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 148 */       nElements.add(new MenuElement_HoverElement(nData));
/* 149 */       nData.clear();
/*     */       
/* 151 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (AdvisorManager.getAdvisor(3)).iLevel, Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 152 */       nElements.add(new MenuElement_HoverElement(nData));
/* 153 */       nData.clear();
/*     */       
/* 155 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 156 */       nElements.add(new MenuElement_HoverElement(nData));
/* 157 */       nData.clear();
/*     */       
/* 159 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Born") + ": ", CFG.FONT_REGULAR_SMALL));
/* 160 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (AdvisorManager.getAdvisor(3)).iDayOfBirth + " " + Game_Calendar.getMonthName((AdvisorManager.getAdvisor(3)).iMonthOfBirth) + " " + (AdvisorManager.getAdvisor(3)).iYearOfBirth, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 161 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 162 */       nElements.add(new MenuElement_HoverElement(nData));
/* 163 */       nData.clear();
/*     */       
/* 165 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (AdvisorManager.getAdvisor(3)).iYearOfBirth)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 166 */       nElements.add(new MenuElement_HoverElement(nData));
/* 167 */       nData.clear();
/*     */       
/* 169 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 170 */       nElements.add(new MenuElement_HoverElement(nData));
/* 171 */       nData.clear();
/*     */       
/* 173 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToFireAnAdvisor"), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 174 */       nElements.add(new MenuElement_HoverElement(nData));
/* 175 */       nData.clear();
/*     */       
/* 177 */       this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonAdvisorGeneral.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */