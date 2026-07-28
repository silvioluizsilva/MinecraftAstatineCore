package br.net.silvioluizsilva.astatinecore.command;

import br.net.silvioluizsilva.astatinecore.AstatineCore;
import io.papermc.paper.command.brigadier.Commands;

import java.util.List;
import java.util.Objects;

/**
 * Registra as árvores Brigadier no ciclo de vida do Paper.
 */
public final class CommandRegistrar {

    private CommandRegistrar() {
    }

    /**
     * Registra todos os comandos, descrições e aliases.
     *
     * @param plugin instância principal
     * @param registrar registrador do Paper
     */
    public static void register(AstatineCore plugin, Commands registrar) {
        Objects.requireNonNull(plugin, "plugin");
        Objects.requireNonNull(registrar, "registrar");
        registrar.register(
                AstatineCoreCommand.create(plugin),
                "Exibe informações e administra o AstatineCore",
                List.of("acore")
        );
    }
}
