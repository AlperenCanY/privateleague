/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.AdvantagesManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Button_Advantage
/*     */   extends Button
/*     */ {
/*     */   public int imgID;
/*     */   public int advantageID;
/*  31 */   protected static long lTimeAnimation = 0L;
/*  32 */   protected static int animationState = 0;
/*     */   protected static final int ANIMATION_T = 1000;
/*     */   
/*     */   public Button_Advantage(int iPosX, int iPosY, int imgID, int advantageID) {
/*  36 */     this.imgID = imgID;
/*  37 */     this.advantageID = advantageID;
/*     */     
/*  39 */     init("", CFG.FONT_REGULAR_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.advantagesOver).getWidth(), getButtonHeight(), true, true, false, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  44 */     if (getIsHovered() || isActive) {
/*  45 */       Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.advantagesOver).getWidth(), ImageManager.getImage(Images.advantagesOver).getHeight());
/*     */     }
/*     */     
/*     */     try {
/*  49 */       ((Image)AdvantagesManager.advantagesImages.get(this.imgID)).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  50 */     } catch (Exception ex) {
/*  51 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  54 */     if (getIsHovered() || isActive) {
/*  55 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/*  56 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), CFG.PADDING * 3);
/*  57 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + iTranslateX, getPosY() + getHeight() - CFG.PADDING * 3 + iTranslateY, getWidth(), CFG.PADDING * 3, false, true);
/*     */ 
/*     */       
/*  60 */       oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F));
/*  61 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, ImageManager.getImage(Images.advantagesOver).getWidth(), ImageManager.getImage(Images.advantagesOver).getHeight() / 2);
/*  62 */       Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + ImageManager.getImage(Images.advantagesOver).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.advantagesOver).getWidth(), ImageManager.getImage(Images.advantagesOver).getHeight() / 2, false, true);
/*     */       
/*  64 */       oSB.setColor(Color.WHITE);
/*  65 */       ImageManager.getImage(Images.advantages).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.advantages).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.advantages).getHeight() / 2 + iTranslateY);
/*     */     } 
/*     */     
/*  68 */     if (getClickable() && getIsHovered() && animationState >= 0) {
/*  69 */       if (animationState == 0) {
/*  70 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  72 */         oSB.setColor(ButtonGame.getColorLine());
/*  73 */         Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + 1 + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING, false, true);
/*  74 */         Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - 2 - CFG.PADDING + iTranslateY, (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING);
/*     */         
/*  76 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  77 */           animationState++;
/*  78 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } else {
/*     */         
/*  82 */         float drawPerc = Math.min(1.0F * (float)(CFG.currentTimeMillis - lTimeAnimation) / 1000.0F, 1.0F);
/*     */         
/*  84 */         oSB.setColor(ButtonGame.getColorLine());
/*  85 */         Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING, false, true);
/*  86 */         Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING + (int)((getWidth() - CFG.PADDING * 2) * drawPerc) + iTranslateX, getPosY() + getHeight() - 2 - CFG.PADDING + iTranslateY, getWidth() - CFG.PADDING * 2 - (int)((getWidth() - CFG.PADDING * 2) * drawPerc), CFG.PADDING);
/*     */         
/*  88 */         if (lTimeAnimation < CFG.currentTimeMillis - 1000L) {
/*  89 */           animationState = 0;
/*  90 */           lTimeAnimation = CFG.currentTimeMillis;
/*     */         } 
/*     */       } 
/*     */       
/*  94 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  97 */     ImageManager.getImage(Images.advantagesOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */   
/*     */   public static int getButtonHeight() {
/* 104 */     return ImageManager.getImage(Images.advantagesOver).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 109 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 110 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 112 */     nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("UnlockAdvantage"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 113 */     nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.advantages, CFG.PADDING, 0));
/* 114 */     nElements.add(new MenuElement_HoverElement(nData));
/* 115 */     nData.clear();
/*     */     
/* 117 */     if (((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).RequiredTechID >= 0) {
/* 118 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 119 */       nData.add(new MenuElement_HoverElement_Type_Text(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((AdvantagesManager.Advantage)AdvantagesManager.advantages.get(this.advantageID)).RequiredTechID)).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 120 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 121 */       nElements.add(new MenuElement_HoverElement(nData));
/* 122 */       nData.clear();
/*     */     } 
/*     */     
/* 125 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 126 */     nData.add(new MenuElement_HoverElement_Type_Text("1", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 127 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.advantages, CFG.PADDING, 0));
/* 128 */     nElements.add(new MenuElement_HoverElement(nData));
/* 129 */     nData.clear();
/*     */     
/* 131 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 136 */     super.setIsHovered(isHovered);
/*     */     
/* 138 */     lTimeAnimation = CFG.currentTimeMillis;
/* 139 */     animationState = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 144 */     return this.advantageID;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_Advantage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */