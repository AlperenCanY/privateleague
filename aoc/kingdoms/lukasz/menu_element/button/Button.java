/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class Button
/*     */   extends MenuElement
/*     */ {
/*  17 */   protected static final Color COLOR_BUTTON_MENU_HOVER_BG = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Checkbox oCheckbox;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  28 */   protected String sText = null;
/*  29 */   protected int iTextWidth = -1;
/*     */ 
/*     */   
/*     */   protected int iTextHeight;
/*     */ 
/*     */   
/*     */   protected int iTextPositionX;
/*     */ 
/*     */   
/*     */   protected TextPosition textPosition;
/*     */ 
/*     */   
/*     */   protected boolean checkbox = false;
/*     */ 
/*     */   
/*     */   private boolean checkboxState = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public Button() {}
/*     */ 
/*     */   
/*     */   public Button(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
/*  52 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, CFG.BUTTON_HEIGHT, isClickable, true, false, false);
/*     */   }
/*     */   
/*     */   public Button(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, int nHeight, boolean isClickable) {
/*  56 */     init(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, nHeight, isClickable, true, false, false);
/*     */   }
/*     */   
/*     */   public final void init(String sText, int fontID, int nTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, boolean isClickable, boolean isVisible, boolean checkbox, boolean checkboxState) {
/*  60 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  62 */     this.fontID = fontID;
/*     */     
/*  64 */     setPosX(iPosX);
/*  65 */     setPosY(iPosY);
/*  66 */     setWidth(iWidth);
/*  67 */     setHeight(iHeight);
/*     */     
/*  69 */     setText(sText);
/*  70 */     this.iTextPositionX = nTextPositionX;
/*     */     
/*  72 */     if (nTextPositionX < 0) {
/*  73 */       this.textPosition = new TextPosition()
/*     */         {
/*     */           public int getTextPosition() {
/*  76 */             return Button.this.getWidth() / 2 - Button.this.getTextWidth() / 2;
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/*  81 */       this.textPosition = new TextPosition()
/*     */         {
/*     */           public int getTextPosition() {
/*  84 */             return Button.this.iTextPositionX;
/*     */           }
/*     */         };
/*     */     } 
/*     */     
/*  89 */     this.checkbox = checkbox;
/*  90 */     this.checkboxState = checkboxState;
/*     */     
/*  92 */     this.oCheckbox = buildCheckbox();
/*     */     
/*  94 */     setClickable(isClickable);
/*  95 */     setVisible(isVisible);
/*     */   }
/*     */   
/*     */   public static interface TextPosition {
/*     */     int getTextPosition(); }
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 102 */     if (getClickable()) {
/* 103 */       drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */     } else {
/* 105 */       oSB.setColor(1.0F, 1.0F, 1.0F, 0.45F);
/* 106 */       drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/* 107 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/* 110 */     this.oCheckbox.drawCheckBox(oSB, iTranslateX, iTranslateY, scrollableY);
/* 111 */     drawText(oSB, iTranslateX, iTranslateY, isActive);
/*     */   }
/*     */   
/*     */   public Checkbox buildCheckbox() {
/* 115 */     if (this.checkbox) {
/* 116 */       return new Checkbox()
/*     */         {
/*     */           public void drawCheckBox(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean scrollableY) {
/* 119 */             if (Button.this.getCheckboxState()) {
/* 120 */               oSB.setColor(new Color(0.55F, 0.8F, 0.0F, 0.25F));
/*     */             } else {
/* 122 */               oSB.setColor(new Color(0.8F, 0.137F, 0.0F, 0.25F));
/*     */             } 
/*     */             
/* 125 */             ImageManager.getImage(Images.gradientHorizontal).draw(oSB, Button.this.getPosX() + iTranslateX, Button.this.getPosY() + 1 + iTranslateY, Button.this.getWidth() / 4, Button.this.getHeight() - 2, false, false);
/*     */             
/* 127 */             oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.1F));
/* 128 */             ImageManager.getImage(Images.gradientVertical).draw(oSB, Button.this.getPosX() + iTranslateX, Button.this.getPosY() + 1 + iTranslateY, Button.this.getWidth(), Button.this.getHeight() / 4, false, false);
/* 129 */             ImageManager.getImage(Images.gradientVertical).draw(oSB, Button.this.getPosX() + iTranslateX, Button.this.getPosY() + Button.this.getHeight() - 1 + iTranslateY - Button.this.getHeight() / 4, Button.this.getWidth(), Button.this.getHeight() / 4, false, true);
/*     */             
/* 131 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */         };
/*     */     }
/*     */     
/* 136 */     return new Checkbox()
/*     */       {
/*     */         public void drawCheckBox(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean scrollableY) {}
/*     */       };
/*     */   }
/*     */   
/*     */   static interface Checkbox {
/*     */     void drawCheckBox(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, boolean param1Boolean);
/*     */   }
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 147 */     if (isActive) {
/* 148 */       ImageManager.getImage(Images.buttonMenuH).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth());
/*     */     }
/* 150 */     else if (getIsHovered() && getClickable()) {
/* 151 */       oSB.setColor(COLOR_BUTTON_MENU_HOVER_BG);
/* 152 */       ImageManager.getImage(Images.buttonMenuH).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth());
/* 153 */       oSB.setColor(Color.WHITE);
/*     */     } else {
/*     */       
/* 156 */       ImageManager.getImage(Images.buttonMenu).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() - ImageManager.getImage(Images.buttonMenu).getWidth());
/* 157 */       ImageManager.getImage(Images.buttonMenu).draw2(oSB, getPosX() + getWidth() - ImageManager.getImage(Images.buttonMenu).getWidth() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.buttonMenu).getWidth(), ImageManager.getImage(Images.buttonMenu).getHeight(), true, false);
/*     */       
/* 159 */       oSB.setColor(new Color(Colors.COLOR_BOX_FRAME2.r, Colors.COLOR_BOX_FRAME2.g, Colors.COLOR_BOX_FRAME2.b, Colors.COLOR_BOX_FRAME2.a));
/* 160 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + 1 + iTranslateY, getWidth(), 1);
/* 161 */       Images.gradientFull.draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - 2 + iTranslateY, getWidth() - 2, 1);
/*     */       
/* 163 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 168 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 172 */     if (isActive) {
/* 173 */       return Colors.BUTTON_TEXT_ACTIVE;
/*     */     }
/* 175 */     if (getIsHovered()) {
/* 176 */       return Colors.BUTTON_TEXT_HOVERED;
/*     */     }
/*     */     
/* 179 */     return getClickable() ? Colors.BUTTON_TEXT : Colors.BUTTON_TEXT_DISABLED;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getText() {
/* 186 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 191 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 196 */     this.sText = sText;
/*     */     
/*     */     try {
/* 199 */       if (sText != null) {
/* 200 */         GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */         
/* 202 */         glyphLayout.setText(Renderer.fontMain.get(this.fontID), getText());
/*     */         
/* 204 */         this.iTextWidth = (int)glyphLayout.width;
/* 205 */         this.iTextHeight = (int)glyphLayout.height;
/*     */       } else {
/* 207 */         this.iTextWidth = this.iTextHeight = 0;
/*     */       } 
/* 209 */     } catch (IndexOutOfBoundsException ex) {
/*     */       
/* 211 */       CFG.exceptionStack(ex);
/*     */     }
/* 213 */     catch (NullPointerException ex) {
/*     */       
/* 215 */       CFG.exceptionStack(ex);
/*     */     }
/* 217 */     catch (IllegalArgumentException ex) {
/*     */       
/* 219 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void setCheckbox(boolean checkbox) {
/* 225 */     this.checkbox = checkbox;
/*     */   }
/*     */   
/*     */   public boolean getCheckboxState() {
/* 229 */     return this.checkboxState;
/*     */   }
/*     */   
/*     */   public void setCheckboxState(boolean checkboxState) {
/* 233 */     this.checkboxState = checkboxState;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextWidth() {
/* 238 */     return this.iTextWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextPos() {
/* 243 */     return this.iTextPositionX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 248 */     return this.iTextHeight;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */