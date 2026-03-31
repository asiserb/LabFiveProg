package commands;

import java.io.BufferedReader;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * Менеджер команд. Регистрирует команды, диспетчеризует их выполнение
 * и хранит состояние выполняемых скриптов для предотвращения рекурсии.
 */
public class CommandManager {

    /** Зарегистрированные команды (имя → объект команды). */
    private final Map<String, Command> commands = new LinkedHashMap<>();

    /** Множество путей скриптов, которые сейчас выполняются (защита от рекурсии). */
    private final Set<String> executingScripts = new HashSet<>();

    /**
     * Регистрирует команду под указанным именем.
     *
     * @param name    имя команды (в нижнем регистре)
     * @param command объект команды
     */
    public void register(String name, Command command) {
        commands.put(name.toLowerCase(), command);
    }

    /**
     * Возвращает карту всех зарегистрированных команд.
     *
     * @return неизменяемый вид карты команд
     */
    public Map<String, Command> getCommands() {
        return commands;
    }

    /**
     * Выполняет команду, разбирая строку ввода на имя и аргументы.
     * Возвращает {@code false} если получена команда {@code exit}.
     *
     * @param line        строка ввода (имя команды + аргументы)
     * @param reader      поток для чтения дополнительных данных
     * @param interactive {@code true} для интерактивного режима
     * @return {@code false} если нужно завершить программу, иначе {@code true}
     */
    public boolean executeCommand(String line, BufferedReader reader, boolean interactive) {
        if (line == null || line.trim().isEmpty()) return true;

        String[] parts = line.trim().split("\\s+", 2);
        String name = parts[0].toLowerCase();
        String[] args = parts.length > 1 ? parts[1].split("\\s+") : new String[0];

        Command command = commands.get(name);
        if (command == null) {
            System.out.println("Неизвестная команда: '" + name + "'. Введите 'help' для справки.");
            return true;
        }

        if ("exit".equals(name)) {
            command.execute(args, reader, interactive);
            return false;
        }

        command.execute(args, reader, interactive);
        return true;
    }

    /**
     * Проверяет, выполняется ли сейчас скрипт с указанным путём.
     *
     * @param scriptPath абсолютный или относительный путь к скрипту
     * @return {@code true} если скрипт уже выполняется
     */
    public boolean isScriptExecuting(String scriptPath) {
        return executingScripts.contains(scriptPath);
    }

    /**
     * Регистрирует путь скрипта как выполняемый.
     *
     * @param scriptPath путь к скрипту
     */
    public void addExecutingScript(String scriptPath) {
        executingScripts.add(scriptPath);
    }

    /**
     * Снимает отметку о выполнении скрипта.
     *
     * @param scriptPath путь к скрипту
     */
    public void removeExecutingScript(String scriptPath) {
        executingScripts.remove(scriptPath);
    }


}
