/*     */ package com.badlogic.gdx.graphics.g3d.particles;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.reflect.ArrayReflection;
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
/*     */ public class ParallelArray
/*     */ {
/*     */   Array<Channel> arrays;
/*     */   public int capacity;
/*     */   public int size;
/*     */   
/*     */   public static class ChannelDescriptor
/*     */   {
/*     */     public int id;
/*     */     public Class<?> type;
/*     */     public int count;
/*     */     
/*     */     public ChannelDescriptor(int id, Class<?> type, int count) {
/*  37 */       this.id = id;
/*  38 */       this.type = type;
/*  39 */       this.count = count;
/*     */     }
/*     */   }
/*     */   
/*     */   public abstract class Channel
/*     */   {
/*     */     public int id;
/*     */     public Object data;
/*     */     public int strideSize;
/*     */     
/*     */     public Channel(int id, Object data, int strideSize) {
/*  50 */       this.id = id;
/*  51 */       this.strideSize = strideSize;
/*  52 */       this.data = data;
/*     */     }
/*     */     
/*     */     public abstract void add(int param1Int, Object... param1VarArgs);
/*     */     
/*     */     public abstract void swap(int param1Int1, int param1Int2);
/*     */     
/*     */     protected abstract void setCapacity(int param1Int);
/*     */   }
/*     */   
/*     */   public static interface ChannelInitializer<T extends Channel> {
/*     */     void init(T param1T);
/*     */   }
/*     */   
/*     */   public class FloatChannel
/*     */     extends Channel {
/*     */     public float[] data;
/*     */     
/*     */     public FloatChannel(int id, int strideSize, int size) {
/*  71 */       super(id, new float[size * strideSize], strideSize);
/*  72 */       this.data = (float[])super.data;
/*     */     }
/*     */ 
/*     */     
/*     */     public void add(int index, Object... objects) {
/*  77 */       for (int i = this.strideSize * ParallelArray.this.size, c = i + this.strideSize, k = 0; i < c; i++, k++) {
/*  78 */         this.data[i] = ((Float)objects[k]).floatValue();
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void swap(int i, int k) {
/*  85 */       i = this.strideSize * i;
/*  86 */       k = this.strideSize * k;
/*  87 */       for (int c = i + this.strideSize; i < c; i++, k++) {
/*  88 */         float t = this.data[i];
/*  89 */         this.data[i] = this.data[k];
/*  90 */         this.data[k] = t;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void setCapacity(int requiredCapacity) {
/*  96 */       float[] newData = new float[this.strideSize * requiredCapacity];
/*  97 */       System.arraycopy(this.data, 0, newData, 0, Math.min(this.data.length, newData.length));
/*  98 */       this.data = newData;
/*     */     }
/*     */   }
/*     */   
/*     */   public class IntChannel extends Channel {
/*     */     public int[] data;
/*     */     
/*     */     public IntChannel(int id, int strideSize, int size) {
/* 106 */       super(id, new int[size * strideSize], strideSize);
/* 107 */       this.data = (int[])super.data;
/*     */     }
/*     */ 
/*     */     
/*     */     public void add(int index, Object... objects) {
/* 112 */       for (int i = this.strideSize * ParallelArray.this.size, c = i + this.strideSize, k = 0; i < c; i++, k++) {
/* 113 */         this.data[i] = ((Integer)objects[k]).intValue();
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void swap(int i, int k) {
/* 120 */       i = this.strideSize * i;
/* 121 */       k = this.strideSize * k;
/* 122 */       for (int c = i + this.strideSize; i < c; i++, k++) {
/* 123 */         int t = this.data[i];
/* 124 */         this.data[i] = this.data[k];
/* 125 */         this.data[k] = t;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void setCapacity(int requiredCapacity) {
/* 131 */       int[] newData = new int[this.strideSize * requiredCapacity];
/* 132 */       System.arraycopy(this.data, 0, newData, 0, Math.min(this.data.length, newData.length));
/* 133 */       this.data = newData;
/*     */     }
/*     */   }
/*     */   
/*     */   public class ObjectChannel<T>
/*     */     extends Channel {
/*     */     Class<T> componentType;
/*     */     public T[] data;
/*     */     
/*     */     public ObjectChannel(int id, int strideSize, int size, Class<T> type) {
/* 143 */       super(id, ArrayReflection.newInstance(type, size * strideSize), strideSize);
/* 144 */       this.componentType = type;
/* 145 */       this.data = (T[])super.data;
/*     */     }
/*     */ 
/*     */     
/*     */     public void add(int index, Object... objects) {
/* 150 */       for (int i = this.strideSize * ParallelArray.this.size, c = i + this.strideSize, k = 0; i < c; i++, k++) {
/* 151 */         this.data[i] = (T)objects[k];
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void swap(int i, int k) {
/* 158 */       i = this.strideSize * i;
/* 159 */       k = this.strideSize * k;
/* 160 */       for (int c = i + this.strideSize; i < c; i++, k++) {
/* 161 */         T t = this.data[i];
/* 162 */         this.data[i] = this.data[k];
/* 163 */         this.data[k] = t;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void setCapacity(int requiredCapacity) {
/* 169 */       T[] newData = (T[])ArrayReflection.newInstance(this.componentType, this.strideSize * requiredCapacity);
/* 170 */       System.arraycopy(this.data, 0, newData, 0, Math.min(this.data.length, newData.length));
/* 171 */       this.data = newData;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ParallelArray(int capacity) {
/* 183 */     this.arrays = new Array(false, 2, Channel.class);
/* 184 */     this.capacity = capacity;
/* 185 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T extends Channel> T addChannel(ChannelDescriptor channelDescriptor) {
/* 191 */     return addChannel(channelDescriptor, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T extends Channel> T addChannel(ChannelDescriptor channelDescriptor, ChannelInitializer<T> initializer) {
/* 198 */     T channel = getChannel(channelDescriptor);
/* 199 */     if (channel == null) {
/* 200 */       channel = allocateChannel(channelDescriptor);
/* 201 */       if (initializer != null) initializer.init(channel); 
/* 202 */       this.arrays.add(channel);
/*     */     } 
/* 204 */     return channel;
/*     */   }
/*     */ 
/*     */   
/*     */   private <T extends Channel> T allocateChannel(ChannelDescriptor channelDescriptor) {
/* 209 */     if (channelDescriptor.type == float.class)
/* 210 */       return (T)new FloatChannel(channelDescriptor.id, channelDescriptor.count, this.capacity); 
/* 211 */     if (channelDescriptor.type == int.class) {
/* 212 */       return (T)new IntChannel(channelDescriptor.id, channelDescriptor.count, this.capacity);
/*     */     }
/* 214 */     return (T)new ObjectChannel(channelDescriptor.id, channelDescriptor.count, this.capacity, channelDescriptor.type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> void removeArray(int id) {
/* 220 */     this.arrays.removeIndex(findIndex(id));
/*     */   }
/*     */   
/*     */   private int findIndex(int id) {
/* 224 */     for (int i = 0; i < this.arrays.size; i++) {
/* 225 */       Channel array = ((Channel[])this.arrays.items)[i];
/* 226 */       if (array.id == id) return i; 
/*     */     } 
/* 228 */     return -1;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addElement(Object... values) {
/* 235 */     if (this.size == this.capacity) throw new GdxRuntimeException("Capacity reached, cannot add other elements");
/*     */     
/* 237 */     int k = 0;
/* 238 */     for (Array.ArrayIterator<Channel> arrayIterator = this.arrays.iterator(); arrayIterator.hasNext(); ) { Channel strideArray = arrayIterator.next();
/* 239 */       strideArray.add(k, values);
/* 240 */       k += strideArray.strideSize; }
/*     */     
/* 242 */     this.size++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeElement(int index) {
/* 247 */     int last = this.size - 1;
/*     */     
/* 249 */     for (Array.ArrayIterator<Channel> arrayIterator = this.arrays.iterator(); arrayIterator.hasNext(); ) { Channel strideArray = arrayIterator.next();
/* 250 */       strideArray.swap(index, last); }
/*     */     
/* 252 */     this.size = last;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T extends Channel> T getChannel(ChannelDescriptor descriptor) {
/* 258 */     for (Array.ArrayIterator<Channel> arrayIterator = this.arrays.iterator(); arrayIterator.hasNext(); ) { Channel array = arrayIterator.next();
/* 259 */       if (array.id == descriptor.id) return (T)array;  }
/*     */     
/* 261 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 266 */     this.arrays.clear();
/* 267 */     this.size = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCapacity(int requiredCapacity) {
/* 273 */     if (this.capacity != requiredCapacity) {
/* 274 */       for (Array.ArrayIterator<Channel> arrayIterator = this.arrays.iterator(); arrayIterator.hasNext(); ) { Channel channel = arrayIterator.next();
/* 275 */         channel.setCapacity(requiredCapacity); }
/*     */       
/* 277 */       this.capacity = requiredCapacity;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\ParallelArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */