/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Player.Notification.Notification;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Minimap;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button32Padd;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Notification;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_NotificationResource;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_NotificationResource_Green;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_NotificationResource_Red;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Notification_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Notification_Flag_Chat;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Notification_Flag_Green;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Notification_Flag_Red;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Notification_Green;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Notification_Red;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_Write;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Notifications
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*     */   
/*     */   public static boolean stateVisible = false;
/*     */   
/*  44 */   public static String sMessage = "";
/*     */   
/*     */   public InGame_Notifications() {
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     int paddingLeft = 1;
/*  50 */     int paddingRight = CFG.PADDING;
/*  51 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  53 */     int menuWidth = Game.mapBG.iMinimapWidth + Images.boxTitleBORDERWIDTH;
/*     */     
/*  55 */     int menuX = CFG.GAME_WIDTH - menuWidth;
/*  56 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2;
/*     */     
/*  58 */     int buttonYPadding = CFG.PADDING;
/*  59 */     int buttonY = 0;
/*  60 */     int buttonX = paddingLeft;
/*     */     
/*  62 */     int buttonH = Math.max(CFG.BUTTON_HEIGHT / 2, Math.max(ImageManager.getImage(Images.gold).getHeight(), CFG.TEXT_HEIGHT) + CFG.PADDING);
/*     */     
/*  64 */     if (Game.player.iNotificationsSize - 1 < GameValues.notifications.NUMBER_OF_NOTIFICATIONS) {
/*  65 */       buttonY += (buttonH + CFG.PADDING) * (GameValues.notifications.NUMBER_OF_NOTIFICATIONS - Game.player.iNotificationsSize) + CFG.PADDING + CFG.BUTTON_HEIGHT3;
/*     */     }
/*     */     
/*     */     try {
/*  69 */       for (int j = 0; j < Game.player.iNotificationsSize; j++) {
/*  70 */         if (((Notification)Game.player.lNotifications.get(j)).notificationType == Notification.Notification_Type.PRICE_CHANGE || ((Notification)Game.player.lNotifications.get(j)).notificationType == Notification.Notification_Type.LARGEST_PRODUCER || ((Notification)Game.player.lNotifications.get(j)).notificationType == Notification.Notification_Type.NO_LONGER_LARGEST_PRODUCER) {
/*     */           try {
/*  72 */             switch (((Notification)Game.player.lNotifications.get(j)).notificationBG) {
/*     */               case RED:
/*  74 */                 menuElements.add(new Button_NotificationResource_Red(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime)
/*     */                     {
/*     */                       public void actionElement() {
/*  77 */                         super.actionElement();
/*     */                         
/*  79 */                         MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                             {
/*     */                               public Color getColor() {
/*  82 */                                 return Colors.COLOR_NOTIFICATION_OVER_RED;
/*     */                               }
/*     */                             });
/*     */                       }
/*     */                     });
/*  87 */                 buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */                 break;
/*     */               case GREEN:
/*  90 */                 menuElements.add(new Button_NotificationResource_Green(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime)
/*     */                     {
/*     */                       public void actionElement() {
/*  93 */                         super.actionElement();
/*     */                         
/*  95 */                         MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                             {
/*     */                               public Color getColor() {
/*  98 */                                 return Colors.COLOR_NOTIFICATION_OVER_GREEN;
/*     */                               }
/*     */                             });
/*     */                       }
/*     */                     });
/* 103 */                 buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */                 break;
/*     */               default:
/* 106 */                 menuElements.add(new Button_NotificationResource(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime)
/*     */                     {
/*     */                       public void actionElement() {
/* 109 */                         super.actionElement();
/*     */                         
/* 111 */                         MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                             {
/*     */                               public Color getColor() {
/* 114 */                                 return Colors.COLOR_NOTIFICATION_OVER;
/*     */                               }
/*     */                             });
/*     */                       }
/*     */                     });
/* 119 */                 buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */                 break;
/*     */             } 
/* 122 */           } catch (Exception ex) {
/* 123 */             CFG.exceptionStack(ex);
/*     */           }
/*     */         
/* 126 */         } else if (((Notification)Game.player.lNotifications.get(j)).notificationType == Notification.Notification_Type.MULTI_CHAT) {
/* 127 */           switch (((Notification)Game.player.lNotifications.get(j)).notificationBG) {
/*     */           
/* 129 */           }  menuElements.add(new Button_Notification_Flag_Chat(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime, ((Notification)Game.player.lNotifications.get(j)).id)
/*     */               {
/*     */                 public void actionElement() {
/* 132 */                   super.actionElement();
/*     */                   
/* 134 */                   MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                       {
/*     */                         public Color getColor() {
/* 137 */                           return Colors.COLOR_NOTIFICATION_OVER;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               });
/* 142 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */         
/*     */         }
/* 147 */         else if (((Notification)Game.player.lNotifications.get(j)).notificationType == Notification.Notification_Type.RELATIONS_IMPROVING || ((Notification)Game.player.lNotifications
/* 148 */           .get(j)).notificationType == Notification.Notification_Type.RELATIONS_DAMAGING || ((Notification)Game.player.lNotifications
/* 149 */           .get(j)).notificationType == Notification.Notification_Type.NEIGHBOR_OR_RIVAL_AT_WAR || ((Notification)Game.player.lNotifications
/* 150 */           .get(j)).notificationType == Notification.Notification_Type.RELATIONS || ((Notification)Game.player.lNotifications
/* 151 */           .get(j)).notificationType == Notification.Notification_Type.RELATIONS_COMPLETED || ((Notification)Game.player.lNotifications
/* 152 */           .get(j)).notificationType == Notification.Notification_Type.ALLIANCE_EXPIRED || ((Notification)Game.player.lNotifications
/* 153 */           .get(j)).notificationType == Notification.Notification_Type.LEADER_DIED || ((Notification)Game.player.lNotifications
/* 154 */           .get(j)).notificationType == Notification.Notification_Type.ADVISOR_DIED || ((Notification)Game.player.lNotifications
/* 155 */           .get(j)).notificationType == Notification.Notification_Type.GENERAL_DIED) {
/*     */ 
/*     */           
/* 158 */           switch (((Notification)Game.player.lNotifications.get(j)).notificationBG) {
/*     */             case RED:
/* 160 */               menuElements.add(new Button_Notification_Flag_Red(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime, ((Notification)Game.player.lNotifications.get(j)).id)
/*     */                   {
/*     */                     public void actionElement() {
/* 163 */                       super.actionElement();
/*     */                       
/* 165 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 168 */                               return Colors.COLOR_NOTIFICATION_OVER_RED;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 173 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */             case GREEN:
/* 176 */               menuElements.add(new Button_Notification_Flag_Green(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime, ((Notification)Game.player.lNotifications.get(j)).id)
/*     */                   {
/*     */                     public void actionElement() {
/* 179 */                       super.actionElement();
/*     */                       
/* 181 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 184 */                               return Colors.COLOR_NOTIFICATION_OVER_GREEN;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 189 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */             default:
/* 192 */               menuElements.add(new Button_Notification_Flag(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime, ((Notification)Game.player.lNotifications.get(j)).id)
/*     */                   {
/*     */                     public void actionElement() {
/* 195 */                       super.actionElement();
/*     */                       
/* 197 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 200 */                               return Colors.COLOR_NOTIFICATION_OVER;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 205 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */           } 
/*     */ 
/*     */ 
/*     */         
/* 211 */         } else if (((Notification)Game.player.lNotifications.get(j)).notificationType == Notification.Notification_Type.SIEGE || ((Notification)Game.player.lNotifications
/* 212 */           .get(j)).notificationType == Notification.Notification_Type.BATTLE_REPORT || ((Notification)Game.player.lNotifications
/* 213 */           .get(j)).notificationType == Notification.Notification_Type.HIGH_UNREST || ((Notification)Game.player.lNotifications
/* 214 */           .get(j)).notificationType == Notification.Notification_Type.SETTLEMENT_ESTABLISHED || ((Notification)Game.player.lNotifications
/* 215 */           .get(j)).notificationType == Notification.Notification_Type.ARMY_DESTROYED || ((Notification)Game.player.lNotifications
/* 216 */           .get(j)).notificationType == Notification.Notification_Type.DISEASE || ((Notification)Game.player.lNotifications
/* 217 */           .get(j)).notificationType == Notification.Notification_Type.REVOLT) {
/*     */ 
/*     */ 
/*     */           
/* 221 */           switch (((Notification)Game.player.lNotifications.get(j)).notificationBG) {
/*     */             case RED:
/* 223 */               menuElements.add(new Button_Notification_Flag_Red(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime, Game.getProvince(((Notification)Game.player.lNotifications.get(j)).id).getCivID())
/*     */                   {
/*     */                     public void actionElement() {
/* 226 */                       super.actionElement();
/*     */                       
/* 228 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 231 */                               return Colors.COLOR_NOTIFICATION_OVER_RED;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 236 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */             case GREEN:
/* 239 */               menuElements.add(new Button_Notification_Flag_Green(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime, Game.getProvince(((Notification)Game.player.lNotifications.get(j)).id).getCivID())
/*     */                   {
/*     */                     public void actionElement() {
/* 242 */                       super.actionElement();
/*     */                       
/* 244 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 247 */                               return Colors.COLOR_NOTIFICATION_OVER_GREEN;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 252 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */             default:
/* 255 */               menuElements.add(new Button_Notification_Flag(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime, Game.getProvince(((Notification)Game.player.lNotifications.get(j)).id).getCivID())
/*     */                   {
/*     */                     public void actionElement() {
/* 258 */                       super.actionElement();
/*     */                       
/* 260 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 263 */                               return Colors.COLOR_NOTIFICATION_OVER;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 268 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */           } 
/*     */         
/*     */         } else {
/* 273 */           switch (((Notification)Game.player.lNotifications.get(j)).notificationBG) {
/*     */             case RED:
/* 275 */               menuElements.add(new Button_Notification_Red(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime)
/*     */                   {
/*     */                     public void actionElement() {
/* 278 */                       super.actionElement();
/*     */                       
/* 280 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 283 */                               return Colors.COLOR_NOTIFICATION_OVER_RED;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 288 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */             case GREEN:
/* 291 */               menuElements.add(new Button_Notification_Green(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime)
/*     */                   {
/*     */                     public void actionElement() {
/* 294 */                       super.actionElement();
/*     */                       
/* 296 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 299 */                               return Colors.COLOR_NOTIFICATION_OVER_GREEN;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 304 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */             default:
/* 307 */               menuElements.add(new Button_Notification(((Notification)Game.player.lNotifications.get(j)).sText, Game_Calendar.getDate_ByTurnID_MessageShort(((Notification)Game.player.lNotifications.get(j)).iTurnID), paddingLeft, buttonY, menuWidth - paddingRight - paddingLeft, buttonH, ((Notification)Game.player.lNotifications.get(j)).imageID, j, ((Notification)Game.player.lNotifications.get(j)).lTime)
/*     */                   {
/*     */                     public void actionElement() {
/* 310 */                       super.actionElement();
/*     */                       
/* 312 */                       MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                           {
/*     */                             public Color getColor() {
/* 315 */                               return Colors.COLOR_NOTIFICATION_OVER;
/*     */                             }
/*     */                           });
/*     */                     }
/*     */                   });
/* 320 */               buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */               break;
/*     */           } 
/*     */         } 
/*     */       } 
/* 325 */     } catch (Exception ex) {
/* 326 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 329 */     menuElements.add(new Text_StaticBG_Write(Game.lang.get("Chat") + ": ", CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft - paddingRight, CFG.BUTTON_HEIGHT3)
/*     */         {
/*     */           public String getTextToDraw() {
/* 332 */             return InGame_Notifications.sMessage + Keyboard.getKeyboardVerticalLine();
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 337 */             Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.IN_GAME_MESSAGE, InGame_Notifications.sMessage);
/*     */             
/* 339 */             MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Notifications.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Notifications.this.getMenuPosY(), getWidth(), getHeight())
/*     */                 {
/*     */                   public Color getColor() {
/* 342 */                     return Colors.COLOR_NOTIFICATION_OVER;
/*     */                   }
/*     */                 });
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 349 */             oSB.setColor(new Color(Colors.COLOR_NOTIFICATION_BG.r, Colors.COLOR_NOTIFICATION_BG.g, Colors.COLOR_NOTIFICATION_BG.b, (getIsHovered() || isActive) ? 0.9F : 0.825F));
/* 350 */             Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/* 351 */             oSB.setColor(Color.WHITE);
/*     */             
/* 353 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */         });
/* 356 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 358 */     buttonY = 0;
/*     */     
/* 360 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 361 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 362 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 367 */     int menuHeight = (buttonH + CFG.PADDING) * 6;
/*     */ 
/*     */ 
/*     */     
/* 371 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, true, false);
/*     */     
/* 373 */     this.drawScrollPositionAlways2 = false;
/*     */     
/* 375 */     setMenuPosY(getPosY() - 990000);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 380 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 385 */     super.setVisible(visible);
/* 386 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 388 */     stateVisible = visible;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getVisible() {
/* 393 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut() && !Game.menuManager.getVisibleInGame_CivBonuses());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMenuPosY() {
/* 404 */     if (getScrollableY()) {
/* 405 */       return super.getMenuPosY();
/*     */     }
/*     */     
/* 408 */     return CFG.GAME_HEIGHT - Game.mapBG.minimapOfCivilizations.getHeight() - Minimap.getPadding() * 2 - getHeight() + InGame.iMinimapPosY - Button32Padd.getButtonHeight() - CFG.PADDING * 4;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 414 */     return CFG.GAME_HEIGHT - Game.mapBG.minimapOfCivilizations.getHeight() - Minimap.getPadding() * 2 - getHeight() + InGame.iMinimapPosY - Button32Padd.getButtonHeight() - CFG.PADDING * 4;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Notifications.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */