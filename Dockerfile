FROM eclipse-temurin:21-jdk
MAINTAINER Tatyana
COPY build/libs/backend.jar my-backend-spring-project.jar
ENTRYPOINT ["java", "-jar", "my-backend-spring-project.jar"]