package potatoslayer56.miscmining.config;

import org.json.JSONException;
import org.json.JSONObject;
import potatoslayer56.miscmining.LapisParty;
import potatoslayer56.miscmining.MiscMining;
import potatoslayer56.miscmining.ShaftParty;

import java.io.*;
import java.util.HashMap;

public class SaveLoad {

  public static String configPath = "config/miscmining.json";

  public static void save(){
    JSONObject jsonData = new JSONObject();
    jsonData.put("crystalnotify", Variables.crystalNotify);
    jsonData.put("shamelessplug", Variables.shamelessPlug);
    jsonData.put("lowtoolsnotify", Variables.lowToolsNotify);
    jsonData.put("updatechecker", Variables.updateChecker);
    jsonData.put("nucrunpbtracking", Variables.nucRunPBTracking);
    jsonData.put("nucrunpb", Variables.nucRunPB);
    jsonData.put("moleremind", Variables.moleRemind);
    jsonData.put("daycounter", Variables.dayCounter);
    jsonData.put("daycounterposx", Variables.dayCounterPosition.x);
    jsonData.put("daycounterposy", Variables.dayCounterPosition.y);
    jsonData.put("lapisparty", LapisParty.inLapisParty);
    jsonData.put("parsechatwaypoints", Variables.parseChatWaypoints);
    jsonData.put("autonucleuswarp", Variables.autoNucleusWarp);
    jsonData.put("balspawning", Variables.balSpawningMessage);
    jsonData.put("guicolours", Variables.guiColours);
    jsonData.put("waypointcolours", Variables.waypointColours);
    jsonData.put("clippedoverlay", Variables.removeClippedOverlay);
    jsonData.put("shaftannounce",Variables.shaftAnnounce);
    JSONObject partyMembers = new JSONObject();
    ShaftParty.shaftPartyMembers.forEach((member, options) -> {
      partyMembers.put(member,options.toJson());
    });
    jsonData.put("shaftpartymembers",partyMembers);
    String jsonString = jsonData.toString();
    try {
      FileWriter fileWriter = new FileWriter(configPath);
      fileWriter.write(jsonString);
      fileWriter.close();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  public static void load(){

    JSONObject jsonData;

    try {
      File configFile = new File(configPath);
      BufferedReader bufferedReader = new BufferedReader(new FileReader(configFile));
      StringBuilder data = new StringBuilder();
      String st;

      while ((st = bufferedReader.readLine()) != null){
        data.append(st);
      }

      jsonData = new JSONObject(data.toString());

    } catch (Exception e) {
      MiscMining.log("Error reading file, setting default");
      save();
      return;
    }

      try { Variables.crystalNotify = jsonData.getBoolean("crystalnotify"); } catch (JSONException e) { MiscMining.log("Crystal Notify missing from config"); }
      try { Variables.shamelessPlug = jsonData.getBoolean("shamelessplug"); } catch (JSONException e) { MiscMining.log("Shameless Plug missing from config"); }
      try { Variables.lowToolsNotify = jsonData.getBoolean("lowtoolsnotify"); } catch (JSONException e) { MiscMining.log("Low Tools missing from config"); }
      try { Variables.updateChecker = jsonData.getBoolean("updatechecker"); } catch (JSONException e) { MiscMining.log("Update Checker missing from config"); }
      try { Variables.moleRemind = jsonData.getBoolean("moleremind"); } catch (JSONException e) { MiscMining.log("Mole Remind missing from config"); }
      try { Variables.nucRunPBTracking = jsonData.getBoolean("nucrunpbtracking"); } catch (JSONException e) { MiscMining.log("PB Tracking missing from config"); }
      try { Variables.nucRunPB = jsonData.getLong("nucrunpb"); } catch (JSONException e) { MiscMining.log("PB missing from config"); }
      try { Variables.dayCounter = jsonData.getBoolean("daycounter"); } catch (JSONException e) { MiscMining.log("Day Counter missing from config"); }
      try { Variables.dayCounterPosition.x = jsonData.getInt("daycounterposx"); } catch (JSONException e) { MiscMining.log("Day Counter Pos x missing from config"); }
      try { Variables.dayCounterPosition.y = jsonData.getInt("daycounterposy"); } catch (JSONException e) { MiscMining.log("Day Counter Pos y missing from config"); }
      try { LapisParty.inLapisParty = jsonData.getBoolean("lapisparty"); } catch (JSONException e) { MiscMining.log("Lapis Party missing from config"); }
      try { Variables.parseChatWaypoints = jsonData.getBoolean("parsechatwaypoints"); } catch (JSONException e) { MiscMining.log("Chat Waypoints missing from config"); }
      try { Variables.autoNucleusWarp = jsonData.getBoolean("autonucleuswarp"); } catch (JSONException e) { MiscMining.log("Nucleus Warp missing from config"); }
      try { Variables.balSpawningMessage = jsonData.getBoolean("balspawning"); } catch (JSONException e) { MiscMining.log("Bal Spawn Message missing from config"); }
      try { Variables.removeClippedOverlay = jsonData.getBoolean("clippedoverlay"); } catch (JSONException e) { MiscMining.log("Clipped Overlay missing from config"); }
      try { Variables.shaftAnnounce = jsonData.getBoolean("shaftannounce"); } catch (JSONException e) { MiscMining.log("Shaft Announce missing from config"); }

      Variables.guiColours = new HashMap<>();

      try {
        jsonData.getJSONObject("guicolours").toMap().forEach((type, colour) -> {
          try {
            Variables.guiColours.put(type, (Integer) colour);
          } catch (Exception e) {
            MiscMining.log("Gui Colour missing from config");
          }
        });
      } catch (JSONException e) {
        MiscMining.log("Gui Colours missing from config");
      }

      Variables.defaultGuiColours().forEach((type, colour) -> {
        Variables.guiColours.putIfAbsent(type, colour);
      });

      Variables.waypointColours = new HashMap<>();

      try {
        jsonData.getJSONObject("waypointcolours").toMap().forEach((type, colour) -> {
          try {
            Variables.waypointColours.put(type, (Integer) colour);
          } catch (Exception e) {
            MiscMining.log("Waypoint Colour missing from config");
          }
        });
      } catch (JSONException e) {
        MiscMining.log("Waypoint Colours missing from config");
      }

      Variables.defaultWaypointColours().forEach((type, colour) -> {
        Variables.waypointColours.putIfAbsent(type, colour);
      });

      ShaftParty.shaftPartyMembers = new HashMap<>();


      try {
        JSONObject membersJson = jsonData.getJSONObject("shaftpartymembers");
        membersJson.keySet().forEach(ign -> {
          try {
            JSONObject shaftOptionsJson = membersJson.getJSONObject(ign);
            ShaftParty.shaftPartyMembers.put(ign,ShaftOptions.fromJson(shaftOptionsJson));
          } catch (JSONException e) {
            MiscMining.log("Shaft Party Member missing from config - %s".formatted(ign));
          }
        });
      } catch (JSONException e) {
        MiscMining.log("Shaft Party Members missing from config");
      }
  }
}
