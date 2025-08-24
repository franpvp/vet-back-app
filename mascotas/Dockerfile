# -------- build stage --------
FROM openjdk:17-jdk-slim AS build
# mvnw suele necesitar unzip/curl para bajar la distribución de Maven
RUN apt-get update && apt-get install -y --no-install-recommends unzip curl \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw

RUN ./mvnw -q -DskipTests dependency:go-offline

COPY src ./src
RUN ./mvnw -q -DskipTests package

FROM openjdk:17-jdk-slim
WORKDIR /app
ENV TZ=America/Santiago

COPY --from=build /app/target/*SNAPSHOT*.jar /app/app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar"]