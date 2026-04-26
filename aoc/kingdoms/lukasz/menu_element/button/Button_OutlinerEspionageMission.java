/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_OutlinerEspionageMission
/*     */   extends Button_Outliner
/*     */ {
/*     */   public String sText2;
/*  37 */   public int iTextWidth2 = 0;
/*     */   
/*     */   public int imageID;
/*     */   
/*  41 */   public static Color progressBarBG = new Color(0.09803922F, 0.09803922F, 0.15686275F, 1.0F);
/*  42 */   public Color progressBar = new Color(0.29411766F, 0.49019608F, 0.64705884F, 1.0F);
/*     */   
/*  44 */   public Color colorText = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   
/*  46 */   public int maxTextWidth2 = 0;
/*     */   
/*  48 */   public int pieWidth = 0;
/*     */   
/*     */   public PieChart pieChart;
/*  51 */   public int lastTurnID = 0;
/*     */   
/*  53 */   public float fPerc = 0.0F;
/*     */   
/*     */   public int espionageStartedTurnID;
/*     */   
/*     */   public int espionageEndTurnID;
/*     */   public boolean inRightMenu;
/*     */   
/*     */   public Button_OutlinerEspionageMission(String sText, String sText2, int nPosX, int nPosY, int nWidth, int nHeight, int imageID, int iCivID, int espionageStartedTurnID, int espionageEndTurnID, boolean inRightMenu) {
/*  61 */     super(sText, nPosX, nPosY, nWidth, nHeight, iCivID);
/*     */     
/*  63 */     this.inRightMenu = inRightMenu;
/*     */     
/*  65 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*     */     
/*  67 */     this.espionageStartedTurnID = espionageStartedTurnID;
/*  68 */     this.espionageEndTurnID = espionageEndTurnID;
/*     */     
/*  70 */     this.imageID = imageID;
/*     */     
/*  72 */     this.fPerc = (Game_Calendar.TURN_ID - espionageStartedTurnID) / (espionageEndTurnID - espionageStartedTurnID) * 100.0F;
/*     */     
/*  74 */     this.sText2 = "" + (int)Math.min(100.0F, this.fPerc) + "%";
/*  75 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sText2);
/*  76 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */     
/*  78 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), "99%");
/*  79 */     this.maxTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */     
/*  81 */     this.progressBar = new Color(DiplomacyManager.COLOR_SPY.r, DiplomacyManager.COLOR_SPY.g, DiplomacyManager.COLOR_SPY.b, 0.35F);
/*     */ 
/*     */     
/*  84 */     PieChart_Data nPieChartData = new PieChart_Data();
/*  85 */     nPieChartData.addPieChartValues(new PieChart_Value(0, 100.0F));
/*     */     
/*  87 */     this.pieWidth = nHeight - CFG.PADDING * 2;
/*  88 */     this.pieChart = new PieChart(nWidth - CFG.PADDING * 2 - this.pieWidth, CFG.PADDING, this.pieWidth, this.pieWidth, nPieChartData, null);
/*     */     
/*     */     try {
/*  91 */       this.lastTurnID = Game_Calendar.TURN_ID;
/*     */       
/*  93 */       this.colorText = DiplomacyManager.COLOR_NEUTRAL;
/*  94 */     } catch (Exception ex) {
/*  95 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */     try {
/* 102 */       if (Game_Calendar.TURN_ID != this.lastTurnID) {
/* 103 */         this.fPerc = (Game_Calendar.TURN_ID - this.espionageStartedTurnID) / (this.espionageEndTurnID - this.espionageStartedTurnID) * 100.0F;
/*     */         
/* 105 */         if (this.inRightMenu && this.fPerc >= 100.0F) {
/* 106 */           Game.addSimpleTask(new Game.SimpleTask("rebuildRight", this.iCurrent)
/*     */               {
/*     */                 public void update() {
/* 109 */                   Game.menuManager.rebuildInGame_Right();
/*     */                   
/* 111 */                   InGame_Info.iCivID = Game.player.iCivID;
/* 112 */                   InGame_Info.iCivID2 = this.id;
/*     */                   
/* 114 */                   Game.menuManager.rebuildInGame_Info(Game.lang.get("EspionageMission") + ": " + Game.lang.get("Completed"), Game.getCiv(this.id).getCivName());
/* 115 */                   InGame_Info.imgID = Images.infoDiplomacy;
/*     */                 }
/*     */               });
/*     */           
/* 119 */           Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_CourtSavePos")
/*     */               {
/*     */                 public void update() {
/* 122 */                   if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions2.idCourt) {
/* 123 */                     Game.menuManager.rebuildInGame_CourtSavePos();
/* 124 */                     Game.menuManager.setVisibleInGame_Court(true);
/* 125 */                     InGame_Court.lTime = 0L;
/*     */                   } 
/*     */                 }
/*     */               });
/*     */         } 
/*     */         
/* 131 */         this.sText2 = "" + (int)Math.min(100.0F, this.fPerc) + "%";
/* 132 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sText2);
/* 133 */         this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */         
/* 135 */         this.lastTurnID = Game_Calendar.TURN_ID;
/*     */       } 
/* 137 */     } catch (Exception ex) {
/* 138 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 141 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 148 */     if (this.iCurrent >= 0) {
/* 149 */       Game.getCiv(this.iCurrent).getFlag().getTexture().bind(1);
/*     */     } else {
/* 151 */       ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*     */     } 
/* 153 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 155 */     ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/* 156 */         getPosX() + CFG.PADDING * 4 + ImageManager.getImage(this.imageID).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */     
/* 158 */     oSB.flush();
/* 159 */     oSB.setShader(Renderer.shaderDefault);
/* 160 */     ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + CFG.PADDING * 4 + ImageManager.getImage(this.imageID).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */ 
/*     */ 
/*     */     
/* 164 */     this.pieChart.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, isActive, false, Math.max(0.0F, 100.0F - Math.max(1.0F, this.fPerc)), this.progressBar);
/*     */     
/* 166 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + ImageManager.getImage(this.imageID).getWidth() + ImageManager.getImage(Images.flagRect2).getWidth() + CFG.PADDING * 6 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */     
/* 168 */     Renderer.drawText(oSB, this.fontID, this.sText2, getPosX() + getWidth() - CFG.PADDING * 4 - this.pieWidth - this.iTextWidth2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, DiplomacyManager.COLOR_SPY);
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 173 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 174 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 176 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCurrent, Game.lang.get("EspionageMission")));
/* 177 */     nElements.add(new MenuElement_HoverElement(nData));
/* 178 */     nData.clear();
/*     */     
/* 180 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("EspionageProgress") + ": ", this.sText2, Images.time, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 181 */     nElements.add(new MenuElement_HoverElement(nData));
/* 182 */     nData.clear();
/*     */     
/* 184 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 189 */     if (getIsHovered()) {
/* 190 */       return super.getColor(isActive);
/*     */     }
/*     */     
/* 193 */     return this.colorText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 198 */     super.setIsHovered(isHovered);
/*     */     
/* 200 */     if (isHovered) {
/* 201 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCurrent;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 207 */     return this.iCurrent;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_OutlinerEspionageMission.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */