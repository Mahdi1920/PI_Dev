FROM openjdk:17-jdk-alpine
LABEL authors="Taamallah"
EXPOSE 8086
ADD target/productMS-0.0.1-SNAPSHOT.jar productMS-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","/productMS-0.0.1-SNAPSHOT.jar"]