FROM eclipse-temurin:21-jre
WORKDIR /app
COPY runtime runtime
EXPOSE 8080
CMD ["java","-cp","runtime/classes:runtime/lib/*","com.ecofinds.EcoFinds"]
