package model;

/**
 * Класс, представляющий координаты объекта на плоскости.
 */
public class Coordinates {

    /** Координата X. Не может быть null. */
    private Float x;

    /** Координата Y. */
    private long y;

    /**
     * Создаёт новый объект координат.
     *
     * @param x координата X (не null)
     * @param y координата Y
     */
    public Coordinates(Float x, long y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Возвращает координату X.
     *
     * @return координата X
     */
    public Float getX() {
        return x;
    }

    /**
     * Устанавливает координату X.
     *
     * @param x новая координата X (не null)
     */
    public void setX(Float x) {
        this.x = x;
    }

    /**
     * Возвращает координату Y.
     *
     * @return координата Y
     */
    public long getY() {
        return y;
    }

    /**
     * Устанавливает координату Y.
     *
     * @param y новая координата Y
     */
    public void setY(long y) {
        this.y = y;
    }

    /**
     * Возвращает строковое представление координат.
     *
     * @return строка в формате "(x, y)"
     */
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
