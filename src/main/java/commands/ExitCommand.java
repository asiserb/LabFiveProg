package commands;

import java.io.BufferedReader;

/**
 * Команда {@code exit} — завершает работу программы без сохранения.
 */
public class ExitCommand implements Command {

    /**
     * Создаёт команду exit.
     */
    public ExitCommand() {}

    /**
     * Выводит сообщение о завершении. Сам выход обрабатывается в {@link CommandManager}.
     *
     * @param args        не используются
     * @param reader      не используется
     * @param interactive не используется
     */
    @Override
    public void execute(String[] args, BufferedReader reader, boolean interactive) {
        System.out.println("Завершение работы программы.");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDescription() {
        return "завершить программу (без сохранения)";
    }
}
