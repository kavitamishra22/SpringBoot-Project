FROM eclipse-temurin:17-jdk-alpine AS builder

WORKDIR /app

COPY /root/SpringBoot-Project/target/demoForSpringBoot-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
CMD ["java", "-jar", "/app/app.jar"]
