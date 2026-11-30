FROM eclipse-temurin:17-jdk-jammy

VOLUME /tmp

EXPOSE 8080

COPY target/TransferService-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]