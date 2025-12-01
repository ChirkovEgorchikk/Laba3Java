/**
 * Класс Пистолет, наследующий от абстрактного класса Weapon
 * Реализует специфическую логику пистолета
 */
public class Task4_1 extends Task4_1_Weapon {
    private final int maxCapacity;  // Максимальная вместимость

    public Task4_1(int maxCapacity) {
        super(0);  // Начинаем с пустым оружием
        if (maxCapacity <= 0) { // Проверка: вместимость должна быть положительной
            throw new IllegalArgumentException("Вместимость должна быть положительной");
        }
        this.maxCapacity = maxCapacity;  // Инициализация максимальной вместимости пистолета
    }

    public Task4_1() {
        this(7);
    }

    @Override // Указывает, что этот метод переопределяет метод стрельбы из родительского класса
    public void shoot() { // Метод для стрельбы
        if (useAmmo()) { // Пытаемся потратить один патрон (метод из родительского класса)
            System.out.println("Бах!");
        } else {
            System.out.println("Клац!");
        }
    }

    /**
     * Перезарядка пистолета - исправленная версия
     */
    public int reload(int bullets) {
        if (bullets < 0) {
            throw new IllegalArgumentException("Нельзя зарядить отрицательное количество патронов");
        }

        int currentAmmo = getAmmo(); // Получаем текущее количество патронов
        int spaceAvailable = maxCapacity - currentAmmo;  // Рассчитываем свободное место в магазине
        // Определяет, сколько патронов реально будет загружено (не больше, чем есть или сколько места)
        int bulletsToLoad = Math.min(bullets, spaceAvailable);

        // Загружаем дополнительные патроны
        load(bulletsToLoad);

        return bullets - bulletsToLoad; // Возвращает количество неизрасходованных патронов
    }

    /**
     * Полная разрядка
     */
    public int unload() {
        int currentAmmo = getAmmo(); // Получаем текущее количество патронов
        load(-currentAmmo);  // Убираем все патроны
        return currentAmmo;// Возвращаем количество выгруженных патронов
    }

    /**
     * Проверка заряженности
     */
    public boolean isLoaded() {
        return getAmmo() > 0;
    } // Возвращаем true, если патронов больше нуля

    public int getMaxCapacity() {
        return maxCapacity;
    } // Метод возвращает максимальную вместимость магазина

    @Override // Переопределение метода для строкового представления объекта
    public String toString() {
        return "Пистолет {патронов=" + getAmmo() + "/" + maxCapacity +
                ", состояние=" + (isLoaded() ? "заряжен" : "разряжен") + "}";
    }
}