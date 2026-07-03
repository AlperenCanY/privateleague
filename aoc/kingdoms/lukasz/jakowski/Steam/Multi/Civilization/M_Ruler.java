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
/*     */   public static void serializeData(int paramInt, Ruler paramRuler) {
/*     */     try {
/*  22 */       if (paramRuler == null) {
/*     */         return;
/*     */       }
/*  25 */       if (paramRuler.rulerBonuses == null) {
/*  26 */         paramRuler.rulerBonuses = new CivilizationBonuses();
/*     */       }
/*     */       
/*  29 */       ByteBuffer byteBuffer1 = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  31 */       byteBuffer1.putInt(M_MessageType.RULER.ordinal());
/*     */       
/*  33 */       byteBuffer1.putInt(paramInt);
/*     */       
/*  35 */       M_Helper.writeStringToBuffer(byteBuffer1, paramRuler.Name);
/*  36 */       M_Helper.writeStringToBuffer(byteBuffer1, paramRuler.ImageID);
/*  37 */       M_Helper.putBoolean(byteBuffer1, paramRuler.kingImage);
/*     */       
/*  39 */       byteBuffer1.putInt(paramRuler.BornDay);
/*  40 */       byteBuffer1.putInt(paramRuler.BornMonth);
/*  41 */       byteBuffer1.putInt(paramRuler.BornYear);
/*     */       
/*  43 */       M_Helper.putBoolean(byteBuffer1, paramRuler.isRandom);
/*     */       
/*  45 */       ByteBuffer byteBuffer2 = M_CivilizationBonuses.serializeBonuses(paramRuler.rulerBonuses);
/*     */       
/*  47 */       byteBuffer1.put(byteBuffer2);
/*     */       
/*  49 */       byteBuffer1.flip();
/*  50 */       SteamMultiManager.sendDataToPlayers(byteBuffer1);
/*  51 */     } catch (Exception exception) {
/*  52 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static ByteBuffer serializeRuler(int paramInt, Ruler paramRuler) {
/*  57 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */     
/*     */     try {
/*  60 */       if (paramRuler == null) {
/*  61 */         return null;
/*     */       }
/*  63 */       if (paramRuler.rulerBonuses == null) {
/*  64 */         paramRuler.rulerBonuses = new CivilizationBonuses();
/*     */       }
/*     */       
/*  67 */       byteBuffer.putInt(paramInt);
/*     */       
/*  69 */       M_Helper.writeStringToBuffer(byteBuffer, paramRuler.Name);
/*  70 */       M_Helper.writeStringToBuffer(byteBuffer, paramRuler.ImageID);
/*  71 */       M_Helper.putBoolean(byteBuffer, paramRuler.kingImage);
/*     */       
/*  73 */       byteBuffer.putInt(paramRuler.BornDay);
/*  74 */       byteBuffer.putInt(paramRuler.BornMonth);
/*  75 */       byteBuffer.putInt(paramRuler.BornYear);
/*     */       
/*  77 */       M_Helper.putBoolean(byteBuffer, paramRuler.isRandom);
/*     */       
/*  79 */       ByteBuffer byteBuffer1 = M_CivilizationBonuses.serializeBonuses(paramRuler.rulerBonuses);
/*     */       
/*  81 */       byteBuffer.put(byteBuffer1);
/*     */       
/*  83 */       byteBuffer.limit(byteBuffer.position());
/*  84 */       byteBuffer.position(0);
/*     */       
/*  86 */       return byteBuffer;
/*  87 */     } catch (Exception exception) {
/*  88 */       CFG.exceptionStack(exception);
/*  89 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void readRulerData(ByteBuffer paramByteBuffer) {
/*     */     try {
/*  98 */       Ruler ruler = new Ruler();
/*     */       
/* 100 */       int i = paramByteBuffer.getInt();
/*     */       
/* 102 */       ruler.Name = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 103 */       ruler.ImageID = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 104 */       ruler.kingImage = M_Helper.readBoolean(paramByteBuffer);
/*     */       
/* 106 */       ruler.BornDay = paramByteBuffer.getInt();
/* 107 */       ruler.BornMonth = paramByteBuffer.getInt();
/* 108 */       ruler.BornYear = paramByteBuffer.getInt();
/*     */       
/* 110 */       ruler.isRandom = M_Helper.readBoolean(paramByteBuffer);
/*     */       
/* 112 */       ruler.rulerBonuses = M_CivilizationBonuses.deserializeBonuses(paramByteBuffer);
/*     */       
/* 114 */       LeaderPortraitSafe.ensureRuler(i);
/* 115 */       if (ruler.rulerBonuses == null) {
/* 116 */         ruler.rulerBonuses = new CivilizationBonuses();
/*     */       }
/* 118 */       if ((Game.getCiv(i)).ruler != null) {
/* 119 */         (Game.getCiv(i)).ruler.updateCivBonuses(i, -1);
/*     */       }
/* 121 */       (Game.getCiv(i)).ruler = ruler;
/* 122 */       (Game.getCiv(i)).ruler.updateCivBonuses(i, 1);
/* 123 */     } catch (Exception exception) {
/* 124 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void serializeRulers() {
/* 131 */     ByteBuffer byteBuffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE_LARGE);
/*     */ 
/*     */     
/* 134 */     byteBuffer.putInt(M_MessageType.RULERS_LARGE.ordinal());
/*     */     
/* 136 */     byte b1 = 0;
/*     */     
/* 138 */     for (byte b2 = 0; b2 < Game.getCivsSize(); b2++) {
/* 139 */       ByteBuffer byteBuffer1 = serializeRuler(b2, (Game.getCiv(b2)).ruler);
/*     */       
/* 141 */       if (byteBuffer1 != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 146 */         if (byteBuffer.position() + byteBuffer1.limit() >= byteBuffer.capacity()) {
/*     */           
/* 148 */           byteBuffer.flip();
/* 149 */           SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */ 
/*     */           
/* 152 */           b1 = 0;
/* 153 */           byteBuffer.clear();
/* 154 */           byteBuffer.putInt(M_MessageType.RULERS_LARGE.ordinal());
/*     */         } 
/*     */         
/* 157 */         byteBuffer.put(byteBuffer1);
/* 158 */         b1++;
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     if (b1 > 0 && byteBuffer.position() > 0) {
/* 163 */       byteBuffer.flip();
/* 164 */       SteamMultiManager.sendDataToPlayers_Large(byteBuffer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void reaRulersData(ByteBuffer paramByteBuffer) {
/*     */     try {
/* 173 */       while (paramByteBuffer.hasRemaining()) {
/* 174 */         Ruler ruler = new Ruler();
/*     */         
/* 176 */         int i = paramByteBuffer.getInt();
/*     */         
/* 178 */         ruler.Name = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 179 */         ruler.ImageID = M_Helper.readStringFromBuffer(paramByteBuffer);
/* 180 */         ruler.kingImage = M_Helper.readBoolean(paramByteBuffer);
/*     */         
/* 182 */         ruler.BornDay = paramByteBuffer.getInt();
/* 183 */         ruler.BornMonth = paramByteBuffer.getInt();
/* 184 */         ruler.BornYear = paramByteBuffer.getInt();
/*     */         
/* 186 */         ruler.isRandom = M_Helper.readBoolean(paramByteBuffer);
/*     */         
/* 188 */         ruler.rulerBonuses = M_CivilizationBonuses.deserializeBonuses(paramByteBuffer);
/*     */         
/* 190 */         LeaderPortraitSafe.ensureRuler(i);
/* 191 */         if (ruler.rulerBonuses == null) {
/* 192 */           ruler.rulerBonuses = new CivilizationBonuses();
/*     */         }
/* 194 */         if ((Game.getCiv(i)).ruler != null) {
/* 195 */           (Game.getCiv(i)).ruler.updateCivBonuses(i, -1);
/*     */         }
/* 197 */         (Game.getCiv(i)).ruler = ruler;
/* 198 */         (Game.getCiv(i)).ruler.updateCivBonuses(i, 1);
/*     */       } 
/* 200 */     } catch (Exception exception) {
/* 201 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\Civilization\M_Ruler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */