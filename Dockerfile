FROM eclipse-temurin:25-jdk AS build
WORKDIR /workspace
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN ./mvnw -q -B dependency:go-offline
COPY src src
RUN ./mvnw -q -B package -DskipTests -Dspotless.check.skip=true
RUN java -Djarmode=tools -jar target/app.jar extract --destination extracted

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /workspace/extracted ./
RUN SPRING_DATASOURCE_URL=jdbc:postgresql://localhost/unused \
  java -XX:AOTCacheOutput=app.aot -XX:+UseSerialGC -Xmx128m -Dspring.context.exit=onRefresh -jar app.jar
RUN useradd --system app
USER app
ENV MALLOC_ARENA_MAX=2
EXPOSE 8080
ENTRYPOINT ["java", "-XX:AOTCache=app.aot", "-XX:+UseSerialGC", "-XX:MaxRAMPercentage=25", "-jar", "app.jar"]
