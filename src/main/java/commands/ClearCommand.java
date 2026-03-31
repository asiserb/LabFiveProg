package commands;

import manager.CollectionManager;

import java.io.BufferedReader;

/**
 * Команда {@code clear} — очищает коллекцию.
 */
public class ClearCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду clear.
     *
     * @param collectionManager менеджер коллекции
     */
    public ClearCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Удаляет все элементы из коллекции.
     *
     * @param args        не используются
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        collectionManager.clear();
        System.out.println("Коллекция очищена.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "очистить коллекцию";
    }
}
