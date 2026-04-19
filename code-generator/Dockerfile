# === Сборка (Gradle) ===
FROM gradle:8.10.2-jdk21 AS build
WORKDIR /app

# Кешируем зависимости
COPY build.gradle settings.gradle ./
RUN gradle --no-daemon dependencies

# Копируем исходники и собираем bootJar
COPY src ./src
RUN gradle --no-daemon clean bootJar

# === Рантайм (легкий JRE) ===
FROM eclipse-temurin:21-jre
WORKDIR /app

# Кладём собранный fat-jar
COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8090
ENTRYPOINT ["java", "-jar", "app.jar"]
