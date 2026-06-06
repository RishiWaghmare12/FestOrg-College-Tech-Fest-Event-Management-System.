# build part
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

COPY pom.xml ./
COPY .mvn .mvn
COPY mvnw .


RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests



# run part
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 3048

ENTRYPOINT [ "java", "-jar", "app.jar" ]