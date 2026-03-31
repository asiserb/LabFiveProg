package io;
import manager.CollectionManager;
import model.Color;
import model.Coordinates;
import model.Dragon;
import model.DragonCharacter;
import model.DragonHead;
import model.DragonType;

import java.io.BufferedReader;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Вспомогательный класс для интерактивного чтения объекта {@link Dragon}
 * из потока ввода (консоль или скрипт-файл).
 * При интерактивном режиме выводит подсказки для каждого поля.
 */
public class ConsoleInputReader {

    /** Поток для чтения данных. */
    private final BufferedReader reader;

    /** Признак интерактивного режима (вывод подсказок). */
    private final boolean interactive;

    /**
     * Создаёт новый объект чтения.
     *
     * @param reader      поток для чтения
     * @param interactive {@code true} для интерактивного режима с подсказками
     */
    public ConsoleInputReader(BufferedReader reader, boolean interactive) {
        this.reader = reader;
        this.interactive = interactive;
    }

    /**
     * Читает все поля дракона из потока и создаёт новый объект {@link Dragon}.
     * Поля {@code id} и {@code creationDate} генерируются автоматически.
     *
     * @param manager менеджер коллекции для генерации уникального id
     * @return новый объект {@link Dragon}
     * @throws IOException при ошибке чтения или достижении конца потока
     */
    public Dragon readDragon(CollectionManager manager) throws IOException {
        long id = manager.generateId();
        LocalDateTime creationDate = LocalDateTime.now();

        String name = readName();
        Float x = readCoordinateX();
        long y = readCoordinateY();
        Coordinates coordinates = new Coordinates(x, y);
        long age = readAge();
        Color color = readColor();
        DragonType type = readType();
        DragonCharacter character = readCharacter();
        DragonHead head = readHead();

        return new Dragon(id, name, coordinates, creationDate, age, color, type, character, head);
    }

    /**
     * Читает объект {@link Dragon} для обновления (id и creationDate не затрагиваются).
     * Используется командой {@code update}.
     *
     * @return новый объект {@link Dragon} (id = 0, creationDate = null)
     * @throws IOException при ошибке чтения
     */
    public Dragon readDragonForUpdate() throws IOException {
        String name = readName();
        Float x = readCoordinateX();
        long y = readCoordinateY();
        Coordinates coordinates = new Coordinates(x, y);
        long age = readAge();
        Color color = readColor();
        DragonType type = readType();
        DragonCharacter character = readCharacter();
        DragonHead head = readHead();

        return new Dragon(0L, name, coordinates, null, age, color, type, character, head);
    }

