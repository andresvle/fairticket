FROM eclipse-temurin:25-jdk

WORKDIR /app

COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .
COPY src src

RUN chmod +x gradlew && ./gradlew build -x test --no-daemon

EXPOSE 6001

ENTRYPOINT ["java", "-jar", "build/libs/fairticket-0.0.1-SNAPSHOT.jar"]
