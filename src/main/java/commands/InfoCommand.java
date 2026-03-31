package commands;

import manager.CollectionManager;

import java.io.BufferedReader;

/**
 * Команда {@code info} — выводит информацию о коллекции.
 */
public class InfoCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду info.
     *
     * @param collectionManager менеджер коллекции
     */
    public InfoCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Выводит тип коллекции, дату инициализации и количество элементов.
     *
     * @param args        не используются
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        System.out.println(collectionManager.getInfo());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "вывести информацию о коллекции (тип, дата инициализации, количество элементов)";
    }
}
