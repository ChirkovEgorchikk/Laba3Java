// Импорты с короткими именами для удобства
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

/**
 * Класс с математическими утилитами
 * Реализует требования задачи 7.3:
 * - Использование коротких имен статических методов
 * - Возведение в степень
 */
public class Task7_3 {

    /**
     * Метод для возведения в степень с короткими именами методов
     * @param xStr строка с основанием
     * @param yStr строка с показателем степени
     * @return результат возведения в степень
     */
    public static double power(String xStr, String yStr) {
        if (xStr == null || yStr == null) {
            throw new IllegalArgumentException("Аргументы не могут быть null");
        }

        // Использование коротких имен статических методов
        int x = parseInt(xStr); // Преобразуем строковое значение xStr в целое число x
        int y = parseInt(yStr);  // Преобразуем строковое значение yStr в целое число y

        return pow(x, y); // Вычисляем x в степени y (используя Math.pow) и возвращает результат
    }

    /**
     * Вычисление квадрата числа
     */
    public static int square(String numberStr) {
        return (int) pow(parseInt(numberStr), 2);
    }

    /**
     * Вычисление квадратного корня
     */
    public static double squareRoot(String numberStr) {
        return Math.sqrt(parseInt(numberStr));
    }
}