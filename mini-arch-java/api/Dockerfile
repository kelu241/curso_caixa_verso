# build

FROM public.ecr.aws/docker/library/maven:3.9.6-eclipse-temurin-21 as build

WORKDIR /build

COPY . .

RUN mvn clean package -DskipTests


#run
FROM public.ecr.aws/docker/library/eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build ./build/target/*jar ./api.jar

EXPOSE 3000

ENV PORT=3000
ENV TZ=America/Sao_Paulo

ENTRYPOINT ["java", "-jar", "api.jar"]