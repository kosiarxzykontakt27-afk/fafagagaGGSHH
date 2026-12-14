package pl.fsfaketp.mixin;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(PlayerListS2CPacket.class)
public interface PlayerListPacketAccessor {
    @Invoker("<init>")
    static PlayerListS2CPacket fsCreate(EnumSet<PlayerListS2CPacket.Action> actions,
                                        List<PlayerListS2CPacket.Entry> entries) {
        throw new AssertionError();
    }
}
