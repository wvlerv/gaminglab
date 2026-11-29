FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests
RUN mvn install -q -DskipTests
EXPOSE 8080
CMD ["java", "-jar", "target/gaminglab-backend-0.0.1-SNAPSHOT.jar"]