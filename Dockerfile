FROM openjdk:21

WORKDIR /app

COPY target/My-Store_app-0.0.1-SNAPSHOT.jar My-Store_app-0.0.1-SNAPSHOT.jar

EXPOSE 9095

CMD [ "java" ,"-jar" , "My-Store_app-0.0.1-SNAPSHOT.jar" ]