package aoc.kingdoms.lukasz.menu_element.button;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class Button_LoadGameMode extends Button_LoadGameX {

  private final Color accentColor;
  private final String hoverTitle;
  private final int hoverImage;

  public Button_LoadGameMode(String sText, int iPosX, int iPosY, int nWidth, int nHeight, int id, Color accentColor, String hoverTitle, int hoverImage) {
    super(sText, iPosX, iPosY, nWidth, nHeight, id);
    this.accentColor = accentColor;
    this.hoverTitle = hoverTitle;
    this.hoverImage = hoverImage;
  }

  protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
    super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
    float alpha = (getIsHovered() || isActive) ? 0.28F : 0.14F;
    oSB.setColor(new Color(this.accentColor.r, this.accentColor.g, this.accentColor.b, alpha));
    Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
    oSB.setColor(Color.WHITE);
  }

  protected Color getColor(boolean isActive) {
    if (getIsHovered() || isActive) {
      return this.accentColor;
    }
    return Colors.getColorButtonHover2(false, false);
  }

  public void buildElementHover() {
    List<MenuElement_HoverElement> nElements = new ArrayList<>();
    List<MenuElement_HoverElement_Type> nData = new ArrayList<>();

    nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(this.hoverTitle, CFG.FONT_BOLD, this.accentColor));
    nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(this.hoverImage, CFG.PADDING, 0));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    this.menuElementHover = new MenuElement_Hover(nElements, true);
  }
}
