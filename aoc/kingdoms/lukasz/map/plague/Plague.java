/*     */ package aoc.kingdoms.lukasz.map.plague;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Plague
/*     */ {
/*     */   public String sName;
/*  16 */   public int iPlagueID_InGame = 0;
/*     */   
/*  18 */   public List<Integer> lProvinces = new ArrayList<>();
/*  19 */   public int iProvincesSize = 0;
/*     */   
/*  21 */   public List<Integer> lProvinces_Active = new ArrayList<>();
/*     */   
/*  23 */   public float fDeathRate = 0.0F;
/*  24 */   public int iDurationTurnsLeft = 0;
/*  25 */   public float fDevastation = 0.0F;
/*     */   
/*  27 */   public int iDeaths = 0;
/*     */   
/*  29 */   public int iImageID = 0;
/*     */   
/*  31 */   public int iDurationTurnsLeft_BEGINNING = 0;
/*     */   
/*     */   public float fR;
/*     */   
/*     */   public float fG;
/*     */   
/*     */   public float fB;
/*     */   
/*     */   public float EXPANSION_MODIFIER;
/*     */   
/*     */   public float EXPANSION_SCORE;
/*     */   
/*     */   public boolean nS = false;
/*     */ 
/*     */   
/*     */   public Plague() {}
/*     */   
/*     */   public Plague(int outbreakProvince, String sName, float fR, float fG, float fB, int nPlagueID_InGame, float fDeathRate, int iDurationTurnsLeft, float EXPANSION_MODIFIER, int iImageID, float fDevastation) {
/*  49 */     this.sName = Game.lang.get(sName);
/*  50 */     this.iPlagueID_InGame = nPlagueID_InGame;
/*     */     
/*  52 */     this.fR = fR;
/*  53 */     this.fG = fG;
/*  54 */     this.fB = fB;
/*     */     
/*  56 */     this.iImageID = iImageID;
/*     */     
/*  58 */     this.fDevastation = fDevastation;
/*     */     
/*  60 */     this.fDeathRate = fDeathRate;
/*  61 */     this.iDurationTurnsLeft = iDurationTurnsLeft;
/*  62 */     this.iDurationTurnsLeft_BEGINNING = iDurationTurnsLeft;
/*     */     
/*  64 */     this.EXPANSION_MODIFIER = EXPANSION_MODIFIER;
/*     */     
/*  66 */     addProvince(outbreakProvince);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void runDisease() {
/*  72 */     for (int i = this.lProvinces_Active.size() - 1; i >= 0; i--) {
/*  73 */       if ((Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue())).provincePlague != null && (Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue())).provincePlague.id == getPlagueID_InGame()) {
/*  74 */         int nPopBefore = Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getPopulationTotal();
/*     */         
/*  76 */         int nDeaths = (int)Math.ceil((nPopBefore * this.fDeathRate * (0.225F + 0.325F * getDurationPercLEFT() + 0.55F * Game.oR.nextInt(100) / 100.0F) * (1.0F + Math.max(GameValues.plagues.DISEASE_MAX_DEATH_RATE_REDUCTION, (Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue())).provBonuses.DiseaseDeathRate + (Game.getCiv(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getCivID())).civBonuses.DiseaseDeathRate + Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_DISEASE_DEATH_RATE_PER_LVL))));
/*     */         
/*  78 */         if (nDeaths > 0) {
/*  79 */           for (int k = Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getPopulationSize() - 1; k >= 0; k--) {
/*  80 */             Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).setPopulationOfCivID(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getPopulationCivID(k), (int)(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getPopulationID(k) - Math.floor((nDeaths * Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getPopulationID(k) / nPopBefore))));
/*     */           }
/*     */           
/*  83 */           nPopBefore -= Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getPopulationTotal();
/*     */           
/*  85 */           (Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue())).provincePlague.deaths += nPopBefore;
/*  86 */           (Game.getProvinceData10(((Integer)this.lProvinces_Active.get(i)).intValue())).d += nPopBefore;
/*     */           
/*  88 */           this.iDeaths += nPopBefore;
/*     */           
/*  90 */           Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).setDevastation(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getDevastation() + this.fDevastation * (0.75F + Game.oR.nextInt(75) / 100.0F));
/*     */         } 
/*     */ 
/*     */         
/*  94 */         (Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue())).provincePlague.turnsLeft -= 0.875F - 0.065F * Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getGrowthRateWithBonuses() / 100.0F + Game.oR.nextInt(GameValues.plagues.DISEASE_DAYS_LEFT_RANDOM) / 1000.0F;
/*     */         
/*  96 */         if ((Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue())).provincePlague.turnsLeft <= 0.0F) {
/*  97 */           (Game.getProvinceData10(((Integer)this.lProvinces_Active.get(i)).intValue())).t = Game_Calendar.TURN_ID;
/*  98 */           (Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue())).provincePlague = null;
/*     */           
/* 100 */           this.lProvinces_Active.remove(i);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 105 */     this.fDeathRate *= GameValues.plagues.DISEASE_DEATH_RATE_CHANGE_PER_DAY - Game.oR.nextInt(GameValues.plagues.DISEASE_DEATH_RATE_CHANGE_PER_DAY_RANDOM) / 10000.0F;
/*     */   }
/*     */   
/*     */   protected final void spreadDisease() {
/* 109 */     if (this.iDurationTurnsLeft > 0 && this.lProvinces_Active.size() > 0) {
/* 110 */       if (this.lProvinces.size() / Game.getProvincesSize() > 0.35F) {
/*     */         return;
/*     */       }
/*     */       
/* 114 */       this.EXPANSION_SCORE += this.lProvinces_Active.size() * 0.425F * this.EXPANSION_MODIFIER * (0.1F + 0.9F * getDurationPercLEFT());
/*     */       
/* 116 */       this.EXPANSION_MODIFIER *= 0.925F - Game.oR.nextInt(17850) / 100000.0F;
/*     */       
/* 118 */       if (this.EXPANSION_SCORE >= 1.0F) {
/* 119 */         int nRand = Game.oR.nextInt((int)this.EXPANSION_SCORE);
/*     */         
/* 121 */         if (nRand > 0) {
/* 122 */           this.EXPANSION_SCORE -= nRand;
/*     */           
/* 124 */           spreadDisease(nRand);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void spreadDisease(int nNumOfProvinces) {
/*     */     try {
/* 132 */       nNumOfProvinces = (int)Math.min(nNumOfProvinces, Math.max(Game.getProvincesSize() * 0.01425F, 16.0F));
/*     */       
/* 134 */       List<Integer> tPossibleSpreadProvinces = new ArrayList<>();
/* 135 */       List<Integer> tPossibleSpreadProvinces_Scores = new ArrayList<>();
/*     */       
/* 137 */       for (int i = 0; i < this.lProvinces_Active.size(); i++) {
/* 138 */         if (Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getSeaProvince()) {
/* 139 */           for (int k = 0; k < Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvincesSize(); k++) {
/* 140 */             if ((Game.getProvince(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvinces(k))).provincePlague == null && Game_Calendar.TURN_ID - (Game.getProvinceData10(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvinces(k))).t > GameValues.plagues.PLAGUE_PAUSE_FOR_X_DAYS) {
/* 141 */               tPossibleSpreadProvinces.add(Integer.valueOf(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvinces(k)));
/*     */             }
/*     */           } 
/*     */         } else {
/*     */           int k;
/* 146 */           for (k = 0; k < Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvincesSize(); k++) {
/* 147 */             if (Game.getProvince(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvinces(k)).getWasteland() < 0 && (Game.getProvince(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvinces(k))).provincePlague == null && Game_Calendar.TURN_ID - (Game.getProvinceData10(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvinces(k))).t > GameValues.plagues.PLAGUE_PAUSE_FOR_X_DAYS) {
/* 148 */               tPossibleSpreadProvinces.add(Integer.valueOf(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvinces(k)));
/*     */             }
/*     */           } 
/*     */ 
/*     */           
/* 153 */           if (Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getLevelOfPort() > 0 || Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringProvincesSize() < 2) {
/* 154 */             for (k = 0; k < Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringSeaProvincesSize(); k++) {
/* 155 */               if (Game.getProvince(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringSeaProvinces(k)).getWasteland() < 0 && (Game.getProvince(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringSeaProvinces(k))).provincePlague == null && Game_Calendar.TURN_ID - (Game.getProvinceData10(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringSeaProvinces(k))).t > GameValues.plagues.PLAGUE_PAUSE_FOR_X_DAYS) {
/* 156 */                 tPossibleSpreadProvinces.add(Integer.valueOf(Game.getProvince(((Integer)this.lProvinces_Active.get(i)).intValue()).getNeighboringSeaProvinces(k)));
/*     */               }
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 163 */       if (tPossibleSpreadProvinces.size() > 0) {
/* 164 */         int tTotalScore = 0;
/*     */         
/* 166 */         for (int j = tPossibleSpreadProvinces.size() - 1; j >= 0; j--) {
/* 167 */           int tempScore = getSpreadScore(((Integer)tPossibleSpreadProvinces.get(j)).intValue()) * 3 + 1;
/*     */           
/* 169 */           tPossibleSpreadProvinces_Scores.add(Integer.valueOf(tempScore));
/*     */           
/* 171 */           tTotalScore += tempScore;
/*     */         } 
/*     */         
/* 174 */         if (tTotalScore > 0) {
/* 175 */           while (tPossibleSpreadProvinces_Scores.size() > 0 && nNumOfProvinces > 0) {
/* 176 */             int tRandScore = Game.oR.nextInt(tTotalScore);
/*     */             
/* 178 */             for (int k = 0, tCurrentScore = 0; k < tPossibleSpreadProvinces_Scores.size(); k++) {
/* 179 */               tCurrentScore += ((Integer)tPossibleSpreadProvinces_Scores.get(k)).intValue();
/*     */               
/* 181 */               if (tCurrentScore > tRandScore) {
/* 182 */                 addProvince(((Integer)tPossibleSpreadProvinces.get(k)).intValue());
/*     */                 
/* 184 */                 tTotalScore -= ((Integer)tPossibleSpreadProvinces_Scores.get(k)).intValue();
/*     */                 
/* 186 */                 tPossibleSpreadProvinces_Scores.remove(k);
/* 187 */                 tPossibleSpreadProvinces.remove(k);
/*     */                 
/* 189 */                 nNumOfProvinces--;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           } 
/* 195 */           if (nNumOfProvinces > 0) {
/* 196 */             spreadDisease(nNumOfProvinces);
/*     */           }
/*     */         } 
/*     */       } 
/* 200 */     } catch (Exception ex) {
/* 201 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final int getSpreadScore(int nProvinceID) {
/* 206 */     int tempScore = 0;
/*     */     int k;
/* 208 */     for (k = 0; k < Game.getProvince(nProvinceID).getNeighboringProvincesSize(); k++) {
/* 209 */       if ((Game.getProvince(Game.getProvince(nProvinceID).getNeighboringProvinces(k))).provincePlague == null) {
/* 210 */         tempScore += Game.getProvince(Game.getProvince(nProvinceID).getNeighboringProvinces(k)).getSeaProvince() ? 1 : 2;
/*     */       }
/*     */     } 
/*     */     
/* 214 */     for (k = 0; k < Game.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); k++) {
/* 215 */       if ((Game.getProvince(Game.getProvince(nProvinceID).getNeighboringSeaProvinces(k))).provincePlague == null) {
/* 216 */         tempScore += Game.getProvince(Game.getProvince(nProvinceID).getNeighboringSeaProvinces(k)).getSeaProvince() ? 1 : 2;
/*     */       }
/*     */     } 
/*     */     
/* 220 */     return tempScore;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void addProvince(int nProvinceID) {
/* 226 */     for (int i = 0; i < this.iProvincesSize; i++) {
/* 227 */       if (((Integer)this.lProvinces.get(i)).intValue() == nProvinceID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 232 */     (Game.getProvinceData10(nProvinceID)).t = Game_Calendar.TURN_ID;
/*     */     
/* 234 */     if ((Game.getProvince(nProvinceID)).provincePlague != null) {
/*     */       return;
/*     */     }
/*     */     
/* 238 */     (Game.getProvince(nProvinceID)).provincePlague = new ProvincePlague(this.iPlagueID_InGame, Game_Calendar.TURN_ID, this.iDurationTurnsLeft * (0.625F + Game.oR.nextInt(6000) / 10000.0F), 0);
/*     */     
/* 240 */     if (!this.nS && Game.getProvince(nProvinceID).getCivID() == Game.player.iCivID && Game.player.iCivID > 0) {
/* 241 */       this.nS = true;
/*     */       
/* 243 */       if (Game.oR.nextInt(100) < GameValues.plagues.SEND_NOTIFICATION_CHANCE) {
/* 244 */         Game.player.addNotification(new Notification(Notification.Notification_Type.DISEASE, this.sName + ": " + Game.lang.get("Disease"), Images.disease, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, this.sName, nProvinceID));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 249 */     (Game.getProvinceData10(nProvinceID)).n++;
/*     */     
/* 251 */     this.lProvinces.add(Integer.valueOf(nProvinceID));
/* 252 */     this.lProvinces_Active.add(Integer.valueOf(nProvinceID));
/*     */     
/* 254 */     this.iProvincesSize = this.lProvinces.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final String getPlagueName() {
/*     */     try {
/* 261 */       return this.sName;
/* 262 */     } catch (Exception ex) {
/* 263 */       return Game.lang.get("Plague");
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void setPlagueID_InGame(int iPlagueID_InGame) {
/* 268 */     this.iPlagueID_InGame = iPlagueID_InGame;
/*     */   }
/*     */   
/*     */   protected final int getPlagueID_InGame() {
/* 272 */     return this.iPlagueID_InGame;
/*     */   }
/*     */   
/*     */   protected final float getDurationPercLEFT() {
/* 276 */     return this.iDurationTurnsLeft / this.iDurationTurnsLeft_BEGINNING;
/*     */   }
/*     */   
/*     */   protected final float getDurationPercLEFT(int nNumOfTurns) {
/* 280 */     return nNumOfTurns / this.iDurationTurnsLeft_BEGINNING;
/*     */   }
/*     */   
/*     */   protected final int getOutbreakProvinceID() {
/*     */     try {
/* 285 */       return ((Integer)this.lProvinces.get(0)).intValue();
/* 286 */     } catch (IndexOutOfBoundsException ex) {
/* 287 */       return -1;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final int getDeaths() {
/* 292 */     return this.iDeaths;
/*     */   }
/*     */   
/*     */   protected final int getNumOfProvinces_Total() {
/* 296 */     return this.lProvinces.size();
/*     */   }
/*     */   
/*     */   protected final int getNumOfProvinces_Active() {
/* 300 */     return this.lProvinces_Active.size();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\plague\Plague.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */