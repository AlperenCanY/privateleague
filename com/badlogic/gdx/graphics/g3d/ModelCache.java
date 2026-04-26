/*     */ package com.badlogic.gdx.graphics.g3d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Camera;
/*     */ import com.badlogic.gdx.graphics.Mesh;
/*     */ import com.badlogic.gdx.graphics.VertexAttributes;
/*     */ import com.badlogic.gdx.graphics.g3d.model.MeshPart;
/*     */ import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
/*     */ import com.badlogic.gdx.graphics.g3d.utils.RenderableSorter;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.FlushablePool;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Pool;
/*     */ import java.util.Comparator;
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
/*     */ 
/*     */ public class ModelCache
/*     */   implements Disposable, RenderableProvider
/*     */ {
/*     */   public static class SimpleMeshPool
/*     */     implements MeshPool
/*     */   {
/*  62 */     private Array<Mesh> freeMeshes = new Array();
/*  63 */     private Array<Mesh> usedMeshes = new Array();
/*     */ 
/*     */     
/*     */     public void flush() {
/*  67 */       this.freeMeshes.addAll(this.usedMeshes);
/*  68 */       this.usedMeshes.clear();
/*     */     }
/*     */ 
/*     */     
/*     */     public Mesh obtain(VertexAttributes vertexAttributes, int vertexCount, int indexCount) {
/*  73 */       for (int i = 0, n = this.freeMeshes.size; i < n; i++) {
/*  74 */         Mesh mesh = (Mesh)this.freeMeshes.get(i);
/*  75 */         if (mesh.getVertexAttributes().equals(vertexAttributes) && mesh.getMaxVertices() >= vertexCount && mesh
/*  76 */           .getMaxIndices() >= indexCount) {
/*  77 */           this.freeMeshes.removeIndex(i);
/*  78 */           this.usedMeshes.add(mesh);
/*  79 */           return mesh;
/*     */         } 
/*     */       } 
/*  82 */       vertexCount = 65536;
/*  83 */       indexCount = Math.max(vertexCount, 1 << 32 - Integer.numberOfLeadingZeros(indexCount - 1));
/*  84 */       Mesh result = new Mesh(false, vertexCount, indexCount, vertexAttributes);
/*  85 */       this.usedMeshes.add(result);
/*  86 */       return result;
/*     */     }
/*     */     
/*     */     public void dispose() {
/*     */       Array.ArrayIterator<Mesh> arrayIterator;
/*  91 */       for (arrayIterator = this.usedMeshes.iterator(); arrayIterator.hasNext(); ) { Mesh m = arrayIterator.next();
/*  92 */         m.dispose(); }
/*  93 */        this.usedMeshes.clear();
/*  94 */       for (arrayIterator = this.freeMeshes.iterator(); arrayIterator.hasNext(); ) { Mesh m = arrayIterator.next();
/*  95 */         m.dispose(); }
/*  96 */        this.freeMeshes.clear();
/*     */     }
/*     */   }
/*     */   
/*     */   public static class TightMeshPool
/*     */     implements MeshPool
/*     */   {
/* 103 */     private Array<Mesh> freeMeshes = new Array();
/* 104 */     private Array<Mesh> usedMeshes = new Array();
/*     */ 
/*     */     
/*     */     public void flush() {
/* 108 */       this.freeMeshes.addAll(this.usedMeshes);
/* 109 */       this.usedMeshes.clear();
/*     */     }
/*     */ 
/*     */     
/*     */     public Mesh obtain(VertexAttributes vertexAttributes, int vertexCount, int indexCount) {
/* 114 */       for (int i = 0, n = this.freeMeshes.size; i < n; i++) {
/* 115 */         Mesh mesh = (Mesh)this.freeMeshes.get(i);
/* 116 */         if (mesh.getVertexAttributes().equals(vertexAttributes) && mesh.getMaxVertices() == vertexCount && mesh
/* 117 */           .getMaxIndices() == indexCount) {
/* 118 */           this.freeMeshes.removeIndex(i);
/* 119 */           this.usedMeshes.add(mesh);
/* 120 */           return mesh;
/*     */         } 
/*     */       } 
/* 123 */       Mesh result = new Mesh(true, vertexCount, indexCount, vertexAttributes);
/* 124 */       this.usedMeshes.add(result);
/* 125 */       return result;
/*     */     }
/*     */     
/*     */     public void dispose() {
/*     */       Array.ArrayIterator<Mesh> arrayIterator;
/* 130 */       for (arrayIterator = this.usedMeshes.iterator(); arrayIterator.hasNext(); ) { Mesh m = arrayIterator.next();
/* 131 */         m.dispose(); }
/* 132 */        this.usedMeshes.clear();
/* 133 */       for (arrayIterator = this.freeMeshes.iterator(); arrayIterator.hasNext(); ) { Mesh m = arrayIterator.next();
/* 134 */         m.dispose(); }
/* 135 */        this.freeMeshes.clear();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Sorter
/*     */     implements RenderableSorter, Comparator<Renderable>
/*     */   {
/*     */     public void sort(Camera camera, Array<Renderable> renderables) {
/* 145 */       renderables.sort(this);
/*     */     }
/*     */ 
/*     */     
/*     */     public int compare(Renderable arg0, Renderable arg1) {
/* 150 */       VertexAttributes va0 = arg0.meshPart.mesh.getVertexAttributes();
/* 151 */       VertexAttributes va1 = arg1.meshPart.mesh.getVertexAttributes();
/* 152 */       int vc = va0.compareTo(va1);
/* 153 */       if (vc == 0) {
/* 154 */         int mc = arg0.material.compareTo(arg1.material);
/* 155 */         if (mc == 0) {
/* 156 */           return arg0.meshPart.primitiveType - arg1.meshPart.primitiveType;
/*     */         }
/* 158 */         return mc;
/*     */       } 
/* 160 */       return vc;
/*     */     }
/*     */   }
/*     */   
/* 164 */   private Array<Renderable> renderables = new Array();
/* 165 */   private FlushablePool<Renderable> renderablesPool = new FlushablePool<Renderable>()
/*     */     {
/*     */       protected Renderable newObject() {
/* 168 */         return new Renderable();
/*     */       }
/*     */     };
/* 171 */   private FlushablePool<MeshPart> meshPartPool = new FlushablePool<MeshPart>()
/*     */     {
/*     */       protected MeshPart newObject() {
/* 174 */         return new MeshPart();
/*     */       }
/*     */     };
/*     */   
/* 178 */   private Array<Renderable> items = new Array();
/* 179 */   private Array<Renderable> tmp = new Array();
/*     */   
/*     */   private MeshBuilder meshBuilder;
/*     */   
/*     */   private boolean building;
/*     */   
/*     */   private RenderableSorter sorter;
/*     */   private MeshPool meshPool;
/*     */   private Camera camera;
/*     */   
/*     */   public ModelCache() {
/* 190 */     this(new Sorter(), new SimpleMeshPool());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelCache(RenderableSorter sorter, MeshPool meshPool) {
/* 198 */     this.sorter = sorter;
/* 199 */     this.meshPool = meshPool;
/* 200 */     this.meshBuilder = new MeshBuilder();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void begin() {
/* 208 */     begin(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void begin(Camera camera) {
/* 217 */     if (this.building) throw new GdxRuntimeException("Call end() after calling begin()"); 
/* 218 */     this.building = true;
/*     */     
/* 220 */     this.camera = camera;
/* 221 */     this.renderablesPool.flush();
/* 222 */     this.renderables.clear();
/* 223 */     this.items.clear();
/* 224 */     this.meshPartPool.flush();
/* 225 */     this.meshPool.flush();
/*     */   }
/*     */   
/*     */   private Renderable obtainRenderable(Material material, int primitiveType) {
/* 229 */     Renderable result = (Renderable)this.renderablesPool.obtain();
/* 230 */     result.bones = null;
/* 231 */     result.environment = null;
/* 232 */     result.material = material;
/* 233 */     result.meshPart.mesh = null;
/* 234 */     result.meshPart.offset = 0;
/* 235 */     result.meshPart.size = 0;
/* 236 */     result.meshPart.primitiveType = primitiveType;
/* 237 */     result.meshPart.center.set(0.0F, 0.0F, 0.0F);
/* 238 */     result.meshPart.halfExtents.set(0.0F, 0.0F, 0.0F);
/* 239 */     result.meshPart.radius = -1.0F;
/* 240 */     result.shader = null;
/* 241 */     result.userData = null;
/* 242 */     result.worldTransform.idt();
/* 243 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void end() {
/* 250 */     if (!this.building) throw new GdxRuntimeException("Call begin() prior to calling end()"); 
/* 251 */     this.building = false;
/*     */     
/* 253 */     if (this.items.size == 0)
/* 254 */       return;  this.sorter.sort(this.camera, this.items);
/*     */     
/* 256 */     int itemCount = this.items.size;
/* 257 */     int initCount = this.renderables.size;
/*     */     
/* 259 */     Renderable first = (Renderable)this.items.get(0);
/* 260 */     VertexAttributes vertexAttributes = first.meshPart.mesh.getVertexAttributes();
/* 261 */     Material material = first.material;
/* 262 */     int primitiveType = first.meshPart.primitiveType;
/* 263 */     int offset = this.renderables.size;
/*     */     
/* 265 */     this.meshBuilder.begin(vertexAttributes);
/* 266 */     MeshPart part = this.meshBuilder.part("", primitiveType, (MeshPart)this.meshPartPool.obtain());
/* 267 */     this.renderables.add(obtainRenderable(material, primitiveType));
/*     */     
/* 269 */     for (int i = 0, n = this.items.size; i < n; i++) {
/* 270 */       Renderable renderable = (Renderable)this.items.get(i);
/* 271 */       VertexAttributes va = renderable.meshPart.mesh.getVertexAttributes();
/* 272 */       Material mat = renderable.material;
/* 273 */       int pt = renderable.meshPart.primitiveType;
/*     */       
/* 275 */       boolean sameAttributes = va.equals(vertexAttributes);
/* 276 */       boolean indexedMesh = (renderable.meshPart.mesh.getNumIndices() > 0);
/* 277 */       int verticesToAdd = indexedMesh ? renderable.meshPart.mesh.getNumVertices() : renderable.meshPart.size;
/* 278 */       boolean canHoldVertices = (this.meshBuilder.getNumVertices() + verticesToAdd <= 65536);
/* 279 */       boolean sameMesh = (sameAttributes && canHoldVertices);
/* 280 */       boolean samePart = (sameMesh && pt == primitiveType && mat.same(material, true));
/*     */       
/* 282 */       if (!samePart) {
/* 283 */         if (!sameMesh) {
/* 284 */           Mesh mesh1 = this.meshBuilder.end(this.meshPool.obtain(vertexAttributes, this.meshBuilder.getNumVertices(), this.meshBuilder
/* 285 */                 .getNumIndices()));
/* 286 */           while (offset < this.renderables.size)
/* 287 */             ((Renderable)this.renderables.get(offset++)).meshPart.mesh = mesh1; 
/* 288 */           this.meshBuilder.begin(vertexAttributes = va);
/*     */         } 
/*     */         
/* 291 */         MeshPart newPart = this.meshBuilder.part("", pt, (MeshPart)this.meshPartPool.obtain());
/* 292 */         Renderable renderable1 = (Renderable)this.renderables.get(this.renderables.size - 1);
/* 293 */         renderable1.meshPart.offset = part.offset;
/* 294 */         renderable1.meshPart.size = part.size;
/* 295 */         part = newPart;
/*     */         
/* 297 */         this.renderables.add(obtainRenderable(material = mat, primitiveType = pt));
/*     */       } 
/*     */       
/* 300 */       this.meshBuilder.setVertexTransform(renderable.worldTransform);
/* 301 */       this.meshBuilder.addMesh(renderable.meshPart.mesh, renderable.meshPart.offset, renderable.meshPart.size);
/*     */     } 
/*     */     
/* 304 */     Mesh mesh = this.meshBuilder.end(this.meshPool.obtain(vertexAttributes, this.meshBuilder.getNumVertices(), this.meshBuilder
/* 305 */           .getNumIndices()));
/* 306 */     while (offset < this.renderables.size) {
/* 307 */       ((Renderable)this.renderables.get(offset++)).meshPart.mesh = mesh;
/*     */     }
/* 309 */     Renderable previous = (Renderable)this.renderables.get(this.renderables.size - 1);
/* 310 */     previous.meshPart.offset = part.offset;
/* 311 */     previous.meshPart.size = part.size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void add(Renderable renderable) {
/* 322 */     if (!this.building) throw new GdxRuntimeException("Can only add items to the ModelCache in between .begin() and .end()"); 
/* 323 */     if (renderable.bones == null) {
/* 324 */       this.items.add(renderable);
/*     */     } else {
/* 326 */       this.renderables.add(renderable);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void add(RenderableProvider renderableProvider) {
/* 331 */     renderableProvider.getRenderables(this.tmp, (Pool<Renderable>)this.renderablesPool);
/* 332 */     for (int i = 0, n = this.tmp.size; i < n; i++)
/* 333 */       add((Renderable)this.tmp.get(i)); 
/* 334 */     this.tmp.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T extends RenderableProvider> void add(Iterable<T> renderableProviders) {
/* 339 */     for (RenderableProvider renderableProvider : renderableProviders) {
/* 340 */       add(renderableProvider);
/*     */     }
/*     */   }
/*     */   
/*     */   public void getRenderables(Array<Renderable> renderables, Pool<Renderable> pool) {
/* 345 */     if (this.building) throw new GdxRuntimeException("Cannot render a ModelCache in between .begin() and .end()"); 
/* 346 */     for (Array.ArrayIterator<Renderable> arrayIterator = this.renderables.iterator(); arrayIterator.hasNext(); ) { Renderable r = arrayIterator.next();
/* 347 */       r.shader = null;
/* 348 */       r.environment = null; }
/*     */     
/* 350 */     renderables.addAll(this.renderables);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 355 */     if (this.building) throw new GdxRuntimeException("Cannot dispose a ModelCache in between .begin() and .end()"); 
/* 356 */     this.meshPool.dispose();
/*     */   }
/*     */   
/*     */   public static interface MeshPool extends Disposable {
/*     */     Mesh obtain(VertexAttributes param1VertexAttributes, int param1Int1, int param1Int2);
/*     */     
/*     */     void flush();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\ModelCache.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */