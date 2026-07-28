package br.net.silvioluizsilva.astatinecore.bootstrap;

import br.net.silvioluizsilva.astatinecore.AstatineCore;
import br.net.silvioluizsilva.astatinecore.api.AstatineCoreApi;
import org.bukkit.plugin.ServicePriority;

import java.util.Objects;

/**
 * Publica a API somente depois da inicialização completa da aplicação.
 */
public final class ApiRegistrar {

    private ApiRegistrar() {
    }

    /**
     * Registra a API no ServicesManager do Paper.
     *
     * @param plugin instância principal
     * @param context contexto inicializado
     */
    public static void register(AstatineCore plugin, PluginContext context) {
        Objects.requireNonNull(plugin, "plugin");
        Objects.requireNonNull(context, "context");
        AstatineCoreApi api = new DefaultAstatineCoreApi(plugin.getPluginMeta().getVersion(), context);
        plugin.getServer().getServicesManager().register(
                AstatineCoreApi.class,
                api,
                plugin,
                ServicePriority.Normal
        );
    }
}
