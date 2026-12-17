package potatoslayer56.miscmining.config;

import org.json.JSONObject;
import potatoslayer56.miscmining.MiscMining;
import java.util.Map;

import static potatoslayer56.miscmining.ShaftParty.getDefaultShaftTypes;


public class ShaftOptions {
  public int umberCount;
  public int tungCount;
  public Map<String, Integer> shaftTypes;
  public boolean active;

  public ShaftOptions(int umberCount, int tungCount, Map<String, Integer> shaftTypes, boolean active) {
    this.umberCount = umberCount;
    this.tungCount = tungCount;
    this.shaftTypes = shaftTypes;
    this.active = active;
  }

  public JSONObject toJson() {
    JSONObject json = new JSONObject();
    json.put("umberCount",umberCount);
    json.put("tungCount",tungCount);
    json.put("active",active);
    json.put("shaftTypes",shaftTypes);
    return json;
  }

  public static ShaftOptions fromJson(JSONObject json) {
    ShaftOptions shaftOptions = new ShaftOptions(0,0,getDefaultShaftTypes(),false);
    try {
      shaftOptions.umberCount = json.getInt("umberCount");
      shaftOptions.tungCount = json.getInt("tungCount");
      shaftOptions.active = json.getBoolean("active");
      json.getJSONObject("shaftTypes").toMap().forEach((shaft, count) -> {
        if (shaftOptions.shaftTypes.containsKey(shaft)) {
          shaftOptions.shaftTypes.replace(shaft, (int) count);
        }
        shaftOptions.shaftTypes.put(shaft, (int) count);
      });
    } catch (Exception _) {
      MiscMining.log("Error in shaft options, setting default");
    }
    return shaftOptions;
  }
}
