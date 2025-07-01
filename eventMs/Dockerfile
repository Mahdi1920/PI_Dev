FROM openjdk:17-jdk-alpine
LABEL authors="garfa"
EXPOSE 8092
ADD target/eventMs-0.0.1-SNAPSHOT.jar eventMs-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","/eventMs-0.0.1-SNAPSHOT.jar"]