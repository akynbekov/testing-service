FROM openjdk:17.0.2-slim-bullseye

COPY /testing-service-src/target/*.jar app.jar

ENV JAVA_OPTS="-Xms128m -Xmx256m"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app.jar"]
