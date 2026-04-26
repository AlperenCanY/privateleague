/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class ButtonBuilding2_NotAvailable
/*     */   extends ButtonBuilding2
/*     */ {
/*     */   public String sTitle;
/*     */   public int iTitleWidth;
/*     */   public int iTitleHeight;
/*  22 */   public String sTitle2 = "";
/*     */   public int iTitleWidth2;
/*     */   
/*     */   public ButtonBuilding2_NotAvailable(int nProvinceID, boolean built, int building, int buildingID, int iPosX, int iPosY, int nWidth, boolean isClickable, boolean dueToTech, boolean dueToReligion, boolean dueToGovernment) {
/*  26 */     super(nProvinceID, built, building, buildingID, iPosX, iPosY, nWidth, isClickable);
/*     */     
/*     */     try {
/*  29 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/*  31 */       if (dueToTech) {
/*  32 */         this.sTitle = Game.lang.get("RequiredTechnology");
/*     */         
/*  34 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTitle);
/*  35 */         this.iTitleWidth = (int)glyphLayout.width;
/*  36 */         this.iTitleHeight = (int)glyphLayout.height;
/*     */         
/*  38 */         this.sTitle2 = ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredTechID[buildingID])).Name;
/*     */         
/*  40 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTitle2);
/*  41 */         this.iTitleWidth2 = (int)glyphLayout.width;
/*     */       }
/*  43 */       else if (dueToReligion && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredReligionID >= 0) {
/*  44 */         this.sTitle = Game.lang.get("Religion");
/*     */         
/*  46 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTitle);
/*  47 */         this.iTitleWidth = (int)glyphLayout.width;
/*  48 */         this.iTitleHeight = (int)glyphLayout.height;
/*     */         
/*  50 */         this.sTitle2 = (Game.religionManager.getReligion(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredReligionID)).Name;
/*     */         
/*  52 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTitle2);
/*  53 */         this.iTitleWidth2 = (int)glyphLayout.width;
/*     */       }
/*  55 */       else if (dueToReligion && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredGovernmentID >= 0) {
/*  56 */         this.sTitle = Game.lang.get("Government");
/*     */         
/*  58 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTitle);
/*  59 */         this.iTitleWidth = (int)glyphLayout.width;
/*  60 */         this.iTitleHeight = (int)glyphLayout.height;
/*     */         
/*  62 */         this.sTitle2 = (Game.ideologiesManager.getIdeology(((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredGovernmentID)).Name;
/*     */         
/*  64 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTitle2);
/*  65 */         this.iTitleWidth2 = (int)glyphLayout.width;
/*     */       } else {
/*     */         
/*  68 */         this.sTitle = Game.lang.get("RequiredBuilding");
/*     */         
/*  70 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTitle);
/*  71 */         this.iTitleWidth = (int)glyphLayout.width;
/*  72 */         this.iTitleHeight = (int)glyphLayout.height;
/*     */         
/*  74 */         this.sTitle2 = ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).Name[Math.max(0, buildingID - 1)];
/*     */         
/*  76 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sTitle2);
/*  77 */         this.iTitleWidth2 = (int)glyphLayout.width;
/*     */       } 
/*  79 */     } catch (Exception ex) {
/*  80 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  86 */     super.drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */ 
/*     */     
/*  89 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  90 */     Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  92 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.6F));
/*  93 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */     
/*  95 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.9F));
/*  96 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() / 2);
/*  97 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() / 2 + iTranslateY, getWidth(), getHeight() / 2, false, true);
/*  98 */     oSB.setColor(Color.WHITE);
/*     */     
/* 100 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sTitle, 
/* 101 */         getPosX() + getWidth() / 2 - this.iTitleWidth / 2 + iTranslateX, 
/* 102 */         getPosY() + getHeight() / 2 - this.iTitleHeight - CFG.PADDING + iTranslateY, Colors.HOVER_RIGHT);
/*     */ 
/*     */     
/* 105 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sTitle2, 
/* 106 */         getPosX() + getWidth() / 2 - this.iTitleWidth2 / 2 + iTranslateX, 
/* 107 */         getPosY() + getHeight() / 2 + CFG.PADDING + iTranslateY, Colors.HOVER_RIGHT2);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBuilding2_NotAvailable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */