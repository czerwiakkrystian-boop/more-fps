package pl.example.morefps;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

import java.util.HashSet;
import java.util.Set;

public class MoreFpsClient implements ClientModInitializer {
    private static final Set<String> CLICKED_HEADS = new HashSet<>();
    private static KeyBinding resetKey;

    @Override
    public void onInitializeClient() {
        resetKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.morefps.reset",
                GLFW.GLFW_KEY_SPACE,
                KeyBinding.Category.MISC
        ));

        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (world.isClient && player == MinecraftClient.getInstance().player) {
                BlockPos pos = hitResult.getBlockPos();
                BlockState state = world.getBlockState(pos);
                if (state.isOf(Blocks.PLAYER_HEAD) || state.isOf(Blocks.PLAYER_WALL_HEAD)) {
                    Identifier dimension = world.getRegistryKey().getValue();
                    CLICKED_HEADS.add(dimension + ":" + pos.toShortString());
                }
            }
            return ActionResult.PASS;
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (resetKey.wasPressed()) {
                int previous = CLICKED_HEADS.size();
                CLICKED_HEADS.clear();
                if (client.player != null) {
                    client.player.sendMessage(
                            Text.literal("More FPS: wyczyszczono lokalną listę (" + previous + ")."),
                            true
                    );
                }
            }
        });
    }
}
