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
import potatoslayer56.miscmining.mutedchat.MutedChat;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static potatoslayer56.miscmining.MiscMining.activeTypeBox;
import static potatoslayer56.miscmining.ShaftParty.shaftPartyMembers;
import static potatoslayer56.miscmining.mutedchat.MutedChat.mutedPlayers;

public class MutedChatListMenu extends Screen {
  Screen parent;

  TypeBox usernameTypeBox = new TypeBox(108,128,120,Component.literal("Username:"),16);
  GoodButton usernameAddButton = new GoodButton(300,128,30,Minecraft.getInstance().font.lineHeight+8,Component.literal("Add"),() -> {
    if (!mutedPlayers.contains(usernameTypeBox.getText())) {
      mutedPlayers.add(usernameTypeBox.getText());
    }
    usernameTypeBox.setText("");
    Minecraft.getInstance().gui.setScreen(new MutedChatListMenu(parent));
  });

  public MutedChatListMenu(@Nullable Screen parent) {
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
    mutedPlayers.forEach(ign -> {
      GoodButton playerButton = new GoodButton(108,y.get(),120,Minecraft.getInstance().font.lineHeight+8,Component.literal(ign),() -> {});
      GoodButton removeButton = new GoodButton(232,y.get(),Minecraft.getInstance().font.width("X")+8,Minecraft.getInstance().font.lineHeight+8,Component.literal("X"),() -> {
        mutedPlayers.remove(ign);
        Minecraft.getInstance().gui.setScreen(new MutedChatListMenu(parent));
      });
      this.addRenderableWidget(playerButton);
      this.addRenderableWidget(removeButton);
      y.set(y.get()+Minecraft.getInstance().font.lineHeight+12);
    });

    this.addRenderableWidget(usernameTypeBox);
    this.addRenderableWidget(usernameAddButton);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    graphics.fill(100,100,400,400, Variables.guiColours.get("accent"));
    graphics.fill(104,104,396,396,Variables.guiColours.get("background"));
    graphics.text(Minecraft.getInstance().font,"Muted Chat",108,112,Variables.guiColours.get("text"));
    super.extractRenderState(graphics, mouseX, mouseY, delta);
  }

  @Override
  public void onClose() {
    activeTypeBox = null;
    SaveLoad.save();
    Minecraft.getInstance().gui.setScreen(this.parent);
  }
}
