package potatoslayer56.miscmining.config.screen.widgets;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import potatoslayer56.miscmining.config.Variables;

public class GoodButton extends AbstractWidget {
  Runnable functionality;
  public GoodButton(int x, int y, int width, int height, Component message, Runnable functionality) {
    this.functionality = functionality;
    super(x, y, width, height, message);
  }

  @Override
  public void onClick(MouseButtonEvent event, boolean doubleClick) {
    functionality.run();
  }

  @Override
  protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
    graphics.fill(getX(),getY(),getX()+getWidth(),getY()+getHeight(), Variables.guiColours.get("accent"));
    graphics.text(Minecraft.getInstance().font,getMessage(),getX()+4,getY()+4,Variables.guiColours.get("text"));
  }

  @Override
  protected void updateWidgetNarration(NarrationElementOutput output) {
    return;
  }
}
