package potatoslayer56.miscmining.config.screen.subscreens;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import potatoslayer56.miscmining.ShaftParty;
import potatoslayer56.miscmining.config.SaveLoad;
import potatoslayer56.miscmining.config.ShaftOptions;
import potatoslayer56.miscmining.config.Variables;
import potatoslayer56.miscmining.config.screen.widgets.GoodButton;
import potatoslayer56.miscmining.config.screen.widgets.ToggleWidget;
import potatoslayer56.miscmining.config.screen.widgets.TypeBox;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static potatoslayer56.miscmining.MiscMining.activeTypeBox;
import static potatoslayer56.miscmining.ShaftParty.shaftPartyMembers;

public class ShaftPartyListMenu extends Screen {
  Screen parent;

  Map<String, ToggleWidget> toggleWidgetMap = new HashMap<>();

  ToggleWidget shaftPartyToggle = new ToggleWidget(175,108,Minecraft.getInstance().font.lineHeight+8,Minecraft.getInstance().font.lineHeight+8,ShaftParty.inShaftParty);

  TypeBox usernameTypeBox = new TypeBox(108,128,120,Component.literal("Username:"),16);
  GoodButton usernameAddButton = new GoodButton(300,128,30,Minecraft.getInstance().font.lineHeight+8,Component.literal("Add"),() -> {
    if (!shaftPartyMembers.containsKey(usernameTypeBox.getText())) {
      shaftPartyMembers.put(usernameTypeBox.getText(),new ShaftOptions(0,0,ShaftParty.getDefaultShaftTypes(),false));
    }
    toggleWidgetMap.forEach((ign, toggleWidget) -> {
      shaftPartyMembers.get(ign).active = toggleWidget.getState();
    });
    usernameTypeBox.setText("");
    Minecraft.getInstance().gui.setScreen(new ShaftPartyListMenu(parent));
  });

  public ShaftPartyListMenu(@Nullable Screen parent) {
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
    AtomicInteger y = new AtomicInteger();
    y.set(150);
    shaftPartyMembers.forEach((ign, shaftOptions) -> {
      GoodButton playerButton = new GoodButton(108,y.get(),120,Minecraft.getInstance().font.lineHeight+8,Component.literal(ign),() -> {
        toggleWidgetMap.forEach((user, toggleWidget) -> {
          shaftPartyMembers.get(user).active = toggleWidget.getState();
        });
        ShaftParty.inShaftParty = shaftPartyToggle.getState();
        Minecraft.getInstance().gui.setScreen(new ShaftPartyMemberMenu(ign,shaftOptions,this));
      });
      GoodButton removeButton = new GoodButton(232,y.get(),Minecraft.getInstance().font.width("X")+8,Minecraft.getInstance().font.lineHeight+8,Component.literal("X"),() -> {
        shaftPartyMembers.remove(ign);
        toggleWidgetMap.forEach((user, toggleWidget) -> {
          shaftPartyMembers.get(user).active = toggleWidget.getState();
        });
        ShaftParty.inShaftParty = shaftPartyToggle.getState();
        Minecraft.getInstance().gui.setScreen(new ShaftPartyListMenu(parent));
      });
      ToggleWidget toggleButton = new ToggleWidget(252,y.get(),Minecraft.getInstance().font.lineHeight+8,Minecraft.getInstance().font.lineHeight+8,shaftOptions.active);
      toggleWidgetMap.put(ign,toggleButton);
      this.addRenderableWidget(playerButton);
      this.addRenderableWidget(removeButton);
      this.addRenderableWidget(toggleButton);
      y.set(y.get()+Minecraft.getInstance().font.lineHeight+12);
    });

    this.addRenderableWidget(shaftPartyToggle);
    this.addRenderableWidget(usernameTypeBox);
    this.addRenderableWidget(usernameAddButton);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    graphics.fill(100,100,400,400, Variables.guiColours.get("accent"));
    graphics.fill(104,104,396,396,Variables.guiColours.get("background"));
    graphics.text(Minecraft.getInstance().font,"Shaft Party",108,112,Variables.guiColours.get("text"));
    super.extractRenderState(graphics, mouseX, mouseY, delta);
  }

  @Override
  public void onClose() {
    activeTypeBox = null;
    toggleWidgetMap.forEach((ign, toggleWidget) -> {
      shaftPartyMembers.get(ign).active = toggleWidget.getState();
    });
    ShaftParty.inShaftParty = shaftPartyToggle.getState();
    SaveLoad.save();
    Minecraft.getInstance().gui.setScreen(this.parent);
  }
}
