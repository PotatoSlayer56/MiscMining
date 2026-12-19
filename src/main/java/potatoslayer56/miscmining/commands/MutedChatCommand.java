package potatoslayer56.miscmining.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;
import potatoslayer56.miscmining.mutedchat.MutedChat;
import potatoslayer56.miscmining.mutedchat.MutedChatMessage;

public class MutedChatCommand {
  public static void register() {
    ClientCommandRegistrationCallback.EVENT.register(((commandDispatcher, commandBuildContext) -> {
      commandDispatcher.register(ClientCommands.literal("mutedchat")
        .then(ClientCommands.argument("message", StringArgumentType.greedyString())
        .executes(commandContext -> {
          String arg = StringArgumentType.getString(commandContext, "message");
          MutedChat.sendMqttMessage(new MutedChatMessage(arg,Minecraft.getInstance().player.getPlainTextName()));
          return 0;
        })));
    }));

    ClientCommandRegistrationCallback.EVENT.register(((commandDispatcher, commandBuildContext) -> {
      commandDispatcher.register(ClientCommands.literal("mc")
        .then(ClientCommands.argument("message", StringArgumentType.greedyString())
        .executes(commandContext -> {
          String arg = StringArgumentType.getString(commandContext, "message");
          MutedChat.sendMqttMessage(new MutedChatMessage(arg,Minecraft.getInstance().player.getPlainTextName()));
          return 0;
        })));
    }));
  }
}
