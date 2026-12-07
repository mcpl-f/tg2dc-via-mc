package me.fulcanelly.tgbridge.discordviamc.hooks;

import org.bukkit.plugin.java.JavaPlugin;

import com.google.common.eventbus.EventBus;

import lombok.RequiredArgsConstructor;
import me.fulcanelly.tgbridge.Bridge;
import me.fulcanelly.tgbridge.discordviamc.listeners.TelegramToDiscordListener;
import me.fulcanelly.tgbridge.tools.MainConfig;
import me.fulcanelly.tgbridge.tools.MessageSender;

@RequiredArgsConstructor
public class TelegramHook implements PlatformHook {

    private static final String BRIDGE_PLUGIN_NAME = "tg-bridge";

    private final JavaPlugin plugin;

    TelegramToDiscordListener telegramListener;

    Bridge bridge;
    MainConfig mainConfig;
    MessageSender sender;

    EventBus telegramEventBus;

    @Override
    public void install() {
        bridge = (Bridge) plugin.getServer()
                .getPluginManager()
                .getPlugin(BRIDGE_PLUGIN_NAME);

        sender = bridge.getInjector()
                .getInstance(MessageSender.class);

        mainConfig = bridge.getInjector()
                .getInstance(MainConfig.class);


        // TODO implement Telegram hook installation logic

        telegramEventBus = bridge.getInjector().getInstance(EventBus.class);
        // telegramListener = new TelegramToDiscordListener(discordChannel, mainConfig);
        telegramEventBus.register(telegramListener);
    }

    @Override
    public void shutdown() {
        // TODO implement Telegram hook shutdown logic
    }

    @Override
    public PlatformSender obtainSender() {
        return sender::sendAsPlayer;
    }

    @Override
    public void setOpositeSender(PlatformSender sender) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setOpositeSender'");
    }

}
