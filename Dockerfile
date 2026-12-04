FROM eclipse-temurin:25-jdk-alpine AS build
WORKDIR /src
COPY gradle gradle
COPY gradlew settings.gradle.kts build.gradle.kts gradle.properties ./
COPY src src
ARG VERSION=dev
RUN ./gradlew --no-daemon -Pversion=$VERSION installDist

FROM eclipse-temurin:25-jre-alpine
RUN apk add --no-cache git
COPY --from=build /src/build/install/puzzler /opt/puzzler
WORKDIR /repo
ENTRYPOINT ["/opt/puzzler/bin/puzzler"]
