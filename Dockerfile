FROM openjdk:17-jdk-slim
WORKDIR /opt/app

# Copy the correct JAR file into the container
COPY ./build/libs/DimSumRestaurant-0.0.1-SNAPSHOT.jar ./DimSumRestaurant-0.0.1-SNAPSHOT.jar

# Expose the port (adjust if needed)
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "DimSumRestaurant-0.0.1-SNAPSHOT.jar"]
