/*     */ package aoc.kingdoms.lukasz.map.province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements ProvinceTouchExtraAction.ExtraAction
/*     */ {
/*     */   public void extraAction(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 143 */     if (Game.iActiveProvince >= 0 && (
/* 144 */       Game.getProvince(Game.iActiveProvince).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).getPuppetOfCivID() == Game.player.iCivID)) {
/* 145 */       if (paramInt4 == 0) {
/* 146 */         if (AA_KeyManager.CTRL_HOLD) {
/* 147 */           if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/* 148 */             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/* 149 */             Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*     */           }
/* 151 */           else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/* 152 */             Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/* 153 */             Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*     */           } else {
/*     */             
/* 156 */             for (byte b = 0; b < 5; b++) {
/* 157 */               Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*     */             }
/* 159 */             Game.soundsManager.playRecruitArmy();
/*     */           }
/*     */         
/* 162 */         } else if (AA_KeyManager.SHIFT_HOLD) {
/* 163 */           if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/* 164 */             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/* 165 */             Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*     */           }
/* 167 */           else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/* 168 */             Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/* 169 */             Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*     */           } else {
/*     */             
/* 172 */             byte b1 = 1;
/*     */             
/* 174 */             Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*     */             byte b2;
/* 176 */             for (b2 = 0; b2 < Game.getProvince(Game.iActiveProvince).getNeighboringProvincesSize() && b1 < 5; b2++) {
/* 177 */               if (Game.getProvince(Game.getProvince(Game.iActiveProvince).getNeighboringProvinces(b2)).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(Game.getProvince(Game.iActiveProvince).getNeighboringProvinces(b2)).getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 178 */                 Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.getProvince(Game.iActiveProvince).getNeighboringProvinces(b2), Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/* 179 */                 b1++;
/*     */               } 
/*     */             } 
/*     */             
/* 183 */             for (b2 = b1; b2 < 5; b2++) {
/* 184 */               Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey));
/*     */             }
/*     */             
/* 187 */             Game.soundsManager.playRecruitArmy();
/*     */           }
/*     */         
/*     */         }
/* 191 */         else if ((Game.getCiv(Game.player.iCivID)).fGold < ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID)) {
/* 192 */           Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(ArmyManager.getRecruitmentCost(Game.player.iCivID, Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID), 10), Images.gold);
/* 193 */           Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*     */         }
/* 195 */         else if ((Game.getCiv(Game.player.iCivID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/* 196 */           Game.menuManager.addToastInsufficient(Game.lang.get("Manpower") + ": ", CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1) + " / " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fManpower, 1), Game_Calendar.IMG_MANPOWER);
/* 197 */           Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*     */         
/*     */         }
/* 200 */         else if (Game.getCiv(Game.player.iCivID).recruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey))) {
/* 201 */           Game.soundsManager.playRecruitArmy();
/*     */         }
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 207 */         Game.soundsManager.playRecruitArmyCancel();
/*     */         
/* 209 */         if (paramInt4 == 1 && !Game.getCiv(Game.player.iCivID).cancelRecruitArmy(new ArmyRecruit(Game.iActiveProvince, Game.armyRecruit.unitID, Game.armyRecruit.armyID, Game.armyRecruit.toArmyKey))) {
/* 210 */           Game.menuManager.setVisibleInGame_RecruitArmy(false);
/*     */           
/* 212 */           if (Game.menuManager.getVisibleInGame_Armies()) {
/* 213 */             Game.menuManager.setVisibleInGame_Armies(false);
/*     */           }
/*     */           
/* 216 */           Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*     */         } 
/*     */       } 
/*     */       
/* 220 */       ProvinceHover.provinceHoverBuild.build();
/* 221 */       Game.menuManager.getInGame_RecruitSameType_UpdateLanguage();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceTouchExtraAction$4.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */