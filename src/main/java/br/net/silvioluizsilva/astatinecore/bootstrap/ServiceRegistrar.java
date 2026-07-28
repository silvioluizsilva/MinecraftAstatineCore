package br.net.silvioluizsilva.astatinecore.bootstrap;

import br.net.silvioluizsilva.astatinecore.api.StatusService;
import br.net.silvioluizsilva.astatinecore.AstatineCore;
import br.net.silvioluizsilva.astatinecore.api.TaskScheduler;
import br.net.silvioluizsilva.astatinecore.service.DefaultStatusService;
import br.net.silvioluizsilva.astatinecore.scheduler.PaperTaskScheduler;

import java.util.Objects;

/**
 * Declara os serviços que compõem a aplicação.
 */
public final class ServiceRegistrar {

    private ServiceRegistrar() {
    }

    /**
     * Registra todos os serviços na ordem de dependência.
     *
     * @param plugin instância principal
     * @param context contexto compartilhado
     */
    public static void register(AstatineCore plugin, PluginContext context) {
        Objects.requireNonNull(plugin, "plugin");
        Objects.requireNonNull(context, "context");
        context.services().register(StatusService.class, new DefaultStatusService());
        context.services().register(TaskScheduler.class, new PaperTaskScheduler(plugin, context.logger()));
    }
}
