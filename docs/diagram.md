# Диаграмма классов: Factory и Strategy

```mermaid
classDiagram
    direction LR

    class StationFactory {
        +create(type: StationType, name: String) Station
    }
    class Station {
        -name: String
        -type: StationType
        -tracks: int
        +getName() String
        +getType() StationType
        +getTracks() int
    }
    class StationType {
        <<enumeration>>
        PASSENGER
        FREIGHT
        SORTING
    }

    StationFactory ..> Station : «Фабрика создаёт продукт»
    StationFactory ..> StationType : «выбирает по типу»
    Station --> StationType : «тип»

    class TariffStrategy {
        <<interface>>
        +cost(wagons: int) double
    }
    class StandardTariff
    class DiscountTariff

    TariffStrategy <|.. StandardTariff
    TariffStrategy <|.. DiscountTariff
```

**Роли:** `StationFactory` — Фабрика, `Station` — Продукт,
`StationType` — параметр выбора, `TariffStrategy` — Стратегия,
`StandardTariff`/`DiscountTariff` — конкретные стратегии.