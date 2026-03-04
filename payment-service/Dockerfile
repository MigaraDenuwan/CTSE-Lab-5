# ---------- build stage ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy Maven descriptor + wrapper first (better caching)
COPY pom.xml .
COPY mvnw .
COPY .mvn .mvn

# Download dependencies (cached layer)
RUN ./mvnw -q -Dmaven.test.skip=true dependency:go-offline

# Copy source and build
COPY src src
RUN ./mvnw -q -Dmaven.test.skip=true package

# ---------- run stage ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy the built jar (Spring Boot jar)
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
