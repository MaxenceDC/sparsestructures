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
import net.minecraft.network.chat.Component;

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
                    context.getSource().sendSuccess(() -> Component.translatable("command.sparsestructures.dump.dumping"), false);
                    String fileName = new SimpleDateFormat("'structure_sets_dump_'yy_MM_dd_HH_mm'.txt'").format(new Date());
                    try {
                        dumpStructureSets(fileName);
                        context.getSource().sendSuccess(() -> {
                            boolean isDedicatedServer = context.getSource().getServer().isDedicatedServer();
                            Component underlinedFile = Component.literal(fileName).withStyle(ChatFormatting.UNDERLINE);
                            String message = Component.translatable("command.sparsestructures.dump.success", underlinedFile).getString();
                            if (isDedicatedServer) {
                                message += "\n" + Component.translatable("command.sparsestructures.dump.server").getString();
                            }
                            return Component.literal(message);
                        }, false);
                        return 1;
                    } catch (IOException e) {
                        context.getSource().sendFailure(Component.translatable("command.sparsestructures.dump.failure"));
                        Constants.LOG.error("Failed to dump structure sets\n", e);
                        return 0;
                    }
                })
        );
    }

    private static void dumpStructureSets(String fileName) throws IOException {
        Path dumpPath = Path.of(Constants.MOD_ID);
        StringBuilder dump = new StringBuilder();
        StructureSetsSet.structureSets.forEach(s -> dump.append("{\n  \"structure\": \"").append(s).append("\",\n  \"factor\": 1//REPLACE WITH YOUR CUSTOM SPREADING FACTOR HERE\n},\n"));
        Files.createDirectories(dumpPath);
        Files.writeString(dumpPath.resolve(fileName), dump.toString());
    }
}
