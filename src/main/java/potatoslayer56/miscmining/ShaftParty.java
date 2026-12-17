package potatoslayer56.miscmining;

import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.impl.clientbound.ClientboundPartyInfoPacket;
import net.hypixel.modapi.packet.impl.clientbound.event.ClientboundLocationPacket;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPartyInfoPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import potatoslayer56.miscmining.config.ShaftOptions;
import potatoslayer56.miscmining.config.Variables;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

import static potatoslayer56.miscmining.MiscMining.*;

public class ShaftParty {

  public static Map<String, Map<String, Integer>> shaftCategories = new HashMap<>();

  public static List<String> shaftTypes = List.of("TITA_1", "TUNG_1", "UMBE_1", "JADE_1", "AMBE_1", "TOPA_1", "SAPP_1", "AMET_1", "JASP_1", "JASP_C", "RUBY_1", "RUBY_2", "RUBY_C", "OPAL_1", "OPAL_C", "ONYX_1", "ONYX_2", "ONYX_C", "PERI_1", "PERI_2", "PERI_C", "CITR_1", "CITR_2", "CITR_C", "AQUA_1", "AQUA_2", "AQUA_C", "FAIR_1", "LITT_L");

  public static boolean inShaftParty = false;
  public static String shaftType = "N/A";
  public static Map<String,ShaftOptions> shaftPartyMembers = new HashMap<>();
  public static boolean isInOtherParty = false;

  public static List<String> waitingForJoin = new ArrayList<>();
  public static List<String> waitingForEnter = new ArrayList<>();

  public static void init() {}

  public static Map<String,Integer> getDefaultShaftTypes() {
    Map<String,Integer> config = new HashMap<>();
    shaftTypes.forEach(type -> {
      config.put(type,0);
    });
    return config;
  };

  public static int getLapisCorpseCount() {
    AtomicInteger count = new AtomicInteger();
    Collection<PlayerInfo> tabList = Minecraft.getInstance().player.connection.getListedOnlinePlayers();
    tabList.forEach(playerInfo -> {
      if (playerInfo != null && playerInfo.getTabListDisplayName() != null) {
        if (playerInfo.getTabListDisplayName().getString().contains("Lapis: NOT LOOTED")) {
          count.addAndGet(1);
        }
      }
    });
    return count.get();
  }

  public static int getUmberCorpseCount() {
    AtomicInteger count = new AtomicInteger();
    Collection<PlayerInfo> tabList = Minecraft.getInstance().player.connection.getListedOnlinePlayers();
    tabList.forEach(playerInfo -> {
      if (playerInfo != null && playerInfo.getTabListDisplayName() != null) {
        if (playerInfo.getTabListDisplayName().getString().contains("Umber: NOT LOOTED")) {
          count.addAndGet(1);
        }
      }
    });
    return count.get();
  }

  public static int getTungstenCorpseCount() {
    AtomicInteger count = new AtomicInteger();
    Collection<PlayerInfo> tabList = Minecraft.getInstance().player.connection.getListedOnlinePlayers();
    tabList.forEach(playerInfo -> {
      if (playerInfo != null && playerInfo.getTabListDisplayName() != null) {
        if (playerInfo.getTabListDisplayName().getString().contains("Tungsten: NOT LOOTED")) {
          count.addAndGet(1);
        }
      }
    });
    return count.get();
  }

  public static String getPlayerShaftType() {
    Scoreboard scoreboard = Minecraft.getInstance().level.getScoreboard();

    Collection<PlayerTeam> playerTeams = scoreboard.getPlayerTeams();

    StringBuilder scoreboardTextBuilder = new StringBuilder();

    playerTeams.forEach(playerTeam -> {
      Component prefix = playerTeam.getPlayerPrefix();
      Component suffix = playerTeam.getPlayerSuffix();

      scoreboardTextBuilder.append(prefix.getString());
      scoreboardTextBuilder.append(suffix.getString());
    });

    String scoreboardText = scoreboardTextBuilder.toString();

    for (String type : shaftTypes) {
      if (scoreboardText.contains(type)) {
        return type;
      }
    }

    return "N/A";
  }

  public boolean meetsRequirements(ShaftOptions check) {
    return check.tungCount <= getTungstenCorpseCount() || check.umberCount <= getUmberCorpseCount() || check.shaftTypes.get(shaftType) <= getLapisCorpseCount();
  }
}

// TITA_1 TUNG_1 UMBE_1 JADE_1 AMBE_1 TOPA_1 SAPP_1 AMET_1 JASP_1 JASP_C RUBY_1 RUBY_2 RUBY_C OPAL_1 OPAL_C ONYX_1 ONYX_2 ONYX_C PERI_1 PERI_2 PERI_C CITR_1 CITR_2 CITR_C AQUA_1 AQUA_2 AQUA_C FAIR_1 LITT_L
