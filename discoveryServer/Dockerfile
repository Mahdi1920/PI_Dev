FROM openjdk:17-jdk-alpine
LABEL authors="Taamallah"
EXPOSE 8761
ADD target/DiscoveryServer-1.0.jar DiscoveryServer-1.0.jar
ENTRYPOINT ["java","-jar","/DiscoveryServer-1.0.jar"]