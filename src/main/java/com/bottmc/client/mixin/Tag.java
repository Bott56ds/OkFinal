package com.bottmc.client.mixin;
import com.bottmc.client.Bott;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// only your own tag, using the name and badge the server sent; other players are untouched
@Mixin(AvatarRenderer.class)
public class Tag {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"), require = 0)
    private void bott$own(Avatar e, AvatarRenderState state, float t, CallbackInfo ci) {
        Minecraft c = Minecraft.getInstance();
        if (!Bott.show[7] || state.nameTag == null || c.player == null || e != c.player) return;
        String name = e.getName().getString();
        if (!Bott.show[8]) { state.nameTag = Component.literal(name); return; }
        Component tag = e.getDisplayName();
        if (tag.getString().equals(name)) { // no team badge: use the one from the player list
            var info = c.player.connection.getPlayerInfo(c.player.getUUID());
            if (info != null && info.getTabListDisplayName() != null) tag = info.getTabListDisplayName();
        }
        state.nameTag = tag;
    }
}
