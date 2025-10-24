# Use an official OpenJDK runtime as a parent image
FROM openjdk:17-oracle
# Set the working directory in the container
WORKDIR /app
# Copy the application's WAR file to the container
ARG WAR_FILE=target/*.war
COPY ${WAR_FILE} app.war
# Run the WAR file
ENTRYPOINT ["java", "-jar", "app.war"]
# Make port 9999 available to the world outside this container
EXPOSE 8080

