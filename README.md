# YouTube Test Automation Framework

Автоматизований фреймворк для тестування користувацького інтерфейсу (UI) YouTube з використанням **Java**, **Selenium WebDriver**, **TestNG** та **Allure Reports**.

---

## Технологічний стек

* **Мова програмування:** Java 21 (LTS)
* **Тестовий фреймворк:** TestNG (v7.10.2)
* **Автоматизація браузера:** Selenium WebDriver (v4.21.0)
* **Менеджер залежностей:** Apache Maven (v3.9+)
* **Звіти:** Allure Framework (v2.27.0)
* **Паттерни проектування:** Page Object Model (POM), Component Pattern

---

## Передумови

Перед запуском тестів переконайтеся, що у вашій системі встановлено та налаштовано:

1. **Java Development Kit (JDK) 21**
   ```bash
   java -version
   ```
2. **Apache Maven**
   ```bash
   mvn -version
   ```
3. **Google Chrome** *(актуальна версія)*

---

## Запуск тестів

### 1. Запуск усіх тестів (Основний сценарій)
Команда очищає попередній результат збірки та запускає комплекти тестів, вказані в `testng.xml`:
```bash
mvn clean test
```

### 2. Запуск конкретного тестового класу
```bash
mvn test -Dtest=YouTubeTests
```

### 3. Запуск конкретного тестового методу
```bash
mvn test -Dtest=YouTubeTests#subscribeWhileLogOutTest
```

---

## Генерація та перегляд звітів Allure

Результати виконання тестів автоматично зберігаються в директорію `target/allure-results`.

### 1. Перегляд звіту у браузері (Локальний сервер)
Створює тимчасовий веб-сервер та автоматично відкриває інтерфейс Allure у вашому браузері:
```bash
mvn allure:serve
```

### 2. Генерація статичного HTML-звіту
Створює готову папку зі статичним звітом за шляхом `target/site/allure-maven-plugin`:
```bash
mvn allure:report
```

---

## Структура проекту

```text
YouTubeTestFramework/
├── src/
│   ├── main/java/        # Page Objects, компоненти та допоміжні класи
│   └── test/java/        # Тестові класи та утиліти
├── target/
│   └── allure-results/   # Результати виконання тестів (генеруються автоматично)
├── pom.xml               # Конфігурація Maven та залежності
└── README.md             # Документація проекту
```