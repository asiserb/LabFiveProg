package commands;

import manager.CollectionManager;
import model.Dragon;

import java.io.BufferedReader;

/**
 * Команда {@code head} — выводит первый элемент коллекции без удаления.
 */
public class HeadCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду head.
     *
     * @param collectionManager менеджер коллекции
     */
    public HeadCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Выводит первый элемент коллекции (не удаляет его).
     *
     * @param args        не используются
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        Dragon dragon = collectionManager.head();
        if (dragon == null) {
            System.out.println("Коллекция пуста.");
        } else {
            System.out.println(dragon);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "вывести первый элемент коллекции";
    }
}
