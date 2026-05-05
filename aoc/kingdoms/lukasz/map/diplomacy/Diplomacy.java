/*      */ package aoc.kingdoms.lukasz.map.diplomacy;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_Rivals;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageAllianceExpired;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageDamagingRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageDefensivePactExpired;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGuaranteeExpired_OurInd;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGuaranteeExpired_We;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageImprovingRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageMilitaryAccessExpired;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageNonAggressionPactExpired;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageRivalryExpired;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageRivals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageTruceExpired;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_DeclareWar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Manpower;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_OilTransfer;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Vassals.M_Vassal_Tribute;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DiplomacyData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DiplomacyData2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Rivals;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_DamageRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Relations.M_ImproveRelations;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.map.RivalsManager;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.concurrent.ConcurrentHashMap;
/*      */ 
/*      */ public class Diplomacy
/*      */ {
/*   44 */   public ConcurrentHashMap<Integer, Float> relation = new ConcurrentHashMap<>();
/*      */   
/*   46 */   public List<String> lWars = new ArrayList<>();
/*   47 */   public int iWarsSize = 0;
/*      */   
/*   49 */   public List<Integer> atWar = new ArrayList<>();
/*   50 */   public int iAtWarSize = 0;
/*      */ 
/*      */   
/*   53 */   public ConcurrentHashMap<Integer, DiplomacyData> truce = new ConcurrentHashMap<>();
/*      */   
/*   55 */   public ConcurrentHashMap<Integer, DiplomacyData> rivals = new ConcurrentHashMap<>();
/*      */   
/*   57 */   public ConcurrentHashMap<Integer, DiplomacyData> alliance = new ConcurrentHashMap<>();
/*      */ 
/*      */   
/*   60 */   public ConcurrentHashMap<Integer, DiplomacyData> nonAggressionPact = new ConcurrentHashMap<>();
/*   61 */   public ConcurrentHashMap<Integer, DiplomacyData> defensivePact = new ConcurrentHashMap<>();
/*      */ 
/*      */   
/*   64 */   public ConcurrentHashMap<Integer, DiplomacyData> guarantee = new ConcurrentHashMap<>();
/*   65 */   public ConcurrentHashMap<Integer, DiplomacyData> guaranteeByCivID = new ConcurrentHashMap<>();
/*      */   
/*   67 */   public ConcurrentHashMap<Integer, DiplomacyData> militaryAccess = new ConcurrentHashMap<>();
/*      */ 
/*      */   
/*      */   public static class DiplomacyData
/*      */   {
/*      */     public int iCivID;
/*      */     public int iTurnID;
/*      */     
/*      */     public DiplomacyData(int iCivID, int iTurnID) {
/*   76 */       this.iCivID = iCivID;
/*   77 */       this.iTurnID = iTurnID;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*   83 */   public List<Vassal> lVassals = new ArrayList<>();
/*   84 */   public int iVassalsSize = 0;
/*      */   
/*      */   public int getVassal_TributeLevel(int iVassalCivID) {
/*      */     try {
/*   88 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*   89 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*   90 */           return ((Vassal)this.lVassals.get(i)).tL;
/*      */         }
/*      */       } 
/*   93 */     } catch (Exception ex) {
/*   94 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*   97 */     return 0;
/*      */   }
/*      */   
/*      */   public void setVassal_TributeLevel(int iVassalCivID, int iLevel, int civID) {
/*  101 */     setVassal_TributeLevel(iVassalCivID, iLevel, civID, false);
/*      */   }
/*      */   
/*      */   public void setVassal_TributeLevel(int iVassalCivID, int iLevel, int civID, boolean fromMulti) {
/*      */     try {
/*  106 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  107 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  108 */           if (!fromMulti) {
/*  109 */             M_Vassal_Tribute.serializeCommand(iVassalCivID, iLevel, civID);
/*      */           }
/*      */           
/*  112 */           ((Vassal)this.lVassals.get(i)).setTribute(iLevel);
/*      */           return;
/*      */         } 
/*      */       } 
/*  116 */     } catch (Exception ex) {
/*  117 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public int getVassal_ManpowerLevel(int iVassalCivID) {
/*      */     try {
/*  123 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  124 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  125 */           return ((Vassal)this.lVassals.get(i)).mL;
/*      */         }
/*      */       } 
/*  128 */     } catch (Exception ex) {
/*  129 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  132 */     return 0;
/*      */   }
/*      */   
/*      */   public void setVassal_ManpowerLevel(int iVassalCivID, int iLevel, int civID) {
/*  136 */     setVassal_ManpowerLevel(iVassalCivID, iLevel, civID, false);
/*      */   }
/*      */   
/*      */   public void setVassal_ManpowerLevel(int iVassalCivID, int iLevel, int civID, boolean fromMulti) {
/*      */     try {
/*  141 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  142 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  143 */           if (!fromMulti) {
/*  144 */             M_Vassal_Manpower.serializeCommand(iVassalCivID, iLevel, civID);
/*      */           }
/*      */           
/*  147 */           ((Vassal)this.lVassals.get(i)).setManpower(iLevel);
/*      */           return;
/*      */         } 
/*      */       } 
/*  151 */     } catch (Exception ex) {
/*  152 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setVassal_CanDeclareWar(int iVassalCivID, boolean canDeclareWar, int civID) {
/*  157 */     setVassal_CanDeclareWar(iVassalCivID, canDeclareWar, civID, false);
/*      */   }
/*      */   
/*      */   public void setVassal_CanDeclareWar(int iVassalCivID, boolean canDeclareWar, int civID, boolean fromMulti) {
/*      */     try {
/*  162 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  163 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  164 */           if (!fromMulti) {
/*  165 */             M_Vassal_DeclareWar.serializeCommand(iVassalCivID, canDeclareWar, civID);
/*      */           }
/*      */           
/*  168 */           ((Vassal)this.lVassals.get(i)).cW = canDeclareWar;
/*      */           return;
/*      */         } 
/*      */       } 
/*  172 */     } catch (Exception ex) {
/*  173 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean getVassal_CanDeclareWar(int iVassalCivID) {
/*      */     try {
/*  179 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  180 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  181 */           return ((Vassal)this.lVassals.get(i)).cW;
/*      */         }
/*      */       } 
/*  184 */     } catch (Exception ex) {
/*  185 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  188 */     return true;
/*      */   }
/*      */   
/*      */   public boolean getVassal_TransferOil(int iVassalCivID) {
/*      */     try {
/*  192 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  193 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  194 */           return ((Vassal)this.lVassals.get(i)).tO;
/*      */         }
/*      */       } 
/*  197 */     } catch (Exception ex) {
/*  198 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  201 */     return false;
/*      */   }
/*      */   
/*      */   public void setVassal_TransferOil(int iVassalCivID, boolean transferOil, int civID) {
/*  205 */     setVassal_TransferOil(iVassalCivID, transferOil, civID, false);
/*      */   }
/*      */   
/*      */   public void setVassal_TransferOil(int iVassalCivID, boolean transferOil, int civID, boolean fromMulti) {
/*      */     try {
/*  210 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  211 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  212 */           if (!fromMulti) {
/*  213 */             M_Vassal_OilTransfer.serializeCommand(iVassalCivID, transferOil, civID);
/*      */           }
/*      */           
/*  216 */           ((Vassal)this.lVassals.get(i)).tO = transferOil;
/*      */           return;
/*      */         } 
/*      */       } 
/*  220 */     } catch (Exception ex) {
/*  221 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public float getVassal_LibertyDesire(int iVassalCivID) {
/*      */     try {
/*  226 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  227 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  228 */           return ((Vassal)this.lVassals.get(i)).lD;
/*      */         }
/*      */       } 
/*  231 */     } catch (Exception ex) {
/*  232 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  235 */     return 0.0F;
/*      */   }
/*      */   
/*      */   public void setLibertyDesire_Change(int iVassalCivID, float value) {
/*      */     try {
/*  240 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  241 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  242 */           ((Vassal)this.lVassals.get(i)).setLibertyDesire_Change(value);
/*      */           return;
/*      */         } 
/*      */       } 
/*  246 */     } catch (Exception ex) {
/*  247 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setVassal_LoadData(int iVassalCivID, int tL, int mL, boolean cW, boolean tO, float lD) {
/*      */     try {
/*  253 */       for (int i = this.iVassalsSize - 1; i >= 0; i--) {
/*  254 */         if (((Vassal)this.lVassals.get(i)).c == iVassalCivID) {
/*  255 */           ((Vassal)this.lVassals.get(i)).tL = tL;
/*  256 */           ((Vassal)this.lVassals.get(i)).mL = mL;
/*  257 */           ((Vassal)this.lVassals.get(i)).cW = cW;
/*  258 */           ((Vassal)this.lVassals.get(i)).tO = tO;
/*  259 */           ((Vassal)this.lVassals.get(i)).lD = lD;
/*      */           return;
/*      */         } 
/*      */       } 
/*  263 */     } catch (Exception ex) {
/*  264 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  236 */   public List<Diplomacy_RelationsAction> improvingRelations = new ArrayList<>();
/*  237 */   public int iImprovingRelationsSize = 0;
/*      */ 
/*      */ 
/*      */   
/*  241 */   public List<Diplomacy_RelationsAction> damagingRelations = new ArrayList<>();
/*  242 */   public int iDamagingRelationsSize = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateRelationsAfterRemoveCiv(int iCivID) {
/*      */     try {
/*  248 */       ConcurrentHashMap<Integer, Float> nRelation = new ConcurrentHashMap<>();
/*      */       
/*  250 */       for (Map.Entry<Integer, Float> entry : this.relation.entrySet()) {
/*  251 */         if (((Integer)entry.getKey()).intValue() > iCivID) {
/*  252 */           nRelation.put(Integer.valueOf(((Integer)entry.getKey()).intValue() - 1), entry.getValue()); continue;
/*      */         } 
/*  254 */         if (((Integer)entry.getKey()).intValue() == iCivID) {
/*      */           continue;
/*      */         }
/*      */         
/*  258 */         nRelation.put(entry.getKey(), entry.getValue());
/*      */       } 
/*      */ 
/*      */       
/*  262 */       this.relation = nRelation;
/*  263 */     } catch (Exception ex) {
/*  264 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateRelations_ToNeutral(int civID) {
/*      */     try {
/*  270 */       ConcurrentHashMap<Integer, Float> nRelation = new ConcurrentHashMap<>();
/*      */       
/*  272 */       for (Map.Entry<Integer, Float> entry : this.relation.entrySet()) {
/*  273 */         if (((Float)entry.getValue()).floatValue() > 0.0F) {
/*  274 */           if (((Float)entry.getValue()).floatValue() - GameValues.diplomacy.RELATIONS_CHANGE_PER_UPDATE_TO_NEUTRAL > 0.0F)
/*  275 */             nRelation.put(entry.getKey(), Float.valueOf(Math.max(0.0F, ((Float)entry.getValue()).floatValue() - GameValues.diplomacy.RELATIONS_CHANGE_PER_UPDATE_TO_NEUTRAL))); 
/*      */           continue;
/*      */         } 
/*  278 */         if (((Float)entry.getValue()).floatValue() < 0.0F) {
/*  279 */           if (DiplomacyManager.isAtWar(civID, ((Integer)entry.getKey()).intValue())) {
/*  280 */             nRelation.put(entry.getKey(), entry.getValue());
/*      */             continue;
/*      */           } 
/*  283 */           if (((Float)entry.getValue()).floatValue() + GameValues.diplomacy.RELATIONS_CHANGE_PER_UPDATE_TO_NEUTRAL < 0.0F) {
/*  284 */             nRelation.put(entry.getKey(), Float.valueOf(Math.min(0.0F, ((Float)entry.getValue()).floatValue() + GameValues.diplomacy.RELATIONS_CHANGE_PER_UPDATE_TO_NEUTRAL)));
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  290 */       this.relation = nRelation;
/*  291 */     } catch (Exception ex) {
/*  292 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateRelation(int theCivID, int withCivID, float nRelation) {
/*      */     try {
/*  298 */       if (!DiplomacyManager.isAtWar(theCivID, withCivID)) {
/*  299 */         this.relation.put(Integer.valueOf(withCivID), Float.valueOf(Math.min(GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, Math.max(GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, getRelation(withCivID) + nRelation))));
/*      */       }
/*  301 */     } catch (Exception ex) {
/*  302 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setRelation(int theCivID, int withCivID, float nRelation) {
/*      */     try {
/*  308 */       if (!DiplomacyManager.isAtWar(theCivID, withCivID)) {
/*  309 */         this.relation.put(Integer.valueOf(withCivID), Float.valueOf(Math.min(GameValues.diplomacy.DIPLOMACY_RELATIONS_MAX, Math.max(GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN, nRelation))));
/*      */       }
/*  311 */     } catch (Exception ex) {
/*  312 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setRelation_Load(int iCivID, float nRelation) {
/*      */     try {
/*  318 */       this.relation.put(Integer.valueOf(iCivID), Float.valueOf(nRelation));
/*  319 */     } catch (Exception ex) {
/*  320 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void setRelation_War(int iCivID, float nRelation) {
/*      */     try {
/*  326 */       this.relation.put(Integer.valueOf(iCivID), Float.valueOf(nRelation));
/*  327 */     } catch (Exception ex) {
/*  328 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  332 */       addAtWar(iCivID);
/*  333 */     } catch (Exception ex) {
/*  334 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final float getRelation(int iCivID) {
/*      */     try {
/*  340 */       if (this.relation.containsKey(Integer.valueOf(iCivID))) {
/*  341 */         return ((Float)this.relation.get(Integer.valueOf(iCivID))).floatValue();
/*      */       }
/*  343 */     } catch (Exception ex) {
/*  344 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  347 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setRelation_Peace(int iCivID, float nRelation, String warKey) {
/*      */     try {
/*  354 */       this.relation.put(Integer.valueOf(iCivID), Float.valueOf(nRelation));
/*  355 */     } catch (Exception ex) {
/*  356 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  360 */       removeAtWar(iCivID);
/*  361 */     } catch (Exception ex) {
/*  362 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  366 */       removeWar(warKey, iCivID);
/*  367 */     } catch (Exception ex) {
/*  368 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  371 */     if (!isAtWar() && !M_Players.isPlayer(iCivID)) {
/*  372 */       Game.getCiv(iCivID).updateMilitaryLevel(1);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateImproveRelations(int iFromCivID) {
/*  379 */     for (int i = this.iImprovingRelationsSize - 1; i >= 0; i--) {
/*      */       try {
/*  381 */         if (((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iTurnID <= Game_Calendar.TURN_ID) {
/*  382 */           if (DiplomacyManager.isAtWar(iFromCivID, ((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID) || Game.getCiv(((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID).getNumOfProvinces() <= 0) {
/*  383 */             removeImproveRelations(((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID);
/*      */           } else {
/*      */             
/*  386 */             float fRelationsUpdate = DiplomacyManager.getRelationImprove(iFromCivID, ((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID);
/*      */             
/*  388 */             updateRelation(iFromCivID, ((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID, fRelationsUpdate);
/*  389 */             (Game.getCiv(((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID)).diplomacy.updateRelation(((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID, iFromCivID, fRelationsUpdate);
/*  390 */             ((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iTurnID = Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_TIME;
/*      */             
/*  392 */             if ((Game.getCiv(((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID)).diplomacy.getRelation(iFromCivID) > GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX) {
/*  393 */               if (iFromCivID == Game.player.iCivID) {
/*  394 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.RELATIONS_COMPLETED, Game.lang.get("ImprovingRelationsCompleted"), Images.relationsUp, Game_Calendar.TURN_ID, Notification.Notification_BG.GREEN, ((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID));
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  403 */               this.improvingRelations.remove(i);
/*  404 */               this.iImprovingRelationsSize = this.improvingRelations.size();
/*      */             } 
/*      */           } 
/*      */         }
/*  408 */       } catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addImproveRelations_Load(int iCivID, int turnID) {
/*  415 */     this.improvingRelations.add(new Diplomacy_RelationsAction(iCivID, turnID));
/*      */   }
/*      */   
/*      */   public final boolean addImproveRelations(int iFromCivID, int iCivID) {
/*  419 */     return addImproveRelations(iFromCivID, iCivID, false);
/*      */   }
/*      */   
/*      */   public final boolean addImproveRelations(int iFromCivID, int iCivID, boolean fromMulti) {
/*  423 */     if (DiplomacyManager.isAtWar(iFromCivID, iCivID)) {
/*  424 */       return false;
/*      */     }
/*      */     
/*  427 */     if ((Game.getCiv(iFromCivID)).diplomacy.isRival(iCivID) || (Game.getCiv(iCivID)).diplomacy.isRival(iFromCivID)) {
/*  428 */       return false;
/*      */     }
/*      */     
/*  431 */     if ((Game.getCiv(iCivID)).diplomacy.getRelation(iFromCivID) >= GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_MAX) {
/*  432 */       return false;
/*      */     }
/*      */     
/*  435 */     if (!fromMulti) {
/*  436 */       if (SteamMultiManager.isHost()) {
/*  437 */         M_ImproveRelations.diplomacyData.add(new M_DiplomacyData2(iFromCivID, iCivID));
/*      */       } else {
/*      */         
/*  440 */         M_ImproveRelations.requestCommand(iFromCivID, iCivID);
/*  441 */         return true;
/*      */       } 
/*      */     }
/*      */     
/*  445 */     for (int i = this.iImprovingRelationsSize - 1; i >= 0; i--) {
/*  446 */       if (((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID == iCivID) {
/*  447 */         return false;
/*      */       }
/*      */     } 
/*      */     
/*  451 */     this.improvingRelations.add(new Diplomacy_RelationsAction(iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_TIME));
/*  452 */     this.iImprovingRelationsSize = this.improvingRelations.size();
/*      */     
/*  454 */     removeDamageRelations(iCivID);
/*      */     
/*  456 */     if (iCivID == Game.player.iCivID) {
/*  457 */       if (GameValues.notifications.RELATIONS_FROM_AS_NOTIFICATION) {
/*  458 */         Game.player.addNotification(new Notification(Notification.Notification_Type.RELATIONS_IMPROVING, Game.getCiv(iFromCivID).getCivName() + ": " + Game.lang.get("ImprovingRelations"), Images.relationsUp, Game_Calendar.TURN_ID, Notification.Notification_BG.GREEN, iFromCivID));
/*      */       } else {
/*      */         
/*  461 */         Game.player.addMessage((PMessage)new PMessageImprovingRelations(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_RELATIONS_DAYS));
/*      */       } 
/*      */     }
/*      */     
/*  465 */     return true;
/*      */   }
/*      */   
/*      */   public final void removeImproveRelations(int iCivID) {
/*      */     try {
/*  470 */       for (int i = this.iImprovingRelationsSize - 1; i >= 0; i--) {
/*  471 */         if (((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID == iCivID) {
/*  472 */           this.improvingRelations.remove(i);
/*  473 */           this.iImprovingRelationsSize = this.improvingRelations.size();
/*      */           return;
/*      */         } 
/*      */       } 
/*  477 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void clearImproveRelations() {
/*  483 */     this.improvingRelations.clear();
/*  484 */     this.iImprovingRelationsSize = 0;
/*      */   }
/*      */   
/*      */   public final void clearImproveRelations_AI(int civID) {
/*      */     try {
/*  489 */       for (int i = this.iImprovingRelationsSize - 1; i >= 0; i--) {
/*  490 */         if (!(Game.getCiv(civID)).aiCivDiplomacy.isPreparingForAllianceWithCivID(((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID)) {
/*  491 */           this.improvingRelations.remove(i);
/*      */         }
/*      */       } 
/*  494 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/*  498 */     this.iImprovingRelationsSize = this.improvingRelations.size();
/*      */   }
/*      */   
/*      */   public final boolean isImprovingRelations(int iCivID) {
/*      */     try {
/*  503 */       for (int i = this.iImprovingRelationsSize - 1; i >= 0; i--) {
/*  504 */         if (((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID == iCivID) {
/*  505 */           return true;
/*      */         }
/*      */       } 
/*  508 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/*  512 */     return false;
/*      */   }
/*      */   
/*      */   public final float getImprovingRelations_Perc(int iCivID) {
/*  516 */     for (int i = this.iImprovingRelationsSize - 1; i >= 0; i--) {
/*  517 */       if (((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iCivID == iCivID) {
/*  518 */         if (((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iTurnID - Game_Calendar.TURN_ID == GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_TIME) {
/*  519 */           return 99.9F;
/*      */         }
/*      */         
/*  522 */         return (((Diplomacy_RelationsAction)this.improvingRelations.get(i)).iTurnID - Game_Calendar.TURN_ID) / GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_TIME * 100.0F;
/*      */       } 
/*      */     } 
/*      */     
/*  526 */     return -1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateDamageRelations(int iFromCivID) {
/*  532 */     for (int i = this.iDamagingRelationsSize - 1; i >= 0; i--) {
/*      */       try {
/*  534 */         if (((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iTurnID <= Game_Calendar.TURN_ID) {
/*  535 */           if (DiplomacyManager.isAtWar(iFromCivID, ((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID) || Game.getCiv(((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID).getNumOfProvinces() <= 0) {
/*  536 */             removeDamageRelations(((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID);
/*      */           } else {
/*      */             
/*  539 */             float fRelationsUpdate = DiplomacyManager.getRelationDamage(iFromCivID, ((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID);
/*      */             
/*  541 */             updateRelation(iFromCivID, ((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID, fRelationsUpdate);
/*  542 */             (Game.getCiv(((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID)).diplomacy.updateRelation(((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID, iFromCivID, fRelationsUpdate);
/*  543 */             ((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iTurnID = Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_TIME;
/*      */             
/*  545 */             if ((Game.getCiv(((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID)).diplomacy.getRelation(iFromCivID) < GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/*  546 */               if (iFromCivID == Game.player.iCivID) {
/*  547 */                 Game.player.addNotification(new Notification(Notification.Notification_Type.RELATIONS_COMPLETED, Game.lang.get("DamagingRelationsCompleted"), Images.relationsDown, Game_Calendar.TURN_ID, Notification.Notification_BG.GREEN, ((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID));
/*      */               }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  556 */               this.damagingRelations.remove(i);
/*  557 */               this.iDamagingRelationsSize = this.damagingRelations.size();
/*      */             } 
/*      */           } 
/*      */         }
/*  561 */       } catch (Exception exception) {}
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addDamageRelations_Load(int iCivID, int turnID) {
/*  568 */     this.damagingRelations.add(new Diplomacy_RelationsAction(iCivID, turnID));
/*      */   }
/*      */   
/*      */   public final boolean addDamageRelations(int iFromCivID, int iCivID) {
/*  572 */     return addDamageRelations(iFromCivID, iCivID, false);
/*      */   }
/*      */   
/*      */   public final boolean addDamageRelations(int iFromCivID, int iCivID, boolean fromMulti) {
/*  576 */     if (DiplomacyManager.isAtWar(iFromCivID, iCivID)) {
/*  577 */       return false;
/*      */     }
/*      */     
/*  580 */     if ((Game.getCiv(iCivID)).diplomacy.getRelation(iFromCivID) <= GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_MAX) {
/*  581 */       return false;
/*      */     }
/*      */     
/*  584 */     for (int i = this.iDamagingRelationsSize - 1; i >= 0; i--) {
/*  585 */       if (((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID == iCivID) {
/*  586 */         return false;
/*      */       }
/*      */     } 
/*      */     
/*  590 */     if (!fromMulti) {
/*  591 */       if (SteamMultiManager.isHost()) {
/*  592 */         M_DamageRelations.diplomacyData.add(new M_DiplomacyData2(iFromCivID, iCivID));
/*      */       } else {
/*      */         
/*  595 */         M_DamageRelations.requestCommand(iFromCivID, iCivID);
/*  596 */         return true;
/*      */       } 
/*      */     }
/*      */     
/*  600 */     this.damagingRelations.add(new Diplomacy_RelationsAction(iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_TIME));
/*  601 */     this.iDamagingRelationsSize = this.damagingRelations.size();
/*      */     
/*  603 */     removeImproveRelations(iCivID);
/*      */     
/*  605 */     if (iCivID == Game.player.iCivID) {
/*  606 */       if (GameValues.notifications.RELATIONS_FROM_AS_NOTIFICATION) {
/*  607 */         Game.player.addNotification(new Notification(Notification.Notification_Type.RELATIONS_DAMAGING, Game.getCiv(iFromCivID).getCivName() + ": " + Game.lang.get("DamagingRelations"), Images.relationsDown, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, iFromCivID));
/*      */       } else {
/*      */         
/*  610 */         Game.player.addMessage((PMessage)new PMessageDamagingRelations(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_RELATIONS_DAYS));
/*      */       } 
/*      */     }
/*      */     
/*  614 */     return true;
/*      */   }
/*      */   
/*      */   public final void removeDamageRelations(int iCivID) {
/*  618 */     for (int i = this.iDamagingRelationsSize - 1; i >= 0; i--) {
/*  619 */       if (((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID == iCivID) {
/*  620 */         this.damagingRelations.remove(i);
/*  621 */         this.iDamagingRelationsSize = this.damagingRelations.size();
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void clearDamageRelations() {
/*  628 */     this.damagingRelations.clear();
/*  629 */     this.iDamagingRelationsSize = 0;
/*      */   }
/*      */   
/*      */   public final void clearDamageRelations_AI(int civID) {
/*      */     try {
/*  634 */       for (int i = this.iDamagingRelationsSize - 1; i >= 0; i--) {
/*  635 */         if (!(Game.getCiv(civID)).aiCivDiplomacy.isPreparingForWarWithCivID(((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID)) {
/*  636 */           this.damagingRelations.remove(i);
/*      */         }
/*      */       } 
/*  639 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/*  643 */     this.iDamagingRelationsSize = this.damagingRelations.size();
/*      */   }
/*      */   
/*      */   public final boolean isDamagingRelations(int iCivID) {
/*      */     try {
/*  648 */       for (int i = this.iDamagingRelationsSize - 1; i >= 0; i--) {
/*  649 */         if (((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID == iCivID) {
/*  650 */           return true;
/*      */         }
/*      */       } 
/*  653 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */     
/*  657 */     return false;
/*      */   }
/*      */   
/*      */   public final float getDamagingRelations_Perc(int iCivID) {
/*  661 */     for (int i = this.iDamagingRelationsSize - 1; i >= 0; i--) {
/*  662 */       if (((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iCivID == iCivID) {
/*  663 */         if (((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iTurnID - Game_Calendar.TURN_ID == GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_TIME) {
/*  664 */           return 99.9F;
/*      */         }
/*      */         
/*  667 */         return (((Diplomacy_RelationsAction)this.damagingRelations.get(i)).iTurnID - Game_Calendar.TURN_ID) / GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_TIME * 100.0F;
/*      */       } 
/*      */     } 
/*      */     
/*  671 */     return -1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addAtWar(int iCivID) {
/*  677 */     for (int i = this.iAtWarSize - 1; i >= 0; i--) {
/*  678 */       if (((Integer)this.atWar.get(i)).intValue() == iCivID) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/*  683 */     this.atWar.add(Integer.valueOf(iCivID));
/*  684 */     this.iAtWarSize = this.atWar.size();
/*      */   }
/*      */   
/*      */   public final void removeAtWar(int iCivID) {
/*  688 */     for (int i = this.iAtWarSize - 1; i >= 0; i--) {
/*  689 */       if (((Integer)this.atWar.get(i)).intValue() == iCivID) {
/*  690 */         this.atWar.remove(i);
/*  691 */         this.iAtWarSize = this.atWar.size();
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addWar(String key, int civID) {
/*  700 */     if (!M_Players.isPlayer(civID)) {
/*  701 */       Game.getCiv(civID).updateMilitaryLevel(Math.max(GameValues.war.AI_AT_WAR_MIN_MILITARY_LEVEL, Game.getCiv(civID).getMilitaryLevel()));
/*      */       
/*  703 */       if (GameValues.notifications.NOTIFICATION_NEIGHBOR_OR_RIVAL_IS_AT_WAR && (
/*  704 */         (Game.getCiv(Game.player.iCivID)).civNeighbors.isNeighbor(civID) || (Game.getCiv(Game.player.iCivID)).diplomacy.isRival(civID))) {
/*  705 */         Game.player.addNotification(new Notification(Notification.Notification_Type.NEIGHBOR_OR_RIVAL_AT_WAR, Game.getCiv(civID).getCivName() + ": " + Game.lang.get("IaAtWar"), Images.war, Game_Calendar.TURN_ID, Notification.Notification_BG.NEUTRAL_BG, civID));
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*  710 */     for (int i = 0; i < this.iWarsSize; i++) {
/*  711 */       if (((String)this.lWars.get(i)).equals(key)) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/*  716 */     this.lWars.add(key);
/*  717 */     this.iWarsSize = this.lWars.size();
/*      */   }
/*      */   
/*      */   public final void removeWar(String key, int civID) {
/*  721 */     for (int i = 0; i < this.iWarsSize; i++) {
/*  722 */       if (((String)this.lWars.get(i)).equals(key)) {
/*  723 */         this.lWars.remove(i);
/*  724 */         this.iWarsSize = this.lWars.size();
/*      */         
/*  726 */         if (this.iWarsSize == 0) {
/*  727 */           Game.getCiv(civID).setWarPlayDefensiveUntilTurnID(0);
/*      */         }
/*      */         return;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final String getWarKey(int iCivA, int iCivB) {
/*      */     try {
/*  738 */       for (int i = 0; i < this.iWarsSize; i++) {
/*  739 */         if (((War)WarManager.lWars.get(this.lWars.get(i))).isAggressor(iCivA) && ((War)WarManager.lWars.get(this.lWars.get(i))).isDefender(iCivB)) {
/*  740 */           return this.lWars.get(i);
/*      */         }
/*  742 */         if (((War)WarManager.lWars.get(this.lWars.get(i))).isAggressor(iCivB) && ((War)WarManager.lWars.get(this.lWars.get(i))).isDefender(iCivA)) {
/*  743 */           return this.lWars.get(i);
/*      */         }
/*      */       } 
/*  746 */     } catch (Exception ex) {
/*  747 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  750 */     return null;
/*      */   }
/*      */   
/*      */   public boolean isAtWar() {
/*  754 */     return (this.iAtWarSize > 0);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateTruceAfterRemoveCiv(int iCivID) {
/*      */     try {
/*  761 */       ConcurrentHashMap<Integer, DiplomacyData> nList = new ConcurrentHashMap<>();
/*      */       
/*  763 */       for (Map.Entry<Integer, DiplomacyData> entry : this.truce.entrySet()) {
/*  764 */         if (((Integer)entry.getKey()).intValue() > iCivID) {
/*  765 */           nList.put(Integer.valueOf(((Integer)entry.getKey()).intValue() - 1), new DiplomacyData(((DiplomacyData)entry.getValue()).iCivID - 1, ((DiplomacyData)entry.getValue()).iTurnID)); continue;
/*      */         } 
/*  767 */         if (((Integer)entry.getKey()).intValue() == iCivID) {
/*      */           continue;
/*      */         }
/*      */         
/*  771 */         nList.put(entry.getKey(), entry.getValue());
/*      */       } 
/*      */ 
/*      */       
/*  775 */       this.truce = nList;
/*  776 */     } catch (Exception ex) {
/*  777 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addTruce(int iCivID, int iTurnID) {
/*  782 */     if (!this.truce.containsKey(Integer.valueOf(iCivID))) {
/*  783 */       this.truce.put(Integer.valueOf(iCivID), new DiplomacyData(iCivID, iTurnID));
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean haveTruce(int iCivID) {
/*  788 */     return this.truce.containsKey(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public final void updateTruces(int civID) {
/*      */     try {
/*  793 */       if (this.truce.size() > 0) {
/*  794 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.truce.entrySet().iterator();
/*      */ 
/*      */         
/*  797 */         while (it.hasNext()) {
/*  798 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/*  800 */           if (tData.iTurnID < Game_Calendar.TURN_ID) {
/*  801 */             if (tData.iCivID == Game.player.iCivID) {
/*  802 */               Game.player.addMessage((PMessage)new PMessageTruceExpired(civID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*  803 */             } else if (civID == Game.player.iCivID) {
/*  804 */               Game.player.addMessage((PMessage)new PMessageTruceExpired(tData.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             } 
/*      */             
/*  807 */             (Game.getCiv(tData.iCivID)).diplomacy.removeTruce(civID);
/*  808 */             it.remove();
/*      */           } 
/*      */         } 
/*      */       } 
/*  812 */     } catch (Exception ex) {
/*  813 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void removeTruce(int iCivID) {
/*  818 */     this.truce.remove(Integer.valueOf(iCivID));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateDefensivePactAfterRemoveCiv(int iCivID) {
/*      */     try {
/*  825 */       ConcurrentHashMap<Integer, DiplomacyData> nList = new ConcurrentHashMap<>();
/*      */       
/*  827 */       for (Map.Entry<Integer, DiplomacyData> entry : this.defensivePact.entrySet()) {
/*      */ 
/*      */ 
/*      */         
/*  831 */         if (((Integer)entry.getKey()).intValue() > iCivID) {
/*  832 */           nList.put(Integer.valueOf(((Integer)entry.getKey()).intValue() - 1), new DiplomacyData(((DiplomacyData)entry.getValue()).iCivID - 1, ((DiplomacyData)entry.getValue()).iTurnID)); continue;
/*      */         } 
/*  834 */         if (((Integer)entry.getKey()).intValue() == iCivID) {
/*      */           continue;
/*      */         }
/*  837 */         nList.put(entry.getKey(), entry.getValue());
/*      */       } 
/*      */ 
/*      */       
/*  841 */       this.defensivePact = nList;
/*  842 */     } catch (Exception ex) {
/*  843 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addDefensivePact(int iCivID, int iTurnID) {
/*  848 */     if (!this.defensivePact.containsKey(Integer.valueOf(iCivID))) {
/*  849 */       this.defensivePact.put(Integer.valueOf(iCivID), new DiplomacyData(iCivID, iTurnID));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void removeDefensivePact(int iCivID) {
/*  854 */     this.defensivePact.remove(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public boolean haveDefensivePact(int iCivID) {
/*  858 */     return this.defensivePact.containsKey(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public final void updateDefensivePact(int civID) {
/*      */     try {
/*  863 */       if (this.defensivePact.size() > 0) {
/*  864 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.defensivePact.entrySet().iterator();
/*      */ 
/*      */         
/*  867 */         while (it.hasNext()) {
/*  868 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/*  870 */           if (tData.iTurnID < Game_Calendar.TURN_ID) {
/*  871 */             if (tData.iCivID == Game.player.iCivID) {
/*  872 */               Game.player.addMessage((PMessage)new PMessageDefensivePactExpired(civID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*  873 */             } else if (civID == Game.player.iCivID) {
/*  874 */               Game.player.addMessage((PMessage)new PMessageDefensivePactExpired(tData.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             } 
/*      */             
/*  877 */             (Game.getCiv(tData.iCivID)).diplomacy.removeDefensivePact(civID);
/*  878 */             it.remove();
/*      */           } 
/*      */         } 
/*      */       } 
/*  882 */     } catch (Exception ex) {
/*  883 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateNonAggressionPactAfterRemoveCiv(int iCivID) {
/*      */     try {
/*  891 */       ConcurrentHashMap<Integer, DiplomacyData> nList = new ConcurrentHashMap<>();
/*      */       
/*  893 */       for (Map.Entry<Integer, DiplomacyData> entry : this.nonAggressionPact.entrySet()) {
/*  894 */         if (((Integer)entry.getKey()).intValue() > iCivID) {
/*  895 */           nList.put(Integer.valueOf(((Integer)entry.getKey()).intValue() - 1), new DiplomacyData(((DiplomacyData)entry.getValue()).iCivID - 1, ((DiplomacyData)entry.getValue()).iTurnID)); continue;
/*      */         } 
/*  897 */         if (((Integer)entry.getKey()).intValue() == iCivID) {
/*      */           continue;
/*      */         }
/*  900 */         nList.put(entry.getKey(), entry.getValue());
/*      */       } 
/*      */ 
/*      */       
/*  904 */       this.nonAggressionPact = nList;
/*  905 */     } catch (Exception ex) {
/*  906 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addNonAggressionPact(int iCivID, int iTurnID) {
/*  911 */     if (!this.nonAggressionPact.containsKey(Integer.valueOf(iCivID))) {
/*  912 */       this.nonAggressionPact.put(Integer.valueOf(iCivID), new DiplomacyData(iCivID, iTurnID));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void removeNonAggressionPact(int iCivID) {
/*  917 */     this.nonAggressionPact.remove(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public boolean haveNonAggressionPact(int iCivID) {
/*  921 */     return this.nonAggressionPact.containsKey(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public final void updateNonAggressionPact(int civID) {
/*      */     try {
/*  926 */       if (this.nonAggressionPact.size() > 0) {
/*  927 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.nonAggressionPact.entrySet().iterator();
/*      */ 
/*      */         
/*  930 */         while (it.hasNext()) {
/*  931 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/*  933 */           if (tData.iTurnID < Game_Calendar.TURN_ID) {
/*  934 */             if (tData.iCivID == Game.player.iCivID) {
/*  935 */               Game.player.addMessage((PMessage)new PMessageNonAggressionPactExpired(civID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*  936 */             } else if (civID == Game.player.iCivID) {
/*  937 */               Game.player.addMessage((PMessage)new PMessageNonAggressionPactExpired(tData.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             } 
/*      */             
/*  940 */             (Game.getCiv(tData.iCivID)).diplomacy.removeNonAggressionPact(civID);
/*  941 */             it.remove();
/*      */           } 
/*      */         } 
/*      */       } 
/*  945 */     } catch (Exception ex) {
/*  946 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateGuaranteeAfterRemoveCiv(int iCivID) {
/*      */     try {
/*  954 */       ConcurrentHashMap<Integer, DiplomacyData> nList = new ConcurrentHashMap<>();
/*      */       
/*  956 */       for (Map.Entry<Integer, DiplomacyData> entry : this.guarantee.entrySet()) {
/*  957 */         if (((Integer)entry.getKey()).intValue() > iCivID) {
/*  958 */           nList.put(Integer.valueOf(((Integer)entry.getKey()).intValue() - 1), new DiplomacyData(((DiplomacyData)entry.getValue()).iCivID - 1, ((DiplomacyData)entry.getValue()).iTurnID)); continue;
/*      */         } 
/*  960 */         if (((Integer)entry.getKey()).intValue() == iCivID) {
/*      */           continue;
/*      */         }
/*  963 */         nList.put(entry.getKey(), entry.getValue());
/*      */       } 
/*      */ 
/*      */       
/*  967 */       this.guarantee = nList;
/*  968 */     } catch (Exception ex) {
/*  969 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addGuarantee(int iCivID, int iTurnID) {
/*  974 */     if (!this.guarantee.containsKey(Integer.valueOf(iCivID))) {
/*  975 */       this.guarantee.put(Integer.valueOf(iCivID), new DiplomacyData(iCivID, iTurnID));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void removeGuarantee(int iCivID) {
/*  980 */     this.guarantee.remove(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public boolean haveGuarantee(int iCivID) {
/*  984 */     return this.guarantee.containsKey(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public final void updateGuarantee(int civID) {
/*      */     try {
/*  989 */       if (this.guarantee.size() > 0) {
/*  990 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.guarantee.entrySet().iterator();
/*      */ 
/*      */         
/*  993 */         while (it.hasNext()) {
/*  994 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/*  996 */           if (tData.iTurnID < Game_Calendar.TURN_ID) {
/*  997 */             if (tData.iCivID == Game.player.iCivID) {
/*  998 */               Game.player.addMessage((PMessage)new PMessageGuaranteeExpired_OurInd(civID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*  999 */             } else if (civID == Game.player.iCivID) {
/* 1000 */               Game.player.addMessage((PMessage)new PMessageGuaranteeExpired_We(tData.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             } 
/*      */             
/* 1003 */             (Game.getCiv(tData.iCivID)).diplomacy.removeGuaranteeByCivID(civID);
/* 1004 */             it.remove();
/*      */           } 
/*      */         } 
/*      */       } 
/* 1008 */     } catch (Exception ex) {
/* 1009 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateGuaranteeByCivIDAfterRemoveCiv(int iCivID) {
/*      */     try {
/* 1017 */       ConcurrentHashMap<Integer, DiplomacyData> nList = new ConcurrentHashMap<>();
/*      */       
/* 1019 */       for (Map.Entry<Integer, DiplomacyData> entry : this.guaranteeByCivID.entrySet()) {
/* 1020 */         if (((Integer)entry.getKey()).intValue() > iCivID) {
/* 1021 */           nList.put(Integer.valueOf(((Integer)entry.getKey()).intValue() - 1), new DiplomacyData(((DiplomacyData)entry.getValue()).iCivID - 1, ((DiplomacyData)entry.getValue()).iTurnID)); continue;
/*      */         } 
/* 1023 */         if (((Integer)entry.getKey()).intValue() == iCivID) {
/*      */           continue;
/*      */         }
/* 1026 */         nList.put(entry.getKey(), entry.getValue());
/*      */       } 
/*      */ 
/*      */       
/* 1030 */       this.guaranteeByCivID = nList;
/* 1031 */     } catch (Exception ex) {
/* 1032 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addGuaranteeByCivID(int iCivID, int iTurnID) {
/* 1037 */     if (!this.guaranteeByCivID.containsKey(Integer.valueOf(iCivID))) {
/* 1038 */       this.guaranteeByCivID.put(Integer.valueOf(iCivID), new DiplomacyData(iCivID, iTurnID));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void removeGuaranteeByCivID(int iCivID) {
/* 1043 */     this.guaranteeByCivID.remove(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public boolean haveGuaranteeByCivID(int iCivID) {
/* 1047 */     return this.guaranteeByCivID.containsKey(Integer.valueOf(iCivID));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateGuaranteeByCivID() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateAllianceAfterRemoveCiv(int iCivID) {
/*      */     try {
/* 1064 */       ConcurrentHashMap<Integer, DiplomacyData> nList = new ConcurrentHashMap<>();
/*      */       
/* 1066 */       for (Map.Entry<Integer, DiplomacyData> entry : this.alliance.entrySet()) {
/*      */ 
/*      */ 
/*      */         
/* 1070 */         if (((Integer)entry.getKey()).intValue() > iCivID) {
/* 1071 */           nList.put(Integer.valueOf(((Integer)entry.getKey()).intValue() - 1), new DiplomacyData(((DiplomacyData)entry.getValue()).iCivID - 1, ((DiplomacyData)entry.getValue()).iTurnID)); continue;
/*      */         } 
/* 1073 */         if (((Integer)entry.getKey()).intValue() == iCivID) {
/*      */           continue;
/*      */         }
/* 1076 */         nList.put(entry.getKey(), entry.getValue());
/*      */       } 
/*      */ 
/*      */       
/* 1080 */       this.alliance = nList;
/* 1081 */     } catch (Exception ex) {
/* 1082 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addAlliance(int iCivID, int iTurnID) {
/* 1087 */     if (!this.alliance.containsKey(Integer.valueOf(iCivID))) {
/* 1088 */       this.alliance.put(Integer.valueOf(iCivID), new DiplomacyData(iCivID, iTurnID));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void removeAlliance(int iCivID) {
/* 1093 */     this.alliance.remove(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public boolean haveAlliance(int iCivID) {
/* 1097 */     return this.alliance.containsKey(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public final void updateAlliance(int civID) {
/*      */     try {
/* 1102 */       if (this.alliance.size() > 0) {
/* 1103 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.alliance.entrySet().iterator();
/*      */ 
/*      */         
/* 1106 */         while (it.hasNext()) {
/* 1107 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/* 1109 */           if (tData.iTurnID < Game_Calendar.TURN_ID || Game.getCiv(tData.iCivID).getNumOfProvinces() <= 0 || Game.getCiv(civID).getNumOfProvinces() <= 0) {
/* 1110 */             int updateFog = -1;
/*      */             
/* 1112 */             if (tData.iCivID == Game.player.iCivID) {
/* 1113 */               Game.player.addMessage((PMessage)new PMessageAllianceExpired(civID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/* 1114 */               Game.player.addNotification(new Notification(Notification.Notification_Type.ALLIANCE_EXPIRED, Game.getCiv(civID).getCivName() + ": " + Game.lang.get("AllianceExpired"), Images.alliance, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, civID));
/* 1115 */               updateFog = civID;
/*      */               
/* 1117 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("AllianceExpired"), Game.getCiv(civID).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/* 1118 */               InGame_Info.imgID = Images.infoDiplomacy;
/*      */             }
/* 1120 */             else if (civID == Game.player.iCivID) {
/* 1121 */               Game.player.addMessage((PMessage)new PMessageAllianceExpired(tData.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/* 1122 */               Game.player.addNotification(new Notification(Notification.Notification_Type.ALLIANCE_EXPIRED, Game.getCiv(tData.iCivID).getCivName() + ": " + Game.lang.get("AllianceExpired"), Images.alliance, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, tData.iCivID));
/* 1123 */               updateFog = tData.iCivID;
/*      */               
/* 1125 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("AllianceExpired"), Game.getCiv(tData.iCivID).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/* 1126 */               InGame_Info.imgID = Images.infoDiplomacy;
/*      */             } 
/*      */             
/* 1129 */             (Game.getCiv(tData.iCivID)).diplomacy.removeAlliance(civID);
/* 1130 */             it.remove();
/*      */             
/* 1132 */             if (updateFog > 0) {
/* 1133 */               Game.getCiv(updateFog).updateArmyImgID();
/* 1134 */               Game.player.fog.updateFogOfWar_Civ(updateFog);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/* 1139 */     } catch (Exception ex) {
/* 1140 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void updateAlliance_ConqueredProvinces(int civID) {
/*      */     try {
/* 1146 */       if (this.alliance.size() > 0) {
/* 1147 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.alliance.entrySet().iterator();
/*      */ 
/*      */         
/* 1150 */         while (it.hasNext()) {
/* 1151 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/* 1153 */           if (Game.getCiv(tData.iCivID).getNumOfProvinces() <= 0 || Game.getCiv(civID).getNumOfProvinces() <= 0) {
/* 1154 */             int updateFog = -1;
/*      */             
/* 1156 */             if (tData.iCivID == Game.player.iCivID) {
/* 1157 */               Game.player.addMessage((PMessage)new PMessageAllianceExpired(civID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/* 1158 */               Game.player.addNotification(new Notification(Notification.Notification_Type.ALLIANCE_EXPIRED, Game.getCiv(civID).getCivName() + ": " + Game.lang.get("AllianceExpired"), Images.alliance, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, civID));
/* 1159 */               updateFog = civID;
/*      */               
/* 1161 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("AllianceExpired"), Game.getCiv(civID).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/* 1162 */               InGame_Info.imgID = Images.infoDiplomacy;
/*      */             }
/* 1164 */             else if (civID == Game.player.iCivID) {
/* 1165 */               Game.player.addMessage((PMessage)new PMessageAllianceExpired(tData.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/* 1166 */               Game.player.addNotification(new Notification(Notification.Notification_Type.ALLIANCE_EXPIRED, Game.getCiv(tData.iCivID).getCivName() + ": " + Game.lang.get("AllianceExpired"), Images.alliance, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, tData.iCivID));
/* 1167 */               updateFog = tData.iCivID;
/*      */               
/* 1169 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("AllianceExpired"), Game.getCiv(tData.iCivID).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/* 1170 */               InGame_Info.imgID = Images.infoDiplomacy;
/*      */             } 
/*      */             
/* 1173 */             (Game.getCiv(tData.iCivID)).diplomacy.removeAlliance(civID);
/* 1174 */             it.remove();
/*      */             
/* 1176 */             if (updateFog > 0) {
/* 1177 */               Game.getCiv(updateFog).updateArmyImgID();
/* 1178 */               Game.player.fog.updateFogOfWar_Civ(updateFog);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/* 1183 */     } catch (Exception ex) {
/* 1184 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateMilitaryAccessAfterRemoveCiv(int iCivID) {
/*      */     try {
/* 1192 */       ConcurrentHashMap<Integer, DiplomacyData> nList = new ConcurrentHashMap<>();
/*      */       
/* 1194 */       for (Map.Entry<Integer, DiplomacyData> entry : this.militaryAccess.entrySet()) {
/* 1195 */         if (((Integer)entry.getKey()).intValue() > iCivID) {
/* 1196 */           nList.put(Integer.valueOf(((Integer)entry.getKey()).intValue() - 1), new DiplomacyData(((DiplomacyData)entry.getValue()).iCivID - 1, ((DiplomacyData)entry.getValue()).iTurnID)); continue;
/*      */         } 
/* 1198 */         if (((Integer)entry.getKey()).intValue() == iCivID) {
/*      */           continue;
/*      */         }
/* 1201 */         nList.put(entry.getKey(), entry.getValue());
/*      */       } 
/*      */ 
/*      */       
/* 1205 */       this.militaryAccess = nList;
/* 1206 */     } catch (Exception ex) {
/* 1207 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void addMilitaryAccess(int iCivID, int iTurnID) {
/* 1212 */     if (!this.militaryAccess.containsKey(Integer.valueOf(iCivID))) {
/* 1213 */       this.militaryAccess.put(Integer.valueOf(iCivID), new DiplomacyData(iCivID, iTurnID));
/*      */     }
/*      */   }
/*      */   
/*      */   public final void removeMilitaryAccess(int iCivID) {
/* 1218 */     this.militaryAccess.remove(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public boolean haveMilitaryAccess(int iCivID) {
/* 1222 */     return this.militaryAccess.containsKey(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public final void updateMilitaryAccess(int civID) {
/*      */     try {
/* 1227 */       if (this.militaryAccess.size() > 0) {
/* 1228 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.militaryAccess.entrySet().iterator();
/*      */ 
/*      */         
/* 1231 */         while (it.hasNext()) {
/* 1232 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/* 1234 */           if (tData.iTurnID < Game_Calendar.TURN_ID) {
/* 1235 */             if (civID == Game.player.iCivID) {
/* 1236 */               Game.player.addMessage((PMessage)new PMessageMilitaryAccessExpired(tData.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             }
/*      */             
/* 1239 */             (Game.getCiv(tData.iCivID)).diplomacy.removeMilitaryAccess(civID);
/* 1240 */             it.remove();
/*      */           } 
/*      */         } 
/*      */       } 
/* 1244 */     } catch (Exception ex) {
/* 1245 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void addRival_load(int rivalCivID, int endRivalryTurnID) {
/* 1252 */     this.rivals.put(Integer.valueOf(rivalCivID), new DiplomacyData(rivalCivID, endRivalryTurnID));
/*      */   }
/*      */   
/*      */   public final boolean addRival(int byCivID, int rivalCivID) {
/* 1256 */     return addRival(byCivID, rivalCivID, Game_Calendar.TURN_ID + 365 * GameValues.rivals.END_OF_RIVALRY_AFTER_YEARS + Game.oR.nextInt(GameValues.rivals.END_OF_RIVALRY_AFTER_EXTRA_DAYS_RANDOM));
/*      */   }
/*      */   
/*      */   public final boolean addRival(int byCivID, int rivalCivID, int endRivalryTurnID) {
/* 1260 */     return addRival(byCivID, rivalCivID, endRivalryTurnID, false);
/*      */   }
/*      */   
/*      */   public final boolean addRival(int byCivID, int rivalCivID, int endRivalryTurnID, boolean fromMulti) {
/* 1264 */     if (!this.rivals.containsKey(Integer.valueOf(rivalCivID))) {
/* 1265 */       if (!fromMulti) {
/* 1266 */         if (this.rivals.size() >= GameValues.rivals.RIVALS_LIMIT) {
/* 1267 */           return false;
/*      */         }
/*      */         
/* 1270 */         if (SteamMultiManager.isHost()) {
/* 1271 */           M_Rivals.data.add(new M_DiplomacyData(byCivID, rivalCivID, endRivalryTurnID));
/*      */         } else {
/*      */           
/* 1274 */           M_Rivals.requestCommand(byCivID, rivalCivID);
/* 1275 */           return true;
/*      */         } 
/*      */       } 
/*      */       
/* 1279 */       this.rivals.put(Integer.valueOf(rivalCivID), new DiplomacyData(rivalCivID, endRivalryTurnID));
/*      */       
/* 1281 */       if (!DiplomacyManager.isAtWar(byCivID, rivalCivID)) {
/* 1282 */         updateRelation(byCivID, rivalCivID, GameValues.rivals.RIVALS_OPINION_CHANGE);
/* 1283 */         (Game.getCiv(rivalCivID)).diplomacy.updateRelation(rivalCivID, byCivID, GameValues.rivals.RIVALS_OPINION_CHANGE);
/*      */       } 
/*      */       
/* 1286 */       (Game.getCiv(rivalCivID)).diplomacy.removeImproveRelations(byCivID);
/* 1287 */       (Game.getCiv(byCivID)).diplomacy.removeImproveRelations(rivalCivID);
/*      */       
/* 1289 */       Game.gameThread.addCivUpdateLegacyPerMonth(byCivID);
/* 1290 */       Game.gameThreadTurns.addCivUpdateMaxManpower(byCivID);
/*      */       
/* 1292 */       if (rivalCivID == Game.player.iCivID) {
/* 1293 */         Game.player.addMessage((PMessage)new PMessageRivals(byCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/* 1295 */       return true;
/*      */     } 
/*      */     
/* 1298 */     return false;
/*      */   }
/*      */   
/*      */   public final void removeRival(int iCivID) {
/*      */     try {
/* 1303 */       if (this.rivals.size() > 0) {
/* 1304 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.rivals.entrySet().iterator();
/*      */ 
/*      */         
/* 1307 */         while (it.hasNext()) {
/* 1308 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/* 1310 */           if (tData.iCivID == iCivID)
/*      */           {
/* 1312 */             it.remove();
/*      */           }
/*      */         } 
/*      */       } 
/* 1316 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isRival(int iCivID) {
/* 1322 */     return this.rivals.containsKey(Integer.valueOf(iCivID));
/*      */   }
/*      */   
/*      */   public final void updateRivals(int civID) {
/*      */     try {
/* 1327 */       if (this.rivals.size() > 0) {
/* 1328 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.rivals.entrySet().iterator();
/*      */ 
/*      */         
/* 1331 */         while (it.hasNext()) {
/* 1332 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/* 1334 */           if (Game.getCiv(tData.iCivID).getNumOfProvinces() <= 0 || Game_Calendar.TURN_ID >= tData.iTurnID) {
/* 1335 */             if (civID == Game.player.iCivID) {
/* 1336 */               Game.player.addMessage((PMessage)new PMessageRivalryExpired(tData.iCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             } else {
/*      */               
/* 1339 */               Game.gameThread.addAI_SimpleTask(new Game.SimpleTask("chooseRivals" + civID, civID)
/*      */                   {
/*      */                     public void update() {
/* 1342 */                       AI_Rivals.chooseRivals(this.id);
/*      */                     }
/*      */                   });
/*      */             } 
/*      */             
/* 1347 */             Game.gameThread.addCivUpdateLegacyPerMonth(civID);
/* 1348 */             Game.gameThreadTurns.addCivUpdateMaxManpower(civID);
/* 1349 */             it.remove();
/*      */           } 
/*      */         } 
/*      */       } 
/* 1353 */     } catch (Exception ex) {
/* 1354 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final boolean haveTheSameRival(int civID, int withCivID) {
/*      */     try {
/* 1360 */       if (this.rivals.size() > 0) {
/* 1361 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.rivals.entrySet().iterator();
/*      */ 
/*      */         
/* 1364 */         while (it.hasNext()) {
/* 1365 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/* 1367 */           if ((Game.getCiv(withCivID)).diplomacy.rivals.containsKey(Integer.valueOf(tData.iCivID))) {
/* 1368 */             return true;
/*      */           }
/*      */         } 
/*      */       } 
/* 1372 */     } catch (Exception ex) {
/* 1373 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1376 */     return false;
/*      */   }
/*      */   
/*      */   public final int getRivalsManpower(int civID) {
/* 1380 */     int out = 0;
/*      */     
/*      */     try {
/* 1383 */       if (this.rivals.size() > 0) {
/* 1384 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.rivals.entrySet().iterator();
/*      */ 
/*      */         
/* 1387 */         while (it.hasNext()) {
/* 1388 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/* 1390 */           if (Game.getCiv(tData.iCivID).getNumOfProvinces() <= 0) {
/* 1391 */             it.remove();
/*      */             continue;
/*      */           } 
/* 1394 */           out += RivalsManager.getManpower(civID, tData.iCivID);
/*      */         }
/*      */       
/*      */       } 
/* 1398 */     } catch (Exception ex) {
/* 1399 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1402 */     return out;
/*      */   }
/*      */   
/*      */   public final float getRivalsLegacy(int civID) {
/* 1406 */     float out = 0.0F;
/*      */     
/*      */     try {
/* 1409 */       if (this.rivals.size() > 0) {
/* 1410 */         Iterator<Map.Entry<Integer, DiplomacyData>> it = this.rivals.entrySet().iterator();
/*      */ 
/*      */         
/* 1413 */         while (it.hasNext()) {
/* 1414 */           DiplomacyData tData = (DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */           
/* 1416 */           if (Game.getCiv(tData.iCivID).getNumOfProvinces() <= 0) {
/* 1417 */             it.remove();
/*      */             continue;
/*      */           } 
/* 1420 */           out += RivalsManager.getLegacy(civID, tData.iCivID);
/*      */         }
/*      */       
/*      */       } 
/* 1424 */     } catch (Exception ex) {
/* 1425 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 1428 */     return out;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\diplomacy\Diplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
