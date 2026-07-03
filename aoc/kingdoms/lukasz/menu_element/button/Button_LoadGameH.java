/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ 
/*    */ public class Button_LoadGameH
/*    */   extends Button
/*    */ {
/*    */   public int id;
/*    */   
/*    */   public Button_LoadGameH(String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 21 */     init(paramString, CFG.FONT_REGULAR, -1, paramInt1, paramInt2, paramInt3, paramInt4, true, true, false, false);
/* 22 */     this.id = paramInt5;
/*    */   }
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch paramSpriteBatch, int paramInt1, int paramInt2, boolean paramBoolean) {
/* 26 */     if (getIsHovered() || paramBoolean) {
/* 27 */       Renderer.drawBoxCorner(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight());
/*    */     }
/*    */     
/* 30 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || paramBoolean) ? 0.5F : 0.25F));
/* 31 */     Renderer.drawBox(paramSpriteBatch, Images.statsRectBG, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight(), 1.0F);
/*    */     
/* 33 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.3F));
/* 34 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight());
/*    */     
/* 36 */     paramSpriteBatch.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 37 */     Images.gradientXY.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), CFG.PADDING * 2, false, true);
/* 38 */     Images.gradientXY.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - CFG.PADDING * 2 + paramInt2, getWidth(), CFG.PADDING * 2);
/*    */     
/* 40 */     paramSpriteBatch.setColor(new Color(0.0F, 0.0F, 0.0F, 0.25F));
/* 41 */     Renderer.drawBox(paramSpriteBatch, Images.statsRectBGBorder, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), getHeight(), 1.0F);
/*    */     
/* 43 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, 0.25F));
/* 44 */     Renderer.drawBox(paramSpriteBatch, Images.statsRectBGBorder, getPosX() - 1 + paramInt1, getPosY() - 1 + paramInt2, getWidth() + 2, getHeight() + 2, 1.0F);
/*    */     
/* 46 */     paramSpriteBatch.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 47 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - 1 + paramInt2, getWidth(), 1);
/* 48 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), 1);
/*    */     
/* 50 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.85F));
/* 51 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - 2 + paramInt2, getWidth(), 1);
/* 52 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + 1 + paramInt2, getWidth(), 1);
/*    */     
/* 54 */     paramSpriteBatch.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F));
/* 55 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - 1 + paramInt2, getWidth(), 1);
/* 56 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + paramInt2, getWidth(), 1);
/*    */     
/* 58 */     paramSpriteBatch.setColor(new Color(Colors.COLOR_NOTIFICATION_OVER.r, Colors.COLOR_NOTIFICATION_OVER.g, Colors.COLOR_NOTIFICATION_OVER.b, 0.9F));
/* 59 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + getHeight() - 2 + paramInt2, getWidth(), 1);
/* 60 */     Images.gradientFull.draw(paramSpriteBatch, getPosX() + paramInt1, getPosY() + 1 + paramInt2, getWidth(), 1);
/*    */   }
/*    */   
/*    */   public void buildElementHover() {
/* 64 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 65 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*    */     
/* 67 */     arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG("Host", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 68 */     arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 69 */     arrayList1.clear();
/*    */     
/* 71 */     this.menuElementHover = new MenuElement_Hover(arrayList, true);
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean paramBoolean) {
/* 75 */     return Colors.getColorButtonHover2(paramBoolean, getIsHovered());
/*    */   }
/*    */   
/*    */   public int getCurrent() {
/* 79 */     return this.id;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_LoadGameH.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */