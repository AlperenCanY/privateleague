package aoc.kingdoms.lukasz.menusInGame.Civ;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.league.oil.LeagueOilAssets;
import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
import aoc.kingdoms.lukasz.league.puppet.LeaguePuppetBuildManager;
import aoc.kingdoms.lukasz.league.puppet.LeaguePuppetControlsMenu;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu.Menu;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
import aoc.kingdoms.lukasz.menu_element.Empty;
import aoc.kingdoms.lukasz.menu_element.MenuElement;
import aoc.kingdoms.lukasz.menu_element.Status;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
import aoc.kingdoms.lukasz.textures.ImageManager;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.List;

public class InGame_Civ_PuppetControls extends Menu {
  protected static final int ANIMATION_TIME = 60;
  public static long lTime = 0L;
  
  public InGame_Civ_PuppetControls() {
    List<MenuElement> menuElements = new ArrayList<>();
    int menuWidth = ImageManager.getImage(Images.insideTop630).getWidth();
    int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
    int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
    int buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING;
    int buttonY = CFG.PADDING;
    int buttonH = CFG.BUTTON_HEIGHT3;
    
    if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
      InGame_Civ.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
    } else if (InGame_Civ.iActiveCivID <= 0) {
      InGame_Civ.iActiveCivID = Game.player.iCivID;
    } 
    
    Civilization puppetCiv = Game.getCiv(InGame_Civ.iActiveCivID);
    boolean validPuppet = isPlayersPuppet();
    int oilImage = LeagueOilAssets.getOilBarImage();
    
    menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Puppet Kontrolleri", puppetCiv.getCivName(), Images.diplomacy, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(Images.diplomacy).getWidth() + CFG.PADDING * 2)
        {
          public void actionElement() {
            Game.menuManager.rebuildInGame_Civ();
          }
          
          public void buildElementHover() {
            List<MenuElement_HoverElement> nElements = new ArrayList<>();
            List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
            nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
            nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
            nElements.add(new MenuElement_HoverElement(nData));
            nData.clear();
            nData.add(new MenuElement_HoverElement_Type_Text("Bu panel puppet ulke ayarlari icindir.", CFG.FONT_REGULAR_SMALL));
            nElements.add(new MenuElement_HoverElement(nData, false));
            nData.clear();
            this.menuElementHover = new MenuElement_Hover(nElements, true);
          }
          
          public Color getColorBonus() {
            return Colors.HOVER_GOLD;
          }
        });
    buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
    
    if (validPuppet) {
      final boolean transferEnabled = Game.getCiv(Game.player.iCivID).diplomacy.getVassal_TransferOil(InGame_Civ.iActiveCivID);
      final int monthlyOil = LeagueOilManager.getMonthlyOilTotal(InGame_Civ.iActiveCivID);
      final int currentOil = LeagueOilManager.getOil(InGame_Civ.iActiveCivID);
      final LeaguePuppetBuildManager.BuildOption oilRigOption = LeaguePuppetBuildManager.getOilRigOptionForActivePuppet();
      final LeaguePuppetBuildManager.BuildOption refineryOption = LeaguePuppetBuildManager.getOilRefineryOptionForActivePuppet();
      menuElements.add(new ButtonStatsRectIMG_Active_Click(transferEnabled ? "Acik" : "Kapali", oilImage, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(oilImage).getWidth(), 0)
          {
            public void actionElement() {
              boolean nextValue = !Game.getCiv(Game.player.iCivID).diplomacy.getVassal_TransferOil(InGame_Civ.iActiveCivID);
              Game.getCiv(Game.player.iCivID).diplomacy.setVassal_TransferOil(InGame_Civ.iActiveCivID, nextValue, Game.player.iCivID);
              Game.menuManager.addToastPositive("Petrol Transferi: ", nextValue ? "Acik" : "Kapali", LeagueOilAssets.getOilBarImage());
              LeaguePuppetControlsMenu.open();
              InGame_Civ_PuppetControls.lTime = 0L;
            }
            
            public String getTextToDraw() {
              return "Petrolu Ulkeme Aktar: " + (Game.getCiv(Game.player.iCivID).diplomacy.getVassal_TransferOil(InGame_Civ.iActiveCivID) ? "Acik" : "Kapali");
            }
            
            public void buildElementHover() {
              List<MenuElement_HoverElement> nElements = new ArrayList<>();
              List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
              nData.add(new MenuElement_HoverElement_Type_TextTitle_BG("Puppet Petrol Transferi", Colors.HOVER_GOLD));
              nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(LeagueOilAssets.getOilBarImage(), CFG.PADDING, 0));
              nElements.add(new MenuElement_HoverElement(nData));
              nData.clear();
              nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Aylik Uretim: ", "" + monthlyOil, LeagueOilAssets.getOilBarImage(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
              nElements.add(new MenuElement_HoverElement(nData));
              nData.clear();
              nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Puppet Stogu: ", "" + currentOil, LeagueOilAssets.getOilBarImage(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
              nElements.add(new MenuElement_HoverElement(nData));
              nData.clear();
              nData.add(new MenuElement_HoverElement_Type_Text("Aciksa bu puppetin aylik petrol uretimi dogrudan sana yazilir.", CFG.FONT_REGULAR_SMALL));
              nElements.add(new MenuElement_HoverElement(nData, false));
              nData.clear();
              this.menuElementHover = new MenuElement_Hover(nElements);
            }
          });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
      
      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Aylik Petrol", "" + monthlyOil, oilImage, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(oilImage).getWidth() + CFG.PADDING * 2)
          {
            public void actionElement() {
              Game.menuManager.rebuildInGame_Civ_Economy();
            }
            
            public Color getColorBonus() {
              return Colors.HOVER_GOLD;
            }
          });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Petrol Sondaji Kur", getBuildOptionValue(oilRigOption), oilImage, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(oilImage).getWidth() + CFG.PADDING * 2)
          {
            public void actionElement() {
              if (LeaguePuppetBuildManager.buildOilRigForActivePuppet()) {
                LeaguePuppetControlsMenu.open();
                InGame_Civ_PuppetControls.lTime = 0L;
              }
            }

            public void buildElementHover() {
              buildBuildHover(this, "Petrol Sondaji", oilRigOption, LeagueOilManager.OIL_RIG_MONTHLY_LITRES);
            }

            public Color getColorBonus() {
              return oilRigOption.isValid() ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
            }
          });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;

      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Rafineri Kur", getBuildOptionValue(refineryOption), oilImage, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(oilImage).getWidth() + CFG.PADDING * 2)
          {
            public void actionElement() {
              if (LeaguePuppetBuildManager.buildOilRefineryForActivePuppet()) {
                LeaguePuppetControlsMenu.open();
                InGame_Civ_PuppetControls.lTime = 0L;
              }
            }

            public void buildElementHover() {
              buildBuildHover(this, "Petrol Rafinerisi", refineryOption, LeagueOilManager.OIL_REFINERY_MONTHLY_LITRES);
            }

            public Color getColorBonus() {
              return refineryOption.isValid() ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
            }
          });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
    } else {
      menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Durum", "Bu ulke senin puppetin degil", Images.v, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(Images.v).getWidth() + CFG.PADDING * 2)
          {
            public void actionElement() {
              Game.menuManager.rebuildInGame_Civ();
            }
            
            public Color getColorBonus() {
              return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
            }
          });
      buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
    } 
    
    menuElements.add(new ButtonStatsRectIMG_Bonuses_Style("Geri Don", Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.diplomacy, buttonX, buttonY, menuWidth - buttonX * 2, buttonH, ImageManager.getImage(Images.diplomacy).getWidth() + CFG.PADDING * 2)
        {
          public void actionElement() {
            Game.menuManager.rebuildInGame_Civ();
          }
        });
    buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
    
    menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, CFG.BUTTON_HEIGHT * 8)));
    initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), "Puppet Kontrolleri", false, false, Images.title500)
        {
          public int getFlagCivID() {
            return InGame_Civ.iActiveCivID;
          }
        }, menuX, menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3), menuElements, true, false);
  }
  
  private static boolean isPlayersPuppet() {
    try {
      return (InGame_Civ.iActiveCivID > 0 && InGame_Civ.iActiveCivID != Game.player.iCivID && Game.getCiv(InGame_Civ.iActiveCivID).getPuppetOfCivID() == Game.player.iCivID);
    } catch (Exception ex) {
      CFG.exceptionStack(ex);
      return false;
    } 
  }

  private static String getBuildOptionValue(LeaguePuppetBuildManager.BuildOption option) {
    if (option == null) {
      return "Hazir Degil";
    }
    if (!option.isValid()) {
      return option.error;
    }
    return option.getProvinceName() + " | " + option.cost + " Altin";
  }

  private static void buildBuildHover(ButtonStatsRectIMG_Bonuses_Style button, String title, LeaguePuppetBuildManager.BuildOption option, int monthlyOilGain) {
    List<MenuElement_HoverElement> nElements = new ArrayList<>();
    List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
    nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(title, Colors.HOVER_GOLD));
    nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(LeagueOilAssets.getOilBarImage(), CFG.PADDING, 0));
    nElements.add(new MenuElement_HoverElement(nData));
    nData.clear();

    if (option != null && option.isValid()) {
      nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Hedef Il: ", option.getProvinceName(), LeagueOilAssets.getOilBarImage(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
      nElements.add(new MenuElement_HoverElement(nData));
      nData.clear();
      nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Maliyet: ", "" + option.cost, Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
      nElements.add(new MenuElement_HoverElement(nData));
      nData.clear();
      nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Sure: ", "" + option.time, Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
      nElements.add(new MenuElement_HoverElement(nData));
      nData.clear();
      nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("Aylik Petrol: ", "+" + monthlyOilGain, LeagueOilAssets.getOilBarImage(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
      nElements.add(new MenuElement_HoverElement(nData));
      nData.clear();
      nData.add(new MenuElement_HoverElement_Type_Text("Aktif il uygunsa oraya, degilse puppetin ilk uygun petrol iline kurulur.", CFG.FONT_REGULAR_SMALL));
      nElements.add(new MenuElement_HoverElement(nData, false));
    } else {
      nData.add(new MenuElement_HoverElement_Type_Text((option != null) ? option.error : "Hazir Degil", Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
      nElements.add(new MenuElement_HoverElement(nData, false));
    }

    button.menuElementHover = new MenuElement_Hover(nElements);
  }
  
  public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
    if (lTime + 60L >= CFG.currentTimeMillis) {
      iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
    }

    oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.82F));
    Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
    oSB.setColor(Color.WHITE);
    
    super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
  }
}
