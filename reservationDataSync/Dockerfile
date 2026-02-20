FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy the jar file
COPY target/reservationDataSync-1.0.jar app.jar

# Expose the application port
EXPOSE 8091

# Add health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
  CMD curl -f http://localhost:8091/actuator/health || exit 1

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
