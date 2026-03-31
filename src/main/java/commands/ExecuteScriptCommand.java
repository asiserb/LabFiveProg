package commands;


import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * Команда {@code execute_script file_name} — читает и исполняет команды из указанного файла.
 * Предотвращает рекурсивный вызов одного и того же скрипта.
 */
public class ExecuteScriptCommand implements Command {

    /** Менеджер команд для выполнения строк из скрипта. */
    private final CommandManager commandManager;

    /**
     * Создаёт команду execute_script.
     *
     * @param commandManager менеджер команд
     */
    public ExecuteScriptCommand(CommandManager commandManager) {
        this.commandManager = commandManager;
    }

    /**
     * Читает файл скрипта построчно и выполняет каждую строку как команду.
     * Если скрипт уже выполняется (рекурсия), выводит сообщение об ошибке.
     *
     * @param args        {@code args[0]} — путь к файлу скрипта
     * @param reader      не используется (скрипт читается из файла)
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        if (args.length == 0) {
            System.out.println("Использование: execute_script <file_name>");
            return;
        }

        String filePath = args[0];

        if (commandManager.isScriptExecuting(filePath)) {
            System.out.println("Ошибка: рекурсивный вызов скрипта '" + filePath + "' обнаружен и прерван.");
            return;
        }

        commandManager.addExecutingScript(filePath);

        try (BufferedReader scriptReader = new BufferedReader(new FileReader(filePath))) {
            System.out.println("Выполнение скрипта: " + filePath);
            String line;
            int lineNum = 0;
            while ((line = scriptReader.readLine()) != null) {
                lineNum++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")){
                    continue;
                }
                System.out.println("[скрипт:" + lineNum + "] " + line);
                boolean continueRunning = commandManager.executeCommand(line, scriptReader, false);
                if (!continueRunning) {
                    System.exit(0);
                }
            }
            System.out.println("Скрипт '" + filePath + "' выполнен.");
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: файл скрипта не найден: " + filePath);
        } catch (SecurityException e) {
            System.out.println("Ошибка: нет прав доступа к файлу: " + filePath);
        } catch (IOException e) {
            System.out.println("Ошибка при чтении скрипта: " + e.getMessage());
        } finally {
            commandManager.removeExecutingScript(filePath);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "execute_script <file_name> — выполнить скрипт из файла";
    }
}

