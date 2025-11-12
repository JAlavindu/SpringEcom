FROM openjdk:26-jdk
ADD target/spring-ecom.jar spring-ecom.jar
ENTRYPOINT ["java", "-jar", "/spring-ecom.jar"]
