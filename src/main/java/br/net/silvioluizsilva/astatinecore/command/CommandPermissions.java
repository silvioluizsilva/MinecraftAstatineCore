package br.net.silvioluizsilva.astatinecore.command;

/**
 * Centraliza os nós de permissão usados pelos comandos.
 */
public final class CommandPermissions {

    /** Permite recarregar configurações e serviços. */
    public static final String RELOAD = "astatinecore.command.reload";

    /** Permite consultar o estado operacional detalhado. */
    public static final String STATUS = "astatinecore.command.status";

    /** Permite consultar a saúde do banco. */
    public static final String DATABASE_HEALTH = "astatinecore.command.database.health";

    /** Permite solicitar uma reconexão imediata. */
    public static final String DATABASE_RECONNECT = "astatinecore.command.database.reconnect";

    private CommandPermissions() {
    }
}
