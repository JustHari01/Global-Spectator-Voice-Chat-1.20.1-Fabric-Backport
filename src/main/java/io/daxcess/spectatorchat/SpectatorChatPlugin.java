package io.daxcess.spectatorchat;

import com.mojang.brigadier.CommandDispatcher;
import de.maxhenkel.voicechat.api.ForgeVoicechatPlugin;
import de.maxhenkel.voicechat.api.Group;
import de.maxhenkel.voicechat.api.VoicechatConnection;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.MicrophonePacketEvent;
import io.daxcess.spectatorchat.commands.SpectatorChatCommand;
import io.daxcess.spectatorchat.data.GroupMode;
import io.daxcess.spectatorchat.data.SpectatorChatData;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;

@ForgeVoicechatPlugin
public class SpectatorChatPlugin implements VoicechatPlugin {
    @Override
    public String getPluginId() {
        return "global-spectator-vc";
    }

    @Override
    public void registerEvents(EventRegistration registration) {
        registration.registerEvent(MicrophonePacketEvent.class, this::onMicrophonePacket);
    }

    private void onMicrophonePacket(MicrophonePacketEvent event) {
        var service = SpectatorChatRegistry.getService();
        if (service == null || service.getServer() == null)
            return;

        if (!SpectatorChatData.get(service.getServer()).isEnabled())
            return;

        if (event.getSenderConnection() == null)
            return;

        var player = service.getConnectionPlayer(event.getSenderConnection());
        if (player == null)
            return;

        // Only broadcast if we're a spectator
        if (!player.isSpectator())
            return;

        event.cancel();

        var group = event.getSenderConnection().getGroup();
        var api = event.getVoicechat();

        var mode = SpectatorChatData.get(service.getServer()).getGroupMode();
        for (var serverPlayer : service.getServerPlayers())
        {
            // Don't send to self
            if (serverPlayer.getUUID().equals(player.getUUID()))
                continue;

            // Ignore missing connections (e.g. mod not installed)
            var connection = api.getConnectionOf(serverPlayer.getUUID());
            if (connection == null)
                continue;

            // Send the audio if the group mode criteria is met
            var receiverGroup = connection.getGroup();
            if (mode.accepts(serverPlayer.isSpectator(), group == null ? null : group.getId(), receiverGroup == null ? null : receiverGroup.getId()))
                api.sendStaticSoundPacketTo(connection, event.getPacket().staticSoundPacketBuilder().build());
        }
    }

    public static void onRegisterCommands(CommandDispatcher<CommandSourceStack> dispatcher)
    {
        SpectatorChatCommand.register(dispatcher, ctx -> SpectatorChatRegistry.getService().hasCommandAccess(ctx));
    }
}