/**
 * Абстрактный класс Оружие - базовый класс для всех видов оружия
 * Реализует общую логику работы с боеприпасами
 */
public abstract class Task4_1_Weapon {
    private int ammo;  // Количество патронов

    /**
     * Конструктор с начальным количеством патронов
     */
    public Task4_1_Weapon(int ammo) {
        if (ammo < 0) throw new RuntimeException("Количество патронов не может быть отрицательным");
        this.ammo = ammo;
    }

    /**
     * Абстрактный метод выстрела - должен быть реализован в наследниках
     */
    public abstract void shoot();

    /**
     * Получение текущего количества патронов
     */
    public int getAmmo() {
        return ammo;
    }

    /**
     * Использование одного патрона
     * @return true если патрон был использован, false если патронов нет
     */
    public boolean useAmmo() {
        if (ammo == 0) return false;
        ammo--;
        return true;
    }

    /**
     * Установка определенного количества патронов (ЗАМЕНЯЕТ текущее количество)
     */
    public void setAmmo(int newAmmo) {
        if (newAmmo < 0) {
            throw new RuntimeException("Количество патронов не может быть отрицательным");
        }
        this.ammo = newAmmo;
    }

    /**
     * Загрузка определенного количества патронов (ДОБАВЛЯЕТ, а не заменяет)
     * @param additionalAmmo количество патронов для добавления
     * @return предыдущее количество патронов
     */
    public int load(int additionalAmmo) {
        if (additionalAmmo < 0) {
            throw new RuntimeException("Количество патронов не может быть отрицательным");
        }
        int oldAmmo = this.ammo;
        this.ammo += additionalAmmo;  // ДОБАВЛЯЕМ патроны
        return oldAmmo;
    }
}