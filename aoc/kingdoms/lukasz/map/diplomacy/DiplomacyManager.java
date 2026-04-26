/*      */ package aoc.kingdoms.lukasz.map.diplomacy;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Manager;
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_PeaceTreaty;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageAlliance;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageCallToWar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageDefensivePact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageDemandMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGift;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageGuarantee;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageInsult;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageMilitaryAccessRefused;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageNonAggressionPact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessageWar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_Alliance;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.Alliance.M_AllianceOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePactAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DefensivePactOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccessAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DemandMilitaryAccess_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DiplomacyData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DiplomacyData2;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_Guarantee;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_GuaranteeAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_GuaranteeOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPact;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPactAccept_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_NonAggressionPactOffer_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_OfferMilitaryAccess_Player;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_SendInsult;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_DeclareWar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.War.M_DeclareWarRequest;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*      */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*      */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationsNeighbors;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ 
/*      */ public class DiplomacyManager
/*      */ {
/*   63 */   public static final Color COLOR_WAR = new Color(0.78431374F, 0.1254902F, 0.14117648F, 1.0F);
/*   64 */   public static final Color COLOR_INSULT = new Color(0.8627451F, 0.39215687F, 0.0F, 1.0F);
/*      */   
/*   66 */   public static final Color COLOR_ALLIANCE = new Color(0.0F, 0.627451F, 1.0F, 1.0F);
/*   67 */   public static final Color COLOR_DEFENSIVE_PACT = new Color(0.41960785F, 0.23529412F, 0.7490196F, 1.0F);
/*   68 */   public static final Color COLOR_NON_AGGRESSION_PACT = new Color(0.78431374F, 0.78431374F, 0.19607843F, 1.0F);
/*   69 */   public static final Color COLOR_MILITARY_ACCESS = new Color(0.08627451F, 0.08627451F, 0.5411765F, 1.0F);
/*   70 */   public static final Color COLOR_GUARANTEE = new Color(0.74509805F, 0.23529412F, 0.6156863F, 1.0F);
/*   71 */   public static final Color COLOR_PEACE = new Color(0.78431374F, 0.92156863F, 0.7254902F, 1.0F);
/*   72 */   public static final Color COLOR_SPY = new Color(0.8235294F, 0.4117647F, 0.13725491F, 1.0F);
/*      */   
/*   74 */   public static final Color COLOR_RED = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/*   75 */   public static final Color COLOR_NEUTRAL = new Color(0.92156863F, 0.9411765F, 0.8627451F, 1.0F);
/*   76 */   public static final Color COLOR_GREEN = new Color(0.27450982F, 0.50980395F, 0.23529412F, 1.0F);
/*      */   
/*   78 */   public static final Color COLOR_BATTLE = new Color(0.64705884F, 0.078431375F, 0.039215688F, 0.75F);
/*      */   
/*      */   public static long lTime;
/*      */   public static final int ANIMATION_TIME = 500;
/*      */   public static boolean inAnimation = false;
/*   83 */   public static float fAnimationPerc = 0.0F;
/*      */   
/*      */   public static final void updateInAnimation() {
/*   86 */     if (lTime + 500L >= CFG.currentTimeMillis) {
/*   87 */       inAnimation = true;
/*   88 */       fAnimationPerc = Math.min(1.0F, (float)(CFG.currentTimeMillis - lTime) / 500.0F);
/*      */     } else {
/*   90 */       inAnimation = false;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void updateAnimationTime() {
/*   95 */     lTime = CFG.currentTimeMillis;
/*   96 */     inAnimation = true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getOpinion_String(int paramInt) {
/*  102 */     if (paramInt <= getRelationAtWar()) {
/*  103 */       return Game.lang.get("AtWar");
/*      */     }
/*  105 */     if (paramInt < GameValues.diplomacy.DIPLOMACY_RELATION_UNFAVORABLE) {
/*  106 */       return Game.lang.get("Unfavorable");
/*      */     }
/*  108 */     if (paramInt < GameValues.diplomacy.DIPLOMACY_RELATION_STRAINED) {
/*  109 */       return Game.lang.get("Strained");
/*      */     }
/*  111 */     if (paramInt < GameValues.diplomacy.DIPLOMACY_RELATION_DETACHED) {
/*  112 */       return Game.lang.get("Detached");
/*      */     }
/*  114 */     if (paramInt < GameValues.diplomacy.DIPLOMACY_RELATION_NEUTRAL) {
/*  115 */       return Game.lang.get("Neutral");
/*      */     }
/*  117 */     if (paramInt < GameValues.diplomacy.DIPLOMACY_RELATION_WARM) {
/*  118 */       return Game.lang.get("Warm");
/*      */     }
/*  120 */     if (paramInt < GameValues.diplomacy.DIPLOMACY_RELATION_COOPERATIVE) {
/*  121 */       return Game.lang.get("Cooperative");
/*      */     }
/*      */     
/*  124 */     return Game.lang.get("Supportive");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Color getOpinion_Color(int paramInt) {
/*  131 */     if (paramInt < -15) {
/*  132 */       return COLOR_RED;
/*      */     }
/*  134 */     if (paramInt < 15) {
/*  135 */       return COLOR_NEUTRAL;
/*      */     }
/*      */     
/*  138 */     return COLOR_GREEN;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getRelationImprove(int paramInt1, int paramInt2) {
/*  144 */     return (GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_VALUE + GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_VALUE_PRESTIGE * Math.min(1.0F, (Game.getCiv(paramInt1)).iCivRankScore / (Game.getCiv(paramInt2)).iCivRankScore)) * (1.0F + (Game.getCiv(paramInt1)).civBonuses.ImproveRelationsModifier / 100.0F);
/*      */   }
/*      */   
/*      */   public static final float getRelationDamage(int paramInt1, int paramInt2) {
/*  148 */     return GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_VALUE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getInsult() {
/*  154 */     switch (Game.oR.nextInt(5)) {
/*      */       case 0:
/*  156 */         return Game.lang.get("WeWillClaimBothYourLivesAndYourFreedom");
/*      */       case 1:
/*  158 */         return Game.lang.get("YourCivilizationWillCrumbleAndWeShallDanceUponTheRuinsOfYourFormerGreatness");
/*      */       case 2:
/*  160 */         return Game.lang.get("WellSnatchAwayYourMightLeavingYourCivilizationInTheShadowsOfItsFormerSelf");
/*      */       case 3:
/*  162 */         return Game.lang.get("PrepareForTheDemiseOfYourSovereigntyForWeWillSeizeIt");
/*      */     } 
/*  164 */     return Game.lang.get("YourStandingWillBeReducedToRuinsAndWeShallRevelInYourDownfall");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getInsult(int paramInt) {
/*  170 */     switch (paramInt % 5) {
/*      */       case 0:
/*  172 */         return Game.lang.get("WeWillClaimBothYourLivesAndYourFreedom");
/*      */       case 1:
/*  174 */         return Game.lang.get("YourCivilizationWillCrumbleAndWeShallDanceUponTheRuinsOfYourFormerGreatness");
/*      */       case 2:
/*  176 */         return Game.lang.get("WellSnatchAwayYourMightLeavingYourCivilizationInTheShadowsOfItsFormerSelf");
/*      */       case 3:
/*  178 */         return Game.lang.get("PrepareForTheDemiseOfYourSovereigntyForWeWillSeizeIt");
/*      */     } 
/*  180 */     return Game.lang.get("YourStandingWillBeReducedToRuinsAndWeShallRevelInYourDownfall");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getWarMessage() {
/*  186 */     switch (Game.oR.nextInt(7)) {
/*      */       case 0:
/*  188 */         return Game.lang.get("WitnessTheMightOfMyForcesAsWeDeclareWarUponYouForYourWeaknessCannotWithstandOurStrength");
/*      */       case 1:
/*  190 */         return Game.lang.get("BraceYourselfForIDeclareWarUponYouToAssertMyRightfulAuthorityOverYourTerritories");
/*      */       case 2:
/*  192 */         return Game.lang.get("ThisWarIsTheDestinyYouCannotEscapeAsWeRiseToCrushYourFeebleResistance");
/*      */       case 3:
/*  194 */         return Game.lang.get("YourLandsWillBeReshapedUnderOurBannerAsWarIsDeclaredToSecureOurRightfulDominion");
/*      */       case 4:
/*  196 */         return Game.lang.get("PrepareForTheMarchOfOurArmiesAsWeDeclareWarToAssertOurDominanceOverYourLands");
/*      */       case 5:
/*  198 */         return Game.lang.get("TheDrumsOfWarBeatLoudlyAnnouncingTheBeginningOfYourDemiseUnderOurRule");
/*      */     } 
/*  200 */     return Game.lang.get("TheBannersOfWarUnfurlMarkingTheBeginningOfTheEndForYourInsignificantCivilization");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getWarMessage(int paramInt) {
/*  206 */     switch (paramInt % 7) {
/*      */       case 0:
/*  208 */         return Game.lang.get("WitnessTheMightOfMyForcesAsWeDeclareWarUponYouForYourWeaknessCannotWithstandOurStrength");
/*      */       case 1:
/*  210 */         return Game.lang.get("BraceYourselfForIDeclareWarUponYouToAssertMyRightfulAuthorityOverYourTerritories");
/*      */       case 2:
/*  212 */         return Game.lang.get("ThisWarIsTheDestinyYouCannotEscapeAsWeRiseToCrushYourFeebleResistance");
/*      */       case 3:
/*  214 */         return Game.lang.get("YourLandsWillBeReshapedUnderOurBannerAsWarIsDeclaredToSecureOurRightfulDominion");
/*      */       case 4:
/*  216 */         return Game.lang.get("PrepareForTheMarchOfOurArmiesAsWeDeclareWarToAssertOurDominanceOverYourLands");
/*      */       case 5:
/*  218 */         return Game.lang.get("TheDrumsOfWarBeatLoudlyAnnouncingTheBeginningOfYourDemiseUnderOurRule");
/*      */     } 
/*  220 */     return Game.lang.get("TheBannersOfWarUnfurlMarkingTheBeginningOfTheEndForYourInsignificantCivilization");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateAfterRemoveCiv(int paramInt) {
/*  228 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/*      */       try {
/*  230 */         (Game.getCiv(b)).diplomacy.updateRelationsAfterRemoveCiv(paramInt);
/*  231 */         (Game.getCiv(b)).diplomacy.updateTruceAfterRemoveCiv(paramInt);
/*  232 */         (Game.getCiv(b)).diplomacy.updateDefensivePactAfterRemoveCiv(paramInt);
/*  233 */         (Game.getCiv(b)).diplomacy.updateNonAggressionPactAfterRemoveCiv(paramInt);
/*  234 */         (Game.getCiv(b)).diplomacy.updateGuaranteeAfterRemoveCiv(paramInt);
/*  235 */         (Game.getCiv(b)).diplomacy.updateGuaranteeByCivIDAfterRemoveCiv(paramInt);
/*  236 */         (Game.getCiv(b)).diplomacy.updateAllianceAfterRemoveCiv(paramInt);
/*  237 */         (Game.getCiv(b)).diplomacy.updateMilitaryAccessAfterRemoveCiv(paramInt);
/*  238 */       } catch (Exception exception) {
/*  239 */         CFG.exceptionStack(exception);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean willJoinWar(int paramInt1, int paramInt2) {
/*  247 */     if (Game.getCiv(paramInt1).getPuppetOfCivID() == paramInt2) {
/*  248 */       return true;
/*      */     }
/*      */     
/*  251 */     return false;
/*      */   }
/*      */   
/*      */   public static final void declareWar(int paramInt1, int paramInt2) {
/*      */     try {
/*  256 */       declareWar(paramInt1, paramInt2, false, new ArrayList<>());
/*  257 */     } catch (Exception exception) {
/*  258 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final boolean declareWar(int paramInt1, int paramInt2, boolean paramBoolean, List<Integer> paramList) {
/*  263 */     return declareWar(paramInt1, paramInt2, paramBoolean, paramList, false);
/*      */   }
/*      */   
/*      */   public static final boolean declareWar(int paramInt1, int paramInt2, boolean paramBoolean1, List<Integer> paramList, boolean paramBoolean2) {
/*  267 */     if (paramInt1 == paramInt2) {
/*  268 */       return false;
/*      */     }
/*      */     
/*  271 */     if (Game.getCiv(paramInt1).getNumOfProvinces() <= 0 || Game.getCiv(paramInt2).getNumOfProvinces() <= 0) {
/*  272 */       return false;
/*      */     }
/*      */     
/*  275 */     if (paramInt1 == Game.player.iCivID && !SteamMultiManager.isHost()) {
/*  276 */       M_DeclareWarRequest.serializeDeclareWarRequest(new M_DeclareWarRequest.M_DeclareWarRequestData(paramInt1, paramInt2, paramList));
/*  277 */       return false;
/*      */     } 
/*      */     
/*  280 */     if (!paramBoolean1) {
/*  281 */       if ((Game.getCiv(paramInt1)).diplomacy.getRelation(paramInt2) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/*  282 */         return false;
/*      */       }
/*  284 */       if ((Game.getCiv(paramInt1)).diplomacy.haveNonAggressionPact(paramInt2)) {
/*  285 */         return false;
/*      */       }
/*  287 */       if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST) {
/*  288 */         return false;
/*      */       }
/*  290 */       if ((Game.getCiv(paramInt1)).diplomacy.haveAlliance(paramInt2) || (Game.getCiv(paramInt2)).diplomacy.haveAlliance(paramInt1)) {
/*  291 */         return false;
/*      */       }
/*      */       
/*  294 */       (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST;
/*      */     } 
/*      */     
/*  297 */     if ((Game.getCiv(paramInt1)).diplomacy.truce.containsKey(Integer.valueOf(paramInt2))) {
/*  298 */       if (((Diplomacy.DiplomacyData)(Game.getCiv(paramInt1)).diplomacy.truce.get(Integer.valueOf(paramInt2))).iTurnID < Game_Calendar.TURN_ID || paramBoolean1) {
/*  299 */         (Game.getCiv(paramInt1)).diplomacy.truce.remove(Integer.valueOf(paramInt2));
/*  300 */         (Game.getCiv(paramInt2)).diplomacy.truce.remove(Integer.valueOf(paramInt1));
/*      */       } else {
/*      */         
/*  303 */         return false;
/*      */       } 
/*      */     }
/*      */     
/*  307 */     boolean bool = (Game.getCiv(paramInt2).getPuppetOfCivID() == paramInt1) ? true : false;
/*      */ 
/*      */     
/*      */     try {
/*  311 */       if ((Game.getCiv(paramInt1)).diplomacy.alliance.containsKey(Integer.valueOf(paramInt2))) {
/*  312 */         (Game.getCiv(paramInt1)).diplomacy.alliance.remove(Integer.valueOf(paramInt2));
/*      */       }
/*  314 */       if ((Game.getCiv(paramInt2)).diplomacy.alliance.containsKey(Integer.valueOf(paramInt1))) {
/*  315 */         (Game.getCiv(paramInt2)).diplomacy.alliance.remove(Integer.valueOf(paramInt1));
/*      */       }
/*      */       
/*  318 */       if ((Game.getCiv(paramInt1)).diplomacy.defensivePact.containsKey(Integer.valueOf(paramInt2))) {
/*  319 */         (Game.getCiv(paramInt1)).diplomacy.defensivePact.remove(Integer.valueOf(paramInt2));
/*      */       }
/*  321 */       if ((Game.getCiv(paramInt2)).diplomacy.defensivePact.containsKey(Integer.valueOf(paramInt1))) {
/*  322 */         (Game.getCiv(paramInt2)).diplomacy.defensivePact.remove(Integer.valueOf(paramInt1));
/*      */       }
/*      */       
/*  325 */       if ((Game.getCiv(paramInt1)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(paramInt2))) {
/*  326 */         (Game.getCiv(paramInt1)).diplomacy.nonAggressionPact.remove(Integer.valueOf(paramInt2));
/*      */       }
/*  328 */       if ((Game.getCiv(paramInt2)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(paramInt1))) {
/*  329 */         (Game.getCiv(paramInt2)).diplomacy.nonAggressionPact.remove(Integer.valueOf(paramInt1));
/*      */       }
/*      */       
/*  332 */       if ((Game.getCiv(paramInt1)).diplomacy.guarantee.containsKey(Integer.valueOf(paramInt2))) {
/*  333 */         (Game.getCiv(paramInt1)).diplomacy.guarantee.remove(Integer.valueOf(paramInt2));
/*      */       }
/*  335 */       if ((Game.getCiv(paramInt2)).diplomacy.guarantee.containsKey(Integer.valueOf(paramInt1))) {
/*  336 */         (Game.getCiv(paramInt2)).diplomacy.guarantee.remove(Integer.valueOf(paramInt1));
/*      */       }
/*      */       
/*  339 */       if ((Game.getCiv(paramInt1)).diplomacy.militaryAccess.containsKey(Integer.valueOf(paramInt2))) {
/*  340 */         (Game.getCiv(paramInt1)).diplomacy.militaryAccess.remove(Integer.valueOf(paramInt2));
/*      */       }
/*  342 */       if ((Game.getCiv(paramInt2)).diplomacy.militaryAccess.containsKey(Integer.valueOf(paramInt1))) {
/*  343 */         (Game.getCiv(paramInt2)).diplomacy.militaryAccess.remove(Integer.valueOf(paramInt1));
/*      */       }
/*  345 */     } catch (Exception exception) {
/*  346 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/*  350 */       Game.getCiv(paramInt1).addAggressiveExpansion(GameValues.aggressiveExpansion.AE_DECLARE_WAR);
/*  351 */     } catch (Exception exception) {
/*  352 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/*  356 */       declareWar_UpdateRelation(paramInt1, paramInt2);
/*  357 */     } catch (Exception exception) {
/*  358 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  361 */     String str = WarManager.addWar(paramInt1, paramInt2, bool, paramBoolean2, null);
/*      */     
/*  363 */     if (str == null) {
/*  364 */       return false;
/*      */     }
/*  366 */     List<Integer> list = new ArrayList();
/*      */     
/*      */     try {
/*  369 */       list = declareWar_AlliesDefender(paramInt2, paramInt1);
/*      */       
/*  371 */       if (list.size() > 0 && str != null) {
/*      */         byte b1;
/*  373 */         for (b1 = 0; b1 < list.size(); b1++) {
/*  374 */           ((War)WarManager.lWars.get(str)).addDefender(((Integer)list.get(b1)).intValue());
/*      */           
/*  376 */           if (paramInt1 == Game.player.iCivID) {
/*  377 */             Game.getCiv(paramInt2).updateArmyImgID();
/*  378 */             Game.getCiv(((Integer)list.get(b1)).intValue()).updateArmyImgID();
/*      */           }
/*  380 */           else if (paramInt2 == Game.player.iCivID) {
/*  381 */             Game.getCiv(paramInt1).updateArmyImgID();
/*  382 */             Game.getCiv(((Integer)list.get(b1)).intValue()).updateArmyImgID();
/*      */           }
/*  384 */           else if (((Integer)list.get(b1)).intValue() == Game.player.iCivID) {
/*  385 */             for (int k = paramList.size() - 1; k >= 0; k--) {
/*  386 */               Game.getCiv(((Integer)paramList.get(k)).intValue()).updateArmyImgID();
/*      */             }
/*      */             
/*  389 */             Game.getCiv(paramInt1).updateArmyImgID();
/*  390 */             Game.getCiv(paramInt2).updateArmyImgID();
/*      */             
/*  392 */             Game.player.addMessage((PMessage)new PMessageWar(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             
/*  394 */             Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/*  395 */             InGame_Info.imgID = Images.infoWar;
/*      */             
/*  397 */             Game.soundsManager.loadNextMusicWar();
/*      */             
/*  399 */             if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  400 */               Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */                   {
/*      */                     public void update() {
/*  403 */                       ProvinceBorderManager.updateProvinceBorder();
/*      */                     }
/*      */                   });
/*      */             }
/*      */             
/*  408 */             Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */                 {
/*      */                   public void update() {
/*  411 */                     Game.menuManager.rebuildInGame_Wars();
/*      */                   }
/*      */                 });
/*      */           } 
/*      */         } 
/*      */         
/*  417 */         for (b1 = 0; b1 < paramList.size(); b1++) {
/*  418 */           if (((Integer)paramList.get(b1)).intValue() == Game.player.iCivID) {
/*  419 */             for (byte b2 = 0; b2 < list.size(); b2++) {
/*  420 */               Game.getCiv(((Integer)list.get(b2)).intValue()).updateArmyImgID();
/*      */             }
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*  427 */     } catch (Exception exception) {
/*  428 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/*  432 */       if (paramList.size() > 0 && str != null)
/*      */       {
/*  434 */         for (byte b1 = 0; b1 < paramList.size(); b1++) {
/*  435 */           if (((Integer)paramList.get(b1)).intValue() == Game.player.iCivID) {
/*  436 */             Game.player.addMessage((PMessage)new PMessageCallToWar(paramInt1, str, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             
/*  438 */             paramList.remove(b1);
/*  439 */             b1--;
/*      */           } else {
/*      */             
/*  442 */             ((War)WarManager.lWars.get(str)).addAggressor(((Integer)paramList.get(b1)).intValue());
/*      */             
/*  444 */             if (paramInt1 == Game.player.iCivID) {
/*  445 */               Game.getCiv(paramInt2).updateArmyImgID();
/*  446 */               Game.getCiv(((Integer)paramList.get(b1)).intValue()).updateArmyImgID();
/*      */             }
/*  448 */             else if (paramInt2 == Game.player.iCivID) {
/*  449 */               Game.getCiv(paramInt1).updateArmyImgID();
/*  450 */               Game.getCiv(((Integer)paramList.get(b1)).intValue()).updateArmyImgID();
/*      */             }
/*  452 */             else if (((Integer)paramList.get(b1)).intValue() == Game.player.iCivID) {
/*  453 */               Game.getCiv(paramInt1).updateArmyImgID();
/*  454 */               Game.getCiv(paramInt2).updateArmyImgID();
/*      */ 
/*      */ 
/*      */               
/*  458 */               if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  459 */                 Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */                     {
/*      */                       public void update() {
/*  462 */                         ProvinceBorderManager.updateProvinceBorder();
/*      */                       }
/*      */                     });
/*      */               }
/*      */               
/*  467 */               Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */                   {
/*      */                     public void update() {
/*  470 */                       Game.menuManager.rebuildInGame_Wars();
/*      */                     }
/*      */                   });
/*      */             }
/*      */           
/*      */           } 
/*      */         } 
/*      */       }
/*  478 */     } catch (Exception exception) {
/*  479 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  482 */     if (SteamMultiManager.isHost()) {
/*  483 */       M_DeclareWar.M_DeclareWarData m_DeclareWarData = new M_DeclareWar.M_DeclareWarData(str, paramInt1, paramInt2, bool, paramBoolean2, list, paramList);
/*      */       
/*  485 */       M_DeclareWar.serializeDeclareWar(m_DeclareWarData);
/*      */     } 
/*      */     
/*  488 */     int i = Game.getCiv(paramInt1).getArmyRegimentSize();
/*  489 */     int j = Game.getCiv(paramInt2).getArmyRegimentSize();
/*      */     
/*      */     try {
/*  492 */       for (int k = ((War)WarManager.lWars.get(str)).lAggressors.size() - 1; k > 0; k--) {
/*  493 */         i += Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(str)).lAggressors.get(k)).iCivID).getArmyRegimentSize();
/*      */       }
/*  495 */     } catch (Exception exception) {
/*  496 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/*  500 */       for (int k = ((War)WarManager.lWars.get(str)).lDefenders.size() - 1; k > 0; k--) {
/*  501 */         j += Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(str)).lDefenders.get(k)).iCivID).getArmyRegimentSize();
/*      */       }
/*  503 */     } catch (Exception exception) {
/*  504 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/*  508 */       if (!(Game.ideologiesManager.getIdeology(Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(str)).lAggressors.get(0)).iCivID).getIdeologyID())).TRIBAL && (Game.ideologiesManager.getIdeology(Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(str)).lDefenders.get(0)).iCivID).getIdeologyID())).TRIBAL) {
/*  509 */         for (int k = ((War)WarManager.lWars.get(str)).lDefenders.size() - 1; k >= 0; k--) {
/*  510 */           Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(str)).lDefenders.get(k)).iCivID).setWarPlayDefensiveUntilTurnID(Game_Calendar.TURN_ID + Game.aiValuesDiplomacy.AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TRIBAL_TURNS_MIN + Game.oR.nextInt(Game.aiValuesDiplomacy.AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TRIBAL_TURNS_RANDOM));
/*      */         }
/*      */       } else {
/*      */         
/*  514 */         for (int k = ((War)WarManager.lWars.get(str)).lDefenders.size() - 1; k >= 0; k--) {
/*  515 */           Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(str)).lDefenders.get(k)).iCivID).setWarPlayDefensiveUntilTurnID(Game_Calendar.TURN_ID + Game.aiValuesDiplomacy.AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TURNS_MIN + Game.oR.nextInt(Game.aiValuesDiplomacy.AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TURNS_RANDOM));
/*      */         }
/*      */       } 
/*  518 */     } catch (Exception exception) {
/*  519 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/*  523 */       AI_Manager.aiBudget.updateMilitaryLevel_War(paramInt1, paramInt2, i, j);
/*  524 */       AI_Manager.aiBudget.updateMilitaryLevel_War(paramInt2, paramInt1, j, i);
/*  525 */     } catch (Exception exception) {
/*  526 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  529 */     declareWar_NeighborsRelationChange(paramInt1, paramInt2);
/*      */     
/*  531 */     if (paramInt1 == Game.player.iCivID) {
/*  532 */       Game.getCiv(paramInt2).updateArmyImgID();
/*      */       
/*  534 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  535 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */             {
/*      */               public void update() {
/*  538 */                 ProvinceBorderManager.updateProvinceBorder();
/*      */               }
/*      */             });
/*      */       }
/*      */       
/*  543 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */           {
/*      */             public void update() {
/*  546 */               Game.menuManager.rebuildInGame_Wars();
/*      */             }
/*      */           });
/*      */     }
/*  550 */     else if (paramInt2 == Game.player.iCivID) {
/*  551 */       Game.getCiv(paramInt1).updateArmyImgID();
/*      */       
/*  553 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/*  554 */       InGame_Info.imgID = Images.infoWar;
/*      */       
/*  556 */       Game.soundsManager.loadNextMusicWar();
/*      */       
/*  558 */       Game.player.addMessage((PMessage)new PMessageWar(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/*  560 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  561 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */             {
/*      */               public void update() {
/*  564 */                 ProvinceBorderManager.updateProvinceBorder();
/*      */               }
/*      */             });
/*      */       }
/*      */       
/*  569 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */           {
/*      */             public void update() {
/*  572 */               Game.menuManager.rebuildInGame_Wars();
/*      */             }
/*      */           });
/*      */     } 
/*      */     
/*  577 */     if (Game.getCiv(paramInt1).getCapitalProvinceID() >= 0 && Game.getCiv(paramInt2).getCapitalProvinceID() >= 0 && (GameValues.value.DRAW_DIPLOMACY_LINES_WAR_DECLARED || Game.player.iCivID == paramInt1 || Game.player.iCivID == paramInt2)) {
/*  578 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID(), COLOR_WAR);
/*      */     }
/*      */     byte b;
/*  581 */     for (b = 0; b < list.size(); b++) {
/*  582 */       if (((Integer)list.get(b)).intValue() == Game.player.iCivID) {
/*  583 */         for (int k = paramList.size() - 1; k >= 0; k--) {
/*  584 */           Game.getCiv(((Integer)paramList.get(k)).intValue()).updateArmyImgID();
/*      */         }
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  590 */     for (b = 0; b < paramList.size(); b++) {
/*  591 */       if (((Integer)paramList.get(b)).intValue() == Game.player.iCivID) {
/*  592 */         for (int k = list.size() - 1; k >= 0; k--) {
/*  593 */           Game.getCiv(((Integer)list.get(k)).intValue()).updateArmyImgID();
/*      */         }
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  599 */     return true;
/*      */   }
/*      */   
/*      */   public static final void declareWar_Multi(M_DeclareWar.M_DeclareWarData paramM_DeclareWarData) {
/*  603 */     (Game.getCiv(paramM_DeclareWarData.nAggressor)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST;
/*      */     
/*  605 */     if ((Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.truce.containsKey(Integer.valueOf(paramM_DeclareWarData.nDefender)) && 
/*  606 */       ((Diplomacy.DiplomacyData)(Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.truce.get(Integer.valueOf(paramM_DeclareWarData.nDefender))).iTurnID < Game_Calendar.TURN_ID) {
/*  607 */       (Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.truce.remove(Integer.valueOf(paramM_DeclareWarData.nDefender));
/*  608 */       (Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.truce.remove(Integer.valueOf(paramM_DeclareWarData.nAggressor));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  614 */       if ((Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.alliance.containsKey(Integer.valueOf(paramM_DeclareWarData.nDefender))) {
/*  615 */         (Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.alliance.remove(Integer.valueOf(paramM_DeclareWarData.nDefender));
/*      */       }
/*  617 */       if ((Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.alliance.containsKey(Integer.valueOf(paramM_DeclareWarData.nAggressor))) {
/*  618 */         (Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.alliance.remove(Integer.valueOf(paramM_DeclareWarData.nAggressor));
/*      */       }
/*      */       
/*  621 */       if ((Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.defensivePact.containsKey(Integer.valueOf(paramM_DeclareWarData.nDefender))) {
/*  622 */         (Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.defensivePact.remove(Integer.valueOf(paramM_DeclareWarData.nDefender));
/*      */       }
/*  624 */       if ((Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.defensivePact.containsKey(Integer.valueOf(paramM_DeclareWarData.nAggressor))) {
/*  625 */         (Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.defensivePact.remove(Integer.valueOf(paramM_DeclareWarData.nAggressor));
/*      */       }
/*      */       
/*  628 */       if ((Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(paramM_DeclareWarData.nDefender))) {
/*  629 */         (Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.nonAggressionPact.remove(Integer.valueOf(paramM_DeclareWarData.nDefender));
/*      */       }
/*  631 */       if ((Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(paramM_DeclareWarData.nAggressor))) {
/*  632 */         (Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.nonAggressionPact.remove(Integer.valueOf(paramM_DeclareWarData.nAggressor));
/*      */       }
/*      */       
/*  635 */       if ((Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.guarantee.containsKey(Integer.valueOf(paramM_DeclareWarData.nDefender))) {
/*  636 */         (Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.guarantee.remove(Integer.valueOf(paramM_DeclareWarData.nDefender));
/*      */       }
/*  638 */       if ((Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.guarantee.containsKey(Integer.valueOf(paramM_DeclareWarData.nAggressor))) {
/*  639 */         (Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.guarantee.remove(Integer.valueOf(paramM_DeclareWarData.nAggressor));
/*      */       }
/*      */       
/*  642 */       if ((Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.militaryAccess.containsKey(Integer.valueOf(paramM_DeclareWarData.nDefender))) {
/*  643 */         (Game.getCiv(paramM_DeclareWarData.nAggressor)).diplomacy.militaryAccess.remove(Integer.valueOf(paramM_DeclareWarData.nDefender));
/*      */       }
/*  645 */       if ((Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.militaryAccess.containsKey(Integer.valueOf(paramM_DeclareWarData.nAggressor))) {
/*  646 */         (Game.getCiv(paramM_DeclareWarData.nDefender)).diplomacy.militaryAccess.remove(Integer.valueOf(paramM_DeclareWarData.nAggressor));
/*      */       }
/*  648 */     } catch (Exception exception) {
/*  649 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/*  654 */       Game.getCiv(paramM_DeclareWarData.nAggressor).addAggressiveExpansion(GameValues.aggressiveExpansion.AE_DECLARE_WAR);
/*  655 */     } catch (Exception exception) {
/*  656 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/*  660 */       declareWar_UpdateRelation(paramM_DeclareWarData.nAggressor, paramM_DeclareWarData.nDefender);
/*  661 */     } catch (Exception exception) {
/*  662 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  665 */     String str = WarManager.addWar(paramM_DeclareWarData.nAggressor, paramM_DeclareWarData.nDefender, paramM_DeclareWarData.conquerVassal, paramM_DeclareWarData.isCoalition, paramM_DeclareWarData.key);
/*      */     
/*  667 */     if (str == null) {
/*      */       return;
/*      */     }
/*      */     
/*      */     try {
/*  672 */       if (paramM_DeclareWarData.defenders.size() > 0) {
/*  673 */         byte b1; for (b1 = 0; b1 < paramM_DeclareWarData.defenders.size(); b1++) {
/*  674 */           ((War)WarManager.lWars.get(str)).addDefender(((Integer)paramM_DeclareWarData.defenders.get(b1)).intValue());
/*      */           
/*  676 */           if (paramM_DeclareWarData.nAggressor == Game.player.iCivID) {
/*  677 */             Game.getCiv(paramM_DeclareWarData.nDefender).updateArmyImgID();
/*  678 */             Game.getCiv(((Integer)paramM_DeclareWarData.defenders.get(b1)).intValue()).updateArmyImgID();
/*      */           }
/*  680 */           else if (paramM_DeclareWarData.nDefender == Game.player.iCivID) {
/*  681 */             Game.getCiv(paramM_DeclareWarData.nAggressor).updateArmyImgID();
/*  682 */             Game.getCiv(((Integer)paramM_DeclareWarData.defenders.get(b1)).intValue()).updateArmyImgID();
/*      */           }
/*  684 */           else if (((Integer)paramM_DeclareWarData.defenders.get(b1)).intValue() == Game.player.iCivID) {
/*  685 */             for (int i = paramM_DeclareWarData.aggressors.size() - 1; i >= 0; i--) {
/*  686 */               Game.getCiv(((Integer)paramM_DeclareWarData.aggressors.get(i)).intValue()).updateArmyImgID();
/*      */             }
/*      */             
/*  689 */             Game.getCiv(paramM_DeclareWarData.nAggressor).updateArmyImgID();
/*  690 */             Game.getCiv(paramM_DeclareWarData.nDefender).updateArmyImgID();
/*      */             
/*  692 */             Game.player.addMessage((PMessage)new PMessageWar(paramM_DeclareWarData.nAggressor, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             
/*  694 */             InGame_Info.iCivID = paramM_DeclareWarData.nAggressor;
/*  695 */             InGame_Info.iCivID2 = paramM_DeclareWarData.nDefender;
/*      */             
/*  697 */             Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(paramM_DeclareWarData.nAggressor).getCivName() + " - " + Game.getCiv(paramM_DeclareWarData.nAggressor).getCivName());
/*  698 */             InGame_Info.imgID = Images.infoWar;
/*      */             
/*  700 */             Game.soundsManager.loadNextMusicWar();
/*      */             
/*  702 */             if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  703 */               Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */                   {
/*      */                     public void update() {
/*  706 */                       ProvinceBorderManager.updateProvinceBorder();
/*      */                     }
/*      */                   });
/*      */             }
/*      */             
/*  711 */             Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */                 {
/*      */                   public void update() {
/*  714 */                     Game.menuManager.rebuildInGame_Wars();
/*      */                   }
/*      */                 });
/*      */           } 
/*      */         } 
/*      */         
/*  720 */         for (b1 = 0; b1 < paramM_DeclareWarData.aggressors.size(); b1++) {
/*  721 */           if (((Integer)paramM_DeclareWarData.aggressors.get(b1)).intValue() == Game.player.iCivID) {
/*  722 */             for (byte b2 = 0; b2 < paramM_DeclareWarData.defenders.size(); b2++) {
/*  723 */               Game.getCiv(((Integer)paramM_DeclareWarData.defenders.get(b2)).intValue()).updateArmyImgID();
/*      */             }
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*  729 */     } catch (Exception exception) {
/*  730 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*      */     try {
/*  734 */       if (paramM_DeclareWarData.aggressors.size() > 0) {
/*  735 */         for (byte b1 = 0; b1 < paramM_DeclareWarData.aggressors.size(); b1++) {
/*  736 */           if (((Integer)paramM_DeclareWarData.aggressors.get(b1)).intValue() == Game.player.iCivID) {
/*  737 */             Game.player.addMessage((PMessage)new PMessageCallToWar(paramM_DeclareWarData.nAggressor, str, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */           } else {
/*      */             
/*  740 */             ((War)WarManager.lWars.get(str)).addAggressor(((Integer)paramM_DeclareWarData.aggressors.get(b1)).intValue());
/*      */             
/*  742 */             if (paramM_DeclareWarData.nAggressor == Game.player.iCivID) {
/*  743 */               Game.getCiv(paramM_DeclareWarData.nDefender).updateArmyImgID();
/*  744 */               Game.getCiv(((Integer)paramM_DeclareWarData.aggressors.get(b1)).intValue()).updateArmyImgID();
/*      */             }
/*  746 */             else if (paramM_DeclareWarData.nDefender == Game.player.iCivID) {
/*  747 */               Game.getCiv(paramM_DeclareWarData.nAggressor).updateArmyImgID();
/*  748 */               Game.getCiv(((Integer)paramM_DeclareWarData.aggressors.get(b1)).intValue()).updateArmyImgID();
/*      */             }
/*  750 */             else if (((Integer)paramM_DeclareWarData.aggressors.get(b1)).intValue() == Game.player.iCivID) {
/*  751 */               Game.getCiv(paramM_DeclareWarData.nAggressor).updateArmyImgID();
/*  752 */               Game.getCiv(paramM_DeclareWarData.nDefender).updateArmyImgID();
/*      */               
/*  754 */               if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  755 */                 Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */                     {
/*      */                       public void update() {
/*  758 */                         ProvinceBorderManager.updateProvinceBorder();
/*      */                       }
/*      */                     });
/*      */               }
/*      */               
/*  763 */               Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */                   {
/*      */                     public void update() {
/*  766 */                       Game.menuManager.rebuildInGame_Wars();
/*      */                     }
/*      */                   });
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       }
/*  773 */     } catch (Exception exception) {
/*  774 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */     
/*  777 */     declareWar_NeighborsRelationChange(paramM_DeclareWarData.nAggressor, paramM_DeclareWarData.nDefender);
/*      */     
/*  779 */     if (paramM_DeclareWarData.nAggressor == Game.player.iCivID) {
/*  780 */       Game.getCiv(paramM_DeclareWarData.nDefender).updateArmyImgID();
/*      */       
/*  782 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  783 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */             {
/*      */               public void update() {
/*  786 */                 ProvinceBorderManager.updateProvinceBorder();
/*      */               }
/*      */             });
/*      */       }
/*      */       
/*  791 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */           {
/*      */             public void update() {
/*  794 */               Game.menuManager.rebuildInGame_Wars();
/*      */             }
/*      */           });
/*      */     }
/*  798 */     else if (paramM_DeclareWarData.nDefender == Game.player.iCivID) {
/*  799 */       Game.getCiv(paramM_DeclareWarData.nAggressor).updateArmyImgID();
/*      */       
/*  801 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(paramM_DeclareWarData.nAggressor).getCivName() + " - " + Game.getCiv(paramM_DeclareWarData.nAggressor).getCivName());
/*  802 */       InGame_Info.imgID = Images.infoWar;
/*      */       
/*  804 */       Game.addSimpleTask(new Game.SimpleTask("loadNextMusicWar")
/*      */           {
/*      */             public void update() {
/*  807 */               Game.soundsManager.loadNextMusicWar();
/*      */             }
/*      */           });
/*      */       
/*  811 */       Game.player.addMessage((PMessage)new PMessageWar(paramM_DeclareWarData.nAggressor, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/*  813 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  814 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */             {
/*      */               public void update() {
/*  817 */                 ProvinceBorderManager.updateProvinceBorder();
/*      */               }
/*      */             });
/*      */       }
/*      */       
/*  822 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */           {
/*      */             public void update() {
/*  825 */               Game.menuManager.rebuildInGame_Wars();
/*      */             }
/*      */           });
/*      */     } 
/*      */     
/*  830 */     if (Game.getCiv(paramM_DeclareWarData.nAggressor).getCapitalProvinceID() >= 0 && Game.getCiv(paramM_DeclareWarData.nDefender).getCapitalProvinceID() >= 0 && (GameValues.value.DRAW_DIPLOMACY_LINES_WAR_DECLARED || Game.player.iCivID == paramM_DeclareWarData.nAggressor || Game.player.iCivID == paramM_DeclareWarData.nDefender)) {
/*  831 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(paramM_DeclareWarData.nAggressor).getCapitalProvinceID(), Game.getCiv(paramM_DeclareWarData.nDefender).getCapitalProvinceID(), COLOR_WAR);
/*      */     }
/*      */     byte b;
/*  834 */     for (b = 0; b < paramM_DeclareWarData.defenders.size(); b++) {
/*  835 */       if (((Integer)paramM_DeclareWarData.defenders.get(b)).intValue() == Game.player.iCivID) {
/*  836 */         for (int i = paramM_DeclareWarData.aggressors.size() - 1; i >= 0; i--) {
/*  837 */           Game.getCiv(((Integer)paramM_DeclareWarData.aggressors.get(i)).intValue()).updateArmyImgID();
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/*  842 */     for (b = 0; b < paramM_DeclareWarData.aggressors.size(); b++) {
/*  843 */       if (((Integer)paramM_DeclareWarData.aggressors.get(b)).intValue() == Game.player.iCivID) {
/*  844 */         for (int i = paramM_DeclareWarData.defenders.size() - 1; i >= 0; i--) {
/*  845 */           Game.getCiv(((Integer)paramM_DeclareWarData.defenders.get(i)).intValue()).updateArmyImgID();
/*      */         }
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/*  852 */       if (paramM_DeclareWarData.nAggressor == Game.player.iCivID || paramM_DeclareWarData.nDefender == Game.player.iCivID) {
/*  853 */         if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  854 */           Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */               {
/*      */                 public void update() {
/*  857 */                   ProvinceBorderManager.updateProvinceBorder();
/*      */                 }
/*      */               });
/*      */         }
/*      */         
/*  862 */         Game.menuManager.rebuildInGame_Wars();
/*      */         
/*  864 */         InGame_Info.iCivID = paramM_DeclareWarData.nAggressor;
/*  865 */         InGame_Info.iCivID2 = paramM_DeclareWarData.nDefender;
/*      */         
/*  867 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(paramM_DeclareWarData.nAggressor).getCivName() + " - " + Game.getCiv(paramM_DeclareWarData.nAggressor).getCivName());
/*  868 */         InGame_Info.imgID = Images.infoWar;
/*      */         
/*  870 */         Game.soundsManager.loadNextMusicWar();
/*      */         
/*  872 */         Game.menuManager.WAR_TIME = CFG.currentTimeMillis;
/*      */       } 
/*  874 */     } catch (Exception exception) {
/*  875 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void declareWar_NeighborsRelationChange(int paramInt1, int paramInt2) {
/*      */     try {
/*  881 */       Civilization civilization = Game.getCiv(paramInt1);
/*      */       
/*  883 */       int i = -1;
/*      */       
/*  885 */       if (civilization.getCapitalProvinceID() >= 0) {
/*  886 */         i = civilization.getCapitalProvinceID();
/*  887 */       } else if (civilization.getNumOfProvinces() > 0) {
/*  888 */         i = civilization.getProvinceID(0);
/*      */       } 
/*      */       
/*  891 */       if (i < 0) {
/*      */         return;
/*      */       }
/*      */       
/*  895 */       ArrayList<Integer> arrayList = new ArrayList();
/*      */       
/*  897 */       for (byte b1 = 0; b1 < civilization.civNeighbors.civsSize; b1++) {
/*  898 */         if (!arrayList.contains(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID)) && ((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID != paramInt1 && ((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID != paramInt2) {
/*  899 */           arrayList.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID));
/*      */         }
/*      */         
/*  902 */         for (byte b = 0; b < (Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID)).civNeighbors.civsSize; b++) {
/*  903 */           if (!arrayList.contains(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID)).civNeighbors.civs.get(b)).civID)) && ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID)).civNeighbors.civs.get(b)).civID != paramInt1 && ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID)).civNeighbors.civs.get(b)).civID != paramInt2) {
/*  904 */             arrayList.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civilization.civNeighbors.civs.get(b1)).civID)).civNeighbors.civs.get(b)).civID));
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  909 */       float f = 0.0F; byte b2; int j;
/*  910 */       for (b2 = 0, j = arrayList.size(); b2 < j; b2++) {
/*  911 */         f = GameValues.aggressiveExpansion.DECLARE_WAR_RELATION_CHANGE_WITH_NEIGHBORS * (1.0F - Game.getDistance_PercOfMax(i, Game.getCiv(((Integer)arrayList.get(b2)).intValue()).getCapitalProvinceID()));
/*      */         
/*  913 */         (Game.getCiv(paramInt1)).diplomacy.updateRelation(paramInt1, ((Integer)arrayList.get(b2)).intValue(), f);
/*  914 */         (Game.getCiv(((Integer)arrayList.get(b2)).intValue())).diplomacy.updateRelation(((Integer)arrayList.get(b2)).intValue(), paramInt1, f);
/*      */       } 
/*  916 */     } catch (Exception exception) {
/*  917 */       CFG.exceptionStack(exception);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void declareWar_UpdateRelation(int paramInt1, int paramInt2) {
/*  922 */     if (paramInt1 == paramInt2) {
/*      */       return;
/*      */     }
/*      */     
/*      */     try {
/*  927 */       (Game.getCiv(paramInt1)).diplomacy.removeImproveRelations(paramInt2);
/*  928 */       (Game.getCiv(paramInt2)).diplomacy.removeImproveRelations(paramInt1);
/*  929 */     } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  963 */     (Game.getCiv(paramInt1)).diplomacy.setRelation_War(paramInt2, getRelationAtWar());
/*  964 */     (Game.getCiv(paramInt2)).diplomacy.setRelation_War(paramInt1, getRelationAtWar());
/*      */     
/*  966 */     if (Game.getCiv(paramInt1).getPuppetOfCivID() == paramInt2) {
/*  967 */       Game.getCiv(paramInt1).setPuppetOfCivID(paramInt1);
/*      */     }
/*      */     
/*  970 */     if (Game.getCiv(paramInt2).getPuppetOfCivID() == paramInt1) {
/*  971 */       Game.getCiv(paramInt2).setPuppetOfCivID(paramInt2);
/*      */     }
/*      */     
/*  974 */     if ((Game.getCiv(paramInt1)).diplomacy.haveAlliance(paramInt2)) {
/*  975 */       (Game.getCiv(paramInt1)).diplomacy.removeAlliance(paramInt2);
/*  976 */       (Game.getCiv(paramInt2)).diplomacy.removeAlliance(paramInt1);
/*      */     } 
/*      */     
/*  979 */     if ((Game.getCiv(paramInt2)).diplomacy.haveAlliance(paramInt1)) {
/*  980 */       (Game.getCiv(paramInt2)).diplomacy.removeAlliance(paramInt1);
/*  981 */       (Game.getCiv(paramInt1)).diplomacy.removeAlliance(paramInt2);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void declareWar_UpdateRelation_Peace(int paramInt1, int paramInt2, String paramString) {
/*  986 */     (Game.getCiv(paramInt1)).diplomacy.removeImproveRelations(paramInt2);
/*  987 */     (Game.getCiv(paramInt2)).diplomacy.removeImproveRelations(paramInt1);
/*      */     
/*  989 */     int i = 0;
/*      */     
/*  991 */     if (GameValues.peace.PEACE_RELATION_RANDOM * 100 != 0) {
/*      */       try {
/*  993 */         i = (int)(-GameValues.peace.PEACE_RELATION_RANDOM + Game.oR.nextInt(Math.abs(GameValues.peace.PEACE_RELATION_RANDOM * 2 * 100)) / 100.0F);
/*  994 */       } catch (Exception exception) {
/*  995 */         CFG.exceptionStack(exception);
/*      */       } 
/*      */     }
/*      */     
/*  999 */     (Game.getCiv(paramInt1)).diplomacy.setRelation_Peace(paramInt2, GameValues.peace.PEACE_RELATION + i, paramString);
/* 1000 */     (Game.getCiv(paramInt2)).diplomacy.setRelation_Peace(paramInt1, GameValues.peace.PEACE_RELATION + i, paramString);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final List<Integer> civAllies(int paramInt) {
/* 1006 */     ArrayList<Integer> arrayList = new ArrayList();
/*      */     
/* 1008 */     if ((Game.getCiv(paramInt)).diplomacy.alliance.size() > 0) {
/* 1009 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Game.getCiv(paramInt)).diplomacy.alliance.entrySet()) {
/* 1010 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt && !arrayList.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1011 */           arrayList.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1016 */     if (Game.ENABLE_CALL_VASSALS) {
/* 1017 */       for (byte b = 0; b < (Game.getCiv(paramInt)).diplomacy.iVassalsSize; b++) {
/* 1018 */         if (((Vassal)(Game.getCiv(paramInt)).diplomacy.lVassals.get(b)).c != paramInt && !arrayList.contains(Integer.valueOf(((Vassal)(Game.getCiv(paramInt)).diplomacy.lVassals.get(b)).c))) {
/* 1019 */           arrayList.add(Integer.valueOf(((Vassal)(Game.getCiv(paramInt)).diplomacy.lVassals.get(b)).c));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1024 */     for (int i = arrayList.size() - 1; i >= 0; i--) {
/* 1025 */       if (((Integer)arrayList.get(i)).intValue() < 1 || Game.getCiv(((Integer)arrayList.get(i)).intValue()).getNumOfProvinces() <= 0) {
/* 1026 */         arrayList.remove(i);
/*      */       }
/* 1028 */       else if (((Integer)arrayList.get(i)).intValue() == paramInt) {
/* 1029 */         arrayList.remove(i);
/*      */       } 
/*      */     } 
/*      */     
/* 1033 */     return arrayList;
/*      */   }
/*      */   
/*      */   public static final boolean isAlly(int paramInt1, int paramInt2) {
/* 1037 */     if (paramInt1 == paramInt2) {
/* 1038 */       return true;
/*      */     }
/*      */     
/* 1041 */     if ((Game.getCiv(paramInt1)).diplomacy.alliance.size() > 0) {
/* 1042 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Game.getCiv(paramInt1)).diplomacy.alliance.entrySet()) {
/* 1043 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID == paramInt2) {
/* 1044 */           return true;
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1049 */     for (byte b = 0; b < (Game.getCiv(paramInt1)).diplomacy.iVassalsSize; b++) {
/* 1050 */       if (((Vassal)(Game.getCiv(paramInt1)).diplomacy.lVassals.get(b)).c == paramInt2) {
/* 1051 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1055 */     if (Game.getCiv(paramInt1).getPuppetOfCivID() == paramInt2) {
/* 1056 */       return true;
/*      */     }
/*      */     
/* 1059 */     return false;
/*      */   }
/*      */   
/*      */   public static final boolean isAlly_AllianceCheck(int paramInt1, int paramInt2) {
/* 1063 */     if ((Game.getCiv(paramInt1)).diplomacy.alliance.size() > 0) {
/* 1064 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Game.getCiv(paramInt1)).diplomacy.alliance.entrySet()) {
/* 1065 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID == paramInt2) {
/* 1066 */           return true;
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1071 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final List<Integer> declareWar_AlliesAttacker(int paramInt1, int paramInt2) {
/* 1082 */     ArrayList<Integer> arrayList = new ArrayList();
/*      */     
/* 1084 */     if ((Game.getCiv(paramInt1)).diplomacy.alliance.size() > 0) {
/* 1085 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Game.getCiv(paramInt1)).diplomacy.alliance.entrySet()) {
/* 1086 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt1 && ((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt2 && !arrayList.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1087 */           arrayList.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1092 */     if (Game.ENABLE_CALL_VASSALS) {
/* 1093 */       for (byte b = 0; b < (Game.getCiv(paramInt1)).diplomacy.iVassalsSize; b++) {
/* 1094 */         if (((Vassal)(Game.getCiv(paramInt1)).diplomacy.lVassals.get(b)).c != paramInt1 && ((Vassal)(Game.getCiv(paramInt1)).diplomacy.lVassals.get(b)).c != paramInt2 && !arrayList.contains(Integer.valueOf(((Vassal)(Game.getCiv(paramInt1)).diplomacy.lVassals.get(b)).c))) {
/* 1095 */           arrayList.add(Integer.valueOf(((Vassal)(Game.getCiv(paramInt1)).diplomacy.lVassals.get(b)).c));
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1107 */     for (int i = arrayList.size() - 1; i >= 0; i--) {
/* 1108 */       if (((Integer)arrayList.get(i)).intValue() < 1 || Game.getCiv(((Integer)arrayList.get(i)).intValue()).getNumOfProvinces() <= 0) {
/* 1109 */         arrayList.remove(i);
/*      */       }
/* 1111 */       else if (((Integer)arrayList.get(i)).intValue() == paramInt1 || ((Integer)arrayList.get(i)).intValue() == paramInt2) {
/* 1112 */         arrayList.remove(i);
/*      */       } 
/*      */     } 
/*      */     
/* 1116 */     return arrayList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final List<Integer> declareWar_AlliesDefender(int paramInt1, int paramInt2) {
/* 1125 */     ArrayList<Integer> arrayList = new ArrayList();
/*      */     
/* 1127 */     Civilization civilization = Game.getCiv(paramInt1);
/*      */     
/* 1129 */     if (civilization.inAllianceSize > 0) {
/*      */       try {
/* 1131 */         for (byte b = 0; b < civilization.inAllianceSize; b++) {
/* 1132 */           if (!((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).isInAlliance(paramInt2))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 1137 */             if (((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).typeOfAlliance == 0) {
/* 1138 */               if (GameValues.hre.HRE_EMPEROR_WAR_DEFEND_HRE && ((Alliance)Game.alliancesSpecial
/* 1139 */                 .get(((Integer)civilization.inAlliance.get(b)).intValue())).iLeaderCivID > 0 && Game.getCiv(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).iLeaderCivID).getNumOfProvinces() > 0 && 
/* 1140 */                 !arrayList.contains(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).iLeaderCivID))) {
/* 1141 */                 arrayList.add(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).iLeaderCivID));
/*      */               }
/*      */ 
/*      */ 
/*      */               
/* 1146 */               if (GameValues.hre.HRE_ELECTORS_WAR_DEFEND_HRE) {
/* 1147 */                 for (byte b1 = 0; b1 < ((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).firstTier.size(); b1++) {
/* 1148 */                   if (!arrayList.contains(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).firstTier.get(b1)) && (
/* 1149 */                     (Integer)((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).firstTier.get(b1)).intValue() != paramInt1) {
/* 1150 */                     arrayList.add(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).firstTier.get(b1));
/*      */                   }
/*      */                 } 
/*      */               }
/*      */               
/* 1155 */               if (GameValues.hre.HRE_PRINCES_WAR_DEFEND_HRE) {
/* 1156 */                 for (byte b1 = 0; b1 < ((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).secondTier.size(); b1++) {
/* 1157 */                   if (!arrayList.contains(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).secondTier.get(b1)) && (
/* 1158 */                     (Integer)((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).secondTier.get(b1)).intValue() != paramInt1) {
/* 1159 */                     arrayList.add(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).secondTier.get(b1));
/*      */                   }
/*      */                 }
/*      */               
/*      */               }
/* 1164 */             } else if (((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).typeOfAlliance == 1) {
/* 1165 */               byte b1; for (b1 = 0; b1 < ((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).firstTier.size(); b1++) {
/* 1166 */                 if (!arrayList.contains(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).firstTier.get(b1)) && (
/* 1167 */                   (Integer)((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).firstTier.get(b1)).intValue() != paramInt1) {
/* 1168 */                   arrayList.add(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).firstTier.get(b1));
/*      */                 }
/*      */               } 
/*      */               
/* 1172 */               for (b1 = 0; b1 < ((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).secondTier.size(); b1++) {
/* 1173 */                 if (!arrayList.contains(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).secondTier.get(b1)) && (
/* 1174 */                   (Integer)((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).secondTier.get(b1)).intValue() != paramInt1) {
/* 1175 */                   arrayList.add(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).secondTier.get(b1));
/*      */                 }
/*      */               } 
/*      */               
/* 1179 */               if (!arrayList.contains(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).iLeaderCivID)) && ((Alliance)Game.alliancesSpecial
/* 1180 */                 .get(((Integer)civilization.inAlliance.get(b)).intValue())).iLeaderCivID != paramInt1)
/* 1181 */                 arrayList.add(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)civilization.inAlliance.get(b)).intValue())).iLeaderCivID)); 
/*      */             } 
/*      */           }
/*      */         } 
/* 1185 */       } catch (Exception exception) {
/* 1186 */         CFG.exceptionStack(exception);
/*      */       } 
/*      */     }
/*      */     
/* 1190 */     if (civilization.diplomacy.alliance.size() > 0) {
/* 1191 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : civilization.diplomacy.alliance.entrySet()) {
/* 1192 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt2 && ((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt1 && !arrayList.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1193 */           arrayList.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1198 */     if (civilization.diplomacy.defensivePact.size() > 0) {
/* 1199 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : civilization.diplomacy.defensivePact.entrySet()) {
/* 1200 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt2 && ((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt1 && !arrayList.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1201 */           arrayList.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1206 */     if (civilization.diplomacy.guaranteeByCivID.size() > 0) {
/* 1207 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : civilization.diplomacy.guaranteeByCivID.entrySet()) {
/* 1208 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt2 && ((Diplomacy.DiplomacyData)entry.getValue()).iCivID != paramInt1 && !arrayList.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1209 */           arrayList.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1214 */     if (Game.ENABLE_CALL_VASSALS) {
/* 1215 */       for (byte b = 0; b < civilization.diplomacy.iVassalsSize; b++) {
/* 1216 */         if (((Vassal)civilization.diplomacy.lVassals.get(b)).c != paramInt2 && ((Vassal)civilization.diplomacy.lVassals.get(b)).c != paramInt1 && !arrayList.contains(Integer.valueOf(((Vassal)civilization.diplomacy.lVassals.get(b)).c))) {
/* 1217 */           arrayList.add(Integer.valueOf(((Vassal)civilization.diplomacy.lVassals.get(b)).c));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1222 */     if (GameValues.vassal.LORD_AUTO_JOIN_VASSALS_DEFENSIVE_WAR && civilization
/* 1223 */       .getPuppetOfCivID() != paramInt1 && 
/* 1224 */       Game.getCiv(paramInt2).getPuppetOfCivID() != civilization.getPuppetOfCivID() && !arrayList.contains(Integer.valueOf(civilization.getPuppetOfCivID()))) {
/* 1225 */       arrayList.add(Integer.valueOf(civilization.getPuppetOfCivID()));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1230 */     for (int i = arrayList.size() - 1; i >= 0; i--) {
/* 1231 */       if (((Integer)arrayList.get(i)).intValue() < 1 || Game.getCiv(((Integer)arrayList.get(i)).intValue()).getNumOfProvinces() <= 0) {
/* 1232 */         arrayList.remove(i);
/*      */       }
/* 1234 */       else if (((Integer)arrayList.get(i)).intValue() == paramInt2 || ((Integer)arrayList.get(i)).intValue() == paramInt1) {
/* 1235 */         arrayList.remove(i);
/*      */       } 
/*      */     } 
/*      */     
/* 1239 */     return arrayList;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getRelationAtWar() {
/* 1245 */     return GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN - GameValues.diplomacy.DIPLOMACY_RELATIONS_WAR_EXTRA;
/*      */   }
/*      */   
/*      */   public static boolean isAtWar(int paramInt1, int paramInt2) {
/* 1249 */     return ((Game.getCiv(paramInt1)).diplomacy.getRelation(paramInt2) <= getRelationAtWar() || (paramInt1 < 0 && paramInt2 >= 0) || (paramInt1 >= 0 && paramInt2 < 0));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean sendInsult(int paramInt1, int paramInt2) {
/* 1255 */     return sendInsult(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final boolean sendInsult(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 1259 */     if (!paramBoolean) {
/* 1260 */       if ((Game.getCiv(paramInt1)).fLegacy < -GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_COST_LEGACY) {
/* 1261 */         return false;
/*      */       }
/* 1263 */       if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_SEND_INSULT_COST) {
/* 1264 */         return false;
/*      */       }
/*      */       
/* 1267 */       if (isAtWar(paramInt1, paramInt2)) {
/* 1268 */         return false;
/*      */       }
/*      */       
/* 1271 */       if (SteamMultiManager.isHost()) {
/* 1272 */         M_SendInsult.data.add(new M_DiplomacyData2(paramInt1, paramInt2));
/*      */       } else {
/*      */         
/* 1275 */         M_SendInsult.requestCommand(paramInt1, paramInt2);
/* 1276 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 1280 */     if (paramInt2 == Game.player.iCivID) {
/* 1281 */       Game.player.addMessage((PMessage)new PMessageInsult(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */     }
/*      */     
/* 1284 */     (Game.getCiv(paramInt1)).diplomacy.updateRelation(paramInt1, paramInt2, GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_DAMAGE);
/* 1285 */     (Game.getCiv(paramInt2)).diplomacy.updateRelation(paramInt2, paramInt1, GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_DAMAGE);
/*      */     
/* 1287 */     Game.getCiv(paramInt1).addLegacy(GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_COST_LEGACY);
/* 1288 */     (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_SEND_INSULT_COST;
/*      */     
/* 1290 */     if (paramInt1 == Game.player.iCivID) {
/* 1291 */       InGame_Info.iCivID = Game.player.iCivID;
/* 1292 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 1294 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("AnInsultHasBeenSent"), Game.lang.get("Opinion") + ": " + Game.lang.get("Opinion"));
/* 1295 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */       
/* 1297 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID(), COLOR_INSULT);
/*      */     } 
/*      */     
/* 1300 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean startEspionageMission(int paramInt) {
/* 1306 */     if ((Game.getCiv(Game.player.iCivID)).fGold < sendSpyCost(Game.player.iCivID, paramInt)) {
/* 1307 */       return false;
/*      */     }
/* 1309 */     if (Game.player.playerData.espionage.espionageMission_IsAdded(paramInt)) {
/* 1310 */       return false;
/*      */     }
/*      */     
/* 1313 */     (Game.getCiv(Game.player.iCivID)).fGold -= sendSpyCost(Game.player.iCivID, paramInt);
/*      */     
/* 1315 */     Game.player.playerData.espionage.addEspionageMission(paramInt);
/*      */     
/* 1317 */     return true;
/*      */   }
/*      */   
/*      */   public static final int sendSpyCost(int paramInt1, int paramInt2) {
/* 1321 */     return 
/*      */       
/* 1323 */       (int)((GameValues.spy.SEND_SPY_COST + Game.getCiv(paramInt2).getNumOfProvinces() * GameValues.spy.SEND_SPY_COST_PER_PROVINCE) * (1.0F + ((Game.getCiv(paramInt1)).diplomacy.isRival(paramInt2) ? -GameValues.spy.SEND_SPY_TO_RIVAL_COST_REDUCTION : 0.0F) + Game.getDistance_PercOfMax(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID()) * GameValues.spy.SEND_SPY_DISTANCE_COST_MODIFIER));
/*      */   }
/*      */   
/*      */   public static final int sendSpyTime(int paramInt1, int paramInt2) {
/* 1327 */     return 
/*      */       
/* 1329 */       (int)((GameValues.spy.SEND_SPY_TIME + Game.getCiv(paramInt2).getNumOfProvinces() * GameValues.spy.SEND_SPY_TIME_PER_PROVINCE) * (1.0F + ((Game.getCiv(paramInt1)).diplomacy.isRival(paramInt2) ? -GameValues.spy.SEND_SPY_TO_RIVAL_TIME_REDUCTION : 0.0F) + Game.getDistance_PercOfMax(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID()) * GameValues.spy.SEND_SPY_DISTANCE_TIME_MODIFIER));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean giftGold(int paramInt1, int paramInt2, int paramInt3) {
/* 1335 */     if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_GIFT_COST) {
/* 1336 */       return false;
/*      */     }
/*      */     
/* 1339 */     float f = paramInt3 * GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK;
/*      */     
/* 1341 */     if ((Game.getCiv(paramInt1)).fGold < f) {
/* 1342 */       return false;
/*      */     }
/*      */     
/* 1345 */     (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_GIFT_COST;
/*      */     
/* 1347 */     (Game.getCiv(paramInt1)).fGold -= f;
/* 1348 */     (Game.getCiv(paramInt2)).fGold += f;
/*      */     
/* 1350 */     if (!isAtWar(paramInt1, paramInt2)) {
/* 1351 */       (Game.getCiv(paramInt1)).diplomacy.setRelation(paramInt1, paramInt2, (Game.getCiv(paramInt1)).diplomacy.getRelation(paramInt2) + paramInt3 * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK);
/* 1352 */       (Game.getCiv(paramInt2)).diplomacy.setRelation(paramInt2, paramInt1, (Game.getCiv(paramInt2)).diplomacy.getRelation(paramInt1) + paramInt3 * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK);
/*      */     } 
/*      */     
/* 1355 */     if (paramInt2 == Game.player.iCivID) {
/* 1356 */       Game.player.addMessage((PMessage)new PMessageGift(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS, (int)f));
/*      */     }
/*      */     
/* 1359 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerAlliance(int paramInt1, int paramInt2) {
/* 1365 */     return offerAlliance(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final boolean offerAlliance(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 1369 */     if (paramBoolean) {
/* 1370 */       (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST;
/*      */       
/* 1372 */       if (paramInt2 == Game.player.iCivID) {
/* 1373 */         Game.player.addMessage((PMessage)new PMessageAlliance(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/*      */       
/* 1376 */       return true;
/*      */     } 
/*      */ 
/*      */     
/* 1380 */     if (Game.getCiv(paramInt2).getPuppetOfCivID() != paramInt2 && !M_Players.isPlayer(paramInt2) && !M_Players.isPlayer(paramInt1)) {
/* 1381 */       return false;
/*      */     }
/*      */     
/* 1384 */     if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST) {
/* 1385 */       return false;
/*      */     }
/*      */     
/* 1388 */     if (isAtWar(paramInt1, paramInt2)) {
/* 1389 */       return false;
/*      */     }
/*      */     
/* 1392 */     (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST;
/*      */     
/* 1394 */     if (paramInt2 == Game.player.iCivID) {
/* 1395 */       Game.player.addMessage((PMessage)new PMessageAlliance(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 1397 */       return true;
/*      */     } 
/* 1399 */     if (M_Players.isPlayer(paramInt2)) {
/* 1400 */       if (!getCanJoinNewAlliance(paramInt1) || !getCanJoinNewAlliance(paramInt2)) {
/* 1401 */         return false;
/*      */       }
/*      */       
/* 1404 */       M_AllianceOffer_Player.serializeCommand(paramInt1, paramInt2);
/* 1405 */       return true;
/*      */     } 
/*      */     
/* 1408 */     if (getAlliance_Score(paramInt1, paramInt2) >= 0) {
/* 1409 */       acceptAllianceOffer(paramInt1, paramInt2);
/*      */     } else {
/*      */       
/* 1412 */       declineAllianceOffer(paramInt1, paramInt2);
/*      */     } 
/* 1414 */     if (!SteamMultiManager.isHost()) {
/* 1415 */       M_Alliance.requestCommand(paramInt1, paramInt2);
/*      */     }
/*      */     
/* 1418 */     return true;
/*      */   }
/*      */   
/*      */   public static int getMaxNumberOfAlliances(int paramInt) {
/* 1422 */     return GameValues.diplomacy.BASE_MAX_NUM_OF_ALLIANCES + (Game.getCiv(paramInt)).civBonuses.MaxNumOfAlliances;
/*      */   }
/*      */   
/*      */   public static boolean getCanJoinNewAlliance(int paramInt) {
/* 1426 */     return (getMaxNumberOfAlliances(paramInt) > (Game.getCiv(paramInt)).diplomacy.alliance.size());
/*      */   }
/*      */   
/*      */   public static final void acceptAllianceOffer(int paramInt1, int paramInt2) {
/* 1430 */     acceptAllianceOffer(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final void acceptAllianceOffer(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 1434 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 1435 */       InGame_Info.iCivID = paramInt1;
/* 1436 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 1438 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("AllianceProposalAccepted"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/* 1439 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */       
/* 1441 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.ALLIANCE);
/*      */     } 
/*      */     
/* 1444 */     boolean bool = (M_Players.isPlayer(paramInt2) || paramInt2 == Game.player.iCivID) ? true : false;
/* 1445 */     addAlliance(paramInt1, paramInt2, 0, (paramBoolean || !SteamMultiManager.isHost() || bool));
/*      */     
/* 1447 */     if (paramInt1 != Game.player.iCivID && GameValues.value.DRAW_DIPLOMACY_LINES_WHEN_ALLIANCE_SIGNED && 
/* 1448 */       Game.getCiv(paramInt1).getCapitalProvinceID() >= 0 && Game.getCiv(paramInt2).getCapitalProvinceID() >= 0) {
/* 1449 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID(), COLOR_ALLIANCE);
/*      */     }
/*      */ 
/*      */     
/* 1453 */     (Game.getCiv(paramInt1)).aiCivDiplomacy.removePreparingForAllianceWithCivID(paramInt2);
/* 1454 */     (Game.getCiv(paramInt2)).aiCivDiplomacy.removePreparingForAllianceWithCivID(paramInt1);
/*      */     
/* 1456 */     if (!paramBoolean && bool) {
/* 1457 */       M_AllianceAccept_Player.serializeCommand(paramInt1, paramInt2);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void declineAllianceOffer(int paramInt1, int paramInt2) {
/* 1462 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 1463 */       InGame_Info.iCivID = paramInt1;
/* 1464 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 1466 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("AllianceProposalWasRejected"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/* 1467 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void addAlliance(int paramInt1, int paramInt2) {
/* 1472 */     addAlliance(paramInt1, paramInt2, 0, false);
/*      */   }
/*      */   
/*      */   public static final void addAlliance(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
/* 1476 */     if (paramInt1 == paramInt2) {
/*      */       return;
/*      */     }
/*      */     
/* 1480 */     if (isAtWar(paramInt1, paramInt2)) {
/*      */       return;
/*      */     }
/*      */     
/* 1484 */     boolean bool = (Game.getCiv(paramInt1)).diplomacy.haveAlliance(paramInt2);
/* 1485 */     byte b = (GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES_EXTRA_RANDOM > 0) ? Game.oR.nextInt(GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES_EXTRA_RANDOM) : 0;
/* 1486 */     int i = Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES + b;
/*      */     
/* 1488 */     if (paramInt3 > 0) {
/* 1489 */       i = paramInt3;
/* 1490 */       if (!bool) {
/* 1491 */         (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST;
/*      */       }
/*      */     } 
/*      */     
/* 1495 */     if (!paramBoolean) {
/* 1496 */       if (!getCanJoinNewAlliance(paramInt1)) {
/*      */         return;
/*      */       }
/*      */       
/* 1500 */       if (!getCanJoinNewAlliance(paramInt2)) {
/*      */         return;
/*      */       }
/*      */       
/* 1504 */       if (SteamMultiManager.isHost()) {
/* 1505 */         M_Alliance.data.add(new M_DiplomacyData(paramInt1, paramInt2, i));
/*      */       }
/*      */     } 
/* 1508 */     (Game.getCiv(paramInt1)).diplomacy.addAlliance(paramInt2, i);
/* 1509 */     (Game.getCiv(paramInt2)).diplomacy.addAlliance(paramInt1, i);
/*      */     
/* 1511 */     if (paramInt1 == Game.player.iCivID) {
/* 1512 */       Game.getCiv(paramInt2).updateArmyImgID();
/* 1513 */       Game.player.fog.updateFogOfWar_Civ(paramInt2);
/*      */     }
/* 1515 */     else if (paramInt2 == Game.player.iCivID) {
/* 1516 */       Game.getCiv(paramInt1).updateArmyImgID();
/* 1517 */       Game.player.fog.updateFogOfWar_Civ(paramInt1);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void removeAlliance(int paramInt1, int paramInt2) {
/* 1522 */     (Game.getCiv(paramInt1)).diplomacy.removeAlliance(paramInt2);
/* 1523 */     (Game.getCiv(paramInt2)).diplomacy.removeAlliance(paramInt1);
/*      */     
/* 1525 */     if (paramInt1 == Game.player.iCivID) {
/* 1526 */       Game.getCiv(paramInt2).updateArmyImgID();
/* 1527 */       Game.player.fog.updateFogOfWar_Civ(paramInt2);
/*      */     }
/* 1529 */     else if (paramInt2 == Game.player.iCivID) {
/* 1530 */       Game.getCiv(paramInt1).updateArmyImgID();
/* 1531 */       Game.player.fog.updateFogOfWar_Civ(paramInt1);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getAlliance_Score_BASE_VALUE(int paramInt1, int paramInt2) {
/* 1538 */     return GameValues.diplomacy.ALLIANCE_SCORE_BASE_VALUE * Math.max(GameValues.diplomacy.ALLIANCE_SCORE_BASE_RANK_SCORE_MIN, Math.min(GameValues.diplomacy.ALLIANCE_SCORE_BASE_RANK_SCORE_MAX, (Game.getCiv(paramInt2)).iCivRankScore / (Game.getCiv(paramInt1)).iCivRankScore));
/*      */   }
/*      */   
/*      */   public static final float getAlliance_Score_SameRivals(int paramInt1, int paramInt2) {
/* 1542 */     float f = 0.0F;
/*      */     
/* 1544 */     if ((Game.getCiv(paramInt1)).diplomacy.rivals.size() > 0) {
/* 1545 */       Iterator<Map.Entry> iterator = (Game.getCiv(paramInt1)).diplomacy.rivals.entrySet().iterator();
/*      */ 
/*      */       
/* 1548 */       while (iterator.hasNext()) {
/* 1549 */         Diplomacy.DiplomacyData diplomacyData = (Diplomacy.DiplomacyData)((Map.Entry)iterator.next()).getValue();
/*      */         
/* 1551 */         if ((Game.getCiv(paramInt2)).diplomacy.isRival(diplomacyData.iCivID)) {
/* 1552 */           f += GameValues.diplomacy.ALLIANCE_SCORE_PER_SAME_RIVAL;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1557 */     return f;
/*      */   }
/*      */   
/*      */   public static final int getAlliance_Score(int paramInt1, int paramInt2) {
/* 1561 */     if (!getCanJoinNewAlliance(paramInt1) || !getCanJoinNewAlliance(paramInt2)) {
/* 1562 */       return GameValues.diplomacy.ALLIANCE_SCORE_MAX_NUM_OF_ALLIANCES;
/*      */     }
/*      */     
/* 1565 */     if ((Game.getCiv(paramInt1)).diplomacy.isAtWar()) {
/* 1566 */       return (int)GameValues.diplomacy.ALLIANCE_SCORE_AT_WAR;
/*      */     }
/*      */     
/* 1569 */     return 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1586 */       (int)(getAlliance_Score_BASE_VALUE(paramInt1, paramInt2) + (Game.getCiv(paramInt2)).diplomacy.getRelation(paramInt1) * GameValues.diplomacy.ALLIANCE_SCORE_PER_RELATION + GameValues.diplomacy.ALLIANCE_SCORE_DISTANCE * Game.getDistance_PercOfMax(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID()) + ((Game.getCiv(paramInt2)).diplomacy.isRival(paramInt1) ? GameValues.diplomacy.ALLIANCE_SCORE_RIVALS : 0.0F) + ((Game.getCiv(paramInt1)).diplomacy.isRival(paramInt2) ? GameValues.diplomacy.ALLIANCE_SCORE_RIVALS : 0.0F) + getAlliance_Score_SameRivals(paramInt1, paramInt2) + ((Game.getCiv(paramInt2).getPuppetOfCivID() == paramInt1) ? GameValues.diplomacy.ALLIANCE_SCORE_FOR_VASSAL_OF_CIV : 0.0F) + Game.getCiv(paramInt1).getAggressiveExpansion() * GameValues.diplomacy.ALLIANCE_SCORE_PER_AGGRESSIVE_EXPANSION + ((Game.getCiv(paramInt1).getReligionID() != Game.getCiv(paramInt2).getReligionID()) ? (((Game.religionManager.getReligion(Game.getCiv(paramInt1).getReligionID())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(paramInt2).getReligionID())).ReligionGroupID) ? GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_RELIGION_GROUP : GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_RELIGION) : 0.0F) + ((Game.getCiv(paramInt1).getIdeologyID() != Game.getCiv(paramInt2).getIdeologyID()) ? (((Game.ideologiesManager.getIdeology(Game.getCiv(paramInt1).getIdeologyID())).GOV_GROUP_ID != (Game.ideologiesManager.getIdeology(Game.getCiv(paramInt2).getIdeologyID())).GOV_GROUP_ID) ? GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_GOVERNMENT_GROUP : GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_GOVERNMENT) : 0.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getDefensivePact_Score_BASE_VALUE(int paramInt1, int paramInt2) {
/* 1592 */     return GameValues.diplomacy.DEFENSIVE_PACT_SCORE_BASE_VALUE * Math.max(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_BASE_RANK_SCORE_MIN, Math.min(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_BASE_RANK_SCORE_MAX, (Game.getCiv(paramInt2)).iCivRankScore / (Game.getCiv(paramInt1)).iCivRankScore));
/*      */   }
/*      */   
/*      */   public static final float getDefensivePact_Score_SameRivals(int paramInt1, int paramInt2) {
/* 1596 */     float f = 0.0F;
/*      */     
/* 1598 */     if ((Game.getCiv(paramInt1)).diplomacy.rivals.size() > 0) {
/* 1599 */       Iterator<Map.Entry> iterator = (Game.getCiv(paramInt1)).diplomacy.rivals.entrySet().iterator();
/*      */ 
/*      */       
/* 1602 */       while (iterator.hasNext()) {
/* 1603 */         Diplomacy.DiplomacyData diplomacyData = (Diplomacy.DiplomacyData)((Map.Entry)iterator.next()).getValue();
/*      */         
/* 1605 */         if ((Game.getCiv(paramInt2)).diplomacy.isRival(diplomacyData.iCivID)) {
/* 1606 */           f += GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_SAME_RIVAL;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1611 */     return f;
/*      */   }
/*      */   
/*      */   public static final int getDefensivePact_Score(int paramInt1, int paramInt2) {
/* 1615 */     if ((Game.getCiv(paramInt1)).diplomacy.isAtWar()) {
/* 1616 */       return (int)GameValues.diplomacy.DEFENSIVE_PACT_SCORE_AT_WAR;
/*      */     }
/*      */     
/* 1619 */     return 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1637 */       (int)(getDefensivePact_Score_BASE_VALUE(paramInt1, paramInt2) + (Game.getCiv(paramInt2)).diplomacy.getRelation(paramInt1) * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_RELATION + GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DISTANCE * Game.getDistance_PercOfMax(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID()) + ((Game.getCiv(paramInt2)).diplomacy.isRival(paramInt1) ? GameValues.diplomacy.DEFENSIVE_PACT_SCORE_RIVALS : 0.0F) + ((Game.getCiv(paramInt1)).diplomacy.isRival(paramInt2) ? GameValues.diplomacy.DEFENSIVE_PACT_SCORE_RIVALS : 0.0F) + getDefensivePact_Score_SameRivals(paramInt1, paramInt2) + Game.getCiv(paramInt1).getAggressiveExpansion() * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_AGGRESSIVE_EXPANSION + ((Game.getCiv(paramInt1)).diplomacy.defensivePact.size() + (Game.getCiv(paramInt2)).diplomacy.defensivePact.size()) * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_DEFENSIVE_PACT + ((Game.getCiv(paramInt1).getReligionID() != Game.getCiv(paramInt2).getReligionID()) ? (((Game.religionManager.getReligion(Game.getCiv(paramInt1).getReligionID())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(paramInt2).getReligionID())).ReligionGroupID) ? GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_RELIGION_GROUP : GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_RELIGION) : 0.0F) + ((Game.getCiv(paramInt1).getIdeologyID() != Game.getCiv(paramInt2).getIdeologyID()) ? (((Game.ideologiesManager.getIdeology(Game.getCiv(paramInt1).getIdeologyID())).GOV_GROUP_ID != (Game.ideologiesManager.getIdeology(Game.getCiv(paramInt2).getIdeologyID())).GOV_GROUP_ID) ? GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_GOVERNMENT_GROUP : GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_GOVERNMENT) : 0.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getNonAggression_Score_BASE_VALUE(int paramInt1, int paramInt2) {
/* 1645 */     return GameValues.diplomacy.NON_AGGRESSION_SCORE_BASE_VALUE * Math.max(GameValues.diplomacy.NON_AGGRESSION_SCORE_BASE_RANK_SCORE_MIN, Math.min(GameValues.diplomacy.NON_AGGRESSION_SCORE_BASE_RANK_SCORE_MAX, (Game.getCiv(paramInt2)).iCivRankScore / (Game.getCiv(paramInt1)).iCivRankScore));
/*      */   }
/*      */   
/*      */   public static final float getNonAggression_Score_SameRivals(int paramInt1, int paramInt2) {
/* 1649 */     float f = 0.0F;
/*      */     
/* 1651 */     if ((Game.getCiv(paramInt1)).diplomacy.rivals.size() > 0) {
/* 1652 */       Iterator<Map.Entry> iterator = (Game.getCiv(paramInt1)).diplomacy.rivals.entrySet().iterator();
/*      */ 
/*      */       
/* 1655 */       while (iterator.hasNext()) {
/* 1656 */         Diplomacy.DiplomacyData diplomacyData = (Diplomacy.DiplomacyData)((Map.Entry)iterator.next()).getValue();
/*      */         
/* 1658 */         if ((Game.getCiv(paramInt2)).diplomacy.isRival(diplomacyData.iCivID)) {
/* 1659 */           f += GameValues.diplomacy.NON_AGGRESSION_SCORE_PER_SAME_RIVAL;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1664 */     return f;
/*      */   }
/*      */   
/*      */   public static final int getNonAggression_Score(int paramInt1, int paramInt2) {
/* 1668 */     if ((Game.getCiv(paramInt1)).diplomacy.isAtWar()) {
/* 1669 */       return (int)GameValues.diplomacy.NON_AGGRESSION_SCORE_AT_WAR;
/*      */     }
/*      */     
/* 1672 */     return 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1688 */       (int)(getDefensivePact_Score_BASE_VALUE(paramInt1, paramInt2) + (Game.getCiv(paramInt2)).diplomacy.getRelation(paramInt1) * GameValues.diplomacy.NON_AGGRESSION_SCORE_PER_RELATION + GameValues.diplomacy.NON_AGGRESSION_SCORE_DISTANCE * Game.getDistance_PercOfMax(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID()) + ((Game.getCiv(paramInt2)).diplomacy.isRival(paramInt1) ? GameValues.diplomacy.NON_AGGRESSION_SCORE_RIVALS : 0.0F) + ((Game.getCiv(paramInt1)).diplomacy.isRival(paramInt2) ? GameValues.diplomacy.NON_AGGRESSION_SCORE_RIVALS : 0.0F) + ((Game.getCiv(paramInt1)).diplomacy.nonAggressionPact.size() + (Game.getCiv(paramInt2)).diplomacy.nonAggressionPact.size()) * GameValues.diplomacy.NON_AGGRESSION_SCORE_PER_NON_AGGRESSION_PACTS + getNonAggression_Score_SameRivals(paramInt1, paramInt2) + ((Game.getCiv(paramInt1).getReligionID() != Game.getCiv(paramInt2).getReligionID()) ? (((Game.religionManager.getReligion(Game.getCiv(paramInt1).getReligionID())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(paramInt2).getReligionID())).ReligionGroupID) ? GameValues.diplomacy.NON_AGGRESSION_SCORE_DIFFERENT_RELIGION_GROUP : GameValues.diplomacy.NON_AGGRESSION_SCORE_DIFFERENT_RELIGION) : 0.0F) + ((Game.getCiv(paramInt1).getIdeologyID() != Game.getCiv(paramInt2).getIdeologyID()) ? (((Game.ideologiesManager.getIdeology(Game.getCiv(paramInt1).getIdeologyID())).GOV_GROUP_ID != (Game.ideologiesManager.getIdeology(Game.getCiv(paramInt2).getIdeologyID())).GOV_GROUP_ID) ? GameValues.diplomacy.NON_AGGRESSION_SCORE_DIFFERENT_GOVERNMENT_GROUP : GameValues.diplomacy.NON_AGGRESSION_SCORE_DIFFERENT_GOVERNMENT) : 0.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void addVassal(int paramInt1, int paramInt2) {
/* 1696 */     if (paramInt1 == paramInt2) {
/*      */       return;
/*      */     }
/*      */     
/* 1700 */     if (isAtWar(paramInt1, paramInt2)) {
/*      */       return;
/*      */     }
/*      */     
/* 1704 */     Game.getCiv(paramInt2).setPuppetOfCivID(paramInt1);
/*      */     
/* 1706 */     if (paramInt1 == Game.player.iCivID) {
/* 1707 */       Game.getCiv(paramInt2).updateArmyImgID();
/* 1708 */       Game.player.fog.updateFogOfWar_Civ(paramInt2);
/*      */     }
/* 1710 */     else if (paramInt2 == Game.player.iCivID) {
/* 1711 */       Game.getCiv(paramInt1).updateArmyImgID();
/* 1712 */       Game.player.fog.updateFogOfWar_Civ(paramInt1);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void removeVassal(int paramInt) {
/* 1717 */     if (Game.getCiv(paramInt).getPuppetOfCivID() != paramInt) {
/* 1718 */       int i = Game.getCiv(paramInt).getPuppetOfCivID();
/*      */       
/* 1720 */       Game.getCiv(paramInt).setPuppetOfCivID(paramInt);
/*      */       
/* 1722 */       if (paramInt == Game.player.iCivID) {
/* 1723 */         Game.getCiv(i).updateArmyImgID();
/* 1724 */         Game.player.fog.updateFogOfWar_Civ(i);
/*      */       }
/* 1726 */       else if (i == Game.player.iCivID) {
/* 1727 */         Game.getCiv(paramInt).updateArmyImgID();
/* 1728 */         Game.player.fog.updateFogOfWar_Civ(paramInt);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void addTruce(int paramInt1, int paramInt2) {
/* 1736 */     if (paramInt1 == paramInt2) {
/*      */       return;
/*      */     }
/*      */     
/* 1740 */     if (isAtWar(paramInt1, paramInt2)) {
/*      */       return;
/*      */     }
/*      */     
/* 1744 */     (Game.getCiv(paramInt1)).diplomacy.addTruce(paramInt2, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_TRUCE_EXPIRES);
/* 1745 */     (Game.getCiv(paramInt2)).diplomacy.addTruce(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_TRUCE_EXPIRES);
/*      */   }
/*      */   
/*      */   public static final void removeTruce(int paramInt1, int paramInt2) {
/* 1749 */     (Game.getCiv(paramInt1)).diplomacy.removeTruce(paramInt2);
/* 1750 */     (Game.getCiv(paramInt2)).diplomacy.removeTruce(paramInt1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerDefensivePact(int paramInt1, int paramInt2) {
/* 1756 */     return offerDefensivePact(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final boolean offerDefensivePact(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 1760 */     if (paramBoolean) {
/* 1761 */       (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST;
/*      */       
/* 1763 */       if (paramInt2 == Game.player.iCivID) {
/* 1764 */         Game.player.addMessage((PMessage)new PMessageDefensivePact(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/*      */       
/* 1767 */       return true;
/*      */     } 
/*      */     
/* 1770 */     if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST) {
/* 1771 */       return false;
/*      */     }
/*      */     
/* 1774 */     if (isAtWar(paramInt1, paramInt2)) {
/* 1775 */       return false;
/*      */     }
/*      */     
/* 1778 */     (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST;
/*      */     
/* 1780 */     if (paramInt2 == Game.player.iCivID) {
/* 1781 */       Game.player.addMessage((PMessage)new PMessageDefensivePact(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 1783 */       return true;
/*      */     } 
/* 1785 */     if (M_Players.isPlayer(paramInt2)) {
/* 1786 */       M_DefensivePactOffer_Player.serializeCommand(paramInt1, paramInt2);
/* 1787 */       return true;
/*      */     } 
/*      */     
/* 1790 */     if (getDefensivePact_Score(paramInt1, paramInt2) >= 0) {
/* 1791 */       acceptDefensivePactOffer(paramInt1, paramInt2);
/*      */     } else {
/*      */       
/* 1794 */       declineDefensivePactOffer(paramInt1, paramInt2);
/*      */     } 
/*      */     
/* 1797 */     if (!SteamMultiManager.isHost()) {
/* 1798 */       M_DefensivePact.requestCommand(paramInt1, paramInt2);
/*      */     }
/*      */     
/* 1801 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptDefensivePactOffer(int paramInt1, int paramInt2) {
/* 1805 */     acceptDefensivePactOffer(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final void acceptDefensivePactOffer(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 1809 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 1810 */       InGame_Info.iCivID = paramInt1;
/* 1811 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 1813 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("DefensivePact"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/* 1814 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 1817 */     boolean bool = (M_Players.isPlayer(paramInt2) || paramInt2 == Game.player.iCivID) ? true : false;
/* 1818 */     addDefensivePact(paramInt1, paramInt2, 0, (paramBoolean || !SteamMultiManager.isHost() || bool));
/*      */     
/* 1820 */     if (paramInt1 != Game.player.iCivID && GameValues.value.DRAW_DIPLOMACY_LINES_WHEN_DEFENSIVE_PACT_SIGNED && 
/* 1821 */       Game.getCiv(paramInt1).getCapitalProvinceID() >= 0 && Game.getCiv(paramInt2).getCapitalProvinceID() >= 0) {
/* 1822 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID(), COLOR_DEFENSIVE_PACT);
/*      */     }
/*      */     
/* 1825 */     if (!paramBoolean && bool) {
/* 1826 */       M_DefensivePactAccept_Player.serializeCommand(paramInt1, paramInt2);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void declineDefensivePactOffer(int paramInt1, int paramInt2) {
/* 1832 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 1833 */       InGame_Info.iCivID = paramInt1;
/* 1834 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 1836 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("ProposalWasRejected"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/* 1837 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void addDefensivePact(int paramInt1, int paramInt2) {
/* 1842 */     addDefensivePact(paramInt1, paramInt2, 0, false);
/*      */   }
/*      */   
/*      */   public static final void addDefensivePact(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
/* 1846 */     if (paramInt1 == paramInt2) {
/*      */       return;
/*      */     }
/*      */     
/* 1850 */     if (isAtWar(paramInt1, paramInt2)) {
/*      */       return;
/*      */     }
/*      */     
/* 1854 */     boolean bool = (Game.getCiv(paramInt1)).diplomacy.haveDefensivePact(paramInt2);
/* 1855 */     int i = Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_EXPIRES;
/*      */     
/* 1857 */     if (paramInt3 > 0) {
/* 1858 */       i = paramInt3;
/* 1859 */       if (!bool) {
/* 1860 */         (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST;
/*      */       }
/*      */     } 
/*      */     
/* 1864 */     if (!paramBoolean && SteamMultiManager.isHost()) {
/* 1865 */       M_DefensivePact.data.add(new M_DiplomacyData(paramInt1, paramInt2, i));
/*      */     }
/*      */     
/* 1868 */     (Game.getCiv(paramInt1)).diplomacy.addDefensivePact(paramInt2, i);
/* 1869 */     (Game.getCiv(paramInt2)).diplomacy.addDefensivePact(paramInt1, i);
/*      */   }
/*      */   
/*      */   public static final void removeDefensivePact(int paramInt1, int paramInt2) {
/* 1873 */     (Game.getCiv(paramInt1)).diplomacy.removeDefensivePact(paramInt2);
/* 1874 */     (Game.getCiv(paramInt2)).diplomacy.removeDefensivePact(paramInt1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerNonAggressionPact(int paramInt1, int paramInt2) {
/* 1880 */     return offerNonAggressionPact(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final boolean offerNonAggressionPact(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 1884 */     if (paramBoolean) {
/* 1885 */       (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_COST;
/*      */       
/* 1887 */       if (paramInt2 == Game.player.iCivID) {
/* 1888 */         Game.player.addMessage((PMessage)new PMessageNonAggressionPact(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/*      */       
/* 1891 */       return true;
/*      */     } 
/*      */     
/* 1894 */     if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_COST) {
/* 1895 */       return false;
/*      */     }
/*      */     
/* 1898 */     if (isAtWar(paramInt1, paramInt2)) {
/* 1899 */       return false;
/*      */     }
/*      */     
/* 1902 */     (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_COST;
/*      */     
/* 1904 */     if (paramInt2 == Game.player.iCivID) {
/* 1905 */       Game.player.addMessage((PMessage)new PMessageNonAggressionPact(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 1907 */       return true;
/*      */     } 
/* 1909 */     if (M_Players.isPlayer(paramInt2)) {
/* 1910 */       M_NonAggressionPactOffer_Player.serializeCommand(paramInt1, paramInt2);
/* 1911 */       return true;
/*      */     } 
/*      */     
/* 1914 */     if (getNonAggression_Score(paramInt1, paramInt2) >= 0) {
/* 1915 */       acceptNonAggressionOffer(paramInt1, paramInt2);
/*      */     } else {
/*      */       
/* 1918 */       declineNonAggressionOffer(paramInt1, paramInt2);
/*      */     } 
/*      */     
/* 1921 */     if (!SteamMultiManager.isHost()) {
/* 1922 */       M_NonAggressionPact.requestCommand(paramInt1, paramInt2);
/*      */     }
/*      */     
/* 1925 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptNonAggressionOffer(int paramInt1, int paramInt2) {
/* 1929 */     acceptNonAggressionOffer(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final void acceptNonAggressionOffer(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 1933 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 1934 */       InGame_Info.iCivID = paramInt1;
/* 1935 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 1937 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("NonAggressionPact"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/* 1938 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 1941 */     boolean bool = (M_Players.isPlayer(paramInt2) || paramInt2 == Game.player.iCivID) ? true : false;
/* 1942 */     addNonAggressionPact(paramInt1, paramInt2, 0, (paramBoolean || !SteamMultiManager.isHost() || bool));
/*      */     
/* 1944 */     if (paramInt1 != Game.player.iCivID && GameValues.value.DRAW_DIPLOMACY_LINES_WHEN_NON_AGGRESSION_SIGNED && 
/* 1945 */       Game.getCiv(paramInt1).getCapitalProvinceID() >= 0 && Game.getCiv(paramInt2).getCapitalProvinceID() >= 0) {
/* 1946 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID(), COLOR_NON_AGGRESSION_PACT);
/*      */     }
/*      */     
/* 1949 */     if (!paramBoolean && bool) {
/* 1950 */       M_NonAggressionPactAccept_Player.serializeCommand(paramInt1, paramInt2);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void declineNonAggressionOffer(int paramInt1, int paramInt2) {
/* 1956 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 1957 */       InGame_Info.iCivID = paramInt1;
/* 1958 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 1960 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("ProposalWasRejected"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/* 1961 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void addNonAggressionPact(int paramInt1, int paramInt2) {
/* 1967 */     addNonAggressionPact(paramInt1, paramInt2, 0, false);
/*      */   }
/*      */   
/*      */   public static final void addNonAggressionPact(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
/* 1971 */     if (paramInt1 == paramInt2) {
/*      */       return;
/*      */     }
/*      */     
/* 1975 */     if (isAtWar(paramInt1, paramInt2)) {
/*      */       return;
/*      */     }
/*      */     
/* 1979 */     boolean bool = (Game.getCiv(paramInt1)).diplomacy.haveNonAggressionPact(paramInt2);
/* 1980 */     int i = Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_EXPIRES;
/*      */     
/* 1982 */     if (paramInt3 > 0) {
/* 1983 */       i = paramInt3;
/* 1984 */       if (!bool) {
/* 1985 */         (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_COST;
/*      */       }
/*      */     } 
/*      */     
/* 1989 */     if (!paramBoolean && SteamMultiManager.isHost()) {
/* 1990 */       M_NonAggressionPact.data.add(new M_DiplomacyData(paramInt1, paramInt2, i));
/*      */     }
/*      */     
/* 1993 */     (Game.getCiv(paramInt1)).diplomacy.addNonAggressionPact(paramInt2, i);
/* 1994 */     (Game.getCiv(paramInt2)).diplomacy.addNonAggressionPact(paramInt1, i);
/*      */   }
/*      */   
/*      */   public static final void removeNonAggressionPact(int paramInt1, int paramInt2) {
/* 1998 */     (Game.getCiv(paramInt1)).diplomacy.removeNonAggressionPact(paramInt2);
/* 1999 */     (Game.getCiv(paramInt2)).diplomacy.removeNonAggressionPact(paramInt1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerMilitaryAccess(int paramInt1, int paramInt2) {
/* 2005 */     return offerMilitaryAccess(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final boolean offerMilitaryAccess(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 2009 */     if (paramBoolean) {
/* 2010 */       (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_OFFER_MILITARY_ACCESS_COST;
/* 2011 */       acceptOfferMilitaryAccess(paramInt1, paramInt2, true);
/* 2012 */       return true;
/*      */     } 
/*      */     
/* 2015 */     if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_OFFER_MILITARY_ACCESS_COST) {
/* 2016 */       return false;
/*      */     }
/*      */     
/* 2019 */     if (isAtWar(paramInt1, paramInt2)) {
/* 2020 */       return false;
/*      */     }
/*      */     
/* 2023 */     (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_OFFER_MILITARY_ACCESS_COST;
/*      */     
/* 2025 */     if (M_Players.isPlayer(paramInt2)) {
/* 2026 */       acceptOfferMilitaryAccess(paramInt1, paramInt2, true);
/* 2027 */       M_OfferMilitaryAccess_Player.serializeCommand(paramInt1, paramInt2);
/* 2028 */       return true;
/*      */     } 
/*      */     
/* 2031 */     acceptOfferMilitaryAccess(paramInt1, paramInt2, !SteamMultiManager.isHost());
/*      */     
/* 2033 */     if (!SteamMultiManager.isHost()) {
/* 2034 */       M_OfferMilitaryAccess.requestCommand(paramInt1, paramInt2);
/*      */     }
/*      */     
/* 2037 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean demandMilitaryAccess(int paramInt1, int paramInt2) {
/* 2043 */     return demandMilitaryAccess(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final void acceptOfferMilitaryAccess(int paramInt1, int paramInt2) {
/* 2047 */     acceptOfferMilitaryAccess(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final void acceptOfferMilitaryAccess(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 2051 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 2052 */       InGame_Info.iCivID = paramInt2;
/* 2053 */       InGame_Info.iCivID2 = paramInt1;
/*      */       
/* 2055 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("MilitaryAccess"), Game.getCiv(paramInt2).getCivName() + " - " + Game.getCiv(paramInt2).getCivName());
/* 2056 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 2059 */     addMilitaryAccess(paramInt2, paramInt1, 0, paramBoolean);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean demandMilitaryAccess(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 2065 */     if (paramBoolean) {
/* 2066 */       (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST;
/*      */       
/* 2068 */       if (paramInt2 == Game.player.iCivID) {
/* 2069 */         Game.player.addMessage((PMessage)new PMessageDemandMilitaryAccess(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/*      */       
/* 2072 */       return true;
/*      */     } 
/*      */     
/* 2075 */     if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST) {
/* 2076 */       return false;
/*      */     }
/*      */     
/* 2079 */     if (isAtWar(paramInt1, paramInt2)) {
/* 2080 */       return false;
/*      */     }
/*      */     
/* 2083 */     (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST;
/*      */     
/* 2085 */     if (paramInt2 == Game.player.iCivID) {
/* 2086 */       Game.player.addMessage((PMessage)new PMessageDemandMilitaryAccess(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 2088 */       return true;
/*      */     } 
/* 2090 */     if (M_Players.isPlayer(paramInt2)) {
/* 2091 */       M_DemandMilitaryAccess_Player.serializeCommand(paramInt1, paramInt2);
/* 2092 */       return true;
/*      */     } 
/*      */     
/* 2095 */     if ((Game.getCiv(paramInt1)).diplomacy.getRelation(paramInt2) < (Game.aiValuesDiplomacy.AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW + (
/* 2096 */       (Game.getCiv(paramInt2)).diplomacy.isRival(paramInt1) ? Game.aiValuesDiplomacy.AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_RIVAL : 0) + (
/* 2097 */       (Game.getCiv(paramInt1).getReligionID() != Game.getCiv(paramInt2).getReligionID()) ? Game.aiValuesDiplomacy.AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_DIFFERENT_RELIGION : 0) + (
/* 2098 */       (Game.getCiv(paramInt1).getIdeologyID() != Game.getCiv(paramInt2).getIdeologyID()) ? Game.aiValuesDiplomacy.AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_DIFFERENT_GOVERNMENT : 0))) {
/*      */       
/* 2100 */       if (paramInt1 == Game.player.iCivID) {
/* 2101 */         Game.player.addMessage((PMessage)new PMessageMilitaryAccessRefused(paramInt2, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/*      */       
/* 2104 */       if (!SteamMultiManager.isHost()) {
/* 2105 */         M_DemandMilitaryAccess.requestCommand(paramInt1, paramInt2);
/*      */       }
/*      */       
/* 2108 */       return false;
/*      */     } 
/*      */     
/* 2111 */     acceptDemandMilitaryAccess(paramInt1, paramInt2);
/*      */     
/* 2113 */     if (!SteamMultiManager.isHost()) {
/* 2114 */       M_DemandMilitaryAccess.requestCommand(paramInt1, paramInt2);
/*      */     }
/*      */     
/* 2117 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptDemandMilitaryAccess(int paramInt1, int paramInt2) {
/* 2121 */     acceptDemandMilitaryAccess(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final void acceptDemandMilitaryAccess(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 2125 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 2126 */       InGame_Info.iCivID = paramInt1;
/* 2127 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 2129 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("MilitaryAccess"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/* 2130 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 2133 */     boolean bool = (M_Players.isPlayer(paramInt2) || paramInt2 == Game.player.iCivID) ? true : false;
/* 2134 */     addMilitaryAccess(paramInt1, paramInt2, 0, (paramBoolean || !SteamMultiManager.isHost() || bool));
/*      */     
/* 2136 */     if (!paramBoolean && bool) {
/* 2137 */       M_DemandMilitaryAccessAccept_Player.serializeCommand(paramInt1, paramInt2);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean addMilitaryAccess(int paramInt1, int paramInt2) {
/* 2143 */     return addMilitaryAccess(paramInt1, paramInt2, 0, false);
/*      */   }
/*      */   
/*      */   public static final boolean addMilitaryAccess(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
/* 2147 */     if (paramInt1 == paramInt2) {
/* 2148 */       return false;
/*      */     }
/*      */     
/* 2151 */     if (isAtWar(paramInt1, paramInt2)) {
/* 2152 */       return false;
/*      */     }
/*      */     
/* 2155 */     boolean bool = (Game.getCiv(paramInt1)).diplomacy.haveMilitaryAccess(paramInt2);
/* 2156 */     int i = Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MILITARY_ACCESS_EXPIRES;
/*      */     
/* 2158 */     if (paramInt3 > 0) {
/* 2159 */       i = paramInt3;
/*      */     }
/*      */     
/* 2162 */     if (!paramBoolean && SteamMultiManager.isHost()) {
/* 2163 */       M_OfferMilitaryAccess.data.add(new M_DiplomacyData(paramInt1, paramInt2, i));
/*      */     }
/*      */     
/* 2166 */     (Game.getCiv(paramInt1)).diplomacy.addMilitaryAccess(paramInt2, i);
/*      */     
/* 2168 */     return true;
/*      */   }
/*      */   
/*      */   public static final void removeMilitaryAccess(int paramInt1, int paramInt2) {
/* 2172 */     (Game.getCiv(paramInt1)).diplomacy.removeMilitaryAccess(paramInt2);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerGuarantee(int paramInt1, int paramInt2) {
/* 2178 */     return offerGuarantee(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final boolean offerGuarantee(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 2182 */     if (paramBoolean) {
/* 2183 */       (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_GUARANTEE_COST;
/*      */       
/* 2185 */       if (paramInt2 == Game.player.iCivID) {
/* 2186 */         Game.player.addMessage((PMessage)new PMessageGuarantee(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/*      */       
/* 2189 */       return true;
/*      */     } 
/*      */     
/* 2192 */     if ((Game.getCiv(paramInt1)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_GUARANTEE_COST) {
/* 2193 */       return false;
/*      */     }
/*      */     
/* 2196 */     if (isAtWar(paramInt1, paramInt2)) {
/* 2197 */       return false;
/*      */     }
/*      */     
/* 2200 */     (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_GUARANTEE_COST;
/*      */     
/* 2202 */     if (paramInt2 == Game.player.iCivID) {
/* 2203 */       Game.player.addMessage((PMessage)new PMessageGuarantee(paramInt1, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 2205 */       return true;
/*      */     } 
/* 2207 */     if (M_Players.isPlayer(paramInt2)) {
/* 2208 */       M_GuaranteeOffer_Player.serializeCommand(paramInt1, paramInt2);
/* 2209 */       return true;
/*      */     } 
/*      */     
/* 2212 */     acceptGuaranteeOffer(paramInt1, paramInt2);
/*      */     
/* 2214 */     if (!SteamMultiManager.isHost()) {
/* 2215 */       M_Guarantee.requestCommand(paramInt1, paramInt2);
/*      */     }
/*      */     
/* 2218 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptGuaranteeOffer(int paramInt1, int paramInt2) {
/* 2222 */     acceptGuaranteeOffer(paramInt1, paramInt2, false);
/*      */   }
/*      */   
/*      */   public static final void acceptGuaranteeOffer(int paramInt1, int paramInt2, boolean paramBoolean) {
/* 2226 */     if (paramInt1 == Game.player.iCivID || paramInt2 == Game.player.iCivID) {
/* 2227 */       InGame_Info.iCivID = paramInt1;
/* 2228 */       InGame_Info.iCivID2 = paramInt2;
/*      */       
/* 2230 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("GuaranteeIndependence"), Game.getCiv(paramInt1).getCivName() + " - " + Game.getCiv(paramInt1).getCivName());
/* 2231 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 2234 */     boolean bool = (M_Players.isPlayer(paramInt2) || paramInt2 == Game.player.iCivID) ? true : false;
/* 2235 */     addGuarantee(paramInt1, paramInt2, 0, (paramBoolean || !SteamMultiManager.isHost() || bool));
/*      */     
/* 2237 */     if (!paramBoolean && bool) {
/* 2238 */       M_GuaranteeAccept_Player.serializeCommand(paramInt1, paramInt2);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void addGuarantee(int paramInt1, int paramInt2) {
/* 2244 */     addGuarantee(paramInt1, paramInt2, 0, false);
/*      */   }
/*      */   
/*      */   public static final void addGuarantee(int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
/* 2248 */     if (paramInt1 == paramInt2) {
/*      */       return;
/*      */     }
/*      */     
/* 2252 */     if (isAtWar(paramInt1, paramInt2)) {
/*      */       return;
/*      */     }
/*      */     
/* 2256 */     boolean bool = (Game.getCiv(paramInt1)).diplomacy.haveGuarantee(paramInt2);
/* 2257 */     int i = Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_GUARANTEE_EXPIRES;
/*      */     
/* 2259 */     if (paramInt3 > 0) {
/* 2260 */       i = paramInt3;
/* 2261 */       if (!bool) {
/* 2262 */         (Game.getCiv(paramInt1)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_GUARANTEE_COST;
/*      */       }
/*      */     } 
/*      */     
/* 2266 */     if (!paramBoolean && SteamMultiManager.isHost()) {
/* 2267 */       M_Guarantee.data.add(new M_DiplomacyData(paramInt1, paramInt2, i));
/*      */     }
/*      */     
/* 2270 */     (Game.getCiv(paramInt1)).diplomacy.addGuarantee(paramInt2, i);
/* 2271 */     (Game.getCiv(paramInt2)).diplomacy.addGuaranteeByCivID(paramInt1, i);
/*      */   }
/*      */   
/*      */   public static final void removeGuarantee(int paramInt1, int paramInt2) {
/* 2275 */     (Game.getCiv(paramInt1)).diplomacy.removeGuarantee(paramInt2);
/* 2276 */     (Game.getCiv(paramInt2)).diplomacy.removeGuaranteeByCivID(paramInt1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean whitePeace(String paramString) {
/*      */     try {
/* 2283 */       if (WarManager.lWars.containsKey(paramString)) {
/* 2284 */         ((War)WarManager.lWars.get(paramString)).peaceTreaty();
/*      */         
/* 2286 */         WarManager.lWars.remove(paramString);
/*      */       } 
/* 2288 */     } catch (Exception exception) {
/* 2289 */       CFG.exceptionStack(exception);
/* 2290 */       return false;
/*      */     } 
/*      */ 
/*      */     
/* 2294 */     return true;
/*      */   }
/*      */   
/*      */   public static final boolean surrenderWar(String paramString, int paramInt) {
/*      */     try {
/* 2299 */       if (WarManager.lWars.containsKey(paramString) && (((WarCivilization)((War)WarManager.lWars.get(paramString)).lAggressors.get(0)).iCivID == paramInt || ((WarCivilization)((War)WarManager.lWars.get(paramString)).lDefenders.get(0)).iCivID == paramInt)) {
/* 2300 */         ((War)WarManager.lWars.get(paramString)).warScore = (((War)WarManager.lWars.get(paramString)).isAggressor(paramInt) ? -1 : true) * GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE * 2.0F;
/*      */         
/* 2302 */         AI_PeaceTreaty.peaceTreaty(paramString, ((War)WarManager.lWars.get(paramString)).isDefender(paramInt) ? ((WarCivilization)((War)WarManager.lWars.get(paramString)).lAggressors.get(0)).iCivID : ((WarCivilization)((War)WarManager.lWars.get(paramString)).lDefenders.get(0)).iCivID, paramInt);
/*      */       } 
/* 2304 */     } catch (Exception exception) {
/* 2305 */       CFG.exceptionStack(exception);
/* 2306 */       return false;
/*      */     } 
/*      */ 
/*      */     
/* 2310 */     return true;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\diplomacy\DiplomacyManager.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */