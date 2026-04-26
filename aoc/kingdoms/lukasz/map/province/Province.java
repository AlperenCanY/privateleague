/*      */ package aoc.kingdoms.lukasz.map.province;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.events.EventsManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvincesBG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Merge;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Split;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Update;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Battle.M_BattleStart;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied.M_Occupy;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Occupied.M_OccupyRetake;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuilding;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildBuildingCancel;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_BuildingDestroy;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_ConvertReligion;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_CreateCore;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_GrowthRate;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_IncreaseManpower;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Infrastructure;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Invest;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_ProvinceInvestData;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_TaxEfficiency;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Province.M_Wonder;
/*      */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*      */ import aoc.kingdoms.lukasz.map.BonusesManager;
/*      */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.SiegeManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*      */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*      */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.map.City;
/*      */ import aoc.kingdoms.lukasz.map.plague.ProvincePlague;
/*      */ import aoc.kingdoms.lukasz.map.province.data.ProvinceData_Population;
/*      */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonder;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.Pixmap;
/*      */ import com.badlogic.gdx.graphics.PixmapIO;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.concurrent.CopyOnWriteArrayList;
/*      */ import space.earlygrey.shapedrawer.JoinType;
/*      */ 
/*      */ 
/*      */ public class Province
/*      */ {
/*   72 */   public int iProvinceID = 0;
/*   73 */   private Image provinceBG = null;
/*   74 */   public int provinceBGExtraY = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void clearData() {
/*   80 */     this.lArmies.clear();
/*   81 */     this.iArmiesSize = 0;
/*      */     
/*   83 */     clearPopulationData();
/*      */     
/*   85 */     this.buildings.clear();
/*   86 */     this.iBuildingsSize = 0;
/*      */     
/*   88 */     this.buildingsConstruction.clear();
/*   89 */     this.iBuildingsConstructionSize = 0;
/*      */     
/*   91 */     this.iBuildingsLimit = GameValues.buildings.BUILDINGS_LIMIT_DEFAULT;
/*      */     
/*   93 */     this.provinceInvestDaysLeft.clear();
/*   94 */     this.iProvinceInvestSize = 0;
/*      */     
/*   96 */     this.provinceIncreaseManpowerDaysLeft.clear();
/*   97 */     this.iProvinceIncreaseManpowerSize = 0;
/*      */     
/*   99 */     this.provinceIncreasTaxEfficiencyDaysLeft.clear();
/*  100 */     this.iProvinceIncreaseTaxEfficiencySize = 0;
/*      */     
/*  102 */     this.provinceIncreaseGrowthRateDaysLeft.clear();
/*  103 */     this.iProvinceIncreaseGrowthRateSize = 0;
/*      */     
/*  105 */     this.provinceDevelopInfrastructureDaysLeft.clear();
/*  106 */     this.iProvinceDevelopInfrastructureSize = 0;
/*      */     
/*  108 */     this.provincePlague = null;
/*      */     
/*  110 */     this.iInfrastructureMax = GameValues.infrastructure.INFRASTRUCTURE_MAX_DEFAULT;
/*  111 */     this.isCapital = false;
/*      */     
/*  113 */     setWonderBuilt(false);
/*  114 */     this.wonderConstruction = null;
/*      */     
/*  116 */     this.provBonuses = new ProvinceBonuses();
/*      */     
/*  118 */     this.religionConversion = null;
/*      */     
/*  120 */     (Game.getProvinceData5(getProvinceID())).co.clear();
/*  121 */     this.iCoresSize = 0;
/*  122 */     this.haveACore = false;
/*      */     
/*  124 */     this.coreCreation = null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  132 */   private CopyOnWriteArrayList<ArmyDivision> lArmies = new CopyOnWriteArrayList<>();
/*  133 */   private int iArmiesSize = 0;
/*      */   
/*  135 */   public List<ProvinceConstructedBuilding> buildings = new ArrayList<>();
/*  136 */   public int iBuildingsSize = 0;
/*      */   
/*  138 */   public int provincePopulationSize = 0;
/*  139 */   public int provincePopulationTotal = 0;
/*      */   
/*  141 */   public List<ProvinceConstructionBuilding> buildingsConstruction = new ArrayList<>();
/*  142 */   public int iBuildingsConstructionSize = 0;
/*      */   
/*  144 */   public int iBuildingsLimit = GameValues.buildings.BUILDINGS_LIMIT_DEFAULT;
/*      */   
/*  146 */   public List<ProvinceInvest> provinceInvestDaysLeft = new ArrayList<>();
/*  147 */   public int iProvinceInvestSize = 0;
/*      */   
/*  149 */   public List<ProvinceInvest> provinceIncreaseManpowerDaysLeft = new ArrayList<>();
/*  150 */   public int iProvinceIncreaseManpowerSize = 0;
/*      */   
/*  152 */   public List<ProvinceInvest> provinceIncreasTaxEfficiencyDaysLeft = new ArrayList<>();
/*  153 */   public int iProvinceIncreaseTaxEfficiencySize = 0;
/*      */   
/*  155 */   public List<ProvinceInvest> provinceIncreaseGrowthRateDaysLeft = new ArrayList<>();
/*  156 */   public int iProvinceIncreaseGrowthRateSize = 0;
/*      */   
/*  158 */   public List<ProvinceInvest> provinceDevelopInfrastructureDaysLeft = new ArrayList<>();
/*  159 */   public int iProvinceDevelopInfrastructureSize = 0;
/*      */   
/*  161 */   public ProvincePlague provincePlague = null;
/*      */   
/*  163 */   public int iInfrastructureMax = GameValues.infrastructure.INFRASTRUCTURE_MAX_DEFAULT;
/*      */   
/*      */   public boolean isCapital = false;
/*      */   public boolean fogDrawArmy = true;
/*      */   
/*  168 */   public Fog_DrawLandProvince fog_drawLandProvince = new Fog_DrawLandProvince() { public void drawLandProvinceFog(SpriteBatch oSB, float fProvinceAlpha) {} }
/*      */   ;
/*  170 */   public int wonderID = -1;
/*  171 */   public ProvinceInvest wonderConstruction = null;
/*      */   
/*  173 */   public ProvinceBonuses provBonuses = new ProvinceBonuses();
/*      */   
/*  175 */   public ProvinceInvest religionConversion = null;
/*      */   
/*  177 */   public int iCoresSize = 0;
/*      */   
/*      */   public boolean haveACore = false;
/*      */   
/*  181 */   public ProvinceInvest coreCreation = null;
/*      */ 
/*      */ 
/*      */   
/*  185 */   private String sProvinceName = "";
/*  186 */   private String sProvinceNameUpperCase = "";
/*  187 */   public int iProvinceNameLength_Minus1 = 0;
/*      */   
/*  189 */   private int iContinentID = 1;
/*      */   
/*      */   private int iGeoRegionID;
/*      */   
/*  193 */   private int iTerrainTypeID = 1;
/*      */   
/*  195 */   private int iResourceID = -1;
/*      */   
/*  197 */   public float BaseDevelopment = 1.0F;
/*      */   
/*      */   public float fBaseGrowthRate;
/*  200 */   private int iLevelOfPort = 0;
/*      */   
/*      */   private boolean seaProvince = false;
/*  203 */   private List<City> lCities = new ArrayList<>();
/*      */   private boolean drawCities = true;
/*  205 */   private int iCitiesSize = 0;
/*      */ 
/*      */   
/*      */   private boolean haveCity = false;
/*      */   
/*  210 */   public float fProvinceIncome = 0.0F;
/*      */   
/*  212 */   public float fProvinceIncomeTaxation = 0.0F;
/*  213 */   public float fProvinceIncomeEconomy = 0.0F;
/*  214 */   public float fProvinceIncomeProduction = 0.0F;
/*      */ 
/*      */ 
/*      */   
/*  218 */   public float fProvinceMaintenance = 0.0F;
/*      */ 
/*      */ 
/*      */   
/*  222 */   public float fProvinceValue = 1.0F;
/*      */ 
/*      */   
/*      */   public boolean peaceTreatyIsToTake = false;
/*      */   
/*      */   public boolean peaceTreatyIsTaken = false;
/*      */   
/*  229 */   public int aiPeaceCivID = 0;
/*  230 */   public int aiPeaceScore = 0;
/*      */ 
/*      */ 
/*      */   
/*  234 */   public float aiInvestScore = 0.0F;
/*      */   
/*  236 */   public float aiBuildScore = 0.0F;
/*  237 */   public float aiScore_CoresReligion = 0.0F;
/*      */   
/*  239 */   public float aiDistanceToCapital = 1.0F;
/*      */   
/*  241 */   public int aiRecruitArmyScore = 0;
/*      */   
/*  243 */   public float aiArmyScore = 0.0F;
/*      */   
/*  245 */   public float aiMoveArmyAtWarScore = 0.0F;
/*  246 */   public float aiMoveArmyAtWarScore_DistanceFromArmy = 0.0F;
/*      */   public boolean aiRebelsIndependenceChecked = false;
/*      */   private List<Short> lPointsX;
/*      */   private List<Short> lPointsY;
/*      */   private int iPointsSize;
/*      */   private int iMinX;
/*      */   private int iMinY;
/*      */   private int iMaxX;
/*      */   private int iMaxY;
/*      */   private int iCenterX;
/*      */   private int iCenterY;
/*      */   private int iMinX_Real;
/*      */   private int iMinY_Real;
/*      */   private int iMaxX_Real;
/*      */   private int iMaxY_Real;
/*      */   private int iCenterX_Real;
/*      */   private int iCenterY_Real;
/*      */   public int iCenterShiftX;
/*      */   public int iCenterShiftY;
/*      */   private int iShiftX;
/*      */   private int iShiftY;
/*      */   private int iPortShiftX;
/*      */   private int iPortShiftY;
/*      */   private boolean belowZeroPosX = false;
/*  270 */   private int iTranslateProvincePosX = 0;
/*      */   
/*      */   private boolean drawProvince = false;
/*      */   
/*  274 */   private int iCivRegionID = -1;
/*      */   
/*  276 */   private int iMapModeRegion = -1;
/*      */   
/*      */   public boolean was = false;
/*      */   public boolean wasCivRegion = false;
/*      */   public boolean wasCities = false;
/*      */   public boolean wasAI = false;
/*      */   public boolean wasPlayer = false;
/*      */   public boolean wasRetreat = false;
/*      */   public boolean wasBattleStart = false;
/*      */   public boolean wasBattleEnded = false;
/*  286 */   public int iBattlesInProvince = 0;
/*      */   
/*      */   public boolean drawInMapMode = false;
/*      */   
/*  290 */   public float cityScale = 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  295 */   public List<Integer> lNeighboringProvinces = new ArrayList<>();
/*  296 */   public List<Integer> lNeighboringSeaProvinces = new ArrayList<>();
/*      */   
/*      */   public int iNeighboringProvincesSize;
/*      */   
/*      */   public int iNeighboringSeaProvincesSize;
/*      */   
/*      */   public boolean accessToMainSea = false;
/*  303 */   private List<ProvinceBorder> lProvinceBordersLandByLand = new ArrayList<>();
/*  304 */   private List<ProvinceBorder> lProvinceBordersLandBySea = new ArrayList<>();
/*  305 */   private List<ProvinceBorder> lProvinceBordersSeaBySea = new ArrayList<>();
/*      */   
/*  307 */   private int iProvinceBordersLandByLandSize = 0;
/*  308 */   private int iProvinceBordersLandBySeaSize = 0;
/*  309 */   private int iProvinceBordersSeaBySeaSize = 0; public Color provinceColor; private ProvinceDrawArmy.ProvinceDrawArmyINT drawArmy; public ProvinceDrawArmy.ProvinceDrawDetailsINT drawDetails;
/*      */   private float lastUpdatedDevastation;
/*      */   
/*      */   protected final void drawProvinceBorder(SpriteBatch oSB, float lineWidth, JoinType joinType) {
/*      */     int i;
/*  314 */     for (i = 0; i < this.iProvinceBordersLandBySeaSize; i++) {
/*  315 */       ((ProvinceBorder)this.lProvinceBordersLandBySea.get(i)).drawProvinceBorder.draw(oSB, this.iTranslateProvincePosX, joinType, lineWidth);
/*      */     }
/*      */     
/*  318 */     for (i = 0; i < this.iProvinceBordersSeaBySeaSize; i++) {
/*  319 */       ((ProvinceBorder)this.lProvinceBordersSeaBySea.get(i)).drawProvinceBorder.draw(oSB, this.iTranslateProvincePosX, joinType, lineWidth);
/*      */     }
/*      */     
/*  322 */     for (i = 0; i < this.iProvinceBordersLandByLandSize; i++) {
/*  323 */       ((ProvinceBorder)this.lProvinceBordersLandByLand.get(i)).drawProvinceBorder.draw(oSB, this.iTranslateProvincePosX, joinType, lineWidth);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public final void addProvinceBorder(int nWithProvinceID, List<Integer> nPointsX, List<Integer> nPointsY) {
/*      */     int i;
/*  330 */     for (i = 0; i < this.iProvinceBordersLandByLandSize; i++) {
/*  331 */       if (nWithProvinceID == ((ProvinceBorder)this.lProvinceBordersLandByLand.get(i)).getWithProvinceID()) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/*  336 */     for (i = 0; i < this.iProvinceBordersLandBySeaSize; i++) {
/*  337 */       if (nWithProvinceID == ((ProvinceBorder)this.lProvinceBordersLandBySea.get(i)).getWithProvinceID()) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/*  342 */     for (i = 0; i < this.iProvinceBordersSeaBySeaSize; i++) {
/*  343 */       if (nWithProvinceID == ((ProvinceBorder)this.lProvinceBordersSeaBySea.get(i)).getWithProvinceID()) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/*  348 */     if (getSeaProvince() && Game.getProvince(nWithProvinceID).getSeaProvince())
/*  349 */     { this.lProvinceBordersSeaBySea.add(new ProvinceBorder(nWithProvinceID, nPointsX, nPointsY));
/*  350 */       this.iProvinceBordersSeaBySeaSize = this.lProvinceBordersSeaBySea.size();
/*      */       
/*  352 */       ((ProvinceBorder)this.lProvinceBordersSeaBySea.get(this.iProvinceBordersSeaBySeaSize - 1)).updateDrawProvinceBorder(this.iProvinceID); }
/*      */     
/*  354 */     else if (getSeaProvince() || Game.getProvince(nWithProvinceID).getSeaProvince())
/*  355 */     { this.lProvinceBordersLandBySea.add(new ProvinceBorder(nWithProvinceID, nPointsX, nPointsY));
/*  356 */       this.iProvinceBordersLandBySeaSize = this.lProvinceBordersLandBySea.size();
/*      */       
/*  358 */       ((ProvinceBorder)this.lProvinceBordersLandBySea.get(this.iProvinceBordersLandBySeaSize - 1)).updateDrawProvinceBorder(this.iProvinceID); }
/*      */     
/*      */     else
/*      */     
/*  362 */     { this.lProvinceBordersLandByLand.add(new ProvinceBorder(nWithProvinceID, nPointsX, nPointsY));
/*  363 */       this.iProvinceBordersLandByLandSize = this.lProvinceBordersLandByLand.size();
/*      */       
/*  365 */       ((ProvinceBorder)this.lProvinceBordersLandByLand.get(this.iProvinceBordersLandByLandSize - 1)).updateDrawProvinceBorder(this.iProvinceID); }  }
/*      */   public final void drawArmy(SpriteBatch oSB, float fAlpha) { for (int iArmyID = 0; iArmyID < this.iArmiesSize; iArmyID++) this.drawArmy.drawArmy(oSB, this.iProvinceID, iArmyID);  }
/*      */   public final String addArmy(ArmyDivision nArmy) { if (nArmy != null && nArmy.iArmyRegimentSize > 0) { if (Game.FOG_OF_WAR && GameValues.fog.HIDE_ARMIES) Renderer.addSimpleTask_ArmyWidth(new Renderer.SimpleTaskArmyText(nArmy.key, nArmy, false));  nArmy.provinceID = getProvinceID(); this.lArmies.add(nArmy); this.iArmiesSize = this.lArmies.size(); updateDrawArmy(); updateArmyPosY(); if (nArmy.civID < 0) { Game.revolutionManager.addArmyPosition(getProvinceID(), nArmy.key); } else { Game.getCiv(nArmy.civID).addArmyPosition(getProvinceID(), nArmy.key); }  checkForBattle(); return nArmy.key; }  return null; }
/*      */   public final String updateArmy_Multi(ArmyDivision nArmy) { if (nArmy != null) { if (nArmy.iArmyRegimentSize > 0) { nArmy.provinceID = getProvinceID(); for (int i = 0; i < this.iArmiesSize; i++) { if (((ArmyDivision)this.lArmies.get(i)).key.equals(nArmy.key) && ((ArmyDivision)this.lArmies.get(i)).civID == nArmy.civID) { nArmy.updateMoraleIMG(); nArmy.updateArmy(true); this.lArmies.set(i, nArmy); if (Game.FOG_OF_WAR && GameValues.fog.HIDE_ARMIES) Renderer.addSimpleTask_ArmyWidth(new Renderer.SimpleTaskArmyText(nArmy.key, nArmy, false));  updateDrawArmy(); updateArmyPosY(); if (nArmy.civID < 0) { Game.revolutionManager.addArmyPosition(getProvinceID(), nArmy.key); } else { Game.getCiv(nArmy.civID).addArmyPosition(getProvinceID(), nArmy.key); }  checkForBattle(); return nArmy.key; }  }  } else { for (int i = 0; i < this.iArmiesSize; i++) { if (((ArmyDivision)this.lArmies.get(i)).key.equals(nArmy.key) && ((ArmyDivision)this.lArmies.get(i)).civID == nArmy.civID) { removeArmy_UnassignGeneral(i); removeArmy(i); return null; }  }  }  return null; }  return null; }
/*      */   public final String addArmy_Load(ArmyDivision nArmy) { if (nArmy != null && nArmy.iArmyRegimentSize > 0) { nArmy.provinceID = getProvinceID(); this.lArmies.add(nArmy); this.iArmiesSize = this.lArmies.size(); updateDrawArmy(); updateArmyPosY(); if (nArmy.civID < 0) { Game.revolutionManager.addArmyPosition(getProvinceID(), nArmy.key); } else { Game.getCiv(nArmy.civID).addArmyPosition(getProvinceID(), nArmy.key); }  return nArmy.key; }  return null; }
/*  370 */   public final void addArmy_MoveUnits(ArmyDivision nArmy) { if (nArmy.iArmyRegimentSize > 0) { if (Game.FOG_OF_WAR && GameValues.fog.HIDE_ARMIES) Renderer.addSimpleTask_ArmyWidth(new Renderer.SimpleTaskArmyText(nArmy.key, nArmy, false));  nArmy.provinceID = getProvinceID(); this.lArmies.add(nArmy); this.iArmiesSize = this.lArmies.size(); updateDrawArmy(); updateArmyPosY(); checkForBattle(); }  } public final void updateArmyPosY() { try { for (int i = 0, j = 0; i < this.iArmiesSize; i++) { if (!((ArmyDivision)this.lArmies.get(i)).inMovement) { ((ArmyDivision)this.lArmies.get(i)).iShiftY = ProvinceDrawArmy.getArmyHeight() * j + j * 2 - ProvinceDrawArmy.getArmyHeight() / 2; j++; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void removeArmy_UnassignGeneral(int i) { try { if (((ArmyDivision)this.lArmies.get(i)).armyGeneral != null) Game.getCiv(((ArmyDivision)this.lArmies.get(i)).civID).addGeneral(((ArmyDivision)this.lArmies.get(i)).armyGeneral);  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void removeArmy(int i) { try { int tCivID = ((ArmyDivision)this.lArmies.get(i)).civID; if (tCivID < 0) { Game.revolutionManager.removeArmyPosition(getProvinceID(), ((ArmyDivision)this.lArmies.get(i)).key); } else { Game.getCiv(tCivID).removeArmyPosition(getProvinceID(), ((ArmyDivision)this.lArmies.get(i)).key); }  this.lArmies.remove(i); this.iArmiesSize = this.lArmies.size(); updateDrawArmy(); updateArmyPosY(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void removeArmy_MoveUnits(int i) { try { int tCivID = ((ArmyDivision)this.lArmies.get(i)).civID; this.lArmies.remove(i); this.iArmiesSize = this.lArmies.size(); updateDrawArmy(); updateArmyPosY(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void removeArmyCivID(int civID) { try { for (int i = this.iArmiesSize - 1; i >= 0; i--) { if (((ArmyDivision)this.lArmies.get(i)).civID == civID) this.lArmies.remove(i);  }  this.iArmiesSize = this.lArmies.size(); updateDrawArmy(); updateArmyPosY(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void removeArmy(String key) { try { for (int i = 0; i < this.iArmiesSize; i++) { if ((getArmy(i)).key.equals(key)) { removeArmy(i); return; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void removeArmy(String key, int civID) { try { for (int i = 0; i < this.iArmiesSize; i++) { if ((getArmy(i)).civID == civID && (getArmy(i)).key.equals(key)) { removeArmy(i); return; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void removeArmy_MoveUnits(String key) { try { for (int i = 0; i < this.iArmiesSize; i++) { if ((getArmy(i)).key.equals(key)) { removeArmy_MoveUnits(i); return; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void clearArmiesCivID(int nRemoveAllArmiesCivID) { try { for (int i = this.iArmiesSize - 1; i >= 0; i--) { if (nRemoveAllArmiesCivID == ((ArmyDivision)this.lArmies.get(i)).civID) { if (nRemoveAllArmiesCivID < 0) { Game.revolutionManager.removeArmyPosition(getProvinceID(), ((ArmyDivision)this.lArmies.get(i)).key); } else { Game.getCiv(nRemoveAllArmiesCivID).removeArmyPosition(getProvinceID(), ((ArmyDivision)this.lArmies.get(i)).key); }  this.lArmies.remove(i); }  }  this.iArmiesSize = this.lArmies.size(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void clearArmies() { try { for (int i = this.iArmiesSize - 1; i >= 0; i--) { if (((ArmyDivision)this.lArmies.get(i)).civID < 0) { Game.revolutionManager.removeArmyPosition(getProvinceID(), ((ArmyDivision)this.lArmies.get(i)).key); } else { Game.getCiv(((ArmyDivision)this.lArmies.get(i)).civID).removeArmyPosition(getProvinceID(), ((ArmyDivision)this.lArmies.get(i)).key); }  this.lArmies.remove(i); }  this.iArmiesSize = this.lArmies.size(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void clearArmies_ScenarioEditor() { this.lArmies.clear(); this.iArmiesSize = 0; } public final ArmyDivision getArmy(int i) { try { return this.lArmies.get(i); } catch (Exception exception) { return new ArmyDivision(0, 0, new ArrayList()); }  } public final ArmyDivision getArmy_MultiNull(int i) { try { return this.lArmies.get(i); } catch (Exception exception) { return null; }  } public final void setArmy(int i, ArmyDivision armyDivision) { try { this.lArmies.set(i, armyDivision); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void updateArmy_AfterBattle(String key, String regimentKey, int numOfSoldiers, float morale) { try { for (int i = 0; i < this.iArmiesSize; i++) { if ((getArmy(i)).key.equals(key)) { for (int j = 0; j < ((ArmyDivision)this.lArmies.get(i)).iArmyRegimentSize; j++) { if (((ArmyRegiment)((ArmyDivision)this.lArmies.get(i)).lArmyRegiment.get(j)).key.equals(regimentKey)) { ((ArmyDivision)this.lArmies.get(i)).provinceID = getProvinceID(); ((ArmyRegiment)((ArmyDivision)this.lArmies.get(i)).lArmyRegiment.get(j)).num = numOfSoldiers; ((ArmyRegiment)((ArmyDivision)this.lArmies.get(i)).lArmyRegiment.get(j)).mo = morale; return; }  }  return; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final boolean haveArmy(int civID) { for (int i = 0; i < this.iArmiesSize; i++) { if (((ArmyDivision)this.lArmies.get(i)).civID == civID) return true;  }  return false; } public final ArmyDivision getArmy(String key) { try { for (int i = 0; i < this.iArmiesSize; i++) { if ((getArmy(i)).key.equals(key)) return this.lArmies.get(i);  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return null; } public final ArmyDivision getArmy(String key, int civID) { try { for (int i = 0; i < this.iArmiesSize; i++) { if ((getArmy(i)).civID == civID && (getArmy(i)).key.equals(key)) return this.lArmies.get(i);  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return null; } public final boolean isEnemyArmyInProvince(int civID) { try { for (int i = 0; i < this.iArmiesSize; i++) { if (DiplomacyManager.isAtWar(civID, ((ArmyDivision)this.lArmies.get(i)).civID)) return true;  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return false; } public final boolean updateRegiment(int i, List<ArmyRegiment> nArmyRegiment) { return updateRegiment(i, nArmyRegiment, false); } public final boolean updateRegiment(int i, List<ArmyRegiment> nArmyRegiment, boolean fromMulti) { try { if (nArmyRegiment.size() == 0) { (getArmy(i)).provinceID = getProvinceID(); getArmy(i).updateRegiment(nArmyRegiment); if (!fromMulti && SteamMultiManager.isHost()) M_Army_Update.serializeArmy(getArmy(i));  removeArmy(i); return false; }  (getArmy(i)).provinceID = getProvinceID(); getArmy(i).updateRegiment(nArmyRegiment); if (!fromMulti && SteamMultiManager.isHost()) M_Army_Update.serializeArmy(getArmy(i));  } catch (Exception ex) { CFG.exceptionStack(ex); }  return true; } public boolean disbandRegiment(String key, List<ArmyRegiment> nArmyRegiment) { return disbandRegiment(key, nArmyRegiment, false); } public boolean disbandRegiment(String key, List<ArmyRegiment> nArmyRegiment, boolean fromMulti) { try { int armyID = getArmyKeyID(key); if (armyID >= 0) { for (int i = 0, iSize = nArmyRegiment.size(); i < iSize; i++) getArmy(armyID).removeRegiment(((ArmyRegiment)nArmyRegiment.get(i)).key, true, (getArmy(armyID)).civID);  if (!fromMulti) M_Army_Update.serializeArmy(getArmy(armyID));  if ((getArmy(armyID)).iArmyRegimentSize == 0) { removeArmy_UnassignGeneral(armyID); removeArmy(armyID); } else { updateDrawArmy(); updateArmyPosY(); }  Game.gameThread.addCivUpdateArmyMaintenance((getArmy(armyID)).civID); return true; }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return false; } public final void splitInHalf(int i) { splitInHalf(i, false); } public final void splitInHalf(int i, boolean fromMulti) { try { if (((ArmyDivision)this.lArmies.get(i)).iArmyRegimentSize > 1) { if (!fromMulti && !SteamMultiManager.isHost()) { M_Army_Split.requestCommand(getProvinceID(), ((ArmyDivision)this.lArmies.get(i)).civID, ((ArmyDivision)this.lArmies.get(i)).key); return; }  List<ArmyRegiment> nArmyRegiment = new ArrayList<>(); List<ArmyRegiment> nArmyRegiment2 = new ArrayList<>(); for (int a = 0; a < ((ArmyDivision)this.lArmies.get(i)).iArmyRegimentSize; a++) { if (a % 2 == 0) { nArmyRegiment.add(((ArmyDivision)this.lArmies.get(i)).lArmyRegiment.get(a)); } else { nArmyRegiment2.add(((ArmyDivision)this.lArmies.get(i)).lArmyRegiment.get(a)); }  }  if (updateRegiment(i, nArmyRegiment)) { ArmyDivision armyDivision = new ArmyDivision(((ArmyDivision)this.lArmies.get(i)).civID, ((ArmyDivision)this.lArmies.get(i)).provinceID, nArmyRegiment2); String armyKey = addArmy(armyDivision); if (!fromMulti && SteamMultiManager.isHost()) M_Army_Add.serializeArmy(armyDivision);  updateDrawArmy(); updateArmyPosY(); }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final String mergeUnits(List<String> list) { return mergeUnits(list, false); } public final String mergeUnits(List<String> list, boolean fromMulti) { try { int listSize = list.size(); if (listSize > 1) { if (!fromMulti) if (SteamMultiManager.isHost()) { M_Army_Merge.armies.add(new M_Army_Merge.MergeUnitsMulti(getProvinceID(), list)); } else { M_Army_Merge.requestCommand(getProvinceID(), list); return null; }   int armyWithGeneral = getArmyKeyID(list.get(0)); int armyWithGeneralID = 0; for (int i = 0; i < listSize; i++) { int tID = getArmyKeyID(list.get(i)); if (tID >= 0) { if ((getArmy(tID)).armyGeneral != null) { armyWithGeneral = tID; armyWithGeneralID = i; break; }  if (armyWithGeneral < 0) { armyWithGeneral = tID; armyWithGeneralID = i; }  }  }  if (armyWithGeneral >= 0) { List<ArmyRegiment> nArmyRegiment = new ArrayList<>(); for (int j = 0; j < listSize; j++) { int tID = getArmyKeyID(list.get(j)); if (tID >= 0) for (int m = 0; m < (getArmy(tID)).iArmyRegimentSize; m++) nArmyRegiment.add((getArmy(tID)).lArmyRegiment.get(m));   }  String out = list.get(armyWithGeneralID); updateRegiment(armyWithGeneral, nArmyRegiment, true); list.remove(armyWithGeneralID); listSize = list.size(); for (int k = 0; k < listSize; k++) { int armyKeyID = getArmyKeyID(list.get(k)); if (armyKeyID >= 0 && armyKeyID < this.iArmiesSize) { removeArmy_UnassignGeneral(armyKeyID); removeArmy(armyKeyID); }  }  return out; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return null; } public final int getArmyKeyID(String nKey) { try { for (int i = 0; i < this.iArmiesSize; i++) { if (((ArmyDivision)this.lArmies.get(i)).key.equals(nKey)) return i;  }  } catch (Exception exception) {} return -1; } public final int getArmyKeyID(String nKey, int iCivID) { try { for (int i = 0; i < this.iArmiesSize; i++) { if (((ArmyDivision)this.lArmies.get(i)).civID == iCivID && ((ArmyDivision)this.lArmies.get(i)).key.equals(nKey)) return i;  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return -1; } public final void removeProvinceBorder(int withProvinceID) { int i; for (i = 0; i < this.iProvinceBordersLandByLandSize; i++) {
/*  371 */       if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersLandByLand.get(i)).getWithProvinceID()) {
/*  372 */         this.lProvinceBordersLandByLand.remove(i);
/*  373 */         this.iProvinceBordersLandByLandSize = this.lProvinceBordersLandByLand.size();
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*  378 */     for (i = 0; i < this.iProvinceBordersLandBySeaSize; i++) {
/*  379 */       if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersLandBySea.get(i)).getWithProvinceID()) {
/*  380 */         this.lProvinceBordersLandBySea.remove(i);
/*  381 */         this.iProvinceBordersLandBySeaSize = this.lProvinceBordersLandBySea.size();
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*  386 */     for (i = 0; i < this.iProvinceBordersSeaBySeaSize; i++)
/*  387 */     { if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersSeaBySea.get(i)).getWithProvinceID())
/*  388 */       { this.lProvinceBordersSeaBySea.remove(i);
/*  389 */         this.iProvinceBordersSeaBySeaSize = this.lProvinceBordersSeaBySea.size(); return; }  }  }
/*      */   public final ArmyDivision getArmyKey(String nKey) { try { for (int i = 0; i < this.iArmiesSize; i++) { if (((ArmyDivision)this.lArmies.get(i)).key.equals(nKey)) return this.lArmies.get(i);  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return null; }
/*      */   public final int getArmySize() { return this.iArmiesSize; }
/*      */   public final int getArmyRegimentSize_InProvince() { int out = 0; for (int i = 0; i < this.iArmiesSize; i++) { if (((ArmyDivision)this.lArmies.get(i)).civID == getCivID()) out += ((ArmyDivision)this.lArmies.get(i)).iArmyRegimentSize;  }  return out; }
/*      */   public final void updateArmy_BattleSummary(String key) { try { for (int i = this.iArmiesSize - 1; i >= 0; i--) { if (((ArmyDivision)this.lArmies.get(i)).key.equals(key)) { ((ArmyDivision)this.lArmies.get(i)).inBattle = false; ((ArmyDivision)this.lArmies.get(i)).updateMorale(); ((ArmyDivision)this.lArmies.get(i)).updateArmy(false); if (((ArmyDivision)this.lArmies.get(i)).iArmy == 0) { removeArmy(i); } else if (((ArmyDivision)this.lArmies.get(i)).inMovement) { if (((ArmyDivision)this.lArmies.get(i)).civID < 0) { Game.revolutionMoveUnits.updateMoveInBattle(((ArmyDivision)this.lArmies.get(i)).key, ((ArmyDivision)this.lArmies.get(i)).inBattle); } else { Game.getCiv(((ArmyDivision)this.lArmies.get(i)).civID).updateMoveInBattle(((ArmyDivision)this.lArmies.get(i)).key, ((ArmyDivision)this.lArmies.get(i)).inBattle); }  }  return; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  }
/*      */   public final void armyDestroyed(String key) { try { if (getArmy(key) == null) return;  if ((getArmy(key)).civID == Game.player.iCivID) Game.player.addNotification(new Notification(Notification.Notification_Type.ARMY_DESTROYED, getProvinceName() + ": " + Game.lang.get("ArmyDestroyed"), Images.battle, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, getProvinceID()) {
/*      */               public void onAction() { Game.mapCoords.centerToProvinceID(this.id); }
/*      */             });  removeArmy(key); } catch (Exception ex) { CFG.exceptionStack(ex); }  }
/*      */   public final int armyRetreat(String key, int extraArmyY) { try { int tArmyID = getArmyKeyID(key); if (tArmyID >= 0) { int iCivID = (getArmy(tArmyID)).civID; if (iCivID < 0) { Game.getProvince(this.iProvinceID).armyDestroyed(key); return 0; }  int retreatToProvinceID = WarManager.retreatToProvinceID(iCivID, this.iProvinceID); if (retreatToProvinceID < 0) { List<Integer> tempRetreatTo = new ArrayList<>(); if (getNeighboringProvincesSize() > 0) for (int i = 0; i < getNeighboringProvincesSize(); i++) { if (DiplomacyManager.isAtWar(iCivID, Game.getProvince(getNeighboringProvinces(i)).getCivID()) && Game.getProvince(getNeighboringProvinces(i)).isOccupied() && getNeighboringProvinces(i) != getProvinceID())
/*      */                 tempRetreatTo.add(Integer.valueOf(getNeighboringProvinces(i)));  }   if (tempRetreatTo.size() > 0) { retreatToProvinceID = ((Integer)tempRetreatTo.get(Game.oR.nextInt(tempRetreatTo.size()))).intValue(); } else if (getNeighboringSeaProvincesSize() > 0) { retreatToProvinceID = getNeighboringSeaProvinces(Game.oR.nextInt(getNeighboringSeaProvincesSize())); }  } else { List<Integer> tempRetreatTo = new ArrayList<>(); for (int i = 0; i < Game.getProvince(retreatToProvinceID).getNeighboringProvincesSize(); i++) { if (iCivID == Game.getProvince(Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i)).getCivID()) { if (Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i) != getProvinceID() && !Game.getProvince(Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i)).isOccupied())
/*      */                 tempRetreatTo.add(Integer.valueOf(Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i)));  for (int j = 0; j < Game.getProvince(Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i)).getNeighboringProvincesSize(); j++) { if (iCivID == Game.getProvince(Game.getProvince(Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i)).getNeighboringProvinces(j)).getCivID() && Game.getProvince(Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i)).getNeighboringProvinces(j) != getProvinceID() && !Game.getProvince(Game.getProvince(Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i)).getNeighboringProvinces(j)).isOccupied())
/*      */                   tempRetreatTo.add(Integer.valueOf(Game.getProvince(Game.getProvince(retreatToProvinceID).getNeighboringProvinces(i)).getNeighboringProvinces(j)));  }  }  }  if (!tempRetreatTo.isEmpty())
/*      */             retreatToProvinceID = ((Integer)tempRetreatTo.get(Game.oR.nextInt(tempRetreatTo.size()))).intValue();  }  if (iCivID == Game.player.iCivID)
/*      */           Game.player.playerData.invasion.removeInvasion(key);  if (retreatToProvinceID >= 0) { if (DiplomacyManager.isAtWar(Game.getProvince(retreatToProvinceID).getCivID(), iCivID))
/*      */             return -1;  if (SteamMultiManager.isHost())
/*      */             Game.getCiv(iCivID).newMove(getProvinceID(), retreatToProvinceID, key, extraArmyY++, true);  } else { return -1; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return extraArmyY; }
/*      */   public final void drawDetails(SpriteBatch oSB) { this.drawDetails.drawDetails(oSB, this.iProvinceID); }
/*      */   public final void drawDetailsSea(SpriteBatch oSB) { this.drawDetails.drawDetailsSea(oSB, this.iProvinceID); }
/*      */   public final void setProvinceColor(SpriteBatch oSB, float fAlpha) { setCivilizationProvinceColor(oSB, getCivID(), fAlpha); }
/*      */   public final void setProvinceColor_Fog(SpriteBatch oSB, float fAlpha) { setCivilizationProvinceColor_Fog(oSB, getCivID(), fAlpha); }
/*      */   public final void setCivilizationProvinceColor(SpriteBatch oSB, int nCivID, float nAlpha) { (Game.getCiv(nCivID)).civColorMap.a = nAlpha; oSB.setColor((Game.getCiv(nCivID)).civColorMap); }
/*      */   public final void setCivilizationProvinceColor_Fog(SpriteBatch oSB, int nCivID, float nAlpha) { (Game.getCiv(nCivID)).civColorMap.a = nAlpha; (Game.getCiv(nCivID)).civColorFog.a = nAlpha; oSB.setColor((Game.getCiv(nCivID)).civColorFog); }
/*      */   public final void drawProvince_ActiveProvince(SpriteBatch oSB) { if (getSeaProvince())
/*      */       return;  if (this.iLevelOfPort == -4) { this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapScale); } else { this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapExtraScale); }  }
/*      */   public final void drawProvince_ActiveProvince(SpriteBatch oSB, Image imgProvince) { try { if (imgProvince == null) { drawProvince_ActiveProvince(oSB); return; }  if (this.iLevelOfPort == -4) { imgProvince.draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapScale); } else { imgProvince.draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapExtraScale); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  }
/*      */   public final void drawLandProvince(SpriteBatch oSB) { this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapExtraScale); }
/*      */   public final void drawLandProvince(SpriteBatch oSB, float fProvinceAlpha) { setProvinceColor(oSB, fProvinceAlpha); this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapExtraScale); }
/*      */   public final void drawLandProvince_Fog(SpriteBatch oSB, float fProvinceAlpha) { setProvinceColor_Fog(oSB, fProvinceAlpha); this.provinceBG.draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapExtraScale); }
/*      */   public final void drawLandProvinceExtra(SpriteBatch oSB) { this.provinceBG.draw(oSB, Game.mapCoords.getPosX() + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapExtraScale); }
/*      */   public final void drawLandProvinceExtra(SpriteBatch oSB, float fProvinceAlpha) { setProvinceColor(oSB, fProvinceAlpha); this.provinceBG.draw(oSB, Game.mapCoords.getPosX() + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, Game.mapBG.iMapExtraScale); }
/*      */   protected final void drawOccupiedProvince(SpriteBatch oSB, float fAlpha) { if (Game.getProvinceData(getProvinceID()).getOccupiedByCivID() < 0) { oSB.setColor(new Color(DiplomacyManager.COLOR_WAR.r, DiplomacyManager.COLOR_WAR.g, DiplomacyManager.COLOR_WAR.b, fAlpha)); } else { oSB.setColor(Game.getCiv(Game.getProvinceData(getProvinceID()).getOccupiedByCivID()).getColor(fAlpha)); }  Renderer.shaderAlpha_Pattern.setUniformf("u_maskScale", this.provinceBG.getWidth() / ImageManager.getImage(Images.pattOccupied).getWidth() / Game.DRAW_OCCUPIED_SCALE); Renderer.shaderAlpha_Pattern.setUniformf("u_maskScaleY", this.provinceBG.getHeight() / ImageManager.getImage(Images.pattOccupied).getHeight() / Game.DRAW_OCCUPIED_SCALE); this.provinceBG.getTexture().bind(1); Gdx.gl.glActiveTexture(33984); ImageManager.getImage(Images.pattOccupied).draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, (int)(this.provinceBG.getWidth() * Game.mapBG.iMapExtraScale), (int)(this.provinceBG.getHeight() * Game.mapBG.iMapExtraScale)); oSB.flush(); }
/*      */   public final void drawOccupiedProvince_Religion(SpriteBatch oSB) { oSB.setColor(new Color((Game.religionManager.getReligion(Game.getCiv(getCivID()).getReligionID())).Color[0], (Game.religionManager.getReligion(Game.getCiv(getCivID()).getReligionID())).Color[1], (Game.religionManager.getReligion(Game.getCiv(getCivID()).getReligionID())).Color[2], Game.settingsManager.OCCUPIED_PROVINCE_ALPHA)); float fMapScale = ((Game.mapScale.getCurrentScale() > 1.0F) ? Game.mapScale.getCurrentScale() : 1.0F) * Game.DRAW_OCCUPIED_SCALE; Renderer.shaderAlpha_Pattern.setUniformf("u_maskScale", this.provinceBG.getWidth() / ImageManager.getImage(Images.patt3).getWidth() / fMapScale); Renderer.shaderAlpha_Pattern.setUniformf("u_maskScaleY", this.provinceBG.getHeight() / ImageManager.getImage(Images.patt3).getHeight() / fMapScale); this.provinceBG.getTexture().bind(1); Gdx.gl.glActiveTexture(33984); ImageManager.getImage(Images.patt3).draw(oSB, this.iTranslateProvincePosX + this.iMinX, Game.mapCoords.getPosY() + this.iMinY, (int)(this.provinceBG.getWidth() * Game.mapBG.iMapExtraScale), (int)(this.provinceBG.getHeight() * Game.mapBG.iMapExtraScale)); oSB.flush(); }
/*      */   public final void draw(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) { try { setCivilizationProvinceColor(oSB, getCivID(), nAlpha / 255.0F); this.provinceBG.draw(oSB, nPosX + (int)Math.floor((this.iMinX * scale)), nPosY + (int)Math.floor((this.iMinY * scale)), Game.mapBG.iMapExtraScale * scale); } catch (Exception exception) {} }
/*      */   public final void draw_FogOfWarDiscovery(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) { try { if (CFG.getMetProvince(getProvinceID())) { setCivilizationProvinceColor(oSB, getCivID(), nAlpha / 255.0F); this.provinceBG.draw(oSB, nPosX + (int)Math.floor((this.iMinX * scale)), nPosY + (int)Math.floor((this.iMinY * scale)), Game.mapBG.iMapExtraScale * scale); }  } catch (NullPointerException ex) { draw(oSB, nPosX, nPosY, scale, nAlpha); }  }
/*      */   public final void drawWasteland(SpriteBatch oSB, int nPosX, int nPosY, float scale, int nAlpha) { oSB.setColor(ProvinceDraw.getWastelandColor(getWasteland(), nAlpha / 255.0F)); this.provinceBG.draw(oSB, nPosX + (int)Math.floor((this.iMinX * scale)), nPosY + (int)Math.floor((this.iMinY * scale)), Game.mapBG.iMapExtraScale * scale); }
/*      */   public final void loadProvinceBG() { try { if (getSeaProvince() && !GameValues.value.LOAD_SEA_PROVINCES)
/*      */         return;  if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "scales/" + ((this.iLevelOfPort == -4) ? 1 : (int)(Game.mapBG.iMapScale / Game.mapBG.iMapExtraScale)) + "/" + this.iProvinceID).exists()) { Pixmap pixmap = PixmapIO.readCIM(FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "scales/" + ((this.iLevelOfPort == -4) ? 1 : (int)(Game.mapBG.iMapScale / Game.mapBG.iMapExtraScale)) + "/" + this.iProvinceID)); this.provinceBG = new Image(new Texture(pixmap), Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge); pixmap.dispose(); pixmap = null; } else { buildProvinceBG(false); loadProvinceBG(); }  } catch (GdxRuntimeException ex) { CFG.exceptionStack((Throwable)ex); CFG.LOG("Build province BG: " + this.iProvinceID); buildProvinceBG(false); loadProvinceBG(); }  }
/*      */   public final Image getProvinceBG() { return this.provinceBG; }
/*      */   public final void disposeProvinceBG() { this.provinceBG.getTexture().dispose(); }
/*      */   public final void setBG(Pixmap pixmap) { this.provinceBG.getTexture().dispose(); this.provinceBG = null; this.provinceBG = new Image(new Texture(pixmap), Texture.TextureFilter.Nearest, Texture.TextureWrap.ClampToEdge); }
/*      */   public final void buildProvinceBG(boolean overwriteExistingFiles) { int tempMapScaleBefore = Game.mapBG.iMapScale; FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "scales/" + "AvailableScales.txt"); String tempT = tempFileT.readString(); String[] tagsSPLITED = tempT.split(";"); List<String> tempL = new ArrayList<>(); for (int i = 0; i < tagsSPLITED.length; i++)
/*      */       tempL.add(tagsSPLITED[i]);  boolean addStandardScale = true; boolean addScale1 = (this.iLevelOfPort == -4); int j; for (j = 0; j < tempL.size(); j++) { if (Integer.parseInt(tempL.get(j)) == (Game.map.getActiveMap_MapData()).mapData.DefaultMapScale) { addStandardScale = false; break; }  }  for (j = 0; j < tempL.size(); j++) { if (Integer.parseInt(tempL.get(j)) == 1) { addScale1 = false; break; }  }  if (addStandardScale)
/*      */       tempL.add("" + (Game.map.getActiveMap_MapData()).mapData.DefaultMapScale);  if (addScale1 && (Game.map.getActiveMap_MapData()).mapData.DefaultMapScale != 1)
/*      */       tempL.add("1");  for (j = 0; j < tempL.size(); j++) { Game.mapBG.iMapScale = Integer.parseInt(tempL.get(j)); if (overwriteExistingFiles || !FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "scales/" + Game.mapBG.iMapScale + "/" + this.iProvinceID).exists()) { Pixmap pixmap = new Pixmap(this.iMaxX_Real * Game.mapBG.iMapScale - this.iMinX_Real * Game.mapBG.iMapScale, this.iMaxY_Real * Game.mapBG.iMapScale - this.iMinY_Real * Game.mapBG.iMapScale, Pixmap.Format.Alpha); pixmap.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F)); if (Game.cutProvinces == null)
/*      */           LoadManager.loadProvincePoints_Cut();  for (int y = 0; y < pixmap.getHeight(); y++) { for (int x = 0; x < pixmap.getWidth(); x++) { boolean addCrop = true; if (!Game.getProvince(this.iProvinceID).getSeaProvince())
/*      */               for (int z = 0, zSize = Game.cutProvinces.size(); z < zSize; z++) { if (Game.pathContains_Cut(z, this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y))
/*      */                   addCrop = false;  }   if (addCrop)
/*      */               if (Game.pathContains(this.iProvinceID, this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y)) { boolean add = true; for (int a = 0; a < getNeighboringProvincesSize(); a++) { if (this.iProvinceID > getNeighboringProvinces(a) && Game.pathContains(getNeighboringProvinces(a), this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y))
/*      */                     add = false;  }  if (add)
/*      */                   pixmap.drawPixel(x, y);  } else { boolean add = false; boolean check = false; if (Game.pathContains(this.iProvinceID, this.iMinX_Real * Game.mapBG.iMapScale + x + 1, this.iMinY_Real * Game.mapBG.iMapScale + y))
/*      */                   check = true;  if (Game.pathContains(this.iProvinceID, this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y + 1))
/*      */                   check = true;  if (Game.pathContains(this.iProvinceID, this.iMinX_Real * Game.mapBG.iMapScale + x - 1, this.iMinY_Real * Game.mapBG.iMapScale + y))
/*      */                   check = true;  if (Game.pathContains(this.iProvinceID, this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y - 1))
/*      */                   check = true;  if (check) { boolean edn = false; int a; for (a = 0; a < getNeighboringProvincesSize(); a++) { if (Game.pathContains(getNeighboringProvinces(a), this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y)) { edn = true; break; }  }  if (!edn) { for (a = 0; a < getNeighboringProvincesSize(); a++) { if (this.iProvinceID > getNeighboringProvinces(a)) { if (Game.pathContains(getNeighboringProvinces(a), this.iMinX_Real * Game.mapBG.iMapScale + x + 1, this.iMinY_Real * Game.mapBG.iMapScale + y)) { add = true; break; }  if (Game.pathContains(getNeighboringProvinces(a), this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y + 1)) { add = true; break; }  if (Game.pathContains(getNeighboringProvinces(a), this.iMinX_Real * Game.mapBG.iMapScale + x - 1, this.iMinY_Real * Game.mapBG.iMapScale + y)) { add = true; break; }  if (Game.pathContains(getNeighboringProvinces(a), this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y - 1)) { add = true; break; }  }  }  if (add)
/*      */                       pixmap.drawPixel(x, y);  }  }  }   }  }  PixmapIO.writeCIM(FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "scales/" + Integer.parseInt(tempL.get(j)) + "/" + this.iProvinceID), pixmap); pixmap.dispose(); Game.menuManager.addToast(new Toast("-- PROVINCE DATA GENERATED " + this.iProvinceID + " --")); }  }  Gdx.app.log("AoC", "PROVINCE: " + this.iProvinceID); Game.mapBG.iMapScale = tempMapScaleBefore; }
/*      */   public final void buildProvinceBG_Just(boolean overwriteExistingFiles) { int tempMapScaleBefore = Game.mapBG.iMapScale; FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "scales/" + "AvailableScales.txt"); String tempT = tempFileT.readString(); String[] tagsSPLITED = tempT.split(";"); List<String> tempL = new ArrayList<>(); for (int i = 0; i < tagsSPLITED.length; i++)
/*      */       tempL.add(tagsSPLITED[i]);  boolean addStandardScale = true; boolean addScale1 = (this.iLevelOfPort == -4); int j; for (j = 0; j < tempL.size(); j++) { if (Integer.parseInt(tempL.get(j)) == (Game.map.getActiveMap_MapData()).mapData.DefaultMapScale) { addStandardScale = false; break; }  }  for (j = 0; j < tempL.size(); j++) { if (Integer.parseInt(tempL.get(j)) == 1) { addScale1 = false; break; }  }  if (addStandardScale)
/*      */       tempL.add("" + (Game.map.getActiveMap_MapData()).mapData.DefaultMapScale);  if (addScale1 && (Game.map.getActiveMap_MapData()).mapData.DefaultMapScale != 1)
/*      */       tempL.add("1");  for (j = 0; j < tempL.size(); j++) { Game.mapBG.iMapScale = Integer.parseInt(tempL.get(j)); if (overwriteExistingFiles || !FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "scales/" + Game.mapBG.iMapScale + "/" + this.iProvinceID).exists()) { Pixmap pixmap = new Pixmap(this.iMaxX_Real * Game.mapBG.iMapScale - this.iMinX_Real * Game.mapBG.iMapScale, this.iMaxY_Real * Game.mapBG.iMapScale - this.iMinY_Real * Game.mapBG.iMapScale, Pixmap.Format.Alpha); pixmap.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F)); if (Game.cutProvinces == null)
/*      */           LoadManager.loadProvincePoints_Cut();  for (int y = 0; y < pixmap.getHeight(); y++) { for (int x = 0; x < pixmap.getWidth(); x++) { boolean addCrop = true; if (Game.pathContains(this.iProvinceID, this.iMinX_Real * Game.mapBG.iMapScale + x, this.iMinY_Real * Game.mapBG.iMapScale + y)) { boolean add = true; if (add)
/*      */                 pixmap.drawPixel(x, y);  }  }  }  PixmapIO.writeCIM(FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "scales/" + Integer.parseInt(tempL.get(j)) + "/" + this.iProvinceID), pixmap); pixmap.dispose(); Game.menuManager.addToast(new Toast("-- PROVINCE DATA GENERATED " + this.iProvinceID + " --")); }  }  Gdx.app.log("AoC", "PROVINCE: " + this.iProvinceID); Game.mapBG.iMapScale = tempMapScaleBefore; }
/*      */   public final int getMinX() { return this.iMinX; }
/*      */   public final int getMaxX() { return this.iMaxX; }
/*  452 */   public final int getMinY() { return this.iMinY; } public final int getMaxY() { return this.iMaxY; } public Province(int nProvinceID, List<Short> nPointsX, List<Short> nPointsY) { this.provinceColor = Color.WHITE;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  457 */     this.drawArmy = new ProvinceDrawArmy.ProvinceDrawArmyINT()
/*      */       {
/*      */         public void drawArmy(SpriteBatch oSB, int nProvinceID, int iArmyID) {}
/*      */       };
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
/* 1242 */     this.drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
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
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */       };
/* 3933 */     this.lastUpdatedDevastation = 0.0F; this.iProvinceID = nProvinceID; this.lPointsX = nPointsX; this.lPointsY = nPointsY; this.iPointsSize = this.lPointsX.size(); this.iMinX_Real = this.iMaxX_Real = ((Short)this.lPointsX.get(0)).shortValue(); this.iMinY_Real = this.iMaxY_Real = ((Short)this.lPointsY.get(0)).shortValue(); for (int i = 0; i < this.iPointsSize; i++) { if (this.iMinX_Real > ((Short)this.lPointsX.get(i)).shortValue()) this.iMinX_Real = ((Short)this.lPointsX.get(i)).shortValue();  if (this.iMaxX_Real < ((Short)this.lPointsX.get(i)).shortValue()) this.iMaxX_Real = ((Short)this.lPointsX.get(i)).shortValue();  if (this.iMinY_Real > ((Short)this.lPointsY.get(i)).shortValue()) this.iMinY_Real = ((Short)this.lPointsY.get(i)).shortValue();  if (this.iMaxY_Real < ((Short)this.lPointsY.get(i)).shortValue()) this.iMaxY_Real = ((Short)this.lPointsY.get(i)).shortValue();  }  this.iCenterX_Real = (this.iMinX_Real + this.iMaxX_Real) / 2; this.iCenterY_Real = (this.iMinY_Real + this.iMaxY_Real) / 2; this.iCenterX = (this.iMinX_Real + this.iMaxX_Real) / 2 * Game.mapBG.iMapScale; this.iCenterY = (this.iMinY_Real + this.iMaxY_Real) / 2 * Game.mapBG.iMapScale; this.iMinX = this.iMinX_Real * Game.mapBG.iMapScale; this.iMaxX = this.iMaxX_Real * Game.mapBG.iMapScale; this.iMinY = this.iMinY_Real * Game.mapBG.iMapScale; this.iMaxY = this.iMaxY_Real * Game.mapBG.iMapScale; this.belowZeroPosX = (this.iMinX < 0); if (Game.MAX_BELOW_ZERO_POINT_X > this.iMinX) Game.MAX_BELOW_ZERO_POINT_X = this.iMinX;  } public final int getPointsX(int i) { return ((Short)this.lPointsX.get(i)).shortValue() * Game.mapBG.iMapScale; } public final int getPointsY(int i) { return ((Short)this.lPointsY.get(i)).shortValue() * Game.mapBG.iMapScale; } public final int getCenterX() { return this.iCenterX; } public final int getCenterY() { return this.iCenterY; } public final int getCenterX_Real() { return this.iCenterX_Real; } public final int getCenterY_Real() { return this.iCenterY_Real; } public final int getShiftX() { return this.iShiftX; } public final int getShiftY() { return this.iShiftY; } public final void setShiftX(int iShiftX) { this.iShiftX = iShiftX; this.iCenterShiftX = getCenterX() + getShiftX(); } public final void setShiftY(int iShiftY) { this.iShiftY = iShiftY; this.iCenterShiftY = getCenterY() + getShiftY(); } public final int getPortShiftX() { return this.iPortShiftX; } public final int getPortShiftY() { return this.iPortShiftY; } public final void setPortShiftX(int iPortShiftX) { this.iPortShiftX = iPortShiftX; } public final void setPortShiftY(int iPortShiftY) { this.iPortShiftY = iPortShiftY; } public final int getPointsSize() { return this.iPointsSize; } public final int getTranslateProvincePosX() { return this.iTranslateProvincePosX; } public final void setTranslateProvincePosX(int iTranslateProvincePosX) { this.iTranslateProvincePosX = iTranslateProvincePosX; } public final boolean getDrawProvince() { return this.drawProvince; } public final void setDrawProvince(boolean drawProvince) { this.drawProvince = drawProvince; } public final void buildDistanceToCapital() { if (getCivID() > 0 && Game.getCiv(getCivID()).getCapitalProvinceID() >= 0) this.aiDistanceToCapital = Math.min(0.99F, Math.max(0.001F, Game.getDistanceFromProvinceToProvince(Game.getCiv(getCivID()).getCapitalProvinceID(), getProvinceID()) / Game.iMaxDistance));  } public final int getProvinceID() { return this.iProvinceID; } public final int getCivID() { return Game.getProvinceData(getProvinceID()).getCivID(); } public final void setCivID_Just(int nCivID) { Game.getProvinceData(getProvinceID()).setOccupiedByCivID(getProvinceID(), 0); Game.getProvinceData(getProvinceID()).setCivID(nCivID); Game.mapCities.updateNameToNewTrueOwner(getProvinceID(), false); } public final void setCivID(int nCivID) { if (nCivID == Game.getProvinceData(getProvinceID()).getCivID()) return;  if (Game.getProvinceData(getProvinceID()).getCivID() > 0) { Game.getCiv(Game.getProvinceData(getProvinceID()).getCivID()).removeProvince(getProvinceID()); if (this.wonderID >= 0 && getWonderBuilt()) { WondersManager.updateCivBonuses(getCivID(), this.wonderID, -1); WondersManager.updateProvinceBonuses(getProvinceID(), this.wonderID, -1); }  }  boolean updateBonuses = (this.isCapital && Game.getCiv(Game.getProvinceData(getProvinceID()).getCivID()).getCapitalProvinceID() == getProvinceID()); if (updateBonuses) for (int j = 0; j < this.iBuildingsSize; j++) BonusesManager.updateBuildingBonuses(getProvinceID(), ((ProvinceConstructedBuilding)this.buildings.get(j)).getBuilding(), ((ProvinceConstructedBuilding)this.buildings.get(j)).getBuildingID(), -1);   Game.addSimpleTask(new Game.SimpleTask("buildCivilizationsRegion" + Game.getProvinceData(getProvinceID()).getCivID(), Game.getProvinceData(getProvinceID()).getCivID()) { public void update() { CivilizationRegionsManager.buildCivilizationsRegion(this.id); Game.updateProvincesInView = true; CivilizationRegionsManager.updateRegionsInView = true; } }
/*      */       ); Game.addSimpleTask(new Game.SimpleTask("updateCivStability" + getCivID(), getCivID()) { public void update() { Game.getCiv(this.id).updateCivStability(); } }
/*      */       ); Game.addSimpleTask(new Game.SimpleTask("buildNeighbors" + getCivID(), getCivID()) { public void update() { (Game.getCiv(this.id)).civNeighbors.buildNeighbors(this.id); } }
/* 3936 */       ); Game.getProvinceData(getProvinceID()).setOccupiedByCivID(getProvinceID(), 0); Game.getProvinceData(getProvinceID()).setCivID(nCivID); Game.addSimpleTask(new Game.SimpleTask("updateCivStability" + getCivID(), getCivID()) { public void update() { Game.getCiv(this.id).updateCivStability(); } }); Game.addSimpleTask(new Game.SimpleTask("buildNeighbors" + getCivID(), getCivID()) { public void update() { (Game.getCiv(this.id)).civNeighbors.buildNeighbors(this.id); } }); if (updateBonuses) for (int j = 0; j < this.iBuildingsSize; j++) BonusesManager.updateBuildingBonuses(getProvinceID(), ((ProvinceConstructedBuilding)this.buildings.get(j)).getBuilding(), ((ProvinceConstructedBuilding)this.buildings.get(j)).getBuildingID(), 1);   if (Game.getProvinceData(getProvinceID()).getCivID() > 0) { Game.getCiv(Game.getProvinceData(getProvinceID()).getCivID()).addProvince(getProvinceID()); if (this.wonderID >= 0 && getWonderBuilt()) { WondersManager.updateCivBonuses(getCivID(), this.wonderID, 1); WondersManager.updateProvinceBonuses(getProvinceID(), this.wonderID, 1); }  }  if (this.religionConversion != null) Game.gameThreadTurns.removeProvinceConvertReligion(getProvinceID());  if (this.coreCreation != null) Game.gameThreadTurns.removeProvinceCoreCreation(getProvinceID());  this.religionConversion = null; this.coreCreation = null; this.haveACore = false; for (int i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == getCivID()) { this.haveACore = true; break; }  }  if (this.isCapital && Game.getCiv(getCivID()).getCapitalProvinceID() != getProvinceID()) setIsCapital(false);  updateProvinceIncome(); Game.mapCities.updateNameToNewTrueOwner(getProvinceID(), false); Game.updateProvinceBorder(getProvinceID()); Game.addSimpleTask(new Game.SimpleTask("buildCivilizationsRegion" + nCivID, nCivID) { public void update() { CivilizationRegionsManager.buildCivilizationsRegion(this.id); Game.updateProvincesInView = true; CivilizationRegionsManager.updateRegionsInView = true; } }); if (this.drawProvince) FBOProvincesBG.redrawnProvinces();  buildDistanceToCapital(); } public final void setCivID_RemoveOldAddNewToCiv(int nCivID) { if (nCivID == Game.getProvinceData(getProvinceID()).getCivID()) return;  if (Game.getProvinceData(getProvinceID()).getCivID() > 0) { Game.getCiv(Game.getProvinceData(getProvinceID()).getCivID()).removeProvince(getProvinceID()); if (this.wonderID >= 0 && getWonderBuilt()) { WondersManager.updateCivBonuses(getCivID(), this.wonderID, -1); WondersManager.updateProvinceBonuses(getProvinceID(), this.wonderID, -1); }  }  Game.getProvinceData(getProvinceID()).setOccupiedByCivID(getProvinceID(), 0); Game.getProvinceData(getProvinceID()).setCivID(nCivID); clearCores(); if (nCivID > 0) addCore_Just(nCivID);  Game.mapCities.updateNameToNewTrueOwner(getProvinceID(), false); if (Game.getProvinceData(getProvinceID()).getCivID() > 0) { Game.getCiv(Game.getProvinceData(getProvinceID()).getCivID()).addProvince(getProvinceID()); if (this.wonderID >= 0 && getWonderBuilt()) { WondersManager.updateCivBonuses(getCivID(), this.wonderID, 1); WondersManager.updateProvinceBonuses(getProvinceID(), this.wonderID, 1); }  }  } public final void setCivID_LoadScenario(int nCivID) { Game.getProvinceData(getProvinceID()).setCivID(nCivID); } public final boolean isOccupied() { return (Game.getProvinceData(getProvinceID()).getOccupiedByCivID() != 0); } public final void updateSeaProvince() { this.seaProvince = (getLevelOfPort() < -1); } public final boolean getSeaProvince() { return this.seaProvince; } public final int getWasteland() { return Game.getProvinceData(getProvinceID()).getWastelandLevel(); } public final void setWasteland(int wastelandLevel) { Game.getProvinceData(getProvinceID()).setWastelandLevel(wastelandLevel); for (int i = 0; i < getNeighboringProvincesSize(); i++) { if (getProvinceID() < getNeighboringProvinces(i)) { if (wastelandLevel >= 0) { if (Game.getProvince(getNeighboringProvinces(i)).getWasteland() >= 0) { getProvinceBordersLandByLand(getNeighboringProvinces(i)).setIsCivilizationBorder_Just(false, getNeighboringProvinces(i)); getProvinceBordersLandByLand(getNeighboringProvinces(i)).setIsWastelandBorder(false, getNeighboringProvinces(i)); } else { getProvinceBordersLandByLand(getNeighboringProvinces(i)).setIsCivilizationBorder_Just((getCivID() != Game.getProvince(getNeighboringProvinces(i)).getCivID()), getNeighboringProvinces(i)); getProvinceBordersLandByLand(getNeighboringProvinces(i)).setIsWastelandBorder(true, getNeighboringProvinces(i)); }  } else if (Game.getProvince(getNeighboringProvinces(i)).getWasteland() >= 0) { getProvinceBordersLandByLand(getNeighboringProvinces(i)).setIsCivilizationBorder_Just((getCivID() != Game.getProvince(getNeighboringProvinces(i)).getCivID()), getNeighboringProvinces(i)); getProvinceBordersLandByLand(getNeighboringProvinces(i)).setIsWastelandBorder(true, getNeighboringProvinces(i)); } else { getProvinceBordersLandByLand(getNeighboringProvinces(i)).setIsCivilizationBorder_Just((getCivID() != Game.getProvince(getNeighboringProvinces(i)).getCivID()), getNeighboringProvinces(i)); getProvinceBordersLandByLand(getNeighboringProvinces(i)).setIsWastelandBorder(false, getNeighboringProvinces(i)); }  } else if (wastelandLevel >= 0) { if (Game.getProvince(getNeighboringProvinces(i)).getWasteland() >= 0) { Game.getProvince(getNeighboringProvinces(i)).getProvinceBordersLandByLand(getProvinceID()).setIsCivilizationBorder_Just(false, getProvinceID()); Game.getProvince(getNeighboringProvinces(i)).getProvinceBordersLandByLand(getProvinceID()).setIsWastelandBorder(false, getProvinceID()); } else { Game.getProvince(getNeighboringProvinces(i)).getProvinceBordersLandByLand(getProvinceID()).setIsCivilizationBorder_Just((getCivID() != Game.getProvince(getNeighboringProvinces(i)).getCivID()), getProvinceID()); Game.getProvince(getNeighboringProvinces(i)).getProvinceBordersLandByLand(getProvinceID()).setIsWastelandBorder(true, getProvinceID()); }  } else if (Game.getProvince(getNeighboringProvinces(i)).getWasteland() >= 0) { Game.getProvince(getNeighboringProvinces(i)).getProvinceBordersLandByLand(getProvinceID()).setIsCivilizationBorder_Just((getCivID() != Game.getProvince(getNeighboringProvinces(i)).getCivID()), getProvinceID()); Game.getProvince(getNeighboringProvinces(i)).getProvinceBordersLandByLand(getProvinceID()).setIsWastelandBorder(true, getProvinceID()); } else { Game.getProvince(getNeighboringProvinces(i)).getProvinceBordersLandByLand(getProvinceID()).setIsCivilizationBorder_Just((getCivID() != Game.getProvince(getNeighboringProvinces(i)).getCivID()), getProvinceID()); Game.getProvince(getNeighboringProvinces(i)).getProvinceBordersLandByLand(getProvinceID()).setIsWastelandBorder(false, getProvinceID()); }  }  Game.setUpdateProvincesInView(true); } public final boolean getBelowZero() { return this.belowZeroPosX; } public final int getCivRegionID() { return this.iCivRegionID; } public final void setCivRegionID(int iCivRegionID) { this.iCivRegionID = iCivRegionID; } public final int getMapModeRegionID() { return this.iMapModeRegion; } public final void setMapModeRegionID(int iMapModeRegion) { this.iMapModeRegion = iMapModeRegion; } public final int getContinent() { return this.iContinentID; } public final void setContinent(int iContinentID) { this.iContinentID = iContinentID; } public final int getGeoRegion() { return this.iGeoRegionID; } public final void setGeoRegion(int iGeoRegionID) { this.iGeoRegionID = iGeoRegionID; } public final int getTerrainID() { return this.iTerrainTypeID; } public final void setTerrainID(int iTerrainTypeID) { this.iTerrainTypeID = iTerrainTypeID; } public final int getResourceID() { return this.iResourceID; } public final void setResourceID(int iResourceID) { this.iResourceID = iResourceID; } public final int getLevelOfPort() { return this.iLevelOfPort; } public final void setLevelOfPort(int iLevelOfPort) { this.iLevelOfPort = iLevelOfPort; } public final float getGrowthRate() { return this.fBaseGrowthRate; } public final float getGrowthRateWithBonuses() { return Math.max(1.0F, (this.fBaseGrowthRate + this.provBonuses.LocalGrowthRate + Game.getProvinceData7(getProvinceID()).getIncreasedGrowthRate() + Game.getProvinceData9(getProvinceID()).getColonizationGrowthRateExtra() + ((Terrain)Game.terrainManager.terrains.get(getTerrainID())).PopulationGrowth) * (1.0F + ((Game.getCiv(getCivID())).civBonuses.GrowthRate + getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_GROWTH_RATE_PER_LVL) / 100.0F)); } public final float getGrowthRateWithBonuses_WithoutColonizationBonus() { return Math.max(1.0F, this.fBaseGrowthRate + this.provBonuses.LocalGrowthRate + Game.getProvinceData7(getProvinceID()).getIncreasedGrowthRate() + ((Terrain)Game.terrainManager.terrains.get(getTerrainID())).PopulationGrowth) * (1.0F + ((Game.getCiv(getCivID())).civBonuses.GrowthRate + getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_GROWTH_RATE_PER_LVL) / 100.0F); } public final void setGrowthRate(float fGrowthRate) { this.fBaseGrowthRate = fGrowthRate; } public final int getProvinceBordersLandByLandSize() { return this.iProvinceBordersLandByLandSize; } public final int getProvinceBordersLandBySeaSize() { return this.iProvinceBordersLandBySeaSize; } public final int getProvinceBordersSeaBySeaSize() { return this.iProvinceBordersSeaBySeaSize; } public final List<ProvinceBorder> getProvinceBordersLandByLand() { return this.lProvinceBordersLandByLand; } public final List<ProvinceBorder> getProvinceBordersLandBySea() { return this.lProvinceBordersLandBySea; } public final List<ProvinceBorder> getProvinceBordersSeaBySea() { return this.lProvinceBordersSeaBySea; } public final ProvinceBorder getProvinceBordersAll(int withProvinceID) { int i; for (i = 0; i < this.iProvinceBordersLandByLandSize; i++) { if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersLandByLand.get(i)).getWithProvinceID()) return this.lProvinceBordersLandByLand.get(i);  }  for (i = 0; i < this.iProvinceBordersLandBySeaSize; i++) { if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersLandBySea.get(i)).getWithProvinceID()) return this.lProvinceBordersLandBySea.get(i);  }  for (i = 0; i < this.iProvinceBordersSeaBySeaSize; i++) { if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersSeaBySea.get(i)).getWithProvinceID()) return this.lProvinceBordersSeaBySea.get(i);  }  return new ProvinceBorder(0, new ArrayList<>(), new ArrayList<>()); } public final ProvinceBorder getProvinceBordersLandByLand(int withProvinceID) { for (int i = 0; i < this.iProvinceBordersLandByLandSize; i++) { if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersLandByLand.get(i)).getWithProvinceID()) return this.lProvinceBordersLandByLand.get(i);  }  return new ProvinceBorder(0, new ArrayList<>(), new ArrayList<>()); } public final ProvinceBorder getProvinceBordersLandBySea(int withProvinceID) { for (int i = 0; i < this.iProvinceBordersLandBySeaSize; i++) { if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersLandBySea.get(i)).getWithProvinceID()) return this.lProvinceBordersLandBySea.get(i);  }  return new ProvinceBorder(0, new ArrayList<>(), new ArrayList<>()); } public final ProvinceBorder getProvinceBordersSeaBySea(int withProvinceID) { for (int i = 0; i < this.iProvinceBordersSeaBySeaSize; i++) { if (withProvinceID == ((ProvinceBorder)this.lProvinceBordersSeaBySea.get(i)).getWithProvinceID()) return this.lProvinceBordersSeaBySea.get(i);  }  return new ProvinceBorder(0, new ArrayList<>(), new ArrayList<>()); } public final int getNeighboringProvinces(int i) { return ((Integer)this.lNeighboringProvinces.get(i)).intValue(); } public final int getNeighboringSeaProvinces(int i) { return ((Integer)this.lNeighboringSeaProvinces.get(i)).intValue(); } public final void addNeighboringProvince(int nProvinceID) { this.lNeighboringProvinces.add(Integer.valueOf(nProvinceID)); this.iNeighboringProvincesSize = this.lNeighboringProvinces.size(); } public final void removeNeighboringProvince(int nProvinceID) { for (int i = 0; i < this.iNeighboringProvincesSize; i++) { if (nProvinceID == getNeighboringProvinces(i)) { this.lNeighboringProvinces.remove(i); this.iNeighboringProvincesSize = this.lNeighboringProvinces.size(); return; }  }  } public final void addNeighboringSeaProvince(int nProvinceID) { this.lNeighboringSeaProvinces.add(Integer.valueOf(nProvinceID)); this.iNeighboringSeaProvincesSize = this.lNeighboringSeaProvinces.size(); updateAccessToMainSea(); } public final void removeNeighboringSeaProvince(int nProvinceID) { for (int i = 0; i < this.iNeighboringSeaProvincesSize; i++) { if (nProvinceID == getNeighboringSeaProvinces(i)) { this.lNeighboringSeaProvinces.remove(i); this.iNeighboringSeaProvincesSize = this.lNeighboringSeaProvinces.size(); updateAccessToMainSea(); return; }  }  } public void updateAccessToMainSea() { this.accessToMainSea = false; for (int i = 0; i < this.iNeighboringSeaProvincesSize; i++) { if (Game.getProvince(getNeighboringSeaProvinces(i)).getLevelOfPort() == -2) { this.accessToMainSea = true; return; }  }  } public void setDevastation(float fDevastation) { fDevastation = Math.max(0.0F, Math.min(fDevastation, GameValues.siege.DEVASTATION_MAX));
/*      */     
/* 3938 */     if (Game.getProvinceData2(getProvinceID()).getDevastation() != fDevastation)
/* 3939 */     { Game.getProvinceData2(getProvinceID()).setDevastation(fDevastation);
/*      */       
/* 3941 */       if (Math.abs(this.lastUpdatedDevastation - fDevastation) > GameValues.gameUpdate.GAME_UPDATE_INCOME_PER_DEVASTATION_CHANGE)
/* 3942 */       { this.lastUpdatedDevastation = fDevastation;
/*      */         
/* 3944 */         updateProvinceIncome();
/* 3945 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID()); }  }  } public final int getNeighboringProvincesSize() { return this.iNeighboringProvincesSize; } public final int getNeighboringSeaProvincesSize() { return this.iNeighboringSeaProvincesSize; } public final String getProvinceName() { return this.sProvinceName; } public final String getProvinceNameUpperCase() { return this.sProvinceNameUpperCase; } public final void setProvinceName(String sProvinceName) { this.sProvinceName = sProvinceName; this.sProvinceNameUpperCase = sProvinceName.toUpperCase(); this.iProvinceNameLength_Minus1 = this.sProvinceNameUpperCase.length() - 1; } public final void drawCities(SpriteBatch oSB, float nScale, float fAlpha, float fAlpha2, float fontScale) { if (this.haveCity) ((City)this.lCities.get(0)).drawCity(oSB, this.iProvinceID, nScale, fAlpha, fAlpha2, fontScale);  } public final void drawCities_InGame(SpriteBatch oSB, float nScale, float fAlpha, float fAlpha2, float fontScale) { if (this.haveCity) ((City)this.lCities.get(0)).drawCity_InGame(oSB, this.iProvinceID, nScale, fAlpha, fAlpha2, fontScale);  } public final void drawCities_InGame_NamesLow(SpriteBatch oSB, float nScale, float fAlpha, float fAlpha2, float fontScale) { if (this.haveCity) ((City)this.lCities.get(0)).drawCity_InGame_NamesLow(oSB, this.iProvinceID, nScale, fAlpha, fAlpha2, fontScale);  } public final void drawCities_InGame_NamesLow_OnlyName(SpriteBatch oSB, float nScale, float fAlpha, float fAlpha2, float fontScale) { if (this.haveCity) ((City)this.lCities.get(0)).drawCity_InGame_NamesLow_OnlyName(oSB, this.iProvinceID, nScale, fAlpha, fAlpha2, fontScale);  } public final void drawCities_InGame_CivFlagName(SpriteBatch oSB, float nScale, float fAlpha) { if (this.isCapital && this.haveCity) ((City)this.lCities.get(0)).drawCity_CivFlagName(oSB, this.iProvinceID, nScale, fAlpha);  } public final void drawCities_InGame_CivFlag(SpriteBatch oSB, float nScale, float fAlpha) { if (this.haveCity) ((City)this.lCities.get(0)).drawCity_CivFlag(oSB, this.iProvinceID, nScale, fAlpha);  } public final void drawCities_InGame_CivFlagWar(SpriteBatch oSB, float nScale, float fAlpha) { if (this.haveCity) ((City)this.lCities.get(0)).drawCityName_Capital_CivFlag_War(oSB, this.iProvinceID, nScale, fAlpha);  } public final void drawCities_NamesNotCapital(SpriteBatch oSB, float nScale, float fAlpha, float fAlpha2, float fontScale) { if (this.haveCity) ((City)this.lCities.get(0)).drawCity_NameNotCapital(oSB, this.iProvinceID, nScale, fAlpha, fontScale);  } public final void addCity(City oCity) { this.lCities.add(oCity); this.iCitiesSize = this.lCities.size(); this.haveCity = (this.iCitiesSize > 0); } public final City getCity(int i) { return this.lCities.get(i); } public final int getCitiesSize() { return this.iCitiesSize; } public final void clearCities() { this.lCities = new ArrayList<>(); this.iCitiesSize = 0; this.haveCity = false; } public final boolean getDrawCities() { return this.drawCities; } public final void setDrawCities(boolean drawCities) { this.drawCities = drawCities; } public int getPopulationTotal() { return this.provincePopulationTotal; } public final void updatePopulationOfProvince() { this.provincePopulationTotal = 0; for (int i = 0; i < this.provincePopulationSize; i++) this.provincePopulationTotal += Game.getProvincePopulation(getProvinceID()).getPopulation(i).getPopulation();  } public final int getPopulationID(int nID) { return Game.getProvincePopulation(getProvinceID()).getPopulation(nID).getPopulation(); } public final int getPopulationCivID(int nID) { return Game.getProvincePopulation(getProvinceID()).getPopulation(nID).getCivID(); } public final int getPopulationSize() { return this.provincePopulationSize; } public final int getPopulationOfCivID(int nCivID) { ProvinceData_Population population = Game.getProvincePopulation(getProvinceID()); for (int i = 0; i < this.provincePopulationSize; i++) { if (population.getPopulation(i).getCivID() == nCivID) return population.getPopulation(i).getPopulation();  }  return 0; } public final boolean setPopulationOfCivID(int nCivID, int nPopulation) { try { for (int i = 0; i < this.provincePopulationSize; i++) { if (Game.getProvincePopulation(getProvinceID()).getPopulation(i).getCivID() == nCivID) { if (nPopulation <= 0) { if (this.provincePopulationSize > 1) { this.provincePopulationTotal -= Game.getProvincePopulation(getProvinceID()).getPopulation(i).getPopulation(); Game.getProvincePopulation(getProvinceID()).getPopulation().remove(i); this.provincePopulationSize = Game.getProvincePopulation(getProvinceID()).getPopulation().size(); return true; }  Game.getProvincePopulation(getProvinceID()).getPopulation(i).setPopulation(GameValues.province.MIN_POPULATION); this.provincePopulationTotal = GameValues.province.MIN_POPULATION; } else { this.provincePopulationTotal -= Game.getProvincePopulation(getProvinceID()).getPopulation(i).getPopulation(); this.provincePopulationTotal += nPopulation; Game.getProvincePopulation(getProvinceID()).getPopulation(i).setPopulation(nPopulation); }  return false; }  }  } catch (Exception ex) { CFG.exceptionStack(ex); }  try { if (nPopulation > 0) { Game.getProvincePopulation(getProvinceID()).getPopulation().add(new ProvincePopulation(nCivID, nPopulation)); this.provincePopulationTotal += nPopulation; this.provincePopulationSize = Game.getProvincePopulation(getProvinceID()).getPopulation().size(); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  return false; } public final void updateIncreasePopulationOfCivID(int nCivID, int nPopulation) { for (int i = 0; i < this.provincePopulationSize; i++) { ProvincePopulation population = Game.getProvincePopulation(getProvinceID()).getPopulation(i); if (population.getCivID() == nCivID) { population.setPopulation(population.getPopulation() + nPopulation); this.provincePopulationTotal += nPopulation; return; }  }  Game.getProvincePopulation(getProvinceID()).getPopulation().add(new ProvincePopulation(nCivID, nPopulation)); this.provincePopulationTotal += nPopulation; this.provincePopulationSize = Game.getProvincePopulation(getProvinceID()).getPopulation().size(); } public final void autoAssimilate() { try { if (haveACore(getCivID())) for (int i = this.provincePopulationSize - 1; i >= 0; i--) { ProvincePopulation population = Game.getProvincePopulation(getProvinceID()).getPopulation(i); if (population.getCivID() != getCivID()) { int tPop = Math.max(Math.min(GameValues.province.AUTO_ASSIMILATION_MIN, population.getPopulation()), (int)(population.getPopulation() * GameValues.province.AUTO_ASSIMILATION_PERC)); if (population.getPopulation() < GameValues.province.AUTO_ASSIMILATION_ALL_IF_BELOW) tPop = population.getPopulation();  setPopulationOfCivID(getCivID(), getPopulationOfCivID(getCivID()) + tPop); setPopulationOfCivID(population.getCivID(), population.getPopulation() - tPop); }  }   } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void buildPopulation_LoadGame() { this.provincePopulationSize = Game.getProvincePopulation(getProvinceID()).getPopulation().size(); int tPopTotal = 0; for (int i = 0; i < this.provincePopulationSize; i++) tPopTotal += Game.getProvincePopulation(getProvinceID()).getPopulation(i).getPopulation();  this.provincePopulationTotal = tPopTotal; } public final void clearPopulationData() { this.provincePopulationTotal = 0; Game.getProvincePopulation(getProvinceID()).getPopulation().clear(); this.provincePopulationSize = 0; } public float getBaseEconomy() { return this.BaseDevelopment; } public float getEconomy() { return Game.getProvinceData6(getProvinceID()).getEconomy(); } public float getEconomyWithBonuses() { return Game.getProvinceData6(getProvinceID()).getEconomy() + this.provBonuses.Economy; } public int getReligion() { return Game.getProvinceData7(getProvinceID()).getReligionID(); } public void setReligion(int iReligionID) { if (iReligionID >= 0 && iReligionID < Game.religionManager.getReligionsSize()) { Game.getProvinceData7(getProvinceID()).setReligionID(iReligionID); if (getCivID() > 0) (Game.getCiv(getCivID())).convertReligion.checkProvince(getProvinceID(), getCivID());  }  } public void setReligion_LoadScenario(int iReligionID) { Game.getProvinceData7(getProvinceID()).setReligionID(iReligionID); if (getCivID() > 0 && iReligionID != Game.getCiv(getCivID()).getReligionID()) (Game.getCiv(getCivID())).convertReligion.addProvince(getProvinceID());  } public float getTaxEfficiency() { return Game.getProvinceData3(getProvinceID()).getTaxEfficiency(); } public float getTaxEfficiencyWithBonuses() { return (Game.getProvinceData3(getProvinceID()).getTaxEfficiency() + (Game.getProvince(getProvinceID())).provBonuses.LocalTaxEfficiency) * (1.0F + ((Game.getCiv(Game.getProvince(getProvinceID()).getCivID())).civBonuses.TaxEfficiency + getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_TAX_EFFICIENCY_PER_LVL) / 100.0F); } public float getProvinceIncome() { return this.fProvinceIncome; } public void setEconomy(float fEconomy) { Game.getProvinceData6(getProvinceID()).setEconomy(Math.max(0.1F, fEconomy)); } public void setTaxEfficiency(float fTaxEfficiency) { Game.getProvinceData3(getProvinceID()).setTaxEfficiency(fTaxEfficiency); } public float getManpower() { return Game.getProvinceData3(getProvinceID()).getManpower(); } public void setManpower(float fManpower) { Game.getProvinceData3(getProvinceID()).setManpower(Math.max(0.0F, fManpower)); } public void setWonderBuilt(boolean built) { Game.getProvinceData8(getProvinceID()).setWonderBuilt(built); } public boolean getWonderBuilt() { return Game.getProvinceData8(getProvinceID()).isWonderBuilt(); } public final void addBuildingConstruction_Load(ProvinceConstructionBuilding nConstruction) { this.buildingsConstruction.add(nConstruction); this.iBuildingsConstructionSize = this.buildingsConstruction.size(); Game.gameThreadTurns.addProvinceBuildingsUnderConstruction(getProvinceID()); } public final boolean addBuildingConstruction(int building, int buildingID) { return addBuildingConstruction(building, buildingID, false); } public final boolean addBuildingConstruction(int building, int buildingID, boolean fromMulti) { int[] normalizedBuildingData = M_BuildBuilding.normalizeBuildingData(getProvinceID(), building, buildingID); if (normalizedBuildingData == null) return false;  building = normalizedBuildingData[0]; buildingID = normalizedBuildingData[1];  if (!fromMulti) { if (isOccupied()) return false;  if (getUsedBuildingsSlots() >= this.iBuildingsLimit) return false;  if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredResource >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredResource != getResourceID()) return false;  if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredGovernmentID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredGovernmentID != Game.getCiv(getCivID()).getIdeologyID()) return false;  if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredReligionID >= 0 && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).RequiredReligionID != Game.getCiv(getCivID()).getReligionID()) return false;  for (int i = 0; i < this.iBuildingsConstructionSize; i++) { if (((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding() == building && ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuildingID() == buildingID) return false;  }  if ((Game.getCiv(getCivID())).fGold < Game.getBuildingConstructionCost(getCivID(), getProvinceID(), building, buildingID)) return false;  if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).SeaAccessRequired && getLevelOfPort() < 0) return false;  if (buildingBuilt(building, buildingID)) return false;  if (SteamMultiManager.isHost()) { M_BuildBuilding.provinceBuild.add(new M_BuildBuilding.BuildBuildingData(getProvinceID(), building, buildingID)); } else { M_BuildBuilding.requestCommand(getProvinceID(), building, buildingID); return true; }  }  if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(building)).SeaAccessRequired && getLevelOfPort() < 0) return false;  if (buildingBuilt(building, buildingID)) return false;  ProvinceConstructionBuilding nConstruction = new ProvinceConstructionBuilding(building, buildingID, Game.getBuildingConstructionTime(getCivID(), getProvinceID(), building, buildingID), Game.getBuildingConstructionTime(getCivID(), getProvinceID(), building, buildingID)); (Game.getCiv(getCivID())).fGold -= Game.getBuildingConstructionCost(getCivID(), getProvinceID(), building, buildingID); this.buildingsConstruction.add(nConstruction); this.iBuildingsConstructionSize = this.buildingsConstruction.size(); Game.gameThreadTurns.addProvinceBuildingsUnderConstruction(getProvinceID()); if (getCivID() == Game.player.iCivID) Game.menuManager.addRebuildInGame_RightQueue();  return true; } public final boolean cancelBuildingConstruction(int nCivID, int building, int buildingID) { return cancelBuildingConstruction(nCivID, building, buildingID, false); } public final boolean cancelBuildingConstruction(int nCivID, int building, int buildingID, boolean fromMulti) { if (!fromMulti) { if (isOccupied()) return false;  M_BuildBuildingCancel.serializeCommand(getProvinceID(), building, buildingID); }  for (int i = 0; i < this.iBuildingsConstructionSize; i++) { if (((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding() == building && ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuildingID() == buildingID) { (Game.getCiv(getCivID())).fGold += Game.getBuildingConstructionCost(getCivID(), getProvinceID(), building, buildingID) * ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getConstructionTimeLeft() / ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getConstructionTime(); this.buildingsConstruction.remove(i); this.iBuildingsConstructionSize = this.buildingsConstruction.size(); if (this.iBuildingsConstructionSize == 0) Game.gameThreadTurns.removeProvinceBuildingsUnderConstruction(getProvinceID());  if (getCivID() == Game.player.iCivID) Game.menuManager.addRebuildInGame_RightQueue();  return true; }  }  return false; } public final boolean isUnderConstruction(int building, int buildingID) { for (int i = 0; i < this.iBuildingsConstructionSize; i++) { if (((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding() == building && ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuildingID() == buildingID) return true;  }  return false; } public final float underConstruction(int building, int buildingID) { for (int i = 0; i < this.iBuildingsConstructionSize; i++) { if (((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding() == building && ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuildingID() == buildingID) return ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getConstructionTimeLeft() / ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getConstructionTime();  }  return -1.0F; } public final int getConstructionID(int building, int buildingID) { for (int i = 0; i < this.iBuildingsConstructionSize; i++) { if (((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding() == building && ((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuildingID() == buildingID) return i;  }  return -1; } public boolean buildingBuilt(int building, int buildingID) { for (int i = 0; i < this.iBuildingsSize; i++) { if (((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding() == building && ((ProvinceConstructedBuilding)this.buildings.get(i)).getBuildingID() == buildingID) return true;  }  return false; } public void updateBuildingsUnderConstrucion(int turns) { for (int j = this.iBuildingsConstructionSize - 1; j >= 0; j--) { ((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).iConstructionTimeLeft -= turns; if (((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).iConstructionTimeLeft <= 0) { try { if (getCivID() == Game.player.iCivID) Game.stats.civStats.bc++;  (Game.getCiv(getCivID())).eventsData2.addBuildingsConstructed(1); switch (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).getBuilding())).GroupID) { case 0: (Game.getCiv(getCivID())).eventsData2.addAdministrativeBuildingsConstructed(1); break;case 1: (Game.getCiv(getCivID())).eventsData2.addMilitaryBuildingsConstructed(1); break;case 2: (Game.getCiv(getCivID())).eventsData2.addEconomyBuildingsConstructed(1); break;case 3: (Game.getCiv(getCivID())).eventsData2.addCapitalBuildingsConstructed(1); break; }  } catch (Exception ex) { CFG.exceptionStack(ex); }  addNewBuilding(new ProvinceConstructedBuilding(((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).getBuilding(), ((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).getBuildingID())); BonusesManager.updateBuildingBonuses(getProvinceID(), ((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).getBuilding(), ((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).getBuildingID(), 1); if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).getBuilding())).UniqueCapitalBuilding && getCivID() == Game.player.iCivID && !isOccupied()) { InGame_Info.iCivID = Game.player.iCivID; InGame_Info.iCivID2 = 0; Game.menuManager.rebuildInGame_Info(((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).getBuilding())).Name[((ProvinceConstructionBuilding)this.buildingsConstruction.get(j)).getBuildingID()], Game.lang.get("BuildingConstructed")); InGame_Info.imgID = Images.infoCrown; }  this.buildingsConstruction.remove(j); this.iBuildingsConstructionSize = this.buildingsConstruction.size(); if (this.iBuildingsConstructionSize == 0) Game.gameThreadTurns.removeProvinceBuildingsUnderConstruction(getProvinceID());  updateProvinceIncome(); updateBuildingLimit(); if (getCivID() == Game.player.iCivID) Game.menuManager.addRebuildInGame_RightQueue();  }  }  } public final void addNewBuilding(ProvinceConstructedBuilding nBuilding) { for (int i = 0; i < this.iBuildingsSize; i++) { if (((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding() == nBuilding.getBuilding() && ((ProvinceConstructedBuilding)this.buildings.get(i)).getBuildingID() == nBuilding.getBuildingID()) return;  }  this.buildings.add(nBuilding); this.iBuildingsSize = this.buildings.size(); } public final void addNewBuilding_LoadScenario(ProvinceConstructedBuilding nBuilding) { for (int i = 0; i < this.iBuildingsSize; i++) { if (((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding() == nBuilding.getBuilding() && ((ProvinceConstructedBuilding)this.buildings.get(i)).getBuildingID() == nBuilding.getBuildingID()) return;  }  this.buildings.add(nBuilding); this.iBuildingsSize = this.buildings.size(); BonusesManager.updateBuildingBonuses(getProvinceID(), nBuilding.getBuilding(), nBuilding.getBuildingID(), 1); } public final void destroyBuilding(int building, int buildingID) { destroyBuilding(building, buildingID, false); } public final void destroyBuilding(int building, int buildingID, boolean fromMulti) { for (int i = 0; i < this.iBuildingsSize; i++) { if (((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding() == building && ((ProvinceConstructedBuilding)this.buildings.get(i)).getBuildingID() == buildingID) { if (!fromMulti) if (SteamMultiManager.isHost()) { M_BuildingDestroy.serializeCommand(getProvinceID(), building, buildingID); } else { M_BuildingDestroy.requestCommand(getProvinceID(), building, buildingID); return; }   BonusesManager.updateBuildingBonuses(getProvinceID(), building, buildingID, -1); this.buildings.remove(i); this.iBuildingsSize = this.buildings.size(); updateBuildingLimit(); updateProvinceIncome(); return; }  }  } public final void destroyBuilding_ScenarioEditor(int building, int buildingID) { for (int i = 0; i < this.iBuildingsSize; i++) { if (((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding() == building && ((ProvinceConstructedBuilding)this.buildings.get(i)).getBuildingID() == buildingID) { this.buildings.remove(i); this.iBuildingsSize = this.buildings.size(); return; }  }  }
/*      */   public ProvinceConstructedBuilding getBuildings(int i) { return this.buildings.get(i); }
/*      */   public ProvinceConstructionBuilding getBuildingsConstruction(int i) { return this.buildingsConstruction.get(i); }
/*      */   public float getBuildingsConstruction_MaintenanceCosts() { float out = 0.0F; for (int i = 0; i < this.iBuildingsConstructionSize; i++) out += ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding())).MaintenanceCost[((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuildingID()] + ((((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding())).ResearchPoints != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding())).ResearchPoints[((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuildingID()] > 0.0F) ? (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuilding())).ResearchPoints[((ProvinceConstructionBuilding)this.buildingsConstruction.get(i)).getBuildingID()] * getGrowthRateWithBonuses() / 100.0F * GameValues.research.RESEARCH_MAINTENANCE_COST) : 0.0F);  return out; }
/*      */   public final void updateBuildingLimit() { this.iBuildingsLimit = GameValues.buildings.BUILDINGS_LIMIT_DEFAULT + (this.isCapital ? GameValues.buildings.BUILDINGS_LIMIT_CAPITAL : 0) + GameValues.infrastructure.INFRASTRUCTURE_BUILDINGS_SLOT_PER_LVL * getInfrastructure() + (int)Math.floor((getEconomyWithBonuses() / GameValues.buildings.BUILDINGS_SLOT_PER_ECONOMY)) + this.provBonuses.BuildingSlots + (Game.getCiv(getCivID())).civBonuses.BuildingSlot; }
/*      */   public int getBuildingsLimit_FreeSlots() { return Math.max(0, this.iBuildingsLimit + (Game.getCiv(getCivID())).civBonuses.BuildingSlot - getUsedBuildingsSlots()); }
/*      */   public int getUsedBuildingsSlots() { return this.iBuildingsSize + this.iBuildingsConstructionSize; }
/*      */   public boolean addInvestInProvince() { return addInvestInProvince(getCivID()); }
/* 3953 */   public final void updateRevolutionaryRisk() { Game.getProvinceData8(getProvinceID()).setRevolutionaryRisk(
/* 3954 */         Math.max(0.0F, 
/* 3955 */           Math.min(GameValues.province.PROVINCE_MAX_UNREST, 
/* 3956 */             Game.getProvinceData8(getProvinceID()).getRevolutionaryRisk() + 
/* 3957 */             getRevolutionaryRisk_MonhtlyChange())));
/*      */ 
/*      */     
/* 3960 */     if (getCivID() == Game.player.iCivID && 
/* 3961 */       Game.getProvinceData8(getProvinceID()).getRevolutionaryRisk() > GameValues.rebels.SEND_NOTIFICATION_IF_UNREST_OVER)
/* 3962 */       Game.player.addNotification_Unrest(new Notification(Notification.Notification_Type.HIGH_UNREST, Game.lang.get("Unrest") + ": " + (int)Game.getProvinceData8(getProvinceID()).getRevolutionaryRisk() + "% - " + getProvinceName(), Images.revolutionRisk, Game_Calendar.TURN_ID, Notification.Notification_BG.RED, getProvinceID()));  } public boolean addInvestInProvince(int iCivID_Paying) { return addInvestInProvince(getCivID(), false); } public boolean addInvestInProvince(int iCivID_Paying, boolean fromMulti) { if (!fromMulti) { if ((Game.getCiv(iCivID_Paying)).fGold < Game.getInvestCost(getProvinceID())) return false;  if ((Game.getCiv(iCivID_Paying)).fLegacy < Game.getInvestCost_Legacy(getProvinceID())) return false;  if (Game.canInvestInEconomy(this.iProvinceID)) return false;  if (SteamMultiManager.isHost()) { M_Invest.provinceInvests.add(new M_ProvinceInvestData(getProvinceID(), iCivID_Paying)); } else { M_Invest.requestCommand(getProvinceID(), iCivID_Paying); return true; }  }  (Game.getCiv(iCivID_Paying)).fGold -= Game.getInvestCost(getProvinceID()); (Game.getCiv(iCivID_Paying)).fLegacy -= Game.getInvestCost_Legacy(getProvinceID()); int investTime = Game.getInvestTime(getCivID()); this.provinceInvestDaysLeft.add(new ProvinceInvest(investTime, investTime)); this.iProvinceInvestSize = this.provinceInvestDaysLeft.size(); Game.gameThreadTurns.addProvinceInvest(getProvinceID()); (Game.getCiv(iCivID_Paying)).eventsData.addInvestedInEconomy((int)(Game.getInvestEconomyGrowth(getProvinceID()) * 100.0F)); return true; } public void addInvestInProvince_Load(int daysLeft, int investTime) { this.provinceInvestDaysLeft.add(new ProvinceInvest(daysLeft, investTime)); this.iProvinceInvestSize = this.provinceInvestDaysLeft.size(); Game.gameThreadTurns.addProvinceInvest(getProvinceID()); } public void updateInvestEconomy() { if (this.iProvinceInvestSize > 0) { ((ProvinceInvest)this.provinceInvestDaysLeft.get(0)).daysLeft--; setEconomy(getEconomy() + Game.getInvestEconomyGrowth(this.iProvinceID) / ((ProvinceInvest)this.provinceInvestDaysLeft.get(0)).investTime); if (((ProvinceInvest)this.provinceInvestDaysLeft.get(0)).daysLeft <= 0) { this.provinceInvestDaysLeft.remove(0); this.iProvinceInvestSize = this.provinceInvestDaysLeft.size(); updateAfterEconomyChange(); Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID()); if (this.iProvinceInvestSize == 0) Game.gameThreadTurns.removeProvinceInvest(getProvinceID());  }  }  } public final void updateAfterEconomyChange() { updateProvinceIncome(); updateBuildingLimit(); updateInfrastructureMax(); } public boolean addIncreaseManpowerInProvince() { return addIncreaseManpowerInProvince(getCivID()); } public boolean addIncreaseManpowerInProvince(int iCivID_Paying) { return addIncreaseManpowerInProvince(iCivID_Paying, false); } public boolean addIncreaseManpowerInProvince(int iCivID_Paying, boolean fromMulti) { if (!fromMulti) { if ((Game.getCiv(iCivID_Paying)).fGold < Game.getIncreaseManpowerCost(getProvinceID())) return false;  if ((Game.getCiv(iCivID_Paying)).fLegacy < Game.getIncreaseManpowerCostLegacy(getProvinceID())) return false;  if (SteamMultiManager.isHost()) { M_IncreaseManpower.provinceInvests.add(new M_ProvinceInvestData(getProvinceID(), iCivID_Paying)); } else { M_IncreaseManpower.requestCommand(getProvinceID(), iCivID_Paying); return true; }  }  (Game.getCiv(iCivID_Paying)).fGold -= Game.getIncreaseManpowerCost(getProvinceID()); (Game.getCiv(iCivID_Paying)).fLegacy -= Game.getIncreaseManpowerCostLegacy(getProvinceID()); int investTime = Game.getIncreseManpowerTime(getCivID()); this.provinceIncreaseManpowerDaysLeft.add(new ProvinceInvest(investTime, investTime)); this.iProvinceIncreaseManpowerSize = this.provinceIncreaseManpowerDaysLeft.size(); Game.gameThreadTurns.addProvinceIncreaseManpower(getProvinceID()); (Game.getCiv(iCivID_Paying)).eventsData.addIncreasedManpower((int)(GameValues.manpower.INCREASE_MANPOWER_GROWTH * 100.0F)); return true; } public void addIncreaseManpowerInProvince_Load(int daysLeft, int investTime) { this.provinceIncreaseManpowerDaysLeft.add(new ProvinceInvest(daysLeft, investTime)); this.iProvinceIncreaseManpowerSize = this.provinceIncreaseManpowerDaysLeft.size(); Game.gameThreadTurns.addProvinceIncreaseManpower(getProvinceID()); } public void updateIncreaseManpower() { if (this.iProvinceIncreaseManpowerSize > 0) { ((ProvinceInvest)this.provinceIncreaseManpowerDaysLeft.get(0)).daysLeft--; setManpower(getManpower() + GameValues.manpower.INCREASE_MANPOWER_GROWTH / ((ProvinceInvest)this.provinceIncreaseManpowerDaysLeft.get(0)).investTime); if (((ProvinceInvest)this.provinceIncreaseManpowerDaysLeft.get(0)).daysLeft <= 0) { this.provinceIncreaseManpowerDaysLeft.remove(0); this.iProvinceIncreaseManpowerSize = this.provinceIncreaseManpowerDaysLeft.size(); Game.gameThreadTurns.addCivUpdateMaxManpower(getCivID()); if (this.iProvinceIncreaseManpowerSize == 0) Game.gameThreadTurns.removeProvinceIncreaseManpower(getProvinceID());  }  }  } public boolean addIncreaseTaxEfficiencyInProvince() { return addIncreaseTaxEfficiencyInProvince(getCivID()); } public boolean addIncreaseTaxEfficiencyInProvince(int iCivID_Paying) { return addIncreaseTaxEfficiencyInProvince(iCivID_Paying, false); } public boolean addIncreaseTaxEfficiencyInProvince(int iCivID_Paying, boolean fromMulti) { if (!fromMulti) { if ((Game.getCiv(iCivID_Paying)).fGold < Game.getIncreaseTaxEfficiencyCost(getProvinceID())) return false;  if ((Game.getCiv(iCivID_Paying)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(getProvinceID())) return false;  if (SteamMultiManager.isHost()) { M_TaxEfficiency.provinceInvests.add(new M_ProvinceInvestData(getProvinceID(), iCivID_Paying)); } else { M_TaxEfficiency.requestCommand(getProvinceID(), iCivID_Paying); return true; }  }  (Game.getCiv(iCivID_Paying)).fGold -= Game.getIncreaseTaxEfficiencyCost(getProvinceID()); (Game.getCiv(iCivID_Paying)).fLegacy -= Game.getIncreaseTaxEfficiencyCostLegacy(getProvinceID()); int investTime = Game.getIncreasTaxEfficiencyTime(getCivID()); this.provinceIncreasTaxEfficiencyDaysLeft.add(new ProvinceInvest(investTime, investTime)); this.iProvinceIncreaseTaxEfficiencySize = this.provinceIncreasTaxEfficiencyDaysLeft.size(); Game.gameThreadTurns.addProvinceIncreaseTaxEfficiency(getProvinceID()); (Game.getCiv(iCivID_Paying)).eventsData.addIncreasedTaxEfficiency((int)(GameValues.tax.INCREASE_TAX_EFFICIENCY_GROWTH * 100.0F)); return true; } public void addIncreaseTaxEfficiencyInProvince_Load(int daysLeft, int investTime) { this.provinceIncreasTaxEfficiencyDaysLeft.add(new ProvinceInvest(daysLeft, investTime)); this.iProvinceIncreaseTaxEfficiencySize = this.provinceIncreasTaxEfficiencyDaysLeft.size(); Game.gameThreadTurns.addProvinceIncreaseTaxEfficiency(getProvinceID()); } public void updateIncreaseTaxEfficiency() { if (this.iProvinceIncreaseTaxEfficiencySize > 0) { ((ProvinceInvest)this.provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft--; setTaxEfficiency(getTaxEfficiency() + GameValues.tax.INCREASE_TAX_EFFICIENCY_GROWTH / ((ProvinceInvest)this.provinceIncreasTaxEfficiencyDaysLeft.get(0)).investTime); if (((ProvinceInvest)this.provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft <= 0) { this.provinceIncreasTaxEfficiencyDaysLeft.remove(0); this.iProvinceIncreaseTaxEfficiencySize = this.provinceIncreasTaxEfficiencyDaysLeft.size(); updateProvinceIncome(); Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID()); if (this.iProvinceIncreaseTaxEfficiencySize == 0) Game.gameThreadTurns.removeProvinceIncreaseTaxEfficiency(getProvinceID());  }  }  } public boolean addIncreaseGrowthRateInProvince() { return addIncreaseGrowthRateInProvince(getCivID()); } public boolean addIncreaseGrowthRateInProvince(int iCivID_Paying) { return addIncreaseGrowthRateInProvince(iCivID_Paying, false); } public boolean addIncreaseGrowthRateInProvince(int iCivID_Paying, boolean fromMulti) { if (!fromMulti) { if ((Game.getCiv(iCivID_Paying)).fGold < Game.getIncreaseGrowthRateCost(getProvinceID())) return false;  if (SteamMultiManager.isHost()) { M_GrowthRate.provinceInvests.add(new M_ProvinceInvestData(getProvinceID(), iCivID_Paying)); } else { M_GrowthRate.requestCommand(getProvinceID(), iCivID_Paying); return true; }  }  (Game.getCiv(iCivID_Paying)).fGold -= Game.getIncreaseGrowthRateCost(getProvinceID()); int investTime = Game.getIncreaseGrowthRateTime(getCivID()); this.provinceIncreaseGrowthRateDaysLeft.add(new ProvinceInvest(investTime, investTime)); this.iProvinceIncreaseGrowthRateSize = this.provinceIncreaseGrowthRateDaysLeft.size(); Game.gameThreadTurns.addProvinceIncreaseGrowthRate(getProvinceID()); (Game.getCiv(iCivID_Paying)).eventsData.addIncreasedGrowthRate((int)(GameValues.growthRate.INCREASE_GROWTH_RATE_GROWTH * 100.0F)); return true; } public void addIncreaseGrowthRateInProvince_Load(int daysLeft, int investTime) { this.provinceIncreaseGrowthRateDaysLeft.add(new ProvinceInvest(daysLeft, investTime)); this.iProvinceIncreaseGrowthRateSize = this.provinceIncreaseGrowthRateDaysLeft.size(); Game.gameThreadTurns.addProvinceIncreaseGrowthRate(getProvinceID()); } public void updateIncreaseGrowthRate() { if (this.iProvinceIncreaseGrowthRateSize > 0) { ((ProvinceInvest)this.provinceIncreaseGrowthRateDaysLeft.get(0)).daysLeft--; Game.getProvinceData7(getProvinceID()).setIncreasedGrowthRate(Game.getProvinceData7(getProvinceID()).getIncreasedGrowthRate() + GameValues.growthRate.INCREASE_GROWTH_RATE_GROWTH / ((ProvinceInvest)this.provinceIncreaseGrowthRateDaysLeft.get(0)).investTime); updateProvinceIncome(); updateInfrastructureMax(); if (((ProvinceInvest)this.provinceIncreaseGrowthRateDaysLeft.get(0)).daysLeft <= 0) { this.provinceIncreaseGrowthRateDaysLeft.remove(0); this.iProvinceIncreaseGrowthRateSize = this.provinceIncreaseGrowthRateDaysLeft.size(); updateCityScale(); if (this.iProvinceIncreaseGrowthRateSize == 0) Game.gameThreadTurns.removeProvinceIncreaseGrowthRate(getProvinceID());  if (haveResearchBuilding()) { Game.getCiv(getCivID()).updateResearchPerMonth(); Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID()); }  }  }  } public final void updateCityScale() { this.cityScale = Game.mapCities.citiesSettings.citiesScale[0] * Math.min(1.0F, Math.max(0.4F, getGrowthRateWithBonuses() / 100.0F)); } public boolean haveResearchBuilding() { for (int i = 0; i < this.iBuildingsSize; i++) { if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding())).ResearchPoints != null && ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding())).ResearchPoints[((ProvinceConstructedBuilding)this.buildings.get(i)).getBuildingID()] > 0.0F) return true;  }  return false; } public boolean buildWonder() { return buildWonder(false); } public boolean buildWonder(boolean fromMulti) { if (this.wonderID >= 0 && this.wonderConstruction == null && !getWonderBuilt()) { if (!fromMulti) { if ((Game.getCiv(getCivID())).fGold < WondersManager.getWonderConstructionCost(getProvinceID(), this.wonderID)) return false;  if (SteamMultiManager.isHost()) { M_Wonder.provincesIDs.add(Integer.valueOf(getProvinceID())); } else { M_Wonder.requestCommand(getProvinceID()); return true; }  }  (Game.getCiv(getCivID())).fGold -= WondersManager.getWonderConstructionCost(getProvinceID(), this.wonderID); this.wonderConstruction = new ProvinceInvest(((WondersManager.Wonders)WondersManager.wonders.get(this.wonderID)).ConstructionTime, ((WondersManager.Wonders)WondersManager.wonders.get(this.wonderID)).ConstructionTime); Game.gameThreadTurns.addProvinceWonderConstruction(getProvinceID()); return true; }  return false; } public final void addWonderConstruction_Load(int daysLeft, int investTime) { if (this.wonderID >= 0 && this.wonderConstruction == null && !getWonderBuilt()) { this.wonderConstruction = new ProvinceInvest(daysLeft, investTime); Game.gameThreadTurns.addProvinceWonderConstruction(getProvinceID()); }  } public void updateWonderConstruction() { if (this.wonderConstruction != null) { this.wonderConstruction.daysLeft--; if (this.wonderConstruction.daysLeft <= 0) { setWonderBuilt(true); this.wonderConstruction = null; Game.gameThreadTurns.removeProvinceWonderConstruction(getProvinceID()); WondersManager.updateCivBonuses(getCivID(), this.wonderID, 1); WondersManager.updateProvinceBonuses(getProvinceID(), this.wonderID, 1); if (((WondersManager.Wonders)WondersManager.wonders.get(this.wonderID)).Legacy > 0.0F) Game.getCiv(getCivID()).addLegacy(((WondersManager.Wonders)WondersManager.wonders.get(this.wonderID)).Legacy);  if (getCivID() == Game.player.iCivID) { InGame_Info.iCivID = Game.player.iCivID; InGame_Info.iCivID2 = 0; Game.menuManager.rebuildInGame_Info(((WondersManager.Wonders)WondersManager.wonders.get(this.wonderID)).Name, Game.lang.get("WonderConstructed")); InGame_Info.imgID = Images.infoCrown; }  if (Game.menuManager.getVisibleInGame_Wonder() && InGame_Wonder.iProvinceID == getProvinceID()) InGame_Wonder.rebuildMenu = true;  }  }  } public float getRevulutionaryRisk() { return Game.getProvinceData8(getProvinceID()).getRevolutionaryRisk(); } public void setRevulutionaryRisk(float fRevolutionaryRisk) { Game.getProvinceData8(getProvinceID()).setRevolutionaryRisk(Math.max(0.0F, Math.min(GameValues.province.PROVINCE_MAX_UNREST, fRevolutionaryRisk))); } public final void updateProvinceIncome() { this.fProvinceIncome = 0.0F; updateIncomeTaxation(); updateIncomeEconomy(); updateIncomeProduction(); this.fProvinceIncome += this.fProvinceIncomeTaxation + this.fProvinceIncomeEconomy + this.fProvinceIncomeProduction + this.provBonuses.MonthlyIncome; updateProvinceMaintenance(); } public final void updateIncomeTaxation() { this.fProvinceIncomeTaxation = Game.getIncomePopulationTaxation(getProvinceID()); } public final void updateIncomeEconomy() { this.fProvinceIncomeEconomy = Game.getIncomeFromEconomy(getProvinceID()); } public final void updateIncomeProduction() { this.fProvinceIncomeProduction = ResourcesManager.getMonthlyIncome(getProvinceID(), getResourceID()); } public final void updateProvinceMaintenance() { this.fProvinceMaintenance = getProvinceBuildingsMaintenance() + getProvinceMaintenance(); if (this.fProvinceIncome - this.fProvinceMaintenance < 0.0F) this.fProvinceMaintenance = this.fProvinceIncome;  } public final float getProvinceMaintenance() { return (Game.getProvinceMaintenanceEconomy(getCivID(), getProvinceID()) + Game.getProvinceMaintenanceTax(getCivID(), getProvinceID()) + Game.getProvinceMaintenanceManpower(getCivID(), getProvinceID())) * Math.max(0.0F, 1.0F + (this.provBonuses.ProvinceMaintenance + (Game.getCiv(getCivID())).civBonuses.ProvinceMaintenance) / 100.0F + GameValues.civRank.CIV_RANK_PROVINCE_MAINTENANCE[(Game.getCiv(getCivID())).iCivRankID] + getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_PROVINCE_MAINTENANCE_PER_LVL); } public final float getProvinceBuildingsMaintenance() { return this.provBonuses.MaintenanceCost * Math.max(0.0F, 1.0F + (Game.getCiv(getCivID())).civBonuses.BuildingsMaintenanceCost); } public final boolean addReligionConversion() { return addReligionConversion(false); } public final boolean addReligionConversion(boolean fromMulti) { if (!fromMulti) if (SteamMultiManager.isHost()) { M_ConvertReligion.provincesIDs.add(Integer.valueOf(getProvinceID())); } else { M_ConvertReligion.requestCommand(getProvinceID()); return true; }   if (this.religionConversion != null) return false;  if (Game.getCiv(getCivID()).getReligionID() != getReligion() && (Game.getCiv(getCivID())).fGold >= Game.religionManager.getReligionConversionCost(getProvinceID())) { (Game.getCiv(getCivID())).fGold -= Game.religionManager.getReligionConversionCost(getProvinceID()); this.religionConversion = new ProvinceInvest(Game.religionManager.getReligionConversionTime(getProvinceID()), Game.religionManager.getReligionConversionTime(getProvinceID())); (Game.getCiv(getCivID())).convertReligion.removeProvince(getProvinceID()); Game.gameThreadTurns.addProvinceConvertReligion(getProvinceID()); return true; }  return false; } public final void addReligionConversion_Load(int daysLeft, int investTime) { if (Game.getCiv(getCivID()).getReligionID() != getReligion()) { this.religionConversion = new ProvinceInvest(daysLeft, investTime); Game.gameThreadTurns.addProvinceConvertReligion(getProvinceID()); }  } public final void updateReligionConversion(int turns) { if (this.religionConversion != null) { this.religionConversion.daysLeft -= turns; if (this.religionConversion.daysLeft <= 0) { setReligion(Game.getCiv(getCivID()).getReligionID()); this.religionConversion = null; Game.addSimpleTask(new Game.SimpleTask("updateCivStability" + getCivID(), getCivID()) { public void update() { Game.getCiv(this.id).updateCivStability(); } }
/*      */           ); Game.gameThreadTurns.removeProvinceConvertReligion(getProvinceID()); updateAfterReligionConversion(); }  }  } public final void updateAfterReligionConversion() { updateProvinceIncome(); Game.gameThreadTurns.addCivUpdateMaxManpower(getCivID()); Game.gameThread.addCivUpdateLegacyPerMonth(getCivID()); Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID()); } public void addCore_Just(int iCivID) { for (int i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == iCivID) { if (iCivID == getCivID()) this.haveACore = true;  return; }  }  (Game.getProvinceData5(getProvinceID())).co.add(Integer.valueOf(iCivID)); this.iCoresSize = (Game.getProvinceData5(getProvinceID())).co.size(); updateHaveACore(); } public void removeCore_ScenarioEditor(int iCivID) { for (int i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == iCivID) { (Game.getProvinceData5(getProvinceID())).co.remove(i); this.iCoresSize = (Game.getProvinceData5(getProvinceID())).co.size(); updateHaveACore(); return; }  }  } public void updateCores_AfterRemoveCiv(int nRemoveCivID) { for (int i = this.iCoresSize - 1; i >= 0; i--) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() > nRemoveCivID) { (Game.getProvinceData5(getProvinceID())).co.set(i, Integer.valueOf(((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() - 1)); } else if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == nRemoveCivID) { (Game.getProvinceData5(getProvinceID())).co.remove(i); this.iCoresSize = (Game.getProvinceData5(getProvinceID())).co.size(); }  }  } public void updateHaveACore() { this.haveACore = false; for (int i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == getCivID()) { this.haveACore = true; return; }  }  } public void updateCoresSize() { this.iCoresSize = (Game.getProvinceData5(getProvinceID())).co.size(); } public void clearCores() { (Game.getProvinceData5(getProvinceID())).co.clear(); this.iCoresSize = 0; this.haveACore = false; } public void addCore(int iCivID) { int i; for (i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == iCivID) { if (iCivID == getCivID()) this.haveACore = true;  return; }  }  (Game.getProvinceData5(getProvinceID())).co.add(Integer.valueOf(iCivID)); this.iCoresSize = (Game.getProvinceData5(getProvinceID())).co.size(); this.haveACore = false; for (i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == getCivID()) { this.haveACore = true; updateProvinceIncome(); Game.gameThreadTurns.addCivUpdateMaxManpower(getCivID()); Game.gameThread.addCivUpdateLegacyPerMonth(getCivID()); Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID()); break; }  }  (Game.getCiv(getCivID())).civilizationCores.checkProvince(getProvinceID(), getCivID()); } public void removeCore(int iCivID) { int i; for (i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == iCivID) { (Game.getProvinceData5(getProvinceID())).co.remove(i); break; }  }  this.iCoresSize = (Game.getProvinceData5(getProvinceID())).co.size(); this.haveACore = false; for (i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == getCivID()) { this.haveACore = true; break; }  }  updateProvinceIncome(); Game.gameThreadTurns.addCivUpdateMaxManpower(getCivID()); Game.gameThread.addCivUpdateLegacyPerMonth(getCivID()); Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID()); (Game.getCiv(getCivID())).civilizationCores.checkProvince(getProvinceID(), getCivID()); } public int getCore(int id) { try { return ((Integer)(Game.getProvinceData5(getProvinceID())).co.get(id)).intValue(); } catch (Exception exception) { return 0; }  } public boolean haveACore(int iCivID) { for (int i = 0; i < this.iCoresSize; i++) { if (((Integer)(Game.getProvinceData5(getProvinceID())).co.get(i)).intValue() == iCivID) return true;  }  return false; } public final boolean addCoreCreation() { return addCoreCreation(false); } public final boolean addCoreCreation(boolean fromMulti) { if (!fromMulti) { if (this.coreCreation != null) return false;  if (isOccupied()) return false;  if (SteamMultiManager.isHost()) { M_CreateCore.provincesIDs.add(Integer.valueOf(getProvinceID())); } else { M_CreateCore.requestCommand(getProvinceID()); return true; }  }  if (!haveACore(getCivID()) && (Game.getCiv(getCivID())).fGold >= Game.getCoreCreationCost(getProvinceID())) { (Game.getCiv(getCivID())).fGold -= Game.getCoreCreationCost(getProvinceID()); this.coreCreation = new ProvinceInvest(Game.getCoreCreationTime(getProvinceID()), Game.getCoreCreationTime(getProvinceID())); Game.gameThreadTurns.addProvinceCoreCreation(getProvinceID()); (Game.getCiv(getCivID())).civilizationCores.removeProvince(getProvinceID()); return true; }  return false; } public final void addCoreCreation_Load(int daysLeft, int investTime) { if (!haveACore(getCivID())) { this.coreCreation = new ProvinceInvest(daysLeft, investTime); Game.gameThreadTurns.addProvinceCoreCreation(getProvinceID()); }  } public final void updateCoreCreation(int turns) { if (this.coreCreation != null) { this.coreCreation.daysLeft -= turns; if (this.coreCreation.daysLeft <= 0) { addCore(getCivID()); this.coreCreation = null; Game.addSimpleTask(new Game.SimpleTask("updateCivStability" + getCivID(), getCivID()) { public void update() { Game.getCiv(this.id).updateCivStability(); } }
/*      */           ); Game.gameThreadTurns.removeProvinceCoreCreation(getProvinceID()); }  }  } public final void updatePopulationGrowth() { updateIncreasePopulationOfCivID(getCivID(), (int)Math.max(1.0F, ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).POPULATION_GROWTH_PER_MONTH * getGrowthRateWithBonuses() / 100.0F)); } public final int getInfrastructure() { return Game.getProvinceData6(getProvinceID()).getInfrastructure(); } public final void setInfrastructure(int niInfrastructure) { Game.getProvinceData6(getProvinceID()).setInfrastructure(Math.max(0, niInfrastructure)); } public final void updateInfrastructureMax() { this.iInfrastructureMax = Math.min(GameValues.infrastructure.INFRASTRUCTURE_MAX_DEFAULT + (this.isCapital ? GameValues.infrastructure.INFRASTRUCTURE_MAX_CAPITAL : 0) + (int)Math.floor((getEconomyWithBonuses() / GameValues.infrastructure.INFRASTRUCTURE_MAX_PER_ECONOMY + getGrowthRateWithBonuses() / GameValues.infrastructure.INFRASTRUCTURE_MAX_PER_GROWTH_RATE)) + this.provBonuses.MaxInfrastructure + (Game.getCiv(getCivID())).civBonuses.MaxInfrastructure, GameValues.infrastructure.INFRASTRUCTURE_MAX_LVL + (Game.getCiv(getCivID())).civBonuses.MaxInfrastructure); } public boolean addDevelopInfrastructure() { return addDevelopInfrastructure(getCivID()); } public boolean addDevelopInfrastructure(int iCivID_Paying) { return addDevelopInfrastructure(iCivID_Paying, false); } public boolean addDevelopInfrastructure(int iCivID_Paying, boolean fromMulti) { if (!fromMulti) { if ((Game.getCiv(iCivID_Paying)).fGold < Game.getDevelopInfrastructureCost(getProvinceID())) return false;  if ((Game.getCiv(iCivID_Paying)).fLegacy < Game.getDevelopInfrastructureCostLegacy(getProvinceID())) return false;  if (getInfrastructure() + this.iProvinceDevelopInfrastructureSize >= this.iInfrastructureMax) return false;  if (SteamMultiManager.isHost()) { M_Infrastructure.provinceInvests.add(new M_ProvinceInvestData(getProvinceID(), iCivID_Paying)); } else { M_Infrastructure.requestCommand(getProvinceID(), iCivID_Paying); return true; }  }  if (getInfrastructure() + this.iProvinceDevelopInfrastructureSize >= this.iInfrastructureMax) { updateInfrastructureMax(); if (getInfrastructure() + this.iProvinceDevelopInfrastructureSize >= this.iInfrastructureMax) return false;  }  (Game.getCiv(iCivID_Paying)).fGold -= Game.getDevelopInfrastructureCost(getProvinceID()); (Game.getCiv(iCivID_Paying)).fLegacy -= Game.getDevelopInfrastructureCostLegacy(getProvinceID()); int investTime = Game.getDevelopInfrastructureTime(getCivID()); this.provinceDevelopInfrastructureDaysLeft.add(new ProvinceInvest(investTime, investTime)); this.iProvinceDevelopInfrastructureSize = this.provinceDevelopInfrastructureDaysLeft.size(); Game.gameThreadTurns.addProvinceDevelopInfrastructure(getProvinceID()); (Game.getCiv(iCivID_Paying)).eventsData.addDevelopedInfrastructure(1); return true; } public void addDevelopInfrastructure_Load(int daysLeft, int investTime) { this.provinceDevelopInfrastructureDaysLeft.add(new ProvinceInvest(daysLeft, investTime)); this.iProvinceDevelopInfrastructureSize = this.provinceDevelopInfrastructureDaysLeft.size(); Game.gameThreadTurns.addProvinceDevelopInfrastructure(getProvinceID()); } public boolean addDevelopInfrastructure_Free() { if (getInfrastructure() + this.iProvinceDevelopInfrastructureSize >= this.iInfrastructureMax) return false;  int investTime = Game.getDevelopInfrastructureTime(getCivID()); this.provinceDevelopInfrastructureDaysLeft.add(new ProvinceInvest(investTime, investTime)); this.iProvinceDevelopInfrastructureSize = this.provinceDevelopInfrastructureDaysLeft.size(); Game.gameThreadTurns.addProvinceDevelopInfrastructure(getProvinceID()); return true; } public void updateDevelopInfrastructure() { if (this.iProvinceDevelopInfrastructureSize > 0) { ((ProvinceInvest)this.provinceDevelopInfrastructureDaysLeft.get(0)).daysLeft--; if (((ProvinceInvest)this.provinceDevelopInfrastructureDaysLeft.get(0)).daysLeft <= 0) { this.provinceDevelopInfrastructureDaysLeft.remove(0); this.iProvinceDevelopInfrastructureSize = this.provinceDevelopInfrastructureDaysLeft.size(); setInfrastructure(Math.min(this.iInfrastructureMax, getInfrastructure() + 1)); if (this.iProvinceDevelopInfrastructureSize == 0) Game.gameThreadTurns.removeProvinceDevelopInfrastructure(getProvinceID());  updateProvinceIncome(); updateBuildingLimit(); updateInfrastructureMax(); if (Game.getProvince(this.iProvinceID).haveResearchBuilding()) Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).updateResearchPerMonth();  Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID()); }  }  }
/*      */   public final void setIsCapital(boolean nIsCapital) { setIsCapital(nIsCapital, false); }
/*      */   public final void setIsCapital(boolean nIsCapital, boolean init) { try { if (this.isCapital != nIsCapital || init) { if (nIsCapital) { this.provBonuses.LocalGrowthRate += GameValues.capital.CAPITAL_GROWTH_RATE; this.provBonuses.MonthlyIncome += GameValues.capital.CAPITAL_MONTHLY_INCOME; this.provBonuses.FortLevel += GameValues.capital.CAPITAL_FORT_LVL; } else { this.provBonuses.LocalGrowthRate -= GameValues.capital.CAPITAL_GROWTH_RATE; this.provBonuses.MonthlyIncome -= GameValues.capital.CAPITAL_MONTHLY_INCOME; this.provBonuses.FortLevel -= GameValues.capital.CAPITAL_FORT_LVL; for (int i = this.iBuildingsSize - 1; i >= 0; i--) { try { if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding())).UniqueCapitalBuilding) { BonusesManager.updateBuildingBonuses(getProvinceID(), ((ProvinceConstructedBuilding)this.buildings.get(i)).getBuilding(), ((ProvinceConstructedBuilding)this.buildings.get(i)).getBuildingID(), -1); this.buildings.remove(i); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  }  this.iBuildingsSize = this.buildings.size(); }  this.isCapital = nIsCapital; updateProvinceIncome(); updateProvinceValue(); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  }
/*      */   public final void updateDevastation() { if (isOccupied()) { setDevastation(getDevastation() + GameValues.siege.DEVASTATION_PER_MONTH_OCCUPIED); } else { setDevastation(getDevastation() + GameValues.siege.DEVASTATION_PER_MONTH_DEFAULT); }  }
/*      */   public float getDevastation() { return Game.getProvinceData2(getProvinceID()).getDevastation(); }
/* 3969 */   public final float getRevolutionaryRisk_MonhtlyChange() { return (getRevolutionaryRisk_MonhtlyChange_CivStability() + 
/* 3970 */       getRevolutionaryRisk_MonhtlyChange_WarWeariness()) * (1.0F + 
/* 3971 */       (Game.getCiv(getCivID())).civBonuses.RevolutionaryRisk / 100.0F) + 
/*      */       
/* 3973 */       getRevolutionaryRisk_MonhtlyChange_BudgetTaxation() * (1.0F + getTaxEfficiencyWithBonuses() / 100.0F); }
/*      */ 
/*      */   
/*      */   public final float getRevolutionaryRisk_MonhtlyChange_CivStability() {
/* 3977 */     if ((Game.getCiv(getCivID())).civStability_LostFrom100 > 0.0F) {
/* 3978 */       return (Game.getCiv(getCivID())).civStability_LostFrom100 * (GameValues.civStability.CS_UNREST_PER_POINT + (
/*      */         
/* 3980 */         (getReligion() != Game.getCiv(getCivID()).getReligionID()) ? GameValues.civStability.CS_UNREST_DIFFERENT_RELIGION_PER_POINT : 0.0F) + (
/* 3981 */         this.haveACore ? 0.0F : GameValues.civStability.CS_UNREST_NON_CORE_PER_POINT) * (GameValues.civStability.CS_UNREST_PERC_MIN + GameValues.civStability.CS_UNREST_PERC_GROWTH_RATE * 
/* 3982 */         getGrowthRateWithBonuses()));
/*      */     }
/*      */ 
/*      */     
/* 3986 */     return 0.0F;
/*      */   }
/*      */   
/*      */   public final float getRevolutionaryRisk_MonhtlyChange_WarWeariness() {
/* 3990 */     return (Game.getCiv(getCivID()).getWarWeariness() > 0.0F) ? (Game.getCiv(getCivID()).getWarWeariness() * (GameValues.warWeariness.WW_UNREST_PER_POINT + (
/*      */ 
/*      */       
/* 3993 */       (getReligion() != Game.getCiv(getCivID()).getReligionID()) ? GameValues.warWeariness.WW_UNREST_DIFFERENT_RELIGION_PER_POINT : 0.0F) + (
/* 3994 */       this.haveACore ? 0.0F : GameValues.warWeariness.WW_UNREST_NON_CORE_PER_POINT)) * (GameValues.warWeariness.WW_UNREST_PERC_MIN + GameValues.warWeariness.WW_UNREST_PERC_GROWTH_RATE * 
/* 3995 */       getGrowthRateWithBonuses())) : 
/*      */       
/* 3997 */       0.0F;
/*      */   }
/*      */   
/*      */   public final float getRevolutionaryRisk_MonhtlyChange_BudgetTaxation() {
/* 4001 */     return GameValues.budget.TAXATION_LEVEL_UNREST_PER_MONTH[Game.getCiv(getCivID()).getTaxationLevel()];
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final int atomicBombDropped() {
/* 4007 */     int nPopBefore = getPopulationTotal();
/*      */     
/*      */     try {
/* 4010 */       float populationCasualtiesPerc = Game.getAtomicBombCasualties(getProvinceID());
/*      */       
/* 4012 */       if (populationCasualtiesPerc > 0.0F) {
/* 4013 */         for (int k = getPopulationSize() - 1; k >= 0; k--) {
/* 4014 */           setPopulationOfCivID(getPopulationCivID(k), (int)(getPopulationID(k) - Math.floor((populationCasualtiesPerc * getPopulationID(k)))));
/*      */         }
/*      */       }
/*      */       
/* 4018 */       setEconomy(getEconomy() - getEconomy() * Math.max(0.01F, GameValues.atomic.ATOMIC_BOMB_ECONOMY));
/*      */       
/* 4020 */       for (int i = this.iArmiesSize - 1; i >= 0; i--) {
/* 4021 */         for (int j = (getArmy(i)).iArmyRegimentSize - 1; j >= 0; j--) {
/* 4022 */           ((ArmyRegiment)(getArmy(i)).lArmyRegiment.get(j)).num = Math.max(0, (int)(((ArmyRegiment)(getArmy(i)).lArmyRegiment.get(j)).num - ((ArmyRegiment)(getArmy(i)).lArmyRegiment.get(j)).num * GameValues.atomic.ATOMIC_BOMB_ARMY));
/*      */         }
/*      */         
/* 4025 */         getArmy(i).updateArmy(true);
/*      */       } 
/*      */       
/* 4028 */       setDevastation(getDevastation() + GameValues.atomic.ATOMIC_BOMB_DEVASTATION);
/*      */       
/* 4030 */       updateProvinceIncome();
/* 4031 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(getCivID());
/* 4032 */     } catch (Exception ex) {
/* 4033 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 4036 */     return nPopBefore - getPopulationTotal();
/*      */   }
/*      */   
/*      */   public int getFortLevel() {
/* 4040 */     return this.provBonuses.FortLevel;
/*      */   }
/*      */   
/*      */   public int getFortDefense() {
/* 4044 */     return 
/*      */ 
/*      */ 
/*      */       
/* 4048 */       (int)((GameValues.siege.SIEGE_FORT_DEFENSE_DEFAULT + GameValues.siege.SIEGE_FORT_DEFENSE_PER_FORT_LVL * this.provBonuses.FortLevel + GameValues.siege.SIEGE_FORT_DEFENSE_PER_GROWTH_RATE_LVL * getGrowthRateWithBonuses() + this.provBonuses.FortDefense + GameValues.siege.SIEGE_FORT_DEFENSE_PER_MANPOWER_LVL * Game.getProvinceData3(getProvinceID()).getManpower()) * ((Game.getProvinceData(this.iProvinceID).getOccupiedByCivID() < 0) ? GameValues.rebels.REBELS_FORT_DEFENSE : 1.0F));
/*      */   }
/*      */   
/*      */   public int getFortDefense_Manpower() {
/* 4052 */     return (int)(GameValues.siege.SIEGE_FORT_DEFENSE_PER_MANPOWER_LVL * Game.getProvinceData3(getProvinceID()).getManpower());
/*      */   }
/*      */   
/*      */   public float getSiegeProgress() {
/* 4056 */     return Math.min(1.0F, Game.getProvinceData4(getProvinceID()).getSiegeProgress() / getFortDefense());
/*      */   }
/*      */   
/*      */   public final void retakeOccupiedProvince_Multi(List<Integer> neighProvinces) {
/* 4060 */     String warKey = WarManager.getWarKey(getCivID(), Game.getProvinceData(getProvinceID()).getOccupiedByCivID());
/*      */     
/* 4062 */     Game.getCiv(getCivID()).updateTotalProvincesValue();
/*      */     
/* 4064 */     boolean notifyPlayer = false;
/* 4065 */     boolean notifyPlayerPositive = false;
/*      */ 
/*      */     
/* 4068 */     if (warKey != null) {
/*      */       try {
/* 4070 */         float fWarScore = getWarScore();
/* 4071 */         fWarScore = ((War)WarManager.lWars.get(warKey)).addWarScore_ValueToAdd_Province(fWarScore, Game.getProvinceData(getProvinceID()).getOccupiedByCivID(), getCivID(), getProvinceID());
/*      */         
/* 4073 */         if (((War)WarManager.lWars.get(warKey)).isAggressor(Game.getProvinceData(getProvinceID()).getOccupiedByCivID())) {
/* 4074 */           ((War)WarManager.lWars.get(warKey)).addWarScore_Just(-fWarScore);
/* 4075 */           ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces -= fWarScore;
/*      */         } else {
/*      */           
/* 4078 */           ((War)WarManager.lWars.get(warKey)).addWarScore_Just(fWarScore);
/* 4079 */           ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces += fWarScore;
/*      */         } 
/*      */         
/* 4082 */         ((War)WarManager.lWars.get(warKey)).lastFight_TurnID = Game_Calendar.TURN_ID;
/*      */         
/* 4084 */         if (((War)WarManager.lWars.get(warKey)).isAggressor(Game.player.iCivID) || ((War)WarManager.lWars.get(warKey)).isDefender(Game.player.iCivID)) {
/* 4085 */           notifyPlayer = true;
/* 4086 */           notifyPlayerPositive = (getCivID() == Game.player.iCivID);
/*      */         }
/*      */       
/* 4089 */       } catch (Exception ex) {
/* 4090 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 4095 */     if (Game.getProvinceData(getProvinceID()).getOccupiedByCivID() < 0) {
/* 4096 */       Game.revolutionManager.removeOccupiedProvince(getProvinceID());
/*      */       
/* 4098 */       for (int j = 0; j < Game.getProvince(getProvinceID()).getArmySize(); j++) {
/* 4099 */         if ((Game.getProvince(getProvinceID()).getArmy(j)).civID == Game.player.iCivID) {
/* 4100 */           notifyPlayer = true;
/* 4101 */           notifyPlayerPositive = true;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/* 4107 */     resetSiegeData();
/* 4108 */     Game.getProvinceData(getProvinceID()).setOccupiedByCivID(getProvinceID(), 0);
/*      */     
/* 4110 */     for (int i = 0; i < neighProvinces.size(); i++) {
/* 4111 */       warKey = WarManager.getWarKey(getCivID(), Game.getProvinceData(((Integer)neighProvinces.get(i)).intValue()).getOccupiedByCivID());
/*      */       
/* 4113 */       if (warKey != null) {
/*      */         try {
/* 4115 */           float fWarScore = getWarScore(((Integer)neighProvinces.get(i)).intValue());
/* 4116 */           fWarScore = ((War)WarManager.lWars.get(warKey)).addWarScore_ValueToAdd_Province(fWarScore, Game.getProvinceData(((Integer)neighProvinces.get(i)).intValue()).getOccupiedByCivID(), getCivID(), getProvinceID());
/*      */           
/* 4118 */           if (((War)WarManager.lWars.get(warKey)).isAggressor(Game.getProvinceData(((Integer)neighProvinces.get(i)).intValue()).getOccupiedByCivID())) {
/* 4119 */             ((War)WarManager.lWars.get(warKey)).addWarScore_Just(-fWarScore);
/* 4120 */             ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces -= fWarScore;
/*      */           } else {
/*      */             
/* 4123 */             ((War)WarManager.lWars.get(warKey)).addWarScore_Just(fWarScore);
/* 4124 */             ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces += fWarScore;
/*      */           } 
/* 4126 */         } catch (Exception ex) {
/* 4127 */           CFG.exceptionStack(ex);
/*      */         } 
/*      */       }
/*      */       
/* 4131 */       Game.getProvinceData(((Integer)neighProvinces.get(i)).intValue()).setOccupiedByCivID(getProvinceID(), 0);
/*      */       
/* 4133 */       if (Game.getProvinceData4(((Integer)neighProvinces.get(i)).intValue()).isUnderSiege()) {
/* 4134 */         Game.getProvince(((Integer)neighProvinces.get(i)).intValue()).resetSiegeData();
/* 4135 */         SiegeManager.removeProvinceSiege(((Integer)neighProvinces.get(i)).intValue());
/*      */       } 
/*      */       
/* 4138 */       Game.getProvince(((Integer)neighProvinces.get(i)).intValue()).invasionMoveArmies();
/*      */     } 
/*      */     
/* 4141 */     if (notifyPlayer) {
/* 4142 */       invasionMoveArmies();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void retakeOccupiedProvince() {
/* 4147 */     String warKey = WarManager.getWarKey(getCivID(), Game.getProvinceData(getProvinceID()).getOccupiedByCivID());
/*      */     
/* 4149 */     Game.getCiv(getCivID()).updateTotalProvincesValue();
/*      */     
/* 4151 */     boolean notifyPlayer = false;
/* 4152 */     boolean notifyPlayerPositive = false;
/*      */     
/* 4154 */     List<Integer> neighProvinces = new ArrayList<>();
/*      */     
/* 4156 */     if (warKey != null) {
/*      */       try {
/* 4158 */         float fWarScore = getWarScore();
/* 4159 */         fWarScore = ((War)WarManager.lWars.get(warKey)).addWarScore_ValueToAdd_Province(fWarScore, Game.getProvinceData(getProvinceID()).getOccupiedByCivID(), getCivID(), getProvinceID());
/*      */         
/* 4161 */         if (((War)WarManager.lWars.get(warKey)).isAggressor(Game.getProvinceData(getProvinceID()).getOccupiedByCivID())) {
/* 4162 */           ((War)WarManager.lWars.get(warKey)).addWarScore_Just(-fWarScore);
/* 4163 */           ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces -= fWarScore;
/*      */         } else {
/*      */           
/* 4166 */           ((War)WarManager.lWars.get(warKey)).addWarScore_Just(fWarScore);
/* 4167 */           ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces += fWarScore;
/*      */         } 
/*      */         
/* 4170 */         ((War)WarManager.lWars.get(warKey)).lastFight_TurnID = Game_Calendar.TURN_ID;
/*      */         
/* 4172 */         if (((War)WarManager.lWars.get(warKey)).isAggressor(Game.player.iCivID) || ((War)WarManager.lWars.get(warKey)).isDefender(Game.player.iCivID)) {
/* 4173 */           notifyPlayer = true;
/* 4174 */           notifyPlayerPositive = (getCivID() == Game.player.iCivID);
/*      */         }
/*      */       
/* 4177 */       } catch (Exception ex) {
/* 4178 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 4183 */     if (Game.getProvinceData(getProvinceID()).getOccupiedByCivID() < 0) {
/* 4184 */       Game.revolutionManager.removeOccupiedProvince(getProvinceID());
/*      */       
/* 4186 */       for (int i = 0; i < Game.getProvince(getProvinceID()).getArmySize(); i++) {
/* 4187 */         if ((Game.getProvince(getProvinceID()).getArmy(i)).civID == Game.player.iCivID) {
/* 4188 */           notifyPlayer = true;
/* 4189 */           notifyPlayerPositive = true;
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/* 4195 */     resetSiegeData();
/* 4196 */     Game.getProvinceData(getProvinceID()).setOccupiedByCivID(getProvinceID(), 0);
/*      */     
/*      */     try {
/* 4199 */       if (notifyPlayer) {
/* 4200 */         Game.player.addNotification(new Notification(Notification.Notification_Type.SIEGE, (notifyPlayerPositive ? Game.lang.get("SiegeWon") : Game.lang.get("SiegeLost")) + ": " + getProvinceName(), Images.siege, Game_Calendar.TURN_ID, 
/* 4201 */               notifyPlayerPositive ? Notification.Notification_BG.GREEN : Notification.Notification_BG.RED, getProvinceID())
/*      */             {
/*      */               public void onAction() {
/* 4204 */                 Game.mapCoords.centerToProvinceID(this.id);
/*      */               }
/*      */             });
/*      */       }
/*      */       
/* 4209 */       for (int i = 0; i < getNeighboringProvincesSize(); i++) {
/* 4210 */         if (Game.getProvince(getNeighboringProvinces(i)).getFortLevel() == 0 && Game.getProvince(getNeighboringProvinces(i)).getCivID() == getCivID() && Game.getProvince(getNeighboringProvinces(i)).isOccupied()) {
/* 4211 */           warKey = WarManager.getWarKey(getCivID(), Game.getProvinceData(getNeighboringProvinces(i)).getOccupiedByCivID());
/*      */           
/* 4213 */           if (warKey != null) {
/*      */             try {
/* 4215 */               float fWarScore = getWarScore(getNeighboringProvinces(i));
/* 4216 */               fWarScore = ((War)WarManager.lWars.get(warKey)).addWarScore_ValueToAdd_Province(fWarScore, Game.getProvinceData(getNeighboringProvinces(i)).getOccupiedByCivID(), getCivID(), getProvinceID());
/*      */               
/* 4218 */               if (((War)WarManager.lWars.get(warKey)).isAggressor(Game.getProvinceData(getNeighboringProvinces(i)).getOccupiedByCivID())) {
/* 4219 */                 ((War)WarManager.lWars.get(warKey)).addWarScore_Just(-fWarScore);
/* 4220 */                 ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces -= fWarScore;
/*      */               } else {
/*      */                 
/* 4223 */                 ((War)WarManager.lWars.get(warKey)).addWarScore_Just(fWarScore);
/* 4224 */                 ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces += fWarScore;
/*      */               } 
/* 4226 */             } catch (Exception ex) {
/* 4227 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */           }
/*      */           
/* 4231 */           neighProvinces.add(Integer.valueOf(getNeighboringProvinces(i)));
/*      */           
/* 4233 */           Game.getProvinceData(getNeighboringProvinces(i)).setOccupiedByCivID(getProvinceID(), 0);
/*      */           
/* 4235 */           if (Game.getProvinceData4(getNeighboringProvinces(i)).isUnderSiege()) {
/* 4236 */             Game.getProvince(getNeighboringProvinces(i)).resetSiegeData();
/* 4237 */             SiegeManager.removeProvinceSiege(getNeighboringProvinces(i));
/*      */           } 
/*      */           
/* 4240 */           Game.getProvince(getNeighboringProvinces(i)).invasionMoveArmies();
/*      */         } 
/*      */       } 
/* 4243 */     } catch (Exception ex) {
/* 4244 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 4247 */     M_OccupyRetake.serializeCommand(getProvinceID(), neighProvinces);
/*      */     
/* 4249 */     if (notifyPlayer) {
/* 4250 */       invasionMoveArmies();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void retakeOccupiedProvince_Peace() {
/* 4255 */     resetSiegeData();
/* 4256 */     Game.getProvinceData(getProvinceID()).setOccupiedByCivID(getProvinceID(), 0);
/*      */   }
/*      */   
/*      */   public final void occupyProvince_Multi(int bestCivID, List<Integer> neighProvinces) {
/* 4260 */     Game.getProvinceData4(getProvinceID()).setIsUnderSiege_Just(false);
/* 4261 */     SiegeManager.removeProvinceSiege(getProvinceID());
/*      */     
/* 4263 */     resetSiegeData();
/*      */     
/* 4265 */     boolean notifyPlayer = false;
/* 4266 */     boolean notifyPlayerPositive = false;
/*      */     
/* 4268 */     if (getCivID() == Game.player.iCivID) {
/* 4269 */       notifyPlayer = true;
/* 4270 */       notifyPlayerPositive = false;
/*      */     } 
/*      */     
/* 4273 */     if (bestCivID != 0) {
/* 4274 */       Game.getCiv(getCivID()).updateTotalProvincesValue();
/*      */       
/* 4276 */       setOccupiedByCivID(bestCivID);
/*      */       
/* 4278 */       if (bestCivID < 0) {
/* 4279 */         Game.revolutionManager.addOccupiedProvince(getProvinceID());
/*      */       }
/* 4281 */       else if (bestCivID > 0) {
/* 4282 */         lootProvince(bestCivID);
/* 4283 */         occupyProvince_DecreaseGrowthRate();
/* 4284 */         EventsManager.runEvents_Siege(bestCivID, getProvinceID());
/*      */       } 
/*      */       
/* 4287 */       if (notifyPlayer) {
/* 4288 */         Game.player.addNotification(new Notification(Notification.Notification_Type.SIEGE, (notifyPlayerPositive ? Game.lang.get("SiegeWon") : Game.lang.get("SiegeLost")) + ": " + getProvinceName(), Images.siege, Game_Calendar.TURN_ID, 
/* 4289 */               notifyPlayerPositive ? Notification.Notification_BG.GREEN : Notification.Notification_BG.RED, getProvinceID())
/*      */             {
/*      */               public void onAction() {
/* 4292 */                 Game.mapCoords.centerToProvinceID(this.id);
/*      */               }
/*      */             });
/*      */       }
/*      */       
/* 4297 */       for (int i = 0; i < neighProvinces.size(); i++) {
/* 4298 */         Game.getProvince(((Integer)neighProvinces.get(i)).intValue()).setOccupiedByCivID(bestCivID);
/*      */ 
/*      */         
/* 4301 */         if (bestCivID < 0) {
/* 4302 */           Game.revolutionManager.addOccupiedProvince(((Integer)neighProvinces.get(i)).intValue());
/*      */         }
/*      */         
/* 4305 */         if (Game.getProvinceData4(((Integer)neighProvinces.get(i)).intValue()).isUnderSiege()) {
/* 4306 */           SiegeManager.removeProvinceSiege(((Integer)neighProvinces.get(i)).intValue());
/* 4307 */           Game.getProvince(((Integer)neighProvinces.get(i)).intValue()).resetSiegeData();
/* 4308 */           Game.getProvince(((Integer)neighProvinces.get(i)).intValue()).lootProvince(bestCivID);
/*      */           
/* 4310 */           Game.getProvince(((Integer)neighProvinces.get(i)).intValue()).invasionMoveArmies();
/*      */         } 
/*      */       } 
/*      */       
/* 4314 */       if (notifyPlayer) {
/* 4315 */         invasionMoveArmies();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void occupyProvince() {
/* 4321 */     resetSiegeData();
/*      */     
/* 4323 */     int bestCivID = 0;
/* 4324 */     int bestArmy = 0;
/*      */     
/* 4326 */     boolean notifyPlayer = false;
/* 4327 */     boolean notifyPlayerPositive = false;
/*      */     
/* 4329 */     if (getCivID() == Game.player.iCivID) {
/* 4330 */       notifyPlayer = true;
/* 4331 */       notifyPlayerPositive = false;
/*      */     } 
/*      */     
/* 4334 */     for (int i = 0; i < getArmySize(); i++) {
/* 4335 */       if (DiplomacyManager.isAtWar(getCivID(), (getArmy(i)).civID)) {
/* 4336 */         if ((getArmy(i)).civID == Game.player.iCivID) {
/* 4337 */           notifyPlayer = true;
/* 4338 */           notifyPlayerPositive = true;
/*      */         } 
/*      */         
/* 4341 */         if ((getArmy(i)).iArmy > bestArmy) {
/* 4342 */           bestCivID = (getArmy(i)).civID;
/* 4343 */           bestArmy = (getArmy(i)).iArmy;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 4348 */     if (bestCivID != 0) {
/* 4349 */       List<Integer> neighProvinces = new ArrayList<>();
/*      */       
/* 4351 */       Game.getCiv(getCivID()).updateTotalProvincesValue();
/*      */       
/* 4353 */       setOccupiedByCivID(bestCivID);
/*      */ 
/*      */       
/*      */       try {
/* 4357 */         if (bestCivID < 0) {
/* 4358 */           Game.revolutionManager.addOccupiedProvince(getProvinceID());
/*      */         }
/* 4360 */         else if (bestCivID > 0) {
/* 4361 */           lootProvince(bestCivID);
/* 4362 */           occupyProvince_DecreaseGrowthRate();
/* 4363 */           EventsManager.runEvents_Siege(bestCivID, getProvinceID());
/*      */         } 
/*      */         
/* 4366 */         if (notifyPlayer) {
/* 4367 */           Game.player.addNotification(new Notification(Notification.Notification_Type.SIEGE, (notifyPlayerPositive ? Game.lang.get("SiegeWon") : Game.lang.get("SiegeLost")) + ": " + getProvinceName(), Images.siege, Game_Calendar.TURN_ID, 
/* 4368 */                 notifyPlayerPositive ? Notification.Notification_BG.GREEN : Notification.Notification_BG.RED, getProvinceID())
/*      */               {
/*      */                 public void onAction() {
/* 4371 */                   Game.mapCoords.centerToProvinceID(this.id);
/*      */                 }
/*      */               });
/*      */         }
/*      */         
/* 4376 */         if (bestCivID >= 0 || GameValues.rebels.REBELS_OCCUPY_NEIGHBORING_PROVINCES) {
/* 4377 */           for (int j = 0; j < getNeighboringProvincesSize(); j++) {
/* 4378 */             if (Game.getProvince(getNeighboringProvinces(j)).getFortLevel() == 0 && Game.getProvince(getNeighboringProvinces(j)).getCivID() == getCivID()) {
/* 4379 */               if (Game.getProvinceData(getNeighboringProvinces(j)).getOccupiedByCivID() > 0) {
/* 4380 */                 if (DiplomacyManager.isAtWar(bestCivID, Game.getProvinceData(getNeighboringProvinces(j)).getOccupiedByCivID())) {
/* 4381 */                   Game.getProvince(getNeighboringProvinces(j)).setOccupiedByCivID(bestCivID);
/* 4382 */                   neighProvinces.add(Integer.valueOf(getNeighboringProvinces(j)));
/*      */ 
/*      */                   
/* 4385 */                   if (bestCivID < 0) {
/* 4386 */                     Game.revolutionManager.addOccupiedProvince(getNeighboringProvinces(j));
/*      */                   }
/*      */                   
/* 4389 */                   if (Game.getProvinceData4(getNeighboringProvinces(j)).isUnderSiege()) {
/* 4390 */                     SiegeManager.removeProvinceSiege(getNeighboringProvinces(j));
/* 4391 */                     Game.getProvince(getNeighboringProvinces(j)).resetSiegeData();
/* 4392 */                     Game.getProvince(getNeighboringProvinces(j)).lootProvince(bestCivID);
/*      */                     
/* 4394 */                     Game.getProvince(getNeighboringProvinces(j)).invasionMoveArmies();
/*      */                   } 
/*      */                 } 
/*      */               } else {
/*      */                 
/* 4399 */                 Game.getProvince(getNeighboringProvinces(j)).setOccupiedByCivID(bestCivID);
/* 4400 */                 neighProvinces.add(Integer.valueOf(getNeighboringProvinces(j)));
/*      */ 
/*      */                 
/* 4403 */                 if (bestCivID < 0) {
/* 4404 */                   Game.revolutionManager.addOccupiedProvince(getNeighboringProvinces(j));
/*      */                 }
/*      */                 
/* 4407 */                 if (Game.getProvinceData4(getNeighboringProvinces(j)).isUnderSiege()) {
/* 4408 */                   SiegeManager.removeProvinceSiege(getNeighboringProvinces(j));
/* 4409 */                   Game.getProvince(getNeighboringProvinces(j)).resetSiegeData();
/* 4410 */                   Game.getProvince(getNeighboringProvinces(j)).lootProvince(bestCivID);
/*      */                   
/* 4412 */                   Game.getProvince(getNeighboringProvinces(j)).invasionMoveArmies();
/*      */                 } 
/*      */               } 
/*      */             }
/*      */           } 
/*      */         }
/*      */         
/* 4419 */         if (notifyPlayer) {
/* 4420 */           invasionMoveArmies();
/*      */         }
/* 4422 */       } catch (Exception ex) {
/* 4423 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */       
/* 4426 */       M_Occupy.serializeCommand(getProvinceID(), bestCivID, neighProvinces);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void invasionMoveArmies() {
/* 4431 */     for (int i = getArmySize() - 1; i >= 0; i--) {
/* 4432 */       if ((getArmy(i)).civID == Game.player.iCivID && 
/* 4433 */         !(getArmy(i)).inMovement && !(getArmy(i)).inRetreat && !(getArmy(i)).inBattle) {
/* 4434 */         Game.player.playerData.invasion.moveInvasion((getArmy(i)).key);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getWarScore() {
/* 4441 */     return getWarScore(getProvinceID());
/*      */   }
/*      */   
/*      */   public final float getWarScore(int iProvinceID) {
/* 4445 */     return (Game.getProvince(iProvinceID)).fProvinceValue / (Game.getCiv(getCivID())).fTotalProvincesValue * 100.0F;
/*      */   }
/*      */   
/*      */   public final void setOccupiedByCivID(int nOccupiedByCivID) {
/* 4449 */     Game.getProvinceData(getProvinceID()).setOccupiedByCivID(getProvinceID(), nOccupiedByCivID);
/*      */     
/* 4451 */     String warKey = WarManager.getWarKey(getCivID(), nOccupiedByCivID);
/*      */     
/* 4453 */     if (warKey != null) {
/*      */       try {
/* 4455 */         float fWarScore = getWarScore();
/* 4456 */         fWarScore = ((War)WarManager.lWars.get(warKey)).addWarScore_ValueToAdd_Province(fWarScore, nOccupiedByCivID, getCivID(), getProvinceID());
/*      */         
/* 4458 */         if (((War)WarManager.lWars.get(warKey)).isAggressor(nOccupiedByCivID)) {
/* 4459 */           ((War)WarManager.lWars.get(warKey)).addWarScore_Just(fWarScore);
/* 4460 */           ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces += fWarScore;
/*      */         } else {
/*      */           
/* 4463 */           ((War)WarManager.lWars.get(warKey)).addWarScore_Just(-fWarScore);
/* 4464 */           ((War)WarManager.lWars.get(warKey)).warScoreFromOccupiedProvinces -= fWarScore;
/*      */         } 
/*      */         
/* 4467 */         ((War)WarManager.lWars.get(warKey)).lastFight_TurnID = Game_Calendar.TURN_ID;
/*      */         
/* 4469 */         Game.getCiv(getCivID()).updateWarWeariness(fWarScore * GameValues.war.WAR_WAR_WEARINESS_OCCUPIED_PROVINCE);
/* 4470 */       } catch (Exception ex) {
/* 4471 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public final void resetSiegeData() {
/* 4477 */     Game.getProvinceData4(getProvinceID()).setSiegeProgress(0.0F);
/* 4478 */     Game.getProvinceData4(getProvinceID()).setIsUnderSiege(getProvinceID(), false);
/*      */   }
/*      */   
/*      */   public final void updateIsUnderSiege() {
/* 4482 */     if (Game.getProvinceData4(getProvinceID()).isUnderSiege()) {
/* 4483 */       if (isOccupied()) {
/* 4484 */         for (int i = 0; i < this.iArmiesSize; i++) {
/* 4485 */           if (!(getArmy(i)).inMovement && !(getArmy(i)).inRetreat && 
/* 4486 */             DiplomacyManager.isAtWar(Game.getProvinceData(getProvinceID()).getOccupiedByCivID(), (getArmy(i)).civID)) {
/*      */             return;
/*      */           }
/*      */         }
/*      */       
/*      */       } else {
/*      */         
/* 4493 */         for (int i = 0; i < this.iArmiesSize; i++) {
/* 4494 */           if (!(getArmy(i)).inMovement && !(getArmy(i)).inRetreat && 
/* 4495 */             DiplomacyManager.isAtWar(getCivID(), (getArmy(i)).civID)) {
/*      */             return;
/*      */           }
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 4502 */       resetSiegeData();
/* 4503 */       SiegeManager.removeProvinceSiege(getProvinceID());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void occupyProvince_DecreaseGrowthRate() {}
/*      */ 
/*      */ 
/*      */   
/*      */   public final void lootProvince(int nCivID) {
/* 4514 */     if (nCivID < 0) {
/*      */       return;
/*      */     }
/*      */     
/* 4518 */     (Game.getCiv(nCivID)).fGold += Game.getLootValue(getProvinceID());
/* 4519 */     setLoot(0.0F);
/*      */     
/* 4521 */     setDevastation(getDevastation() + Game.getDevastationOccupiedProvince(nCivID));
/*      */   }
/*      */   
/*      */   public final void updateLoot() {
/* 4525 */     if (!isOccupied()) {
/* 4526 */       setLoot(getLoot() + GameValues.siege.LOOT_PROVINCE_RECOVERY_PER_MONTH);
/*      */     }
/*      */   }
/*      */   
/*      */   public float getLoot() {
/* 4531 */     return Game.getProvinceData2(getProvinceID()).getLoot();
/*      */   }
/*      */   
/*      */   public void setLoot(float fLoot) {
/* 4535 */     Game.getProvinceData2(getProvinceID()).setLoot(Math.max(0.0F, Math.min(fLoot, 1.0F)));
/*      */   }
/*      */   
/*      */   public final void checkForBattle() {
/* 4539 */     checkForBattle(false);
/*      */   }
/*      */   
/*      */   public final void checkForBattle(boolean fromMulti) {
/*      */     try {
/* 4544 */       if (getArmySize() > 1) {
/* 4545 */         for (int i = 0; i < getArmySize() - 1; i++) {
/* 4546 */           if (!(getArmy(i)).inRetreat && !(getArmy(getArmySize() - 1)).inRetreat && DiplomacyManager.isAtWar((getArmy(getArmySize() - 1)).civID, (getArmy(i)).civID)) {
/* 4547 */             if ((getArmy(i)).inBattle && !(getArmy(getArmySize() - 1)).inBattle) {
/* 4548 */               Game.battleManager.joinBattle(getProvinceID(), getArmy(getArmySize() - 1), (getArmy(i)).civID); break;
/*      */             } 
/* 4550 */             if (!(getArmy(i)).inBattle && (getArmy(getArmySize() - 1)).inBattle) {
/* 4551 */               Game.battleManager.joinBattle(getProvinceID(), getArmy(i), (getArmy(getArmySize() - 1)).civID);
/*      */               break;
/*      */             } 
/* 4554 */             if (!SteamMultiManager.isHost()) {
/*      */               return;
/*      */             }
/*      */             
/* 4558 */             startBattle();
/*      */ 
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/*      */       }
/* 4565 */     } catch (Exception ex) {
/* 4566 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void startBattle() {
/* 4571 */     startBattle(false, null);
/*      */   }
/*      */   
/*      */   public final void startBattle(boolean fromMulti, M_BattleStart.BattleStarted battleStarted) {
/*      */     try {
/* 4576 */       List<ArmyDivision> tAttackingDiv = new ArrayList<>();
/* 4577 */       List<ArmyDivision> tDefendingDiv = new ArrayList<>();
/*      */       int i;
/* 4579 */       for (i = 0; i < getArmySize(); i++) {
/* 4580 */         (getArmy(i)).addedToBattle = false;
/*      */       }
/*      */       
/* 4583 */       i = 0;
/*      */       
/* 4585 */       boolean rebels = false;
/*      */       
/* 4587 */       for (; i < getArmySize() - 1; i++) {
/* 4588 */         for (int j = i + 1; j < getArmySize(); j++) {
/* 4589 */           if (!(getArmy(i)).inRetreat && !(getArmy(j)).inRetreat && !(getArmy(i)).inBattle && !(getArmy(j)).inBattle && 
/* 4590 */             DiplomacyManager.isAtWar((getArmy(i)).civID, (getArmy(j)).civID)) {
/* 4591 */             String tKey = (Game.getCiv((getArmy(i)).civID)).diplomacy.getWarKey((getArmy(i)).civID, (getArmy(j)).civID);
/*      */             
/* 4593 */             if (tKey == null) {
/* 4594 */               tKey = WarManager.getWarKey((getArmy(i)).civID, (getArmy(j)).civID);
/*      */             }
/*      */             
/* 4597 */             if (tKey != null && WarManager.lWars.containsKey(tKey)) {
/* 4598 */               if (((War)WarManager.lWars.get(tKey)).isAggressor((getArmy(i)).civID)) {
/* 4599 */                 tAttackingDiv.add(getArmy(i));
/* 4600 */                 tDefendingDiv.add(getArmy(j));
/*      */                 
/* 4602 */                 (getArmy(i)).addedToBattle = true;
/* 4603 */                 (getArmy(j)).addedToBattle = true;
/*      */                 
/*      */                 break;
/*      */               } 
/* 4607 */               if (((War)WarManager.lWars.get(tKey)).isAggressor((getArmy(j)).civID)) {
/* 4608 */                 tAttackingDiv.add(getArmy(j));
/* 4609 */                 tDefendingDiv.add(getArmy(i));
/*      */                 
/* 4611 */                 (getArmy(i)).addedToBattle = true;
/* 4612 */                 (getArmy(j)).addedToBattle = true;
/*      */ 
/*      */ 
/*      */                 
/*      */                 break;
/*      */               } 
/* 4618 */             } else if (((getArmy(i)).civID < 0 || (getArmy(j)).civID < 0) && (getArmy(i)).civID != (getArmy(j)).civID) {
/* 4619 */               rebels = true;
/*      */               
/* 4621 */               if ((getArmy(i)).civID < 0) {
/* 4622 */                 tAttackingDiv.add(getArmy(j));
/* 4623 */                 tDefendingDiv.add(getArmy(i));
/*      */                 
/* 4625 */                 (getArmy(i)).addedToBattle = true;
/* 4626 */                 (getArmy(j)).addedToBattle = true;
/*      */                 
/*      */                 break;
/*      */               } 
/*      */               
/* 4631 */               tAttackingDiv.add(getArmy(i));
/* 4632 */               tDefendingDiv.add(getArmy(j));
/*      */               
/* 4634 */               (getArmy(i)).addedToBattle = true;
/* 4635 */               (getArmy(j)).addedToBattle = true;
/*      */ 
/*      */               
/*      */               break;
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 4644 */         if (tAttackingDiv.size() > 0) {
/*      */           break;
/*      */         }
/*      */       } 
/*      */       
/* 4649 */       if (tAttackingDiv.size() > 0 && tDefendingDiv.size() > 0) {
/* 4650 */         i++;
/*      */         
/* 4652 */         if (rebels) {
/* 4653 */           for (; i < getArmySize(); i++) {
/* 4654 */             if (!(getArmy(i)).inRetreat && !(getArmy(i)).inBattle && !(getArmy(i)).addedToBattle) {
/* 4655 */               if ((getArmy(i)).civID < 0) {
/* 4656 */                 tDefendingDiv.add(getArmy(i));
/*      */               } else {
/*      */                 
/* 4659 */                 tAttackingDiv.add(getArmy(i));
/*      */               } 
/*      */             }
/*      */           } 
/*      */         } else {
/*      */           
/* 4665 */           for (; i < getArmySize(); i++) {
/* 4666 */             if (!(getArmy(i)).inRetreat && !(getArmy(i)).inBattle && !(getArmy(i)).addedToBattle) {
/* 4667 */               if (DiplomacyManager.isAtWar((getArmy(i)).civID, ((ArmyDivision)tAttackingDiv.get(0)).civID)) {
/* 4668 */                 tDefendingDiv.add(getArmy(i));
/*      */               }
/* 4670 */               else if (DiplomacyManager.isAtWar((getArmy(i)).civID, ((ArmyDivision)tDefendingDiv.get(0)).civID)) {
/* 4671 */                 tAttackingDiv.add(getArmy(i));
/*      */               } 
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/* 4677 */         if (!SteamMultiManager.isHost()) {
/* 4678 */           if (battleStarted != null) {
/*      */             
/* 4680 */             int attackingSize = tAttackingDiv.size();
/* 4681 */             int defendingSize = tDefendingDiv.size();
/*      */             int j;
/* 4683 */             for (j = 0; j < battleStarted.armiesAttacking.size(); j++) {
/* 4684 */               boolean found = false;
/*      */               int k;
/* 4686 */               for (k = 0; k < attackingSize; k++) {
/* 4687 */                 if (((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).civID == ((ArmyDivision)tAttackingDiv.get(k)).civID && ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).key.equals(((ArmyDivision)tAttackingDiv.get(k)).key)) {
/* 4688 */                   found = true;
/*      */                   
/*      */                   break;
/*      */                 } 
/*      */               } 
/* 4693 */               if (!found) {
/* 4694 */                 CFG.LOG("Province, startBattle: ARMY NOT FOUND ATT: " + ((((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).civID > 0) ? Game.getCiv(((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).civID).getCivName() : ("CivID: " + ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).civID)) + ", key: " + ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).key);
/*      */                 
/* 4696 */                 for (k = 0; k < defendingSize; k++) {
/* 4697 */                   if (((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).civID == ((ArmyDivision)tDefendingDiv.get(k)).civID && ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).key.equals(((ArmyDivision)tDefendingDiv.get(k)).key)) {
/* 4698 */                     found = true;
/*      */                     
/*      */                     break;
/*      */                   } 
/*      */                 } 
/* 4703 */                 if (found) {
/* 4704 */                   CFG.LOG("Province, startBattle: ARMY ATT FOUND ON THE OPPOSITE SIDE: " + ((((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).civID > 0) ? Game.getCiv(((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).civID).getCivName() : ("CivID: " + ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).civID)) + ", key: " + ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesAttacking.get(j)).key);
/*      */                 }
/*      */               } 
/*      */             } 
/*      */             
/* 4709 */             for (j = 0; j < battleStarted.armiesDefending.size(); j++) {
/* 4710 */               boolean found = false;
/*      */               int k;
/* 4712 */               for (k = 0; k < defendingSize; k++) {
/* 4713 */                 if (((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).civID == ((ArmyDivision)tDefendingDiv.get(k)).civID && ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).key.equals(((ArmyDivision)tDefendingDiv.get(k)).key)) {
/* 4714 */                   found = true;
/*      */                   
/*      */                   break;
/*      */                 } 
/*      */               } 
/* 4719 */               if (!found) {
/* 4720 */                 CFG.LOG("Province, startBattle: ARMY NOT FOUND DEF: " + ((((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).civID > 0) ? Game.getCiv(((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).civID).getCivName() : ("CivID: " + ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).civID)) + ", key: " + ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).key);
/*      */                 
/* 4722 */                 for (k = 0; k < attackingSize; k++) {
/* 4723 */                   if (((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).civID == ((ArmyDivision)tAttackingDiv.get(k)).civID && ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).key.equals(((ArmyDivision)tAttackingDiv.get(k)).key)) {
/* 4724 */                     found = true;
/*      */                     
/*      */                     break;
/*      */                   } 
/*      */                 } 
/* 4729 */                 if (found) {
/* 4730 */                   CFG.LOG("Province, startBattle: ARMY DEF FOUND ON THE OPPOSITE SIDE: " + ((((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).civID > 0) ? Game.getCiv(((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).civID).getCivName() : ("CivID: " + ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).civID)) + ", key: " + ((M_BattleStart.BattleStarted_ArmyData)battleStarted.armiesDefending.get(j)).key);
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } else {
/*      */           
/* 4737 */           M_BattleStart.battleStartedList.add(new M_BattleStart.BattleStarted(getProvinceID(), tAttackingDiv, tDefendingDiv));
/*      */         } 
/*      */         
/* 4740 */         Game.battleManager.addBattle(new Battle(getProvinceID(), tAttackingDiv, tDefendingDiv));
/*      */       } 
/* 4742 */     } catch (Exception ex) {
/* 4743 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void resetColonizationData() {
/* 4748 */     Game.getProvinceData9(getProvinceID()).setColonizationStartedTurnID(-1);
/* 4749 */     Game.getProvinceData9(getProvinceID()).setColonizationGrowthRateExtra(0);
/*      */   }
/*      */   
/*      */   public void updateDrawArmy() {
/* 4753 */     this.drawArmy = ProvinceDrawArmy.updateDrawArmy(this.iProvinceID);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateProvinceValue() {
/* 4759 */     this.fProvinceValue = GameValues.province.PROVINCE_VALUE_BASE;
/*      */     
/* 4761 */     this.fProvinceValue += getProvinceValue_Economy();
/* 4762 */     this.fProvinceValue += getProvinceValue_GrowthRate();
/*      */     
/* 4764 */     if (this.wonderID >= 0 && getWonderBuilt()) {
/* 4765 */       this.fProvinceValue += GameValues.province.PROVINCE_VALUE_WONDER_BUILT;
/*      */     }
/*      */     
/* 4768 */     if (this.isCapital) {
/* 4769 */       this.fProvinceValue += GameValues.province.PROVINCE_VALUE_CAPITAL;
/*      */     }
/*      */   }
/*      */   
/*      */   public final float getProvinceValue_Economy() {
/* 4774 */     return Math.min(GameValues.province.PROVINCE_VALUE_PER_ECONOMY_MAX, GameValues.province.PROVINCE_VALUE_PER_ECONOMY * getEconomyWithBonuses());
/*      */   }
/*      */   
/*      */   public final float getProvinceValue_GrowthRate() {
/* 4778 */     return Math.min(GameValues.province.PROVINCE_VALUE_PER_GROWTH_RATE_MAX, GameValues.province.PROVINCE_VALUE_PER_GROWTH_RATE * getGrowthRateWithBonuses());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getFogDrawArmy() {
/* 4788 */     return this.fogDrawArmy;
/*      */   }
/*      */   
/*      */   public void setFogDrawArmy(boolean nFogDrawArmy) {
/* 4792 */     this.fogDrawArmy = nFogDrawArmy;
/*      */     
/* 4794 */     if (this.fogDrawArmy) {
/* 4795 */       this.fog_drawLandProvince = new Fog_DrawLandProvince()
/*      */         {
/*      */           public void drawLandProvinceFog(SpriteBatch oSB, float fProvinceAlpha) {
/* 4798 */             Province.this.drawLandProvince(oSB, fProvinceAlpha);
/*      */           }
/*      */         };
/*      */     } else {
/*      */       
/* 4803 */       this.fog_drawLandProvince = new Fog_DrawLandProvince()
/*      */         {
/*      */           public void drawLandProvinceFog(SpriteBatch oSB, float fProvinceAlpha) {
/* 4806 */             Province.this.drawLandProvince_Fog(oSB, fProvinceAlpha);
/*      */           }
/*      */         };
/*      */     } 
/*      */   }
/*      */   
/*      */   public static interface Fog_DrawLandProvince {
/*      */     void drawLandProvinceFog(SpriteBatch param1SpriteBatch, float param1Float);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\Province.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */