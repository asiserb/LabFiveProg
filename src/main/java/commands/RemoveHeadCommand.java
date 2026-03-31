package commands;

import manager.CollectionManager;
import model.Dragon;

import java.io.BufferedReader;

/**
 * Команда {@code remove_head} — выводит первый элемент коллекции и удаляет его.
 */
public class RemoveHeadCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду remove_head.
     *
     * @param collectionManager менеджер коллекции
     */
    public RemoveHeadCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Извлекает и выводит первый элемент коллекции, затем удаляет его.
     *
     * @param args        не используются
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        Dragon dragon = collectionManager.removeHead();
        if (dragon == null) {
            System.out.println("Коллекция пуста.");
        } else {
            System.out.println("Удалён первый элемент:");
            System.out.println(dragon);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "вывести первый элемент коллекции и удалить его";
    }
}
