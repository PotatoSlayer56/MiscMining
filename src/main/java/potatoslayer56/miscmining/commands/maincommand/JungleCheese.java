package potatoslayer56.miscmining.commands.maincommand;

import net.minecraft.client.Minecraft;
import potatoslayer56.miscmining.commands.CustomCommand;
import potatoslayer56.miscmining.config.Variables;
import potatoslayer56.miscmining.rendering.ModRenderPipeline;

import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import static potatoslayer56.miscmining.MiscMining.sendToPartyChat;

public class JungleCheese implements CustomCommand {
  @Override
  public void execute() {
    assert Minecraft.getInstance().player != null;
    int x = (int) Minecraft.getInstance().player.position().x;
    int y = (int) Minecraft.getInstance().player.position().y;
    int z = (int) Minecraft.getInstance().player.position().z;

    ModRenderPipeline.waypoints = new ArrayList<>();

    float a = Integer.valueOf(Integer.toHexString(Variables.waypointColours.get("jungleCheese")).substring(0,2),16).floatValue()/255;
    float r = Integer.valueOf(Integer.toHexString(Variables.waypointColours.get("jungleCheese")).substring(2,4),16).floatValue()/255;
    float g = Integer.valueOf(Integer.toHexString(Variables.waypointColours.get("jungleCheese")).substring(4,6),16).floatValue()/255;
    float b = Integer.valueOf(Integer.toHexString(Variables.waypointColours.get("jungleCheese")).substring(6,8),16).floatValue()/255;

    ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
      sendToPartyChat("{MiscMiningWP,x:%d,y:%d,z:%d}".formatted(x+4, y+10, z+65));
    scheduler.schedule(() -> { sendToPartyChat("{MiscMiningWP,x:%d,y:%d,z:%d}".formatted(x+29, y-32, z+65)); },1000L, TimeUnit.MILLISECONDS);
    scheduler.schedule(() -> { sendToPartyChat("{MiscMiningWP,x:%d,y:%d,z:%d}".formatted(x+29, y-32, z+48)); },2000L, TimeUnit.MILLISECONDS);
    scheduler.shutdown();
    ModRenderPipeline.waypoints.add(new ModRenderPipeline.WaypointRenderState(x+4,y+10,z+65,r,g,b,a,ModRenderPipeline.waypointTypes.SINGLE));
    ModRenderPipeline.waypoints.add(new ModRenderPipeline.WaypointRenderState(x+29,y-32,z+65,r,g,b,a,ModRenderPipeline.waypointTypes.SINGLE));
    ModRenderPipeline.waypoints.add(new ModRenderPipeline.WaypointRenderState(x+29,y-32,z+48,r,g,b,a,ModRenderPipeline.waypointTypes.SINGLE));
  }
}
