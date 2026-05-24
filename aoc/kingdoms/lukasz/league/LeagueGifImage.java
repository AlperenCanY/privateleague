package aoc.kingdoms.lukasz.league;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.textures.Image;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.Texture.TextureWrap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.stream.ImageInputStream;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class LeagueGifImage extends Image {
  private final Texture[] frames;
  private final int[] frameEnds;
  private final int totalDurationMs;
  private final long startedAtMs;

  private LeagueGifImage(Texture[] frames, int[] delays) {
    super(frames[0], TextureFilter.Linear, TextureWrap.ClampToEdge);
    this.frames = frames;
    this.frameEnds = new int[delays.length];
    int total = 0;
    for (int i = 0; i < delays.length; ++i) {
      total += Math.max(20, delays[i]);
      this.frameEnds[i] = total;
      frames[i].setFilter(TextureFilter.Linear, TextureFilter.Linear);
      frames[i].setWrap(TextureWrap.ClampToEdge, TextureWrap.ClampToEdge);
    }
    this.totalDurationMs = Math.max(20, total);
    this.startedAtMs = System.currentTimeMillis();
  }

  public static Image load(FileHandle file) {
    try {
      GifFrames gifFrames = decode(file);
      if (gifFrames == null || gifFrames.frames.length <= 0) {
        return null;
      }
      if (gifFrames.frames.length == 1) {
        return new Image(gifFrames.frames[0], TextureFilter.Linear, TextureWrap.ClampToEdge);
      }
      return new LeagueGifImage(gifFrames.frames, gifFrames.delays);
    } catch (Throwable ex) {
      CFG.exceptionStack(ex);
      return null;
    }
  }

  public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int nHeight) {
    Texture frame = this.frames[getFrameIndex()];
    oSB.draw(frame, nPosX, -(nPosY + nHeight), nWidth, nHeight);
  }

  public void dispose() {
    Texture baseTexture = getTexture();
    for (int i = 0; i < this.frames.length; ++i) {
      if (this.frames[i] != null && this.frames[i] != baseTexture) {
        this.frames[i].dispose();
      }
    }
    super.dispose();
  }

  private int getFrameIndex() {
    int elapsed = (int)((System.currentTimeMillis() - this.startedAtMs) % this.totalDurationMs);
    for (int i = 0; i < this.frameEnds.length; ++i) {
      if (elapsed < this.frameEnds[i]) {
        return i;
      }
    }
    return this.frameEnds.length - 1;
  }

  private static GifFrames decode(FileHandle file) throws Exception {
    Iterator<ImageReader> readers = ImageIO.getImageReadersByFormatName("gif");
    if (!readers.hasNext()) {
      return null;
    }

    ImageReader reader = readers.next();
    try (InputStream input = file.read(); ImageInputStream stream = ImageIO.createImageInputStream(input)) {
      reader.setInput(stream, false);
      int frameCount = reader.getNumImages(true);
      if (frameCount <= 0) {
        return null;
      }

      int width = getLogicalScreenValue(reader.getStreamMetadata(), "logicalScreenWidth");
      int height = getLogicalScreenValue(reader.getStreamMetadata(), "logicalScreenHeight");
      if (width <= 0 || height <= 0) {
        BufferedImage first = reader.read(0);
        width = first.getWidth();
        height = first.getHeight();
      }

      BufferedImage canvas = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
      Graphics2D graphics = canvas.createGraphics();
      List<Texture> textures = new ArrayList<Texture>();
      List<Integer> delays = new ArrayList<Integer>();

      for (int i = 0; i < frameCount; ++i) {
        FrameMeta meta = readFrameMeta(reader.getImageMetadata(i));
        BufferedImage beforeFrame = null;
        if ("restoreToPrevious".equals(meta.disposalMethod)) {
          beforeFrame = copy(canvas);
        }

        BufferedImage frame = reader.read(i);
        graphics.drawImage(frame, meta.x, meta.y, null);
        textures.add(toTexture(copy(canvas)));
        delays.add(meta.delayMs);

        if ("restoreToBackgroundColor".equals(meta.disposalMethod)) {
          graphics.setComposite(AlphaComposite.Clear);
          graphics.fillRect(meta.x, meta.y, Math.max(1, meta.width), Math.max(1, meta.height));
          graphics.setComposite(AlphaComposite.SrcOver);
        } else if (beforeFrame != null) {
          graphics.dispose();
          canvas = beforeFrame;
          graphics = canvas.createGraphics();
        }
      }

      graphics.dispose();
      Texture[] frameArray = textures.toArray(new Texture[0]);
      int[] delayArray = new int[delays.size()];
      for (int i = 0; i < delays.size(); ++i) {
        delayArray[i] = delays.get(i);
      }
      return new GifFrames(frameArray, delayArray);
    } finally {
      reader.dispose();
    }
  }

  private static Texture toTexture(BufferedImage image) {
    Pixmap pixmap = new Pixmap(image.getWidth(), image.getHeight(), Pixmap.Format.RGBA8888);
    ByteBuffer pixels = pixmap.getPixels();
    for (int y = 0; y < image.getHeight(); ++y) {
      for (int x = 0; x < image.getWidth(); ++x) {
        int argb = image.getRGB(x, y);
        pixels.put((byte)((argb >> 16) & 255));
        pixels.put((byte)((argb >> 8) & 255));
        pixels.put((byte)(argb & 255));
        pixels.put((byte)((argb >> 24) & 255));
      }
    }
    pixels.flip();
    Texture texture = new Texture(pixmap);
    texture.setFilter(TextureFilter.Linear, TextureFilter.Linear);
    texture.setWrap(TextureWrap.ClampToEdge, TextureWrap.ClampToEdge);
    pixmap.dispose();
    return texture;
  }

  private static BufferedImage copy(BufferedImage source) {
    BufferedImage copy = new BufferedImage(source.getWidth(), source.getHeight(), BufferedImage.TYPE_INT_ARGB);
    Graphics2D graphics = copy.createGraphics();
    graphics.drawImage(source, 0, 0, null);
    graphics.dispose();
    return copy;
  }

  private static int getLogicalScreenValue(IIOMetadata metadata, String attribute) {
    try {
      Node root = metadata.getAsTree("javax_imageio_gif_stream_1.0");
      Node descriptor = findNode(root, "LogicalScreenDescriptor");
      return parseInt(getAttribute(descriptor, attribute, "0"), 0);
    } catch (Exception ex) {
      return 0;
    }
  }

  private static FrameMeta readFrameMeta(IIOMetadata metadata) {
    FrameMeta meta = new FrameMeta();
    try {
      Node root = metadata.getAsTree("javax_imageio_gif_image_1.0");
      Node control = findNode(root, "GraphicControlExtension");
      meta.delayMs = Math.max(20, parseInt(getAttribute(control, "delayTime", "10"), 10) * 10);
      meta.disposalMethod = getAttribute(control, "disposalMethod", "none");

      Node descriptor = findNode(root, "ImageDescriptor");
      meta.x = parseInt(getAttribute(descriptor, "imageLeftPosition", "0"), 0);
      meta.y = parseInt(getAttribute(descriptor, "imageTopPosition", "0"), 0);
      meta.width = parseInt(getAttribute(descriptor, "imageWidth", "1"), 1);
      meta.height = parseInt(getAttribute(descriptor, "imageHeight", "1"), 1);
    } catch (Exception ex) {
      meta.delayMs = 100;
    }
    return meta;
  }

  private static Node findNode(Node root, String name) {
    if (root == null) {
      return null;
    }
    for (Node child = root.getFirstChild(); child != null; child = child.getNextSibling()) {
      if (name.equals(child.getNodeName())) {
        return child;
      }
      Node found = findNode(child, name);
      if (found != null) {
        return found;
      }
    }
    return null;
  }

  private static String getAttribute(Node node, String name, String fallback) {
    if (node == null) {
      return fallback;
    }
    NamedNodeMap attributes = node.getAttributes();
    if (attributes == null) {
      return fallback;
    }
    Node attribute = attributes.getNamedItem(name);
    return attribute == null ? fallback : attribute.getNodeValue();
  }

  private static int parseInt(String value, int fallback) {
    try {
      return Integer.parseInt(value);
    } catch (Exception ex) {
      return fallback;
    }
  }

  private static final class FrameMeta {
    int x = 0;
    int y = 0;
    int width = 1;
    int height = 1;
    int delayMs = 100;
    String disposalMethod = "none";
  }

  private static final class GifFrames {
    final Texture[] frames;
    final int[] delays;

    GifFrames(Texture[] frames, int[] delays) {
      this.frames = frames;
      this.delays = delays;
    }
  }
}
