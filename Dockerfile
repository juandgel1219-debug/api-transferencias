# Etapa 1: construir el JAR
FROM gradle:8.7-jdk21 AS build
WORKDIR /app
COPY . /app
RUN gradle clean build -x test

# Etapa 2: correr la app
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
