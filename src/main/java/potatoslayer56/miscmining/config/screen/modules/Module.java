package potatoslayer56.miscmining.config.screen.modules;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import potatoslayer56.miscmining.config.Variables;

public class Module extends AbstractWidget {
  private String name;
  private String description;
  private boolean state;

  public Module(String name, String description, boolean initialState) {
    this.name = name;
    this.description = description;
    this.state = initialState;
    super(0,0,125,Minecraft.getInstance().font.lineHeight+8,Component.literal(name));
  }

  public boolean getState() { return this.state; }

  public String getName() { return this.name; }

  public String getDescription() { return this.description; }

  @Override
  public void onClick(MouseButtonEvent event, boolean doubleClick) {
    this.state = !this.state;
  }

  @Override
  protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
    graphics.fill(getX(),getY(),getX()+getWidth(),getY()+getHeight(), Variables.guiColours.get("background"));
    if (state) {
      graphics.fill(getX(),getY(),getX()+4,getY()+getHeight(),Variables.guiColours.get("accent"));
    }
    graphics.text(Minecraft.getInstance().font,name,getX()+8,getY()+4,Variables.guiColours.get("text"));

    if (isHovered()) {
      graphics.fill(mouseX,mouseY-Minecraft.getInstance().font.lineHeight-8,mouseX+Minecraft.getInstance().font.width(description)+8,mouseY,Variables.guiColours.get("hoverBackground"));
      graphics.text(Minecraft.getInstance().font,description,mouseX+4,mouseY-Minecraft.getInstance().font.lineHeight-4,Variables.guiColours.get("text"));
    }
  }

  @Override
  protected void updateWidgetNarration(NarrationElementOutput output) {
    return;
  }
}
