package br.net.silvioluizsilva.astatinecore.bootstrap;

import br.net.silvioluizsilva.astatinecore.api.AstatineCoreApi;
import br.net.silvioluizsilva.astatinecore.api.AstatineCoreSettings;
import br.net.silvioluizsilva.astatinecore.api.StatusService;
import br.net.silvioluizsilva.astatinecore.api.TaskScheduler;
import br.net.silvioluizsilva.astatinecore.api.DatabaseAccess;
import br.net.silvioluizsilva.astatinecore.config.PluginConfig;
import br.net.silvioluizsilva.astatinecore.service.ManagedService;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.bukkit.plugin.Plugin;

/**
 * Implementação interna do contrato público do AstatineCore.
 */
final class DefaultAstatineCoreApi implements AstatineCoreApi {

    private final String pluginVersion;
    private final PluginContext context;
    private final ConcurrentMap<String, DatabaseAccess> databaseAccesses = new ConcurrentHashMap<>();

    DefaultAstatineCoreApi(String pluginVersion, PluginContext context) {
        this.pluginVersion = Objects.requireNonNull(pluginVersion, "pluginVersion");
        this.context = Objects.requireNonNull(context, "context");
    }

    @Override
    public String pluginVersion() {
        return pluginVersion;
    }

    @Override
    public AstatineCoreSettings settings() {
        PluginConfig config = context.configManager().current();
        return new AstatineCoreSettings(
                config.language(),
                config.database().enabled(),
                context.databaseManager().isConnected(),
                config.logging().debug()
        );
    }

    @Override
    public StatusService status() {
        return context.services().resolve(StatusService.class);
    }

    @Override
    public TaskScheduler scheduler() {
        return context.services().resolve(TaskScheduler.class);
    }

    @Override
    public DatabaseAccess database(Plugin owner) {
        Objects.requireNonNull(owner, "owner");
        return databaseAccesses.computeIfAbsent(owner.getName(), ignored -> new DefaultDatabaseAccess(context, owner));
    }

    @Override
    public <T extends ManagedService> Optional<T> findService(Class<T> contract) {
        return context.services().find(contract);
    }
}
