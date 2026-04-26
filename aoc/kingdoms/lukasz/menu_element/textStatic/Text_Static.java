/*     */ package aoc.kingdoms.lukasz.menu_element.textStatic;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ public class Text_Static
/*     */   extends MenuElement
/*     */ {
/*  14 */   protected String sText = null;
/*  15 */   protected int iTextWidth = -1;
/*  16 */   protected int iTextHeight = -1;
/*     */ 
/*     */   
/*     */   protected int iTextPositionX;
/*     */ 
/*     */   
/*     */   protected TextPosition textPosition;
/*     */ 
/*     */ 
/*     */   
/*     */   protected Text_Static() {}
/*     */ 
/*     */   
/*     */   public Text_Static(String sText, int iPosX, int iPosY) {
/*  30 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  32 */     setPosX(iPosX);
/*  33 */     setPosY(iPosY);
/*     */     
/*  35 */     setHeight(CFG.TEXT_HEIGHT);
/*     */     
/*  37 */     setText(sText);
/*     */     
/*  39 */     this.textPosition = new TextPosition()
/*     */       {
/*     */         public int getTextPosition() {
/*  42 */           return 0;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public Text_Static(String sText, int iPosX, int iPosY, int fontID) {
/*  48 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  50 */     this.fontID = fontID;
/*     */     
/*  52 */     setPosX(iPosX);
/*  53 */     setPosY(iPosY);
/*     */     
/*  55 */     setHeight(CFG.TEXT_HEIGHT);
/*     */     
/*  57 */     setText(sText);
/*     */     
/*  59 */     this.textPosition = new TextPosition()
/*     */       {
/*     */         public int getTextPosition() {
/*  62 */           return 0;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public Text_Static(String sText, int iTextPositionX, int iPosX, int iPosY, int iHeight) {
/*  68 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  70 */     this.iTextPositionX = iTextPositionX;
/*  71 */     setPosX(iPosX);
/*  72 */     setPosY(iPosY);
/*  73 */     setHeight(iHeight);
/*     */     
/*  75 */     setText(sText);
/*     */     
/*  77 */     updateTextPosition();
/*     */   } static interface TextPosition {
/*     */     int getTextPosition(); }
/*     */   public Text_Static(String sText, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  81 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  83 */     this.iTextPositionX = iTextPositionX;
/*  84 */     setPosX(iPosX);
/*  85 */     setPosY(iPosY);
/*  86 */     setWidth(iWidth);
/*  87 */     setHeight(iHeight);
/*     */     
/*  89 */     setText(sText);
/*     */     
/*  91 */     updateTextPosition();
/*     */   }
/*     */   
/*     */   public Text_Static(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight) {
/*  95 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/*  97 */     this.fontID = fontID;
/*     */     
/*  99 */     this.iTextPositionX = iTextPositionX;
/* 100 */     setPosX(iPosX);
/* 101 */     setPosY(iPosY);
/* 102 */     setWidth(iWidth);
/* 103 */     setHeight(iHeight);
/*     */     
/* 105 */     setText(sText);
/*     */     
/* 107 */     updateTextPosition();
/*     */   }
/*     */   
/*     */   public Text_Static(String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int iWidth, int iHeight, int nCurrent) {
/* 111 */     this.typeOfElement = MenuElement_Type.TEXT;
/*     */     
/* 113 */     this.fontID = fontID;
/* 114 */     this.iCurrent = nCurrent;
/*     */     
/* 116 */     this.iTextPositionX = iTextPositionX;
/* 117 */     setPosX(iPosX);
/* 118 */     setPosY(iPosY);
/* 119 */     setWidth(iWidth);
/* 120 */     setHeight(iHeight);
/*     */     
/* 122 */     setText(sText);
/*     */     
/* 124 */     updateTextPosition();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updateTextPosition() {
/* 130 */     if (this.iTextPositionX < 0) {
/* 131 */       this.textPosition = new TextPosition()
/*     */         {
/*     */           public int getTextPosition() {
/* 134 */             return Text_Static.this.getWidth() / 2 - Text_Static.this.iTextWidth / 2;
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 139 */       this.textPosition = new TextPosition()
/*     */         {
/*     */           public int getTextPosition() {
/* 142 */             return Text_Static.this.iTextPositionX;
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 152 */     Renderer.drawTextWithShadow(oSB, this.fontID, this.sText, getPosX() + this.textPosition.getTextPosition() + iTranslateX, getPosY() + (getHeight() - CFG.TEXT_HEIGHT) / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 156 */     return isActive ? new Color(0.56F, 0.56F, 0.56F, 1.0F) : (
/* 157 */       getClickable() ? (getIsHovered() ? new Color(0.68F, 0.68F, 0.68F, 1.0F) : new Color(0.82F, 0.82F, 0.82F, 1.0F)) : new Color(0.78F, 0.78F, 0.78F, 0.7F));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getText() {
/* 164 */     return this.sText;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(String sText) {
/* 169 */     this.sText = sText;
/*     */     
/*     */     try {
/* 172 */       GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */       
/* 174 */       glyphLayout.setText(Renderer.fontMain.get(this.fontID), sText);
/*     */       
/* 176 */       this.iTextWidth = (int)glyphLayout.width;
/* 177 */       this.iTextHeight = (int)glyphLayout.height;
/*     */       
/* 179 */       if (getWidth() < this.iTextWidth) {
/* 180 */         setWidth(this.iTextWidth);
/*     */       }
/*     */       
/* 183 */       if (getHeight() < this.iTextHeight) {
/* 184 */         setHeight(this.iTextHeight);
/*     */       }
/* 186 */     } catch (Exception ex) {
/* 187 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextWidth() {
/* 193 */     return this.iTextWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTextHeight() {
/* 198 */     return this.iTextHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 203 */     return this.iCurrent;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\textStatic\Text_Static.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */