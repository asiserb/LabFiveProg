package commands;

import io.ConsoleInputReader;
import manager.CollectionManager;
import model.Dragon;

import java.io.BufferedReader;
import java.io.IOException;

/**
 * Команда {@code update id} — обновляет элемент коллекции с указанным id.
 */
public class UpdateCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду update.
     *
     * @param collectionManager менеджер коллекции
     */
    public UpdateCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Обновляет дракона с заданным id. Id передаётся первым аргументом в строке команды.
     * Новые поля читаются из потока построчно.
     *
     * @param args        {@code args[0]} — id обновляемого элемента
     * @param reader      поток для чтения новых полей
     * @param interactive {@code true} для вывода подсказок
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        if (args.length == 0) {
            System.out.println("Использование: update <id>");
            return;
        }

        long id;
        try {
            id = Long.parseLong(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: '" + args[0] + "' не является числом.");
            return;
        }

        if (!collectionManager.containsId(id)) {
            System.out.println("Ошибка: элемент с id=" + id + " не найден.");
            return;
        }

        ConsoleInputReader inputReader = new ConsoleInputReader(reader, interactive);
        try {
            Dragon newDragon = inputReader.readDragonForUpdate();
            collectionManager.updateById(id, newDragon);
            System.out.println("Элемент с id=" + id + " успешно обновлён.");
        } catch (IOException e) {
            System.out.println("Ошибка при вводе данных: " + e.getMessage());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "update <id> — обновить элемент коллекции с заданным id";
    }
}
