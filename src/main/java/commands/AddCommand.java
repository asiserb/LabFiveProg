package commands;

import io.ConsoleInputReader;
import manager.CollectionManager;
import model.Dragon;
import io.ConsoleInputReader;
import manager.CollectionManager;
import model.Dragon;

import java.io.BufferedReader;
import java.io.IOException;

/**
 * Команда {@code add} — добавляет новый элемент в коллекцию.
 * Все поля объекта вводятся пользователем интерактивно (кроме автогенерируемых).
 */
public class AddCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду add.
     *
     * @param collectionManager менеджер коллекции
     */
    public AddCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Читает поля нового дракона из потока и добавляет его в коллекцию.
     *
     * @param args        не используются (поля вводятся построчно)
     * @param reader      поток для чтения полей объекта
     * @param interactive {@code true} для вывода подсказок
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        ConsoleInputReader inputReader = new ConsoleInputReader(reader, interactive);
        try {
            Dragon dragon = inputReader.readDragon(collectionManager);
            collectionManager.add(dragon);
            System.out.println("Дракон '" + dragon.getName() + "' добавлен с id=" + dragon.getId() + ".");
        } catch (IOException e) {
            System.out.println("Ошибка при вводе данных: " + e.getMessage());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "добавить новый элемент в коллекцию";
    }
}
