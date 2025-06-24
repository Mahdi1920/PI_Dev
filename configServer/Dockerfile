FROM openjdk:17-jdk-alpine
LABEL authors="Mahdi"
EXPOSE 8888
ADD target/configServer-1.0.jar configServer-1.0.jar
ENTRYPOINT ["java","-jar","/configServer-1.0.jar"]