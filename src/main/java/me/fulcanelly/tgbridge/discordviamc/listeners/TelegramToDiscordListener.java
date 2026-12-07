package me.fulcanelly.tgbridge.discordviamc.listeners;

import java.util.Objects;

import com.google.common.eventbus.Subscribe;

import lombok.AllArgsConstructor;
import me.fulcanelly.tgbridge.discordviamc.hooks.PlatformSender;
import me.fulcanelly.tgbridge.tapi.Message;
import me.fulcanelly.tgbridge.tools.MainConfig;

@AllArgsConstructor
public final class TelegramToDiscordListener {

    private final PlatformSender discordChannel;
    private final MainConfig mainConfig;

    @Subscribe
    public void onTelegramMessage(Message event) {
        String message = event.getText();
        if (message == null || message.startsWith("/") || !isPinnedTelegramChat(event)) {
            return;
        }

        discordChannel.send(event.getFrom().getName(), message);
    }

    private boolean isPinnedTelegramChat(Message event) {
        return Objects.equals(event.getChat().getId().toString(), mainConfig.getChatId());
    }
}
