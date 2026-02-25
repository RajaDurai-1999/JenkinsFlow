FROM eclipse-temurin:17
COPY target/jenkinsflow.jar jenkinsss.jar
CMD  ["java","-jar","jenkinsss.jar"]