# Devtools
[![Java CI](https://github.com/EGGGOOSE/devtools/actions/workflows/ci.yml/badge.svg)](https://github.com/EGGGOOSE/devtools/actions/workflows/ci.yml)

Проект демонстрирует настройку Gradle, работу с пакетами, record и юнит-тестирование.

---

## 🚀 Quick Start

### Запуск через Gradle Tool Window
1. Открой `View → Tool Windows → Gradle`
2. Разверни дерево:
   - `Tasks → application → run` — запуск приложения
   - `Tasks → verification → test` — запуск тестов
3. Дважды кликни на задачу или нажми иконку Run ▶️

### Запуск через Run Anything
- Нажми **Ctrl + Ctrl** (два раза)
- Введи:
  - `gradle run` — запуск приложения
  - `gradle test` — запуск тестов
  - `gradle build` — полная сборка проекта

### Запуск через терминал
```bash
./gradlew run
./gradlew test
./gradlew build
```

---

## Пакеты

**`ru.mentee.power`** — корневой пакет проекта.

**Зачем нужен пакет:**
- Предотвращает конфликты имён (классы с одинаковыми названиями из разных модулей не пересекаются)
- Организует код по функциональности
- Правило обратного доменного имени (`ru.mentee.power`) гарантирует глобальную уникальность

**Структура:**
```
src/
└── main/
    └── java/
        └── ru/
            └── mentee/
                └── power/
                    ├── ProgressDemo.java      # точка входа
                    └── MenteeProgress.java    # record с бизнес-логикой
src/
└── test/
    └── java/
        └── ru/
            └── mentee/
                └── power/
                    └── MenteeProgressTest.java   # JUnit-тесты
```

---

## Таблица полей (record `MenteeProgress`)

| Поле | Тип | Описание |
|------|-----|----------|
| `menteeName` | `String` | Имя студента |
| `sprintNumber` | `int` | Номер текущего спринта |
| `plannedHoursPerWeek` | `int` | Запланированное количество часов на спринт |

### Метод `readyForSprint()`
Возвращает `true`, если `plannedHoursPerWeek >= 3` (порог готовности к спринту).  
Иначе — `false`.

---

## Git локальный цикл

### Правило веток: feature/DVT‑X
- **master** — чистая ветка для стабильных версий (не коммитим напрямую)
- **feature/DVT‑X** — ветки под конкретные задачи (где X — номер урока)

### Локальный цикл (init → commit → branch)
```bash
# 1. Инициализация репозитория
git init

# 2. Проверка статуса
git status

# 3. Добавление файлов в staging
git add .

# 4. Коммит в master
git commit -m "Initial commit"

# 5. Создание feature-ветки
git checkout -b feature/DVT-3

# 6. Работа в ветке → коммиты
git add .
git commit -m "Добавить фичу"

# 7. Просмотр истории
git log --oneline
```


## Сценарий ручной проверки DVT-6

В рамках задачи DVT-6 была выполнена ручная проверка работоспособности функционала подсчета прогресса менти и валидации данных.

### 1. Сборка и запуск приложения
Запуск главного класса ProgressTracker и проверка консольного вывода суммарного прогресса:
$ ./gradlew run
* Ожидаемый результат: В консоль выводится строка с корректным расчетом: "Суммарно: пройдено 25 из 36 уроков, осталось 11 уроков".

### 2. Запуск автоматических тестов
Запуск разработанных Unit-тестов (включая тесты на валидацию record Mentee и граничные случаи подсчета прогресса):
$ ./gradlew test
* Ожидаемый результат: Тесты успешно пройдены, статус сборки: BUILD SUCCESSFUL.

### 3. Отладка и инспектирование переменных (Debug)
Для проверки корректности работы цикла в методе calculateTotalProgress была запущена отладка с точкой останова (breakpoint) внутри цикла while (на операции суммирования):
* Проверка вкладки Variables: На паузе внутри цикла проверено состояние счетчиков и индексов (idx, totalCompleted, totalTotal).

### 4. Динамическое вычисление выражений (Evaluate Expression)
На 3-й итерации цикла (idx == 2), когда данные по первым двум менти уже суммированы (totalCompleted == 13), выполнено выражение через Alt + F8:
totalCompleted + mentees[idx].completedLessons()
* Ожидаемый результат: Выражение возвращает точное значение 25 (13 + 12 за последнюю итерацию), подтверждая математическую корректность алгоритма до шага сохранения в переменную.

---

# 📐 Кодстайл-гайд (Checkstyle)

## 📏 Форматирование

| Правило | Требование |
|---------|------------|
| **Отступы** | 4 пробела (не табуляция!) |
| **Длина строки** | Максимум 100 символов |
| **Перенос строк** | Отступ для перенесённых строк — 8 пробелов |
| **Пробелы** | После `if`, `for`, `while`, `catch` — обязательно |
| **Фигурные скобки** | Открывающая на той же строке, закрывающая на новой |
| **Пустые блоки** | Только как `{}` (без пробелов внутри) |
| **Пробелы в конце строк** | Запрещены |

---

## 📦 Импорты

- **Без звёздочек** (`import java.util.*` — ❌)
- Сначала **статические** импорты, потом **обычные**
- Внутри группы — **по алфавиту**
- Пустая строка **между** группами импортов

---

## 🏷️ Именование

| Элемент | Формат | Пример |
|---------|--------|--------|
| **Классы, интерфейсы, enum** | `UpperCamelCase` | `UserService` |
| **Методы** | `lowerCamelCase` | `getUserById()` |
| **Переменные** | `lowerCamelCase` | `userName` |
| **Константы** | `UPPER_SNAKE_CASE` | `MAX_SIZE` |
| **Пакеты** | только строчные | `ru.mentee.power` |
| **Параметры** | `lowerCamelCase` | `userId` |
| **Типы-параметры (generic)** | одна заглавная буква | `T`, `E`, `K`, `V` |

**Важно:** Сокращения (ID, URL) — только **одна** заглавная буква:  
✅ `getUserId()` ❌ `getUserID()`

---

## 🧩 Структура класса

1. **Пакет** (`package`)
2. **Импорты**
3. **Пустая строка**
4. **Класс / интерфейс / enum**
5. **Поля** → **Конструкторы** → **Методы** (в этом порядке)

---

## 📝 Javadoc

- **Обязателен** для публичных (`public`) классов и методов
- Порядок тегов: `@param` → `@return` → `@throws` → `@deprecated`
- Первая строка — **краткое описание** (с заглавной буквы)
- Для удобства флагу severity было установлено значение "ignore"

---

## 🚫 Запрещено

| Что | Почему |
|-----|--------|
| `*` в импортах | Засоряет пространство имён |
| Голые `TODO:` | Только `TODO:` (двоеточие обязательно) |
| `switch` без `default` | Всегда должен быть |
| Пустые `catch` без комментария | Должна быть причина |
| `finalize()` | Устарел и опасен |

---

## 🧹 Остальное

- **Один оператор на строку**
- **Одна переменная на строку**
- **Массивы:** `int[] arr` (не `int arr[]`)
- **Модификаторы:** `public` → `protected` → `private` → `static` → `abstract` → `final`
- **Аннотации:** на отдельной строке (кроме `@Test` и однострочных)

---

## 💡 Как пользоваться

1. Настройте IDE под эти правила
2. Используйте автоформатирование (`Ctrl+Alt+L` в IDEA)
3. Перед коммитом — проверьте код через Checkstyle

---

### 🔧 Local Suppression

Если нужно отключить проверку для конкретного места:

```java
// CHECKSTYLE.OFF: ИмяПроверки
// код, который нарушает правило
// CHECKSTYLE.ON: ИмяПроверки
```

---

_Основано на Google Java Style Guide_

---

# Code Review Checklist

## Функциональность
- [ ] Код решает поставленную задачу полностью
- [ ] Обработаны граничные случаи (null, пустые данные, экстремальные значения)
- [ ] Обработка ошибок реализована корректно

## Тесты
- [ ] Добавлены тесты для нового функционала
- [ ] Все тесты проходят локально: ./gradlew test
- [ ] Покрыты позитивные и негативные сценарии
- [ ] JaCoCo coverage >= 80% для нового кода

## Читаемость и стиль
- [ ] Имена переменных, методов и классов отражают назначение
- [ ] Нет дублирования кода (DRY)
- [ ] Checkstyle проходит без ошибок: ./gradlew checkstyleMain
- [ ] Нет закомментированного кода или отладочного вывода (System.out.println)

## Документация
- [ ] README обновлён (если добавлена новая функциональность)
- [ ] Публичные методы имеют JavaDoc (если применимо)
- [ ] Runbook обновлён (если изменились команды)

## Производительность и безопасность
- [ ] Нет очевидных проблем производительности
- [ ] Нет хардкода паролей, токенов или конфиденциальных данных

---

# Шаблон конструктивного комментария

**Проблема:** [конкретное описание с указанием строки]
**Почему это важно:** [последствия]
**Предложение:** [как исправить или альтернатива]

---

# Примеры Code Review комментариев

## ✅ Конструктивные комментарии

### Пример 1
**Проблема:** В методе `calculateTotal()` (строка 45) происходит валидация, расчёт и форматирование результата — три разные ответственности в одном методе.
**Почему это важно:** Нарушение SRP усложняет поддержку кода. При изменении логики расчёта легко случайно сломать валидацию или форматирование.
**Предложение:** Разделить на три метода: `validateInput()`, `performCalculation()` и `formatResult()`.

*Почему хороший:* Конкретное указание места, объяснение последствий и чёткое предложение решения.

### Пример 2
**Проблема:** В тесте `testUserCreation()` (строка 120) используется `Thread.sleep(1000)` для ожидания асинхронной операции.
**Почему это важно:** Фиксированные задержки делают тесты медленными и нестабильными (flaky tests). На CI может потребоваться больше времени.
**Предложение:** Использовать `Awaitility.await().atMost(5, SECONDS).until(...)` для явного ожидания условия.

*Почему хороший:* Указывает на конкретную проблему, объясняет почему это плохо в долгосрочной перспективе, предлагает проверенное решение.

---

## ❌ Токсичные комментарии

### Пример 3
**Проблема:** "Этот код написан ужасно, перепиши всё заново."

*Почему плохой:* Неконкретно, не указано что именно плохо. Токсичная формулировка "написан ужасно" вместо "в таком-то месте есть проблемы". Нет предложения по улучшению.

### Пример 4
**Проблема:** "Я бы никогда так не сделал, это неправильно."

*Почему плохой:* Выносит суждение о человеке, а не о коде. Не объясняет почему подход неправильный. "Неправильно" — субъективно без объяснения последствий. Нет альтернативного решения.

---

# Результаты само-ревью DVT-9

### Проблема 1: Отладочный вывод, не соответствующий бизнес-логике
**Файл:** `src/main/java/ru/mentee/power/devtools/ProgressDemo.java`
**Строка:** 19
```java
IO.println("Current branch: feature/DVT-3");
```

**Суть проблемы:** В коде присутствует отладочный вывод, который:
- Использует несуществующий класс `IO` (ошибка компиляции, если импорт не добавлен)
- Выводит информацию о ветке Git, которая не имеет отношения к бизнес-логике
- Является артефактом разработки, оставленным случайно

**Почему это важно:**
- Отладочный вывод в продакшн-коде засоряет логи и вводит в заблуждение
- Код не компилируется без дополнительного импорта `IO`
- Нарушает принцип чистоты кода — в решении должны оставаться только релевантные части

**Как исправить:** Удалить строку 19 целиком.

---

### Проблема 2: CI badge расположен перед заголовком README
**Файл:** `README.md`
**Строка:** 1

**Суть проблемы:** Бейдж статуса CI находится перед заголовком проекта, что нарушает стандартную структуру README.

**Почему это важно:**
- Нарушает визуальную иерархию — читатель должен сначала видеть название проекта, а не техническую информацию
- Во всех популярных open-source проектах принят порядок: заголовок → бейджи → описание
- Ухудшает восприятие документации с первого взгляда

**Как исправить:** Переместить бейдж под заголовок:
```markdown
# Devtools

[![Java CI](https://github.com/EGGGOOSE/devtools/actions/workflows/ci.yml/badge.svg)](https://github.com/EGGGOOSE/devtools/actions/workflows/ci.yml)
```

---

### Проблема 3: Неинформативное имя переменной в `ProgressTracker`
**Файл:** `src/main/java/ru/mentee/power/devtools/progress/ProgressTracker.java`
**Строка:** 10-14
```java
int index = 0;
int totalCompleted = 0;
int totalTotal = 0;

while (index < mentees.length) {
    totalCompleted += mentees[index].completedLessons();
    totalTotal += mentees[index].totalLessons();
    index++;
}
```

**Суть проблемы:** Имя переменной `totalTotal` не отражает суть — она хранит сумму всех уроков по всем mentee. Более того, имя `totalTotal` звучит как "итог итогов", что сбивает с толку. Также цикл while можно заменить на for-each для улучшения читаемости.

**Почему это важно:**
- Читаемость кода страдает из-за неинформативных имён
- Через полгода или для нового разработчика будет непонятно, что означает `totalTotal`
- Нарушение принципа "код должен быть самодокументируемым"

**Как исправить:**
```java
int totalCompleted = 0;
int totalLessons = 0;

for (Mentee mentee : mentees) {
    totalCompleted += mentee.completedLessons();
    totalLessons += mentee.totalLessons();
}
```

---

### Проблема 4: Отсутствие обработки null в `ProgressTracker.calculateTotalProgress`
**Файл:** `src/main/java/ru/mentee/power/devtools/progress/ProgressTracker.java`
**Строка:** 9

**Суть проблемы:** Метод не проверяет массив mentees на null. Если передать null, возникнет `NullPointerException` без понятного сообщения.

**Почему это важно:**
- Это публичный метод, который могут вызывать извне
- Отсутствие валидации входных параметров — частая причина багов
- Нарушает принцип "fail fast with clear message"

**Как исправить:** Добавить проверку в начало метода:
```java
public String calculateTotalProgress(Mentee[] mentees) {
    if (mentees == null) {
        return "Нет данных о прогрессе";
    }
    // ... остальной код
}
```
Или выбросить более информативное исключение:
```java
if (mentees == null) {
    throw new IllegalArgumentException("Массив mentees не может быть null");
}
```

---

### Проблема 5: Избыточный комментарий в `ProgressDemo`
**Файл:** `src/main/java/ru/mentee/power/devtools/ProgressDemo.java`
**Строки:** 10-12
```java
new MenteeProgress(
    name,
    sprint, // номер спринта
    hours   // запланированные часы на спринт
);
```

**Суть проблемы:** Комментарии избыточны — параметры `sprint` и `hours` уже имеют понятные названия в конструкторе `MenteeProgress(int sprintNumber, int plannedHoursPerWeek)`.

**Почему это важно:**
- Захламляют код визуальным шумом
- Хороший код должен быть самодокументируемым через осмысленные имена
- Избыточные комментарии могут устаревать и вводить в заблуждение

**Как исправить:** Удалить комментарии, оставив только:
```java
new MenteeProgress(name, sprint, hours);
```

---

### Проблема 6: Отсутствие тестов для `ProgressTracker` с пустым массивом
**Файл:** `src/test/java/ru/mentee/power/devtools/progress/ProgressLoopTest.java`

**Суть проблемы:** Нет теста для случая, когда в `calculateTotalProgress` передаётся пустой массив `Mentee[]`.

**Почему это важно:**
- Граничные случаи должны быть покрыты тестами
- Пустой массив — это валидный сценарий, который может встретиться в реальной работе
- Без теста можно случайно сломать обработку этого случая при рефакторинге

**Как исправить:** Добавить тест:
```java
@Test
@DisplayName("Пустой массив mentee — возвращает корректное сообщение")
void shouldHandleEmptyMenteeArray() {
    ProgressTracker tracker = new ProgressTracker();
    Mentee[] emptyArray = {};
    
    String result = tracker.calculateTotalProgress(emptyArray);
    
    assertThat(result)
            .contains("пройдено 0 из 0 уроков")
            .contains("осталось 0 уроков");
}
```

---

# Информационный поиск — результаты DVT-11

## Три запроса с операторами
| № | Запрос | Операторы | Официальный источник | Альтернатива | Статус | Дата       |
|---|--------|-----------|----------------------|--------------|--------|------------|
| 1 | поиск Lombok | site:search.maven.org "lombok" | https://search.maven.org/... | https://mvnrepository.com/artifact/org.projectlombok/lombok | 200 | 29.07.2026 |
| 2 | Stream API Java | site:docs.oracle.com "stream api" | https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/stream/Stream.html | https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html | 200 | 29.07.2026 |
| 3 | горячие клавиши IDEA | site:www.jetbrains.com/help "keymap" | https://www.jetbrains.com/help/idea/keymap-reference.html | Help → Keymap Reference в самой IDEA | 200 | 29.07.2026 |

## Два промпта и сравнение

#### Промпт 1: План решения
**Задача:** Реализовать метод в классе `ProgressTracker`, который принимает массив `Mentee` и возвращает строку с суммарным прогрессом.  
**Контекст:** Java, проект DevTools, уже есть record `Mentee` с полями `completedLessons` и `totalLessons`.  
**Ограничения:** Не использовать Stream API, только циклы.  
**Ожидаемый результат:** Пошаговый план реализации метода `calculateTotalProgress` без готового кода.  
**Критерии успеха:** План должен учитывать случай с пустым массивом и объяснять, как форматировать вывод.

**AI-1 (DeepSeek):**
1. Проверить входной массив на `null`. Если `null` — вернуть сообщение об ошибке.
2. Инициализировать две переменные-счётчика: `totalCompleted = 0` и `totalLessons = 0`.
3. Использовать цикл `for` для обхода всех элементов массива.
4. На каждой итерации прибавлять к счётчикам значения из текущего объекта `Mentee`.
5. После цикла вычислить оставшиеся уроки: `totalLessons - totalCompleted`.
6. Сформировать и вернуть строку в формате: "Суммарно: пройдено X из Y уроков, осталось Z уроков".
7. Для пустого массива цикл не выполнится, и метод вернёт "пройдено 0 из 0 уроков, осталось 0 уроков", что корректно.

**AI-2 (YandexGPT):**
Вот пошаговый план:
1. **Валидация**: Начните с проверки `mentees` на `null`. Если `null`, выбросьте `IllegalArgumentException` с сообщением.
2. **Инициализация**: Создайте переменные `totalCompletedLessons` и `totalTotalLessons` со значением 0.
3. **Цикл**: Используйте классический цикл `for (int i = 0; i < mentees.length; i++)`.
4. **Аккумуляция**: Внутри цикла прибавьте к переменным значения `mentees[i].completedLessons()` и `mentees[i].totalLessons()`.
5. **Подсчёт остатка**: После цикла вычислите `remainingLessons = totalTotalLessons - totalCompletedLessons`.
6. **Форматирование**: Верните отформатированную строку, например, через `String.format()`.
7. **Краевой случай**: Для пустого массива результаты будут нулевыми, что логично.

**Сравнение:** Оба AI предложили одинаковую базовую структуру с валидацией, циклом и подсчётом. DeepSeek явно указал на возврат сообщения при `null`, а YandexGPT предложил выбрасывать исключение — этот подход строже. Также YandexGPT порекомендовал использовать `String.format()`, что немного улучшает читаемость. Я выбрал подход с возвратом сообщения, как у DeepSeek, так как он мягче вписывается в текущую архитектуру проекта.

---

#### Промпт 2: Проверка кода
**Код для проверки:**
```java
public String calculateTotalProgress(Mentee[] mentees) {
    int totalCompleted = 0;
    int totalTotal = 0;
    int index = 0;
    while (index < mentees.length) {
        totalCompleted += mentees[index].completedLessons();
        totalTotal += mentees[index].totalLessons();
        index++;
    }
    return "Суммарно: пройдено " + totalCompleted + " из " + totalTotal + " уроков, осталось " + (totalTotal - totalCompleted) + " уроков.";
}
```

**AI-1 (DeepSeek):**
- **Логические ошибки**: Отсутствует проверка `mentees` на `null`. Если передать `null`, метод упадёт с `NullPointerException`.
- **Граничные случаи**: Для пустого массива метод отработает корректно (вернёт "0 из 0").
- **Java Code Conventions**: Использование `while` допустимо, но для простого обхода массива `for` или `for-each` читаемее. Имена переменных `totalTotal` не очень удачное.
- **Производительность**: Конкатенация строк в возвращаемом выражении не критична для такого объёма.
- **Предложение**: Добавить проверку на `null` в начале метода и рассмотреть возможность использования `for` для улучшения читаемости.

**AI-2 (YandexGPT):**
- **Ошибка**: Отсутствует защита от `null`. Это главная проблема.
- **Стиль**: Рекомендую заменить цикл `while` на `for (Mentee mentee : mentees)` для большей лаконичности.
- **Имена**: Переменная `totalTotal` сбивает с толку. Лучше назвать её `totalLessonsAll`.
- **Предложение**: Добавьте проверку `if (mentees == null) return "Нет данных";` и переименуйте переменные. Это сделает код надежнее и понятнее.

**Сравнение:** Оба AI верно указали на главную уязвимость — отсутствие проверки на `null`. DeepSeek более формально перечислил все пункты, включая именование и граничные случаи, а YandexGPT дал более конкретные рекомендации по переименованию. Я выберу предложение DeepSeek, так как в нём четко описаны последствия ошибки (падение с `NPE`), что важно для понимания. Оба предложения по замене цикла на `for-each` я приму, так как это улучшит читаемость.

---

## Технологический стек проекта

### Языки и платформы
- Java 25 LTS — основной язык
- Gradle (через Gradle Wrapper) — система сборки

### Инструменты качества кода
- Checkstyle — статический анализ стиля (config/checkstyle/checkstyle.xml, ./gradlew checkstyleMain)
- JUnit 5 — тесты (./gradlew test)

### CI/CD
- GitHub Actions — Checkstyle и тесты на каждый коммит (.github/workflows/)

### Правила кода
- Стиль: Google Java Style (через Checkstyle)
- Коммиты: Conventional Commits (feat:, fix:, docs:)
- Ветки: feature/DVT-X, master — основная; PR обязателен для слияния

---

## Личный глоссарий терминов Dev Tools

### Категория: Java-экосистема

#### JDK — Java Development Kit
**Определение:** Development environment for building Java applications; includes javac, jar, javadoc.
**Контекст использования:** Нужен для компиляции кода в байт-код и сборки проекта.
**Пример:** java -version проверяет версию; в IDEA Project SDK указывает на установленный JDK.
**Источник:** https://docs.oracle.com/en/java/javase/

#### JRE — Java Runtime Environment
**Определение:** Provides libraries, Java Virtual Machine, and other components to run applets and applications written in Java programming language.
**Контекст использования:** Используется для запуска готовых Java-приложений без необходимости компиляции.
**Пример:** java -jar myapp.jar запускает приложение с использованием JRE.
**Источник:** https://docs.oracle.com/en/java/javase/

#### JVM — Java Virtual Machine
**Определение:** An abstract computing machine that enables a computer to run a Java program by executing Java bytecode.
**Контекст использования:** Обеспечивает кроссплатформенность — байт-код запускается на любой системе с JVM.
**Пример:** Байт-код .class файлов исполняется JVM; JVM входит в состав JDK и JRE.
**Источник:** https://docs.oracle.com/en/java/javase/

### Категория: Инструменты разработки

#### IDE — Integrated Development Environment
**Определение:** Software application that provides comprehensive facilities to computer programmers for software development.
**Контекст использования:** Среда для написания кода, отладки, сборки, рефакторинга.
**Пример:** IntelliJ IDEA, Eclipse, VS Code.
**Источник:** https://www.jetbrains.com/help/idea/

#### SDK — Software Development Kit
**Определение:** A collection of software development tools in one installable package.
**Контекст использования:** Набор инструментов для разработки под конкретную платформу (Java SDK, Android SDK).
**Пример:** Java SDK включает JDK, документацию, примеры кода.
**Источник:** https://docs.oracle.com/en/java/javase/

#### Gradle Wrapper — Gradle Wrapper
**Определение:** A script that invokes a declared version of Gradle, downloading it if necessary.
**Контекст использования:** Обеспечивает согласованную версию Gradle для всех разработчиков и CI.
**Пример:** ./gradlew build — запускает сборку с указанной версией Gradle.
**Источник:** https://docs.gradle.org/current/userguide/gradle_wrapper.html

#### Build Tool — Build Tool
**Определение:** A tool that automates the process of compiling source code, running tests, and packaging applications.
**Контекст использования:** Управляет жизненным циклом проекта: компиляция, тесты, упаковка.
**Пример:** Gradle, Maven, Ant.
**Источник:** https://docs.gradle.org/

#### Checkstyle — Checkstyle
**Определение:** A development tool to help programmers write Java code that adheres to a coding standard.
**Контекст использования:** Автоматическая проверка стиля кода (Google Java Style, Sun Style).
**Пример:** ./gradlew checkstyleMain проверяет код в папке src/main/java.
**Источник:** https://checkstyle.org/

#### Debug — Debug
**Определение:** Process of identifying and removing errors from computer hardware or software.
**Контекст использования:** Поиск ошибок в коде с помощью отладчика (breakpoints, step over, evaluate expressions).
**Пример:** Установить Breakpoint в строке кода и запустить Debug в IntelliJ IDEA.
**Источник:** https://www.jetbrains.com/help/idea/debugging-code.html

### Категория: Процессы и практики

#### Repository — Repository
**Определение:** A directory or storage space where your projects live; can be local or remote.
**Контекст использования:** Хранилище кода с историей изменений (Git repository).
**Пример:** git init создаёт локальный Repository; на GitHub создаётся удалённый Repository.
**Источник:** https://git-scm.com/docs

#### Commit — Commit
**Определение:** A record of changes made to a repository, with a unique hash and message.
**Контекст использования:** Сохранение изменений в локальном репозитории с описанием изменений.
**Пример:** git commit -m "feat: add glossary" создаёт Commit с сообщением.
**Источник:** https://git-scm.com/docs/git-commit

#### Branch — Branch
**Определение:** A parallel version of a repository; allows development without affecting the main codebase.
**Контекст использования:** Разработка новых фич в изолированной среде.
**Пример:** git checkout -b feature/DVT-12 создаёт новую Branch.
**Источник:** https://git-scm.com/docs/git-branch

#### Pull Request — Pull Request
**Определение:** A request to merge changes from one branch into another, with review and discussion.
**Контекст использования:** Код-ревью перед слиянием изменений в основную ветку.
**Пример:** Открыть PR из feature/DVT-12 в master на GitHub.
**Источник:** https://docs.github.com/en/pull-requests

#### Code Review — Code Review
**Определение:** Systematic examination of computer source code to find and fix mistakes.
**Контекст использования:** Проверка кода другими разработчиками до слияния.
**Пример:** После открытия PR, ревьювер проверяет код, оставляет комментарии.
**Источник:** https://docs.github.com/en/pull-requests

#### CI/CD — Continuous Integration / Continuous Deployment
**Определение:** Practice of automatically building, testing, and deploying code changes.
**Контекст использования:** Автоматизация сборки и проверки качества кода при каждом коммите.
**Пример:** GitHub Actions запускает checkstyle и test после push в любой Branch.
**Источник:** https://docs.github.com/en/actions

---

## Вопросы по сложным терминам

### Вопрос 1: JDK vs JRE vs JVM
**Задача:** Чётко разграничить эти три термина и понять, когда какой нужен.
**Контекст:** При настройке проекта и CI возникают ошибки, если указана неправильная версия или тип установки Java.
**Ограничения:** Нужно использовать только официальную документацию Oracle.
**Ожидаемый результат:** Понимание, что JDK = JRE + инструменты разработки, а JVM — движок внутри них.
**Критерии успеха:** Могу объяснить разницу в 1 предложении и выбрать правильную версию для проекта.

### Вопрос 2: Pull Request vs Merge
**Задача:** Понять механизм PR и чем он отличается от простого слияния веток.
**Контекст:** В команде используют PR для code review, но механика процесса неочевидна.
**Ограничения:** Без погружения в GUI GitHub, только документация.
**Ожидаемый результат:** Чёткое понимание, что PR — это не операция, а процесс (review, CI, обсуждение).
**Критерии успеха:** Могу объяснить, что Merge — команда, а PR — workflow вокруг неё.

---

### Как называются тесты в этом проекте
Тесты именуются по схеме shouldРезультат_whenУсловие. Например: shouldThrowException_whenMenteeListIsEmpty

Это не формальность — если тест падает в CI, читаешь ИМЯ метода, а не тело:
- `shouldThrow_whenListIsEmpty` → сразу понятно, что именно сломалось
- Плохое имя (`test1`, `testMentee`) → приходится открывать код

**Примеры из проекта:**
- `shouldFormatSummary_whenProgressCreated` — проверяет форматирование
- `shouldCalculateTotalProgress_whenMultipleMentees` — проверяет расчёт
- `shouldThrowException_whenMenteeListIsEmpty` — проверяет исключение

---

## Ссылка на урок
[DVT-13 — Пишем тесты: AssertJ и сильные ассерты](https://mentee-power.xl.ru/learn/adDDaGI30U2i4Gy8lgItZg/tasks)
