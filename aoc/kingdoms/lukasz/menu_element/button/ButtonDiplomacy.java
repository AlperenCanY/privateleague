/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menus.MainMenu;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonDiplomacy
/*     */   extends Button
/*     */ {
/*     */   public int imageID;
/*  23 */   public List<String> sLines = new ArrayList<>();
/*  24 */   public List<Integer> iLinesWidth = new ArrayList<>();
/*  25 */   public int iLineSize = 0;
/*     */   
/*  27 */   public int iY_Text = 0;
/*  28 */   public int iconY = 0;
/*  29 */   public int iconH = 0;
/*     */   
/*     */   public ButtonDiplomacy(String sText, int imageID, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  32 */     this.imageID = imageID;
/*     */     
/*  34 */     this.iconY = iHeight / 10 + InGame_Civ.iMaxH_DiplomacyIcon / 2 - ImageManager.getImage(imageID).getHeight() / 2;
/*  35 */     this.iconH = iHeight / 5 + InGame_Civ.iMaxH_DiplomacyIcon;
/*     */     
/*  37 */     init(sText, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, iWidth, iHeight, true, true, false, false);
/*     */   }
/*     */   
/*     */   public ButtonDiplomacy(String sText, int imageID, int iPosX, int iPosY, int iWidth, int iHeight, boolean clickable) {
/*  41 */     this.imageID = imageID;
/*     */     
/*  43 */     this.iconY = iHeight / 10 + InGame_Civ.iMaxH_DiplomacyIcon / 2 - ImageManager.getImage(imageID).getHeight() / 2;
/*  44 */     this.iconH = iHeight / 5 + InGame_Civ.iMaxH_DiplomacyIcon;
/*     */     
/*  46 */     init(sText, CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, iWidth, iHeight, clickable, true, false, false);
/*     */   }
/*     */   
/*     */   public Color getColorHover1() {
/*  50 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE3.r, Colors.COLOR_GRADIENT_OVER_BLUE3.g, Colors.COLOR_GRADIENT_OVER_BLUE3.b, 0.15F);
/*     */   }
/*     */   
/*     */   public Color getColorHover2() {
/*  54 */     return new Color(Colors.COLOR_GRADIENT_OVER_BLUE3.r, Colors.COLOR_GRADIENT_OVER_BLUE3.g, Colors.COLOR_GRADIENT_OVER_BLUE3.b, 0.5F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  59 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F));
/*  60 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  62 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.3F));
/*  63 */     Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + this.iconH + iTranslateY, getWidth(), getHeight() - this.iconH, 1.0F);
/*     */     
/*  65 */     if (getIsHovered() || isActive) {
/*  66 */       oSB.setColor(getColorHover1());
/*  67 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     } else {
/*     */       
/*  70 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F));
/*  71 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + this.iconH + iTranslateY, getWidth(), getHeight() - this.iconH);
/*  72 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F));
/*  73 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + this.iconH + iTranslateY, getWidth(), getHeight() - this.iconH);
/*     */     } 
/*     */     
/*  76 */     if (getIsHovered() || isActive) {
/*  77 */       oSB.setColor(getColorHover2());
/*  78 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + this.iconH + iTranslateY, getWidth(), getHeight() - this.iconH);
/*     */     } 
/*     */ 
/*     */     
/*  82 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/*  83 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + this.iconH + iTranslateY, getWidth(), CFG.PADDING * 2, false, true);
/*  84 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 2 + iTranslateY, getWidth(), CFG.PADDING * 2);
/*     */     
/*  86 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.25F));
/*  87 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     
/*  89 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/*  90 */     Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - 2, getHeight() - 2, 1.0F);
/*     */     
/*  92 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F));
/*  93 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 1 + iTranslateY, getWidth(), 1);
/*  94 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), 1);
/*  95 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + this.iconH - 1 + iTranslateY, getWidth(), 1);
/*     */     
/*  97 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/*  98 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth(), 1);
/*  99 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 100 */     Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + this.iconH + iTranslateY, getWidth(), 1);
/*     */     
/* 102 */     if (getIsHovered() || isActive) {
/* 103 */       drawButtonSparks(oSB, iTranslateX, iTranslateY, isActive);
/*     */       
/* 105 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 1.0F));
/* 106 */       Renderer.drawBox(oSB, Images.statsRectBGBorder, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */     } 
/*     */     
/* 109 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   protected void drawButtonSparks(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 113 */     oSB.setColor(MainMenu.sparksColors);
/* 114 */     MenuManager.sparksAnimationHover.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 119 */     if (getClickable()) {
/* 120 */       ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + this.iconY + iTranslateY);
/*     */     } else {
/* 122 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.33F));
/* 123 */       ImageManager.getImage(this.imageID).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(this.imageID).getWidth() / 2 + iTranslateX, getPosY() + this.iconY + iTranslateY);
/* 124 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 127 */     for (int i = 0; i < this.iLineSize; i++) {
/* 128 */       Renderer.drawText(oSB, this.fontID, this.sLines.get(i), getPosX() + getWidth() / 2 - ((Integer)this.iLinesWidth.get(i)).intValue() / 2 + iTranslateX, getPosY() + this.iY_Text + (this.iTextHeight + CFG.PADDING * 2) * i + iTranslateY, getColor(isActive));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 134 */     this.sLines.clear();
/* 135 */     this.iLineSize = 0;
/* 136 */     this.iLinesWidth.clear();
/*     */     
/* 138 */     String[] words = sText.split(" ");
/*     */     
/* 140 */     int textPosX = 0;
/* 141 */     int maxW = getWidth() - CFG.PADDING * 2;
/*     */     
/* 143 */     String currentLine = "";
/*     */     int i, iSize;
/* 145 */     for (i = 0, iSize = words.length; i < iSize; i++) {
/* 146 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), words[i] + " ");
/* 147 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/*     */       
/* 149 */       textPosX += this.iTextWidth;
/*     */       
/* 151 */       if (textPosX < maxW) {
/* 152 */         currentLine = currentLine + words[i] + " ";
/*     */       } else {
/*     */         
/* 155 */         if (currentLine.length() <= 1) {
/* 156 */           currentLine = words[i] + " ";
/*     */           
/* 158 */           this.sLines.add(currentLine);
/* 159 */           currentLine = "";
/*     */         } else {
/*     */           
/* 162 */           this.sLines.add(currentLine);
/* 163 */           currentLine = words[i] + " ";
/*     */         } 
/*     */         
/* 166 */         textPosX = this.iTextWidth;
/*     */       } 
/*     */     } 
/*     */     
/* 170 */     if (currentLine.length() > 0) {
/* 171 */       this.sLines.add(currentLine);
/*     */     }
/*     */     
/* 174 */     if (this.sLines.size() > 0 && ((String)this.sLines.get(0)).length() > 0) {
/* 175 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(0));
/* 176 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */     } 
/*     */     
/* 179 */     this.iLineSize = this.sLines.size();
/*     */     
/* 181 */     for (i = 0; i < this.iLineSize; i++) {
/* 182 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), this.sLines.get(i));
/* 183 */       this.iLinesWidth.add(Integer.valueOf((int)Renderer.glyphLayout.width));
/*     */     } 
/*     */     
/* 186 */     this.iY_Text = this.iconH + (getHeight() - this.iconH) / 2 - (this.iTextHeight * this.iLineSize + CFG.PADDING * 2 * (this.iLineSize - 1)) / 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 191 */     return SoundsManager.DIPLOMACY_CLICK;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonDiplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */