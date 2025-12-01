/**
 * Класс Автомат - подвид оружия с высокой скорострельностью
 * Наследует от Weapon и добавляет функционал автоматической стрельбы
 */
public class Task3_4 extends Task4_1_Weapon {
    private final int fireRate;     // выстрелов в секунду
    private final int maxCapacity;  // максимальная вместимость

    /**
     * Конструктор по умолчанию
     */
    public Task3_4() {
        super(0); // Устанавливаем начальные патроны в 0
        this.maxCapacity = 30; // Устанавливаем максимальную вместимость по умолчанию (30)
        this.fireRate = 30; // Устанавливаем скорострельность по умолчанию (30 выстрелов/сек)
    }

    /**
     * Конструктор с указанием вместимости
     */
    public Task3_4(int maxCapacity) {
        super(0);
        if (maxCapacity <= 0) { // Проверка: вместимость должна быть положительной
            throw new IllegalArgumentException("Вместимость должна быть положительной");
        }
        this.maxCapacity = maxCapacity; // Устанавливаем максимальную вместимость из аргумента
        this.fireRate = Math.max(1, maxCapacity / 2);  // Гарантируем минимум 1 выстрел/сек
    }

    /**
     * Конструктор с указанием вместимости и скорострельности
     */
    public Task3_4(int maxCapacity, int fireRate) {
        super(0);
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть положительной");
        }
        if (fireRate <= 0) {
            throw new IllegalArgumentException("Скорострельность должна быть положительной");
        }
        this.maxCapacity = maxCapacity; // Устанавливаем максимальную вместимость из аргумента
        this.fireRate = fireRate; // Устанавливаем скорострельность из аргумента
    }

    // Геттеры
    public int getFireRate() {
        return fireRate;
    } // Метод для получения значения скорострельности

    public int getMaxCapacity() {
        return maxCapacity;
    } // Метод для получения значения максимальной вместимости

    /**
     * Выстрел - автоматическая очередь
     */
    @Override // Указываем, что метод shoot() переопределяет метод из родительского класса
    public void shoot() {
        System.out.println("Автоматическая очередь из " + fireRate + " выстрелов:");
        for (int i = 0; i < fireRate; i++) { // Цикл выполняет количество "выстрелов" равное скорострельности
            if (getAmmo() > 0) { // Проверяет наличие патронов
                System.out.println("Бах!");
                useAmmo();  // useAmmo() вернет true, но нам важно только уменьшение патронов
            } else {
                System.out.println("Клац!");
            }
        }
    }

    /**
     * Стрельба в течение N секунд (ВСЕГДА делает все выстрелы)
     */
    public void shootSeconds(int seconds) {
        if (seconds <= 0) {  // Проверка: время стрельбы должно быть положительным
            System.out.println("Время стрельбы должно быть положительным");
            return; // Завершаем выполнение метода
        }

        int totalShots = seconds * fireRate; // Рассчитываем общее количество выстрелов за заданное время
        System.out.println("Стрельба " + seconds + " секунд (" + totalShots + " выстрелов):");

        for (int i = 0; i < totalShots; i++) { // Цикл выполняет общее количество выстрелов
            if (getAmmo() > 0) { // Проверяет наличие патронов
                System.out.println("Бах!");
                useAmmo(); // Использует один патрон
            } else {
                System.out.println("Клац!");
            }
        }
    }

    /**
     * Перезарядка автомата
     */
    public int reload(int bullets) {
        if (bullets < 0) {
            throw new IllegalArgumentException("Нельзя зарядить отрицательное количество патронов");
        }

        int spaceAvailable = maxCapacity - getAmmo(); // Рассчитываем количество свободного места в магазине
        // Определяем, сколько патронов будет загружено (не больше чем есть или сколько места)
        int bulletsToLoad = Math.min(bullets, spaceAvailable);

        load(bulletsToLoad); // Загружаем рассчитанное количество патронов
        return bullets - bulletsToLoad; // Возвращаем количество неизрасходованных патронов
    }

    /**
     * Разрядка автомата - РЕШЕНИЕ БЕЗ ИЗМЕНЕНИЯ РОДИТЕЛЯ
     */
    public int unload() {
        int currentAmmo = getAmmo(); // Сохраняем текущее количество патронов

        // "Обнуляем" патроны, стреляя до конца
        int shotsFired = 0; // Инициализируем счетчик выстрелов при разрядке
        while (getAmmo() > 0) { // Цикл продолжает работу, пока есть патроны
            useAmmo(); // "Выстреливаем" один патрон
            shotsFired++; // Увеличиваем счетчик произведенных выстрелов
        }
        System.out.println("При разрядке произведено " + shotsFired + " выстрелов");

        return currentAmmo; // Возвращаем начальное количество патронов до разрядки
    }

    /**
     * Проверка заряженности
     */
    public boolean isLoaded() {
        return getAmmo() > 0;
    }  // Возвращаем true, если количество патронов больше нуля

    @Override // Указываем, что метод toString() переопределяет метод из класса Object
    public String toString() { // Метод для получения строкового представления автомата
        return "Автомат {патронов=" + getAmmo() + "/" + maxCapacity +
                ", скорострельность=" + fireRate + " выстр/сек}";
    }
}