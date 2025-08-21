# Step 1: Base image (Java 17 use karega)
FROM eclipse-temurin:17-jdk-alpine

# Step 2: Working directory set karo
WORKDIR /app

# Step 3: Gradle se jar build hoga, to jar copy karo
COPY build/libs/*.jar app.jar

# Step 4: Run command
ENTRYPOINT ["java","-jar","app.jar"]
