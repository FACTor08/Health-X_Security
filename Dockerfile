FROM maven:3.9.9-eclipse-temurin-24 AS build
WORKDIR /security
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:24-jre-alpine
WORKDIR /security
COPY --from=build /security/target/*.jar security.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "security.jar"]