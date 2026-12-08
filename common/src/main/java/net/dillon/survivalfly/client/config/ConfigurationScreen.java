package net.dillon.survivalfly.client.config;

import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import dev.isxander.yacl3.api.controller.EnumControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.blay09.mods.balm.Balm;
import net.dillon.dillonlib.annotation.Dill;
import net.dillon.dillonlib.annotation.DillEnv;
import net.dillon.dillonlib.widespread.DillonsTexts;
import net.dillon.survivalfly.option.FriendlyFlight;
import net.dillon.survivalfly.option.ModClientOptions;
import net.dillon.survivalfly.option.ModCommonOptions;
import net.dillon.survivalfly.option.Permissions;
import net.minecraft.network.chat.Component;

import static net.dillon.dillonlib.task.ClientTasks.isOnServer;
import static net.dillon.survivalfly.option.OptionInstances.*;
import static net.dillon.survivalfly.packet.ClientPacketHandlers.canFetchServerConfig;

/**
 * The main configuration screen for Survival Fly.
 */
@Dill(env = DillEnv.CLIENT)
public class ConfigurationScreen {

    /**
     * @return if a value should be modifiable.
     */
    private static boolean valueModifiable(boolean onServer, boolean hasPermissionOnServer) {
        // If we can send a Survival Fly packet, determine if player has admin permissions. Otherwise, return true for client modification
        return !onServer || !canFetchServerConfig() || hasPermissionOnServer;
    }

    /**
     * @return if the user has permission to modify on a server.
     */
    private static boolean shouldModifyOnServer(boolean onServer, boolean hasPermissionOnServer) {
        // Determine if a value should be modifiable on a server (for display options)
        return onServer && hasPermissionOnServer;
    }

