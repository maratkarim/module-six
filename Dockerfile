FROM eclipse-temurin:21-jre
MAINTAINER marat
COPY marat-ddd.jar ddddocker-marat.jar
ENTRYPOINT ["java", "-jar", "ddddocker-marat.jar"]