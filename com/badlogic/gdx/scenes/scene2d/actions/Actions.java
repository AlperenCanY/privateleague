/*     */ package com.badlogic.gdx.scenes.scene2d.actions;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.math.Interpolation;
/*     */ import com.badlogic.gdx.scenes.scene2d.Action;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Pool;
/*     */ import com.badlogic.gdx.utils.Pools;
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
/*     */ public class Actions
/*     */ {
/*     */   public static <T extends Action> T action(Class<T> type) {
/*  34 */     Pool<T> pool = Pools.get(type);
/*  35 */     Action action = (Action)pool.obtain();
/*  36 */     action.setPool(pool);
/*  37 */     return (T)action;
/*     */   }
/*     */   
/*     */   public static AddAction addAction(Action action) {
/*  41 */     AddAction addAction = action(AddAction.class);
/*  42 */     addAction.setAction(action);
/*  43 */     return addAction;
/*     */   }
/*     */   
/*     */   public static AddAction addAction(Action action, Actor targetActor) {
/*  47 */     AddAction addAction = action(AddAction.class);
/*  48 */     addAction.setTarget(targetActor);
/*  49 */     addAction.setAction(action);
/*  50 */     return addAction;
/*     */   }
/*     */   
/*     */   public static RemoveAction removeAction(Action action) {
/*  54 */     RemoveAction removeAction = action(RemoveAction.class);
/*  55 */     removeAction.setAction(action);
/*  56 */     return removeAction;
/*     */   }
/*     */   
/*     */   public static RemoveAction removeAction(Action action, Actor targetActor) {
/*  60 */     RemoveAction removeAction = action(RemoveAction.class);
/*  61 */     removeAction.setTarget(targetActor);
/*  62 */     removeAction.setAction(action);
/*  63 */     return removeAction;
/*     */   }
/*     */ 
/*     */   
/*     */   public static MoveToAction moveTo(float x, float y) {
/*  68 */     return moveTo(x, y, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static MoveToAction moveTo(float x, float y, float duration) {
/*  72 */     return moveTo(x, y, duration, null);
/*     */   }
/*     */   
/*     */   public static MoveToAction moveTo(float x, float y, float duration, @Null Interpolation interpolation) {
/*  76 */     MoveToAction action = action(MoveToAction.class);
/*  77 */     action.setPosition(x, y);
/*  78 */     action.setDuration(duration);
/*  79 */     action.setInterpolation(interpolation);
/*  80 */     return action;
/*     */   }
/*     */   
/*     */   public static MoveToAction moveToAligned(float x, float y, int alignment) {
/*  84 */     return moveToAligned(x, y, alignment, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static MoveToAction moveToAligned(float x, float y, int alignment, float duration) {
/*  88 */     return moveToAligned(x, y, alignment, duration, null);
/*     */   }
/*     */   
/*     */   public static MoveToAction moveToAligned(float x, float y, int alignment, float duration, @Null Interpolation interpolation) {
/*  92 */     MoveToAction action = action(MoveToAction.class);
/*  93 */     action.setPosition(x, y, alignment);
/*  94 */     action.setDuration(duration);
/*  95 */     action.setInterpolation(interpolation);
/*  96 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static MoveByAction moveBy(float amountX, float amountY) {
/* 101 */     return moveBy(amountX, amountY, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static MoveByAction moveBy(float amountX, float amountY, float duration) {
/* 105 */     return moveBy(amountX, amountY, duration, null);
/*     */   }
/*     */   
/*     */   public static MoveByAction moveBy(float amountX, float amountY, float duration, @Null Interpolation interpolation) {
/* 109 */     MoveByAction action = action(MoveByAction.class);
/* 110 */     action.setAmount(amountX, amountY);
/* 111 */     action.setDuration(duration);
/* 112 */     action.setInterpolation(interpolation);
/* 113 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static SizeToAction sizeTo(float x, float y) {
/* 118 */     return sizeTo(x, y, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static SizeToAction sizeTo(float x, float y, float duration) {
/* 122 */     return sizeTo(x, y, duration, null);
/*     */   }
/*     */   
/*     */   public static SizeToAction sizeTo(float x, float y, float duration, @Null Interpolation interpolation) {
/* 126 */     SizeToAction action = action(SizeToAction.class);
/* 127 */     action.setSize(x, y);
/* 128 */     action.setDuration(duration);
/* 129 */     action.setInterpolation(interpolation);
/* 130 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static SizeByAction sizeBy(float amountX, float amountY) {
/* 135 */     return sizeBy(amountX, amountY, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static SizeByAction sizeBy(float amountX, float amountY, float duration) {
/* 139 */     return sizeBy(amountX, amountY, duration, null);
/*     */   }
/*     */   
/*     */   public static SizeByAction sizeBy(float amountX, float amountY, float duration, @Null Interpolation interpolation) {
/* 143 */     SizeByAction action = action(SizeByAction.class);
/* 144 */     action.setAmount(amountX, amountY);
/* 145 */     action.setDuration(duration);
/* 146 */     action.setInterpolation(interpolation);
/* 147 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ScaleToAction scaleTo(float x, float y) {
/* 152 */     return scaleTo(x, y, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static ScaleToAction scaleTo(float x, float y, float duration) {
/* 156 */     return scaleTo(x, y, duration, null);
/*     */   }
/*     */   
/*     */   public static ScaleToAction scaleTo(float x, float y, float duration, @Null Interpolation interpolation) {
/* 160 */     ScaleToAction action = action(ScaleToAction.class);
/* 161 */     action.setScale(x, y);
/* 162 */     action.setDuration(duration);
/* 163 */     action.setInterpolation(interpolation);
/* 164 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ScaleByAction scaleBy(float amountX, float amountY) {
/* 169 */     return scaleBy(amountX, amountY, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static ScaleByAction scaleBy(float amountX, float amountY, float duration) {
/* 173 */     return scaleBy(amountX, amountY, duration, null);
/*     */   }
/*     */   
/*     */   public static ScaleByAction scaleBy(float amountX, float amountY, float duration, @Null Interpolation interpolation) {
/* 177 */     ScaleByAction action = action(ScaleByAction.class);
/* 178 */     action.setAmount(amountX, amountY);
/* 179 */     action.setDuration(duration);
/* 180 */     action.setInterpolation(interpolation);
/* 181 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static RotateToAction rotateTo(float rotation) {
/* 186 */     return rotateTo(rotation, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static RotateToAction rotateTo(float rotation, float duration) {
/* 190 */     return rotateTo(rotation, duration, null);
/*     */   }
/*     */   
/*     */   public static RotateToAction rotateTo(float rotation, float duration, @Null Interpolation interpolation) {
/* 194 */     RotateToAction action = action(RotateToAction.class);
/* 195 */     action.setRotation(rotation);
/* 196 */     action.setDuration(duration);
/* 197 */     action.setInterpolation(interpolation);
/* 198 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static RotateByAction rotateBy(float rotationAmount) {
/* 203 */     return rotateBy(rotationAmount, 0.0F, null);
/*     */   }
/*     */   
/*     */   public static RotateByAction rotateBy(float rotationAmount, float duration) {
/* 207 */     return rotateBy(rotationAmount, duration, null);
/*     */   }
/*     */   
/*     */   public static RotateByAction rotateBy(float rotationAmount, float duration, @Null Interpolation interpolation) {
/* 211 */     RotateByAction action = action(RotateByAction.class);
/* 212 */     action.setAmount(rotationAmount);
/* 213 */     action.setDuration(duration);
/* 214 */     action.setInterpolation(interpolation);
/* 215 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ColorAction color(Color color) {
/* 220 */     return color(color, 0.0F, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ColorAction color(Color color, float duration) {
/* 225 */     return color(color, duration, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static ColorAction color(Color color, float duration, @Null Interpolation interpolation) {
/* 230 */     ColorAction action = action(ColorAction.class);
/* 231 */     action.setEndColor(color);
/* 232 */     action.setDuration(duration);
/* 233 */     action.setInterpolation(interpolation);
/* 234 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static AlphaAction alpha(float a) {
/* 239 */     return alpha(a, 0.0F, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static AlphaAction alpha(float a, float duration) {
/* 244 */     return alpha(a, duration, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static AlphaAction alpha(float a, float duration, @Null Interpolation interpolation) {
/* 249 */     AlphaAction action = action(AlphaAction.class);
/* 250 */     action.setAlpha(a);
/* 251 */     action.setDuration(duration);
/* 252 */     action.setInterpolation(interpolation);
/* 253 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static AlphaAction fadeOut(float duration) {
/* 258 */     return alpha(0.0F, duration, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static AlphaAction fadeOut(float duration, @Null Interpolation interpolation) {
/* 263 */     AlphaAction action = action(AlphaAction.class);
/* 264 */     action.setAlpha(0.0F);
/* 265 */     action.setDuration(duration);
/* 266 */     action.setInterpolation(interpolation);
/* 267 */     return action;
/*     */   }
/*     */ 
/*     */   
/*     */   public static AlphaAction fadeIn(float duration) {
/* 272 */     return alpha(1.0F, duration, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public static AlphaAction fadeIn(float duration, @Null Interpolation interpolation) {
/* 277 */     AlphaAction action = action(AlphaAction.class);
/* 278 */     action.setAlpha(1.0F);
/* 279 */     action.setDuration(duration);
/* 280 */     action.setInterpolation(interpolation);
/* 281 */     return action;
/*     */   }
/*     */   
/*     */   public static VisibleAction show() {
/* 285 */     return visible(true);
/*     */   }
/*     */   
/*     */   public static VisibleAction hide() {
/* 289 */     return visible(false);
/*     */   }
/*     */   
/*     */   public static VisibleAction visible(boolean visible) {
/* 293 */     VisibleAction action = action(VisibleAction.class);
/* 294 */     action.setVisible(visible);
/* 295 */     return action;
/*     */   }
/*     */   
/*     */   public static TouchableAction touchable(Touchable touchable) {
/* 299 */     TouchableAction action = action(TouchableAction.class);
/* 300 */     action.setTouchable(touchable);
/* 301 */     return action;
/*     */   }
/*     */   
/*     */   public static RemoveActorAction removeActor() {
/* 305 */     return action(RemoveActorAction.class);
/*     */   }
/*     */   
/*     */   public static RemoveActorAction removeActor(Actor removeActor) {
/* 309 */     RemoveActorAction action = action(RemoveActorAction.class);
/* 310 */     action.setTarget(removeActor);
/* 311 */     return action;
/*     */   }
/*     */   
/*     */   public static DelayAction delay(float duration) {
/* 315 */     DelayAction action = action(DelayAction.class);
/* 316 */     action.setDuration(duration);
/* 317 */     return action;
/*     */   }
/*     */   
/*     */   public static DelayAction delay(float duration, Action delayedAction) {
/* 321 */     DelayAction action = action(DelayAction.class);
/* 322 */     action.setDuration(duration);
/* 323 */     action.setAction(delayedAction);
/* 324 */     return action;
/*     */   }
/*     */   
/*     */   public static TimeScaleAction timeScale(float scale, Action scaledAction) {
/* 328 */     TimeScaleAction action = action(TimeScaleAction.class);
/* 329 */     action.setScale(scale);
/* 330 */     action.setAction(scaledAction);
/* 331 */     return action;
/*     */   }
/*     */   
/*     */   public static SequenceAction sequence(Action action1) {
/* 335 */     SequenceAction action = action(SequenceAction.class);
/* 336 */     action.addAction(action1);
/* 337 */     return action;
/*     */   }
/*     */   
/*     */   public static SequenceAction sequence(Action action1, Action action2) {
/* 341 */     SequenceAction action = action(SequenceAction.class);
/* 342 */     action.addAction(action1);
/* 343 */     action.addAction(action2);
/* 344 */     return action;
/*     */   }
/*     */   
/*     */   public static SequenceAction sequence(Action action1, Action action2, Action action3) {
/* 348 */     SequenceAction action = action(SequenceAction.class);
/* 349 */     action.addAction(action1);
/* 350 */     action.addAction(action2);
/* 351 */     action.addAction(action3);
/* 352 */     return action;
/*     */   }
/*     */   
/*     */   public static SequenceAction sequence(Action action1, Action action2, Action action3, Action action4) {
/* 356 */     SequenceAction action = action(SequenceAction.class);
/* 357 */     action.addAction(action1);
/* 358 */     action.addAction(action2);
/* 359 */     action.addAction(action3);
/* 360 */     action.addAction(action4);
/* 361 */     return action;
/*     */   }
/*     */   
/*     */   public static SequenceAction sequence(Action action1, Action action2, Action action3, Action action4, Action action5) {
/* 365 */     SequenceAction action = action(SequenceAction.class);
/* 366 */     action.addAction(action1);
/* 367 */     action.addAction(action2);
/* 368 */     action.addAction(action3);
/* 369 */     action.addAction(action4);
/* 370 */     action.addAction(action5);
/* 371 */     return action;
/*     */   }
/*     */   
/*     */   public static SequenceAction sequence(Action... actions) {
/* 375 */     SequenceAction action = action(SequenceAction.class);
/* 376 */     for (int i = 0, n = actions.length; i < n; i++)
/* 377 */       action.addAction(actions[i]); 
/* 378 */     return action;
/*     */   }
/*     */   
/*     */   public static SequenceAction sequence() {
/* 382 */     return action(SequenceAction.class);
/*     */   }
/*     */   
/*     */   public static ParallelAction parallel(Action action1) {
/* 386 */     ParallelAction action = action(ParallelAction.class);
/* 387 */     action.addAction(action1);
/* 388 */     return action;
/*     */   }
/*     */   
/*     */   public static ParallelAction parallel(Action action1, Action action2) {
/* 392 */     ParallelAction action = action(ParallelAction.class);
/* 393 */     action.addAction(action1);
/* 394 */     action.addAction(action2);
/* 395 */     return action;
/*     */   }
/*     */   
/*     */   public static ParallelAction parallel(Action action1, Action action2, Action action3) {
/* 399 */     ParallelAction action = action(ParallelAction.class);
/* 400 */     action.addAction(action1);
/* 401 */     action.addAction(action2);
/* 402 */     action.addAction(action3);
/* 403 */     return action;
/*     */   }
/*     */   
/*     */   public static ParallelAction parallel(Action action1, Action action2, Action action3, Action action4) {
/* 407 */     ParallelAction action = action(ParallelAction.class);
/* 408 */     action.addAction(action1);
/* 409 */     action.addAction(action2);
/* 410 */     action.addAction(action3);
/* 411 */     action.addAction(action4);
/* 412 */     return action;
/*     */   }
/*     */   
/*     */   public static ParallelAction parallel(Action action1, Action action2, Action action3, Action action4, Action action5) {
/* 416 */     ParallelAction action = action(ParallelAction.class);
/* 417 */     action.addAction(action1);
/* 418 */     action.addAction(action2);
/* 419 */     action.addAction(action3);
/* 420 */     action.addAction(action4);
/* 421 */     action.addAction(action5);
/* 422 */     return action;
/*     */   }
/*     */   
/*     */   public static ParallelAction parallel(Action... actions) {
/* 426 */     ParallelAction action = action(ParallelAction.class);
/* 427 */     for (int i = 0, n = actions.length; i < n; i++)
/* 428 */       action.addAction(actions[i]); 
/* 429 */     return action;
/*     */   }
/*     */   
/*     */   public static ParallelAction parallel() {
/* 433 */     return action(ParallelAction.class);
/*     */   }
/*     */   
/*     */   public static RepeatAction repeat(int count, Action repeatedAction) {
/* 437 */     RepeatAction action = action(RepeatAction.class);
/* 438 */     action.setCount(count);
/* 439 */     action.setAction(repeatedAction);
/* 440 */     return action;
/*     */   }
/*     */   
/*     */   public static RepeatAction forever(Action repeatedAction) {
/* 444 */     RepeatAction action = action(RepeatAction.class);
/* 445 */     action.setCount(-1);
/* 446 */     action.setAction(repeatedAction);
/* 447 */     return action;
/*     */   }
/*     */   
/*     */   public static RunnableAction run(Runnable runnable) {
/* 451 */     RunnableAction action = action(RunnableAction.class);
/* 452 */     action.setRunnable(runnable);
/* 453 */     return action;
/*     */   }
/*     */   
/*     */   public static LayoutAction layout(boolean enabled) {
/* 457 */     LayoutAction action = action(LayoutAction.class);
/* 458 */     action.setLayoutEnabled(enabled);
/* 459 */     return action;
/*     */   }
/*     */   
/*     */   public static AfterAction after(Action action) {
/* 463 */     AfterAction afterAction = action(AfterAction.class);
/* 464 */     afterAction.setAction(action);
/* 465 */     return afterAction;
/*     */   }
/*     */   
/*     */   public static AddListenerAction addListener(EventListener listener, boolean capture) {
/* 469 */     AddListenerAction addAction = action(AddListenerAction.class);
/* 470 */     addAction.setListener(listener);
/* 471 */     addAction.setCapture(capture);
/* 472 */     return addAction;
/*     */   }
/*     */   
/*     */   public static AddListenerAction addListener(EventListener listener, boolean capture, Actor targetActor) {
/* 476 */     AddListenerAction addAction = action(AddListenerAction.class);
/* 477 */     addAction.setTarget(targetActor);
/* 478 */     addAction.setListener(listener);
/* 479 */     addAction.setCapture(capture);
/* 480 */     return addAction;
/*     */   }
/*     */   
/*     */   public static RemoveListenerAction removeListener(EventListener listener, boolean capture) {
/* 484 */     RemoveListenerAction addAction = action(RemoveListenerAction.class);
/* 485 */     addAction.setListener(listener);
/* 486 */     addAction.setCapture(capture);
/* 487 */     return addAction;
/*     */   }
/*     */   
/*     */   public static RemoveListenerAction removeListener(EventListener listener, boolean capture, Actor targetActor) {
/* 491 */     RemoveListenerAction addAction = action(RemoveListenerAction.class);
/* 492 */     addAction.setTarget(targetActor);
/* 493 */     addAction.setListener(listener);
/* 494 */     addAction.setCapture(capture);
/* 495 */     return addAction;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Action targeting(Actor target, Action action) {
/* 505 */     action.setTarget(target);
/* 506 */     return action;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\actions\Actions.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */