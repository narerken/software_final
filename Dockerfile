FROM eclipse-temurin:21-jdk
LABEL maintainer="Era"
COPY software.jar software-spring-project.jar
ENTRYPOINT ["java", "-jar", "software-spring-project.jar"]