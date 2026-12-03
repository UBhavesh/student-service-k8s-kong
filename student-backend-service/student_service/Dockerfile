# Use Eclipse Temurin (OpenJDK) base image
FROM eclipse-temurin:17-jdk-alpine

# Set application directory
WORKDIR /app

# Copy the JAR file
COPY target/*.jar app.jar

# Expose the port your app runs on (e.g., 8080)
EXPOSE 8080

# Command to run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]