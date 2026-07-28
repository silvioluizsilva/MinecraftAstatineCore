package br.net.silvioluizsilva.astatinecore.api;

import org.bukkit.Bukkit;

import java.util.Optional;

/**
 * Localiza a API publicada no registro de serviços do Paper.
 */
public final class AstatineCoreProvider {

    private AstatineCoreProvider() {
    }

    /**
     * Procura a API sem lançar exceção quando o AstatineCore não está disponível.
     *
     * @return API registrada, quando presente
     */
    public static Optional<AstatineCoreApi> find() {
        return Optional.ofNullable(Bukkit.getServicesManager().load(AstatineCoreApi.class));
    }

    /**
     * Obtém a API ativa.
     *
     * @return API registrada
     * @throws IllegalStateException quando o AstatineCore não está disponível
     */
    public static AstatineCoreApi get() {
        return find().orElseThrow(() -> new IllegalStateException(
                "A API do AstatineCore não está registrada. Declare depend: [AstatineCore]."
        ));
    }
}
