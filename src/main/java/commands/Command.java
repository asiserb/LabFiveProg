package commands;

import java.io.BufferedReader;

/**
 * Интерфейс, описывающий команду приложения.
 * Каждая конкретная команда реализует этот интерфейс.
 */
public interface Command {

    /**
     * Выполняет команду.
     *
     * @param args        аргументы, переданные вместе с именем команды в одной строке
     * @param reader      поток для чтения дополнительных данных (консоль или файл скрипта)
     * @param interactive {@code true} если работа в интерактивном режиме (показывать подсказки)
     */
    void execute(String[] args, BufferedReader reader, boolean interactive);

    /**
     * Возвращает краткое описание команды для справки.
     *
     * @return строка с описанием команды
     */
    String getDescription();
}
