package me.fulcanelly.tgbridge.discordviamc.hooks;

import github.scarsz.discordsrv.DiscordSRV;
import github.scarsz.discordsrv.dependencies.jda.api.entities.TextChannel;
import github.scarsz.discordsrv.util.DiscordUtil;
import me.fulcanelly.tgbridge.discordviamc.listeners.DiscordToTelegramListener;

public class DiscordHook implements PlatformHook {

    @Override
    public void install() {
        DiscordSRV discord = DiscordSRV.getPlugin();

        TextChannel channel = discord.getMainTextChannel();
        if (channel != null) {
            // return channel;
            // TODO
            return;
        }

        String mainChatChannel = discord.getMainChatChannel();
        if (isConfigured(mainChatChannel)) {
            channel = discord.getDestinationTextChannelForGameChannelName(mainChatChannel);
            if (channel != null) {
                // return channel;
                return;
            }
        }

        discord.getChannels()
                .values()
                .stream()
                .filter(this::isConfigured)
                .map(DiscordUtil::getTextChannelById)
                .filter(candidate -> candidate != null)
                .findFirst()
                .orElse(null);

        // TODO implement Discord hook installation logic
    }

    @Override
    public void shutdown() {
        // TODO implement Discord hook shutdown logic
    }

    void subscribeToDiscordEvents() {
        var discordListener = new DiscordToTelegramListener(null);
        DiscordSRV.api.subscribe(discordListener);

        DiscordUtil.getJda().removeEventListener(discordListener);
        DiscordUtil.getJda().addEventListener(discordListener);
    }

    //*
    // TODO: WHY WE HAVE 3 WAYS TO GET IT?
    // WHY NOT JUST USE WORKING ONE STRAIGHT AWAY
    // */

    TextChannel resolveDiscordChannel() {
        DiscordSRV discord = DiscordSRV.getPlugin();

        TextChannel channel = discord.getMainTextChannel();
        if (channel != null) {
            return channel;
        }

        String mainChatChannel = discord.getMainChatChannel();
        if (isConfigured(mainChatChannel)) {
            channel = discord.getDestinationTextChannelForGameChannelName(mainChatChannel);
        }

        if (channel != null) {
            return channel;
        }

        return discord.getChannels()
                .values()
                .stream()
                .filter(this::isConfigured)
                .map(DiscordUtil::getTextChannelById)
                .filter(candidate -> candidate != null)
                .findFirst()
                .orElse(null);
    }

    private boolean isConfigured(String value) {
        return value != null && !value.isBlank();
    }

    @Override
    public PlatformSender obtainSender() {
        var targetChannel = resolveDiscordChannel();
        return (reference, text) -> {
            var message = String.format(" telegram: %s: %s", reference, text);
            targetChannel.sendMessage(message).queue();
        };
    }

    @Override
    public void setOpositeSender(PlatformSender sender) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setSender'");
    }

}
