package potatoslayer56.miscmining.config.screen.widgets;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import potatoslayer56.miscmining.MiscMining;
import potatoslayer56.miscmining.config.Variables;

import java.util.List;

public class TypeBox extends AbstractWidget {

  private StringBuilder currentText = new StringBuilder();

  private final int maxCharacters;

  private List<Character> charSet = List.of('1','2','3','4','5','6','7','8','9','0','_','q','w','e','r','t','y','u','i','o','p','a','s','d','f','g','h','j','k','l','z','x','c','v','b','n','m','Q','W','E','R','T','Y','U','I','O','P','A','S','D','F','G','H','J','K','L','Z','X','C','V','B','N','M');

  public TypeBox(int x, int y, int width, Component message, int maxCharacters) {
    super(x,y,width+12+Minecraft.getInstance().font.width(message),8+Minecraft.getInstance().font.lineHeight,message);
    this.maxCharacters = maxCharacters;
  }

  public TypeBox(int x, int y, int width, Component message, int maxCharacters, List<Character> charSet) {
    super(x,y,width+12+Minecraft.getInstance().font.width(message),8+Minecraft.getInstance().font.lineHeight,message);
    this.charSet = charSet;
    this.maxCharacters = maxCharacters;
  }

  public TypeBox(int x, int y, int width, Component message, int maxCharacters, String curText) {
    super(x,y,width+12+Minecraft.getInstance().font.width(message),8+Minecraft.getInstance().font.lineHeight,message);
    this.currentText = new StringBuilder(curText);
    this.maxCharacters = maxCharacters;
  }

  public TypeBox(int x, int y, int width, Component message, int maxCharacters, List<Character> charSet, String curText) {
    super(x,y,width+12+Minecraft.getInstance().font.width(message),8+Minecraft.getInstance().font.lineHeight,message);
    this.currentText = new StringBuilder(curText);
    this.charSet = charSet;
    this.maxCharacters = maxCharacters;
  }

  public void addCharacter(char c) {
    if (currentText.length() < maxCharacters && charSet.contains(c)) {
      currentText.append(c);
    }
  }

  public void removeLastCharacter() {
    if (!currentText.isEmpty()) { currentText.deleteCharAt(currentText.length()-1); }
  }

  public String getText() {
    return currentText.toString();
  }

  public void setText(String text) {
    currentText = new StringBuilder(text);
  }

  @Override
  public void onClick(MouseButtonEvent event, boolean doubleClick) {
    MiscMining.activeTypeBox = this;
  }

  @Override
  protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
    graphics.fill(getX(),getY(),getX()+getWidth(),getY()+getHeight(), Variables.guiColours.get("accent"));
    graphics.text(Minecraft.getInstance().font,message,getX()+4,getY()+4,Variables.guiColours.get("text"));
    graphics.fill(getX()+8+Minecraft.getInstance().font.width(message),getY()+2,getX()+getWidth()-4,getY()+getHeight()-2,Variables.guiColours.get("background"));
    graphics.text(Minecraft.getInstance().font,currentText.toString(),getX()+10+Minecraft.getInstance().font.width(message),getY()+4,Variables.guiColours.get("text"));
  }

  @Override
  protected void updateWidgetNarration(NarrationElementOutput output) {
    return;
  }
}
