/*     */ package aoc.kingdoms.lukasz.menu;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvincesBG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menusEditor.CreateCiv;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivsEdit;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ColorPicker
/*     */ {
/*  25 */   private int iPosX = 100; private int iPosY = 100;
/*     */ 
/*     */   
/*     */   private boolean visible = false;
/*     */ 
/*     */   
/*     */   private int iSVHeight;
/*     */   
/*     */   private int iHUEWidth;
/*     */   
/*     */   private int iResizeHeight;
/*     */   
/*  37 */   private int fontID = 0;
/*     */   
/*     */   private boolean activeHUE = false;
/*     */   
/*     */   private boolean activeSV = false;
/*     */   
/*     */   private boolean activeResize = false;
/*     */   private boolean activeMove = false;
/*     */   private boolean activeClose = false;
/*  46 */   public static int activeRGB = -1;
/*  47 */   private int iActiveColorID = -1;
/*     */   
/*  49 */   private float fAlpha = 1.0F;
/*     */   
/*     */   private int iStartPosX;
/*     */   
/*     */   private int iStartPosY;
/*     */   
/*     */   private int iStartResizeHeight;
/*     */   
/*  57 */   private Color colorSVPos = Color.WHITE;
/*     */ 
/*     */   
/*     */   private int iLastSVPosX;
/*     */   
/*     */   private int iLastSVPosY;
/*     */   
/*     */   private int iLastHUEPosY;
/*     */   
/*  66 */   private final float RGB_TEXT_SCALE = 0.9F;
/*     */   
/*     */   private int iRGBTextWidth;
/*     */   
/*     */   private int iRTextWidth;
/*     */   private int iGTextWidth;
/*     */   private int iBTextWidth;
/*  73 */   public static int ACTIVE_CIV_ID = 0;
/*     */   
/*  75 */   private List<Box> lRGBBoxes = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*  79 */   private List<Box> lColorsBoxes = new ArrayList<>();
/*  80 */   private List<Color> lColors = new ArrayList<>();
/*     */   public ColorPicker_AoC_Action ColorPicker_AoC_Action;
/*     */   
/*     */   public enum PickerAction
/*     */   {
/*  85 */     NONE_ACTION,
/*  86 */     GAMECIVS_EDIT,
/*  87 */     CREATE_CIV_EDIT,
/*     */     
/*  89 */     CREATE_CIV_DIVISION,
/*  90 */     CREATE_CIV_OVERLAY,
/*     */     
/*  92 */     CIV_COLOR_NEWGAME,
/*  93 */     CIV_COLOR_INGAME;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateColorPicker_Action(PickerAction nAction) {
/* 105 */     switch (nAction) {
/*     */       case NONE_ACTION:
/* 107 */         this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */           {
/*     */             public void update() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void setActiveProvince_Action() {}
/*     */           };
/*     */         return;
/*     */       case GAMECIVS_EDIT:
/* 124 */         this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */           {
/*     */             public void update() {
/* 127 */               GameCivsEdit.nCiv.iR = (int)(ColorPicker.activeColor.r * 255.0F);
/* 128 */               GameCivsEdit.nCiv.iG = (int)(ColorPicker.activeColor.g * 255.0F);
/* 129 */               GameCivsEdit.nCiv.iB = (int)(ColorPicker.activeColor.b * 255.0F);
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void setActiveProvince_Action() {}
/*     */           };
/*     */         return;
/*     */       case CREATE_CIV_EDIT:
/* 140 */         this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */           {
/*     */             public void update() {
/* 143 */               CreateCiv.nCiv.iR = (int)(ColorPicker.activeColor.r * 255.0F);
/* 144 */               CreateCiv.nCiv.iG = (int)(ColorPicker.activeColor.g * 255.0F);
/* 145 */               CreateCiv.nCiv.iB = (int)(ColorPicker.activeColor.b * 255.0F);
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void setActiveProvince_Action() {}
/*     */           };
/*     */         return;
/*     */       case CREATE_CIV_DIVISION:
/* 156 */         this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */           {
/*     */             public void update() {
/* 159 */               Game.flagManager.flagEdit.lDivisionColors.set(Game.flagManager.activeColorID, new Color(ColorPicker.activeColor.r, ColorPicker.activeColor.g, ColorPicker.activeColor.b, 1.0F));
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void setActiveProvince_Action() {}
/*     */           };
/*     */         return;
/*     */       case CIV_COLOR_NEWGAME:
/* 170 */         this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */           {
/*     */             public void update() {
/* 173 */               Game.getCiv(ColorPicker.ACTIVE_CIV_ID).setR((int)(ColorPicker.activeColor.r * 255.0F));
/* 174 */               Game.getCiv(ColorPicker.ACTIVE_CIV_ID).setG((int)(ColorPicker.activeColor.g * 255.0F));
/* 175 */               Game.getCiv(ColorPicker.ACTIVE_CIV_ID).setB((int)(ColorPicker.activeColor.b * 255.0F));
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void setActiveProvince_Action() {}
/*     */           };
/*     */         return;
/*     */       case CIV_COLOR_INGAME:
/* 186 */         this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */           {
/*     */             public void update() {
/* 189 */               Game.getCiv(ColorPicker.ACTIVE_CIV_ID).setR((int)(ColorPicker.activeColor.r * 255.0F));
/* 190 */               Game.getCiv(ColorPicker.ACTIVE_CIV_ID).setG((int)(ColorPicker.activeColor.g * 255.0F));
/* 191 */               Game.getCiv(ColorPicker.ACTIVE_CIV_ID).setB((int)(ColorPicker.activeColor.b * 255.0F));
/*     */               
/* 193 */               FBOProvincesBG.redrawnProvinces();
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             public void setActiveProvince_Action() {}
/*     */           };
/*     */         return;
/*     */     } 
/* 204 */     this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */       {
/*     */         public void update() {}
/*     */ 
/*     */         
/*     */         public void setActiveProvince_Action() {}
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   class Box
/*     */   {
/*     */     private int iPosX;
/*     */     
/*     */     private int iPosY;
/*     */     
/*     */     private int iWidth;
/*     */     
/*     */     private int iHeight;
/*     */     
/*     */     private boolean visible = true;
/*     */ 
/*     */     
/*     */     public Box(int iPosX, int iPosY, int iWidth, int iHeight) {
/* 228 */       this.iPosX = iPosX;
/* 229 */       this.iPosY = iPosY;
/* 230 */       this.iWidth = iWidth;
/* 231 */       this.iHeight = iHeight;
/*     */     }
/*     */     
/*     */     public final int getPosX() {
/* 235 */       return this.iPosX;
/*     */     }
/*     */     
/*     */     public final void setPosX(int iPosX) {
/* 239 */       this.iPosX = iPosX;
/*     */     }
/*     */     
/*     */     public final int getPosY() {
/* 243 */       return this.iPosY;
/*     */     }
/*     */     
/*     */     public final void setPosY(int iPosY) {
/* 247 */       this.iPosY = iPosY;
/*     */     }
/*     */     
/*     */     public final int getWidth() {
/* 251 */       return this.iWidth;
/*     */     }
/*     */     
/*     */     public final int getHeight() {
/* 255 */       return this.iHeight;
/*     */     }
/*     */     
/*     */     public final void setWidth(int iWidth) {
/* 259 */       this.iWidth = iWidth;
/*     */     }
/*     */     
/*     */     public final void setHeight(int iHeight) {
/* 263 */       this.iHeight = iHeight;
/*     */     }
/*     */     
/*     */     public final void setVisible(boolean visible) {
/* 267 */       this.visible = visible;
/*     */     }
/*     */     
/*     */     public final boolean getVisible() {
/* 271 */       return this.visible;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 277 */   public static Color hueColor = new Color(1.0F, 0.0F, 0.0F, 1.0F);
/* 278 */   public static Color activeColor = new Color(1.0F, 0.0F, 0.0F, 1.0F);
/*     */   
/* 280 */   private float[] hsv = new float[] { 0.0F, 1.0F, 1.0F };
/* 281 */   private float hueVal = 1.0F;
/*     */   
/*     */   public ColorPicker() {
/* 284 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */     
/* 286 */     glyphLayout.setText(Renderer.fontMain.get(this.fontID), "G 255");
/* 287 */     this.iRGBTextWidth = (int)glyphLayout.width;
/*     */     
/* 289 */     updateRGBWidth();
/*     */     
/* 291 */     this.lRGBBoxes.add(new Box(CFG.PADDING, ImageManager.getImage(Images.btn_close).getHeight() + ImageManager.getImage(Images.btn_close).getHeight() / 2, this.iRGBTextWidth + CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 292 */     this.lRGBBoxes.add(new Box(CFG.PADDING, ImageManager.getImage(Images.btn_close).getHeight() + ImageManager.getImage(Images.btn_close).getHeight() / 2 + CFG.PADDING + CFG.TEXT_HEIGHT + CFG.PADDING * 2, this.iRGBTextWidth + CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 293 */     this.lRGBBoxes.add(new Box(CFG.PADDING, ImageManager.getImage(Images.btn_close).getHeight() + ImageManager.getImage(Images.btn_close).getHeight() / 2 + CFG.PADDING * 2 + (CFG.TEXT_HEIGHT + CFG.PADDING * 2) * 2, this.iRGBTextWidth + CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/*     */     
/* 295 */     updateColorPicker_Action(PickerAction.NONE_ACTION);
/*     */   }
/*     */   
/*     */   public final void buildColors() {
/* 299 */     this.lColorsBoxes.add(new Box(0, CFG.PADDING, getColorBoxWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 300 */     this.lColors.add(new Color(activeColor.r, activeColor.g, activeColor.b, 1.0F));
/*     */     
/* 302 */     Random oR = new Random();
/*     */     
/* 304 */     for (int i = ((Box)this.lColorsBoxes.get(0)).getPosX() + ((Box)this.lColorsBoxes.get(0)).getWidth(); i < CFG.GAME_WIDTH; ) {
/* 305 */       this.lColorsBoxes.add(new Box(i, CFG.PADDING, getColorBoxWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2));
/* 306 */       this.lColors.add(new Color(Game.oR.nextInt(256) / 255.0F, Game.oR.nextInt(256) / 255.0F, Game.oR.nextInt(256) / 255.0F, 1.0F));
/*     */       
/* 308 */       i += getColorBoxWidth();
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateColors() {
/* 313 */     this.lColors.set(0, new Color(activeColor.r, activeColor.g, activeColor.b, 1.0F));
/*     */     
/* 315 */     for (int i = 1; i < this.lColors.size(); i++) {
/* 316 */       this.lColors.set(i, new Color(Game.oR.nextInt(256) / 255.0F, Game.oR.nextInt(256) / 255.0F, Game.oR.nextInt(256) / 255.0F, 1.0F));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final int getPickerHue_InnerShadowWidth() {
/* 323 */     return CFG.PADDING * 2;
/*     */   }
/*     */   
/*     */   public final void draw(SpriteBatch oSB, int iTranslateX) {
/* 327 */     oSB.setColor(1.0F, 1.0F, 1.0F, this.fAlpha);
/* 328 */     Renderer.drawBoxHover(oSB, this.iPosX - CFG.PADDING * 2 + iTranslateX, this.iPosY - CFG.PADDING * 2, getWidth() + CFG.PADDING * 4, getHeight() + CFG.PADDING * 4, this.fAlpha);
/*     */     
/* 330 */     oSB.setColor(Color.WHITE);
/* 331 */     ImageManager.getImage(Images.pickerHUE).draw(oSB, this.iPosX + this.iSVHeight + CFG.PADDING + iTranslateX, this.iPosY, this.iHUEWidth, this.iSVHeight);
/*     */     
/* 333 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.275F));
/* 334 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, this.iPosX + this.iSVHeight + CFG.PADDING + iTranslateX, this.iPosY, getPickerHue_InnerShadowWidth(), this.iSVHeight);
/* 335 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth - getPickerHue_InnerShadowWidth() + iTranslateX, this.iPosY, getPickerHue_InnerShadowWidth(), this.iSVHeight, true, false);
/*     */     
/* 337 */     oSB.setColor(Color.WHITE);
/* 338 */     Images.pix.draw(oSB, this.iPosX + iTranslateX, this.iPosY, this.iSVHeight, this.iSVHeight);
/*     */     
/* 340 */     oSB.setColor(hueColor);
/* 341 */     ImageManager.getImage(Images.pickerSV).draw(oSB, this.iPosX + iTranslateX, this.iPosY, this.iSVHeight, this.iSVHeight);
/*     */     
/* 343 */     if (this.activeMove) {
/* 344 */       oSB.setColor(Color.BLACK);
/* 345 */       ImageManager.getImage(Images.pickerEdge).draw(oSB, this.iPosX + 1 + iTranslateX, this.iPosY, true, true);
/*     */     } else {
/*     */       
/* 348 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.825F));
/* 349 */       ImageManager.getImage(Images.pickerEdge).draw(oSB, this.iPosX + 1 + iTranslateX, this.iPosY, true, true);
/*     */     } 
/*     */     
/* 352 */     if (this.activeResize) {
/* 353 */       oSB.setColor(Color.WHITE);
/* 354 */       ImageManager.getImage(Images.pickerEdge).draw(oSB, this.iPosX + this.iSVHeight - ImageManager.getImage(Images.pickerEdge).getWidth() + iTranslateX, this.iPosY + this.iSVHeight - ImageManager.getImage(Images.pickerEdge).getHeight());
/*     */     } else {
/*     */       
/* 357 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.675F));
/* 358 */       ImageManager.getImage(Images.pickerEdge).draw(oSB, this.iPosX + this.iSVHeight - ImageManager.getImage(Images.pickerEdge).getWidth() + iTranslateX, this.iPosY + this.iSVHeight - ImageManager.getImage(Images.pickerEdge).getHeight());
/*     */       
/* 360 */       if (!Renderer.clipView_Start(oSB, this.iPosX + iTranslateX, CFG.GAME_HEIGHT - this.iPosY, this.iSVHeight, -this.iSVHeight)) {
/*     */         return;
/*     */       }
/*     */ 
/*     */       
/* 365 */       oSB.setColor(this.colorSVPos);
/* 366 */       ImageManager.getImage(Images.pickerSVPos).draw(oSB, this.iPosX + this.iLastSVPosX - ImageManager.getImage(Images.pickerSVPos).getWidth() / 2 + iTranslateX, this.iPosY + this.iLastSVPosY - ImageManager.getImage(Images.pickerSVPos).getHeight() / 2);
/*     */       
/* 368 */       Renderer.clipView_End(oSB);
/*     */ 
/*     */       
/* 371 */       oSB.setColor(0.0F, 0.0F, 0.0F, this.fAlpha);
/* 372 */       Images.pix.draw2(oSB, this.iPosX + this.iSVHeight + CFG.PADDING + CFG.PADDING + iTranslateX, this.iPosY - 1 + this.iLastHUEPosY, this.iHUEWidth - CFG.PADDING * 2 + 1, 1);
/*     */     } 
/*     */     
/* 375 */     oSB.setColor(Color.BLACK);
/* 376 */     Renderer.drawRect(oSB, this.iPosX + iTranslateX, this.iPosY - 1, this.iSVHeight, this.iSVHeight + 2);
/* 377 */     Renderer.drawRect(oSB, this.iPosX + CFG.PADDING + this.iSVHeight + iTranslateX, this.iPosY - 1, this.iHUEWidth, this.iSVHeight + 2);
/*     */     
/* 379 */     drawRGBText(oSB, 0, this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth + ((Box)this.lRGBBoxes.get(0)).getPosX() + iTranslateX, this.iPosY + ((Box)this.lRGBBoxes.get(0)).getPosY(), ((Box)this.lRGBBoxes.get(0)).getWidth(), ((Box)this.lRGBBoxes.get(0)).getHeight(), "R", "" + (int)(activeColor.r * 255.0F), this.iRTextWidth);
/* 380 */     drawRGBText(oSB, 1, this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth + ((Box)this.lRGBBoxes.get(1)).getPosX() + iTranslateX, this.iPosY + ((Box)this.lRGBBoxes.get(1)).getPosY(), ((Box)this.lRGBBoxes.get(1)).getWidth(), ((Box)this.lRGBBoxes.get(1)).getHeight(), "G", "" + (int)(activeColor.g * 255.0F), this.iGTextWidth);
/* 381 */     drawRGBText(oSB, 2, this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth + ((Box)this.lRGBBoxes.get(2)).getPosX() + iTranslateX, this.iPosY + ((Box)this.lRGBBoxes.get(2)).getPosY(), ((Box)this.lRGBBoxes.get(2)).getWidth(), ((Box)this.lRGBBoxes.get(2)).getHeight(), "B", "" + (int)(activeColor.b * 255.0F), this.iBTextWidth);
/*     */     
/* 383 */     drawColorBoxes(oSB, this.iPosX + iTranslateX, this.iPosY + this.iSVHeight);
/* 384 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.175F));
/* 385 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, this.iPosX + ((Box)this.lColorsBoxes.get(0)).getPosX() + iTranslateX, this.iPosY + this.iSVHeight + ((Box)this.lColorsBoxes.get(0)).getPosY(), getWidth(), ((Box)this.lColorsBoxes.get(this.lColorsBoxes.size() - 1)).getHeight(), false, true);
/*     */     
/* 387 */     if (this.iActiveColorID >= 0) {
/* 388 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 389 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, this.iPosX + ((Box)this.lColorsBoxes.get(this.iActiveColorID)).getPosX() + iTranslateX, this.iPosY + this.iSVHeight + ((Box)this.lColorsBoxes.get(0)).getPosY(), ((Box)this.lColorsBoxes.get(this.iActiveColorID)).getWidth(), ((Box)this.lColorsBoxes.get(this.lColorsBoxes.size() - 1)).getHeight());
/*     */     } 
/*     */     
/* 392 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, this.fAlpha));
/* 393 */     Renderer.drawRect(oSB, this.iPosX + ((Box)this.lColorsBoxes.get(0)).getPosX() + iTranslateX, this.iPosY + this.iSVHeight + ((Box)this.lColorsBoxes.get(0)).getPosY(), getWidth(), ((Box)this.lColorsBoxes.get(this.lColorsBoxes.size() - 1)).getHeight());
/*     */     
/* 395 */     oSB.setColor(Color.WHITE);
/*     */     
/* 397 */     ImageManager.getImage(this.activeClose ? Images.btnh_close : Images.btn_close).draw(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.btn_close).getWidth() + iTranslateX, getPosY());
/*     */   }
/*     */   
/*     */   public final void drawRGBText(SpriteBatch oSB, int boxID, int nPosX, int nPosY, int nWidth, int nHeight, String sLeft, String sRight, int nRightWidth) {
/* 401 */     oSB.setColor(Colors.COLOR_COLOR_PICKER_RGB_BG);
/* 402 */     Images.pix.draw(oSB, nPosX, nPosY, nWidth, nHeight);
/*     */     
/* 404 */     if (activeRGB == boxID) {
/* 405 */       oSB.setColor(Colors.COLOR_LOADING_SPLIT_ACTIVE);
/*     */     } else {
/* 407 */       oSB.setColor(Colors.COLOR_LOADING_SPLIT);
/*     */     } 
/* 409 */     Renderer.drawRect(oSB, nPosX, nPosY, nWidth, nHeight);
/*     */     
/* 411 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 412 */     Renderer.drawRect(oSB, nPosX - 1, nPosY - 1, nWidth + 2, nHeight + 2);
/*     */     
/* 414 */     oSB.setColor(Color.WHITE);
/*     */     
/* 416 */     Renderer.drawText(oSB, this.fontID, sLeft, nPosX + CFG.PADDING, nPosY + nHeight / 2 - CFG.TEXT_HEIGHT / 2, new Color(0.84F, 0.84F, 0.88F, 1.0F));
/*     */     
/* 418 */     ((BitmapFont)Renderer.fontMain.get(this.fontID)).getData().setScale(0.9F);
/* 419 */     Renderer.drawText(oSB, this.fontID, sRight, nPosX + nWidth - CFG.PADDING - (int)(nRightWidth * 0.9F), nPosY + nHeight / 2 - CFG.TEXT_HEIGHT / 2, Color.WHITE);
/* 420 */     ((BitmapFont)Renderer.fontMain.get(this.fontID)).getData().setScale(1.0F);
/*     */   }
/*     */   
/*     */   public final void drawColorBoxes(SpriteBatch oSB, int nPosX, int nPosY) {
/* 424 */     for (int i = this.lColorsBoxes.size() - 1; i >= 0; i--) {
/* 425 */       if (((Box)this.lColorsBoxes.get(i)).getVisible()) {
/* 426 */         oSB.setColor(((Color)this.lColors.get(i)).r, ((Color)this.lColors.get(i)).g, ((Color)this.lColors.get(i)).b, this.fAlpha);
/* 427 */         Images.pix.draw(oSB, nPosX + ((Box)this.lColorsBoxes.get(i)).getPosX(), nPosY + ((Box)this.lColorsBoxes.get(i)).getPosY(), ((Box)this.lColorsBoxes.get(i)).getWidth(), ((Box)this.lColorsBoxes.get(i)).getHeight());
/*     */         
/* 429 */         oSB.setColor(new Color(0.0F, 0.0F, 0.0F, this.fAlpha));
/* 430 */         ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + ((Box)this.lColorsBoxes.get(i)).getPosX() + ((Box)this.lColorsBoxes.get(i)).getWidth(), nPosY + ((Box)this.lColorsBoxes.get(i)).getPosY(), 1, ((Box)this.lColorsBoxes.get(i)).getHeight());
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void touchUp() {
/* 438 */     if (this.activeResize) {
/* 439 */       this.iLastSVPosX = (int)((this.iLastSVPosX * this.iSVHeight) / this.iStartResizeHeight);
/* 440 */       this.iLastSVPosY = (int)((this.iLastSVPosY * this.iSVHeight) / this.iStartResizeHeight);
/* 441 */       this.iLastHUEPosY = (int)((this.iLastHUEPosY * this.iSVHeight) / this.iStartResizeHeight);
/*     */     }
/* 443 */     else if (this.activeClose && 
/* 444 */       this.iLastSVPosX >= getPosX() + getWidth() - ImageManager.getImage(Images.btn_close).getWidth() && this.iLastSVPosX <= getPosX() + getWidth() && this.iLastSVPosY >= this.iPosY && this.iLastSVPosY <= this.iPosY + ImageManager.getImage(Images.btn_close).getHeight()) {
/* 445 */       setVisible(false, null);
/*     */     } 
/*     */ 
/*     */     
/* 449 */     this.activeSV = false;
/* 450 */     this.activeHUE = false;
/* 451 */     this.activeResize = false;
/* 452 */     this.activeMove = false;
/* 453 */     this.activeClose = false;
/* 454 */     this.iActiveColorID = -1;
/*     */     
/* 456 */     this.fAlpha = 1.0F;
/*     */   }
/*     */   
/*     */   public final void touch(int screenX, int screenY) {
/* 460 */     if (this.activeHUE) {
/* 461 */       if (screenY <= this.iPosY) {
/* 462 */         screenY = this.iPosY + 1;
/*     */       }
/* 464 */       else if (screenY > this.iPosY + this.iSVHeight) {
/* 465 */         screenY = this.iPosY + this.iSVHeight;
/*     */       } 
/*     */       
/* 468 */       if (screenX < this.iPosX + this.iSVHeight + CFG.PADDING) {
/* 469 */         screenX = this.iPosX + this.iSVHeight + CFG.PADDING;
/*     */       }
/* 471 */       else if (screenX > this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth) {
/* 472 */         screenX = this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth;
/*     */       } 
/*     */       
/* 475 */       updateHUE(screenY);
/* 476 */       updateSV(this.iPosX + this.iLastSVPosX, this.iPosY + this.iLastSVPosY);
/*     */     }
/* 478 */     else if (this.activeSV) {
/* 479 */       if (screenY < this.iPosY) {
/* 480 */         screenY = this.iPosY;
/*     */       }
/* 482 */       else if (screenY > this.iPosY + this.iSVHeight) {
/* 483 */         screenY = this.iPosY + this.iSVHeight;
/*     */       } 
/*     */       
/* 486 */       if (screenX < this.iPosX) {
/* 487 */         screenX = this.iPosX;
/*     */       }
/* 489 */       else if (screenX > this.iPosX + this.iSVHeight) {
/* 490 */         screenX = this.iPosX + this.iSVHeight;
/*     */       } 
/*     */       
/* 493 */       updateSV(screenX, screenY);
/*     */       
/* 495 */       this.iLastSVPosX = screenX - this.iPosX;
/* 496 */       this.iLastSVPosY = screenY - this.iPosY;
/*     */     } else {
/* 498 */       if (this.activeResize) {
/* 499 */         setSVHeight(screenY - this.iPosY - this.iStartPosY);
/*     */         
/*     */         return;
/*     */       } 
/* 503 */       if (this.activeMove) {
/* 504 */         setPosX(screenX - this.iStartPosX);
/* 505 */         setPosY(screenY - this.iStartPosY);
/*     */         
/* 507 */         this.fAlpha = 0.75F;
/*     */         return;
/*     */       } 
/* 510 */       if (this.iActiveColorID >= 0) {
/* 511 */         for (int i = 0; i < this.lColorsBoxes.size(); i++) {
/* 512 */           if (((Box)this.lColorsBoxes.get(i)).getVisible() && screenX >= this.iPosX + ((Box)this.lColorsBoxes.get(i)).getPosX() && screenX <= this.iPosX + ((Box)this.lColorsBoxes.get(i)).getPosX() + ((Box)this.lColorsBoxes.get(i)).getWidth()) {
/* 513 */             this.iActiveColorID = i;
/*     */             
/* 515 */             if ((int)(activeColor.r * 255.0F) != (int)(((Color)this.lColors.get(i)).r * 255.0F) && (int)(activeColor.r * 255.0F) != (int)(((Color)this.lColors.get(i)).g * 255.0F) && (int)(activeColor.r * 255.0F) != (int)(((Color)this.lColors.get(i)).b * 255.0F)) {
/* 516 */               RGBtoHSV((int)(((Color)this.lColors.get(i)).r * 255.0F), (int)(((Color)this.lColors.get(i)).g * 255.0F), (int)(((Color)this.lColors.get(i)).b * 255.0F));
/*     */             }
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 522 */       } else if (activeRGB >= 0) {
/* 523 */         setActiveRGB_Box(screenX, screenY);
/* 524 */         showKeyboard();
/*     */       }
/* 526 */       else if (this.activeClose) {
/* 527 */         this.iLastSVPosX = screenX;
/* 528 */         this.iLastSVPosY = screenY;
/*     */       } else {
/*     */         
/* 531 */         if (screenX >= this.iPosX + this.iSVHeight - this.iResizeHeight && screenX <= this.iPosX + this.iSVHeight && screenY >= this.iPosY + this.iSVHeight - this.iResizeHeight && screenY <= this.iPosY + this.iSVHeight) {
/* 532 */           this.activeResize = true;
/*     */           
/* 534 */           this.iStartPosY = screenY - this.iPosY - this.iSVHeight;
/* 535 */           this.iStartResizeHeight = this.iSVHeight;
/*     */           
/* 537 */           this.fAlpha = 0.75F;
/*     */           
/*     */           return;
/*     */         } 
/* 541 */         if (screenX >= this.iPosX && screenX <= this.iPosX + this.iResizeHeight && screenY >= this.iPosY && screenY <= this.iPosY + this.iResizeHeight) {
/* 542 */           this.activeMove = true;
/*     */           
/* 544 */           this.iStartPosX = screenX - this.iPosX;
/* 545 */           this.iStartPosY = screenY - this.iPosY;
/*     */           
/*     */           return;
/*     */         } 
/* 549 */         if (screenX >= this.iPosX + this.iSVHeight + CFG.PADDING && screenX <= this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth && screenY >= this.iPosY && screenY <= this.iPosY + this.iSVHeight) {
/* 550 */           updateHUE(screenY);
/* 551 */           updateSV(this.iPosX + this.iLastSVPosX, this.iPosY + this.iLastSVPosY);
/*     */           
/* 553 */           this.activeHUE = true;
/*     */           
/* 555 */           activeRGB = -1;
/* 556 */           Game.keyboard.hideKeyboard();
/*     */         
/*     */         }
/* 559 */         else if (screenX >= this.iPosX && screenX <= this.iPosX + this.iSVHeight && screenY >= this.iPosY && screenY <= this.iPosY + this.iSVHeight) {
/* 560 */           updateSV(screenX, screenY);
/* 561 */           this.activeSV = true;
/*     */           
/* 563 */           this.iLastSVPosX = screenX - this.iPosX;
/* 564 */           this.iLastSVPosY = screenY - this.iPosY;
/*     */           
/* 566 */           activeRGB = -1;
/* 567 */           Game.keyboard.hideKeyboard();
/*     */         
/*     */         }
/* 570 */         else if (screenX >= this.iPosX + ((Box)this.lColorsBoxes.get(0)).getPosX() && screenX <= this.iPosX + getWidth() && screenY >= this.iPosY + this.iSVHeight + ((Box)this.lColorsBoxes.get(0)).getPosY() && screenY <= this.iPosY + this.iSVHeight + ((Box)this.lColorsBoxes.get(0)).getPosY() + ((Box)this.lColorsBoxes.get(0)).getHeight()) {
/* 571 */           for (int i = 0; i < this.lColorsBoxes.size(); i++) {
/* 572 */             if (((Box)this.lColorsBoxes.get(i)).getVisible() && screenX >= this.iPosX + ((Box)this.lColorsBoxes.get(i)).getPosX() && screenX <= this.iPosX + ((Box)this.lColorsBoxes.get(i)).getPosX() + ((Box)this.lColorsBoxes.get(i)).getWidth() && screenY >= this.iPosY + this.iSVHeight + ((Box)this.lColorsBoxes.get(i)).getPosY() && screenY <= this.iPosY + this.iSVHeight + ((Box)this.lColorsBoxes.get(i)).getPosY() + ((Box)this.lColorsBoxes.get(i)).getHeight()) {
/* 573 */               this.iActiveColorID = i;
/*     */               
/* 575 */               if ((int)(activeColor.r * 255.0F) != (int)(((Color)this.lColors.get(i)).r * 255.0F) && (int)(activeColor.r * 255.0F) != (int)(((Color)this.lColors.get(i)).g * 255.0F) && (int)(activeColor.r * 255.0F) != (int)(((Color)this.lColors.get(i)).b * 255.0F)) {
/* 576 */                 RGBtoHSV((int)(((Color)this.lColors.get(i)).r * 255.0F), (int)(((Color)this.lColors.get(i)).g * 255.0F), (int)(((Color)this.lColors.get(i)).b * 255.0F));
/*     */               }
/*     */               
/*     */               break;
/*     */             } 
/*     */           } 
/* 582 */           activeRGB = -1;
/* 583 */           Game.keyboard.hideKeyboard();
/*     */         
/*     */         }
/* 586 */         else if (screenX >= this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth + CFG.PADDING + ((Box)this.lRGBBoxes.get(0)).getPosX() && screenX <= this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth + CFG.PADDING + ((Box)this.lRGBBoxes.get(0)).getPosX() + ((Box)this.lRGBBoxes.get(0)).getWidth() && screenY >= this.iPosY + ((Box)this.lRGBBoxes.get(0)).getPosY() && screenY <= this.iPosY + ((Box)this.lRGBBoxes.get(2)).getPosY() + ((Box)this.lRGBBoxes.get(2)).getHeight()) {
/* 587 */           setActiveRGB_Box(screenX, screenY);
/*     */           
/* 589 */           showKeyboard();
/*     */         }
/* 591 */         else if (screenX >= getPosX() + getWidth() - ImageManager.getImage(Images.btn_close).getWidth() && screenX <= getPosX() + getWidth() && screenY >= this.iPosY && screenY <= this.iPosY + ImageManager.getImage(Images.btn_close).getHeight()) {
/* 592 */           this.activeClose = true;
/*     */         } 
/*     */       } 
/* 595 */     }  this.ColorPicker_AoC_Action.update();
/*     */   }
/*     */   
/*     */   private final void showKeyboard() {
/* 599 */     if (activeRGB >= 0) {
/* 600 */       if (Keyboard.keyboardMode) {
/* 601 */         Game.keyboard.hideKeyboard();
/*     */       }
/* 603 */       Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.COLORPICKER, (activeRGB == 0) ? ("" + (int)(activeColor.r * 255.0F)) : ((activeRGB == 1) ? ("" + (int)(activeColor.g * 255.0F)) : ("" + (int)(activeColor.b * 255.0F))));
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void setActiveRGB_Box(int screenX, int screenY) {
/* 608 */     for (int i = 0; i < this.lRGBBoxes.size(); i++) {
/* 609 */       if (screenX >= this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth + CFG.PADDING + ((Box)this.lRGBBoxes.get(i)).getPosX() && screenX <= this.iPosX + this.iSVHeight + CFG.PADDING + this.iHUEWidth + CFG.PADDING + ((Box)this.lRGBBoxes.get(i)).getPosX() + ((Box)this.lRGBBoxes.get(i)).getWidth() && screenY >= this.iPosY + ((Box)this.lRGBBoxes.get(i)).getPosY() && screenY <= this.iPosY + ((Box)this.lRGBBoxes.get(i)).getPosY() + ((Box)this.lRGBBoxes.get(i)).getHeight()) {
/* 610 */         activeRGB = i;
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 615 */     activeRGB = -1;
/*     */   }
/*     */   
/*     */   private final void updateHUE(int screenY) {
/* 619 */     float perc = 1.0F - (screenY - this.iPosY) / this.iSVHeight;
/* 620 */     this.hsv[0] = this.hueVal = perc * 360.0F;
/* 621 */     this.hsv[2] = 1.0F; this.hsv[1] = 1.0F;
/* 622 */     HSVtoRGB(this.hsv, hueColor);
/* 623 */     updateSV(this.iLastSVPosX, this.iLastSVPosY);
/*     */     
/* 625 */     this.iLastHUEPosY = screenY - this.iPosY;
/*     */   }
/*     */   
/*     */   private final void updateSV(int screenX, int screenY) {
/* 629 */     float sat = (screenX - this.iPosX) / this.iSVHeight;
/* 630 */     float val = 1.0F - (screenY - this.iPosY) / this.iSVHeight;
/*     */     
/* 632 */     this.hsv[0] = this.hueVal;
/* 633 */     this.hsv[1] = sat;
/* 634 */     this.hsv[2] = val;
/*     */     
/* 636 */     updateColorSVPos(screenY - this.iPosY);
/*     */     
/* 638 */     HSVtoRGB(this.hsv, activeColor);
/*     */     
/* 640 */     updateRGBWidth();
/*     */   }
/*     */   
/*     */   private final void updateColorSVPos(int nPosY) {
/* 644 */     if (this.iSVHeight * 0.1F > nPosY) {
/* 645 */       this.colorSVPos = Color.BLACK;
/*     */     } else {
/* 647 */       this.colorSVPos = Color.WHITE;
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void setActiveRGBColor(float R, float G, float B) {
/* 652 */     setActiveRGBColor((int)(R * 255.0F), (int)(G * 255.0F), (int)(B * 255.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setActiveRGBColor(int R, int G, int B) {
/* 657 */     if (Keyboard.keyboardMode || activeRGB >= 0) {
/* 658 */       activeRGB = -1;
/* 659 */       Game.keyboard.hideKeyboard();
/*     */     } 
/*     */     
/* 662 */     RGBtoHSV(R, G, B);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void RGBtoHSV(int R, int G, int B) {
/* 670 */     float x = Math.min(Math.min(R, G), B);
/* 671 */     float val = Math.max(Math.max(R, G), B);
/*     */     
/* 673 */     if (x == val) {
/* 674 */       this.hsv[0] = 0.0F;
/* 675 */       this.hsv[1] = 0.0F;
/*     */     } else {
/*     */       
/* 678 */       float f = (R == (int)x) ? (G - B) : ((G == (int)x) ? (B - R) : (R - G));
/* 679 */       float i = (R == (int)x) ? 3.0F : ((G == (int)x) ? 5 : true);
/*     */       
/* 681 */       this.hsv[0] = (i - f / (val - x)) * 60.0F % 360.0F;
/* 682 */       this.hsv[1] = (val - x) / val;
/*     */     } 
/*     */     
/* 685 */     this.hsv[2] = val / 255.0F;
/* 686 */     this.hueVal = this.hsv[0];
/*     */     
/* 688 */     this.iLastSVPosX = (int)(this.hsv[1] * this.iSVHeight);
/* 689 */     this.iLastSVPosY = (int)(-this.hsv[2] * this.iSVHeight + this.iSVHeight);
/*     */     
/* 691 */     this.iLastHUEPosY = (int)(this.iSVHeight - this.hsv[0] / 360.0F * this.iSVHeight);
/*     */     
/* 693 */     updateSV(this.iPosY + this.iLastSVPosX, this.iPosY + this.iLastSVPosY);
/* 694 */     updateHUE(this.iPosY + this.iLastHUEPosY);
/*     */     
/* 696 */     activeColor.r = R / 255.0F;
/* 697 */     activeColor.g = G / 255.0F;
/* 698 */     activeColor.b = B / 255.0F;
/*     */     
/* 700 */     updateRGBWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   private final void HSVtoRGB(float[] hsv, Color rgbOut) {
/* 705 */     float r, g, b, h = hsv[0], s = hsv[1], v = hsv[2];
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 710 */     if (s == 0.0F) {
/*     */       
/* 712 */       r = g = b = v;
/*     */     } else {
/* 714 */       h /= 60.0F;
/* 715 */       int i = (int)h;
/* 716 */       float f = h - i;
/* 717 */       float p = v * (1.0F - s);
/* 718 */       float q = v * (1.0F - s * f);
/* 719 */       float t = v * (1.0F - s * (1.0F - f));
/*     */       
/* 721 */       switch (i) {
/*     */         case 0:
/* 723 */           r = v;
/* 724 */           g = t;
/* 725 */           b = p;
/*     */           break;
/*     */         case 1:
/* 728 */           r = q;
/* 729 */           g = v;
/* 730 */           b = p;
/*     */           break;
/*     */         case 2:
/* 733 */           r = p;
/* 734 */           g = v;
/* 735 */           b = t;
/*     */           break;
/*     */         case 3:
/* 738 */           r = p;
/* 739 */           g = q;
/* 740 */           b = v;
/*     */           break;
/*     */         case 4:
/* 743 */           r = t;
/* 744 */           g = p;
/* 745 */           b = v;
/*     */           break;
/*     */         default:
/* 748 */           r = v;
/* 749 */           g = p;
/* 750 */           b = q;
/*     */           break;
/*     */       } 
/*     */     
/*     */     } 
/* 755 */     rgbOut.r = r;
/* 756 */     rgbOut.g = g;
/* 757 */     rgbOut.b = b;
/* 758 */     rgbOut.a = 1.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateRGBWidth() {
/* 764 */     this.iRTextWidth = Renderer.getTextWidth("" + (int)(activeColor.r * 255.0F));
/* 765 */     this.iGTextWidth = Renderer.getTextWidth("" + (int)(activeColor.g * 255.0F));
/* 766 */     this.iBTextWidth = Renderer.getTextWidth("" + (int)(activeColor.b * 255.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setPosX(int iPosX) {
/* 772 */     if (iPosX > CFG.GAME_WIDTH - ImageManager.getImage(Images.pickerSV).getHeight() / 2) {
/* 773 */       iPosX = CFG.GAME_WIDTH - ImageManager.getImage(Images.pickerSV).getHeight() / 2;
/* 774 */     } else if (iPosX < CFG.PADDING * 2) {
/* 775 */       iPosX = CFG.PADDING * 2;
/*     */     } 
/*     */     
/* 778 */     this.iPosX = iPosX;
/*     */   }
/*     */   
/*     */   public final int getPosX() {
/* 782 */     return this.iPosX;
/*     */   }
/*     */   
/*     */   public final void setPosY(int iPosY) {
/* 786 */     if (iPosY > CFG.GAME_HEIGHT - ImageManager.getImage(Images.pickerSV).getHeight() / 2) {
/* 787 */       iPosY = CFG.GAME_HEIGHT - ImageManager.getImage(Images.pickerSV).getHeight() / 2;
/* 788 */     } else if (iPosY < CFG.PADDING * 2) {
/* 789 */       iPosY = CFG.PADDING * 2;
/*     */     } 
/*     */     
/* 792 */     this.iPosY = iPosY;
/*     */   }
/*     */   
/*     */   public final int getPosY() {
/* 796 */     return this.iPosY;
/*     */   }
/*     */   
/*     */   public final int getWidth() {
/* 800 */     return this.iSVHeight + this.iHUEWidth + CFG.PADDING + this.iRGBTextWidth + CFG.PADDING * 3;
/*     */   }
/*     */   
/*     */   public final int getHeight() {
/* 804 */     return this.iSVHeight + CFG.TEXT_HEIGHT + CFG.PADDING * 3;
/*     */   }
/*     */   
/*     */   public final Color getActiveColor() {
/* 808 */     return activeColor;
/*     */   }
/*     */   
/*     */   public final boolean getVisible() {
/* 812 */     return this.visible;
/*     */   }
/*     */   
/*     */   public final void hideColorPicker() {
/* 816 */     this.visible = false;
/*     */     
/* 818 */     this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */       {
/*     */         public void update() {}
/*     */ 
/*     */         
/*     */         public void setActiveProvince_Action() {}
/*     */       };
/*     */   }
/*     */   
/*     */   public final void setVisible(boolean visible, PickerAction nAction) {
/* 828 */     if (nAction != null) {
/* 829 */       updateColorPicker_Action(nAction);
/*     */     } else {
/*     */       
/* 832 */       this.ColorPicker_AoC_Action = new ColorPicker_AoC_Action()
/*     */         {
/*     */           public void update() {}
/*     */ 
/*     */           
/*     */           public void setActiveProvince_Action() {}
/*     */         };
/*     */     } 
/* 840 */     this.visible = visible;
/*     */     
/* 842 */     if (Keyboard.keyboardMode || activeRGB >= 0) {
/* 843 */       activeRGB = -1;
/* 844 */       Game.keyboard.hideKeyboard();
/*     */     } 
/*     */   }
/*     */   
/*     */   public ColorPicker_AoC_Action getColorPickerAction() {
/* 849 */     return this.ColorPicker_AoC_Action;
/*     */   }
/*     */   
/*     */   public final void setHueWidth(int iHUEWidth) {
/* 853 */     this.iHUEWidth = iHUEWidth;
/*     */   }
/*     */   
/*     */   public final void setSVHeight(int iSVHeight) {
/* 857 */     if (iSVHeight < ImageManager.getImage(Images.pickerSV).getHeight()) {
/* 858 */       iSVHeight = ImageManager.getImage(Images.pickerSV).getHeight();
/*     */     }
/* 860 */     else if (getPosY() + iSVHeight + CFG.TEXT_HEIGHT + CFG.PADDING * 5 > CFG.GAME_HEIGHT) {
/* 861 */       iSVHeight = CFG.GAME_HEIGHT - getPosY() - CFG.TEXT_HEIGHT + CFG.PADDING * 5;
/*     */     } 
/*     */     
/* 864 */     this.iSVHeight = iSVHeight;
/*     */     int i;
/* 866 */     for (i = 1; i < this.lColorsBoxes.size(); i++) {
/* 867 */       ((Box)this.lColorsBoxes.get(i)).setWidth(((Box)this.lColorsBoxes.get(0)).getWidth());
/* 868 */       ((Box)this.lColorsBoxes.get(i)).setVisible(true);
/*     */     } 
/*     */     
/* 871 */     for (i = this.lColorsBoxes.size() - 1; i > 0; i--) {
/* 872 */       if (((Box)this.lColorsBoxes.get(i)).getPosX() > getWidth()) {
/* 873 */         ((Box)this.lColorsBoxes.get(i)).setVisible(false);
/*     */       } else {
/*     */         
/* 876 */         ((Box)this.lColorsBoxes.get(i)).setVisible(true);
/*     */         
/* 878 */         if (((Box)this.lColorsBoxes.get(i)).getPosX() + ((Box)this.lColorsBoxes.get(i)).getWidth() > getWidth()) {
/* 879 */           ((Box)this.lColorsBoxes.get(i)).setWidth(getWidth() - ((Box)this.lColorsBoxes.get(i)).getPosX());
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final int getColorBoxWidth() {
/* 886 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   public final void setResizeHeight(int iResizeHeight) {
/* 890 */     this.iResizeHeight = iResizeHeight;
/*     */   }
/*     */   
/*     */   public static interface ColorPicker_AoC_Action {
/*     */     void update();
/*     */     
/*     */     void setActiveProvince_Action();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\ColorPicker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */