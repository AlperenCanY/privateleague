/*      */ package aoc.kingdoms.lukasz.map.province;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelationsRemove;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelationsRemove;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.menu.ColorPicker;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Buildings.InGame_BuildingsGroup;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsMarket;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_CivBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonder;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceBonuses;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ class null
/*      */   implements ProvinceTouchExtraAction.ExtraAction
/*      */ {
/*      */   public void extraAction(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/*  744 */     if (Game.iActiveProvince >= 0) {
/*  745 */       if (Game.menuManager.getColorPicker().getVisible() && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/*  746 */         ColorPicker.ACTIVE_CIV_ID = Game.getProvince(Game.iActiveProvince).getCivID();
/*  747 */         Game.menuManager.getColorPicker().setActiveRGBColor(Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getR(), Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getG(), Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getB());
/*      */       } 
/*      */       
/*  750 */       if (Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/*  751 */         Game.menuManager.hideInGameMenus();
/*      */       }
/*  753 */       else if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/*  754 */         if (Game.iActiveProvince != Game.iOldActiveProvinceID) {
/*  755 */           if (Game.iActiveProvince >= 0 && Game.getProvince(Game.iActiveProvince).getCivID() > 0 && Game.getProvince(Game.iActiveProvince).getCivID() != InGame_GoodsMarket.iActiveCivID) {
/*  756 */             InGame_GoodsMarket.iActiveCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*  757 */             Game.menuManager.rebuildInGame_GoodsMarket();
/*  758 */             InGame_GoodsMarket.lTime = 0L;
/*      */           } 
/*      */         } else {
/*      */           
/*  762 */           Game.menuManager.hideCourtCiv();
/*      */           
/*  764 */           Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  765 */           Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */           
/*  767 */           if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/*  768 */             Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */           }
/*  770 */           if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  771 */             Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */           }
/*  773 */           if (Game.menuManager.getVisibleDeclareWar()) {
/*  774 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*      */           }
/*  776 */           if (Game.menuManager.getVisible_SpecialAlliance()) {
/*  777 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*      */           }
/*  779 */           if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/*  780 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*      */           }
/*      */           
/*  783 */           if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/*  784 */             Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */           }
/*      */           
/*  787 */           if (Game.menuManager.getVisibleInGame_Nukes()) {
/*  788 */             Game.menuManager.setVisibleInGame_Nukes(false);
/*      */           }
/*      */           
/*  791 */           if (Game.menuManager.getVisibleInGame_GoodsMarket()) {
/*  792 */             Game.menuManager.setVisibleInGame_GoodsMarket(false);
/*      */           }
/*      */         }
/*      */       
/*  796 */       } else if (Game.menuManager.getVisibleInGame_Civ() && !InGame_Civ.enabledByScaleOut) {
/*  797 */         if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY) {
/*  798 */           if (Game.iActiveProvince != Game.iOldActiveProvinceID) {
/*  799 */             if (Game.getProvince(Game.iActiveProvince).getCivID() > 0 && InGame_Civ.iActiveCivID != 
/*  800 */               Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  801 */               Game.menuManager.rebuildInGame_Civ();
/*  802 */               InGame_Civ.lTime = 0L;
/*      */               
/*  804 */               Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */             }
/*      */           
/*      */           } else {
/*      */             
/*  809 */             ProvinceTouchExtraAction.actionSetActiveProvinceID();
/*      */           }
/*      */         
/*  812 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS) {
/*  813 */           if (Game.getProvince(Game.iActiveProvince).getCivID() != Game.player.iCivID) {
/*  814 */             int i = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */             
/*  816 */             if (DiplomacyManager.isAtWar(Game.player.iCivID, i)) {
/*  817 */               Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */             }
/*  819 */             else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(i) || (Game.getCiv(i)).diplomacy.isRival(Game.player.iCivID)) {
/*  820 */               Game.menuManager.addToastNegative("", Game.lang.get("WeAreRivals"), Images.rivals);
/*      */             }
/*  822 */             else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(i)) {
/*  823 */               (Game.getCiv(Game.player.iCivID)).diplomacy.removeImproveRelations(i);
/*  824 */               Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*  825 */               ProvinceDraw.addDiplomacyLines(Game.getCiv(i).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */               
/*  827 */               M_ImproveRelationsRemove.serializeCommand(Game.player.iCivID, i);
/*      */             }
/*  829 */             else if ((Game.getCiv(i)).diplomacy.getRelation(Game.player.iCivID) >= GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX) {
/*  830 */               Game.menuManager.addToastNegative(Game.lang.get("MaximumOpinion") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX, 1), Images.relations);
/*      */             } else {
/*  832 */               (Game.getCiv(Game.player.iCivID)).diplomacy.addImproveRelations(Game.player.iCivID, i);
/*  833 */               Game.menuManager.addToastPositive(Game.lang.get("ImprovingRelations") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*      */               
/*  835 */               ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */             } 
/*      */ 
/*      */             
/*  839 */             Game.menuManager.rebuildInGame_Right();
/*      */             
/*  841 */             Game.soundsManager.playSound(SoundsManager.DIPLOMACY_CLICK);
/*      */           } else {
/*      */             
/*  844 */             Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             
/*  846 */             InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/*  847 */             Game.menuManager.rebuildInGame_Civ(true);
/*  848 */             InGame_Civ.lTime = 0L;
/*      */           }
/*      */         
/*  851 */         } else if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/*  852 */           if (Game.getProvince(Game.iActiveProvince).getCivID() != Game.player.iCivID) {
/*  853 */             int i = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */             
/*  855 */             if (DiplomacyManager.isAtWar(Game.player.iCivID, i)) {
/*  856 */               Game.menuManager.addToastNegative("", Game.lang.get("WeAreAtWar"), Images.war);
/*      */             }
/*  858 */             else if ((Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(i)) {
/*  859 */               (Game.getCiv(Game.player.iCivID)).diplomacy.removeDamageRelations(i);
/*  860 */               Game.menuManager.addToastNegative(Game.lang.get("Removed") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*  861 */               ProvinceDraw.addDiplomacyLines(Game.getCiv(i).getCapitalProvinceID(), Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Colors.HOVER_POSITIVE);
/*      */               
/*  863 */               M_DamageRelationsRemove.serializeCommand(Game.player.iCivID, i);
/*      */             }
/*  865 */             else if ((Game.getCiv(i)).diplomacy.getRelation(Game.player.iCivID) <= GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/*  866 */               Game.menuManager.addToastInsufficient(Game.lang.get("MaximumOpinion") + ": ", CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX, 1), Images.relations);
/*      */             } else {
/*      */               
/*  869 */               (Game.getCiv(Game.player.iCivID)).diplomacy.addDamageRelations(Game.player.iCivID, i);
/*      */               
/*  871 */               ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(i).getCapitalProvinceID(), Colors.HOVER_NEGATIVE);
/*  872 */               Game.menuManager.addToastNegative(Game.lang.get("DamagingRelations") + ": ", Game.getCiv(i).getCivName(), Images.relationsDown);
/*      */             } 
/*      */ 
/*      */             
/*  876 */             Game.menuManager.rebuildInGame_Right();
/*      */             
/*  878 */             Game.soundsManager.playSound(SoundsManager.DIPLOMACY_CLICK);
/*      */           } else {
/*      */             
/*  881 */             Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);
/*      */             
/*  883 */             InGame_Civ.iRebuildToCivID = InGame_Civ.iActiveCivID;
/*  884 */             Game.menuManager.rebuildInGame_Civ(true);
/*  885 */             InGame_Civ.lTime = 0L;
/*      */           }
/*      */         
/*      */         } 
/*  889 */       } else if (Game.menuManager.getVisibleInGame_Court() && InGame_Court.iActiveCivID != Game.player.iCivID && Game.getProvince(Game.iActiveProvince).getCivID() > 0 && InGame_Court.iActiveCivID != Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  890 */         Game.menuManager.setVisibleInGame_Court(false);
/*      */         
/*  892 */         Game.menuManager.rebuildInGame_Civ();
/*      */         
/*  894 */         Game.soundsManager.playSound(Game.soundsManager.getDiplomacy());
/*      */       }
/*  896 */       else if (!Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/*  897 */         Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*  898 */         Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */         
/*  900 */         Game.menuManager.hideCourtCiv();
/*      */         
/*  902 */         if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/*  903 */           Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */         }
/*      */         
/*  906 */         if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  907 */           Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */         }
/*  909 */         if (Game.menuManager.getVisibleDeclareWar()) {
/*  910 */           Game.menuManager.setVisibleInGame_PopUp(false);
/*      */         }
/*  912 */         if (Game.menuManager.getVisible_SpecialAlliance()) {
/*  913 */           Game.menuManager.setVisibleInGame_PopUp(false);
/*      */         }
/*  915 */         if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/*  916 */           Game.menuManager.setVisibleInGame_PopUp(false);
/*      */         }
/*      */         
/*  919 */         if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/*  920 */           Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */         }
/*      */         
/*  923 */         if (Game.menuManager.getVisibleInGame_Nukes()) {
/*  924 */           Game.menuManager.setVisibleInGame_Nukes(false);
/*      */         
/*      */         }
/*      */       }
/*  928 */       else if (InGame_ProvinceInfo.iProvinceID != Game.iActiveProvince) {
/*  929 */         Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*      */         
/*  931 */         if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) {
/*  932 */           InGame_ProvinceBonuses.iProvinceID = InGame_ProvinceInfo.iProvinceID;
/*  933 */           Game.menuManager.rebuildInGame_ProvinceBonuses();
/*  934 */           Game.menuManager.setVisibleInGame_ProvinceBonuses(true, true);
/*  935 */           InGame_ProvinceBonuses.lTime = 0L;
/*      */         } 
/*      */         
/*  938 */         if (Game.menuManager.getVisibleInGame_Buildings()) {
/*  939 */           if (CFG.isDesktop() && Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID) {
/*  940 */             InGame_BuildingsGroup.iProvinceID = Game.iActiveProvince;
/*  941 */             Game.menuManager.rebuildInGame_Buildings(true);
/*      */           } else {
/*      */             
/*  944 */             Game.menuManager.setVisibleInGame_Buildings(false, false);
/*      */           } 
/*      */         }
/*      */         
/*  948 */         Game.menuManager.hideCourtCiv();
/*      */       } 
/*      */ 
/*      */       
/*  952 */       if (Game.menuManager.getVisibleInGame_Generals()) {
/*  953 */         Game.menuManager.setVisibleInGame_Generals(false);
/*      */       }
/*      */       
/*  956 */       if (Game.menuManager.getVisibleInGame_GeneralRecruit()) {
/*  957 */         Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*      */       }
/*      */       
/*  960 */       if (Game.menuManager.getVisibleInGame_CivBonuses() && 
/*  961 */         Game.getProvince(Game.iActiveProvince).getCivID() != 0 && InGame_CivBonuses.iCivID != Game.getProvince(Game.iActiveProvince).getCivID()) {
/*  962 */         InGame_CivBonuses.iCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*      */         
/*  964 */         Game.menuManager.rebuildInGame_CivBonuses();
/*  965 */         Game.menuManager.setVisibleInGame_CivBonuses(true);
/*      */         
/*  967 */         InGame_CivBonuses.lTime = 0L;
/*      */       } 
/*      */ 
/*      */       
/*  971 */       if (Game.menuManager.getVisibleInGame_Wonder() && Game.iActiveProvince != InGame_Wonder.iProvinceID) {
/*  972 */         if ((Game.getProvince(Game.iActiveProvince)).wonderID >= 0) {
/*  973 */           InGame_Wonder.iProvinceID = Game.iActiveProvince;
/*  974 */           Game.menuManager.rebuildInGame_Wonder();
/*  975 */           InGame_Wonder.lTime = 0L;
/*      */         } else {
/*      */           
/*  978 */           Game.menuManager.setVisibleInGame_Wonder(false);
/*      */         } 
/*      */       }
/*      */       
/*  982 */       if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/*  983 */         Game.menuManager.setVisibleInGame_ProvinceArmy(false);
/*      */       }
/*  985 */       if (Game.menuManager.getVisibleInGame_ReorganizeUnits()) {
/*  986 */         Game.menuManager.setVisibleInGame_ReorganizeUnits(false);
/*      */       }
/*  988 */       if (Game.menuManager.getVisibleInGame_DisbandArmy()) {
/*  989 */         Game.menuManager.setVisibleInGame_DisbandUnits(false);
/*      */       }
/*  991 */       if (Game.menuManager.getVisibleInGame_Battle()) {
/*  992 */         Game.menuManager.setVisibleInGame_Battle(false);
/*      */       }
/*  994 */       if (Game.menuManager.getVisibleInGame_Siege()) {
/*  995 */         Game.menuManager.setVisibleInGame_Siege(false);
/*      */       }
/*  997 */       if (Game.menuManager.getVisibleInGame_War()) {
/*  998 */         Game.menuManager.setVisibleInGame_War(false);
/*      */       }
/* 1000 */       if (Game.menuManager.getVisibleInGame_RecruitArmy()) {
/* 1001 */         Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*      */       }
/* 1003 */       if (Game.menuManager.getVisibleInGame_Armies()) {
/* 1004 */         Game.menuManager.setVisibleInGame_Armies(false);
/*      */       }
/* 1006 */       if (Game.menuManager.getVisibleInGame_TechnologyChoose()) {
/* 1007 */         Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*      */       }
/* 1009 */       if (Game.menuManager.getVisibleDeclareWar()) {
/* 1010 */         Game.menuManager.setVisibleInGame_PopUp(false);
/*      */       }
/* 1012 */       if (Game.menuManager.getVisible_SpecialAlliance()) {
/* 1013 */         Game.menuManager.setVisibleInGame_PopUp(false);
/*      */       }
/* 1015 */       if (Game.menuManager.getVisibleFormCiv() || Game.menuManager.getVisibleSellProvince() || Game.menuManager.getVisibleRevolutions()) {
/* 1016 */         Game.menuManager.setVisibleInGame_PopUp(false);
/*      */       }
/* 1018 */       if (Game.menuManager.getVisibleInGame_Nukes()) {
/* 1019 */         Game.menuManager.setVisibleInGame_Nukes(false);
/*      */       }
/* 1021 */       if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 1022 */         Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*      */       }
/* 1024 */       if (Game.menuManager.getVisibleInGame_CurrentSituation()) {
/* 1025 */         Game.menuManager.setVisibleInGame_CurrentSituation(false);
/*      */       }
/*      */       
/* 1028 */       Game.clearActiveArmy();
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceTouchExtraAction$23.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */