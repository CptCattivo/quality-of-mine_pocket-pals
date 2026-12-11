package de.qualityofmine.pocketpals.gametest;

import static de.qualityofmine.pocketpals.gametest.PocketPalsClientGameTest.check;
import static de.qualityofmine.pocketpals.gametest.PocketPalsClientGameTest.player;

import de.qualityofmine.pocketpals.PocketPals;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestDedicatedServerConnection;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestDedicatedServerContext;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.modprotocol.v1.ModProtocolIds;
import net.fabricmc.fabric.api.modprotocol.v1.RemoteModVersionLookup;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;

/**
 * Spielt Pocket Pals gegen einen echten dedizierten Server durch. Der Client verbindet sich wie ein Mitspieler,
 * Server und Client sind getrennte Programme. Das deckt ab, was ein Einzelspieler-Test nicht sieht, zum Beispiel
 * Code, der auf einem Server fehlt, oder Pakete, die der Server prüfen muss.
 */
public final class PocketPalsServerGameTest implements FabricClientGameTest {
	@Override
	public void runTest(final ClientGameTestContext context) {
		try (TestDedicatedServerContext server = context.worldBuilder().createServer();
			TestDedicatedServerConnection connection = server.connect()) {
			// Der Server friert die Uhr ein, Monster bleiben aus, damit kein Treffer die Testnacht beendet
			server.runCommand("gamerule advance_time true");
			server.runCommand("gamerule spawn_monsters false");
			server.runCommand("gamemode survival @a");
			context.waitTicks(20);

			check(context.computeOnClient(minecraft -> minecraft.player != null), "Der Client ist auf dem Server");
			// Die Mod Protocol API der Fabric API lässt nur Clients mit derselben Mod-Version ein
			String clientVersion = server.computeOnServer(s -> RemoteModVersionLookup.getRemoteVersion(
				s.getPlayerList().getPlayers().getFirst(), ModProtocolIds.mod(PocketPals.MOD_ID)));
			check(modVersion().equals(clientVersion), "Der Server kennt die Protokollversion des Clients: " + clientVersion);

		}
	}

	/** Die Version aus fabric.mod.json, also die aus gradle.properties. */
	private static String modVersion() {
		return FabricLoader.getInstance().getModContainer(PocketPals.MOD_ID).orElseThrow().getMetadata().getVersion().getFriendlyString();
	}
}
