import commands.*;
import io.XmlParser;
import manager.CollectionManager;
import model.Dragon;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;

/**
 * Главный класс приложения. Точка входа в программу.
 * Загружает коллекцию из XML-файла (путь передаётся аргументом командной строки),
 * регистрирует все команды и запускает интерактивный цикл ввода.
 */
public class Main {

    /**
     * Точка входа в программу.
     *
     * @param argv аргументы командной строки; {@code argv[0]} — путь к XML-файлу
     */
    public static void main(String[] argv) {
        if (argv.length == 0) {
            System.out.println("Использование: необходимо добавить файл в Run Configuration");
            System.exit(1);
        }

        String filePath = argv[0];
        CollectionManager collectionManager = new CollectionManager();

        // Загрузка коллекции из файла
        try {
            LinkedList<Dragon> dragons = XmlParser.readFromFile(filePath);
            collectionManager.setDragons(dragons);
            System.out.println("Загружено элементов из файла: " + dragons.size());
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + filePath + ". Коллекция пуста.");
        } catch (SecurityException e) {
            System.out.println("Нет прав доступа к файлу: " + filePath + ". Коллекция пуста.");
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage() + ". Коллекция пуста.");
        }

        // Инициализация менеджера команд
        CommandManager commandManager = new CommandManager();

        // Регистрация всех команд
        commandManager.register("help",                        new HelpCommand(commandManager));
        commandManager.register("info",                        new InfoCommand(collectionManager));
        commandManager.register("show",                        new ShowCommand(collectionManager));
        commandManager.register("add",                         new AddCommand(collectionManager));
        commandManager.register("update",                      new UpdateCommand(collectionManager));
        commandManager.register("remove_by_id",               new RemoveByIdCommand(collectionManager));
        commandManager.register("clear",                       new ClearCommand(collectionManager));
        commandManager.register("save",                        new SaveCommand(collectionManager, filePath));
        commandManager.register("execute_script",              new ExecuteScriptCommand(commandManager));
        commandManager.register("exit",                        new ExitCommand());
        commandManager.register("head",                        new HeadCommand(collectionManager));
        commandManager.register("remove_head",                 new RemoveHeadCommand(collectionManager));
        commandManager.register("remove_greater",              new RemoveGreaterCommand(collectionManager));
        commandManager.register("count_less_than_character",   new CountLessThanCharacterCommand(collectionManager));
        commandManager.register("print_descending",            new PrintDescendingCommand(collectionManager));
        commandManager.register("print_unique_color",          new PrintUniqueColorCommand(collectionManager));

        // Интерактивный цикл
        System.out.println("Программа запущена. Введите 'help' для справки.");
        try (BufferedReader stdinReader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            System.out.print("> ");
            while ((line = stdinReader.readLine()) != null) {
                boolean continueRunning = commandManager.executeCommand(line.trim(), stdinReader, true);
                if (!continueRunning) {
                    break;
                }
                System.out.print("> ");
            }
        } catch (IOException e) {
            System.out.println("Критическая ошибка ввода: " + e.getMessage());
        }
    }
}
