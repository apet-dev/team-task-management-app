# ---- build ----
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn -B clean install package -D skipTests

# ---- run ----
FROM eclipse-temurin:21-jre
WORKDIR /app/
COPY --from=build /build/target/team-task-manager-service-*.jar /app/team-task-manager-service.jar
EXPOSE 8080
CMD ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75", "-jar", "/app/team-task-manager-service.jar"]
