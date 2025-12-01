/**
 * Класс Точка в двумерном пространстве
 * Реализует требования задачи 6.2:
 * - Переопределение equals для сравнения по координатам
 * - Неизменяемость
 */
public class Task6_2 {
    private final int x; // Приватное и неизменяемое (final) поле для координаты X
    private final int y;

    /**
     * Конструктор точки
     */
    public Task6_2(int x, int y) {
        this.x = x; // Присваиваеv переданное значение x полю объекта
        this.y = y;
    }

    // Геттеры
    public int getX() { return x; } // Возвращаем значение координаты X
    public int getY() { return y; }

    /**
     * Переопределение equals для сравнения точек по координатам
     */
    @Override // Указываем, что этот метод переопределяет метод equals() из класса Object
    public boolean equals(Object obj) {
        if (this == obj) return true; // Если объекты ссылаются на один и тот же участок памяти, они равны
        // Проверка: если переданный объект null ИЛИ классы объектов не совпадают, они не могут быть равны
        if (obj == null || getClass() != obj.getClass()) return false;

        Task6_2 other = (Task6_2) obj;
        return x == other.x && y == other.y; //Точки равны, если их координаты X совпадают И координаты Y совпадают
    }



    /**
     * Строковое представление точки
     */
    @Override // Указываем, что этот метод переопределяет метод toString() из класса Object
    public String toString() {
        return "(" + x + ";" + y + ")";
    } // Формируем строку в формате "(X;Y)"
}