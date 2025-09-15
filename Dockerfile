# Sử dụng OpenJDK 17
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy jar file
COPY build/libs/BE-0.0.1-SNAPSHOT.jar app.jar

# Create directory for uploaded images
RUN mkdir -p /app/images

# Expose port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
