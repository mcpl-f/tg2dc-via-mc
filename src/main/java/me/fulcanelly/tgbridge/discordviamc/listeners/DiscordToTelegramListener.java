package me.fulcanelly.tgbridge.discordviamc.listeners;

import github.scarsz.discordsrv.api.ListenerPriority;
import github.scarsz.discordsrv.api.Subscribe;
import github.scarsz.discordsrv.api.events.DiscordGuildMessagePostProcessEvent;
import github.scarsz.discordsrv.api.events.DiscordGuildMessagePreProcessEvent;
import github.scarsz.discordsrv.api.events.DiscordGuildMessageReceivedEvent;
import github.scarsz.discordsrv.api.events.DiscordReadyEvent;
import me.fulcanelly.tgbridge.discordviamc.hooks.PlatformSender;
import me.fulcanelly.tgbridge.tools.MessageSender;
import github.scarsz.discordsrv.dependencies.jda.api.events.message.guild.GuildMessageReceivedEvent;
import github.scarsz.discordsrv.dependencies.jda.api.hooks.ListenerAdapter;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public final class DiscordToTelegramListener extends ListenerAdapter {

    private final PlatformSender sender;

    // @Subscribe(priority = ListenerPriority.MONITOR)
    // public void idk2(DiscordGuildMessagePostProcessEvent event) {
    //     if (event.isCancelled()) {
    //         System.out.println("POST | Discord message event is cancelled, not sending to");

    //         return;
    //     } else {
    //         System.out.println("POST | Discord message event is not cancelled, sending to Telegram.");
    //     }
    // }

    // @Subscribe
    // public void onDiscordReady(DiscordReadyEvent event) {
    //     System.err.println("Discord is ready. JDA is initialized.");

    // }

    // @Override
    // public void onGuildMessageReceived(GuildMessageReceivedEvent event) {
    // }

    @Subscribe(priority = ListenerPriority.MONITOR)
    public void idk(DiscordGuildMessagePreProcessEvent event) {

        // }

        // public void onDiscordMessage(DiscordGuildMessagePostProcessEvent event) {
        if (event.isCancelled()) {
            System.out.println(" - Discord message event is cancelled, not sending to Telegram.");
            return;
        }

        String message = event.getMessage().getContentRaw();
        String author = event.getAuthor().getName();

        // event.getMessage().getChannel();
        // event.getMessage().getTextChannel();
        var channelName = event.getMessage().getChannel().getName();

        var reference = String.format("discord: [%s %s]", channelName, author);
        // sender.sendAsPlayer(reference, message);

        sender.send(reference, message);

    }
}
