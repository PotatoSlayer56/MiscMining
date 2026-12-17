package potatoslayer56.miscmining.config.screen.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import potatoslayer56.miscmining.config.Variables;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Category extends AbstractWidget {
  private List<Module> modules = new ArrayList<>();
  private String name;
  private boolean hidden = false;
  private boolean dragging = false;
  private int xOffset = 0;
  private int yOffset = 0;

  public Category(int x, int y, String name) {
    this.name = name;
    super(x, y, 100, Minecraft.getInstance().font.lineHeight+8, Component.empty());
  }

  public void clearModules() {
    modules = new ArrayList<>();
  }

  public void registerModule(Module module) {
    modules.add(module);
  }

  public List<Module> getModules() { return modules; }

  @Override
  public void onClick(MouseButtonEvent event, boolean doubleClick) {
    this.xOffset = (int) (event.x()-getX());
    this.yOffset = (int) (event.y()-getY());
    dragging = true;
  }

  @Override
  public void onRelease(MouseButtonEvent event) {
    dragging = false;
    this.setPosition((int) (event.x()-xOffset),(int) (event.y()-yOffset));
  }

  @Override
  protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
    if (dragging) {
      draw(graphics,mouseX-xOffset,mouseY-yOffset);
    }
    else {
      draw(graphics,getX(),getY());
    }
  }

  @Override
  protected void updateWidgetNarration(NarrationElementOutput output) {
    return;
  }

  private void draw(GuiGraphicsExtractor graphics, int x, int y) {
    graphics.fill(x,y,x+getWidth(),y+getHeight(), Variables.guiColours.get("accent"));
    graphics.text(Minecraft.getInstance().font, name,x+4,y+4,Variables.guiColours.get("text"));
    AtomicInteger biggestWidth = new AtomicInteger();
    biggestWidth.set(Minecraft.getInstance().font.width(this.name)+8);
    modules.forEach(module -> {
      if (biggestWidth.get() < Minecraft.getInstance().font.width(module.getName())+12) {
        biggestWidth.set(Minecraft.getInstance().font.width(module.getName()) + 12);
      }
    });
    for (int i = 0; i < modules.size(); i++) {
      modules.get(i).setPosition(x,y+((i+1)*(Minecraft.getInstance().font.lineHeight+8)));
      modules.get(i).setWidth(biggestWidth.get());
      this.setWidth(biggestWidth.get());
    }
  }
}
