/*     */ package aoc.kingdoms.lukasz.map.moveUnits.other;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MoveUnits_AI
/*     */ {
/*  11 */   public List<Integer> lRoute = new ArrayList<>();
/*  12 */   public int iRouteSize = 0;
/*     */ 
/*     */ 
/*     */   
/*     */   public MoveUnits_AI(int nCivID, int iFromProvinceID, int iToProvinceID) {
/*  17 */     buildRoute(nCivID, iFromProvinceID, iToProvinceID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean buildRoute(int nCivID, int fromProvinceID, int toProvinceID) {
/*  23 */     this.lRoute.clear();
/*     */     
/*  25 */     if (fromProvinceID < 0 || toProvinceID < 0 || Game.getProvince(toProvinceID).getWasteland() >= 0) {
/*  26 */       return false;
/*     */     }
/*     */     
/*  29 */     List<Integer> was = new ArrayList<>();
/*  30 */     was.add(Integer.valueOf(fromProvinceID));
/*  31 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  32 */       (Game.getProvince(i)).wasAI = false;
/*     */     }
/*  34 */     (Game.getProvince(fromProvinceID)).wasAI = true;
/*     */     
/*  36 */     List<Integer> in = new ArrayList<>();
/*  37 */     List<List<Integer>> inPath = new ArrayList<>();
/*     */     int j;
/*  39 */     for (j = 0; j < Game.getProvince(fromProvinceID).getNeighboringProvincesSize(); j++) {
/*  40 */       if (canBeUsedInPath(nCivID, Game.getProvince(fromProvinceID).getNeighboringProvinces(j))) {
/*  41 */         in.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/*     */         
/*  43 */         List<Integer> tP = new ArrayList<>();
/*  44 */         tP.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/*  45 */         inPath.add(tP);
/*     */         
/*  47 */         was.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID()));
/*  48 */         (Game.getProvince(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringProvinces(j)).getProvinceID())).wasAI = true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  53 */     if (!Game.getProvince(fromProvinceID).getSeaProvince()) {
/*  54 */       for (j = 0; j < Game.getProvince(fromProvinceID).getNeighboringSeaProvincesSize(); j++) {
/*  55 */         in.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */         
/*  57 */         List<Integer> tP = new ArrayList<>();
/*  58 */         tP.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/*  59 */         inPath.add(tP);
/*     */         
/*  61 */         was.add(Integer.valueOf(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID()));
/*  62 */         (Game.getProvince(Game.getProvince(Game.getProvince(fromProvinceID).getNeighboringSeaProvinces(j)).getProvinceID())).wasAI = true;
/*     */       } 
/*     */     }
/*     */     
/*  66 */     List<Integer> nIN = new ArrayList<>();
/*  67 */     List<List<Integer>> nINPath = new ArrayList<>();
/*     */     
/*  69 */     buildPath(nCivID, was, in, inPath, fromProvinceID, toProvinceID, true, nIN, nINPath);
/*     */     
/*  71 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isFriendlyProvince(int nCivID, int toProvinceID) {
/*  75 */     return (Game.getProvince(toProvinceID).getCivID() == nCivID);
/*     */   }
/*     */   
/*     */   public boolean canBeUsedInPath(int nCivID, int nProvinceID) {
/*  79 */     return (!(Game.getCiv(Game.getProvince(nProvinceID).getCivID())).diplomacy.isRival(nCivID) && Game.getProvince(nProvinceID).getWasteland() < 0);
/*     */   }
/*     */   
/*     */   protected boolean buildPath(int nCivID, List<Integer> was, List<Integer> in, List<List<Integer>> inPath, int from, int lookingFor, boolean forDirection, List<Integer> nIN, List<List<Integer>> nINPath) {
/*  83 */     nIN.clear();
/*  84 */     nINPath.clear();
/*     */     int i;
/*  86 */     for (i = 0; i < in.size(); i++) {
/*  87 */       if (Game.getProvince(((Integer)in.get(i)).intValue()).getProvinceID() == lookingFor) {
/*  88 */         setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/*  89 */         clearWas(was);
/*  90 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/*  94 */     if (forDirection) {
/*  95 */       for (i = 0; i < in.size(); i++) {
/*  96 */         int j; for (j = 0; j < Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvincesSize(); j++) {
/*  97 */           if (canBeUsedInPath(nCivID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()) && !(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).wasAI) {
/*  98 */             if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
/*  99 */               setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 100 */               clearWas(was);
/* 101 */               return true;
/*     */             } 
/*     */             
/* 104 */             nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/* 105 */             List<Integer> tPL = new ArrayList<>();
/* 106 */             for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 107 */               tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */             }
/* 109 */             tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */             
/* 111 */             nINPath.add(tPL);
/*     */             
/* 113 */             (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).wasAI = true;
/* 114 */             was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 120 */         if (!Game.getProvince(((Integer)in.get(i)).intValue()).getSeaProvince()) {
/* 121 */           for (j = 0; j < Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvincesSize(); j++) {
/* 122 */             if (!(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).wasAI) {
/* 123 */               if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID() == lookingFor) {
/* 124 */                 setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 125 */                 clearWas(was);
/* 126 */                 return true;
/*     */               } 
/*     */               
/* 129 */               nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 130 */               List<Integer> tPL = new ArrayList<>();
/* 131 */               for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 132 */                 tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */               }
/* 134 */               tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */               
/* 136 */               nINPath.add(tPL);
/*     */               
/* 138 */               (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).wasAI = true;
/* 139 */               was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */             }
/*     */           
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 147 */       for (i = 0; i < in.size(); i++) {
/* 148 */         int j; for (j = Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvincesSize() - 1; j >= 0; j--) {
/* 149 */           if (canBeUsedInPath(nCivID, Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()) && !(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).wasAI) {
/* 150 */             if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID() == lookingFor) {
/* 151 */               setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 152 */               clearWas(was);
/* 153 */               return true;
/*     */             } 
/*     */             
/* 156 */             nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/* 157 */             List<Integer> tPL = new ArrayList<>();
/* 158 */             for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 159 */               tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */             }
/* 161 */             tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */             
/* 163 */             nINPath.add(tPL);
/*     */             
/* 165 */             (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID())).wasAI = true;
/* 166 */             was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringProvinces(j)).getProvinceID()));
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 172 */         if (!Game.getProvince(((Integer)in.get(i)).intValue()).getSeaProvince()) {
/* 173 */           for (j = Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvincesSize() - 1; j >= 0; j--) {
/* 174 */             if (!(Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).wasAI) {
/* 175 */               if (Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID() == lookingFor) {
/* 176 */                 setPath(from, lookingFor, inPath.get(i), lookingFor, from);
/* 177 */                 clearWas(was);
/* 178 */                 return true;
/*     */               } 
/*     */               
/* 181 */               nIN.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/* 182 */               List<Integer> tPL = new ArrayList<>();
/* 183 */               for (int u = 0; u < ((List)inPath.get(i)).size(); u++) {
/* 184 */                 tPL.add(((List<Integer>)inPath.get(i)).get(u));
/*     */               }
/* 186 */               tPL.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */               
/* 188 */               nINPath.add(tPL);
/*     */               
/* 190 */               (Game.getProvince(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID())).wasAI = true;
/* 191 */               was.add(Integer.valueOf(Game.getProvince(Game.getProvince(((Integer)in.get(i)).intValue()).getNeighboringSeaProvinces(j)).getProvinceID()));
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 199 */     if (nIN.isEmpty()) {
/* 200 */       return false;
/*     */     }
/*     */     
/*     */     try {
/* 204 */       return buildPath(nCivID, was, nIN, nINPath, from, lookingFor, !forDirection, in, inPath);
/* 205 */     } catch (StackOverflowError ex) {
/* 206 */       clearWas(was);
/* 207 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected final void clearWas(List<Integer> was) {
/* 212 */     for (int i = was.size() - 1; i >= 0; i--) {
/* 213 */       (Game.getProvince(((Integer)was.get(i)).intValue())).wasAI = false;
/*     */     }
/*     */   }
/*     */   
/*     */   protected final void setPath(int p1, int p2, List<Integer> lPath, int toProvinceID, int fromProvinceID) {
/* 218 */     this.lRoute.add(Integer.valueOf(fromProvinceID));
/*     */     
/* 220 */     for (int i = 0; i < lPath.size(); i++) {
/* 221 */       this.lRoute.add(lPath.get(i));
/*     */     }
/* 223 */     if (toProvinceID != ((Integer)this.lRoute.get(this.lRoute.size() - 1)).intValue()) {
/* 224 */       this.lRoute.add(Integer.valueOf(toProvinceID));
/*     */     }
/*     */     
/* 227 */     this.iRouteSize = this.lRoute.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getFromProvinceID() {
/* 233 */     return ((Integer)this.lRoute.get(0)).intValue();
/*     */   }
/*     */   
/*     */   public int getToProvinceID() {
/* 237 */     return ((Integer)this.lRoute.get(1)).intValue();
/*     */   }
/*     */   
/*     */   public int getToProvinceLastID() {
/* 241 */     return ((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\moveUnits\other\MoveUnits_AI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */