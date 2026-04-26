/*    */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_CreateNewArmy;
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_CreateNewArmy_Task;
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_PrepareForWar_Data;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyRecruit;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2_Special;
/*    */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class InGame_Civ_AI {
/*    */   public static final List<MenuElement> getMenuElements(int civID, int buttonY, int menuWidth) {
/* 18 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 20 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*    */     
/* 22 */     menuElements.add(new Text_Title_v2_TextLR("AI_PrepareForWarSize", "" + (Game.getCiv(civID)).aiCivDiplomacy.w.size(), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 23 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */     int i;
/* 25 */     for (i = 0; i < (Game.getCiv(civID)).aiCivDiplomacy.w.size(); i++) {
/* 26 */       menuElements.add(new Text_Desc2_Special(Game.getCiv(((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.w.get(i)).c).getCivName(), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 27 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */     } 
/*    */     
/* 30 */     menuElements.add(new Text_Title_v2_TextLR("AI_PrepareForAllianceSize", "" + (Game.getCiv(civID)).aiCivDiplomacy.p.size(), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 31 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */     
/* 33 */     for (i = 0; i < (Game.getCiv(civID)).aiCivDiplomacy.p.size(); i++) {
/* 34 */       menuElements.add(new Text_Desc2_Special(Game.getCiv(((AI_PrepareForWar_Data)(Game.getCiv(civID)).aiCivDiplomacy.p.get(i)).c).getCivName(), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 35 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */     } 
/*    */     
/* 38 */     menuElements.add(new Text_Title_v2_TextLR("MergeTasksSize", "" + (Game.getCiv(civID)).aiMerge.aiMergeTasks.size(), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 39 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 48 */     menuElements.add(new Text_Title_v2_TextLR("MoveUnits", "" + Game.getCiv(civID).getMoveUnitsSize(), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 49 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */     
/* 51 */     menuElements.add(new Text_Title_v2_TextLR("AI_CreateNewArmy_Task", "" + (Game.getCiv(civID)).aiCivCreateNewArmy.cNA.size(), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 52 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */     
/* 54 */     if ((Game.getCiv(civID)).aiCivCreateNewArmy.cNA.size() > 0) {
/* 55 */       for (i = 0; i < (Game.getCiv(civID)).aiCivCreateNewArmy.cNA.size(); i++) {
/* 56 */         menuElements.add(new Text_Desc2("#" + i + " -> RegimentsLeft: " + ((AI_CreateNewArmy_Task)(Game.getCiv(civID)).aiCivCreateNewArmy.cNA.get(i)).rL, paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 57 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */         
/* 59 */         for (int j = 0; j < ((AI_CreateNewArmy_Task)(Game.getCiv(civID)).aiCivCreateNewArmy.cNA.get(i)).cre.size(); j++) {
/* 60 */           String text = ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((AI_CreateNewArmy)((AI_CreateNewArmy_Task)(Game.getCiv(civID)).aiCivCreateNewArmy.cNA.get(i)).cre.get(j)).u)).get(((AI_CreateNewArmy)((AI_CreateNewArmy_Task)(Game.getCiv(civID)).aiCivCreateNewArmy.cNA.get(i)).cre.get(j)).a)).Name;
/* 61 */           text = text + " -> " + ((AI_CreateNewArmy)((AI_CreateNewArmy_Task)(Game.getCiv(civID)).aiCivCreateNewArmy.cNA.get(i)).cre.get(j)).n;
/*    */           
/* 63 */           menuElements.add(new Text_Desc2_Special(text, paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 64 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */         } 
/*    */       } 
/*    */     }
/*    */     
/* 69 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Recruit") + " -> " + Game.lang.get("Army"), "" + (Game.getCiv(civID)).iArmyRecruitSize + " Total: " + (Game.getCiv(civID)).iArmyRecruitSize_Total, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 70 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */     
/* 72 */     for (i = 0; i < (Game.getCiv(civID)).lArmyRecruit.size(); i++) {
/* 73 */       for (int j = 0; j < ((ArrayList)(Game.getCiv(civID)).lArmyRecruit.get(i)).size(); j++) {
/* 74 */         String text = "" + ((((ArmyRecruit)((ArrayList)(Game.getCiv(civID)).lArmyRecruit.get(i)).get(j)).provinceID >= 0) ? Game.getProvince(((ArmyRecruit)((ArrayList)(Game.getCiv(civID)).lArmyRecruit.get(i)).get(j)).provinceID).getProvinceName() : "ProvinceID -1") + ": ";
/*    */         
/* 76 */         text = text + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((ArmyRecruit)((ArrayList)(Game.getCiv(civID)).lArmyRecruit.get(i)).get(j)).unitID)).get(((ArmyRecruit)((ArrayList)(Game.getCiv(civID)).lArmyRecruit.get(i)).get(j)).armyID)).Name + " -> ";
/* 77 */         text = text + Game.lang.get("DaysX", ((ArmyRecruit)((ArrayList)(Game.getCiv(civID)).lArmyRecruit.get(i)).get(j)).timeLeft);
/*    */         
/* 79 */         menuElements.add(new Text_Desc2_Special(text, paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/* 80 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */       } 
/*    */     } 
/*    */     
/* 84 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("Diplomacy") + " -> " + Game.lang.get("Wars"), Game.lang.get("IaAtWar") + ": " + (Game.getCiv(civID)).diplomacy.isAtWar() + " Total: " + (Game.getCiv(civID)).diplomacy.lWars.size(), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 85 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 99 */     return menuElements;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_Civ_AI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */