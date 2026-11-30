package potatoslayer56.miscmining.config.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import potatoslayer56.miscmining.config.SaveLoad;
import potatoslayer56.miscmining.config.Variables;

import java.util.HashMap;
import java.util.Map;

import static potatoslayer56.miscmining.config.Variables.guiColours;
import static potatoslayer56.miscmining.config.Variables.waypointColours;

public class ColourConfigScreen extends Screen {
  private final @Nullable Screen parent;

  int effectiveWindowWidth;
  int effectiveWindowHeight;

  static Map<String, AbstractWidget> widgetMap = new HashMap<>();

  Minecraft client;

  protected ColourConfigScreen(@Nullable Screen parent) {
    this.parent = parent;
    super(Component.literal("MiscMiningColourConfigScreen"));
  }

  @Override
  protected void init() {
    int guiScale;
    if (Minecraft.getInstance().options.guiScale().get() != 0) {
      guiScale = Minecraft.getInstance().options.guiScale().get();
    } else {
      guiScale = 2;
    }

    client = Minecraft.getInstance();

    effectiveWindowWidth = Minecraft.getInstance().getWindow().getWidth() / guiScale;
    effectiveWindowHeight = Minecraft.getInstance().getWindow().getHeight() / guiScale;

    SidebarWidget sidebarWidget = new SidebarWidget(100, effectiveWindowHeight, ScreenUtils.CATEGORIES.COLOURS, this.font);

    StringWidget infoLabel = stringWidget(214,14,"Colours are in ARGB (aarrggbb)");

    StringWidget guiLabel = stringWidget(114,14,"Gui Colours");
    widgetMap.put("backgroundLabel", stringWidget(114,34,"Background"));
    widgetMap.put("backgroundInput", new EditBox(this.font,114,44,100,16,Component.empty()));
    ((EditBox)widgetMap.get("backgroundInput")).setValue(Integer.toHexString(Variables.guiColours.get("background")));
    widgetMap.put("outlineLabel", stringWidget(114,66,"outline"));
    widgetMap.put("outlineInput", new EditBox(this.font,114,76,100,16,Component.empty()));
    ((EditBox)widgetMap.get("outlineInput")).setValue(Integer.toHexString(Variables.guiColours.get("outline")));
    widgetMap.put("sidebarBackgroundLabel", stringWidget(114,98,"Side Bar Background"));
    widgetMap.put("sidebarBackgroundInput", new EditBox(this.font,114,108,100,16,Component.empty()));
    ((EditBox)widgetMap.get("sidebarBackgroundInput")).setValue(Integer.toHexString(Variables.guiColours.get("sidebarBackground")));
    widgetMap.put("sidebarActiveLabel", stringWidget(114,130,"Side Bar Active"));
    widgetMap.put("sidebarActiveInput", new EditBox(this.font,114,140,100,16,Component.empty()));
    ((EditBox)widgetMap.get("sidebarActiveInput")).setValue(Integer.toHexString(Variables.guiColours.get("sidebarActive")));
    widgetMap.put("sidebarInactiveLabel", stringWidget(114,162,"Side Bar Inactive"));
    widgetMap.put("sidebarInactiveInput", new EditBox(this.font,114,172,100,16,Component.empty()));
    ((EditBox)widgetMap.get("sidebarInactiveInput")).setValue(Integer.toHexString(Variables.guiColours.get("sidebarInactive")));

    StringWidget waypointLabel = stringWidget(114,200,"Waypoint Colours");
    widgetMap.put("jungleCheeseLabel", stringWidget(114,220,"Jungle Cheese"));
    widgetMap.put("jungleCheeseInput", new EditBox(this.font,114,230,100,16,Component.empty()));
    ((EditBox)widgetMap.get("jungleCheeseInput")).setValue(Integer.toHexString(Variables.waypointColours.get("jungleCheese")));
    widgetMap.put("balLabel", stringWidget(114,252,"Bal"));
    widgetMap.put("balInput", new EditBox(this.font,114,262,100,16,Component.empty()));
    ((EditBox)widgetMap.get("balInput")).setValue(Integer.toHexString(Variables.waypointColours.get("bal")));
    widgetMap.put("chatLabel", stringWidget(114,284,"Chat"));
    widgetMap.put("chatInput", new EditBox(this.font,114,294,100,16,Component.empty()));
    ((EditBox)widgetMap.get("chatInput")).setValue(Integer.toHexString(Variables.waypointColours.get("chat")));

    this.addRenderableWidget(guiLabel);
    this.addRenderableWidget(infoLabel);
    this.addRenderableWidget(waypointLabel);

    widgetMap.forEach((label, value) -> {
      this.addRenderableWidget(value);
    });
    this.addRenderableWidget(sidebarWidget);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
    graphics.fill(100, 0, effectiveWindowWidth, effectiveWindowHeight, Variables.guiColours.get("outline"));
    graphics.fill(100, 4, effectiveWindowWidth-4, effectiveWindowHeight-4, Variables.guiColours.get("background"));
    super.extractRenderState(graphics, mouseX, mouseY, delta);
  }

  @Override
  public void onClose() {
    save();
    Minecraft.getInstance().gui.setScreen(this.parent);
  }

  public static void save() {
    guiColours.replace("background",Integer.parseUnsignedInt(((EditBox)widgetMap.get("backgroundInput")).getValue(),16));
    guiColours.replace("outline",Integer.parseUnsignedInt(((EditBox)widgetMap.get("outlineInput")).getValue(),16));
    guiColours.replace("sidebarBackground",Integer.parseUnsignedInt(((EditBox)widgetMap.get("sidebarBackgroundInput")).getValue(),16));
    guiColours.replace("sidebarActive",Integer.parseUnsignedInt(((EditBox)widgetMap.get("sidebarActiveInput")).getValue(),16));
    guiColours.replace("sidebarInactive",Integer.parseUnsignedInt(((EditBox)widgetMap.get("sidebarInactiveInput")).getValue(),16));

    waypointColours.replace("jungleCheese",Integer.parseUnsignedInt(((EditBox)widgetMap.get("jungleCheeseInput")).getValue(),16));
    waypointColours.replace("bal",Integer.parseUnsignedInt(((EditBox)widgetMap.get("balInput")).getValue(),16));
    waypointColours.replace("chat",Integer.parseUnsignedInt(((EditBox)widgetMap.get("chatInput")).getValue(),16));
    SaveLoad.save();
  }

  private StringWidget stringWidget(int x, int y, String msg) {
    return new StringWidget(x,y,this.font.width(msg),this.font.lineHeight,Component.literal(msg),this.font);
  }
}
