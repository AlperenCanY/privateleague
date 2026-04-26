package aoc.kingdoms.lukasz.menu_element;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.league.LeagueAssets;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Toast implements Hover {
   public static final float TEXT_SCALE = 0.75F;
   private List<MenuElement_HoverElement> lElements;
   private int iElementsSize = 0;
   public static final int TIME_INVIEW_VERY_SHORT = 1000;
   public static final int TIME_INVIEW_SHORT = 1750;
   public static final int TIME_INVIEW_STANDARD = 2500;
   public static final int TIME_INVIEW_LONG = 3500;
   public static final int TIME_INVIEW_VERY_LONG = 6000;
   public static final int TIME_INVIEW_VERY_VERY_LONG = 10000;
   private static final float TIME_START_OPACITY_PERCENTAGE = 0.4F;
   public boolean inView = false;
   private int iTimeInView = 2500;
   private long lTime = 0L;
   private float fAlpha = 1.0F;
   public int iPosX = -1;
   public int iPosY = -1;
   public int iFontID = 0;
   public int iHeight = 0;
   public int iWidth = 0;
   public int iMaxWidth = 0;
   private int iWidthOver = 0;
   private int iScrollPosX = 0;
   private boolean backAnimation = true;

   public Toast(String var1) {
      this.init(this.initText(var1), 2500, 0);
   }

   public Toast(String var1, int var2) {
      this.init(this.initText(var1), 2500, var2);
   }

   public Toast(String var1, Color var2) {
      this.init(this.initText(var1, var2), 2500, this.iFontID);
   }

   public Toast(String var1, int var2, int var3) {
      this.init(this.initText(var1), var3, var2);
   }

   public Toast(String var1, int var2, int var3, Color var4) {
      this.init(this.initText(var1, var4), var3, var2);
   }

   public Toast(String var1, int var2, int var3, Color var4, int var5, int var6) {
      this.iPosX = var5;
      this.iPosY = var6;
      this.init(this.initText(var1, var4), var3, var2);
   }

   public Toast(String var1, int var2, boolean var3) {
      this.init(this.initText(var1), 2500, var2);
      this.inView = var3;
   }

   public Toast(List<MenuElement_HoverElement> var1) {
      this.init(var1, 2500, 0);
   }

   public Toast(List<MenuElement_HoverElement> var1, int var2) {
      this.init(var1, 2500, var2);
   }

   public Toast(List<MenuElement_HoverElement> var1, int var2, int var3) {
      this.init(var1, var3, var2);
   }

   public Toast(List<MenuElement_HoverElement> var1, int var2, int var3, int var4, int var5) {
      this.iPosX = var4;
      this.iPosY = var5;
      this.init(var1, var3, var2);
   }

   private final List<MenuElement_HoverElement> initText(String var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      var3.add(new MenuElement_HoverElement_Type_Text(var1));
      var2.add(new MenuElement_HoverElement(var3));
      var3.clear();
      return var2;
   }

   private final List<MenuElement_HoverElement> initText(String var1, Color var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      var4.add(new MenuElement_HoverElement_Type_Text(var1, var2));
      var3.add(new MenuElement_HoverElement(var4));
      var4.clear();
      return var3;
   }

   private final void init(List<MenuElement_HoverElement> var1, int var2, int var3) {
      this.lElements = var1;
      this.iElementsSize = this.lElements.size();
      this.iWidth = 0;
      this.iFontID = var3;

      int var4;
      for(var4 = 0; var4 < this.iElementsSize; ++var4) {
         if (((MenuElement_HoverElement)this.lElements.get(var4)).getWidth() > CFG.GAME_WIDTH - CFG.PADDING * 2 && ((MenuElement_HoverElement)this.lElements.get(var4)).getWidth() - CFG.GAME_WIDTH - CFG.PADDING * 2 > this.iWidthOver) {
            this.iWidthOver = ((MenuElement_HoverElement)this.lElements.get(var4)).getWidth() - CFG.GAME_WIDTH - CFG.PADDING * 2;
         }
      }

      if (this.iWidthOver > 0) {
         this.iScrollPosX = this.iWidthOver + CFG.PADDING * 10;
         this.lTime = CFG.currentTimeMillis;
      }

      for(var4 = 0; var4 < this.iElementsSize; ++var4) {
         if (((MenuElement_HoverElement)this.lElements.get(var4)).getWidth() > this.iWidth) {
            this.iWidth = ((MenuElement_HoverElement)this.lElements.get(var4)).getWidth();
            this.iMaxWidth = ((MenuElement_HoverElement)this.lElements.get(var4)).getWidth();
         }
      }

      this.iWidth += CFG.PADDING * 6;
      this.iHeight = CFG.TEXT_HEIGHT * this.iElementsSize + CFG.PADDING * (this.iElementsSize - 1) + CFG.PADDING * 4;
      this.inView = true;
      this.fAlpha = 1.0F;
      this.lTime = CFG.currentTimeMillis;
      this.iTimeInView = var2;
      if (LeagueAssets.isLeagueToast(this.iFontID)) {
         try {
            int var5 = LeagueAssets.getCallNotificationImage();
            this.iWidth = Math.max(this.iWidth + CFG.PADDING * 2, ImageManager.getImage(var5).getWidth());
            this.iHeight = Math.max(this.iHeight + CFG.PADDING * 2, ImageManager.getImage(var5).getHeight());
         } catch (Exception var6) {
         }
      }

   }

   public final void draw(SpriteBatch var1, int var2, int var3) {
      this.draw_Hover(var1, var2, var3);
   }

   public final void drawAlwaysOver(SpriteBatch var1, int var2, int var3) {
      this.draw_Hover(var1, var2, var3);
   }

   public final void drawAlwaysOver_Mobile(SpriteBatch var1, int var2, int var3) {
      this.draw_Hover(var1, var2, var3);
   }

   public final void drawAlwaysBelow(SpriteBatch var1, int var2, int var3) {
      this.draw_Hover(var1, var2, var3);
   }

   protected final int getScrollPosX() {
      if (this.iWidthOver > 0) {
         if (this.backAnimation) {
            if (this.lTime + 1500L < CFG.currentTimeMillis && this.iScrollPosX-- < -CFG.PADDING) {
               this.backAnimation = !this.backAnimation;
               this.lTime = CFG.currentTimeMillis;
            }
         } else if (this.lTime + 1000L < CFG.currentTimeMillis && this.iScrollPosX++ > this.iWidthOver + CFG.PADDING * 10) {
            this.backAnimation = !this.backAnimation;
            this.lTime = CFG.currentTimeMillis;
         }

         return this.iScrollPosX;
      } else {
         return 0;
      }
   }

   public void drawProvinceInfo(SpriteBatch var1, int var2, int var3) {
   }

   public final void draw_Hover(SpriteBatch var1, int var2, int var3) {
      int var4 = this.getScrollPosX();
      if (this.iPosX != -1) {
         var2 = this.iPosX;
         var3 = this.iPosY;
         if (this.iPosX + this.iWidth > CFG.GAME_WIDTH) {
            this.iPosX = CFG.GAME_WIDTH - this.iWidth - CFG.PADDING * 2;
         }
      } else {
         var2 = CFG.GAME_WIDTH / 2 - this.iWidth / 2;
         var3 = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight - var3;
      }

      if (this.lTime + (long)this.iTimeInView < CFG.currentTimeMillis) {
         this.inView = false;
      } else if (this.lTime + (long)((int)((float)this.iTimeInView * 0.4F)) < CFG.currentTimeMillis) {
         this.fAlpha = Renderer.getColorStep(255, 0, (int)(CFG.currentTimeMillis - this.lTime - (long)((int)((float)this.iTimeInView * 0.4F))), this.iTimeInView - (int)((float)this.iTimeInView * 0.4F));
         if (this.fAlpha < 0.0F) {
            this.fAlpha = 0.0F;
         }
      }

      var1.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
      if (LeagueAssets.isLeagueToast(this.iFontID)) {
         try {
            ImageManager.getImage(LeagueAssets.getCallNotificationImage()).draw(var1, var2 + var4, var3, this.iWidth, this.iHeight);
         } catch (Exception var7) {
            Renderer.drawBox(var1, Images.buttonGame, var2 + var4, var3, this.iWidth, this.iHeight, this.fAlpha);
         }
      } else {
         Renderer.drawBox(var1, Images.buttonGame, var2 + var4, var3, this.iWidth, this.iHeight, this.fAlpha);
         var1.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.75F * this.fAlpha));
         Images.gradientXY.draw(var1, var2 + var4, var3 + 2, this.iWidth, CFG.PADDING, false, true);
         Images.gradientXY.draw(var1, var2 + var4, var3 + this.iHeight - 2 - CFG.PADDING, this.iWidth, CFG.PADDING);
      }

      var1.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
      int var5 = var3 + CFG.PADDING - CFG.PADDING / 2;
      if (LeagueAssets.isLeagueToast(this.iFontID)) {
         var5 = var3 + this.iHeight / 2 - (CFG.TEXT_HEIGHT * this.iElementsSize + CFG.PADDING * (this.iElementsSize - 1)) / 2;
      }

      for(int var6 = 0; var6 < this.iElementsSize; ++var6) {
         ((MenuElement_HoverElement)this.lElements.get(var6)).draw(var1, var2 + var4 + CFG.PADDING * 3, var5 + CFG.TEXT_HEIGHT * var6 + CFG.PADDING * var6, this.fAlpha, this.iMaxWidth);
      }

      var1.setColor(Color.WHITE);
   }

   public final void draw_HoverWithoutAnimation(SpriteBatch var1, int var2, int var3) {
      int var4 = this.getScrollPosX();
      if (this.lTime + (long)this.iTimeInView < CFG.currentTimeMillis) {
         this.inView = false;
      } else if (this.lTime + (long)((int)((float)this.iTimeInView * 0.4F)) < CFG.currentTimeMillis) {
         this.fAlpha = Renderer.getColorStep(255, 0, (int)(CFG.currentTimeMillis - this.lTime - (long)((int)((float)this.iTimeInView * 0.4F))), this.iTimeInView - (int)((float)this.iTimeInView * 0.4F));
         if (this.fAlpha < 0.0F) {
            this.fAlpha = 0.0F;
         }
      }

      if (var3 + this.iHeight > CFG.GAME_HEIGHT - CFG.PADDING * 2) {
         var3 = CFG.GAME_HEIGHT - CFG.PADDING * 2 - this.iHeight;
      }

      var1.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
      Renderer.drawBox(var1, Images.buttonGame, var2 + var4, var3, this.iWidth, this.iHeight, this.fAlpha);
      var1.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.75F * this.fAlpha));
      Images.gradientXY.draw(var1, var2 + var4, var3 + 2, this.iWidth, CFG.PADDING, false, true);
      Images.gradientXY.draw(var1, var2 + var4, var3 + this.iHeight - 2 - CFG.PADDING, this.iWidth, CFG.PADDING);
      var1.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
      Renderer.setFontScale(0.9F);

      for(int var5 = 0; var5 < this.iElementsSize; ++var5) {
         ((MenuElement_HoverElement)this.lElements.get(var5)).draw(var1, var2 + var4 + CFG.PADDING * 3, var3 + CFG.PADDING + CFG.TEXT_HEIGHT * var5 + CFG.PADDING * var5, this.fAlpha, this.iMaxWidth);
      }

      Renderer.resetFontScale();
      var1.setColor(Color.WHITE);
   }

   public final void setInView(boolean var1) {
      this.inView = var1;
   }

   public final void setInView(String var1) {
      this.setInView(var1, 0);
   }

   public final void setInView(String var1, int var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      var4.add(new MenuElement_HoverElement_Type_Text(var1));
      var3.add(new MenuElement_HoverElement(var4));
      var4.clear();
      this.init(var3, 2500, var2);
      this.setInView(true);
   }
}
