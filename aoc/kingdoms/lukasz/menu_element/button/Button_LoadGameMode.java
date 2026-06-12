/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Button_LoadGameMode
/*    */   extends Button_LoadGameX
/*    */ {
/*    */   private final Color accentColor;
/*    */   private final String hoverTitle;
/*    */   private final int hoverImage;
/*    */   
/*    */   public Button_LoadGameMode(String paramString1, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, Color paramColor, String paramString2, int paramInt6) {
/* 25 */     super(paramString1, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5);
/* 26 */     this.accentColor = paramColor;
/* 27 */     this.hoverTitle = paramString2;
/* 28 */     this.hoverImage = paramInt6;
/*    */   }
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean) {
/* 32 */     super.drawButtonBG(paramSpriteBatch, paramInt1, paramInt2, paramBoolean);
/* 33 */     float f = (getIsHovered() || paramBoolean) ? 0.28F : 0.14F;
/* 34 */     paramSpriteBatch.setColor(new Color(this.accentColor.r, this.accentColor.g, this.accentColor.b, f));
/* 35 */     Renderer.drawBox(paramSpriteBatch, Images.statsRectBG, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight(), 1.0F);
/* 36 */     paramSpriteBatch.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean paramBoolean) {
/* 40 */     if (getIsHovered() || paramBoolean) {
/* 41 */       return this.accentColor;
/*    */     }
/* 43 */     return Colors.getColorButtonHover2(false, false);
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 47 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 48 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*    */     
/* 50 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG(this.hoverTitle, CFG.FONT_BOLD, this.accentColor));
/* 51 */     arrayList1.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.hoverImage, CFG.PADDING, 0));
/* 52 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 53 */     arrayList1.clear();
/*    */     
/* 55 */     this.menuElementHover = new MenuElement_Hover(arrayList, true);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_LoadGameMode.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */