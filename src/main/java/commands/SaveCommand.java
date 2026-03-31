package commands;

import io.XmlParser;
import manager.CollectionManager;

import java.io.BufferedReader;
import java.io.IOException;

/**
 * Команда {@code save} — сохраняет коллекцию в XML-файл.
 */
public class SaveCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /** Путь к файлу для сохранения. */
    private final String filePath;

    /**
     * Создаёт команду save.
     *
     * @param collectionManager менеджер коллекции
     * @param filePath          путь к файлу
     */
    public SaveCommand(CollectionManager collectionManager, String filePath) {
        this.collectionManager = collectionManager;
        this.filePath = filePath;
    }

    /**
     * Сохраняет текущую коллекцию в XML-файл.
     *
     * @param args        не используются
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        try {
            XmlParser.writeToFile(filePath, collectionManager.getDragons());
            System.out.println("Коллекция сохранена в файл: " + filePath);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: " + e.getMessage());
        } catch (SecurityException e) {
            System.out.println("Нет прав доступа для записи в файл: " + filePath);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "сохранить коллекцию в файл";
    }
}
