package io.github.maxencedc.sparsestructures.command;

import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSource;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

/**
 * Shows the feedback of a command directly in the chat of the player running the world. Minecraft refuses to send links
 * to files from the server to the client, even in singleplayer.
 * Must not be used on a dedicated server, where the client classes don't exist.
 */
class LocalPlayerCommandSource implements CommandSource {
    private final CommandSource original;

    LocalPlayerCommandSource(ServerPlayer player) {
        //? if >=1.21.2 {
        this.original = player.commandSource();
        //?} else
        //this.original = player;
    }

    @Override
    public void sendSystemMessage(Component message) {
        Minecraft minecraft = Minecraft.getInstance();
        minecraft.execute(() -> {
            if (minecraft.player != null) minecraft.player.sendSystemMessage(message);
        });
    }

    @Override
    public boolean acceptsSuccess() {
        return original.acceptsSuccess();
    }

    @Override
    public boolean acceptsFailure() {
        return original.acceptsFailure();
    }

    @Override
    public boolean shouldInformAdmins() {
        return original.shouldInformAdmins();
    }
}
