package commands;

import manager.CollectionManager;

import java.io.BufferedReader;

/**
 * Команда {@code remove_by_id id} — удаляет элемент коллекции по идентификатору.
 */
public class RemoveByIdCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду remove_by_id.
     *
     * @param collectionManager менеджер коллекции
     */
    public RemoveByIdCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Удаляет дракона с указанным id из коллекции.
     *
     * @param args        {@code args[0]} — id удаляемого элемента
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        if (args.length == 0) {
            System.out.println("Использование: remove_by_id <id>");
            return;
        }

        long id;
        try {
            id = Long.parseLong(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: '" + args[0] + "' не является числом.");
            return;
        }

        if (collectionManager.removeById(id)) {
            System.out.println("Элемент с id=" + id + " удалён.");
        } else {
            System.out.println("Элемент с id=" + id + " не найден.");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "remove_by_id <id> — удалить элемент коллекции по id";
    }
}
