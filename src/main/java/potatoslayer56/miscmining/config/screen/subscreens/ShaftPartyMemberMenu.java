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
import potatoslayer56.miscmining.config.screen.widgets.TypeBox;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static potatoslayer56.miscmining.MiscMining.activeTypeBox;

public class ShaftPartyMemberMenu extends Screen {
  Screen parent;
  String ign;
  ShaftOptions shaftOptions;

  Map<String, TypeBox> typeBoxMap = new HashMap<>();
  TypeBox umberCountTypeBox;
  TypeBox tungCountTypeBox;

  private final List<Character> numbersList = List.of('1','2','3','4','5','6','7','8','9','0');

  public ShaftPartyMemberMenu(String ign, ShaftOptions shaftOptions, @Nullable Screen parent) {
    this.parent = parent;
    this.ign = ign;
    this.shaftOptions = shaftOptions;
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
    umberCountTypeBox = new TypeBox(108,128,20,Component.literal("Umber Corpses"),1,numbersList,String.valueOf(shaftOptions.umberCount));
    tungCountTypeBox = new TypeBox(108,148,20,Component.literal("Tungsten Corpses"),1,numbersList,String.valueOf(shaftOptions.tungCount));

    AtomicInteger x = new AtomicInteger(108);
    AtomicInteger y = new AtomicInteger(188);
    ShaftParty.shaftTypes.forEach(type -> {
      TypeBox typeBox = new TypeBox(x.get(),y.get(),20,Component.literal(type),1,numbersList,String.valueOf(shaftOptions.shaftTypes.get(type)));
      typeBoxMap.put(type,typeBox);
      y.addAndGet(20);
      if (y.get() > 360) {
        y.set(188);
        x.addAndGet(100);
      }
    });

    typeBoxMap.values().forEach(this::addRenderableWidget);

    this.addRenderableWidget(umberCountTypeBox);
    this.addRenderableWidget(tungCountTypeBox);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    graphics.fill(100,100,600,400, Variables.guiColours.get("accent"));
    graphics.fill(104,104,596,396,Variables.guiColours.get("background"));
    graphics.text(Minecraft.getInstance().font,ign,108,108,Variables.guiColours.get("text"));
    graphics.text(Minecraft.getInstance().font,"Shaft Lapis Corpse Requirements",108,172,Variables.guiColours.get("text"));
    super.extractRenderState(graphics, mouseX, mouseY, delta);
  }

  @Override
  public void onClose() {
    ShaftParty.shaftTypes.forEach(type -> {
      shaftOptions.shaftTypes.replace(type,Integer.parseInt(typeBoxMap.get(type).getText()));
    });
    shaftOptions.umberCount = Integer.parseInt(umberCountTypeBox.getText());
    shaftOptions.tungCount = Integer.parseInt(tungCountTypeBox.getText());
    ShaftParty.shaftPartyMembers.replace(ign,shaftOptions);
    SaveLoad.save();
    activeTypeBox = null;
    Minecraft.getInstance().gui.setScreen(this.parent);
  }
}
