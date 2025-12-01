import java.util.*;

/**
 * Класс Телефонный справочник (Желтые страницы)
 * Реализует требования задачи 2.3:
 * - Хранение пар телефон-имя
 * - Поиск, добавление, удаление контактов
 * - Различные операции с данными
 */
public class Task2_3 {
    private Map<String, String> contacts; // имя -> телефон

    /**
     * Конструктор создает пустой справочник
     */
    public Task2_3() {
        this.contacts = new HashMap<>();
    }

    /**
     * Добавление или обновление контакта
     * @param phone телефон
     * @param name имя
     * @return старый телефон (если имя уже существовало) или null
     */
    public String addContact(String phone, String name) {
        if (phone == null || name == null) { // Проверяет, не являются ли телефон или имя null
            throw new IllegalArgumentException("Телефон и имя не могут быть null"); // Выбрасывает исключение, если найден null
        }

        String oldPhone = contacts.get(name); // Получает текущий телефон, связанный с именем (если имя уже есть)
        contacts.put(name, phone.trim()); // Добавляет или обновляет контакт, связывая имя с обрезанным телефоном
        return oldPhone;
    }

    /**
     * Удаление контакта по имени
     * @param name имя для удаления
     * @return true если контакт был удален
     */
    public boolean removeContact(String name) {
        if (name == null) return false;
        return contacts.remove(name) != null;
    }

    /**
     * Поиск телефона по имени
     */
    public String getPhone(String name) {
        return contacts.get(name);
    }

    /**
     * Проверка наличия телефона в справочнике
     */
    public boolean containsPhone(String phone) {
        return contacts.containsValue(phone);
    }

    /**
     * Проверка наличия имени в справочнике
     */
    public boolean containsName(String name) {
        return contacts.containsKey(name);
    }

    /**
     * Получение количества контактов
     */
    public int getContactCount() {
        return contacts.size();
    }

    /**
     * Получение всех пар имя-телефон в виде массива
     */
    public String[][] getAllPairs() {
        // Создание двухмерного массива для хранения пар "имя-телефон".
        // Размер массива определяется количеством контактов (contacts.size()).
        // Каждый внутренний массив будет иметь 2 элемента: [0] для имени, [1] для телефона
        String[][] pairs = new String[contacts.size()][2];
        int i = 0; // Создаем счетчик для индексации элементов в массиве 'pairs'
        // Итерация по всем записям (entries) в карте 'contacts'.
        // Map.Entry представляет собой пару "ключ-значение", где ключ - имя, значение - телефон
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            pairs[i][0] = entry.getKey(); // Запись имени (ключа) текущей записи в первый столбец текущей строки массива
            pairs[i][1] = entry.getValue(); // Запись телефона (значения) текущей записи во второй столбец текущей строки массива
            i++; // Увеличение счетчика для перехода к следующей строке массива
        }
        return pairs; // Возврат заполненного двухмерного массива со всеми парами "имя-телефон"
    }

    /**
     * Получение всех телефонов
     */
    public String[] getAllPhones() {
        return contacts.values().toArray(new String[0]);
    }

    /**
     * Получение всех имен
     */
    public String[] getAllNames() {
        return contacts.keySet().toArray(new String[0]);
    }

    /**
     * Поиск имен по началу
     * @param prefix начало имени для поиска
     */
    public String[] getNamesStartingWith(String prefix) {
        if (prefix == null) return new String[0]; // Если null, возвращает пустой массив строк

        List<String> matchingNames = new ArrayList<>(); // Создаем список для хранения найденных имен
        for (String name : contacts.keySet()) { // Перебираем каждое имя  из всех контактов
            if (name.startsWith(prefix)) { // Проверяем, начинается ли текущее имя с заданного префикса
                matchingNames.add(name); // Если да, добавляем это имя в список совпадений
            }
        }
        return matchingNames.toArray(new String[0]); //Преобразуем список найденных имен в массив строк и возвращает его
    }

    /**
     * Строковое представление всех контактов
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        // Перебирает каждую пару (имя-телефон) в коллекции контактов
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            // Добавляем телефон (значение) текущего контакта
            // Добавляем разделитель " - "
            // Добавляем имя  текущего контакта
            // Добавляем символ новой строки, чтобы каждый контакт был на отдельной строке
            sb.append(entry.getValue()).append(" - ").append(entry.getKey()).append("\n");
        }
        // Преобразуем StringBuilder в финальную строку, удаляем лишний перенос строки в конце и возвращаем её
        return sb.toString().trim();
    }
}