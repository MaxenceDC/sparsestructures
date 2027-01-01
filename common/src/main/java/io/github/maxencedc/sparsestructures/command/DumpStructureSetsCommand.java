package io.github.maxencedc.sparsestructures.command;

import com.mojang.brigadier.CommandDispatcher;
import io.github.maxencedc.sparsestructures.Constants;
import io.github.maxencedc.sparsestructures.StructureSetsSet;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
//? if >=26.4 {
import net.minecraft.commands.CommandPermissionLevels;
//?} else if >=1.21.11 {
/*import net.minecraft.commands.Commands;
*///?}
import net.minecraft.locale.Language;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;

//? if >=1.21.11
import static net.minecraft.commands.Commands.hasPermission;
import static net.minecraft.commands.Commands.literal;


public class DumpStructureSetsCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {

        dispatcher.register(
            literal("dumpstructuresets")
                //? if >=26.4 {
                .requires(hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
                //?} else if >=1.21.11 {
                /*.requires(hasPermission(Commands.LEVEL_ADMINS))
                *///?} else {
                /*.requires(cs -> cs.hasPermission(2))
                *///?}
                .executes(context -> {
                    ServerPlayer localPlayer = getLocalPlayer(context.getSource());
                    CommandSourceStack source = localPlayer == null ? context.getSource() : context.getSource().withSource(new LocalPlayerCommandSource(localPlayer));
                    source.sendSuccess(() -> translatable("command.sparsestructures.dump.dumping"), false);
                    String fileName = new SimpleDateFormat("'structure_sets_dump_'yy_MM_dd_HH_mm'.txt'").format(new Date());
                    try {
                        Path file = dumpStructureSets(fileName);
                        source.sendSuccess(() -> {
                            boolean isDedicatedServer = source.getServer().isDedicatedServer();
                            MutableComponent underlinedFile = Component.literal(fileName).withStyle(ChatFormatting.UNDERLINE);
                            // The file can only be opened by the player whose computer it is on
                            if (localPlayer != null && Files.exists(file)) {
                                underlinedFile.withStyle(style -> style.withClickEvent(openFile(file)));
                            }
                            MutableComponent message = translatable("command.sparsestructures.dump.success", underlinedFile);
                            if (isDedicatedServer) {
                                message.append("\n").append(translatable("command.sparsestructures.dump.server"));
                            }
                            return message;
                        }, false);
                        return 1;
                    } catch (IOException e) {
                        source.sendFailure(translatable("command.sparsestructures.dump.failure"));
                        Constants.LOG.error("Failed to dump structure sets\n", e);
                        return 0;
                    }
                })
        );
    }

    // The player running the world on their own computer (singleplayer or LAN host), or null for anyone else
    private static ServerPlayer getLocalPlayer(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        if (player == null) return null;
        //? if >=1.21.9 {
        boolean isLocal = source.getServer().isSingleplayerOwner(player.nameAndId());
        //?} else
        //boolean isLocal = source.getServer().isSingleplayerOwner(player.getGameProfile());
        return isLocal ? player : null;
    }

    private static ClickEvent openFile(Path file) {
        //? if >=1.21.5 {
        return new ClickEvent.OpenFile(file);
        //?} else
        //return new ClickEvent(ClickEvent.Action.OPEN_FILE, file.toString());
    }

    // Translated by the client, with the server's text as a fallback for players who don't have the mod
    private static MutableComponent translatable(String key, Object... args) {
        return Component.translatableWithFallback(key, Language.getInstance().getOrDefault(key), args);
    }

    private static Path dumpStructureSets(String fileName) throws IOException {
        Path dumpPath = Path.of(Constants.MOD_ID);
        StringBuilder dump = new StringBuilder();
        StructureSetsSet.structureSets.forEach(s -> dump.append("{\n  \"structure\": \"").append(s).append("\",\n  \"factor\": 1//REPLACE WITH YOUR CUSTOM SPREADING FACTOR HERE\n},\n"));
        Files.createDirectories(dumpPath);
        return Files.writeString(dumpPath.resolve(fileName).toAbsolutePath(), dump.toString());
    }
}
