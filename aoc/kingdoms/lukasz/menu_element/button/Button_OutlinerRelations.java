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
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*     */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class Button_OutlinerRelations
/*     */   extends Button_Outliner
/*     */ {
/*     */   public String sText2;
/*  26 */   public int iTextWidth2 = 0;
/*     */   
/*     */   public int imageID;
/*     */   
/*  30 */   public static Color progressBarBG = new Color(0.09803922F, 0.09803922F, 0.15686275F, 1.0F);
/*  31 */   public Color progressBar = new Color(0.29411766F, 0.49019608F, 0.64705884F, 1.0F);
/*     */   
/*  33 */   public Color colorText = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   
/*  35 */   public int maxTextWidth2 = 0;
/*     */   
/*  37 */   public int pieWidth = 0;
/*     */   
/*     */   public PieChart pieChart;
/*  40 */   public float lastValue = -991258.25F;
/*  41 */   public int lastTurnID = 0;
/*     */   
/*  43 */   public float fPerc = 99.9F;
/*     */   
/*     */   public boolean improvingMode;
/*     */   
/*     */   public Button_OutlinerRelations(String sText, String sText2, int nPosX, int nPosY, int nWidth, int nHeight, int imageID, int iCivID, boolean improvingMode) {
/*  48 */     super(sText, nPosX, nPosY, nWidth, nHeight, iCivID);
/*     */     
/*  50 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*     */     
/*  52 */     this.imageID = imageID;
/*  53 */     this.improvingMode = improvingMode;
/*     */     
/*  55 */     this.sText2 = sText2;
/*  56 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText2);
/*  57 */     this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */     
/*  59 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), "-99");
/*  60 */     this.maxTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */     
/*  62 */     if (improvingMode) {
/*  63 */       this.progressBar = new Color(DiplomacyManager.COLOR_GREEN.r, DiplomacyManager.COLOR_GREEN.g, DiplomacyManager.COLOR_GREEN.b, 0.35F);
/*     */     } else {
/*  65 */       this.progressBar = new Color(DiplomacyManager.COLOR_RED.r, DiplomacyManager.COLOR_RED.g, DiplomacyManager.COLOR_RED.b, 0.35F);
/*     */     } 
/*     */ 
/*     */     
/*  69 */     PieChart_Data nPieChartData = new PieChart_Data();
/*  70 */     nPieChartData.addPieChartValues(new PieChart_Value(0, 100.0F));
/*     */     
/*  72 */     this.pieWidth = nHeight - CFG.PADDING * 2;
/*  73 */     this.pieChart = new PieChart(nWidth - CFG.PADDING * 2 - this.pieWidth, CFG.PADDING, this.pieWidth, this.pieWidth, nPieChartData, null);
/*     */     
/*     */     try {
/*  76 */       this.lastTurnID = -1;
/*  77 */       this.lastValue = (Game.getCiv(this.iCurrent)).diplomacy.getRelation(Game.player.iCivID);
/*     */       
/*  79 */       this.colorText = DiplomacyManager.getOpinion_Color((int)this.lastValue);
/*  80 */     } catch (Exception ex) {
/*  81 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */     try {
/*  88 */       if (Game_Calendar.TURN_ID != this.lastTurnID) {
/*  89 */         float preUpdatePerc = this.fPerc;
/*     */         
/*  91 */         this.fPerc = this.improvingMode ? (Game.getCiv(Game.player.iCivID)).diplomacy.getImprovingRelations_Perc(this.iCurrent) : (Game.getCiv(Game.player.iCivID)).diplomacy.getDamagingRelations_Perc(this.iCurrent);
/*     */         
/*  93 */         if (this.fPerc < 0.0F) {
/*  94 */           Game.addSimpleTask(new Game.SimpleTask("rebuildRight")
/*     */               {
/*     */                 public void update() {
/*  97 */                   Game.menuManager.rebuildInGame_Right();
/*     */                 }
/*     */               });
/*     */         }
/*     */ 
/*     */         
/* 103 */         if (this.fPerc > preUpdatePerc) {
/* 104 */           ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(this.iCurrent).getCapitalProvinceID(), this.improvingMode ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE);
/*     */         }
/*     */         
/* 107 */         this.lastTurnID = Game_Calendar.TURN_ID;
/*     */       } 
/*     */ 
/*     */       
/* 111 */       if (this.lastValue != (Game.getCiv(this.iCurrent)).diplomacy.getRelation(Game.player.iCivID)) {
/* 112 */         this.lastValue = (Game.getCiv(this.iCurrent)).diplomacy.getRelation(Game.player.iCivID);
/* 113 */         setText(DiplomacyManager.getOpinion_String((int)this.lastValue));
/*     */         
/* 115 */         this.sText2 = "" + (int)this.lastValue;
/* 116 */         Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sText2);
/* 117 */         this.iTextWidth2 = (int)Renderer.glyphLayout.width;
/*     */         
/* 119 */         this.colorText = DiplomacyManager.getOpinion_Color((int)this.lastValue);
/*     */       } 
/* 121 */     } catch (Exception ex) {
/* 122 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 125 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(this.imageID).getHeight() / 2 + iTranslateY);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     oSB.setShader(Renderer.shaderAlpha);
/* 131 */     if (this.iCurrent >= 0) {
/* 132 */       Game.getCiv(this.iCurrent).getFlag().getTexture().bind(1);
/*     */     } else {
/* 134 */       ImageManager.getImage(Images.randomCivilizationFlag).getTexture().bind(1);
/*     */     } 
/* 136 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 138 */     ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/* 139 */         getPosX() + CFG.PADDING * 4 + ImageManager.getImage(this.imageID).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */     
/* 141 */     oSB.flush();
/* 142 */     oSB.setShader(Renderer.shaderDefault);
/* 143 */     ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + CFG.PADDING * 4 + ImageManager.getImage(this.imageID).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */ 
/*     */ 
/*     */     
/* 147 */     this.pieChart.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, isActive, false, this.fPerc, this.progressBar);
/*     */     
/* 149 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + ImageManager.getImage(this.imageID).getWidth() + ImageManager.getImage(Images.flagRect2).getWidth() + CFG.PADDING * 6 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */     
/* 151 */     Renderer.drawText(oSB, this.fontID, this.sText2, getPosX() + getWidth() - CFG.PADDING * 4 - this.pieWidth - this.iTextWidth2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 156 */     this.menuElementHover = InGame_Civ.getHoverBetweenCivilizations(this.iCurrent, Game.player.iCivID, this.improvingMode, !this.improvingMode);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 161 */     if (getIsHovered()) {
/* 162 */       return super.getColor(isActive);
/*     */     }
/*     */     
/* 165 */     return this.colorText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 170 */     super.setIsHovered(isHovered);
/*     */     
/* 172 */     if (isHovered)
/* 173 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCurrent; 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_OutlinerRelations.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */