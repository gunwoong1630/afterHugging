FROM eclipse-temurin:21-jdk
WORKDIR /app

# 와일드카드 사용
COPY ./build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
