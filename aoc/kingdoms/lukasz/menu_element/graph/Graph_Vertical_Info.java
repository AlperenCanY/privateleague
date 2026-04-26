/*     */ package aoc.kingdoms.lukasz.menu_element.graph;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Graph_Vertical_Info
/*     */ {
/*  16 */   private List<String> lTexts = null;
/*  17 */   private int iTextsSize = 0;
/*  18 */   private List<Integer> lTextWidths = null;
/*  19 */   private List<Color> lColors = null;
/*     */   
/*     */   private boolean isMoveable = false;
/*     */   private boolean moveRight = false;
/*  23 */   private int iTextWidth = 0;
/*  24 */   private int iTextPosX = 0;
/*     */   
/*  26 */   private long lTime = 0L;
/*     */   
/*  28 */   private List<Integer> lSortedIDs = null;
/*     */ 
/*     */ 
/*     */   
/*     */   protected Graph_Vertical_Info(List<String> nTexts, List<Color> nColors, int iWidth, boolean nSortText) {
/*  33 */     this.iTextsSize = nTexts.size();
/*     */     
/*  35 */     this.lTexts = new ArrayList<>();
/*  36 */     this.lColors = new ArrayList<>();
/*  37 */     this.lSortedIDs = new ArrayList<>();
/*     */     
/*  39 */     List<Boolean> tempAdded = new ArrayList<>();
/*     */     int i;
/*  41 */     for (i = 0; i < this.iTextsSize; i++) {
/*  42 */       this.lSortedIDs.add(Integer.valueOf(i));
/*  43 */       tempAdded.add(Boolean.valueOf(false));
/*     */     } 
/*  45 */     if (nSortText) {
/*  46 */       while (nTexts.size() != this.lTexts.size()) {
/*  47 */         int nMinID = 0;
/*     */         int j;
/*  49 */         for (j = 0; j < this.iTextsSize; j++) {
/*  50 */           if (!((Boolean)tempAdded.get(j)).booleanValue()) {
/*  51 */             nMinID = j;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*  56 */         for (j = nMinID + 1; j < this.iTextsSize; j++) {
/*  57 */           if (!((Boolean)tempAdded.get(j)).booleanValue() && CFG.compareAlphabetic_TwoString(nTexts.get(nMinID), nTexts.get(j))) {
/*  58 */             nMinID = j;
/*     */           }
/*     */         } 
/*     */         
/*  62 */         this.lTexts.add(nTexts.get(nMinID));
/*  63 */         this.lColors.add(nColors.get(nMinID));
/*     */         
/*  65 */         tempAdded.set(nMinID, Boolean.valueOf(true));
/*     */         
/*  67 */         this.lSortedIDs.set(nMinID, Integer.valueOf(this.lTexts.size() - 1));
/*     */       } 
/*     */     } else {
/*     */       
/*  71 */       this.lTexts = nTexts;
/*  72 */       this.lColors = nColors;
/*     */     } 
/*     */ 
/*     */     
/*  76 */     this.lTextWidths = new ArrayList<>();
/*     */     
/*  78 */     ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(0.7F);
/*     */     
/*  80 */     for (i = 0; i < this.iTextsSize; i++) {
/*  81 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(0), this.lTexts.get(i));
/*  82 */       this.iTextWidth += (int)Renderer.glyphLayout.width;
/*  83 */       this.lTextWidths.add(Integer.valueOf((int)Renderer.glyphLayout.width));
/*     */     } 
/*     */     
/*  86 */     ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(1.0F);
/*     */     
/*  88 */     this.iTextWidth += CFG.PADDING * this.iTextsSize + CFG.PADDING * (this.iTextsSize - 1) + (int)(CFG.TEXT_HEIGHT * 0.7F * this.iTextsSize);
/*     */     
/*  90 */     updateMoveable(iWidth);
/*     */   }
/*     */   
/*     */   protected final void updateMoveable(int iWidth) {
/*  94 */     if (this.iTextWidth > iWidth) {
/*  95 */       this.isMoveable = true;
/*  96 */       resetisMoveable();
/*     */     } else {
/*     */       
/*  99 */       resetisMoveable();
/* 100 */       this.isMoveable = false;
/* 101 */       this.iTextPosX = iWidth / 2 - this.iTextWidth / 2;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/* 108 */     if (this.isMoveable) {
/*     */       
/* 110 */       Renderer.clipView_Start(oSB, nPosX, CFG.GAME_HEIGHT - nPosY, nWidth, -((int)(CFG.TEXT_HEIGHT * 0.7F)) - CFG.PADDING);
/*     */       
/* 112 */       if (this.lTime < CFG.currentTimeMillis - 45L) {
/* 113 */         this.lTime = CFG.currentTimeMillis;
/*     */         
/* 115 */         if (this.moveRight) {
/* 116 */           this.iTextPosX--;
/*     */           
/* 118 */           if (-this.iTextPosX + nWidth >= this.iTextWidth + CFG.PADDING) {
/* 119 */             this.moveRight = !this.moveRight;
/*     */           }
/*     */         } else {
/*     */           
/* 123 */           this.iTextPosX++;
/*     */           
/* 125 */           if (this.iTextPosX >= 0) {
/* 126 */             this.moveRight = !this.moveRight;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 132 */     for (int i = 0, tempOffsetX = 0; i < this.iTextsSize; i++) {
/* 133 */       oSB.setColor(this.lColors.get(i));
/* 134 */       Images.pix.draw(oSB, nPosX + tempOffsetX + this.iTextPosX, nPosY, (int)(CFG.TEXT_HEIGHT * 0.7F), (int)(CFG.TEXT_HEIGHT * 0.7F));
/* 135 */       oSB.setColor(new Color(((Color)this.lColors.get(i)).r, ((Color)this.lColors.get(i)).g, ((Color)this.lColors.get(i)).b, 0.7F));
/* 136 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + tempOffsetX + this.iTextPosX, nPosY, (int)(CFG.TEXT_HEIGHT * 0.7F), (int)(CFG.TEXT_HEIGHT * 0.7F));
/*     */       
/* 138 */       tempOffsetX += (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING;
/*     */       
/* 140 */       Renderer.drawTextWithShadow(oSB, this.lTexts.get(i), nPosX + tempOffsetX + this.iTextPosX, nPosY, new Color(((Color)this.lColors.get(i)).r, ((Color)this.lColors.get(i)).g, ((Color)this.lColors.get(i)).b, 0.7F));
/*     */       
/* 142 */       tempOffsetX += ((Integer)this.lTextWidths.get(i)).intValue() + CFG.PADDING;
/*     */     } 
/*     */     
/* 145 */     if (this.isMoveable)
/*     */     {
/* 147 */       Renderer.clipView_End(oSB);
/*     */     }
/*     */   }
/*     */   
/*     */   protected final void resetisMoveable() {
/* 152 */     this.iTextPosX = 0;
/* 153 */     this.moveRight = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final int getTextSize() {
/* 159 */     return this.iTextsSize;
/*     */   }
/*     */   
/*     */   protected final String getText(int i) {
/* 163 */     return this.lTexts.get(i);
/*     */   }
/*     */   
/*     */   protected final List<Integer> getSorted() {
/* 167 */     return this.lSortedIDs;
/*     */   }
/*     */   
/*     */   protected final int getSortedID(int i) {
/* 171 */     return ((Integer)this.lSortedIDs.get(i)).intValue();
/*     */   }
/*     */   
/*     */   protected final List<Color> getColors() {
/* 175 */     return this.lColors;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\graph\Graph_Vertical_Info.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */