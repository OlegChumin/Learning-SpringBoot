# Flyway + Liquibase Demo

## 🚀 Инструкция по запуску вручную

### 📋 Предусловия

- Установлены:
    - **Docker** и **Docker Compose**
    - **Java 17+**
    - **IntelliJ IDEA** (или любая IDE с поддержкой Spring Boot и SQL)
- Клонирован проект и открыт в IDE

---

### ⚙️ 1. Поднять PostgreSQL через Docker

```bash
docker-compose up -d
```

Будет поднят контейнер PostgreSQL со следующими параметрами:

- Хост: `localhost`
- Порт: `5432`
- База: `demo`
- Пользователь: `user`
- Пароль: `pass`

---

### 🧱 2. Создать схемы в БД `demo`

Перед запуском приложения необходимо вручную создать схемы `schema_flyway` и `schema_liquibase`.

#### 2.1 Подключиться к базе

Через **IntelliJ IDEA**:

- Открыть вкладку **Database**
- Подключиться к `postgres@localhost`
- Выбрать в выпадающем списке **БД `demo`**, а не `postgres`

#### 2.2 Выполнить скрипт

Открыть файл `src/main/resources/schema.sql` и выполнить:

```sql
CREATE SCHEMA IF NOT EXISTS schema_flyway;
CREATE SCHEMA IF NOT EXISTS schema_liquibase;
```

> ⚠️ Убедись, что выполнение происходит именно в базе `demo`.

---

### ▶️ 3. Запустить приложение

Через Gradle:

```bash
./gradlew bootRun
```

Или из IDE через `FlywayLiquibaseDemoApplication.kt`/`.java`.

---

### ✅ 4. Проверка

Если всё сделано правильно:

- **Liquibase** создаст таблицу `schema_liquibase.databasechangelog` и применит изменения из `db.changelog-master.xml`
- **Flyway** создаст таблицу `schema_flyway.flyway_schema_history` и проверит наличие миграций
- Приложение поднимется на порту `8090`

---

### ℹ️ Примечание

- Liquibase и Flyway используют **разные схемы** для хранения своих мета-таблиц.
- Можно управлять каждой системой миграций независимо друг от друга.
