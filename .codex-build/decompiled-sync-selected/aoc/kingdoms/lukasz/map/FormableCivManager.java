package aoc.kingdoms.lukasz.map;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.FileManager;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.GameValues;
import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvincesBG;
import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_FormCiv;
import aoc.kingdoms.lukasz.map.civilization.Civilization;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.codedisaster.steamworks.SteamUGC;
import java.util.ArrayList;
import java.util.List;

public class FormableCivManager {
   public static FormableCiv activeFormableCiv = new FormableCiv();

   public FormableCivManager() {
   }

   public static final void loadActiveFormableCivilization(String var0) {
      try {
         FileHandle var1 = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/data/" + var0);
         String var2 = var1.readString();
         Json var3 = new Json();
         var3.setElementType(ConfigJson.class, "Data", FormableCiv.class);
         activeFormableCiv = (FormableCiv)var3.fromJson(FormableCiv.class, var2);
      } catch (Exception var4) {
         CFG.LOG(var4);
      }

   }

   public static final FormableCiv getFormableCivilization(String var0) {
      try {
         FileHandle var1 = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/data/" + var0 + ".txt");
         String var2 = var1.readString();
         Json var3 = new Json();
         var3.setElementType(ConfigJson.class, "Data", FormableCiv.class);
         return (FormableCiv)var3.fromJson(FormableCiv.class, var2);
      } catch (Exception var4) {
         CFG.LOG(var4);
         return null;
      }
   }

   public static final void buildFormableCivilizations() {
      for(int var0 = 0; var0 < Game.getCivsSize(); ++var0) {
         Game.getCiv(var0).clearTagsCanForm();
      }

      if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/AoH.txt").exists()) {
         FileHandle var20 = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/AoH.txt");
         String var1 = var20.readString();
         String[] var2 = var1.split(";");
         int var3 = 0;

         int var7;
         for(int var4 = var2.length; var3 < var4; ++var3) {
            try {
               loadActiveFormableCivilization(var2[var3]);
               String var5 = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag);
               int var6 = 0;

               for(var7 = activeFormableCiv.ClaimantsTag.size(); var6 < var7; ++var6) {
                  String var8 = (String)activeFormableCiv.ClaimantsTag.get(var6);

                  for(int var9 = 1; var9 < Game.getCivsSize(); ++var9) {
                     if (Game.getCiv(var9).getCivTag().equals(var8) || Game.getCiv(var9).realTag.equals(var8) && !Game.getCiv(var9).realTag.equals(var5)) {
                        Game.getCiv(var9).addTagsCanForm(activeFormableCiv.FormableCivTag);
                     }
                  }
               }
            } catch (Exception var19) {
               CFG.exceptionStack(var19);
            }
         }

