package earth.terrarium.botarium.fabric.menu;

import earth.terrarium.botarium.common.menu.ExtraDataMenuProvider;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jetbrains.annotations.Nullable;

public class ExtraDataMenuProviderWrapper implements ExtendedScreenHandlerFactory<byte[]> {
    private final ExtraDataMenuProvider provider;

    public ExtraDataMenuProviderWrapper(ExtraDataMenuProvider provider) {
        this.provider = provider;
    }

    @Override
    public byte[] getScreenOpeningData(ServerPlayer player) {
        FriendlyByteBuf buf = new FriendlyByteBuf(Unpooled.buffer());
        try {
            provider.writeExtraData(player, buf);
            byte[] data = new byte[buf.readableBytes()];
            buf.getBytes(buf.readerIndex(), data);
            return data;
        } finally {
            buf.release();
        }
    }

    @Override
    public Component getDisplayName() {
        return provider.getDisplayName();
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int windowId, Inventory inventory, Player player) {
        return provider.createMenu(windowId, inventory, player);
    }
}