    /**
     * Читает непустое имя дракона.
     *
     * @return строка-имя
     * @throws IOException при ошибке чтения
     */
    private String readName() throws IOException {
        while (true) {
            if (interactive){
                System.out.print("Введите name: ");
            }
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("Конец потока ввода");
            }
            if (!line.trim().isEmpty()){
                return line.trim();
            }
            if (interactive) {
                System.out.println("Ошибка: name не может быть пустым.");
            }
            else throw new IOException("name не может быть пустым");
        }
    }

    /**
     * Читает координату X (Float, не null).
     *
     * @return значение X
     * @throws IOException при ошибке чтения
     */
    private Float readCoordinateX() throws IOException {
        while (true) {
            if (interactive){
                System.out.print("Введите coordinates.x: ");
            }
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("Конец потока ввода");
            }
            try {
                return Float.parseFloat(line.trim());
            } catch (NumberFormatException e) {
                if (interactive) {
                    System.out.println("Ошибка: введите число (например 3.14).");
                } else {
                    throw new IOException("Некорректное значение coordinates.x: " + line.trim());
                }
            }
        }
    }

    /**
     * Читает координату Y (long).
     *
     * @return значение Y
     * @throws IOException при ошибке чтения
     */
    private long readCoordinateY() throws IOException {
        while (true) {
            if (interactive) System.out.print("Введите coordinates.y: ");
            String line = reader.readLine();
            if (line == null) throw new IOException("Конец потока ввода");
            try {
                return Long.parseLong(line.trim());
            } catch (NumberFormatException e) {
                if (interactive) System.out.println("Ошибка: введите целое число.");
                else throw new IOException("Некорректное значение coordinates.y: " + line.trim());
            }
        }
    }

    /**
     * Читает возраст дракона (long, строго больше 0).
     *
     * @return возраст
     * @throws IOException при ошибке чтения
     */
    private long readAge() throws IOException {
        while (true) {
            if (interactive) System.out.print("Введите age (целое число > 0): ");
            String line = reader.readLine();
            if (line == null) throw new IOException("Конец потока ввода");
            try {
                long val = Long.parseLong(line.trim());
                if (val > 0) return val;
                if (interactive) System.out.println("Ошибка: age должен быть больше 0.");
                else throw new IOException("age должен быть больше 0");
            } catch (NumberFormatException e) {
                if (interactive) System.out.println("Ошибка: введите целое число.");
                else throw new IOException("Некорректное значение age: " + line.trim());
            }
        }
    }

    /**
     * Читает цвет дракона (обязательное поле, не null).
     * Перед вводом выводит список допустимых значений.
     *
     * @return значение Color
     * @throws IOException при ошибке чтения
     */
    private Color readColor() throws IOException {
        if (interactive) {
            System.out.println("Доступные значения color: GREEN, ORANGE, WHITE, BROWN");
            System.out.print("Введите color: ");
        }
        while (true) {
            String line = reader.readLine();
            if (line == null) throw new IOException("Конец потока ввода");
            try {
                return Color.valueOf(line.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                if (interactive) {
                    System.out.println("Ошибка: введите одно из: GREEN, ORANGE, WHITE, BROWN");
                    System.out.print("Введите color: ");
                } else throw new IOException("Некорректное значение color: " + line.trim());
            }
        }
    }

    /**
     * Читает тип дракона (может быть null — пустая строка).
     * Перед вводом выводит список допустимых значений.
     *
     * @return значение DragonType или null
     * @throws IOException при ошибке чтения
     */
    private DragonType readType() throws IOException {
        if (interactive) {
            System.out.println("Доступные значения type (Enter = null): WATER, UNDERGROUND, AIR, FIRE");
            System.out.print("Введите type (или Enter для null): ");
        }
        while (true) {
            String line = reader.readLine();
            if (line == null) throw new IOException("Конец потока ввода");
            if (line.trim().isEmpty()) return null;
            try {
                return DragonType.valueOf(line.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                if (interactive) {
                    System.out.println("Ошибка: введите одно из: WATER, UNDERGROUND, AIR, FIRE (или Enter для null)");
                    System.out.print("Введите type: ");
                } else throw new IOException("Некорректное значение type: " + line.trim());
            }
        }
    }

    /**
     * Читает характер дракона (обязательное поле, не null).
     * Перед вводом выводит список допустимых значений.
     *
     * @return значение DragonCharacter
     * @throws IOException при ошибке чтения
     */
    private DragonCharacter readCharacter() throws IOException {
        if (interactive) {
            System.out.println("Доступные значения character: GOOD, CHAOTIC, CHAOTIC_EVIL");
            System.out.print("Введите character: ");
        }
        while (true) {
            String line = reader.readLine();
            if (line == null) throw new IOException("Конец потока ввода");
            try {
                return DragonCharacter.valueOf(line.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                if (interactive) {
                    System.out.println("Ошибка: введите одно из: GOOD, CHAOTIC, CHAOTIC_EVIL");
                    System.out.print("Введите character: ");
                } else throw new IOException("Некорректное значение character: " + line.trim());
            }
        }
    }

    /**
     * Читает голову дракона. Пустая строка означает null (голова отсутствует).
     *
     * @return объект DragonHead или null
     * @throws IOException при ошибке чтения
     */
    private DragonHead readHead() throws IOException {
        if (interactive) System.out.print("Введите head.toothCount (или Enter для null): ");
        String line = reader.readLine();
        if (line == null) throw new IOException("Конец потока ввода");
        if (line.trim().isEmpty()) return null;

        while (true) {
            try {
                return new DragonHead(Double.parseDouble(line.trim()));
            } catch (NumberFormatException e) {
                if (interactive) {
                    System.out.println("Ошибка: введите число (например 42.0) или Enter для null.");
                    System.out.print("Введите head.toothCount: ");
                    line = reader.readLine();
                    if (line == null) throw new IOException("Конец потока ввода");
                    if (line.trim().isEmpty()) return null;
                } else throw new IOException("Некорректное значение head.toothCount: " + line.trim());
            }
        }
    }
}