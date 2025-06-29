FROM openjdk:17-jdk-alpine
LABEL authors="Chayma"
EXPOSE 8090
ADD target/infrastructus_ms-0.0.1-SNAPSHOT.jar infrastructus_ms-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","/infrastructus_ms-0.0.1-SNAPSHOT.jar"]