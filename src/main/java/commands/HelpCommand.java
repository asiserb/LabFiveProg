package commands;



import java.io.BufferedReader;
import java.util.Map;

/**
 * Команда {@code help} — выводит справку по всем доступным командам.
 */
public class HelpCommand implements Command {

    /** Менеджер команд, из которого берётся список команд. */
    private final CommandManager commandManager;

    /**
     * Создаёт команду help.
     *
     * @param commandManager менеджер команд
     */
    public HelpCommand(CommandManager commandManager) {
        this.commandManager = commandManager;
    }

    /**
     * Выводит список всех зарегистрированных команд с описанием.
     *
     * @param args        не используются
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        System.out.println("Доступные команды:");
        for (Map.Entry<String, Command> entry : commandManager.getCommands().entrySet()) {
            System.out.printf("  %-35s %s%n", entry.getKey(), entry.getValue().getDescription());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "вывести справку по доступным командам";
    }
}
