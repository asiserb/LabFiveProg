package manager;


import model.Color;
import model.Dragon;
import model.DragonCharacter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/**
 * Менеджер коллекции драконов. Управляет {@link LinkedList} объектов {@link Dragon},
 * предоставляя методы добавления, удаления, обновления и получения информации.
 */
public class CollectionManager {

    /** Основная коллекция драконов. */
    private LinkedList<Dragon> dragons;

    /** Дата и время инициализации коллекции. */
    private final LocalDateTime initDate;

    /**
     * Создаёт новый менеджер с пустой коллекцией.
     */
    public CollectionManager() {
        this.dragons = new LinkedList<>();
        this.initDate = LocalDateTime.now();
    }

    /**
     * Генерирует уникальный идентификатор для нового дракона
     * (на единицу больше текущего максимального id в коллекции).
     *
     * @return уникальный id
     */
    public long generateId() {
        long maxId = 0;
        for (Dragon d : dragons) {
            if (d.getId() > maxId) {
                maxId = d.getId();
            }
        }
        return maxId + 1;
    }

    /**
     * Добавляет дракона в коллекцию.
     *
     * @param dragon дракон для добавления
     */
    public void add(Dragon dragon) {
        dragons.add(dragon);
    }

    /**
     * Возвращает текущую коллекцию драконов.
     *
     * @return коллекция {@link LinkedList} объектов {@link Dragon}
     */
    public LinkedList<Dragon> getDragons() {
        return dragons;
    }

    /**
     * Заменяет текущую коллекцию (используется при загрузке из файла).
     *
     * @param dragons новая коллекция
     */
    public void setDragons(LinkedList<Dragon> dragons) {
        this.dragons = dragons;
    }

    /**
     * Возвращает дату инициализации коллекции.
     *
     * @return дата инициализации
     */
    public LocalDateTime getInitDate() {
        return initDate;
    }

    /**
     * Формирует строку с информацией о коллекции.
     *
     * @return строка с типом, датой инициализации и количеством элементов
     */
    public String getInfo() {
        return "Тип коллекции : " + dragons.getClass().getName() + "\n" +
                "Дата инициализации: " + initDate + "\n" +
                "Количество элементов: " + dragons.size();
    }

    /**
     * Обновляет дракона с заданным id новыми данными.
     * Идентификатор и дата создания сохраняются из исходного объекта.
     *
     * @param id        идентификатор обновляемого дракона
     * @param newDragon объект с новыми данными
     * @return {@code true} если обновление выполнено успешно
     */
    public boolean updateById(long id, Dragon newDragon) {
        for (int i = 0; i < dragons.size(); i++) {
            if (dragons.get(i).getId().equals(id)) {
                newDragon.setId(id);
                newDragon.setCreationDate(dragons.get(i).getCreationDate());
                dragons.set(i, newDragon);
                return true;
            }
        }
        return false;
    }

    /**
     * Удаляет дракона из коллекции по идентификатору.
     *
     * @param id идентификатор удаляемого дракона
     * @return {@code true} если элемент был найден и удалён
     */
    public boolean removeById(long id) {
        Iterator<Dragon> iter = dragons.iterator();
        while (iter.hasNext()) {
            if (iter.next().getId().equals(id)) {
                iter.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Удаляет все элементы коллекции.
     */
    public void clear() {
        dragons.clear();
    }

    /**
     * Возвращает первый элемент коллекции без его удаления.
     *
     * @return первый дракон или {@code null} если коллекция пуста
     */
    public Dragon head() {
        return dragons.isEmpty() ? null : dragons.getFirst();
    }

    /**
     * Возвращает первый элемент коллекции и удаляет его.
     *
     * @return первый дракон или {@code null} если коллекция пуста
     */
    public Dragon removeHead() {
        return dragons.isEmpty() ? null : dragons.removeFirst();
    }

    /**
     * Удаляет из коллекции все элементы, превышающие заданный дракон
     * согласно естественной сортировке (по имени).
     *
     * @param dragon дракон для сравнения
     * @return количество удалённых элементов
     */
    public int removeGreater(Dragon dragon) {
        int count = 0;
        Iterator<Dragon> iter = dragons.iterator();
        while (iter.hasNext()) {
            Dragon d = iter.next();
            if (d.compareTo(dragon) > 0) {
                iter.remove();
                count++;
            }
        }
        return count;
    }

    /**
     * Подсчитывает количество драконов, характер которых меньше заданного
     * (согласно порядку объявления в перечислении).
     *
     * @param character значение характера для сравнения
     * @return количество элементов с меньшим значением характера
     */
    public long countLessThanCharacter(DragonCharacter character) {
        long count = 0;
        for (Dragon d : dragons) {
            if (d.getCharacter().compareTo(character) < 0) {
                count++;
            }
        }
        return count;
    }

    /**
     * Возвращает список элементов коллекции в порядке убывания
     * согласно естественной сортировке.
     *
     * @return список драконов в порядке убывания
     */
    public List<Dragon> getDescending() {
        List<Dragon> list = new ArrayList<>(dragons);
        Collections.sort(list, Collections.reverseOrder());
        return list;
    }

    /**
     * Возвращает множество уникальных значений поля {@code color} всех элементов.
     *
     * @return множество цветов
     */
    public Set<Color> getUniqueColors() {
        Set<Color> colors = new HashSet<>();
        for (Dragon d : dragons) {
            colors.add(d.getColor());
        }
        return colors;
    }

    /**
     * Проверяет, существует ли в коллекции дракон с указанным id.
     *
     * @param id идентификатор для проверки
     * @return {@code true} если дракон с таким id существует
     */
    public boolean containsId(long id) {
        for (Dragon d : dragons) {
            if (d.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}