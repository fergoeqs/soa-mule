#FROM payara/server-full:6.2024.4-jdk17
#
#COPY  /build/libs/orgdirectory-service.war /opt/payara/deployments/
#
#EXPOSE 8080

#FROM gradle:7.6.6-jdk17 AS build
#WORKDIR /app
#COPY . .
#RUN ./gradlew clean build -x test
#
#FROM openjdk:17-ea-17-slim
#COPY --from=build /app/build/libs/orgdirectory-service.war app.war
#ENTRYPOINT ["java", "-jar", "/app.war"]

FROM gradle:7.6.6-jdk17 AS build
WORKDIR /app
COPY . .
RUN gradle clean bootWar -x test

FROM tomcat:9.0-jdk17-temurin

# Удаляем дефолтные приложения Tomcat
RUN rm -rf /usr/local/tomcat/webapps/*

# Деплоим WAR как ROOT.war чтобы было доступно по /
COPY --from=build /app/build/libs/orgdirectory-service.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
CMD ["catalina.sh", "run"]
