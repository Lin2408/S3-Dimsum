FROM openjdk:17-jdk-slim
WORKDIR /opt/app

COPY ./build/libs/DimSumRestaurant-0.0.1-SNAPSHOT.jar ./DimSumRestaurant-0.0.1-SNAPSHOT.jar

EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "DimSumRestaurant-0.0.1-SNAPSHOT.jar"]
