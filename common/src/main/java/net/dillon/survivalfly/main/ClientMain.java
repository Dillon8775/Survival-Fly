package net.dillon.survivalfly.main;

import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.core.BalmRegistrars;
import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.client.component.button.UpdatableSpriteButton;
import net.dillon.survivalfly.client.screen.MainMenuScreen;
import net.dillon.survivalfly.helper.ModConstants;
import net.dillon.survivalfly.option.ModClientOptions;
import net.minecraft.network.chat.Component;

import static net.dillon.dillonlib.task.ClientTasks.getScreen;
import static net.dillon.dillonlib.task.ClientTasks.openScreen;
import static net.dillon.survivalfly.helper.ModConstants.MOD_INFO;

/**
 * The client entrypoint for Survival Fly.
 */
@Dill(env = DillEnv.CLIENT)
public class ClientMain {

    public static void cInitialize(BalmRegistrars registrars) {
        Balm.config().registerConfig(ModClientOptions.class);
    }

    public static UpdatableSpriteButton createMenuButton() {
        return UpdatableSpriteButton.builder(
                        "Survival Fly Main Menu",
                        Component.translatable("survivalfly"),
                        ModConstants.LOGO,
                        (button) -> openScreen(new MainMenuScreen(getScreen()))
                )
                .message(Component.translatable("survivalfly.title"))
                .updateSupplier(MOD_INFO::hasUpdate)
                .build();
    }
}