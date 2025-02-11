FROM openjdk:21-bullseye
COPY ./target/patientcrudapp-0.0.1-SNAPSHOT.jar patientcrudapp-0.0.1-SNAPSHOT.jar
ENTRYPOINT [ "java","-jar","patientcrudapp-0.0.1-SNAPSHOT.jar" ]