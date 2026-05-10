/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.LeaderPortraitSafe;
/*     */ import aoc.kingdoms.lukasz.map.Ruler;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationBonuses;
/*     */ import java.nio.ByteBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_Ruler
/*     */ {
/*     */   public static void serializeData(int civID, Ruler ruler) {
/*     */     try {
/*  20 */       if (ruler == null) {
/*     */         return;
/*     */       }
/*  23 */       if (ruler.rulerBonuses == null) {
/*  24 */         ruler.rulerBonuses = new CivilizationBonuses();
/*     */       }
/*     */       
/*  24 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  26 */       buffer.putInt(M_MessageType.RULER.ordinal());
/*     */       
/*  28 */       buffer.putInt(civID);
/*     */       
/*  30 */       M_Helper.writeStringToBuffer(buffer, ruler.Name);
/*  31 */       M_Helper.writeStringToBuffer(buffer, ruler.ImageID);
/*  32 */       M_Helper.putBoolean(buffer, ruler.kingImage);
/*     */       
/*  34 */       buffer.putInt(ruler.BornDay);
/*  35 */       buffer.putInt(ruler.BornMonth);
/*  36 */       buffer.putInt(ruler.BornYear);
/*     */       
/*  38 */       M_Helper.putBoolean(buffer, ruler.isRandom);
/*     */       
/*  40 */       ByteBuffer bufferBonuses = M_CivilizationBonuses.serializeBonuses(ruler.rulerBonuses);
/*     */       
/*  42 */       buffer.put(bufferBonuses);
/*     */       
/*  44 */       buffer.flip();
/*  45 */       SteamMultiManager.sendDataToPlayers(buffer);
/*  46 */     } catch (Exception ex) {
/*  47 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeRuler(int civID, Ruler ruler) {
/*  52 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */     
/*     */     try {
/*  55 */       if (ruler == null) {
/*  56 */         return null;
/*     */       }
/*  58 */       if (ruler.rulerBonuses == null) {
/*  59 */         ruler.rulerBonuses = new CivilizationBonuses();
/*     */       }
/*     */       
/*  59 */       buffer.putInt(civID);
/*     */       
/*  61 */       M_Helper.writeStringToBuffer(buffer, ruler.Name);
/*  62 */       M_Helper.writeStringToBuffer(buffer, ruler.ImageID);
/*  63 */       M_Helper.putBoolean(buffer, ruler.kingImage);
/*     */       
/*  65 */       buffer.putInt(ruler.BornDay);
/*  66 */       buffer.putInt(ruler.BornMonth);
/*  67 */       buffer.putInt(ruler.BornYear);
/*     */       
/*  69 */       M_Helper.putBoolean(buffer, ruler.isRandom);
/*     */       
/*  71 */       ByteBuffer bufferBonuses = M_CivilizationBonuses.serializeBonuses(ruler.rulerBonuses);
/*     */       
/*  73 */       buffer.put(bufferBonuses);
/*     */       
/*  75 */       buffer.limit(buffer.position());
/*  76 */       buffer.position(0);
/*     */       
/*  78 */       return buffer;
/*  79 */     } catch (Exception ex) {
/*  80 */       CFG.exceptionStack(ex);
/*  81 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readRulerData(ByteBuffer buffer) {
/*     */     try {
/*  90 */       Ruler ruler = new Ruler();
/*     */       
/*  92 */       int civID = buffer.getInt();
/*     */       
/*  94 */       ruler.Name = M_Helper.readStringFromBuffer(buffer);
/*  95 */       ruler.ImageID = M_Helper.readStringFromBuffer(buffer);
/*  96 */       ruler.kingImage = M_Helper.readBoolean(buffer);
/*     */       
/*  98 */       ruler.BornDay = buffer.getInt();
/*  99 */       ruler.BornMonth = buffer.getInt();
/* 100 */       ruler.BornYear = buffer.getInt();
/*     */       
/* 102 */       ruler.isRandom = M_Helper.readBoolean(buffer);
/*     */       
/* 104 */       ruler.rulerBonuses = M_CivilizationBonuses.deserializeBonuses(buffer);
/*     */       
/* 106 */       LeaderPortraitSafe.ensureRuler(civID);
/* 107 */       if (ruler.rulerBonuses == null) {
/* 108 */         ruler.rulerBonuses = new CivilizationBonuses();
/*     */       }
/* 109 */       if ((Game.getCiv(civID)).ruler != null) {
/* 110 */         (Game.getCiv(civID)).ruler.updateCivBonuses(civID, -1);
/*     */       }
/* 111 */       (Game.getCiv(civID)).ruler = ruler;
/* 112 */       (Game.getCiv(civID)).ruler.updateCivBonuses(civID, 1);
/* 109 */     } catch (Exception ex) {
/* 110 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void serializeRulers() {
/* 117 */     ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */     
/* 120 */     buffer.putInt(M_MessageType.RULERS_LARGE.ordinal());
/*     */     
/* 122 */     int added = 0;
/*     */     
/* 124 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 125 */       ByteBuffer rulerBuffer = serializeRuler(i, (Game.getCiv(i)).ruler);
/*     */       
/* 127 */       if (rulerBuffer != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 132 */         if (buffer.position() + rulerBuffer.limit() >= buffer.capacity()) {
/*     */           
/* 134 */           buffer.flip();
/* 135 */           SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */ 
/*     */           
/* 138 */           added = 0;
/* 139 */           buffer.clear();
/* 140 */           buffer.putInt(M_MessageType.RULERS_LARGE.ordinal());
/*     */         } 
/*     */         
/* 143 */         buffer.put(rulerBuffer);
/* 144 */         added++;
/*     */       } 
/*     */     } 
/*     */     
/* 148 */     if (added > 0 && buffer.position() > 0) {
/* 149 */       buffer.flip();
/* 150 */       SteamMultiManager.sendDataToPlayers_Large(buffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void reaRulersData(ByteBuffer buffer) {
/*     */     try {
/* 159 */       while (buffer.hasRemaining()) {
/* 160 */         Ruler ruler = new Ruler();
/*     */         
/* 162 */         int civID = buffer.getInt();
/*     */         
/* 164 */         ruler.Name = M_Helper.readStringFromBuffer(buffer);
/* 165 */         ruler.ImageID = M_Helper.readStringFromBuffer(buffer);
/* 166 */         ruler.kingImage = M_Helper.readBoolean(buffer);
/*     */         
/* 168 */         ruler.BornDay = buffer.getInt();
/* 169 */         ruler.BornMonth = buffer.getInt();
/* 170 */         ruler.BornYear = buffer.getInt();
/*     */         
/* 172 */         ruler.isRandom = M_Helper.readBoolean(buffer);
/*     */         
/* 174 */         ruler.rulerBonuses = M_CivilizationBonuses.deserializeBonuses(buffer);
/*     */         
/* 176 */         LeaderPortraitSafe.ensureRuler(civID);
/* 177 */         if (ruler.rulerBonuses == null) {
/* 178 */           ruler.rulerBonuses = new CivilizationBonuses();
/*     */         }
/* 179 */         if ((Game.getCiv(civID)).ruler != null) {
/* 180 */           (Game.getCiv(civID)).ruler.updateCivBonuses(civID, -1);
/*     */         }
/* 181 */         (Game.getCiv(civID)).ruler = ruler;
/* 182 */         (Game.getCiv(civID)).ruler.updateCivBonuses(civID, 1);
/*     */       } 
/* 180 */     } catch (Exception ex) {
/* 181 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_Ruler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
