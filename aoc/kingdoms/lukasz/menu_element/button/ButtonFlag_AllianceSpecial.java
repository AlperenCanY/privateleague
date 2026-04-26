/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ButtonFlag_AllianceSpecial
/*     */   extends Button {
/*  27 */   private int flagImgID = 0;
/*     */ 
/*     */   
/*     */   public int iAllianceID;
/*     */ 
/*     */   
/*     */   public ButtonFlag_AllianceSpecial(int iAllianceID, int iPosX, int iPosY) {
/*  34 */     init("", this.fontID, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */     
/*  36 */     this.iAllianceID = iAllianceID;
/*  37 */     updateLanguage();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  42 */     drawFlag(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   public int getFlagCivID() {
/*  46 */     return this.iAllianceID;
/*     */   }
/*     */   
/*     */   protected void drawFlag(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  50 */     if (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_BELOW) {
/*  51 */       ImageManager.getImage(Images.flagBelow).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(Images.flagBelow).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     }
/*     */     
/*  54 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/*  57 */       ((Image)Game.alliancesSpecial_Flag.get(this.iAllianceID)).getTexture().bind(1);
/*  58 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  60 */       ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth(), ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getHeight());
/*  61 */     } catch (Exception ex) {
/*  62 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  65 */     oSB.flush();
/*  66 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  68 */     ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  70 */     if (getIsHovered() || isActive) {
/*  71 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.3F));
/*  72 */       ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).draw(oSB, getPosX() + (ImageManager.getImage(((Integer)Images.flagMask.get(this.flagImgID)).intValue()).getWidth() - ImageManager.getImage(((Integer)Images.flagOver.get(this.flagImgID)).intValue()).getWidth()) / 2 + iTranslateX, getPosY() + iTranslateY);
/*     */     } 
/*  74 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/*  78 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getWidth();
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/*  82 */     return ImageManager.getImage(((Integer)Images.flagOver.get(0)).intValue()).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/*  87 */     this
/*  88 */       .flagImgID = ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] + ((((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0] > 0) ? ((ButtonFlag.EXTRA_RANDOM + getFlagCivID()) % (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[1] - ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).FLAG_GROUP[0])) : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  93 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  94 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  96 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial(this.iAllianceID, Game.lang.get("Civilizations") + ": " + Game.getAllianceSpecialNumOfCivs(this.iAllianceID)));
/*  97 */     nElements.add(new MenuElement_HoverElement(nData));
/*  98 */     nData.clear();
/*     */     
/*     */     try {
/* 101 */       if (((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID >= 0) {
/* 102 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).Name_Leader) + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT));
/* 103 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 104 */         nData.add(new MenuElement_HoverElement_Type_Flag(((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID, CFG.PADDING, 0));
/* 105 */         nElements.add(new MenuElement_HoverElement(nData));
/* 106 */         nData.clear();
/*     */       } 
/* 108 */     } catch (Exception ex) {
/* 109 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 112 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 117 */     return this.iAllianceID;
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*     */     try {
/* 123 */       if (this.iAllianceID >= 0 && ((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID >= 0 && 
/* 124 */         Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID).getCapitalProvinceID() >= 0 && ((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID == Game.getProvince(Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID).getCapitalProvinceID()).getCivID()) {
/* 125 */         Game.mapCoords.centerToProvinceID(Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID).getCapitalProvinceID());
/*     */       }
/*     */     }
/* 128 */     catch (Exception exception) {}
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonFlag_AllianceSpecial.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */