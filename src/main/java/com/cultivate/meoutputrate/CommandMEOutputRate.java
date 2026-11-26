package com.cultivate.meoutputrate;

import java.util.List;
import java.util.Locale;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;

import com.cultivate.meoutputrate.config.MEOutputRateConfig;

/**
 * {@code /meoutputrate} shows the starting refresh times, {@code /meoutputrate item|fluid|both <seconds>} sets and
 * saves them, and {@code /meoutputrate reload} re-reads the config file.
 */
public class CommandMEOutputRate extends CommandBase {

    private static final String RELOAD = "reload";

    /** What a set subcommand changes. */
    private enum Target {

        ITEM("Output Bus (ME)", true, false),
        FLUID("Output Hatch (ME)", false, true),
        BOTH("Output Bus (ME) and Output Hatch (ME)", true, true);

        final String label;
        final boolean bus;
        final boolean hatch;

        Target(String label, boolean bus, boolean hatch) {
            this.label = label;
            this.bus = bus;
            this.hatch = hatch;
        }

        String subcommand() {
            return name().toLowerCase(Locale.ROOT);
        }

        static Target bySubcommand(String subcommand) {
            for (Target target : values()) {
                if (target.subcommand()
                    .equals(subcommand)) return target;
            }
            return null;
        }
    }

    @Override
    public String getCommandName() {
        return MEOutputRate.MODID;
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/" + MEOutputRate.MODID + " [" + RELOAD + " | item <seconds> | fluid <seconds> | both <seconds>]";
    }

    /** Operators on a server. */
    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    /** Also the singleplayer owner, so it works in a world without cheats. */
    @Override
    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        MinecraftServer server = MinecraftServer.getServer();
        if (server != null && server.isSinglePlayer()
            && sender instanceof EntityPlayer
            && sender.getCommandSenderName()
                .equals(server.getServerOwner())) {
            return true;
        }
        return super.canCommandSenderUseCommand(sender);
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length == 0) {
            reply(sender, "New ME output machines start at: " + MEOutputRateConfig.describe() + ".");
            return;
        }
        String subcommand = args[0].toLowerCase(Locale.ROOT);
        if (args.length == 1 && RELOAD.equals(subcommand)) {
            MEOutputRateConfig.load();
            MEOutputRate.LOG.info("Config reloaded by {}: {}", sender.getCommandSenderName(), MEOutputRateConfig.describe());
            reply(
                sender,
                "Config reloaded. New ME output machines start at: " + MEOutputRateConfig.describe()
                    + ". Ones already placed keep their setting.");
            return;
        }
        Target target = Target.bySubcommand(subcommand);
        if (args.length == 2 && target != null) {
            int seconds = parseIntBounded(
                sender,
                args[1],
                MEOutputRateConfig.MIN_SECONDS,
                MEOutputRateConfig.MAX_SECONDS);
            MEOutputRateConfig.setSeconds(target.bus, target.hatch, seconds);
            MEOutputRate.LOG
                .info("{} set to {} s by {}: {}", target.label, seconds, sender.getCommandSenderName(), MEOutputRateConfig.describe());
            reply(
                sender,
                target.label + " set to " + seconds + " s and saved. New ME output machines start at: "
                    + MEOutputRateConfig.describe() + ". Ones already placed keep their setting.");
            return;
        }
        throw new WrongUsageException(getCommandUsage(sender));
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args) {
        if (args.length != 1) return null;
        return getListOfStringsMatchingLastWord(
            args,
            RELOAD,
            Target.ITEM.subcommand(),
            Target.FLUID.subcommand(),
            Target.BOTH.subcommand());
    }

    private static void reply(ICommandSender sender, String message) {
        sender.addChatMessage(new ChatComponentText(message));
    }
}
