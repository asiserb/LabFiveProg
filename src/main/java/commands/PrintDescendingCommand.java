package commands;

import manager.CollectionManager;
import model.Dragon;

import java.io.BufferedReader;
import java.util.List;

/**
 * Команда {@code print_descending} — выводит элементы коллекции в порядке убывания
 * согласно естественной сортировке (по имени, в обратном алфавитном порядке).
 */
public class PrintDescendingCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду print_descending.
     *
     * @param collectionManager менеджер коллекции
     */
    public PrintDescendingCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Выводит элементы коллекции в порядке убывания.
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
        List<Dragon> descending = collectionManager.getDescending();
        System.out.println("Элементы в порядке убывания:");
        for (Dragon dragon : descending) {
            System.out.println(dragon);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "вывести элементы коллекции в порядке убывания";
    }
}

