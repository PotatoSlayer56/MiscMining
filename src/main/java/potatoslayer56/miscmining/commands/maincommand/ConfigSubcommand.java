package potatoslayer56.miscmining.commands.maincommand;

import net.minecraft.client.Minecraft;
import potatoslayer56.miscmining.commands.CustomCommand;
import potatoslayer56.miscmining.config.screen.CrystalHollowsConfigScreen;

public class ConfigSubcommand implements CustomCommand {
  @Override
  public void execute() {
    Minecraft.getInstance().execute(() -> {
      Minecraft.getInstance().gui.setScreen(new CrystalHollowsConfigScreen(Minecraft.getInstance().gui.screen()));
    });
  }
}
