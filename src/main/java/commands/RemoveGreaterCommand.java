package commands;

import io.ConsoleInputReader;
import manager.CollectionManager;
import model.Dragon;

import java.io.BufferedReader;
import java.io.IOException;

/**
 * Команда {@code remove_greater} — удаляет из коллекции все элементы,
 * превышающие введённый дракон (сравнение по естественному порядку — по имени).
 */
public class RemoveGreaterCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду remove_greater.
     *
     * @param collectionManager менеджер коллекции
     */
    public RemoveGreaterCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Читает дракона из потока и удаляет все элементы коллекции,
     * которые больше него согласно {@link Dragon#compareTo(Dragon)}.
     *
     * @param args        не используются (объект вводится построчно)
     * @param reader      поток для чтения полей дракона
     * @param interactive {@code true} для вывода подсказок
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        ConsoleInputReader inputReader = new ConsoleInputReader(reader, interactive);
        try {
            if (interactive) {System.out.println("Введите дракона для сравнения:");}
            Dragon dragon = inputReader.readDragon(collectionManager);
            int removed = collectionManager.removeGreater(dragon);
            System.out.println("Удалено элементов: " + removed + ".");
        } catch (IOException e) {
            System.out.println("Ошибка при вводе данных: " + e.getMessage());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "удалить все элементы коллекции, превышающие заданный";
    }
}