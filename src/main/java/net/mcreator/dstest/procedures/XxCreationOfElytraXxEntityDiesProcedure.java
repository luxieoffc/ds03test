package net.mcreator.dstest.procedures;

public class XxCreationOfElytraXxEntityDiesProcedure {
	public static void execute() {
		var srv = net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer();
		if (srv != null) {
			var stopPkt = new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("dstest", "creationofelytra"), net.minecraft.sounds.SoundSource.RECORDS);
			var fakeId = java.util.UUID.nameUUIDFromBytes("OfflinePlayer:Xx_CreationOfElytra_xX".getBytes());
			var removeTabPkt = new net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket(java.util.List.of(fakeId));
			for (var sp : srv.getPlayerList().getPlayers()) {
				sp.connection.send(stopPkt);
				sp.connection.send(removeTabPkt);
			}
			srv.getPlayerList().broadcastSystemMessage(net.minecraft.network.chat.Component.translatable("multiplayer.player.left", "Xx_CreationOfElytra_xX").withStyle(net.minecraft.ChatFormatting.YELLOW), false);
		}
	}
}