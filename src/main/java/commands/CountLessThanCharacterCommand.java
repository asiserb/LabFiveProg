package commands;

import manager.CollectionManager;
import model.DragonCharacter;

import java.io.BufferedReader;

/**
 * Команда {@code count_less_than_character character} — выводит количество
 * элементов, значение поля {@code character} которых меньше заданного.
 */
public class CountLessThanCharacterCommand implements Command {

    /** Менеджер коллекции. */
    private final CollectionManager collectionManager;

    /**
     * Создаёт команду count_less_than_character.
     *
     * @param collectionManager менеджер коллекции
     */
    public CountLessThanCharacterCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    /**
     * Выводит количество драконов, характер которых меньше указанного.
     * Значение характера передаётся аргументом в строке команды.
     *
     * @param args        {@code args[0]} — значение {@link DragonCharacter}
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        if (args.length == 0) {
            System.out.println("Использование: count_less_than_character <character>");
            System.out.println("Доступные значения: GOOD, CHAOTIC, CHAOTIC_EVIL");
            return;
        }

        DragonCharacter character;
        try {
            character = DragonCharacter.valueOf(args[0].toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: недопустимое значение '" + args[0] + "'.");
            System.out.println("Доступные значения: GOOD, CHAOTIC, CHAOTIC_EVIL");
            return;
        }

        long count = collectionManager.countLessThanCharacter(character);
        System.out.println("Количество элементов с character < " + character + ": " + count);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "count_less_than_character <character> — количество элементов с character меньше заданного";
    }
}

