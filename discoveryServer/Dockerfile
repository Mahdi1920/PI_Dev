FROM openjdk:17-jdk-alpine
LABEL authors="Mahdi"
EXPOSE 8761
ADD target/discoveryServer-1.0.jar discoveryServer-1.0.jar
ENTRYPOINT ["java","-jar","/discoveryServer-1.0.jar"]