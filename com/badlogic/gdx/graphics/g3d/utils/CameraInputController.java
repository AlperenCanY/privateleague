/*     */ package com.badlogic.gdx.graphics.g3d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Camera;
/*     */ import com.badlogic.gdx.input.GestureDetector;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.math.Vector3;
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
/*     */ public class CameraInputController
/*     */   extends GestureDetector
/*     */ {
/*  30 */   public int rotateButton = 0;
/*     */   
/*  32 */   public float rotateAngle = 360.0F;
/*     */   
/*  34 */   public int translateButton = 1;
/*     */   
/*  36 */   public float translateUnits = 10.0F;
/*     */   
/*  38 */   public int forwardButton = 2;
/*     */   
/*  40 */   public int activateKey = 0;
/*     */   
/*     */   protected boolean activatePressed;
/*     */   
/*     */   public boolean alwaysScroll = true;
/*     */   
/*  46 */   public float scrollFactor = -0.1F;
/*     */   
/*  48 */   public float pinchZoomFactor = 10.0F;
/*     */   
/*     */   public boolean autoUpdate = true;
/*     */   
/*  52 */   public Vector3 target = new Vector3();
/*     */   
/*     */   public boolean translateTarget = true;
/*     */   
/*     */   public boolean forwardTarget = true;
/*     */   
/*     */   public boolean scrollTarget = false;
/*  59 */   public int forwardKey = 51;
/*     */   protected boolean forwardPressed;
/*  61 */   public int backwardKey = 47;
/*     */   protected boolean backwardPressed;
/*  63 */   public int rotateRightKey = 29;
/*     */   protected boolean rotateRightPressed;
/*  65 */   public int rotateLeftKey = 32;
/*     */   
/*     */   protected boolean rotateLeftPressed;
/*     */   
/*     */   public Camera camera;
/*  70 */   protected int button = -1;
/*     */   private float startX;
/*     */   private float startY;
/*  73 */   private final Vector3 tmpV1 = new Vector3();
/*  74 */   private final Vector3 tmpV2 = new Vector3();
/*     */   protected final CameraGestureListener gestureListener;
/*     */   private int touched;
/*     */   private boolean multiTouch;
/*     */   
/*     */   protected static class CameraGestureListener extends GestureDetector.GestureAdapter { public CameraInputController controller;
/*     */     
/*     */     public boolean touchDown(float x, float y, int pointer, int button) {
/*  82 */       this.previousZoom = 0.0F;
/*  83 */       return false;
/*     */     }
/*     */     private float previousZoom;
/*     */     
/*     */     public boolean tap(float x, float y, int count, int button) {
/*  88 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean longPress(float x, float y) {
/*  93 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean fling(float velocityX, float velocityY, int button) {
/*  98 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean pan(float x, float y, float deltaX, float deltaY) {
/* 103 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean zoom(float initialDistance, float distance) {
/* 108 */       float newZoom = distance - initialDistance;
/* 109 */       float amount = newZoom - this.previousZoom;
/* 110 */       this.previousZoom = newZoom;
/* 111 */       float w = Gdx.graphics.getWidth(), h = Gdx.graphics.getHeight();
/* 112 */       return this.controller.pinchZoom(amount / ((w > h) ? h : w));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean pinch(Vector2 initialPointer1, Vector2 initialPointer2, Vector2 pointer1, Vector2 pointer2) {
/* 117 */       return false;
/*     */     } }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected CameraInputController(CameraGestureListener gestureListener, Camera camera) {
/* 124 */     super((GestureDetector.GestureListener)gestureListener);
/* 125 */     this.gestureListener = gestureListener;
/* 126 */     this.gestureListener.controller = this;
/* 127 */     this.camera = camera;
/*     */   }
/*     */   
/*     */   public CameraInputController(Camera camera) {
/* 131 */     this(new CameraGestureListener(), camera);
/*     */   }
/*     */   
/*     */   public void update() {
/* 135 */     if (this.rotateRightPressed || this.rotateLeftPressed || this.forwardPressed || this.backwardPressed) {
/* 136 */       float delta = Gdx.graphics.getDeltaTime();
/* 137 */       if (this.rotateRightPressed) this.camera.rotate(this.camera.up, -delta * this.rotateAngle); 
/* 138 */       if (this.rotateLeftPressed) this.camera.rotate(this.camera.up, delta * this.rotateAngle); 
/* 139 */       if (this.forwardPressed) {
/* 140 */         this.camera.translate(this.tmpV1.set(this.camera.direction).scl(delta * this.translateUnits));
/* 141 */         if (this.forwardTarget) this.target.add(this.tmpV1); 
/*     */       } 
/* 143 */       if (this.backwardPressed) {
/* 144 */         this.camera.translate(this.tmpV1.set(this.camera.direction).scl(-delta * this.translateUnits));
/* 145 */         if (this.forwardTarget) this.target.add(this.tmpV1); 
/*     */       } 
/* 147 */       if (this.autoUpdate) this.camera.update();
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean touchDown(int screenX, int screenY, int pointer, int button) {
/* 156 */     this.touched |= 1 << pointer;
/* 157 */     this.multiTouch = !MathUtils.isPowerOfTwo(this.touched);
/* 158 */     if (this.multiTouch) {
/* 159 */       this.button = -1;
/* 160 */     } else if (this.button < 0 && (this.activateKey == 0 || this.activatePressed)) {
/* 161 */       this.startX = screenX;
/* 162 */       this.startY = screenY;
/* 163 */       this.button = button;
/*     */     } 
/* 165 */     return (super.touchDown(screenX, screenY, pointer, button) || this.activateKey == 0 || this.activatePressed);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean touchUp(int screenX, int screenY, int pointer, int button) {
/* 170 */     this.touched &= 0xFFFFFFFF ^ 1 << pointer;
/* 171 */     this.multiTouch = !MathUtils.isPowerOfTwo(this.touched);
/* 172 */     if (button == this.button) this.button = -1; 
/* 173 */     return (super.touchUp(screenX, screenY, pointer, button) || this.activatePressed);
/*     */   }
/*     */   
/*     */   protected boolean process(float deltaX, float deltaY, int button) {
/* 177 */     if (button == this.rotateButton) {
/* 178 */       (this.tmpV1.set(this.camera.direction).crs(this.camera.up)).y = 0.0F;
/* 179 */       this.camera.rotateAround(this.target, this.tmpV1.nor(), deltaY * this.rotateAngle);
/* 180 */       this.camera.rotateAround(this.target, Vector3.Y, deltaX * -this.rotateAngle);
/* 181 */     } else if (button == this.translateButton) {
/* 182 */       this.camera.translate(this.tmpV1.set(this.camera.direction).crs(this.camera.up).nor().scl(-deltaX * this.translateUnits));
/* 183 */       this.camera.translate(this.tmpV2.set(this.camera.up).scl(-deltaY * this.translateUnits));
/* 184 */       if (this.translateTarget) this.target.add(this.tmpV1).add(this.tmpV2); 
/* 185 */     } else if (button == this.forwardButton) {
/* 186 */       this.camera.translate(this.tmpV1.set(this.camera.direction).scl(deltaY * this.translateUnits));
/* 187 */       if (this.forwardTarget) this.target.add(this.tmpV1); 
/*     */     } 
/* 189 */     if (this.autoUpdate) this.camera.update(); 
/* 190 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean touchDragged(int screenX, int screenY, int pointer) {
/* 195 */     boolean result = super.touchDragged(screenX, screenY, pointer);
/* 196 */     if (result || this.button < 0) return result; 
/* 197 */     float deltaX = (screenX - this.startX) / Gdx.graphics.getWidth();
/* 198 */     float deltaY = (this.startY - screenY) / Gdx.graphics.getHeight();
/* 199 */     this.startX = screenX;
/* 200 */     this.startY = screenY;
/* 201 */     return process(deltaX, deltaY, this.button);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean scrolled(float amountX, float amountY) {
/* 206 */     return zoom(amountY * this.scrollFactor * this.translateUnits);
/*     */   }
/*     */   
/*     */   public boolean zoom(float amount) {
/* 210 */     if (!this.alwaysScroll && this.activateKey != 0 && !this.activatePressed) return false; 
/* 211 */     this.camera.translate(this.tmpV1.set(this.camera.direction).scl(amount));
/* 212 */     if (this.scrollTarget) this.target.add(this.tmpV1); 
/* 213 */     if (this.autoUpdate) this.camera.update(); 
/* 214 */     return true;
/*     */   }
/*     */   
/*     */   protected boolean pinchZoom(float amount) {
/* 218 */     return zoom(this.pinchZoomFactor * amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean keyDown(int keycode) {
/* 223 */     if (keycode == this.activateKey) this.activatePressed = true; 
/* 224 */     if (keycode == this.forwardKey)
/* 225 */     { this.forwardPressed = true; }
/* 226 */     else if (keycode == this.backwardKey)
/* 227 */     { this.backwardPressed = true; }
/* 228 */     else if (keycode == this.rotateRightKey)
/* 229 */     { this.rotateRightPressed = true; }
/* 230 */     else if (keycode == this.rotateLeftKey) { this.rotateLeftPressed = true; }
/* 231 */      return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean keyUp(int keycode) {
/* 236 */     if (keycode == this.activateKey) {
/* 237 */       this.activatePressed = false;
/* 238 */       this.button = -1;
/*     */     } 
/* 240 */     if (keycode == this.forwardKey)
/* 241 */     { this.forwardPressed = false; }
/* 242 */     else if (keycode == this.backwardKey)
/* 243 */     { this.backwardPressed = false; }
/* 244 */     else if (keycode == this.rotateRightKey)
/* 245 */     { this.rotateRightPressed = false; }
/* 246 */     else if (keycode == this.rotateLeftKey) { this.rotateLeftPressed = false; }
/* 247 */      return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\CameraInputController.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */