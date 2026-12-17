package potatoslayer56.miscmining.config.screen.subscreens;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import potatoslayer56.miscmining.config.SaveLoad;
import potatoslayer56.miscmining.config.Variables;
import potatoslayer56.miscmining.config.screen.widgets.TypeBox;

import java.util.List;

import static potatoslayer56.miscmining.MiscMining.activeTypeBox;

public class WaypointColoursMenu extends Screen {
  Screen parent;

  private final List<Character> hexNumbersList = List.of('1','2','3','4','5','6','7','8','9','0','a','b','c','d','e','f');

  TypeBox jungleCheeseColourTypeBox = new TypeBox(108,128,50,Component.literal("Jungle Cheese Colour"),10,hexNumbersList,Integer.toHexString(Variables.waypointColours.get("jungleCheese")));
  TypeBox balColourTypeBox = new TypeBox(108,148,50,Component.literal("Bal Waypoint Colour"),10,hexNumbersList,Integer.toHexString(Variables.waypointColours.get("bal")));
  TypeBox chatColourTypeBox = new TypeBox(108,168,50,Component.literal("Chat Parsed Waypoints Colour"),10,hexNumbersList,Integer.toHexString(Variables.waypointColours.get("chat")));

  public WaypointColoursMenu(@Nullable Screen parent) {
    this.parent = parent;
    super(Component.empty());
  }

  @Override
  public boolean keyPressed(KeyEvent event) {
    if (activeTypeBox != null) {
      if (event.keycode() == 8) {
        activeTypeBox.removeLastCharacter();
      }
      else if (event.keycode() == 27) {
        if (activeTypeBox == null) {
          Minecraft.getInstance().gui.setScreen(this.parent);
        }
        activeTypeBox = null;
      }
      else {
        activeTypeBox.addCharacter((char)event.keycode());
      }
    }
    return super.keyPressed(event);
  }

  @Override
  protected void init() {
    this.addRenderableWidget(jungleCheeseColourTypeBox);
    this.addRenderableWidget(balColourTypeBox);
    this.addRenderableWidget(chatColourTypeBox);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    graphics.fill(100,100,400,400, Variables.guiColours.get("accent"));
    graphics.fill(104,104,396,396,Variables.guiColours.get("background"));
    graphics.text(Minecraft.getInstance().font,"Waypoint Colours - ARGB",108,108,Variables.guiColours.get("text"));
    super.extractRenderState(graphics, mouseX, mouseY, delta);
  }

  @Override
  public void onClose() {
    activeTypeBox = null;
    try { Variables.waypointColours.replace("jungleCheese", Integer.parseUnsignedInt(jungleCheeseColourTypeBox.getText(), 16)); } catch (NumberFormatException _) {}
    try { Variables.waypointColours.replace("bal", Integer.parseUnsignedInt(balColourTypeBox.getText(), 16)); } catch (NumberFormatException _) {}
    try { Variables.waypointColours.replace("chat",Integer.parseUnsignedInt(chatColourTypeBox.getText(),16)); } catch (NumberFormatException _) {}
    SaveLoad.save();
    Minecraft.getInstance().gui.setScreen(this.parent);
  }
}
