FROM eclipse-temurin:17-jre

WORKDIR /app

COPY ./out/ReviewService-0.0.1-SNAPSHOT.jar review-service.jar

EXPOSE 5153

ENTRYPOINT ["java","-jar","review-service.jar"]