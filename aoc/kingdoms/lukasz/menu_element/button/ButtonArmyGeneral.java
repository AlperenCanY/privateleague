/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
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
/*     */ public class ButtonArmyGeneral
/*     */   extends Button
/*     */ {
/*     */   public String sFullName;
/*     */   public int iCivID;
/*     */   public int imageID;
/*     */   public String sAttack;
/*     */   public int iAttackWidth;
/*     */   public String sDefense;
/*     */   public int iDefenseWidth;
/*  48 */   public static float iconScale = 1.0F;
/*     */   public static int attackIconWidth;
/*     */   public static int attackIconHeight;
/*     */   public static int defenseIconWidth;
/*     */   public static int defenseIconHeight;
/*     */   public int iDay;
/*     */   public int iMonth;
/*     */   public int iYear;
/*     */   public Image generalImage;
/*     */   public float combatExperience;
/*     */   
/*     */   public ButtonArmyGeneral(String sName, int iCivID, int iAttack, int iDefense, int iPosX, int iPosY, int imageID, int iDay, int iMonth, int iYear, String sIMG, int combatExperience) {
/*  60 */     init(sName, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.generalFrame).getWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  62 */     this.sFullName = sName;
/*     */     
/*  64 */     this.iCivID = iCivID;
/*     */     
/*  66 */     this.iDay = iDay;
/*  67 */     this.iMonth = iMonth;
/*  68 */     this.iYear = iYear;
/*     */     
/*  70 */     this.imageID = imageID;
/*     */     
/*  72 */     this.sAttack = "" + iAttack;
/*  73 */     this.sDefense = "" + iDefense;
/*     */     
/*  75 */     this.combatExperience = Math.min(1.0F, Math.max(0.0F, combatExperience / GameValues.generals.COMBAT_EXPERIENCE_MAX));
/*     */     
/*  77 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sAttack);
/*  78 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  80 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR), this.sDefense);
/*  81 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  83 */     this; iconScale = getImageScale(Images.attack) * 1.1F;
/*     */     
/*  85 */     attackIconWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale);
/*  86 */     attackIconHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale);
/*  87 */     defenseIconWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale);
/*  88 */     defenseIconHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale);
/*     */ 
/*     */     
/*  91 */     if (sIMG != null) {
/*  92 */       if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short() + sIMG + ".png").exists()) {
/*  93 */         this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short() + sIMG + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       }
/*  95 */       else if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short_H() + sIMG + ".png").exists()) {
/*  96 */         this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short_H() + sIMG + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       } 
/*     */     }
/*     */     
/* 100 */     if (this.generalImage == null) {
/* 101 */       int loadCivID = Math.abs(iCivID);
/*     */       
/* 103 */       if (FileManager.loadFile("game/generals/" + GeneralManager.getGeneralsImgPath(loadCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(loadCivID)).iGroupID + "/" + imageID + ".png").exists()) {
/* 104 */         this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(loadCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(loadCivID)).iGroupID + "/" + imageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       } else {
/* 106 */         this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(loadCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(loadCivID)).iGroupID + "/0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */       } 
/*     */     } 
/*     */     
/* 110 */     int tWMax = 0;
/* 111 */     while (this.iTextWidth > getWidth() && getText().length() > 5 && ++tWMax < 100) {
/* 112 */       setText(getText().substring(0, Math.max(1, getText().length() - 3)) + "..");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 118 */     if (getIsHovered() || isActive) {
/* 119 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/*     */     }
/*     */     
/*     */     try {
/* 123 */       this.generalImage.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight());
/* 124 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 128 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 129 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getStatsHeight() - CFG.PADDING + iTranslateY, getWidth(), CFG.PADDING);
/*     */     
/* 131 */     if (getIsHovered() || isActive) {
/* 132 */       oSB.setColor(ProvinceDraw.progressBar);
/*     */     } else {
/* 134 */       oSB.setColor(Colors.COLOR_BOX_GOLD);
/*     */     } 
/* 136 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getStatsHeight() - CFG.PADDING + iTranslateY, (int)(getWidth() * this.combatExperience), CFG.PADDING);
/*     */     
/* 138 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/* 139 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - getStatsHeight() - CFG.PADDING + iTranslateY, getWidth(), 1);
/*     */     
/* 141 */     oSB.setColor(Color.WHITE);
/*     */     
/* 143 */     ImageManager.getImage(Images.generalFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 145 */     if (getIsHovered() || isActive) {
/* 146 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 1.0F));
/* 147 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.generalFrame).getWidth(), ImageManager.getImage(Images.generalFrame).getHeight(), 1.0F);
/* 148 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 151 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 152 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + iTranslateY, getWidth(), getStatsHeight());
/* 153 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + iTranslateY, getWidth(), getStatsHeight(), false, true);
/* 154 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + iTranslateY, 1, getStatsHeight());
/* 155 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - 1 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + iTranslateY, 1, getStatsHeight());
/*     */     
/* 157 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 158 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - getStatsHeight() - CFG.PADDING * 2 - CFG.TEXT_HEIGHT + CFG.PADDING * 2 + iTranslateY, this.iAttackWidth + attackIconWidth + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/* 159 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 160 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + getWidth() - this.iDefenseWidth + defenseIconWidth + CFG.PADDING * 3 - CFG.PADDING + iTranslateX, getPosY() + getHeight() - getStatsHeight() - CFG.PADDING * 2 - CFG.TEXT_HEIGHT + CFG.PADDING * 2 + iTranslateY, this.iDefenseWidth + defenseIconWidth + CFG.PADDING * 3, CFG.TEXT_HEIGHT + CFG.PADDING * 2, 1.0F);
/* 161 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 166 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() + CFG.PADDING + iTranslateY, getColor(isActive));
/*     */     
/* 168 */     ImageManager.getImage(Images.attack).draw(oSB, 
/* 169 */         getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() - CFG.PADDING * 3 - attackIconHeight + iTranslateY, attackIconWidth, attackIconHeight);
/*     */ 
/*     */     
/* 172 */     ImageManager.getImage(Images.defense).draw(oSB, 
/* 173 */         getPosX() + getWidth() - defenseIconWidth - CFG.PADDING * 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() - CFG.PADDING * 3 - defenseIconHeight + iTranslateY, defenseIconWidth, defenseIconHeight);
/*     */ 
/*     */     
/* 176 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR, this.sAttack, getPosX() + attackIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() - CFG.PADDING * 3 - CFG.TEXT_HEIGHT_SMALL + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/* 177 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR, this.sDefense, getPosX() + getWidth() - CFG.PADDING * 3 - defenseIconWidth - this.iDefenseWidth + iTranslateX, getPosY() + ImageManager.getImage(Images.generalFrame).getHeight() - CFG.PADDING * 3 - CFG.TEXT_HEIGHT_SMALL + iTranslateY, Colors.BUTTON_TEXT_HOVERED);
/*     */   }
/*     */   
/*     */   public static int getStatsHeight() {
/* 181 */     return CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 185 */     return ImageManager.getImage(Images.generalFrame).getHeight() + getStatsHeight();
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 189 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 194 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 195 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 197 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, this.sFullName));
/* 198 */     nElements.add(new MenuElement_HoverElement(nData));
/* 199 */     nData.clear();
/*     */     
/* 201 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", this.sAttack, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 202 */     nElements.add(new MenuElement_HoverElement(nData));
/* 203 */     nData.clear();
/*     */     
/* 205 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", this.sDefense, Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 206 */     nElements.add(new MenuElement_HoverElement(nData));
/* 207 */     nData.clear();
/*     */     
/* 209 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CombatExperience") + ": ", CFG.getNumberWithSpaces("" + (int)(this.combatExperience * GameValues.generals.COMBAT_EXPERIENCE_MAX)) + " / " + GameValues.generals.COMBAT_EXPERIENCE_MAX, Images.general, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 210 */     nElements.add(new MenuElement_HoverElement(nData));
/* 211 */     nData.clear();
/*     */     
/* 213 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("CombatExperienceDesc"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 214 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 215 */     nData.clear();
/*     */     
/* 217 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 218 */     nElements.add(new MenuElement_HoverElement(nData));
/* 219 */     nData.clear();
/*     */     
/* 221 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DateOfBirth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 222 */     nData.add(new MenuElement_HoverElement_Type_Text("" + this.iDay + " " + Game_Calendar.getMonthName(this.iMonth) + " " + this.iYear, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 223 */     nElements.add(new MenuElement_HoverElement(nData));
/* 224 */     nData.clear();
/*     */     
/* 226 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - this.iYear)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 227 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 228 */     nElements.add(new MenuElement_HoverElement(nData));
/* 229 */     nData.clear();
/*     */     
/* 231 */     if (this.iCivID == Game.player.iCivID) {
/* 232 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 233 */       nElements.add(new MenuElement_HoverElement(nData));
/* 234 */       nData.clear();
/*     */       
/* 236 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AssignGeneralToThisUnit"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 237 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 238 */       nElements.add(new MenuElement_HoverElement(nData));
/* 239 */       nData.clear();
/*     */       
/* 241 */       this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */     } else {
/*     */       
/* 244 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void buildElementHover2() {
/* 249 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 250 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 252 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, this.sFullName));
/* 253 */     nElements.add(new MenuElement_HoverElement(nData));
/* 254 */     nData.clear();
/*     */     
/* 256 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Attack") + ": ", this.sAttack, Images.attack, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 257 */     nElements.add(new MenuElement_HoverElement(nData));
/* 258 */     nData.clear();
/*     */     
/* 260 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Defense") + ": ", this.sDefense, Images.defense, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 261 */     nElements.add(new MenuElement_HoverElement(nData));
/* 262 */     nData.clear();
/*     */     
/* 264 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CombatExperience") + ": ", CFG.getNumberWithSpaces("" + (int)(this.combatExperience * GameValues.generals.COMBAT_EXPERIENCE_MAX)) + " / " + GameValues.generals.COMBAT_EXPERIENCE_MAX, Images.general, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 265 */     nElements.add(new MenuElement_HoverElement(nData));
/* 266 */     nData.clear();
/*     */     
/* 268 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("CombatExperienceDesc"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 269 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 270 */     nData.clear();
/*     */     
/* 272 */     nData.add(new MenuElement_HoverElement_Type_Empty());
/* 273 */     nElements.add(new MenuElement_HoverElement(nData));
/* 274 */     nData.clear();
/*     */     
/* 276 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DateOfBirth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 277 */     nData.add(new MenuElement_HoverElement_Type_Text("" + this.iDay + " " + Game_Calendar.getMonthName(this.iMonth) + " " + this.iYear, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 278 */     nElements.add(new MenuElement_HoverElement(nData));
/* 279 */     nData.clear();
/*     */     
/* 281 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XYearsOld", Math.min(99, Game_Calendar.currentYear - this.iYear)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 282 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 283 */     nElements.add(new MenuElement_HoverElement(nData));
/* 284 */     nData.clear();
/*     */     
/* 286 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 291 */     if (this.generalImage != null) {
/* 292 */       this.generalImage.dispose();
/* 293 */       this.generalImage = null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonArmyGeneral.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */