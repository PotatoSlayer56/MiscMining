package potatoslayer56.miscmining.config.screen.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import potatoslayer56.miscmining.config.Variables;

public class MenuModule extends Module {
  Screen menu;
  public MenuModule(String name, String description, Screen menu) {
    this.menu = menu;
    super(name, description, false);
  }

  @Override
  public void onClick(MouseButtonEvent event, boolean doubleClick) {
    Minecraft.getInstance().gui.setScreen(menu);
  }

  @Override
  protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
    graphics.fill(getX(),getY(),getX()+getWidth(),getY()+getHeight(), Variables.guiColours.get("background"));
    graphics.text(Minecraft.getInstance().font,getName(),getX()+4,getY()+4,Variables.guiColours.get("text"));

    if (isHovered()) {
      graphics.fill(mouseX,mouseY-Minecraft.getInstance().font.lineHeight-8,mouseX+Minecraft.getInstance().font.width(getDescription())+8,mouseY,Variables.guiColours.get("hoverBackground"));
      graphics.text(Minecraft.getInstance().font,getDescription(),mouseX+4,mouseY-Minecraft.getInstance().font.lineHeight-4,Variables.guiColours.get("text"));
    }
  }
}
