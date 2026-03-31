package commands;

import manager.CollectionManager;
import model.Color;

import java.io.BufferedReader;
import java.util.Set;

/**
 * Команда {@code print_unique_color} — выводит уникальные значения поля {@code color}
 * всех элементов коллекции.
 */
public class PrintUniqueColorCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду print_unique_color.
     *
     * @param collectionManager менеджер коллекции
     */
    public PrintUniqueColorCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Выводит уникальные значения поля {@code color} из коллекции.
     * Если коллекция пуста — выводит соответствующее сообщение.
     *
     * @param args        не используются
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        if (collectionManager.getDragons().isEmpty()) {
            System.out.println("Коллекция пуста.");
            return;
        }
        Set<Color> colors = collectionManager.getUniqueColors();
        System.out.println("Уникальные значения color:");
        for (Color color : colors) {
            System.out.println("  " + color);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "вывести уникальные значения поля color всех элементов";
    }
}

