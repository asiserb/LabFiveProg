package model;
import java.time.LocalDateTime;

/**
 * Класс, представляющий дракона. Реализует интерфейс {@link Comparable}
 * для сортировки по умолчанию (лексикографически по имени).
 */
public class Dragon implements Comparable<Dragon> {

    /**
     * Уникальный идентификатор дракона.
     * Не может быть null, должен быть больше 0, генерируется автоматически.
     */
    private Long id;

    /**
     * Имя дракона. Не может быть null или пустой строкой.
     */
    private String name;

    /**
     * Координаты дракона. Не может быть null.
     */
    private Coordinates coordinates;

    /**
     * Дата и время создания записи.
     * Не может быть null, генерируется автоматически.
     */
    private LocalDateTime creationDate;

    /**
     * Возраст дракона. Должен быть больше 0.
     */
    private long age;

    /**
     * Цвет дракона. Не может быть null.
     */
    private Color color;

    /**
     * Тип дракона. Может быть null.
     */
    private DragonType type;

    /**
     * Характер дракона. Не может быть null.
     */
    private DragonCharacter character;

    /**
     * Голова дракона. Может быть null.
     */
    private DragonHead head;

    /**
     * Создаёт нового дракона со всеми полями.
     *
     * @param id           уникальный идентификатор
     * @param name         имя дракона
     * @param coordinates  координаты
     * @param creationDate дата создания
     * @param age          возраст
     * @param color        цвет
     * @param type         тип (может быть null)
     * @param character    характер
     * @param head         голова (может быть null)
     */
    public Dragon(Long id, String name, Coordinates coordinates, LocalDateTime creationDate,
                  long age, Color color, DragonType type, DragonCharacter character, DragonHead head) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.age = age;
        this.color = color;
        this.type = type;
        this.character = character;
        this.head = head;
    }

    /**
     * Возвращает идентификатор дракона.
     *
     * @return id дракона
     */
    public Long getId() {
        return id;
    }

    /**
     * Устанавливает идентификатор дракона.
     *
     * @param id новый id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Возвращает имя дракона.
     *
     * @return имя
     */
    public String getName() {
        return name;
    }

    /**
     * Устанавливает имя дракона.
     *
     * @param name новое имя
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Возвращает координаты дракона.
     *
     * @return координаты
     */
    public Coordinates getCoordinates() {
        return coordinates;
    }

    /**
     * Устанавливает координаты дракона.
     *
     * @param coordinates новые координаты
     */
    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    /**
     * Возвращает дату создания.
     *
     * @return дата создания
     */
    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    /**
     * Устанавливает дату создания.
     *
     * @param creationDate новая дата создания
     */
    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Возвращает возраст дракона.
     *
     * @return возраст
     */
    public long getAge() {
        return age;
    }

    /**
     * Устанавливает возраст дракона.
     *
     * @param age новый возраст
     */
    public void setAge(long age) {
        this.age = age;
    }

    /**
     * Возвращает цвет дракона.
     *
     * @return цвет
     */
    public Color getColor() {
        return color;
    }

    /**
     * Устанавливает цвет дракона.
     *
     * @param color новый цвет
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Возвращает тип дракона.
     *
     * @return тип (может быть null)
     */
    public DragonType getType() {
        return type;
    }

    /**
     * Устанавливает тип дракона.
     *
     * @param type новый тип (может быть null)
     */
    public void setType(DragonType type) {
        this.type = type;
    }

    /**
     * Возвращает характер дракона.
     *
     * @return характер
     */
    public DragonCharacter getCharacter() {
        return character;
    }

    /**
     * Устанавливает характер дракона.
     *
     * @param character новый характер
     */
    public void setCharacter(DragonCharacter character) {
        this.character = character;
    }

    /**
     * Возвращает голову дракона.
     *
     * @return голова (может быть null)
     */
    public DragonHead getHead() {
        return head;
    }

    /**
     * Устанавливает голову дракона.
     *
     * @param head новая голова (может быть null)
     */
    public void setHead(DragonHead head) {
        this.head = head;
    }

    /**
     * Сравнивает дракона с другим по имени (лексикографически).
     *
     * @param other другой дракон
     * @return отрицательное, ноль или положительное число
     */
    @Override
    public int compareTo(Dragon other) {
        return this.name.compareTo(other.name);
    }

    /**
     * Возвращает строковое представление дракона.
     *
     * @return строка с полями дракона
     */
    @Override
    public String toString() {
        return "Dragon{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", coordinates=" + coordinates +
                ", creationDate=" + creationDate +
                ", age=" + age +
                ", color=" + color +
                ", type=" + type +
                ", character=" + character +
                ", head=" + head +
                '}';
    }
}
