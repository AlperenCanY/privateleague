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
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DiplomacyData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_DiplomacyData2;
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
/*   49 */   public static final Color COLOR_WAR = new Color(0.78431374F, 0.1254902F, 0.14117648F, 1.0F);
/*   50 */   public static final Color COLOR_INSULT = new Color(0.8627451F, 0.39215687F, 0.0F, 1.0F);
/*      */   
/*   52 */   public static final Color COLOR_ALLIANCE = new Color(0.0F, 0.627451F, 1.0F, 1.0F);
/*   53 */   public static final Color COLOR_DEFENSIVE_PACT = new Color(0.41960785F, 0.23529412F, 0.7490196F, 1.0F);
/*   54 */   public static final Color COLOR_NON_AGGRESSION_PACT = new Color(0.78431374F, 0.78431374F, 0.19607843F, 1.0F);
/*   55 */   public static final Color COLOR_MILITARY_ACCESS = new Color(0.08627451F, 0.08627451F, 0.5411765F, 1.0F);
/*   56 */   public static final Color COLOR_GUARANTEE = new Color(0.74509805F, 0.23529412F, 0.6156863F, 1.0F);
/*   57 */   public static final Color COLOR_PEACE = new Color(0.78431374F, 0.92156863F, 0.7254902F, 1.0F);
/*   58 */   public static final Color COLOR_SPY = new Color(0.8235294F, 0.4117647F, 0.13725491F, 1.0F);
/*      */   
/*   60 */   public static final Color COLOR_RED = new Color(0.70980394F, 0.17254902F, 0.1254902F, 1.0F);
/*   61 */   public static final Color COLOR_NEUTRAL = new Color(0.92156863F, 0.9411765F, 0.8627451F, 1.0F);
/*   62 */   public static final Color COLOR_GREEN = new Color(0.27450982F, 0.50980395F, 0.23529412F, 1.0F);
/*      */   
/*   64 */   public static final Color COLOR_BATTLE = new Color(0.64705884F, 0.078431375F, 0.039215688F, 0.75F);
/*      */   
/*      */   public static long lTime;
/*      */   public static final int ANIMATION_TIME = 500;
/*      */   public static boolean inAnimation = false;
/*   69 */   public static float fAnimationPerc = 0.0F;
/*      */   
/*      */   public static final void updateInAnimation() {
/*   72 */     if (lTime + 500L >= CFG.currentTimeMillis) {
/*   73 */       inAnimation = true;
/*   74 */       fAnimationPerc = Math.min(1.0F, (float)(CFG.currentTimeMillis - lTime) / 500.0F);
/*      */     } else {
/*   76 */       inAnimation = false;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void updateAnimationTime() {
/*   81 */     lTime = CFG.currentTimeMillis;
/*   82 */     inAnimation = true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getOpinion_String(int iOpinion) {
/*   88 */     if (iOpinion <= getRelationAtWar()) {
/*   89 */       return Game.lang.get("AtWar");
/*      */     }
/*   91 */     if (iOpinion < GameValues.diplomacy.DIPLOMACY_RELATION_UNFAVORABLE) {
/*   92 */       return Game.lang.get("Unfavorable");
/*      */     }
/*   94 */     if (iOpinion < GameValues.diplomacy.DIPLOMACY_RELATION_STRAINED) {
/*   95 */       return Game.lang.get("Strained");
/*      */     }
/*   97 */     if (iOpinion < GameValues.diplomacy.DIPLOMACY_RELATION_DETACHED) {
/*   98 */       return Game.lang.get("Detached");
/*      */     }
/*  100 */     if (iOpinion < GameValues.diplomacy.DIPLOMACY_RELATION_NEUTRAL) {
/*  101 */       return Game.lang.get("Neutral");
/*      */     }
/*  103 */     if (iOpinion < GameValues.diplomacy.DIPLOMACY_RELATION_WARM) {
/*  104 */       return Game.lang.get("Warm");
/*      */     }
/*  106 */     if (iOpinion < GameValues.diplomacy.DIPLOMACY_RELATION_COOPERATIVE) {
/*  107 */       return Game.lang.get("Cooperative");
/*      */     }
/*      */     
/*  110 */     return Game.lang.get("Supportive");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Color getOpinion_Color(int iOpinion) {
/*  117 */     if (iOpinion < -15) {
/*  118 */       return COLOR_RED;
/*      */     }
/*  120 */     if (iOpinion < 15) {
/*  121 */       return COLOR_NEUTRAL;
/*      */     }
/*      */     
/*  124 */     return COLOR_GREEN;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getRelationImprove(int iFromCivID, int iCivB) {
/*  130 */     return (GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_VALUE + GameValues.diplomacy.DIPLOMACY_IMPROVE_RELATIONS_VALUE_PRESTIGE * Math.min(1.0F, (Game.getCiv(iFromCivID)).iCivRankScore / (Game.getCiv(iCivB)).iCivRankScore)) * (1.0F + (Game.getCiv(iFromCivID)).civBonuses.ImproveRelationsModifier / 100.0F);
/*      */   }
/*      */   
/*      */   public static final float getRelationDamage(int iFromCivID, int iCivB) {
/*  134 */     return GameValues.diplomacy.DIPLOMACY_DAMAGE_RELATIONS_VALUE;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getInsult() {
/*  140 */     switch (Game.oR.nextInt(5)) {
/*      */       case 0:
/*  142 */         return Game.lang.get("WeWillClaimBothYourLivesAndYourFreedom");
/*      */       case 1:
/*  144 */         return Game.lang.get("YourCivilizationWillCrumbleAndWeShallDanceUponTheRuinsOfYourFormerGreatness");
/*      */       case 2:
/*  146 */         return Game.lang.get("WellSnatchAwayYourMightLeavingYourCivilizationInTheShadowsOfItsFormerSelf");
/*      */       case 3:
/*  148 */         return Game.lang.get("PrepareForTheDemiseOfYourSovereigntyForWeWillSeizeIt");
/*      */     } 
/*  150 */     return Game.lang.get("YourStandingWillBeReducedToRuinsAndWeShallRevelInYourDownfall");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getInsult(int id) {
/*  156 */     switch (id % 5) {
/*      */       case 0:
/*  158 */         return Game.lang.get("WeWillClaimBothYourLivesAndYourFreedom");
/*      */       case 1:
/*  160 */         return Game.lang.get("YourCivilizationWillCrumbleAndWeShallDanceUponTheRuinsOfYourFormerGreatness");
/*      */       case 2:
/*  162 */         return Game.lang.get("WellSnatchAwayYourMightLeavingYourCivilizationInTheShadowsOfItsFormerSelf");
/*      */       case 3:
/*  164 */         return Game.lang.get("PrepareForTheDemiseOfYourSovereigntyForWeWillSeizeIt");
/*      */     } 
/*  166 */     return Game.lang.get("YourStandingWillBeReducedToRuinsAndWeShallRevelInYourDownfall");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getWarMessage() {
/*  172 */     switch (Game.oR.nextInt(7)) {
/*      */       case 0:
/*  174 */         return Game.lang.get("WitnessTheMightOfMyForcesAsWeDeclareWarUponYouForYourWeaknessCannotWithstandOurStrength");
/*      */       case 1:
/*  176 */         return Game.lang.get("BraceYourselfForIDeclareWarUponYouToAssertMyRightfulAuthorityOverYourTerritories");
/*      */       case 2:
/*  178 */         return Game.lang.get("ThisWarIsTheDestinyYouCannotEscapeAsWeRiseToCrushYourFeebleResistance");
/*      */       case 3:
/*  180 */         return Game.lang.get("YourLandsWillBeReshapedUnderOurBannerAsWarIsDeclaredToSecureOurRightfulDominion");
/*      */       case 4:
/*  182 */         return Game.lang.get("PrepareForTheMarchOfOurArmiesAsWeDeclareWarToAssertOurDominanceOverYourLands");
/*      */       case 5:
/*  184 */         return Game.lang.get("TheDrumsOfWarBeatLoudlyAnnouncingTheBeginningOfYourDemiseUnderOurRule");
/*      */     } 
/*  186 */     return Game.lang.get("TheBannersOfWarUnfurlMarkingTheBeginningOfTheEndForYourInsignificantCivilization");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final String getWarMessage(int id) {
/*  192 */     switch (id % 7) {
/*      */       case 0:
/*  194 */         return Game.lang.get("WitnessTheMightOfMyForcesAsWeDeclareWarUponYouForYourWeaknessCannotWithstandOurStrength");
/*      */       case 1:
/*  196 */         return Game.lang.get("BraceYourselfForIDeclareWarUponYouToAssertMyRightfulAuthorityOverYourTerritories");
/*      */       case 2:
/*  198 */         return Game.lang.get("ThisWarIsTheDestinyYouCannotEscapeAsWeRiseToCrushYourFeebleResistance");
/*      */       case 3:
/*  200 */         return Game.lang.get("YourLandsWillBeReshapedUnderOurBannerAsWarIsDeclaredToSecureOurRightfulDominion");
/*      */       case 4:
/*  202 */         return Game.lang.get("PrepareForTheMarchOfOurArmiesAsWeDeclareWarToAssertOurDominanceOverYourLands");
/*      */       case 5:
/*  204 */         return Game.lang.get("TheDrumsOfWarBeatLoudlyAnnouncingTheBeginningOfYourDemiseUnderOurRule");
/*      */     } 
/*  206 */     return Game.lang.get("TheBannersOfWarUnfurlMarkingTheBeginningOfTheEndForYourInsignificantCivilization");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateAfterRemoveCiv(int iCivID) {
/*  214 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/*      */       try {
/*  216 */         (Game.getCiv(i)).diplomacy.updateRelationsAfterRemoveCiv(iCivID);
/*  217 */         (Game.getCiv(i)).diplomacy.updateTruceAfterRemoveCiv(iCivID);
/*  218 */         (Game.getCiv(i)).diplomacy.updateDefensivePactAfterRemoveCiv(iCivID);
/*  219 */         (Game.getCiv(i)).diplomacy.updateNonAggressionPactAfterRemoveCiv(iCivID);
/*  220 */         (Game.getCiv(i)).diplomacy.updateGuaranteeAfterRemoveCiv(iCivID);
/*  221 */         (Game.getCiv(i)).diplomacy.updateGuaranteeByCivIDAfterRemoveCiv(iCivID);
/*  222 */         (Game.getCiv(i)).diplomacy.updateAllianceAfterRemoveCiv(iCivID);
/*  223 */         (Game.getCiv(i)).diplomacy.updateMilitaryAccessAfterRemoveCiv(iCivID);
/*  224 */       } catch (Exception ex) {
/*  225 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean willJoinWar(int iCivID, int iToWarOfCivID) {
/*  233 */     if (Game.getCiv(iCivID).getPuppetOfCivID() == iToWarOfCivID) {
/*  234 */       return true;
/*      */     }
/*      */     
/*  237 */     return false;
/*      */   }
/*      */   
/*      */   public static final void declareWar(int iCivA, int iCivB) {
/*      */     try {
/*  242 */       declareWar(iCivA, iCivB, false, new ArrayList<>());
/*  243 */     } catch (Exception ex) {
/*  244 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final boolean declareWar(int civA, int civWarDeclaredOn, boolean free, List<Integer> callToWar) {
/*  249 */     return declareWar(civA, civWarDeclaredOn, free, callToWar, false);
/*      */   }
/*      */   
/*      */   public static final boolean declareWar(int civA, int civWarDeclaredOn, boolean free, List<Integer> callToWar, boolean isCoalition) {
/*  253 */     if (civA == civWarDeclaredOn) {
/*  254 */       return false;
/*      */     }
/*      */     
/*  257 */     if (Game.getCiv(civA).getNumOfProvinces() <= 0 || Game.getCiv(civWarDeclaredOn).getNumOfProvinces() <= 0) {
/*  258 */       return false;
/*      */     }
/*      */     
/*  261 */     if (civA == Game.player.iCivID && !SteamMultiManager.isHost()) {
/*  262 */       M_DeclareWarRequest.serializeDeclareWarRequest(new M_DeclareWarRequest.M_DeclareWarRequestData(civA, civWarDeclaredOn, callToWar));
/*  263 */       return false;
/*      */     } 
/*      */     
/*  266 */     if (!free) {
/*  267 */       if ((Game.getCiv(civA)).diplomacy.getRelation(civWarDeclaredOn) > GameValues.war.RELATIONS_TO_DECLARE_WAR) {
/*  268 */         return false;
/*      */       }
/*  270 */       if ((Game.getCiv(civA)).diplomacy.haveNonAggressionPact(civWarDeclaredOn)) {
/*  271 */         return false;
/*      */       }
/*  273 */       if ((Game.getCiv(civA)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST) {
/*  274 */         return false;
/*      */       }
/*  276 */       if ((Game.getCiv(civA)).diplomacy.haveAlliance(civWarDeclaredOn) || (Game.getCiv(civWarDeclaredOn)).diplomacy.haveAlliance(civA)) {
/*  277 */         return false;
/*      */       }
/*      */       
/*  280 */       (Game.getCiv(civA)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST;
/*      */     } 
/*      */     
/*  283 */     if ((Game.getCiv(civA)).diplomacy.truce.containsKey(Integer.valueOf(civWarDeclaredOn))) {
/*  284 */       if (((Diplomacy.DiplomacyData)(Game.getCiv(civA)).diplomacy.truce.get(Integer.valueOf(civWarDeclaredOn))).iTurnID < Game_Calendar.TURN_ID || free) {
/*  285 */         (Game.getCiv(civA)).diplomacy.truce.remove(Integer.valueOf(civWarDeclaredOn));
/*  286 */         (Game.getCiv(civWarDeclaredOn)).diplomacy.truce.remove(Integer.valueOf(civA));
/*      */       } else {
/*      */         
/*  289 */         return false;
/*      */       } 
/*      */     }
/*      */     
/*  293 */     boolean conquerVassal = (Game.getCiv(civWarDeclaredOn).getPuppetOfCivID() == civA);
/*      */ 
/*      */     
/*      */     try {
/*  297 */       if ((Game.getCiv(civA)).diplomacy.alliance.containsKey(Integer.valueOf(civWarDeclaredOn))) {
/*  298 */         (Game.getCiv(civA)).diplomacy.alliance.remove(Integer.valueOf(civWarDeclaredOn));
/*      */       }
/*  300 */       if ((Game.getCiv(civWarDeclaredOn)).diplomacy.alliance.containsKey(Integer.valueOf(civA))) {
/*  301 */         (Game.getCiv(civWarDeclaredOn)).diplomacy.alliance.remove(Integer.valueOf(civA));
/*      */       }
/*      */       
/*  304 */       if ((Game.getCiv(civA)).diplomacy.defensivePact.containsKey(Integer.valueOf(civWarDeclaredOn))) {
/*  305 */         (Game.getCiv(civA)).diplomacy.defensivePact.remove(Integer.valueOf(civWarDeclaredOn));
/*      */       }
/*  307 */       if ((Game.getCiv(civWarDeclaredOn)).diplomacy.defensivePact.containsKey(Integer.valueOf(civA))) {
/*  308 */         (Game.getCiv(civWarDeclaredOn)).diplomacy.defensivePact.remove(Integer.valueOf(civA));
/*      */       }
/*      */       
/*  311 */       if ((Game.getCiv(civA)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(civWarDeclaredOn))) {
/*  312 */         (Game.getCiv(civA)).diplomacy.nonAggressionPact.remove(Integer.valueOf(civWarDeclaredOn));
/*      */       }
/*  314 */       if ((Game.getCiv(civWarDeclaredOn)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(civA))) {
/*  315 */         (Game.getCiv(civWarDeclaredOn)).diplomacy.nonAggressionPact.remove(Integer.valueOf(civA));
/*      */       }
/*      */       
/*  318 */       if ((Game.getCiv(civA)).diplomacy.guarantee.containsKey(Integer.valueOf(civWarDeclaredOn))) {
/*  319 */         (Game.getCiv(civA)).diplomacy.guarantee.remove(Integer.valueOf(civWarDeclaredOn));
/*      */       }
/*  321 */       if ((Game.getCiv(civWarDeclaredOn)).diplomacy.guarantee.containsKey(Integer.valueOf(civA))) {
/*  322 */         (Game.getCiv(civWarDeclaredOn)).diplomacy.guarantee.remove(Integer.valueOf(civA));
/*      */       }
/*      */       
/*  325 */       if ((Game.getCiv(civA)).diplomacy.militaryAccess.containsKey(Integer.valueOf(civWarDeclaredOn))) {
/*  326 */         (Game.getCiv(civA)).diplomacy.militaryAccess.remove(Integer.valueOf(civWarDeclaredOn));
/*      */       }
/*  328 */       if ((Game.getCiv(civWarDeclaredOn)).diplomacy.militaryAccess.containsKey(Integer.valueOf(civA))) {
/*  329 */         (Game.getCiv(civWarDeclaredOn)).diplomacy.militaryAccess.remove(Integer.valueOf(civA));
/*      */       }
/*  331 */     } catch (Exception ex) {
/*  332 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  336 */       Game.getCiv(civA).addAggressiveExpansion(GameValues.aggressiveExpansion.AE_DECLARE_WAR);
/*  337 */     } catch (Exception ex) {
/*  338 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  342 */       declareWar_UpdateRelation(civA, civWarDeclaredOn);
/*  343 */     } catch (Exception ex) {
/*  344 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  347 */     String warKey = WarManager.addWar(civA, civWarDeclaredOn, conquerVassal, isCoalition, null);
/*      */     
/*  349 */     if (warKey == null) {
/*  350 */       return false;
/*      */     }
/*  352 */     List<Integer> alliesA = new ArrayList<>();
/*      */     
/*      */     try {
/*  355 */       alliesA = declareWar_AlliesDefender(civWarDeclaredOn, civA);
/*      */       
/*  357 */       if (alliesA.size() > 0 && 
/*  358 */         warKey != null) {
/*  359 */         int j; for (j = 0; j < alliesA.size(); j++) {
/*  360 */           ((War)WarManager.lWars.get(warKey)).addDefender(((Integer)alliesA.get(j)).intValue());
/*      */           
/*  362 */           if (civA == Game.player.iCivID) {
/*  363 */             Game.getCiv(civWarDeclaredOn).updateArmyImgID();
/*  364 */             Game.getCiv(((Integer)alliesA.get(j)).intValue()).updateArmyImgID();
/*      */           }
/*  366 */           else if (civWarDeclaredOn == Game.player.iCivID) {
/*  367 */             Game.getCiv(civA).updateArmyImgID();
/*  368 */             Game.getCiv(((Integer)alliesA.get(j)).intValue()).updateArmyImgID();
/*      */           }
/*  370 */           else if (((Integer)alliesA.get(j)).intValue() == Game.player.iCivID) {
/*  371 */             for (int a = callToWar.size() - 1; a >= 0; a--) {
/*  372 */               Game.getCiv(((Integer)callToWar.get(a)).intValue()).updateArmyImgID();
/*      */             }
/*      */             
/*  375 */             Game.getCiv(civA).updateArmyImgID();
/*  376 */             Game.getCiv(civWarDeclaredOn).updateArmyImgID();
/*      */             
/*  378 */             Game.player.addMessage((PMessage)new PMessageWar(civA, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             
/*  380 */             Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(civA).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/*  381 */             InGame_Info.imgID = Images.infoWar;
/*      */             
/*  383 */             Game.soundsManager.loadNextMusicWar();
/*      */             
/*  385 */             if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  386 */               Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */                   {
/*      */                     public void update() {
/*  389 */                       ProvinceBorderManager.updateProvinceBorder();
/*      */                     }
/*      */                   });
/*      */             }
/*      */             
/*  394 */             Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */                 {
/*      */                   public void update() {
/*  397 */                     Game.menuManager.rebuildInGame_Wars();
/*      */                   }
/*      */                 });
/*      */           } 
/*      */         } 
/*      */         
/*  403 */         for (j = 0; j < callToWar.size(); j++) {
/*  404 */           if (((Integer)callToWar.get(j)).intValue() == Game.player.iCivID) {
/*  405 */             for (int a = 0; a < alliesA.size(); a++) {
/*  406 */               Game.getCiv(((Integer)alliesA.get(a)).intValue()).updateArmyImgID();
/*      */             }
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*  413 */     } catch (Exception ex) {
/*  414 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  418 */       if (callToWar.size() > 0 && 
/*  419 */         warKey != null) {
/*  420 */         for (int j = 0; j < callToWar.size(); j++) {
/*  421 */           if (((Integer)callToWar.get(j)).intValue() == Game.player.iCivID) {
/*  422 */             Game.player.addMessage((PMessage)new PMessageCallToWar(civA, warKey, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             
/*  424 */             callToWar.remove(j);
/*  425 */             j--;
/*      */           } else {
/*      */             
/*  428 */             ((War)WarManager.lWars.get(warKey)).addAggressor(((Integer)callToWar.get(j)).intValue());
/*      */             
/*  430 */             if (civA == Game.player.iCivID) {
/*  431 */               Game.getCiv(civWarDeclaredOn).updateArmyImgID();
/*  432 */               Game.getCiv(((Integer)callToWar.get(j)).intValue()).updateArmyImgID();
/*      */             }
/*  434 */             else if (civWarDeclaredOn == Game.player.iCivID) {
/*  435 */               Game.getCiv(civA).updateArmyImgID();
/*  436 */               Game.getCiv(((Integer)callToWar.get(j)).intValue()).updateArmyImgID();
/*      */             }
/*  438 */             else if (((Integer)callToWar.get(j)).intValue() == Game.player.iCivID) {
/*  439 */               Game.getCiv(civA).updateArmyImgID();
/*  440 */               Game.getCiv(civWarDeclaredOn).updateArmyImgID();
/*      */ 
/*      */ 
/*      */               
/*  444 */               if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  445 */                 Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */                     {
/*      */                       public void update() {
/*  448 */                         ProvinceBorderManager.updateProvinceBorder();
/*      */                       }
/*      */                     });
/*      */               }
/*      */               
/*  453 */               Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */                   {
/*      */                     public void update() {
/*  456 */                       Game.menuManager.rebuildInGame_Wars();
/*      */                     }
/*      */                   });
/*      */             }
/*      */           
/*      */           } 
/*      */         } 
/*      */       }
/*  464 */     } catch (Exception ex) {
/*  465 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  468 */     if (SteamMultiManager.isHost()) {
/*  469 */       M_DeclareWar.M_DeclareWarData declareWarData = new M_DeclareWar.M_DeclareWarData(warKey, civA, civWarDeclaredOn, conquerVassal, isCoalition, alliesA, callToWar);
/*      */       
/*  471 */       M_DeclareWar.serializeDeclareWar(declareWarData);
/*      */     } 
/*      */     
/*  474 */     int regimentsA = Game.getCiv(civA).getArmyRegimentSize();
/*  475 */     int regimentsB = Game.getCiv(civWarDeclaredOn).getArmyRegimentSize();
/*      */     
/*      */     try {
/*  478 */       for (int j = ((War)WarManager.lWars.get(warKey)).lAggressors.size() - 1; j > 0; j--) {
/*  479 */         regimentsA += Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(warKey)).lAggressors.get(j)).iCivID).getArmyRegimentSize();
/*      */       }
/*  481 */     } catch (Exception ex) {
/*  482 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  486 */       for (int j = ((War)WarManager.lWars.get(warKey)).lDefenders.size() - 1; j > 0; j--) {
/*  487 */         regimentsB += Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(j)).iCivID).getArmyRegimentSize();
/*      */       }
/*  489 */     } catch (Exception ex) {
/*  490 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  494 */       if (!(Game.ideologiesManager.getIdeology(Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(warKey)).lAggressors.get(0)).iCivID).getIdeologyID())).TRIBAL && (Game.ideologiesManager.getIdeology(Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(0)).iCivID).getIdeologyID())).TRIBAL) {
/*  495 */         for (int j = ((War)WarManager.lWars.get(warKey)).lDefenders.size() - 1; j >= 0; j--) {
/*  496 */           Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(j)).iCivID).setWarPlayDefensiveUntilTurnID(Game_Calendar.TURN_ID + Game.aiValuesDiplomacy.AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TRIBAL_TURNS_MIN + Game.oR.nextInt(Game.aiValuesDiplomacy.AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TRIBAL_TURNS_RANDOM));
/*      */         }
/*      */       } else {
/*      */         
/*  500 */         for (int j = ((War)WarManager.lWars.get(warKey)).lDefenders.size() - 1; j >= 0; j--) {
/*  501 */           Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(j)).iCivID).setWarPlayDefensiveUntilTurnID(Game_Calendar.TURN_ID + Game.aiValuesDiplomacy.AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TURNS_MIN + Game.oR.nextInt(Game.aiValuesDiplomacy.AI_WAR_DEFENDERS_PLAY_DEFENSIVE_TURNS_RANDOM));
/*      */         }
/*      */       } 
/*  504 */     } catch (Exception ex) {
/*  505 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  509 */       AI_Manager.aiBudget.updateMilitaryLevel_War(civA, civWarDeclaredOn, regimentsA, regimentsB);
/*  510 */       AI_Manager.aiBudget.updateMilitaryLevel_War(civWarDeclaredOn, civA, regimentsB, regimentsA);
/*  511 */     } catch (Exception ex) {
/*  512 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  515 */     declareWar_NeighborsRelationChange(civA, civWarDeclaredOn);
/*      */     
/*  517 */     if (civA == Game.player.iCivID) {
/*  518 */       Game.getCiv(civWarDeclaredOn).updateArmyImgID();
/*      */       
/*  520 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  521 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */             {
/*      */               public void update() {
/*  524 */                 ProvinceBorderManager.updateProvinceBorder();
/*      */               }
/*      */             });
/*      */       }
/*      */       
/*  529 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */           {
/*      */             public void update() {
/*  532 */               Game.menuManager.rebuildInGame_Wars();
/*      */             }
/*      */           });
/*      */     }
/*  536 */     else if (civWarDeclaredOn == Game.player.iCivID) {
/*  537 */       Game.getCiv(civA).updateArmyImgID();
/*      */       
/*  539 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(civA).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/*  540 */       InGame_Info.imgID = Images.infoWar;
/*      */       
/*  542 */       Game.soundsManager.loadNextMusicWar();
/*      */       
/*  544 */       Game.player.addMessage((PMessage)new PMessageWar(civA, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/*  546 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  547 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */             {
/*      */               public void update() {
/*  550 */                 ProvinceBorderManager.updateProvinceBorder();
/*      */               }
/*      */             });
/*      */       }
/*      */       
/*  555 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */           {
/*      */             public void update() {
/*  558 */               Game.menuManager.rebuildInGame_Wars();
/*      */             }
/*      */           });
/*      */     } 
/*      */     
/*  563 */     if (Game.getCiv(civA).getCapitalProvinceID() >= 0 && Game.getCiv(civWarDeclaredOn).getCapitalProvinceID() >= 0 && (GameValues.value.DRAW_DIPLOMACY_LINES_WAR_DECLARED || Game.player.iCivID == civA || Game.player.iCivID == civWarDeclaredOn)) {
/*  564 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(civA).getCapitalProvinceID(), Game.getCiv(civWarDeclaredOn).getCapitalProvinceID(), COLOR_WAR);
/*      */     }
/*      */     int i;
/*  567 */     for (i = 0; i < alliesA.size(); i++) {
/*  568 */       if (((Integer)alliesA.get(i)).intValue() == Game.player.iCivID) {
/*  569 */         for (int a = callToWar.size() - 1; a >= 0; a--) {
/*  570 */           Game.getCiv(((Integer)callToWar.get(a)).intValue()).updateArmyImgID();
/*      */         }
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  576 */     for (i = 0; i < callToWar.size(); i++) {
/*  577 */       if (((Integer)callToWar.get(i)).intValue() == Game.player.iCivID) {
/*  578 */         for (int a = alliesA.size() - 1; a >= 0; a--) {
/*  579 */           Game.getCiv(((Integer)alliesA.get(a)).intValue()).updateArmyImgID();
/*      */         }
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*  585 */     return true;
/*      */   }
/*      */   
/*      */   public static final void declareWar_Multi(M_DeclareWar.M_DeclareWarData warData) {
/*  589 */     (Game.getCiv(warData.nAggressor)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DECLARE_WAR_COST;
/*      */     
/*  591 */     if ((Game.getCiv(warData.nAggressor)).diplomacy.truce.containsKey(Integer.valueOf(warData.nDefender)) && 
/*  592 */       ((Diplomacy.DiplomacyData)(Game.getCiv(warData.nAggressor)).diplomacy.truce.get(Integer.valueOf(warData.nDefender))).iTurnID < Game_Calendar.TURN_ID) {
/*  593 */       (Game.getCiv(warData.nAggressor)).diplomacy.truce.remove(Integer.valueOf(warData.nDefender));
/*  594 */       (Game.getCiv(warData.nDefender)).diplomacy.truce.remove(Integer.valueOf(warData.nAggressor));
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  600 */       if ((Game.getCiv(warData.nAggressor)).diplomacy.alliance.containsKey(Integer.valueOf(warData.nDefender))) {
/*  601 */         (Game.getCiv(warData.nAggressor)).diplomacy.alliance.remove(Integer.valueOf(warData.nDefender));
/*      */       }
/*  603 */       if ((Game.getCiv(warData.nDefender)).diplomacy.alliance.containsKey(Integer.valueOf(warData.nAggressor))) {
/*  604 */         (Game.getCiv(warData.nDefender)).diplomacy.alliance.remove(Integer.valueOf(warData.nAggressor));
/*      */       }
/*      */       
/*  607 */       if ((Game.getCiv(warData.nAggressor)).diplomacy.defensivePact.containsKey(Integer.valueOf(warData.nDefender))) {
/*  608 */         (Game.getCiv(warData.nAggressor)).diplomacy.defensivePact.remove(Integer.valueOf(warData.nDefender));
/*      */       }
/*  610 */       if ((Game.getCiv(warData.nDefender)).diplomacy.defensivePact.containsKey(Integer.valueOf(warData.nAggressor))) {
/*  611 */         (Game.getCiv(warData.nDefender)).diplomacy.defensivePact.remove(Integer.valueOf(warData.nAggressor));
/*      */       }
/*      */       
/*  614 */       if ((Game.getCiv(warData.nAggressor)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(warData.nDefender))) {
/*  615 */         (Game.getCiv(warData.nAggressor)).diplomacy.nonAggressionPact.remove(Integer.valueOf(warData.nDefender));
/*      */       }
/*  617 */       if ((Game.getCiv(warData.nDefender)).diplomacy.nonAggressionPact.containsKey(Integer.valueOf(warData.nAggressor))) {
/*  618 */         (Game.getCiv(warData.nDefender)).diplomacy.nonAggressionPact.remove(Integer.valueOf(warData.nAggressor));
/*      */       }
/*      */       
/*  621 */       if ((Game.getCiv(warData.nAggressor)).diplomacy.guarantee.containsKey(Integer.valueOf(warData.nDefender))) {
/*  622 */         (Game.getCiv(warData.nAggressor)).diplomacy.guarantee.remove(Integer.valueOf(warData.nDefender));
/*      */       }
/*  624 */       if ((Game.getCiv(warData.nDefender)).diplomacy.guarantee.containsKey(Integer.valueOf(warData.nAggressor))) {
/*  625 */         (Game.getCiv(warData.nDefender)).diplomacy.guarantee.remove(Integer.valueOf(warData.nAggressor));
/*      */       }
/*      */       
/*  628 */       if ((Game.getCiv(warData.nAggressor)).diplomacy.militaryAccess.containsKey(Integer.valueOf(warData.nDefender))) {
/*  629 */         (Game.getCiv(warData.nAggressor)).diplomacy.militaryAccess.remove(Integer.valueOf(warData.nDefender));
/*      */       }
/*  631 */       if ((Game.getCiv(warData.nDefender)).diplomacy.militaryAccess.containsKey(Integer.valueOf(warData.nAggressor))) {
/*  632 */         (Game.getCiv(warData.nDefender)).diplomacy.militaryAccess.remove(Integer.valueOf(warData.nAggressor));
/*      */       }
/*  634 */     } catch (Exception ex) {
/*  635 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/*  640 */       Game.getCiv(warData.nAggressor).addAggressiveExpansion(GameValues.aggressiveExpansion.AE_DECLARE_WAR);
/*  641 */     } catch (Exception ex) {
/*  642 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  646 */       declareWar_UpdateRelation(warData.nAggressor, warData.nDefender);
/*  647 */     } catch (Exception ex) {
/*  648 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  651 */     String warKey = WarManager.addWar(warData.nAggressor, warData.nDefender, warData.conquerVassal, warData.isCoalition, warData.key);
/*      */     
/*  653 */     if (warKey == null) {
/*      */       return;
/*      */     }
/*      */     
/*      */     try {
/*  658 */       if (warData.defenders.size() > 0) {
/*  659 */         int j; for (j = 0; j < warData.defenders.size(); j++) {
/*  660 */           ((War)WarManager.lWars.get(warKey)).addDefender(((Integer)warData.defenders.get(j)).intValue());
/*      */           
/*  662 */           if (warData.nAggressor == Game.player.iCivID) {
/*  663 */             Game.getCiv(warData.nDefender).updateArmyImgID();
/*  664 */             Game.getCiv(((Integer)warData.defenders.get(j)).intValue()).updateArmyImgID();
/*      */           }
/*  666 */           else if (warData.nDefender == Game.player.iCivID) {
/*  667 */             Game.getCiv(warData.nAggressor).updateArmyImgID();
/*  668 */             Game.getCiv(((Integer)warData.defenders.get(j)).intValue()).updateArmyImgID();
/*      */           }
/*  670 */           else if (((Integer)warData.defenders.get(j)).intValue() == Game.player.iCivID) {
/*  671 */             for (int a = warData.aggressors.size() - 1; a >= 0; a--) {
/*  672 */               Game.getCiv(((Integer)warData.aggressors.get(a)).intValue()).updateArmyImgID();
/*      */             }
/*      */             
/*  675 */             Game.getCiv(warData.nAggressor).updateArmyImgID();
/*  676 */             Game.getCiv(warData.nDefender).updateArmyImgID();
/*      */             
/*  678 */             Game.player.addMessage((PMessage)new PMessageWar(warData.nAggressor, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */             
/*  680 */             InGame_Info.iCivID = warData.nAggressor;
/*  681 */             InGame_Info.iCivID2 = warData.nDefender;
/*      */             
/*  683 */             Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(warData.nAggressor).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/*  684 */             InGame_Info.imgID = Images.infoWar;
/*      */             
/*  686 */             Game.soundsManager.loadNextMusicWar();
/*      */             
/*  688 */             if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  689 */               Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */                   {
/*      */                     public void update() {
/*  692 */                       ProvinceBorderManager.updateProvinceBorder();
/*      */                     }
/*      */                   });
/*      */             }
/*      */             
/*  697 */             Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */                 {
/*      */                   public void update() {
/*  700 */                     Game.menuManager.rebuildInGame_Wars();
/*      */                   }
/*      */                 });
/*      */           } 
/*      */         } 
/*      */         
/*  706 */         for (j = 0; j < warData.aggressors.size(); j++) {
/*  707 */           if (((Integer)warData.aggressors.get(j)).intValue() == Game.player.iCivID) {
/*  708 */             for (int a = 0; a < warData.defenders.size(); a++) {
/*  709 */               Game.getCiv(((Integer)warData.defenders.get(a)).intValue()).updateArmyImgID();
/*      */             }
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       } 
/*  715 */     } catch (Exception ex) {
/*  716 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  720 */       if (warData.aggressors.size() > 0) {
/*  721 */         for (int j = 0; j < warData.aggressors.size(); j++) {
/*  722 */           if (((Integer)warData.aggressors.get(j)).intValue() == Game.player.iCivID) {
/*  723 */             Game.player.addMessage((PMessage)new PMessageCallToWar(warData.nAggressor, warKey, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */           } else {
/*      */             
/*  726 */             ((War)WarManager.lWars.get(warKey)).addAggressor(((Integer)warData.aggressors.get(j)).intValue());
/*      */             
/*  728 */             if (warData.nAggressor == Game.player.iCivID) {
/*  729 */               Game.getCiv(warData.nDefender).updateArmyImgID();
/*  730 */               Game.getCiv(((Integer)warData.aggressors.get(j)).intValue()).updateArmyImgID();
/*      */             }
/*  732 */             else if (warData.nDefender == Game.player.iCivID) {
/*  733 */               Game.getCiv(warData.nAggressor).updateArmyImgID();
/*  734 */               Game.getCiv(((Integer)warData.aggressors.get(j)).intValue()).updateArmyImgID();
/*      */             }
/*  736 */             else if (((Integer)warData.aggressors.get(j)).intValue() == Game.player.iCivID) {
/*  737 */               Game.getCiv(warData.nAggressor).updateArmyImgID();
/*  738 */               Game.getCiv(warData.nDefender).updateArmyImgID();
/*      */               
/*  740 */               if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  741 */                 Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */                     {
/*      */                       public void update() {
/*  744 */                         ProvinceBorderManager.updateProvinceBorder();
/*      */                       }
/*      */                     });
/*      */               }
/*      */               
/*  749 */               Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */                   {
/*      */                     public void update() {
/*  752 */                       Game.menuManager.rebuildInGame_Wars();
/*      */                     }
/*      */                   });
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       }
/*  759 */     } catch (Exception ex) {
/*  760 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*  763 */     declareWar_NeighborsRelationChange(warData.nAggressor, warData.nDefender);
/*      */     
/*  765 */     if (warData.nAggressor == Game.player.iCivID) {
/*  766 */       Game.getCiv(warData.nDefender).updateArmyImgID();
/*      */       
/*  768 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  769 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */             {
/*      */               public void update() {
/*  772 */                 ProvinceBorderManager.updateProvinceBorder();
/*      */               }
/*      */             });
/*      */       }
/*      */       
/*  777 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */           {
/*      */             public void update() {
/*  780 */               Game.menuManager.rebuildInGame_Wars();
/*      */             }
/*      */           });
/*      */     }
/*  784 */     else if (warData.nDefender == Game.player.iCivID) {
/*  785 */       Game.getCiv(warData.nAggressor).updateArmyImgID();
/*      */       
/*  787 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(warData.nAggressor).getCivName() + " - " + Game.getCiv(Game.player.iCivID).getCivName());
/*  788 */       InGame_Info.imgID = Images.infoWar;
/*      */       
/*  790 */       Game.addSimpleTask(new Game.SimpleTask("loadNextMusicWar")
/*      */           {
/*      */             public void update() {
/*  793 */               Game.soundsManager.loadNextMusicWar();
/*      */             }
/*      */           });
/*      */       
/*  797 */       Game.player.addMessage((PMessage)new PMessageWar(warData.nAggressor, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/*  799 */       if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  800 */         Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */             {
/*      */               public void update() {
/*  803 */                 ProvinceBorderManager.updateProvinceBorder();
/*      */               }
/*      */             });
/*      */       }
/*      */       
/*  808 */       Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Wars")
/*      */           {
/*      */             public void update() {
/*  811 */               Game.menuManager.rebuildInGame_Wars();
/*      */             }
/*      */           });
/*      */     } 
/*      */     
/*  816 */     if (Game.getCiv(warData.nAggressor).getCapitalProvinceID() >= 0 && Game.getCiv(warData.nDefender).getCapitalProvinceID() >= 0 && (GameValues.value.DRAW_DIPLOMACY_LINES_WAR_DECLARED || Game.player.iCivID == warData.nAggressor || Game.player.iCivID == warData.nDefender)) {
/*  817 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(warData.nAggressor).getCapitalProvinceID(), Game.getCiv(warData.nDefender).getCapitalProvinceID(), COLOR_WAR);
/*      */     }
/*      */     int i;
/*  820 */     for (i = 0; i < warData.defenders.size(); i++) {
/*  821 */       if (((Integer)warData.defenders.get(i)).intValue() == Game.player.iCivID) {
/*  822 */         for (int a = warData.aggressors.size() - 1; a >= 0; a--) {
/*  823 */           Game.getCiv(((Integer)warData.aggressors.get(a)).intValue()).updateArmyImgID();
/*      */         }
/*      */       }
/*      */     } 
/*      */     
/*  828 */     for (i = 0; i < warData.aggressors.size(); i++) {
/*  829 */       if (((Integer)warData.aggressors.get(i)).intValue() == Game.player.iCivID) {
/*  830 */         for (int a = warData.defenders.size() - 1; a >= 0; a--) {
/*  831 */           Game.getCiv(((Integer)warData.defenders.get(a)).intValue()).updateArmyImgID();
/*      */         }
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/*  838 */       if (warData.nAggressor == Game.player.iCivID || warData.nDefender == Game.player.iCivID) {
/*  839 */         if (GameValues.provinceBorderWar.ENABLE_WAR_BORDER) {
/*  840 */           Game.addSimpleTask(new Game.SimpleTask("updateProvinceBorder")
/*      */               {
/*      */                 public void update() {
/*  843 */                   ProvinceBorderManager.updateProvinceBorder();
/*      */                 }
/*      */               });
/*      */         }
/*      */         
/*  848 */         Game.menuManager.rebuildInGame_Wars();
/*      */         
/*  850 */         InGame_Info.iCivID = warData.nAggressor;
/*  851 */         InGame_Info.iCivID2 = warData.nDefender;
/*      */         
/*  853 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("War"), Game.getCiv(warData.nAggressor).getCivName() + " - " + Game.getCiv(warData.nDefender).getCivName());
/*  854 */         InGame_Info.imgID = Images.infoWar;
/*      */         
/*  856 */         Game.soundsManager.loadNextMusicWar();
/*      */         
/*  858 */         Game.menuManager.WAR_TIME = CFG.currentTimeMillis;
/*      */       } 
/*  860 */     } catch (Exception ex) {
/*  861 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void declareWar_NeighborsRelationChange(int civID, int civWarDeclaredOn) {
/*      */     try {
/*  867 */       Civilization civ = Game.getCiv(civID);
/*      */       
/*  869 */       int capitalProvinceID = -1;
/*      */       
/*  871 */       if (civ.getCapitalProvinceID() >= 0) {
/*  872 */         capitalProvinceID = civ.getCapitalProvinceID();
/*  873 */       } else if (civ.getNumOfProvinces() > 0) {
/*  874 */         capitalProvinceID = civ.getProvinceID(0);
/*      */       } 
/*      */       
/*  877 */       if (capitalProvinceID < 0) {
/*      */         return;
/*      */       }
/*      */       
/*  881 */       List<Integer> civsList = new ArrayList<>();
/*      */       
/*  883 */       for (int i = 0; i < civ.civNeighbors.civsSize; i++) {
/*  884 */         if (!civsList.contains(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)) && ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID != civID && ((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID != civWarDeclaredOn) {
/*  885 */           civsList.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID));
/*      */         }
/*      */         
/*  888 */         for (int k = 0; k < (Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civsSize; k++) {
/*  889 */           if (!civsList.contains(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civs.get(k)).civID)) && ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civs.get(k)).civID != civID && ((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civs.get(k)).civID != civWarDeclaredOn) {
/*  890 */             civsList.add(Integer.valueOf(((CivilizationsNeighbors.CivNeighbor)(Game.getCiv(((CivilizationsNeighbors.CivNeighbor)civ.civNeighbors.civs.get(i)).civID)).civNeighbors.civs.get(k)).civID));
/*      */           }
/*      */         } 
/*      */       } 
/*      */       
/*  895 */       float distance = 0.0F;
/*  896 */       for (int j = 0, iSize = civsList.size(); j < iSize; j++) {
/*  897 */         distance = GameValues.aggressiveExpansion.DECLARE_WAR_RELATION_CHANGE_WITH_NEIGHBORS * (1.0F - Game.getDistance_PercOfMax(capitalProvinceID, Game.getCiv(((Integer)civsList.get(j)).intValue()).getCapitalProvinceID()));
/*      */         
/*  899 */         (Game.getCiv(civID)).diplomacy.updateRelation(civID, ((Integer)civsList.get(j)).intValue(), distance);
/*  900 */         (Game.getCiv(((Integer)civsList.get(j)).intValue())).diplomacy.updateRelation(((Integer)civsList.get(j)).intValue(), civID, distance);
/*      */       } 
/*  902 */     } catch (Exception ex) {
/*  903 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void declareWar_UpdateRelation(int iCivA, int iCivB) {
/*  908 */     if (iCivA == iCivB) {
/*      */       return;
/*      */     }
/*      */     
/*      */     try {
/*  913 */       (Game.getCiv(iCivA)).diplomacy.removeImproveRelations(iCivB);
/*  914 */       (Game.getCiv(iCivB)).diplomacy.removeImproveRelations(iCivA);
/*  915 */     } catch (Exception exception) {}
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
/*  949 */     (Game.getCiv(iCivA)).diplomacy.setRelation_War(iCivB, getRelationAtWar());
/*  950 */     (Game.getCiv(iCivB)).diplomacy.setRelation_War(iCivA, getRelationAtWar());
/*      */     
/*  952 */     if (Game.getCiv(iCivA).getPuppetOfCivID() == iCivB) {
/*  953 */       Game.getCiv(iCivA).setPuppetOfCivID(iCivA);
/*      */     }
/*      */     
/*  956 */     if (Game.getCiv(iCivB).getPuppetOfCivID() == iCivA) {
/*  957 */       Game.getCiv(iCivB).setPuppetOfCivID(iCivB);
/*      */     }
/*      */     
/*  960 */     if ((Game.getCiv(iCivA)).diplomacy.haveAlliance(iCivB)) {
/*  961 */       (Game.getCiv(iCivA)).diplomacy.removeAlliance(iCivB);
/*  962 */       (Game.getCiv(iCivB)).diplomacy.removeAlliance(iCivA);
/*      */     } 
/*      */     
/*  965 */     if ((Game.getCiv(iCivB)).diplomacy.haveAlliance(iCivA)) {
/*  966 */       (Game.getCiv(iCivB)).diplomacy.removeAlliance(iCivA);
/*  967 */       (Game.getCiv(iCivA)).diplomacy.removeAlliance(iCivB);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void declareWar_UpdateRelation_Peace(int iCivA, int iCivB, String warKey) {
/*  972 */     (Game.getCiv(iCivA)).diplomacy.removeImproveRelations(iCivB);
/*  973 */     (Game.getCiv(iCivB)).diplomacy.removeImproveRelations(iCivA);
/*      */     
/*  975 */     int tRandom = 0;
/*      */     
/*  977 */     if (GameValues.peace.PEACE_RELATION_RANDOM * 100 != 0) {
/*      */       try {
/*  979 */         tRandom = (int)(-GameValues.peace.PEACE_RELATION_RANDOM + Game.oR.nextInt(Math.abs(GameValues.peace.PEACE_RELATION_RANDOM * 2 * 100)) / 100.0F);
/*  980 */       } catch (Exception ex) {
/*  981 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */     
/*  985 */     (Game.getCiv(iCivA)).diplomacy.setRelation_Peace(iCivB, GameValues.peace.PEACE_RELATION + tRandom, warKey);
/*  986 */     (Game.getCiv(iCivB)).diplomacy.setRelation_Peace(iCivA, GameValues.peace.PEACE_RELATION + tRandom, warKey);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final List<Integer> civAllies(int iCivA) {
/*  992 */     List<Integer> out = new ArrayList<>();
/*      */     
/*  994 */     if ((Game.getCiv(iCivA)).diplomacy.alliance.size() > 0) {
/*  995 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Game.getCiv(iCivA)).diplomacy.alliance.entrySet()) {
/*  996 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != iCivA && !out.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/*  997 */           out.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1002 */     if (Game.ENABLE_CALL_VASSALS) {
/* 1003 */       for (int j = 0; j < (Game.getCiv(iCivA)).diplomacy.iVassalsSize; j++) {
/* 1004 */         if (((Vassal)(Game.getCiv(iCivA)).diplomacy.lVassals.get(j)).c != iCivA && !out.contains(Integer.valueOf(((Vassal)(Game.getCiv(iCivA)).diplomacy.lVassals.get(j)).c))) {
/* 1005 */           out.add(Integer.valueOf(((Vassal)(Game.getCiv(iCivA)).diplomacy.lVassals.get(j)).c));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1010 */     for (int i = out.size() - 1; i >= 0; i--) {
/* 1011 */       if (((Integer)out.get(i)).intValue() < 1 || Game.getCiv(((Integer)out.get(i)).intValue()).getNumOfProvinces() <= 0) {
/* 1012 */         out.remove(i);
/*      */       }
/* 1014 */       else if (((Integer)out.get(i)).intValue() == iCivA) {
/* 1015 */         out.remove(i);
/*      */       } 
/*      */     } 
/*      */     
/* 1019 */     return out;
/*      */   }
/*      */   
/*      */   public static final boolean isAlly(int iCivA, int isAlly) {
/* 1023 */     if (iCivA == isAlly) {
/* 1024 */       return true;
/*      */     }
/*      */     
/* 1027 */     if ((Game.getCiv(iCivA)).diplomacy.alliance.size() > 0) {
/* 1028 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Game.getCiv(iCivA)).diplomacy.alliance.entrySet()) {
/* 1029 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID == isAlly) {
/* 1030 */           return true;
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1035 */     for (int i = 0; i < (Game.getCiv(iCivA)).diplomacy.iVassalsSize; i++) {
/* 1036 */       if (((Vassal)(Game.getCiv(iCivA)).diplomacy.lVassals.get(i)).c == isAlly) {
/* 1037 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1041 */     if (Game.getCiv(iCivA).getPuppetOfCivID() == isAlly) {
/* 1042 */       return true;
/*      */     }
/*      */     
/* 1045 */     return false;
/*      */   }
/*      */   
/*      */   public static final boolean isAlly_AllianceCheck(int iCivA, int isAlly) {
/* 1049 */     if ((Game.getCiv(iCivA)).diplomacy.alliance.size() > 0) {
/* 1050 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Game.getCiv(iCivA)).diplomacy.alliance.entrySet()) {
/* 1051 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID == isAlly) {
/* 1052 */           return true;
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1057 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final List<Integer> declareWar_AlliesAttacker(int civAllies, int civEnemy) {
/* 1068 */     List<Integer> out = new ArrayList<>();
/*      */     
/* 1070 */     if ((Game.getCiv(civAllies)).diplomacy.alliance.size() > 0) {
/* 1071 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : (Game.getCiv(civAllies)).diplomacy.alliance.entrySet()) {
/* 1072 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != civAllies && ((Diplomacy.DiplomacyData)entry.getValue()).iCivID != civEnemy && !out.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1073 */           out.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1078 */     if (Game.ENABLE_CALL_VASSALS) {
/* 1079 */       for (int j = 0; j < (Game.getCiv(civAllies)).diplomacy.iVassalsSize; j++) {
/* 1080 */         if (((Vassal)(Game.getCiv(civAllies)).diplomacy.lVassals.get(j)).c != civAllies && ((Vassal)(Game.getCiv(civAllies)).diplomacy.lVassals.get(j)).c != civEnemy && !out.contains(Integer.valueOf(((Vassal)(Game.getCiv(civAllies)).diplomacy.lVassals.get(j)).c))) {
/* 1081 */           out.add(Integer.valueOf(((Vassal)(Game.getCiv(civAllies)).diplomacy.lVassals.get(j)).c));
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
/* 1093 */     for (int i = out.size() - 1; i >= 0; i--) {
/* 1094 */       if (((Integer)out.get(i)).intValue() < 1 || Game.getCiv(((Integer)out.get(i)).intValue()).getNumOfProvinces() <= 0) {
/* 1095 */         out.remove(i);
/*      */       }
/* 1097 */       else if (((Integer)out.get(i)).intValue() == civAllies || ((Integer)out.get(i)).intValue() == civEnemy) {
/* 1098 */         out.remove(i);
/*      */       } 
/*      */     } 
/*      */     
/* 1102 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final List<Integer> declareWar_AlliesDefender(int findCivAllies, int enemyCiv) {
/* 1111 */     List<Integer> out = new ArrayList<>();
/*      */     
/* 1113 */     Civilization civAllies = Game.getCiv(findCivAllies);
/*      */     
/* 1115 */     if (civAllies.inAllianceSize > 0) {
/*      */       try {
/* 1117 */         for (int j = 0; j < civAllies.inAllianceSize; j++) {
/* 1118 */           if (!((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).isInAlliance(enemyCiv))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 1123 */             if (((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).typeOfAlliance == 0) {
/* 1124 */               if (GameValues.hre.HRE_EMPEROR_WAR_DEFEND_HRE && 
/* 1125 */                 ((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).iLeaderCivID > 0 && Game.getCiv(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).iLeaderCivID).getNumOfProvinces() > 0 && 
/* 1126 */                 !out.contains(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).iLeaderCivID))) {
/* 1127 */                 out.add(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).iLeaderCivID));
/*      */               }
/*      */ 
/*      */ 
/*      */               
/* 1132 */               if (GameValues.hre.HRE_ELECTORS_WAR_DEFEND_HRE) {
/* 1133 */                 for (int a = 0; a < ((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).firstTier.size(); a++) {
/* 1134 */                   if (!out.contains(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).firstTier.get(a)) && (
/* 1135 */                     (Integer)((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).firstTier.get(a)).intValue() != findCivAllies) {
/* 1136 */                     out.add(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).firstTier.get(a));
/*      */                   }
/*      */                 } 
/*      */               }
/*      */               
/* 1141 */               if (GameValues.hre.HRE_PRINCES_WAR_DEFEND_HRE) {
/* 1142 */                 for (int a = 0; a < ((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).secondTier.size(); a++) {
/* 1143 */                   if (!out.contains(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).secondTier.get(a)) && (
/* 1144 */                     (Integer)((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).secondTier.get(a)).intValue() != findCivAllies) {
/* 1145 */                     out.add(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).secondTier.get(a));
/*      */                   }
/*      */                 }
/*      */               
/*      */               }
/* 1150 */             } else if (((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).typeOfAlliance == 1) {
/* 1151 */               int a; for (a = 0; a < ((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).firstTier.size(); a++) {
/* 1152 */                 if (!out.contains(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).firstTier.get(a)) && (
/* 1153 */                   (Integer)((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).firstTier.get(a)).intValue() != findCivAllies) {
/* 1154 */                   out.add(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).firstTier.get(a));
/*      */                 }
/*      */               } 
/*      */               
/* 1158 */               for (a = 0; a < ((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).secondTier.size(); a++) {
/* 1159 */                 if (!out.contains(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).secondTier.get(a)) && (
/* 1160 */                   (Integer)((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).secondTier.get(a)).intValue() != findCivAllies) {
/* 1161 */                   out.add(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).secondTier.get(a));
/*      */                 }
/*      */               } 
/*      */               
/* 1165 */               if (!out.contains(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).iLeaderCivID)) && 
/* 1166 */                 ((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).iLeaderCivID != findCivAllies)
/* 1167 */                 out.add(Integer.valueOf(((Alliance)Game.alliancesSpecial.get(((Integer)civAllies.inAlliance.get(j)).intValue())).iLeaderCivID)); 
/*      */             } 
/*      */           }
/*      */         } 
/* 1171 */       } catch (Exception ex) {
/* 1172 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */     
/* 1176 */     if (civAllies.diplomacy.alliance.size() > 0) {
/* 1177 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : civAllies.diplomacy.alliance.entrySet()) {
/* 1178 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != enemyCiv && ((Diplomacy.DiplomacyData)entry.getValue()).iCivID != findCivAllies && !out.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1179 */           out.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1184 */     if (civAllies.diplomacy.defensivePact.size() > 0) {
/* 1185 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : civAllies.diplomacy.defensivePact.entrySet()) {
/* 1186 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != enemyCiv && ((Diplomacy.DiplomacyData)entry.getValue()).iCivID != findCivAllies && !out.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1187 */           out.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1192 */     if (civAllies.diplomacy.guaranteeByCivID.size() > 0) {
/* 1193 */       for (Map.Entry<Integer, Diplomacy.DiplomacyData> entry : civAllies.diplomacy.guaranteeByCivID.entrySet()) {
/* 1194 */         if (((Diplomacy.DiplomacyData)entry.getValue()).iCivID != enemyCiv && ((Diplomacy.DiplomacyData)entry.getValue()).iCivID != findCivAllies && !out.contains(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID))) {
/* 1195 */           out.add(Integer.valueOf(((Diplomacy.DiplomacyData)entry.getValue()).iCivID));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1200 */     if (Game.ENABLE_CALL_VASSALS) {
/* 1201 */       for (int j = 0; j < civAllies.diplomacy.iVassalsSize; j++) {
/* 1202 */         if (((Vassal)civAllies.diplomacy.lVassals.get(j)).c != enemyCiv && ((Vassal)civAllies.diplomacy.lVassals.get(j)).c != findCivAllies && !out.contains(Integer.valueOf(((Vassal)civAllies.diplomacy.lVassals.get(j)).c))) {
/* 1203 */           out.add(Integer.valueOf(((Vassal)civAllies.diplomacy.lVassals.get(j)).c));
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/* 1208 */     if (GameValues.vassal.LORD_AUTO_JOIN_VASSALS_DEFENSIVE_WAR && 
/* 1209 */       civAllies.getPuppetOfCivID() != findCivAllies && 
/* 1210 */       Game.getCiv(enemyCiv).getPuppetOfCivID() != civAllies.getPuppetOfCivID() && !out.contains(Integer.valueOf(civAllies.getPuppetOfCivID()))) {
/* 1211 */       out.add(Integer.valueOf(civAllies.getPuppetOfCivID()));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/* 1216 */     for (int i = out.size() - 1; i >= 0; i--) {
/* 1217 */       if (((Integer)out.get(i)).intValue() < 1 || Game.getCiv(((Integer)out.get(i)).intValue()).getNumOfProvinces() <= 0) {
/* 1218 */         out.remove(i);
/*      */       }
/* 1220 */       else if (((Integer)out.get(i)).intValue() == enemyCiv || ((Integer)out.get(i)).intValue() == findCivAllies) {
/* 1221 */         out.remove(i);
/*      */       } 
/*      */     } 
/*      */     
/* 1225 */     return out;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static float getRelationAtWar() {
/* 1231 */     return GameValues.diplomacy.DIPLOMACY_RELATIONS_MIN - GameValues.diplomacy.DIPLOMACY_RELATIONS_WAR_EXTRA;
/*      */   }
/*      */   
/*      */   public static boolean isAtWar(int iCivA, int iCivB) {
/* 1235 */     return ((Game.getCiv(iCivA)).diplomacy.getRelation(iCivB) <= getRelationAtWar() || (iCivA < 0 && iCivB >= 0) || (iCivA >= 0 && iCivB < 0));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean sendInsult(int iFromCivID, int iCivB) {
/* 1241 */     return sendInsult(iFromCivID, iCivB, false);
/*      */   }
/*      */   
/*      */   public static final boolean sendInsult(int iFromCivID, int iCivB, boolean fromMulti) {
/* 1245 */     if (!fromMulti) {
/* 1246 */       if ((Game.getCiv(iFromCivID)).fLegacy < -GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_COST_LEGACY) {
/* 1247 */         return false;
/*      */       }
/* 1249 */       if ((Game.getCiv(iFromCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_SEND_INSULT_COST) {
/* 1250 */         return false;
/*      */       }
/*      */       
/* 1253 */       if (isAtWar(iFromCivID, iCivB)) {
/* 1254 */         return false;
/*      */       }
/*      */       
/* 1257 */       if (SteamMultiManager.isHost()) {
/* 1258 */         M_SendInsult.data.add(new M_DiplomacyData2(iFromCivID, iCivB));
/*      */       } else {
/*      */         
/* 1261 */         M_SendInsult.requestCommand(iFromCivID, iCivB);
/* 1262 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 1266 */     if (iCivB == Game.player.iCivID) {
/* 1267 */       Game.player.addMessage((PMessage)new PMessageInsult(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */     }
/*      */     
/* 1270 */     (Game.getCiv(iFromCivID)).diplomacy.updateRelation(iFromCivID, iCivB, GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_DAMAGE);
/* 1271 */     (Game.getCiv(iCivB)).diplomacy.updateRelation(iCivB, iFromCivID, GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_DAMAGE);
/*      */     
/* 1273 */     Game.getCiv(iFromCivID).addLegacy(GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_COST_LEGACY);
/* 1274 */     (Game.getCiv(iFromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_SEND_INSULT_COST;
/*      */     
/* 1276 */     if (iFromCivID == Game.player.iCivID) {
/* 1277 */       InGame_Info.iCivID = Game.player.iCivID;
/* 1278 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 1280 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("AnInsultHasBeenSent"), Game.lang.get("Opinion") + ": " + CFG.getPrecision2(GameValues.diplomacy.DIPLOMACY_SEND_AN_INSULT_DAMAGE, 1));
/* 1281 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */       
/* 1283 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(Game.player.iCivID).getCapitalProvinceID(), Game.getCiv(iCivB).getCapitalProvinceID(), COLOR_INSULT);
/*      */     } 
/*      */     
/* 1286 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean startEspionageMission(int spyCivID) {
/* 1292 */     if ((Game.getCiv(Game.player.iCivID)).fGold < sendSpyCost(Game.player.iCivID, spyCivID)) {
/* 1293 */       return false;
/*      */     }
/* 1295 */     if (Game.player.playerData.espionage.espionageMission_IsAdded(spyCivID)) {
/* 1296 */       return false;
/*      */     }
/*      */     
/* 1299 */     (Game.getCiv(Game.player.iCivID)).fGold -= sendSpyCost(Game.player.iCivID, spyCivID);
/*      */     
/* 1301 */     Game.player.playerData.espionage.addEspionageMission(spyCivID);
/*      */     
/* 1303 */     return true;
/*      */   }
/*      */   
/*      */   public static final int sendSpyCost(int byCivID, int spyCivID) {
/* 1307 */     return 
/*      */       
/* 1309 */       (int)((GameValues.spy.SEND_SPY_COST + Game.getCiv(spyCivID).getNumOfProvinces() * GameValues.spy.SEND_SPY_COST_PER_PROVINCE) * (1.0F + ((Game.getCiv(byCivID)).diplomacy.isRival(spyCivID) ? -GameValues.spy.SEND_SPY_TO_RIVAL_COST_REDUCTION : 0.0F) + Game.getDistance_PercOfMax(Game.getCiv(byCivID).getCapitalProvinceID(), Game.getCiv(spyCivID).getCapitalProvinceID()) * GameValues.spy.SEND_SPY_DISTANCE_COST_MODIFIER));
/*      */   }
/*      */   
/*      */   public static final int sendSpyTime(int byCivID, int spyCivID) {
/* 1313 */     return 
/*      */       
/* 1315 */       (int)((GameValues.spy.SEND_SPY_TIME + Game.getCiv(spyCivID).getNumOfProvinces() * GameValues.spy.SEND_SPY_TIME_PER_PROVINCE) * (1.0F + ((Game.getCiv(byCivID)).diplomacy.isRival(spyCivID) ? -GameValues.spy.SEND_SPY_TO_RIVAL_TIME_REDUCTION : 0.0F) + Game.getDistance_PercOfMax(Game.getCiv(byCivID).getCapitalProvinceID(), Game.getCiv(spyCivID).getCapitalProvinceID()) * GameValues.spy.SEND_SPY_DISTANCE_TIME_MODIFIER));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean giftGold(int iFromCivID, int iToCivID, int iClicks) {
/* 1321 */     if ((Game.getCiv(iFromCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_GIFT_COST) {
/* 1322 */       return false;
/*      */     }
/*      */     
/* 1325 */     float goldToGive = iClicks * GameValues.diplomacy.DIPLOMACY_GIFT_GOLD_PER_CLICK;
/*      */     
/* 1327 */     if ((Game.getCiv(iFromCivID)).fGold < goldToGive) {
/* 1328 */       return false;
/*      */     }
/*      */     
/* 1331 */     (Game.getCiv(iFromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_GIFT_COST;
/*      */     
/* 1333 */     (Game.getCiv(iFromCivID)).fGold -= goldToGive;
/* 1334 */     (Game.getCiv(iToCivID)).fGold += goldToGive;
/*      */     
/* 1336 */     if (!isAtWar(iFromCivID, iToCivID)) {
/* 1337 */       (Game.getCiv(iFromCivID)).diplomacy.setRelation(iFromCivID, iToCivID, (Game.getCiv(iFromCivID)).diplomacy.getRelation(iToCivID) + iClicks * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK);
/* 1338 */       (Game.getCiv(iToCivID)).diplomacy.setRelation(iToCivID, iFromCivID, (Game.getCiv(iToCivID)).diplomacy.getRelation(iFromCivID) + iClicks * GameValues.diplomacy.DIPLOMACY_GIFT_RELATION_PER_CLICK);
/*      */     } 
/*      */     
/* 1341 */     if (iToCivID == Game.player.iCivID) {
/* 1342 */       Game.player.addMessage((PMessage)new PMessageGift(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS, (int)goldToGive));
/*      */     }
/*      */     
/* 1345 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerAlliance(int iFromCivID, int iToCivID) {
/* 1351 */     return offerAlliance(iFromCivID, iToCivID, false);
/*      */   }
/*      */   
/*      */   public static final boolean offerAlliance(int iFromCivID, int iToCivID, boolean fromMulti) {
/* 1355 */     if (fromMulti) {
/* 1356 */       (Game.getCiv(iFromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST;
/*      */       
/* 1358 */       if (iToCivID == Game.player.iCivID) {
/* 1359 */         Game.player.addMessage((PMessage)new PMessageAlliance(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/*      */       
/* 1362 */       return true;
/*      */     } 
/*      */ 
/*      */     
/* 1366 */     if (Game.getCiv(iToCivID).getPuppetOfCivID() != iToCivID && !M_Players.isPlayer(iToCivID) && !M_Players.isPlayer(iFromCivID)) {
/* 1367 */       return false;
/*      */     }
/*      */     
/* 1370 */     if ((Game.getCiv(iFromCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST) {
/* 1371 */       return false;
/*      */     }
/*      */     
/* 1374 */     if (isAtWar(iFromCivID, iToCivID)) {
/* 1375 */       return false;
/*      */     }
/*      */     
/* 1378 */     (Game.getCiv(iFromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST;
/*      */     
/* 1380 */     if (iToCivID == Game.player.iCivID) {
/* 1381 */       Game.player.addMessage((PMessage)new PMessageAlliance(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 1383 */       return true;
/*      */     } 
/* 1385 */     if (M_Players.isPlayer(iToCivID)) {
/* 1386 */       if (!getCanJoinNewAlliance(iFromCivID) || !getCanJoinNewAlliance(iToCivID)) {
/* 1387 */         return false;
/*      */       }
/*      */       
/* 1390 */       M_AllianceOffer_Player.serializeCommand(iFromCivID, iToCivID);
/* 1391 */       return true;
/*      */     } 
/*      */     
/* 1394 */     if (getAlliance_Score(iFromCivID, iToCivID) >= 0) {
/* 1395 */       acceptAllianceOffer(iFromCivID, iToCivID);
/*      */     } else {
/*      */       
/* 1398 */       declineAllianceOffer(iFromCivID, iToCivID);
/*      */     } 
/*      */     
/* 1401 */     return true;
/*      */   }
/*      */   
/*      */   public static int getMaxNumberOfAlliances(int civID) {
/* 1405 */     return GameValues.diplomacy.BASE_MAX_NUM_OF_ALLIANCES + (Game.getCiv(civID)).civBonuses.MaxNumOfAlliances;
/*      */   }
/*      */   
/*      */   public static boolean getCanJoinNewAlliance(int civID) {
/* 1409 */     return (getMaxNumberOfAlliances(civID) > (Game.getCiv(civID)).diplomacy.alliance.size());
/*      */   }
/*      */   
/*      */   public static final void acceptAllianceOffer(int iCivA, int iCivB) {
/* 1413 */     acceptAllianceOffer(iCivA, iCivB, false);
/*      */   }
/*      */   
/*      */   public static final void acceptAllianceOffer(int iCivA, int iCivB, boolean fromMulti) {
/* 1417 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 1418 */       InGame_Info.iCivID = iCivA;
/* 1419 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 1421 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("AllianceProposalAccepted"), Game.getCiv(iCivA).getCivName() + " - " + Game.getCiv(iCivB).getCivName());
/* 1422 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */       
/* 1424 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.ALLIANCE);
/*      */     } 
/*      */     
/* 1427 */     addAlliance(iCivA, iCivB);
/*      */     
/* 1429 */     if (iCivA != Game.player.iCivID && GameValues.value.DRAW_DIPLOMACY_LINES_WHEN_ALLIANCE_SIGNED && 
/* 1430 */       Game.getCiv(iCivA).getCapitalProvinceID() >= 0 && Game.getCiv(iCivB).getCapitalProvinceID() >= 0) {
/* 1431 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(iCivA).getCapitalProvinceID(), Game.getCiv(iCivB).getCapitalProvinceID(), COLOR_ALLIANCE);
/*      */     }
/*      */ 
/*      */     
/* 1435 */     (Game.getCiv(iCivA)).aiCivDiplomacy.removePreparingForAllianceWithCivID(iCivB);
/* 1436 */     (Game.getCiv(iCivB)).aiCivDiplomacy.removePreparingForAllianceWithCivID(iCivA);
/*      */     
/* 1438 */     if (!fromMulti) {
/* 1439 */       M_AllianceAccept_Player.serializeCommand(iCivA, iCivB);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void declineAllianceOffer(int iCivA, int iCivB) {
/* 1444 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 1445 */       InGame_Info.iCivID = iCivA;
/* 1446 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 1448 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("AllianceProposalWasRejected"), Game.getCiv(iCivA).getCivName() + " - " + Game.getCiv(iCivB).getCivName());
/* 1449 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void addAlliance(int iCivA, int iCivB) {
/* 1454 */     addAlliance(iCivA, iCivB, 0, false);
/*      */   }
/*      */   
/*      */   public static final void addAlliance(int iCivA, int iCivB, int turn, boolean fromMulti) {
/* 1458 */     if (iCivA == iCivB) {
/*      */       return;
/*      */     }
/*      */     
/* 1462 */     if (isAtWar(iCivA, iCivB)) {
/*      */       return;
/*      */     }
/*      */     
/* 1466 */     int extraRand = (GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES_EXTRA_RANDOM > 0) ? Game.oR.nextInt(GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES_EXTRA_RANDOM) : 0;
/* 1467 */     int turnID = Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_ALLIANCE_EXPIRES + extraRand;
/*      */     
/* 1469 */     if (turn > 0) {
/* 1470 */       turnID = turn;
/* 1471 */       (Game.getCiv(iCivA)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_ALLIANCE_COST;
/*      */     } 
/*      */     
/* 1474 */     if (!fromMulti) {
/* 1475 */       if (!getCanJoinNewAlliance(iCivA)) {
/*      */         return;
/*      */       }
/*      */       
/* 1479 */       if (!getCanJoinNewAlliance(iCivB)) {
/*      */         return;
/*      */       }
/*      */       
/* 1483 */       if (SteamMultiManager.isHost()) {
/* 1484 */         M_Alliance.data.add(new M_DiplomacyData(iCivA, iCivB, turnID));
/*      */       } else {
/*      */         
/* 1487 */         M_Alliance.requestCommand(iCivA, iCivB);
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/* 1492 */     (Game.getCiv(iCivA)).diplomacy.addAlliance(iCivB, turnID);
/* 1493 */     (Game.getCiv(iCivB)).diplomacy.addAlliance(iCivA, turnID);
/*      */     
/* 1495 */     if (iCivA == Game.player.iCivID) {
/* 1496 */       Game.getCiv(iCivB).updateArmyImgID();
/* 1497 */       Game.player.fog.updateFogOfWar_Civ(iCivB);
/*      */     }
/* 1499 */     else if (iCivB == Game.player.iCivID) {
/* 1500 */       Game.getCiv(iCivA).updateArmyImgID();
/* 1501 */       Game.player.fog.updateFogOfWar_Civ(iCivA);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void removeAlliance(int iCivA, int iCivB) {
/* 1506 */     (Game.getCiv(iCivA)).diplomacy.removeAlliance(iCivB);
/* 1507 */     (Game.getCiv(iCivB)).diplomacy.removeAlliance(iCivA);
/*      */     
/* 1509 */     if (iCivA == Game.player.iCivID) {
/* 1510 */       Game.getCiv(iCivB).updateArmyImgID();
/* 1511 */       Game.player.fog.updateFogOfWar_Civ(iCivB);
/*      */     }
/* 1513 */     else if (iCivB == Game.player.iCivID) {
/* 1514 */       Game.getCiv(iCivA).updateArmyImgID();
/* 1515 */       Game.player.fog.updateFogOfWar_Civ(iCivA);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getAlliance_Score_BASE_VALUE(int civFrom, int civTo) {
/* 1522 */     return GameValues.diplomacy.ALLIANCE_SCORE_BASE_VALUE * Math.max(GameValues.diplomacy.ALLIANCE_SCORE_BASE_RANK_SCORE_MIN, Math.min(GameValues.diplomacy.ALLIANCE_SCORE_BASE_RANK_SCORE_MAX, (Game.getCiv(civTo)).iCivRankScore / (Game.getCiv(civFrom)).iCivRankScore));
/*      */   }
/*      */   
/*      */   public static final float getAlliance_Score_SameRivals(int civFrom, int civTo) {
/* 1526 */     float out = 0.0F;
/*      */     
/* 1528 */     if ((Game.getCiv(civFrom)).diplomacy.rivals.size() > 0) {
/* 1529 */       Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(civFrom)).diplomacy.rivals.entrySet().iterator();
/*      */ 
/*      */       
/* 1532 */       while (it.hasNext()) {
/* 1533 */         Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */         
/* 1535 */         if ((Game.getCiv(civTo)).diplomacy.isRival(tData.iCivID)) {
/* 1536 */           out += GameValues.diplomacy.ALLIANCE_SCORE_PER_SAME_RIVAL;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1541 */     return out;
/*      */   }
/*      */   
/*      */   public static final int getAlliance_Score(int civFrom, int civTo) {
/* 1545 */     if (!getCanJoinNewAlliance(civFrom) || !getCanJoinNewAlliance(civTo)) {
/* 1546 */       return GameValues.diplomacy.ALLIANCE_SCORE_MAX_NUM_OF_ALLIANCES;
/*      */     }
/*      */     
/* 1549 */     if ((Game.getCiv(civFrom)).diplomacy.isAtWar()) {
/* 1550 */       return (int)GameValues.diplomacy.ALLIANCE_SCORE_AT_WAR;
/*      */     }
/*      */     
/* 1553 */     return 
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
/* 1570 */       (int)(getAlliance_Score_BASE_VALUE(civFrom, civTo) + (Game.getCiv(civTo)).diplomacy.getRelation(civFrom) * GameValues.diplomacy.ALLIANCE_SCORE_PER_RELATION + GameValues.diplomacy.ALLIANCE_SCORE_DISTANCE * Game.getDistance_PercOfMax(Game.getCiv(civFrom).getCapitalProvinceID(), Game.getCiv(civTo).getCapitalProvinceID()) + ((Game.getCiv(civTo)).diplomacy.isRival(civFrom) ? GameValues.diplomacy.ALLIANCE_SCORE_RIVALS : 0.0F) + ((Game.getCiv(civFrom)).diplomacy.isRival(civTo) ? GameValues.diplomacy.ALLIANCE_SCORE_RIVALS : 0.0F) + getAlliance_Score_SameRivals(civFrom, civTo) + ((Game.getCiv(civTo).getPuppetOfCivID() == civFrom) ? GameValues.diplomacy.ALLIANCE_SCORE_FOR_VASSAL_OF_CIV : 0.0F) + Game.getCiv(civFrom).getAggressiveExpansion() * GameValues.diplomacy.ALLIANCE_SCORE_PER_AGGRESSIVE_EXPANSION + ((Game.getCiv(civFrom).getReligionID() != Game.getCiv(civTo).getReligionID()) ? (((Game.religionManager.getReligion(Game.getCiv(civFrom).getReligionID())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(civTo).getReligionID())).ReligionGroupID) ? GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_RELIGION_GROUP : GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_RELIGION) : 0.0F) + ((Game.getCiv(civFrom).getIdeologyID() != Game.getCiv(civTo).getIdeologyID()) ? (((Game.ideologiesManager.getIdeology(Game.getCiv(civFrom).getIdeologyID())).GOV_GROUP_ID != (Game.ideologiesManager.getIdeology(Game.getCiv(civTo).getIdeologyID())).GOV_GROUP_ID) ? GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_GOVERNMENT_GROUP : GameValues.diplomacy.ALLIANCE_SCORE_DIFFERENT_GOVERNMENT) : 0.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getDefensivePact_Score_BASE_VALUE(int civFrom, int civTo) {
/* 1576 */     return GameValues.diplomacy.DEFENSIVE_PACT_SCORE_BASE_VALUE * Math.max(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_BASE_RANK_SCORE_MIN, Math.min(GameValues.diplomacy.DEFENSIVE_PACT_SCORE_BASE_RANK_SCORE_MAX, (Game.getCiv(civTo)).iCivRankScore / (Game.getCiv(civFrom)).iCivRankScore));
/*      */   }
/*      */   
/*      */   public static final float getDefensivePact_Score_SameRivals(int civFrom, int civTo) {
/* 1580 */     float out = 0.0F;
/*      */     
/* 1582 */     if ((Game.getCiv(civFrom)).diplomacy.rivals.size() > 0) {
/* 1583 */       Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(civFrom)).diplomacy.rivals.entrySet().iterator();
/*      */ 
/*      */       
/* 1586 */       while (it.hasNext()) {
/* 1587 */         Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */         
/* 1589 */         if ((Game.getCiv(civTo)).diplomacy.isRival(tData.iCivID)) {
/* 1590 */           out += GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_SAME_RIVAL;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1595 */     return out;
/*      */   }
/*      */   
/*      */   public static final int getDefensivePact_Score(int civFrom, int civTo) {
/* 1599 */     if ((Game.getCiv(civFrom)).diplomacy.isAtWar()) {
/* 1600 */       return (int)GameValues.diplomacy.DEFENSIVE_PACT_SCORE_AT_WAR;
/*      */     }
/*      */     
/* 1603 */     return 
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
/* 1621 */       (int)(getDefensivePact_Score_BASE_VALUE(civFrom, civTo) + (Game.getCiv(civTo)).diplomacy.getRelation(civFrom) * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_RELATION + GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DISTANCE * Game.getDistance_PercOfMax(Game.getCiv(civFrom).getCapitalProvinceID(), Game.getCiv(civTo).getCapitalProvinceID()) + ((Game.getCiv(civTo)).diplomacy.isRival(civFrom) ? GameValues.diplomacy.DEFENSIVE_PACT_SCORE_RIVALS : 0.0F) + ((Game.getCiv(civFrom)).diplomacy.isRival(civTo) ? GameValues.diplomacy.DEFENSIVE_PACT_SCORE_RIVALS : 0.0F) + getDefensivePact_Score_SameRivals(civFrom, civTo) + Game.getCiv(civFrom).getAggressiveExpansion() * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_AGGRESSIVE_EXPANSION + ((Game.getCiv(civFrom)).diplomacy.defensivePact.size() + (Game.getCiv(civTo)).diplomacy.defensivePact.size()) * GameValues.diplomacy.DEFENSIVE_PACT_SCORE_PER_DEFENSIVE_PACT + ((Game.getCiv(civFrom).getReligionID() != Game.getCiv(civTo).getReligionID()) ? (((Game.religionManager.getReligion(Game.getCiv(civFrom).getReligionID())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(civTo).getReligionID())).ReligionGroupID) ? GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_RELIGION_GROUP : GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_RELIGION) : 0.0F) + ((Game.getCiv(civFrom).getIdeologyID() != Game.getCiv(civTo).getIdeologyID()) ? (((Game.ideologiesManager.getIdeology(Game.getCiv(civFrom).getIdeologyID())).GOV_GROUP_ID != (Game.ideologiesManager.getIdeology(Game.getCiv(civTo).getIdeologyID())).GOV_GROUP_ID) ? GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_GOVERNMENT_GROUP : GameValues.diplomacy.DEFENSIVE_PACT_SCORE_DIFFERENT_GOVERNMENT) : 0.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final float getNonAggression_Score_BASE_VALUE(int civFrom, int civTo) {
/* 1629 */     return GameValues.diplomacy.NON_AGGRESSION_SCORE_BASE_VALUE * Math.max(GameValues.diplomacy.NON_AGGRESSION_SCORE_BASE_RANK_SCORE_MIN, Math.min(GameValues.diplomacy.NON_AGGRESSION_SCORE_BASE_RANK_SCORE_MAX, (Game.getCiv(civTo)).iCivRankScore / (Game.getCiv(civFrom)).iCivRankScore));
/*      */   }
/*      */   
/*      */   public static final float getNonAggression_Score_SameRivals(int civFrom, int civTo) {
/* 1633 */     float out = 0.0F;
/*      */     
/* 1635 */     if ((Game.getCiv(civFrom)).diplomacy.rivals.size() > 0) {
/* 1636 */       Iterator<Map.Entry<Integer, Diplomacy.DiplomacyData>> it = (Game.getCiv(civFrom)).diplomacy.rivals.entrySet().iterator();
/*      */ 
/*      */       
/* 1639 */       while (it.hasNext()) {
/* 1640 */         Diplomacy.DiplomacyData tData = (Diplomacy.DiplomacyData)((Map.Entry)it.next()).getValue();
/*      */         
/* 1642 */         if ((Game.getCiv(civTo)).diplomacy.isRival(tData.iCivID)) {
/* 1643 */           out += GameValues.diplomacy.NON_AGGRESSION_SCORE_PER_SAME_RIVAL;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1648 */     return out;
/*      */   }
/*      */   
/*      */   public static final int getNonAggression_Score(int civFrom, int civTo) {
/* 1652 */     if ((Game.getCiv(civFrom)).diplomacy.isAtWar()) {
/* 1653 */       return (int)GameValues.diplomacy.NON_AGGRESSION_SCORE_AT_WAR;
/*      */     }
/*      */     
/* 1656 */     return 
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
/* 1672 */       (int)(getDefensivePact_Score_BASE_VALUE(civFrom, civTo) + (Game.getCiv(civTo)).diplomacy.getRelation(civFrom) * GameValues.diplomacy.NON_AGGRESSION_SCORE_PER_RELATION + GameValues.diplomacy.NON_AGGRESSION_SCORE_DISTANCE * Game.getDistance_PercOfMax(Game.getCiv(civFrom).getCapitalProvinceID(), Game.getCiv(civTo).getCapitalProvinceID()) + ((Game.getCiv(civTo)).diplomacy.isRival(civFrom) ? GameValues.diplomacy.NON_AGGRESSION_SCORE_RIVALS : 0.0F) + ((Game.getCiv(civFrom)).diplomacy.isRival(civTo) ? GameValues.diplomacy.NON_AGGRESSION_SCORE_RIVALS : 0.0F) + ((Game.getCiv(civFrom)).diplomacy.nonAggressionPact.size() + (Game.getCiv(civTo)).diplomacy.nonAggressionPact.size()) * GameValues.diplomacy.NON_AGGRESSION_SCORE_PER_NON_AGGRESSION_PACTS + getNonAggression_Score_SameRivals(civFrom, civTo) + ((Game.getCiv(civFrom).getReligionID() != Game.getCiv(civTo).getReligionID()) ? (((Game.religionManager.getReligion(Game.getCiv(civFrom).getReligionID())).ReligionGroupID != (Game.religionManager.getReligion(Game.getCiv(civTo).getReligionID())).ReligionGroupID) ? GameValues.diplomacy.NON_AGGRESSION_SCORE_DIFFERENT_RELIGION_GROUP : GameValues.diplomacy.NON_AGGRESSION_SCORE_DIFFERENT_RELIGION) : 0.0F) + ((Game.getCiv(civFrom).getIdeologyID() != Game.getCiv(civTo).getIdeologyID()) ? (((Game.ideologiesManager.getIdeology(Game.getCiv(civFrom).getIdeologyID())).GOV_GROUP_ID != (Game.ideologiesManager.getIdeology(Game.getCiv(civTo).getIdeologyID())).GOV_GROUP_ID) ? GameValues.diplomacy.NON_AGGRESSION_SCORE_DIFFERENT_GOVERNMENT_GROUP : GameValues.diplomacy.NON_AGGRESSION_SCORE_DIFFERENT_GOVERNMENT) : 0.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void addVassal(int iCivA, int iCivB) {
/* 1680 */     if (iCivA == iCivB) {
/*      */       return;
/*      */     }
/*      */     
/* 1684 */     if (isAtWar(iCivA, iCivB)) {
/*      */       return;
/*      */     }
/*      */     
/* 1688 */     Game.getCiv(iCivB).setPuppetOfCivID(iCivA);
/*      */     
/* 1690 */     if (iCivA == Game.player.iCivID) {
/* 1691 */       Game.getCiv(iCivB).updateArmyImgID();
/* 1692 */       Game.player.fog.updateFogOfWar_Civ(iCivB);
/*      */     }
/* 1694 */     else if (iCivB == Game.player.iCivID) {
/* 1695 */       Game.getCiv(iCivA).updateArmyImgID();
/* 1696 */       Game.player.fog.updateFogOfWar_Civ(iCivA);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void removeVassal(int iCivA) {
/* 1701 */     if (Game.getCiv(iCivA).getPuppetOfCivID() != iCivA) {
/* 1702 */       int updateFog = Game.getCiv(iCivA).getPuppetOfCivID();
/*      */       
/* 1704 */       Game.getCiv(iCivA).setPuppetOfCivID(iCivA);
/*      */       
/* 1706 */       if (iCivA == Game.player.iCivID) {
/* 1707 */         Game.getCiv(updateFog).updateArmyImgID();
/* 1708 */         Game.player.fog.updateFogOfWar_Civ(updateFog);
/*      */       }
/* 1710 */       else if (updateFog == Game.player.iCivID) {
/* 1711 */         Game.getCiv(iCivA).updateArmyImgID();
/* 1712 */         Game.player.fog.updateFogOfWar_Civ(iCivA);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void addTruce(int iCivA, int iCivB) {
/* 1720 */     if (iCivA == iCivB) {
/*      */       return;
/*      */     }
/*      */     
/* 1724 */     if (isAtWar(iCivA, iCivB)) {
/*      */       return;
/*      */     }
/*      */     
/* 1728 */     (Game.getCiv(iCivA)).diplomacy.addTruce(iCivB, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_TRUCE_EXPIRES);
/* 1729 */     (Game.getCiv(iCivB)).diplomacy.addTruce(iCivA, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_TRUCE_EXPIRES);
/*      */   }
/*      */   
/*      */   public static final void removeTruce(int iCivA, int iCivB) {
/* 1733 */     (Game.getCiv(iCivA)).diplomacy.removeTruce(iCivB);
/* 1734 */     (Game.getCiv(iCivB)).diplomacy.removeTruce(iCivA);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerDefensivePact(int iFromCivID, int iToCivID) {
/* 1740 */     if ((Game.getCiv(iFromCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST) {
/* 1741 */       return false;
/*      */     }
/*      */     
/* 1744 */     if (isAtWar(iFromCivID, iToCivID)) {
/* 1745 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1749 */     (Game.getCiv(iFromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_COST;
/*      */     
/* 1751 */     if (iToCivID == Game.player.iCivID) {
/* 1752 */       Game.player.addMessage((PMessage)new PMessageDefensivePact(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 1754 */       return true;
/*      */     } 
/*      */     
/* 1757 */     if (getDefensivePact_Score(iFromCivID, iToCivID) >= 0) {
/* 1758 */       acceptDefensivePactOffer(iFromCivID, iToCivID);
/*      */     } else {
/*      */       
/* 1761 */       declineDefensivePactOffer(iFromCivID, iToCivID);
/*      */     } 
/*      */ 
/*      */     
/* 1765 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptDefensivePactOffer(int iCivA, int iCivB) {
/* 1769 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 1770 */       InGame_Info.iCivID = iCivA;
/* 1771 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 1773 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("DefensivePact"), Game.getCiv(iCivA).getCivName() + " - " + Game.getCiv(iCivB).getCivName());
/* 1774 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 1777 */     addDefensivePact(iCivA, iCivB);
/*      */     
/* 1779 */     if (iCivA != Game.player.iCivID && GameValues.value.DRAW_DIPLOMACY_LINES_WHEN_DEFENSIVE_PACT_SIGNED && 
/* 1780 */       Game.getCiv(iCivA).getCapitalProvinceID() >= 0 && Game.getCiv(iCivB).getCapitalProvinceID() >= 0) {
/* 1781 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(iCivA).getCapitalProvinceID(), Game.getCiv(iCivB).getCapitalProvinceID(), COLOR_DEFENSIVE_PACT);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void declineDefensivePactOffer(int iCivA, int iCivB) {
/* 1787 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 1788 */       InGame_Info.iCivID = iCivA;
/* 1789 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 1791 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("ProposalWasRejected"), Game.getCiv(iCivA).getCivName() + " - " + Game.getCiv(iCivB).getCivName());
/* 1792 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void addDefensivePact(int iCivA, int iCivB) {
/* 1797 */     if (iCivA == iCivB) {
/*      */       return;
/*      */     }
/*      */     
/* 1801 */     if (isAtWar(iCivA, iCivB)) {
/*      */       return;
/*      */     }
/*      */     
/* 1805 */     (Game.getCiv(iCivA)).diplomacy.addDefensivePact(iCivB, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_EXPIRES);
/* 1806 */     (Game.getCiv(iCivB)).diplomacy.addDefensivePact(iCivA, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_DEFENSIVE_PACT_EXPIRES);
/*      */   }
/*      */   
/*      */   public static final void removeDefensivePact(int iCivA, int iCivB) {
/* 1810 */     (Game.getCiv(iCivA)).diplomacy.removeDefensivePact(iCivB);
/* 1811 */     (Game.getCiv(iCivB)).diplomacy.removeDefensivePact(iCivA);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerNonAggressionPact(int iFromCivID, int iToCivID) {
/* 1817 */     if ((Game.getCiv(iFromCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_COST) {
/* 1818 */       return false;
/*      */     }
/*      */     
/* 1821 */     if (isAtWar(iFromCivID, iToCivID)) {
/* 1822 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1826 */     (Game.getCiv(iFromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_COST;
/*      */     
/* 1828 */     if (iToCivID == Game.player.iCivID) {
/* 1829 */       Game.player.addMessage((PMessage)new PMessageNonAggressionPact(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 1831 */       return true;
/*      */     } 
/*      */     
/* 1834 */     if (getNonAggression_Score(iFromCivID, iToCivID) >= 0) {
/* 1835 */       acceptNonAggressionOffer(iFromCivID, iToCivID);
/*      */     } else {
/*      */       
/* 1838 */       declineNonAggressionOffer(iFromCivID, iToCivID);
/*      */     } 
/*      */     
/* 1841 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptNonAggressionOffer(int iCivA, int iCivB) {
/* 1845 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 1846 */       InGame_Info.iCivID = iCivA;
/* 1847 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 1849 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("NonAggressionPact"), Game.getCiv(iCivA).getCivName() + " - " + Game.getCiv(iCivB).getCivName());
/* 1850 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 1853 */     addNonAggressionPact(iCivA, iCivB);
/*      */     
/* 1855 */     if (iCivA != Game.player.iCivID && GameValues.value.DRAW_DIPLOMACY_LINES_WHEN_NON_AGGRESSION_SIGNED && 
/* 1856 */       Game.getCiv(iCivA).getCapitalProvinceID() >= 0 && Game.getCiv(iCivB).getCapitalProvinceID() >= 0) {
/* 1857 */       ProvinceDraw.addDiplomacyLines(Game.getCiv(iCivA).getCapitalProvinceID(), Game.getCiv(iCivB).getCapitalProvinceID(), COLOR_NON_AGGRESSION_PACT);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void declineNonAggressionOffer(int iCivA, int iCivB) {
/* 1863 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 1864 */       InGame_Info.iCivID = iCivA;
/* 1865 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 1867 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("ProposalWasRejected"), Game.getCiv(iCivA).getCivName() + " - " + Game.getCiv(iCivB).getCivName());
/* 1868 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void addNonAggressionPact(int iCivA, int iCivB) {
/* 1874 */     if (iCivA == iCivB) {
/*      */       return;
/*      */     }
/*      */     
/* 1878 */     if (isAtWar(iCivA, iCivB)) {
/*      */       return;
/*      */     }
/*      */     
/* 1882 */     (Game.getCiv(iCivA)).diplomacy.addNonAggressionPact(iCivB, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_EXPIRES);
/* 1883 */     (Game.getCiv(iCivB)).diplomacy.addNonAggressionPact(iCivA, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_NON_AGGRESSION_PACT_EXPIRES);
/*      */   }
/*      */   
/*      */   public static final void removeNonAggressionPact(int iCivA, int iCivB) {
/* 1887 */     (Game.getCiv(iCivA)).diplomacy.removeNonAggressionPact(iCivB);
/* 1888 */     (Game.getCiv(iCivB)).diplomacy.removeNonAggressionPact(iCivA);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerMilitaryAccess(int iFromCivID, int iToCivID) {
/* 1894 */     if ((Game.getCiv(iFromCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_OFFER_MILITARY_ACCESS_COST) {
/* 1895 */       return false;
/*      */     }
/*      */     
/* 1898 */     if (isAtWar(iFromCivID, iToCivID)) {
/* 1899 */       return false;
/*      */     }
/*      */     
/* 1902 */     (Game.getCiv(iFromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_OFFER_MILITARY_ACCESS_COST;
/*      */     
/* 1904 */     if (iToCivID == Game.player.iCivID);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1912 */     acceptOfferMilitaryAccess(iFromCivID, iToCivID);
/*      */     
/* 1914 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptOfferMilitaryAccess(int iCivA, int iCivB) {
/* 1918 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 1919 */       InGame_Info.iCivID = iCivB;
/* 1920 */       InGame_Info.iCivID2 = iCivA;
/*      */       
/* 1922 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("MilitaryAccess"), Game.getCiv(iCivB).getCivName() + " - " + Game.getCiv(iCivA).getCivName());
/* 1923 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 1926 */     addMilitaryAccess(iCivB, iCivA);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean demandMilitaryAccess(int fromCivID, int toCivID) {
/* 1932 */     if ((Game.getCiv(fromCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST) {
/* 1933 */       return false;
/*      */     }
/*      */     
/* 1936 */     if (isAtWar(fromCivID, toCivID)) {
/* 1937 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 1941 */     (Game.getCiv(fromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_DEMAND_MILITARY_ACCESS_COST;
/*      */     
/* 1943 */     if (toCivID == Game.player.iCivID) {
/* 1944 */       Game.player.addMessage((PMessage)new PMessageDemandMilitaryAccess(fromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 1946 */       return true;
/*      */     } 
/*      */     
/* 1949 */     if ((Game.getCiv(fromCivID)).diplomacy.getRelation(toCivID) < (Game.aiValuesDiplomacy.AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW + (
/* 1950 */       (Game.getCiv(toCivID)).diplomacy.isRival(fromCivID) ? Game.aiValuesDiplomacy.AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_RIVAL : 0) + (
/* 1951 */       (Game.getCiv(fromCivID).getReligionID() != Game.getCiv(toCivID).getReligionID()) ? Game.aiValuesDiplomacy.AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_DIFFERENT_RELIGION : 0) + (
/* 1952 */       (Game.getCiv(fromCivID).getIdeologyID() != Game.getCiv(toCivID).getIdeologyID()) ? Game.aiValuesDiplomacy.AI_MILITARY_ACCESS_DECLINE_IF_RELATIONS_BELOW_EXTRA_DIFFERENT_GOVERNMENT : 0))) {
/*      */       
/* 1954 */       if (fromCivID == Game.player.iCivID) {
/* 1955 */         Game.player.addMessage((PMessage)new PMessageMilitaryAccessRefused(toCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       }
/*      */       
/* 1958 */       return false;
/*      */     } 
/*      */ 
/*      */     
/* 1962 */     acceptDemandMilitaryAccess(fromCivID, toCivID);
/*      */     
/* 1964 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptDemandMilitaryAccess(int iCivA, int iCivB) {
/* 1968 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 1969 */       InGame_Info.iCivID = iCivA;
/* 1970 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 1972 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("MilitaryAccess"), Game.getCiv(iCivA).getCivName() + " - " + Game.getCiv(iCivB).getCivName());
/* 1973 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 1976 */     addMilitaryAccess(iCivA, iCivB);
/*      */   }
/*      */ 
/*      */   
/*      */   public static final boolean addMilitaryAccess(int iCivA, int iCivB) {
/* 1981 */     if (iCivA == iCivB) {
/* 1982 */       return false;
/*      */     }
/*      */     
/* 1985 */     if (isAtWar(iCivA, iCivB)) {
/* 1986 */       return false;
/*      */     }
/*      */     
/* 1989 */     (Game.getCiv(iCivA)).diplomacy.addMilitaryAccess(iCivB, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MILITARY_ACCESS_EXPIRES);
/*      */     
/* 1991 */     return true;
/*      */   }
/*      */   
/*      */   public static final void removeMilitaryAccess(int iCivA, int iCivB) {
/* 1995 */     (Game.getCiv(iCivA)).diplomacy.removeMilitaryAccess(iCivB);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean offerGuarantee(int iFromCivID, int iToCivID) {
/* 2001 */     if ((Game.getCiv(iFromCivID)).fDiplomacy < GameValues.diplomacy.DIPLOMACY_GUARANTEE_COST) {
/* 2002 */       return false;
/*      */     }
/*      */     
/* 2005 */     if (isAtWar(iFromCivID, iToCivID)) {
/* 2006 */       return false;
/*      */     }
/*      */ 
/*      */     
/* 2010 */     (Game.getCiv(iFromCivID)).fDiplomacy -= GameValues.diplomacy.DIPLOMACY_GUARANTEE_COST;
/*      */     
/* 2012 */     if (iToCivID == Game.player.iCivID) {
/* 2013 */       Game.player.addMessage((PMessage)new PMessageGuarantee(iFromCivID, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_MESSAGE_DAYS));
/*      */       
/* 2015 */       return true;
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2021 */     acceptGuaranteeOffer(iFromCivID, iToCivID);
/*      */     
/* 2023 */     return true;
/*      */   }
/*      */   
/*      */   public static final void acceptGuaranteeOffer(int iCivA, int iCivB) {
/* 2027 */     if (iCivA == Game.player.iCivID || iCivB == Game.player.iCivID) {
/* 2028 */       InGame_Info.iCivID = iCivA;
/* 2029 */       InGame_Info.iCivID2 = iCivB;
/*      */       
/* 2031 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("GuaranteeIndependence"), Game.getCiv(iCivA).getCivName() + " - " + Game.getCiv(iCivB).getCivName());
/* 2032 */       InGame_Info.imgID = Images.infoDiplomacy;
/*      */     } 
/*      */     
/* 2035 */     addGuarantee(iCivA, iCivB);
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void addGuarantee(int iCivA, int iCivB) {
/* 2040 */     if (iCivA == iCivB) {
/*      */       return;
/*      */     }
/*      */     
/* 2044 */     if (isAtWar(iCivA, iCivB)) {
/*      */       return;
/*      */     }
/*      */     
/* 2048 */     (Game.getCiv(iCivA)).diplomacy.addGuarantee(iCivB, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_GUARANTEE_EXPIRES);
/* 2049 */     (Game.getCiv(iCivB)).diplomacy.addGuaranteeByCivID(iCivA, Game_Calendar.TURN_ID + GameValues.diplomacy.DIPLOMACY_GUARANTEE_EXPIRES);
/*      */   }
/*      */   
/*      */   public static final void removeGuarantee(int iCivA, int iCivB) {
/* 2053 */     (Game.getCiv(iCivA)).diplomacy.removeGuarantee(iCivB);
/* 2054 */     (Game.getCiv(iCivB)).diplomacy.removeGuaranteeByCivID(iCivA);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final boolean whitePeace(String warKey) {
/*      */     try {
/* 2061 */       if (WarManager.lWars.containsKey(warKey)) {
/* 2062 */         ((War)WarManager.lWars.get(warKey)).peaceTreaty();
/*      */         
/* 2064 */         WarManager.lWars.remove(warKey);
/*      */       } 
/* 2066 */     } catch (Exception ex) {
/* 2067 */       CFG.exceptionStack(ex);
/* 2068 */       return false;
/*      */     } 
/*      */ 
/*      */     
/* 2072 */     return true;
/*      */   }
/*      */   
/*      */   public static final boolean surrenderWar(String warKey, int civID) {
/*      */     try {
/* 2077 */       if (WarManager.lWars.containsKey(warKey) && (((WarCivilization)((War)WarManager.lWars.get(warKey)).lAggressors.get(0)).iCivID == civID || ((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(0)).iCivID == civID)) {
/* 2078 */         ((War)WarManager.lWars.get(warKey)).warScore = (((War)WarManager.lWars.get(warKey)).isAggressor(civID) ? -1 : true) * GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE * 2.0F;
/*      */         
/* 2080 */         AI_PeaceTreaty.peaceTreaty(warKey, ((War)WarManager.lWars.get(warKey)).isDefender(civID) ? ((WarCivilization)((War)WarManager.lWars.get(warKey)).lAggressors.get(0)).iCivID : ((WarCivilization)((War)WarManager.lWars.get(warKey)).lDefenders.get(0)).iCivID, civID);
/*      */       } 
/* 2082 */     } catch (Exception ex) {
/* 2083 */       CFG.exceptionStack(ex);
/* 2084 */       return false;
/*      */     } 
/*      */ 
/*      */     
/* 2088 */     return true;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\map\diplomacy\DiplomacyManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */