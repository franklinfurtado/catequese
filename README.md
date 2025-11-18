# SIGP - Sistema Integrado de Gestão Paroquial - Catequese

## 🎉 STATUS: FASE 1 COMPLETA E FUNCIONAL ✅

Sistema desktop para gestão completa de atividades de catequese em ambiente paroquial.

**Versão**: 1.0.0-SNAPSHOT  
**Data**: 18 de Novembro de 2025  
**Status**: ✅ Fase 1 Implementada e Testada

## 🚀 Início Rápido

### Executar a Aplicação
```bash
run-direct.bat
```

### Login
- **Username**: `root`
- **Password**: `admin123`

### Resolver Problemas
```bash
reset-password.bat    # Se a senha não funcionar
reset-database.bat    # Se o banco estiver corrompido
check-database.bat    # Verificar estrutura do banco
```

## 💻 Tecnologias
- **Backend**: Spring Boot 3.2.1
- **Frontend**: JavaFX 21
- **Banco de Dados**: MySQL 8.2.0
- **Segurança**: Spring Security + BCrypt
- **Migrations**: Flyway
- **Build**: Maven
- **Java**: 17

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
│   │   │       └── ui/              # Interface JavaFX
│   │   │           ├── controller/  # Controladores
│   │   │           └── view/        # Views FXML
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── ehcache.xml
│   │       ├── db/
│   │       │   └── migration/       # Scripts Flyway
│   │       └── fxml/                # Arquivos FXML
│   └── test/
└── pom.xml
```

## Pré-requisitos
- Java 17 ou superior
- Maven 3.8+
- MySQL 8.0+

## Configuração

### 1. Banco de Dados
O banco de dados será criado automaticamente na primeira execução.
Certifique-se de que o MySQL está rodando em `localhost:3306`.

**IMPORTANTE**: O banco usado é `sigp_catequese_new`

Para resetar o banco (em caso de erros):
```bash
reset-database.bat
```

Caso necessário criar manualmente:
```sql
CREATE DATABASE sigp_catequese_new CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Configurar Credenciais
As credenciais padrão estão em `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sigp_catequese_new?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
```

### 3. Compilar o Projeto
```bash
mvn clean compile
```

Este comando irá:
- Limpar arquivos antigos
- Compilar o código Java
- Executar migrations do Flyway
- Criar todas as tabelas no banco

### 4. Executar a Aplicação
```bash
# Via bat file (recomendado)
run-direct.bat

# Ou via Maven
mvn spring-boot:run
```

## Credenciais Padrão

**Usuário:** root  
**Senha:** admin123

## Funcionalidades Implementadas - FASE 1

### ✅ Configuração do Projeto
- [x] Maven configurado com todas as dependências
- [x] Spring Boot 3.2.1
- [x] JavaFX 21
- [x] MySQL 8.2.0
- [x] Lombok
- [x] Flyway
- [x] ControlsFX
- [x] JFoenix

### ✅ Banco de Dados
- [x] 30+ tabelas criadas automaticamente via Flyway
- [x] Índices otimizados
- [x] Dados iniciais:
  - Perfis de usuário (Administrador, Coordenador, Catequista, Secretaria, Consulta)
  - Permissões do sistema (30+ permissões)
  - Usuário root (admin123)
  - País e Províncias de Angola
  - Sacramentos católicos
  - Etapas de catequese

### ✅ Segurança
- [x] Spring Security configurado
- [x] BCrypt para senhas
- [x] Sistema de perfis e permissões
- [x] Log de acessos e operações

### ✅ Interface
- [x] Tela de login funcional
- [x] Validação de credenciais
- [x] Tela principal
- [x] Navegação entre telas

## Estrutura do Banco de Dados

### Tabelas de Segurança
- `seguranca_perfil` - Perfis de acesso
- `seguranca_permissao` - Permissões do sistema
- `seguranca_perfil_permissao` - Relacionamento
- `seguranca_utilizador` - Usuários do sistema
- `seguranca_log_operacao` - Log de operações
- `seguranca_log_acesso` - Log de acessos

### Tabelas Utilitárias
- `utilitario_pais` - Países
- `utilitario_provincia` - Províncias
- `utilitario_municipio` - Municípios
- `utilitario_endereco` - Endereços

### Tabelas Gerais
- `geral_dados_pessoais` - Dados pessoais
- `catequese_contactos` - Contactos
- `paroquia` - Dados da paróquia

### Tabelas de Catequese
- `catequese_ano_letivo` - Anos letivos
- `catequese_centro_catequese` - Centros de catequese
- `catequese_etapa_catequese` - Etapas (níveis)
- `catequese_horario_catequese` - Horários
- `catequese_sala_catequese` - Salas
- `catequese_sacramento` - Sacramentos
- `catequese_catecumeno` - Alunos
- `catequese_catequista` - Professores
- `catequese_turma_catequese` - Turmas
- `catequese_catecumeno_turma` - Matrículas
- `catequese_catequista_turma` - Atribuições
- `catequese_catecumeno_sacramento` - Sacramentos recebidos
- `catequese_catequista_sacramento` - Sacramentos recebidos
- `catequese_presenca` - Presenças
- `catequese_calendario` - Calendário de eventos
- `catequese_inscricoes` - Inscrições

### Tabelas de Sincronização
- `sincronizacao_historico` - Histórico de sincronizações

## Próximas Fases

### Fase 2: Entidades JPA e Repositórios
- Criar todas as entidades JPA
- Implementar repositórios Spring Data
- Testes de persistência

### Fase 3: Serviços de Negócio
- Implementar services
- Validações de regras de negócio
- Transações

### Fase 4: Interface Completa
- CRUD de Catecumenos
- CRUD de Catequistas
- Gestão de Turmas
- Controle de Presenças

### Fase 5: Relatórios
- Relatórios em PDF
- Exportação para Excel
- Certificados

### Fase 6: Sincronização
- Sistema de backup/restore
- Exportação via pen drive
- Importação de dados

## Troubleshooting

Consulte o arquivo `COMO_FINALIZAR_FASE1.md` para instruções detalhadas de finalização.

### Erro: "Unknown column 'atualizado_por' in 'field list'"
**Solução**:
1. Execute `reset-database.bat` para limpar o banco
2. Execute `mvn clean compile` para recriar as tabelas

### Erro: "Flyway checksum mismatch"
**Solução**:
1. Execute `flyway-repair.bat`
2. Execute `mvn clean compile`

### Erro: "Unable to find main class"
**Solução**: Verifique se o `pom.xml` tem a configuração correta da classe principal:
```xml
<start-class>co.ao.sigp.catequese.CatequeseApplication</start-class>
```

### Erro: "Access denied for user 'root'@'localhost'"
**Solução**: Verifique as credenciais do MySQL em `application.properties`

### Erro: "Table doesn't exist"
**Solução**: O Flyway criará as tabelas automaticamente ao compilar com `mvn clean compile`

### JavaFX não inicia
**Solução**:
- Verifique se o Java 17 está instalado: `java -version`
- Verifique JAVA_HOME aponta para Java 17

## Licença
Sistema proprietário - Uso interno da Paróquia

## Versão
1.0.0-SNAPSHOT - FASE 1 COMPLETA

## Contato
Para suporte técnico, consulte a documentação ou entre em contato com a equipe de desenvolvimento.
