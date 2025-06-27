FROM openjdk:17-jdk-alpine
LABEL authors="Taamallah"
EXPOSE 8888
ADD target/ConfigServer-1.0.jar ConfigServer-1.0.jar
ENTRYPOINT ["java","-jar","/ConfigServer-1.0.jar"]