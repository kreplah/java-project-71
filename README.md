# Вычислитель отличий (Java)

[![hexlet-check](https://github.com/kreplah/java-project-71/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/kreplah/java-project-71/actions)

[![CI](https://github.com/kreplah/java-project-71/actions/workflows/ci.yml/badge.svg)](https://github.com/kreplah/java-project-71/actions/workflows/ci.yml)

Консольная утилита, которая сравнивает два файла JSON или YAML по ключам первого уровня и выводит разницу в трёх форматах. Вы разбираете аргументы командной строки через picocli, читаете оба формата через Jackson и выносите каждый формат вывода в свой класс. Тесты на JUnit вы пишете сами, а сборка в GitHub Actions проверяет стиль и порог покрытия.

Учебный проект Хекслета: https://ru.hexlet.io/programs/java
Как это должно работать: https://asciinema.org/a/NFIQgLVMu1ymFsqg4ESeOQeXi

## Стек

- **Язык:** Java 21+ (или ваша версия JDK)
- **Система сборки:** Gradle
- **Зависимости:**
  - `picocli` — разбор аргументов командной строки (CLI)
  - `Jackson` (`jackson-databind`, `jackson-dataformat-yaml`) — чтение и парсинг JSON и YAML
  - `JUnit 5` — модульное тестирование

## Установка

```bash
git clone https://github.com/kreplah/java-project-71.git
cd java-project-71/app
./gradlew installDist
```

## Использование

```bash
# Справка по командам и опциям
./build/install/app/bin/app -h

# Сравнение двух плоских JSON-файлов (формат stylish по умолчанию)
./build/install/app/bin/app src/test/resources/file1.json src/test/resources/file2.json
```

## Демонстрация работы


https://asciinema.org/a/Oy6g34p4QLRueF5K
https://asciinema.org/a/K5dMEUDenxGwk1eR
https://asciinema.org/a/Wm6GwvXmglNbbmbd

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.
