package me.fulcanelly.tgbridge.discordviamc.hooks;

public interface PlatformHook {
    void install();

    PlatformSender obtainSender();

    void setOpositeSender(PlatformSender sender);


    void shutdown();
}
