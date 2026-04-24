FROM maven:3.9-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests -B

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN addgroup -S pn && adduser -S pn -G pn
COPY --from=build /app/target/*.jar app.jar
RUN mkdir -p /uploads && chown -R pn:pn /uploads /app
USER pn
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s CMD wget -qO- http://localhost:8080/actuator/health || exit 1
ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-Xms256m","-Xmx512m","-jar","app.jar"]
