/*     */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class MenuTitleIMG_War
/*     */   extends MenuTitle
/*     */ {
/*     */   public int imageID;
/*     */   public String sTextLeft;
/*  22 */   public int iTextLeftWidth = 0;
/*     */   
/*     */   public String sTextRight;
/*  25 */   public int iTextRightWidth = 0;
/*     */   
/*     */   public String sTextLeft2;
/*     */   
/*  29 */   public int iTextLeftWidth2 = 0;
/*     */   
/*     */   public String sTextRight2;
/*  32 */   public int iTextRightWidth2 = 0;
/*     */   
/*     */   public String sText2;
/*  35 */   public int iText2Width = 0;
/*     */   
/*  37 */   public int iLastTurnID = 0;
/*     */   
/*     */   public MenuTitleIMG_War(String sText, String sTextLeft, String sTextRight, String sTextLeft2, String sTextRight2, boolean movable, boolean resizable, int imageID) {
/*  40 */     super(sText, ImageManager.getImage(imageID).getHeight(), movable, resizable);
/*  41 */     this.imageID = imageID;
/*     */     
/*  43 */     this.sTextLeft = sTextLeft;
/*     */     
/*  45 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*  46 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sTextLeft);
/*  47 */     this.iTextLeftWidth = (int)glyphLayout.width;
/*     */     
/*  49 */     this.sTextRight = sTextRight;
/*  50 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), sTextRight);
/*  51 */     this.iTextRightWidth = (int)glyphLayout.width;
/*     */     
/*  53 */     this.sTextLeft2 = sTextLeft2;
/*  54 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), sTextLeft2);
/*  55 */     this.iTextLeftWidth2 = (int)glyphLayout.width;
/*     */     
/*  57 */     this.sTextRight2 = sTextRight2;
/*  58 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), sTextRight2);
/*  59 */     this.iTextRightWidth2 = (int)glyphLayout.width;
/*     */     
/*     */     try {
/*  62 */       this.sText2 = Game_Calendar.getNumOfDates_ByTurnID(((War)WarManager.lWars.get(InGame_War.key)).iWarTurnID);
/*  63 */       glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sText2);
/*  64 */       this.iText2Width = (int)glyphLayout.width;
/*  65 */     } catch (Exception ex) {
/*     */ 
/*     */       
/*  68 */       Game.menuManager.setVisibleInGame_War(false);
/*     */     } 
/*     */     
/*  71 */     this.iLastTurnID = Game_Calendar.TURN_ID;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/*  78 */     ImageManager.getImage(this.imageID).draw(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */     
/*  80 */     drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/*  81 */     drawText(oSB, nPosX, nPosY, nWidth, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawText(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/*  88 */     if (this.iLastTurnID != Game_Calendar.TURN_ID) {
/*     */       try {
/*  90 */         if (WarManager.lWars.containsKey(InGame_War.key)) {
/*  91 */           this.sText2 = Game_Calendar.getNumOfDates_ByTurnID(((War)WarManager.lWars.get(InGame_War.key)).iWarTurnID);
/*  92 */           Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sText2);
/*  93 */           this.iText2Width = (int)Renderer.glyphLayout.width;
/*     */           
/*  95 */           this.iLastTurnID = Game_Calendar.TURN_ID;
/*     */         } 
/*  97 */       } catch (Exception ex) {
/*  98 */         if (!WarManager.lWars.containsKey(InGame_War.key)) {
/*  99 */           Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*     */               {
/*     */                 public void update() {
/* 102 */                   Game.menuManager.rebuildInGame_Wars();
/*     */                 }
/*     */               });
/*     */         }
/* 106 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */     
/* 110 */     Renderer.drawText(oSB, this.fontID, getText(), nPosX + nWidth / 2 - getTextWidth() / 2, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), getColorText(titleStatus));
/* 111 */     Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sText2, nPosX + nWidth / 2 - this.iText2Width / 2, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorHovered);
/*     */     
/* 113 */     Renderer.drawText(oSB, CFG.FONT_BOLD_SMALL, this.sTextLeft2, nPosX + CFG.PADDING + ImageManager.getImage(Images.rulerFrame).getWidth() / 2 - this.iTextLeftWidth2 / 2, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorDefault);
/* 114 */     Renderer.drawText(oSB, CFG.FONT_BOLD_SMALL, this.sTextRight2, nPosX + nWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING - ImageManager.getImage(Images.rulerFrame).getWidth() / 2 - this.iTextRightWidth2 / 2, 1 + nPosY - getHeight() + getHeight() / 2 + CFG.PADDING, MenuTitle.colorDefault);
/*     */     
/* 116 */     if (titleStatus == Status.HOVERED || titleStatus == Status.ACTIVE) {
/* 117 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sTextLeft, nPosX + CFG.PADDING + ImageManager.getImage(Images.rulerFrame).getWidth() / 2 - this.iTextLeftWidth / 2, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), MenuTitle.colorDefault);
/* 118 */       Renderer.drawText(oSB, CFG.FONT_REGULAR_SMALL, this.sTextRight, nPosX + nWidth - Images.boxTitleBORDERWIDTH - CFG.PADDING - ImageManager.getImage(Images.rulerFrame).getWidth() / 2 - this.iTextRightWidth / 2, 1 + nPosY - getHeight() + getHeight() / 2 - getTextHeight(), MenuTitle.colorDefault);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleIMG_War.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */