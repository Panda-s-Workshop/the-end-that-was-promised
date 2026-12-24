package com.panda.promisedend.network;

import com.panda.promisedend.PromisedEnd;
import com.panda.promisedend.logic.VoidCurrents;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

/**
 * Server → client, at login: whether our terrain is on, and the seed hash the void currents are drawn from. A client
 * works out the currents itself, and with our terrain off they run under vanilla's biomes, which only the server's
 * setting can tell it (Fabric's config is read on each side from its own file; NeoForge syncs its own, so there it says
 * the same). The hash is {@link VoidCurrents#seed}: vanilla sent every client the same one until 26.4.
 */
public record TerrainPayload(boolean terrainEnabled, long currentSeed) implements CustomPacketPayload {
    public static final Type<TerrainPayload> TYPE = new Type<>(PromisedEnd.id("terrain"));
    public static final StreamCodec<ByteBuf, TerrainPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, TerrainPayload::terrainEnabled, ByteBufCodecs.LONG, TerrainPayload::currentSeed, TerrainPayload::new);

    @Override
    public Type<TerrainPayload> type() {
        return TYPE;
    }
}
