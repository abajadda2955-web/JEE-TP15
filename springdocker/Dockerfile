# Image Java 17 légère
FROM eclipse-temurin:17-jdk-jammy

# Dossier de travail
WORKDIR /app

# Copier le jar
COPY target/springdocker-0.0.1-SNAPSHOT.jar app.jar

# Port exposé
EXPOSE 8080

# Commande de lancement
ENTRYPOINT ["java","-jar","app.jar"]