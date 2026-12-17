package potatoslayer56.miscmining.config;

import org.joml.Vector2i;

import java.util.HashMap;
import java.util.Map;

public class Variables {
  public static boolean shamelessPlug = false;
  public static boolean crystalNotify = false;
  public static boolean lowToolsNotify = false;
  public static boolean updateChecker = true;
  public static boolean nucRunPBTracking = false;
  public static long nucRunPB = 99999999;
  public static boolean moleRemind = false;
  public static boolean dayCounter;
  public static Vector2i dayCounterPosition = new Vector2i(100,100);
  public static boolean parseChatWaypoints = true;
  public static boolean balSpawningMessage = false;
  public static boolean autoNucleusWarp = false;
  public static Map<String, Integer> guiColours = new HashMap<>();
  public static Map<String, Integer> waypointColours = new HashMap<>();
  public static boolean removeClippedOverlay = false;
  public static boolean shaftAnnounce = false;

  public static Map<String, Integer> defaultGuiColours() {
    Map<String, Integer> config = new HashMap<>();
    config.put("background",0xFF232226);
    config.put("accent",0xFF50B283);
    config.put("text",0xFFFFFFFF);
    config.put("hoverBackground",0xFF3D3C42);
    return config;
  }

  public static Map<String, Integer> defaultWaypointColours() {
    Map<String, Integer> config = new HashMap<>();
    config.put("jungleCheese",0xFF00FF00);
    config.put("bal",0xFFFF0000);
    config.put("chat",0xFF0000FF);
    return config;
  }
}
