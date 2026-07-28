# AstatineCore

**AstatineCore** é uma base reutilizável para plugins Paper, criada por **Sílvio Luiz da Silva**. Ela reúne estrutura de aplicação, configuração tipada, internacionalização, serviços, comandos, tarefas, acesso seguro ao MySQL e uma API pública para plugins consumidores.

Versão atual: **0.1.1**

Artefato: `astatinecore-0.1.1.jar`
Licença: [MIT](LICENSE)

## Destaques

- Base modular, com responsabilidades separadas entre bootstrap, serviços, comandos, listeners e persistência.
- MySQL opcional com HikariCP, TLS, credenciais externas ao código e princípio de menor privilégio.
- Migrações SQL idempotentes, ordenadas, protegidas por checksum, bloqueio concorrente e prevenção de downgrade.
- Reconexão controlada e estados observáveis para indisponibilidade temporária do banco.
- Configuração imutável e validada; recargas inválidas preservam a última configuração funcional.
- Mensagens em `pt_BR` e `en_US`, com suporte a MiniMessage.
- API pública para plugins consumidores, sem expor credenciais ou detalhes internos.
- Testes automatizados, Checkstyle, SpotBugs, JaCoCo, inspeção do JAR e OWASP Dependency-Check integrados ao build.

## Requisitos

- Paper 26.2
- JDK 25 ou 26 (bytecode Java 25)
- Maven 3.9+
- MySQL 8.0+ (somente quando o banco estiver habilitado)

## Compilação

No diretório do AstatineCore:

```bash
mvn clean verify
```

O artefato é criado em:

```text
target/astatinecore-0.1.1.jar
```

Para construir AstatineCore e PluginExample juntos, execute `mvn verify` na pasta `Codigo-Fonte`.

## Instalação no Paper

1. Gere o JAR com `mvn clean verify`.
2. Copie `target/astatinecore-0.1.1.jar` para `plugins/` do servidor Paper.
3. Inicie o servidor uma vez para gerar `plugins/AstatineCore/config.yml`.
4. Ajuste a configuração local e reinicie o Paper.

O banco de dados vem desabilitado por padrão.

## Configuração e segurança do MySQL

Antes de habilitar `database.enabled`, crie o banco e a conta de execução com permissões mínimas. O script de referência está em `src/main/resources/sql/000_database_user.sql`.

A conta usada pelo plugin deve ter apenas `SELECT`, `INSERT`, `UPDATE`, `DELETE`, `CREATE`, `ALTER` e `INDEX` no banco do plugin. Não conceda privilégios administrativos, `DROP` ou `GRANT OPTION`.

Nunca versione o `config.yml` operacional ou registre senha, token, URL JDBC completa e material de certificado em logs. Em produção, use TLS com validação de certificado.

Consulte [a orientação de segurança MySQL](docs/mysql-security.md) antes de ativar o banco.

### Migrações

O catálogo `sql/migrations.list` define a ordem das migrações. Cada script deve ser idempotente e seguir o padrão `NNN_descricao.sql`.

O executor cria o histórico de esquema, protege a execução concorrente com bloqueio MySQL, verifica o SHA-256 de scripts aplicados e impede alterações históricas ou downgrade de esquema. Nunca edite uma migração já aplicada: crie outra, com novo número, e adicione-a ao catálogo.

## Comandos

| Comando | Finalidade | Permissão |
| --- | --- | --- |
| `/astatinecore` ou `/acore` | Exibe nome e versão. | Pública |
| `/astatinecore reload` | Recarrega configuração e idiomas. | `astatinecore.command.reload` |
| `/astatinecore status` | Exibe tempo ativo e serviços. | `astatinecore.command.status` |
| `/astatinecore status database` | Detalha o estado do banco. | `astatinecore.command.status` |
| `/astatinecore database health` | Consulta a saúde do banco. | `astatinecore.command.database.health` |
| `/astatinecore database reconnect` | Solicita reconexão imediata. | `astatinecore.command.database.reconnect` |

As permissões administrativas são concedidas por `astatinecore.admin` e têm `op` como padrão.

## Arquitetura

```text
br.net.silvioluizsilva.astatinecore
├── api          contratos públicos para plugins consumidores
├── bootstrap    composição e ciclo de vida
├── command      comandos, permissões e sugestões
├── config       leitura e validação da configuração
├── database     conexões, transações e migrações
├── language     catálogos e mensagens
├── logging      logs e mascaramento de dados sensíveis
├── scheduler    tarefas Bukkit/Paper rastreadas
├── service      regras de negócio e serviços gerenciados
└── web          contratos preparatórios, sem servidor HTTP ativo
```

Comandos e listeners funcionam como adaptadores. Regras de negócio devem permanecer em serviços, registrados centralmente e resolvidos por contratos tipados.

## API para outros plugins

Plugins consumidores devem declarar a dependência:

```yaml
depend: [AstatineCore]
```

E depender apenas da API pública:

```java
AstatineCoreApi api = AstatineCoreProvider.get();
AstatineCoreSettings settings = api.settings();
TaskScheduler scheduler = api.scheduler();
StatusService status = api.status();
```

No Maven, use `br.net.silvioluizsilva:astatinecore:0.1.1` com escopo `provided`. O JAR do AstatineCore deve estar instalado no servidor e não deve ser incorporado novamente ao JAR consumidor.

Para uma integração opcional, use `AstatineCoreProvider.find()` e declare `softdepend: [AstatineCore]`.

## Qualidade e segurança de dependências

`mvn clean verify` executa:

- Maven Enforcer;
- JUnit 5 e Mockito;
- Checkstyle;
- SpotBugs;
- JaCoCo;
- inspeção portátil do JAR sombreado;
- OWASP Dependency-Check com NVD e CISA.

O build falha para vulnerabilidades com CVSS igual ou superior a 7. A política e a exceção estritamente documentada estão em [docs/dependency-security.md](docs/dependency-security.md).

## Tarefas e concorrência

`TaskScheduler` oferece tarefas síncronas, atrasadas, repetitivas e assíncronas, sempre rastreadas e canceladas no desligamento. Código assíncrono não deve acessar entidades, mundos nem outros elementos não thread-safe da API Bukkit.

Esta versão usa o agendador Bukkit/Paper e declara `folia-supported: false`. Não marque um consumidor como compatível com Folia antes de implementar os agendadores global, regional e por entidade.

## Interface web

Não há servidor HTTP ativo nesta versão. O pacote `web` contém apenas contratos preparatórios. A definição de arquitetura, autenticação, TLS, proxy reverso, CORS, auditoria e testes de segurança será tratada em uma etapa futura.

## Contribuição

Consulte [CONTRIBUTING.md](CONTRIBUTING.md) antes de enviar alterações. Toda mudança deve manter o build `mvn clean verify` aprovado, não introduzir segredos no repositório e respeitar os contratos públicos da API.
