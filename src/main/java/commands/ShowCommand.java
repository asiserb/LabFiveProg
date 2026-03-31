package commands;

import manager.CollectionManager;
import model.Dragon;

import java.io.BufferedReader;

/**
 * Команда {@code show} — выводит все элементы коллекции.
 */
public class ShowCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду show.
     *
     * @param collectionManager менеджер коллекции
     */
    public ShowCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Выводит строковое представление каждого элемента коллекции.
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
        for (Dragon dragon : collectionManager.getDragons()) {
            System.out.println(dragon);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "вывести все элементы коллекции";
    }
}
