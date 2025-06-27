FROM openjdk:17-jdk-alpine
LABEL authors="Mahdi"
EXPOSE 8083
ADD target/gatewayApi-1.0.jar gatewayApi-1.0.jar
ENTRYPOINT ["java","-jar","/gatewayApi-1.0.jar"]