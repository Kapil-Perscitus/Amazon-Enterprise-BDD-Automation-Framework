# Use Maven with Java 17
FROM maven:3.9.2-eclipse-temurin-17

# Set working directory inside container
WORKDIR /app

# Copy project files into container
COPY . /app

# Build the project inside container
RUN mvn clean install

# Default command to run tests
CMD ["mvn", "test"]
