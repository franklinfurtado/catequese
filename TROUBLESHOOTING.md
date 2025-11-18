# SIGP Catequese - Guia de Resolução de Problemas

## Problema: Erro de compilação "/H/system-modules: not a directory"

### Causa
O Maven está tendo conflito com a variável `JAVA_TOOL_OPTIONS` ou com o caminho do Java.

### Solução 1: Usar os scripts fornecidos (RECOMENDADO)

```bash
# Para compilar
build.bat

# Para executar
run.bat
```

### Solução 2: Configurar manualmente

1. **Configurar JAVA_HOME corretamente**
   ```cmd
   set JAVA_HOME=C:\Program Files\Java\jdk-17
   set PATH=%JAVA_HOME%\bin;%PATH%
   ```

2. **Remover JAVA_TOOL_OPTIONS temporariamente**
   ```cmd
   set JAVA_TOOL_OPTIONS=
   ```

3. **Compilar**
   ```cmd
   mvn clean install -DskipTests
   ```

### Solução 3: Usar Maven Wrapper (se disponível)

```cmd
mvnw.cmd clean install -DskipTests
```

### Solução 4: Verificar instalação do Java

```cmd
# Verificar versão
java -version

# Deve mostrar: java version "17.x.x"
```

### Solução 5: Limpar cache do Maven

```cmd
# Limpar cache local
rmdir /s /q %USERPROFILE%\.m2\repository\co\ao\sigp

# Recompilar
mvn clean install -U
```

## Problema: MySQL não conecta

### Verificar se MySQL está rodando
```cmd
# Via serviços do Windows
services.msc
# Procurar por "MySQL" e verificar se está "Em execução"
```

### Verificar credenciais em application.properties
```properties
spring.datasource.username=root
spring.datasource.password=root
```

## Problema: Flyway Migration falha

### Limpar e recriar banco
```sql
DROP DATABASE IF EXISTS sigp_catequese;
CREATE DATABASE sigp_catequese CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Desabilitar Flyway temporariamente
Em `application.properties`:
```properties
spring.flyway.enabled=false
```

## Comandos Úteis

### Compilar sem testes
```cmd
mvn clean install -DskipTests
```

### Compilar em modo debug
```cmd
mvn clean install -X
```

### Executar apenas JavaFX
```cmd
mvn javafx:run
```

### Limpar completamente o projeto
```cmd
mvn clean
rmdir /s /q target
```

## Verificar Configuração do Projeto

### 1. Verificar estrutura de diretórios
Execute: `setup-directories.bat`

### 2. Verificar pom.xml
- Java version: 17
- Spring Boot: 3.2.1
- JavaFX: 21.0.1

### 3. Verificar application.properties
- URL do banco correto
- Credenciais corretas
- Flyway habilitado

## Contato para Suporte
Se o problema persistir, forneça:
1. Saída completa do erro (`mvn clean install -X`)
2. Versão do Java (`java -version`)
3. Versão do Maven (`mvn -version`)
4. Sistema operacional
