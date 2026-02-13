FROM public.ecr.aws/docker/library/eclipse-temurin:17-jre

WORKDIR /app

COPY target/aws-service-cicd.jar /app/aws-service-cicd.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app/aws-service-cicd.jar"]