         String var10;
         Json var11;
         String var12;
         int var13;
         int var14;
         String var15;
         int var16;
         FileHandle[] var21;
         FileHandle[] var22;
         int var23;
         FileHandle var24;
         for(var3 = 0; var3 < SteamManager.modsFoldersSize; ++var3) {
            if (FileManager.IS_MAC) {
               var21 = Gdx.files.external((String)SteamManager.modsFolders.get(var3) + "map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
            } else {
               var21 = Gdx.files.internal((String)SteamManager.modsFolders.get(var3) + "map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
            }

            var22 = var21;
            var7 = var21.length;

            for(var23 = 0; var23 < var7; ++var23) {
               var24 = var22[var23];

               try {
                  var10 = var24.readString();
                  var11 = new Json();
                  var11.setElementType(ConfigJson.class, "Data", FormableCiv.class);
                  activeFormableCiv = (FormableCiv)var11.fromJson(FormableCiv.class, var10);
                  var12 = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag);
                  var13 = 0;

                  for(var14 = activeFormableCiv.ClaimantsTag.size(); var13 < var14; ++var13) {
                     var15 = (String)activeFormableCiv.ClaimantsTag.get(var13);

                     for(var16 = 1; var16 < Game.getCivsSize(); ++var16) {
                        if (Game.getCiv(var16).getCivTag().equals(var15) || Game.ideologiesManager.getRealTag(Game.getCiv(var16).getCivTag()).equals(var15) && !Game.ideologiesManager.getRealTag(Game.getCiv(var16).getCivTag()).equals(var12)) {
                           Game.getCiv(var16).addTagsCanForm(activeFormableCiv.FormableCivTag);
                        }
                     }
                  }
               } catch (Exception var18) {
                  CFG.exceptionStack(var18);
               }
            }
         }

         for(var3 = 0; var3 < SteamManager.itemsInstalledSize; ++var3) {
            var21 = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(var3)).getFolder() + "/map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
            var22 = var21;
            var7 = var21.length;

            for(var23 = 0; var23 < var7; ++var23) {
               var24 = var22[var23];

               try {
                  var10 = var24.readString();
                  var11 = new Json();
                  var11.setElementType(ConfigJson.class, "Data", FormableCiv.class);
                  activeFormableCiv = (FormableCiv)var11.fromJson(FormableCiv.class, var10);
                  var12 = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag);
                  var13 = 0;

                  for(var14 = activeFormableCiv.ClaimantsTag.size(); var13 < var14; ++var13) {
                     var15 = (String)activeFormableCiv.ClaimantsTag.get(var13);

                     for(var16 = 1; var16 < Game.getCivsSize(); ++var16) {
                        if (Game.getCiv(var16).getCivTag().equals(var15) || Game.getCiv(var16).realTag.equals(var15) && !Game.getCiv(var16).realTag.equals(var12)) {
                           Game.getCiv(var16).addTagsCanForm(activeFormableCiv.FormableCivTag);
                        }
                     }
                  }
               } catch (Exception var17) {
                  CFG.exceptionStack(var17);
               }
            }
         }
      }

   }

   public static final void updateFormableCivilizations(int var0) {
      try {
         Game.getCiv(var0).clearTagsCanForm();
         if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/AoH.txt").exists()) {
            FileHandle var1 = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/AoH.txt");
            String var2 = var1.readString();
            String[] var3 = var2.split(";");
            int var4 = 0;

            for(int var5 = var3.length; var4 < var5; ++var4) {
               try {
                  loadActiveFormableCivilization(var3[var4]);
                  String var6 = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag);
                  int var7 = 0;

                  for(int var8 = activeFormableCiv.ClaimantsTag.size(); var7 < var8; ++var7) {
                     if (Game.getCiv(var0).getCivTag().equals(activeFormableCiv.ClaimantsTag.get(var7)) || Game.getCiv(var0).realTag.equals(activeFormableCiv.ClaimantsTag.get(var7)) && !Game.getCiv(var0).realTag.equals(var6)) {
                        Game.getCiv(var0).addTagsCanForm(activeFormableCiv.FormableCivTag);
                     }
                  }
               } catch (Exception var9) {
                  CFG.exceptionStack(var9);
               }
            }
         }
      } catch (Exception var10) {
         CFG.exceptionStack(var10);
      }

   }

   public static boolean formCiv(int var0, String var1) {
      return formCiv(var0, var1, false);
   }

   public static boolean formCiv(int var0, String var1, boolean var2) {
      if (var1 != null && var1.length() != 0) {
         if (!var2) {
            if (!canFormACiv(var0, var1)) {
               return false;
            }

            if (!SteamMultiManager.isHost()) {
               M_FormCiv.requestCommand(var0, var1);
               return true;
            }

            M_FormCiv.serializeCommand(var0, var1);
         }

         if (var1.equals(Game.getCiv(var0).getCivTag())) {
            return true;
         } else {
            try {
               if (var0 == Game.player.iCivID) {
                  SteamAchievementsManager.unlockFormable(var1);
               }
            } catch (Exception var4) {
            }

            Civilization var10000 = Game.getCiv(var0);
            var10000.fGold -= (float)GameValues.government.FORM_CIV_COST_GOLD;
            Game.LoadCivilizationData var3 = Game.loadCivilization(var1);
            Game.getCiv(var0).updateCivilizationTAG(var1, var3.iR, var3.iG, var3.iB);
            Game.getCiv(var0).clearTagsCanForm();
            Game.addSimpleTask_First(new Game.SimpleTask("loadRuler" + var0, var0) {
               public void update() {
                  RulersManager.loadRuler(this.id, Game.getCiv(this.id).getCivTag(), false);
               }
            });
            Game.addSimpleTask_First(new Game.SimpleTask("updateFormableCivilizations" + var0, var0) {
               public void update() {
                  FormableCivManager.updateFormableCivilizations(this.id);
                  if (this.id == Game.player.iCivID) {
                     Game.player.loadFormableCivs();
                     InGame_Court_Government.reloadFlags = true;
                  }

                  FBOProvincesBG.redrawnProvinces();
               }
            });
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean canFormACiv(int var0, String var1) {
      if (!doesNotExists_FormableCiv(var1)) {
         return false;
      } else if (Game.getCiv(var0).diplomacy.isAtWar()) {
         return false;
      } else if (Game.getCiv(var0).getPuppetOfCivID() != var0) {
         return false;
      } else if (Game.getCiv(var0).fGold < (float)GameValues.government.FORM_CIV_COST_GOLD) {
         return false;
      } else {
         FormableCiv var2 = getFormableCivilization(var1);
         if (var2 == null) {
            return false;
         } else {
            return var2.controlsAllProvinces(var0);
         }
      }
   }

   protected static final boolean doesNotExists_FormableCiv(String var0) {
      for(int var1 = 1; var1 < Game.getCivsSize(); ++var1) {
         if (var0.equals(Game.getCiv(var1).getCivTag())) {
            return false;
         }
      }

      return true;
   }

   public static MenuElement_Hover getHover(int var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();

      try {
         var2.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Form") + ": "));
         var2.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear("" + Game.lang.getCiv((String)Game.getCiv(Game.player.iCivID).sTagsCanForm.get(var0)), CFG.FONT_BOLD, Colors.HOVER_GOLD));
         var1.add(new MenuElement_HoverElement(var2));
         var2.clear();
         var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
         var2.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((float)GameValues.government.FORM_CIV_COST_GOLD, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
         var2.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
         var2.add(new MenuElement_HoverElement_Type_Image(Game.getCiv(Game.player.iCivID).fGold >= (float)GameValues.government.FORM_CIV_COST_GOLD ? Images.v : Images.x, CFG.PADDING, 0));
         var1.add(new MenuElement_HoverElement(var2));
         var2.clear();
         var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtPeace"), CFG.FONT_REGULAR_SMALL));
         var2.add(new MenuElement_HoverElement_Type_Image(Game.getCiv(Game.player.iCivID).diplomacy.isAtWar() ? Images.x : Images.v, CFG.PADDING, 0));
         var1.add(new MenuElement_HoverElement(var2));
         var2.clear();
         var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IsNotAVassal"), CFG.FONT_REGULAR_SMALL));
         var2.add(new MenuElement_HoverElement_Type_Image(Game.getCiv(Game.player.iCivID).getPuppetOfCivID() == Game.player.iCivID ? Images.v : Images.x, CFG.PADDING, 0));
         var1.add(new MenuElement_HoverElement(var2));
         var2.clear();
         var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDoesNotExist", Game.lang.getCiv((String)Game.getCiv(Game.player.iCivID).sTagsCanForm.get(var0))), CFG.FONT_REGULAR_SMALL));
         var2.add(new MenuElement_HoverElement_Type_Image(doesNotExists_FormableCiv((String)Game.getCiv(Game.player.iCivID).sTagsCanForm.get(var0)) ? Images.v : Images.x, CFG.PADDING, 0));
         var1.add(new MenuElement_HoverElement(var2));
         var2.clear();
         var2.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("OwnsAllProvinces"), CFG.FONT_REGULAR_SMALL));
         var2.add(new MenuElement_HoverElement_Type_Image(((FormableCiv)Game.player.formableCivs.get(var0)).controlsAllProvinces(Game.player.iCivID) ? Images.v : Images.x, CFG.PADDING, 0));
         var1.add(new MenuElement_HoverElement(var2));
         var2.clear();
      } catch (Exception var4) {
         CFG.exceptionStack(var4);
      }

      return new MenuElement_Hover(var1);
   }

   public static class ConfigJson {
      public String Age_of_History;
      public ArrayList Data;

      public ConfigJson() {
      }
   }

   public static class FormableCiv {
      public String FormableCivTag = null;
      public List<String> ClaimantsTag = new ArrayList();
      public List<Integer> Provinces = new ArrayList();
      public int CapitalProvinceID = -1;

      public FormableCiv() {
      }

      public final void addProvince(int var1) {
         if (var1 >= 0) {
            for(int var2 = 0; var2 < this.Provinces.size(); ++var2) {
               if ((Integer)this.Provinces.get(var2) == var1) {
                  return;
               }
            }

            this.Provinces.add(var1);
         }
      }

      public final void removeProvince(int var1) {
         if (var1 >= 0) {
            for(int var2 = 0; var2 < this.Provinces.size(); ++var2) {
               if ((Integer)this.Provinces.get(var2) == var1) {
                  this.Provinces.remove(var2);
                  return;
               }
            }

         }
      }

      public final void addClaimant(String var1) {
         if (this.FormableCivTag == null || !this.FormableCivTag.equals(var1)) {
            for(int var2 = 0; var2 < this.ClaimantsTag.size(); ++var2) {
               if (((String)this.ClaimantsTag.get(var2)).equals(var1)) {
                  return;
               }
            }

            this.ClaimantsTag.add(var1);
         }
      }

      public final void removeClaimant(String var1) {
         for(int var2 = 0; var2 < this.ClaimantsTag.size(); ++var2) {
            if (((String)this.ClaimantsTag.get(var2)).equals(var1)) {
               this.ClaimantsTag.remove(var2);
               return;
            }
         }

      }

      public int getControlledProvinces(int var1) {
         int var2 = 0;

         for(int var3 = this.getProvincesSize() - 1; var3 >= 0; --var3) {
            if (Game.getProvince((Integer)this.Provinces.get(var3)).getCivID() == var1) {
               ++var2;
            }
         }

         return var2;
      }

      public boolean controlsAllProvinces(int var1) {
         for(int var2 = this.getProvincesSize() - 1; var2 >= 0; --var2) {
            if (Game.getProvince((Integer)this.Provinces.get(var2)).getWasteland() < 0 && Game.getProvince((Integer)this.Provinces.get(var2)).getCivID() != var1 && Game.getCiv(Game.getProvince((Integer)this.Provinces.get(var2)).getCivID()).getPuppetOfCivID() != var1 && Game.getProvince((Integer)this.Provinces.get(var2)).getCivID() != 0) {
               return false;
            }
         }

         return true;
      }

      public int getClaimantsSize() {
         return this.ClaimantsTag.size();
      }

      public int getProvincesSize() {
         return this.Provinces.size();
      }

      public int getProvincesSize_WithoutNeutral() {
         int var1 = 0;

         for(int var2 = this.Provinces.size() - 1; var2 >= 0; --var2) {
            if (Game.getProvince((Integer)this.Provinces.get(var2)).getCivID() > 0) {
               ++var1;
            }
         }

         return var1;
      }
   }
}
