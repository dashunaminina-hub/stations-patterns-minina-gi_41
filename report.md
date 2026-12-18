# Лабораторная работа №5

## Шаблоны в проекте

### Singleton — Config
Классы: `Config`.
Фрагмент кода:
```java
private static Config instance;
private Config() {}
public static Config getInstance() {
    if (instance == null) instance = new Config();
    return instance;
}
```
Признак: закрытый (private) конструктор и статический метод `getInstance()`, который создаёт единственный экземпляр.
Зачем: общие настройки программы (название отделения) должны существовать в одном экземпляре.

### Factory — StationFactory
Классы: `StationFactory`, `Station`, `StationType`.
Фрагмент кода:
```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER: return new Station(name, type, 4);
        case FREIGHT:   return new Station(name, type, 8);
        ...
    }
}
```
Признак: статический метод `create(...)`, который по параметру `StationType` выбирает, с каким числом путей создать станцию.
Зачем: скрывает от вызывающего кода детали создания станции нужного типа.

### Observer — StationRegistry / StationListener
Классы: `StationRegistry` (издатель), `StationListener` (подписчик).
Фрагмент кода:
```java
private final List<StationListener> listeners = new ArrayList<>();
public void subscribe(StationListener listener) { listeners.add(listener); }
for (StationListener listener : listeners) listener.stationAdded(station);
```
Признак: список подписчиков, метод `subscribe()`, цикл оповещения в `add(...)`.
Зачем: при добавлении станции уведомляются все подписчики.

### Strategy — TariffStrategy
Классы: `TariffStrategy`, `StandardTariff`, `DiscountTariff`.
Фрагмент кода:
```java
public interface TariffStrategy { double cost(int wagons); }
public class StandardTariff implements TariffStrategy { ... }
```
Признак: интерфейс с одним методом `cost(int wagons)` и несколько его реализаций.
Зачем: позволяет подменять способ расчёта стоимости обработки вагона, не меняя вызывающий код.

## Вывод

Замена цепочки `if` в `ReportPrinter` на шаблон Strategy сделала код
открытым для расширения: новый формат добавляется отдельным классом
и одной строкой в `Map`, без правки метода `print`. Старые тесты
прошли без изменений, что подтверждает сохранение поведения.
Strategy убрал дублирование и снизил риск сломать работающие ветки
при добавлении нового формата (xml).