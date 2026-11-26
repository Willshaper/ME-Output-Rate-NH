package com.cultivate.meoutputrate;

import java.util.List;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;

import com.cultivate.meoutputrate.config.MEOutputRateConfig;

/** {@code /meoutputrate} shows the starting refresh times; {@code /meoutputrate reload} re-reads the config file. */
public class CommandMEOutputRate extends CommandBase {

    private static final String RELOAD = "reload";

    @Override
    public String getCommandName() {
        return MEOutputRate.MODID;
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/" + MEOutputRate.MODID + " [" + RELOAD + "]";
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
        if (args.length == 1 && RELOAD.equalsIgnoreCase(args[0])) {
            MEOutputRateConfig.load();
            MEOutputRate.LOG.info("Config reloaded by {}: {}", sender.getCommandSenderName(), MEOutputRateConfig.describe());
            reply(
                sender,
                "Config reloaded. New ME output machines start at: " + MEOutputRateConfig.describe()
                    + ". Ones already placed keep their setting.");
            return;
        }
        throw new WrongUsageException(getCommandUsage(sender));
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args) {
        return args.length == 1 ? getListOfStringsMatchingLastWord(args, RELOAD) : null;
    }

    private static void reply(ICommandSender sender, String message) {
        sender.addChatMessage(new ChatComponentText(message));
    }
}
