# Etapa 1: build do projeto
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copia arquivos necessários para baixar dependências
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw mvnw
RUN ./mvnw dependency:go-offline

# Copia o código fonte e gera o jar
COPY src src
RUN ./mvnw clean package -DskipTests

# Etapa 2: imagem final (mais leve)
FROM eclipse-temurin:21-jre-jammy
#FROM eclipse-temurin:21-jre
WORKDIR /app

# Copia o jar gerado na etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Porta padrão do Spring Boot
EXPOSE 8080

# Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]
