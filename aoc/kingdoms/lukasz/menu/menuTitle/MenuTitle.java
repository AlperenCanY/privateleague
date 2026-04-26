/*     */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ public class MenuTitle
/*     */ {
/*     */   private String sText;
/*  17 */   public float fontScale = 1.0F;
/*  18 */   public int iTextWidth = -1;
/*  19 */   private int iTextHeight = -1;
/*     */   
/*     */   private int iHeight;
/*     */   
/*     */   private boolean moveable = false;
/*     */   
/*     */   private boolean resizable = false;
/*  26 */   public int fontID = 0;
/*     */ 
/*     */   
/*     */   protected static final int ANIMATION_TIME = 325;
/*     */ 
/*     */   
/*     */   public MenuTitle(String sText, int iHeight, boolean moveable, boolean resizable) {
/*  33 */     initTitle(sText, 1.0F, iHeight, moveable, resizable);
/*     */   }
/*     */   
/*     */   public MenuTitle(String sText, int iHeight, int fontID, boolean moveable, boolean resizable) {
/*  37 */     this.fontID = fontID;
/*  38 */     initTitle(sText, 1.0F, iHeight, moveable, resizable);
/*     */   }
/*     */   
/*     */   public MenuTitle(String sText, float fontScale, int iHeight, boolean moveable, boolean resizable) {
/*  42 */     initTitle(sText, fontScale, iHeight, moveable, resizable);
/*     */   }
/*     */   
/*     */   private final void initTitle(String sText, float fontScale, int iHeight, boolean moveable, boolean resizable) {
/*  46 */     this.fontScale = fontScale;
/*  47 */     this.iHeight = iHeight;
/*  48 */     this.moveable = moveable;
/*  49 */     this.resizable = resizable;
/*     */     
/*  51 */     setText(sText);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/*  57 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.boxTitle, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */     
/*  59 */     drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/*     */     
/*  61 */     oSB.setColor(new Color(0.57254905F, 0.49411765F, 0.29411766F, 1.0F));
/*  62 */     Images.gradientFull.draw(oSB, nPosX, nPosY - 1, nWidth, 1);
/*  63 */     oSB.setColor(Color.WHITE);
/*     */     
/*  65 */     drawText(oSB, nPosX, nPosY, nWidth, titleStatus);
/*     */   }
/*     */   
/*     */   public void drawGradient(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/*  69 */     oSB.setColor(new Color(Colors.COLOR_TITLE.r, Colors.COLOR_TITLE.g, Colors.COLOR_TITLE.b, 0.225F));
/*  70 */     Images.gradientXY.draw(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */     
/*  72 */     if (getTime() + 325L >= CFG.currentTimeMillis) {
/*  73 */       float tAlpha = 0.25F - 0.25F * (float)(CFG.currentTimeMillis - getTime()) / 325.0F;
/*     */       
/*  75 */       oSB.setColor(new Color(Colors.COLOR_TITLE.r, Colors.COLOR_TITLE.g, Colors.COLOR_TITLE.b, tAlpha));
/*  76 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY - CFG.PADDING * 2, nWidth, CFG.PADDING * 2, false, true);
/*  77 */       Images.gradientXY.draw(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*     */     } 
/*     */     
/*  80 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  81 */     Images.gradientFull.draw(oSB, nPosX, nPosY - 2, nWidth, 1);
/*  82 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public void drawText(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/*  86 */     Renderer.drawText(oSB, this.fontID, getText(), this.fontScale, nPosX + (int)(nWidth / 2.0F - getTextWidth() / 2.0F), 1 + nPosY + (int)(-getHeight() + getHeight() / 2.0F - getTextHeight() / 2.0F), getColorText(titleStatus));
/*     */   }
/*     */   
/*  89 */   public static Color colorDefault = new Color(0.92941177F, 0.99607843F, 1.0F, 1.0F);
/*  90 */   public static Color colorHovered = new Color(0.78431374F, 0.78431374F, 0.7647059F, 1.0F);
/*  91 */   public static Color colorActive = new Color(0.54901963F, 0.5882353F, 0.60784316F, 1.0F);
/*     */   
/*     */   public Color getColorText(Status titleStatus) {
/*  94 */     switch (titleStatus) {
/*     */       case ACTIVE:
/*  96 */         return colorActive;
/*     */       case HOVERED:
/*  98 */         return colorHovered;
/*     */     } 
/* 100 */     return colorDefault;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getText() {
/* 109 */     return this.sText;
/*     */   }
/*     */   
/*     */   public void setText(String sText) {
/* 113 */     this.sText = sText;
/*     */     
/* 115 */     setTextWidth(-1);
/* 116 */     if (sText != null && getTextWidth() < 0) {
/* 117 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/* 119 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 121 */       setTextWidth((int)(glyphLayout.width * this.fontScale));
/* 122 */       setTextHeight((int)(glyphLayout.height * this.fontScale));
/*     */     } 
/*     */   }
/*     */   
/*     */   public final int getHeight() {
/* 127 */     return this.iHeight;
/*     */   }
/*     */   
/*     */   public final boolean getMoveable() {
/* 131 */     return this.moveable;
/*     */   }
/*     */   
/*     */   public final int getTextWidth() {
/* 135 */     return this.iTextWidth;
/*     */   }
/*     */   
/*     */   public final int getTextHeight() {
/* 139 */     return this.iTextHeight;
/*     */   }
/*     */   
/*     */   public final void setTextWidth(int iTextWidth) {
/* 143 */     this.iTextWidth = iTextWidth;
/*     */   }
/*     */   
/*     */   public final void setTextHeight(int iTextHeight) {
/* 147 */     this.iTextHeight = iTextHeight;
/*     */   }
/*     */   
/*     */   public final boolean getResizable() {
/* 151 */     return this.resizable;
/*     */   }
/*     */   
/*     */   public long getTime() {
/* 155 */     return 0L;
/*     */   }
/*     */   
/*     */   public void action() {}
/*     */   
/*     */   public void onHovered() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */