# 1. Asama: Maven ile projeyi derleme (Build Stage)
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
# Bagimliliklari onbellege almak icin sadece pom'u kopyalayip indirebiliriz (istege bagli optimizasyon)
COPY src ./src
RUN mvn clean package -DskipTests

# 2. Asama: Sadece JRE ile calistirma (Run Stage)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/app-cicd-demo.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
