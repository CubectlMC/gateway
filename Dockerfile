FROM eclipse-temurin:17-jdk-jammy AS deps

WORKDIR /workspace

COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle

RUN chmod +x ./gradlew && ./gradlew --no-daemon dependencies

FROM deps AS test

COPY src ./src

RUN ./gradlew --no-daemon test

FROM deps AS build

COPY src ./src

RUN ./gradlew --no-daemon bootJar -x test

FROM eclipse-temurin:17-jre-jammy AS runtime

WORKDIR /app

RUN useradd --system --uid 10001 --create-home cubectl

COPY --from=build /workspace/build/libs/gateway-0.0.1-SNAPSHOT.jar /app/app.jar

USER cubectl

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
