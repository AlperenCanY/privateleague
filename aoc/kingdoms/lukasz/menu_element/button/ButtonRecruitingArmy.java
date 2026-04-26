/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ButtonRecruitingArmy
/*     */   extends Button {
/*     */   public int unitTypeID;
/*     */   public int armyID;
/*     */   public int iCivID;
/*     */   
/*     */   public ButtonRecruitingArmy(int iPosX, int iPosY, int unitTypeID, int armyID, int iCivID) {
/*  33 */     this.unitTypeID = unitTypeID;
/*  34 */     this.armyID = armyID;
/*  35 */     this.iCivID = iCivID;
/*     */     
/*  37 */     init((String)null, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, getButtonWidth(), getButtonHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */     try {
/*  43 */       int tRecruitArmyID = Game.getCiv(this.iCivID).getRecruitArmyInProvinceID(InGame_ProvinceInfo.iProvinceID);
/*     */       
/*  45 */       float fProgress = 0.0F;
/*     */       
/*  47 */       if (tRecruitArmyID >= 0) {
/*  48 */         this.unitTypeID = ((ArmyRecruit)((ArrayList)(Game.getCiv(this.iCivID)).lArmyRecruit.get(tRecruitArmyID)).get(0)).unitID;
/*  49 */         this.armyID = ((ArmyRecruit)((ArrayList)(Game.getCiv(this.iCivID)).lArmyRecruit.get(tRecruitArmyID)).get(0)).armyID;
/*  50 */         fProgress = ((ArmyRecruit)((ArrayList)(Game.getCiv(this.iCivID)).lArmyRecruit.get(tRecruitArmyID)).get(0)).timeLeft / ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(this.iCivID)).lArmyRecruit.get(tRecruitArmyID)).get(0)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(this.iCivID)).lArmyRecruit.get(tRecruitArmyID)).get(0)).armyID)).RecruitmentTime;
/*     */       } else {
/*     */         
/*  53 */         Game.addSimpleTask(new Game.SimpleTask("rebuildProvinceInfo")
/*     */             {
/*     */               public void update() {
/*  56 */                 if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/*  57 */                   Game.menuManager.rebuildInGame_ProvinceInfo(false);
/*     */                 }
/*     */               }
/*     */             });
/*     */       } 
/*     */       
/*  63 */       ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.unitTypeID)).get(this.armyID)).ImageID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buildingsFrameSmall).getWidth(), ImageManager.getImage(Images.buildingsFrameSmall).getHeight());
/*  64 */       ImageManager.getImage(Images.buildingsFrameSmall).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */ 
/*     */       
/*  67 */       oSB.setColor(new Color(ProvinceDraw.progressBarBG));
/*  68 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY);
/*     */       
/*  70 */       oSB.setColor(new Color(ProvinceDraw.progressBar));
/*  71 */       ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() / 2 - ImageManager.getImage(Images.progressBarFrameMask).getHeight() / 2 + iTranslateY, (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * (1.0F - fProgress)), ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*     */       
/*  73 */       oSB.setColor(Color.WHITE);
/*  74 */       ImageManager.getImage(Images.progressBarFrame).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.progressBarFrame).getWidth() / 2 + iTranslateX, getPosY() - CFG.PADDING + getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight() + iTranslateY);
/*  75 */     } catch (Exception ex) {
/*  76 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  79 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static int getButtonHeight() {
/*  86 */     return ImageManager.getImage(Images.buildingsFrameSmall).getHeight();
/*     */   }
/*     */   
/*     */   public static int getButtonWidth() {
/*  90 */     return ImageManager.getImage(Images.buildingsFrameSmall).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  95 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  96 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*  98 */     int tRecruitArmyID = Game.getCiv(this.iCivID).getRecruitArmyInProvinceID(InGame_ProvinceInfo.iProvinceID);
/*     */     
/* 100 */     if (this.iCivID == Game.player.iCivID) {
/* 101 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToCancel"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 102 */       nElements.add(new MenuElement_HoverElement(nData));
/* 103 */       nData.clear();
/*     */     } 
/*     */     
/* 106 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TheArmyWillBeDeployedToThisLocation") + ": "));
/* 107 */     nData.add(new MenuElement_HoverElement_Type_Text(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + ((ArmyRecruit)((ArrayList)(Game.getCiv(this.iCivID)).lArmyRecruit.get(tRecruitArmyID)).get(0)).timeLeft), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 108 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 109 */     nElements.add(new MenuElement_HoverElement(nData));
/* 110 */     nData.clear();
/*     */     
/* 112 */     this.menuElementHover = new MenuElement_Hover(nElements)
/*     */       {
/*     */         public int getMinPosX() {
/* 115 */           return InGame_ProvinceInfo.HOVER_POSX;
/*     */         }
/*     */ 
/*     */         
/*     */         public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 120 */           nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 121 */           super.draw(oSB, nPosX, nPosY);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 128 */     if (this.iCivID == Game.player.iCivID) {
/* 129 */       Game.getCiv(Game.player.iCivID).cancelRecruitArmy(InGame_ProvinceInfo.iProvinceID);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 135 */     return (this.iCivID == Game.player.iCivID) ? SoundsManager.SOUND_RECRUIT_CANCEL : super.getSFX();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonRecruitingArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */