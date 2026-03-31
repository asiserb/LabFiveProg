package model;

/**
 * Класс, представляющий голову дракона.
 */
public class DragonHead {

    /** Количество зубов. Не может быть null. */
    private Double toothCount;

    /**
     * Создаёт новый объект головы дракона.
     *
     * @param toothCount количество зубов (не null)
     */
    public DragonHead(Double toothCount) {
        this.toothCount = toothCount;
    }

    /**
     * Возвращает количество зубов.
     *
     * @return количество зубов
     */
    public Double getToothCount() {
        return toothCount;
    }

    /**
     * Устанавливает количество зубов.
     *
     * @param toothCount новое количество зубов (не null)
     */
    public void setToothCount(Double toothCount) {
        this.toothCount = toothCount;
    }

    /**
     * Возвращает строковое представление головы дракона.
     *
     * @return строка с количеством зубов
     */
    @Override
    public String toString() {
        return "DragonHead{toothCount=" + toothCount + "}";
    }
}
