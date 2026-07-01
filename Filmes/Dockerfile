# ==============================================================================
# ESTÁGIO 1: Compilação e Empacotamento (Build)
# ==============================================================================
# Utiliza a imagem do Maven 3.9 integrada ao OpenJDK 17 (Temurin) para o build
FROM maven:3.9-eclipse-temurin-17 AS build

# Define o diretório interno do container onde o projeto será processado
WORKDIR /app

# Estratégia de Cache: Copia o pom.xml isoladamente primeiro.
# Isso evita o download redundante das dependências do Maven a cada alteração de código.
COPY pom.xml .

# Executa o download das dependências mapeadas no escopo em modo automatizado (Batch)
RUN mvn dependency:go-offline -B

# Transfere as classes e regras de negócio da pasta src para dentro do container
COPY src ./src

# Realiza o empacotamento gerando o arquivo .jar executável (ignora os testes na compilação)
RUN mvn clean package -DskipTests


# ==============================================================================
# ESTÁGIO 2: Ambiente de Execução Otimizado (Runtime)
# ==============================================================================
# Base minimalista utilizando apenas o JRE 17 sob a distribuição Alpine Linux (~5MB)
FROM eclipse-temurin:17-jre-alpine

# Protocolo de Segurança: Instancia grupo e usuário comum para evitar execução como root
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Define a pasta de execução da API
WORKDIR /app

# Transfere exclusivamente o artefato .jar gerado no estágio anterior (reduz o tamanho final da imagem)
COPY --from=build /app/target/*.jar app.jar

# Aplica as permissões de propriedade da pasta ao usuário restrito do sistema
RUN chown -R appuser:appgroup /app

# Altera o contexto de execução para o perfil de segurança não-root
USER appuser

# Sinaliza a exposição da porta padrão da aplicação web
EXPOSE 8080

# Inicializa o serviço Java configurando restrições de memória integradas ao ambiente de containers
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]