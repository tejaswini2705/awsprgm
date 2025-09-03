FROM eclipse-temurin:17
COPY target/firstawsapp.jar firstawsapp.jar
CMD [ "java","-jar","firstawsapp.jar" ]