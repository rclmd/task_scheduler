FROM gradle:9.9.3-jdk21 AS build
WORKDIR /app
COPY . .
RUN gradle clean build --no-daemon

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/build/libs/*.jar bff.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "bff.jar"]
