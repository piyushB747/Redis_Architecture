FROM eclipse-temurin:21

LABEL maintainer="singhrajpiyush@gmail.com"

WORKDIR /app

# Copy jar with correct name + extension
COPY target/SpringBoot_Project-0.0.1-SNAPSHOT.jar /app/spring-boot-project.jar

# Correct ENTRYPOINT
ENTRYPOINT ["java","-jar","/app/spring-boot-project.jar"]