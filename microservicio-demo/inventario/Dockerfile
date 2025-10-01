# Stage 1: Build the Spring Boot application
FROM maven:4.0.0-rc-4-amazoncorretto-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Create the final Docker image
FROM amazoncorretto:21-alpine3.19

RUN apk update && apk add curl

WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 29876
ENTRYPOINT ["java", "-jar", "app.jar"]
