# SIGP - Sistema Integrado de Gestão Paroquial - Catequese

## Descrição
Sistema desktop para gestão completa de atividades de catequese em ambiente paroquial.

## Tecnologias
- **Backend**: Spring Boot 3.3.5
- **Frontend**: JavaFX 21
- **Banco de Dados**: MySQL 8.2.0
- **Build**: Maven
- **Java**: 21

## Estrutura do Projeto
```
catequese/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── co/ao/sigp/catequese/
│   │   │       ├── CatequeseApplication.java
│   │   │       ├── config/          # Configurações Spring
│   │   │       ├── domain/          # Camada de Domínio
│   │   │       │   ├── model/       # Entidades JPA
│   │   │       │   ├── repository/  # Repositórios
│   │   │       │   ├── service/     # Serviços
│   │   │       │   └── exception/   # Exceções
│   │   │       ├── infrastructure/  # Infraestrutura
│   │   │       │   └── security/    # Segurança
│   │   │       ├── backup/          # Sincronização
│   │   │       ├── core/            # Utilitários
│   │   │       └── ui/              # Interface JavaFX
│   │   │           ├── controller/  # Controladores
│   │   │           └── util/        # Utilitários UI
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── ehcache.xml
│   │       └── db/
│   │           └── migration/       # Scripts Flyway
│   └── test/
└── pom.xml
```

## Pré-requisitos
- Java 21 ou superior
- Maven 3.8+
- MySQL 8.0+

## Configuração

### 1. Banco de Dados
Criar banco de dados MySQL:
```sql
CREATE DATABASE sigp_catequese CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE sigp_catequese_test CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Configurar application.properties
Editar `src/main/resources/application.properties` com as credenciais do seu banco de dados.

### 3. Compilar
```bash
mvn clean install
```

### 4. Executar
```bash
mvn javafx:run
```

## Desenvolvimento

### Fase 1: Configuração do Projeto ✅
- [x] Estrutura Maven
- [x] Dependências configuradas
- [x] Pacotes criados
- [x] Configurações Spring Boot
- [x] Integração JavaFX + Spring Boot

### Próximas Fases
- Fase 2: Modelo de Dados (Entidades JPA)
- Fase 3: Repositórios e Serviços Base
- Fase 4: Configuração de Segurança
- Fase 5: Interface JavaFX Base
- Fase 6: CRUD de Catecumenos
- Fase 7: CRUD de Catequistas e Turmas
- Fase 8: Sistema de Sincronização
- Fase 9: Performance e Cache
- Fase 10: Testes e Refinamento

## Licença
Sistema proprietário - Uso interno da Paróquia

## Versão
1.0.0-SNAPSHOT
