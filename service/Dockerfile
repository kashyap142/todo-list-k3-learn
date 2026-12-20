# Build stage
FROM maven:3-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml ./

RUN mvn -q dependency:go-offline
COPY src src
RUN mvn -q -Dmaven.test.skip=True package

# Runtime stage
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system --no-create-home app
COPY --from=build /app/target/list-0.0.1-SNAPSHOT.jar app.jar
USER app
EXPOSE 15001
ENTRYPOINT ["java", "-jar", "app.jar"]