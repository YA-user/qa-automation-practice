# Java QA Automation Practice

Учебный проект по автоматизации тестирования на Java.

## Стек

- Java 17+
- Maven
- JUnit 5
- Rest-Assured
- Jackson
- Selenide
- AssertJ

## Что реализовано

- API-тесты DaData:
  - поиск города по IP через актуальный endpoint `iplocate/address`;
  - подсказки адресов через `suggest/address`;
  - негативная проверка с невалидным токеном.
- DTO/POJO-классы для запросов и ответов.
- UI/e2e-тест для поиска товаров на OTC с сохранением результатов в текстовый файл.
- Конспект теории в `docs/theory-notes.md`.
- Описание использования AI в `docs/ai-usage.md`.

## Настройка DaData

Зарегистрируйтесь на DaData и получите API-ключ.

Токен нельзя хранить в коде или коммитить в Git. Перед запуском позитивных API-тестов задайте переменную окружения:

```bash
export DADATA_TOKEN=your_token_here
```

Если `DADATA_TOKEN` не задан, позитивные API-тесты будут пропущены.

Остальные настройки, endpoint base URL и тестовые данные лежат в:

```text
src/test/resources/config.properties
```

## Запуск

По умолчанию UI-тесты исключены, чтобы обычный запуск не зависел от браузера и состояния внешнего сайта:

```bash
mvn test
```

Запустить только API-тесты:

```bash
mvn test -Dgroups=api
```

Запустить UI-тест:

```bash
mvn test -Dgroups=ui -DexcludedGroups=
```

Запустить все тесты, включая UI:

```bash
mvn test -DexcludedGroups=
```

Результаты UI-теста сохраняются в:

```text
results/otc-products.txt
```

## Коммиты

Коммиты в проекте ведутся на русском языке, например:

- `Инициализация Maven-проекта`
- `Добавлены API-тесты DaData`
- `Добавлен e2e-тест поиска товаров на OTC`

## Архитектура

API-часть разделена по слоям:

- `specification` — общие настройки Rest-Assured `RequestSpecification`;
- `service` — методы обращения к API;
- `dto` — POJO-модели запросов и ответов;
- `endpoint` — enum с endpoint-ами;
- `config` — чтение настроек из `config.properties` и `DADATA_TOKEN`;
- `tests` — JUnit 5 тесты.

В проекте не используются статические настройки `RestAssured.baseURI` и `RestAssured.requestSpecification`, потому что они создают глобальное состояние и могут мешать параллельному запуску тестов. Вместо этого каждый сервис получает отдельный `RequestSpecification`.