    /**
     * @return the config screen to modify.
     */
    public static YetAnotherConfigLib configScreen(ModCommonOptions serverConfig, boolean hasPermissionOnServer) {
        boolean onServer = isOnServer();
        boolean shouldModifyOnServer = shouldModifyOnServer(onServer, hasPermissionOnServer);
        boolean valueModifiable = valueModifiable(onServer, hasPermissionOnServer);

        Option<Boolean> serverWarnings = Option.<Boolean>createBuilder()
                .name(Component.translatable("survivalfly.options.server_warnings"))
                .description(OptionDescription.of(Component.translatable("survivalfly.options.server_warnings.description")))
                .binding(true, () -> client().serverWarnings, v -> Balm.config().updateLocalConfig(ModClientOptions.class, config -> config.serverWarnings = v))
                .controller(BooleanControllerBuilder::create)
                .build();

        return YetAnotherConfigLib.createBuilder()
                .title(Component.translatable("survivalfly"))
                .category(
                        ConfigCategory.createBuilder()
                                .name(Component.translatable("survivalfly"))
                                .tooltip(Component.translatable("survivalfly.options.tooltip"))
                                .group(
                                        OptionGroup.createBuilder()
                                                .name(Component.translatable("survivalfly.options.universal"))
                                                .description(OptionDescription.of(Component.translatable("survivalfly.options.universal.description")))
                                                .option(
                                                        Option.<Boolean>createBuilder()
                                                                .name(Component.translatable("survivalfly.options.crouch_flight"))
                                                                .description(
                                                                        OptionDescription.of(
                                                                                Component.translatable("survivalfly.options.crouch_flight.description")
                                                                        )
                                                                )
                                                                .binding(false, () -> common().crouchFlight, v -> Balm.config().updateLocalConfig(ModCommonOptions.class, config -> config.crouchFlight = v))
                                                                .controller(BooleanControllerBuilder::create)
                                                                .available(!onServer)
                                                                .build()
                                                )
                                                .build()
                                )
                                .group(
                                        OptionGroup.createBuilder()
                                                .name(
                                                        canFetchServerConfig()
                                                                ? Component.translatable("survivalfly.options.server_options")
                                                                : Component.translatable("survivalfly.options.local_options")
                                                )
                                                .description(
                                                        OptionDescription.of(
                                                              canFetchServerConfig()
                                                                      ? Component.translatable("survivalfly.options.server_options.description")
                                                                      : Component.translatable("survivalfly.options.local_options.description")
                                                        )
                                                )
                                                .option(
                                                        Option.<Boolean>createBuilder()
                                                                .name(Component.translatable("survivalfly.options.enable_mod"))
                                                                .description(
                                                                        OptionDescription.of(
                                                                                optionTooltip(
                                                                                        Component.translatable("survivalfly.options.enable_mod.description"),
                                                                                        valueModifiable,
                                                                                        shouldModifyOnServer
                                                                                )
                                                                        )
                                                                )
                                                                .available(valueModifiable)
                                                                .binding(true, () -> {
                                                                    if (hasPermissionOnServer) {
                                                                        return serverConfig.enableMod;
                                                                    } else {
                                                                        return common().enableMod;
                                                                    }
                                                                }, v -> {
                                                                    if (hasPermissionOnServer) {
                                                                        updateServerConfig(serverConfig, server -> server.enableMod = v);
                                                                    } else {
                                                                        Balm.config().updateLocalConfig(ModCommonOptions.class, config -> config.enableMod = v);
                                                                    }
                                                                })
                                                                .controller(TickBoxControllerBuilder::create)
                                                                .build()
                                                )
                                                .option(
                                                        Option.<Permissions>createBuilder()
                                                                .name(Component.translatable("survivalfly.options.permissions"))
                                                                .description(
                                                                        OptionDescription.of(
                                                                                optionTooltip(
                                                                                        Component.translatable("survivalfly.options.permissions.description"),
                                                                                        valueModifiable,
                                                                                        shouldModifyOnServer
                                                                                )
                                                                        )
                                                                )
                                                                .available(valueModifiable)
                                                                .binding(Permissions.ANYONE, () -> {
                                                                    if (hasPermissionOnServer) {
                                                                        return serverConfig.permissions;
                                                                    } else {
                                                                        return common().permissions;
                                                                    }
                                                                }, v -> {
                                                                    if (hasPermissionOnServer) {
                                                                        updateServerConfig(serverConfig, server -> server.permissions = v);
                                                                    } else {
                                                                        Balm.config().updateLocalConfig(ModCommonOptions.class, config -> config.permissions = v);
                                                                    }
                                                                })
                                                                .controller(o -> EnumControllerBuilder.create(o)
                                                                        .enumClass(Permissions.class)
                                                                        .formatValue(v -> !valueModifiable ? DillonsTexts.BLANK : Component.translatable(v.getTranslationKey())))
                                                                .build()
                                                )
                                                .option(
                                                        Option.<Boolean>createBuilder()
                                                                .name(Component.translatable("survivalfly.options.allow_players_to_change_flight_speed"))
                                                                .description(
                                                                        OptionDescription.of(
                                                                                optionTooltip(
                                                                                        Component.translatable("survivalfly.options.allow_players_to_change_flight_speed.description"),
                                                                                        valueModifiable,
                                                                                        shouldModifyOnServer
                                                                                )
                                                                        )
                                                                )
                                                                .available(valueModifiable)
                                                                .binding(true, () -> {
                                                                    if (hasPermissionOnServer) {
                                                                        return serverConfig.allowPlayersToChangeFlightSpeed;
                                                                    } else {
                                                                        return common().allowPlayersToChangeFlightSpeed;
                                                                    }
                                                                }, v -> {
                                                                    if (hasPermissionOnServer) {
                                                                        updateServerConfig(serverConfig, server -> server.allowPlayersToChangeFlightSpeed = v);
                                                                    } else {
                                                                        Balm.config().updateLocalConfig(ModCommonOptions.class, config -> config.allowPlayersToChangeFlightSpeed = v);
                                                                    }
                                                                })
                                                                .controller(BooleanControllerBuilder::create)
                                                                .build()
                                                )
                                                .option(
                                                        Option.<FriendlyFlight>createBuilder()
                                                                .name(Component.translatable("survivalfly.options.friendly_flight"))
                                                                .description(
                                                                        OptionDescription.of(
                                                                                optionTooltip(
                                                                                        Component.translatable("survivalfly.options.friendly_flight.description"),
                                                                                        valueModifiable,
                                                                                        shouldModifyOnServer
                                                                                )
                                                                        )
                                                                )
                                                                .available(valueModifiable)
                                                                .binding(FriendlyFlight.OFF, () -> {
                                                                    if (hasPermissionOnServer) {
                                                                        return serverConfig.friendlyFlight;
                                                                    } else {
                                                                        return common().friendlyFlight;
                                                                    }
                                                                }, v -> {
                                                                    if (hasPermissionOnServer) {
                                                                        updateServerConfig(serverConfig, server -> server.friendlyFlight = v);
                                                                    } else {
                                                                        Balm.config().updateLocalConfig(ModCommonOptions.class, config -> config.friendlyFlight = v);
                                                                    }
                                                                })
                                                                .controller(o -> EnumControllerBuilder.create(o)
                                                                        .enumClass(FriendlyFlight.class)
                                                                        .formatValue(v -> Component.translatable(v.getTranslationKey())))
                                                                .build()
                                                )
                                                .option(
                                                        Option.<Boolean>createBuilder()
                                                                .name(Component.translatable("survivalfly.options.elytra_flight"))
                                                                .description(
                                                                        OptionDescription.of(
                                                                                optionTooltip(
                                                                                        Component.translatable("survivalfly.options.elytra_flight.description"),
                                                                                        valueModifiable,
                                                                                        shouldModifyOnServer
                                                                                )
                                                                        )
                                                                )
                                                                .available(valueModifiable)
                                                                .binding(false, () -> {
                                                                    if (hasPermissionOnServer) {
                                                                        return serverConfig.elytraFlight;
                                                                    } else {
                                                                        return common().elytraFlight;
                                                                    }
                                                                }, v -> {
                                                                    if (hasPermissionOnServer) {
                                                                        updateServerConfig(serverConfig, server -> server.elytraFlight = v);
                                                                    } else {
                                                                        Balm.config().updateLocalConfig(ModCommonOptions.class, config -> config.elytraFlight = v);
                                                                    }
                                                                })
                                                                .controller(BooleanControllerBuilder::create)
                                                                .build()
                                                )
                                                .option(
                                                        Option.<Boolean>createBuilder()
                                                                .name(Component.translatable("survivalfly.options.flight_exhaustion"))
                                                                .description(
                                                                        OptionDescription.of(
                                                                                optionTooltip(
                                                                                        Component.translatable("survivalfly.options.flight_exhaustion.description"),
                                                                                        valueModifiable,
                                                                                        shouldModifyOnServer
                                                                                )
                                                                        )
                                                                )
                                                                .available(valueModifiable)
                                                                .binding(false, () -> {
                                                                    if (hasPermissionOnServer) {
                                                                        return serverConfig.flightExhaustion;
                                                                    } else {
                                                                        return common().flightExhaustion;
                                                                    }
                                                                }, v -> {
                                                                    if (hasPermissionOnServer) {
                                                                        updateServerConfig(serverConfig, server -> server.flightExhaustion = v);
                                                                    } else {
                                                                        Balm.config().updateLocalConfig(ModCommonOptions.class, config -> config.flightExhaustion = v);
                                                                    }
                                                                })
                                                                .controller(BooleanControllerBuilder::create)
                                                                .build()
                                                )
                                                .build()
                                )
                                .group(
                                        OptionGroup.createBuilder()
                                                .name(Component.translatable("survivalfly.options.client"))
                                                .description(OptionDescription.of(Component.translatable("survivalfly.options.client.description")))
                                                .option(
                                                        Option.<Boolean>createBuilder()
                                                                .name(Component.translatable("survivalfly.options.safe_mode"))
                                                                .description(OptionDescription.of(Component.translatable("survivalfly.options.safe_mode.description")))
                                                                .binding(true, () -> client().safeMode, v -> Balm.config().updateLocalConfig(ModClientOptions.class, config -> config.safeMode = v))
                                                                .controller(TickBoxControllerBuilder::create)
                                                                .addListener((opt, event) -> {
                                                                    if (event == OptionEventListener.Event.STATE_CHANGE || event == OptionEventListener.Event.INITIAL) {
                                                                        serverWarnings.setAvailable(!opt.pendingValue());
                                                                    }
                                                                })
                                                                .build()
                                                )
                                                .option(
                                                        serverWarnings
                                                )
                                                .build()
                                )
                                .build()
                )
                .build();
    }

    /**
     * @return an option tooltip, if the player has permission to modify it.
     */
    private static Component optionTooltip(Component tooltip, boolean valueModifiable, boolean shouldModifyOnServer) {
        if (!valueModifiable) {
            return Component.translatable("survivalfly.options.no_permission.tooltip");
        }

        return Component.translatable(shouldModifyOnServer
                        ? "survivalfly.server_option"
                        : "survivalfly.client_option")
                .copy().append(tooltip);
    }
}