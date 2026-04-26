/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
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
/*     */ public class ButtonAdvisor
/*     */   extends Button
/*     */ {
/*     */   public int iCivID;
/*     */   public int imageID;
/*     */   public Image advisorImage;
/*  39 */   public int iHireModeID = -1;
/*     */   
/*     */   public int iAdvisorType;
/*     */   
/*     */   public ButtonAdvisor(int iPosX, int iPosY, String sName, int imageID, int iCivID, int iHireModeID, int iAdvisorType, String sIMG) {
/*  44 */     init(sName, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.generalFrame).getWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  46 */     this.iCivID = iCivID;
/*  47 */     this.imageID = imageID;
/*     */     
/*  49 */     this.iHireModeID = iHireModeID;
/*  50 */     this.iAdvisorType = iAdvisorType;
/*     */     
/*     */     try {
/*  53 */       if (sIMG != null) {
/*  54 */         if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short() + sIMG + ".png").exists()) {
/*  55 */           this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short() + sIMG + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         }
/*  57 */         else if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short_H() + sIMG + ".png").exists()) {
/*  58 */           this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short_H() + sIMG + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } 
/*     */       }
/*     */       
/*  62 */       if (this.advisorImage == null) {
/*  63 */         if (FileManager.loadFile("game/advisors/" + AdvisorManager.getAdvisorsImgPath() + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + imageID + ".png").exists()) {
/*  64 */           this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/advisors/" + AdvisorManager.getAdvisorsImgPath() + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/" + imageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } else {
/*     */           try {
/*  67 */             this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/advisors/" + AdvisorManager.getAdvisorsImgPath() + CFG.getRescouresPath_Short() + (Game.getCiv(iCivID)).iGroupID + "/0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*  68 */           } catch (Exception ex) {
/*  69 */             this.advisorImage = new Image(ImageManager.loadTexture_RGB888("game/advisors/advisors/" + CFG.getRescouresPath_Short() + "noAdvisor.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*  70 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */       }
/*  74 */     } catch (Exception ex) {
/*  75 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  81 */     if (getIsHovered() || isActive) {
/*  82 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*     */     }
/*     */     
/*     */     try {
/*  86 */       this.advisorImage.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*  87 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  91 */     ImageManager.getImage(Images.generalFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */   
/*     */   public static int getButtonHeight() {
/* 100 */     return ImageManager.getImage(Images.generalFrame).getHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/* 104 */     return ImageManager.getImage(Images.generalFrame).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 109 */     if (this.advisorImage != null) {
/* 110 */       this.advisorImage.dispose();
/* 111 */       this.advisorImage = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 117 */     return this.iHireModeID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 122 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 123 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 125 */     if (this.iHireModeID >= 0) {
/* 126 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("HireAdvisor") + ": ", CFG.FONT_BOLD));
/* 127 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(getText(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*     */ 
/*     */       
/* 130 */       nElements.add(new MenuElement_HoverElement(nData));
/* 131 */       nData.clear();
/*     */       
/* 133 */       nData.add(new MenuElement_HoverElement_Type_Text(AdvisorManager.getAdvisorGroupName(this.iAdvisorType), CFG.FONT_REGULAR_SMALL));
/* 134 */       nElements.add(new MenuElement_HoverElement(nData));
/* 135 */       nData.clear();
/*     */       
/* 137 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 138 */       nData.add(new MenuElement_HoverElement_Type_Text("" + AdvisorManager.getRecruitGoldCost(Game.player.iCivID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 139 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 140 */       nElements.add(new MenuElement_HoverElement(nData));
/* 141 */       nData.clear();
/*     */       
/* 143 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 144 */       nData.add(new MenuElement_HoverElement_Type_Text("" + AdvisorManager.getRecruitCostLegacy(Game.player.iCivID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 145 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 146 */       nElements.add(new MenuElement_HoverElement(nData));
/* 147 */       nData.clear();
/*     */       
/* 149 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     
/*     */     }
/* 152 */     else if ((AdvisorManager.getAdvisor(this.iAdvisorType)).sName == null) {
/* 153 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("NoAdvisor"), CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 154 */       nElements.add(new MenuElement_HoverElement(nData));
/* 155 */       nData.clear();
/*     */     } else {
/*     */       
/* 158 */       nData.add(new MenuElement_HoverElement_Type_TextTitle((AdvisorManager.getAdvisor(this.iAdvisorType)).sName, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 159 */       nElements.add(new MenuElement_HoverElement(nData));
/* 160 */       nData.clear();
/*     */       
/* 162 */       nData.add(new MenuElement_HoverElement_Type_Text(AdvisorManager.getAdvisorGroupName(this.iAdvisorType), CFG.FONT_REGULAR_SMALL));
/* 163 */       nElements.add(new MenuElement_HoverElement(nData));
/* 164 */       nData.clear();
/*     */       
/* 166 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 167 */       nElements.add(new MenuElement_HoverElement(nData));
/* 168 */       nData.clear();
/*     */       
/* 170 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AdvisorSkillLevel") + ": ", "" + (AdvisorManager.getAdvisor(this.iAdvisorType)).iLevel, Images.skill, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 171 */       nElements.add(new MenuElement_HoverElement(nData));
/* 172 */       nData.clear();
/*     */       
/* 174 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 175 */       nElements.add(new MenuElement_HoverElement(nData));
/* 176 */       nData.clear();
/*     */       
/* 178 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Born") + ": ", CFG.FONT_REGULAR_SMALL));
/* 179 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (AdvisorManager.getAdvisor(this.iAdvisorType)).iDayOfBirth + " " + Game_Calendar.getMonthName((AdvisorManager.getAdvisor(this.iAdvisorType)).iMonthOfBirth) + " " + (AdvisorManager.getAdvisor(this.iAdvisorType)).iYearOfBirth, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 180 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 181 */       nElements.add(new MenuElement_HoverElement(nData));
/* 182 */       nData.clear();
/*     */       
/* 184 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - (AdvisorManager.getAdvisor(this.iAdvisorType)).iYearOfBirth)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 185 */       nElements.add(new MenuElement_HoverElement(nData));
/* 186 */       nData.clear();
/*     */       
/* 188 */       if (this.iCivID == Game.player.iCivID) {
/* 189 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 190 */         nElements.add(new MenuElement_HoverElement(nData));
/* 191 */         nData.clear();
/*     */         
/* 193 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToFireAnAdvisor"), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 194 */         nElements.add(new MenuElement_HoverElement(nData));
/* 195 */         nData.clear();
/*     */         
/* 197 */         this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */       } else {
/*     */         
/* 200 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonAdvisor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */