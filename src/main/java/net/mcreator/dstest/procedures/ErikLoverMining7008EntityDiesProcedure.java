package net.mcreator.dstest.procedures;

public class ErikLoverMining7008EntityDiesProcedure {
	public static void execute() {
		var srv = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
		if (srv != null) {
			var stopPkt = new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("dstest", "erikbossfight"), net.minecraft.sounds.SoundSource.RECORDS);
			var fakeId = java.util.UUID.nameUUIDFromBytes("OfflinePlayer:_ErikLoveMining7008_".getBytes());
			var removeTabPkt = new net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket(java.util.List.of(fakeId));
			for (var sp : srv.getPlayerList().getPlayers()) {
				sp.connection.send(stopPkt);
				sp.connection.send(removeTabPkt);
			}
			srv.getPlayerList().broadcastSystemMessage(net.minecraft.network.chat.Component.literal("<_ErikLoveMining7008_> не дай бог я сюда ещё зайду"), false);
			srv.getPlayerList().broadcastSystemMessage(net.minecraft.network.chat.Component.translatable("multiplayer.player.left", "_ErikLoveMining7008_").withStyle(net.minecraft.ChatFormatting.YELLOW), false);
		}
	}
}