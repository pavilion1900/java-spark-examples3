# Java Spark Examples

Набор примеров использования Apache Spark на Java для изучения основ работы с RDD и DataFrame API.

## Требования

- Java 21
- Gradle (wrapper встроен)
- Apache Spark 4.1.0

## Сборка и запуск

```bash
# Сборка проекта
./gradlew build

# Запуск примеров
./gradlew run --args="MyApp"      # Базовый пример Spark сессии
./gradlew run --args="MyApp1"     # Работа с RDD (Java API)
./gradlew run --args="MyApp2"     # Работа с RDD (Scala converters)
./gradlew run --args="MyApp3"     # Создание DataFrame из коллекции
./gradlew run --args="MyApp4"     # Spark SQL и DataFrame операции
./gradlew run --args="MyApp5"     # Чтение CSV из HDFS
```

## Описание примеров

| Файл | Описание |
|------|----------|
| `MyApp` | Инициализация SparkSession, вывод версии и информации о приложении |
| `MyApp1` | Создание и работа с RDD через JavaSparkContext API |
| `MyApp2` | Создание RDD через Scala-конвертеры JavaConverters |
| `MyApp3` | Создание DataFrame из Java-коллекции с явным определением схемы |
| `MyApp4` | Использование Spark SQL: создание представлений, SQL-запросы, агрегации |
| `MyApp5` | Чтение CSV-файла из HDFS с использованием Spark DataFrame Reader |

## Структура проекта

```
src/
├── main/
│   └── java/org/example/
│       ├── MyApp.java    # Базовый пример
│       ├── MyApp1.java   # RDD Java API
│       ├── MyApp2.java   # RDD Scala converters
│       ├── MyApp3.java   # DataFrame из коллекции
│       ├── MyApp4.java   # Spark SQL
│       └── MyApp5.java   # Чтение из HDFS
└── test/
    └── java/org/example/
        └── AppTest.java
```

## Зависимости

- `org.apache.spark:spark-sql_2.13:4.1.0` — основная зависимость Spark
- JUnit 5 для тестирования
