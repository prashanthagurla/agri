# Use OpenJDK 17 as the base image
FROM openjdk:17-jdk-slim

# Set author info (optional)
LABEL authors="Prashanth"

# Set the working directory inside the container
WORKDIR /app

# Copy your built JAR file into the container
COPY build/libs/agri-0.0.1-SNAPSHOT.jar app.jar

# Expose the port your app runs on
EXPOSE 8081

# Command to run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]

