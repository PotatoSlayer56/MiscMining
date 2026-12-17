package potatoslayer56.miscmining.mixin;

import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.impl.serverbound.ServerboundPartyInfoPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.chat.ChatListener;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import potatoslayer56.miscmining.MiscMining;
import potatoslayer56.miscmining.ShaftParty;
import potatoslayer56.miscmining.config.Variables;
import potatoslayer56.miscmining.rendering.ModRenderPipeline;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static potatoslayer56.miscmining.MiscMining.*;
import static potatoslayer56.miscmining.ShaftParty.*;
import static potatoslayer56.miscmining.LapisParty.*;
import static potatoslayer56.miscmining.config.Variables.*;

@Mixin(ChatListener.class)
public class ChatListenerMixin {
  @Unique
  private static long nucRunStartTime = 0L;

  @Inject(method="handleSystemMessage", at = @At("TAIL"))
  private void messageHandling(Component message, boolean remote, CallbackInfo ci) {
    if (!message.getString().contains("§9Party §8> ") && !message.getString().contains("§2Guild > ") && !message.getString().contains("§bCo-op > ")) {
      if (!waitingForJoin.isEmpty() && message.getString().contains("joined the party.")) {
        clientMessage(String.valueOf(waitingForJoin.size()));
        clientMessage(String.valueOf(waitingForEnter.size()));
        waitingForJoin.forEach(ign -> {
          if (message.getString().contains(ign)) {
            clientMessage(ign);
            waitingForJoin.remove(ign);
          }
        });
        AtomicBoolean x = new AtomicBoolean(false);
        shaftPartyMembers.forEach((ign, type) -> {
          if (waitingForJoin.contains(ign)) {
            x.set(true);
          }
        });
        if (!x.get()) {
          sendToPartyChat("p warp");
        }
      }

      if (!waitingForEnter.isEmpty() && message.getString().contains("entered the mineshaft")) {
        MiscMining.log("5");
        waitingForEnter.forEach(ign -> {
          MiscMining.log("precheck enter loop - %s".formatted(ign));
          if (message.getString().contains(ign)) {
            MiscMining.log("during check enter loop - %s".formatted(ign));
            clientMessage(ign);
            waitingForEnter.remove(ign);
          }
          MiscMining.log("after check enter loop - %s".formatted(ign));
        });
        MiscMining.log("6");
        if (waitingForEnter.isEmpty()) {
          MiscMining.log("7");
          sendCommandFromPlayer("p disband");
          MiscMining.log("8");
        }
      }

      if (inShaftParty) {
        ShaftParty.shaftPartyMembers.forEach((member, type) -> {
          if (message.getString().contains(member) && message.getString().contains("you to join their party")) {
            HypixelModAPI.getInstance().sendPacket(new ServerboundPartyInfoPacket());
            if (isInOtherParty) {
              ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
              sendToPartyChat("!reinvite");
              scheduler.schedule(() -> {
                sendCommandFromPlayer("p leave");
              }, 1000L, TimeUnit.MILLISECONDS);
              scheduler.schedule(() -> {
                sendCommandFromPlayer("p %s".formatted(member));
              }, 2000L, TimeUnit.MILLISECONDS);
              scheduler.shutdown();
            } else {
              sendCommandFromPlayer("p %s".formatted(member));
            }
          }
        });
      }

      if (message.getString().startsWith("§aYou are playing on profile:")) {
        ModRenderPipeline.waypoints = new ArrayList<>();
        atBalPosition = null;
        balWaypoint = null;

        if (updateChecker && !sentUpdateNotification && !Objects.equals(latestVersion, version)){
          clientPrefixedMessage("New version available! Your version: %s Latest Version: %s".formatted(version,latestVersion));
          sentUpdateNotification = true;
        }

        HypixelModAPI.getInstance().sendPacket(new ServerboundPartyInfoPacket());
        shaftType = getPlayerShaftType();

        if (inShaftParty) {
          waitingForJoin = new ArrayList<>();
          waitingForEnter = new ArrayList<>();
          ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
          AtomicInteger x = new AtomicInteger();
          shaftPartyMembers.forEach((member, type) -> {
            if (shaftCategories.get(type).containsKey(shaftType) && getLapisCorpseCount() >= shaftCategories.get(type).get(shaftType)) {
              clientMessage(member);
              scheduler.schedule(() -> {
                sendCommandFromPlayer("p %s".formatted(member));
                waitingForJoin.add(member);
                waitingForEnter.add(member);
              }, 1000L * x.get(), TimeUnit.MILLISECONDS);
              x.addAndGet(1);
            }
          });
          scheduler.shutdown();
        } else if (inLapisParty && getLapisCorpseCount() >= 2) {
          sendToPartyChat("!pt");
          waitingForPartyTransfer = true;
        }

        if (shaftAnnounce && !Objects.equals(shaftType, "N/A")) {
          sendToPartyChat("Entered shaft - Type:%s - Corspes:%dL,%dT,%dU".formatted(shaftType,getLapisCorpseCount(),getTungstenCorpseCount(),getUmberCorpseCount()));
        }
      }

      if (inLapisParty && waitingForPartyTransfer && message.getString().contains("The party was transferred to") && message.getString().contains(Minecraft.getInstance().player.nameAndId().name())) {
        sendCommandFromPlayer("p warp");
        if (shamelessPlug) {
          ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
          scheduler.schedule(() -> {
            sendToPartyChat("Automatically warped into 2l+ shaft");
          }, 1000L, TimeUnit.MILLISECONDS);
          scheduler.shutdown();
        }
        waitingForPartyTransfer = false;
      }

      if (crystalNotify) {
        if (message.getString().contains("✦ CRYSTAL FOUND (1/5)")) {
          sendToPartyChat("1/5");
        } else if (message.getString().contains("✦ CRYSTAL FOUND (2/5)")) {
          sendToPartyChat("2/5");
        } else if (message.getString().contains("✦ CRYSTAL FOUND (3/5)")) {
          sendToPartyChat("3/5");
        } else if (message.getString().contains("✦ CRYSTAL FOUND (4/5)")) {
          sendToPartyChat("4/5");
        } else if (message.getString().contains("✦ CRYSTAL FOUND (5/5)")) {
          sendToPartyChat("5/5");
        }
      }

      if (autoNucleusWarp) {
        if (message.getString().contains("✦ CRYSTAL FOUND (1/5)")) {
          sendCommandFromPlayer("warp cn");
        } else if (message.getString().contains("✦ CRYSTAL FOUND (2/5)")) {
          sendCommandFromPlayer("warp cn");
        } else if (message.getString().contains("✦ CRYSTAL FOUND (3/5)")) {
          sendCommandFromPlayer("warp cn");
        } else if (message.getString().contains("✦ CRYSTAL FOUND (4/5)")) {
          sendCommandFromPlayer("warp cn");
        } else if (message.getString().contains("✦ CRYSTAL FOUND (5/5)")) {
          sendCommandFromPlayer("warp cn");
        }
      }

      if (lowToolsNotify) {
        if (message.getString().contains("Jade Crystal")) {
          boolean hasTools = false;
          for(int i = 0; i <= 36; i++) {
            if (Minecraft.getInstance().player.getInventory().getItem(i).getCustomName() != null && Minecraft.getInstance().player != null){
              if (Minecraft.getInstance().player.getInventory().getItem(i).getCustomName().getString().contains("Scavenged Golden Hammer")) {
                hasTools = true;
              }
            }
          }
          if (!hasTools) {
            Minecraft.getInstance().gui.hud.setTimes(5,20,5);
            Minecraft.getInstance().gui.hud.setTitle(Component.literal("§c§lNo Tools"));
            clientPrefixedCommandMessage("§c§l[OPEN STORAGE]", "/storage");
          }
        }
      }

      if (nucRunPBTracking) {
        if (message.getString().contains("Pick it up near the Nucleus Vault!")) {
          if (nucRunStartTime != 0L) {
            long nucRunEndTime = Instant.now().toEpochMilli();
            long elapsed = nucRunEndTime - nucRunStartTime;
            nucRunStartTime = Instant.now().toEpochMilli();
            if (elapsed < nucRunPB) {
              nucRunPB = elapsed;
              clientPrefixedMessage("Run took %.2fs (§d§lNEW PB§f)".formatted(((float)nucRunPB)/1000));
            }
            else {
              clientPrefixedMessage("Run took %.2fs (PB: %.2fs)".formatted((((float)elapsed)/1000),(((float)nucRunPB)/1000)));
            }
          }
          else {
            nucRunStartTime = Instant.now().toEpochMilli();
          }
        }
      }

      if (moleRemind) {
        if (message.getString().contains("✦ CRYSTAL FOUND (5/5)")) {
          Minecraft.getInstance().gui.hud.setTimes(5,20,5);
          Minecraft.getInstance().gui.hud.setTitle(Component.literal("§c§lEquip Mole"));
        }
      }

      if (balSpawningMessage) {
        if (message.getString().contains("The ground starts to shake and the lava bubbles")) {
          sendToPartyChat("bal spawning");
        }
      }
    }

    if (parseChatWaypoints) {
      if (!message.getString().contains(Minecraft.getInstance().player.nameAndId().name())) {
        Pattern pattern = Pattern.compile("\\{MiscMiningWP,x:-?\\d{1,3},y:-?\\d{1,3},z:-?\\d{1,3}\\}");
        Matcher matcher = pattern.matcher(message.getString());
        if (matcher.find()) {
          String wpMessage = matcher.group(0);
          String[] splits = wpMessage.split(",");
          String xString = splits[1].replace("x:", "");
          String yString = splits[2].replace("y:", "");
          String zString = splits[3].replace("z:", "").replace("}", "");
          int x = Integer.parseInt(xString);
          int y = Integer.parseInt(yString);
          int z = Integer.parseInt(zString);

          float a = Integer.valueOf(Integer.toHexString(Variables.waypointColours.get("chat")).substring(0,2),16).floatValue()/255;
          float r = Integer.valueOf(Integer.toHexString(Variables.waypointColours.get("chat")).substring(2,4),16).floatValue()/255;
          float g = Integer.valueOf(Integer.toHexString(Variables.waypointColours.get("chat")).substring(4,6),16).floatValue()/255;
          float b = Integer.valueOf(Integer.toHexString(Variables.waypointColours.get("chat")).substring(6,8),16).floatValue()/255;

          clientPrefixedMessage("Parsed waypoint at %d %d %d".formatted(x, y, z));
          ModRenderPipeline.waypoints.add(new ModRenderPipeline.WaypointRenderState(x,y,z,r,g,b,a,ModRenderPipeline.waypointTypes.SINGLE));
        }
      }
    }
  }
}
