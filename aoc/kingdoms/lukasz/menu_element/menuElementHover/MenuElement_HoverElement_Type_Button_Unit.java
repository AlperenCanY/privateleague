/*     */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MenuElement_HoverElement_Type_Button_Unit
/*     */   implements MenuElement_HoverElement_Type
/*     */ {
/*     */   private String sText;
/*     */   private int iTextWidth;
/*     */   private int iTextHeight;
/*     */   private String sDefense;
/*     */   private int iDefenseWidth;
/*     */   private int iDefenseHeight;
/*     */   private String sAttack;
/*     */   private int iAttackWidth;
/*     */   private int iAttackHeight;
/*     */   private Color oColor;
/*  28 */   private int fontID = 0;
/*     */   
/*     */   public int imageID;
/*     */   
/*     */   public int iconWidth;
/*     */   public int iconHeight;
/*     */   public int iconAttackWidth;
/*     */   public int iconAttackHeight;
/*     */   public int iconDefenseWidth;
/*     */   public int iconDefenseHeight;
/*     */   public int maxIconWidth;
/*     */   
/*     */   public MenuElement_HoverElement_Type_Button_Unit(String sText, int imageID, int fontID, String sAttack, String sDefense) {
/*  41 */     init(sText, imageID, fontID, Colors.BUTTON_TEXT_BRIGHT);
/*     */     
/*  43 */     this.sAttack = sAttack;
/*  44 */     this.sDefense = sDefense;
/*     */     
/*  46 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), sAttack);
/*  47 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*  48 */     this.iAttackHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  50 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), sDefense);
/*  51 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*  52 */     this.iDefenseHeight = (int)Renderer.glyphLayout.height;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void init(String sText, int imageID, int nFontID, Color oColor) {
/*  58 */     this.sText = sText;
/*  59 */     this.imageID = imageID;
/*  60 */     this.oColor = oColor;
/*  61 */     this.fontID = nFontID;
/*     */     
/*  63 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*  64 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*  65 */     this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */     
/*  67 */     this.maxIconWidth = ImageManager.getImage(Images.gold).getWidth();
/*     */     
/*  69 */     float iconScale = getImageScale(imageID) * 1.1F;
/*  70 */     this.iconWidth = (int)(ImageManager.getImage(imageID).getWidth() * iconScale);
/*  71 */     this.iconHeight = (int)(ImageManager.getImage(imageID).getHeight() * iconScale);
/*     */     
/*  73 */     this.iconAttackWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale);
/*  74 */     this.iconAttackHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale);
/*     */     
/*  76 */     this.iconDefenseWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale);
/*  77 */     this.iconDefenseHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*  84 */     nPosY += getPaddingY();
/*     */     
/*  86 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F * nAlpha));
/*  87 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, iMaxWidth, getHeight2(), 1.0F * nAlpha);
/*  88 */     oSB.setColor(Color.WHITE);
/*     */     
/*  90 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG_BLUE.r, Colors.COLOR_GRADIENT_BG_BLUE.g, Colors.COLOR_GRADIENT_BG_BLUE.b, 0.35F * nAlpha));
/*  91 */     Renderer.drawBox(oSB, Images.statsRectBG, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2(), 1.0F * nAlpha);
/*  92 */     oSB.setColor(Color.WHITE);
/*     */     
/*  94 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.35F * nAlpha));
/*  95 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*     */     
/*  97 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.3F * nAlpha));
/*  98 */     Images.gradientXY.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, getHeight2());
/*     */     
/* 100 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 101 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 102 */     Images.gradientFull.draw(oSB, nPosX, nPosY, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/* 104 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.9F * nAlpha));
/* 105 */     Images.gradientFull.draw(oSB, nPosX, nPosY + getHeight2() - 2, CFG.PADDING * 2 + this.maxIconWidth, 1);
/* 106 */     Images.gradientFull.draw(oSB, nPosX, nPosY + 1, CFG.PADDING * 2 + this.maxIconWidth, 1);
/*     */     
/* 108 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*     */     
/* 110 */     ImageManager.getImage(this.imageID).draw(oSB, nPosX + (this.maxIconWidth + CFG.PADDING * 2) / 2 - this.iconWidth / 2, nPosY + (getHeight2() - this.iconHeight) / 2, this.iconWidth, this.iconHeight);
/*     */     
/* 112 */     Renderer.drawText(oSB, this.fontID, this.sText, nPosX + this.maxIconWidth + CFG.PADDING * 4, nPosY + (getHeight2() - this.iTextHeight) / 2, new Color(this.oColor.r, this.oColor.g, this.oColor.b, nAlpha));
/*     */     
/* 114 */     ImageManager.getImage(Images.attack).draw(oSB, nPosX + this.maxIconWidth + this.iTextWidth + CFG.PADDING * 5, nPosY + (getHeight2() - this.iconAttackHeight) / 2, this.iconAttackWidth, this.iconAttackHeight);
/*     */     
/* 116 */     Renderer.drawText(oSB, this.fontID, this.sAttack, nPosX + this.maxIconWidth + this.iTextWidth + CFG.PADDING * 6 + this.iconAttackWidth, nPosY + (getHeight2() - this.iAttackHeight) / 2, new Color(Colors.BUTTON_TEXT.r, Colors.BUTTON_TEXT.g, Colors.BUTTON_TEXT.b, nAlpha));
/*     */     
/* 118 */     ImageManager.getImage(Images.defense).draw(oSB, nPosX + this.maxIconWidth + this.iTextWidth + CFG.PADDING * 7 + this.iAttackWidth + this.iconAttackWidth, nPosY + (getHeight2() - this.iconDefenseHeight) / 2, this.iconDefenseWidth, this.iconDefenseHeight);
/*     */     
/* 120 */     Renderer.drawText(oSB, this.fontID, this.sAttack, nPosX + this.maxIconWidth + this.iTextWidth + CFG.PADDING * 8 + this.iconDefenseWidth + this.iAttackWidth + this.iconAttackWidth, nPosY + (getHeight2() - this.iDefenseHeight) / 2, new Color(Colors.BUTTON_TEXT.r, Colors.BUTTON_TEXT.g, Colors.BUTTON_TEXT.b, nAlpha));
/*     */ 
/*     */     
/* 123 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 130 */     return this.iTextWidth + this.maxIconWidth + CFG.PADDING * 6 + CFG.PADDING * 4 + this.iconDefenseWidth + this.iDefenseWidth + this.iAttackWidth + this.iconAttackWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 135 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   public int getPaddingY() {
/* 139 */     return CFG.PADDING;
/*     */   }
/*     */   
/*     */   public int getHeight2() {
/* 143 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 147 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Button_Unit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */