/*     */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvincesBG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class PlayerFogOfWar
/*     */ {
/*     */   public void initFogOfWar() {
/*  15 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  16 */       Game.getProvince(i).setFogDrawArmy(false);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void buildFogOfWar(int civID) {
/*     */     try {
/*  24 */       if (Game.FOG_OF_WAR) {
/*  25 */         int i; for (i = 0; i < Game.getCivsSize(); i++) {
/*  26 */           (Game.getCiv(i)).isPlayerAlly = false;
/*     */         }
/*  28 */         (Game.getCiv(Game.player.iCivID)).isPlayerAlly = true;
/*     */         
/*  30 */         for (i = 0; i < Game.getProvincesSize(); i++) {
/*  31 */           Game.getProvince(i).setFogDrawArmy(false);
/*     */         }
/*     */         
/*  34 */         buildFogOfWar_CivID(civID);
/*     */         
/*  36 */         List<Integer> civAllies = DiplomacyManager.civAllies(civID);
/*     */         int j;
/*  38 */         for (j = civAllies.size() - 1; j >= 0; j--) {
/*  39 */           (Game.getCiv(((Integer)civAllies.get(j)).intValue())).isPlayerAlly = true;
/*     */         }
/*     */         
/*  42 */         for (j = civAllies.size() - 1; j >= 0; j--) {
/*  43 */           buildFogOfWar_CivID(((Integer)civAllies.get(j)).intValue());
/*     */         }
/*     */       } else {
/*     */         
/*  47 */         for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  48 */           Game.getProvince(i).setFogDrawArmy(true);
/*     */         }
/*     */       } 
/*  51 */     } catch (Exception ex) {
/*  52 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  55 */     Game.updateDrawArmy();
/*     */   }
/*     */   
/*     */   public final void buildFogOfWar_CivID(int civID) {
/*  59 */     if (Game.FOG_OF_WAR) {
/*  60 */       int i; for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/*  61 */         Game.getProvince(Game.getCiv(civID).getProvinceID(i)).setFogDrawArmy(true);
/*     */         
/*     */         int j;
/*  64 */         for (j = 0; j < Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvincesSize(); j++) {
/*  65 */           Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).setFogDrawArmy(true);
/*     */         }
/*     */ 
/*     */         
/*  69 */         for (j = 0; j < Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringSeaProvincesSize(); j++) {
/*  70 */           Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringSeaProvinces(j)).setFogDrawArmy(true);
/*     */         }
/*     */       } 
/*     */       
/*  74 */       for (i = 0; i < (Game.getCiv(civID)).iArmyPositionSize; i++) {
/*  75 */         Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).setFogDrawArmy(true);
/*     */         
/*     */         int j;
/*  78 */         for (j = 0; j < Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getNeighboringProvincesSize(); j++) {
/*  79 */           Game.getProvince(Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getNeighboringProvinces(j)).setFogDrawArmy(true);
/*     */         }
/*     */ 
/*     */         
/*  83 */         for (j = 0; j < Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getNeighboringProvincesSize(); j++) {
/*  84 */           for (int k = 0; k < Game.getProvince(Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getNeighboringProvinces(j)).getNeighboringProvincesSize(); k++) {
/*  85 */             Game.getProvince(Game.getProvince(Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getNeighboringProvinces(j)).getNeighboringProvinces(k)).setFogDrawArmy(true);
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/*  90 */         for (j = 0; j < Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getNeighboringSeaProvincesSize(); j++) {
/*  91 */           Game.getProvince(Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getNeighboringSeaProvinces(j)).setFogDrawArmy(true);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updateFogOfWar_Civ(int civID) {
/*     */     int i;
/* 100 */     for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 101 */       updateFogOfWar_All(Game.getCiv(civID).getProvinceID(i));
/*     */     }
/*     */     
/* 104 */     for (i = 0; i < (Game.getCiv(civID)).iArmyPositionSize; i++) {
/* 105 */       if (Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getCivID() != civID) {
/* 106 */         updateFogOfWar_All(Game.getCiv(civID).getArmyPosition(i));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateFogOfWar_All_ArmyOneProvinceView(int provinceID) {
/* 114 */     if (Game.FOG_OF_WAR) {
/* 115 */       if ((Game.getCiv(Game.getProvince(provinceID).getCivID())).isPlayerAlly) {
/* 116 */         setFogOfWar(provinceID, true);
/*     */         
/*     */         return;
/*     */       } 
/* 120 */       updateFogOfWar(provinceID);
/*     */       int i;
/* 122 */       for (i = 0; i < Game.getProvince(provinceID).getNeighboringProvincesSize(); i++) {
/* 123 */         updateFogOfWar(Game.getProvince(provinceID).getNeighboringProvinces(i));
/*     */       }
/*     */       
/* 126 */       for (i = 0; i < Game.getProvince(provinceID).getNeighboringSeaProvincesSize(); i++) {
/* 127 */         updateFogOfWar(Game.getProvince(provinceID).getNeighboringSeaProvinces(i));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateFogOfWar_All(int provinceID) {
/* 133 */     List<Integer> toUpdate = new ArrayList<>();
/*     */     
/* 135 */     toUpdate.add(Integer.valueOf(provinceID));
/*     */     int i;
/* 137 */     for (i = 0; i < Game.getProvince(provinceID).getNeighboringProvincesSize(); i++) {
/* 138 */       if (!toUpdate.contains(Integer.valueOf(Game.getProvince(provinceID).getNeighboringProvinces(i)))) {
/* 139 */         toUpdate.add(Integer.valueOf(Game.getProvince(provinceID).getNeighboringProvinces(i)));
/*     */       }
/*     */     } 
/*     */     
/* 143 */     for (i = 0; i < Game.getProvince(provinceID).getNeighboringProvincesSize(); i++) {
/* 144 */       for (int j = 0; j < Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(i)).getNeighboringProvincesSize(); j++) {
/* 145 */         if (!toUpdate.contains(Integer.valueOf(Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(i)).getNeighboringProvinces(j)))) {
/* 146 */           toUpdate.add(Integer.valueOf(Game.getProvince(Game.getProvince(provinceID).getNeighboringProvinces(i)).getNeighboringProvinces(j)));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 151 */     for (i = 0; i < Game.getProvince(provinceID).getNeighboringSeaProvincesSize(); i++) {
/* 152 */       if (!toUpdate.contains(Integer.valueOf(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)))) {
/* 153 */         toUpdate.add(Integer.valueOf(Game.getProvince(provinceID).getNeighboringSeaProvinces(i)));
/*     */       }
/*     */     } 
/*     */     
/* 157 */     for (i = toUpdate.size() - 1; i >= 0; i--) {
/* 158 */       updateFogOfWar(((Integer)toUpdate.get(i)).intValue());
/*     */     }
/*     */     
/* 161 */     toUpdate.clear();
/*     */   }
/*     */   
/*     */   public final void updateFogOfWar(int provinceID) {
/*     */     try {
/* 166 */       if (Game.FOG_OF_WAR) {
/* 167 */         Province province = Game.getProvince(provinceID);
/*     */         
/* 169 */         if ((Game.getCiv(province.getCivID())).isPlayerAlly) {
/* 170 */           setFogOfWar(provinceID, true);
/*     */           return;
/*     */         } 
/*     */         int i;
/* 174 */         for (i = 0; i < province.getArmySize(); i++) {
/* 175 */           if ((Game.getCiv((province.getArmy(i)).civID)).isPlayerAlly) {
/* 176 */             setFogOfWar(provinceID, true);
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/* 181 */         for (i = 0; i < province.getNeighboringProvincesSize(); i++) {
/* 182 */           if ((Game.getCiv(Game.getProvince(province.getNeighboringProvinces(i)).getCivID())).isPlayerAlly) {
/* 183 */             setFogOfWar(provinceID, true);
/*     */             
/*     */             return;
/*     */           } 
/*     */         } 
/* 188 */         for (i = 0; i < province.getNeighboringProvincesSize(); i++) {
/* 189 */           for (int j = 0; j < Game.getProvince(province.getNeighboringProvinces(i)).getArmySize(); j++) {
/* 190 */             if ((Game.getCiv((Game.getProvince(province.getNeighboringProvinces(i)).getArmy(j)).civID)).isPlayerAlly) {
/* 191 */               setFogOfWar(provinceID, true);
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/* 197 */         for (i = 0; i < province.getNeighboringProvincesSize(); i++) {
/* 198 */           for (int j = 0; j < Game.getProvince(province.getNeighboringProvinces(i)).getArmySize(); j++) {
/* 199 */             if ((Game.getCiv((Game.getProvince(province.getNeighboringProvinces(i)).getArmy(j)).civID)).isPlayerAlly) {
/* 200 */               setFogOfWar(provinceID, true);
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 207 */         for (i = 0; i < province.getNeighboringProvincesSize(); i++) {
/* 208 */           for (int k = 0; k < Game.getProvince(province.getNeighboringProvinces(i)).getNeighboringProvincesSize(); k++) {
/* 209 */             for (int j = 0; j < Game.getProvince(Game.getProvince(province.getNeighboringProvinces(i)).getNeighboringProvinces(k)).getArmySize(); j++) {
/* 210 */               if ((Game.getCiv((Game.getProvince(Game.getProvince(province.getNeighboringProvinces(i)).getNeighboringProvinces(k)).getArmy(j)).civID)).isPlayerAlly) {
/* 211 */                 setFogOfWar(provinceID, true);
/*     */                 
/*     */                 return;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 218 */         for (i = 0; i < province.getNeighboringSeaProvincesSize(); i++) {
/* 219 */           for (int j = 0; j < Game.getProvince(province.getNeighboringSeaProvinces(i)).getArmySize(); j++) {
/* 220 */             if ((Game.getCiv((Game.getProvince(province.getNeighboringSeaProvinces(i)).getArmy(j)).civID)).isPlayerAlly) {
/* 221 */               setFogOfWar(provinceID, true);
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/* 227 */         setFogOfWar(provinceID, false);
/*     */       } 
/*     */       return;
/* 230 */     } catch (Exception ex) {
/* 231 */       CFG.exceptionStack(ex);
/*     */       return;
/*     */     } 
/*     */   }
/*     */   public final void setFogOfWar(int provinceID, boolean state) {
/* 236 */     if (Game.getProvince(provinceID).getFogDrawArmy() != state) {
/* 237 */       Game.getProvince(provinceID).setFogDrawArmy(state);
/*     */       
/* 239 */       Game.getProvince(provinceID).updateDrawArmy();
/*     */       
/* 241 */       if (Game.getProvince(provinceID).getDrawProvince()) {
/* 242 */         FBOProvincesBG.redrawnProvinces();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void setFogOfWar_ExtraCheck(int i, boolean isVisible) {
/*     */     try {
/* 249 */       Game.getProvince(i).setFogDrawArmy((isVisible || Game.getProvince(i).haveArmy(Game.player.iCivID)));
/* 250 */     } catch (Exception ex) {
/* 251 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerFogOfWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */