/*     */ package aoc.kingdoms.lukasz.map.allianceHRE;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Alliance
/*     */ {
/*  13 */   public String Name_Alliance = "";
/*  14 */   public String Name_Leader = "";
/*  15 */   public String Name_FirstTier = "";
/*  16 */   public String Name_Rest = "";
/*     */   
/*  18 */   public String FlagTag = "";
/*     */ 
/*     */   
/*     */   public int iLeaderCivID;
/*     */   
/*  23 */   public List<Integer> firstTier = new ArrayList<>();
/*     */ 
/*     */   
/*  26 */   public List<Integer> secondTier = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  32 */   public int typeOfAlliance = 0;
/*     */   
/*  34 */   public int iReformsPassed = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTypeOfAlliance_Name() {
/*  39 */     if (this.typeOfAlliance == 0) {
/*  40 */       return Game.lang.get("HolyRomanEmpire");
/*     */     }
/*     */     
/*  43 */     return Game.lang.get("Defensive");
/*     */   }
/*     */   
/*     */   public void incTypeOfAlliance() {
/*  47 */     this.typeOfAlliance++;
/*     */     
/*  49 */     if (this.typeOfAlliance > 1) {
/*  50 */       this.typeOfAlliance = 0;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void elections() {
/*  57 */     int bestCivID = -1;
/*  58 */     float bestScore = -100000.0F;
/*     */     
/*  60 */     if (electionsCheck(this.iLeaderCivID, bestScore)) {
/*  61 */       bestCivID = this.iLeaderCivID;
/*  62 */       bestScore = (Game.getCiv(this.iLeaderCivID)).iCivRankScore;
/*     */     } 
/*     */     int i;
/*  65 */     for (i = this.firstTier.size() - 1; i >= 0; i--) {
/*  66 */       if (electionsCheck(((Integer)this.firstTier.get(i)).intValue(), bestScore)) {
/*  67 */         bestCivID = ((Integer)this.firstTier.get(i)).intValue();
/*  68 */         bestScore = (Game.getCiv(((Integer)this.firstTier.get(i)).intValue())).iCivRankScore;
/*     */       } 
/*     */     } 
/*     */     
/*  72 */     for (i = this.secondTier.size() - 1; i >= 0; i--) {
/*  73 */       if (electionsCheck(((Integer)this.secondTier.get(i)).intValue(), bestScore)) {
/*  74 */         bestCivID = ((Integer)this.secondTier.get(i)).intValue();
/*  75 */         bestScore = (Game.getCiv(((Integer)this.secondTier.get(i)).intValue())).iCivRankScore;
/*     */       } 
/*     */     } 
/*     */     
/*  79 */     int oldLeader = this.iLeaderCivID;
/*     */     
/*  81 */     this.iLeaderCivID = bestCivID;
/*     */     
/*  83 */     if (oldLeader != this.iLeaderCivID) {
/*  84 */       if (!this.firstTier.contains(Integer.valueOf(oldLeader)) && !this.secondTier.contains(Integer.valueOf(oldLeader))) {
/*  85 */         if (Game.getCiv(oldLeader).getNumOfProvinces() > 0) {
/*  86 */           this.firstTier.add(Integer.valueOf(oldLeader));
/*     */         } else {
/*     */           
/*  89 */           this.secondTier.add(Integer.valueOf(oldLeader));
/*     */         } 
/*     */       }
/*     */       
/*  93 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(oldLeader);
/*  94 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(this.iLeaderCivID);
/*     */       
/*  96 */       Game.gameThreadTurns.addCivUpdateMaxManpower(oldLeader);
/*  97 */       Game.gameThreadTurns.addCivUpdateMaxManpower(this.iLeaderCivID);
/*     */       
/*  99 */       Game.getCiv(oldLeader).updateRegimentsLimit();
/* 100 */       Game.getCiv(this.iLeaderCivID).updateRegimentsLimit();
/*     */     } 
/*     */     
/* 103 */     if (isInAlliance(Game.player.iCivID)) {
/* 104 */       Game.player.addNotification(new Notification(Notification.Notification_Type.DEFAULT, Game.lang.get("ResultOfElections") + ": " + Game.getCiv(this.iLeaderCivID).getCivName(), Images.alliance, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, Game.getCiv(this.iLeaderCivID).getCapitalProvinceID())
/*     */           {
/*     */             public void onAction() {
/* 107 */               Game.mapCoords.centerToProvinceID(this.id);
/*     */             }
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean electionsCheck(int civID, float score) {
/* 114 */     if (civID > 0 && Game.getCiv(civID).getNumOfProvinces() > 0 && 
/* 115 */       (Game.getCiv(civID)).iCivRankScore > score) {
/* 116 */       return true;
/*     */     }
/*     */ 
/*     */     
/* 120 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLeader(int iCivID) {
/* 126 */     this.iLeaderCivID = iCivID;
/*     */   }
/*     */   
/*     */   public void addFirstTier(int nCivID) {
/* 130 */     for (int i = 0; i < this.firstTier.size(); i++) {
/* 131 */       if (((Integer)this.firstTier.get(i)).intValue() == nCivID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 136 */     this.firstTier.add(Integer.valueOf(nCivID));
/* 137 */     removeSecondTier(nCivID);
/*     */   }
/*     */   
/*     */   public void removeFirstTier(int nCivID) {
/* 141 */     for (int i = 0; i < this.firstTier.size(); i++) {
/* 142 */       if (((Integer)this.firstTier.get(i)).intValue() == nCivID) {
/* 143 */         this.firstTier.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addSecondTier(int nCivID) {
/* 150 */     for (int i = 0; i < this.secondTier.size(); i++) {
/* 151 */       if (((Integer)this.secondTier.get(i)).intValue() == nCivID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 156 */     this.secondTier.add(Integer.valueOf(nCivID));
/* 157 */     removeFirstTier(nCivID);
/*     */   }
/*     */   
/*     */   public void removeSecondTier(int nCivID) {
/* 161 */     for (int i = 0; i < this.secondTier.size(); i++) {
/* 162 */       if (((Integer)this.secondTier.get(i)).intValue() == nCivID) {
/* 163 */         this.secondTier.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void removeCiv(int civID) {
/* 170 */     removeFirstTier(civID);
/* 171 */     removeSecondTier(civID);
/*     */     
/* 173 */     if (this.iLeaderCivID == civID) {
/* 174 */       this.iLeaderCivID = -1;
/* 175 */       elections();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInAlliance(int iCivID) {
/* 182 */     if (this.iLeaderCivID == iCivID) {
/* 183 */       return true;
/*     */     }
/*     */     int i;
/* 186 */     for (i = 0; i < this.firstTier.size(); i++) {
/* 187 */       if (((Integer)this.firstTier.get(i)).intValue() == iCivID) {
/* 188 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 192 */     for (i = 0; i < this.secondTier.size(); i++) {
/* 193 */       if (((Integer)this.secondTier.get(i)).intValue() == iCivID) {
/* 194 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 198 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getPopulation() {
/* 204 */     int out = 0;
/*     */     int i;
/* 206 */     for (i = 0; i < this.firstTier.size(); i++) {
/* 207 */       out = (int)(out + Game.getCiv(((Integer)this.firstTier.get(i)).intValue()).getPopulationTotal());
/*     */     }
/*     */     
/* 210 */     for (i = 0; i < this.secondTier.size(); i++) {
/* 211 */       out = (int)(out + Game.getCiv(((Integer)this.secondTier.get(i)).intValue()).getPopulationTotal());
/*     */     }
/*     */     
/* 214 */     if (!this.firstTier.contains(Integer.valueOf(this.iLeaderCivID)) && !this.secondTier.contains(Integer.valueOf(this.iLeaderCivID))) {
/* 215 */       out = (int)(out + Game.getCiv(this.iLeaderCivID).getPopulationTotal());
/*     */     }
/*     */     
/* 218 */     return out;
/*     */   }
/*     */   
/*     */   public final int getEconomy() {
/* 222 */     int out = 0;
/*     */     int i;
/* 224 */     for (i = 0; i < this.firstTier.size(); i++) {
/* 225 */       out = (int)(out + Game.getCiv(((Integer)this.firstTier.get(i)).intValue()).getEconomyTotal());
/*     */     }
/*     */     
/* 228 */     for (i = 0; i < this.secondTier.size(); i++) {
/* 229 */       out = (int)(out + Game.getCiv(((Integer)this.secondTier.get(i)).intValue()).getEconomyTotal());
/*     */     }
/*     */     
/* 232 */     if (!this.firstTier.contains(Integer.valueOf(this.iLeaderCivID)) && !this.secondTier.contains(Integer.valueOf(this.iLeaderCivID))) {
/* 233 */       out = (int)(out + Game.getCiv(this.iLeaderCivID).getEconomyTotal());
/*     */     }
/*     */     
/* 236 */     return out;
/*     */   }
/*     */   
/*     */   public final int getProvinces() {
/* 240 */     int out = 0;
/*     */     int i;
/* 242 */     for (i = 0; i < this.firstTier.size(); i++) {
/* 243 */       out += Game.getCiv(((Integer)this.firstTier.get(i)).intValue()).getNumOfProvinces();
/*     */     }
/*     */     
/* 246 */     for (i = 0; i < this.secondTier.size(); i++) {
/* 247 */       out += Game.getCiv(((Integer)this.secondTier.get(i)).intValue()).getNumOfProvinces();
/*     */     }
/*     */     
/* 250 */     if (!this.firstTier.contains(Integer.valueOf(this.iLeaderCivID)) && !this.secondTier.contains(Integer.valueOf(this.iLeaderCivID))) {
/* 251 */       out += Game.getCiv(this.iLeaderCivID).getNumOfProvinces();
/*     */     }
/*     */     
/* 254 */     return out;
/*     */   }
/*     */   
/*     */   public final int getNumOfCivilizations() {
/* 258 */     int out = 0;
/*     */     int i;
/* 260 */     for (i = 0; i < this.firstTier.size(); i++) {
/* 261 */       if (Game.getCiv(((Integer)this.firstTier.get(i)).intValue()).getNumOfProvinces() > 0) {
/* 262 */         out++;
/*     */       }
/*     */     } 
/*     */     
/* 266 */     for (i = 0; i < this.secondTier.size(); i++) {
/* 267 */       if (Game.getCiv(((Integer)this.secondTier.get(i)).intValue()).getNumOfProvinces() > 0) {
/* 268 */         out++;
/*     */       }
/*     */     } 
/*     */     
/* 272 */     if (!this.firstTier.contains(Integer.valueOf(this.iLeaderCivID)) && !this.secondTier.contains(Integer.valueOf(this.iLeaderCivID)) && 
/* 273 */       Game.getCiv(this.iLeaderCivID).getNumOfProvinces() > 0) {
/* 274 */       out++;
/*     */     }
/*     */ 
/*     */     
/* 278 */     return out;
/*     */   }
/*     */   
/*     */   public final int getNumOfCivilizations_FirstTier() {
/* 282 */     int out = 0;
/*     */     
/* 284 */     for (int i = 0; i < this.firstTier.size(); i++) {
/* 285 */       if (Game.getCiv(((Integer)this.firstTier.get(i)).intValue()).getNumOfProvinces() > 0) {
/* 286 */         out++;
/*     */       }
/*     */     } 
/*     */     
/* 290 */     return out;
/*     */   }
/*     */   
/*     */   public final int getNumOfCivilizations_SecondTier() {
/* 294 */     int out = 0;
/*     */     
/* 296 */     for (int i = 0; i < this.secondTier.size(); i++) {
/* 297 */       if (Game.getCiv(((Integer)this.secondTier.get(i)).intValue()).getNumOfProvinces() > 0) {
/* 298 */         out++;
/*     */       }
/*     */     } 
/*     */     
/* 302 */     return out;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateAfterRemoveOfCiv(int nCivID) {
/*     */     int i;
/* 308 */     for (i = 0; i < this.secondTier.size(); i++) {
/* 309 */       if (((Integer)this.secondTier.get(i)).intValue() > nCivID) {
/* 310 */         this.secondTier.set(i, Integer.valueOf(((Integer)this.secondTier.get(i)).intValue() - 1));
/*     */       }
/*     */     } 
/*     */     
/* 314 */     for (i = 0; i < this.firstTier.size(); i++) {
/* 315 */       if (((Integer)this.firstTier.get(i)).intValue() > nCivID) {
/* 316 */         this.firstTier.set(i, Integer.valueOf(((Integer)this.firstTier.get(i)).intValue() - 1));
/*     */       }
/*     */     } 
/*     */     
/* 320 */     if (this.iLeaderCivID > nCivID)
/* 321 */       this.iLeaderCivID--; 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\allianceHRE\Alliance.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */