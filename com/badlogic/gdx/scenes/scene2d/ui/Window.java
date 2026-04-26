/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Camera;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.OrthographicCamera;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.Group;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*     */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.utils.Null;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Window
/*     */   extends Table
/*     */ {
/*  41 */   private static final Vector2 tmpPosition = new Vector2();
/*  42 */   private static final Vector2 tmpSize = new Vector2(); private static final int MOVE = 32;
/*     */   private WindowStyle style;
/*     */   boolean isMovable = true;
/*     */   boolean isModal;
/*     */   boolean isResizable;
/*  47 */   int resizeBorder = 8;
/*     */   
/*     */   boolean keepWithinStage = true;
/*     */   Label titleLabel;
/*     */   Table titleTable;
/*     */   boolean drawTitleTable;
/*     */   protected int edge;
/*     */   protected boolean dragging;
/*     */   
/*     */   public Window(String title, Skin skin) {
/*  57 */     this(title, skin.<WindowStyle>get(WindowStyle.class));
/*  58 */     setSkin(skin);
/*     */   }
/*     */   
/*     */   public Window(String title, Skin skin, String styleName) {
/*  62 */     this(title, skin.<WindowStyle>get(styleName, WindowStyle.class));
/*  63 */     setSkin(skin);
/*     */   }
/*     */   
/*     */   public Window(String title, WindowStyle style) {
/*  67 */     if (title == null) throw new IllegalArgumentException("title cannot be null."); 
/*  68 */     setTouchable(Touchable.enabled);
/*  69 */     setClip(true);
/*     */     
/*  71 */     this.titleLabel = new Label(title, new Label.LabelStyle(style.titleFont, style.titleFontColor));
/*  72 */     this.titleLabel.setEllipsis(true);
/*     */     
/*  74 */     this.titleTable = new Table() {
/*     */         public void draw(Batch batch, float parentAlpha) {
/*  76 */           if (Window.this.drawTitleTable) super.draw(batch, parentAlpha); 
/*     */         }
/*     */       };
/*  79 */     this.titleTable.<Label>add(this.titleLabel).expandX().fillX().minWidth(0.0F);
/*  80 */     addActor((Actor)this.titleTable);
/*     */     
/*  82 */     setStyle(style);
/*  83 */     setWidth(150.0F);
/*  84 */     setHeight(150.0F);
/*     */     
/*  86 */     addCaptureListener((EventListener)new InputListener() {
/*     */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  88 */             Window.this.toFront();
/*  89 */             return false;
/*     */           }
/*     */         });
/*  92 */     addListener((EventListener)new InputListener() { float startX;
/*     */           float startY;
/*     */           
/*     */           private void updateEdge(float x, float y) {
/*  96 */             float border = Window.this.resizeBorder / 2.0F;
/*  97 */             float width = Window.this.getWidth(), height = Window.this.getHeight();
/*  98 */             float padTop = Window.this.getPadTop(), padLeft = Window.this.getPadLeft(), padBottom = Window.this.getPadBottom(), padRight = Window.this.getPadRight();
/*  99 */             float left = padLeft, right = width - padRight, bottom = padBottom;
/* 100 */             Window.this.edge = 0;
/* 101 */             if (Window.this.isResizable && x >= left - border && x <= right + border && y >= bottom - border) {
/* 102 */               if (x < left + border) Window.this.edge |= 0x8; 
/* 103 */               if (x > right - border) Window.this.edge |= 0x10; 
/* 104 */               if (y < bottom + border) Window.this.edge |= 0x4; 
/* 105 */               if (Window.this.edge != 0) border += 25.0F; 
/* 106 */               if (x < left + border) Window.this.edge |= 0x8; 
/* 107 */               if (x > right - border) Window.this.edge |= 0x10; 
/* 108 */               if (y < bottom + border) Window.this.edge |= 0x4; 
/*     */             } 
/* 110 */             if (Window.this.isMovable && Window.this.edge == 0 && y <= height && y >= height - padTop && x >= left && x <= right) Window.this.edge = 32; 
/*     */           }
/*     */           float lastX; float lastY;
/*     */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/* 114 */             if (button == 0) {
/* 115 */               updateEdge(x, y);
/* 116 */               Window.this.dragging = (Window.this.edge != 0);
/* 117 */               this.startX = x;
/* 118 */               this.startY = y;
/* 119 */               this.lastX = x - Window.this.getWidth();
/* 120 */               this.lastY = y - Window.this.getHeight();
/*     */             } 
/* 122 */             return (Window.this.edge != 0 || Window.this.isModal);
/*     */           }
/*     */           
/*     */           public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/* 126 */             Window.this.dragging = false;
/*     */           }
/*     */           
/*     */           public void touchDragged(InputEvent event, float x, float y, int pointer) {
/* 130 */             if (!Window.this.dragging)
/* 131 */               return;  float width = Window.this.getWidth(), height = Window.this.getHeight();
/* 132 */             float windowX = Window.this.getX(), windowY = Window.this.getY();
/*     */             
/* 134 */             float minWidth = Window.this.getMinWidth(), maxWidth = Window.this.getMaxWidth();
/* 135 */             float minHeight = Window.this.getMinHeight(), maxHeight = Window.this.getMaxHeight();
/* 136 */             Stage stage = Window.this.getStage();
/* 137 */             boolean clampPosition = (Window.this.keepWithinStage && stage != null && Window.this.getParent() == stage.getRoot());
/*     */             
/* 139 */             if ((Window.this.edge & 0x20) != 0) {
/* 140 */               float amountX = x - this.startX, amountY = y - this.startY;
/* 141 */               windowX += amountX;
/* 142 */               windowY += amountY;
/*     */             } 
/* 144 */             if ((Window.this.edge & 0x8) != 0) {
/* 145 */               float amountX = x - this.startX;
/* 146 */               if (width - amountX < minWidth) amountX = -(minWidth - width); 
/* 147 */               if (clampPosition && windowX + amountX < 0.0F) amountX = -windowX; 
/* 148 */               width -= amountX;
/* 149 */               windowX += amountX;
/*     */             } 
/* 151 */             if ((Window.this.edge & 0x4) != 0) {
/* 152 */               float amountY = y - this.startY;
/* 153 */               if (height - amountY < minHeight) amountY = -(minHeight - height); 
/* 154 */               if (clampPosition && windowY + amountY < 0.0F) amountY = -windowY; 
/* 155 */               height -= amountY;
/* 156 */               windowY += amountY;
/*     */             } 
/* 158 */             if ((Window.this.edge & 0x10) != 0) {
/* 159 */               float amountX = x - this.lastX - width;
/* 160 */               if (width + amountX < minWidth) amountX = minWidth - width; 
/* 161 */               if (clampPosition && windowX + width + amountX > stage.getWidth()) amountX = stage.getWidth() - windowX - width; 
/* 162 */               width += amountX;
/*     */             } 
/* 164 */             if ((Window.this.edge & 0x2) != 0) {
/* 165 */               float amountY = y - this.lastY - height;
/* 166 */               if (height + amountY < minHeight) amountY = minHeight - height; 
/* 167 */               if (clampPosition && windowY + height + amountY > stage.getHeight())
/* 168 */                 amountY = stage.getHeight() - windowY - height; 
/* 169 */               height += amountY;
/*     */             } 
/* 171 */             Window.this.setBounds(Math.round(windowX), Math.round(windowY), Math.round(width), Math.round(height));
/*     */           }
/*     */           
/*     */           public boolean mouseMoved(InputEvent event, float x, float y) {
/* 175 */             updateEdge(x, y);
/* 176 */             return Window.this.isModal;
/*     */           }
/*     */           
/*     */           public boolean scrolled(InputEvent event, float x, float y, int amount) {
/* 180 */             return Window.this.isModal;
/*     */           }
/*     */           
/*     */           public boolean keyDown(InputEvent event, int keycode) {
/* 184 */             return Window.this.isModal;
/*     */           }
/*     */           
/*     */           public boolean keyUp(InputEvent event, int keycode) {
/* 188 */             return Window.this.isModal;
/*     */           }
/*     */           
/*     */           public boolean keyTyped(InputEvent event, char character) {
/* 192 */             return Window.this.isModal;
/*     */           } }
/*     */       );
/*     */   }
/*     */   
/*     */   public void setStyle(WindowStyle style) {
/* 198 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/* 199 */     this.style = style;
/*     */     
/* 201 */     setBackground(style.background);
/* 202 */     this.titleLabel.setStyle(new Label.LabelStyle(style.titleFont, style.titleFontColor));
/* 203 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public WindowStyle getStyle() {
/* 209 */     return this.style;
/*     */   }
/*     */   
/*     */   public void keepWithinStage() {
/* 213 */     if (!this.keepWithinStage)
/* 214 */       return;  Stage stage = getStage();
/* 215 */     if (stage == null)
/* 216 */       return;  Camera camera = stage.getCamera();
/* 217 */     if (camera instanceof OrthographicCamera) {
/* 218 */       OrthographicCamera orthographicCamera = (OrthographicCamera)camera;
/* 219 */       float parentWidth = stage.getWidth();
/* 220 */       float parentHeight = stage.getHeight();
/* 221 */       if (getX(16) - camera.position.x > parentWidth / 2.0F / orthographicCamera.zoom)
/* 222 */         setPosition(camera.position.x + parentWidth / 2.0F / orthographicCamera.zoom, getY(16), 16); 
/* 223 */       if (getX(8) - camera.position.x < -parentWidth / 2.0F / orthographicCamera.zoom)
/* 224 */         setPosition(camera.position.x - parentWidth / 2.0F / orthographicCamera.zoom, getY(8), 8); 
/* 225 */       if (getY(2) - camera.position.y > parentHeight / 2.0F / orthographicCamera.zoom)
/* 226 */         setPosition(getX(2), camera.position.y + parentHeight / 2.0F / orthographicCamera.zoom, 2); 
/* 227 */       if (getY(4) - camera.position.y < -parentHeight / 2.0F / orthographicCamera.zoom)
/* 228 */         setPosition(getX(4), camera.position.y - parentHeight / 2.0F / orthographicCamera.zoom, 4); 
/* 229 */     } else if (getParent() == stage.getRoot()) {
/* 230 */       float parentWidth = stage.getWidth();
/* 231 */       float parentHeight = stage.getHeight();
/* 232 */       if (getX() < 0.0F) setX(0.0F); 
/* 233 */       if (getRight() > parentWidth) setX(parentWidth - getWidth()); 
/* 234 */       if (getY() < 0.0F) setY(0.0F); 
/* 235 */       if (getTop() > parentHeight) setY(parentHeight - getHeight()); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 240 */     Stage stage = getStage();
/* 241 */     if (stage != null) {
/* 242 */       if (stage.getKeyboardFocus() == null) stage.setKeyboardFocus((Actor)this);
/*     */       
/* 244 */       keepWithinStage();
/*     */       
/* 246 */       if (this.style.stageBackground != null) {
/* 247 */         stageToLocalCoordinates(tmpPosition.set(0.0F, 0.0F));
/* 248 */         stageToLocalCoordinates(tmpSize.set(stage.getWidth(), stage.getHeight()));
/* 249 */         drawStageBackground(batch, parentAlpha, getX() + tmpPosition.x, getY() + tmpPosition.y, getX() + tmpSize.x, 
/* 250 */             getY() + tmpSize.y);
/*     */       } 
/*     */     } 
/* 253 */     super.draw(batch, parentAlpha);
/*     */   }
/*     */   
/*     */   protected void drawStageBackground(Batch batch, float parentAlpha, float x, float y, float width, float height) {
/* 257 */     Color color = getColor();
/* 258 */     batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/* 259 */     this.style.stageBackground.draw(batch, x, y, width, height);
/*     */   }
/*     */   
/*     */   protected void drawBackground(Batch batch, float parentAlpha, float x, float y) {
/* 263 */     super.drawBackground(batch, parentAlpha, x, y);
/*     */ 
/*     */     
/* 266 */     (this.titleTable.getColor()).a = (getColor()).a;
/* 267 */     float padTop = getPadTop(), padLeft = getPadLeft();
/* 268 */     this.titleTable.setSize(getWidth() - padLeft - getPadRight(), padTop);
/* 269 */     this.titleTable.setPosition(padLeft, getHeight() - padTop);
/* 270 */     this.drawTitleTable = true;
/* 271 */     this.titleTable.draw(batch, parentAlpha);
/* 272 */     this.drawTitleTable = false;
/*     */   }
/*     */   @Null
/*     */   public Actor hit(float x, float y, boolean touchable) {
/* 276 */     if (!isVisible()) return null; 
/* 277 */     Actor hit = super.hit(x, y, touchable);
/* 278 */     if (hit == null && this.isModal && (!touchable || getTouchable() == Touchable.enabled)) return (Actor)this; 
/* 279 */     float height = getHeight();
/* 280 */     if (hit == null || hit == this) return hit; 
/* 281 */     if (y <= height && y >= height - getPadTop() && x >= 0.0F && x <= getWidth()) {
/*     */       Group group;
/* 283 */       Actor current = hit;
/* 284 */       while (current.getParent() != this)
/* 285 */         group = current.getParent(); 
/* 286 */       if (getCell(group) != null) return (Actor)this; 
/*     */     } 
/* 288 */     return hit;
/*     */   }
/*     */   
/*     */   public boolean isMovable() {
/* 292 */     return this.isMovable;
/*     */   }
/*     */   
/*     */   public void setMovable(boolean isMovable) {
/* 296 */     this.isMovable = isMovable;
/*     */   }
/*     */   
/*     */   public boolean isModal() {
/* 300 */     return this.isModal;
/*     */   }
/*     */   
/*     */   public void setModal(boolean isModal) {
/* 304 */     this.isModal = isModal;
/*     */   }
/*     */   
/*     */   public void setKeepWithinStage(boolean keepWithinStage) {
/* 308 */     this.keepWithinStage = keepWithinStage;
/*     */   }
/*     */   
/*     */   public boolean isResizable() {
/* 312 */     return this.isResizable;
/*     */   }
/*     */   
/*     */   public void setResizable(boolean isResizable) {
/* 316 */     this.isResizable = isResizable;
/*     */   }
/*     */   
/*     */   public void setResizeBorder(int resizeBorder) {
/* 320 */     this.resizeBorder = resizeBorder;
/*     */   }
/*     */   
/*     */   public boolean isDragging() {
/* 324 */     return this.dragging;
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 328 */     return Math.max(super.getPrefWidth(), this.titleTable.getPrefWidth() + getPadLeft() + getPadRight());
/*     */   }
/*     */   
/*     */   public Table getTitleTable() {
/* 332 */     return this.titleTable;
/*     */   }
/*     */   
/*     */   public Label getTitleLabel() {
/* 336 */     return this.titleLabel;
/*     */   }
/*     */   
/*     */   public static class WindowStyle {
/*     */     @Null
/*     */     public Drawable background;
/*     */     public BitmapFont titleFont;
/*     */     @Null
/* 344 */     public Color titleFontColor = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     @Null
/*     */     public Drawable stageBackground;
/*     */     
/*     */     public WindowStyle() {}
/*     */     
/*     */     public WindowStyle(BitmapFont titleFont, Color titleFontColor, @Null Drawable background) {
/* 351 */       this.titleFont = titleFont;
/* 352 */       this.titleFontColor.set(titleFontColor);
/* 353 */       this.background = background;
/*     */     }
/*     */     
/*     */     public WindowStyle(WindowStyle style) {
/* 357 */       this.background = style.background;
/* 358 */       this.titleFont = style.titleFont;
/* 359 */       if (style.titleFontColor != null) this.titleFontColor = new Color(style.titleFontColor); 
/* 360 */       this.background = style.background;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Window.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */