/*     */ package aoc.kingdoms.lukasz.jakowski.Steam.Multi.War;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Helper;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_MessageType;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_ReadPacket;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class M_DeclareWar
/*     */ {
/*     */   public static class M_DeclareWarData
/*     */   {
/*     */     public String key;
/*     */     public int nAggressor;
/*     */     public int nDefender;
/*     */     public boolean conquerVassal;
/*     */     public boolean isCoalition;
/*  28 */     public List<Integer> aggressors = new ArrayList<>();
/*  29 */     public List<Integer> defenders = new ArrayList<>();
/*     */ 
/*     */     
/*     */     public M_DeclareWarData() {}
/*     */ 
/*     */     
/*     */     public M_DeclareWarData(String key, int nAggressor, int nDefender, boolean conquerVassal, boolean isCoalition, List<Integer> aggressors, List<Integer> defenders) {
/*  36 */       this.key = key;
/*     */       
/*  38 */       this.nAggressor = nAggressor;
/*  39 */       this.nDefender = nDefender;
/*  40 */       this.conquerVassal = conquerVassal;
/*  41 */       this.isCoalition = isCoalition;
/*     */       
/*  43 */       this.aggressors = aggressors;
/*  44 */       this.defenders = defenders;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void serializeDeclareWar(M_DeclareWarData warData) {
/*     */     try {
/*  50 */       ByteBuffer buffer = ByteBuffer.allocateDirect(M_ReadPacket.BUFFER_SIZE);
/*     */       
/*  52 */       buffer.putInt(M_MessageType.DIPLOMACY_DECLARE_WAR_COMMAND.ordinal());
/*     */       
/*  54 */       M_Helper.writeStringToBuffer(buffer, warData.key);
/*  55 */       buffer.putInt(warData.nAggressor);
/*  56 */       buffer.putInt(warData.nDefender);
/*  57 */       M_Helper.putBoolean(buffer, warData.conquerVassal);
/*  58 */       M_Helper.putBoolean(buffer, warData.isCoalition);
/*     */       
/*  60 */       buffer.putInt(warData.aggressors.size()); int i;
/*  61 */       for (i = 0; i < warData.aggressors.size(); i++) {
/*  62 */         buffer.putInt(((Integer)warData.aggressors.get(i)).intValue());
/*     */       }
/*     */       
/*  65 */       buffer.putInt(warData.defenders.size());
/*  66 */       for (i = 0; i < warData.defenders.size(); i++) {
/*  67 */         buffer.putInt(((Integer)warData.defenders.get(i)).intValue());
/*     */       }
/*     */       
/*  70 */       buffer.flip();
/*  71 */       SteamMultiManager.sendDataToPlayers(buffer);
/*  72 */     } catch (Exception ex) {
/*  73 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void readDeclareWarData(ByteBuffer buffer) {
/*     */     try {
/*  79 */       M_DeclareWarData warData = new M_DeclareWarData();
/*     */       
/*  81 */       warData.key = M_Helper.readStringFromBuffer(buffer);
/*  82 */       warData.nAggressor = buffer.getInt();
/*  83 */       warData.nDefender = buffer.getInt();
/*     */       
/*  85 */       warData.conquerVassal = M_Helper.readBoolean(buffer);
/*  86 */       warData.isCoalition = M_Helper.readBoolean(buffer);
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
/* 103 */       int tSize = buffer.getInt(); int i;
/* 104 */       for (i = 0; i < tSize; i++) {
/* 105 */         warData.defenders.add(Integer.valueOf(buffer.getInt()));
/*     */       }
/*     */ 
/*     */       
/* 109 */       tSize = buffer.getInt();
/* 110 */       for (i = 0; i < tSize; i++) {
/* 111 */         warData.aggressors.add(Integer.valueOf(buffer.getInt()));
/*     */       }
/*     */ 
/*     */       
/* 115 */       DiplomacyManager.declareWar_Multi(warData);
/* 116 */     } catch (Exception e) {
/* 117 */       CFG.exceptionStack(e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Steam\Multi\War\M_DeclareWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */