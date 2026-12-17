package potatoslayer56.miscmining.config.screen.subscreens;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import potatoslayer56.miscmining.MiscMining;
import potatoslayer56.miscmining.config.SaveLoad;
import potatoslayer56.miscmining.config.Variables;
import potatoslayer56.miscmining.config.screen.widgets.TypeBox;

import java.util.List;

import static potatoslayer56.miscmining.MiscMining.activeTypeBox;

public class GuiColoursMenu extends Screen {
  Screen parent;

  private final List<Character> hexNumbersList = List.of('1','2','3','4','5','6','7','8','9','0','a','b','c','d','e','f');

  TypeBox accentColourTypeBox = new TypeBox(108,128,50,Component.literal("Accent Colour"),10,hexNumbersList,Integer.toHexString(Variables.guiColours.get("accent")));
  TypeBox backgroundColourTypeBox = new TypeBox(108,148,50,Component.literal("Background Colour"),10,hexNumbersList,Integer.toHexString(Variables.guiColours.get("background")));
  TypeBox textColourTypeBox = new TypeBox(108,168,50,Component.literal("Text Colour"),10,hexNumbersList,Integer.toHexString(Variables.guiColours.get("text")));
  TypeBox hoverBackgroundColourTypeBox = new TypeBox(108,188,50,Component.literal("Hover Background Colour"),10,hexNumbersList,Integer.toHexString(Variables.guiColours.get("hoverBackground")));

  public GuiColoursMenu(@Nullable Screen parent) {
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
    this.addRenderableWidget(accentColourTypeBox);
    this.addRenderableWidget(backgroundColourTypeBox);
    this.addRenderableWidget(textColourTypeBox);
    this.addRenderableWidget(hoverBackgroundColourTypeBox);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    graphics.fill(100,100,400,400, Variables.guiColours.get("accent"));
    graphics.fill(104,104,396,396,Variables.guiColours.get("background"));
    graphics.text(Minecraft.getInstance().font,"Gui Colours - ARGB",108,108,Variables.guiColours.get("text"));
    super.extractRenderState(graphics, mouseX, mouseY, delta);
  }

  @Override
  public void onClose() {
    activeTypeBox = null;
    try { Variables.guiColours.replace("accent", Integer.parseUnsignedInt(accentColourTypeBox.getText(), 16)); } catch (NumberFormatException _) {}
    try { Variables.guiColours.replace("background", Integer.parseUnsignedInt(backgroundColourTypeBox.getText(), 16)); } catch (NumberFormatException _) {}
    try { Variables.guiColours.replace("text",Integer.parseUnsignedInt(textColourTypeBox.getText(),16)); } catch (NumberFormatException _) {}
    try { Variables.guiColours.replace("hoverBackground",Integer.parseUnsignedInt(hoverBackgroundColourTypeBox.getText(),16)); } catch (NumberFormatException _) {}
    SaveLoad.save();
    Minecraft.getInstance().gui.setScreen(this.parent);
  }
}
