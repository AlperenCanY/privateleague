/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class Text_Scrollable
/*     */   extends MenuElement
/*     */ {
/*  14 */   protected String sText = null;
/*  15 */   protected int iTextWidth = -1;
/*  16 */   protected int iTextHeight = -1;
/*     */   
/*  18 */   private float fTextScale = 1.0F;
/*     */ 
/*     */   
/*     */   private Color textColor;
/*     */ 
/*     */   
/*     */   private boolean center = false;
/*     */ 
/*     */   
/*     */   protected TextPosition textPosition;
/*     */ 
/*     */   
/*     */   private boolean scrollable = false;
/*     */ 
/*     */   
/*  33 */   private int iScrollPosX = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean scrollInRightDirection = true;
/*     */ 
/*     */   
/*     */   private long lTime;
/*     */ 
/*     */   
/*     */   private DrawText drawText;
/*     */ 
/*     */ 
/*     */   
/*     */   public Text_Scrollable(String sText, int iPosX, int iPosY, int iWidth, Color textColor) {
/*  48 */     init(sText, iPosX, iPosY, iWidth, 0, textColor, 1.0F, 0);
/*     */   }
/*     */   
/*     */   public Text_Scrollable(String sText, int iPosX, int iPosY, int iWidth, int iHeight, Color textColor) {
/*  52 */     init(sText, iPosX, iPosY, iWidth, iHeight, textColor, 1.0F, 0);
/*     */   }
/*     */   
/*     */   public Text_Scrollable(String sText, int iPosX, int iPosY, int iWidth, Color textColor, float nTextScale) {
/*  56 */     init(sText, iPosX, iPosY, iWidth, 0, textColor, nTextScale, 0);
/*     */   }
/*     */   
/*     */   public Text_Scrollable(String sText, int iPosX, int iPosY, int iWidth, int iHeight, Color textColor, float nTextScale) {
/*  60 */     init(sText, iPosX, iPosY, iWidth, iHeight, textColor, nTextScale, 0);
/*     */   }
/*     */   
/*     */   public Text_Scrollable(String sText, int iPosX, int iPosY, int iWidth, int iHeight, Color textColor, float nTextScale, int iTextPosition) {
/*  64 */     init(sText, iPosX, iPosY, iWidth, iHeight, textColor, nTextScale, iTextPosition);
/*     */   }
/*     */   
/*     */   private final void init(String sText, int iPosX, int iPosY, int iWidth, int iHeight, Color textColor, float nTextScale, int iTextPosition) {
/*  68 */     this.typeOfElement = MenuElement_Type.TEXT_SCROLLABLE;
/*     */     
/*  70 */     this.iScrollPosX = iTextPosition;
/*  71 */     this.fTextScale = nTextScale;
/*     */     
/*  73 */     this.center = (iTextPosition < 0);
/*     */     
/*  75 */     setPosX(iPosX);
/*  76 */     setPosY(iPosY);
/*     */     
/*  78 */     setWidth(iWidth);
/*     */     
/*  80 */     if (iHeight > 0) {
/*  81 */       setHeight(iHeight);
/*     */     }
/*     */     
/*  84 */     setText(sText);
/*     */     
/*  86 */     this.textColor = textColor;
/*     */     
/*  88 */     updateTextPosition();
/*     */     
/*  90 */     if (this.fTextScale != 1.0F) {
/*  91 */       this.drawText = new DrawText()
/*     */         {
/*     */           public void draw_Element(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  94 */             Renderer.setFontScale(Text_Scrollable.this.fTextScale);
/*  95 */             Renderer.drawTextWithShadow(oSB, Text_Scrollable.this.fontID, Text_Scrollable.this.getText(), Text_Scrollable.this.getPosX() + Text_Scrollable.this.textPosition.getTextPosition(isActive) + iTranslateX, Text_Scrollable.this.getPosY() + Text_Scrollable.this.getHeight() / 2 - Text_Scrollable.this.iTextHeight / 2 + iTranslateY, Text_Scrollable.this.getColor(isActive));
/*  96 */             Renderer.resetFontScale();
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 101 */       this.drawText = new DrawText()
/*     */         {
/*     */           public void draw_Element(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 104 */             Renderer.drawTextWithShadow(oSB, Text_Scrollable.this.fontID, Text_Scrollable.this.getText(), Text_Scrollable.this.getPosX() + Text_Scrollable.this.textPosition.getTextPosition(isActive) + iTranslateX, Text_Scrollable.this.getPosY() + Text_Scrollable.this.getHeight() / 2 - Text_Scrollable.this.iTextHeight / 2 + iTranslateY, Text_Scrollable.this.getColor(isActive));
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */   
/*     */   private static interface DrawText {
/*     */     void draw_Element(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, boolean param1Boolean1, boolean param1Boolean2); }
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 114 */     if (!Renderer.clipView_Start(oSB, getPosX() + iTranslateX, CFG.GAME_HEIGHT - getPosY() - iTranslateY, getWidth(), -getHeight() - CFG.PADDING * 2)) {
/*     */       return;
/*     */     }
/* 117 */     draw_Element(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/* 118 */     draw_EndClip(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void draw_Element(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*     */     try {
/* 129 */       this.drawText.draw_Element(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/* 130 */     } catch (NullPointerException ex) {
/* 131 */       ex.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void draw_EndClip(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 136 */     Renderer.clipView_End(oSB);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getColor(boolean isActive) {
/* 142 */     return isActive ? Colors.BUTTON_TEXT_ACTIVE : (getIsHovered() ? Colors.BUTTON_TEXT_HOVERED : (
/* 143 */       getClickable() ? this.textColor : new Color(0.78F, 0.78F, 0.78F, 0.7F)));
/*     */   }
/*     */ 
/*     */   
/*     */   public final String getText() {
/* 148 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 153 */     this.sText = sText;
/*     */     
/*     */     try {
/* 156 */       Renderer.setFontScale(this.fTextScale);
/* 157 */       Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 159 */       this.iTextWidth = (int)Renderer.glyphLayout.width;
/* 160 */       this.iTextHeight = (int)Renderer.glyphLayout.height;
/*     */       
/* 162 */       Renderer.resetFontScale();
/*     */       
/* 164 */       updateTextPosition();
/*     */       
/* 166 */       if (getHeight() < this.iTextHeight) {
/* 167 */         setHeight(this.iTextHeight);
/*     */       }
/* 169 */     } catch (NullPointerException nullPointerException) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void updateTextPosition() {
/* 175 */     if (getTextWidth() > getWidth() + CFG.PADDING) {
/* 176 */       this.textPosition = new TextPosition()
/*     */         {
/*     */           public int getTextPosition(boolean isActive) {
/* 179 */             if (isActive) {
/* 180 */               return Text_Scrollable.this.iScrollPosX;
/*     */             }
/*     */             
/* 183 */             if (Text_Scrollable.this.lTime + 30L <= CFG.currentTimeMillis) {
/* 184 */               if (Text_Scrollable.this.scrollInRightDirection) {
/* 185 */                 --Text_Scrollable.this.iScrollPosX;
/*     */                 
/* 187 */                 if (Text_Scrollable.this.getWidth() - Text_Scrollable.this.iScrollPosX >= Text_Scrollable.this.getTextWidth() + CFG.PADDING) {
/* 188 */                   Text_Scrollable.this.scrollInRightDirection = !Text_Scrollable.this.scrollInRightDirection;
/*     */                 }
/*     */               } else {
/* 191 */                 ++Text_Scrollable.this.iScrollPosX;
/*     */                 
/* 193 */                 if (Text_Scrollable.this.iScrollPosX == CFG.PADDING) {
/* 194 */                   Text_Scrollable.this.scrollInRightDirection = !Text_Scrollable.this.scrollInRightDirection;
/*     */                 }
/*     */               } 
/*     */               
/* 198 */               Text_Scrollable.this.lTime = CFG.currentTimeMillis;
/*     */             } 
/*     */             
/* 201 */             return Text_Scrollable.this.iScrollPosX;
/*     */           }
/*     */         };
/*     */       
/* 205 */       this.scrollable = true;
/*     */     } else {
/*     */       
/* 208 */       if (this.center) {
/* 209 */         this.textPosition = new TextPosition()
/*     */           {
/*     */             public int getTextPosition(boolean isActive) {
/* 212 */               return Text_Scrollable.this.getWidth() / 2 - Text_Scrollable.this.getTextWidth() / 2;
/*     */             }
/*     */           };
/*     */       } else {
/*     */         
/* 217 */         this.textPosition = new TextPosition()
/*     */           {
/*     */             public int getTextPosition(boolean isActive) {
/* 220 */               return 0;
/*     */             }
/*     */           };
/*     */       } 
/*     */       
/* 225 */       this.scrollable = false;
/*     */     } 
/*     */     
/* 228 */     this.iScrollPosX = 0;
/* 229 */     this.scrollInRightDirection = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScrollPosX(int scrollPosX) {
/* 234 */     this.iScrollPosX = scrollPosX;
/*     */     
/* 236 */     if (this.iScrollPosX > CFG.PADDING) {
/* 237 */       this.iScrollPosX = CFG.PADDING;
/* 238 */       this.scrollInRightDirection = true;
/*     */     }
/* 240 */     else if (getTextWidth() + CFG.PADDING - getWidth() < -this.iScrollPosX) {
/* 241 */       this.iScrollPosX = -(getTextWidth() + CFG.PADDING - getWidth());
/* 242 */       this.scrollInRightDirection = false;
/*     */     } 
/*     */   }
/*     */   static interface TextPosition {
/*     */     int getTextPosition(boolean param1Boolean); }
/*     */   public int getTextWidth() {
/* 248 */     return this.iTextWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 253 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getScrollPosX() {
/* 258 */     return this.iScrollPosX;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getScrollable() {
/* 263 */     return this.scrollable;
/*     */   }
/*     */ 
/*     */   
/*     */   public void scrollByWheel(int nScoll) {
/* 268 */     this.scrollInRightDirection = (nScoll < 0);
/* 269 */     setScrollPosX(getScrollPosX() + nScoll);
/* 270 */     this.lTime = CFG.currentTimeMillis + 375L;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Scrollable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */