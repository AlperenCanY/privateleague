/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Advisor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.advisors.Advisor;
/*     */ import aoc.kingdoms.lukasz.map.advisors.AdvisorManager;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ public class M_AdvisorFire
/*     */ {
/*     */   public static void requestCommand(int civID, int advisorType) {
/*     */     try {
/*  16 */       if (SteamMultiManager.isHost()) {
/*  17 */         serializeCommand(civID, advisorType);
/*     */         
/*  19 */         switch (advisorType) {
/*     */           case 0:
/*  21 */             if ((Game.getCiv(civID)).advisorAdministration.sName != null) {
/*  22 */               AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorAdministration, civID, -1);
/*     */             }
/*  24 */             (Game.getCiv(civID)).advisorAdministration = new Advisor();
/*     */             break;
/*     */           
/*     */           case 1:
/*  28 */             if ((Game.getCiv(civID)).advisorEconomy.sName != null) {
/*  29 */               AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorEconomy, civID, -1);
/*     */             }
/*  31 */             (Game.getCiv(civID)).advisorEconomy = new Advisor();
/*     */             break;
/*     */           
/*     */           case 2:
/*  35 */             if ((Game.getCiv(civID)).advisorTechnology.sName != null) {
/*  36 */               AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorTechnology, civID, -1);
/*     */             }
/*  38 */             (Game.getCiv(civID)).advisorTechnology = new Advisor();
/*     */             break;
/*     */           
/*     */           case 3:
/*  42 */             if ((Game.getCiv(civID)).advisorMilitary.sName != null) {
/*  43 */               AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorMilitary, civID, -1);
/*     */             }
/*  45 */             (Game.getCiv(civID)).advisorMilitary = new Advisor();
/*     */             break;
/*     */         } 
/*     */ 
/*     */         
/*  50 */         Game.getCiv(civID).updateResearchPerMonth();
/*  51 */         Game.getCiv(civID).updateLegacyPerMonth();
/*     */       } else {
/*     */         
/*  54 */         ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*     */         
/*  56 */         buffer.putInt(M_MessageType.ADVISOR_FIRE_REQUEST.ordinal());
/*     */         
/*  58 */         buffer.putInt(civID);
/*  59 */         buffer.putInt(advisorType);
/*     */         
/*  61 */         buffer.flip();
/*     */         
/*  63 */         SteamMultiManager.sendDataToHost_Command(buffer);
/*     */       } 
/*  65 */     } catch (Exception ex) {
/*  66 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readRequestHost(ByteBuffer buffer) {
/*     */     try {
/*  72 */       int civID = buffer.getInt();
/*  73 */       int advisorType = buffer.getInt();
/*     */       
/*  75 */       switch (advisorType) {
/*     */         case 0:
/*  77 */           if ((Game.getCiv(civID)).advisorAdministration.sName != null) {
/*  78 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorAdministration, civID, -1);
/*     */           }
/*  80 */           (Game.getCiv(civID)).advisorAdministration = new Advisor();
/*     */           break;
/*     */         
/*     */         case 1:
/*  84 */           if ((Game.getCiv(civID)).advisorEconomy.sName != null) {
/*  85 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorEconomy, civID, -1);
/*     */           }
/*  87 */           (Game.getCiv(civID)).advisorEconomy = new Advisor();
/*     */           break;
/*     */         
/*     */         case 2:
/*  91 */           if ((Game.getCiv(civID)).advisorTechnology.sName != null) {
/*  92 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorTechnology, civID, -1);
/*     */           }
/*  94 */           (Game.getCiv(civID)).advisorTechnology = new Advisor();
/*     */           break;
/*     */         
/*     */         case 3:
/*  98 */           if ((Game.getCiv(civID)).advisorMilitary.sName != null) {
/*  99 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorMilitary, civID, -1);
/*     */           }
/* 101 */           (Game.getCiv(civID)).advisorMilitary = new Advisor();
/*     */           break;
/*     */       } 
/*     */ 
/*     */       
/* 106 */       serializeCommand(civID, advisorType);
/*     */       
/*     */       try {
/* 109 */         Game.getCiv(civID).updateResearchPerMonth();
/* 110 */         Game.getCiv(civID).updateLegacyPerMonth();
/*     */         
/* 112 */         Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_CourtSavePos")
/*     */             {
/*     */               public void update() {
/* 115 */                 if (Game.menuManager.getVisibleInGame_Court()) {
/* 116 */                   Game.menuManager.rebuildInGame_CourtSavePos();
/* 117 */                   Game.menuManager.setVisibleInGame_Court(true);
/* 118 */                   InGame_Court.lTime = 0L;
/*     */                 } 
/*     */               }
/*     */             });
/* 122 */       } catch (Exception ex) {
/* 123 */         CFG.exceptionStack(ex);
/*     */       } 
/* 125 */     } catch (Exception ex) {
/* 126 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void serializeCommand(int civID, int advisorType) {
/*     */     try {
/* 132 */       ByteBuffer buffer = ByteBuffer.allocateDirect(12);
/*     */       
/* 134 */       buffer.putInt(M_MessageType.ADVISOR_FIRE_COMMAND.ordinal());
/*     */       
/* 136 */       buffer.putInt(civID);
/* 137 */       buffer.putInt(advisorType);
/*     */       
/* 139 */       buffer.flip();
/*     */       
/* 141 */       SteamMultiManager.sendDataToPlayers_Command(buffer);
/* 142 */     } catch (Exception ex) {
/* 143 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readCommand(ByteBuffer buffer) {
/*     */     try {
/* 149 */       int civID = buffer.getInt();
/* 150 */       int advisorType = buffer.getInt();
/*     */       
/* 152 */       switch (advisorType) {
/*     */         case 0:
/* 154 */           if ((Game.getCiv(civID)).advisorAdministration.sName != null) {
/* 155 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorAdministration, civID, -1);
/*     */           }
/* 157 */           (Game.getCiv(civID)).advisorAdministration = new Advisor();
/*     */           break;
/*     */         
/*     */         case 1:
/* 161 */           if ((Game.getCiv(civID)).advisorEconomy.sName != null) {
/* 162 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorEconomy, civID, -1);
/*     */           }
/* 164 */           (Game.getCiv(civID)).advisorEconomy = new Advisor();
/*     */           break;
/*     */         
/*     */         case 2:
/* 168 */           if ((Game.getCiv(civID)).advisorTechnology.sName != null) {
/* 169 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorTechnology, civID, -1);
/*     */           }
/* 171 */           (Game.getCiv(civID)).advisorTechnology = new Advisor();
/*     */           break;
/*     */         
/*     */         case 3:
/* 175 */           if ((Game.getCiv(civID)).advisorMilitary.sName != null) {
/* 176 */             AdvisorManager.updateCivBonuses((Game.getCiv(civID)).advisorMilitary, civID, -1);
/*     */           }
/* 178 */           (Game.getCiv(civID)).advisorMilitary = new Advisor();
/*     */           break;
/*     */       } 
/*     */ 
/*     */       
/*     */       try {
/* 184 */         Game.getCiv(civID).updateResearchPerMonth();
/* 185 */         Game.getCiv(civID).updateLegacyPerMonth();
/*     */         
/* 187 */         Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_CourtSavePos")
/*     */             {
/*     */               public void update() {
/* 190 */                 if (Game.menuManager.getVisibleInGame_Court()) {
/* 191 */                   Game.menuManager.rebuildInGame_CourtSavePos();
/* 192 */                   Game.menuManager.setVisibleInGame_Court(true);
/* 193 */                   InGame_Court.lTime = 0L;
/*     */                 } 
/*     */               }
/*     */             });
/* 197 */       } catch (Exception ex) {
/* 198 */         CFG.exceptionStack(ex);
/*     */       } 
/* 200 */     } catch (Exception ex) {
/* 201 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\Advisor\M_AdvisorFire.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */