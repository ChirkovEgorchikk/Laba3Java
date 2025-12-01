/**
 * Класс Стрелок - может использовать различное оружие
 * Реализует требования задачи 5.8:
 * - Стрелок имеет имя и оружие
 * - Может стрелять, если есть оружие
 */
public class Task5_8 {
    private String name;
    private Task4_1_Weapon weapon;

    /**
     * Конструктор только с именем (без оружия)
     */
    public Task5_8(String name) {
        this(name, null);
    }

    /**
     * Полный конструктор с именем и оружием
     */
    public Task5_8(String name, Task4_1_Weapon weapon) {
        if (name == null || name.trim().isEmpty()) {  // Проверка: имя не должно быть null или пустой строкой
            throw new IllegalArgumentException("Имя стрелка не может быть пустым");
        }
        this.name = name; // Присваиваем переданное имя полю объекта
        this.weapon = weapon;
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    } // Геттер для получения имени стрелка

    public void setName(String name) {
        this.name = name;
    } // Сеттер для установки нового имени стрелка

    public Task4_1_Weapon getWeapon() {
        return weapon;
    } // Геттер для получения объекта оружия

    public void setWeapon(Task4_1_Weapon weapon) {
        this.weapon = weapon;
    } // Сеттер для установки нового объекта оружия

    /**
     * Основной метод - стрельба
     * Если есть оружие - стреляет по правилам оружия
     * Если нет оружия - сообщает о невозможности стрельбы
     */
    public void shoot() {
        if (weapon != null) {
            weapon.shoot();
        } else {
            System.out.println(": не могу участвовать в перестрелке");
        }
    }

    @Override // Указываем, что этот метод переопределяет стандартный метод toString().
    public String toString() { // Метод для получения строкового представления объекта "Стрелок"
        return "Стрелок {" + name +
                ", оружие=" + (weapon != null ? weapon.toString() : "нет") + "}";
    }
}