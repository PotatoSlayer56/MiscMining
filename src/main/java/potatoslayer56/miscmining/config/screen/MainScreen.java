package potatoslayer56.miscmining.config.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import potatoslayer56.miscmining.LapisParty;
import potatoslayer56.miscmining.config.SaveLoad;
import potatoslayer56.miscmining.config.Variables;
import potatoslayer56.miscmining.config.screen.modules.Category;
import potatoslayer56.miscmining.config.screen.modules.MenuModule;
import potatoslayer56.miscmining.config.screen.modules.Module;
import potatoslayer56.miscmining.config.screen.subscreens.GuiColoursMenu;
import potatoslayer56.miscmining.config.screen.subscreens.MutedChatListMenu;
import potatoslayer56.miscmining.config.screen.subscreens.ShaftPartyListMenu;
import potatoslayer56.miscmining.config.screen.subscreens.WaypointColoursMenu;

public class MainScreen extends Screen {

  Screen parent;

  Category crystalHollowsCategory = new Category(10,10,"Crystal Hollows");
  Module crystalNotifyModule = new Module("Crystal Notify","Send crystal progress in party chat", Variables.crystalNotify);
  Module nucleunPBModule = new Module("Nucleus Run PBs","Tracks your nucleus run pb - Current PB: %.2f".formatted(((float)Variables.nucRunPB)/1000), Variables.nucRunPBTracking);
  Module lowToolsModule = new Module("Low Tools Notify","Prompts you to refill on tools whenever you run out", Variables.lowToolsNotify);
  Module moleReminderModule = new Module("Mole Reminder","Reminds you to equip mole after grabbing all 5 crystals", Variables.moleRemind);
  Module dayCounterModule = new Module("Day Counter","Shows you the current day, green = safe to leave", Variables.dayCounter);
  Module balSpawningModule = new Module("Bal Spawning Message","Send 'bal spawning' to party chat when bal is spawning", Variables.balSpawningMessage);
  Module autoNucleusWarpModule = new Module("Auto Nucleus warp","Automatically warps you back to nucleus after collecting a crystal", Variables.autoNucleusWarp);
  Module removeOverlayModule = new Module("Remove Overlay","Removes overlay when clipped inside a block", Variables.removeClippedOverlay);
  Module shaftAnnounceModule = new Module("Shaft Announce","Announces what shaft you enter in party chat", Variables.shaftAnnounce);

  Category glaciteTunnelsCategory = new Category(160,10,"Glacite Tunnels");
  Module lapisPartyModule = new Module("Lapis Party","Toggles lapis party functionality", LapisParty.inLapisParty);
  MenuModule shaftPartyModule = new MenuModule("Shaft Party", "Edit shaft party functionality", new ShaftPartyListMenu(null));

  Category miscCategory = new Category(310,10,"Misc");
  Module shamelessPlugModule = new Module("Shameless Plug","Advertises whenever the mod sends something to party chat",Variables.shamelessPlug);
  Module updateCheckerModule = new Module("Update Checker","Checks for new updates on launch",Variables.updateChecker);
  Module parseChatWaypointsModule = new Module("Parse Chat Waypoints","Takes waypoints from chat and adds them",Variables.parseChatWaypoints);
  MenuModule guiColoursModule = new MenuModule("Gui Colours","Change the gui's colour scheme", new GuiColoursMenu(null));
  MenuModule waypointColoursModule = new MenuModule("Waypoint Colours","Change the waypoint's colour scheme", new WaypointColoursMenu(null));
  MenuModule mutedChatModule = new MenuModule("Muted Chat","Configure MutedChat Users", new MutedChatListMenu(null));

  public MainScreen(@Nullable Screen parent) {
    this.parent = parent;
    super(Component.literal("MiscMiningConfigScreen"));
  }

  @Override
  protected void init() {
    crystalHollowsCategory.registerModule(crystalNotifyModule);
    crystalHollowsCategory.registerModule(nucleunPBModule);
    crystalHollowsCategory.registerModule(lowToolsModule);
    crystalHollowsCategory.registerModule(moleReminderModule);
    crystalHollowsCategory.registerModule(dayCounterModule);
    crystalHollowsCategory.registerModule(balSpawningModule);
    crystalHollowsCategory.registerModule(autoNucleusWarpModule);
    crystalHollowsCategory.registerModule(removeOverlayModule);
    crystalHollowsCategory.registerModule(shaftAnnounceModule);

    glaciteTunnelsCategory.registerModule(lapisPartyModule);
    glaciteTunnelsCategory.registerModule(shaftPartyModule);

    miscCategory.registerModule(shamelessPlugModule);
    miscCategory.registerModule(updateCheckerModule);
    miscCategory.registerModule(parseChatWaypointsModule);
    miscCategory.registerModule(guiColoursModule);
    miscCategory.registerModule(waypointColoursModule);
    miscCategory.registerModule(mutedChatModule);

    this.addRenderableWidget(crystalHollowsCategory);
    this.addRenderableWidget(glaciteTunnelsCategory);
    this.addRenderableWidget(miscCategory);
    miscCategory.getModules().forEach(this::addRenderableWidget);
    glaciteTunnelsCategory.getModules().forEach(this::addRenderableWidget);
    crystalHollowsCategory.getModules().forEach(this::addRenderableWidget);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    super.extractRenderState(graphics, mouseX, mouseY, delta);
  }

  public void save() {
    Variables.crystalNotify = crystalNotifyModule.getState();
    Variables.nucRunPBTracking = nucleunPBModule.getState();
    Variables.lowToolsNotify = lowToolsModule.getState();
    Variables.moleRemind = moleReminderModule.getState();
    Variables.dayCounter = dayCounterModule.getState();
    Variables.balSpawningMessage = balSpawningModule.getState();
    Variables.autoNucleusWarp = autoNucleusWarpModule.getState();
    Variables.removeClippedOverlay = removeOverlayModule.getState();
    LapisParty.inLapisParty = lapisPartyModule.getState();
    Variables.shamelessPlug = shamelessPlugModule.getState();
    Variables.updateChecker = updateCheckerModule.getState();
    Variables.parseChatWaypoints = parseChatWaypointsModule.getState();
    Variables.shaftAnnounce = shaftAnnounceModule.getState();
    SaveLoad.save();
  }

  @Override
  public void onClose() {
    save();
    Minecraft.getInstance().gui.setScreen(this.parent);
  }
}
