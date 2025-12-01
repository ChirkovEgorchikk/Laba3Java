/**
 * Класс для представления неизменяемого имени человека
 * Реализует требования задачи 1.7:
 * - Гарантия непустоты хотя бы одного параметра
 * - Неизменяемость объекта
 * - Гибкие конструкторы
 */
public final class Task1_7 {
    private final String lastName;   // Фамилия
    private final String firstName;  // Имя
    private final String middleName; // Отчество

    /**
     * Конструктор только с именем
     */
    public Task1_7(String firstName) {
        this("", firstName, "");
    }

    /**
     * Конструктор с именем и фамилией
     */
    public Task1_7(String firstName, String lastName) {
        this(lastName, firstName, "");
    }

    /**
     * Полный конструктор с фамилией, именем и отчеством
     */
    public Task1_7(String lastName, String firstName, String middleName) {
        // Проверка, что хотя бы один параметр не пустой
        if ((lastName == null || lastName.trim().isEmpty()) &&
                (firstName == null || firstName.trim().isEmpty()) &&
                (middleName == null || middleName.trim().isEmpty())) {
            throw new IllegalArgumentException("Хотя бы один параметр имени должен быть не пустым");
        }

        // Тримминг и обработка null значений
        this.lastName = lastName != null ? lastName.trim() : "";
        this.firstName = firstName != null ? firstName.trim() : "";
        this.middleName = middleName != null ? middleName.trim() : "";
    }

    // Геттеры (объект неизменяемый, поэтому сеттеров нет)
    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    /**
     * Форматированное строковое представление имени
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        // Добавляем компоненты в правильном порядке
        if (!lastName.isEmpty()) { // Проверяем, что фамилия не пуста
            result.append(lastName);  // Добавляем фамилию к строковому конструктору
        }

        if (!firstName.isEmpty()) {
            if (result.length() > 0) result.append(" "); // Если в результате уже есть текст (фамилия), добавляем пробел
            result.append(firstName);
        }

        if (!middleName.isEmpty()) {
            if (result.length() > 0) result.append(" ");
            result.append(middleName);
        }

        return result.toString(); // Преобразуем строковый конструктор в финальную строку и возвращаем её
    }
}