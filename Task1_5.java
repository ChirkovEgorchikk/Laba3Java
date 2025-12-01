/**
 * Класс Пистолет с возможностью перезарядки
 * Реализует требования задачи 1.5:
 * - Максимальная вместимость патронов
 * - Перезарядка с возвратом лишних патронов
 * - Разрядка
 * - Проверка состояния
 */
public class Task1_5 {
    private int ammo;               // Текущее количество патронов
    private final int maxCapacity;  // Максимальная вместимость (неизменяемая)

    /**
     * Конструктор с указанием максимальной вместимости
     * @param maxCapacity максимальное количество патронов
     */
    public Task1_5(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Максимальная вместимость должна быть положительной");
        }
        this.maxCapacity = maxCapacity;
        this.ammo = 0;  // Начинаем с пустым пистолетом
    }

    /**
     * Конструктор по умолчанию (вместимость 7 патронов)
     */
    public Task1_5() {
        this(7);
    }

    // Геттеры для доступа к состоянию
    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getAmmo() {
        return ammo;
    }

    /**
     * Проверка, заряжен ли пистолет
     * @return true если есть хотя бы один патрон
     */
    public boolean isLoaded() {
        return ammo > 0;
    }

    /**
     * Перезарядка пистолета
     * @param bullets количество патронов для зарядки
     * @return количество патронов, которые не поместились
     */
    public int reload(int bullets) {
        if (bullets < 0) {
            throw new IllegalArgumentException("Нельзя зарядить отрицательное количество патронов");
        }

        // Вычисляем доступное место и количество патронов для загрузки
        int spaceAvailable = maxCapacity - ammo;
        int bulletsToLoad = Math.min(bullets, spaceAvailable);
        ammo += bulletsToLoad;

        return bullets - bulletsToLoad;  // Возвращаем лишние патроны
    }

    /**
     * Полная разрядка пистолета
     * @return количество разряженных патронов
     */
    public int unload() {
        int currentAmmo = ammo;
        ammo = 0;
        return currentAmmo;
    }

    /**
     * Выстрел из пистолета
     * Если есть патроны - выстрел, иначе - осечка
     */
    public void shoot() {
        if (ammo > 0) {
            System.out.println("Бах!");
            ammo--;
        } else {
            System.out.println("Клац!");
        }
    }

    /**
     * Строковое представление пистолета
     */
    @Override
    public String toString() {
        return "Пистолет {патронов=" + ammo + "/" + maxCapacity +
                ", состояние=" + (isLoaded() ? "заряжен" : "разряжен") + "}";
    }
}