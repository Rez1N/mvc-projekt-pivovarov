# Część I – budowanie pliku WAR i uruchomienie na Tomcacie 10.1 (Java 21)
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q clean package

FROM tomcat:10.1-jdk21-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/dentacare.war /usr/local/tomcat/webapps/dentacare.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
